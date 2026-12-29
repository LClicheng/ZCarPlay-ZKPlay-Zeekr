package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class BlindSpotSignalMonitor$initPilotObserverOnWorker$ref$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    BlindSpotSignalMonitor$initPilotObserverOnWorker$ref$1(Object obj) {
        super(1, obj, BlindSpotSignalMonitor.class, "log", "log(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "p0");
        ((BlindSpotSignalMonitor) this.receiver).log(str);
    }
}
