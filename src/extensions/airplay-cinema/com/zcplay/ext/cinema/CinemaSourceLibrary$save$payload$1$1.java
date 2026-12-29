package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: CinemaSourceLibrary.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CinemaSourceLibrary$save$payload$1$1 extends FunctionReferenceImpl implements Function1<CinemaChannel, JSONObject> {
    CinemaSourceLibrary$save$payload$1$1(Object obj) {
        super(1, obj, CinemaSourceLibrary.class, "encodeChannel", "encodeChannel(Lcom/zcplay/ext/cinema/CinemaChannel;)Lorg/json/JSONObject;", 0);
    }

    public final JSONObject invoke(CinemaChannel cinemaChannel) {
        Intrinsics.checkNotNullParameter(cinemaChannel, "p0");
        return ((CinemaSourceLibrary) this.receiver).encodeChannel(cinemaChannel);
    }
}
