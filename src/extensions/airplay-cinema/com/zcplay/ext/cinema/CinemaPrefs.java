package com.zcplay.ext.cinema;

import android.content.SharedPreferences;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaPrefs.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0000\u0018\u0000 12\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010)\u001a\u00020\u001fJ\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020\u001fJ\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020+H\u0002J\u0010\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR$\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R$\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016R\u0014\u0010'\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016¨\u00062"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaPrefs;", "", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "value", "", "backgroundReceiverEnabled", "getBackgroundReceiverEnabled", "()Z", "setBackgroundReceiverEnabled", "(Z)V", "surroundEnabled", "getSurroundEnabled", "setSurroundEnabled", "overlayEnabled", "getOverlayEnabled", "setOverlayEnabled", "", "targetDisplayId", "getTargetDisplayId", "()I", "setTargetDisplayId", "(I)V", "audioFocusMode", "getAudioFocusMode", "setAudioFocusMode", "hevcMirrorEnabled", "getHevcMirrorEnabled", "setHevcMirrorEnabled", "", "deviceName", "getDeviceName", "()Ljava/lang/String;", "setDeviceName", "(Ljava/lang/String;)V", "airplayPort", "getAirplayPort", "dlnaPort", "getDlnaPort", "getOrCreateDeviceMac", "getOrCreateEd25519Seed", "", "getOrCreateDlnaUdn", "bytesToHex", "bytes", "hexToBytes", "hex", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaPrefs {
    public static final int AUDIO_FOCUS_MIX_ONLY = 1;
    public static final int AUDIO_FOCUS_SMART_NAV = 0;
    public static final int DEFAULT_AIRPLAY_PORT = 7110;
    public static final int DEFAULT_AUDIO_FOCUS = 1;
    public static final String DEFAULT_DEVICE_NAME = "ZCarPlay AirPlay";
    public static final int DEFAULT_DLNA_PORT = 7108;
    public static final int DISPLAY_AUTO_SECONDARY = -1;
    public static final int DISPLAY_MAIN = 0;
    private static final String KEY_AUDIO_FOCUS_MODE = "cinema_audio_focus_mode";
    private static final String KEY_BG_RECEIVER = "cinema_bg_receiver_enabled";
    private static final String KEY_DEVICE_MAC = "cinema_device_mac";
    private static final String KEY_DEVICE_NAME = "cinema_device_name";
    private static final String KEY_DLNA_UDN = "cinema_dlna_udn";
    private static final String KEY_ED25519_SEED = "cinema_ed25519_seed_hex";
    private static final String KEY_HEVC_MIRROR_ENABLED = "cinema_hevc_mirror_enabled";
    private static final String KEY_NAME_MIGRATED_ZK_AIRPLAY = "cinema_name_migrated_zk_airplay";
    private static final String KEY_OVERLAY_ENABLED = "cinema_overlay_enabled";
    private static final String KEY_SURROUND_ENABLED = "cinema_surround_enabled";
    private static final String KEY_TARGET_DISPLAY = "cinema_target_display_id";
    private static final String LEGACY_DEFAULT_DEVICE_NAME = "FreePlay Cinema";
    private final int airplayPort;
    private final int dlnaPort;
    private final SharedPreferences prefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> DEVICE_NAME_PRESETS = CollectionsKt.listOf(new String[]{"AirPlay", "Car Cinema", "ZCarPlay 影院", "车载影院"});

    /* JADX INFO: compiled from: CinemaPrefs.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaPrefs$Companion;", "", "<init>", "()V", "DEFAULT_DEVICE_NAME", "", "LEGACY_DEFAULT_DEVICE_NAME", "DEFAULT_AIRPLAY_PORT", "", "DEFAULT_DLNA_PORT", "DISPLAY_MAIN", "DISPLAY_AUTO_SECONDARY", "AUDIO_FOCUS_SMART_NAV", "AUDIO_FOCUS_MIX_ONLY", "DEFAULT_AUDIO_FOCUS", "KEY_BG_RECEIVER", "KEY_SURROUND_ENABLED", "KEY_OVERLAY_ENABLED", "KEY_TARGET_DISPLAY", "KEY_AUDIO_FOCUS_MODE", "KEY_HEVC_MIRROR_ENABLED", "KEY_DEVICE_NAME", "KEY_NAME_MIGRATED_ZK_AIRPLAY", "KEY_DEVICE_MAC", "KEY_ED25519_SEED", "KEY_DLNA_UDN", "DEVICE_NAME_PRESETS", "", "getDEVICE_NAME_PRESETS", "()Ljava/util/List;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> fpFetchPresets() {
            return CinemaPrefs.DEVICE_NAME_PRESETS;
        }
    }

    public CinemaPrefs(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "prefs");
        this.prefs = sharedPreferences;
        this.airplayPort = DEFAULT_AIRPLAY_PORT;
        this.dlnaPort = DEFAULT_DLNA_PORT;
    }

    public final boolean fpFetchBgReceiverEnabled() {
        return this.prefs.getBoolean(KEY_BG_RECEIVER, false);
    }

    public final void fpAssignBgReceiverEnabled(boolean z) {
        this.prefs.edit().putBoolean(KEY_BG_RECEIVER, z).apply();
    }

    public final boolean fpFetchSpatialEnabled() {
        return this.prefs.getBoolean(KEY_SURROUND_ENABLED, false);
    }

    public final void fpAssignSpatialEnabled(boolean z) {
        this.prefs.edit().putBoolean(KEY_SURROUND_ENABLED, z).apply();
    }

    public final boolean getOverlayEnabled() {
        return this.prefs.getBoolean(KEY_OVERLAY_ENABLED, false);
    }

    public final void setOverlayEnabled(boolean z) {
        this.prefs.edit().putBoolean(KEY_OVERLAY_ENABLED, z).apply();
    }

    public final int fpFetchDestPanelUid() {
        return this.prefs.getInt(KEY_TARGET_DISPLAY, 0);
    }

    public final void fpAssignDestPanelUid(int i) {
        this.prefs.edit().putInt(KEY_TARGET_DISPLAY, i).apply();
    }

    public final int fpFetchSoundSelProfile() {
        return this.prefs.getInt(KEY_AUDIO_FOCUS_MODE, 1) == 0 ? 0 : 1;
    }

    public final void fpAssignSoundSelProfile(int i) {
        this.prefs.edit().putInt(KEY_AUDIO_FOCUS_MODE, i != 1 ? 0 : 1).apply();
    }

    public final boolean fpFetchHevcFlipEnabled() {
        return this.prefs.getBoolean(KEY_HEVC_MIRROR_ENABLED, true);
    }

    public final void fpAssignHevcFlipEnabled(boolean z) {
        this.prefs.edit().putBoolean(KEY_HEVC_MIRROR_ENABLED, z).apply();
    }

    public final String getDeviceName() {
        String string = this.prefs.getString(KEY_DEVICE_NAME, null);
        String string2 = string != null ? StringsKt.trim(string).toString() : null;
        String str = string2;
        if (str == null || str.length() == 0) {
            return "AirPlay";
        }
        if (!Intrinsics.areEqual(string2, "FreePlay Cinema") || this.prefs.getBoolean(KEY_NAME_MIGRATED_ZK_AIRPLAY, false)) {
            return string2;
        }
        this.prefs.edit().putString(KEY_DEVICE_NAME, "AirPlay").putBoolean(KEY_NAME_MIGRATED_ZK_AIRPLAY, true).apply();
        return "AirPlay";
    }

    public final void setDeviceName(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.prefs.edit().putString(KEY_DEVICE_NAME, CinemaMdnsAdvertiser.INSTANCE.fpSanitizeNodeTag(str)).putBoolean(KEY_NAME_MIGRATED_ZK_AIRPLAY, true).apply();
    }

    /* JADX INFO: renamed from: fpFetchAirplayEp, reason: from getter */
    public final int getAirplayPort() {
        return this.airplayPort;
    }

    /* JADX INFO: renamed from: fpFetchDlnaEp, reason: from getter */
    public final int getDlnaPort() {
        return this.dlnaPort;
    }

    public final synchronized String fpFetchOrSpawnNodeMac() {
        String string = this.prefs.getString(KEY_DEVICE_MAC, null);
        String string2 = string != null ? StringsKt.trim(string).toString() : null;
        if (string2 != null) {
            if (new Regex("^[0-9A-F]{2}(:[0-9A-F]{2}){5}$").matches(string2)) {
                return string2;
            }
        }
        byte[] bArr = new byte[3];
        new SecureRandom().nextBytes(bArr);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "58:55:CA:%02X:%02X:%02X", Arrays.copyOf(new Object[]{Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.prefs.edit().putString(KEY_DEVICE_MAC, str).apply();
        return str;
    }

    public final synchronized byte[] fpFetchOrSpawnEd25519Seed() {
        String string = this.prefs.getString(KEY_ED25519_SEED, null);
        String string2 = string != null ? StringsKt.trim(string).toString() : null;
        if (string2 != null && string2.length() == 64) {
            String str = string2;
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    return fpOpHexToBytes(string2);
                }
                char cCharAt = str.charAt(i);
                if (('0' > cCharAt || cCharAt >= ':') && ('a' > cCharAt || cCharAt >= 'g')) {
                    break;
                }
                i++;
            }
        }
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        this.prefs.edit().putString(KEY_ED25519_SEED, bytesToHex(bArr)).apply();
        return bArr;
    }

    public final synchronized String fpFetchOrSpawnDlnaUdn() {
        String string = this.prefs.getString(KEY_DLNA_UDN, null);
        String string2 = string != null ? StringsKt.trim(string).toString() : null;
        String str = string2;
        if (str != null && !StringsKt.isBlank(str)) {
            return string2;
        }
        String str2 = "uuid:" + UUID.randomUUID();
        this.prefs.edit().putString(KEY_DLNA_UDN, str2).apply();
        return str2;
    }

    private final String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append("0123456789abcdef".charAt((b >>> 4) & 15));
            sb.append("0123456789abcdef".charAt(b & 15));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final byte[] fpOpHexToBytes(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String strSubstring = str.substring(i2, i2 + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            bArr[i] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
        }
        return bArr;
    }
}
