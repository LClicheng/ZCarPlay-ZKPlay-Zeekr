package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayMediaKeys.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayMediaKeys$artworkQueue$4 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function3<java.lang.Object, java.lang.Integer, com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork, kotlin.Unit> {
    CarPlayMediaKeys$artworkQueue$4(java.lang.Object obj) {
        super(3, obj, com.shilapi.xcertplay.CarPlayMediaKeys.class, "onArtworkDecoded", "onArtworkDecoded(Ljava/lang/Object;ILcom/shilapi/xcertplay/CarPlayMediaKeys$DecodedArtwork;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        invoke(obj, ((java.lang.Number) obj2).intValue(), (com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork) obj3);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.lang.Object obj, int i, com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork decodedArtwork) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "p0");
        ((com.shilapi.xcertplay.CarPlayMediaKeys) this.receiver).onArtworkDecoded(obj, i, decodedArtwork);
    }
}
