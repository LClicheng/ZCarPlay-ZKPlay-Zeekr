package com.zcplay.ext.cardsp;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarDspPrefs.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010(\u001a\u00020\"2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0!J\u0014\u0010*\u001a\u00020\"2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0!J\u000e\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u0005R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspLiveState;", "", "<init>", "()V", "value", "Lcom/zcplay/ext/cardsp/CarDspConfig;", "config", "getConfig", "()Lcom/zcplay/ext/cardsp/CarDspConfig;", "bypassPreview", "", "getBypassPreview", "()Z", "setBypassPreview", "(Z)V", "liveSpeedKmh", "", "getLiveSpeedKmh", "()F", "setLiveSpeedKmh", "(F)V", "liveSpeedReceived", "getLiveSpeedReceived", "setLiveSpeedReceived", "consoleVisible", "getConsoleVisible", "setConsoleVisible", "telemetry", "Lcom/zcplay/ext/cardsp/CarDspLiveTelemetry;", "getTelemetry", "()Lcom/zcplay/ext/cardsp/CarDspLiveTelemetry;", "configListeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Function0;", "", "onConfigChanged", "getOnConfigChanged", "()Lkotlin/jvm/functions/Function0;", "setOnConfigChanged", "(Lkotlin/jvm/functions/Function0;)V", "addConfigListener", "listener", "removeConfigListener", "publishConfig", "next", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspLiveState {
    private static volatile boolean bypassPreview;
    private static volatile boolean consoleVisible;
    private static volatile float liveSpeedKmh;
    private static volatile boolean liveSpeedReceived;
    private static volatile Function0<Unit> onConfigChanged;
    public static final CarDspLiveState INSTANCE = new CarDspLiveState();
    private static volatile CarDspConfig config = new CarDspConfig(false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, 0, null, 4194303, null);
    private static final CarDspLiveTelemetry telemetry = new CarDspLiveTelemetry();
    private static final CopyOnWriteArraySet<Function0<Unit>> configListeners = new CopyOnWriteArraySet<>();

    private CarDspLiveState() {
    }

    public final CarDspConfig getConfig() {
        return config;
    }

    public final void fpAssignBypassPreview(boolean z) {
        bypassPreview = z;
    }

    public final boolean fpFetchBypassPreview() {
        return bypassPreview;
    }

    public final void fpAssignLiveVelKmh(float f) {
        liveSpeedKmh = f;
    }

    public final float fpFetchLiveVelKmh() {
        return liveSpeedKmh;
    }

    public final void fpAssignLiveVelReceived(boolean z) {
        liveSpeedReceived = z;
    }

    public final boolean fpFetchLiveVelReceived() {
        return liveSpeedReceived;
    }

    public final void fpAssignConsoleVisible(boolean z) {
        consoleVisible = z;
    }

    public final boolean fpFetchConsoleVisible() {
        return consoleVisible;
    }

    public final CarDspLiveTelemetry fpFetchTelemetry() {
        return telemetry;
    }

    public final void fpAssignOnSpecChanged(Function0<Unit> function0) {
        onConfigChanged = function0;
    }

    public final Function0<Unit> fpFetchOnSpecChanged() {
        return onConfigChanged;
    }

    public final void fpAppendSpecSink(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "listener");
        configListeners.add(function0);
    }

    public final void fpDropSpecSink(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "listener");
        configListeners.remove(function0);
    }

    public final void publishConfig(CarDspConfig next) {
        Intrinsics.checkNotNullParameter(next, "next");
        config = next;
        Function0<Unit> function0 = onConfigChanged;
        if (function0 != null) {
            function0.invoke();
        }
        Iterator<Function0<Unit>> it = configListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Function0<Unit> next2 = it.next();
            try {
                Result.Companion companion = Result.Companion;
                CarDspLiveState carDspLiveState = this;
                next2.invoke();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }
}
