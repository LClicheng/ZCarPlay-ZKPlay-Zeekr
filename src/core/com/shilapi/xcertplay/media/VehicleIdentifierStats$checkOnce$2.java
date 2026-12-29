package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: VehicleIdentifierStats.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class VehicleIdentifierStats$checkOnce$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<android.content.Context, kotlin.Pair<? extends org.json.JSONObject, ? extends org.json.JSONObject>> {
    VehicleIdentifierStats$checkOnce$2(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.media.VehicleIdentifierStats.class, "sample", "sample(Landroid/content/Context;)Lkotlin/Pair;", 0);
    }

    public final kotlin.Pair<org.json.JSONObject, org.json.JSONObject> invoke(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "p0");
        return ((com.shilapi.xcertplay.media.VehicleIdentifierStats) this.receiver).sample(context);
    }
}
