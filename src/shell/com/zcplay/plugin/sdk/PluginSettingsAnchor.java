package com.zcplay.plugin.sdk;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PluginSettingsContract.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "", "<init>", "(Ljava/lang/String;I)V", "AUDIO_OUTPUT", "AUDIO_DSP", "AUDIO_MIC", "DISPLAY_MAIN", "DISPLAY_SECONDARY", "NAVIGATION_CLUSTER", "VEHICLE_CONTROLS", "VEHICLE_TELEMETRY", "CONNECTION_PROTOCOL", "HOME_CARDS", "Companion", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PluginSettingsAnchor {
    AUDIO_OUTPUT,
    AUDIO_DSP,
    AUDIO_MIC,
    DISPLAY_MAIN,
    DISPLAY_SECONDARY,
    NAVIGATION_CLUSTER,
    VEHICLE_CONTROLS,
    VEHICLE_TELEMETRY,
    CONNECTION_PROTOCOL,
    HOME_CARDS;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<PluginSettingsAnchor> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: PluginSettingsContract.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginSettingsAnchor$Companion;", "", "<init>", "()V", "fromCatalogWire", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "raw", "", "anchorsForCategory", "", "categoryName", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final PluginSettingsAnchor fromCatalogWire(String raw) {
            String upperCase;
            String string;
            if (raw == null || (string = StringsKt.trim((CharSequence) raw).toString()) == null) {
                upperCase = null;
            } else {
                upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
            if (upperCase == null) {
                return null;
            }
            switch (upperCase.hashCode()) {
                case -1947208172:
                    if (!upperCase.equals("NAVIGATION")) {
                        return null;
                    }
                    return PluginSettingsAnchor.NAVIGATION_CLUSTER;
                case -1905220446:
                    if (!upperCase.equals("DISPLAY")) {
                        return null;
                    }
                    return PluginSettingsAnchor.DISPLAY_MAIN;
                case -1669735453:
                    if (!upperCase.equals("HOME_CARDS")) {
                        return null;
                    }
                    return PluginSettingsAnchor.HOME_CARDS;
                case -1437533559:
                    if (upperCase.equals("VEHICLE_CONTROLS")) {
                        return PluginSettingsAnchor.VEHICLE_CONTROLS;
                    }
                    return null;
                case -1318907496:
                    if (upperCase.equals("AUDIO_DSP")) {
                        return PluginSettingsAnchor.AUDIO_DSP;
                    }
                    return null;
                case -1318899170:
                    if (upperCase.equals("AUDIO_MIC")) {
                        return PluginSettingsAnchor.AUDIO_MIC;
                    }
                    return null;
                case -895423062:
                    if (!upperCase.equals("AUDIO_OUTPUT")) {
                        return null;
                    }
                    return PluginSettingsAnchor.AUDIO_OUTPUT;
                case -438441434:
                    if (!upperCase.equals("VEHICLE_TELEMETRY")) {
                        return null;
                    }
                    return PluginSettingsAnchor.VEHICLE_TELEMETRY;
                case -333076682:
                    if (!upperCase.equals("DISPLAY_MAIN")) {
                        return null;
                    }
                    return PluginSettingsAnchor.DISPLAY_MAIN;
                case -290559266:
                    if (!upperCase.equals("CONNECTION")) {
                        return null;
                    }
                    return PluginSettingsAnchor.CONNECTION_PROTOCOL;
                case -290545959:
                    if (!upperCase.equals("CONNECTION_PROTOCOL")) {
                        return null;
                    }
                    return PluginSettingsAnchor.CONNECTION_PROTOCOL;
                case 2223327:
                    if (!upperCase.equals("HOME")) {
                        return null;
                    }
                    return PluginSettingsAnchor.HOME_CARDS;
                case 62628790:
                    if (!upperCase.equals("AUDIO")) {
                        return null;
                    }
                    return PluginSettingsAnchor.AUDIO_OUTPUT;
                case 441073143:
                    if (upperCase.equals("DISPLAY_SECONDARY")) {
                        return PluginSettingsAnchor.DISPLAY_SECONDARY;
                    }
                    return null;
                case 1060051724:
                    if (!upperCase.equals("VEHICLE")) {
                        return null;
                    }
                    return PluginSettingsAnchor.VEHICLE_TELEMETRY;
                case 1312742777:
                    if (!upperCase.equals("OVERVIEW")) {
                        return null;
                    }
                    return PluginSettingsAnchor.HOME_CARDS;
                case 1883825839:
                    if (!upperCase.equals("NAVIGATION_CLUSTER")) {
                        return null;
                    }
                    return PluginSettingsAnchor.NAVIGATION_CLUSTER;
                default:
                    return null;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final List<PluginSettingsAnchor> anchorsForCategory(String categoryName) {
            Intrinsics.checkNotNullParameter(categoryName, "categoryName");
            String upperCase = StringsKt.trim((CharSequence) categoryName).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            switch (upperCase.hashCode()) {
                case -1947208172:
                    if (upperCase.equals("NAVIGATION")) {
                        return CollectionsKt.listOf(PluginSettingsAnchor.NAVIGATION_CLUSTER);
                    }
                    break;
                case -1905220446:
                    if (upperCase.equals("DISPLAY")) {
                        return CollectionsKt.listOf((Object[]) new PluginSettingsAnchor[]{PluginSettingsAnchor.DISPLAY_MAIN, PluginSettingsAnchor.DISPLAY_SECONDARY});
                    }
                    break;
                case -290559266:
                    if (upperCase.equals("CONNECTION")) {
                        return CollectionsKt.listOf(PluginSettingsAnchor.CONNECTION_PROTOCOL);
                    }
                    break;
                case 62628790:
                    if (upperCase.equals("AUDIO")) {
                        return CollectionsKt.listOf((Object[]) new PluginSettingsAnchor[]{PluginSettingsAnchor.AUDIO_OUTPUT, PluginSettingsAnchor.AUDIO_DSP, PluginSettingsAnchor.AUDIO_MIC});
                    }
                    break;
                case 1060051724:
                    if (upperCase.equals("VEHICLE")) {
                        return CollectionsKt.listOf((Object[]) new PluginSettingsAnchor[]{PluginSettingsAnchor.VEHICLE_CONTROLS, PluginSettingsAnchor.VEHICLE_TELEMETRY});
                    }
                    break;
                case 1312742777:
                    if (upperCase.equals("OVERVIEW")) {
                        return CollectionsKt.listOf(PluginSettingsAnchor.HOME_CARDS);
                    }
                    break;
            }
            return CollectionsKt.emptyList();
        }
    }
}
