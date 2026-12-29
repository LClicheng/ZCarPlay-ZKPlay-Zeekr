package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayLyrics.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\"\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tJ\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0010J \u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\tJ\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00182\u0006\u0010\f\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/LyricMatcher;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "BRACKET_OPENERS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ARTIST_DELIMITERS", "FEAT_MARKERS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "VERSION_KEYWORDS", "normalized", "value", "baseTitle", "stripSuffixes", "titleMatches", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "queryTitle", "candidateTitle", "durationMatched", "artistMatches", "queryArtist", "candidateArtist", "artistTokens", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LyricMatcher {
    public static final com.shilapi.xcertplay.LyricMatcher INSTANCE = new com.shilapi.xcertplay.LyricMatcher();
    private static final char[] BRACKET_OPENERS = {'(', 65288, '[', 12304, '{', 12300, 12302};
    private static final char[] ARTIST_DELIMITERS = {'/', '&', ',', 65292, 12289, ';', 65307, 183};
    private static final java.util.List<java.lang.String> FEAT_MARKERS = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{" feat.", " feat ", " ft.", " ft "});
    private static final java.util.List<java.lang.String> VERSION_KEYWORDS = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"dj", "remix", "live", "08x", "09x", "11x", "12x", "伴奏", "instrumental", "acoustic"});

    private LyricMatcher() {
    }

    public final java.lang.String normalized(java.lang.String value) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        java.lang.String strNormalize = java.text.Normalizer.normalize(value, java.text.Normalizer.Form.NFKC);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        java.util.Locale locale = java.util.Locale.ROOT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        java.lang.String lowerCase = strNormalize.toLowerCase(locale);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        java.lang.String str = lowerCase;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (java.lang.Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public final java.lang.String fpBaseHeading(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "value");
        return normalized(fpOpStripSuffixes(str));
    }

    private final java.lang.String fpOpStripSuffixes(java.lang.String str) {
        java.lang.String strSubSequence;
        java.lang.String string = kotlin.text.StringsKt.trim(str).toString();
        java.util.Iterator<java.lang.String> it = FEAT_MARKERS.iterator();
        while (it.hasNext()) {
            int iIndexOf$default = kotlin.text.StringsKt.indexOf$default(string, it.next(), 0, true, 2, (java.lang.Object) null);
            if (iIndexOf$default > 0) {
                java.lang.String strSubstring = string.substring(0, iIndexOf$default);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                string = kotlin.text.StringsKt.trim(strSubstring).toString();
            }
        }
        int iIndexOfAny$default = kotlin.text.StringsKt.indexOfAny$default(string, BRACKET_OPENERS, 0, false, 6, (java.lang.Object) null);
        if (iIndexOfAny$default > 0) {
            string = string.substring(0, iIndexOfAny$default);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        }
        java.lang.String str2 = string;
        int length = str2.length() - 1;
        if (length < 0) {
            break;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = str2.charAt(length);
            if (!kotlin.text.CharsKt.isWhitespace(cCharAt) && cCharAt != '-' && cCharAt != 8212 && cCharAt != 8211) {
                strSubSequence = str2.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                break;
            }
            length = i;
        }
        return strSubSequence.toString();
    }

    public final boolean fpHeadingMatches(java.lang.String str, java.lang.String str2, boolean z) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "queryTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "candidateTitle");
        if (kotlin.text.StringsKt.isBlank(str2)) {
            return true;
        }
        java.lang.String strNormalized = normalized(str);
        java.lang.String strNormalized2 = normalized(str2);
        java.lang.String str3 = strNormalized;
        if (str3.length() != 0) {
            java.lang.String str4 = strNormalized2;
            if (str4.length() != 0) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(strNormalized, strNormalized2)) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                java.lang.String strFpBaseHeading = fpBaseHeading(str);
                java.lang.String strFpBaseHeading2 = fpBaseHeading(str2);
                if (strFpBaseHeading.length() == 0 || !kotlin.jvm.internal.Intrinsics.areEqual(strFpBaseHeading, strFpBaseHeading2)) {
                    return false;
                }
                java.util.List<java.lang.String> list = VERSION_KEYWORDS;
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (java.lang.Object obj : list) {
                    if (kotlin.text.StringsKt.contains$default(str3, (java.lang.String) obj, false, 2, (java.lang.Object) null)) {
                        arrayList.add(obj);
                    }
                }
                java.util.ArrayList arrayList2 = arrayList;
                java.util.List<java.lang.String> list2 = VERSION_KEYWORDS;
                java.util.ArrayList arrayList3 = new java.util.ArrayList();
                for (java.lang.Object obj2 : list2) {
                    if (kotlin.text.StringsKt.contains$default(str4, (java.lang.String) obj2, false, 2, (java.lang.Object) null)) {
                        arrayList3.add(obj2);
                    }
                }
                java.util.ArrayList arrayList4 = arrayList3;
                return kotlin.jvm.internal.Intrinsics.areEqual(arrayList2, arrayList4) || arrayList2.isEmpty() || arrayList4.isEmpty();
            }
        }
        return false;
    }

    public static /* synthetic */ boolean artistMatches$default(com.shilapi.xcertplay.LyricMatcher lyricMatcher, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str3 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        return lyricMatcher.fpOpArtistMatches(str, str2, str3);
    }

    public final boolean fpOpArtistMatches(java.lang.String str, java.lang.String str2, java.lang.String str3) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "queryArtist");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "candidateArtist");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "queryTitle");
        if (kotlin.text.StringsKt.isBlank(str) || kotlin.text.StringsKt.isBlank(str2) || kotlin.jvm.internal.Intrinsics.areEqual(normalized(str), normalized(str2))) {
            return true;
        }
        java.util.Set<java.lang.String> setFpOpArtistTokens = fpOpArtistTokens(str);
        java.util.Set<java.lang.String> setFpOpArtistTokens2 = fpOpArtistTokens(str2);
        if (!setFpOpArtistTokens.isEmpty() && !setFpOpArtistTokens2.isEmpty()) {
            java.util.Set<java.lang.String> set = setFpOpArtistTokens;
            if (!(set instanceof java.util.Collection) || !set.isEmpty()) {
                java.util.Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (setFpOpArtistTokens2.contains((java.lang.String) it.next())) {
                        return true;
                    }
                }
            }
            java.lang.String strNormalized = normalized(str3);
            if (strNormalized.length() > 0) {
                java.util.Set<java.lang.String> set2 = setFpOpArtistTokens2;
                if (!(set2 instanceof java.util.Collection) || !set2.isEmpty()) {
                    for (java.lang.String str4 : set2) {
                        if (str4.length() >= 2 && kotlin.text.StringsKt.contains$default(strNormalized, str4, false, 2, (java.lang.Object) null)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private final java.util.Set<java.lang.String> fpOpArtistTokens(java.lang.String str) {
        java.util.Iterator<java.lang.String> it = FEAT_MARKERS.iterator();
        while (it.hasNext()) {
            str = kotlin.text.StringsKt.replace(str, it.next(), "/", true);
        }
        java.lang.String str2 = str;
        char[] cArr = ARTIST_DELIMITERS;
        java.util.List listSplit$default = kotlin.text.StringsKt.split$default(str2, java.util.Arrays.copyOf(cArr, cArr.length), false, 0, 6, (java.lang.Object) null);
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        java.util.Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(normalized((java.lang.String) it2.next()));
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.lang.Object obj : arrayList) {
            if (((java.lang.String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return kotlin.collections.CollectionsKt.toSet(arrayList2);
    }
}
