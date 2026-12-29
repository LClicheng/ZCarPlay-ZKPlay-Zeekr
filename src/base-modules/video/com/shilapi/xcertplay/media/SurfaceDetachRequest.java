package com.shilapi.xcertplay.media;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoSurfaceHandoff.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000eJ,\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/media/SurfaceDetachRequest;", "", "surface", "park", "", "<init>", "(Ljava/lang/Object;Z)V", "getSurface", "()Ljava/lang/Object;", "getPark", "()Z", "done", "Ljava/util/concurrent/CountDownLatch;", "value", "Lcom/shilapi/xcertplay/media/DetachOutcome;", "outcome", "getOutcome", "()Lcom/shilapi/xcertplay/media/DetachOutcome;", "complete", "", "result", "await", "timeoutNanos", "", "workerAlive", "Lkotlin/Function0;", "nanoTime", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SurfaceDetachRequest {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long POLL_NANOS = 50000000;
    private final CountDownLatch done;
    private volatile DetachOutcome outcome;
    private final boolean park;
    private final Object surface;

    public SurfaceDetachRequest(Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(obj, "surface");
        this.surface = obj;
        this.park = z;
        this.done = new CountDownLatch(1);
    }

    /* JADX INFO: renamed from: fpFetchPark, reason: from getter */
    public final boolean getPark() {
        return this.park;
    }

    public final Object getSurface() {
        return this.surface;
    }

    public final DetachOutcome getOutcome() {
        return this.outcome;
    }

    public final void complete(DetachOutcome result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.outcome == null) {
            this.outcome = result;
        }
        this.done.countDown();
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.SurfaceDetachRequest$await$1, reason: invalid class name */
    /* JADX INFO: compiled from: VideoSurfaceHandoff.kt */
    @Metadata(k = VideoDecoder.PAUSE_HELD_FRAMES, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m6invoke() {
            return Long.valueOf(System.nanoTime());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean await$default(SurfaceDetachRequest surfaceDetachRequest, long j, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = AnonymousClass1.INSTANCE;
        }
        return surfaceDetachRequest.await(j, function0, function1);
    }

    public final boolean await(long timeoutNanos, Function0<Boolean> workerAlive, Function0<Long> nanoTime) {
        Intrinsics.checkNotNullParameter(workerAlive, "workerAlive");
        Intrinsics.checkNotNullParameter(nanoTime, "nanoTime");
        long jLongValue = ((Number) nanoTime.invoke()).longValue() + timeoutNanos;
        boolean z = false;
        while (this.done.getCount() != 0 && ((Boolean) workerAlive.invoke()).booleanValue()) {
            try {
                long jLongValue2 = jLongValue - ((Number) nanoTime.invoke()).longValue();
                if (jLongValue2 <= 0) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    return false;
                }
                try {
                    if (this.done.await(Math.min(jLongValue2, 50000000L), TimeUnit.NANOSECONDS)) {
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        return true;
                    }
                } catch (InterruptedException unused) {
                    z = true;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return true;
    }

    /* JADX INFO: compiled from: VideoSurfaceHandoff.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/media/SurfaceDetachRequest$Companion;", "", "<init>", "()V", "POLL_NANOS", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
