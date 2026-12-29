package com.zcplay.ext.cardsp;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: CarDspModels.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u00105\u001a\u00020\u001e2\b\b\u0002\u00106\u001a\u00020-J\u0006\u00107\u001a\u000208R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u000b\"\u0004\b%\u0010\rR\u001a\u0010&\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u000b\"\u0004\b(\u0010\rR\u001a\u0010)\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u000b\"\u0004\b+\u0010\rR\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010/\"\u0004\b4\u00101¨\u00069"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspLiveTelemetry;", "", "<init>", "()V", "bandLevels", "", "getBandLevels", "()[F", "inputPeakDb", "", "getInputPeakDb", "()F", "setInputPeakDb", "(F)V", "outputPeakDb", "getOutputPeakDb", "setOutputPeakDb", "limiterGainReductionDb", "getLimiterGainReductionDb", "setLimiterGainReductionDb", "sampleRateHz", "", "getSampleRateHz", "()I", "setSampleRateHz", "(I)V", "activeChannels", "getActiveChannels", "setActiveChannels", "bassGuardActive", "", "getBassGuardActive", "()Z", "setBassGuardActive", "(Z)V", "cut58Db", "getCut58Db", "setCut58Db", "cut115Db", "getCut115Db", "setCut115Db", "activeSvcBoostDb", "getActiveSvcBoostDb", "setActiveSvcBoostDb", "lastActiveMs", "", "getLastActiveMs", "()J", "setLastActiveMs", "(J)V", "totalBlocksProcessed", "getTotalBlocksProcessed", "setTotalBlocksProcessed", "isAudioActive", "nowMs", "reset", "", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspLiveTelemetry {
    private volatile int activeChannels;
    private volatile float activeSvcBoostDb;
    private volatile boolean bassGuardActive;
    private volatile float cut115Db;
    private volatile float cut58Db;
    private volatile long lastActiveMs;
    private volatile float limiterGainReductionDb;
    private volatile long totalBlocksProcessed;
    private final float[] bandLevels = new float[10];
    private volatile float inputPeakDb = -60.0f;
    private volatile float outputPeakDb = -60.0f;
    private volatile int sampleRateHz = 48000;

    /* JADX INFO: renamed from: fpFetchFreqLevels, reason: from getter */
    public final float[] getBandLevels() {
        return this.bandLevels;
    }

    public final void fpAssignInPeakDb(float f) {
        this.inputPeakDb = f;
    }

    /* JADX INFO: renamed from: fpFetchInPeakDb, reason: from getter */
    public final float getInputPeakDb() {
        return this.inputPeakDb;
    }

    public final void fpAssignOutPeakDb(float f) {
        this.outputPeakDb = f;
    }

    /* JADX INFO: renamed from: fpFetchOutPeakDb, reason: from getter */
    public final float getOutputPeakDb() {
        return this.outputPeakDb;
    }

    public final void fpAssignLimiterGainReductionDb(float f) {
        this.limiterGainReductionDb = f;
    }

    /* JADX INFO: renamed from: fpFetchLimiterGainReductionDb, reason: from getter */
    public final float getLimiterGainReductionDb() {
        return this.limiterGainReductionDb;
    }

    public final void fpAssignSampleFreqHz(int i) {
        this.sampleRateHz = i;
    }

    /* JADX INFO: renamed from: fpFetchSampleFreqHz, reason: from getter */
    public final int getSampleRateHz() {
        return this.sampleRateHz;
    }

    public final void fpAssignLiveChannels(int i) {
        this.activeChannels = i;
    }

    /* JADX INFO: renamed from: fpFetchLiveChannels, reason: from getter */
    public final int getActiveChannels() {
        return this.activeChannels;
    }

    public final void fpAssignBassGuardLive(boolean z) {
        this.bassGuardActive = z;
    }

    /* JADX INFO: renamed from: fpFetchBassGuardLive, reason: from getter */
    public final boolean getBassGuardActive() {
        return this.bassGuardActive;
    }

    public final void fpAssignCut58Db(float f) {
        this.cut58Db = f;
    }

    /* JADX INFO: renamed from: fpFetchCut58Db, reason: from getter */
    public final float getCut58Db() {
        return this.cut58Db;
    }

    public final void fpAssignCut115Db(float f) {
        this.cut115Db = f;
    }

    /* JADX INFO: renamed from: fpFetchCut115Db, reason: from getter */
    public final float getCut115Db() {
        return this.cut115Db;
    }

    public final void fpAssignLiveSvcBoostDb(float f) {
        this.activeSvcBoostDb = f;
    }

    /* JADX INFO: renamed from: fpFetchLiveSvcBoostDb, reason: from getter */
    public final float getActiveSvcBoostDb() {
        return this.activeSvcBoostDb;
    }

    public final void fpAssignFinalLiveMs(long j) {
        this.lastActiveMs = j;
    }

    /* JADX INFO: renamed from: fpFetchFinalLiveMs, reason: from getter */
    public final long getLastActiveMs() {
        return this.lastActiveMs;
    }

    public final void fpAssignTotalBlocksProcessed(long j) {
        this.totalBlocksProcessed = j;
    }

    /* JADX INFO: renamed from: fpFetchTotalBlocksProcessed, reason: from getter */
    public final long getTotalBlocksProcessed() {
        return this.totalBlocksProcessed;
    }

    public static /* synthetic */ boolean isAudioActive$default(CarDspLiveTelemetry carDspLiveTelemetry, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return carDspLiveTelemetry.fpVerifySoundLive(j);
    }

    public final boolean fpVerifySoundLive(long j) {
        return this.activeChannels > 0 && j - this.lastActiveMs < 900;
    }

    public final void reset() {
        ArraysKt.fill$default(this.bandLevels, 0.0f, 0, 0, 6, (Object) null);
        this.inputPeakDb = -60.0f;
        this.outputPeakDb = -60.0f;
        this.limiterGainReductionDb = 0.0f;
        this.activeSvcBoostDb = 0.0f;
        this.bassGuardActive = false;
        this.cut58Db = 0.0f;
        this.cut115Db = 0.0f;
        this.totalBlocksProcessed = 0L;
    }
}
