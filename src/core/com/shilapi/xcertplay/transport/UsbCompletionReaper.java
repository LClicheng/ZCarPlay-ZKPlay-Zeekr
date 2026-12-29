package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: UsbRequestQueue.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0015\u0010\u0017\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u0016H\u0016J\b\u0010\u001c\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbCompletionReaper;", "T", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/io/Closeable;", "threadName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reapBlocking", "Lkotlin/Function0;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "lock", "Ljava/lang/Object;", "completed", "Lkotlin/collections/ArrayDeque;", "inFlight", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "failed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closed", "thread", "Ljava/lang/Thread;", "queued", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "await", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(J)Ljava/lang/Object;", "close", "reapLoop", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsbCompletionReaper<T> implements java.io.Closeable {
    private boolean closed;
    private final kotlin.collections.ArrayDeque<T> completed;
    private boolean failed;
    private int inFlight;
    private final java.lang.Object lock;
    private final kotlin.jvm.functions.Function0<T> reapBlocking;
    private java.lang.Thread thread;
    private final java.lang.String threadName;

    /* JADX WARN: Multi-variable type inference failed */
    public UsbCompletionReaper(java.lang.String str, kotlin.jvm.functions.Function0<? extends T> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "threadName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "reapBlocking");
        this.threadName = str;
        this.reapBlocking = function0;
        this.lock = new java.lang.Object();
        this.completed = new kotlin.collections.ArrayDeque<>();
    }

    public final void fpOpQueued() {
        synchronized (this.lock) {
            if (this.closed) {
                throw new java.lang.IllegalStateException("USB request reaper is closed".toString());
            }
            this.inFlight++;
            if (this.thread == null && !this.failed) {
                java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.transport.UsbCompletionReaper$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.fpOpReapLoop();
                    }
                }, this.threadName);
                thread.setDaemon(true);
                thread.start();
                this.thread = thread;
            }
            this.lock.notifyAll();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final T await(long timeoutMillis) throws java.util.concurrent.TimeoutException {
        T t;
        synchronized (this.lock) {
            try {
                if (timeoutMillis <= 0) {
                    throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
                }
                long jNanoTime = java.lang.System.nanoTime() + java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(timeoutMillis);
                while (this.completed.isEmpty() && !this.failed) {
                    long jNanoTime2 = jNanoTime - java.lang.System.nanoTime();
                    if (jNanoTime2 <= 0) {
                        throw new java.util.concurrent.TimeoutException("No USB request completed within " + timeoutMillis + " ms");
                    }
                    java.util.concurrent.TimeUnit.NANOSECONDS.timedWait(this.lock, jNanoTime2);
                }
                t = (T) this.completed.removeFirstOrNull();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return t;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            this.closed = true;
            this.lock.notifyAll();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpReapLoop() {
        int i;
        java.lang.Object objInvoke;
        while (true) {
            synchronized (this.lock) {
                while (true) {
                    i = this.inFlight;
                    if (i != 0 || this.closed) {
                        break;
                    } else {
                        this.lock.wait();
                    }
                }
                if (i == 0) {
                    this.thread = null;
                    return;
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                try {
                    objInvoke = this.reapBlocking.invoke();
                } catch (java.lang.RuntimeException unused) {
                    objInvoke = null;
                }
                synchronized (this.lock) {
                    if (objInvoke == null) {
                        this.failed = true;
                        this.thread = null;
                        this.lock.notifyAll();
                        return;
                    } else {
                        this.inFlight--;
                        this.completed.addLast(objInvoke);
                        this.lock.notifyAll();
                        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                    }
                    throw th;
                }
            }
        }
    }
}
