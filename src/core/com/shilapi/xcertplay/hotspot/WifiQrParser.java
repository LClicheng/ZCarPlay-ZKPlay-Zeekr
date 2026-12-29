package com.shilapi.xcertplay.hotspot;

/* JADX INFO: compiled from: WifiQrParser.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0002J$\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tH\u0002¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/WifiQrParser;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "parse", "Lcom/shilapi/xcertplay/network/CarHotspotSavedCredentials;", "rawText", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "findUnescaped", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "text", "target", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "from", "readFieldValue", "Lkotlin/Pair;", "start", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WifiQrParser {
    public static final com.shilapi.xcertplay.hotspot.WifiQrParser INSTANCE = new com.shilapi.xcertplay.hotspot.WifiQrParser();

    private WifiQrParser() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:83:0x0171  */
    /* JADX WARN: Code duplicated, block: B:87:0x017d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final com.shilapi.xcertplay.network.CarHotspotSavedCredentials parse(java.lang.String rawText) {
        java.lang.String string;
        java.lang.String strRemovePrefix;
        com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity;
        int iFpLookupUnescaped;
        if (rawText == null || (string = kotlin.text.StringsKt.trim(rawText).toString()) == null || (strRemovePrefix = kotlin.text.StringsKt.removePrefix(string, "\ufeff")) == null || strRemovePrefix.length() < 6 || !kotlin.text.StringsKt.regionMatches(strRemovePrefix, 0, "WIFI:", 0, 5, true)) {
            return null;
        }
        java.lang.String strSubstring = strRemovePrefix.substring(5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        int i = 0;
        while (i < strSubstring.length()) {
            while (i < strSubstring.length() && strSubstring.charAt(i) == ';') {
                i++;
            }
            if (i >= strSubstring.length() || (iFpLookupUnescaped = fpLookupUnescaped(strSubstring, ':', i)) < 0) {
                break;
            }
            java.lang.String strSubstring2 = strSubstring.substring(i, iFpLookupUnescaped);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            java.lang.String string2 = kotlin.text.StringsKt.trim(strSubstring2).toString();
            java.util.Locale locale = java.util.Locale.ROOT;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            java.lang.String upperCase = string2.toUpperCase(locale);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            kotlin.Pair<java.lang.String, java.lang.Integer> pairFpScanFieldVal = fpScanFieldVal(strSubstring, iFpLookupUnescaped + 1);
            java.lang.String str = (java.lang.String) pairFpScanFieldVal.component1();
            int iIntValue = ((java.lang.Number) pairFpScanFieldVal.component2()).intValue();
            if (upperCase.length() > 0 && !linkedHashMap.containsKey(upperCase)) {
                linkedHashMap.put(upperCase, str);
            }
            i = iIntValue;
        }
        java.lang.String str2 = (java.lang.String) linkedHashMap.get("S");
        if (str2 == null) {
            return null;
        }
        if (kotlin.text.StringsKt.isBlank(str2)) {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        java.lang.String str3 = (java.lang.String) linkedHashMap.get("T");
        java.lang.String str4 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        if (str3 == null) {
            str3 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String string3 = kotlin.text.StringsKt.trim(str3).toString();
        java.util.Locale locale2 = java.util.Locale.ROOT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
        java.lang.String upperCase2 = string3.toUpperCase(locale2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        java.lang.String str5 = (java.lang.String) linkedHashMap.get("P");
        if (str5 == null) {
            str5 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(upperCase2, "WEP")) {
            return null;
        }
        switch (upperCase2.hashCode()) {
            case -1986486958:
                if (!upperCase2.equals("NOPASS")) {
                    if (str5.length() != 0) {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                    } else {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                    }
                } else if (str5.length() == 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 0:
                if (!upperCase2.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO)) {
                    if (str5.length() != 0) {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                    } else {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                    }
                } else if (str5.length() == 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 78685:
                if (!upperCase2.equals("OWE")) {
                    if (str5.length() != 0) {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                    } else {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                    }
                } else if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3_TRANSITION;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 79528:
                if (upperCase2.equals("PSK")) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 81847:
                if (upperCase2.equals("SAE")) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3;
                } else if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 86152:
                if (upperCase2.equals("WPA")) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 2402104:
                if (!upperCase2.equals("NONE")) {
                    if (str5.length() != 0) {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                    } else {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                    }
                } else if (str5.length() == 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 2432586:
                if (!upperCase2.equals("OPEN")) {
                    if (str5.length() != 0) {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                    } else {
                        manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                    }
                } else if (str5.length() == 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 2670762:
                if (upperCase2.equals("WPA2")) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 2670763:
                if (upperCase2.equals("WPA3")) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3;
                } else if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 417430455:
                if (upperCase2.equals("WPA3-TRANSITION")) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3_TRANSITION;
                } else if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 1193465297:
                if (upperCase2.equals("WPA/WPA2")) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 1194985221:
                if (upperCase2.equals("WPA2-PSK")) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            case 1195911061:
                if (upperCase2.equals("WPA3-SAE")) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3;
                } else if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
            default:
                if (str5.length() != 0) {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
                } else {
                    manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
                }
                break;
        }
        if (manualHotspotSecurity != com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN) {
            str4 = str5;
        }
        if ((manualHotspotSecurity == com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN || str4.length() != 0) && com.shilapi.xcertplay.orchestration.ManualHotspotValidation.INSTANCE.error(str2, str4) == null) {
            return new com.shilapi.xcertplay.network.CarHotspotSavedCredentials(str2, str4, manualHotspotSecurity);
        }
        return null;
    }

    private final int fpLookupUnescaped(java.lang.String str, char c, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\\' && i + 1 < str.length()) {
                i += 2;
            } else {
                if (cCharAt == c) {
                    return i;
                }
                if (cCharAt == ';') {
                    return -1;
                }
                i++;
            }
        }
        return -1;
    }

    private final kotlin.Pair<java.lang.String, java.lang.Integer> fpScanFieldVal(java.lang.String str, int i) {
        int i2;
        char cCharAt;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (i < str.length()) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 == '\\' && (i2 = i + 1) < str.length() && ((cCharAt = str.charAt(i2)) == '\"' || cCharAt == ',' || cCharAt == '\\' || cCharAt == ':' || cCharAt == ';')) {
                sb.append(cCharAt);
                i += 2;
            } else {
                if (cCharAt2 == ';') {
                    java.lang.String string = sb.toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return kotlin.TuplesKt.to(string, java.lang.Integer.valueOf(i + 1));
                }
                sb.append(cCharAt2);
                i++;
            }
        }
        java.lang.String string2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return kotlin.TuplesKt.to(string2, java.lang.Integer.valueOf(str.length()));
    }
}
