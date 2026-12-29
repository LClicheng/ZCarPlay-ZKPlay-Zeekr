package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: VehicleSpeedNmea.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u000f\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/transport/VehicleSpeedSource;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stop", "drain", "Lcom/shilapi/xcertplay/transport/VehicleSpeedReading;", "status", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "latest", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "()Ljava/lang/Double;", "pendingSampleCount", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VehicleSpeedSource {
    com.shilapi.xcertplay.transport.VehicleSpeedReading drain();

    default java.lang.Double latest() {
        return null;
    }

    default int pendingSampleCount() {
        return 0;
    }

    void start();

    default java.lang.String status() {
        return null;
    }

    void stop();

    /* JADX INFO: compiled from: VehicleSpeedNmea.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static java.lang.String status(com.shilapi.xcertplay.transport.VehicleSpeedSource vehicleSpeedSource) {
            return com.shilapi.xcertplay.transport.VehicleSpeedSource.super.status();
        }

        @java.lang.Deprecated
        public static java.lang.Double latest(com.shilapi.xcertplay.transport.VehicleSpeedSource vehicleSpeedSource) {
            return com.shilapi.xcertplay.transport.VehicleSpeedSource.super.latest();
        }

        @java.lang.Deprecated
        public static int pendingSampleCount(com.shilapi.xcertplay.transport.VehicleSpeedSource vehicleSpeedSource) {
            return com.shilapi.xcertplay.transport.VehicleSpeedSource.super.pendingSampleCount();
        }
    }
}
