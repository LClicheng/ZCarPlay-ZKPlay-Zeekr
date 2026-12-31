package com.zcplay.ext.cast;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * 安全的命令行执行辅助类：
 * 1. 双守护线程分别有界排空 stdout 与 stderr 后限时 waitFor，
 *    避免管道塞满死锁、su 弹窗永久挂起与流未关闭问题；
 * 2. 仅在 stderr 出现明确权限拒绝时判失败，避免无害告警误判；
 * 3. 非特权车机快速短路：无 su 可执行文件时直接跳过 su 子进程；am force-stop 一旦确认权限被拒，
 *    同进程缓存短路，避免每次召回重复白起失败子进程。
 */
public final class CastExecHelper {
    private static final int MAX_STDOUT_BYTES = 65536;
    private static final int MAX_STDERR_BYTES = 16384;
    private static final long TIMEOUT_SECONDS = 5L;
    private static final String[] SU_PATHS = new String[] {
            "/system/bin/su",
            "/system/xbin/su",
            "/sbin/su",
            "/vendor/bin/su",
            "/su/bin/su",
            "/product/bin/su"
    };

    private static volatile Boolean cachedSuAvailable = null;
    private static volatile boolean cachedAmForceStopDenied = false;

    private CastExecHelper() {}

    public static void resetCapabilityCacheForTest() {
        cachedSuAvailable = null;
        cachedAmForceStopDenied = false;
    }

    public static boolean isSuCommand(String[] command) {
        if (command == null || command.length == 0 || command[0] == null) {
            return false;
        }
        String bin = command[0].trim();
        return "su".equals(bin) || bin.endsWith("/su");
    }

    public static boolean isAmForceStopCommand(String[] command) {
        return command != null
                && command.length >= 2
                && "am".equals(command[0])
                && "force-stop".equals(command[1]);
    }

    private static boolean hasSuBinary() {
        Boolean cached = cachedSuAvailable;
        if (cached != null) {
            return cached.booleanValue();
        }
        boolean found = false;
        for (String path : SU_PATHS) {
            try {
                File f = new File(path);
                if (f.isFile() && f.canExecute()) {
                    found = true;
                    break;
                }
            } catch (Throwable ignored) {
            }
        }
        cachedSuAvailable = Boolean.valueOf(found);
        return found;
    }

    public static boolean runHost(String[] command) {
        return runHostWithTimeout(command, TIMEOUT_SECONDS);
    }

    public static boolean runHostWithTimeout(String[] command, long timeoutSeconds) {
        if (command == null || command.length == 0) {
            return false;
        }
        if (isSuCommand(command) && !hasSuBinary()) {
            return false;
        }
        boolean isAmForceStop = isAmForceStopCommand(command);
        if (isAmForceStop && cachedAmForceStopDenied) {
            return false;
        }
        Process process = null;
        InputStream stdout = null;
        InputStream stderr = null;
        Closeable stdin = null;
        final ByteArrayOutputStream stdoutBuf = new ByteArrayOutputStream(1024);
        final ByteArrayOutputStream stderrBuf = new ByteArrayOutputStream(512);
        Thread outDrainer = null;
        Thread errDrainer = null;
        try {
            ProcessBuilder pb = new ProcessBuilder(command);
            process = pb.start();
            stdin = process.getOutputStream();
            closeQuietly(stdin);
            stdin = null;

            stdout = process.getInputStream();
            stderr = process.getErrorStream();
            final InputStream outStream = stdout;
            final InputStream errStream = stderr;

            outDrainer = new Thread(() -> drainBounded(outStream, stdoutBuf, MAX_STDOUT_BYTES), "zkcast-exec-out");
            outDrainer.setDaemon(true);
            outDrainer.start();

            errDrainer = new Thread(() -> drainBounded(errStream, stderrBuf, MAX_STDERR_BYTES), "zkcast-exec-err");
            errDrainer.setDaemon(true);
            errDrainer.start();

            boolean finished = process.waitFor(Math.max(1L, timeoutSeconds), TimeUnit.SECONDS);
            if (!finished) {
                process.destroyForcibly();
                return false;
            }
            joinQuietly(outDrainer, 500L);
            joinQuietly(errDrainer, 500L);

            String out = new String(stdoutBuf.toByteArray(), StandardCharsets.UTF_8).toLowerCase(Locale.ROOT);
            String err = new String(stderrBuf.toByteArray(), StandardCharsets.UTF_8).toLowerCase(Locale.ROOT);
            boolean permDenied = out.contains("permission denial")
                    || out.contains("securityexception")
                    || err.contains("securityexception")
                    || err.contains("permission denial");
            if (isAmForceStop && permDenied) {
                cachedAmForceStopDenied = true;
            }
            if (process.exitValue() != 0) {
                return false;
            }
            if (out.contains("denied") || out.contains("securityexception") || out.contains("error")) {
                return false;
            }
            return !permDenied;
        } catch (Throwable ignored) {
            return false;
        } finally {
            closeQuietly(stdin);
            closeQuietly(stdout);
            closeQuietly(stderr);
            if (process != null) {
                try {
                    process.destroy();
                } catch (Throwable ignored) {
                }
            }
            joinQuietly(outDrainer, 100L);
            joinQuietly(errDrainer, 100L);
        }
    }

    private static void drainBounded(InputStream in, ByteArrayOutputStream out, int maxBytes) {
        byte[] buf = new byte[4096];
        try {
            int n;
            while ((n = in.read(buf)) >= 0) {
                int remaining = maxBytes - out.size();
                if (remaining > 0) {
                    out.write(buf, 0, Math.min(n, remaining));
                }
            }
        } catch (IOException ignored) {
        }
    }

    private static void joinQuietly(Thread t, long timeoutMs) {
        if (t == null || !t.isAlive()) {
            return;
        }
        try {
            t.join(timeoutMs);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }

    private static void closeQuietly(Closeable c) {
        if (c == null) {
            return;
        }
        try {
            c.close();
        } catch (Throwable ignored) {
        }
    }
}
