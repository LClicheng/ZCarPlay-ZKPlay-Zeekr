package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayMediaBridge.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u0010R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/MediaCommandGate;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "now", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function0;)V", "last", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastInput", "at", "accept", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", "playing", "forgetFailedSend", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaCommandGate {
    private long at;
    private int last;
    private int lastInput;
    private final kotlin.jvm.functions.Function0<java.lang.Long> now;

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaCommandGate() {
        kotlin.jvm.functions.Function0 function0 = null;
        this(function0, 1, function0);
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.MediaCommandGate$1, reason: invalid class name */
    /* JADX INFO: compiled from: CarPlayMediaBridge.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.MediaCommandGate.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.MediaCommandGate.AnonymousClass1();

        AnonymousClass1() {
            super(0, android.os.SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m446invoke() {
            return java.lang.Long.valueOf(android.os.SystemClock.elapsedRealtime());
        }
    }

    public MediaCommandGate(kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "now");
        this.now = function0;
        this.last = -1;
        this.lastInput = -1;
        this.at = Long.MIN_VALUE;
    }

    public /* synthetic */ MediaCommandGate(com.shilapi.xcertplay.MediaCommandGate.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? com.shilapi.xcertplay.MediaCommandGate.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final boolean accept(int index, boolean playing) {
        int i;
        if (index == 3) {
            i = playing ? 2 : 1;
        } else {
            i = index;
        }
        long jLongValue = ((java.lang.Number) this.now.invoke()).longValue();
        boolean z = i == 1 || i == 2;
        int i2 = this.last;
        boolean z2 = i2 == 1 || i2 == 2;
        if (i == i2 || (z && z2 && (index == 3 || this.lastInput == 3))) {
            long j = jLongValue - this.at;
            if (0 <= j && j < 300) {
                return false;
            }
        }
        this.last = i;
        this.lastInput = index;
        this.at = jLongValue;
        return true;
    }

    public final void fpEvictFailedTransmit() {
        this.last = -1;
        this.lastInput = -1;
        this.at = Long.MIN_VALUE;
    }
}
