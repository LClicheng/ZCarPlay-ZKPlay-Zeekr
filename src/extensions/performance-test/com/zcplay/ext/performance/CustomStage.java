package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/zcplay/ext/performance/CustomStage;", "", "id", "", "name", "start", "Lcom/zcplay/ext/performance/GateLine;", "finish", "distanceM", "", "createdAtMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/zcplay/ext/performance/GateLine;Lcom/zcplay/ext/performance/GateLine;DJ)V", "getId", "()Ljava/lang/String;", "getName", "getStart", "()Lcom/zcplay/ext/performance/GateLine;", "getFinish", "getDistanceM", "()D", "getCreatedAtMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final /* data */ class CustomStage {
    private final long createdAtMs;
    private final double distanceM;
    private final GateLine finish;
    private final String id;
    private final String name;
    private final GateLine start;

    public static /* synthetic */ CustomStage copy$default(CustomStage customStage, String str, String str2, GateLine gateLine, GateLine gateLine2, double d, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customStage.id;
        }
        if ((i & 2) != 0) {
            str2 = customStage.name;
        }
        if ((i & 4) != 0) {
            gateLine = customStage.start;
        }
        if ((i & 8) != 0) {
            gateLine2 = customStage.finish;
        }
        if ((i & 16) != 0) {
            d = customStage.distanceM;
        }
        if ((i & 32) != 0) {
            j = customStage.createdAtMs;
        }
        long j2 = j;
        double d2 = d;
        return customStage.copy(str, str2, gateLine, gateLine2, d2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GateLine getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GateLine getFinish() {
        return this.finish;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getDistanceM() {
        return this.distanceM;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCreatedAtMs() {
        return this.createdAtMs;
    }

    public final CustomStage copy(String id, String name, GateLine start, GateLine finish, double distanceM, long createdAtMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(finish, "finish");
        return new CustomStage(id, name, start, finish, distanceM, createdAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomStage)) {
            return false;
        }
        CustomStage customStage = (CustomStage) other;
        return Intrinsics.areEqual(this.id, customStage.id) && Intrinsics.areEqual(this.name, customStage.name) && Intrinsics.areEqual(this.start, customStage.start) && Intrinsics.areEqual(this.finish, customStage.finish) && Double.compare(this.distanceM, customStage.distanceM) == 0 && this.createdAtMs == customStage.createdAtMs;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.start.hashCode()) * 31) + this.finish.hashCode()) * 31) + Double.hashCode(this.distanceM)) * 31) + Long.hashCode(this.createdAtMs);
    }

    public String toString() {
        return "CustomStage(id=" + this.id + ", name=" + this.name + ", start=" + this.start + ", finish=" + this.finish + ", distanceM=" + this.distanceM + ", createdAtMs=" + this.createdAtMs + ")";
    }

    public CustomStage(String str, String str2, GateLine gateLine, GateLine gateLine2, double d, long j) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(gateLine, "start");
        Intrinsics.checkNotNullParameter(gateLine2, "finish");
        this.id = str;
        this.name = str2;
        this.start = gateLine;
        this.finish = gateLine2;
        this.distanceM = d;
        this.createdAtMs = j;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final GateLine getStart() {
        return this.start;
    }

    public final GateLine fpFetchFinish() {
        return this.finish;
    }

    public final double fpFetchDistanceM() {
        return this.distanceM;
    }

    public final long fpFetchCreatedAtMs() {
        return this.createdAtMs;
    }
}
