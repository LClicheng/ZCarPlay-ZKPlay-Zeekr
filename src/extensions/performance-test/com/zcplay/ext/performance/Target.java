package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010 \u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b \u0010\u0013R\u0011\u0010!\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b!\u0010\u0013R\u0011\u0010\"\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0013¨\u0006-"}, d2 = {"Lcom/zcplay/ext/performance/Target;", "", "event", "Lcom/zcplay/ext/performance/Event;", "from", "", "to", "rollout1ft", "", "customStage", "Lcom/zcplay/ext/performance/CustomStage;", "<init>", "(Lcom/zcplay/ext/performance/Event;IIZLcom/zcplay/ext/performance/CustomStage;)V", "getEvent", "()Lcom/zcplay/ext/performance/Event;", "getFrom", "()I", "getTo", "getRollout1ft", "()Z", "getCustomStage", "()Lcom/zcplay/ext/performance/CustomStage;", "key", "", "getKey", "()Ljava/lang/String;", "start", "", "getStart", "()D", "end", "getEnd", "isCircuitMultiLap", "isFreeStage", "isSavedStage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final /* data */ class Target {
    private final CustomStage customStage;
    private final Event event;
    private final int from;
    private final boolean rollout1ft;
    private final int to;

    /* JADX INFO: compiled from: RaceEngine.kt */
    @Metadata(k = 3, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Event.values().length];
            try {
                iArr[Event.LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Event.ROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Event.DISTANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Event.BRAKE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Event.LAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Event.DYNAMICS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Target copy$default(Target target, Event event, int i, int i2, boolean z, CustomStage customStage, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            event = target.event;
        }
        if ((i3 & 2) != 0) {
            i = target.from;
        }
        if ((i3 & 4) != 0) {
            i2 = target.to;
        }
        if ((i3 & 8) != 0) {
            z = target.rollout1ft;
        }
        if ((i3 & 16) != 0) {
            customStage = target.customStage;
        }
        CustomStage customStage2 = customStage;
        int i4 = i2;
        return target.copy(event, i, i4, z, customStage2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRollout1ft() {
        return this.rollout1ft;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CustomStage getCustomStage() {
        return this.customStage;
    }

    public final Target copy(Event event, int from, int to, boolean rollout1ft, CustomStage customStage) {
        Intrinsics.checkNotNullParameter(event, "event");
        return new Target(event, from, to, rollout1ft, customStage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Target)) {
            return false;
        }
        Target target = (Target) other;
        return this.event == target.event && this.from == target.from && this.to == target.to && this.rollout1ft == target.rollout1ft && Intrinsics.areEqual(this.customStage, target.customStage);
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + Integer.hashCode(this.from)) * 31) + Integer.hashCode(this.to)) * 31) + Boolean.hashCode(this.rollout1ft)) * 31;
        CustomStage customStage = this.customStage;
        return iHashCode + (customStage == null ? 0 : customStage.hashCode());
    }

    public String toString() {
        return "Target(event=" + this.event + ", from=" + this.from + ", to=" + this.to + ", rollout1ft=" + this.rollout1ft + ", customStage=" + this.customStage + ")";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public Target(Event event, int i, int i2, boolean z, CustomStage customStage) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
        this.from = i;
        this.to = i2;
        this.rollout1ft = z;
        this.customStage = customStage;
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case SoundProfile.ELECTRIC /* 1 */:
                if (i == 0 && 10 <= i2 && i2 < 221) {
                    return;
                }
                break;
            case SoundProfile.V8 /* 2 */:
                if (1 <= i && i < 211 && i + 10 <= i2 && i2 < 221) {
                    return;
                }
                break;
            case 3:
                if (i == 0 && 50 <= i2 && i2 < 2001) {
                    return;
                }
                break;
            case 4:
                if (10 <= i && i < 221 && i2 == 0) {
                    return;
                }
                break;
            case 5:
                if (i == 0 && i2 >= 0 && i2 < 2) {
                    return;
                }
                if (i == 1 && i2 == 0) {
                    return;
                }
                if (i == 2 && i2 == 0 && customStage != null) {
                    return;
                }
                break;
            case 6:
                if (i == 0 && CollectionsKt.listOf(new Integer[]{0, 30, 60}).contains(Integer.valueOf(i2))) {
                    return;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public /* synthetic */ Target(Event event, int i, int i2, boolean z, CustomStage customStage, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, i, i2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? null : customStage);
    }

    public final Event getEvent() {
        return this.event;
    }

    public final int getFrom() {
        return this.from;
    }

    public final int getTo() {
        return this.to;
    }

    public final boolean fpFetchRollout1Ft() {
        return this.rollout1ft;
    }

    public final CustomStage fpFetchCustomStage() {
        return this.customStage;
    }

    public final String getKey() {
        CustomStage customStage;
        if (this.event == Event.LAP && this.from == 2 && (customStage = this.customStage) != null) {
            return "4-2-" + customStage.getId();
        }
        return this.event.ordinal() + "-" + this.from + "-" + this.to;
    }

    public final double getStart() {
        return ((double) this.from) / 3.6d;
    }

    public final double getEnd() {
        return ((double) this.to) / 3.6d;
    }

    public final boolean fpVerifyCircuitMultiLap() {
        return this.event == Event.LAP && this.from == 0 && this.to == 1;
    }

    public final boolean fpVerifyFreeStage() {
        return this.event == Event.LAP && this.from == 1;
    }

    public final boolean fpVerifySavedStage() {
        return this.event == Event.LAP && this.from == 2 && this.customStage != null;
    }
}
