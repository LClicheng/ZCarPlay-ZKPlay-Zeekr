package com.zcplay.ext.cinema;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaStageActivityDelegate.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CinemaStageActivityDelegate$sources$2$1 extends FunctionReferenceImpl implements Function2<CinemaChannel, List<? extends CinemaChannel>, Boolean> {
    CinemaStageActivityDelegate$sources$2$1(Object obj) {
        super(2, obj, CinemaSessionController.class, "playNetworkChannel", "playNetworkChannel(Lcom/zcplay/ext/cinema/CinemaChannel;Ljava/util/List;)Z", 0);
    }

    public final Boolean invoke(CinemaChannel cinemaChannel, List<CinemaChannel> list) {
        Intrinsics.checkNotNullParameter(cinemaChannel, "p0");
        Intrinsics.checkNotNullParameter(list, "p1");
        return Boolean.valueOf(((CinemaSessionController) this.receiver).playNetworkChannel(cinemaChannel, list));
    }
}
