package com.zcplay.ext.spatial;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 空间音频原生库热重载与解码器生命周期防护类：
 * 1. 同进程热关闭再重开时，若固定路径的 libzcplay_apac.so 仍被旧 ClassLoader 占用，
 *    自动复制独立临时副本后加载，避免 UnsatisfiedLinkError；
 * 2. 追踪活跃解码会话并在插件卸载时统一关闭释放，避免原生句柄泄漏并加速旧 ClassLoader 回收。
 */
public final class SpatialNativeGuard {
    private static final String PRIVATE_PREFIX = "zk-spatial-";
    private static final String PRIVATE_SUFFIX = ".so";
    private static final AtomicInteger COPY_SEQ = new AtomicInteger(0);

    private static final Object LOCK = new Object();
    private static final WeakHashMap<AutoCloseable, Boolean> ACTIVE_DECODERS = new WeakHashMap<>();
    private static final List<File> PRIVATE_COPIES = new ArrayList<>();

    private SpatialNativeGuard() {}

    public static void loadApacLibrary(File nativeFile) {
        if (nativeFile == null) {
            throw new UnsatisfiedLinkError("nativeFile is null");
        }
        File parent = nativeFile.getParentFile();
        pruneStalePrivateCopies(parent);
        try {
            System.load(nativeFile.getAbsolutePath());
        } catch (UnsatisfiedLinkError firstErr) {
            if (!isClassLoaderInUseError(firstErr)) {
                throw firstErr;
            }
            try {
                File copy = copyToPrivateFile(nativeFile, parent);
                synchronized (LOCK) {
                    PRIVATE_COPIES.add(copy);
                }
                System.load(copy.getAbsolutePath());
            } catch (IOException ioe) {
                UnsatisfiedLinkError ule = new UnsatisfiedLinkError(
                        "Failed to stage private APAC library copy: " + ioe.getMessage());
                ule.initCause(firstErr);
                throw ule;
            }
        }
    }

    public static boolean isClassLoaderInUseError(Throwable error) {
        if (error == null) {
            return false;
        }
        String msg = error.getMessage();
        if (msg == null) {
            return false;
        }
        String lower = msg.toLowerCase(Locale.ROOT);
        return lower.contains("already opened")
                || lower.contains("already loaded")
                || lower.contains("in_use")
                || lower.contains("classloader");
    }

    public static File copyToPrivateFile(File source, File targetDir) throws IOException {
        if (source == null || !source.isFile()) {
            throw new IOException("source native library missing");
        }
        File dir = targetDir;
        if (dir == null || (!dir.isDirectory() && !dir.mkdirs())) {
            dir = new File(System.getProperty("java.io.tmpdir", "/tmp"));
        }
        String name = PRIVATE_PREFIX + System.nanoTime() + "-" + COPY_SEQ.incrementAndGet() + PRIVATE_SUFFIX;
        File dst = new File(dir, name);
        byte[] buf = new byte[16384];
        try (FileInputStream in = new FileInputStream(source);
             FileOutputStream out = new FileOutputStream(dst)) {
            int n;
            while ((n = in.read(buf)) >= 0) {
                if (n > 0) {
                    out.write(buf, 0, n);
                }
            }
            out.flush();
        } catch (IOException e) {
            dst.delete();
            throw e;
        }
        dst.setReadable(true, true);
        dst.setExecutable(true, true);
        return dst;
    }

    public static void pruneStalePrivateCopies(File dir) {
        if (dir == null || !dir.isDirectory()) {
            return;
        }
        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }
        for (File f : files) {
            String n = f.getName();
            if (n.startsWith(PRIVATE_PREFIX) && n.endsWith(PRIVATE_SUFFIX)) {
                boolean tracked;
                synchronized (LOCK) {
                    tracked = PRIVATE_COPIES.contains(f);
                }
                if (!tracked) {
                    try {
                        f.delete();
                    } catch (Throwable ignored) {
                    }
                }
            }
        }
    }

    public static void trackDecoder(AutoCloseable decoder) {
        if (decoder == null) {
            return;
        }
        synchronized (LOCK) {
            ACTIVE_DECODERS.put(decoder, Boolean.TRUE);
        }
    }

    public static int closeAllDecodersAndCleanup() {
        List<AutoCloseable> decoders;
        List<File> copies;
        synchronized (LOCK) {
            decoders = new ArrayList<>(ACTIVE_DECODERS.keySet());
            ACTIVE_DECODERS.clear();
            copies = new ArrayList<>(PRIVATE_COPIES);
            PRIVATE_COPIES.clear();
        }
        int closed = 0;
        for (AutoCloseable d : decoders) {
            if (d == null) {
                continue;
            }
            try {
                d.close();
                closed++;
            } catch (Throwable ignored) {
            }
        }
        for (File f : copies) {
            try {
                f.delete();
            } catch (Throwable ignored) {
            }
        }
        return closed;
    }
}
