package com.zcplay.ext.cardsp;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarDspModels.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0080\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/cardsp/ListeningSeatMode;", "", "key", "", "titleZh", "titleEn", "defaultFocusX", "", "defaultFocusY", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;FF)V", "getKey", "()Ljava/lang/String;", "getTitleZh", "getTitleEn", "getDefaultFocusX", "()F", "getDefaultFocusY", "ALL_CABIN", "DRIVER_SWEET_SPOT", "PASSENGER_FOCUS", "REAR_VIP", "label", "isZh", "", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ListeningSeatMode {
    ALL_CABIN("all_cabin", "全车均衡", "All Cabin", 0.0f, 0.0f),
    DRIVER_SWEET_SPOT("driver", "主驾优先", "Driver Focus", -0.52f, -0.42f),
    PASSENGER_FOCUS("passenger", "副驾优先", "Passenger Focus", 0.52f, -0.42f),
    REAR_VIP("rear_vip", "后排尊享", "Rear Focus", 0.0f, 0.58f);

    private final float defaultFocusX;
    private final float defaultFocusY;
    private final String key;
    private final String titleEn;
    private final String titleZh;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ListeningSeatMode> getEntries() {
        return $ENTRIES;
    }

    ListeningSeatMode(String str, String str2, String str3, float f, float f2) {
        this.key = str;
        this.titleZh = str2;
        this.titleEn = str3;
        this.defaultFocusX = f;
        this.defaultFocusY = f2;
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

    public final float getDefaultFocusX() {
        return this.defaultFocusX;
    }

    public final float getDefaultFocusY() {
        return this.defaultFocusY;
    }

    public final String label(boolean isZh) {
        return isZh ? this.titleZh : this.titleEn;
    }

    /* JADX INFO: compiled from: CarDspModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/ext/cardsp/ListeningSeatMode$Companion;", "", "<init>", "()V", "fromKey", "Lcom/zcplay/ext/cardsp/ListeningSeatMode;", "raw", "", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ListeningSeatMode fromKey(String raw) {
            Object next;
            Iterator it = ListeningSeatMode.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ListeningSeatMode) next).getKey(), raw));
            ListeningSeatMode listeningSeatMode = (ListeningSeatMode) next;
            return listeningSeatMode == null ? ListeningSeatMode.DRIVER_SWEET_SPOT : listeningSeatMode;
        }
    }
}
