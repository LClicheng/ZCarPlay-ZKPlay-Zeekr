package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownPairingClient.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairingException;", "Ljava/io/IOException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "Cancelled", "TimedOut", "UserDeniedPairing", "PasswordProtected", "RemoteError", "InvalidResponse", "Lcom/shilapi/xcertplay/transport/LockdownPairingException$Cancelled;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException$InvalidResponse;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException$PasswordProtected;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException$RemoteError;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException$TimedOut;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException$UserDeniedPairing;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LockdownPairingException extends java.io.IOException {
    public /* synthetic */ LockdownPairingException(java.lang.String str, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: LockdownPairingClient.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairingException$Cancelled;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Cancelled extends com.shilapi.xcertplay.transport.LockdownPairingException {
        public static final com.shilapi.xcertplay.transport.LockdownPairingException.Cancelled INSTANCE = new com.shilapi.xcertplay.transport.LockdownPairingException.Cancelled();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.LockdownPairingException.Cancelled)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 873554835;
        }

        @Override // java.lang.Throwable
        public java.lang.String toString() {
            return "Cancelled";
        }

        private Cancelled() {
            super("Lockdown pairing was cancelled", null);
        }
    }

    private LockdownPairingException(java.lang.String str) {
        super(str);
    }

    /* JADX INFO: compiled from: LockdownPairingClient.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairingException$TimedOut;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TimedOut extends com.shilapi.xcertplay.transport.LockdownPairingException {
        public static final com.shilapi.xcertplay.transport.LockdownPairingException.TimedOut INSTANCE = new com.shilapi.xcertplay.transport.LockdownPairingException.TimedOut();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.LockdownPairingException.TimedOut)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1925560811;
        }

        @Override // java.lang.Throwable
        public java.lang.String toString() {
            return "TimedOut";
        }

        private TimedOut() {
            super("Lockdown pairing timed out", null);
        }
    }

    /* JADX INFO: compiled from: LockdownPairingClient.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairingException$UserDeniedPairing;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UserDeniedPairing extends com.shilapi.xcertplay.transport.LockdownPairingException {
        public static final com.shilapi.xcertplay.transport.LockdownPairingException.UserDeniedPairing INSTANCE = new com.shilapi.xcertplay.transport.LockdownPairingException.UserDeniedPairing();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.LockdownPairingException.UserDeniedPairing)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 715445476;
        }

        @Override // java.lang.Throwable
        public java.lang.String toString() {
            return "UserDeniedPairing";
        }

        private UserDeniedPairing() {
            super("The user denied Lockdown pairing", null);
        }
    }

    /* JADX INFO: compiled from: LockdownPairingClient.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairingException$PasswordProtected;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PasswordProtected extends com.shilapi.xcertplay.transport.LockdownPairingException {
        public static final com.shilapi.xcertplay.transport.LockdownPairingException.PasswordProtected INSTANCE = new com.shilapi.xcertplay.transport.LockdownPairingException.PasswordProtected();

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.LockdownPairingException.PasswordProtected)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -220239979;
        }

        @Override // java.lang.Throwable
        public java.lang.String toString() {
            return "PasswordProtected";
        }

        private PasswordProtected() {
            super("The iPhone is password protected", null);
        }
    }

    /* JADX INFO: compiled from: LockdownPairingClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairingException$RemoteError;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException;", "code", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RemoteError extends com.shilapi.xcertplay.transport.LockdownPairingException {
        private final java.lang.String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemoteError(java.lang.String str) {
            super("Lockdown pairing failed: " + str, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "code");
            this.code = str;
        }

        public final java.lang.String getCode() {
            return this.code;
        }
    }

    /* JADX INFO: compiled from: LockdownPairingClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairingException$InvalidResponse;", "Lcom/shilapi/xcertplay/transport/LockdownPairingException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidResponse extends com.shilapi.xcertplay.transport.LockdownPairingException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidResponse(java.lang.String str) {
            super("Invalid Lockdown pairing response: " + str, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        }
    }
}
