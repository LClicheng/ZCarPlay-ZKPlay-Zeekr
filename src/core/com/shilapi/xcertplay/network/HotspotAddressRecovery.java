package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotAddressRecovery.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001Bc\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u0005J\b\u0010\u0017\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotAddressRecovery;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sample", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/net/InetAddress;", com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.network.WifiScanPauseMain.PAUSE, "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nowMillis", "log", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "awaitCandidates", "initial", "preferredFamily", "timeoutMillis", "nextFamily", "published", "checkActive", "scopedLinkLocal", "address", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotAddressRecovery {
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> cancelled;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nowMillis;
    private final kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> pause;
    private final kotlin.jvm.functions.Function0<java.util.List<java.net.InetAddress>> sample;

    /* JADX WARN: Multi-variable type inference failed */
    public HotspotAddressRecovery(kotlin.jvm.functions.Function0<? extends java.util.List<? extends java.net.InetAddress>> function0, kotlin.jvm.functions.Function0<java.lang.Boolean> function1, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> function2, kotlin.jvm.functions.Function0<java.lang.Long> function3, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "sample");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, com.shilapi.xcertplay.network.WifiScanPauseMain.PAUSE);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "nowMillis");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function4, "log");
        this.sample = function0;
        this.cancelled = function1;
        this.pause = function2;
        this.nowMillis = function3;
        this.log = function4;
    }

    public /* synthetic */ HotspotAddressRecovery(kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, kotlin.jvm.functions.Function1 function2, kotlin.jvm.functions.Function0 function3, kotlin.jvm.functions.Function1 function4, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, function2, (i & 8) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.HotspotAddressRecovery$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Long.valueOf(com.shilapi.xcertplay.network.HotspotAddressRecovery._init_$lambda$0());
            }
        } : function3, (i & 16) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.HotspotAddressRecovery$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.HotspotAddressRecovery._init_$lambda$1((java.lang.String) obj);
            }
        } : function4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$0() {
        return java.lang.System.nanoTime() / ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$1(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public static /* synthetic */ java.util.List awaitCandidates$default(com.shilapi.xcertplay.network.HotspotAddressRecovery hotspotAddressRecovery, java.util.List list, java.lang.String str, long j, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            j = 15000;
        }
        return hotspotAddressRecovery.fpOpAwaitCandidates(list, str, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List<? extends java.net.InetAddress>] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List<java.net.InetAddress>] */
    /* JADX WARN: Type inference failed for: r13v2 */
    public final java.util.List<java.net.InetAddress> fpOpAwaitCandidates(java.util.List<? extends java.net.InetAddress> list, java.lang.String str, long j) throws java.io.InterruptedIOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter((java.lang.Object) list, "initial");
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        long jLongValue = ((java.lang.Number) this.nowMillis.invoke()).longValue();
        long j2 = jLongValue + j;
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6)) {
            java.lang.Iterable iterable = (java.lang.Iterable) list;
            if ((iterable instanceof java.util.Collection) && ((java.util.Collection) iterable).isEmpty()) {
                this.log.invoke("wireless address waiting preference=IPv6 timeoutMs=" + j);
                break;
            }
            java.util.Iterator it = iterable.iterator();
            do {
                if (!it.hasNext()) {
                    this.log.invoke("wireless address waiting preference=IPv6 timeoutMs=" + j);
                    break;
                }
            } while (!fpScopedLinkNative((java.net.InetAddress) it.next()));
        }
        while (true) {
            fpAuditLive();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(str, com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6)) {
                return list;
            }
            java.lang.Iterable iterable2 = (java.lang.Iterable) list;
            if (!(iterable2 instanceof java.util.Collection) || !((java.util.Collection) iterable2).isEmpty()) {
                java.util.Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    if (fpScopedLinkNative((java.net.InetAddress) it2.next())) {
                        this.log.invoke("wireless address preference=IPv6 ready elapsedMs=" + (((java.lang.Number) this.nowMillis.invoke()).longValue() - jLongValue));
                        java.util.ArrayList arrayList = new java.util.ArrayList();
                        for (java.lang.Object obj : iterable2) {
                            java.net.InetAddress inetAddress = (java.net.InetAddress) obj;
                            if (!(inetAddress instanceof java.net.Inet6Address) || !((java.net.Inet6Address) inetAddress).isLinkLocalAddress() || fpScopedLinkNative(inetAddress)) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                }
            }
            long jLongValue2 = j2 - ((java.lang.Number) this.nowMillis.invoke()).longValue();
            if (jLongValue2 <= 0) {
                this.log.invoke("wireless address preference=IPv6 unavailable elapsedMs=" + (((java.lang.Number) this.nowMillis.invoke()).longValue() - jLongValue) + "; using available family");
                return list;
            }
            this.pause.invoke(java.lang.Long.valueOf(java.lang.Math.min(250L, jLongValue2)));
            fpAuditLive();
            list = (java.util.List) this.sample.invoke();
            fpAuditLive();
        }
    }

    public final java.lang.String fpUpcomingFamily(java.net.InetAddress inetAddress) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "published");
        if (((java.lang.Boolean) this.cancelled.invoke()).booleanValue()) {
            return null;
        }
        java.lang.Iterable iterable = (java.lang.Iterable) this.sample.invoke();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : iterable) {
            java.net.InetAddress inetAddress2 = (java.net.InetAddress) obj;
            if (!(inetAddress2 instanceof java.net.Inet6Address) || fpScopedLinkNative(inetAddress2)) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (((java.lang.Boolean) this.cancelled.invoke()).booleanValue() || com.shilapi.xcertplay.network.HotspotAddressPolicy.INSTANCE.fpOpAlternateFamilyCandidate(arrayList2, inetAddress) == null) {
            return null;
        }
        return com.shilapi.xcertplay.network.HotspotAddressPolicy.INSTANCE.fpOpFlipFamily(inetAddress instanceof java.net.Inet6Address ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6 : com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4);
    }

    private final void fpAuditLive() throws java.io.InterruptedIOException {
        if (((java.lang.Boolean) this.cancelled.invoke()).booleanValue()) {
            throw new java.io.InterruptedIOException("Hotspot address recovery cancelled");
        }
    }

    private final boolean fpScopedLinkNative(java.net.InetAddress inetAddress) {
        if (!(inetAddress instanceof java.net.Inet6Address)) {
            return false;
        }
        java.net.Inet6Address inet6Address = (java.net.Inet6Address) inetAddress;
        return inet6Address.isLinkLocalAddress() && inet6Address.getScopeId() != 0;
    }
}
