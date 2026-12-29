package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiDeviceScanner.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "InvalidCandidateAddress", "Transport", "UnexpectedResponseLength", "InvalidDeviceVersion", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError$InvalidCandidateAddress;", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError$InvalidDeviceVersion;", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError$Transport;", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError$UnexpectedResponseLength;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MfiDiscoveryError {
    public /* synthetic */ MfiDiscoveryError(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: MfiDeviceScanner.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError$InvalidCandidateAddress;", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;", "actual", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "getActual", "()I", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InvalidCandidateAddress extends com.shilapi.xcertplay.mfi.MfiDiscoveryError {
        private final int actual;

        public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidCandidateAddress copy$default(com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidCandidateAddress invalidCandidateAddress, int i, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = invalidCandidateAddress.actual;
            }
            return invalidCandidateAddress.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getActual() {
            return this.actual;
        }

        public final com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidCandidateAddress copy(int actual) {
            return new com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidCandidateAddress(actual);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidCandidateAddress) && this.actual == ((com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidCandidateAddress) other).actual;
        }

        public int hashCode() {
            return java.lang.Integer.hashCode(this.actual);
        }

        public java.lang.String toString() {
            return "InvalidCandidateAddress(actual=" + this.actual + ")";
        }

        public InvalidCandidateAddress(int i) {
            super(null);
            this.actual = i;
        }

        public final int fpFetchActual() {
            return this.actual;
        }
    }

    private MfiDiscoveryError() {
    }

    /* JADX INFO: compiled from: MfiDeviceScanner.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError$Transport;", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;", "cause", "Lcom/shilapi/xcertplay/transport/I2cTransportException;", "<init>", "(Lcom/shilapi/xcertplay/transport/I2cTransportException;)V", "getCause", "()Lcom/shilapi/xcertplay/transport/I2cTransportException;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Transport extends com.shilapi.xcertplay.mfi.MfiDiscoveryError {
        private final com.shilapi.xcertplay.transport.I2cTransportException cause;

        public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiDiscoveryError.Transport copy$default(com.shilapi.xcertplay.mfi.MfiDiscoveryError.Transport transport, com.shilapi.xcertplay.transport.I2cTransportException i2cTransportException, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                i2cTransportException = transport.cause;
            }
            return transport.copy(i2cTransportException);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.transport.I2cTransportException getCause() {
            return this.cause;
        }

        public final com.shilapi.xcertplay.mfi.MfiDiscoveryError.Transport copy(com.shilapi.xcertplay.transport.I2cTransportException cause) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cause, "cause");
            return new com.shilapi.xcertplay.mfi.MfiDiscoveryError.Transport(cause);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.mfi.MfiDiscoveryError.Transport) && kotlin.jvm.internal.Intrinsics.areEqual(this.cause, ((com.shilapi.xcertplay.mfi.MfiDiscoveryError.Transport) other).cause);
        }

        public int hashCode() {
            return this.cause.hashCode();
        }

        public java.lang.String toString() {
            return "Transport(cause=" + this.cause + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Transport(com.shilapi.xcertplay.transport.I2cTransportException i2cTransportException) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(i2cTransportException, "cause");
            this.cause = i2cTransportException;
        }

        public final com.shilapi.xcertplay.transport.I2cTransportException getCause() {
            return this.cause;
        }
    }

    /* JADX INFO: compiled from: MfiDeviceScanner.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError$UnexpectedResponseLength;", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;", "expected", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "actual", "<init>", "(II)V", "getExpected", "()I", "getActual", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UnexpectedResponseLength extends com.shilapi.xcertplay.mfi.MfiDiscoveryError {
        private final int actual;
        private final int expected;

        public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiDiscoveryError.UnexpectedResponseLength copy$default(com.shilapi.xcertplay.mfi.MfiDiscoveryError.UnexpectedResponseLength unexpectedResponseLength, int i, int i2, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                i = unexpectedResponseLength.expected;
            }
            if ((i3 & 2) != 0) {
                i2 = unexpectedResponseLength.actual;
            }
            return unexpectedResponseLength.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getExpected() {
            return this.expected;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getActual() {
            return this.actual;
        }

        public final com.shilapi.xcertplay.mfi.MfiDiscoveryError.UnexpectedResponseLength copy(int expected, int actual) {
            return new com.shilapi.xcertplay.mfi.MfiDiscoveryError.UnexpectedResponseLength(expected, actual);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.mfi.MfiDiscoveryError.UnexpectedResponseLength)) {
                return false;
            }
            com.shilapi.xcertplay.mfi.MfiDiscoveryError.UnexpectedResponseLength unexpectedResponseLength = (com.shilapi.xcertplay.mfi.MfiDiscoveryError.UnexpectedResponseLength) other;
            return this.expected == unexpectedResponseLength.expected && this.actual == unexpectedResponseLength.actual;
        }

        public int hashCode() {
            return (java.lang.Integer.hashCode(this.expected) * 31) + java.lang.Integer.hashCode(this.actual);
        }

        public java.lang.String toString() {
            return "UnexpectedResponseLength(expected=" + this.expected + ", actual=" + this.actual + ")";
        }

        public UnexpectedResponseLength(int i, int i2) {
            super(null);
            this.expected = i;
            this.actual = i2;
        }

        public final int fpFetchActual() {
            return this.actual;
        }

        public final int fpFetchExpected() {
            return this.expected;
        }
    }

    /* JADX INFO: compiled from: MfiDeviceScanner.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError$InvalidDeviceVersion;", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;", "actual", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "getActual", "()I", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InvalidDeviceVersion extends com.shilapi.xcertplay.mfi.MfiDiscoveryError {
        private final int actual;

        public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidDeviceVersion copy$default(com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidDeviceVersion invalidDeviceVersion, int i, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = invalidDeviceVersion.actual;
            }
            return invalidDeviceVersion.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getActual() {
            return this.actual;
        }

        public final com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidDeviceVersion copy(int actual) {
            return new com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidDeviceVersion(actual);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidDeviceVersion) && this.actual == ((com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidDeviceVersion) other).actual;
        }

        public int hashCode() {
            return java.lang.Integer.hashCode(this.actual);
        }

        public java.lang.String toString() {
            return "InvalidDeviceVersion(actual=" + this.actual + ")";
        }

        public InvalidDeviceVersion(int i) {
            super(null);
            this.actual = i;
        }

        public final int fpFetchActual() {
            return this.actual;
        }
    }
}
