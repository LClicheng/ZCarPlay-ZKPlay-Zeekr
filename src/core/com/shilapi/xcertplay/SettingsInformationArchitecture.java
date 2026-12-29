package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eR#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/SettingsInformationArchitecture;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "sectionsByCategory", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/SettingsCategory;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/SettingsSection;", "getSectionsByCategory", "()Ljava/util/Map;", "sectionsFor", "category", "dolbyInAudio", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "upmixInAudio", "streamingMirrorInVehicle", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SettingsInformationArchitecture {
    public static final com.shilapi.xcertplay.SettingsInformationArchitecture INSTANCE = new com.shilapi.xcertplay.SettingsInformationArchitecture();
    private static final java.util.Map<com.shilapi.xcertplay.SettingsCategory, java.util.Set<com.shilapi.xcertplay.SettingsSection>> sectionsByCategory = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.OVERVIEW, kotlin.collections.SetsKt.emptySet()), kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.LANGUAGE, kotlin.collections.SetsKt.setOf(com.shilapi.xcertplay.SettingsSection.LANGUAGE)), kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.ABOUT, kotlin.collections.SetsKt.emptySet()), kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.CONNECTION, kotlin.collections.SetsKt.setOf(new com.shilapi.xcertplay.SettingsSection[]{com.shilapi.xcertplay.SettingsSection.CONNECTION_SETUP, com.shilapi.xcertplay.SettingsSection.AUTOMATIC_CONNECTION, com.shilapi.xcertplay.SettingsSection.USB_CONNECTION, com.shilapi.xcertplay.SettingsSection.HOTSPOT_AUTOMATION, com.shilapi.xcertplay.SettingsSection.PERMISSIONS_AND_HELP})), kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.DISPLAY, kotlin.collections.SetsKt.setOf(com.shilapi.xcertplay.SettingsSection.DISPLAY_AND_PERFORMANCE)), kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.AUDIO, kotlin.collections.SetsKt.setOf(new com.shilapi.xcertplay.SettingsSection[]{com.shilapi.xcertplay.SettingsSection.AUDIO_FOCUS, com.shilapi.xcertplay.SettingsSection.MUSIC_EFFECTS, com.shilapi.xcertplay.SettingsSection.MICROPHONE, com.shilapi.xcertplay.SettingsSection.AUDIO_ROUTING, com.shilapi.xcertplay.SettingsSection.NAVIGATION_DUCKING})), kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.NAVIGATION, kotlin.collections.SetsKt.setOf(new com.shilapi.xcertplay.SettingsSection[]{com.shilapi.xcertplay.SettingsSection.LOCATION, com.shilapi.xcertplay.SettingsSection.INSTRUMENT_NAVIGATION})), kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.VEHICLE, kotlin.collections.SetsKt.setOf(new com.shilapi.xcertplay.SettingsSection[]{com.shilapi.xcertplay.SettingsSection.STREAMING_MIRROR, com.shilapi.xcertplay.SettingsSection.CARPLAY_CONTROLS, com.shilapi.xcertplay.SettingsSection.WHEEL_KEYS, com.shilapi.xcertplay.SettingsSection.CAR_BUTTON})), kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.ADVANCED, kotlin.collections.SetsKt.setOf(new com.shilapi.xcertplay.SettingsSection[]{com.shilapi.xcertplay.SettingsSection.CLUSTER_MAP, com.shilapi.xcertplay.SettingsSection.LAUNCHER_BUBBLE, com.shilapi.xcertplay.SettingsSection.EXPERIMENTAL_DISPLAY, com.shilapi.xcertplay.SettingsSection.ADVANCED_MEDIA, com.shilapi.xcertplay.SettingsSection.NAVIGATION_WHEEL})), kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.EXTENSIONS, kotlin.collections.SetsKt.setOf(com.shilapi.xcertplay.SettingsSection.DOLBY_MUSIC)), kotlin.TuplesKt.to(com.shilapi.xcertplay.SettingsCategory.DIAGNOSTICS, kotlin.collections.SetsKt.setOf(com.shilapi.xcertplay.SettingsSection.DIAGNOSTICS))});

    /* JADX INFO: compiled from: DiPlayActivity.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.SettingsCategory.values().length];
            try {
                iArr[com.shilapi.xcertplay.SettingsCategory.VEHICLE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.SettingsCategory.AUDIO.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.SettingsCategory.EXTENSIONS.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SettingsInformationArchitecture() {
    }

    public final java.util.Map<com.shilapi.xcertplay.SettingsCategory, java.util.Set<com.shilapi.xcertplay.SettingsSection>> fpFetchSectionsByBucket() {
        return sectionsByCategory;
    }

    public static /* synthetic */ java.util.Set sectionsFor$default(com.shilapi.xcertplay.SettingsInformationArchitecture settingsInformationArchitecture, com.shilapi.xcertplay.SettingsCategory settingsCategory, boolean z, boolean z2, boolean z3, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        return settingsInformationArchitecture.fpOpSectionsFor(settingsCategory, z, z2, z3);
    }

    public final java.util.Set<com.shilapi.xcertplay.SettingsSection> fpOpSectionsFor(com.shilapi.xcertplay.SettingsCategory settingsCategory, boolean z, boolean z2, boolean z3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settingsCategory, "category");
        java.util.Set<com.shilapi.xcertplay.SettingsSection> set = (java.util.Set) kotlin.collections.MapsKt.getValue(sectionsByCategory, settingsCategory);
        int i = com.shilapi.xcertplay.SettingsInformationArchitecture.WhenMappings.$EnumSwitchMapping$0[settingsCategory.ordinal()];
        if (i != 1) {
            if (i == 2) {
                com.shilapi.xcertplay.SettingsSection settingsSection = com.shilapi.xcertplay.SettingsSection.DOLBY_MUSIC;
                java.util.Set setPlus = z ? kotlin.collections.SetsKt.plus(set, settingsSection) : kotlin.collections.SetsKt.minus(set, settingsSection);
                com.shilapi.xcertplay.SettingsSection settingsSection2 = com.shilapi.xcertplay.SettingsSection.MUSIC_EFFECTS;
                return z2 ? kotlin.collections.SetsKt.plus(setPlus, settingsSection2) : kotlin.collections.SetsKt.minus(setPlus, settingsSection2);
            }
            if (i == 3) {
                return kotlin.collections.SetsKt.emptySet();
            }
        } else if (!z3) {
            return kotlin.collections.SetsKt.minus(set, com.shilapi.xcertplay.SettingsSection.STREAMING_MIRROR);
        }
        return set;
    }
}
