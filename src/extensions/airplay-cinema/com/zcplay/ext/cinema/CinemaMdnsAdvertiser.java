package com.zcplay.ext.cinema;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.net.DatagramPacket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.jmdns.JmDNS;
import javax.jmdns.ServiceInfo;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaMdnsAdvertiser.kt */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\b\b\u0000\u0018\u0000 I2\u00020\u0001:\u0003IJKB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ0\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020 2\b\b\u0002\u00104\u001a\u000205J>\u00106\u001a\u00020\u00072\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u00100\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00062\u0006\u00103\u001a\u00020 2\u0006\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u00020\"H\u0002J\u0010\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020 H\u0002J\u0012\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020@H\u0002JP\u0010A\u001a\u0002052\u0006\u0010B\u001a\u00020>2\u0006\u00100\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00062\u0006\u00103\u001a\u00020 2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060D2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060DH\u0002JH\u0010F\u001a\u0002052\u0006\u00100\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00062\u0006\u00103\u001a\u00020 2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060D2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060DH\u0002J\b\u0010G\u001a\u00020\u0007H\u0002J\u0006\u0010H\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0018\u00010\u000bR\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010&\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001e\u0010,\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+¨\u0006L"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaMdnsAdvertiser;", "", "context", "Landroid/content/Context;", "onLog", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "multicastLock", "Landroid/net/wifi/WifiManager$MulticastLock;", "Landroid/net/wifi/WifiManager;", "jmdnsList", "Ljava/util/ArrayList;", "Ljavax/jmdns/JmDNS;", "Lkotlin/collections/ArrayList;", "nsdManager", "Landroid/net/nsd/NsdManager;", "nsdAirPlayListener", "Landroid/net/nsd/NsdManager$RegistrationListener;", "nsdRaopListener", "beaconRunning", "Ljava/util/concurrent/atomic/AtomicBoolean;", "beaconThread", "Ljava/lang/Thread;", "lastBeaconTargets", "", "Lcom/zcplay/ext/cinema/CinemaMdnsAdvertiser$BeaconTarget;", "lastBeaconName", "lastBeaconRaopName", "lastBeaconPort", "", "lastBeaconAirPlayTxt", "", "lastBeaconRaopTxt", "value", "Ljava/net/InetAddress;", "boundAddress", "getBoundAddress", "()Ljava/net/InetAddress;", "lastStatusSummary", "getLastStatusSummary", "()Ljava/lang/String;", "lastAdvertiseSignature", "getLastAdvertiseSignature", "start", "Lcom/zcplay/ext/cinema/MdnsAdvertiseResult;", "deviceName", "deviceMac", "pkHex", "port", "hevcEnabled", "", "startAnnouncementBeacon", "targets", "raopInstanceName", "airplayTxtBytes", "raopTxtBytes", "sendBeaconBurst", "ttlSeconds", "findMatchingWifiNetwork", "Landroid/net/Network;", "targetIpv4", "Ljava/net/Inet4Address;", "registerNetworkScopedSystemNsd", "wifiNetwork", "airplayTxt", "", "raopTxt", "registerLegacySystemNsd", "unregisterSystemNsdLocked", "stop", "Companion", "BeaconTarget", "Api33NsdHelper", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaMdnsAdvertiser {
    public static final long AIRPLAY_FEATURES_HIGH_H265 = 1024;
    public static final long AIRPLAY_FEATURES_LOW = 1518337766;
    public static final String AIRPLAY_FEATURES_STR = "0x5A7FFEE6,0x0";
    public static final String AIRPLAY_FEATURES_STR_H265 = "0x5A7FFEE6,0x400";
    public static final String AIRPLAY_MODEL = "AppleTV3,2";
    public static final String AIRPLAY_PI = "2e388006-13ba-4041-9a67-25dd4a43d536";
    public static final String AIRPLAY_SRCVERS = "220.68";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DNS_CLASS_IN = 1;
    private static final int DNS_CLASS_IN_FLUSH = 32769;
    private static final int DNS_TYPE_A = 1;
    private static final int DNS_TYPE_PTR = 12;
    private static final int DNS_TYPE_SRV = 33;
    private static final int DNS_TYPE_TXT = 16;
    private static final String MDNS_GROUP_V4 = "224.0.0.251";
    private static final int MDNS_PORT = 5353;
    private final AtomicBoolean beaconRunning;
    private Thread beaconThread;
    private volatile InetAddress boundAddress;
    private final Context context;
    private final ArrayList<JmDNS> jmdnsList;
    private volatile String lastAdvertiseSignature;
    private byte[] lastBeaconAirPlayTxt;
    private String lastBeaconName;
    private int lastBeaconPort;
    private String lastBeaconRaopName;
    private byte[] lastBeaconRaopTxt;
    private List<BeaconTarget> lastBeaconTargets;
    private volatile String lastStatusSummary;
    private WifiManager.MulticastLock multicastLock;
    private NsdManager.RegistrationListener nsdAirPlayListener;
    private NsdManager nsdManager;
    private NsdManager.RegistrationListener nsdRaopListener;
    private final Function1<String, Unit> onLog;

    /* JADX WARN: Multi-variable type inference failed */
    public CinemaMdnsAdvertiser(Context context, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "onLog");
        this.context = context;
        this.onLog = function1;
        this.jmdnsList = new ArrayList<>();
        this.beaconRunning = new AtomicBoolean(false);
        this.lastBeaconTargets = CollectionsKt.emptyList();
        this.lastBeaconName = "";
        this.lastBeaconRaopName = "";
        this.lastBeaconAirPlayTxt = new byte[0];
        this.lastBeaconRaopTxt = new byte[0];
        this.lastStatusSummary = "未启动";
        this.lastAdvertiseSignature = "";
    }

    /* JADX INFO: compiled from: CinemaMdnsAdvertiser.kt */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fJ<\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001bj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u001c2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ4\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001bj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u001c2\u0006\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010 \u001a\u00020!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0#J\u000e\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bJ\u0018\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0013H\u0002J@\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020!2\b\b\u0002\u00101\u001a\u00020\u0013J\u0016\u00102\u001a\u00020!2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\b04H\u0002J>\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\f\u00109\u001a\b\u0012\u0004\u0012\u00020\b042\u0006\u0010:\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u00132\u0006\u0010=\u001a\u00020!H\u0002J\u0018\u0010>\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010?\u001a\u00020\u0013H\u0002J\u0018\u0010@\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010?\u001a\u00020\u0005H\u0002J\u000e\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\bJ\u000e\u0010C\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\bJ\u000e\u0010D\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020.J\u000e\u0010F\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\bJ\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H04J\u0014\u0010I\u001a\u0010\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020.\u0018\u00010JR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaMdnsAdvertiser$Companion;", "", "<init>", "()V", "AIRPLAY_FEATURES_LOW", "", "AIRPLAY_FEATURES_HIGH_H265", "AIRPLAY_FEATURES_STR", "", "AIRPLAY_FEATURES_STR_H265", "AIRPLAY_PI", "AIRPLAY_MODEL", "AIRPLAY_SRCVERS", "airPlayFeaturesInt64", "hevcEnabled", "", "airPlayFeaturesString", "MDNS_GROUP_V4", "MDNS_PORT", "", "DNS_TYPE_A", "DNS_TYPE_PTR", "DNS_TYPE_TXT", "DNS_TYPE_SRV", "DNS_CLASS_IN", "DNS_CLASS_IN_FLUSH", "buildAirPlayTxtMap", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "deviceMac", "pkHex", "buildRaopTxtMap", "encodeDnsSdTxt", "", "entries", "", "sanitizeDeviceName", "raw", "trimUtf8Bytes", "input", "maxBytes", "buildMdnsServiceAnnouncementPacket", "serviceType", "instanceName", "hostLabel", "ipv4", "Ljava/net/Inet4Address;", "port", "txtBytes", "ttlSeconds", "encodeDnsName", "labels", "", "writeResourceRecord", "", "out", "Ljava/io/ByteArrayOutputStream;", "nameLabels", "type", "rclass", "ttl", "rdata", "writeU16", "value", "writeU32", "isExcludedInterfaceName", "rawName", "isWirelessLanInterfaceName", "isInternalBenchmarkIpv4", "addr", "scoreInterfaceName", "selectAllLanEndpoints", "Lcom/zcplay/ext/cinema/LanEndpoint;", "selectBestLanIpv4", "Lkotlin/Pair;", "Ljava/net/NetworkInterface;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long fpAirStreamFeaturesInt64(boolean z) {
            if (z) {
                return 4399564848870L;
            }
            return CinemaMdnsAdvertiser.AIRPLAY_FEATURES_LOW;
        }

        private Companion() {
        }

        public final String fpAirStreamFeaturesString(boolean z) {
            return z ? CinemaMdnsAdvertiser.AIRPLAY_FEATURES_STR_H265 : CinemaMdnsAdvertiser.AIRPLAY_FEATURES_STR;
        }

        public static /* synthetic */ LinkedHashMap buildAirPlayTxtMap$default(Companion companion, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.fpComposeAirStreamTxtAtlas(str, str2, z);
        }

        public final LinkedHashMap<String, String> fpComposeAirStreamTxtAtlas(String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "deviceMac");
            Intrinsics.checkNotNullParameter(str2, "pkHex");
            return MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("deviceid", str), TuplesKt.to("features", fpAirStreamFeaturesString(z)), TuplesKt.to("flags", "0x4"), TuplesKt.to("pw", "false"), TuplesKt.to("model", CinemaMdnsAdvertiser.AIRPLAY_MODEL), TuplesKt.to("pi", CinemaMdnsAdvertiser.AIRPLAY_PI), TuplesKt.to("pk", str2), TuplesKt.to("srcvers", CinemaMdnsAdvertiser.AIRPLAY_SRCVERS), TuplesKt.to("vv", "2")});
        }

        public static /* synthetic */ LinkedHashMap buildRaopTxtMap$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.fpComposeRaopTxtAtlas(str, z);
        }

        public final LinkedHashMap<String, String> fpComposeRaopTxtAtlas(String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "pkHex");
            return MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("txtvers", "1"), TuplesKt.to("ch", "2"), TuplesKt.to("cn", "0,1,2,3"), TuplesKt.to("da", "true"), TuplesKt.to("et", "0,3,5"), TuplesKt.to("ft", fpAirStreamFeaturesString(z)), TuplesKt.to("md", "0,1,2"), TuplesKt.to("am", CinemaMdnsAdvertiser.AIRPLAY_MODEL), TuplesKt.to("pk", str), TuplesKt.to("pw", "false"), TuplesKt.to("rhd", "5.6.0.0"), TuplesKt.to("sf", "0x4"), TuplesKt.to("sr", "44100"), TuplesKt.to("ss", "16"), TuplesKt.to("sv", "false"), TuplesKt.to("tp", "UDP"), TuplesKt.to("vn", "65537"), TuplesKt.to("vs", CinemaMdnsAdvertiser.AIRPLAY_SRCVERS), TuplesKt.to("vv", "2")});
        }

        public final byte[] fpPackDnsSdTxt(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "entries");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(256);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String str = entry.getKey() + "=" + entry.getValue();
                Charset charset = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                byte[] bytes = str.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                if (bytes.length <= 255) {
                    byteArrayOutputStream.write(bytes.length);
                    byteArrayOutputStream.write(bytes);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        }

        public final String fpSanitizeNodeTag(String str) {
            Intrinsics.checkNotNullParameter(str, "raw");
            String string = StringsKt.trim(new Regex("[\\r\\n\\t\\u0000-\\u001F]").replace(str, " ")).toString();
            int iIndexOf$default = StringsKt.indexOf$default(string, ".local", 0, true, 2, (Object) null);
            if (iIndexOf$default > 0) {
                String strSubstring = string.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                string = StringsKt.trim(strSubstring).toString();
            } else if (StringsKt.equals(string, ".local", true)) {
                string = "";
            }
            if (string.length() > 32) {
                String strSubstring2 = string.substring(0, 32);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                string = StringsKt.trim(strSubstring2).toString();
            }
            String string2 = StringsKt.trim(fpClipUtf8Bytes(string, 48)).toString();
            if (string2.length() == 0) {
                string2 = "AirPlay";
            }
            return string2;
        }

        private final String fpClipUtf8Bytes(String str, int i) {
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length <= i) {
                return str;
            }
            StringBuilder sb = new StringBuilder(str.length());
            int i2 = 0;
            int length = 0;
            while (i2 < str.length()) {
                int iCharCount = Character.charCount(str.codePointAt(i2)) + i2;
                String strSubstring = str.substring(i2, iCharCount);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Charset charset2 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset2, "UTF_8");
                byte[] bytes2 = strSubstring.getBytes(charset2);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                length += bytes2.length;
                if (length > i) {
                    break;
                }
                sb.append(strSubstring);
                i2 = iCharCount;
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final byte[] fpComposeMdnsSvcAnnouncementPacket(String str, String str2, String str3, Inet4Address inet4Address, int i, byte[] bArr, int i2) {
            Intrinsics.checkNotNullParameter(str, "serviceType");
            Intrinsics.checkNotNullParameter(str2, "instanceName");
            Intrinsics.checkNotNullParameter(str3, "hostLabel");
            Intrinsics.checkNotNullParameter(inet4Address, "ipv4");
            Intrinsics.checkNotNullParameter(bArr, "txtBytes");
            List listSplit$default = StringsKt.split$default(StringsKt.trim(StringsKt.removeSuffix(StringsKt.trim(str, new char[]{'.'}), ".local"), new char[]{'.'}), new char[]{'.'}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            List<String> listPlus = CollectionsKt.plus(arrayList, "local");
            List<String> listPlus2 = CollectionsKt.plus(CollectionsKt.listOf(str2), listPlus);
            List<String> listPlus3 = CollectionsKt.plus(CollectionsKt.listOf(StringsKt.removeSuffix(StringsKt.trim(str3, new char[]{'.'}), ".local")), "local");
            int iCoerceAtMost = i2 <= 0 ? 0 : RangesKt.coerceAtMost(i2, 120);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(i2, 0);
            byte[] bArr2 = bArr.length == 0 ? new byte[]{0} : bArr;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
            writeU16(byteArrayOutputStream, 0);
            writeU16(byteArrayOutputStream, 33792);
            writeU16(byteArrayOutputStream, 0);
            writeU16(byteArrayOutputStream, 4);
            writeU16(byteArrayOutputStream, 0);
            writeU16(byteArrayOutputStream, 0);
            fpEmitResourceCapture(byteArrayOutputStream, listPlus, 12, 1, iCoerceAtLeast, fpPackDnsTag(listPlus2));
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(64);
            writeU16(byteArrayOutputStream2, 0);
            writeU16(byteArrayOutputStream2, 0);
            writeU16(byteArrayOutputStream2, i & 65535);
            byteArrayOutputStream2.write(fpPackDnsTag(listPlus3));
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            fpEmitResourceCapture(byteArrayOutputStream, listPlus2, CinemaMdnsAdvertiser.DNS_TYPE_SRV, CinemaMdnsAdvertiser.DNS_CLASS_IN_FLUSH, iCoerceAtMost, byteArray);
            fpEmitResourceCapture(byteArrayOutputStream, listPlus2, CinemaMdnsAdvertiser.DNS_TYPE_TXT, CinemaMdnsAdvertiser.DNS_CLASS_IN_FLUSH, iCoerceAtLeast, bArr2);
            byte[] address = inet4Address.getAddress();
            Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
            fpEmitResourceCapture(byteArrayOutputStream, listPlus3, 1, CinemaMdnsAdvertiser.DNS_CLASS_IN_FLUSH, iCoerceAtMost, address);
            byte[] byteArray2 = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
            return byteArray2;
        }

        private final byte[] fpPackDnsTag(List<String> list) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(96);
            for (String str : list) {
                Charset charset = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                byte[] bytes = str.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                int iCoerceAtMost = RangesKt.coerceAtMost(bytes.length, 63);
                if (iCoerceAtMost > 0) {
                    byteArrayOutputStream.write(iCoerceAtMost);
                    byteArrayOutputStream.write(bytes, 0, iCoerceAtMost);
                }
            }
            byteArrayOutputStream.write(0);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        }

        private final void fpEmitResourceCapture(ByteArrayOutputStream byteArrayOutputStream, List<String> list, int i, int i2, int i3, byte[] bArr) {
            byteArrayOutputStream.write(fpPackDnsTag(list));
            writeU16(byteArrayOutputStream, i);
            writeU16(byteArrayOutputStream, i2);
            fpEmitU32(byteArrayOutputStream, ((long) i3) & 4294967295L);
            writeU16(byteArrayOutputStream, bArr.length);
            byteArrayOutputStream.write(bArr);
        }

        private final void writeU16(ByteArrayOutputStream out, int value) {
            out.write((value >>> 8) & 255);
            out.write(value & 255);
        }

        private final void fpEmitU32(ByteArrayOutputStream byteArrayOutputStream, long j) {
            byteArrayOutputStream.write((int) ((j >>> 24) & 255));
            byteArrayOutputStream.write((int) ((j >>> 16) & 255));
            byteArrayOutputStream.write((int) ((j >>> 8) & 255));
            byteArrayOutputStream.write((int) (j & 255));
        }

        public final boolean fpVerifyExcludedInterfaceTag(String str) {
            Intrinsics.checkNotNullParameter(str, "rawName");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.startsWith$default(lowerCase, "tun", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "tap", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "rmnet", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "ccmni", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "veth", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "docker", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "lxc", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "dummy", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "usb", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "ncm", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "rndis", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "lo", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "p2p", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "vlan", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "macvlan", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "br", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "bridge", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "virbr", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "can", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "vcan", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "sit", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "gre", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "ip_vti", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "ifb", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "qmi", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "wwan", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "ppp", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "ipsec", false, 2, (Object) null);
        }

        public final boolean fpVerifyRadioLanInterfaceTag(String str) {
            Intrinsics.checkNotNullParameter(str, "rawName");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.startsWith$default(lowerCase, "wlan", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "ap", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "swlan", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "softap", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "wifi", false, 2, (Object) null);
        }

        public final boolean fpVerifyInnerBenchmarkIpv4(Inet4Address inet4Address) {
            Intrinsics.checkNotNullParameter(inet4Address, "addr");
            byte[] address = inet4Address.getAddress();
            int i = address[0] & 255;
            int i2 = address[1] & 255;
            return i == 198 && (i2 == 18 || i2 == 19);
        }

        public final int fpScoreInterfaceTag(String str) {
            Intrinsics.checkNotNullParameter(str, "rawName");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.startsWith$default(lowerCase, "ap", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "swlan", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "softap", false, 2, (Object) null)) {
                return 105;
            }
            if (StringsKt.startsWith$default(lowerCase, "wlan", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "wifi", false, 2, (Object) null)) {
                return 100;
            }
            return StringsKt.startsWith$default(lowerCase, "eth", false, 2, (Object) null) ? 60 : 30;
        }

        public final List<LanEndpoint> fpSelectEveryLanEndpoints() {
            Object obj;
            Object obj2;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                obj = Result.constructor-impl(NetworkInterface.getNetworkInterfaces());
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Enumeration enumeration = (Enumeration) obj;
            if (enumeration == null) {
                return CollectionsKt.emptyList();
            }
            while (true) {
                boolean z = true;
                if (!enumeration.hasMoreElements()) {
                    break;
                }
                NetworkInterface networkInterface = (NetworkInterface) enumeration.nextElement();
                try {
                    Result.Companion companion4 = Result.Companion;
                    Companion companion5 = this;
                    if (!networkInterface.isUp() || networkInterface.isLoopback() || networkInterface.isPointToPoint()) {
                        z = false;
                    }
                    obj2 = Result.constructor-impl(Boolean.valueOf(z));
                } catch (Throwable th2) {
                    Result.Companion companion6 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = false;
                }
                if (((Boolean) obj2).booleanValue()) {
                    String name = networkInterface.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (!fpVerifyExcludedInterfaceTag(name)) {
                        String name2 = networkInterface.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        int iFpScoreInterfaceTag = fpScoreInterfaceTag(name2);
                        String name3 = networkInterface.getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        boolean zFpVerifyRadioLanInterfaceTag = fpVerifyRadioLanInterfaceTag(name3);
                        Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if (inetAddressNextElement instanceof Inet4Address) {
                                Inet4Address inet4Address = (Inet4Address) inetAddressNextElement;
                                if (!inet4Address.isLoopbackAddress() && !inet4Address.isLinkLocalAddress() && !fpVerifyInnerBenchmarkIpv4(inet4Address)) {
                                    Intrinsics.checkNotNull(networkInterface);
                                    LanEndpoint lanEndpoint = new LanEndpoint(networkInterface, inetAddressNextElement, iFpScoreInterfaceTag);
                                    if (zFpVerifyRadioLanInterfaceTag) {
                                        arrayList.add(lanEndpoint);
                                    } else {
                                        arrayList2.add(lanEndpoint);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = arrayList2;
            }
            ArrayList arrayList3 = arrayList;
            if (arrayList3.size() > 1) {
                CollectionsKt.sortWith(arrayList3, new Comparator() { // from class: com.zcplay.ext.cinema.CinemaMdnsAdvertiser$Companion$selectAllLanEndpoints$$inlined$sortByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((LanEndpoint) t2).getScore()), Integer.valueOf(((LanEndpoint) t).getScore()));
                    }
                });
            }
            return arrayList3;
        }

        public final Pair<NetworkInterface, Inet4Address> fpOpSelectBestLanIpv4() {
            Object next;
            Iterator<T> it = fpSelectEveryLanEndpoints().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((LanEndpoint) next).getAddress() instanceof Inet4Address));
            LanEndpoint lanEndpoint = (LanEndpoint) next;
            if (lanEndpoint == null) {
                return null;
            }
            NetworkInterface networkInterfaceFpFetchIface = lanEndpoint.fpFetchIface();
            InetAddress address = lanEndpoint.getAddress();
            Intrinsics.checkNotNull(address, "null cannot be cast to non-null type java.net.Inet4Address");
            return TuplesKt.to(networkInterfaceFpFetchIface, (Inet4Address) address);
        }
    }

    /* JADX INFO: compiled from: CinemaMdnsAdvertiser.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaMdnsAdvertiser$BeaconTarget;", "", "iface", "Ljava/net/NetworkInterface;", "ipv4", "Ljava/net/Inet4Address;", "hostLabel", "", "<init>", "(Ljava/net/NetworkInterface;Ljava/net/Inet4Address;Ljava/lang/String;)V", "getIface", "()Ljava/net/NetworkInterface;", "getIpv4", "()Ljava/net/Inet4Address;", "getHostLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class BeaconTarget {
        private final String hostLabel;
        private final NetworkInterface iface;
        private final Inet4Address ipv4;

        public static /* synthetic */ BeaconTarget copy$default(BeaconTarget beaconTarget, NetworkInterface networkInterface, Inet4Address inet4Address, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                networkInterface = beaconTarget.iface;
            }
            if ((i & 2) != 0) {
                inet4Address = beaconTarget.ipv4;
            }
            if ((i & 4) != 0) {
                str = beaconTarget.hostLabel;
            }
            return beaconTarget.copy(networkInterface, inet4Address, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NetworkInterface getIface() {
            return this.iface;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Inet4Address getIpv4() {
            return this.ipv4;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHostLabel() {
            return this.hostLabel;
        }

        public final BeaconTarget copy(NetworkInterface iface, Inet4Address ipv4, String hostLabel) {
            Intrinsics.checkNotNullParameter(iface, "iface");
            Intrinsics.checkNotNullParameter(ipv4, "ipv4");
            Intrinsics.checkNotNullParameter(hostLabel, "hostLabel");
            return new BeaconTarget(iface, ipv4, hostLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BeaconTarget)) {
                return false;
            }
            BeaconTarget beaconTarget = (BeaconTarget) other;
            return Intrinsics.areEqual(this.iface, beaconTarget.iface) && Intrinsics.areEqual(this.ipv4, beaconTarget.ipv4) && Intrinsics.areEqual(this.hostLabel, beaconTarget.hostLabel);
        }

        public int hashCode() {
            return (((this.iface.hashCode() * 31) + this.ipv4.hashCode()) * 31) + this.hostLabel.hashCode();
        }

        public String toString() {
            return "BeaconTarget(iface=" + this.iface + ", ipv4=" + this.ipv4 + ", hostLabel=" + this.hostLabel + ")";
        }

        public BeaconTarget(NetworkInterface networkInterface, Inet4Address inet4Address, String str) {
            Intrinsics.checkNotNullParameter(networkInterface, "iface");
            Intrinsics.checkNotNullParameter(inet4Address, "ipv4");
            Intrinsics.checkNotNullParameter(str, "hostLabel");
            this.iface = networkInterface;
            this.ipv4 = inet4Address;
            this.hostLabel = str;
        }

        public final NetworkInterface fpFetchIface() {
            return this.iface;
        }

        public final Inet4Address getIpv4() {
            return this.ipv4;
        }

        public final String fpFetchPeerCaption() {
            return this.hostLabel;
        }
    }

    /* JADX INFO: renamed from: fpFetchBoundAddr, reason: from getter */
    public final InetAddress getBoundAddress() {
        return this.boundAddress;
    }

    /* JADX INFO: renamed from: fpFetchFinalStateBrief, reason: from getter */
    public final String getLastStatusSummary() {
        return this.lastStatusSummary;
    }

    /* JADX INFO: renamed from: fpFetchFinalAdvertiseSignature, reason: from getter */
    public final String getLastAdvertiseSignature() {
        return this.lastAdvertiseSignature;
    }

    public static /* synthetic */ MdnsAdvertiseResult start$default(CinemaMdnsAdvertiser cinemaMdnsAdvertiser, String str, String str2, String str3, int i, boolean z, int i2, Object obj) {
        if ((i2 & DNS_TYPE_TXT) != 0) {
            z = false;
        }
        return cinemaMdnsAdvertiser.start(str, str2, str3, i, z);
    }

    public final synchronized MdnsAdvertiseResult start(String deviceName, String deviceMac, String pkHex, int port, boolean hevcEnabled) throws Throwable {
        int i;
        String str;
        String str2;
        String str3;
        ArrayList arrayList;
        LinkedHashMap<String, String> linkedHashMap;
        LinkedHashMap<String, String> linkedHashMap2;
        String str4;
        boolean z;
        ArrayList arrayList2;
        Inet4Address inet4Address;
        CinemaMdnsAdvertiser cinemaMdnsAdvertiser;
        int i2;
        boolean zFpEnrollLegacySysNsd;
        String str5;
        String strJoinToString$default;
        Object obj;
        WifiManager.MulticastLock multicastLock;
        WifiManager.MulticastLock multicastLockCreateMulticastLock;
        try {
            Intrinsics.checkNotNullParameter(deviceName, "deviceName");
            Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
            Intrinsics.checkNotNullParameter(pkHex, "pkHex");
            stop();
            int i3 = 1;
            if (1 > port || port >= 65536) {
                this.lastStatusSummary = "AirPlay 端口未就绪";
                this.onLog.invoke("mDNS advertise skipped: invalid port=" + port);
                return new MdnsAdvertiseResult(false, "", "AirPlay 端口未就绪", "none");
            }
            List<LanEndpoint> listFpSelectEveryLanEndpoints = INSTANCE.fpSelectEveryLanEndpoints();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listFpSelectEveryLanEndpoints) {
                if (((LanEndpoint) obj2).getAddress() instanceof Inet4Address) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList<LanEndpoint> arrayList4 = arrayList3;
            LanEndpoint lanEndpoint = (LanEndpoint) CollectionsKt.firstOrNull(arrayList4);
            InetAddress address = lanEndpoint != null ? lanEndpoint.getAddress() : null;
            Inet4Address inet4Address2 = address instanceof Inet4Address ? (Inet4Address) address : null;
            if (!arrayList4.isEmpty() && inet4Address2 != null) {
                Companion companion = INSTANCE;
                String strFpSanitizeNodeTag = companion.fpSanitizeNodeTag(deviceName);
                this.boundAddress = inet4Address2;
                LinkedHashMap<String, String> linkedHashMapFpComposeAirStreamTxtAtlas = companion.fpComposeAirStreamTxtAtlas(deviceMac, pkHex, hevcEnabled);
                LinkedHashMap<String, String> linkedHashMapFpComposeRaopTxtAtlas = companion.fpComposeRaopTxtAtlas(pkHex, hevcEnabled);
                byte[] bArrFpPackDnsSdTxt = companion.fpPackDnsSdTxt(linkedHashMapFpComposeAirStreamTxtAtlas);
                byte[] bArrFpPackDnsSdTxt2 = companion.fpPackDnsSdTxt(linkedHashMapFpComposeRaopTxtAtlas);
                String strReplace$default = StringsKt.replace$default(deviceMac, ":", "", false, 4, (Object) null);
                String str6 = strReplace$default + "@" + strFpSanitizeNodeTag;
                String lowerCase = strReplace$default.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str7 = "zcarplay-cinema-" + lowerCase;
                try {
                    Result.Companion companion2 = Result.Companion;
                    CinemaMdnsAdvertiser cinemaMdnsAdvertiser2 = this;
                    Object systemService = this.context.getApplicationContext().getSystemService("wifi");
                    WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
                    if (wifiManager == null || (multicastLockCreateMulticastLock = wifiManager.createMulticastLock("zcplay_airplay_cinema")) == null) {
                        multicastLock = null;
                    } else {
                        multicastLockCreateMulticastLock.setReferenceCounted(false);
                        multicastLockCreateMulticastLock.acquire();
                        multicastLock = multicastLockCreateMulticastLock;
                    }
                    this.multicastLock = multicastLock;
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Build.VERSION.SDK_INT < DNS_TYPE_SRV || arrayList4.size() != 1) {
                    i = port;
                    str = str7;
                    str2 = strFpSanitizeNodeTag;
                } else {
                    Network networkFpLookupMatchingWlanNet = fpLookupMatchingWlanNet(inet4Address2);
                    if (networkFpLookupMatchingWlanNet != null) {
                        i = port;
                        str = str7;
                        boolean zFpEnrollNetScopedSysNsd = fpEnrollNetScopedSysNsd(networkFpLookupMatchingWlanNet, strFpSanitizeNodeTag, str6, i, linkedHashMapFpComposeAirStreamTxtAtlas, linkedHashMapFpComposeRaopTxtAtlas);
                        str2 = strFpSanitizeNodeTag;
                        if (zFpEnrollNetScopedSysNsd) {
                            String str8 = "系统 NSD(" + lanEndpoint.fpFetchIface().getName() + ") · " + inet4Address2.getHostAddress();
                            this.lastStatusSummary = str8;
                            this.lastAdvertiseSignature = str2 + "|" + inet4Address2.getHostAddress() + "|" + i + "|hevc=" + (hevcEnabled ? 1 : 0);
                            this.onLog.invoke("mDNS advertise active via API33 Wi-Fi-scoped NSD: name='" + str2 + "' ip=" + inet4Address2.getHostAddress() + ":" + i + " hevc=" + hevcEnabled);
                            String hostAddress = inet4Address2.getHostAddress();
                            if (hostAddress == null) {
                                hostAddress = "";
                            }
                            return new MdnsAdvertiseResult(true, hostAddress, str8, "nsd-wifi");
                        }
                    } else {
                        i = port;
                        str2 = strFpSanitizeNodeTag;
                        str = str7;
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                int i4 = 0;
                for (LanEndpoint lanEndpoint2 : arrayList4) {
                    int i5 = i4 + 1;
                    try {
                        Result.Companion companion4 = Result.Companion;
                        CinemaMdnsAdvertiser cinemaMdnsAdvertiser3 = this;
                        String str9 = arrayList4.size() == i3 ? str : str + "-" + i4;
                        obj = Result.constructor-impl(Boolean.valueOf(arrayList6.add(new Triple(lanEndpoint2, str9, JmDNS.create(InetAddress.getByAddress(str9, lanEndpoint2.getAddress().getAddress()), str9)))));
                    } catch (Throwable th2) {
                        Result.Companion companion5 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    Throwable th3 = Result.exceptionOrNull-impl(obj);
                    if (th3 != null) {
                        this.onLog.invoke("JmDNS create failed on " + lanEndpoint2.fpFetchIface().getName() + "/" + lanEndpoint2.getAddress().getHostAddress() + ": " + th3.getClass().getSimpleName() + ": " + th3.getMessage());
                    }
                    arrayList5 = arrayList5;
                    str6 = str6;
                    i4 = i5;
                    str2 = str2;
                    i3 = 1;
                }
                String str10 = str2;
                ArrayList arrayList7 = arrayList5;
                String str11 = str6;
                final ArrayList arrayList8 = new ArrayList();
                if (arrayList6.isEmpty()) {
                    str3 = str11;
                    arrayList = arrayList8;
                    linkedHashMap = linkedHashMapFpComposeAirStreamTxtAtlas;
                    linkedHashMap2 = linkedHashMapFpComposeRaopTxtAtlas;
                    str4 = str10;
                    z = true;
                    arrayList2 = arrayList7;
                    inet4Address = inet4Address2;
                } else {
                    ArrayList arrayList9 = arrayList6;
                    ArrayList<Thread> arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
                    int i6 = 0;
                    for (Object obj3 : arrayList9) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Triple triple = (Triple) obj3;
                        final LanEndpoint lanEndpoint3 = (LanEndpoint) triple.component1();
                        final String str12 = (String) triple.component2();
                        final JmDNS jmDNS = (JmDNS) triple.component3();
                        final ArrayList arrayList11 = arrayList7;
                        final int i8 = i;
                        final LinkedHashMap<String, String> linkedHashMap3 = linkedHashMapFpComposeAirStreamTxtAtlas;
                        final String str13 = str11;
                        ArrayList arrayList12 = arrayList6;
                        final LinkedHashMap<String, String> linkedHashMap4 = linkedHashMapFpComposeRaopTxtAtlas;
                        final String str14 = str10;
                        Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaMdnsAdvertiser$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                CinemaMdnsAdvertiser.start$lambda$10$lambda$8(this.f$0, str14, i8, linkedHashMap3, str13, linkedHashMap4, jmDNS, arrayList11, lanEndpoint3, arrayList8, str12);
                            }
                        }, "ZkCinema-JmDNS-" + i6);
                        thread.setDaemon(true);
                        thread.start();
                        arrayList10.add(thread);
                        i = port;
                        str10 = str14;
                        str11 = str13;
                        arrayList7 = arrayList11;
                        arrayList6 = arrayList12;
                        inet4Address2 = inet4Address2;
                        i6 = i7;
                        arrayList8 = arrayList8;
                        linkedHashMapFpComposeAirStreamTxtAtlas = linkedHashMap3;
                        linkedHashMapFpComposeRaopTxtAtlas = linkedHashMap4;
                    }
                    str3 = str11;
                    arrayList = arrayList8;
                    linkedHashMap = linkedHashMapFpComposeAirStreamTxtAtlas;
                    linkedHashMap2 = linkedHashMapFpComposeRaopTxtAtlas;
                    str4 = str10;
                    z = true;
                    arrayList2 = arrayList7;
                    ArrayList arrayList13 = arrayList6;
                    inet4Address = inet4Address2;
                    for (Thread thread2 : arrayList10) {
                        try {
                            Result.Companion companion6 = Result.Companion;
                            CinemaMdnsAdvertiser cinemaMdnsAdvertiser4 = this;
                            thread2.join(4500L);
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th4) {
                            Result.Companion companion7 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th4));
                        }
                    }
                    ArrayList<JmDNS> arrayList14 = this.jmdnsList;
                    ArrayList arrayList15 = arrayList13;
                    ArrayList arrayList16 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList15, 10));
                    Iterator it = arrayList15.iterator();
                    while (it.hasNext()) {
                        arrayList16.add((JmDNS) ((Triple) it.next()).getThird());
                    }
                    arrayList14.addAll(arrayList16);
                }
                if (!arrayList.isEmpty()) {
                    try {
                        ArrayList arrayList17 = arrayList;
                        String str15 = str4;
                        fpLaunchAnnouncementBeacon(arrayList17, str15, str3, port, bArrFpPackDnsSdTxt, bArrFpPackDnsSdTxt2);
                        str4 = str15;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                if (arrayList2.isEmpty()) {
                    cinemaMdnsAdvertiser = this;
                    zFpEnrollLegacySysNsd = cinemaMdnsAdvertiser.fpEnrollLegacySysNsd(str4, str3, port, linkedHashMap, linkedHashMap2);
                    i2 = port;
                } else {
                    cinemaMdnsAdvertiser = this;
                    i2 = port;
                    zFpEnrollLegacySysNsd = false;
                }
                boolean z2 = (!arrayList2.isEmpty() || zFpEnrollLegacySysNsd) ? z : false;
                if (!arrayList2.isEmpty()) {
                    str5 = "jmdns+beacon";
                } else if (zFpEnrollLegacySysNsd) {
                    str5 = "nsd-legacy";
                } else {
                    str5 = "none";
                }
                if (!arrayList2.isEmpty()) {
                    strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, " / ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                } else if (zFpEnrollLegacySysNsd) {
                    strJoinToString$default = "系统 NSD · " + inet4Address.getHostAddress();
                } else {
                    strJoinToString$default = "广播未就绪，请检查 Wi-Fi 或热点";
                }
                cinemaMdnsAdvertiser.lastStatusSummary = strJoinToString$default;
                if (z2) {
                    cinemaMdnsAdvertiser.lastAdvertiseSignature = str4 + "|" + inet4Address.getHostAddress() + "|" + i2 + "|hevc=" + (hevcEnabled ? 1 : 0);
                }
                cinemaMdnsAdvertiser.onLog.invoke("mDNS advertise result active=" + z2 + " mode=" + str5 + " name='" + str4 + "' ip=" + inet4Address.getHostAddress() + ":" + i2 + " hevc=" + hevcEnabled + " -> " + strJoinToString$default);
                String hostAddress2 = inet4Address.getHostAddress();
                if (hostAddress2 == null) {
                    hostAddress2 = "";
                }
                return new MdnsAdvertiseResult(z2, hostAddress2, strJoinToString$default, str5);
            }
            this.lastStatusSummary = "未检测到活跃 Wi-Fi / 热点 IPv4 网卡";
            this.onLog.invoke("mDNS advertise skipped: 未检测到活跃 Wi-Fi / 热点 IPv4 网卡");
            return new MdnsAdvertiseResult(false, "", "未检测到活跃 Wi-Fi / 热点 IPv4 网卡", "none");
        } catch (Throwable th6) {
            th = th6;
        }
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$10$lambda$8(CinemaMdnsAdvertiser cinemaMdnsAdvertiser, String str, int i, LinkedHashMap linkedHashMap, String str2, LinkedHashMap linkedHashMap2, JmDNS jmDNS, ArrayList arrayList, LanEndpoint lanEndpoint, ArrayList arrayList2, String str3) {
        Object obj;
        boolean zAdd;
        try {
            Result.Companion companion = Result.Companion;
            ServiceInfo serviceInfoCreate = ServiceInfo.create("_airplay._tcp.local.", str, i, 0, 0, linkedHashMap);
            ServiceInfo serviceInfoCreate2 = ServiceInfo.create("_raop._tcp.local.", str2, i, 0, 0, linkedHashMap2);
            jmDNS.registerService(serviceInfoCreate);
            jmDNS.registerService(serviceInfoCreate2);
            synchronized (arrayList) {
                arrayList.add(lanEndpoint.fpFetchIface().getName() + " · " + lanEndpoint.getAddress().getHostAddress());
                NetworkInterface networkInterfaceFpFetchIface = lanEndpoint.fpFetchIface();
                InetAddress address = lanEndpoint.getAddress();
                Intrinsics.checkNotNull(address, "null cannot be cast to non-null type java.net.Inet4Address");
                zAdd = arrayList2.add(new BeaconTarget(networkInterfaceFpFetchIface, (Inet4Address) address, str3));
            }
            obj = Result.constructor-impl(Boolean.valueOf(zAdd));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            cinemaMdnsAdvertiser.onLog.invoke("JmDNS register failed on " + lanEndpoint.fpFetchIface().getName() + ": " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
        }
    }

    private final void fpLaunchAnnouncementBeacon(List<BeaconTarget> list, String str, String str2, int i, byte[] bArr, byte[] bArr2) {
        this.lastBeaconTargets = CollectionsKt.toList(list);
        this.lastBeaconName = str;
        this.lastBeaconRaopName = str2;
        this.lastBeaconPort = i;
        this.lastBeaconAirPlayTxt = bArr;
        this.lastBeaconRaopTxt = bArr2;
        this.beaconRunning.set(true);
        Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaMdnsAdvertiser$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CinemaMdnsAdvertiser.startAnnouncementBeacon$lambda$13(this.f$0);
            }
        }, "ZkCinema-mDNS-Beacon");
        thread.setDaemon(true);
        thread.start();
        this.beaconThread = thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnnouncementBeacon$lambda$13(CinemaMdnsAdvertiser cinemaMdnsAdvertiser) {
        long j;
        long[] jArr = {250, 1200, 3000, 6000};
        int i = 0;
        while (cinemaMdnsAdvertiser.beaconRunning.get()) {
            if (i < 4) {
                j = jArr[i];
                i++;
            } else {
                j = 10000;
            }
            try {
                Thread.sleep(j);
                if (!cinemaMdnsAdvertiser.beaconRunning.get()) {
                    return;
                } else {
                    cinemaMdnsAdvertiser.fpTransmitBeaconBurst(3600);
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    private final void fpTransmitBeaconBurst(int i) {
        Object obj;
        List<BeaconTarget> list = this.lastBeaconTargets;
        if (list.isEmpty() || this.lastBeaconPort <= 0) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaMdnsAdvertiser cinemaMdnsAdvertiser = this;
            obj = Result.constructor-impl(InetAddress.getByName(MDNS_GROUP_V4));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        InetAddress inetAddress = (InetAddress) obj;
        if (inetAddress == null) {
            return;
        }
        for (BeaconTarget beaconTarget : list) {
            Companion companion3 = INSTANCE;
            int i2 = i;
            byte[] bArrFpComposeMdnsSvcAnnouncementPacket = companion3.fpComposeMdnsSvcAnnouncementPacket("_airplay._tcp", this.lastBeaconName, beaconTarget.fpFetchPeerCaption(), beaconTarget.getIpv4(), this.lastBeaconPort, this.lastBeaconAirPlayTxt, i2);
            byte[] bArrFpComposeMdnsSvcAnnouncementPacket2 = companion3.fpComposeMdnsSvcAnnouncementPacket("_raop._tcp", this.lastBeaconRaopName, beaconTarget.fpFetchPeerCaption(), beaconTarget.getIpv4(), this.lastBeaconPort, this.lastBeaconRaopTxt, i2);
            try {
                Result.Companion companion4 = Result.Companion;
                CinemaMdnsAdvertiser cinemaMdnsAdvertiser2 = this;
                MulticastSocket multicastSocket = new MulticastSocket();
                try {
                    MulticastSocket multicastSocket2 = multicastSocket;
                    multicastSocket2.setReuseAddress(true);
                    multicastSocket2.setTimeToLive(255);
                    multicastSocket2.setNetworkInterface(beaconTarget.fpFetchIface());
                    multicastSocket2.send(new DatagramPacket(bArrFpComposeMdnsSvcAnnouncementPacket, bArrFpComposeMdnsSvcAnnouncementPacket.length, inetAddress, MDNS_PORT));
                    multicastSocket2.send(new DatagramPacket(bArrFpComposeMdnsSvcAnnouncementPacket2, bArrFpComposeMdnsSvcAnnouncementPacket2.length, inetAddress, MDNS_PORT));
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(multicastSocket, (Throwable) null);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(multicastSocket, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                Result.Companion companion5 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
            i = i2;
        }
    }

    private final Network fpLookupMatchingWlanNet(Inet4Address inet4Address) {
        Object obj;
        LinkProperties linkProperties;
        try {
            Result.Companion companion = Result.Companion;
            CinemaMdnsAdvertiser cinemaMdnsAdvertiser = this;
            Object systemService = this.context.getApplicationContext().getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                return null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null) {
                linkedHashSet.add(activeNetwork);
            }
            Network[] allNetworks = connectivityManager.getAllNetworks();
            Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
            for (Network network : allNetworks) {
                linkedHashSet.add(network);
            }
            Iterator it = linkedHashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Network network2 = (Network) next;
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network2);
                if (networkCapabilities != null && networkCapabilities.hasTransport(1) && (linkProperties = connectivityManager.getLinkProperties(network2)) != null) {
                    String interfaceName = linkProperties.getInterfaceName();
                    if (interfaceName == null) {
                        interfaceName = "";
                    }
                    if (interfaceName.length() <= 0 || !INSTANCE.fpVerifyExcludedInterfaceTag(interfaceName)) {
                        List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
                        Intrinsics.checkNotNullExpressionValue(linkAddresses, "getLinkAddresses(...)");
                        List<LinkAddress> list = linkAddresses;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                InetAddress address = ((LinkAddress) it2.next()).getAddress();
                                if ((address instanceof Inet4Address) && Intrinsics.areEqual(address, inet4Address)) {
                                    return network2;
                                }
                            }
                        }
                    }
                }
            }
            obj = Result.constructor-impl((Object) null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (Network) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final boolean fpEnrollNetScopedSysNsd(Network network, String str, String str2, final int i, Map<String, String> map, Map<String, String> map2) {
        Object obj;
        boolean z;
        if (Build.VERSION.SDK_INT < DNS_TYPE_SRV) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaMdnsAdvertiser cinemaMdnsAdvertiser = this;
            Object systemService = this.context.getApplicationContext().getSystemService("servicediscovery");
            NsdManager nsdManager = systemService instanceof NsdManager ? (NsdManager) systemService : null;
            if (nsdManager == null) {
                return false;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(2);
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            Executor executor = new Executor() { // from class: com.zcplay.ext.cinema.CinemaMdnsAdvertiser$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    runnable.run();
                }
            };
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceName(str);
            nsdServiceInfo.setServiceType("_airplay._tcp");
            nsdServiceInfo.setPort(i);
            Api33NsdHelper.INSTANCE.setNetwork(nsdServiceInfo, network);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                nsdServiceInfo.setAttribute(entry.getKey(), entry.getValue());
            }
            NsdManager.RegistrationListener registrationListener = new NsdManager.RegistrationListener() { // from class: com.zcplay.ext.cinema.CinemaMdnsAdvertiser$registerNetworkScopedSystemNsd$1$apListener$1
                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onServiceUnregistered(NsdServiceInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onUnregistrationFailed(NsdServiceInfo info, int errorCode) {
                    Intrinsics.checkNotNullParameter(info, "info");
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onServiceRegistered(NsdServiceInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    atomicBoolean.set(true);
                    this.onLog.invoke("NSD(Wi-Fi) registered _airplay._tcp as '" + info.getServiceName() + "' port=" + i);
                    countDownLatch.countDown();
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onRegistrationFailed(NsdServiceInfo info, int errorCode) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    this.onLog.invoke("NSD(Wi-Fi) _airplay._tcp registration failed code=" + errorCode);
                    countDownLatch.countDown();
                }
            };
            NsdServiceInfo nsdServiceInfo2 = new NsdServiceInfo();
            nsdServiceInfo2.setServiceName(str2);
            nsdServiceInfo2.setServiceType("_raop._tcp");
            nsdServiceInfo2.setPort(i);
            Api33NsdHelper.INSTANCE.setNetwork(nsdServiceInfo2, network);
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                nsdServiceInfo2.setAttribute(entry2.getKey(), entry2.getValue());
            }
            NsdManager.RegistrationListener registrationListener2 = new NsdManager.RegistrationListener() { // from class: com.zcplay.ext.cinema.CinemaMdnsAdvertiser$registerNetworkScopedSystemNsd$1$rListener$1
                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onServiceUnregistered(NsdServiceInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onUnregistrationFailed(NsdServiceInfo info, int errorCode) {
                    Intrinsics.checkNotNullParameter(info, "info");
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onServiceRegistered(NsdServiceInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    atomicBoolean2.set(true);
                    this.onLog.invoke("NSD(Wi-Fi) registered _raop._tcp as '" + info.getServiceName() + "' port=" + i);
                    countDownLatch.countDown();
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onRegistrationFailed(NsdServiceInfo info, int errorCode) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    this.onLog.invoke("NSD(Wi-Fi) _raop._tcp registration failed code=" + errorCode);
                    countDownLatch.countDown();
                }
            };
            this.nsdManager = nsdManager;
            this.nsdAirPlayListener = registrationListener;
            this.nsdRaopListener = registrationListener2;
            NsdManager.RegistrationListener registrationListener3 = registrationListener;
            NsdManager nsdManager2 = nsdManager;
            Api33NsdHelper.INSTANCE.registerService(nsdManager2, nsdServiceInfo, 1, executor, registrationListener3);
            Api33NsdHelper.INSTANCE.registerService(nsdManager2, nsdServiceInfo2, 1, executor, registrationListener2);
            boolean zAwait = countDownLatch.await(1800L, TimeUnit.MILLISECONDS);
            if (zAwait && atomicBoolean.get() && atomicBoolean2.get()) {
                z = true;
            } else {
                this.onLog.invoke("NSD(Wi-Fi) incomplete (done=" + zAwait + " ap=" + atomicBoolean.get() + " raop=" + atomicBoolean2.get() + "), falling back to JmDNS");
                fpWithdrawSysNsdLocked();
                z = false;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            this.onLog.invoke("NSD(Wi-Fi) registration exception: " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
            fpWithdrawSysNsdLocked();
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    private final boolean fpEnrollLegacySysNsd(String str, String str2, final int i, Map<String, String> map, Map<String, String> map2) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            CinemaMdnsAdvertiser cinemaMdnsAdvertiser = this;
            Object systemService = this.context.getApplicationContext().getSystemService("servicediscovery");
            NsdManager nsdManager = systemService instanceof NsdManager ? (NsdManager) systemService : null;
            if (nsdManager == null) {
                return false;
            }
            this.nsdManager = nsdManager;
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceName(str);
            nsdServiceInfo.setServiceType("_airplay._tcp");
            nsdServiceInfo.setPort(i);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                nsdServiceInfo.setAttribute(entry.getKey(), entry.getValue());
            }
            NsdManager.RegistrationListener registrationListener = new NsdManager.RegistrationListener() { // from class: com.zcplay.ext.cinema.CinemaMdnsAdvertiser$registerLegacySystemNsd$1$apListener$1
                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onServiceUnregistered(NsdServiceInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onUnregistrationFailed(NsdServiceInfo info, int errorCode) {
                    Intrinsics.checkNotNullParameter(info, "info");
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onServiceRegistered(NsdServiceInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    this.$this_runCatching.onLog.invoke("NSD registered _airplay._tcp as '" + info.getServiceName() + "' port=" + i);
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onRegistrationFailed(NsdServiceInfo info, int errorCode) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    this.$this_runCatching.onLog.invoke("NSD _airplay._tcp registration failed code=" + errorCode);
                }
            };
            this.nsdAirPlayListener = registrationListener;
            nsdManager.registerService(nsdServiceInfo, 1, registrationListener);
            NsdServiceInfo nsdServiceInfo2 = new NsdServiceInfo();
            nsdServiceInfo2.setServiceName(str2);
            nsdServiceInfo2.setServiceType("_raop._tcp");
            nsdServiceInfo2.setPort(i);
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                nsdServiceInfo2.setAttribute(entry2.getKey(), entry2.getValue());
            }
            NsdManager.RegistrationListener registrationListener2 = new NsdManager.RegistrationListener() { // from class: com.zcplay.ext.cinema.CinemaMdnsAdvertiser$registerLegacySystemNsd$1$rListener$1
                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onServiceUnregistered(NsdServiceInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onUnregistrationFailed(NsdServiceInfo info, int errorCode) {
                    Intrinsics.checkNotNullParameter(info, "info");
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onServiceRegistered(NsdServiceInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    this.$this_runCatching.onLog.invoke("NSD registered _raop._tcp as '" + info.getServiceName() + "' port=" + i);
                }

                @Override // android.net.nsd.NsdManager.RegistrationListener
                public void onRegistrationFailed(NsdServiceInfo info, int errorCode) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    this.$this_runCatching.onLog.invoke("NSD _raop._tcp registration failed code=" + errorCode);
                }
            };
            this.nsdRaopListener = registrationListener2;
            nsdManager.registerService(nsdServiceInfo2, 1, registrationListener2);
            obj = Result.constructor-impl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            this.onLog.invoke("NSD registration skipped: " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    private final void fpWithdrawSysNsdLocked() {
        NsdManager nsdManager = this.nsdManager;
        NsdManager.RegistrationListener registrationListener = this.nsdAirPlayListener;
        NsdManager.RegistrationListener registrationListener2 = this.nsdRaopListener;
        this.nsdManager = null;
        this.nsdAirPlayListener = null;
        this.nsdRaopListener = null;
        if (nsdManager != null) {
            if (registrationListener != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    CinemaMdnsAdvertiser cinemaMdnsAdvertiser = this;
                    nsdManager.unregisterService(registrationListener);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            if (registrationListener2 != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    CinemaMdnsAdvertiser cinemaMdnsAdvertiser2 = this;
                    nsdManager.unregisterService(registrationListener2);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0051 A[Catch: all -> 0x0112, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x000c, B:6:0x000f, B:12:0x002c, B:14:0x0051, B:15:0x0071, B:17:0x0077, B:19:0x007f, B:20:0x0082, B:21:0x00ab, B:22:0x00b1, B:24:0x00b7, B:30:0x00de, B:31:0x00e8, B:40:0x010c, B:39:0x0103, B:11:0x0023, B:33:0x00ee, B:35:0x00f9, B:36:0x00fc, B:8:0x0014, B:27:0x00cf), top: B:50:0x0001, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0077 A[Catch: all -> 0x0112, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x000c, B:6:0x000f, B:12:0x002c, B:14:0x0051, B:15:0x0071, B:17:0x0077, B:19:0x007f, B:20:0x0082, B:21:0x00ab, B:22:0x00b1, B:24:0x00b7, B:30:0x00de, B:31:0x00e8, B:40:0x010c, B:39:0x0103, B:11:0x0023, B:33:0x00ee, B:35:0x00f9, B:36:0x00fc, B:8:0x0014, B:27:0x00cf), top: B:50:0x0001, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x007f A[Catch: all -> 0x0112, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x000c, B:6:0x000f, B:12:0x002c, B:14:0x0051, B:15:0x0071, B:17:0x0077, B:19:0x007f, B:20:0x0082, B:21:0x00ab, B:22:0x00b1, B:24:0x00b7, B:30:0x00de, B:31:0x00e8, B:40:0x010c, B:39:0x0103, B:11:0x0023, B:33:0x00ee, B:35:0x00f9, B:36:0x00fc, B:8:0x0014, B:27:0x00cf), top: B:50:0x0001, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00b7 A[Catch: all -> 0x0112, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x000c, B:6:0x000f, B:12:0x002c, B:14:0x0051, B:15:0x0071, B:17:0x0077, B:19:0x007f, B:20:0x0082, B:21:0x00ab, B:22:0x00b1, B:24:0x00b7, B:30:0x00de, B:31:0x00e8, B:40:0x010c, B:39:0x0103, B:11:0x0023, B:33:0x00ee, B:35:0x00f9, B:36:0x00fc, B:8:0x0014, B:27:0x00cf), top: B:50:0x0001, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8 A[Catch: all -> 0x0112, EDGE_INSN: B:58:0x00e8->B:31:0x00e8 BREAK  A[LOOP:1: B:22:0x00b1->B:59:0x00b1], TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x000c, B:6:0x000f, B:12:0x002c, B:14:0x0051, B:15:0x0071, B:17:0x0077, B:19:0x007f, B:20:0x0082, B:21:0x00ab, B:22:0x00b1, B:24:0x00b7, B:30:0x00de, B:31:0x00e8, B:40:0x010c, B:39:0x0103, B:11:0x0023, B:33:0x00ee, B:35:0x00f9, B:36:0x00fc, B:8:0x0014, B:27:0x00cf), top: B:50:0x0001, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f9 A[Catch: all -> 0x0102, TryCatch #0 {all -> 0x0102, blocks: (B:33:0x00ee, B:35:0x00f9, B:36:0x00fc), top: B:46:0x00ee, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8 A[EDGE_INSN: B:58:0x00e8->B:31:0x00e8 BREAK  A[LOOP:1: B:22:0x00b1->B:59:0x00b1], SYNTHETIC] */
    public final synchronized void stop() {
        List list;
        WifiManager.MulticastLock multicastLock;
        long jNanoTime;
        ArrayList<Thread> arrayList;
        long millis;
        int i = 0;
        boolean andSet = this.beaconRunning.getAndSet(false);
        Thread thread = this.beaconThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.beaconThread = null;
        if (andSet) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaMdnsAdvertiser cinemaMdnsAdvertiser = this;
                fpTransmitBeaconBurst(0);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            this.lastBeaconTargets = CollectionsKt.emptyList();
            this.lastAdvertiseSignature = "";
            fpWithdrawSysNsdLocked();
            list = CollectionsKt.toList(this.jmdnsList);
            this.jmdnsList.clear();
            this.boundAddress = null;
            if (!list.isEmpty()) {
                jNanoTime = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(1200L);
                List list2 = list;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final JmDNS jmDNS = (JmDNS) obj;
                    Thread thread2 = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaMdnsAdvertiser$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            CinemaMdnsAdvertiser.stop$lambda$42$lambda$40(this.f$0, jmDNS);
                        }
                    }, "ZkCinema-JmDNS-Close-" + i);
                    thread2.setDaemon(true);
                    thread2.start();
                    arrayList.add(thread2);
                    i = i2;
                }
                for (Thread thread3 : arrayList) {
                    millis = TimeUnit.NANOSECONDS.toMillis(jNanoTime - System.nanoTime());
                    if (millis > 0) {
                        break;
                    }
                    try {
                        Result.Companion companion3 = Result.Companion;
                        CinemaMdnsAdvertiser cinemaMdnsAdvertiser2 = this;
                        thread3.join(millis);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                }
                multicastLock = this.multicastLock;
                this.multicastLock = null;
                if (multicastLock != null) {
                    try {
                        Result.Companion companion5 = Result.Companion;
                        CinemaMdnsAdvertiser cinemaMdnsAdvertiser3 = this;
                        if (multicastLock.isHeld()) {
                            multicastLock.release();
                        }
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                }
                this.lastStatusSummary = "已停止";
            } else {
                multicastLock = this.multicastLock;
                this.multicastLock = null;
                if (multicastLock != null) {
                    Result.Companion companion7 = Result.Companion;
                    CinemaMdnsAdvertiser cinemaMdnsAdvertiser4 = this;
                    if (multicastLock.isHeld()) {
                        multicastLock.release();
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                }
                this.lastStatusSummary = "已停止";
            }
        } else {
            this.lastBeaconTargets = CollectionsKt.emptyList();
            this.lastAdvertiseSignature = "";
            fpWithdrawSysNsdLocked();
            list = CollectionsKt.toList(this.jmdnsList);
            this.jmdnsList.clear();
            this.boundAddress = null;
            if (!list.isEmpty()) {
                jNanoTime = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(1200L);
                List list3 = list;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                while (r0.hasNext()) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final JmDNS jmDNS2 = (JmDNS) obj;
                    Thread thread4 = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaMdnsAdvertiser$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            CinemaMdnsAdvertiser.stop$lambda$42$lambda$40(this.f$0, jmDNS2);
                        }
                    }, "ZkCinema-JmDNS-Close-" + i);
                    thread4.setDaemon(true);
                    thread4.start();
                    arrayList.add(thread4);
                    i = i3;
                }
                while (r0.hasNext()) {
                    millis = TimeUnit.NANOSECONDS.toMillis(jNanoTime - System.nanoTime());
                    if (millis > 0) {
                        break;
                        break;
                    }
                    Result.Companion companion8 = Result.Companion;
                    CinemaMdnsAdvertiser cinemaMdnsAdvertiser5 = this;
                    thread3.join(millis);
                    Result.constructor-impl(Unit.INSTANCE);
                }
                multicastLock = this.multicastLock;
                this.multicastLock = null;
                if (multicastLock != null) {
                    Result.Companion companion9 = Result.Companion;
                    CinemaMdnsAdvertiser cinemaMdnsAdvertiser6 = this;
                    if (multicastLock.isHeld()) {
                        multicastLock.release();
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                }
                this.lastStatusSummary = "已停止";
            } else {
                multicastLock = this.multicastLock;
                this.multicastLock = null;
                if (multicastLock != null) {
                    Result.Companion companion10 = Result.Companion;
                    CinemaMdnsAdvertiser cinemaMdnsAdvertiser7 = this;
                    if (multicastLock.isHeld()) {
                        multicastLock.release();
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                }
                this.lastStatusSummary = "已停止";
            }
        }
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$42$lambda$40(CinemaMdnsAdvertiser cinemaMdnsAdvertiser, JmDNS jmDNS) {
        try {
            Result.Companion companion = Result.Companion;
            jmDNS.unregisterAllServices();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            jmDNS.close();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: compiled from: CinemaMdnsAdvertiser.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ.\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012¨\u0006\u0013"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaMdnsAdvertiser$Api33NsdHelper;", "", "<init>", "()V", "setNetwork", "", "info", "Landroid/net/nsd/NsdServiceInfo;", "network", "Landroid/net/Network;", "registerService", "mgr", "Landroid/net/nsd/NsdManager;", "protocolType", "", "executor", "Ljava/util/concurrent/Executor;", "listener", "Landroid/net/nsd/NsdManager$RegistrationListener;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Api33NsdHelper {
        public static final Api33NsdHelper INSTANCE = new Api33NsdHelper();

        private Api33NsdHelper() {
        }

        public final void setNetwork(NsdServiceInfo info, Network network) {
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(network, "network");
            if (Build.VERSION.SDK_INT >= CinemaMdnsAdvertiser.DNS_TYPE_SRV) {
                info.setNetwork(network);
            }
        }

        public final void registerService(NsdManager mgr, NsdServiceInfo info, int protocolType, Executor executor, NsdManager.RegistrationListener listener) {
            Intrinsics.checkNotNullParameter(mgr, "mgr");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (Build.VERSION.SDK_INT >= CinemaMdnsAdvertiser.DNS_TYPE_SRV) {
                mgr.registerService(info, protocolType, executor, listener);
            }
        }
    }
}
