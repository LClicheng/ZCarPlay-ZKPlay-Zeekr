package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayLyrics.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bJ#\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000bJ\u0014\u0010\u0014\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J\u0010\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000bJ\"\u0010\"\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$J\u001c\u0010%\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010&\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/LrcParser;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "STAMP", "Lkotlin/text/Regex;", "ARTIST_TAG", "parse", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/LyricLine;", "lrc", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fits", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lines", "durationMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/util/List;Ljava/lang/Long;)Z", "isMetadataOrPlaceholder", "rawText", "format", "two", "value", "MIN_LINES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MIN_LAST_MILLIS", "MIN_SPAN_MILLIS", "LATE_MILLIS", "CREDIT_COLON_CHARS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PLACEHOLDER_PHRASES", "CREDIT_LABELS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "extractArtistTag", "containsObservedLyric", "observed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lineAt", "positionMillis", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LrcParser {
    public static final long LATE_MILLIS = 10000;
    public static final long MIN_LAST_MILLIS = 10000;
    public static final int MIN_LINES = 4;
    public static final long MIN_SPAN_MILLIS = 6000;
    public static final com.shilapi.xcertplay.LrcParser INSTANCE = new com.shilapi.xcertplay.LrcParser();
    private static final kotlin.text.Regex STAMP = new kotlin.text.Regex("\\[(\\d{1,3}):(\\d{1,2})(?:[.:](\\d{1,3}))?]");
    private static final kotlin.text.Regex ARTIST_TAG = new kotlin.text.Regex("\\[ar:\\s*([^\\]]+?)\\s*]", kotlin.text.RegexOption.IGNORE_CASE);
    private static final char[] CREDIT_COLON_CHARS = {':', 65306, '/', 20008, 65372};
    private static final java.util.List<java.lang.String> PLACEHOLDER_PHRASES = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"纯音乐", "请欣赏", "暂无歌词", "暂无滚动歌词", "没有填词", "歌词加载中"});
    private static final java.util.Set<java.lang.String> CREDIT_LABELS = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"作词", "作曲", "编曲", "词", "曲", "词曲", "制作", "制作人", "演唱", "原唱", "翻唱", "混音", "母带", "和声", "和音", "吉他", "木吉他", "电吉他", "贝斯", "鼓", "弦乐", "录音", "录音师", "监制", "统筹", "出品", "出品人", "发行", "宣传", "企划", "推广", "文案", "封面", "美工", "题字", "鸣谢", "特别鸣谢", "op", "sp", "by", "lrc", "offset", "ti", com.shilapi.xcertplay.AppLocale.ARABIC, "al", "滚动歌词贡献者", "歌词贡献者", "字幕"});

    private LrcParser() {
    }

    public final java.util.List<com.shilapi.xcertplay.LyricLine> parse(java.lang.String lrc) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lrc, "lrc");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : kotlin.text.StringsKt.lineSequence(lrc)) {
            java.util.ArrayList arrayList2 = new java.util.ArrayList(1);
            int last = 0;
            while (true) {
                kotlin.text.MatchResult matchResultFind = STAMP.find(str, last);
                if (matchResultFind == null) {
                    break;
                }
                if (matchResultFind.getRange().getFirst() != last) {
                    matchResultFind = null;
                }
                if (matchResultFind == null) {
                    break;
                }
                kotlin.text.MatchResult.Destructured destructured = matchResultFind.getDestructured();
                java.lang.String str2 = (java.lang.String) destructured.getMatch().getGroupValues().get(1);
                java.lang.String str3 = (java.lang.String) destructured.getMatch().getGroupValues().get(2);
                java.lang.String str4 = (java.lang.String) destructured.getMatch().getGroupValues().get(3);
                arrayList2.add(java.lang.Long.valueOf((java.lang.Long.parseLong(str2) * 60000) + (java.lang.Long.parseLong(str3) * 1000) + (str4.length() == 0 ? 0L : java.lang.Long.parseLong(kotlin.text.StringsKt.padEnd(str4, 3, '0')))));
                last = matchResultFind.getRange().getLast() + 1;
            }
            if (!arrayList2.isEmpty()) {
                java.lang.String strSubstring = str.substring(last);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                java.lang.String string = kotlin.text.StringsKt.trim(strSubstring).toString();
                if (string.length() != 0) {
                    java.util.Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new com.shilapi.xcertplay.LyricLine(((java.lang.Number) it.next()).longValue(), string));
                    }
                }
            }
        }
        return kotlin.collections.CollectionsKt.sortedWith(arrayList, new java.util.Comparator() { // from class: com.shilapi.xcertplay.LrcParser$parse$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Long.valueOf(((com.shilapi.xcertplay.LyricLine) t).getTimeMillis()), java.lang.Long.valueOf(((com.shilapi.xcertplay.LyricLine) t2).getTimeMillis()));
            }
        });
    }

    public final boolean fpOpFits(java.util.List<com.shilapi.xcertplay.LyricLine> list, java.lang.Long l) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "lines");
        if (list.size() < 4) {
            return false;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            if (!INSTANCE.fpVerifyMetadataOrPlaceholder(((com.shilapi.xcertplay.LyricLine) obj).getText())) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (arrayList2.size() < 4) {
            return false;
        }
        long timeMillis = ((com.shilapi.xcertplay.LyricLine) kotlin.collections.CollectionsKt.last(list)).getTimeMillis();
        long timeMillis2 = ((com.shilapi.xcertplay.LyricLine) kotlin.collections.CollectionsKt.last(arrayList2)).getTimeMillis() - ((com.shilapi.xcertplay.LyricLine) kotlin.collections.CollectionsKt.first(arrayList2)).getTimeMillis();
        if (timeMillis < 10000 || timeMillis2 < MIN_SPAN_MILLIS) {
            return false;
        }
        if (l != null) {
            if (l.longValue() <= 0) {
                l = null;
            }
            if (l != null) {
                long jLongValue = l.longValue();
                if (timeMillis > 10000 + jLongValue) {
                    return false;
                }
                if (jLongValue >= 40000) {
                    if (((com.shilapi.xcertplay.LyricLine) kotlin.collections.CollectionsKt.last(arrayList2)).getTimeMillis() < java.lang.Math.min((jLongValue * 30) / 100, com.shilapi.xcertplay.orchestration.WiredStartWatchdog.HELD_TIMEOUT_MILLIS)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean fpVerifyMetadataOrPlaceholder(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "rawText");
        java.lang.String string = kotlin.text.StringsKt.trim(str).toString();
        java.lang.String str2 = string;
        if (str2.length() == 0) {
            return true;
        }
        java.util.Locale locale = java.util.Locale.ROOT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        java.lang.String lowerCase = string.toLowerCase(locale);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        java.util.List<java.lang.String> list = PLACEHOLDER_PHRASES;
        if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
            java.util.Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (kotlin.text.StringsKt.contains$default(lowerCase, (java.lang.String) it.next(), false, 2, (java.lang.Object) null)) {
                    return true;
                }
            }
        }
        int iIndexOfAny$default = kotlin.text.StringsKt.indexOfAny$default(str2, CREDIT_COLON_CHARS, 0, false, 6, (java.lang.Object) null);
        if (1 <= iIndexOfAny$default && iIndexOfAny$default < 15) {
            java.lang.String strSubstring = string.substring(0, iIndexOfAny$default);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            java.lang.String string2 = kotlin.text.StringsKt.trim(strSubstring).toString();
            java.util.Locale locale2 = java.util.Locale.ROOT;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
            java.lang.String lowerCase2 = string2.toLowerCase(locale2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (CREDIT_LABELS.contains(lowerCase2)) {
                return true;
            }
        }
        return false;
    }

    public final java.lang.String format(java.util.List<com.shilapi.xcertplay.LyricLine> lines) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lines, "lines");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        long j = -1;
        for (com.shilapi.xcertplay.LyricLine lyricLine : kotlin.collections.CollectionsKt.sortedWith(lines, new java.util.Comparator() { // from class: com.shilapi.xcertplay.LrcParser$format$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Long.valueOf(((com.shilapi.xcertplay.LyricLine) t).getTimeMillis()), java.lang.Long.valueOf(((com.shilapi.xcertplay.LyricLine) t2).getTimeMillis()));
            }
        })) {
            long timeMillis = lyricLine.getTimeMillis() / ((long) 10);
            if (timeMillis != j && !kotlin.text.StringsKt.isBlank(lyricLine.getText()) && timeMillis < com.shilapi.xcertplay.LyricCache.MISSING_MILLIS) {
                sb.append('[');
                sb.append(two(timeMillis / ((long) 6000)));
                sb.append(':');
                long j2 = 100;
                sb.append(two((timeMillis / j2) % ((long) 60)));
                sb.append('.');
                sb.append(two(timeMillis % j2));
                sb.append(']');
                sb.append(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(lyricLine.getText(), '\n', ' ', false, 4, (java.lang.Object) null), '\r', ' ', false, 4, (java.lang.Object) null)).toString());
                sb.append('\n');
                j = timeMillis;
            }
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final java.lang.String two(long value) {
        if (value >= 10) {
            return java.lang.String.valueOf(value);
        }
        return "0" + value;
    }

    public final java.lang.String fpPeelArtistTag(java.lang.String str) {
        java.util.List groupValues;
        java.lang.String str2;
        java.lang.String string;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "lrc");
        kotlin.text.MatchResult matchResultFind$default = kotlin.text.Regex.find$default(ARTIST_TAG, str, 0, 2, (java.lang.Object) null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str2 = (java.lang.String) kotlin.collections.CollectionsKt.getOrNull(groupValues, 1)) == null || (string = kotlin.text.StringsKt.trim(str2).toString()) == null || string.length() <= 0 || kotlin.text.StringsKt.equals(string, "unknown", true)) {
            return null;
        }
        return string;
    }

    public final boolean fpOpContainsObservedLyric(java.util.List<com.shilapi.xcertplay.LyricLine> list, java.util.Collection<java.lang.String> collection) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "lines");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "observed");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<T> it = list.iterator();
        while (true) {
            java.lang.String str = null;
            if (!it.hasNext()) {
                break;
            }
            com.shilapi.xcertplay.LyricLine lyricLine = (com.shilapi.xcertplay.LyricLine) it.next();
            if (!INSTANCE.fpVerifyMetadataOrPlaceholder(lyricLine.getText())) {
                java.lang.String strNormalized = com.shilapi.xcertplay.LyricMatcher.INSTANCE.normalized(lyricLine.getText());
                if (strNormalized.length() > 0) {
                    str = strNormalized;
                }
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return false;
        }
        java.util.Iterator<java.lang.String> it2 = collection.iterator();
        while (it2.hasNext()) {
            java.lang.String string = kotlin.text.StringsKt.trim(it2.next()).toString();
            if (string.length() != 0 && !fpVerifyMetadataOrPlaceholder(string)) {
                java.lang.String strNormalized2 = com.shilapi.xcertplay.LyricMatcher.INSTANCE.normalized(string);
                if (strNormalized2.length() >= 2) {
                    java.util.ArrayList<java.lang.String> arrayList3 = arrayList2;
                    if (!(arrayList3 instanceof java.util.Collection) || !arrayList3.isEmpty()) {
                        for (java.lang.String str2 : arrayList3) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(str2, strNormalized2)) {
                                return true;
                            }
                            if (strNormalized2.length() >= 4) {
                                java.lang.String str3 = str2;
                                java.lang.String str4 = strNormalized2;
                                if (kotlin.text.StringsKt.contains$default(str3, str4, false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str4, str3, false, 2, (java.lang.Object) null)) {
                                    return true;
                                }
                            }
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public final java.lang.String fpOpLineAt(java.util.List<com.shilapi.xcertplay.LyricLine> list, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "lines");
        int size = list.size() - 1;
        int i = 0;
        int i2 = -1;
        while (i <= size) {
            int i3 = (i + size) >>> 1;
            if (list.get(i3).getTimeMillis() <= j) {
                i = i3 + 1;
                i2 = i3;
            } else {
                size = i3 - 1;
            }
        }
        if (i2 >= 0) {
            return list.get(i2).getText();
        }
        com.shilapi.xcertplay.LyricLine lyricLine = (com.shilapi.xcertplay.LyricLine) kotlin.collections.CollectionsKt.firstOrNull(list);
        java.lang.String text = lyricLine != null ? lyricLine.getText() : null;
        return text == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : text;
    }
}
