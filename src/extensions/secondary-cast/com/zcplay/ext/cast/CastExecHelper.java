package com.zcplay.ext.cast;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * 安全的命令行执行辅助类：
 * 双守护线程分别有界排空 stdout 与 stderr 后限时 waitFor，
 * 避免管道塞满死锁、su 弹窗永久挂起与流未关闭问题；
 * 同时避免将无害 stderr 告警误判为执行失败（仅在 stderr 出现明确权限拒绝时判失败）。
 */
public final class CastExecHelper {
    private static final int MAX_STDOUT_BYTES = 65536;
    private static final int MAX_STDERR_BYTES = 16384;
    private static final long TIMEOUT_SECONDS = 5L;

    private CastExecHelper() {}

    public static boolean runHost(String[] command) {
        return runHostWithTimeout(command, TIMEOUT_SECONDS);
    }

    public static boolean runHostWithTimeout(String[] command, long timeoutSeconds) {
        if (command == null || command.length == 0) {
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

            if (process.exitValue() != 0) {
                return false;
            }
            String out = new String(stdoutBuf.toByteArray(), StandardCharsets.UTF_8).toLowerCase(Locale.ROOT);
            if (out.contains("denied") || out.contains("securityexception") || out.contains("error")) {
                return false;
            }
            String err = new String(stderrBuf.toByteArray(), StandardCharsets.UTF_8).toLowerCase(Locale.ROOT);
            return !err.contains("securityexception") && !err.contains("permission denial");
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
