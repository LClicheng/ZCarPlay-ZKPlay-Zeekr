package com.zcplay.ext.blindspot;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 42\u00020\u0001:\u00014B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\fJ\u0016\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\fJ \u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020\u0019J\u001e\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\fJ\u000e\u0010'\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\fJ\u0010\u0010(\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\fJ \u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\fH\u0002J\"\u0010-\u001a\u00020*2\u0006\u0010+\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010.\u001a\u00020\fH\u0002J\u0010\u0010/\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\nH\u0002J\b\u00100\u001a\u00020\fH\u0002J\b\u00101\u001a\u00020*H\u0002J\b\u00102\u001a\u00020*H\u0002J\b\u00103\u001a\u00020*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotStateMachine;", "", "config", "Lcom/zcplay/ext/blindspot/BlindSpotStateConfig;", "<init>", "(Lcom/zcplay/ext/blindspot/BlindSpotStateConfig;)V", "effectivePipEnterKmh", "", "effectivePipExitKmh", "activeSide", "Lcom/zcplay/ext/blindspot/BlindSpotSide;", "turnSignalAtMs", "", "lastPulseAtMs", "currentLampOn", "", "holdDeadlineMs", "pendingSide", "pendingCommitAtMs", "lastLeftOnMs", "lastRightOnMs", "hazardSuppressedUntilMs", "speedKmh", "speedKnown", "speedSource", "Lcom/zcplay/ext/blindspot/BlindSpotSpeedSource;", "lowSpeedPipLatched", "currentState", "Lcom/zcplay/ext/blindspot/BlindSpotLiveState;", "nowMs", "updateConfig", "newConfig", "onSpeedChanged", "rawSpeedKmh", "source", "onUnityFunctionValueChanged", "funcId", "", "value", "onTick", "reset", "handleTurnSignal", "", "side", "on", "activateSideImmediately", "signalAt", "isCameraConfigured", "computeNextTickAtMs", "clearPendingOnly", "clearActiveOnly", "clearActiveAndPending", "Companion", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotStateMachine {
    public static final int FUNC_LEFT_TURN = 553980160;
    public static final int FUNC_RIGHT_TURN = 553980416;
    public static final long HAZARD_HOLD_LOCK_MS = 1200;
    public static final long HAZARD_PRE_COMMIT_MS = 25;
    public static final float LOW_SPEED_PIP_ENTER_KMH = 10.0f;
    public static final float LOW_SPEED_PIP_EXIT_KMH = 12.0f;
    public static final float LOW_SPEED_PIP_HYSTERESIS_KMH = 2.0f;
    public static final long MIN_BLINK_BRIDGE_MS = 1150;
    public static final long SIMULTANEOUS_HAZARD_WINDOW_MS = 140;
    public static final long STEADY_ON_SAFETY_CAP_MS = 12000;
    private BlindSpotSide activeSide;
    private BlindSpotStateConfig config;
    private boolean currentLampOn;
    private long hazardSuppressedUntilMs;
    private long holdDeadlineMs;
    private long lastLeftOnMs;
    private long lastPulseAtMs;
    private long lastRightOnMs;
    private boolean lowSpeedPipLatched;
    private long pendingCommitAtMs;
    private BlindSpotSide pendingSide;
    private float speedKmh;
    private boolean speedKnown;
    private BlindSpotSpeedSource speedSource;
    private long turnSignalAtMs;

    /* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BlindSpotSide.values().length];
            try {
                iArr[BlindSpotSide.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlindSpotSide.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlindSpotSide.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BlindSpotStateMachine() {
        BlindSpotStateConfig blindSpotStateConfig = null;
        this(blindSpotStateConfig, 1, blindSpotStateConfig);
    }

    public BlindSpotStateMachine(BlindSpotStateConfig blindSpotStateConfig) {
        Intrinsics.checkNotNullParameter(blindSpotStateConfig, "config");
        this.config = blindSpotStateConfig;
        this.activeSide = BlindSpotSide.NONE;
        this.pendingSide = BlindSpotSide.NONE;
        this.lastLeftOnMs = -2305843009213693952L;
        this.lastRightOnMs = -2305843009213693952L;
        this.hazardSuppressedUntilMs = -2305843009213693952L;
        this.speedSource = BlindSpotSpeedSource.NONE;
    }

    public /* synthetic */ BlindSpotStateMachine(BlindSpotStateConfig blindSpotStateConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            blindSpotStateConfig = new BlindSpotStateConfig(0L, false, false, 0.0f, false, false, 63, null);
        }
        this(blindSpotStateConfig);
    }

    private final float fpOpEffectivePipEnterKmh() {
        return RangesKt.coerceIn(this.config.fpFetchPipMaxVelKmh(), 5.0f, 60.0f);
    }

    private final float fpOpEffectivePipExitKmh() {
        return fpOpEffectivePipEnterKmh() + 2.0f;
    }

    public static /* synthetic */ BlindSpotLiveState currentState$default(BlindSpotStateMachine blindSpotStateMachine, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        return blindSpotStateMachine.fpActivePhase(j);
    }

    public final BlindSpotLiveState fpActivePhase(long j) {
        boolean z = this.config.fpFetchHazardShieldEnabled() && j < this.hazardSuppressedUntilMs;
        boolean z2 = this.config.fpFetchLowVelPipEnabled() && this.lowSpeedPipLatched;
        long jFpDeriveUpcomingTickAtMs = fpDeriveUpcomingTickAtMs();
        BlindSpotSide blindSpotSide = this.activeSide;
        return new BlindSpotLiveState(blindSpotSide, this.speedKmh, this.speedKnown, z2, z, jFpDeriveUpcomingTickAtMs, this.turnSignalAtMs, blindSpotSide == BlindSpotSide.NONE ? 0L : this.lastPulseAtMs, this.speedSource);
    }

    public final BlindSpotLiveState updateConfig(BlindSpotStateConfig newConfig, long nowMs) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.config = newConfig;
        if (this.activeSide == BlindSpotSide.LEFT && !this.config.fpFetchLhLensConfigured()) {
            fpPurgeLiveAndQueued();
        } else if (this.activeSide == BlindSpotSide.RIGHT && !this.config.fpFetchRhLensConfigured()) {
            fpPurgeLiveAndQueued();
        }
        if (this.pendingSide == BlindSpotSide.LEFT && !this.config.fpFetchLhLensConfigured()) {
            fpPurgeQueuedOnly();
        } else if (this.pendingSide == BlindSpotSide.RIGHT && !this.config.fpFetchRhLensConfigured()) {
            fpPurgeQueuedOnly();
        }
        if (this.config.fpFetchHazardShieldEnabled() && nowMs < this.hazardSuppressedUntilMs) {
            fpPurgeLiveAndQueued();
        }
        if (!this.config.fpFetchLowVelPipEnabled()) {
            this.lowSpeedPipLatched = false;
        } else if (this.speedKnown) {
            this.lowSpeedPipLatched = this.speedKmh <= fpOpEffectivePipEnterKmh();
        }
        return fpActivePhase(nowMs);
    }

    public static /* synthetic */ BlindSpotLiveState onSpeedChanged$default(BlindSpotStateMachine blindSpotStateMachine, float f, long j, BlindSpotSpeedSource blindSpotSpeedSource, int i, Object obj) {
        if ((i & 4) != 0) {
            blindSpotSpeedSource = BlindSpotSpeedSource.TELEMETRY;
        }
        return blindSpotStateMachine.fpOnVelChanged(f, j, blindSpotSpeedSource);
    }

    public final BlindSpotLiveState fpOnVelChanged(float f, long j, BlindSpotSpeedSource blindSpotSpeedSource) {
        Intrinsics.checkNotNullParameter(blindSpotSpeedSource, "source");
        if (Math.abs(f) > Float.MAX_VALUE || f < 0.0f || f > 350.0f) {
            return fpActivePhase(j);
        }
        this.speedKmh = f;
        this.speedSource = blindSpotSpeedSource;
        boolean z = this.speedKnown;
        this.speedKnown = true;
        float fFpOpEffectivePipEnterKmh = fpOpEffectivePipEnterKmh();
        float fFpOpEffectivePipExitKmh = fpOpEffectivePipExitKmh();
        if (!this.config.fpFetchLowVelPipEnabled()) {
            this.lowSpeedPipLatched = false;
        } else if (!z) {
            this.lowSpeedPipLatched = f <= fFpOpEffectivePipEnterKmh;
        } else {
            boolean z2 = this.lowSpeedPipLatched;
            if (!z2 && f <= fFpOpEffectivePipEnterKmh) {
                this.lowSpeedPipLatched = true;
            } else if (z2 && f > fFpOpEffectivePipExitKmh) {
                this.lowSpeedPipLatched = false;
            }
        }
        return fpActivePhase(j);
    }

    public final BlindSpotLiveState onUnityFunctionValueChanged(int funcId, int value, long nowMs) {
        if (funcId == 553980160) {
            fpProcessTurnSignal(BlindSpotSide.LEFT, value != 0, nowMs);
        } else if (funcId == 553980416) {
            fpProcessTurnSignal(BlindSpotSide.RIGHT, value != 0, nowMs);
        }
        return fpActivePhase(nowMs);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public final BlindSpotLiveState onTick(long nowMs) {
        BlindSpotStateMachine blindSpotStateMachine;
        long j;
        if (this.pendingSide != BlindSpotSide.NONE) {
            long j2 = this.pendingCommitAtMs;
            if (nowMs >= j2) {
                BlindSpotSide blindSpotSide = this.pendingSide;
                long j3 = j2 - 25;
                fpPurgeQueuedOnly();
                if ((!this.config.fpFetchHazardShieldEnabled() || nowMs >= this.hazardSuppressedUntilMs) && fpVerifyLensConfigured(blindSpotSide)) {
                    blindSpotStateMachine = this;
                    j = nowMs;
                    blindSpotStateMachine.fpOpActivateSideImmediately(blindSpotSide, j, j3);
                } else {
                    blindSpotStateMachine = this;
                    j = nowMs;
                }
            } else {
                blindSpotStateMachine = this;
                j = nowMs;
            }
        } else {
            blindSpotStateMachine = this;
            j = nowMs;
        }
        if (blindSpotStateMachine.activeSide != BlindSpotSide.NONE) {
            long j4 = blindSpotStateMachine.holdDeadlineMs;
            if (j4 > 0 && j >= j4) {
                fpPurgeLiveOnly();
            }
        }
        return fpActivePhase(j);
    }

    public static /* synthetic */ BlindSpotLiveState reset$default(BlindSpotStateMachine blindSpotStateMachine, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        return blindSpotStateMachine.reset(j);
    }

    public final BlindSpotLiveState reset(long nowMs) {
        fpPurgeLiveAndQueued();
        this.hazardSuppressedUntilMs = -2305843009213693952L;
        this.lastLeftOnMs = -2305843009213693952L;
        this.lastRightOnMs = -2305843009213693952L;
        return fpActivePhase(nowMs);
    }

    private final void fpProcessTurnSignal(BlindSpotSide blindSpotSide, boolean z, long j) {
        long jCoerceIn = RangesKt.coerceIn(this.config.fpFetchHoldMs(), 1000L, 10000L);
        if (z) {
            long j2 = blindSpotSide == BlindSpotSide.LEFT ? this.lastRightOnMs : this.lastLeftOnMs;
            if (blindSpotSide == BlindSpotSide.LEFT) {
                this.lastLeftOnMs = j;
            } else {
                this.lastRightOnMs = j;
            }
            if (this.config.fpFetchHazardShieldEnabled()) {
                long j3 = j - j2;
                if (0 <= j3 && j3 < 141) {
                    this.hazardSuppressedUntilMs = j + HAZARD_HOLD_LOCK_MS;
                    fpPurgeLiveAndQueued();
                    return;
                } else if (j < this.hazardSuppressedUntilMs) {
                    fpPurgeLiveAndQueued();
                    return;
                }
            }
            if (!fpVerifyLensConfigured(blindSpotSide)) {
                if (this.activeSide == BlindSpotSide.NONE || this.activeSide == blindSpotSide) {
                    return;
                }
                fpPurgeLiveAndQueued();
                return;
            }
            BlindSpotSide blindSpotSide2 = this.activeSide;
            if (blindSpotSide2 == blindSpotSide) {
                activateSideImmediately$default(this, blindSpotSide, j, 0L, 4, null);
                return;
            }
            if (blindSpotSide2 != BlindSpotSide.NONE) {
                fpPurgeQueuedOnly();
                activateSideImmediately$default(this, blindSpotSide, j, 0L, 4, null);
                return;
            } else if (!this.config.fpFetchHazardShieldEnabled()) {
                activateSideImmediately$default(this, blindSpotSide, j, 0L, 4, null);
                return;
            } else {
                if (this.pendingSide != blindSpotSide) {
                    this.pendingSide = blindSpotSide;
                    this.pendingCommitAtMs = 25 + j;
                    return;
                }
                return;
            }
        }
        if (this.activeSide == blindSpotSide && this.currentLampOn) {
            this.currentLampOn = false;
            this.holdDeadlineMs = Math.max((blindSpotSide == BlindSpotSide.LEFT ? this.lastLeftOnMs : this.lastRightOnMs) + MIN_BLINK_BRIDGE_MS, j + jCoerceIn);
        }
    }

    static /* synthetic */ void activateSideImmediately$default(BlindSpotStateMachine blindSpotStateMachine, BlindSpotSide blindSpotSide, long j, long j2, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = j;
        }
        blindSpotStateMachine.fpOpActivateSideImmediately(blindSpotSide, j, j2);
    }

    private final void fpOpActivateSideImmediately(BlindSpotSide blindSpotSide, long j, long j2) {
        BlindSpotSide blindSpotSide2 = this.activeSide;
        if (blindSpotSide2 != blindSpotSide || !this.currentLampOn) {
            this.lastPulseAtMs = j2;
        }
        if (blindSpotSide2 != blindSpotSide) {
            this.turnSignalAtMs = j2;
        }
        long jCoerceIn = RangesKt.coerceIn(this.config.fpFetchHoldMs(), 1000L, 10000L);
        this.activeSide = blindSpotSide;
        this.currentLampOn = true;
        this.holdDeadlineMs = j + Math.max(jCoerceIn + 6000, STEADY_ON_SAFETY_CAP_MS);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean fpVerifyLensConfigured(BlindSpotSide blindSpotSide) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[blindSpotSide.ordinal()];
        if (i == 1) {
            return this.config.fpFetchLhLensConfigured();
        }
        if (i == 2) {
            return this.config.fpFetchRhLensConfigured();
        }
        if (i == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final long fpDeriveUpcomingTickAtMs() {
        ArrayList arrayList = new ArrayList(2);
        if (this.pendingSide != BlindSpotSide.NONE) {
            long j = this.pendingCommitAtMs;
            if (j > 0) {
                arrayList.add(Long.valueOf(j));
            }
        }
        if (this.activeSide != BlindSpotSide.NONE) {
            long j2 = this.holdDeadlineMs;
            if (j2 > 0) {
                arrayList.add(Long.valueOf(j2));
            }
        }
        Long l = (Long) CollectionsKt.minOrNull(arrayList);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    private final void fpPurgeQueuedOnly() {
        this.pendingSide = BlindSpotSide.NONE;
        this.pendingCommitAtMs = 0L;
    }

    private final void fpPurgeLiveOnly() {
        this.activeSide = BlindSpotSide.NONE;
        this.turnSignalAtMs = 0L;
        this.currentLampOn = false;
        this.holdDeadlineMs = 0L;
    }

    private final void fpPurgeLiveAndQueued() {
        fpPurgeQueuedOnly();
        fpPurgeLiveOnly();
    }
}
