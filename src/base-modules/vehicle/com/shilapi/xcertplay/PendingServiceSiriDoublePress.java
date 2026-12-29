package com.shilapi.xcertplay;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0001HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\nHÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006&"}, d2 = {"Lcom/shilapi/xcertplay/PendingServiceSiriDoublePress;", "", "physicalKey", "Lcom/shilapi/xcertplay/PhysicalWheelKey;", "assignedKey", "Lcom/shilapi/xcertplay/WheelKey;", "session", "confirmedAtMillis", "", "intervalMillis", "", "triggerDelayMillis", "<init>", "(Lcom/shilapi/xcertplay/PhysicalWheelKey;Lcom/shilapi/xcertplay/WheelKey;Ljava/lang/Object;JII)V", "getPhysicalKey", "()Lcom/shilapi/xcertplay/PhysicalWheelKey;", "getAssignedKey", "()Lcom/shilapi/xcertplay/WheelKey;", "getSession", "()Ljava/lang/Object;", "getConfirmedAtMillis", "()J", "getIntervalMillis", "()I", "getTriggerDelayMillis", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
final /* data */ class PendingServiceSiriDoublePress {
    private final WheelKey assignedKey;
    private final long confirmedAtMillis;
    private final int intervalMillis;
    private final PhysicalWheelKey physicalKey;
    private final Object session;
    private final int triggerDelayMillis;

    public static /* synthetic */ PendingServiceSiriDoublePress copy$default(PendingServiceSiriDoublePress pendingServiceSiriDoublePress, PhysicalWheelKey physicalWheelKey, WheelKey wheelKey, Object obj, long j, int i, int i2, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            physicalWheelKey = pendingServiceSiriDoublePress.physicalKey;
        }
        if ((i3 & 2) != 0) {
            wheelKey = pendingServiceSiriDoublePress.assignedKey;
        }
        if ((i3 & 4) != 0) {
            obj = pendingServiceSiriDoublePress.session;
        }
        if ((i3 & 8) != 0) {
            j = pendingServiceSiriDoublePress.confirmedAtMillis;
        }
        if ((i3 & 16) != 0) {
            i = pendingServiceSiriDoublePress.intervalMillis;
        }
        if ((i3 & 32) != 0) {
            i2 = pendingServiceSiriDoublePress.triggerDelayMillis;
        }
        long j2 = j;
        Object obj3 = obj;
        return pendingServiceSiriDoublePress.copy(physicalWheelKey, wheelKey, obj3, j2, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhysicalWheelKey getPhysicalKey() {
        return this.physicalKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WheelKey getAssignedKey() {
        return this.assignedKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getSession() {
        return this.session;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getConfirmedAtMillis() {
        return this.confirmedAtMillis;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIntervalMillis() {
        return this.intervalMillis;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTriggerDelayMillis() {
        return this.triggerDelayMillis;
    }

    public final PendingServiceSiriDoublePress copy(PhysicalWheelKey physicalKey, WheelKey assignedKey, Object session, long confirmedAtMillis, int intervalMillis, int triggerDelayMillis) {
        Intrinsics.checkNotNullParameter(physicalKey, "physicalKey");
        Intrinsics.checkNotNullParameter(assignedKey, "assignedKey");
        Intrinsics.checkNotNullParameter(session, "session");
        return new PendingServiceSiriDoublePress(physicalKey, assignedKey, session, confirmedAtMillis, intervalMillis, triggerDelayMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingServiceSiriDoublePress)) {
            return false;
        }
        PendingServiceSiriDoublePress pendingServiceSiriDoublePress = (PendingServiceSiriDoublePress) other;
        return Intrinsics.areEqual(this.physicalKey, pendingServiceSiriDoublePress.physicalKey) && Intrinsics.areEqual(this.assignedKey, pendingServiceSiriDoublePress.assignedKey) && Intrinsics.areEqual(this.session, pendingServiceSiriDoublePress.session) && this.confirmedAtMillis == pendingServiceSiriDoublePress.confirmedAtMillis && this.intervalMillis == pendingServiceSiriDoublePress.intervalMillis && this.triggerDelayMillis == pendingServiceSiriDoublePress.triggerDelayMillis;
    }

    public int hashCode() {
        return (((((((((this.physicalKey.hashCode() * 31) + this.assignedKey.hashCode()) * 31) + this.session.hashCode()) * 31) + Long.hashCode(this.confirmedAtMillis)) * 31) + Integer.hashCode(this.intervalMillis)) * 31) + Integer.hashCode(this.triggerDelayMillis);
    }

    public String toString() {
        return "PendingServiceSiriDoublePress(physicalKey=" + this.physicalKey + ", assignedKey=" + this.assignedKey + ", session=" + this.session + ", confirmedAtMillis=" + this.confirmedAtMillis + ", intervalMillis=" + this.intervalMillis + ", triggerDelayMillis=" + this.triggerDelayMillis + ")";
    }

    public PendingServiceSiriDoublePress(PhysicalWheelKey physicalWheelKey, WheelKey wheelKey, Object obj, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(physicalWheelKey, "physicalKey");
        Intrinsics.checkNotNullParameter(wheelKey, "assignedKey");
        Intrinsics.checkNotNullParameter(obj, "session");
        this.physicalKey = physicalWheelKey;
        this.assignedKey = wheelKey;
        this.session = obj;
        this.confirmedAtMillis = j;
        this.intervalMillis = i;
        this.triggerDelayMillis = i2;
    }

    public final PhysicalWheelKey getPhysicalKey() {
        return this.physicalKey;
    }

    public final WheelKey getAssignedKey() {
        return this.assignedKey;
    }

    public final Object getSession() {
        return this.session;
    }

    public final long getConfirmedAtMillis() {
        return this.confirmedAtMillis;
    }

    public final int getIntervalMillis() {
        return this.intervalMillis;
    }

    public final int getTriggerDelayMillis() {
        return this.triggerDelayMillis;
    }
}
