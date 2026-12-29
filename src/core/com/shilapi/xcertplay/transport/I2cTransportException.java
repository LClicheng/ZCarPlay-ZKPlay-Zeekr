package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: I2cTransport.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/transport/I2cTransportException;", "Ljava/io/IOException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "InvalidRequest", "DeviceUnavailable", "PermissionDenied", "TimedOut", "Nack", "Protocol", "Lcom/shilapi/xcertplay/transport/I2cTransportException$DeviceUnavailable;", "Lcom/shilapi/xcertplay/transport/I2cTransportException$InvalidRequest;", "Lcom/shilapi/xcertplay/transport/I2cTransportException$Nack;", "Lcom/shilapi/xcertplay/transport/I2cTransportException$PermissionDenied;", "Lcom/shilapi/xcertplay/transport/I2cTransportException$Protocol;", "Lcom/shilapi/xcertplay/transport/I2cTransportException$TimedOut;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class I2cTransportException extends java.io.IOException {
    public /* synthetic */ I2cTransportException(java.lang.String str, java.lang.Throwable th, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    /* JADX INFO: compiled from: I2cTransport.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/transport/I2cTransportException$InvalidRequest;", "Lcom/shilapi/xcertplay/transport/I2cTransportException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidRequest extends com.shilapi.xcertplay.transport.I2cTransportException {
        /* JADX WARN: Illegal instructions before constructor call */
        public InvalidRequest(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
            java.lang.Throwable th = null;
            super(str, th, 2, th);
        }
    }

    private I2cTransportException(java.lang.String str, java.lang.Throwable th) {
        super(str, th);
    }

    public /* synthetic */ I2cTransportException(java.lang.String str, java.lang.Throwable th, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, null);
    }

    /* JADX INFO: compiled from: I2cTransport.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/I2cTransportException$DeviceUnavailable;", "Lcom/shilapi/xcertplay/transport/I2cTransportException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeviceUnavailable extends com.shilapi.xcertplay.transport.I2cTransportException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeviceUnavailable(java.lang.String str, java.lang.Throwable th) {
            super(str, th, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        }

        public /* synthetic */ DeviceUnavailable(java.lang.String str, java.lang.Throwable th, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: I2cTransport.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/transport/I2cTransportException$PermissionDenied;", "Lcom/shilapi/xcertplay/transport/I2cTransportException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PermissionDenied extends com.shilapi.xcertplay.transport.I2cTransportException {
        /* JADX WARN: Illegal instructions before constructor call */
        public PermissionDenied(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
            java.lang.Throwable th = null;
            super(str, th, 2, th);
        }
    }

    /* JADX INFO: compiled from: I2cTransport.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/I2cTransportException$TimedOut;", "Lcom/shilapi/xcertplay/transport/I2cTransportException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TimedOut extends com.shilapi.xcertplay.transport.I2cTransportException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimedOut(java.lang.String str, java.lang.Throwable th) {
            super(str, th, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        }

        public /* synthetic */ TimedOut(java.lang.String str, java.lang.Throwable th, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: I2cTransport.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/transport/I2cTransportException$Nack;", "Lcom/shilapi/xcertplay/transport/I2cTransportException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Nack extends com.shilapi.xcertplay.transport.I2cTransportException {
        /* JADX WARN: Illegal instructions before constructor call */
        public Nack(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
            java.lang.Throwable th = null;
            super(str, th, 2, th);
        }
    }

    /* JADX INFO: compiled from: I2cTransport.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/I2cTransportException$Protocol;", "Lcom/shilapi/xcertplay/transport/I2cTransportException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Protocol extends com.shilapi.xcertplay.transport.I2cTransportException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Protocol(java.lang.String str, java.lang.Throwable th) {
            super(str, th, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        }

        public /* synthetic */ Protocol(java.lang.String str, java.lang.Throwable th, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : th);
        }
    }
}
