package com.zcplay.plugin.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/zcplay/plugin/sdk/MirrorStartResult;", "", "started", "", "errorCode", "", "<init>", "(ZLjava/lang/String;)V", "getStarted", "()Z", "getErrorCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MirrorStartResult {
    private final String errorCode;
    private final boolean started;

    public static /* synthetic */ MirrorStartResult copy$default(MirrorStartResult mirrorStartResult, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = mirrorStartResult.started;
        }
        if ((i & 2) != 0) {
            str = mirrorStartResult.errorCode;
        }
        return mirrorStartResult.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    public final MirrorStartResult copy(boolean started, String errorCode) {
        return new MirrorStartResult(started, errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MirrorStartResult)) {
            return false;
        }
        MirrorStartResult mirrorStartResult = (MirrorStartResult) other;
        return this.started == mirrorStartResult.started && Intrinsics.areEqual(this.errorCode, mirrorStartResult.errorCode);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.started) * 31;
        String str = this.errorCode;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "MirrorStartResult(started=" + this.started + ", errorCode=" + this.errorCode + ")";
    }

    public MirrorStartResult(boolean z, String str) {
        this.started = z;
        this.errorCode = str;
    }

    public /* synthetic */ MirrorStartResult(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str);
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }
}
