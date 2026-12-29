package com.shilapi.xcertplay.backup;

/* JADX INFO: compiled from: SettingsBackupCodec.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002+,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0013J*\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010 \u001a\u00020!H\u0002J\"\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0002J\u0019\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010%J\u0019\u0010&\u001a\u0004\u0018\u00010'2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010(J\u001a\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0002J\u0010\u0010*\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/shilapi/xcertplay/backup/SettingsBackupCodec;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "FORMAT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "VERSION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "AIRPLAY_KEYS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "AIRPLAY_PREFIXES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DIPLAY_KEYS", "PICTURE_KEYS", "CAR_HOTSPOT_KEYS", "FILES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/backup/SettingsBackupCodec$Policy$Allow;", "export", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "appVersion", "import", "Lcom/shilapi/xcertplay/backup/SettingsImportOutcome;", "document", "storeTyped", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "editor", "Landroid/content/SharedPreferences$Editor;", "key", "value", "type", "Lcom/shilapi/xcertplay/backup/SettingsBackupCodec$KeyType;", "inferred", "integral", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/Object;)Ljava/lang/Long;", "decimal", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/Object;)Ljava/lang/Float;", "stringSet", "jsonValue", "KeyType", "Policy", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SettingsBackupCodec {
    private static final java.util.Set<java.lang.String> AIRPLAY_KEYS;
    private static final java.util.List<java.lang.String> AIRPLAY_PREFIXES;
    private static final java.util.Set<java.lang.String> CAR_HOTSPOT_KEYS;
    private static final java.util.Set<java.lang.String> DIPLAY_KEYS;
    private static final java.util.Map<java.lang.String, com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow> FILES;
    public static final java.lang.String FORMAT = "diplay-settings";
    public static final com.shilapi.xcertplay.backup.SettingsBackupCodec INSTANCE = new com.shilapi.xcertplay.backup.SettingsBackupCodec();
    private static final java.util.Set<java.lang.String> PICTURE_KEYS;
    public static final int VERSION = 1;

    /* JADX INFO: compiled from: SettingsBackupCodec.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/backup/SettingsBackupCodec$KeyType;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "BOOLEAN", "INT", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum KeyType {
        BOOLEAN,
        INT;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SettingsBackupCodec.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType.values().length];
            try {
                iArr[com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType.BOOLEAN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType.INT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SettingsBackupCodec() {
    }

    static {
        java.util.Set<java.lang.String> of = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"display_scale_tenths", "ui_scale_percent", "hevc_enabled", "hevc_software_decoder", "display_scale_percent", "advanced_audio_channel_mapping", "audio_focus_enabled", "audio_focus_auto_yield", "navigation_prompt_audio_focus", "disable_media_key_audio_focus", "media_audio_channel", "navigation_audio_channel", "navigation_stream_type", "wireless_enabled", "wireless_hotspot_mode", "wifi_p2p_preferred_channel", com.shilapi.xcertplay.AirPlayPersistence.KEY_WIFI_DIRECT_SCAN_PAUSE, "navigation_audio_attenuation_db", "navigation_music_percent", "location_source_mode", "parked_location_hold", "manual_hotspot_band", "manual_hotspot_channel", "manual_hotspot_security", "app_appearance", "ambient_lux_threshold", "display_fps", "media_buffer_ms", "wired_media_buffer_ms", "main_buffered_audio", "ambient_delay_seconds", "speech_without_8_16_khz", "car_bluetooth_audio", "call_echo_cancellation", "call_voice_filter", "call_speakerphone", "smooth_video", "direct_video_output", "low_latency_decoder", "mtk_decoder_tuning", "fps_counter", "adb_cluster_activity_enabled", "platform21_cluster_enabled", "center_map_overlay", "center_map_auto_hide", "center_map_follows_dashboard", "settings_gesture_fingers", "display_width_physical_mm", "display_physical_size_basis", "right_hand_drive", "hide_top_bar", "hide_bottom_bar", "temporary_system_bars", "harman_fullscreen", "carplay_same_task", "safe_area_draw_outside", "main_display_disable_safe_area", "black_corner_radius_dp", "adapt_pip_resolution", "auto_start_on_boot", "bt_suspend_during_carplay", "launcher_bubble", "launcher_bubble_size", "bt_suspend_delay_seconds", "location_reporting_enabled", "external_controller", "usb_charging_current"});
        AIRPLAY_KEYS = of;
        java.util.List<java.lang.String> listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"cluster_", "carplay_night_"});
        AIRPLAY_PREFIXES = listListOf;
        java.util.Set<java.lang.String> of2 = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"auto_connect", "connect_on_phone_bluetooth", "default_connection_mode", "settings_force_full_layout", "app_appearance_button", "picture_controls", "settings_gesture_fingers"});
        DIPLAY_KEYS = of2;
        java.util.Set<java.lang.String> set = kotlin.collections.CollectionsKt.toSet(com.shilapi.xcertplay.CarPlayPicture.INSTANCE.getKeys());
        PICTURE_KEYS = set;
        CAR_HOTSPOT_KEYS = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"auto_enable", "config_write"});
        kotlin.Pair[] pairArr = new kotlin.Pair[5];
        kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
        java.util.List list = null;
        pairArr[0] = kotlin.TuplesKt.to("diplay_side_panel", new com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow(kotlin.collections.SetsKt.setOf(new java.lang.String[]{"enabled", "visible", "carplay_sixths"}), list, kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("enabled", com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType.BOOLEAN), kotlin.TuplesKt.to("visible", com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType.BOOLEAN), kotlin.TuplesKt.to("carplay_sixths", com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType.INT)}), 2, defaultConstructorMarker));
        pairArr[1] = kotlin.TuplesKt.to("xcertplay_airplay", new com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow(of, listListOf, null, 4, list));
        pairArr[2] = kotlin.TuplesKt.to("diplay", new com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow(of2, list, null, 6, defaultConstructorMarker));
        java.util.Set<java.lang.String> set2 = set;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(set2, 10)), 16));
        for (java.lang.Object obj : set2) {
            linkedHashMap.put(obj, com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType.INT);
        }
        pairArr[3] = kotlin.TuplesKt.to("carplay_picture", new com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow(set, null, linkedHashMap, 2, null));
        java.util.Set<java.lang.String> set3 = CAR_HOTSPOT_KEYS;
        java.util.Set<java.lang.String> set4 = set3;
        java.util.LinkedHashMap linkedHashMap2 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(set4, 10)), 16));
        for (java.lang.Object obj2 : set4) {
            linkedHashMap2.put(obj2, com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType.BOOLEAN);
        }
        pairArr[4] = kotlin.TuplesKt.to("diplay_car_hotspot", new com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow(set3, null, linkedHashMap2, 2, null));
        FILES = kotlin.collections.MapsKt.mapOf(pairArr);
    }

    /* JADX INFO: compiled from: SettingsBackupCodec.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0001\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&\u0082\u0001\u0001\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/backup/SettingsBackupCodec$Policy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "includes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "typeOf", "Lcom/shilapi/xcertplay/backup/SettingsBackupCodec$KeyType;", "Allow", "Lcom/shilapi/xcertplay/backup/SettingsBackupCodec$Policy$Allow;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private interface Policy {
        boolean includes(java.lang.String key);

        com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType typeOf(java.lang.String key);

        /* JADX INFO: compiled from: SettingsBackupCodec.kt */
        @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/backup/SettingsBackupCodec$Policy$Allow;", "Lcom/shilapi/xcertplay/backup/SettingsBackupCodec$Policy;", "keys", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "prefixes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "types", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/backup/SettingsBackupCodec$KeyType;", "<init>", "(Ljava/util/Set;Ljava/util/List;Ljava/util/Map;)V", "getKeys", "()Ljava/util/Set;", "getPrefixes", "()Ljava/util/List;", "getTypes", "()Ljava/util/Map;", "includes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", "typeOf", "component1", "component2", "component3", "copy", "equals", "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Allow implements com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy {
            private final java.util.Set<java.lang.String> keys;
            private final java.util.List<java.lang.String> prefixes;
            private final java.util.Map<java.lang.String, com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType> types;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow copy$default(com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow allow, java.util.Set set, java.util.List list, java.util.Map map, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    set = allow.keys;
                }
                if ((i & 2) != 0) {
                    list = allow.prefixes;
                }
                if ((i & 4) != 0) {
                    map = allow.types;
                }
                return allow.copy(set, list, map);
            }

            public final java.util.Set<java.lang.String> component1() {
                return this.keys;
            }

            public final java.util.List<java.lang.String> component2() {
                return this.prefixes;
            }

            public final java.util.Map<java.lang.String, com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType> component3() {
                return this.types;
            }

            public final com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow copy(java.util.Set<java.lang.String> keys, java.util.List<java.lang.String> prefixes, java.util.Map<java.lang.String, ? extends com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType> types) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(keys, "keys");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefixes, "prefixes");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(types, "types");
                return new com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow(keys, prefixes, types);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow)) {
                    return false;
                }
                com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow allow = (com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow) other;
                return kotlin.jvm.internal.Intrinsics.areEqual(this.keys, allow.keys) && kotlin.jvm.internal.Intrinsics.areEqual(this.prefixes, allow.prefixes) && kotlin.jvm.internal.Intrinsics.areEqual(this.types, allow.types);
            }

            public int hashCode() {
                return (((this.keys.hashCode() * 31) + this.prefixes.hashCode()) * 31) + this.types.hashCode();
            }

            public java.lang.String toString() {
                return "Allow(keys=" + this.keys + ", prefixes=" + this.prefixes + ", types=" + this.types + ")";
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Allow(java.util.Set<java.lang.String> set, java.util.List<java.lang.String> list, java.util.Map<java.lang.String, ? extends com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType> map) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "keys");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "prefixes");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "types");
                this.keys = set;
                this.prefixes = list;
                this.types = map;
            }

            public final java.util.Set<java.lang.String> getKeys() {
                return this.keys;
            }

            public /* synthetic */ Allow(java.util.Set set, java.util.List list, java.util.Map map, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this(set, (i & 2) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list, (i & 4) != 0 ? kotlin.collections.MapsKt.emptyMap() : map);
            }

            public final java.util.List<java.lang.String> getPrefixes() {
                return this.prefixes;
            }

            public final java.util.Map<java.lang.String, com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType> getTypes() {
                return this.types;
            }

            @Override // com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy
            public boolean includes(java.lang.String key) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
                if (this.keys.contains(key)) {
                    return true;
                }
                java.util.List<java.lang.String> list = this.prefixes;
                if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
                    java.util.Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (kotlin.text.StringsKt.startsWith$default(key, (java.lang.String) it.next(), false, 2, (java.lang.Object) null)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy
            public com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType typeOf(java.lang.String key) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
                return this.types.get(key);
            }
        }
    }

    public final byte[] export(android.content.Context context, java.lang.String appVersion) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("format", FORMAT);
        jSONObject.put("version", 1);
        jSONObject.put("app", appVersion);
        jSONObject.put("exportedAt", java.lang.System.currentTimeMillis());
        org.json.JSONObject jSONObject2 = new org.json.JSONObject();
        for (java.util.Map.Entry<java.lang.String, com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow> entry : FILES.entrySet()) {
            java.lang.String key = entry.getKey();
            com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow value = entry.getValue();
            java.util.Map<java.lang.String, ?> all = context.getSharedPreferences(key, 0).getAll();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            for (java.util.Map.Entry<java.lang.String, ?> entry2 : all.entrySet()) {
                java.lang.String key2 = entry2.getKey();
                kotlin.jvm.internal.Intrinsics.checkNotNull(key2);
                if (value.includes(key2)) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            java.util.LinkedHashMap linkedHashMap2 = new java.util.LinkedHashMap();
            for (java.util.Map.Entry entry3 : linkedHashMap.entrySet()) {
                if (!(entry3.getValue() instanceof byte[])) {
                    linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                }
            }
            java.util.LinkedHashMap linkedHashMap3 = linkedHashMap2;
            java.util.LinkedHashMap linkedHashMap4 = new java.util.LinkedHashMap(kotlin.collections.MapsKt.mapCapacity(linkedHashMap3.size()));
            for (java.util.Map.Entry entry4 : linkedHashMap3.entrySet()) {
                java.lang.Object key3 = entry4.getKey();
                java.lang.Object value2 = entry4.getValue();
                kotlin.jvm.internal.Intrinsics.checkNotNull(value2);
                linkedHashMap4.put(key3, value2);
            }
            if (!linkedHashMap4.isEmpty()) {
                org.json.JSONObject jSONObject3 = new org.json.JSONObject();
                for (java.util.Map.Entry entry5 : linkedHashMap4.entrySet()) {
                    jSONObject3.put((java.lang.String) entry5.getKey(), fpJsonVal(entry5.getValue()));
                }
                jSONObject2.put(key, jSONObject3);
            }
        }
        jSONObject.put("settings", jSONObject2);
        java.lang.String string = jSONObject.toString(2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x0177  */
    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final com.shilapi.xcertplay.backup.SettingsImportOutcome m493import(android.content.Context context, byte[] document) throws kotlin.NoWhenBranchMatchedException {
        java.lang.Object obj;
        int iOptInt;
        boolean zFpOpInferred;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(document, "document");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.backup.SettingsBackupCodec settingsBackupCodec = this;
            obj = kotlin.Result.constructor-impl(new org.json.JSONObject(new java.lang.String(document, kotlin.text.Charsets.UTF_8)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        org.json.JSONObject jSONObject = (org.json.JSONObject) obj;
        int i = 0;
        if (jSONObject == null) {
            return new com.shilapi.xcertplay.backup.SettingsImportOutcome(0, 0, true);
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(jSONObject.optString("format"), FORMAT) || 1 > (iOptInt = jSONObject.optInt("version", Integer.MIN_VALUE)) || iOptInt >= 2) {
            return new com.shilapi.xcertplay.backup.SettingsImportOutcome(0, 0, true);
        }
        org.json.JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject == null) {
            return new com.shilapi.xcertplay.backup.SettingsImportOutcome(0, 0, true);
        }
        java.util.Iterator<java.lang.String> itKeys = jSONObjectOptJSONObject.keys();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        int i2 = 0;
        int length = 0;
        while (itKeys.hasNext()) {
            java.lang.String next = itKeys.next();
            com.shilapi.xcertplay.backup.SettingsBackupCodec.Policy.Allow allow = FILES.get(next);
            org.json.JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
            if (allow == null || jSONObjectOptJSONObject2 == null) {
                org.json.JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(next);
                length += jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.length() : 1;
            } else {
                android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(next, i);
                java.util.Map<java.lang.String, ?> all = sharedPreferences.getAll();
                android.content.SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                java.util.Iterator<java.lang.String> itKeys2 = jSONObjectOptJSONObject2.keys();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    java.lang.String next2 = itKeys2.next();
                    java.lang.Object objOpt = jSONObjectOptJSONObject2.opt(next2);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(next2);
                    if (!allow.includes(next2) || objOpt == org.json.JSONObject.NULL) {
                        length++;
                    } else {
                        com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType keyTypeTypeOf = allow.typeOf(next2);
                        if (keyTypeTypeOf != null) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
                            zFpOpInferred = fpRepoTyped(editorEdit, next2, objOpt, keyTypeTypeOf);
                        } else {
                            java.lang.Object obj2 = all.get(next2);
                            if (obj2 instanceof java.lang.Boolean) {
                                if (objOpt instanceof java.lang.Boolean) {
                                    editorEdit.putBoolean(next2, ((java.lang.Boolean) objOpt).booleanValue());
                                    zFpOpInferred = true;
                                } else {
                                    zFpOpInferred = false;
                                }
                            } else if (obj2 instanceof java.lang.Integer) {
                                java.lang.Long lFpOpIntegral = fpOpIntegral(objOpt);
                                if (lFpOpIntegral != null) {
                                    long jLongValue = lFpOpIntegral.longValue();
                                    if (!(-2147483648L <= jLongValue && jLongValue <= 2147483647L)) {
                                        lFpOpIntegral = null;
                                    }
                                    if (lFpOpIntegral != null) {
                                        editorEdit.putInt(next2, (int) lFpOpIntegral.longValue());
                                        zFpOpInferred = true;
                                    }
                                }
                                zFpOpInferred = false;
                            } else if (obj2 instanceof java.lang.Long) {
                                java.lang.Long lFpOpIntegral2 = fpOpIntegral(objOpt);
                                if (lFpOpIntegral2 != null) {
                                    editorEdit.putLong(next2, lFpOpIntegral2.longValue());
                                    zFpOpInferred = true;
                                } else {
                                    zFpOpInferred = false;
                                }
                            } else if (obj2 instanceof java.lang.Float) {
                                java.lang.Float fFpOpDecimal = fpOpDecimal(objOpt);
                                if (fFpOpDecimal != null) {
                                    editorEdit.putFloat(next2, fFpOpDecimal.floatValue());
                                    zFpOpInferred = true;
                                } else {
                                    zFpOpInferred = false;
                                }
                            } else if (!(obj2 instanceof java.lang.String)) {
                                if (obj2 instanceof java.util.Set) {
                                    java.util.Set<java.lang.String> setFpStringAssign = fpStringAssign(objOpt);
                                    if (setFpStringAssign != null) {
                                        editorEdit.putStringSet(next2, setFpStringAssign);
                                        zFpOpInferred = true;
                                    }
                                } else if (obj2 == null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
                                    zFpOpInferred = fpOpInferred(editorEdit, next2, objOpt);
                                }
                                zFpOpInferred = false;
                            } else if (objOpt instanceof java.lang.String) {
                                editorEdit.putString(next2, (java.lang.String) objOpt);
                                zFpOpInferred = true;
                            } else {
                                zFpOpInferred = false;
                            }
                        }
                        if (zFpOpInferred) {
                            i2++;
                        } else {
                            length++;
                        }
                    }
                }
                editorEdit.apply();
            }
            i = 0;
        }
        return new com.shilapi.xcertplay.backup.SettingsImportOutcome(i2, length, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean fpRepoTyped(android.content.SharedPreferences.Editor editor, java.lang.String str, java.lang.Object obj, com.shilapi.xcertplay.backup.SettingsBackupCodec.KeyType keyType) throws kotlin.NoWhenBranchMatchedException {
        int i = com.shilapi.xcertplay.backup.SettingsBackupCodec.WhenMappings.$EnumSwitchMapping$0[keyType.ordinal()];
        if (i == 1) {
            if (!(obj instanceof java.lang.Boolean)) {
                return false;
            }
            editor.putBoolean(str, ((java.lang.Boolean) obj).booleanValue());
            return true;
        }
        if (i != 2) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        java.lang.Long lFpOpIntegral = fpOpIntegral(obj);
        if (lFpOpIntegral != null) {
            long jLongValue = lFpOpIntegral.longValue();
            if (-2147483648L > jLongValue || jLongValue > 2147483647L) {
                lFpOpIntegral = null;
            }
            if (lFpOpIntegral != null) {
                editor.putInt(str, (int) lFpOpIntegral.longValue());
                return true;
            }
        }
        return false;
    }

    private final boolean fpOpInferred(android.content.SharedPreferences.Editor editor, java.lang.String str, java.lang.Object obj) {
        if (obj instanceof java.lang.Boolean) {
            editor.putBoolean(str, ((java.lang.Boolean) obj).booleanValue());
            return true;
        }
        if (obj instanceof java.lang.String) {
            editor.putString(str, (java.lang.String) obj);
            return true;
        }
        java.lang.Long lFpOpIntegral = fpOpIntegral(obj);
        if (lFpOpIntegral != null) {
            if (kotlin.ranges.RangesKt.intRangeContains(new kotlin.ranges.IntRange(Integer.MIN_VALUE, Integer.MAX_VALUE), lFpOpIntegral.longValue())) {
                editor.putInt(str, (int) lFpOpIntegral.longValue());
                return true;
            }
        }
        if (lFpOpIntegral != null) {
            editor.putLong(str, lFpOpIntegral.longValue());
            return true;
        }
        java.lang.Float fFpOpDecimal = fpOpDecimal(obj);
        if (fFpOpDecimal == null) {
            return false;
        }
        editor.putFloat(str, fFpOpDecimal.floatValue());
        return true;
    }

    private final java.lang.Long fpOpIntegral(java.lang.Object obj) {
        java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
        if (number == null) {
            return null;
        }
        double dDoubleValue = number.doubleValue();
        if (java.lang.Math.abs(dDoubleValue) > Double.MAX_VALUE || dDoubleValue % 1.0d != 0.0d || dDoubleValue < -9.223372036854776E18d || dDoubleValue > 9.223372036854776E18d) {
            return null;
        }
        return java.lang.Long.valueOf((long) dDoubleValue);
    }

    private final java.lang.Float fpOpDecimal(java.lang.Object obj) {
        java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
        if (number == null) {
            return null;
        }
        double dDoubleValue = number.doubleValue();
        if (java.lang.Math.abs(dDoubleValue) <= Double.MAX_VALUE) {
            java.lang.Float fValueOf = java.lang.Float.valueOf((float) dDoubleValue);
            if (java.lang.Math.abs(fValueOf.floatValue()) <= Float.MAX_VALUE) {
                return fValueOf;
            }
        }
        return null;
    }

    private final java.util.Set<java.lang.String> fpStringAssign(java.lang.Object obj) {
        org.json.JSONArray jSONArray = obj instanceof org.json.JSONArray ? (org.json.JSONArray) obj : null;
        if (jSONArray == null) {
            return null;
        }
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            java.lang.Object objOpt = jSONArray.opt(i);
            java.lang.String str = objOpt instanceof java.lang.String ? (java.lang.String) objOpt : null;
            if (str == null) {
                return null;
            }
            linkedHashSet.add(str);
        }
        return linkedHashSet;
    }

    private final java.lang.Object fpJsonVal(java.lang.Object obj) {
        if (!(obj instanceof java.util.Set)) {
            return obj instanceof java.lang.Float ? java.lang.Double.valueOf(((java.lang.Number) obj).floatValue()) : obj;
        }
        org.json.JSONArray jSONArray = new org.json.JSONArray();
        java.util.Iterator it = ((java.lang.Iterable) obj).iterator();
        while (it.hasNext()) {
            jSONArray.put(java.lang.String.valueOf(it.next()));
        }
        return jSONArray;
    }
}
