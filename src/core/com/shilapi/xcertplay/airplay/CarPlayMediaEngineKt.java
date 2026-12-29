package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayMediaEngine.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000\u001a\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0000\u001a\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0000\u001a\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0000\u001a\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010\u0012\u001a \u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0016H\u0002¨\u0006\u0017"}, d2 = {"currentScreenListener", "Lcom/shilapi/xcertplay/airplay/ScreenStream$Listener;", "type", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sink", "Lcom/shilapi/xcertplay/airplay/MediaSink;", "isCurrent", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "unsignedPlistDecimal", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "unsignedPlistInteger", "unsignedPlistBigInteger", "Ljava/math/BigInteger;", "exactSignedPlistLong", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/Object;)Ljava/lang/Long;", "parseRequestedAnchor", "Lcom/shilapi/xcertplay/airplay/BufferedAudioStream$RequestedAnchor;", "body", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CarPlayMediaEngineKt {
    public static final com.shilapi.xcertplay.airplay.ScreenStream.Listener fpActiveSurfaceSink(final int i, final com.shilapi.xcertplay.airplay.MediaSink mediaSink, final kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediaSink, "sink");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "isCurrent");
        return new com.shilapi.xcertplay.airplay.ScreenStream.Listener() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt$currentScreenListener$1
            @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
            public void onClosed(java.lang.Throwable th) {
                super.onClosed(th);
            }

            @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
            public void onCodec(com.shilapi.xcertplay.airplay.VideoCodec codec) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
                if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
                    mediaSink.onVideoCodec(i, codec);
                }
            }

            @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
            public void onConfig(byte[] codecData) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codecData, "codecData");
                if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
                    mediaSink.onVideoConfig(i, codecData);
                }
            }

            @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
            public void onFrame(byte[] naluBytes) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
                if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
                    mediaSink.onVideoFrame(i, naluBytes);
                }
            }

            @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
            public void onFrame(byte[] naluBytes, long senderNanos, long arrivalNanos) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
                if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
                    mediaSink.onVideoFrame(i, naluBytes, senderNanos, arrivalNanos);
                }
            }
        };
    }

    public static final java.lang.String fpOpUnsignedPlistDecimal(java.lang.Object obj) {
        if (obj instanceof java.lang.Long) {
            return com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt$$ExternalSyntheticBackport0.m(((java.lang.Number) obj).longValue(), 10);
        }
        if (obj instanceof java.lang.Integer) {
            return com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt$$ExternalSyntheticBackport0.m(((java.lang.Number) obj).intValue(), 10);
        }
        if (obj instanceof java.lang.Short) {
            return java.lang.String.valueOf(((java.lang.Number) obj).shortValue() & 65535);
        }
        if (obj instanceof java.lang.Byte) {
            return java.lang.String.valueOf(((java.lang.Number) obj).byteValue() & 255);
        }
        if (obj instanceof java.math.BigInteger) {
            java.math.BigInteger bigInteger = (java.math.BigInteger) obj;
            if (bigInteger.signum() >= 0) {
                return bigInteger.toString();
            }
            return null;
        }
        java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
        if (number != null) {
            return com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt$$ExternalSyntheticBackport0.m(number.longValue(), 10);
        }
        return null;
    }

    public static final java.lang.Object fpOpUnsignedPlistInteger(java.lang.Object obj) {
        if (obj instanceof java.lang.Long) {
            java.lang.Number number = (java.lang.Number) obj;
            return number.longValue() < 0 ? new java.math.BigInteger(com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt$$ExternalSyntheticBackport0.m(number.longValue(), 10)) : obj;
        }
        if (obj instanceof java.lang.Integer) {
            java.lang.Number number2 = (java.lang.Number) obj;
            return number2.intValue() < 0 ? new java.math.BigInteger(com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt$$ExternalSyntheticBackport0.m(number2.intValue(), 10)) : obj;
        }
        if (obj == null) {
            return 0L;
        }
        return obj;
    }

    public static final java.math.BigInteger fpOpUnsignedPlistBigInteger(java.lang.Object obj) {
        if (obj instanceof java.math.BigInteger) {
            java.math.BigInteger bigInteger = (java.math.BigInteger) obj;
            if (bigInteger.signum() < 0 || bigInteger.bitLength() > 64) {
                obj = null;
            }
            return (java.math.BigInteger) obj;
        }
        if (obj instanceof java.lang.Long) {
            java.lang.Number number = (java.lang.Number) obj;
            return number.longValue() >= 0 ? java.math.BigInteger.valueOf(number.longValue()) : new java.math.BigInteger(com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt$$ExternalSyntheticBackport0.m(number.longValue(), 10));
        }
        if (obj instanceof java.lang.Integer) {
            return java.math.BigInteger.valueOf(((long) ((java.lang.Number) obj).intValue()) & 4294967295L);
        }
        if (obj instanceof java.lang.Short) {
            return java.math.BigInteger.valueOf(((long) ((java.lang.Number) obj).shortValue()) & 65535);
        }
        if (obj instanceof java.lang.Byte) {
            return java.math.BigInteger.valueOf(((long) ((java.lang.Number) obj).byteValue()) & 255);
        }
        return null;
    }

    private static final java.lang.Long fpOpExactSignedPlistLong(java.lang.Object obj) {
        java.lang.Object obj2;
        if ((obj instanceof java.lang.Byte) || (obj instanceof java.lang.Short) || (obj instanceof java.lang.Integer) || (obj instanceof java.lang.Long)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
            return java.lang.Long.valueOf(((java.lang.Number) obj).longValue());
        }
        if (!(obj instanceof java.math.BigInteger)) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(java.lang.Long.valueOf(((java.math.BigInteger) obj).longValueExact()));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return (java.lang.Long) (kotlin.Result.isFailure-impl(obj2) ? null : obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor fpDecodeRequestedAnchor(java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        java.math.BigInteger bigIntegerFpOpUnsignedPlistBigInteger;
        java.lang.Long lFpOpExactSignedPlistLong = fpOpExactSignedPlistLong(map.get("networkTimeSecs"));
        if (lFpOpExactSignedPlistLong == null) {
            return null;
        }
        long jLongValue = lFpOpExactSignedPlistLong.longValue();
        if (map.containsKey("networkTimeFrac")) {
            bigIntegerFpOpUnsignedPlistBigInteger = fpOpUnsignedPlistBigInteger(map.get("networkTimeFrac"));
            if (bigIntegerFpOpUnsignedPlistBigInteger == null) {
                return null;
            }
        } else {
            bigIntegerFpOpUnsignedPlistBigInteger = java.math.BigInteger.ZERO;
        }
        java.math.BigInteger bigInteger = bigIntegerFpOpUnsignedPlistBigInteger;
        kotlin.jvm.internal.Intrinsics.checkNotNull(bigInteger);
        java.lang.Object obj = map.get("networkTimeTimelineID");
        java.lang.Object objFpOpUnsignedPlistInteger = obj != null ? fpOpUnsignedPlistInteger(obj) : null;
        java.lang.Object obj2 = map.get("networkTimeFlags");
        return new com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor(jLongValue, bigInteger, objFpOpUnsignedPlistInteger, obj2 != null ? fpOpUnsignedPlistInteger(obj2) : null);
    }
}
