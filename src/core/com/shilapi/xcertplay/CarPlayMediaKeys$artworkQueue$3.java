package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayMediaKeys.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayMediaKeys$artworkQueue$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<byte[], com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork> {
    CarPlayMediaKeys$artworkQueue$3(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.CarPlayMediaKeys.class, "decodeDecodedArtwork", "decodeDecodedArtwork([B)Lcom/shilapi/xcertplay/CarPlayMediaKeys$DecodedArtwork;", 0);
    }

    public final com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork invoke(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "p0");
        return ((com.shilapi.xcertplay.CarPlayMediaKeys) this.receiver).decodeDecodedArtwork(bArr);
    }
}
