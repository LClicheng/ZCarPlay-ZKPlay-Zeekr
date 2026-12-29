package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayConfig.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b@\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u0017\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u0017\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u0017\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\bHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010I\u001a\u00020\u000bHÆ\u0003J\t\u0010J\u001a\u00020\rHÆ\u0003J\t\u0010K\u001a\u00020\rHÆ\u0003J\t\u0010L\u001a\u00020\u000bHÆ\u0003J\t\u0010M\u001a\u00020\u000bHÆ\u0003J\t\u0010N\u001a\u00020\u000bHÆ\u0003J\t\u0010O\u001a\u00020\u000bHÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\u000f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017HÆ\u0003J\t\u0010T\u001a\u00020\u000bHÆ\u0003J\t\u0010U\u001a\u00020\u000bHÆ\u0003J\t\u0010V\u001a\u00020\u000bHÆ\u0003J\t\u0010W\u001a\u00020\u000bHÆ\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\r0\u0017HÆ\u0003J\u000f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\r0\u0017HÆ\u0003J\u000f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\r0\u0017HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010!HÆ\u0003J\u009f\u0002\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u00172\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u00172\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u00172\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!HÆ\u0001J\u0013\u0010]\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010_\u001a\u00020\rHÖ\u0001J\t\u0010`\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-R\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010-R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010%R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0019\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u0011\u0010\u001a\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b;\u0010-R\u0011\u0010\u001b\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010-R\u0011\u0010\u001c\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b=\u0010-R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\b\n\u0000\u001a\u0004\b>\u00109R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\b\n\u0000\u001a\u0004\b?\u00109R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\b\n\u0000\u001a\u0004\b@\u00109R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bA\u0010B¨\u0006a"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceId", "btMac", "sourceVersion", "main", "Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", "cluster", "rightHandDrive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "port", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "entertainmentSampleRate", "hevc", "disableAudioOutput", "microphone", "microphoneOpus", "manufacturer", "model", "oemLabel", "icons", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/AirPlayIcon;", "videoInCar", "mainBufferedAudio", "speechWithout8And16Khz", "callAtCallRate", "dolbyAudioFormats", "apacAudioFormats", "multichannelAacChannels", "mediaFormatProbe", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbe;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;ZIIZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/shilapi/xcertplay/airplay/MediaFormatProbe;)V", "getDeviceName", "()Ljava/lang/String;", "getDeviceId", "getBtMac", "getSourceVersion", "getMain", "()Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", "getCluster", "getRightHandDrive", "()Z", "getPort", "()I", "getEntertainmentSampleRate", "getHevc", "getDisableAudioOutput", "getMicrophone", "getMicrophoneOpus", "getManufacturer", "getModel", "getOemLabel", "getIcons", "()Ljava/util/List;", "getVideoInCar", "getMainBufferedAudio", "getSpeechWithout8And16Khz", "getCallAtCallRate", "getDolbyAudioFormats", "getApacAudioFormats", "getMultichannelAacChannels", "getMediaFormatProbe", "()Lcom/shilapi/xcertplay/airplay/MediaFormatProbe;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AirPlayConfig {
    private final java.util.List<java.lang.Integer> apacAudioFormats;
    private final java.lang.String btMac;
    private final boolean callAtCallRate;
    private final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig cluster;
    private final java.lang.String deviceId;
    private final java.lang.String deviceName;
    private final boolean disableAudioOutput;
    private final java.util.List<java.lang.Integer> dolbyAudioFormats;
    private final int entertainmentSampleRate;
    private final boolean hevc;
    private final java.util.List<com.shilapi.xcertplay.airplay.AirPlayIcon> icons;
    private final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig main;
    private final boolean mainBufferedAudio;
    private final java.lang.String manufacturer;
    private final com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe;
    private final boolean microphone;
    private final boolean microphoneOpus;
    private final java.lang.String model;
    private final java.util.List<java.lang.Integer> multichannelAacChannels;
    private final java.lang.String oemLabel;
    private final int port;
    private final boolean rightHandDrive;
    private final java.lang.String sourceVersion;
    private final boolean speechWithout8And16Khz;
    private final boolean videoInCar;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayConfig copy$default(com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig, com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig2, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4, boolean z5, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.util.List list, boolean z6, boolean z7, boolean z8, boolean z9, java.util.List list2, java.util.List list3, java.util.List list4, com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe, int i3, java.lang.Object obj) {
        com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe2;
        java.util.List list5;
        java.lang.String str8 = (i3 & 1) != 0 ? airPlayConfig.deviceName : str;
        java.lang.String str9 = (i3 & 2) != 0 ? airPlayConfig.deviceId : str2;
        java.lang.String str10 = (i3 & 4) != 0 ? airPlayConfig.btMac : str3;
        java.lang.String str11 = (i3 & 8) != 0 ? airPlayConfig.sourceVersion : str4;
        com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig3 = (i3 & 16) != 0 ? airPlayConfig.main : airPlayDisplayConfig;
        com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig4 = (i3 & 32) != 0 ? airPlayConfig.cluster : airPlayDisplayConfig2;
        boolean z10 = (i3 & 64) != 0 ? airPlayConfig.rightHandDrive : z;
        int i4 = (i3 & 128) != 0 ? airPlayConfig.port : i;
        int i5 = (i3 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? airPlayConfig.entertainmentSampleRate : i2;
        boolean z11 = (i3 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? airPlayConfig.hevc : z2;
        boolean z12 = (i3 & 1024) != 0 ? airPlayConfig.disableAudioOutput : z3;
        boolean z13 = (i3 & 2048) != 0 ? airPlayConfig.microphone : z4;
        boolean z14 = (i3 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? airPlayConfig.microphoneOpus : z5;
        java.lang.String str12 = (i3 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? airPlayConfig.manufacturer : str5;
        java.lang.String str13 = str8;
        java.lang.String str14 = (i3 & 16384) != 0 ? airPlayConfig.model : str6;
        java.lang.String str15 = (i3 & 32768) != 0 ? airPlayConfig.oemLabel : str7;
        java.util.List list6 = (i3 & 65536) != 0 ? airPlayConfig.icons : list;
        boolean z15 = (i3 & 131072) != 0 ? airPlayConfig.videoInCar : z6;
        boolean z16 = (i3 & 262144) != 0 ? airPlayConfig.mainBufferedAudio : z7;
        boolean z17 = (i3 & 524288) != 0 ? airPlayConfig.speechWithout8And16Khz : z8;
        boolean z18 = (i3 & 1048576) != 0 ? airPlayConfig.callAtCallRate : z9;
        java.util.List list7 = (i3 & com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.DEFAULT_MAXIMUM_ARTWORK_BYTES) != 0 ? airPlayConfig.dolbyAudioFormats : list2;
        java.util.List list8 = (i3 & 4194304) != 0 ? airPlayConfig.apacAudioFormats : list3;
        java.util.List list9 = (i3 & 8388608) != 0 ? airPlayConfig.multichannelAacChannels : list4;
        if ((i3 & com.shilapi.xcertplay.adb.AdbPacket.VERSION) != 0) {
            list5 = list9;
            mediaFormatProbe2 = airPlayConfig.mediaFormatProbe;
        } else {
            mediaFormatProbe2 = mediaFormatProbe;
            list5 = list9;
        }
        return airPlayConfig.copy(str13, str9, str10, str11, airPlayDisplayConfig3, airPlayDisplayConfig4, z10, i4, i5, z11, z12, z13, z14, str12, str14, str15, list6, z15, z16, z17, z18, list7, list8, list5, mediaFormatProbe2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getDeviceName() {
        return this.deviceName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getHevc() {
        return this.hevc;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getDisableAudioOutput() {
        return this.disableAudioOutput;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getMicrophone() {
        return this.microphone;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getMicrophoneOpus() {
        return this.microphoneOpus;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final java.lang.String getManufacturer() {
        return this.manufacturer;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final java.lang.String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final java.lang.String getOemLabel() {
        return this.oemLabel;
    }

    public final java.util.List<com.shilapi.xcertplay.airplay.AirPlayIcon> component17() {
        return this.icons;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getVideoInCar() {
        return this.videoInCar;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getMainBufferedAudio() {
        return this.mainBufferedAudio;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getSpeechWithout8And16Khz() {
        return this.speechWithout8And16Khz;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getCallAtCallRate() {
        return this.callAtCallRate;
    }

    public final java.util.List<java.lang.Integer> component22() {
        return this.dolbyAudioFormats;
    }

    public final java.util.List<java.lang.Integer> component23() {
        return this.apacAudioFormats;
    }

    public final java.util.List<java.lang.Integer> component24() {
        return this.multichannelAacChannels;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final com.shilapi.xcertplay.airplay.MediaFormatProbe getMediaFormatProbe() {
        return this.mediaFormatProbe;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getBtMac() {
        return this.btMac;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.String getSourceVersion() {
        return this.sourceVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig getMain() {
        return this.main;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig getCluster() {
        return this.cluster;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getRightHandDrive() {
        return this.rightHandDrive;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getEntertainmentSampleRate() {
        return this.entertainmentSampleRate;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayConfig copy(java.lang.String deviceName, java.lang.String deviceId, java.lang.String btMac, java.lang.String sourceVersion, com.shilapi.xcertplay.airplay.AirPlayDisplayConfig main, com.shilapi.xcertplay.airplay.AirPlayDisplayConfig cluster, boolean rightHandDrive, int port, int entertainmentSampleRate, boolean hevc, boolean disableAudioOutput, boolean microphone, boolean microphoneOpus, java.lang.String manufacturer, java.lang.String model, java.lang.String oemLabel, java.util.List<com.shilapi.xcertplay.airplay.AirPlayIcon> icons, boolean videoInCar, boolean mainBufferedAudio, boolean speechWithout8And16Khz, boolean callAtCallRate, java.util.List<java.lang.Integer> dolbyAudioFormats, java.util.List<java.lang.Integer> apacAudioFormats, java.util.List<java.lang.Integer> multichannelAacChannels, com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(btMac, "btMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sourceVersion, "sourceVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(main, "main");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(model, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(oemLabel, "oemLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(icons, "icons");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dolbyAudioFormats, "dolbyAudioFormats");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apacAudioFormats, "apacAudioFormats");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(multichannelAacChannels, "multichannelAacChannels");
        return new com.shilapi.xcertplay.airplay.AirPlayConfig(deviceName, deviceId, btMac, sourceVersion, main, cluster, rightHandDrive, port, entertainmentSampleRate, hevc, disableAudioOutput, microphone, microphoneOpus, manufacturer, model, oemLabel, icons, videoInCar, mainBufferedAudio, speechWithout8And16Khz, callAtCallRate, dolbyAudioFormats, apacAudioFormats, multichannelAacChannels, mediaFormatProbe);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.airplay.AirPlayConfig)) {
            return false;
        }
        com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig = (com.shilapi.xcertplay.airplay.AirPlayConfig) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.deviceName, airPlayConfig.deviceName) && kotlin.jvm.internal.Intrinsics.areEqual(this.deviceId, airPlayConfig.deviceId) && kotlin.jvm.internal.Intrinsics.areEqual(this.btMac, airPlayConfig.btMac) && kotlin.jvm.internal.Intrinsics.areEqual(this.sourceVersion, airPlayConfig.sourceVersion) && kotlin.jvm.internal.Intrinsics.areEqual(this.main, airPlayConfig.main) && kotlin.jvm.internal.Intrinsics.areEqual(this.cluster, airPlayConfig.cluster) && this.rightHandDrive == airPlayConfig.rightHandDrive && this.port == airPlayConfig.port && this.entertainmentSampleRate == airPlayConfig.entertainmentSampleRate && this.hevc == airPlayConfig.hevc && this.disableAudioOutput == airPlayConfig.disableAudioOutput && this.microphone == airPlayConfig.microphone && this.microphoneOpus == airPlayConfig.microphoneOpus && kotlin.jvm.internal.Intrinsics.areEqual(this.manufacturer, airPlayConfig.manufacturer) && kotlin.jvm.internal.Intrinsics.areEqual(this.model, airPlayConfig.model) && kotlin.jvm.internal.Intrinsics.areEqual(this.oemLabel, airPlayConfig.oemLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.icons, airPlayConfig.icons) && this.videoInCar == airPlayConfig.videoInCar && this.mainBufferedAudio == airPlayConfig.mainBufferedAudio && this.speechWithout8And16Khz == airPlayConfig.speechWithout8And16Khz && this.callAtCallRate == airPlayConfig.callAtCallRate && kotlin.jvm.internal.Intrinsics.areEqual(this.dolbyAudioFormats, airPlayConfig.dolbyAudioFormats) && kotlin.jvm.internal.Intrinsics.areEqual(this.apacAudioFormats, airPlayConfig.apacAudioFormats) && kotlin.jvm.internal.Intrinsics.areEqual(this.multichannelAacChannels, airPlayConfig.multichannelAacChannels) && kotlin.jvm.internal.Intrinsics.areEqual(this.mediaFormatProbe, airPlayConfig.mediaFormatProbe);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.deviceName.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.btMac.hashCode()) * 31) + this.sourceVersion.hashCode()) * 31) + this.main.hashCode()) * 31;
        com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig = this.cluster;
        int iHashCode2 = (((((((((((((((((((((((((((((((((((((iHashCode + (airPlayDisplayConfig == null ? 0 : airPlayDisplayConfig.hashCode())) * 31) + java.lang.Boolean.hashCode(this.rightHandDrive)) * 31) + java.lang.Integer.hashCode(this.port)) * 31) + java.lang.Integer.hashCode(this.entertainmentSampleRate)) * 31) + java.lang.Boolean.hashCode(this.hevc)) * 31) + java.lang.Boolean.hashCode(this.disableAudioOutput)) * 31) + java.lang.Boolean.hashCode(this.microphone)) * 31) + java.lang.Boolean.hashCode(this.microphoneOpus)) * 31) + this.manufacturer.hashCode()) * 31) + this.model.hashCode()) * 31) + this.oemLabel.hashCode()) * 31) + this.icons.hashCode()) * 31) + java.lang.Boolean.hashCode(this.videoInCar)) * 31) + java.lang.Boolean.hashCode(this.mainBufferedAudio)) * 31) + java.lang.Boolean.hashCode(this.speechWithout8And16Khz)) * 31) + java.lang.Boolean.hashCode(this.callAtCallRate)) * 31) + this.dolbyAudioFormats.hashCode()) * 31) + this.apacAudioFormats.hashCode()) * 31) + this.multichannelAacChannels.hashCode()) * 31;
        com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe = this.mediaFormatProbe;
        return iHashCode2 + (mediaFormatProbe != null ? mediaFormatProbe.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "AirPlayConfig(deviceName=" + this.deviceName + ", deviceId=" + this.deviceId + ", btMac=" + this.btMac + ", sourceVersion=" + this.sourceVersion + ", main=" + this.main + ", cluster=" + this.cluster + ", rightHandDrive=" + this.rightHandDrive + ", port=" + this.port + ", entertainmentSampleRate=" + this.entertainmentSampleRate + ", hevc=" + this.hevc + ", disableAudioOutput=" + this.disableAudioOutput + ", microphone=" + this.microphone + ", microphoneOpus=" + this.microphoneOpus + ", manufacturer=" + this.manufacturer + ", model=" + this.model + ", oemLabel=" + this.oemLabel + ", icons=" + this.icons + ", videoInCar=" + this.videoInCar + ", mainBufferedAudio=" + this.mainBufferedAudio + ", speechWithout8And16Khz=" + this.speechWithout8And16Khz + ", callAtCallRate=" + this.callAtCallRate + ", dolbyAudioFormats=" + this.dolbyAudioFormats + ", apacAudioFormats=" + this.apacAudioFormats + ", multichannelAacChannels=" + this.multichannelAacChannels + ", mediaFormatProbe=" + this.mediaFormatProbe + ")";
    }

    public AirPlayConfig(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig, com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig2, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4, boolean z5, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.util.List<com.shilapi.xcertplay.airplay.AirPlayIcon> list, boolean z6, boolean z7, boolean z8, boolean z9, java.util.List<java.lang.Integer> list2, java.util.List<java.lang.Integer> list3, java.util.List<java.lang.Integer> list4, com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "deviceName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "deviceId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "btMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "sourceVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayDisplayConfig, "main");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "manufacturer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str7, "oemLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "icons");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list2, "dolbyAudioFormats");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list3, "apacAudioFormats");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list4, "multichannelAacChannels");
        this.deviceName = str;
        this.deviceId = str2;
        this.btMac = str3;
        this.sourceVersion = str4;
        this.main = airPlayDisplayConfig;
        this.cluster = airPlayDisplayConfig2;
        this.rightHandDrive = z;
        this.port = i;
        this.entertainmentSampleRate = i2;
        this.hevc = z2;
        this.disableAudioOutput = z3;
        this.microphone = z4;
        this.microphoneOpus = z5;
        this.manufacturer = str5;
        this.model = str6;
        this.oemLabel = str7;
        this.icons = list;
        this.videoInCar = z6;
        this.mainBufferedAudio = z7;
        this.speechWithout8And16Khz = z8;
        this.callAtCallRate = z9;
        this.dolbyAudioFormats = list2;
        this.apacAudioFormats = list3;
        this.multichannelAacChannels = list4;
        this.mediaFormatProbe = mediaFormatProbe;
    }

    public /* synthetic */ AirPlayConfig(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig, com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig2, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4, boolean z5, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.util.List list, boolean z6, boolean z7, boolean z8, boolean z9, java.util.List list2, java.util.List list3, java.util.List list4, com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, airPlayDisplayConfig, (i3 & 32) != 0 ? null : airPlayDisplayConfig2, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? 7000 : i, (i3 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? 48000 : i2, (i3 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? false : z2, (i3 & 1024) != 0 ? false : z3, (i3 & 2048) != 0 ? false : z4, (i3 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? true : z5, (i3 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? "xcertplay" : str5, (i3 & 16384) != 0 ? "xcertplay" : str6, (32768 & i3) != 0 ? "xcertplay" : str7, (65536 & i3) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list, (131072 & i3) != 0 ? false : z6, (262144 & i3) != 0 ? false : z7, (524288 & i3) != 0 ? false : z8, (1048576 & i3) != 0 ? false : z9, (2097152 & i3) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list2, (4194304 & i3) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list3, (8388608 & i3) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list4, (i3 & com.shilapi.xcertplay.adb.AdbPacket.VERSION) != 0 ? null : mediaFormatProbe);
    }

    public final java.lang.String getDeviceName() {
        return this.deviceName;
    }

    public final java.lang.String getDeviceId() {
        return this.deviceId;
    }

    public final java.lang.String fpFetchBtMac() {
        return this.btMac;
    }

    public final java.lang.String fpFetchOriginRev() {
        return this.sourceVersion;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig getMain() {
        return this.main;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig fpFetchDash() {
        return this.cluster;
    }

    public final boolean fpFetchRhHandDrive() {
        return this.rightHandDrive;
    }

    public final int getPort() {
        return this.port;
    }

    public final int fpFetchEntertainmentSampleFreq() {
        return this.entertainmentSampleRate;
    }

    public final boolean fpFetchHevc() {
        return this.hevc;
    }

    public final boolean fpFetchSuspendSoundOut() {
        return this.disableAudioOutput;
    }

    public final boolean fpFetchCapture() {
        return this.microphone;
    }

    public final boolean fpFetchCaptureOpus() {
        return this.microphoneOpus;
    }

    public final java.lang.String getManufacturer() {
        return this.manufacturer;
    }

    public final java.lang.String getModel() {
        return this.model;
    }

    public final java.lang.String fpFetchOemCaption() {
        return this.oemLabel;
    }

    public final java.util.List<com.shilapi.xcertplay.airplay.AirPlayIcon> fpFetchIcons() {
        return this.icons;
    }

    public final boolean fpFetchVisualInAuto() {
        return this.videoInCar;
    }

    public final boolean fpFetchMainBufferedSound() {
        return this.mainBufferedAudio;
    }

    public final boolean fpFetchSpeechWithout8And16Khz() {
        return this.speechWithout8And16Khz;
    }

    public final boolean fpFetchCallAtCallFreq() {
        return this.callAtCallRate;
    }

    public final java.util.List<java.lang.Integer> fpFetchAtmosSoundFormats() {
        return this.dolbyAudioFormats;
    }

    public final java.util.List<java.lang.Integer> fpFetchApacSoundFormats() {
        return this.apacAudioFormats;
    }

    public final java.util.List<java.lang.Integer> getMultichannelAacChannels() {
        return this.multichannelAacChannels;
    }

    public final com.shilapi.xcertplay.airplay.MediaFormatProbe fpFetchMediaShapeProbe() {
        return this.mediaFormatProbe;
    }
}
