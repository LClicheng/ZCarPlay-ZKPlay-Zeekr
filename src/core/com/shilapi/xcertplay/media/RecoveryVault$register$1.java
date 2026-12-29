package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: RecoveryVault.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class RecoveryVault$register$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<org.json.JSONObject, org.json.JSONObject> {
    RecoveryVault$register$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.media.RecoveryVault.class, "post", "post(Lorg/json/JSONObject;)Lorg/json/JSONObject;", 0);
    }

    public final org.json.JSONObject invoke(org.json.JSONObject jSONObject) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "p0");
        return ((com.shilapi.xcertplay.media.RecoveryVault) this.receiver).post(jSONObject);
    }
}
