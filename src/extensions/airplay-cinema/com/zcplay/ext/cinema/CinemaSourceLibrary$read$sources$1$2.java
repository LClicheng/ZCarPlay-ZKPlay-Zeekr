package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: CinemaSourceLibrary.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CinemaSourceLibrary$read$sources$1$2 extends FunctionReferenceImpl implements Function1<JSONObject, CinemaChannel> {
    CinemaSourceLibrary$read$sources$1$2(Object obj) {
        super(1, obj, CinemaSourceLibrary.class, "decodeChannel", "decodeChannel(Lorg/json/JSONObject;)Lcom/zcplay/ext/cinema/CinemaChannel;", 0);
    }

    public final CinemaChannel invoke(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "p0");
        return ((CinemaSourceLibrary) this.receiver).decodeChannel(jSONObject);
    }
}
