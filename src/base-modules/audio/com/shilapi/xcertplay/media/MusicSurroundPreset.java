package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'LIGHT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: MusicSurroundPreset.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/media/MusicSurroundPreset;", "", "fixedLevels", "Lcom/shilapi/xcertplay/media/MusicSurroundLevels;", "<init>", "(Ljava/lang/String;ILcom/shilapi/xcertplay/media/MusicSurroundLevels;)V", "LIGHT", "STANDARD", "STRONG", "ULTRA", "CUSTOM", "levels", "custom", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MusicSurroundPreset {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MusicSurroundPreset[] $VALUES;
    public static final MusicSurroundPreset LIGHT;
    public static final MusicSurroundPreset STRONG;
    private final MusicSurroundLevels fixedLevels;
    public static final MusicSurroundPreset STANDARD = new MusicSurroundPreset("STANDARD", 1, MusicSurroundLevels.INSTANCE.getSTANDARD());
    public static final MusicSurroundPreset ULTRA = new MusicSurroundPreset("ULTRA", 3, new MusicSurroundLevels(175, 145, 145, 2, 180, 0));
    public static final MusicSurroundPreset CUSTOM = new MusicSurroundPreset("CUSTOM", 4, null);

    private static final /* synthetic */ MusicSurroundPreset[] $values() {
        return new MusicSurroundPreset[]{LIGHT, STANDARD, STRONG, ULTRA, CUSTOM};
    }

    public static EnumEntries<MusicSurroundPreset> getEntries() {
        return $ENTRIES;
    }

    public static MusicSurroundPreset valueOf(String str) {
        return (MusicSurroundPreset) Enum.valueOf(MusicSurroundPreset.class, str);
    }

    public static MusicSurroundPreset[] values() {
        return (MusicSurroundPreset[]) $VALUES.clone();
    }

    private MusicSurroundPreset(String str, int i, MusicSurroundLevels musicSurroundLevels) {
        super(str, i);
        this.fixedLevels = musicSurroundLevels;
    }

    static {
        int i = 40;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i2 = 0;
        int i3 = 0;
        LIGHT = new MusicSurroundPreset("LIGHT", 0, new MusicSurroundLevels(65, 90, 90, i2, 60, i3, i, defaultConstructorMarker));
        STRONG = new MusicSurroundPreset("STRONG", 2, new MusicSurroundLevels(125, 115, 115, i2, 135, i3, i, defaultConstructorMarker));
        MusicSurroundPreset[] musicSurroundPresetArr$values = $values();
        $VALUES = musicSurroundPresetArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(musicSurroundPresetArr$values);
    }

    public final MusicSurroundLevels levels(MusicSurroundLevels custom) {
        Intrinsics.checkNotNullParameter(custom, "custom");
        MusicSurroundLevels musicSurroundLevels = this.fixedLevels;
        return musicSurroundLevels == null ? custom : musicSurroundLevels;
    }
}
