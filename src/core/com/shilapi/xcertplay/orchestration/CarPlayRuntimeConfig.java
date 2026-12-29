package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayRuntimeConfig.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b0\u0018\u0000 S2\u00020\u0001:\u0001SB±\u0002\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\t\u0012\b\b\u0002\u0010\u001f\u001a\u00020 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010#\u001a\u00020$\u0012\b\b\u0002\u0010%\u001a\u00020\t\u0012\b\b\u0002\u0010&\u001a\u00020\u000b\u0012\b\b\u0002\u0010'\u001a\u00020\u000b\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b9\u00104R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b>\u00104R\u0011\u0010\u0015\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b?\u00104R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bD\u00104R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bE\u00104R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0011\u0010\u001e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bH\u0010=R\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010!\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bK\u00104R\u0013\u0010\"\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bL\u00104R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0011\u0010%\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bO\u0010=R\u0011\u0010&\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\bP\u00104R\u0011\u0010'\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\bQ\u00104R\u0013\u0010(\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bR\u00104¨\u0006T"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayRuntimeConfig;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "iphoneDevices", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/transport/UsbDeviceId;", "mfiTarget", "Lcom/shilapi/xcertplay/orchestration/MfiTarget;", "ch341Devices", "ch341MfiResetGpio", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "linuxI2cPath", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "remoteMfiServer", "remoteMfiToken", "hostMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "linkLocal", "identification", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "availableCurrentMilliAmps", "label", "hostName", "transport", "Lcom/shilapi/xcertplay/orchestration/CarPlayTransport;", "wirelessHotspotMode", "Lcom/shilapi/xcertplay/orchestration/WirelessHotspotMode;", "manualHotspotSsid", "manualHotspotPassphrase", "manualHotspotBand", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotBand;", "manualHotspotChannel", "manualHotspotSecurity", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "manualHotspotInterface", "wirelessBluetoothDeviceAddress", "locationReportingEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wifiP2pPreferredChannel", "existingWifiSsid", "existingWifiPassphrase", "existingWifiInterface", "<init>", "(Ljava/util/List;Lcom/shilapi/xcertplay/orchestration/MfiTarget;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;ILjava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/orchestration/CarPlayTransport;Lcom/shilapi/xcertplay/orchestration/WirelessHotspotMode;Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/orchestration/ManualHotspotBand;ILcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIphoneDevices", "()Ljava/util/List;", "getMfiTarget", "()Lcom/shilapi/xcertplay/orchestration/MfiTarget;", "getCh341Devices", "getCh341MfiResetGpio", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLinuxI2cPath", "()Ljava/lang/String;", "getRemoteMfiServer", "getRemoteMfiToken", "getHostMac", "()[B", "getLinkLocal", "getIdentification", "()Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "getAvailableCurrentMilliAmps", "()I", "getLabel", "getHostName", "getTransport", "()Lcom/shilapi/xcertplay/orchestration/CarPlayTransport;", "getWirelessHotspotMode", "()Lcom/shilapi/xcertplay/orchestration/WirelessHotspotMode;", "getManualHotspotSsid", "getManualHotspotPassphrase", "getManualHotspotBand", "()Lcom/shilapi/xcertplay/orchestration/ManualHotspotBand;", "getManualHotspotChannel", "getManualHotspotSecurity", "()Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "getManualHotspotInterface", "getWirelessBluetoothDeviceAddress", "getLocationReportingEnabled", "()Z", "getWifiP2pPreferredChannel", "getExistingWifiSsid", "getExistingWifiPassphrase", "getExistingWifiInterface", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayRuntimeConfig {
    public static final int APPLE_VENDOR_ID = 1452;
    public static final int DEFAULT_AVAILABLE_CURRENT_MILLI_AMPS = 2400;
    private final int availableCurrentMilliAmps;
    private final java.util.List<com.shilapi.xcertplay.transport.UsbDeviceId> ch341Devices;
    private final java.lang.Integer ch341MfiResetGpio;
    private final java.lang.String existingWifiInterface;
    private final java.lang.String existingWifiPassphrase;
    private final java.lang.String existingWifiSsid;
    private final byte[] hostMac;
    private final java.lang.String hostName;
    private final com.shilapi.xcertplay.transport.Iap2IdentificationConfig identification;
    private final java.util.List<com.shilapi.xcertplay.transport.UsbDeviceId> iphoneDevices;
    private final java.lang.String label;
    private final java.lang.String linkLocal;
    private final java.lang.String linuxI2cPath;
    private final boolean locationReportingEnabled;
    private final com.shilapi.xcertplay.orchestration.ManualHotspotBand manualHotspotBand;
    private final int manualHotspotChannel;
    private final java.lang.String manualHotspotInterface;
    private final java.lang.String manualHotspotPassphrase;
    private final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity;
    private final java.lang.String manualHotspotSsid;
    private final com.shilapi.xcertplay.orchestration.MfiTarget mfiTarget;
    private final java.lang.String remoteMfiServer;
    private final java.lang.String remoteMfiToken;
    private final com.shilapi.xcertplay.orchestration.CarPlayTransport transport;
    private final int wifiP2pPreferredChannel;
    private final java.lang.String wirelessBluetoothDeviceAddress;
    private final com.shilapi.xcertplay.orchestration.WirelessHotspotMode wirelessHotspotMode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.orchestration.CarPlayRuntimeConfig.Companion INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayRuntimeConfig.Companion(null);
    private static final byte[] DEFAULT_HOST_MAC = {2, 0, 0, 0, 0, 2};

    public CarPlayRuntimeConfig(java.util.List<com.shilapi.xcertplay.transport.UsbDeviceId> list, com.shilapi.xcertplay.orchestration.MfiTarget mfiTarget, java.util.List<com.shilapi.xcertplay.transport.UsbDeviceId> list2, java.lang.Integer num, java.lang.String str, java.lang.String str2, java.lang.String str3, byte[] bArr, java.lang.String str4, com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, int i, java.lang.String str5, java.lang.String str6, com.shilapi.xcertplay.orchestration.CarPlayTransport carPlayTransport, com.shilapi.xcertplay.orchestration.WirelessHotspotMode wirelessHotspotMode, java.lang.String str7, java.lang.String str8, com.shilapi.xcertplay.orchestration.ManualHotspotBand manualHotspotBand, int i2, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity, java.lang.String str9, java.lang.String str10, boolean z, int i3, java.lang.String str11, java.lang.String str12, java.lang.String str13) {
        int length;
        int length2;
        java.lang.String str14;
        java.lang.String str15;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "iphoneDevices");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiTarget, "mfiTarget");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list2, "ch341Devices");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "hostMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "linkLocal");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2IdentificationConfig, "identification");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "hostName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayTransport, "transport");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wirelessHotspotMode, "wirelessHotspotMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manualHotspotBand, "manualHotspotBand");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manualHotspotSecurity, "manualHotspotSecurity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str11, "existingWifiSsid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str12, "existingWifiPassphrase");
        this.iphoneDevices = list;
        this.mfiTarget = mfiTarget;
        this.ch341Devices = list2;
        this.ch341MfiResetGpio = num;
        this.linuxI2cPath = str;
        this.remoteMfiServer = str2;
        this.remoteMfiToken = str3;
        this.hostMac = bArr;
        this.linkLocal = str4;
        this.identification = iap2IdentificationConfig;
        this.availableCurrentMilliAmps = i;
        this.label = str5;
        this.hostName = str6;
        this.transport = carPlayTransport;
        this.wirelessHotspotMode = wirelessHotspotMode;
        this.manualHotspotSsid = str7;
        this.manualHotspotPassphrase = str8;
        this.manualHotspotBand = manualHotspotBand;
        this.manualHotspotChannel = i2;
        this.manualHotspotSecurity = manualHotspotSecurity;
        this.manualHotspotInterface = str9;
        this.wirelessBluetoothDeviceAddress = str10;
        this.locationReportingEnabled = z;
        this.wifiP2pPreferredChannel = i3;
        this.existingWifiSsid = str11;
        this.existingWifiPassphrase = str12;
        this.existingWifiInterface = str13;
        java.util.List<com.shilapi.xcertplay.transport.UsbDeviceId> list3 = list;
        if (!(list3 instanceof java.util.Collection) || !list3.isEmpty()) {
            java.util.Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((com.shilapi.xcertplay.transport.UsbDeviceId) it.next()).getVendorId() != 1452) {
                    java.lang.String string = java.lang.Integer.toString(1452, kotlin.text.CharsKt.checkRadix(16));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    throw new java.lang.IllegalArgumentException(("iPhone USB identities must use Apple vendor ID 0x" + string).toString());
                }
            }
        }
        if (this.hostMac.length != 6) {
            throw new java.lang.IllegalArgumentException("hostMac must be 6 bytes".toString());
        }
        if (!INSTANCE.fpVerifyLinkNativeIpv6(this.linkLocal)) {
            throw new java.lang.IllegalArgumentException("linkLocal must be a link-local IPv6 literal".toString());
        }
        int i4 = this.availableCurrentMilliAmps;
        if (i4 < 0 || i4 >= 65536) {
            throw new java.lang.IllegalArgumentException("availableCurrentMilliAmps must be in 0..65535".toString());
        }
        if (kotlin.text.StringsKt.isBlank(this.label)) {
            throw new java.lang.IllegalArgumentException("label must not be blank".toString());
        }
        if (kotlin.text.StringsKt.isBlank(this.hostName)) {
            throw new java.lang.IllegalArgumentException("hostName must not be blank".toString());
        }
        if (this.mfiTarget == com.shilapi.xcertplay.orchestration.MfiTarget.USB_CH341 && this.ch341Devices.isEmpty()) {
            throw new java.lang.IllegalArgumentException("CH341 devices must be configured for the USB/CH341 MFi target".toString());
        }
        if (this.mfiTarget == com.shilapi.xcertplay.orchestration.MfiTarget.I2C && ((str15 = this.linuxI2cPath) == null || kotlin.text.StringsKt.isBlank(str15))) {
            throw new java.lang.IllegalArgumentException("A Linux I2C path must be configured for the I2C MFi target".toString());
        }
        if (this.mfiTarget == com.shilapi.xcertplay.orchestration.MfiTarget.REMOTE && ((str14 = this.remoteMfiServer) == null || kotlin.text.StringsKt.isBlank(str14))) {
            throw new java.lang.IllegalArgumentException("A server address must be configured for the remote MFi target".toString());
        }
        if (this.ch341MfiResetGpio != null && !new kotlin.ranges.IntRange(0, 5).contains(this.ch341MfiResetGpio.intValue())) {
            throw new java.lang.IllegalArgumentException("CH341 MFi reset GPIO must be D0..D5".toString());
        }
        java.lang.String str16 = this.remoteMfiServer;
        boolean z2 = true;
        if (str16 != null && kotlin.text.StringsKt.contains$default(str16, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("Remote MFi server must not contain U+0000".toString());
        }
        java.lang.String str17 = this.remoteMfiToken;
        if (str17 != null && kotlin.text.StringsKt.contains$default(str17, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("Remote MFi token must not contain U+0000".toString());
        }
        if (this.transport == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS && this.wirelessHotspotMode == com.shilapi.xcertplay.orchestration.WirelessHotspotMode.EXISTING_WIFI && com.shilapi.xcertplay.orchestration.ManualHotspotValidation.INSTANCE.error(this.existingWifiSsid, this.existingWifiPassphrase) != null) {
            throw new java.lang.IllegalArgumentException("Existing Wi-Fi requires an SSID of at most 32 UTF-8 bytes and an empty (open) or 8–63 character WPA2 password".toString());
        }
        if (this.transport == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS && this.wirelessHotspotMode == com.shilapi.xcertplay.orchestration.WirelessHotspotMode.WIFI_P2P && !com.shilapi.xcertplay.network.WifiP2pChannels.INSTANCE.isValid(this.wifiP2pPreferredChannel)) {
            throw new java.lang.IllegalArgumentException(("Unsupported Wi-Fi Direct channel: " + this.wifiP2pPreferredChannel).toString());
        }
        if (this.transport == com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRELESS && this.wirelessHotspotMode == com.shilapi.xcertplay.orchestration.WirelessHotspotMode.MANUAL) {
            java.lang.String str18 = this.manualHotspotSsid;
            if (str18 != null && !kotlin.text.StringsKt.isBlank(str18)) {
                z2 = false;
            }
            if (z2) {
                throw new java.lang.IllegalArgumentException("manualHotspotSsid is required in manual hotspot mode".toString());
            }
            if (kotlin.text.StringsKt.contains$default(str18, (char) 0, false, 2, (java.lang.Object) null)) {
                throw new java.lang.IllegalArgumentException("manualHotspotSsid must not contain U+0000".toString());
            }
            java.lang.String str19 = this.manualHotspotPassphrase;
            str19 = str19 == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str19;
            java.lang.String str20 = str19;
            if (kotlin.text.StringsKt.contains$default(str20, (char) 0, false, 2, (java.lang.Object) null)) {
                throw new java.lang.IllegalArgumentException("manualHotspotPassphrase must not contain U+0000".toString());
            }
            if (str20.length() != 0 && (8 > (length2 = str19.length()) || length2 >= 64)) {
                throw new java.lang.IllegalArgumentException("manualHotspotPassphrase must be empty or between 8 and 63 characters".toString());
            }
            int i5 = this.manualHotspotChannel;
            if (i5 < 0 || i5 >= 197) {
                throw new java.lang.IllegalArgumentException("manualHotspotChannel must be 0 or in 1..196".toString());
            }
            if (this.manualHotspotSecurity != com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN && (8 > (length = str19.length()) || length >= 64)) {
                throw new java.lang.IllegalArgumentException("A passphrase between 8 and 63 characters is required for secured manual hotspots".toString());
            }
            int i6 = this.manualHotspotChannel;
            if (i6 != 0 && !com.shilapi.xcertplay.orchestration.CarPlayRuntimeConfigKt.fpVerifyCustomApChCompatible(this.manualHotspotBand, i6)) {
                throw new java.lang.IllegalArgumentException("manualHotspotChannel is not valid for the selected manual hotspot band".toString());
            }
            if (this.manualHotspotSecurity != com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN && str20.length() <= 0) {
                throw new java.lang.IllegalArgumentException("manualHotspotPassphrase is required for secured manual hotspots".toString());
            }
        }
    }

    public /* synthetic */ CarPlayRuntimeConfig(java.util.List list, com.shilapi.xcertplay.orchestration.MfiTarget mfiTarget, java.util.List list2, java.lang.Integer num, java.lang.String str, java.lang.String str2, java.lang.String str3, byte[] bArr, java.lang.String str4, com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, int i, java.lang.String str5, java.lang.String str6, com.shilapi.xcertplay.orchestration.CarPlayTransport carPlayTransport, com.shilapi.xcertplay.orchestration.WirelessHotspotMode wirelessHotspotMode, java.lang.String str7, java.lang.String str8, com.shilapi.xcertplay.orchestration.ManualHotspotBand manualHotspotBand, int i2, com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity, java.lang.String str9, java.lang.String str10, boolean z, int i3, java.lang.String str11, java.lang.String str12, java.lang.String str13, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list, (i4 & 2) != 0 ? com.shilapi.xcertplay.orchestration.MfiTarget.USB_CH341 : mfiTarget, (i4 & 4) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list2, (i4 & 8) != 0 ? null : num, (i4 & 16) != 0 ? null : str, (i4 & 32) != 0 ? null : str2, (i4 & 64) != 0 ? null : str3, (i4 & 128) != 0 ? DEFAULT_HOST_MAC : bArr, (i4 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? "fe80::2" : str4, iap2IdentificationConfig, (i4 & 1024) != 0 ? 2400 : i, (i4 & 2048) != 0 ? "xcertplay" : str5, (i4 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? "xcertplay" : str6, (i4 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? com.shilapi.xcertplay.orchestration.CarPlayTransport.WIRED : carPlayTransport, (i4 & 16384) != 0 ? com.shilapi.xcertplay.orchestration.WirelessHotspotMode.WIFI_P2P : wirelessHotspotMode, (32768 & i4) != 0 ? null : str7, (65536 & i4) != 0 ? null : str8, (131072 & i4) != 0 ? com.shilapi.xcertplay.orchestration.ManualHotspotBand.AUTO : manualHotspotBand, (262144 & i4) != 0 ? 0 : i2, (524288 & i4) != 0 ? com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2 : manualHotspotSecurity, (1048576 & i4) != 0 ? null : str9, (2097152 & i4) != 0 ? null : str10, (4194304 & i4) != 0 ? false : z, (8388608 & i4) != 0 ? 0 : i3, (16777216 & i4) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str11, (33554432 & i4) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str12, (i4 & 67108864) != 0 ? null : str13);
    }

    public final java.util.List<com.shilapi.xcertplay.transport.UsbDeviceId> fpFetchHandsetDevices() {
        return this.iphoneDevices;
    }

    /* JADX INFO: renamed from: fpFetchMfiDest, reason: from getter */
    public final com.shilapi.xcertplay.orchestration.MfiTarget getMfiTarget() {
        return this.mfiTarget;
    }

    public final java.util.List<com.shilapi.xcertplay.transport.UsbDeviceId> fpFetchCh341Devices() {
        return this.ch341Devices;
    }

    /* JADX INFO: renamed from: fpFetchCh341MfiRewindGpio, reason: from getter */
    public final java.lang.Integer getCh341MfiResetGpio() {
        return this.ch341MfiResetGpio;
    }

    /* JADX INFO: renamed from: fpFetchLinuxI2CLoc, reason: from getter */
    public final java.lang.String getLinuxI2cPath() {
        return this.linuxI2cPath;
    }

    /* JADX INFO: renamed from: fpFetchPeerMfiSrv, reason: from getter */
    public final java.lang.String getRemoteMfiServer() {
        return this.remoteMfiServer;
    }

    /* JADX INFO: renamed from: fpFetchPeerMfiToken, reason: from getter */
    public final java.lang.String getRemoteMfiToken() {
        return this.remoteMfiToken;
    }

    /* JADX INFO: renamed from: fpFetchPeerMac, reason: from getter */
    public final byte[] getHostMac() {
        return this.hostMac;
    }

    /* JADX INFO: renamed from: fpFetchLinkNative, reason: from getter */
    public final java.lang.String getLinkLocal() {
        return this.linkLocal;
    }

    /* JADX INFO: renamed from: fpFetchIdentification, reason: from getter */
    public final com.shilapi.xcertplay.transport.Iap2IdentificationConfig getIdentification() {
        return this.identification;
    }

    /* JADX INFO: renamed from: fpFetchAvailableActiveMilliAmps, reason: from getter */
    public final int getAvailableCurrentMilliAmps() {
        return this.availableCurrentMilliAmps;
    }

    public final java.lang.String getLabel() {
        return this.label;
    }

    public final java.lang.String getHostName() {
        return this.hostName;
    }

    /* JADX INFO: renamed from: fpFetchLink, reason: from getter */
    public final com.shilapi.xcertplay.orchestration.CarPlayTransport getTransport() {
        return this.transport;
    }

    /* JADX INFO: renamed from: fpFetchRadioApProfile, reason: from getter */
    public final com.shilapi.xcertplay.orchestration.WirelessHotspotMode getWirelessHotspotMode() {
        return this.wirelessHotspotMode;
    }

    /* JADX INFO: renamed from: fpFetchCustomApSsid, reason: from getter */
    public final java.lang.String getManualHotspotSsid() {
        return this.manualHotspotSsid;
    }

    /* JADX INFO: renamed from: fpFetchCustomApPassphrase, reason: from getter */
    public final java.lang.String getManualHotspotPassphrase() {
        return this.manualHotspotPassphrase;
    }

    /* JADX INFO: renamed from: fpFetchCustomApFreq, reason: from getter */
    public final com.shilapi.xcertplay.orchestration.ManualHotspotBand getManualHotspotBand() {
        return this.manualHotspotBand;
    }

    /* JADX INFO: renamed from: fpFetchCustomApCh, reason: from getter */
    public final int getManualHotspotChannel() {
        return this.manualHotspotChannel;
    }

    /* JADX INFO: renamed from: fpFetchCustomApSecurity, reason: from getter */
    public final com.shilapi.xcertplay.orchestration.ManualHotspotSecurity getManualHotspotSecurity() {
        return this.manualHotspotSecurity;
    }

    /* JADX INFO: renamed from: fpFetchCustomApInterface, reason: from getter */
    public final java.lang.String getManualHotspotInterface() {
        return this.manualHotspotInterface;
    }

    /* JADX INFO: renamed from: fpFetchRadioBtNodeAddr, reason: from getter */
    public final java.lang.String getWirelessBluetoothDeviceAddress() {
        return this.wirelessBluetoothDeviceAddress;
    }

    /* JADX INFO: renamed from: fpFetchGeoReportingEnabled, reason: from getter */
    public final boolean getLocationReportingEnabled() {
        return this.locationReportingEnabled;
    }

    /* JADX INFO: renamed from: fpFetchWlanP2PPreferredCh, reason: from getter */
    public final int getWifiP2pPreferredChannel() {
        return this.wifiP2pPreferredChannel;
    }

    /* JADX INFO: renamed from: fpFetchExistingWlanSsid, reason: from getter */
    public final java.lang.String getExistingWifiSsid() {
        return this.existingWifiSsid;
    }

    /* JADX INFO: renamed from: fpFetchExistingWlanPassphrase, reason: from getter */
    public final java.lang.String getExistingWifiPassphrase() {
        return this.existingWifiPassphrase;
    }

    /* JADX INFO: renamed from: fpFetchExistingWlanInterface, reason: from getter */
    public final java.lang.String getExistingWifiInterface() {
        return this.existingWifiInterface;
    }

    /* JADX INFO: compiled from: CarPlayRuntimeConfig.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayRuntimeConfig$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "APPLE_VENDOR_ID", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEFAULT_AVAILABLE_CURRENT_MILLI_AMPS", "DEFAULT_HOST_MAC", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getDEFAULT_HOST_MAC", "()[B", "isLinkLocalIpv6", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final byte[] fpFetchMac() {
            return com.shilapi.xcertplay.orchestration.CarPlayRuntimeConfig.DEFAULT_HOST_MAC;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean fpVerifyLinkNativeIpv6(java.lang.String str) {
            java.lang.String str2 = str;
            if (!kotlin.text.StringsKt.contains$default(str2, '%', false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default(str2, (char) 0, false, 2, (java.lang.Object) null) && kotlin.text.StringsKt.contains$default(str2, ':', false, 2, (java.lang.Object) null)) {
                try {
                    java.net.InetAddress byName = java.net.InetAddress.getByName(str);
                    if ((byName instanceof java.net.Inet6Address) && ((java.net.Inet6Address) byName).isLinkLocalAddress()) {
                        return true;
                    }
                } catch (java.lang.Exception unused) {
                }
            }
            return false;
        }
    }
}
