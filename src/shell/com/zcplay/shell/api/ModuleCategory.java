package com.zcplay.shell.api;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModuleModels.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/zcplay/shell/api/ModuleCategory;", "", "<init>", "(Ljava/lang/String;I)V", "KERNEL", "DEPS", "CORE", "VEHICLE", "EXTENSION", "AUDIO", "VIDEO", "Companion", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ModuleCategory {
    KERNEL,
    DEPS,
    CORE,
    VEHICLE,
    EXTENSION,
    AUDIO,
    VIDEO;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ModuleCategory> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: ModuleModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/shell/api/ModuleCategory$Companion;", "", "<init>", "()V", "fromWire", "Lcom/zcplay/shell/api/ModuleCategory;", "raw", "", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final ModuleCategory fromWire(String raw) {
            String upperCase;
            String string;
            if (raw == null || (string = StringsKt.trim((CharSequence) raw).toString()) == null) {
                upperCase = null;
            } else {
                upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
            if (upperCase != null) {
                switch (upperCase.hashCode()) {
                    case -2120930273:
                        if (upperCase.equals("EXTENSION")) {
                            return ModuleCategory.EXTENSION;
                        }
                        break;
                    case -2081537987:
                        if (upperCase.equals("KERNEL")) {
                            return ModuleCategory.KERNEL;
                        }
                        break;
                    case 2094660:
                        if (upperCase.equals("DEPS")) {
                            return ModuleCategory.DEPS;
                        }
                        break;
                    case 62628790:
                        if (upperCase.equals("AUDIO")) {
                            return ModuleCategory.AUDIO;
                        }
                        break;
                    case 81665115:
                        if (upperCase.equals("VIDEO")) {
                            return ModuleCategory.VIDEO;
                        }
                        break;
                    case 1060051724:
                        if (upperCase.equals("VEHICLE")) {
                            return ModuleCategory.VEHICLE;
                        }
                        break;
                }
            }
            return ModuleCategory.CORE;
        }
    }
}
