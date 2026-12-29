package com.zcplay.plugin.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/zcplay/plugin/sdk/SessionLifecycleEvent;", "", "state", "", "deviceName", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getState", "()Ljava/lang/String;", "getDeviceName", "getDetail", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SessionLifecycleEvent {
    private final String detail;
    private final String deviceName;
    private final String state;

    public static /* synthetic */ SessionLifecycleEvent copy$default(SessionLifecycleEvent sessionLifecycleEvent, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sessionLifecycleEvent.state;
        }
        if ((i & 2) != 0) {
            str2 = sessionLifecycleEvent.deviceName;
        }
        if ((i & 4) != 0) {
            str3 = sessionLifecycleEvent.detail;
        }
        return sessionLifecycleEvent.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    public final SessionLifecycleEvent copy(String state, String deviceName, String detail) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new SessionLifecycleEvent(state, deviceName, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionLifecycleEvent)) {
            return false;
        }
        SessionLifecycleEvent sessionLifecycleEvent = (SessionLifecycleEvent) other;
        return Intrinsics.areEqual(this.state, sessionLifecycleEvent.state) && Intrinsics.areEqual(this.deviceName, sessionLifecycleEvent.deviceName) && Intrinsics.areEqual(this.detail, sessionLifecycleEvent.detail);
    }

    public int hashCode() {
        return (((this.state.hashCode() * 31) + this.deviceName.hashCode()) * 31) + this.detail.hashCode();
    }

    public String toString() {
        return "SessionLifecycleEvent(state=" + this.state + ", deviceName=" + this.deviceName + ", detail=" + this.detail + ")";
    }

    public SessionLifecycleEvent(String state, String deviceName, String detail) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.state = state;
        this.deviceName = deviceName;
        this.detail = detail;
    }

    public /* synthetic */ SessionLifecycleEvent(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    public final String getState() {
        return this.state;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getDetail() {
        return this.detail;
    }
}
