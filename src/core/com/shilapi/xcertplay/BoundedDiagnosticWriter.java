package com.shilapi.xcertplay;

/* JADX INFO: compiled from: BoundedDiagnosticWriter.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0002\u0010\u0016J\b\u0010\u001d\u001a\u00020\bH\u0002J\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0013J\b\u0010 \u001a\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/BoundedDiagnosticWriter;", "T", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/io/Closeable;", "maxPending", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "write", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILkotlin/jvm/functions/Function1;)V", "monitor", "Ljava/lang/Object;", "pending", "Ljava/util/ArrayDeque;", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "active", "dropped", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "enqueue", "entry", "(Ljava/lang/Object;)Z", "pendingCount", "getPendingCount$common", "()I", "droppedCount", "getDroppedCount$common", "()J", "drain", "awaitIdle", "timeoutMillis", "close", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BoundedDiagnosticWriter<T> implements java.io.Closeable {
    private boolean active;
    private boolean closed;
    private long dropped;
    private final int maxPending;
    private final java.lang.Object monitor;
    private final java.util.ArrayDeque<T> pending;
    private final kotlin.jvm.functions.Function1<T, kotlin.Unit> write;

    /* JADX WARN: Multi-variable type inference failed */
    public BoundedDiagnosticWriter(int i, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "write");
        this.maxPending = i;
        this.write = function1;
        this.monitor = new java.lang.Object();
        this.pending = new java.util.ArrayDeque<>();
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.BoundedDiagnosticWriter$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.drain();
            }
        }, "diplay-diagnostic-writer");
        thread.setDaemon(true);
        thread.start();
    }

    public /* synthetic */ BoundedDiagnosticWriter(int i, kotlin.jvm.functions.Function1 function1, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 64 : i, function1);
    }

    public final boolean enqueue(T entry) {
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, "entry");
        synchronized (this.monitor) {
            if (this.closed) {
                z = false;
            } else {
                if (this.pending.size() == this.maxPending) {
                    this.pending.removeFirst();
                    this.dropped++;
                }
                this.pending.addLast(entry);
                this.monitor.notifyAll();
                z = true;
            }
        }
        return z;
    }

    public final int getPendingCount$common() {
        int size;
        synchronized (this.monitor) {
            size = this.pending.size();
        }
        return size;
    }

    public final long getDroppedCount$common() {
        long j;
        synchronized (this.monitor) {
            j = this.dropped;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drain() {
        T tRemoveFirst;
        while (true) {
            synchronized (this.monitor) {
                while (this.pending.isEmpty() && !this.closed) {
                    this.monitor.wait();
                }
                if (this.pending.isEmpty()) {
                    return;
                }
                this.active = true;
                tRemoveFirst = this.pending.removeFirst();
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.BoundedDiagnosticWriter<T> boundedDiagnosticWriter = this;
                kotlin.jvm.functions.Function1<T, kotlin.Unit> function1 = this.write;
                kotlin.jvm.internal.Intrinsics.checkNotNull(tRemoveFirst);
                function1.invoke(tRemoveFirst);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                try {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                } catch (java.lang.Throwable th2) {
                    synchronized (this.monitor) {
                        this.active = false;
                        this.monitor.notifyAll();
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        throw th2;
                    }
                }
            }
            synchronized (this.monitor) {
                this.active = false;
                this.monitor.notifyAll();
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            }
        }
    }

    public final boolean fpOpAwaitIdle(long j) {
        boolean z;
        synchronized (this.monitor) {
            long jNanoTime = java.lang.System.nanoTime() + (kotlin.ranges.RangesKt.coerceAtLeast(j, 0L) * 1000000);
            while (true) {
                if (!this.active && this.pending.isEmpty()) {
                    z = true;
                    break;
                }
                long jNanoTime2 = jNanoTime - java.lang.System.nanoTime();
                if (jNanoTime2 <= 0) {
                    z = false;
                    break;
                }
                this.monitor.wait(jNanoTime2 / 1000000, (int) (jNanoTime2 % 1000000));
            }
        }
        return z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.monitor) {
            this.closed = true;
            this.monitor.notifyAll();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }
}
