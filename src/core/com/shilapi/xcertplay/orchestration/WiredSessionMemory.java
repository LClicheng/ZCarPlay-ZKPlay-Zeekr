package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: WiredSessionMemory.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\u0004\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005J\r\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/WiredSessionMemory;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "startedOn", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "started", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clear", "clear$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WiredSessionMemory {
    public static final com.shilapi.xcertplay.orchestration.WiredSessionMemory INSTANCE = new com.shilapi.xcertplay.orchestration.WiredSessionMemory();
    private static volatile java.lang.String startedOn;

    private WiredSessionMemory() {
    }

    public final void started(java.lang.String deviceName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        startedOn = deviceName;
    }

    public final boolean fpOpStartedOn(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "deviceName");
        return kotlin.jvm.internal.Intrinsics.areEqual(startedOn, str);
    }

    public final void clear$shared() {
        startedOn = null;
    }
}
