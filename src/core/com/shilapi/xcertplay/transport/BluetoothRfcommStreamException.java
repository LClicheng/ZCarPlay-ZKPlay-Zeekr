package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: BluetoothRfcommDuplexStream.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException;", "Ljava/io/IOException;", "operation", "Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException$Operation;", "reason", "Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException$Reason;", "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException$Operation;Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException$Reason;Ljava/lang/Throwable;)V", "getOperation", "()Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException$Operation;", "getReason", "()Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException$Reason;", "Operation", "Reason", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BluetoothRfcommStreamException extends java.io.IOException {
    private final com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation operation;
    private final com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason reason;

    /* JADX INFO: compiled from: BluetoothRfcommDuplexStream.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException$Operation;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "INPUT_STREAM", "OUTPUT_STREAM", "READ", "WRITE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Operation {
        INPUT_STREAM,
        OUTPUT_STREAM,
        READ,
        WRITE;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BluetoothRfcommDuplexStream.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException$Reason;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "STREAM_UNAVAILABLE", "STREAM_ACCESS_FAILED", "READ_FAILED", "WRITE_FAILED", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Reason {
        STREAM_UNAVAILABLE,
        STREAM_ACCESS_FAILED,
        READ_FAILED,
        WRITE_FAILED;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ BluetoothRfcommStreamException(com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation operation, com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason reason, java.lang.Throwable th, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(operation, reason, (i & 4) != 0 ? null : th);
    }

    /* JADX INFO: renamed from: fpFetchOperation, reason: from getter */
    public final com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation getOperation() {
        return this.operation;
    }

    public final com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason getReason() {
        return this.reason;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BluetoothRfcommStreamException(com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation operation, com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason reason, java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(operation, "operation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
        java.lang.String lowerCase = operation.name().toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        java.lang.String lowerCase2 = reason.name().toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        super("Bluetooth RFCOMM " + lowerCase + " failed: " + lowerCase2, th);
        this.operation = operation;
        this.reason = reason;
    }
}
