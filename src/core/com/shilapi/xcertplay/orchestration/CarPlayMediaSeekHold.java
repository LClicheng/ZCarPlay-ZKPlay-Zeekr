package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayMediaSeekHold.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tJ\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tJ\u001a\u0010\r\u001a\u00020\n2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tJ\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayMediaSeekHold;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "onPress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeReport", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expire", "token", "release", "reset", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activeIndex", "getActiveIndex", "()I", "heldIndex", "generation", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayMediaSeekHold {
    public static final long LEASE_MILLIS = 1250;
    private long generation;
    private int heldIndex;

    public final synchronized long onPress(int index, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> writeReport) {
        long j;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(writeReport, "writeReport");
        j = this.generation + 1;
        this.generation = j;
        int i = this.heldIndex;
        if (i != index) {
            if (i != 0) {
                writeReport.invoke(0);
            }
            if (((java.lang.Boolean) writeReport.invoke(java.lang.Integer.valueOf(index))).booleanValue()) {
                this.heldIndex = index;
            }
        }
        return j;
    }

    public final synchronized boolean expire(long token, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> writeReport) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(writeReport, "writeReport");
        long j = this.generation;
        if (token == j && this.heldIndex != 0) {
            this.heldIndex = 0;
            this.generation = j + 1;
            return ((java.lang.Boolean) writeReport.invoke(0)).booleanValue();
        }
        return false;
    }

    public final synchronized boolean release(kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> writeReport) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(writeReport, "writeReport");
        this.generation++;
        if (this.heldIndex == 0) {
            return false;
        }
        this.heldIndex = 0;
        return ((java.lang.Boolean) writeReport.invoke(0)).booleanValue();
    }

    public final synchronized void reset() {
        this.generation++;
        this.heldIndex = 0;
    }

    public final synchronized int fpFetchLiveSlot() {
        return this.heldIndex;
    }
}
