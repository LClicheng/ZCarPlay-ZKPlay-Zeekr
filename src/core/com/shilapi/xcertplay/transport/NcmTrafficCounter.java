package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: NcmTrafficCounter.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\rJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004J\u0006\u0010\u001c\u001a\u00020\u0013J\u0015\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010 J\u001f\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0002\u0010\"J\u001f\u0010#\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0002\u0010\"R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u0010j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0004`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/transport/NcmTrafficCounter;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nanoTime", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function0;)V", "fromIphone", "ipv6", "ipv4", "toIphone", "synsByPort", "Ljava/util/LinkedHashMap;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/collections/LinkedHashMap;", "lastSynNanosByPort", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "received", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frame", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offset", "length", "connectionAttemptSince", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "port", "sinceNanos", "sent", "summary", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "airPlayPort", "(Ljava/lang/Integer;)Ljava/lang/String;", "u8", "([BI)Ljava/lang/Integer;", "u16", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NcmTrafficCounter {
    private static final com.shilapi.xcertplay.transport.NcmTrafficCounter.Companion Companion = new com.shilapi.xcertplay.transport.NcmTrafficCounter.Companion(null);

    @java.lang.Deprecated
    public static final int ETHERNET_HEADER = 14;

    @java.lang.Deprecated
    public static final int ETHER_TYPE_IPV4 = 2048;

    @java.lang.Deprecated
    public static final int ETHER_TYPE_IPV6 = 34525;

    @java.lang.Deprecated
    public static final int ETHER_TYPE_OFFSET = 12;

    @java.lang.Deprecated
    public static final int IPV4_PROTOCOL_OFFSET = 9;

    @java.lang.Deprecated
    public static final int IPV6_HEADER = 40;

    @java.lang.Deprecated
    public static final int IPV6_NEXT_HEADER_OFFSET = 6;

    @java.lang.Deprecated
    public static final int MAX_PORTS = 8;

    @java.lang.Deprecated
    public static final int PROTOCOL_TCP = 6;

    @java.lang.Deprecated
    public static final int TCP_ACK = 16;

    @java.lang.Deprecated
    public static final int TCP_DESTINATION_PORT_OFFSET = 2;

    @java.lang.Deprecated
    public static final int TCP_FLAGS_OFFSET = 13;

    @java.lang.Deprecated
    public static final int TCP_SYN = 2;
    private long fromIphone;
    private long ipv4;
    private long ipv6;
    private final java.util.HashMap<java.lang.Integer, java.lang.Long> lastSynNanosByPort;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nanoTime;
    private final java.util.LinkedHashMap<java.lang.Integer, java.lang.Integer> synsByPort;
    private long toIphone;

    /* JADX WARN: Illegal instructions before constructor call */
    public NcmTrafficCounter() {
        kotlin.jvm.functions.Function0 function0 = null;
        this(function0, 1, function0);
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.NcmTrafficCounter$1, reason: invalid class name */
    /* JADX INFO: compiled from: NcmTrafficCounter.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.transport.NcmTrafficCounter.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.transport.NcmTrafficCounter.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m744invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public NcmTrafficCounter(kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "nanoTime");
        this.nanoTime = function0;
        this.synsByPort = new java.util.LinkedHashMap<>();
        this.lastSynNanosByPort = new java.util.HashMap<>();
    }

    public /* synthetic */ NcmTrafficCounter(com.shilapi.xcertplay.transport.NcmTrafficCounter.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? com.shilapi.xcertplay.transport.NcmTrafficCounter.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public static /* synthetic */ void received$default(com.shilapi.xcertplay.transport.NcmTrafficCounter ncmTrafficCounter, byte[] bArr, int i, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        ncmTrafficCounter.received(bArr, i, i2);
    }

    public final synchronized void received(byte[] frame, int offset, int length) {
        java.lang.Integer numU8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        this.fromIphone++;
        if (length < 14) {
            return;
        }
        java.lang.Integer numU16 = u16(frame, offset + 12);
        if (numU16 != null) {
            int iIntValue = numU16.intValue();
            java.lang.Integer numValueOf = null;
            if (iIntValue == 2048) {
                this.ipv4++;
                if (length < 34) {
                    return;
                }
                java.lang.Integer numU9 = u8(frame, offset + 14);
                if (numU9 == null) {
                    return;
                }
                int iIntValue2 = (numU9.intValue() & 15) * 4;
                java.lang.Integer numU10 = u8(frame, offset + 23);
                if (numU10 != null && numU10.intValue() == 6) {
                    numValueOf = java.lang.Integer.valueOf(iIntValue2 + 14);
                }
            } else if (iIntValue == 34525) {
                this.ipv6++;
                if (length >= 54 && (numU8 = u8(frame, offset + 20)) != null && numU8.intValue() == 6) {
                    numValueOf = 54;
                }
            }
            if (numValueOf != null) {
                int iIntValue3 = numValueOf.intValue();
                if (iIntValue3 + 13 >= length) {
                    return;
                }
                int i = offset + iIntValue3;
                java.lang.Integer numU11 = u8(frame, i + 13);
                if (numU11 != null) {
                    int iIntValue4 = numU11.intValue();
                    if ((iIntValue4 & 2) != 0 && (iIntValue4 & 16) == 0) {
                        java.lang.Integer numU17 = u16(frame, i + 2);
                        if (numU17 != null) {
                            numU17.intValue();
                            if (this.synsByPort.containsKey(numU17) || this.synsByPort.size() < 8) {
                                java.util.LinkedHashMap<java.lang.Integer, java.lang.Integer> linkedHashMap = this.synsByPort;
                                java.util.LinkedHashMap<java.lang.Integer, java.lang.Integer> linkedHashMap2 = linkedHashMap;
                                java.lang.Integer num = linkedHashMap.get(numU17);
                                linkedHashMap2.put(numU17, java.lang.Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                                this.lastSynNanosByPort.put(numU17, this.nanoTime.invoke());
                            }
                        }
                    }
                }
            }
        }
    }

    public final synchronized boolean fpConnAttemptSince(int i, long j) {
        boolean z;
        java.lang.Long l = this.lastSynNanosByPort.get(java.lang.Integer.valueOf(i));
        z = false;
        if (l != null && l.longValue() - j >= 0) {
            z = true;
        }
        return z;
    }

    public final synchronized void sent() {
        this.toIphone++;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public final synchronized java.lang.String summary(java.lang.Integer airPlayPort) {
        int iIntValue;
        long j;
        long j2;
        long j3;
        java.lang.String str;
        if (airPlayPort != null) {
            try {
                java.lang.Integer num = this.synsByPort.get(java.lang.Integer.valueOf(airPlayPort.intValue()));
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        } else {
            iIntValue = 0;
        }
        java.util.LinkedHashMap<java.lang.Integer, java.lang.Integer> linkedHashMap = this.synsByPort;
        java.util.LinkedHashMap linkedHashMap2 = new java.util.LinkedHashMap();
        for (java.util.Map.Entry<java.lang.Integer, java.lang.Integer> entry : linkedHashMap.entrySet()) {
            int iIntValue2 = entry.getKey().intValue();
            if (airPlayPort == null || iIntValue2 != airPlayPort.intValue()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(linkedHashMap2.entrySet(), ",", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.NcmTrafficCounter$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.NcmTrafficCounter.summary$lambda$3((java.util.Map.Entry) obj);
            }
        }, 30, (java.lang.Object) null);
        j = this.fromIphone;
        j2 = this.ipv6;
        j3 = this.ipv4;
        str = strJoinToString$default;
        if (str.length() == 0) {
            str = "none";
        }
        return "fromIphone=" + j + " ipv6=" + j2 + " ipv4=" + j3 + " tcpConnectToAirPlay=" + iIntValue + " tcpConnectOther=" + ((java.lang.Object) str) + " toIphone=" + this.toIphone;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence summary$lambda$3(java.util.Map.Entry entry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return entry.getKey() + ":" + entry.getValue();
    }

    private final java.lang.Integer u8(byte[] frame, int offset) {
        java.lang.Byte orNull = kotlin.collections.ArraysKt.getOrNull(frame, offset);
        if (orNull != null) {
            return java.lang.Integer.valueOf(orNull.byteValue() & 255);
        }
        return null;
    }

    private final java.lang.Integer u16(byte[] frame, int offset) {
        java.lang.Integer numU8 = u8(frame, offset);
        if (numU8 != null) {
            int iIntValue = numU8.intValue();
            java.lang.Integer numU9 = u8(frame, offset + 1);
            if (numU9 != null) {
                return java.lang.Integer.valueOf(numU9.intValue() | (iIntValue << 8));
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: NcmTrafficCounter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/NcmTrafficCounter$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ETHERNET_HEADER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ETHER_TYPE_OFFSET", "ETHER_TYPE_IPV4", "ETHER_TYPE_IPV6", "IPV6_HEADER", "IPV6_NEXT_HEADER_OFFSET", "IPV4_PROTOCOL_OFFSET", "PROTOCOL_TCP", "TCP_DESTINATION_PORT_OFFSET", "TCP_FLAGS_OFFSET", "TCP_SYN", "TCP_ACK", "MAX_PORTS", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
