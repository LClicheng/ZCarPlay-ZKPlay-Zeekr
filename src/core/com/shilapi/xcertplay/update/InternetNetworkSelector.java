package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: InternetNetworkSelector.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/update/InternetNetworkSelector;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "select", "Landroid/net/Network;", "connectivity", "Landroid/net/ConnectivityManager;", "isValidatedInternet", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "capabilities", "Landroid/net/NetworkCapabilities;", "hasInternet", "validated", "isValidatedInternet$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InternetNetworkSelector {
    public static final com.shilapi.xcertplay.update.InternetNetworkSelector INSTANCE = new com.shilapi.xcertplay.update.InternetNetworkSelector();

    public final boolean isValidatedInternet$common(boolean hasInternet, boolean validated) {
        return hasInternet && validated;
    }

    private InternetNetworkSelector() {
    }

    public final android.net.Network select(android.net.ConnectivityManager connectivity) {
        java.lang.Object next;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectivity, "connectivity");
        android.net.Network activeNetwork = connectivity.getActiveNetwork();
        java.util.List listCreateListBuilder = kotlin.collections.CollectionsKt.createListBuilder();
        if (activeNetwork != null) {
            listCreateListBuilder.add(activeNetwork);
        }
        android.net.Network[] allNetworks = connectivity.getAllNetworks();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
        for (android.net.Network network : allNetworks) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(network, activeNetwork)) {
                listCreateListBuilder.add(network);
            }
        }
        java.util.Iterator it = kotlin.collections.CollectionsKt.build(listCreateListBuilder).iterator();
        while (it.hasNext()) {
            next = it.next();
            android.net.NetworkCapabilities networkCapabilities = connectivity.getNetworkCapabilities((android.net.Network) next);
            if (networkCapabilities != null && INSTANCE.fpVerifyValidatedInternet(networkCapabilities)) {
                return (android.net.Network) next;
            }
        }
        next = null;
        return (android.net.Network) next;
    }

    public final boolean fpVerifyValidatedInternet(android.net.NetworkCapabilities networkCapabilities) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkCapabilities, "capabilities");
        return isValidatedInternet$common(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16));
    }
}
