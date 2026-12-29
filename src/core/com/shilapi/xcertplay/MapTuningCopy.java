package com.shilapi.xcertplay;

/* JADX INFO: compiled from: MapTuning.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/MapTuningCopy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "lang", "Lcom/shilapi/xcertplay/MapTuningCopy$Lang;", "locale", "Ljava/util/Locale;", "widthExpandTitle", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lang", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MapTuningCopy {
    public static final com.shilapi.xcertplay.MapTuningCopy INSTANCE = new com.shilapi.xcertplay.MapTuningCopy();

    /* JADX INFO: compiled from: MapTuning.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/MapTuningCopy$Lang;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "ZH_CN", "ZH_TW", "DE", "JA", "KO", "ES", "IT", "RU", "TR", "UK", "AR", "EN", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum Lang {
        ZH_CN,
        ZH_TW,
        DE,
        JA,
        KO,
        ES,
        IT,
        RU,
        TR,
        UK,
        AR,
        EN;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.MapTuningCopy.Lang> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MapTuning.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.MapTuningCopy.Lang.values().length];
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.ZH_CN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.ZH_TW.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.DE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.JA.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.KO.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.ES.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.IT.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.RU.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.TR.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.UK.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.AR.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                iArr[com.shilapi.xcertplay.MapTuningCopy.Lang.EN.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MapTuningCopy() {
    }

    private final com.shilapi.xcertplay.MapTuningCopy.Lang lang(java.util.Locale locale) {
        java.lang.String language = locale.getLanguage();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        java.util.Locale locale2 = java.util.Locale.ROOT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
        java.lang.String lowerCase = language.toLowerCase(locale2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        java.lang.String country = locale.getCountry();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        java.util.Locale locale3 = java.util.Locale.ROOT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale3, "ROOT");
        java.lang.String upperCase = country.toUpperCase(locale3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        java.lang.String script = locale.getScript();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(script, "getScript(...)");
        java.util.Locale locale4 = java.util.Locale.ROOT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale4, "ROOT");
        java.lang.String lowerCase2 = script.toLowerCase(locale4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 3121) {
            if (iHashCode != 3201) {
                if (iHashCode != 3246) {
                    if (iHashCode != 3371) {
                        if (iHashCode != 3383) {
                            if (iHashCode != 3428) {
                                if (iHashCode != 3651) {
                                    if (iHashCode != 3710) {
                                        if (iHashCode != 3734) {
                                            if (iHashCode == 3886 && lowerCase.equals(com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE)) {
                                                return (kotlin.jvm.internal.Intrinsics.areEqual(lowerCase2, "hant") || kotlin.collections.SetsKt.setOf(new java.lang.String[]{"TW", "HK", "MO"}).contains(upperCase)) ? com.shilapi.xcertplay.MapTuningCopy.Lang.ZH_TW : com.shilapi.xcertplay.MapTuningCopy.Lang.ZH_CN;
                                            }
                                        } else if (lowerCase.equals(com.shilapi.xcertplay.AppLocale.UKRAINIAN)) {
                                            return com.shilapi.xcertplay.MapTuningCopy.Lang.UK;
                                        }
                                    } else if (lowerCase.equals(com.shilapi.xcertplay.AppLocale.TURKISH)) {
                                        return com.shilapi.xcertplay.MapTuningCopy.Lang.TR;
                                    }
                                } else if (lowerCase.equals(com.shilapi.xcertplay.AppLocale.RUSSIAN)) {
                                    return com.shilapi.xcertplay.MapTuningCopy.Lang.RU;
                                }
                            } else if (lowerCase.equals(com.shilapi.xcertplay.AppLocale.KOREAN)) {
                                return com.shilapi.xcertplay.MapTuningCopy.Lang.KO;
                            }
                        } else if (lowerCase.equals(com.shilapi.xcertplay.AppLocale.JAPANESE)) {
                            return com.shilapi.xcertplay.MapTuningCopy.Lang.JA;
                        }
                    } else if (lowerCase.equals(com.shilapi.xcertplay.AppLocale.ITALIAN)) {
                        return com.shilapi.xcertplay.MapTuningCopy.Lang.IT;
                    }
                } else if (lowerCase.equals(com.shilapi.xcertplay.AppLocale.SPANISH)) {
                    return com.shilapi.xcertplay.MapTuningCopy.Lang.ES;
                }
            } else if (lowerCase.equals(com.shilapi.xcertplay.AppLocale.GERMAN)) {
                return com.shilapi.xcertplay.MapTuningCopy.Lang.DE;
            }
        } else if (lowerCase.equals(com.shilapi.xcertplay.AppLocale.ARABIC)) {
            return com.shilapi.xcertplay.MapTuningCopy.Lang.AR;
        }
        return com.shilapi.xcertplay.MapTuningCopy.Lang.EN;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String fpSpanExpandHeading(java.util.Locale locale) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "locale");
        switch (com.shilapi.xcertplay.MapTuningCopy.WhenMappings.$EnumSwitchMapping$0[lang(locale).ordinal()]) {
            case 1:
                return "视窗拓宽补齐";
            case 2:
                return "視窗拓寬補齊";
            case 3:
                return "Sichtfeld verbreitern";
            case 4:
                return "表示幅の拡張";
            case 5:
                return "표시 폭 확장";
            case 6:
                return "Ampliar ancho";
            case 7:
                return "Espandi larghezza";
            case 8:
                return "Расширение окна";
            case com.shilapi.xcertplay.transport.NcmTrafficCounter.IPV4_PROTOCOL_OFFSET /* 9 */:
                return "Görünüm genişletme";
            case 10:
                return "Розширення вікна";
            case 11:
                return "توسيع العرض";
            case 12:
                return "Viewport width expand";
            default:
                throw new kotlin.NoWhenBranchMatchedException();
        }
    }
}
