package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: VideoInCar.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0004J\b\u0010\u0013\u001a\u00020\rH\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/airplay/VideoPlaybackAvailability;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "send", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function1;)V", "desired", "Ljava/lang/Boolean;", "featureEnabled", "eventReady", "lastSent", "setDesired", "Lcom/shilapi/xcertplay/airplay/VideoPlaybackDelivery;", "allowed", "setFeatureEnabled", "enabled", "setEventReady", "ready", "flush", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoPlaybackAvailability {
    private java.lang.Boolean desired;
    private boolean eventReady;
    private boolean featureEnabled;
    private java.lang.Boolean lastSent;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, java.lang.Boolean> send;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoPlaybackAvailability(kotlin.jvm.functions.Function1<? super java.lang.Boolean, java.lang.Boolean> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "send");
        this.send = function1;
    }

    public final synchronized com.shilapi.xcertplay.airplay.VideoPlaybackDelivery fpAssignDesired(boolean z) {
        this.desired = java.lang.Boolean.valueOf(z);
        return flush();
    }

    public final synchronized com.shilapi.xcertplay.airplay.VideoPlaybackDelivery setFeatureEnabled(boolean enabled) {
        if (this.featureEnabled != enabled) {
            this.featureEnabled = enabled;
            if (!enabled) {
                this.lastSent = null;
            }
        }
        return flush();
    }

    public final synchronized com.shilapi.xcertplay.airplay.VideoPlaybackDelivery fpAssignEvtPrimed(boolean z) {
        if (this.eventReady != z) {
            this.eventReady = z;
            if (!z) {
                this.lastSent = null;
            }
        }
        return flush();
    }

    private final com.shilapi.xcertplay.airplay.VideoPlaybackDelivery flush() {
        java.lang.Boolean bool = this.desired;
        if (bool == null) {
            return com.shilapi.xcertplay.airplay.VideoPlaybackDelivery.QUEUED;
        }
        bool.booleanValue();
        if (!this.featureEnabled || !this.eventReady) {
            return com.shilapi.xcertplay.airplay.VideoPlaybackDelivery.QUEUED;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastSent, bool)) {
            return com.shilapi.xcertplay.airplay.VideoPlaybackDelivery.UNCHANGED;
        }
        if (((java.lang.Boolean) this.send.invoke(bool)).booleanValue()) {
            this.lastSent = bool;
            return com.shilapi.xcertplay.airplay.VideoPlaybackDelivery.SENT;
        }
        return com.shilapi.xcertplay.airplay.VideoPlaybackDelivery.QUEUED;
    }
}
