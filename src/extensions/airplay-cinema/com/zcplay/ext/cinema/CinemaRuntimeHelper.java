package com.zcplay.ext.cinema;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.DatagramSocket;
import java.net.ServerSocket;
import java.net.SocketException;

/**
 * 无线影院运行时安全辅助类：
 * 1. 安全创建并配置 AirPlay NTP/Mirror 套接字（配置异常时关闭套接字，避免字节码寄存器合并冲突与句柄泄漏）；
 * 2. 插件卸载时安全关闭主/副屏舞台 Activity，避免僵尸页面占用副屏槽位与持有 ClassLoader；
 * 3. 过滤网络刷新主动关闭 SSDP 套接字引发的无害 EBADF 告警，并避免向已关闭套接字发送 bye 包。
 */
public final class CinemaRuntimeHelper {
    private CinemaRuntimeHelper() {}

    public static DatagramSocket openNtpSocket(int timeoutMs) throws SocketException {
        DatagramSocket socket = new DatagramSocket(0);
        try {
            socket.setSoTimeout(timeoutMs);
            return socket;
        } catch (Throwable t) {
            try {
                socket.close();
            } catch (Throwable ignored) {
            }
            if (t instanceof SocketException) {
                throw (SocketException) t;
            }
            if (t instanceof RuntimeException) {
                throw (RuntimeException) t;
            }
            if (t instanceof Error) {
                throw (Error) t;
            }
            SocketException se = new SocketException(t.getMessage());
            se.initCause(t);
            throw se;
        }
    }

    public static ServerSocket openMirrorServerSocket(int timeoutMs) throws IOException {
        ServerSocket socket = new ServerSocket(0);
        try {
            socket.setReuseAddress(true);
            socket.setSoTimeout(timeoutMs);
            return socket;
        } catch (Throwable t) {
            try {
                socket.close();
            } catch (Throwable ignored) {
            }
            if (t instanceof IOException) {
                throw (IOException) t;
            }
            if (t instanceof RuntimeException) {
                throw (RuntimeException) t;
            }
            if (t instanceof Error) {
                throw (Error) t;
            }
            throw new IOException(t);
        }
    }

    public static void finishWeakActivity(WeakReference<? extends Activity> ref) {
        if (ref == null) {
            return;
        }
        final Activity activity = ref.get();
        if (activity == null) {
            return;
        }
        Runnable task = new Runnable() {
            @Override
            public void run() {
                try {
                    if (!activity.isFinishing() && !activity.isDestroyed()) {
                        activity.finish();
                    }
                } catch (Throwable ignored) {
                }
            }
        };
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                task.run();
            } else {
                new Handler(Looper.getMainLooper()).post(task);
            }
        } catch (Throwable ignored) {
            task.run();
        }
    }

    public static boolean shouldLogSsdpEnd(boolean running, DatagramSocket socket) {
        return running && (socket == null || !socket.isClosed());
    }

    public static boolean isSocketOpen(DatagramSocket socket) {
        return socket != null && !socket.isClosed();
    }
}
