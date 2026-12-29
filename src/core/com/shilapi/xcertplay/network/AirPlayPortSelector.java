package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: AirPlayPortSelector.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\u0012J`\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001028\b\u0002\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00130\u0012J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J\u0018\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J2\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0018\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010 \u001a\u00020!H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/network/AirPlayPortSelector;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "FALLBACK_PORTS", "Lkotlin/ranges/IntRange;", "getFALLBACK_PORTS", "()Lkotlin/ranges/IntRange;", "bindAll", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/net/ServerSocket;", "addresses", "Ljava/net/InetAddress;", "preferredPort", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fallbackPorts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onFallback", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bind", "address", "Lkotlin/ParameterName;", "name", "busyPort", "boundPort", "tryBind", "port", "bindPort", "reportFallback", "server", "closeAfterFailure", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayPortSelector {
    public static final com.shilapi.xcertplay.network.AirPlayPortSelector INSTANCE = new com.shilapi.xcertplay.network.AirPlayPortSelector();
    private static final kotlin.ranges.IntRange FALLBACK_PORTS = new kotlin.ranges.IntRange(7001, 7010);

    private AirPlayPortSelector() {
    }

    public final kotlin.ranges.IntRange fpFetchPorts() {
        return FALLBACK_PORTS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ java.util.List bindAll$default(com.shilapi.xcertplay.network.AirPlayPortSelector airPlayPortSelector, java.util.List list, int i, java.lang.Iterable iterable, kotlin.jvm.functions.Function2 function2, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            iterable = (java.lang.Iterable) FALLBACK_PORTS;
        }
        if ((i2 & 8) != 0) {
            function2 = new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.network.AirPlayPortSelector$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj2, java.lang.Object obj3) {
                    return com.shilapi.xcertplay.network.AirPlayPortSelector.bindAll$lambda$0(((java.lang.Integer) obj2).intValue(), ((java.lang.Integer) obj3).intValue());
                }
            };
        }
        return airPlayPortSelector.fpWireEvery(list, i, iterable, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit bindAll$lambda$0(int i, int i2) {
        return kotlin.Unit.INSTANCE;
    }

    public final java.util.List<java.net.ServerSocket> fpWireEvery(java.util.List<? extends java.net.InetAddress> list, int i, java.lang.Iterable<java.lang.Integer> iterable, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> function2) throws java.net.BindException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "addresses");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "fallbackPorts");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onFallback");
        if (list.isEmpty()) {
            throw new java.lang.IllegalArgumentException("At least one listener address is required".toString());
        }
        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(java.lang.Integer.valueOf(i));
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Integer num : iterable) {
            if (num.intValue() != i) {
                arrayList.add(num);
            }
        }
        java.util.List listPlus = kotlin.collections.CollectionsKt.plus(listListOf, arrayList);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(4);
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList2.add(0);
        }
        java.util.Iterator it = kotlin.collections.CollectionsKt.plus(listPlus, arrayList2).iterator();
        while (it.hasNext()) {
            int iIntValue = ((java.lang.Number) it.next()).intValue();
            java.util.ArrayList arrayList3 = new java.util.ArrayList();
            try {
                for (java.net.InetAddress inetAddress : kotlin.collections.CollectionsKt.distinct(list)) {
                    java.net.ServerSocket serverSocket = (java.net.ServerSocket) kotlin.collections.CollectionsKt.firstOrNull(arrayList3);
                    arrayList3.add(fpWireEp(inetAddress, serverSocket != null ? serverSocket.getLocalPort() : iIntValue));
                }
                try {
                    int localPort = ((java.net.ServerSocket) kotlin.collections.CollectionsKt.first(arrayList3)).getLocalPort();
                    if (i != 0 && localPort != i) {
                        function2.invoke(java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(localPort));
                    }
                    return arrayList3;
                } catch (java.lang.Throwable th) {
                    java.util.Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        INSTANCE.fpShutAfterFailure((java.net.ServerSocket) it2.next(), th);
                    }
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                java.util.Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    INSTANCE.fpShutAfterFailure((java.net.ServerSocket) it3.next(), th2);
                }
                if (!(th2 instanceof java.net.BindException)) {
                    throw th2;
                }
            }
        }
        throw new java.net.BindException("No common AirPlay port available for the selected interface addresses");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ java.net.ServerSocket bind$default(com.shilapi.xcertplay.network.AirPlayPortSelector airPlayPortSelector, java.net.InetAddress inetAddress, int i, java.lang.Iterable iterable, kotlin.jvm.functions.Function2 function2, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            iterable = (java.lang.Iterable) FALLBACK_PORTS;
        }
        if ((i2 & 8) != 0) {
            function2 = new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.network.AirPlayPortSelector$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2, java.lang.Object obj3) {
                    return com.shilapi.xcertplay.network.AirPlayPortSelector.bind$lambda$6(((java.lang.Integer) obj2).intValue(), ((java.lang.Integer) obj3).intValue());
                }
            };
        }
        return airPlayPortSelector.bind(inetAddress, i, iterable, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit bind$lambda$6(int i, int i2) {
        return kotlin.Unit.INSTANCE;
    }

    public final java.net.ServerSocket bind(java.net.InetAddress address, int preferredPort, java.lang.Iterable<java.lang.Integer> fallbackPorts, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> onFallback) {
        java.net.ServerSocket serverSocketFpAttemptWire;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fallbackPorts, "fallbackPorts");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onFallback, "onFallback");
        java.net.ServerSocket serverSocketFpAttemptWire2 = fpAttemptWire(address, preferredPort);
        if (serverSocketFpAttemptWire2 != null) {
            return serverSocketFpAttemptWire2;
        }
        java.util.Iterator<java.lang.Integer> it = fallbackPorts.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue != preferredPort && (serverSocketFpAttemptWire = fpAttemptWire(address, iIntValue)) != null) {
                return INSTANCE.fpDigestDegrade(serverSocketFpAttemptWire, preferredPort, onFallback);
            }
        }
        return fpDigestDegrade(fpWireEp(address, 0), preferredPort, onFallback);
    }

    private final java.net.ServerSocket fpAttemptWire(java.net.InetAddress inetAddress, int i) {
        try {
            return fpWireEp(inetAddress, i);
        } catch (java.net.BindException unused) {
            return null;
        }
    }

    private final java.net.ServerSocket fpWireEp(java.net.InetAddress inetAddress, int i) {
        java.net.ServerSocket serverSocket = new java.net.ServerSocket();
        try {
            serverSocket.bind(new java.net.InetSocketAddress(inetAddress, i));
            return serverSocket;
        } catch (java.lang.Throwable th) {
            fpShutAfterFailure(serverSocket, th);
            throw th;
        }
    }

    private final java.net.ServerSocket fpDigestDegrade(java.net.ServerSocket serverSocket, int i, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> function2) {
        try {
            function2.invoke(java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(serverSocket.getLocalPort()));
            return serverSocket;
        } catch (java.lang.Throwable th) {
            fpShutAfterFailure(serverSocket, th);
            throw th;
        }
    }

    private final void fpShutAfterFailure(java.net.ServerSocket serverSocket, java.lang.Throwable th) {
        try {
            serverSocket.close();
        } catch (java.lang.Throwable th2) {
            kotlin.ExceptionsKt.addSuppressed(th, th2);
        }
    }
}
