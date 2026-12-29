package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: VehicleSpeedNmea.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J)\u0010\b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n\"\u00020\u0001H\u0002¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/PascdEncoder;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "encode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reading", "Lcom/shilapi/xcertplay/transport/VehicleSpeedReading;", "format", "arguments", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PascdEncoder {
    public static final com.shilapi.xcertplay.transport.PascdEncoder INSTANCE = new com.shilapi.xcertplay.transport.PascdEncoder();

    private PascdEncoder() {
    }

    public final java.lang.String encode(com.shilapi.xcertplay.transport.VehicleSpeedReading reading) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reading, "reading");
        java.util.List<com.shilapi.xcertplay.transport.VehicleSpeedSample> samples = reading.getSamples();
        if (samples.isEmpty()) {
            samples = null;
        }
        if (samples == null) {
            return null;
        }
        long elapsedMillis = ((com.shilapi.xcertplay.transport.VehicleSpeedSample) kotlin.collections.CollectionsKt.first(samples)).getElapsedMillis();
        java.lang.StringBuilder sb = new java.lang.StringBuilder("PASCD,");
        sb.append(INSTANCE.format("%.3f", java.lang.Double.valueOf(elapsedMillis / 1000.0d)));
        sb.append(",C,");
        sb.append(reading.getGear().getLetter());
        sb.append(",0,");
        sb.append(samples.size());
        for (com.shilapi.xcertplay.transport.VehicleSpeedSample vehicleSpeedSample : samples) {
            sb.append(',');
            com.shilapi.xcertplay.transport.PascdEncoder pascdEncoder = INSTANCE;
            sb.append(pascdEncoder.format("%.2f", java.lang.Double.valueOf((vehicleSpeedSample.getElapsedMillis() - elapsedMillis) / 1000.0d)));
            sb.append(',');
            sb.append(pascdEncoder.format("%.3f", java.lang.Double.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(vehicleSpeedSample.fpFetchMetersPerSecond(), 0.0d))));
        }
        java.lang.String string = sb.toString();
        int length = string.length();
        int iCharAt = 0;
        for (int i = 0; i < length; i++) {
            iCharAt ^= string.charAt(i);
        }
        return "$" + string + "*" + format("%02X", java.lang.Integer.valueOf(iCharAt)) + "\r\n";
    }

    private final java.lang.String format(java.lang.String format, java.lang.Object... arguments) {
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.util.Locale locale = java.util.Locale.US;
        java.lang.Object[] objArrCopyOf = java.util.Arrays.copyOf(arguments, arguments.length);
        java.lang.String str = java.lang.String.format(locale, format, java.util.Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
