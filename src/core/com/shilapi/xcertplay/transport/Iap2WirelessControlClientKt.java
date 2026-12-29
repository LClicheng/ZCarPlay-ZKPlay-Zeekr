package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0000¨\u0006\t"}, d2 = {"sendStartSession", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "endpoint", "Lcom/shilapi/xcertplay/transport/Iap2WirelessCarPlayEndpoint;", "send", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "onSent", "Lcom/shilapi/xcertplay/transport/Iap2StartSessionSent;", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class Iap2WirelessControlClientKt {
    public static final void fpTransmitLaunchSess(com.shilapi.xcertplay.transport.Iap2WirelessCarPlayEndpoint iap2WirelessCarPlayEndpoint, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.Iap2StartSessionSent, kotlin.Unit> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WirelessCarPlayEndpoint, "endpoint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "send");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onSent");
        function1.invoke(com.shilapi.xcertplay.transport.Iap2WirelessControlClient.INSTANCE.fpAutoStreamLaunchSess(iap2WirelessCarPlayEndpoint));
        function2.invoke(new com.shilapi.xcertplay.transport.Iap2StartSessionSent(java.lang.System.nanoTime()));
    }
}
