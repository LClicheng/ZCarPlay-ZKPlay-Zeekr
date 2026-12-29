package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2LocationClient.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0004H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u001a\u001a\u00020\u0004H\u0016R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LocationProvider;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "onRequested", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "components", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stop", "latestNmea", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reportingSnapshot", "Lcom/shilapi/xcertplay/transport/LocationReportingSnapshot;", "onReportSent", "sentence", "hasNewFix", "newFixPollMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getNewFixPollMillis", "()Ljava/lang/Long;", "onVehicleSpeed", "metersPerSecond", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "diagnostics", "close", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Iap2LocationProvider extends java.lang.AutoCloseable {
    default java.lang.String diagnostics() {
        return null;
    }

    default java.lang.Long getNewFixPollMillis() {
        return null;
    }

    default boolean hasNewFix() {
        return false;
    }

    java.lang.String latestNmea();

    default void onReportSent(java.lang.String sentence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sentence, "sentence");
    }

    default void onRequested(java.util.Set<java.lang.Integer> components) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(components, "components");
    }

    default void onVehicleSpeed(double metersPerSecond) {
    }

    boolean start();

    void stop();

    /* JADX INFO: compiled from: Iap2LocationClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static void onRequested(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider, java.util.Set<java.lang.Integer> set) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "components");
            com.shilapi.xcertplay.transport.Iap2LocationProvider.super.onRequested(set);
        }

        @java.lang.Deprecated
        public static com.shilapi.xcertplay.transport.LocationReportingSnapshot reportingSnapshot(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider) {
            return com.shilapi.xcertplay.transport.Iap2LocationProvider.super.reportingSnapshot();
        }

        @java.lang.Deprecated
        public static void onReportSent(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "sentence");
            com.shilapi.xcertplay.transport.Iap2LocationProvider.super.onReportSent(str);
        }

        @java.lang.Deprecated
        public static boolean hasNewFix(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider) {
            return com.shilapi.xcertplay.transport.Iap2LocationProvider.super.hasNewFix();
        }

        @java.lang.Deprecated
        public static java.lang.Long getNewFixPollMillis(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider) {
            return com.shilapi.xcertplay.transport.Iap2LocationProvider.super.getNewFixPollMillis();
        }

        @java.lang.Deprecated
        public static void onVehicleSpeed(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider, double d) {
            com.shilapi.xcertplay.transport.Iap2LocationProvider.super.onVehicleSpeed(d);
        }

        @java.lang.Deprecated
        public static java.lang.String diagnostics(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider) {
            return com.shilapi.xcertplay.transport.Iap2LocationProvider.super.diagnostics();
        }

        @java.lang.Deprecated
        public static void close(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider) {
            com.shilapi.xcertplay.transport.Iap2LocationProvider.super.close();
        }
    }

    default com.shilapi.xcertplay.transport.LocationReportingSnapshot reportingSnapshot() {
        return new com.shilapi.xcertplay.transport.LocationReportingSnapshot(false, null, null, false, null, 31, null);
    }

    @Override // java.lang.AutoCloseable
    default void close() {
        stop();
    }
}
