package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AudioNegotiationDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fJ\"\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J\"\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AudioNegotiationDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "secret", "Lkotlin/text/Regex;", "strings", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setup", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stream", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offer", "info", "bitIndices", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mask", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bitIndices$shared", "value", "key", "item", "depth", "clean", "text", "limit", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioNegotiationDiagnostics {
    public static final com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics INSTANCE = new com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics();
    private static final kotlin.text.Regex secret = new kotlin.text.Regex("key|secret|password|credential|signature|certificate|token|nonce|(^|_)(iv|pk)($|_)|device|identifier", kotlin.text.RegexOption.IGNORE_CASE);
    private static final java.util.Set<java.lang.String> strings = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"audioType", "audioMode", "codec", "encoding", "mime", "timingProtocol"});

    private AudioNegotiationDiagnostics() {
    }

    public final java.util.List<java.lang.String> setup(java.util.Map<java.lang.String, ? extends java.lang.Object> stream) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        java.util.List<java.util.Map.Entry> listTake = kotlin.collections.CollectionsKt.take(kotlin.collections.CollectionsKt.sortedWith(stream.entrySet(), new java.util.Comparator() { // from class: com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics$setup$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.comparisons.ComparisonsKt.compareValues((java.lang.String) ((java.util.Map.Entry) t).getKey(), (java.lang.String) ((java.util.Map.Entry) t2).getKey());
            }
        }), 48);
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listTake, 10));
        for (java.util.Map.Entry entry : listTake) {
            com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics audioNegotiationDiagnostics = INSTANCE;
            arrayList.add(kotlin.text.StringsKt.take("Audio SETUP field " + audioNegotiationDiagnostics.fpTidy((java.lang.String) entry.getKey(), 64) + "=" + audioNegotiationDiagnostics.value((java.lang.String) entry.getKey(), entry.getValue(), 0), 600));
        }
        return kotlin.collections.CollectionsKt.plus(arrayList, stream.size() > 48 ? kotlin.collections.CollectionsKt.listOf("Audio SETUP fields truncated total=" + stream.size()) : kotlin.collections.CollectionsKt.emptyList());
    }

    public final java.util.List<java.lang.String> offer(java.util.Map<java.lang.String, ? extends java.lang.Object> info) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
        java.util.List listCreateListBuilder = kotlin.collections.CollectionsKt.createListBuilder();
        java.lang.Object obj = info.get("features");
        java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
        long jLongValue = number != null ? number.longValue() : 0L;
        int i = 16;
        java.lang.String string = java.lang.Long.toString(jLongValue, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        boolean z = (com.shilapi.xcertplay.airplay.AirPlayInfoPlist.FEATURE_BUFFERED_AUDIO & jLongValue) != 0;
        listCreateListBuilder.add("Buffered capability: featuresHex=0x" + string + " bit40=" + z + " mainBufferedInfo=" + info.containsKey("mainBufferedInfo") + "; APAP-selection-awaits-peer");
        com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics audioNegotiationDiagnostics = INSTANCE;
        listCreateListBuilder.add("Audio feature audit: setBits=" + audioNegotiationDiagnostics.bitIndices$shared(jLongValue) + " ptpBit41=" + audioNegotiationDiagnostics.bitIndices$shared(jLongValue).contains(41) + " streamConnectionBit59=" + audioNegotiationDiagnostics.bitIndices$shared(jLongValue).contains(59) + " mediaDataControlBit60=" + audioNegotiationDiagnostics.bitIndices$shared(jLongValue).contains(60) + "; clockImplemented=NTP; separate-MDC-not-implemented");
        listCreateListBuilder.add("Buffered receiver coverage: AAC-LC=legacy+APAP LPCM-S16-48k-2ch=legacy+APAP EAC3=experimental-APAP+syncframe-validation ALAC=decoder-unavailable; no-format-addition-proves-Atmos");
        java.lang.String strValue = audioNegotiationDiagnostics.value("features", info.get("features"), 0);
        java.lang.String strValue2 = audioNegotiationDiagnostics.value("mainBufferedInfo", info.get("mainBufferedInfo"), 0);
        java.lang.StringBuilder sb = new java.lang.StringBuilder("Audio offer features=");
        sb.append(strValue);
        sb.append(" mainBufferedInfo=");
        sb.append(strValue2);
        listCreateListBuilder.add(sb.toString());
        if (info.containsKey("supportedFormats")) {
            listCreateListBuilder.add("Audio offer supportedFormats=" + audioNegotiationDiagnostics.value("supportedFormats", info.get("supportedFormats"), 0));
        }
        for (java.lang.String str : kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"audioFormats", "audioLatencies"})) {
            java.lang.Object obj2 = info.get(str);
            java.util.List list = obj2 instanceof java.util.List ? (java.util.List) obj2 : null;
            if (list != null) {
                int i2 = 0;
                for (java.lang.Object obj3 : kotlin.collections.CollectionsKt.take(list, 32)) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics audioNegotiationDiagnostics2 = INSTANCE;
                    int i4 = i;
                    listCreateListBuilder.add(kotlin.text.StringsKt.take("Audio offer " + str + "[" + i2 + "]=" + audioNegotiationDiagnostics2.value(str, obj3, 0), 600));
                    if (kotlin.jvm.internal.Intrinsics.areEqual(str, "audioFormats") && (obj3 instanceof java.util.Map)) {
                        java.util.Map map = (java.util.Map) obj3;
                        if (kotlin.jvm.internal.Intrinsics.areEqual(map.get("type"), 103)) {
                            java.lang.Object obj4 = map.get("audioOutputFormats");
                            java.lang.Number number2 = obj4 instanceof java.lang.Number ? (java.lang.Number) obj4 : null;
                            long jLongValue2 = number2 != null ? number2.longValue() : 0L;
                            java.lang.String string2 = java.lang.Long.toString(jLongValue2, kotlin.text.CharsKt.checkRadix(i4));
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            listCreateListBuilder.add("Buffered format audit: maskHex=0x" + string2 + " formatBits=" + audioNegotiationDiagnostics2.bitIndices$shared(jLongValue2) + " pcm48S16=" + ((com.shilapi.xcertplay.airplay.BufferedPcmFormats.BITS & jLongValue2) != 0) + " alac44=" + ((jLongValue2 & 262144) != 0) + " alac48=" + ((jLongValue2 & 2097152) != 0));
                        }
                    }
                    i2 = i3;
                    i = i4;
                }
            }
        }
        return kotlin.collections.CollectionsKt.build(listCreateListBuilder);
    }

    public final java.util.List<java.lang.Integer> bitIndices$shared(long mask) {
        java.lang.Iterable intRange = new kotlin.ranges.IntRange(0, 63);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : intRange) {
            if (((1 << ((java.lang.Number) obj).intValue()) & mask) != 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final java.lang.String value(final java.lang.String key, java.lang.Object item, final int depth) {
        if (item == null) {
            return "absent";
        }
        if (item instanceof byte[]) {
            return "<bytes:" + ((byte[]) item).length + ">";
        }
        if (secret.containsMatchIn(key) || kotlin.text.StringsKt.equals(key, "shk", true)) {
            return "<redacted:" + item.getClass().getSimpleName() + ">";
        }
        if (item instanceof java.lang.Number) {
            return kotlin.text.StringsKt.take(((java.lang.Number) item).toString(), 48) + "(" + item.getClass().getSimpleName() + ")";
        }
        if (item instanceof java.lang.Boolean) {
            return item + "(Boolean)";
        }
        if (item instanceof java.lang.String) {
            if (strings.contains(key)) {
                return fpTidy((java.lang.String) item, 80) + "(String)";
            }
            return "<String:" + ((java.lang.String) item).length() + ">";
        }
        boolean z = item instanceof java.util.Map;
        java.lang.String str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        if (z) {
            java.util.Map map = (java.util.Map) item;
            if (depth >= 2) {
                return "<map:" + map.size() + ">";
            }
            java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.take(map.entrySet(), 16), ",", "{", "}", 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics.value$lambda$5(depth, (java.util.Map.Entry) obj);
                }
            }, 24, (java.lang.Object) null);
            if (map.size() > 16) {
                str = "+" + (map.size() - 16) + "fields";
            }
            return strJoinToString$default + str;
        }
        if (!(item instanceof java.util.List)) {
            return "<" + item.getClass().getSimpleName() + ">";
        }
        if (depth >= 2) {
            return "<list:" + ((java.util.List) item).size() + ">";
        }
        java.lang.String strJoinToString$default2 = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.take((java.lang.Iterable) item, 16), ",", "[", "]", 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics.value$lambda$6(key, depth, obj);
            }
        }, 24, (java.lang.Object) null);
        java.util.List list = (java.util.List) item;
        if (list.size() > 16) {
            str = "+" + (list.size() - 16) + "items";
        }
        return strJoinToString$default2 + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence value$lambda$5(int i, java.util.Map.Entry entry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, com.shilapi.xcertplay.AppLocale.ITALIAN);
        java.lang.Object key = entry.getKey();
        java.lang.String str = key instanceof java.lang.String ? (java.lang.String) key : null;
        if (str == null) {
            str = "<non-string-key>";
        }
        com.shilapi.xcertplay.airplay.AudioNegotiationDiagnostics audioNegotiationDiagnostics = INSTANCE;
        return audioNegotiationDiagnostics.fpTidy(str, 48) + "=" + audioNegotiationDiagnostics.value(str, entry.getValue(), i + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence value$lambda$6(java.lang.String str, int i, java.lang.Object obj) {
        return INSTANCE.value(str, obj, i + 1);
    }

    private final java.lang.String fpTidy(java.lang.String str, int i) {
        return kotlin.text.StringsKt.take(new kotlin.text.Regex("[\\r\\n\\t]").replace(str, " "), i);
    }
}
