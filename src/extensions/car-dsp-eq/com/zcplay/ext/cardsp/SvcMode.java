package com.zcplay.ext.cardsp;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarDspModels.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0080\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u001c"}, d2 = {"Lcom/zcplay/ext/cardsp/SvcMode;", "", "key", "", "titleZh", "titleEn", "maxGainDb", "", "maxBassBoostDb", "maxClarityBoostDb", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;FFF)V", "getKey", "()Ljava/lang/String;", "getTitleZh", "getTitleEn", "getMaxGainDb", "()F", "getMaxBassBoostDb", "getMaxClarityBoostDb", "OFF", "LOW", "MEDIUM", "HIGH", "label", "isZh", "", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum SvcMode {
    OFF("off", "关闭", "Off", 0.0f, 0.0f, 0.0f),
    LOW("low", "轻度（柔和）", "Low", 1.8f, 1.4f, 1.0f),
    MEDIUM("medium", "标准（推荐）", "Medium", 3.2f, 2.4f, 1.8f),
    HIGH("high", "强劲（高速隔音）", "High", 4.8f, 3.6f, 2.6f);

    private final String key;
    private final float maxBassBoostDb;
    private final float maxClarityBoostDb;
    private final float maxGainDb;
    private final String titleEn;
    private final String titleZh;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<SvcMode> getEntries() {
        return $ENTRIES;
    }

    SvcMode(String str, String str2, String str3, float f, float f2, float f3) {
        this.key = str;
        this.titleZh = str2;
        this.titleEn = str3;
        this.maxGainDb = f;
        this.maxBassBoostDb = f2;
        this.maxClarityBoostDb = f3;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getTitleZh() {
        return this.titleZh;
    }

    public final String getTitleEn() {
        return this.titleEn;
    }

    public final float getMaxGainDb() {
        return this.maxGainDb;
    }

    public final float getMaxBassBoostDb() {
        return this.maxBassBoostDb;
    }

    public final float getMaxClarityBoostDb() {
        return this.maxClarityBoostDb;
    }

    public final String label(boolean isZh) {
        return isZh ? this.titleZh : this.titleEn;
    }

    /* JADX INFO: compiled from: CarDspModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/ext/cardsp/SvcMode$Companion;", "", "<init>", "()V", "fromKey", "Lcom/zcplay/ext/cardsp/SvcMode;", "raw", "", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SvcMode fromKey(String raw) {
            Object next;
            Iterator it = SvcMode.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((SvcMode) next).getKey(), raw));
            SvcMode svcMode = (SvcMode) next;
            return svcMode == null ? SvcMode.MEDIUM : svcMode;
        }
    }
}
