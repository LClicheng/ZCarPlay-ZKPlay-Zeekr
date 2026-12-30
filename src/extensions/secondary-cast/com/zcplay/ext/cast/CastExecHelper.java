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
 * 合并 stderr 到 stdout、后台有界排空输出后再限时 waitFor，
 * 彻底避免管道塞满死锁、su 弹窗永久挂起与流未关闭问题。
 */
public final class CastExecHelper {
    private static final int MAX_OUTPUT_BYTES = 65536;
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
        InputStream in = null;
        Closeable stdin = null;
        final ByteArrayOutputStream captured = new ByteArrayOutputStream(1024);
        Thread drainer = null;
        try {
            ProcessBuilder pb = new ProcessBuilder(command);
            pb.redirectErrorStream(true);
            process = pb.start();
            stdin = process.getOutputStream();
            closeQuietly(stdin);
            stdin = null;
            in = process.getInputStream();
            final InputStream readerStream = in;
            drainer = new Thread(() -> drainBounded(readerStream, captured), "zkcast-exec-drain");
            drainer.setDaemon(true);
            drainer.start();

            boolean finished = process.waitFor(Math.max(1L, timeoutSeconds), TimeUnit.SECONDS);
            if (!finished) {
                process.destroyForcibly();
                return false;
            }
            try {
                drainer.join(500L);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
            if (process.exitValue() != 0) {
                return false;
            }
            String out = new String(captured.toByteArray(), StandardCharsets.UTF_8).toLowerCase(Locale.ROOT);
            return !out.contains("denied") && !out.contains("securityexception") && !out.contains("error");
        } catch (Throwable ignored) {
            return false;
        } finally {
            closeQuietly(stdin);
            closeQuietly(in);
            if (process != null) {
                try {
                    process.destroy();
                } catch (Throwable ignored) {
                }
            }
            if (drainer != null && drainer.isAlive()) {
                try {
                    drainer.join(100L);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    private static void drainBounded(InputStream in, ByteArrayOutputStream out) {
        byte[] buf = new byte[4096];
        try {
            int n;
            while ((n = in.read(buf)) >= 0) {
                int remaining = MAX_OUTPUT_BYTES - out.size();
                if (remaining > 0) {
                    out.write(buf, 0, Math.min(n, remaining));
                }
            }
        } catch (IOException ignored) {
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
