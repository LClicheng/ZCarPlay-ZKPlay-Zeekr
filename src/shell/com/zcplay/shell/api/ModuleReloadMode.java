package com.zcplay.shell.api;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModuleModels.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/zcplay/shell/api/ModuleReloadMode;", "", "<init>", "(Ljava/lang/String;I)V", "HOT_SWAP", "NEXT_SESSION", "RESTART_PROCESS", "Companion", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ModuleReloadMode {
    HOT_SWAP,
    NEXT_SESSION,
    RESTART_PROCESS;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ModuleReloadMode> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: ModuleModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/shell/api/ModuleReloadMode$Companion;", "", "<init>", "()V", "fromWire", "Lcom/zcplay/shell/api/ModuleReloadMode;", "raw", "", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ModuleReloadMode fromWire(String raw) {
            String upperCase;
            String string;
            if (raw == null || (string = StringsKt.trim((CharSequence) raw).toString()) == null) {
                upperCase = null;
            } else {
                upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
            if (Intrinsics.areEqual(upperCase, "HOT_SWAP")) {
                return ModuleReloadMode.HOT_SWAP;
            }
            return Intrinsics.areEqual(upperCase, "RESTART_PROCESS") ? ModuleReloadMode.RESTART_PROCESS : ModuleReloadMode.NEXT_SESSION;
        }
    }
}
