package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: UsbReadQueuePolicy.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\u0010J4\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbReadQueuePolicy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "queueCeiling", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "successfulLimit", "queue", "Lcom/shilapi/xcertplay/transport/UsbReadQueueResult;", "buffer", "Ljava/nio/ByteBuffer;", "checkOpen", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "submit", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "submitUnchanged", "position", "size", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsbReadQueuePolicy {
    private static final int COMPATIBILITY_BYTES = 16384;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.UsbReadQueuePolicy.Companion INSTANCE = new com.shilapi.xcertplay.transport.UsbReadQueuePolicy.Companion(null);
    private static final int MIN_COMPATIBILITY_BYTES = 2048;
    private final java.lang.Integer queueCeiling;
    private java.lang.Integer successfulLimit;

    /* JADX WARN: Illegal instructions before constructor call */
    public UsbReadQueuePolicy() {
        java.lang.Integer num = null;
        this(num, 1, num);
    }

    public UsbReadQueuePolicy(java.lang.Integer num) {
        this.queueCeiling = num;
    }

    public /* synthetic */ UsbReadQueuePolicy(java.lang.Integer num, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num);
    }

    public final com.shilapi.xcertplay.transport.UsbReadQueueResult queue(java.nio.ByteBuffer buffer, kotlin.jvm.functions.Function0<kotlin.Unit> checkOpen, kotlin.jvm.functions.Function1<? super java.nio.ByteBuffer, java.lang.Boolean> submit) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(checkOpen, "checkOpen");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(submit, "submit");
        if (!buffer.isDirect() || buffer.isReadOnly()) {
            throw new java.lang.IllegalArgumentException("USB read requires a writable direct buffer".toString());
        }
        checkOpen.invoke();
        int iPosition = buffer.position();
        int iLimit = buffer.limit();
        int iRemaining = buffer.remaining();
        java.lang.Integer num = this.successfulLimit;
        int iIntValue = num != null ? num.intValue() : iRemaining;
        java.lang.Integer num2 = this.queueCeiling;
        int iMin = java.lang.Math.min(iRemaining, java.lang.Math.min(iIntValue, num2 != null ? num2.intValue() : iRemaining));
        buffer.limit(iPosition + iMin);
        if (fpOpSubmitUnchanged(buffer, iPosition, iMin, submit)) {
            return new com.shilapi.xcertplay.transport.UsbReadQueueResult(true, iMin, null, 4, null);
        }
        if (iRemaining <= 16384 || iMin <= 2048) {
            buffer.limit(iLimit);
            return new com.shilapi.xcertplay.transport.UsbReadQueueResult(false, iMin, null, 4, null);
        }
        int i = iMin;
        for (int iMax = iMin <= 16384 ? java.lang.Math.max(2048, iMin / 2) : 16384; iMax >= 2048; iMax /= 2) {
            checkOpen.invoke();
            buffer.limit(iPosition + iMax);
            if (fpOpSubmitUnchanged(buffer, iPosition, iMax, submit)) {
                this.successfulLimit = java.lang.Integer.valueOf(iMax);
                return new com.shilapi.xcertplay.transport.UsbReadQueueResult(true, iMin, java.lang.Integer.valueOf(iMax));
            }
            i = iMax;
        }
        buffer.limit(iLimit);
        return new com.shilapi.xcertplay.transport.UsbReadQueueResult(false, iMin, java.lang.Integer.valueOf(i));
    }

    private final boolean fpOpSubmitUnchanged(java.nio.ByteBuffer byteBuffer, int i, int i2, kotlin.jvm.functions.Function1<? super java.nio.ByteBuffer, java.lang.Boolean> function1) {
        if (((java.lang.Boolean) function1.invoke(byteBuffer)).booleanValue()) {
            return true;
        }
        if (byteBuffer.position() == i && byteBuffer.limit() == i + i2) {
            return false;
        }
        throw new java.lang.IllegalStateException("Rejected USB queue changed its buffer state".toString());
    }

    /* JADX INFO: compiled from: UsbReadQueuePolicy.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbReadQueuePolicy$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "COMPATIBILITY_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MIN_COMPATIBILITY_BYTES", "forCurrentPlatform", "Lcom/shilapi/xcertplay/transport/UsbReadQueuePolicy;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.transport.UsbReadQueuePolicy fpForActivePlatform() {
            int i = android.os.Build.VERSION.SDK_INT;
            return new com.shilapi.xcertplay.transport.UsbReadQueuePolicy((26 > i || i >= 28) ? null : 16384);
        }
    }
}
