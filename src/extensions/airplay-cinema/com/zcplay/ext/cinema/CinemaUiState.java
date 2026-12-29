package com.zcplay.ext.cinema;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaSessionController.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\bY\b\u0080\b\u0018\u00002\u00020\u0001Bñ\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\r\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0007\u0012\b\b\u0002\u0010 \u001a\u00020\u000f\u0012\b\b\u0002\u0010!\u001a\u00020\u000f\u0012\b\b\u0002\u0010\"\u001a\u00020\u0007\u0012\b\b\u0002\u0010#\u001a\u00020$\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0007\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0007\u0012\b\b\u0002\u0010)\u001a\u00020\u0007\u0012\b\b\u0002\u0010*\u001a\u00020\u0007\u0012\b\b\u0002\u0010+\u001a\u00020\u0007\u0012\b\b\u0002\u0010,\u001a\u00020\u0007\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0005HÆ\u0003J\t\u0010`\u001a\u00020\u0007HÆ\u0003J\t\u0010a\u001a\u00020\u0007HÆ\u0003J\t\u0010b\u001a\u00020\u0007HÆ\u0003J\t\u0010c\u001a\u00020\u0007HÆ\u0003J\t\u0010d\u001a\u00020\u0007HÆ\u0003J\t\u0010e\u001a\u00020\rHÆ\u0003J\t\u0010f\u001a\u00020\u000fHÆ\u0003J\t\u0010g\u001a\u00020\u000fHÆ\u0003J\t\u0010h\u001a\u00020\u000fHÆ\u0003J\t\u0010i\u001a\u00020\u000fHÆ\u0003J\t\u0010j\u001a\u00020\u000fHÆ\u0003J\t\u0010k\u001a\u00020\u0015HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\rHÆ\u0003J\t\u0010o\u001a\u00020\rHÆ\u0003J\t\u0010p\u001a\u00020\u001bHÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u0003HÆ\u0003J\t\u0010t\u001a\u00020\u0007HÆ\u0003J\t\u0010u\u001a\u00020\u000fHÆ\u0003J\t\u0010v\u001a\u00020\u000fHÆ\u0003J\t\u0010w\u001a\u00020\u0007HÆ\u0003J\t\u0010x\u001a\u00020$HÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\t\u0010z\u001a\u00020\u0007HÆ\u0003J\t\u0010{\u001a\u00020\u0003HÆ\u0003J\t\u0010|\u001a\u00020\u0007HÆ\u0003J\t\u0010}\u001a\u00020\u0007HÆ\u0003J\t\u0010~\u001a\u00020\u0007HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0007HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010.HÆ\u0003Jô\u0002\u0010\u0082\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u000f2\b\b\u0002\u0010!\u001a\u00020\u000f2\b\b\u0002\u0010\"\u001a\u00020\u00072\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00072\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020\u00072\b\b\u0002\u0010,\u001a\u00020\u00072\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.HÆ\u0001J\u0015\u0010\u0083\u0001\u001a\u00020\u00032\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0085\u0001\u001a\u00020\u000fHÖ\u0001J\n\u0010\u0086\u0001\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b7\u00106R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b9\u00106R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b:\u00106R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b?\u0010>R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b@\u0010>R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bA\u0010>R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bB\u0010>R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u00102R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u00102R\u0011\u0010\u0018\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bF\u0010<R\u0011\u0010\u0019\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bG\u0010<R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u00102R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u00102R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u00102R\u0011\u0010\u001f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bL\u00106R\u0011\u0010 \u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bM\u0010>R\u0011\u0010!\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bN\u0010>R\u0011\u0010\"\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bO\u00106R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u00102R\u0011\u0010&\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bS\u00106R\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u00102R\u0011\u0010(\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bU\u00106R\u0011\u0010)\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bV\u00106R\u0011\u0010*\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bW\u00106R\u0011\u0010+\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bX\u00106R\u0011\u0010,\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bY\u00106R\u0013\u0010-\u001a\u0004\u0018\u00010.¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0011\u0010\\\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b]\u00102¨\u0006\u0087\u0001"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaUiState;", "", "receiverRunning", "", "mode", "Lcom/zcplay/ext/cinema/CinemaMode;", "deviceName", "", "title", "subtitle", "lanIp", "webCastUrl", "sourceRevision", "", "airplayPort", "", "dlnaPort", "videoWidth", "videoHeight", "videoRotationDegrees", "videoScaleMode", "Lcom/zcplay/ext/cinema/CinemaVideoScaleMode;", "audioMutedByFocus", "isPlaying", "positionMs", "durationMs", "playbackSpeed", "", "isLiveStream", "surroundEnabled", "surroundPluginInstalled", "channelLabel", "activeDisplayId", "secondaryPresentationDisplayId", "secondaryPresentationLabel", "mirrorLibrary", "Lcom/zcplay/ext/cinema/MirrorLibraryState;", "airplayListening", "airplayBindError", "mdnsActive", "mdnsStatus", "mdnsMode", "handshakeHint", "playbackBanner", "displayError", "photoBytes", "", "<init>", "(ZLcom/zcplay/ext/cinema/CinemaMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIIIIILcom/zcplay/ext/cinema/CinemaVideoScaleMode;ZZJJFZZZLjava/lang/String;IILjava/lang/String;Lcom/zcplay/ext/cinema/MirrorLibraryState;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V", "getReceiverRunning", "()Z", "getMode", "()Lcom/zcplay/ext/cinema/CinemaMode;", "getDeviceName", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getLanIp", "getWebCastUrl", "getSourceRevision", "()J", "getAirplayPort", "()I", "getDlnaPort", "getVideoWidth", "getVideoHeight", "getVideoRotationDegrees", "getVideoScaleMode", "()Lcom/zcplay/ext/cinema/CinemaVideoScaleMode;", "getAudioMutedByFocus", "getPositionMs", "getDurationMs", "getPlaybackSpeed", "()F", "getSurroundEnabled", "getSurroundPluginInstalled", "getChannelLabel", "getActiveDisplayId", "getSecondaryPresentationDisplayId", "getSecondaryPresentationLabel", "getMirrorLibrary", "()Lcom/zcplay/ext/cinema/MirrorLibraryState;", "getAirplayListening", "getAirplayBindError", "getMdnsActive", "getMdnsStatus", "getMdnsMode", "getHandshakeHint", "getPlaybackBanner", "getDisplayError", "getPhotoBytes", "()[B", "canAdjustPlaybackSpeed", "getCanAdjustPlaybackSpeed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "copy", "equals", "other", "hashCode", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CinemaUiState {
    private final int activeDisplayId;
    private final String airplayBindError;
    private final boolean airplayListening;
    private final int airplayPort;
    private final boolean audioMutedByFocus;
    private final String channelLabel;
    private final String deviceName;
    private final String displayError;
    private final int dlnaPort;
    private final long durationMs;
    private final String handshakeHint;
    private final boolean isLiveStream;
    private final boolean isPlaying;
    private final String lanIp;
    private final boolean mdnsActive;
    private final String mdnsMode;
    private final String mdnsStatus;
    private final MirrorLibraryState mirrorLibrary;
    private final CinemaMode mode;
    private final byte[] photoBytes;
    private final String playbackBanner;
    private final float playbackSpeed;
    private final long positionMs;
    private final boolean receiverRunning;
    private final int secondaryPresentationDisplayId;
    private final String secondaryPresentationLabel;
    private final long sourceRevision;
    private final String subtitle;
    private final boolean surroundEnabled;
    private final boolean surroundPluginInstalled;
    private final String title;
    private final int videoHeight;
    private final int videoRotationDegrees;
    private final CinemaVideoScaleMode videoScaleMode;
    private final int videoWidth;
    private final String webCastUrl;

    public CinemaUiState() {
        this(false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -1, 15, null);
    }

    public static /* synthetic */ CinemaUiState copy$default(CinemaUiState cinemaUiState, boolean z, CinemaMode cinemaMode, String str, String str2, String str3, String str4, String str5, long j, int i, int i2, int i3, int i4, int i5, CinemaVideoScaleMode cinemaVideoScaleMode, boolean z2, boolean z3, long j2, long j3, float f, boolean z4, boolean z5, boolean z6, String str6, int i6, int i7, String str7, MirrorLibraryState mirrorLibraryState, boolean z7, String str8, boolean z8, String str9, String str10, String str11, String str12, String str13, byte[] bArr, int i8, int i9, Object obj) {
        byte[] bArr2;
        String str14;
        boolean z9 = (i8 & 1) != 0 ? cinemaUiState.receiverRunning : z;
        CinemaMode cinemaMode2 = (i8 & 2) != 0 ? cinemaUiState.mode : cinemaMode;
        String str15 = (i8 & 4) != 0 ? cinemaUiState.deviceName : str;
        String str16 = (i8 & 8) != 0 ? cinemaUiState.title : str2;
        String str17 = (i8 & 16) != 0 ? cinemaUiState.subtitle : str3;
        String str18 = (i8 & 32) != 0 ? cinemaUiState.lanIp : str4;
        String str19 = (i8 & 64) != 0 ? cinemaUiState.webCastUrl : str5;
        long j4 = (i8 & 128) != 0 ? cinemaUiState.sourceRevision : j;
        int i10 = (i8 & 256) != 0 ? cinemaUiState.airplayPort : i;
        int i11 = (i8 & 512) != 0 ? cinemaUiState.dlnaPort : i2;
        int i12 = (i8 & 1024) != 0 ? cinemaUiState.videoWidth : i3;
        int i13 = (i8 & 2048) != 0 ? cinemaUiState.videoHeight : i4;
        int i14 = (i8 & 4096) != 0 ? cinemaUiState.videoRotationDegrees : i5;
        boolean z10 = z9;
        CinemaVideoScaleMode cinemaVideoScaleMode2 = (i8 & 8192) != 0 ? cinemaUiState.videoScaleMode : cinemaVideoScaleMode;
        boolean z11 = (i8 & 16384) != 0 ? cinemaUiState.audioMutedByFocus : z2;
        boolean z12 = (i8 & 32768) != 0 ? cinemaUiState.isPlaying : z3;
        boolean z13 = z11;
        long j5 = (i8 & 65536) != 0 ? cinemaUiState.positionMs : j2;
        long j6 = (i8 & 131072) != 0 ? cinemaUiState.durationMs : j3;
        float f2 = (i8 & 262144) != 0 ? cinemaUiState.playbackSpeed : f;
        boolean z14 = (i8 & CinemaVideoWorker.MAX_POOL_BUFFER_BYTES) != 0 ? cinemaUiState.isLiveStream : z4;
        float f3 = f2;
        boolean z15 = (i8 & 1048576) != 0 ? cinemaUiState.surroundEnabled : z5;
        boolean z16 = (i8 & CinemaPlaylistReader.MAX_BYTES) != 0 ? cinemaUiState.surroundPluginInstalled : z6;
        String str20 = (i8 & 4194304) != 0 ? cinemaUiState.channelLabel : str6;
        int i15 = (i8 & 8388608) != 0 ? cinemaUiState.activeDisplayId : i6;
        int i16 = (i8 & CinemaVideoWorker.DEFAULT_MAX_QUEUED_BYTES) != 0 ? cinemaUiState.secondaryPresentationDisplayId : i7;
        String str21 = (i8 & 33554432) != 0 ? cinemaUiState.secondaryPresentationLabel : str7;
        MirrorLibraryState mirrorLibraryState2 = (i8 & 67108864) != 0 ? cinemaUiState.mirrorLibrary : mirrorLibraryState;
        boolean z17 = (i8 & 134217728) != 0 ? cinemaUiState.airplayListening : z7;
        String str22 = (i8 & 268435456) != 0 ? cinemaUiState.airplayBindError : str8;
        boolean z18 = (i8 & 536870912) != 0 ? cinemaUiState.mdnsActive : z8;
        String str23 = (i8 & 1073741824) != 0 ? cinemaUiState.mdnsStatus : str9;
        String str24 = (i8 & Integer.MIN_VALUE) != 0 ? cinemaUiState.mdnsMode : str10;
        String str25 = (i9 & 1) != 0 ? cinemaUiState.handshakeHint : str11;
        String str26 = (i9 & 2) != 0 ? cinemaUiState.playbackBanner : str12;
        String str27 = (i9 & 4) != 0 ? cinemaUiState.displayError : str13;
        if ((i9 & 8) != 0) {
            str14 = str27;
            bArr2 = cinemaUiState.photoBytes;
        } else {
            bArr2 = bArr;
            str14 = str27;
        }
        return cinemaUiState.copy(z10, cinemaMode2, str15, str16, str17, str18, str19, j4, i10, i11, i12, i13, i14, cinemaVideoScaleMode2, z13, z12, j5, j6, f3, z14, z15, z16, str20, i15, i16, str21, mirrorLibraryState2, z17, str22, z18, str23, str24, str25, str26, str14, bArr2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getReceiverRunning() {
        return this.receiverRunning;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getDlnaPort() {
        return this.dlnaPort;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getVideoWidth() {
        return this.videoWidth;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getVideoHeight() {
        return this.videoHeight;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getVideoRotationDegrees() {
        return this.videoRotationDegrees;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CinemaVideoScaleMode getVideoScaleMode() {
        return this.videoScaleMode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getAudioMutedByFocus() {
        return this.audioMutedByFocus;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsPlaying() {
        return this.isPlaying;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final long getPositionMs() {
        return this.positionMs;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final float getPlaybackSpeed() {
        return this.playbackSpeed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CinemaMode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsLiveStream() {
        return this.isLiveStream;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getSurroundEnabled() {
        return this.surroundEnabled;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getSurroundPluginInstalled() {
        return this.surroundPluginInstalled;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getChannelLabel() {
        return this.channelLabel;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getActiveDisplayId() {
        return this.activeDisplayId;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getSecondaryPresentationDisplayId() {
        return this.secondaryPresentationDisplayId;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getSecondaryPresentationLabel() {
        return this.secondaryPresentationLabel;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final MirrorLibraryState getMirrorLibrary() {
        return this.mirrorLibrary;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getAirplayListening() {
        return this.airplayListening;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getAirplayBindError() {
        return this.airplayBindError;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final boolean getMdnsActive() {
        return this.mdnsActive;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getMdnsStatus() {
        return this.mdnsStatus;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getMdnsMode() {
        return this.mdnsMode;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getHandshakeHint() {
        return this.handshakeHint;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getPlaybackBanner() {
        return this.playbackBanner;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getDisplayError() {
        return this.displayError;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final byte[] getPhotoBytes() {
        return this.photoBytes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLanIp() {
        return this.lanIp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getWebCastUrl() {
        return this.webCastUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getSourceRevision() {
        return this.sourceRevision;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getAirplayPort() {
        return this.airplayPort;
    }

    public final CinemaUiState copy(boolean receiverRunning, CinemaMode mode, String deviceName, String title, String subtitle, String lanIp, String webCastUrl, long sourceRevision, int airplayPort, int dlnaPort, int videoWidth, int videoHeight, int videoRotationDegrees, CinemaVideoScaleMode videoScaleMode, boolean audioMutedByFocus, boolean isPlaying, long positionMs, long durationMs, float playbackSpeed, boolean isLiveStream, boolean surroundEnabled, boolean surroundPluginInstalled, String channelLabel, int activeDisplayId, int secondaryPresentationDisplayId, String secondaryPresentationLabel, MirrorLibraryState mirrorLibrary, boolean airplayListening, String airplayBindError, boolean mdnsActive, String mdnsStatus, String mdnsMode, String handshakeHint, String playbackBanner, String displayError, byte[] photoBytes) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(lanIp, "lanIp");
        Intrinsics.checkNotNullParameter(webCastUrl, "webCastUrl");
        Intrinsics.checkNotNullParameter(videoScaleMode, "videoScaleMode");
        Intrinsics.checkNotNullParameter(channelLabel, "channelLabel");
        Intrinsics.checkNotNullParameter(secondaryPresentationLabel, "secondaryPresentationLabel");
        Intrinsics.checkNotNullParameter(mirrorLibrary, "mirrorLibrary");
        Intrinsics.checkNotNullParameter(airplayBindError, "airplayBindError");
        Intrinsics.checkNotNullParameter(mdnsStatus, "mdnsStatus");
        Intrinsics.checkNotNullParameter(mdnsMode, "mdnsMode");
        Intrinsics.checkNotNullParameter(handshakeHint, "handshakeHint");
        Intrinsics.checkNotNullParameter(playbackBanner, "playbackBanner");
        Intrinsics.checkNotNullParameter(displayError, "displayError");
        return new CinemaUiState(receiverRunning, mode, deviceName, title, subtitle, lanIp, webCastUrl, sourceRevision, airplayPort, dlnaPort, videoWidth, videoHeight, videoRotationDegrees, videoScaleMode, audioMutedByFocus, isPlaying, positionMs, durationMs, playbackSpeed, isLiveStream, surroundEnabled, surroundPluginInstalled, channelLabel, activeDisplayId, secondaryPresentationDisplayId, secondaryPresentationLabel, mirrorLibrary, airplayListening, airplayBindError, mdnsActive, mdnsStatus, mdnsMode, handshakeHint, playbackBanner, displayError, photoBytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CinemaUiState)) {
            return false;
        }
        CinemaUiState cinemaUiState = (CinemaUiState) other;
        return this.receiverRunning == cinemaUiState.receiverRunning && this.mode == cinemaUiState.mode && Intrinsics.areEqual(this.deviceName, cinemaUiState.deviceName) && Intrinsics.areEqual(this.title, cinemaUiState.title) && Intrinsics.areEqual(this.subtitle, cinemaUiState.subtitle) && Intrinsics.areEqual(this.lanIp, cinemaUiState.lanIp) && Intrinsics.areEqual(this.webCastUrl, cinemaUiState.webCastUrl) && this.sourceRevision == cinemaUiState.sourceRevision && this.airplayPort == cinemaUiState.airplayPort && this.dlnaPort == cinemaUiState.dlnaPort && this.videoWidth == cinemaUiState.videoWidth && this.videoHeight == cinemaUiState.videoHeight && this.videoRotationDegrees == cinemaUiState.videoRotationDegrees && this.videoScaleMode == cinemaUiState.videoScaleMode && this.audioMutedByFocus == cinemaUiState.audioMutedByFocus && this.isPlaying == cinemaUiState.isPlaying && this.positionMs == cinemaUiState.positionMs && this.durationMs == cinemaUiState.durationMs && Float.compare(this.playbackSpeed, cinemaUiState.playbackSpeed) == 0 && this.isLiveStream == cinemaUiState.isLiveStream && this.surroundEnabled == cinemaUiState.surroundEnabled && this.surroundPluginInstalled == cinemaUiState.surroundPluginInstalled && Intrinsics.areEqual(this.channelLabel, cinemaUiState.channelLabel) && this.activeDisplayId == cinemaUiState.activeDisplayId && this.secondaryPresentationDisplayId == cinemaUiState.secondaryPresentationDisplayId && Intrinsics.areEqual(this.secondaryPresentationLabel, cinemaUiState.secondaryPresentationLabel) && this.mirrorLibrary == cinemaUiState.mirrorLibrary && this.airplayListening == cinemaUiState.airplayListening && Intrinsics.areEqual(this.airplayBindError, cinemaUiState.airplayBindError) && this.mdnsActive == cinemaUiState.mdnsActive && Intrinsics.areEqual(this.mdnsStatus, cinemaUiState.mdnsStatus) && Intrinsics.areEqual(this.mdnsMode, cinemaUiState.mdnsMode) && Intrinsics.areEqual(this.handshakeHint, cinemaUiState.handshakeHint) && Intrinsics.areEqual(this.playbackBanner, cinemaUiState.playbackBanner) && Intrinsics.areEqual(this.displayError, cinemaUiState.displayError) && Intrinsics.areEqual(this.photoBytes, cinemaUiState.photoBytes);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.receiverRunning) * 31) + this.mode.hashCode()) * 31) + this.deviceName.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.lanIp.hashCode()) * 31) + this.webCastUrl.hashCode()) * 31) + Long.hashCode(this.sourceRevision)) * 31) + Integer.hashCode(this.airplayPort)) * 31) + Integer.hashCode(this.dlnaPort)) * 31) + Integer.hashCode(this.videoWidth)) * 31) + Integer.hashCode(this.videoHeight)) * 31) + Integer.hashCode(this.videoRotationDegrees)) * 31) + this.videoScaleMode.hashCode()) * 31) + Boolean.hashCode(this.audioMutedByFocus)) * 31) + Boolean.hashCode(this.isPlaying)) * 31) + Long.hashCode(this.positionMs)) * 31) + Long.hashCode(this.durationMs)) * 31) + Float.hashCode(this.playbackSpeed)) * 31) + Boolean.hashCode(this.isLiveStream)) * 31) + Boolean.hashCode(this.surroundEnabled)) * 31) + Boolean.hashCode(this.surroundPluginInstalled)) * 31) + this.channelLabel.hashCode()) * 31) + Integer.hashCode(this.activeDisplayId)) * 31) + Integer.hashCode(this.secondaryPresentationDisplayId)) * 31) + this.secondaryPresentationLabel.hashCode()) * 31) + this.mirrorLibrary.hashCode()) * 31) + Boolean.hashCode(this.airplayListening)) * 31) + this.airplayBindError.hashCode()) * 31) + Boolean.hashCode(this.mdnsActive)) * 31) + this.mdnsStatus.hashCode()) * 31) + this.mdnsMode.hashCode()) * 31) + this.handshakeHint.hashCode()) * 31) + this.playbackBanner.hashCode()) * 31) + this.displayError.hashCode()) * 31;
        byte[] bArr = this.photoBytes;
        return iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public String toString() {
        return "CinemaUiState(receiverRunning=" + this.receiverRunning + ", mode=" + this.mode + ", deviceName=" + this.deviceName + ", title=" + this.title + ", subtitle=" + this.subtitle + ", lanIp=" + this.lanIp + ", webCastUrl=" + this.webCastUrl + ", sourceRevision=" + this.sourceRevision + ", airplayPort=" + this.airplayPort + ", dlnaPort=" + this.dlnaPort + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", videoRotationDegrees=" + this.videoRotationDegrees + ", videoScaleMode=" + this.videoScaleMode + ", audioMutedByFocus=" + this.audioMutedByFocus + ", isPlaying=" + this.isPlaying + ", positionMs=" + this.positionMs + ", durationMs=" + this.durationMs + ", playbackSpeed=" + this.playbackSpeed + ", isLiveStream=" + this.isLiveStream + ", surroundEnabled=" + this.surroundEnabled + ", surroundPluginInstalled=" + this.surroundPluginInstalled + ", channelLabel=" + this.channelLabel + ", activeDisplayId=" + this.activeDisplayId + ", secondaryPresentationDisplayId=" + this.secondaryPresentationDisplayId + ", secondaryPresentationLabel=" + this.secondaryPresentationLabel + ", mirrorLibrary=" + this.mirrorLibrary + ", airplayListening=" + this.airplayListening + ", airplayBindError=" + this.airplayBindError + ", mdnsActive=" + this.mdnsActive + ", mdnsStatus=" + this.mdnsStatus + ", mdnsMode=" + this.mdnsMode + ", handshakeHint=" + this.handshakeHint + ", playbackBanner=" + this.playbackBanner + ", displayError=" + this.displayError + ", photoBytes=" + Arrays.toString(this.photoBytes) + ")";
    }

    public CinemaUiState(boolean z, CinemaMode cinemaMode, String str, String str2, String str3, String str4, String str5, long j, int i, int i2, int i3, int i4, int i5, CinemaVideoScaleMode cinemaVideoScaleMode, boolean z2, boolean z3, long j2, long j3, float f, boolean z4, boolean z5, boolean z6, String str6, int i6, int i7, String str7, MirrorLibraryState mirrorLibraryState, boolean z7, String str8, boolean z8, String str9, String str10, String str11, String str12, String str13, byte[] bArr) {
        Intrinsics.checkNotNullParameter(cinemaMode, "mode");
        Intrinsics.checkNotNullParameter(str, "deviceName");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "subtitle");
        Intrinsics.checkNotNullParameter(str4, "lanIp");
        Intrinsics.checkNotNullParameter(str5, "webCastUrl");
        Intrinsics.checkNotNullParameter(cinemaVideoScaleMode, "videoScaleMode");
        Intrinsics.checkNotNullParameter(str6, "channelLabel");
        Intrinsics.checkNotNullParameter(str7, "secondaryPresentationLabel");
        Intrinsics.checkNotNullParameter(mirrorLibraryState, "mirrorLibrary");
        Intrinsics.checkNotNullParameter(str8, "airplayBindError");
        Intrinsics.checkNotNullParameter(str9, "mdnsStatus");
        Intrinsics.checkNotNullParameter(str10, "mdnsMode");
        Intrinsics.checkNotNullParameter(str11, "handshakeHint");
        Intrinsics.checkNotNullParameter(str12, "playbackBanner");
        Intrinsics.checkNotNullParameter(str13, "displayError");
        this.receiverRunning = z;
        this.mode = cinemaMode;
        this.deviceName = str;
        this.title = str2;
        this.subtitle = str3;
        this.lanIp = str4;
        this.webCastUrl = str5;
        this.sourceRevision = j;
        this.airplayPort = i;
        this.dlnaPort = i2;
        this.videoWidth = i3;
        this.videoHeight = i4;
        this.videoRotationDegrees = i5;
        this.videoScaleMode = cinemaVideoScaleMode;
        this.audioMutedByFocus = z2;
        this.isPlaying = z3;
        this.positionMs = j2;
        this.durationMs = j3;
        this.playbackSpeed = f;
        this.isLiveStream = z4;
        this.surroundEnabled = z5;
        this.surroundPluginInstalled = z6;
        this.channelLabel = str6;
        this.activeDisplayId = i6;
        this.secondaryPresentationDisplayId = i7;
        this.secondaryPresentationLabel = str7;
        this.mirrorLibrary = mirrorLibraryState;
        this.airplayListening = z7;
        this.airplayBindError = str8;
        this.mdnsActive = z8;
        this.mdnsStatus = str9;
        this.mdnsMode = str10;
        this.handshakeHint = str11;
        this.playbackBanner = str12;
        this.displayError = str13;
        this.photoBytes = bArr;
    }

    public final boolean fpFetchReceiverRunning() {
        return this.receiverRunning;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CinemaUiState(boolean z, CinemaMode cinemaMode, String str, String str2, String str3, String str4, String str5, long j, int i, int i2, int i3, int i4, int i5, CinemaVideoScaleMode cinemaVideoScaleMode, boolean z2, boolean z3, long j2, long j3, float f, boolean z4, boolean z5, boolean z6, String str6, int i6, int i7, String str7, MirrorLibraryState mirrorLibraryState, boolean z7, String str8, boolean z8, String str9, String str10, String str11, String str12, String str13, byte[] bArr, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z9 = (i8 & 1) != 0 ? false : z;
        CinemaMode cinemaMode2 = (i8 & 2) != 0 ? CinemaMode.IDLE : cinemaMode;
        String str14 = (i8 & 4) != 0 ? "AirPlay" : str;
        String str15 = (i8 & 8) != 0 ? "" : str2;
        String str16 = (i8 & 16) != 0 ? "" : str3;
        String str17 = (i8 & 32) != 0 ? "" : str4;
        String str18 = (i8 & 64) != 0 ? "" : str5;
        long j4 = (i8 & 128) != 0 ? 0L : j;
        int i10 = (i8 & 256) != 0 ? CinemaPrefs.DEFAULT_AIRPLAY_PORT : i;
        int i11 = (i8 & 512) != 0 ? 0 : i2;
        int i12 = (i8 & 1024) != 0 ? 1920 : i3;
        long j5 = j4;
        this(z9, cinemaMode2, str14, str15, str16, str17, str18, j5, i10, i11, i12, (i8 & 2048) != 0 ? 1080 : i4, (i8 & 4096) != 0 ? 0 : i5, (i8 & 8192) != 0 ? CinemaVideoScaleMode.FIT : cinemaVideoScaleMode, (i8 & 16384) != 0 ? false : z2, (i8 & 32768) != 0 ? false : z3, (i8 & 65536) != 0 ? 0L : j2, (i8 & 131072) != 0 ? 0L : j3, (i8 & 262144) != 0 ? 1.0f : f, (i8 & CinemaVideoWorker.MAX_POOL_BUFFER_BYTES) != 0 ? false : z4, (i8 & 1048576) != 0 ? false : z5, (i8 & CinemaPlaylistReader.MAX_BYTES) != 0 ? false : z6, (i8 & 4194304) != 0 ? "待机" : str6, (i8 & 8388608) != 0 ? 0 : i6, (i8 & CinemaVideoWorker.DEFAULT_MAX_QUEUED_BYTES) != 0 ? -1 : i7, (i8 & 33554432) != 0 ? "" : str7, (i8 & 67108864) != 0 ? MirrorLibraryState.WAITING : mirrorLibraryState, (i8 & 134217728) != 0 ? false : z7, (i8 & 268435456) != 0 ? "" : str8, (i8 & 536870912) != 0 ? false : z8, (i8 & 1073741824) != 0 ? "未启动" : str9, (i8 & Integer.MIN_VALUE) != 0 ? "" : str10, (i9 & 1) != 0 ? "" : str11, (i9 & 2) != 0 ? "" : str12, (i9 & 4) == 0 ? str13 : "", (i9 & 8) != 0 ? null : bArr);
    }

    public final CinemaMode getMode() {
        return this.mode;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String fpFetchLanIp() {
        return this.lanIp;
    }

    public final String fpFetchWebMirrorUri() {
        return this.webCastUrl;
    }

    public final long fpFetchOriginRevision() {
        return this.sourceRevision;
    }

    public final int fpFetchAirplayEp() {
        return this.airplayPort;
    }

    public final int fpFetchDlnaEp() {
        return this.dlnaPort;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int fpFetchVisualRotationDegrees() {
        return this.videoRotationDegrees;
    }

    public final CinemaVideoScaleMode fpFetchVisualScaleProfile() {
        return this.videoScaleMode;
    }

    public final boolean fpFetchSoundMutedBySel() {
        return this.audioMutedByFocus;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public final long getPositionMs() {
        return this.positionMs;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final float getPlaybackSpeed() {
        return this.playbackSpeed;
    }

    public final boolean fpVerifyLiveStream() {
        return this.isLiveStream;
    }

    public final boolean fpFetchSpatialEnabled() {
        return this.surroundEnabled;
    }

    public final boolean fpFetchSpatialModInstalled() {
        return this.surroundPluginInstalled;
    }

    public final String fpFetchChCaption() {
        return this.channelLabel;
    }

    public final int fpFetchLivePanelUid() {
        return this.activeDisplayId;
    }

    public final int fpFetchSubPresentationPanelUid() {
        return this.secondaryPresentationDisplayId;
    }

    public final String fpFetchSubPresentationCaption() {
        return this.secondaryPresentationLabel;
    }

    public final MirrorLibraryState fpFetchFlipLibrary() {
        return this.mirrorLibrary;
    }

    public final boolean fpFetchAirplayListening() {
        return this.airplayListening;
    }

    public final String fpFetchAirplayWireFault() {
        return this.airplayBindError;
    }

    public final boolean fpFetchMdnsLive() {
        return this.mdnsActive;
    }

    public final String fpFetchMdnsState() {
        return this.mdnsStatus;
    }

    public final String fpFetchMdnsProfile() {
        return this.mdnsMode;
    }

    public final String fpFetchHandshakeHint() {
        return this.handshakeHint;
    }

    public final String fpFetchPlaybackStrip() {
        return this.playbackBanner;
    }

    public final String fpFetchPanelFault() {
        return this.displayError;
    }

    public final byte[] fpFetchPhotoBytes() {
        return this.photoBytes;
    }

    public final boolean fpFetchCanAdjustPlaybackVel() {
        return this.mode.isUrlVideo() && this.durationMs > 0 && !this.isLiveStream;
    }
}
