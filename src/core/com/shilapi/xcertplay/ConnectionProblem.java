package com.shilapi.xcertplay;

/* JADX INFO: compiled from: LastConnectionProblem.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\b\t\nJ\b\u0010\u0002\u001a\u00020\u0003H\u0017R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/ConnectionProblem;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "line", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getToken", "()Ljava/lang/String;", "Cause", "Startup", "UsbNotListed", "Lcom/shilapi/xcertplay/ConnectionProblem$Cause;", "Lcom/shilapi/xcertplay/ConnectionProblem$Startup;", "Lcom/shilapi/xcertplay/ConnectionProblem$UsbNotListed;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ConnectionProblem {

    /* JADX INFO: compiled from: LastConnectionProblem.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.network.WirelessStartupFailure.values().length];
            try {
                iArr[com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_NOT_READY.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_CONFIGURATION.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.WirelessStartupFailure.FIRST_TCP_TIMEOUT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.WirelessStartupFailure.WIFI_DIRECT_BESIDE_HOTSPOT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.WirelessStartupFailure.BLUETOOTH_UNUSABLE.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: LastConnectionProblem.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/ConnectionProblem$Cause;", "Lcom/shilapi/xcertplay/ConnectionProblem;", "cause", "Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;", "<init>", "(Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;)V", "getCause", "()Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Cause implements com.shilapi.xcertplay.ConnectionProblem {
        private final com.shilapi.xcertplay.orchestration.ConnectionFailureCause cause;

        public static /* synthetic */ com.shilapi.xcertplay.ConnectionProblem.Cause copy$default(com.shilapi.xcertplay.ConnectionProblem.Cause cause, com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                connectionFailureCause = cause.cause;
            }
            return cause.copy(connectionFailureCause);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.orchestration.ConnectionFailureCause getCause() {
            return this.cause;
        }

        public final com.shilapi.xcertplay.ConnectionProblem.Cause copy(com.shilapi.xcertplay.orchestration.ConnectionFailureCause cause) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cause, "cause");
            return new com.shilapi.xcertplay.ConnectionProblem.Cause(cause);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.ConnectionProblem.Cause) && this.cause == ((com.shilapi.xcertplay.ConnectionProblem.Cause) other).cause;
        }

        public int hashCode() {
            return this.cause.hashCode();
        }

        public java.lang.String toString() {
            return "Cause(cause=" + this.cause + ")";
        }

        public Cause(com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectionFailureCause, "cause");
            this.cause = connectionFailureCause;
        }

        public final com.shilapi.xcertplay.orchestration.ConnectionFailureCause getCause() {
            return this.cause;
        }

        @Override // com.shilapi.xcertplay.ConnectionProblem
        public java.lang.String getToken() {
            return super.getToken();
        }

        @Override // com.shilapi.xcertplay.ConnectionProblem
        public int line() {
            return super.line();
        }
    }

    /* JADX INFO: compiled from: LastConnectionProblem.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/ConnectionProblem$Startup;", "Lcom/shilapi/xcertplay/ConnectionProblem;", "failure", "Lcom/shilapi/xcertplay/network/WirelessStartupFailure;", "<init>", "(Lcom/shilapi/xcertplay/network/WirelessStartupFailure;)V", "getFailure", "()Lcom/shilapi/xcertplay/network/WirelessStartupFailure;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Startup implements com.shilapi.xcertplay.ConnectionProblem {
        private final com.shilapi.xcertplay.network.WirelessStartupFailure failure;

        public static /* synthetic */ com.shilapi.xcertplay.ConnectionProblem.Startup copy$default(com.shilapi.xcertplay.ConnectionProblem.Startup startup, com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                wirelessStartupFailure = startup.failure;
            }
            return startup.copy(wirelessStartupFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.network.WirelessStartupFailure getFailure() {
            return this.failure;
        }

        public final com.shilapi.xcertplay.ConnectionProblem.Startup copy(com.shilapi.xcertplay.network.WirelessStartupFailure failure) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(failure, "failure");
            return new com.shilapi.xcertplay.ConnectionProblem.Startup(failure);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.ConnectionProblem.Startup) && this.failure == ((com.shilapi.xcertplay.ConnectionProblem.Startup) other).failure;
        }

        public int hashCode() {
            return this.failure.hashCode();
        }

        public java.lang.String toString() {
            return "Startup(failure=" + this.failure + ")";
        }

        public Startup(com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wirelessStartupFailure, "failure");
            this.failure = wirelessStartupFailure;
        }

        public final com.shilapi.xcertplay.network.WirelessStartupFailure fpFetchFailure() {
            return this.failure;
        }

        @Override // com.shilapi.xcertplay.ConnectionProblem
        public java.lang.String getToken() {
            return super.getToken();
        }

        @Override // com.shilapi.xcertplay.ConnectionProblem
        public int line() {
            return super.line();
        }
    }

    /* JADX INFO: compiled from: LastConnectionProblem.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/ConnectionProblem$UsbNotListed;", "Lcom/shilapi/xcertplay/ConnectionProblem;", "otherDevice", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Z)V", "getOtherDevice", "()Z", "component1", "copy", "equals", "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UsbNotListed implements com.shilapi.xcertplay.ConnectionProblem {
        private final boolean otherDevice;

        public static /* synthetic */ com.shilapi.xcertplay.ConnectionProblem.UsbNotListed copy$default(com.shilapi.xcertplay.ConnectionProblem.UsbNotListed usbNotListed, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                z = usbNotListed.otherDevice;
            }
            return usbNotListed.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOtherDevice() {
            return this.otherDevice;
        }

        public final com.shilapi.xcertplay.ConnectionProblem.UsbNotListed copy(boolean otherDevice) {
            return new com.shilapi.xcertplay.ConnectionProblem.UsbNotListed(otherDevice);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.ConnectionProblem.UsbNotListed) && this.otherDevice == ((com.shilapi.xcertplay.ConnectionProblem.UsbNotListed) other).otherDevice;
        }

        public int hashCode() {
            return java.lang.Boolean.hashCode(this.otherDevice);
        }

        public java.lang.String toString() {
            return "UsbNotListed(otherDevice=" + this.otherDevice + ")";
        }

        public UsbNotListed(boolean z) {
            this.otherDevice = z;
        }

        public final boolean fpFetchOtherNode() {
            return this.otherDevice;
        }

        @Override // com.shilapi.xcertplay.ConnectionProblem
        public java.lang.String getToken() {
            return super.getToken();
        }

        @Override // com.shilapi.xcertplay.ConnectionProblem
        public int line() {
            return super.line();
        }
    }

    /* JADX INFO: compiled from: LastConnectionProblem.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static int line(com.shilapi.xcertplay.ConnectionProblem connectionProblem) {
            return com.shilapi.xcertplay.ConnectionProblem.super.line();
        }

        @java.lang.Deprecated
        public static java.lang.String getToken(com.shilapi.xcertplay.ConnectionProblem connectionProblem) {
            return com.shilapi.xcertplay.ConnectionProblem.super.getToken();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    default int line() throws kotlin.NoWhenBranchMatchedException {
        if (this instanceof com.shilapi.xcertplay.ConnectionProblem.Cause) {
            return com.shilapi.xcertplay.ConnectionFailureGuidance.INSTANCE.stage(((com.shilapi.xcertplay.ConnectionProblem.Cause) this).getCause());
        }
        if (!(this instanceof com.shilapi.xcertplay.ConnectionProblem.Startup)) {
            if (this instanceof com.shilapi.xcertplay.ConnectionProblem.UsbNotListed) {
                return ((com.shilapi.xcertplay.ConnectionProblem.UsbNotListed) this).fpFetchOtherNode() ? com.shilapi.xcertplay.host.R.string.car_sees_usb_device_not_iphone : com.shilapi.xcertplay.host.R.string.car_sees_no_usb_device;
            }
            throw new kotlin.NoWhenBranchMatchedException();
        }
        int i = com.shilapi.xcertplay.ConnectionProblem.WhenMappings.$EnumSwitchMapping$0[((com.shilapi.xcertplay.ConnectionProblem.Startup) this).fpFetchFailure().ordinal()];
        if (i == 1 || i == 2) {
            return com.shilapi.xcertplay.host.R.string.hotspot_network_not_ready;
        }
        if (i == 3) {
            return com.shilapi.xcertplay.host.R.string.first_tcp_timeout;
        }
        if (i == 4) {
            return com.shilapi.xcertplay.host.R.string.wifi_direct_refused_beside_hotspot;
        }
        if (i != 5) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return com.shilapi.xcertplay.host.R.string.connection_help_bluetooth_unusable;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    default java.lang.String getToken() throws kotlin.NoWhenBranchMatchedException {
        if (this instanceof com.shilapi.xcertplay.ConnectionProblem.Cause) {
            return "cause:" + ((com.shilapi.xcertplay.ConnectionProblem.Cause) this).getCause().name();
        }
        if (!(this instanceof com.shilapi.xcertplay.ConnectionProblem.Startup)) {
            if (this instanceof com.shilapi.xcertplay.ConnectionProblem.UsbNotListed) {
                return ((com.shilapi.xcertplay.ConnectionProblem.UsbNotListed) this).fpFetchOtherNode() ? "usb:other" : "usb:none";
            }
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return "startup:" + ((com.shilapi.xcertplay.ConnectionProblem.Startup) this).fpFetchFailure().name();
    }
}
