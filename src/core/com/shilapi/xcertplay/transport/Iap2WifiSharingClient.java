package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JZ\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00140\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/iap2/session/Iap2Session;", "mfi", "Lcom/shilapi/xcertplay/mfi/Iap2MfiAuthenticationClient;", "<init>", "(Lcom/shilapi/xcertplay/iap2/session/Iap2Session;Lcom/shilapi/xcertplay/mfi/Iap2MfiAuthenticationClient;)V", "query", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "identification", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "bluetoothMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isCancelled", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onAwaitingUserApproval", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onProgress", "Lkotlin/Function1;", "Outcome", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2WifiSharingClient {
    private static final java.lang.String ADAPTER_ADDRESS_PLACEHOLDER = "02:00:00:00:00:00";
    private static final java.lang.String DEFAULT_BT_MAC = "02:00:00:00:00:00";
    public static final long DEFAULT_QUERY_TIMEOUT_MILLIS = 30000;
    public static final java.lang.String IAP2_IPHONE_UUID = "00000000-deca-fade-deca-deafdecacafe";
    private static final long IDENTIFICATION_TIMEOUT_MILLIS = 10000;
    private static final long MAX_QUERY_TIMEOUT_MILLIS = 120000;
    private static final long NANOS_PER_MILLISECOND = 1000000;
    private static final long POLL_SLICE_MILLIS = 250;
    public static final int REQUEST_WIFI_INFORMATION = 22272;
    private static final long RFCOMM_CONNECT_TIMEOUT_MILLIS = 15000;
    public static final int WIFI_INFORMATION = 22273;
    private final com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient mfi;
    private final com.shilapi.xcertplay.iap2.session.Iap2Session session;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion INSTANCE = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion(null);
    private static final kotlin.text.Regex BLUETOOTH_ADDRESS = new kotlin.text.Regex("^[0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){5}$");

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean query$lambda$0() {
        return false;
    }

    public Iap2WifiSharingClient(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session, com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient iap2MfiAuthenticationClient) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2MfiAuthenticationClient, "mfi");
        this.session = iap2Session;
        this.mfi = iap2MfiAuthenticationClient;
    }

    /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Received", "UnsupportedByPhoneOrCertificate", "DeclinedByUser", "PhoneNotOnWifi", "BluetoothPermissionMissing", "BluetoothUnavailable", "NoPairedIphone", "Cancelled", "TimedOut", "Unavailable", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$BluetoothPermissionMissing;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$BluetoothUnavailable;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$Cancelled;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$DeclinedByUser;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$NoPairedIphone;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$PhoneNotOnWifi;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$Received;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$TimedOut;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$Unavailable;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$UnsupportedByPhoneOrCertificate;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Outcome {
        public /* synthetic */ Outcome(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Outcome() {
        }

        /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
        @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$Received;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "security", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;)V", "getSsid", "()Ljava/lang/String;", "getPassphrase", "getSecurity", "()Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Received extends com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome {
            private final java.lang.String passphrase;
            private final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity security;
            private final java.lang.String ssid;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received copy$default(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received received, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = received.ssid;
                }
                if ((i & 2) != 0) {
                    str2 = received.passphrase;
                }
                if ((i & 4) != 0) {
                    manualHotspotSecurity = received.security;
                }
                return received.copy(str, str2, manualHotspotSecurity);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getSsid() {
                return this.ssid;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final java.lang.String getPassphrase() {
                return this.passphrase;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity getSecurity() {
                return this.security;
            }

            public final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received copy(java.lang.String ssid, java.lang.String passphrase, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity security) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ssid, "ssid");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(passphrase, "passphrase");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(security, "security");
                return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received(ssid, passphrase, security);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received)) {
                    return false;
                }
                com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received received = (com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received) other;
                return kotlin.jvm.internal.Intrinsics.areEqual(this.ssid, received.ssid) && kotlin.jvm.internal.Intrinsics.areEqual(this.passphrase, received.passphrase) && this.security == received.security;
            }

            public int hashCode() {
                return (((this.ssid.hashCode() * 31) + this.passphrase.hashCode()) * 31) + this.security.hashCode();
            }

            public java.lang.String toString() {
                return "Received(ssid=" + this.ssid + ", passphrase=" + this.passphrase + ", security=" + this.security + ")";
            }

            public final java.lang.String getSsid() {
                return this.ssid;
            }

            public final java.lang.String getPassphrase() {
                return this.passphrase;
            }

            public final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity fpFetchSecurity() {
                return this.security;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Received(java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manualHotspotSecurity, "security");
                this.ssid = str;
                this.passphrase = str2;
                this.security = manualHotspotSecurity;
            }
        }

        /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$UnsupportedByPhoneOrCertificate;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnsupportedByPhoneOrCertificate extends com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome {
            public static final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.UnsupportedByPhoneOrCertificate INSTANCE = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.UnsupportedByPhoneOrCertificate();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.UnsupportedByPhoneOrCertificate)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1328782044;
            }

            public java.lang.String toString() {
                return "UnsupportedByPhoneOrCertificate";
            }

            private UnsupportedByPhoneOrCertificate() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$DeclinedByUser;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DeclinedByUser extends com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome {
            public static final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.DeclinedByUser INSTANCE = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.DeclinedByUser();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.DeclinedByUser)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1728523934;
            }

            public java.lang.String toString() {
                return "DeclinedByUser";
            }

            private DeclinedByUser() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$PhoneNotOnWifi;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PhoneNotOnWifi extends com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome {
            public static final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.PhoneNotOnWifi INSTANCE = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.PhoneNotOnWifi();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.PhoneNotOnWifi)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1747152007;
            }

            public java.lang.String toString() {
                return "PhoneNotOnWifi";
            }

            private PhoneNotOnWifi() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$BluetoothPermissionMissing;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class BluetoothPermissionMissing extends com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome {
            public static final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothPermissionMissing INSTANCE = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothPermissionMissing();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothPermissionMissing)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1588134249;
            }

            public java.lang.String toString() {
                return "BluetoothPermissionMissing";
            }

            private BluetoothPermissionMissing() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$BluetoothUnavailable;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class BluetoothUnavailable extends com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome {
            public static final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothUnavailable INSTANCE = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothUnavailable();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothUnavailable)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1123460528;
            }

            public java.lang.String toString() {
                return "BluetoothUnavailable";
            }

            private BluetoothUnavailable() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$NoPairedIphone;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NoPairedIphone extends com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome {
            public static final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.NoPairedIphone INSTANCE = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.NoPairedIphone();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.NoPairedIphone)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -279329427;
            }

            public java.lang.String toString() {
                return "NoPairedIphone";
            }

            private NoPairedIphone() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$Cancelled;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Cancelled extends com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome {
            public static final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled INSTANCE = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 761700483;
            }

            public java.lang.String toString() {
                return "Cancelled";
            }

            private Cancelled() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$TimedOut;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TimedOut extends com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome {
            public static final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.TimedOut INSTANCE = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.TimedOut();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.TimedOut)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -959337691;
            }

            public java.lang.String toString() {
                return "TimedOut";
            }

            private TimedOut() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome$Unavailable;", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "status", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "detail", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;)V", "getStatus", "()I", "getDetail", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Unavailable extends com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome {
            private final java.lang.String detail;
            private final int status;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable copy$default(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable unavailable, int i, java.lang.String str, int i2, java.lang.Object obj) {
                if ((i2 & 1) != 0) {
                    i = unavailable.status;
                }
                if ((i2 & 2) != 0) {
                    str = unavailable.detail;
                }
                return unavailable.copy(i, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getStatus() {
                return this.status;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final java.lang.String getDetail() {
                return this.detail;
            }

            public final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable copy(int status, java.lang.String detail) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(detail, "detail");
                return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(status, detail);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable)) {
                    return false;
                }
                com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable unavailable = (com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable) other;
                return this.status == unavailable.status && kotlin.jvm.internal.Intrinsics.areEqual(this.detail, unavailable.detail);
            }

            public int hashCode() {
                return (java.lang.Integer.hashCode(this.status) * 31) + this.detail.hashCode();
            }

            public java.lang.String toString() {
                return "Unavailable(status=" + this.status + ", detail=" + this.detail + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unavailable(int i, java.lang.String str) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "detail");
                this.status = i;
                this.detail = str;
            }

            public final java.lang.String getDetail() {
                return this.detail;
            }

            public final int getStatus() {
                return this.status;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome query$default(com.shilapi.xcertplay.transport.Iap2WifiSharingClient iap2WifiSharingClient, com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, java.lang.String str, long j, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, kotlin.jvm.functions.Function1 function2, int i, java.lang.Object obj) {
        java.lang.String bluetoothMac;
        if ((i & 2) != 0) {
            com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentificationFpFetchRadio = iap2IdentificationConfig.fpFetchRadio();
            bluetoothMac = iap2WirelessIdentificationFpFetchRadio != null ? iap2WirelessIdentificationFpFetchRadio.getBluetoothMac() : null;
        } else {
            bluetoothMac = str;
        }
        return iap2WifiSharingClient.query(iap2IdentificationConfig, bluetoothMac, (i & 4) != 0 ? 30000L : j, (i & 8) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.query$lambda$0());
            }
        } : function0, (i & 16) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return kotlin.Unit.INSTANCE;
            }
        } : function1, (i & 32) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.query$lambda$2((java.lang.String) obj2);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit query$lambda$2(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$query$4, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Long, java.lang.Boolean> {
        AnonymousClass4(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.iap2.session.Iap2Session.class, "awaitReady", "awaitReady(J)Z", 0);
        }

        public final java.lang.Boolean invoke(long j) {
            return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.iap2.session.Iap2Session) this.receiver).awaitReady(j));
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            return invoke(((java.lang.Number) obj).longValue());
        }
    }

    public final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome query(com.shilapi.xcertplay.transport.Iap2IdentificationConfig identification, java.lang.String bluetoothMac, long timeoutMillis, kotlin.jvm.functions.Function0<java.lang.Boolean> isCancelled, kotlin.jvm.functions.Function0<kotlin.Unit> onAwaitingUserApproval, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onProgress) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identification, "identification");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onAwaitingUserApproval, "onAwaitingUserApproval");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        return INSTANCE.exchange$shared(new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.AnonymousClass4(this.session), new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.AnonymousClass5(this.session), new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.AnonymousClass6(this.session), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$$ExternalSyntheticLambda3
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.query$lambda$3(this.f$0));
            }
        }, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$$ExternalSyntheticLambda4
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.query$lambda$4(this.f$0, ((java.lang.Long) obj).longValue(), (kotlin.jvm.functions.Function1) obj2);
            }
        }, identification, bluetoothMac, timeoutMillis, isCancelled, onAwaitingUserApproval, onProgress);
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$query$5, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Long, com.shilapi.xcertplay.iap2.wire.Iap2Frame> {
        AnonymousClass5(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.iap2.session.Iap2Session.class, "recv", "recv(J)Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", 0);
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2Frame invoke(long j) {
            return ((com.shilapi.xcertplay.iap2.session.Iap2Session) this.receiver).recv(j);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            return invoke(((java.lang.Number) obj).longValue());
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$query$6, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass6 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<com.shilapi.xcertplay.iap2.wire.Iap2Frame, java.lang.Long, kotlin.Unit> {
        AnonymousClass6(java.lang.Object obj) {
            super(2, obj, com.shilapi.xcertplay.iap2.session.Iap2Session.class, "send", "send(Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;J)V", 0);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            invoke((com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj, ((java.lang.Number) obj2).longValue());
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "p0");
            ((com.shilapi.xcertplay.iap2.session.Iap2Session) this.receiver).send(iap2Frame, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean query$lambda$3(com.shilapi.xcertplay.transport.Iap2WifiSharingClient iap2WifiSharingClient) {
        return iap2WifiSharingClient.session.isClosed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit query$lambda$4(com.shilapi.xcertplay.transport.Iap2WifiSharingClient iap2WifiSharingClient, long j, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "progress");
        iap2WifiSharingClient.mfi.run(iap2WifiSharingClient.session, j, function1);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: Iap2WifiSharingClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JÛ\u0001\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00180\u00172\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00172\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001d0\u001c2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2$\u0010 \u001a \u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d0\u0017\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010$\u001a\u00020\u000e2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001f2\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d0\u0017H\u0000¢\u0006\u0002\b(J\u001a\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\bJ5\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u00052\b\u0010.\u001a\u0004\u0018\u00010\b2\b\u0010/\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b0\u00101Jv\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\b2\u0006\u00106\u001a\u0002072\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010$\u001a\u00020\u000e2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001f2\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d0\u0017H\u0007J\u001c\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020<2\b\u00105\u001a\u0004\u0018\u00010\bH\u0003J\u0010\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020:H\u0002J$\u0010?\u001a\u00020\b2\u0006\u00103\u001a\u0002042\u0006\u0010;\u001a\u00020<2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\bH\u0003J\u001e\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020C2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "REQUEST_WIFI_INFORMATION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "WIFI_INFORMATION", "IAP2_IPHONE_UUID", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEFAULT_BT_MAC", "BLUETOOTH_ADDRESS", "Lkotlin/text/Regex;", "ADAPTER_ADDRESS_PLACEHOLDER", "RFCOMM_CONNECT_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "IDENTIFICATION_TIMEOUT_MILLIS", "DEFAULT_QUERY_TIMEOUT_MILLIS", "MAX_QUERY_TIMEOUT_MILLIS", "POLL_SLICE_MILLIS", "NANOS_PER_MILLISECOND", "exchange", "Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "awaitReady", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "recv", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "send", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isSessionClosed", "Lkotlin/Function0;", "authenticate", "identification", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "bluetoothMac", "timeoutMillis", "isCancelled", "onAwaitingUserApproval", "onProgress", "exchange$shared", "wifiSharingIdentification", "config", "decodeOutcome", "status", "securityType", "rawSsid", "rawPassphrase", "decodeOutcome$shared", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/shilapi/xcertplay/transport/Iap2WifiSharingClient$Outcome;", "queryOverBluetooth", "context", "Landroid/content/Context;", "preferredAddress", "authenticator", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "fallbackBluetoothMac", "selectTargetIphone", "Landroid/bluetooth/BluetoothDevice;", "adapter", "Landroid/bluetooth/BluetoothAdapter;", "isDeviceConnected", "device", "resolveHostBluetoothMac", "fallbackMac", "connectRfcomm", "socket", "Landroid/bluetooth/BluetoothSocket;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean exchange$lambda$0() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean exchange$lambda$1() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean queryOverBluetooth$lambda$10() {
            return false;
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome exchange$shared$default(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, kotlin.jvm.functions.Function2 function3, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function2 function4, com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, java.lang.String str, long j, kotlin.jvm.functions.Function0 function5, kotlin.jvm.functions.Function0 function6, kotlin.jvm.functions.Function1 function7, int i, java.lang.Object obj) {
            java.lang.String bluetoothMac;
            kotlin.jvm.functions.Function0 function8 = (i & 8) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion.exchange$lambda$0());
                }
            } : function0;
            if ((i & 64) != 0) {
                com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentificationFpFetchRadio = iap2IdentificationConfig.fpFetchRadio();
                bluetoothMac = iap2WirelessIdentificationFpFetchRadio != null ? iap2WirelessIdentificationFpFetchRadio.getBluetoothMac() : null;
            } else {
                bluetoothMac = str;
            }
            return companion.exchange$shared(function1, function2, function3, function8, function4, iap2IdentificationConfig, bluetoothMac, (i & 128) != 0 ? 30000L : j, (i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion.exchange$lambda$1());
                }
            } : function5, (i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda2
                public final java.lang.Object invoke() {
                    return kotlin.Unit.INSTANCE;
                }
            } : function6, (i & 1024) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda3
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion.exchange$lambda$3((java.lang.String) obj2);
                }
            } : function7);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit exchange$lambda$3(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.Unit.INSTANCE;
        }

        public final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome exchange$shared(kotlin.jvm.functions.Function1<? super java.lang.Long, java.lang.Boolean> awaitReady, kotlin.jvm.functions.Function1<? super java.lang.Long, com.shilapi.xcertplay.iap2.wire.Iap2Frame> recv, kotlin.jvm.functions.Function2<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, ? super java.lang.Long, kotlin.Unit> send, kotlin.jvm.functions.Function0<java.lang.Boolean> isSessionClosed, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>, kotlin.Unit> authenticate, com.shilapi.xcertplay.transport.Iap2IdentificationConfig identification, java.lang.String bluetoothMac, long timeoutMillis, kotlin.jvm.functions.Function0<java.lang.Boolean> isCancelled, kotlin.jvm.functions.Function0<kotlin.Unit> onAwaitingUserApproval, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onProgress) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(awaitReady, "awaitReady");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(recv, "recv");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(send, "send");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(isSessionClosed, "isSessionClosed");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authenticate, "authenticate");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identification, "identification");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onAwaitingUserApproval, "onAwaitingUserApproval");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onProgress, "onProgress");
            if (1 > timeoutMillis || timeoutMillis >= 120001) {
                throw new java.lang.IllegalArgumentException("timeoutMillis must be in 1..120000".toString());
            }
            long jNanoTime = java.lang.System.nanoTime() + (1000000 * timeoutMillis);
            if (((java.lang.Boolean) isCancelled.invoke()).booleanValue()) {
                return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE;
            }
            long jMin = java.lang.Math.min(10000L, exchange$remainingMillis(jNanoTime));
            long j = 0;
            if (jMin <= 0 || !((java.lang.Boolean) awaitReady.invoke(java.lang.Long.valueOf(jMin))).booleanValue()) {
                return ((java.lang.Boolean) isCancelled.invoke()).booleanValue() ? com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE : com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.TimedOut.INSTANCE;
            }
            com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2FrameFpWlanSharingIdentification = fpWlanSharingIdentification(identification, bluetoothMac);
            while (!((java.lang.Boolean) isCancelled.invoke()).booleanValue()) {
                long j2 = j;
                long jMin2 = java.lang.Math.min(250L, exchange$remainingMillis(jNanoTime));
                if (jMin2 <= j2) {
                    return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.TimedOut.INSTANCE;
                }
                com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame = (com.shilapi.xcertplay.iap2.wire.Iap2Frame) recv.invoke(java.lang.Long.valueOf(jMin2));
                if (iap2Frame == null) {
                    if (((java.lang.Boolean) isSessionClosed.invoke()).booleanValue()) {
                        return ((java.lang.Boolean) isCancelled.invoke()).booleanValue() ? com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE : new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(-1, "iAP2 channel closed during identification");
                    }
                } else {
                    int messageId = iap2Frame.getMessageId();
                    if (messageId == 7424) {
                        onProgress.invoke("wifi-sharing iap2 rx=0x1d00 start-identification; tx=0x1d01 (0x5700/0x5701)");
                        long jExchange$remainingMillis = exchange$remainingMillis(jNanoTime);
                        if (jExchange$remainingMillis <= j2) {
                            return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.TimedOut.INSTANCE;
                        }
                        send.invoke(iap2FrameFpWlanSharingIdentification, java.lang.Long.valueOf(jExchange$remainingMillis));
                    } else {
                        if (messageId == 7426) {
                            onProgress.invoke("wifi-sharing iap2 rx=0x1d02 identification-accepted");
                            if (((java.lang.Boolean) isCancelled.invoke()).booleanValue()) {
                                return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE;
                            }
                            long jExchange$remainingMillis2 = exchange$remainingMillis(jNanoTime);
                            if (jExchange$remainingMillis2 <= j2) {
                                return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.TimedOut.INSTANCE;
                            }
                            try {
                                authenticate.invoke(java.lang.Long.valueOf(jExchange$remainingMillis2), onProgress);
                                onProgress.invoke("wifi-sharing iap2 authentication accepted");
                                if (((java.lang.Boolean) isCancelled.invoke()).booleanValue()) {
                                    return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE;
                                }
                                long jExchange$remainingMillis3 = exchange$remainingMillis(jNanoTime);
                                if (jExchange$remainingMillis3 <= j2) {
                                    return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.TimedOut.INSTANCE;
                                }
                                onAwaitingUserApproval.invoke();
                                send.invoke(com.shilapi.xcertplay.iap2.message.Iap2WirelessMessages.INSTANCE.fpReqWiFiInformation(), java.lang.Long.valueOf(jExchange$remainingMillis3));
                                onProgress.invoke("wifi-sharing iap2 tx=0x5700 request-wifi-information");
                                while (!((java.lang.Boolean) isCancelled.invoke()).booleanValue()) {
                                    long jMin3 = java.lang.Math.min(250L, exchange$remainingMillis(jNanoTime));
                                    if (jMin3 <= j2) {
                                        return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.TimedOut.INSTANCE;
                                    }
                                    com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame2 = (com.shilapi.xcertplay.iap2.wire.Iap2Frame) recv.invoke(java.lang.Long.valueOf(jMin3));
                                    if (iap2Frame2 == null) {
                                        if (((java.lang.Boolean) isSessionClosed.invoke()).booleanValue()) {
                                            return ((java.lang.Boolean) isCancelled.invoke()).booleanValue() ? com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE : new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(-1, "iAP2 channel closed while awaiting 0x5701");
                                        }
                                    } else if (iap2Frame2.getMessageId() == 22273) {
                                        com.shilapi.xcertplay.iap2.message.Iap2WifiInformation iap2WifiInformationFpWlanInformation = com.shilapi.xcertplay.iap2.message.Iap2WirelessMessages.INSTANCE.fpWlanInformation(iap2Frame2);
                                        onProgress.invoke("wifi-sharing iap2 rx=0x5701 status=" + iap2WifiInformationFpWlanInformation.getStatus() + " security=" + iap2WifiInformationFpWlanInformation.getSecurityType());
                                        return decodeOutcome$shared(iap2WifiInformationFpWlanInformation.getStatus(), iap2WifiInformationFpWlanInformation.getSecurityType(), iap2WifiInformationFpWlanInformation.getSsid(), iap2WifiInformationFpWlanInformation.getPassphrase());
                                    }
                                }
                                return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE;
                            } catch (java.lang.Throwable th) {
                                if (((java.lang.Boolean) isCancelled.invoke()).booleanValue()) {
                                    return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE;
                                }
                                onProgress.invoke("wifi-sharing iap2 authentication failed: " + th.getClass().getSimpleName());
                                java.lang.String message = th.getMessage();
                                if (message == null) {
                                    message = th.getClass().getSimpleName();
                                }
                                kotlin.jvm.internal.Intrinsics.checkNotNull(message);
                                return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(-1, message);
                            }
                        }
                        if (messageId == 7427) {
                            onProgress.invoke("wifi-sharing iap2 rx=0x1d03 identification-rejected (0x5700 not entitled)");
                            return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.UnsupportedByPhoneOrCertificate.INSTANCE;
                        }
                        java.lang.String string = java.lang.Integer.toString(iap2Frame.getMessageId(), kotlin.text.CharsKt.checkRadix(16));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        onProgress.invoke("wifi-sharing iap2 ignoring pre-id frame 0x" + string);
                    }
                }
                j = j2;
            }
            return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE;
        }

        private static final long exchange$remainingMillis(long j) {
            long jNanoTime = j - java.lang.System.nanoTime();
            if (jNanoTime <= 0) {
                return 0L;
            }
            return (jNanoTime + 999999) / 1000000;
        }

        public static /* synthetic */ com.shilapi.xcertplay.iap2.wire.Iap2Frame wifiSharingIdentification$default(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion, com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 2) != 0) {
                com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentificationFpFetchRadio = iap2IdentificationConfig.fpFetchRadio();
                str = iap2WirelessIdentificationFpFetchRadio != null ? iap2WirelessIdentificationFpFetchRadio.getBluetoothMac() : null;
            }
            return companion.fpWlanSharingIdentification(iap2IdentificationConfig, str);
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpWlanSharingIdentification(final com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2IdentificationConfig, "config");
            if (str == null || !com.shilapi.xcertplay.transport.Iap2WifiSharingClient.BLUETOOTH_ADDRESS.matches(str)) {
                str = null;
            }
            com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
            com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchInformation());
            iap2BodyBuilderOf.string(0, iap2IdentificationConfig.getName());
            iap2BodyBuilderOf.string(1, iap2IdentificationConfig.fpFetchModelIdentifier());
            iap2BodyBuilderOf.string(2, iap2IdentificationConfig.getManufacturer());
            iap2BodyBuilderOf.string(3, iap2IdentificationConfig.getSerialNumber());
            iap2BodyBuilderOf.string(4, iap2IdentificationConfig.fpFetchFirmwareRev());
            iap2BodyBuilderOf.string(5, iap2IdentificationConfig.fpFetchHardwareRev());
            iap2BodyBuilderOf.fpU16Catalog(6, kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{43521, 43523, java.lang.Integer.valueOf(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.REQUEST_WIFI_INFORMATION)}));
            iap2BodyBuilderOf.fpU16Catalog(7, kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{43520, 43522, 43524, 43525, java.lang.Integer.valueOf(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.WIFI_INFORMATION)}));
            iap2BodyBuilderOf.u8(8, str != null ? 0 : 2);
            iap2BodyBuilderOf.u16(9, 20);
            iap2BodyBuilderOf.string(12, iap2IdentificationConfig.getLanguage());
            iap2BodyBuilderOf.strings(13, kotlin.collections.CollectionsKt.listOf(iap2IdentificationConfig.getLanguage()));
            if (str != null) {
                final byte[] bArr = new byte[6];
                for (int i = 0; i < 6; i++) {
                    int i2 = i * 3;
                    java.lang.String strSubstring = str.substring(i2, i2 + 2);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    bArr[i] = (byte) java.lang.Integer.parseInt(strSubstring, kotlin.text.CharsKt.checkRadix(16));
                }
                iap2BodyBuilderOf.group(17, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda9
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion.wifiSharingIdentification$lambda$8$lambda$6(bArr, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj);
                    }
                });
            } else {
                iap2BodyBuilderOf.group(16, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda10
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion.wifiSharingIdentification$lambda$8$lambda$7(iap2IdentificationConfig, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj);
                    }
                });
            }
            return iap2BodyBuilderOf.build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit wifiSharingIdentification$lambda$8$lambda$6(byte[] bArr, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
            iap2BodyBuilder.u16(0, 0);
            iap2BodyBuilder.string(1, "blue");
            iap2BodyBuilder.m534void(2);
            iap2BodyBuilder.bytes(3, bArr);
            iap2BodyBuilder.string(4, "blue");
            iap2BodyBuilder.m534void(5);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit wifiSharingIdentification$lambda$8$lambda$7(com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
            iap2BodyBuilder.u16(0, 0);
            iap2BodyBuilder.string(1, "USBHostTransport");
            iap2BodyBuilder.m534void(2);
            iap2BodyBuilder.u8(3, iap2IdentificationConfig.fpFetchAutoStreamBusInterfaceNumber());
            iap2BodyBuilder.m534void(4);
            return kotlin.Unit.INSTANCE;
        }

        public final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome decodeOutcome$shared(int status, java.lang.Integer securityType, java.lang.String rawSsid, java.lang.String rawPassphrase) {
            java.lang.String string;
            com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity;
            if (status != 0) {
                if (status == 1) {
                    return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.DeclinedByUser.INSTANCE;
                }
                if (status == 2) {
                    return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.PhoneNotOnWifi.INSTANCE;
                }
                return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(status, "iPhone returned Wi-Fi sharing status " + status);
            }
            if (rawSsid != null && (string = kotlin.text.StringsKt.trim(rawSsid).toString()) != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    java.lang.String str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                    if (rawPassphrase == null) {
                        rawPassphrase = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                    }
                    if (securityType != null && securityType.intValue() == 1) {
                        return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(0, "WEP Wi-Fi is not supported for CarPlay hotspot");
                    }
                    if (securityType != null && securityType.intValue() == 0) {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                    } else if (securityType != null && securityType.intValue() == 2) {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                    } else if (securityType != null && securityType.intValue() == 3) {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3_TRANSITION;
                    } else if (securityType != null && securityType.intValue() == 4) {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3;
                    } else if (securityType == null) {
                        manualHotspotSecurity = rawPassphrase.length() == 0 ? com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN : com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                    } else {
                        manualHotspotSecurity = rawPassphrase.length() == 0 ? com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN : com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                    }
                    if (manualHotspotSecurity != com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN && rawPassphrase.length() == 0) {
                        return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(0, "iPhone shared SSID '" + string + "' without a passphrase");
                    }
                    if (manualHotspotSecurity != com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN) {
                        str = rawPassphrase;
                    }
                    if (com.shilapi.xcertplay.orchestration.ManualHotspotValidation.INSTANCE.error(string, str) != null) {
                        return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(0, "Shared Wi-Fi credentials did not pass hotspot validation");
                    }
                    return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received(string, str, manualHotspotSecurity);
                }
            }
            return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.PhoneNotOnWifi.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit queryOverBluetooth$lambda$12(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [com.shilapi.xcertplay.mfi.MfiAuthenticator, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v10, types: [com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Outcome] */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v22 */
        /* JADX WARN: Type inference failed for: r2v23 */
        /* JADX WARN: Type inference failed for: r2v9 */
        public final com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome fpProbeOverBt(android.content.Context context, java.lang.String str, com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, java.lang.String str2, long j, final kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function0<kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function2) {
            android.bluetooth.BluetoothAdapter defaultAdapter;
            com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream bluetoothRfcommDuplexStream;
            java.lang.Object unavailable;
            ?? r2 = mfiAuthenticator;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter((java.lang.Object) r2, "authenticator");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2IdentificationConfig, "identification");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "isCancelled");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onAwaitingUserApproval");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onProgress");
            android.content.Context applicationContext = context.getApplicationContext();
            if (android.os.Build.VERSION.SDK_INT >= 31 && applicationContext.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0) {
                return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothPermissionMissing.INSTANCE;
            }
            android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) applicationContext.getSystemService(android.bluetooth.BluetoothManager.class);
            if ((bluetoothManager == null || (defaultAdapter = bluetoothManager.getAdapter()) == null) && (defaultAdapter = android.bluetooth.BluetoothAdapter.getDefaultAdapter()) == null) {
                return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothUnavailable.INSTANCE;
            }
            if (!defaultAdapter.isEnabled()) {
                return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothUnavailable.INSTANCE;
            }
            android.bluetooth.BluetoothDevice bluetoothDeviceFpSelectDestHandset = fpSelectDestHandset(defaultAdapter, str);
            if (bluetoothDeviceFpSelectDestHandset == null) {
                return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.NoPairedIphone.INSTANCE;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(applicationContext);
            java.lang.String strFpLocatePeerBtMac = fpLocatePeerBtMac(applicationContext, defaultAdapter, str2);
            function2.invoke("wifi-sharing rfcomm connecting address=" + bluetoothDeviceFpSelectDestHandset.getAddress() + " uuid=00000000-deca-fade-deca-deafdecacafe");
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion2 = this;
                if (defaultAdapter.isDiscovering()) {
                    defaultAdapter.cancelDiscovery();
                }
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            try {
                android.bluetooth.BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDeviceFpSelectDestHandset.createRfcommSocketToServiceRecord(java.util.UUID.fromString(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.IAP2_IPHONE_UUID));
                kotlin.jvm.internal.Intrinsics.checkNotNull(bluetoothSocketCreateRfcommSocketToServiceRecord);
                try {
                    fpAttachRfcomm(bluetoothSocketCreateRfcommSocketToServiceRecord, function0);
                    try {
                        final com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream bluetoothRfcommDuplexStream2 = new com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream(bluetoothSocketCreateRfcommSocketToServiceRecord, function2);
                        try {
                            final com.shilapi.xcertplay.iap2.session.Iap2Session iap2SessionOpenWireless$default = com.shilapi.xcertplay.iap2.session.Iap2Session.Companion.openWireless$default(com.shilapi.xcertplay.iap2.session.Iap2Session.INSTANCE, bluetoothRfcommDuplexStream2, "wifi-sharing-rfcomm", function2, null, 8, null);
                            java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion.queryOverBluetooth$lambda$19(iap2SessionOpenWireless$default, function0, bluetoothRfcommDuplexStream2);
                                }
                            }, "wifi-sharing-cancel-watch");
                            thread.setDaemon(true);
                            thread.start();
                            try {
                                try {
                                    bluetoothRfcommDuplexStream = bluetoothRfcommDuplexStream2;
                                    try {
                                        com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome outcomeQuery = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient(iap2SessionOpenWireless$default, new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient(r2, 0, 2, null)).query(iap2IdentificationConfig, strFpLocatePeerBtMac, j, function0, function1, function2);
                                        thread.interrupt();
                                        try {
                                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                                            com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion5 = this;
                                            iap2SessionOpenWireless$default.close();
                                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                        } catch (java.lang.Throwable th2) {
                                            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                                        }
                                        kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                                        com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion8 = this;
                                        bluetoothRfcommDuplexStream.close();
                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                        r2 = outcomeQuery;
                                    } catch (java.lang.Throwable th3) {
                                        th = th3;
                                        try {
                                            if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
                                                unavailable = com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE;
                                            } else {
                                                java.lang.String message = th.getMessage();
                                                if (message == null) {
                                                    message = th.getClass().getSimpleName();
                                                }
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(message);
                                                unavailable = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(-1, message);
                                            }
                                            thread.interrupt();
                                            try {
                                                kotlin.Result.Companion companion9 = kotlin.Result.Companion;
                                                iap2SessionOpenWireless$default.close();
                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                            } catch (java.lang.Throwable th4) {
                                                kotlin.Result.Companion companion10 = kotlin.Result.Companion;
                                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                                            }
                                            kotlin.Result.Companion companion11 = kotlin.Result.Companion;
                                            bluetoothRfcommDuplexStream.close();
                                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                            r2 = unavailable;
                                        } finally {
                                            thread.interrupt();
                                            try {
                                                kotlin.Result.Companion companion12 = kotlin.Result.Companion;
                                                iap2SessionOpenWireless$default.close();
                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                            } catch (java.lang.Throwable th5) {
                                                kotlin.Result.Companion companion13 = kotlin.Result.Companion;
                                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
                                            }
                                            try {
                                                kotlin.Result.Companion companion14 = kotlin.Result.Companion;
                                                bluetoothRfcommDuplexStream.close();
                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                            } catch (java.lang.Throwable th6) {
                                                kotlin.Result.Companion companion15 = kotlin.Result.Companion;
                                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th6));
                                            }
                                        }
                                    }
                                } catch (java.lang.Throwable th7) {
                                    th = th7;
                                    bluetoothRfcommDuplexStream = bluetoothRfcommDuplexStream2;
                                }
                            } catch (java.lang.Throwable th8) {
                            }
                            return r2;
                        } catch (java.lang.Throwable th9) {
                            try {
                                kotlin.Result.Companion companion16 = kotlin.Result.Companion;
                                bluetoothRfcommDuplexStream2.close();
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } catch (java.lang.Throwable th10) {
                                kotlin.Result.Companion companion17 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th10));
                            }
                            java.lang.String message2 = th9.getMessage();
                            if (message2 == null) {
                                message2 = th9.getClass().getSimpleName();
                            }
                            kotlin.jvm.internal.Intrinsics.checkNotNull(message2);
                            return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(-1, message2);
                        }
                    } catch (java.lang.Throwable th11) {
                        try {
                            kotlin.Result.Companion companion18 = kotlin.Result.Companion;
                            bluetoothSocketCreateRfcommSocketToServiceRecord.close();
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th12) {
                            kotlin.Result.Companion companion19 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th12));
                        }
                        java.lang.String message3 = th11.getMessage();
                        if (message3 == null) {
                            message3 = th11.getClass().getSimpleName();
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(message3);
                        return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(-1, message3);
                    }
                } catch (java.lang.Throwable th13) {
                    try {
                        kotlin.Result.Companion companion20 = kotlin.Result.Companion;
                        bluetoothSocketCreateRfcommSocketToServiceRecord.close();
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (java.lang.Throwable th14) {
                        kotlin.Result.Companion companion21 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th14));
                    }
                    if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
                        return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE;
                    }
                    java.lang.String message4 = th13.getMessage();
                    if (message4 == null) {
                        message4 = th13.getClass().getSimpleName();
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(message4);
                    return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(-1, message4);
                }
            } catch (java.lang.Throwable th15) {
                java.lang.String message5 = th15.getMessage();
                if (message5 == null) {
                    message5 = th15.getClass().getSimpleName();
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(message5);
                return new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(-1, message5);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void queryOverBluetooth$lambda$19(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session, kotlin.jvm.functions.Function0 function0, com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream bluetoothRfcommDuplexStream) {
            while (!iap2Session.isClosed()) {
                if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
                    com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion = com.shilapi.xcertplay.transport.Iap2WifiSharingClient.INSTANCE;
                    try {
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        iap2Session.close();
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (java.lang.Throwable th) {
                        kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    }
                    com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion4 = com.shilapi.xcertplay.transport.Iap2WifiSharingClient.INSTANCE;
                    try {
                        kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                        bluetoothRfcommDuplexStream.close();
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        return;
                    } catch (java.lang.Throwable th2) {
                        kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                        return;
                    }
                }
                try {
                    java.lang.Thread.sleep(150L);
                } catch (java.lang.InterruptedException unused) {
                    return;
                }
            }
        }

        private final android.bluetooth.BluetoothDevice fpSelectDestHandset(android.bluetooth.BluetoothAdapter bluetoothAdapter, java.lang.String str) {
            java.lang.Object obj;
            java.lang.Object objFirstOrNull;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion2 = this;
                java.util.Set<android.bluetooth.BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
                if (bondedDevices == null) {
                    bondedDevices = kotlin.collections.SetsKt.emptySet();
                }
                obj = kotlin.Result.constructor-impl(bondedDevices);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.util.Set setEmptySet = kotlin.collections.SetsKt.emptySet();
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = setEmptySet;
            }
            java.util.Set set = (java.util.Set) obj;
            java.lang.Object obj2 = null;
            if (set.isEmpty()) {
                return null;
            }
            java.lang.String str2 = str;
            if (str2 != null && !kotlin.text.StringsKt.isBlank(str2)) {
                for (java.lang.Object obj3 : set) {
                    if (kotlin.text.StringsKt.equals(((android.bluetooth.BluetoothDevice) obj3).getAddress(), str, true)) {
                        obj2 = obj3;
                        break;
                    }
                }
                android.bluetooth.BluetoothDevice bluetoothDevice = (android.bluetooth.BluetoothDevice) obj2;
                if (bluetoothDevice != null) {
                    return bluetoothDevice;
                }
            }
            java.util.Set set2 = set;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj4 : set2) {
                java.lang.String name = ((android.bluetooth.BluetoothDevice) obj4).getName();
                if (name != null && kotlin.text.StringsKt.contains(name, "iPhone", true)) {
                    arrayList.add(obj4);
                }
            }
            java.util.ArrayList arrayList2 = arrayList;
            java.util.ArrayList arrayList3 = new java.util.ArrayList();
            for (java.lang.Object obj5 : arrayList2) {
                if (fpVerifyNodeConnected((android.bluetooth.BluetoothDevice) obj5)) {
                    arrayList3.add(obj5);
                }
            }
            java.util.ArrayList arrayList4 = arrayList3;
            if (arrayList4.size() == 1) {
                return (android.bluetooth.BluetoothDevice) kotlin.collections.CollectionsKt.single(arrayList4);
            }
            if (arrayList2.size() == 1) {
                return (android.bluetooth.BluetoothDevice) kotlin.collections.CollectionsKt.single(arrayList2);
            }
            java.util.ArrayList arrayList5 = new java.util.ArrayList();
            for (java.lang.Object obj6 : set2) {
                if (fpVerifyNodeConnected((android.bluetooth.BluetoothDevice) obj6)) {
                    arrayList5.add(obj6);
                }
            }
            java.util.ArrayList arrayList6 = arrayList5;
            if (arrayList6.size() == 1) {
                return (android.bluetooth.BluetoothDevice) kotlin.collections.CollectionsKt.single(arrayList6);
            }
            if (set.size() == 1) {
                objFirstOrNull = kotlin.collections.CollectionsKt.single(set2);
            } else {
                android.bluetooth.BluetoothDevice bluetoothDevice2 = (android.bluetooth.BluetoothDevice) kotlin.collections.CollectionsKt.firstOrNull(arrayList4);
                if (bluetoothDevice2 != null) {
                    return bluetoothDevice2;
                }
                objFirstOrNull = kotlin.collections.CollectionsKt.firstOrNull(arrayList2);
            }
            return (android.bluetooth.BluetoothDevice) objFirstOrNull;
        }

        private final boolean fpVerifyNodeConnected(android.bluetooth.BluetoothDevice bluetoothDevice) {
            try {
                java.lang.Object objInvoke = android.bluetooth.BluetoothDevice.class.getMethod("isConnected", null).invoke(bluetoothDevice, null);
                return kotlin.jvm.internal.Intrinsics.areEqual(objInvoke instanceof java.lang.Boolean ? (java.lang.Boolean) objInvoke : null, true);
            } catch (java.lang.Throwable unused) {
                return false;
            }
        }

        static /* synthetic */ java.lang.String resolveHostBluetoothMac$default(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion, android.content.Context context, android.bluetooth.BluetoothAdapter bluetoothAdapter, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.fpLocatePeerBtMac(context, bluetoothAdapter, str);
        }

        private final java.lang.String fpLocatePeerBtMac(android.content.Context context, android.bluetooth.BluetoothAdapter bluetoothAdapter, java.lang.String str) {
            java.lang.Object obj;
            java.lang.Object obj2;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion2 = this;
                obj = kotlin.Result.constructor-impl(bluetoothAdapter.getAddress());
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Object obj3 = null;
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            java.lang.String str2 = (java.lang.String) obj;
            try {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion5 = this;
                obj2 = kotlin.Result.constructor-impl(android.provider.Settings.Secure.getString(context.getContentResolver(), "bluetooth_address"));
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            if (kotlin.Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            for (java.lang.Object obj4 : kotlin.collections.CollectionsKt.listOfNotNull(new java.lang.String[]{str2, (java.lang.String) obj2, str})) {
                java.lang.String str3 = (java.lang.String) obj4;
                if (com.shilapi.xcertplay.transport.Iap2WifiSharingClient.BLUETOOTH_ADDRESS.matches(str3) && !kotlin.text.StringsKt.equals(str3, "02:00:00:00:00:00", true)) {
                    obj3 = obj4;
                    break;
                }
            }
            java.lang.String str4 = (java.lang.String) obj3;
            return str4 == null ? "02:00:00:00:00:00" : str4;
        }

        private final void fpAttachRfcomm(final android.bluetooth.BluetoothSocket bluetoothSocket, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) throws java.lang.Throwable {
            final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
            final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
            java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion.connectRfcomm$lambda$31(bluetoothSocket, atomicReference, countDownLatch);
                }
            }, "wifi-sharing-rfcomm-connect");
            thread.setDaemon(true);
            thread.start();
            long jNanoTime = java.lang.System.nanoTime() + 15000000000L;
            while (java.lang.System.nanoTime() < jNanoTime) {
                if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
                    try {
                        kotlin.Result.Companion companion = kotlin.Result.Companion;
                        com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion2 = this;
                        bluetoothSocket.close();
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (java.lang.Throwable th) {
                        kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    }
                    throw new java.io.IOException("RFCOMM connect cancelled");
                }
                if (countDownLatch.await(150L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                    java.lang.Throwable th2 = (java.lang.Throwable) atomicReference.get();
                    if (th2 != null) {
                        throw th2;
                    }
                    return;
                }
            }
            try {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion companion5 = this;
                bluetoothSocket.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th3) {
                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
            }
            throw new java.io.IOException("Timed out connecting RFCOMM to iPhone");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void connectRfcomm$lambda$31(android.bluetooth.BluetoothSocket bluetoothSocket, java.util.concurrent.atomic.AtomicReference atomicReference, java.util.concurrent.CountDownLatch countDownLatch) {
            try {
                bluetoothSocket.connect();
                countDownLatch.countDown();
            } catch (java.lang.Throwable th) {
                try {
                    atomicReference.set(th);
                } finally {
                    countDownLatch.countDown();
                }
            }
        }
    }
}
