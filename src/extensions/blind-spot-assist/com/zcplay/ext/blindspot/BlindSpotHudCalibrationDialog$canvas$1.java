package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotHudCalibrationDialog.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class BlindSpotHudCalibrationDialog$canvas$1 extends FunctionReferenceImpl implements Function1<BlindSpotViewportRect, Unit> {
    BlindSpotHudCalibrationDialog$canvas$1(Object obj) {
        super(1, obj, BlindSpotHudCalibrationDialog.class, "update", "update(Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((BlindSpotViewportRect) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(BlindSpotViewportRect blindSpotViewportRect) {
        Intrinsics.checkNotNullParameter(blindSpotViewportRect, "p0");
        ((BlindSpotHudCalibrationDialog) this.receiver).update(blindSpotViewportRect);
    }
}
