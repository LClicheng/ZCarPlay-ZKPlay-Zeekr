package com.zcplay.ext.cinema;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaAudioPipeline.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0005J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaPlaybackSpeed;", "", "<init>", "()V", "DEFAULT", "", "MIN", "MAX", "PRESETS", "", "getPRESETS", "()Ljava/util/List;", "CYCLE_ORDER", "getCYCLE_ORDER", "isDefault", "", "speed", "sanitize", "raw", "nextInCycle", "current", "formatLabel", "", "formatDlnaSpeed", "parseDlnaSpeed", "(Ljava/lang/String;)Ljava/lang/Float;", "describePreset", "zh", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaPlaybackSpeed {
    private static final List<Float> CYCLE_ORDER;
    public static final float DEFAULT = 1.0f;
    public static final CinemaPlaybackSpeed INSTANCE = new CinemaPlaybackSpeed();
    public static final float MAX = 3.0f;
    public static final float MIN = 0.5f;
    private static final List<Float> PRESETS;

    private CinemaPlaybackSpeed() {
    }

    static {
        Float fValueOf = Float.valueOf(0.5f);
        Float fValueOf2 = Float.valueOf(0.75f);
        Float fValueOf3 = Float.valueOf(1.0f);
        Float fValueOf4 = Float.valueOf(1.25f);
        Float fValueOf5 = Float.valueOf(1.5f);
        Float fValueOf6 = Float.valueOf(1.75f);
        Float fValueOf7 = Float.valueOf(2.0f);
        Float fValueOf8 = Float.valueOf(3.0f);
        PRESETS = CollectionsKt.listOf(new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, fValueOf6, fValueOf7, fValueOf8});
        CYCLE_ORDER = CollectionsKt.listOf(new Float[]{fValueOf3, fValueOf4, fValueOf5, fValueOf6, fValueOf7, fValueOf8, fValueOf, fValueOf2});
    }

    public final List<Float> fpFetchPresets() {
        return PRESETS;
    }

    public final List<Float> fpFetchOrder() {
        return CYCLE_ORDER;
    }

    public final boolean isDefault(float speed) {
        return Math.abs(speed - 1.0f) < 0.01f;
    }

    public final float sanitize(float raw) {
        if (Math.abs(raw) > Float.MAX_VALUE || raw <= 0.0f) {
            return 1.0f;
        }
        float fCoerceIn = RangesKt.coerceIn(raw, 0.5f, 3.0f);
        Iterator<Float> it = PRESETS.iterator();
        while (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            if (Math.abs(fCoerceIn - fFloatValue) <= 0.02f) {
                return fFloatValue;
            }
        }
        return ((float) Math.rint(fCoerceIn * 100.0f)) / 100.0f;
    }

    public final float fpUpcomingInCycle(float f) {
        Object next;
        float fSanitize = sanitize(f);
        Iterator<Float> it = CYCLE_ORDER.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Math.abs(it.next().floatValue() - fSanitize) < 0.01f) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            List<Float> list = CYCLE_ORDER;
            return list.get((i + 1) % list.size()).floatValue();
        }
        Iterator<T> it2 = CYCLE_ORDER.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((Number) next).floatValue() <= fSanitize + 0.01f);
        Float f2 = (Float) next;
        if (f2 != null) {
            return f2.floatValue();
        }
        return 1.0f;
    }

    public final String fpShapeCaption(float f) {
        String strTrimEnd;
        float fSanitize = sanitize(f);
        if (Math.abs(fSanitize - 0.5f) < 0.01f) {
            strTrimEnd = "0.5";
        } else if (Math.abs(fSanitize - 0.75f) < 0.01f) {
            strTrimEnd = "0.75";
        } else if (Math.abs(fSanitize - 1.0f) < 0.01f) {
            strTrimEnd = "1.0";
        } else if (Math.abs(fSanitize - 1.25f) < 0.01f) {
            strTrimEnd = "1.25";
        } else if (Math.abs(fSanitize - 1.5f) < 0.01f) {
            strTrimEnd = "1.5";
        } else if (Math.abs(fSanitize - 1.75f) < 0.01f) {
            strTrimEnd = "1.75";
        } else if (Math.abs(fSanitize - 2.0f) < 0.01f) {
            strTrimEnd = "2.0";
        } else if (Math.abs(fSanitize - 3.0f) < 0.01f) {
            strTrimEnd = "3.0";
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fSanitize)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            strTrimEnd = StringsKt.trimEnd(StringsKt.trimEnd(str, new char[]{'0'}), new char[]{'.'});
        }
        return strTrimEnd + "×";
    }

    public final String fpShapeDlnaVel(float f) {
        float fSanitize = sanitize(f);
        if (Math.abs(fSanitize - 1.0f) < 0.01f) {
            return "1";
        }
        if (Math.abs(fSanitize - 2.0f) < 0.01f) {
            return "2";
        }
        if (Math.abs(fSanitize - 3.0f) < 0.01f) {
            return "3";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fSanitize)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return StringsKt.trimEnd(StringsKt.trimEnd(str, new char[]{'0'}), new char[]{'.'});
    }

    public final Float fpDecodeDlnaVel(String str) {
        String string;
        String strRemoveSuffix;
        String strRemoveSuffix2;
        String strRemoveSuffix3;
        String string2;
        float fFloatValue;
        if (str != null && (string = StringsKt.trim(str).toString()) != null && (strRemoveSuffix = StringsKt.removeSuffix(string, "x")) != null && (strRemoveSuffix2 = StringsKt.removeSuffix(strRemoveSuffix, "X")) != null && (strRemoveSuffix3 = StringsKt.removeSuffix(strRemoveSuffix2, "×")) != null && (string2 = StringsKt.trim(strRemoveSuffix3).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                String str2 = string2;
                int iIndexOf$default = StringsKt.indexOf$default(str2, '/', 0, false, 6, (Object) null);
                if (iIndexOf$default > 0 && iIndexOf$default < StringsKt.getLastIndex(str2)) {
                    String strSubstring = string2.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Float floatOrNull = StringsKt.toFloatOrNull(StringsKt.trim(strSubstring).toString());
                    if (floatOrNull != null) {
                        float fFloatValue2 = floatOrNull.floatValue();
                        String strSubstring2 = string2.substring(iIndexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        Float floatOrNull2 = StringsKt.toFloatOrNull(StringsKt.trim(strSubstring2).toString());
                        if (floatOrNull2 != null) {
                            float fFloatValue3 = floatOrNull2.floatValue();
                            if (fFloatValue3 <= 0.0f) {
                                return null;
                            }
                            fFloatValue = fFloatValue2 / fFloatValue3;
                        }
                    }
                    return null;
                }
                Float floatOrNull3 = StringsKt.toFloatOrNull(string2);
                if (floatOrNull3 != null) {
                    fFloatValue = floatOrNull3.floatValue();
                }
                if (Math.abs(fFloatValue) <= Float.MAX_VALUE && fFloatValue > 0.0f) {
                    return Float.valueOf(sanitize(fFloatValue));
                }
            }
        }
        return null;
    }

    public final String fpDescribeTune(float f, boolean z) {
        if (Math.abs(f - 1.0f) < 0.01f) {
            return z ? "正常速度" : "Normal";
        }
        if (f < 1.0f) {
            return z ? "慢速细看" : "Slower";
        }
        if (f >= 2.5f) {
            return z ? "极速快进" : "Fastest";
        }
        return z ? "常用倍速" : "Faster";
    }
}
