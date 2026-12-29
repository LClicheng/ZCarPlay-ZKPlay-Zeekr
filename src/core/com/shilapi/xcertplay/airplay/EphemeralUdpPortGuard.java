package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayNetworkStack.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\f\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eJ\r\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\u0018\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0013j\b\u0012\u0004\u0012\u00020\u0005`\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/airplay/EphemeralUdpPortGuard;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_BIND_ATTEMPTS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lock", "activeSockets", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Ljava/net/DatagramSocket;", "Lkotlin/collections/ArrayList;", "openExclusive", "openCandidate", "Lkotlin/Function0;", "clearForTests", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clearForTests$shared", "collectActivePortsLocked", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EphemeralUdpPortGuard {
    private static final int MAX_BIND_ATTEMPTS = 32;
    public static final com.shilapi.xcertplay.airplay.EphemeralUdpPortGuard INSTANCE = new com.shilapi.xcertplay.airplay.EphemeralUdpPortGuard();
    private static final java.lang.Object lock = new java.lang.Object();
    private static final java.util.ArrayList<java.lang.ref.WeakReference<java.net.DatagramSocket>> activeSockets = new java.util.ArrayList<>();

    private EphemeralUdpPortGuard() {
    }

    public final java.net.DatagramSocket fpEnterExclusive(kotlin.jvm.functions.Function0<? extends java.net.DatagramSocket> function0) {
        java.net.DatagramSocket datagramSocket;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "openCandidate");
        synchronized (lock) {
            java.util.HashSet<java.lang.Integer> hashSetFpCollectLivePortsLocked = INSTANCE.fpCollectLivePortsLocked();
            java.util.ArrayList<java.net.DatagramSocket> arrayList = new java.util.ArrayList();
            for (int i = 1; i < 33; i++) {
                try {
                    datagramSocket = (java.net.DatagramSocket) function0.invoke();
                    int localPort = datagramSocket.getLocalPort();
                    if (localPort <= 0 || hashSetFpCollectLivePortsLocked.contains(java.lang.Integer.valueOf(localPort))) {
                        arrayList.add(datagramSocket);
                    } else {
                        activeSockets.add(new java.lang.ref.WeakReference<>(datagramSocket));
                        for (java.net.DatagramSocket datagramSocket2 : arrayList) {
                            try {
                                kotlin.Result.Companion companion = kotlin.Result.Companion;
                                datagramSocket2.close();
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } catch (java.lang.Throwable th) {
                                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                            }
                        }
                    }
                } catch (java.lang.Throwable th2) {
                    for (java.net.DatagramSocket datagramSocket3 : arrayList) {
                        try {
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            datagramSocket3.close();
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th3) {
                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                        }
                    }
                    throw th2;
                }
            }
            throw new java.io.IOException("Unable to allocate unique ephemeral UDP port after 32 attempts (inUse=" + hashSetFpCollectLivePortsLocked.size() + ")");
        }
        return datagramSocket;
    }

    public final void clearForTests$shared() {
        synchronized (lock) {
            activeSockets.clear();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final java.util.HashSet<java.lang.Integer> fpCollectLivePortsLocked() {
        java.lang.Object obj;
        java.util.ArrayList<java.lang.ref.WeakReference<java.net.DatagramSocket>> arrayList = activeSockets;
        java.util.HashSet<java.lang.Integer> hashSet = new java.util.HashSet<>(arrayList.size());
        java.util.Iterator<java.lang.ref.WeakReference<java.net.DatagramSocket>> it = arrayList.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            java.net.DatagramSocket datagramSocket = it.next().get();
            if (datagramSocket == null || datagramSocket.isClosed()) {
                it.remove();
            } else {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.airplay.EphemeralUdpPortGuard ephemeralUdpPortGuard = this;
                    obj = kotlin.Result.constructor-impl(java.lang.Integer.valueOf(datagramSocket.getLocalPort()));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = -1;
                }
                int iIntValue = ((java.lang.Number) obj).intValue();
                if (iIntValue > 0) {
                    hashSet.add(java.lang.Integer.valueOf(iIntValue));
                }
            }
        }
        return hashSet;
    }
}
