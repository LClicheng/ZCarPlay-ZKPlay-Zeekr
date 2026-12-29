package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlaySpeechState.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\f\u001a\u00020\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\bR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlaySpeechState;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "now", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function0;)V", "speaking", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "recognizingInTurn", "lastSiriRequest", "Ljava/lang/Long;", "observe", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "params", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "siriRequested", "usesMediaOutput", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlaySpeechState {
    private static final com.shilapi.xcertplay.airplay.CarPlaySpeechState.Companion Companion = new com.shilapi.xcertplay.airplay.CarPlaySpeechState.Companion(null);

    @java.lang.Deprecated
    public static final long SIRI_REQUEST_NANOS = 5000000000L;
    private java.lang.Long lastSiriRequest;
    private final kotlin.jvm.functions.Function0<java.lang.Long> now;
    private boolean recognizingInTurn;
    private boolean speaking;

    /* JADX WARN: Illegal instructions before constructor call */
    public CarPlaySpeechState() {
        kotlin.jvm.functions.Function0 function0 = null;
        this(function0, 1, function0);
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.airplay.CarPlaySpeechState$1, reason: invalid class name */
    /* JADX INFO: compiled from: CarPlaySpeechState.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.airplay.CarPlaySpeechState.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.airplay.CarPlaySpeechState.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m488invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public CarPlaySpeechState(kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "now");
        this.now = function0;
    }

    public /* synthetic */ CarPlaySpeechState(com.shilapi.xcertplay.airplay.CarPlaySpeechState.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? com.shilapi.xcertplay.airplay.CarPlaySpeechState.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final synchronized void observe(java.util.Map<java.lang.String, ? extends java.lang.Object> params) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
        java.lang.Object obj = params.get("appStates");
        java.util.List list = obj instanceof java.util.List ? (java.util.List) obj : null;
        if (list == null) {
            return;
        }
        for (java.lang.Object obj2 : list) {
            java.util.Map map = obj2 instanceof java.util.Map ? (java.util.Map) obj2 : null;
            if (map != null) {
                java.lang.Object obj3 = map.get("appStateID");
                java.lang.Number number = obj3 instanceof java.lang.Number ? (java.lang.Number) obj3 : null;
                if (number != null && number.longValue() == 1) {
                    java.lang.Object obj4 = map.get("speechMode");
                    java.lang.Number number2 = obj4 instanceof java.lang.Number ? (java.lang.Number) obj4 : null;
                    java.lang.Long lValueOf = number2 != null ? java.lang.Long.valueOf(number2.longValue()) : null;
                    if (lValueOf != null && lValueOf.longValue() == -1) {
                        this.speaking = false;
                        this.recognizingInTurn = false;
                    } else if (lValueOf != null && lValueOf.longValue() == 1) {
                        this.speaking = true;
                    } else if (lValueOf != null && lValueOf.longValue() == 2) {
                        this.speaking = false;
                        this.recognizingInTurn = true;
                    }
                }
            }
        }
    }

    public final synchronized void fpOpSiriRequested() {
        this.lastSiriRequest = (java.lang.Long) this.now.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    public final synchronized boolean fpUsesMediaOut() {
        boolean z;
        java.lang.Long l = this.lastSiriRequest;
        if (l != null) {
            long jLongValue = ((java.lang.Number) this.now.invoke()).longValue() - l.longValue();
            if (0 > jLongValue || jLongValue >= 5000000001L) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        return (!this.speaking || this.recognizingInTurn || z) ? false : true;
    }

    /* JADX INFO: compiled from: CarPlaySpeechState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlaySpeechState$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "SIRI_REQUEST_NANOS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
