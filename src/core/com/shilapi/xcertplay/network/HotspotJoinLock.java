package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotJoinLock.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinLock;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "run", "T", "directory", "Ljava/io/File;", "action", "Lkotlin/Function0;", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotJoinLock {
    public static final com.shilapi.xcertplay.network.HotspotJoinLock INSTANCE = new com.shilapi.xcertplay.network.HotspotJoinLock();

    private HotspotJoinLock() {
    }

    public final <T> T run(java.io.File directory, kotlin.jvm.functions.Function0<? extends T> action) {
        java.nio.channels.FileLock fileLockTryLock;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(directory, "directory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
        java.io.RandomAccessFile randomAccessFile = new java.io.RandomAccessFile(new java.io.File(directory, "lock"), "rw");
        try {
            try {
                fileLockTryLock = randomAccessFile.getChannel().tryLock();
            } catch (java.nio.channels.OverlappingFileLockException unused) {
                fileLockTryLock = null;
            }
            if (fileLockTryLock == null) {
                kotlin.io.CloseableKt.closeFinally(randomAccessFile, (java.lang.Throwable) null);
                return null;
            }
            java.nio.channels.FileLock fileLock = fileLockTryLock;
            try {
                T t = (T) action.invoke();
                kotlin.jdk7.AutoCloseableKt.closeFinally(fileLock, (java.lang.Throwable) null);
                kotlin.io.CloseableKt.closeFinally(randomAccessFile, (java.lang.Throwable) null);
                return t;
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.jdk7.AutoCloseableKt.closeFinally(fileLock, th);
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            try {
                throw th3;
            } catch (java.lang.Throwable th4) {
                kotlin.io.CloseableKt.closeFinally(randomAccessFile, th3);
                throw th4;
            }
        }
    }
}
