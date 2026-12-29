package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessReceiveDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0012\u001a\u00020\u0003R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/network/WirelessReceiveDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "interfaceName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "read", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nowNs", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "interfaceSource", "Lcom/shilapi/xcertplay/network/WirelessReceiveDiagnostics$CounterSource;", "udp4Source", "udp6Source", "previousSampleNs", "Ljava/lang/Long;", "snapshot", "CounterSource", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WirelessReceiveDiagnostics {
    private static final int MAX_PROC_BYTES = 16384;
    private final com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource interfaceSource;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nowNs;
    private java.lang.Long previousSampleNs;
    private final kotlin.jvm.functions.Function2<java.lang.String, java.lang.Integer, java.lang.String> read;
    private final com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource udp4Source;
    private final com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource udp6Source;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.Companion INSTANCE = new com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.Companion(null);
    private static final kotlin.text.Regex INTERFACE_NAME = new kotlin.text.Regex("[A-Za-z0-9_.-]{1,15}");
    private static final java.util.LinkedHashMap<java.lang.String, java.lang.String> INTERFACE_COUNTERS = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("rx_packets", "Packets"), kotlin.TuplesKt.to("rx_bytes", "Bytes"), kotlin.TuplesKt.to("rx_dropped", "Dropped"), kotlin.TuplesKt.to("rx_errors", "Errors"), kotlin.TuplesKt.to("rx_missed_errors", "MissedErrors")});
    private static final java.util.List<java.lang.String> UDP_COUNTERS = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"InDatagrams", "InErrors", "RcvbufErrors", "InCsumErrors"});

    /* JADX WARN: Multi-variable type inference failed */
    public WirelessReceiveDiagnostics(final java.lang.String str, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Integer, java.lang.String> function2, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "read");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "nowNs");
        this.read = function2;
        this.nowNs = function0;
        this.interfaceSource = new com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource("ifaceRx", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.WirelessReceiveDiagnostics$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.interfaceSource$lambda$2(str, this);
            }
        });
        this.udp4Source = new com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource("udp4", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.WirelessReceiveDiagnostics$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.udp4Source$lambda$3(this.f$0);
            }
        });
        this.udp6Source = new com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource("udp6", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.WirelessReceiveDiagnostics$$ExternalSyntheticLambda3
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.udp6Source$lambda$4(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.shilapi.xcertplay.network.WirelessReceiveDiagnostics$1, reason: invalid class name */
    /* JADX INFO: compiled from: WirelessReceiveDiagnostics.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<java.lang.String, java.lang.Integer, java.lang.String> {
        public static final com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.AnonymousClass1();

        AnonymousClass1() {
            super(2, com.shilapi.xcertplay.network.WirelessReceiveDiagnosticsKt.class, "readBoundedDiagnosticFile", "readBoundedDiagnosticFile(Ljava/lang/String;I)Ljava/lang/String;", 1);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            return invoke((java.lang.String) obj, ((java.lang.Number) obj2).intValue());
        }

        public final java.lang.String invoke(java.lang.String str, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
            return com.shilapi.xcertplay.network.WirelessReceiveDiagnosticsKt.readBoundedDiagnosticFile(str, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.shilapi.xcertplay.network.WirelessReceiveDiagnostics$2, reason: invalid class name */
    /* JADX INFO: compiled from: WirelessReceiveDiagnostics.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.AnonymousClass2 INSTANCE = new com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.AnonymousClass2();

        AnonymousClass2() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m647invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public /* synthetic */ WirelessReceiveDiagnostics(java.lang.String str, com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.AnonymousClass1 anonymousClass1, com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.AnonymousClass2 anonymousClass2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.AnonymousClass1.INSTANCE : anonymousClass1, (i & 4) != 0 ? com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.AnonymousClass2.INSTANCE : anonymousClass2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.Map interfaceSource$lambda$2(java.lang.String str, com.shilapi.xcertplay.network.WirelessReceiveDiagnostics wirelessReceiveDiagnostics) throws java.io.IOException {
        if (str == null || !INTERFACE_NAME.matches(str)) {
            throw new java.io.IOException();
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : INTERFACE_COUNTERS.entrySet()) {
            java.lang.String key = entry.getKey();
            linkedHashMap.put(entry.getValue(), java.lang.Long.valueOf(INSTANCE.fpOpCounter(kotlin.text.StringsKt.trim((java.lang.String) wirelessReceiveDiagnostics.read.invoke("/sys/class/net/" + str + "/statistics/" + key, 32)).toString())));
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.Map udp4Source$lambda$3(com.shilapi.xcertplay.network.WirelessReceiveDiagnostics wirelessReceiveDiagnostics) {
        return INSTANCE.parseUdp4$shared((java.lang.String) wirelessReceiveDiagnostics.read.invoke("/proc/net/snmp", 16384));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.Map udp6Source$lambda$4(com.shilapi.xcertplay.network.WirelessReceiveDiagnostics wirelessReceiveDiagnostics) {
        return INSTANCE.parseUdp6$shared((java.lang.String) wirelessReceiveDiagnostics.read.invoke("/proc/net/snmp6", 16384));
    }

    public final java.lang.String snapshot() {
        long jLongValue = ((java.lang.Number) this.nowNs.invoke()).longValue();
        java.lang.Long l = this.previousSampleNs;
        java.lang.Object objValueOf = l != null ? java.lang.Long.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(jLongValue - l.longValue(), 0L) / ((long) 1000000)) : null;
        this.previousSampleNs = java.lang.Long.valueOf(jLongValue);
        if (objValueOf == null) {
            objValueOf = "baseline";
        }
        final java.lang.String str = "receiveCounters windowMs=" + objValueOf + " udpScope=device ";
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource[]{this.interfaceSource, this.udp4Source, this.udp6Source}), "\n", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WirelessReceiveDiagnostics$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.snapshot$lambda$6(str, (com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource) obj);
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence snapshot$lambda$6(java.lang.String str, com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource counterSource) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(counterSource, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return str + counterSource.snapshot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WirelessReceiveDiagnostics.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\f\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/network/WirelessReceiveDiagnostics$CounterSource;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sample", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "previous", "unavailable", "snapshot", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class CounterSource {
        private final java.lang.String label;
        private java.util.Map<java.lang.String, java.lang.Long> previous;
        private final kotlin.jvm.functions.Function0<java.util.Map<java.lang.String, java.lang.Long>> sample;
        private java.lang.String unavailable;

        /* JADX WARN: Multi-variable type inference failed */
        public CounterSource(java.lang.String str, kotlin.jvm.functions.Function0<? extends java.util.Map<java.lang.String, java.lang.Long>> function0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "label");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "sample");
            this.label = str;
            this.sample = function0;
        }

        public final java.lang.String snapshot() {
            java.lang.String str = this.unavailable;
            if (str != null) {
                return this.label + "=unavailable failureClass=" + str;
            }
            try {
                java.util.Map<java.lang.String, java.lang.Long> map = (java.util.Map) this.sample.invoke();
                final java.util.Map<java.lang.String, java.lang.Long> map2 = this.previous;
                this.previous = map;
                if (map2 == null) {
                    return this.label + "=baseline";
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(map.keySet(), map2.keySet())) {
                    if (!map.isEmpty()) {
                        for (java.util.Map.Entry<java.lang.String, java.lang.Long> entry : map.entrySet()) {
                            if (entry.getValue().longValue() < ((java.lang.Number) kotlin.collections.MapsKt.getValue(map2, entry.getKey())).longValue()) {
                            }
                        }
                    }
                    return this.label + "=sampled " + kotlin.collections.CollectionsKt.joinToString$default(map.entrySet(), " ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WirelessReceiveDiagnostics$CounterSource$$ExternalSyntheticLambda0
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource.snapshot$lambda$2(this.f$0, map2, (java.util.Map.Entry) obj);
                        }
                    }, 30, (java.lang.Object) null);
                }
                return this.label + "=reset";
            } catch (java.lang.Exception e) {
                java.lang.String simpleName = e.getClass().getSimpleName();
                this.unavailable = simpleName;
                return this.label + "=unavailable failureClass=" + simpleName;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.CharSequence snapshot$lambda$2(com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.CounterSource counterSource, java.util.Map map, java.util.Map.Entry entry) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, "<destruct>");
            java.lang.String str = (java.lang.String) entry.getKey();
            long jLongValue = ((java.lang.Number) entry.getValue()).longValue();
            return counterSource.label + str + "Delta=" + (jLongValue - ((java.lang.Number) kotlin.collections.MapsKt.getValue(map, str)).longValue());
        }
    }

    /* JADX INFO: compiled from: WirelessReceiveDiagnostics.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\nH\u0000¢\u0006\u0002\b\u0012J!\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\nH\u0000¢\u0006\u0002\b\u0014J(\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000fH\u0002J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/network/WirelessReceiveDiagnostics$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_PROC_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "INTERFACE_NAME", "Lkotlin/text/Regex;", "INTERFACE_COUNTERS", "Ljava/util/LinkedHashMap;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/collections/LinkedHashMap;", "UDP_COUNTERS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parseUdp4", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "text", "parseUdp4$shared", "parseUdp6", "parseUdp6$shared", "selectedUdpCounters", "values", "counter", "value", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.util.Map<java.lang.String, java.lang.Long> parseUdp4$shared(java.lang.String text) throws java.io.IOException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
            if (text.length() > 16384) {
                throw new java.io.IOException();
            }
            java.util.List list = kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.take(kotlin.sequences.SequencesKt.filter(kotlin.text.StringsKt.lineSequence(text), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WirelessReceiveDiagnostics$Companion$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.Companion.parseUdp4$lambda$0((java.lang.String) obj));
                }
            }), 3));
            if (list.size() != 2) {
                throw new java.io.IOException();
            }
            java.util.List listDrop = kotlin.collections.CollectionsKt.drop(new kotlin.text.Regex("\\s+").split(kotlin.text.StringsKt.trim((java.lang.String) list.get(0)).toString(), 0), 1);
            java.util.List listDrop2 = kotlin.collections.CollectionsKt.drop(new kotlin.text.Regex("\\s+").split(kotlin.text.StringsKt.trim((java.lang.String) list.get(1)).toString(), 0), 1);
            if (listDrop.size() == listDrop2.size()) {
                java.util.List list2 = listDrop;
                if (kotlin.collections.CollectionsKt.distinct(list2).size() == listDrop.size()) {
                    return fpOpSelectedUdpCounters(kotlin.collections.MapsKt.toMap(kotlin.collections.CollectionsKt.zip(list2, listDrop2)));
                }
            }
            throw new java.io.IOException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean parseUdp4$lambda$0(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.text.StringsKt.startsWith$default(str, "Udp:", false, 2, (java.lang.Object) null);
        }

        public final java.util.Map<java.lang.String, java.lang.Long> parseUdp6$shared(java.lang.String text) throws java.io.IOException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
            if (text.length() > 16384) {
                throw new java.io.IOException();
            }
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            java.util.Iterator it = kotlin.sequences.SequencesKt.filter(kotlin.text.StringsKt.lineSequence(text), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WirelessReceiveDiagnostics$Companion$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.Companion.parseUdp6$lambda$1((java.lang.String) obj));
                }
            }).iterator();
            while (it.hasNext()) {
                java.util.List listSplit = new kotlin.text.Regex("\\s+").split(kotlin.text.StringsKt.trim((java.lang.String) it.next()).toString(), 0);
                if (listSplit.size() != 2 || linkedHashMap.put(kotlin.text.StringsKt.removePrefix((java.lang.String) listSplit.get(0), "Udp6"), listSplit.get(1)) != null) {
                    throw new java.io.IOException();
                }
            }
            return fpOpSelectedUdpCounters(linkedHashMap);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean parseUdp6$lambda$1(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.text.StringsKt.startsWith$default(str, "Udp6", false, 2, (java.lang.Object) null);
        }

        private final java.util.Map<java.lang.String, java.lang.Long> fpOpSelectedUdpCounters(java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            for (java.lang.String str : com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.UDP_COUNTERS) {
                java.lang.String str2 = map.get(str);
                if (str2 != null || !kotlin.jvm.internal.Intrinsics.areEqual(str, "InCsumErrors")) {
                    com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.Companion companion = com.shilapi.xcertplay.network.WirelessReceiveDiagnostics.INSTANCE;
                    if (str2 == null) {
                        throw new java.io.IOException();
                    }
                    linkedHashMap.put(str, java.lang.Long.valueOf(companion.fpOpCounter(str2)));
                }
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long fpOpCounter(java.lang.String str) throws java.io.IOException {
            java.lang.Long longOrNull = kotlin.text.StringsKt.toLongOrNull(str);
            if (longOrNull != null) {
                if (longOrNull.longValue() < 0) {
                    longOrNull = null;
                }
                if (longOrNull != null) {
                    return longOrNull.longValue();
                }
            }
            throw new java.io.IOException();
        }
    }
}
