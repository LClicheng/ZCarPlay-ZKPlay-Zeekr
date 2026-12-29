package com.zcplay.ext.blindspot;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotCameraController.kt */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0018\n\u0002\u0010\u0003\n\u0002\b\u0016*\u0002kn\b\u0000\u0018\u0000 \u009b\u00012\u00020\u0001:\u0004\u009a\u0001\u009b\u0001BÓ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013\u0012\u0018\b\u0002\u0010\u0016\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010;\u001a\u00020\u0015H\u0002J\b\u0010_\u001a\u00020\u0015H\u0002J\u0016\u0010`\u001a\u00020\u00152\f\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00150\u001aH\u0002J\u0010\u0010b\u001a\u00020\u00152\u0006\u0010c\u001a\u00020CH\u0002J\u0012\u0010h\u001a\u00020\u00152\b\b\u0002\u0010i\u001a\u00020\u000fH\u0002J\u0006\u0010q\u001a\u00020\u0015J\u0010\u0010r\u001a\u00020\u00152\u0006\u0010s\u001a\u00020&H\u0002J\u000e\u0010t\u001a\u00020\u00152\u0006\u0010u\u001a\u00020\u000fJ\u0006\u0010v\u001a\u00020\u0015J \u0010w\u001a\u00020\u00152\u0006\u0010x\u001a\u00020\u00072\u0006\u0010y\u001a\u00020\t2\b\b\u0002\u0010z\u001a\u00020\rJ\u0014\u0010{\u001a\u00020\u00152\f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00150\u001aJ\u000e\u0010}\u001a\u00020\u00152\u0006\u0010y\u001a\u00020\tJ\b\u0010\u007f\u001a\u00020\u0015H\u0002J\t\u0010\u0080\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u0081\u0001\u001a\u00020\u00152\u0007\u0010\u0082\u0001\u001a\u00020TH\u0002J\u001c\u0010\u0083\u0001\u001a\u00020\u00152\u0007\u0010\u0084\u0001\u001a\u00020\u00072\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0002J\u0012\u0010\u0087\u0001\u001a\u00020\u00152\u0007\u0010\u0088\u0001\u001a\u00020\rH\u0002J\u0012\u0010\u0089\u0001\u001a\u00020\u00152\u0007\u0010\u0088\u0001\u001a\u00020\rH\u0002J\t\u0010\u008a\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u008b\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u008c\u0001\u001a\u00020\u0015H\u0002J\u0014\u0010\u008d\u0001\u001a\u00020\u00152\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\u008f\u0001\u001a\u00020\u00152\u0007\u0010\u0084\u0001\u001a\u00020\u0007H\u0002J\u0012\u0010\u0090\u0001\u001a\u00020\u00152\u0007\u0010\u0091\u0001\u001a\u00020\u0007H\u0003J\u001b\u0010\u0092\u0001\u001a\u00020\u00152\u0007\u0010\u0091\u0001\u001a\u00020\u00072\u0007\u0010\u0093\u0001\u001a\u00020\u0007H\u0002J=\u0010\u0094\u0001\u001a\u00020\u00152\u0006\u0010c\u001a\u00020C2\u0007\u0010\u0095\u0001\u001a\u00020&2\u000f\u0010\u0096\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010N2\u0007\u0010\u0097\u0001\u001a\u00020\u00142\u0007\u0010\u0091\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u0098\u0001\u001a\u00020\u0015H\u0002J\u0019\u0010\u0099\u0001\u001a\u00020\u00152\u0010\b\u0002\u0010|\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020LX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010O\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010PR\u000e\u0010Q\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020TX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020VX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00070YX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\\\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010PR\u0016\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u0004\u0018\u00010gX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010j\u001a\u00020kX\u0082\u0004¢\u0006\u0004\n\u0002\u0010lR\u0010\u0010m\u001a\u00020nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010oR\u000e\u0010p\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010~\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u009c\u0001"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotCameraController;", "", "appContext", "Landroid/content/Context;", "stageView", "Lcom/zcplay/ext/blindspot/BlindSpotStageView;", "initialCameraId", "", "initialSpec", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "switchDebounceMs", "", "initialDeferCameraOpen", "", "initialMirrorHandoffInFlight", "initialTriggerAtMs", "onPreviewSizeChanged", "Lkotlin/Function2;", "", "", "onCameraStatusChanged", "Lkotlin/Function1;", "showOpeningStatus", "onPermanentBackgroundCameraDenied", "Lkotlin/Function0;", "onFirstFrameTimeout", "onYieldTimeout", "<init>", "(Landroid/content/Context;Lcom/zcplay/ext/blindspot/BlindSpotStageView;Ljava/lang/String;Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;JZZJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "uiHandler", "Landroid/os/Handler;", "camHandler", "getCamHandler", "()Landroid/os/Handler;", "desiredCameraId", "activeSurfaceTexture", "Landroid/graphics/SurfaceTexture;", "spec", "closed", "pausedForHandoff", "deferCameraOpen", "mirrorHandoffInFlight", "lastFrameAtMs", "hasDeliveredAnyFrame", "cameraSequence", "Ljava/util/concurrent/atomic/AtomicInteger;", "cameraGeneration", "getCameraGeneration", "()I", "previewSession", "Lcom/zcplay/ext/blindspot/BlindSpotPreviewSession;", "lastSessionInput", "firstFrameRetries", "awaitingImage", "startupDeadline", "Ljava/lang/Runnable;", "preemptionDeadline", "waitForImage", "cycleOpenStartMs", "cycleReleaseMs", "cycleTriggerAtMs", "cycleOpenedAtMs", "cycleConfiguredAtMs", "firstFrameCheck", "cameraDevice", "Landroid/hardware/camera2/CameraDevice;", "openedCameraId", "captureSession", "Landroid/hardware/camera2/CameraCaptureSession;", "sessionSurfaceTexture", "sessionStartingSurfaceTexture", "previewSurface", "Landroid/view/Surface;", "previewSize", "Landroid/util/Size;", "activeFpsRange", "Landroid/util/Range;", "overlapGeneration", "Ljava/lang/Integer;", "opening", "openingStartedAtMs", "preemptReason", "Lcom/zcplay/ext/blindspot/BlindSpotPreemptReason;", "recovery", "Lcom/zcplay/ext/blindspot/BlindSpotRecovery;", "waitingForRelease", "unavailableCameras", "", "listening", "closingDevice", "pendingOpenGeneration", "afterClose", "closeDeadline", "finishClose", "afterDeviceRelease", "next", "retireDevice", "camera", "bgDeniedRetryCount", "permanentlyDeniedInBackground", "availabilityCallback", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "coverLostFrame", "preempted", "staleFrameCheck", "com/zcplay/ext/blindspot/BlindSpotCameraController$staleFrameCheck$1", "Lcom/zcplay/ext/blindspot/BlindSpotCameraController$staleFrameCheck$1;", "watchdogTick", "com/zcplay/ext/blindspot/BlindSpotCameraController$watchdogTick$1", "Lcom/zcplay/ext/blindspot/BlindSpotCameraController$watchdogTick$1;", "reopenRunnable", "attach", "onFrameSubmitted", "input", "prepareMirrorHandoff", "defer", "notifyMirrorCameraReleased", "updateSpecAndCamera", "newCameraId", "newSpec", "signalAtMs", "pauseCameraForHandoff", "onReleased", "updateSpecOnly", "pendingRecovery", "cancelRecovery", "retryTransient", "yieldCamera", "reason", "handleFailure", "id", "e", "", "scheduleRecovery", "delayMs", "scheduleReopenOnCamThread", "ensureCameraOpenOrStreamLocked", "registerAvailabilityCallbackLocked", "unregisterAvailabilityCallbackLocked", "notifyStatus", "msg", "fallbackToSerial", "openCameraLocked", "requestedCamId", "handleBackgroundCameraDeniedLocked", "detail", "startPreviewLocked", "surfaceTexture", "fpsRange", "openGen", "closeCameraLocked", "release", "CachedCameraProfile", "Companion", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotCameraController {
    private static final long AVAILABLE_RESUME_DELAY_MS = 60;
    private static final long BG_DENIED_QUICK_RETRY_MS = 250;
    private static final long CAMERA_OPEN_TIMEOUT_MS = 6000;
    private static final long CLOSE_TIMEOUT_MS = 350;
    private static final long FIRST_FRAME_TIMEOUT_MS = 1000;
    private static final int MAX_FPS = 30;
    public static final long RAPID_SWITCH_DEBOUNCE_MS = 160;
    private static final long STALE_MS = 500;
    private static final long STALL_THRESHOLD_MS = 4800;
    private static final long STARTUP_TIMEOUT_MS = 2500;
    private static final String TAG = "ZCarPlay-BlindSpotCam";
    private static final long WATCHDOG_INTERVAL_MS = 4000;
    private Range<Integer> activeFpsRange;
    private volatile SurfaceTexture activeSurfaceTexture;
    private Function0<Unit> afterClose;
    private final Context appContext;
    private CameraManager.AvailabilityCallback availabilityCallback;
    private volatile boolean awaitingImage;
    private int bgDeniedRetryCount;
    private CameraDevice cameraDevice;
    private final AtomicInteger cameraSequence;
    private CameraCaptureSession captureSession;
    private final Runnable closeDeadline;
    private volatile boolean closed;
    private CameraDevice closingDevice;
    private volatile long cycleConfiguredAtMs;
    private volatile long cycleOpenStartMs;
    private volatile long cycleOpenedAtMs;
    private volatile long cycleReleaseMs;
    private volatile long cycleTriggerAtMs;
    private volatile boolean deferCameraOpen;
    private volatile String desiredCameraId;
    private final Runnable firstFrameCheck;
    private volatile int firstFrameRetries;
    private volatile boolean hasDeliveredAnyFrame;
    private final PluginRuntimeHost host;
    private volatile long lastFrameAtMs;
    private SurfaceTexture lastSessionInput;
    private boolean listening;
    private volatile boolean mirrorHandoffInFlight;
    private final Function1<String, Unit> onCameraStatusChanged;
    private final Function0<Unit> onFirstFrameTimeout;
    private final Function0<Unit> onPermanentBackgroundCameraDenied;
    private final Function2<Integer, Integer, Unit> onPreviewSizeChanged;
    private final Function0<Unit> onYieldTimeout;
    private String openedCameraId;
    private boolean opening;
    private long openingStartedAtMs;
    private Integer overlapGeneration;
    private volatile boolean pausedForHandoff;
    private Integer pendingOpenGeneration;
    private Runnable pendingRecovery;
    private boolean permanentlyDeniedInBackground;
    private volatile BlindSpotPreemptReason preemptReason;
    private final Runnable preemptionDeadline;
    private volatile BlindSpotPreviewSession previewSession;
    private Size previewSize;
    private Surface previewSurface;
    private final BlindSpotRecovery recovery;
    private final Runnable reopenRunnable;
    private SurfaceTexture sessionStartingSurfaceTexture;
    private SurfaceTexture sessionSurfaceTexture;
    private final boolean showOpeningStatus;
    private volatile BlindSpotRenderSpec spec;
    private final BlindSpotStageView stageView;
    private final BlindSpotCameraController$staleFrameCheck$1 staleFrameCheck;
    private final Runnable startupDeadline;
    private final long switchDebounceMs;
    private final Handler uiHandler;
    private final Set<String> unavailableCameras;
    private volatile boolean waitingForRelease;
    private final BlindSpotCameraController$watchdogTick$1 watchdogTick;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, CachedCameraProfile> cachedCameraProfiles = new ConcurrentHashMap<>();
    private static volatile Set<? extends Set<String>> concurrentIds = SetsKt.emptySet();
    private static final ConcurrentHashMap.KeySetView<String, Boolean> serialOnlyCameras = ConcurrentHashMap.newKeySet();
    private static final Lazy<HandlerThread> sharedCamThread$delegate = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda17
        public final Object invoke() {
            return BlindSpotCameraController.sharedCamThread_delegate$lambda$51();
        }
    });
    private static final Lazy<Handler> sharedCamHandler$delegate = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda18
        public final Object invoke() {
            return BlindSpotCameraController.sharedCamHandler_delegate$lambda$52();
        }
    });

    private static final long onFrameSubmitted$lambda$17$elapsed(long j, long j2) {
        if (j2 >= j) {
            return j2 - j;
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v19, types: [com.zcplay.ext.blindspot.BlindSpotCameraController$watchdogTick$1] */
    public BlindSpotCameraController(Context context, BlindSpotStageView blindSpotStageView, String str, BlindSpotRenderSpec blindSpotRenderSpec, PluginRuntimeHost pluginRuntimeHost, long j, boolean z, boolean z2, long j2, Function2<? super Integer, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, boolean z3, Function0<Unit> function0, Function0<Unit> function3, Function0<Unit> function4) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(blindSpotStageView, "stageView");
        Intrinsics.checkNotNullParameter(str, "initialCameraId");
        Intrinsics.checkNotNullParameter(blindSpotRenderSpec, "initialSpec");
        this.appContext = context;
        this.stageView = blindSpotStageView;
        this.host = pluginRuntimeHost;
        this.switchDebounceMs = j;
        this.onPreviewSizeChanged = function2;
        this.onCameraStatusChanged = function1;
        this.showOpeningStatus = z3;
        this.onPermanentBackgroundCameraDenied = function0;
        this.onFirstFrameTimeout = function3;
        this.onYieldTimeout = function4;
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.desiredCameraId = StringsKt.trim(str).toString();
        this.spec = blindSpotRenderSpec;
        this.deferCameraOpen = z;
        this.mirrorHandoffInFlight = z2;
        this.cameraSequence = new AtomicInteger();
        this.startupDeadline = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.startupDeadline$lambda$0(this.f$0);
            }
        };
        this.preemptionDeadline = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.preemptionDeadline$lambda$1(this.f$0);
            }
        };
        this.cycleTriggerAtMs = j2;
        this.firstFrameCheck = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.firstFrameCheck$lambda$3(this.f$0);
            }
        };
        this.openedCameraId = "";
        this.previewSize = new Size(1920, 1536);
        this.preemptReason = BlindSpotPreemptReason.NONE;
        this.recovery = new BlindSpotRecovery();
        this.unavailableCameras = new LinkedHashSet();
        this.closeDeadline = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.closeDeadline$lambda$4(this.f$0);
            }
        };
        this.staleFrameCheck = new BlindSpotCameraController$staleFrameCheck$1(this);
        this.watchdogTick = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$watchdogTick$1
            @Override // java.lang.Runnable
            public void run() {
                String str2;
                if (this.this$0.closed || this.this$0.pausedForHandoff || this.this$0.permanentlyDeniedInBackground) {
                    return;
                }
                if (this.this$0.deferCameraOpen || this.this$0.recovery.getExhausted() || this.this$0.waitingForRelease || this.this$0.pendingRecovery != null || this.this$0.closingDevice != null || this.this$0.afterClose != null) {
                    this.this$0.getCamHandler().postDelayed(this, 4000L);
                    return;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j3 = 0;
                if (this.this$0.opening && this.this$0.openingStartedAtMs > 0) {
                    j3 = jElapsedRealtime - this.this$0.openingStartedAtMs;
                }
                long j4 = j3;
                boolean z4 = true;
                if (this.this$0.activeSurfaceTexture == null) {
                    z4 = false;
                }
                if (BlindSpotCameraControllerKt.fpShouldSideZoneWatchdogReopen(z4, this.this$0.opening, j4, 6000L, (this.this$0.cameraDevice == null || this.this$0.captureSession == null) ? false : true, this.this$0.preemptReason, this.this$0.lastFrameAtMs, jElapsedRealtime, 4800L)) {
                    if (this.this$0.opening) {
                        str2 = "open-timeout(" + j4 + "ms)";
                    } else if (this.this$0.cameraDevice == null) {
                        str2 = "no-device";
                    } else if (this.this$0.captureSession == null) {
                        str2 = "no-session";
                    } else {
                        str2 = "frame-stall(" + (jElapsedRealtime - this.this$0.lastFrameAtMs) + "ms)";
                    }
                    BlindSpotDiagLog.INSTANCE.i(this.this$0.host, "ZCarPlay-BlindSpotCam", "BlindSpot camera #" + this.this$0.desiredCameraId + " watchdog recovery: " + str2);
                    this.this$0.cameraSequence.incrementAndGet();
                    BlindSpotCameraController.coverLostFrame$default(this.this$0, false, z4, null);
                    this.this$0.closeCameraLocked();
                    this.this$0.fpReattemptTransient();
                }
                this.this$0.getCamHandler().postDelayed(this, 4000L);
            }
        };
        this.reopenRunnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.reopenRunnable$lambda$7(this.f$0);
            }
        };
    }

    public /* synthetic */ BlindSpotCameraController(Context context, BlindSpotStageView blindSpotStageView, String str, BlindSpotRenderSpec blindSpotRenderSpec, PluginRuntimeHost pluginRuntimeHost, long j, boolean z, boolean z2, long j2, Function2 function2, Function1 function1, boolean z3, Function0 function0, Function0 function3, Function0 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, blindSpotStageView, str, blindSpotRenderSpec, (i & 16) != 0 ? null : pluginRuntimeHost, (i & 32) != 0 ? 0L : j, (i & 64) != 0 ? false : z, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? SystemClock.elapsedRealtime() : j2, (i & 512) != 0 ? null : function2, (i & 1024) != 0 ? null : function1, (i & 2048) != 0 ? false : z3, (i & 4096) != 0 ? null : function0, (i & 8192) != 0 ? null : function3, (i & 16384) != 0 ? null : function4);
    }

    /* JADX INFO: compiled from: BlindSpotCameraController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotCameraController$CachedCameraProfile;", "", "previewSize", "Landroid/util/Size;", "fpsRange", "Landroid/util/Range;", "", "<init>", "(Landroid/util/Size;Landroid/util/Range;)V", "getPreviewSize", "()Landroid/util/Size;", "getFpsRange", "()Landroid/util/Range;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class CachedCameraProfile {
        private final Range<Integer> fpsRange;
        private final Size previewSize;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CachedCameraProfile copy$default(CachedCameraProfile cachedCameraProfile, Size size, Range range, int i, Object obj) {
            if ((i & 1) != 0) {
                size = cachedCameraProfile.previewSize;
            }
            if ((i & 2) != 0) {
                range = cachedCameraProfile.fpsRange;
            }
            return cachedCameraProfile.copy(size, range);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Size getPreviewSize() {
            return this.previewSize;
        }

        public final Range<Integer> component2() {
            return this.fpsRange;
        }

        public final CachedCameraProfile copy(Size previewSize, Range<Integer> fpsRange) {
            Intrinsics.checkNotNullParameter(previewSize, "previewSize");
            return new CachedCameraProfile(previewSize, fpsRange);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedCameraProfile)) {
                return false;
            }
            CachedCameraProfile cachedCameraProfile = (CachedCameraProfile) other;
            return Intrinsics.areEqual(this.previewSize, cachedCameraProfile.previewSize) && Intrinsics.areEqual(this.fpsRange, cachedCameraProfile.fpsRange);
        }

        public int hashCode() {
            int iHashCode = this.previewSize.hashCode() * 31;
            Range<Integer> range = this.fpsRange;
            return iHashCode + (range == null ? 0 : range.hashCode());
        }

        public String toString() {
            return "CachedCameraProfile(previewSize=" + this.previewSize + ", fpsRange=" + this.fpsRange + ")";
        }

        public CachedCameraProfile(Size size, Range<Integer> range) {
            Intrinsics.checkNotNullParameter(size, "previewSize");
            this.previewSize = size;
            this.fpsRange = range;
        }

        public final Size getPreviewSize() {
            return this.previewSize;
        }

        public final Range<Integer> fpFetchFpsEndurance() {
            return this.fpsRange;
        }
    }

    /* JADX INFO: compiled from: BlindSpotCameraController.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\u001c\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050/J\u0018\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00170\u0017X\u0082\u000e¢\u0006\u0002\n\u0000RN\u0010\u0018\u001aB\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u001b0\u001b \u001a* \u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u001b0\u001b\u0018\u00010\u00190\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b'\u0010(¨\u00064"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotCameraController$Companion;", "", "<init>", "()V", "TAG", "", "MAX_FPS", "", "FIRST_FRAME_TIMEOUT_MS", "", "STARTUP_TIMEOUT_MS", "WATCHDOG_INTERVAL_MS", "STALL_THRESHOLD_MS", "CAMERA_OPEN_TIMEOUT_MS", "RAPID_SWITCH_DEBOUNCE_MS", "BG_DENIED_QUICK_RETRY_MS", "AVAILABLE_RESUME_DELAY_MS", "CLOSE_TIMEOUT_MS", "STALE_MS", "cachedCameraProfiles", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/zcplay/ext/blindspot/BlindSpotCameraController$CachedCameraProfile;", "concurrentIds", "", "serialOnlyCameras", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "", "canOverlapHandoff", "target", "mirror", "sharedCamThread", "Landroid/os/HandlerThread;", "getSharedCamThread", "()Landroid/os/HandlerThread;", "sharedCamThread$delegate", "Lkotlin/Lazy;", "sharedCamHandler", "Landroid/os/Handler;", "getSharedCamHandler", "()Landroid/os/Handler;", "sharedCamHandler$delegate", "preWarmCameraProfiles", "", "context", "Landroid/content/Context;", "cameraIds", "", "resolveCameraProfileStatic", "cm", "Landroid/hardware/camera2/CameraManager;", "camId", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean fpOpCanOverlapHandoff(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "target");
            Intrinsics.checkNotNullParameter(str2, "mirror");
            return !BlindSpotCameraController.serialOnlyCameras.contains(str) && BlindSpotCameraControllerKt.fpShouldParallelEnterSideZoneDuringFlipHan(str, str2, BlindSpotCameraController.concurrentIds);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final HandlerThread fpFetchSharedCamWorker() {
            return (HandlerThread) BlindSpotCameraController.sharedCamThread$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Handler fpFetchSharedCamProc() {
            return (Handler) BlindSpotCameraController.sharedCamHandler$delegate.getValue();
        }

        public final void fpPreWarmLensProfiles(Context context, Collection<String> collection) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(collection, "cameraIds");
            final Context applicationContext = context.getApplicationContext();
            Collection<String> collection2 = collection;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection2, 10));
            Iterator<T> it = collection2.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            final List listDistinct = CollectionsKt.distinct(arrayList2);
            if (listDistinct.isEmpty()) {
                return;
            }
            fpFetchSharedCamProc().post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$Companion$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotCameraController.Companion.preWarmCameraProfiles$lambda$4(applicationContext, listDistinct);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void preWarmCameraProfiles$lambda$4(Context context, List list) {
            Set setEmptySet;
            Object obj;
            Object systemService = context.getSystemService("camera");
            CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
            if (cameraManager == null) {
                return;
            }
            Companion companion = BlindSpotCameraController.INSTANCE;
            if (Build.VERSION.SDK_INT >= BlindSpotCameraController.MAX_FPS) {
                Companion companion2 = BlindSpotCameraController.INSTANCE;
                try {
                    Result.Companion companion3 = Result.Companion;
                    Set<Set<String>> concurrentCameraIds = cameraManager.getConcurrentCameraIds();
                    Intrinsics.checkNotNullExpressionValue(concurrentCameraIds, "getConcurrentCameraIds(...)");
                    Set<Set<String>> set = concurrentCameraIds;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        Set set2 = (Set) it.next();
                        Intrinsics.checkNotNull(set2);
                        arrayList.add(CollectionsKt.toSet(set2));
                    }
                    obj = Result.constructor-impl(CollectionsKt.toSet(arrayList));
                } catch (Throwable th) {
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Set setEmptySet2 = SetsKt.emptySet();
                if (Result.isFailure-impl(obj)) {
                    obj = setEmptySet2;
                }
                setEmptySet = (Set) obj;
            } else {
                setEmptySet = SetsKt.emptySet();
            }
            BlindSpotCameraController.concurrentIds = setEmptySet;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (!BlindSpotCameraController.cachedCameraProfiles.containsKey(str)) {
                    BlindSpotCameraController.INSTANCE.fpLocateLensProfileStatic(cameraManager, str);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final CachedCameraProfile fpLocateLensProfileStatic(CameraManager cameraManager, String str) {
            Object obj;
            Object obj2;
            Object obj3;
            Range range;
            Range[] rangeArr;
            CachedCameraProfile cachedCameraProfile = (CachedCameraProfile) BlindSpotCameraController.cachedCameraProfiles.get(str);
            if (cachedCameraProfile != null) {
                return cachedCameraProfile;
            }
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                obj = Result.constructor-impl(cameraManager.getCameraCharacteristics(str));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            CameraCharacteristics cameraCharacteristics = (CameraCharacteristics) obj;
            try {
                Result.Companion companion4 = Result.Companion;
                Companion companion5 = this;
                StreamConfigurationMap streamConfigurationMap = cameraCharacteristics != null ? (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP) : null;
                Size[] outputSizes = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : null;
                if (outputSizes == null) {
                    outputSizes = new Size[0];
                }
                ArrayList arrayList = new ArrayList(outputSizes.length);
                for (Size size : outputSizes) {
                    arrayList.add(TuplesKt.to(Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight())));
                }
                Pair pairSelectBestBlindSpotPreviewDimensions$default = BlindSpotCameraControllerKt.selectBestBlindSpotPreviewDimensions$default(arrayList, 0, 0, 6, null);
                obj2 = Result.constructor-impl(new Size(((Number) pairSelectBestBlindSpotPreviewDimensions$default.component1()).intValue(), ((Number) pairSelectBestBlindSpotPreviewDimensions$default.component2()).intValue()));
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Size size2 = new Size(1920, 1536);
            if (Result.isFailure-impl(obj2)) {
                obj2 = size2;
            }
            Size size3 = (Size) obj2;
            try {
                Result.Companion companion7 = Result.Companion;
                Companion companion8 = this;
                if (cameraCharacteristics != null && (rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) != null) {
                    ArrayList arrayList2 = new ArrayList(rangeArr.length);
                    for (Range range2 : rangeArr) {
                        arrayList2.add(TuplesKt.to(range2.getLower(), range2.getUpper()));
                    }
                    Pair<Integer, Integer> pairFpSelectBestSideZoneFpsEndurance = BlindSpotCameraControllerKt.fpSelectBestSideZoneFpsEndurance(arrayList2, BlindSpotCameraController.MAX_FPS);
                    range = pairFpSelectBestSideZoneFpsEndurance == null ? null : new Range((Comparable) pairFpSelectBestSideZoneFpsEndurance.getFirst(), (Comparable) pairFpSelectBestSideZoneFpsEndurance.getSecond());
                }
                obj3 = Result.constructor-impl(range);
            } catch (Throwable th3) {
                Result.Companion companion9 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            Range range3 = (Range) (Result.isFailure-impl(obj3) ? null : obj3);
            CachedCameraProfile cachedCameraProfile2 = new CachedCameraProfile(size3, range3);
            if (cameraCharacteristics != null && range3 != null) {
                BlindSpotCameraController.cachedCameraProfiles.put(str, cachedCameraProfile2);
            }
            return cachedCameraProfile2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandlerThread sharedCamThread_delegate$lambda$51() {
        HandlerThread handlerThread = new HandlerThread("zcarplay-blindspot-cam", -1);
        handlerThread.start();
        return handlerThread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler sharedCamHandler_delegate$lambda$52() {
        return new Handler(INSTANCE.fpFetchSharedCamWorker().getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getCamHandler() {
        return INSTANCE.fpFetchSharedCamProc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCameraGeneration() {
        return this.cameraSequence.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startupDeadline$lambda$0(BlindSpotCameraController blindSpotCameraController) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || !blindSpotCameraController.awaitingImage) {
            return;
        }
        BlindSpotPreemptReason blindSpotPreemptReason = blindSpotCameraController.preemptReason;
        BlindSpotPreviewSession blindSpotPreviewSession = blindSpotCameraController.previewSession;
        if (!BlindSpotCameraControllerKt.fpShouldAbortSideZoneStartup(blindSpotPreemptReason, blindSpotPreviewSession != null ? Long.valueOf(blindSpotPreviewSession.getFirstFrameAtMs()) : null)) {
            if (blindSpotCameraController.preemptReason != BlindSpotPreemptReason.NONE) {
                blindSpotCameraController.uiHandler.removeCallbacks(blindSpotCameraController.preemptionDeadline);
                blindSpotCameraController.uiHandler.postDelayed(blindSpotCameraController.preemptionDeadline, 1500L);
                return;
            }
            return;
        }
        BlindSpotDiagLog.INSTANCE.i(blindSpotCameraController.host, TAG, "Preview startup timeout cam=" + blindSpotCameraController.desiredCameraId + " gen=" + blindSpotCameraController.getCameraGeneration());
        if (!blindSpotCameraController.waitingForRelease) {
            Function0<Unit> function0 = blindSpotCameraController.onFirstFrameTimeout;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Function0<Unit> function1 = blindSpotCameraController.onYieldTimeout;
        if (function1 == null) {
            function1 = blindSpotCameraController.onFirstFrameTimeout;
        }
        if (function1 != null) {
            function1.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void preemptionDeadline$lambda$1(BlindSpotCameraController blindSpotCameraController) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff) {
            return;
        }
        BlindSpotPreviewSession blindSpotPreviewSession = blindSpotCameraController.previewSession;
        if ((blindSpotPreviewSession != null ? blindSpotPreviewSession.getFirstFrameAtMs() : 0L) == 0) {
            Function0<Unit> function0 = blindSpotCameraController.onYieldTimeout;
            if (function0 == null) {
                function0 = blindSpotCameraController.onFirstFrameTimeout;
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    private final void fpAwaitForBitmap() {
        this.awaitingImage = true;
        this.uiHandler.removeCallbacks(this.staleFrameCheck);
        this.uiHandler.removeCallbacks(this.startupDeadline);
        this.uiHandler.removeCallbacks(this.preemptionDeadline);
        if (this.onFirstFrameTimeout != null) {
            this.uiHandler.postDelayed(this.startupDeadline, STARTUP_TIMEOUT_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void firstFrameCheck$lambda$3(final BlindSpotCameraController blindSpotCameraController) {
        final BlindSpotPreviewSession blindSpotPreviewSession = blindSpotCameraController.previewSession;
        if (blindSpotPreviewSession == null || blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || blindSpotPreviewSession.getFirstFrameAtMs() != 0) {
            return;
        }
        int cameraGeneration = blindSpotCameraController.getCameraGeneration();
        String str = blindSpotCameraController.desiredCameraId;
        SurfaceTexture surfaceTexture = blindSpotCameraController.activeSurfaceTexture;
        if (surfaceTexture != null && blindSpotPreviewSession.accepts(cameraGeneration, str, surfaceTexture)) {
            BlindSpotDiagLog.INSTANCE.i(blindSpotCameraController.host, TAG, "First frame timeout cam=" + blindSpotCameraController.desiredCameraId + " gen=" + blindSpotCameraController.getCameraGeneration() + " retry=" + blindSpotCameraController.firstFrameRetries);
            int i = blindSpotCameraController.firstFrameRetries;
            blindSpotCameraController.firstFrameRetries = i + 1;
            if (i == 0) {
                blindSpotCameraController.closeCameraLocked();
                blindSpotCameraController.fpReattemptTransient();
            } else if (blindSpotCameraController.onFirstFrameTimeout != null) {
                blindSpotCameraController.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        BlindSpotCameraController.firstFrameCheck$lambda$3$lambda$2(this.f$0, blindSpotPreviewSession);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void firstFrameCheck$lambda$3$lambda$2(BlindSpotCameraController blindSpotCameraController, BlindSpotPreviewSession blindSpotPreviewSession) {
        if (!blindSpotCameraController.closed && !blindSpotCameraController.pausedForHandoff && blindSpotCameraController.previewSession == blindSpotPreviewSession && blindSpotPreviewSession.getGeneration() == blindSpotCameraController.getCameraGeneration() && blindSpotPreviewSession.getFirstFrameAtMs() == 0) {
            blindSpotCameraController.onFirstFrameTimeout.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void closeDeadline$lambda$4(BlindSpotCameraController blindSpotCameraController) {
        BlindSpotDiagLog.INSTANCE.i(blindSpotCameraController.host, TAG, "Camera close callback timeout; checking pending handoff");
        blindSpotCameraController.closingDevice = null;
        blindSpotCameraController.pendingOpenGeneration = null;
        blindSpotCameraController.fpFinishShut();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpFinishShut() {
        if (this.closingDevice == null && this.pendingOpenGeneration == null) {
            getCamHandler().removeCallbacks(this.closeDeadline);
            Function0<Unit> function0 = this.afterClose;
            this.afterClose = null;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    private final void fpAfterNodeDrop(Function0<Unit> function0) {
        if (this.closingDevice == null && this.pendingOpenGeneration == null) {
            function0.invoke();
            return;
        }
        this.afterClose = function0;
        getCamHandler().removeCallbacks(this.closeDeadline);
        getCamHandler().postDelayed(this.closeDeadline, CLOSE_TIMEOUT_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpRetireNode(CameraDevice cameraDevice) {
        this.closingDevice = cameraDevice;
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotCameraController blindSpotCameraController = this;
            cameraDevice.close();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        getCamHandler().removeCallbacks(this.closeDeadline);
        getCamHandler().postDelayed(this.closeDeadline, CLOSE_TIMEOUT_MS);
    }

    static /* synthetic */ void coverLostFrame$default(BlindSpotCameraController blindSpotCameraController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        blindSpotCameraController.fpCoverLostSlice(z);
    }

    private final void fpCoverLostSlice(final boolean z) {
        BlindSpotPreviewSession blindSpotPreviewSession = this.previewSession;
        this.recovery.fpOpNoteStream(blindSpotPreviewSession != null ? Long.valueOf(blindSpotPreviewSession.getFirstFrameAtMs()) : null, this.lastFrameAtMs);
        this.previewSession = null;
        this.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.coverLostFrame$lambda$6(this.f$0, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void coverLostFrame$lambda$6(BlindSpotCameraController blindSpotCameraController, boolean z) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff) {
            return;
        }
        BlindSpotPreviewSession blindSpotPreviewSession = blindSpotCameraController.previewSession;
        if ((blindSpotPreviewSession != null ? blindSpotPreviewSession.getFirstFrameAtMs() : 0L) > 0) {
            return;
        }
        blindSpotCameraController.uiHandler.removeCallbacks(blindSpotCameraController.staleFrameCheck);
        blindSpotCameraController.stageView.getRenderer().fpConcealUnavailableOrigin();
        if (blindSpotCameraController.awaitingImage) {
            return;
        }
        if (z && blindSpotCameraController.onFirstFrameTimeout != null) {
            blindSpotCameraController.awaitingImage = true;
            blindSpotCameraController.uiHandler.removeCallbacks(blindSpotCameraController.preemptionDeadline);
            blindSpotCameraController.uiHandler.postDelayed(blindSpotCameraController.preemptionDeadline, 1500L);
            return;
        }
        blindSpotCameraController.fpAwaitForBitmap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reopenRunnable$lambda$7(BlindSpotCameraController blindSpotCameraController) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || blindSpotCameraController.deferCameraOpen) {
            return;
        }
        String str = blindSpotCameraController.desiredCameraId;
        if (StringsKt.isBlank(str)) {
            blindSpotCameraController.closeCameraLocked();
        } else {
            blindSpotCameraController.closeCameraLocked();
            blindSpotCameraController.openCameraLocked(str);
        }
    }

    public final void attach() {
        this.stageView.getRenderer().fpAssignAcceptsIn(new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda28
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BlindSpotCameraController.attach$lambda$8(this.f$0, (SurfaceTexture) obj));
            }
        });
        fpAwaitForBitmap();
        this.stageView.fpPatchSideZonePaintSpec(this.spec);
        this.stageView.fpAssignSurfaceCallbacks(new Function3() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda29
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BlindSpotCameraController.attach$lambda$11(this.f$0, (SurfaceTexture) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, new Function2() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda30
            public final Object invoke(Object obj, Object obj2) {
                return BlindSpotCameraController.attach$lambda$12(((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda31
            public final Object invoke() {
                return BlindSpotCameraController.attach$lambda$14(this.f$0);
            }
        }, new AnonymousClass5(this));
        SurfaceTexture surfaceTextureFpActiveSurfaceTexture = this.stageView.fpActiveSurfaceTexture();
        if (surfaceTextureFpActiveSurfaceTexture != null) {
            this.activeSurfaceTexture = surfaceTextureFpActiveSurfaceTexture;
            this.lastFrameAtMs = SystemClock.elapsedRealtime();
        }
        getCamHandler().post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.attach$lambda$16(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attach$lambda$8(BlindSpotCameraController blindSpotCameraController, SurfaceTexture surfaceTexture) {
        BlindSpotPreviewSession blindSpotPreviewSession;
        Intrinsics.checkNotNullParameter(surfaceTexture, "input");
        return (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || surfaceTexture != blindSpotCameraController.activeSurfaceTexture || (blindSpotPreviewSession = blindSpotCameraController.previewSession) == null || !blindSpotPreviewSession.accepts(blindSpotCameraController.getCameraGeneration(), blindSpotCameraController.desiredCameraId, surfaceTexture)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attach$lambda$11(final BlindSpotCameraController blindSpotCameraController, final SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        if (blindSpotCameraController.closed) {
            return Unit.INSTANCE;
        }
        blindSpotCameraController.activeSurfaceTexture = surfaceTexture;
        blindSpotCameraController.lastFrameAtMs = SystemClock.elapsedRealtime();
        if (!blindSpotCameraController.closed && !blindSpotCameraController.pausedForHandoff) {
            blindSpotCameraController.getCamHandler().post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotCameraController.attach$lambda$11$lambda$10(this.f$0, surfaceTexture);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$11$lambda$10(BlindSpotCameraController blindSpotCameraController, SurfaceTexture surfaceTexture) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || blindSpotCameraController.activeSurfaceTexture != surfaceTexture || blindSpotCameraController.deferCameraOpen || blindSpotCameraController.permanentlyDeniedInBackground || blindSpotCameraController.recovery.getExhausted() || blindSpotCameraController.waitingForRelease || blindSpotCameraController.pendingRecovery != null) {
            return;
        }
        String str = blindSpotCameraController.desiredCameraId;
        if (StringsKt.isBlank(str)) {
            return;
        }
        CameraDevice cameraDevice = blindSpotCameraController.cameraDevice;
        if (cameraDevice != null && Intrinsics.areEqual(blindSpotCameraController.openedCameraId, str)) {
            if ((blindSpotCameraController.captureSession == null || blindSpotCameraController.sessionSurfaceTexture != surfaceTexture) && blindSpotCameraController.sessionStartingSurfaceTexture != surfaceTexture) {
                try {
                    Result.Companion companion = Result.Companion;
                    surfaceTexture.setDefaultBufferSize(blindSpotCameraController.previewSize.getWidth(), blindSpotCameraController.previewSize.getHeight());
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                blindSpotCameraController.startPreviewLocked(cameraDevice, surfaceTexture, blindSpotCameraController.activeFpsRange, blindSpotCameraController.getCameraGeneration(), str);
                return;
            }
            return;
        }
        if (!blindSpotCameraController.opening && blindSpotCameraController.pendingRecovery == null && blindSpotCameraController.preemptReason == BlindSpotPreemptReason.NONE) {
            blindSpotCameraController.fpGuardLensEnterOrStreamLocked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attach$lambda$12(int i, int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attach$lambda$14(final BlindSpotCameraController blindSpotCameraController) {
        blindSpotCameraController.activeSurfaceTexture = null;
        blindSpotCameraController.cameraSequence.incrementAndGet();
        blindSpotCameraController.getCamHandler().removeCallbacks(blindSpotCameraController.reopenRunnable);
        blindSpotCameraController.getCamHandler().post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.closeCameraLocked();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.zcplay.ext.blindspot.BlindSpotCameraController$attach$5, reason: invalid class name */
    /* JADX INFO: compiled from: BlindSpotCameraController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<SurfaceTexture, Unit> {
        AnonymousClass5(Object obj) {
            super(1, obj, BlindSpotCameraController.class, "onFrameSubmitted", "onFrameSubmitted(Landroid/graphics/SurfaceTexture;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((SurfaceTexture) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(SurfaceTexture surfaceTexture) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "p0");
            ((BlindSpotCameraController) this.receiver).onFrameSubmitted(surfaceTexture);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$16(final BlindSpotCameraController blindSpotCameraController) {
        if (blindSpotCameraController.closed) {
            return;
        }
        blindSpotCameraController.registerAvailabilityCallbackLocked();
        blindSpotCameraController.getCamHandler().removeCallbacks(blindSpotCameraController.watchdogTick);
        blindSpotCameraController.getCamHandler().postDelayed(blindSpotCameraController.watchdogTick, WATCHDOG_INTERVAL_MS);
        blindSpotCameraController.getCamHandler().post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.attach$lambda$16$lambda$15(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$16$lambda$15(BlindSpotCameraController blindSpotCameraController) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || blindSpotCameraController.deferCameraOpen || StringsKt.isBlank(blindSpotCameraController.desiredCameraId)) {
            return;
        }
        blindSpotCameraController.fpGuardLensEnterOrStreamLocked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFrameSubmitted(final SurfaceTexture input) {
        final BlindSpotPreviewSession blindSpotPreviewSession = this.previewSession;
        if (blindSpotPreviewSession == null || this.closed || this.pausedForHandoff || this.activeSurfaceTexture != input || !blindSpotPreviewSession.accepts(getCameraGeneration(), this.desiredCameraId, input)) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.lastFrameAtMs = jElapsedRealtime;
        this.hasDeliveredAnyFrame = true;
        if (blindSpotPreviewSession.getFirstFrameAtMs() != 0) {
            return;
        }
        blindSpotPreviewSession.fpAssignInitialSliceAtMs(jElapsedRealtime);
        this.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.onFrameSubmitted$lambda$17(this.f$0, blindSpotPreviewSession, input, jElapsedRealtime);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFrameSubmitted$lambda$17(BlindSpotCameraController blindSpotCameraController, BlindSpotPreviewSession blindSpotPreviewSession, SurfaceTexture surfaceTexture, long j) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || blindSpotCameraController.previewSession != blindSpotPreviewSession || !blindSpotPreviewSession.accepts(blindSpotCameraController.getCameraGeneration(), blindSpotCameraController.desiredCameraId, surfaceTexture)) {
            return;
        }
        blindSpotCameraController.awaitingImage = false;
        blindSpotCameraController.uiHandler.removeCallbacks(blindSpotCameraController.startupDeadline);
        blindSpotCameraController.uiHandler.removeCallbacks(blindSpotCameraController.preemptionDeadline);
        blindSpotCameraController.firstFrameRetries = 0;
        blindSpotCameraController.fpSignalState(null);
        blindSpotCameraController.stageView.revealCameraFrame();
        blindSpotCameraController.uiHandler.removeCallbacks(blindSpotCameraController.staleFrameCheck);
        blindSpotCameraController.uiHandler.postDelayed(blindSpotCameraController.staleFrameCheck, STALE_MS);
        long j2 = blindSpotCameraController.cycleTriggerAtMs;
        BlindSpotDiagLog.INSTANCE.i(blindSpotCameraController.host, TAG, "Camera #" + blindSpotPreviewSession.getCameraId() + " first frame in " + onFrameSubmitted$lambda$17$elapsed(j2, j) + "ms (opened=" + onFrameSubmitted$lambda$17$elapsed(j2, blindSpotCameraController.cycleOpenedAtMs) + "ms, configured=" + onFrameSubmitted$lambda$17$elapsed(j2, blindSpotCameraController.cycleConfiguredAtMs) + "ms) openStartMs=" + onFrameSubmitted$lambda$17$elapsed(j2, blindSpotCameraController.cycleOpenStartMs) + " mirrorReleasedMs=" + onFrameSubmitted$lambda$17$elapsed(j2, blindSpotCameraController.cycleReleaseMs) + " gen=" + blindSpotPreviewSession.getGeneration());
    }

    public final void fpStageFlipHandoff(boolean z) {
        if (this.pausedForHandoff) {
            this.mirrorHandoffInFlight = true;
            this.deferCameraOpen = z;
        }
    }

    public final void fpSignalFlipLensReleased() {
        if (this.closed) {
            return;
        }
        this.cycleReleaseMs = SystemClock.elapsedRealtime();
        getCamHandler().post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.notifyMirrorCameraReleased$lambda$19(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyMirrorCameraReleased$lambda$19(BlindSpotCameraController blindSpotCameraController) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff) {
            return;
        }
        boolean z = blindSpotCameraController.deferCameraOpen;
        blindSpotCameraController.deferCameraOpen = false;
        blindSpotCameraController.mirrorHandoffInFlight = false;
        String str = blindSpotCameraController.desiredCameraId;
        if (StringsKt.isBlank(str)) {
            return;
        }
        CameraDevice cameraDevice = blindSpotCameraController.cameraDevice;
        SurfaceTexture surfaceTexture = blindSpotCameraController.activeSurfaceTexture;
        if (cameraDevice != null && Intrinsics.areEqual(blindSpotCameraController.openedCameraId, str)) {
            if (blindSpotCameraController.captureSession != null || surfaceTexture == null || blindSpotCameraController.sessionStartingSurfaceTexture == surfaceTexture) {
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                surfaceTexture.setDefaultBufferSize(blindSpotCameraController.previewSize.getWidth(), blindSpotCameraController.previewSize.getHeight());
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            blindSpotCameraController.startPreviewLocked(cameraDevice, surfaceTexture, blindSpotCameraController.activeFpsRange, blindSpotCameraController.getCameraGeneration(), str);
            return;
        }
        if (blindSpotCameraController.opening || blindSpotCameraController.waitingForRelease || blindSpotCameraController.recovery.getExhausted() || blindSpotCameraController.permanentlyDeniedInBackground || blindSpotCameraController.pendingRecovery != null) {
            return;
        }
        if (z || cameraDevice == null) {
            blindSpotCameraController.preemptReason = BlindSpotPreemptReason.NONE;
            blindSpotCameraController.recovery.reset();
            blindSpotCameraController.waitingForRelease = false;
            blindSpotCameraController.bgDeniedRetryCount = 0;
            blindSpotCameraController.permanentlyDeniedInBackground = false;
            blindSpotCameraController.fpGuardLensEnterOrStreamLocked();
        }
    }

    public static /* synthetic */ void updateSpecAndCamera$default(BlindSpotCameraController blindSpotCameraController, String str, BlindSpotRenderSpec blindSpotRenderSpec, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 0;
        }
        blindSpotCameraController.fpPatchSpecAndLens(str, blindSpotRenderSpec, j);
    }

    public final void fpPatchSpecAndLens(String str, BlindSpotRenderSpec blindSpotRenderSpec, long j) {
        Intrinsics.checkNotNullParameter(str, "newCameraId");
        Intrinsics.checkNotNullParameter(blindSpotRenderSpec, "newSpec");
        if (this.closed) {
            return;
        }
        boolean z = this.pausedForHandoff;
        this.pausedForHandoff = false;
        final String string = StringsKt.trim(str).toString();
        if (z || !Intrinsics.areEqual(string, this.desiredCameraId)) {
            this.cameraSequence.incrementAndGet();
            this.previewSession = null;
            this.firstFrameRetries = 0;
            this.uiHandler.removeCallbacks(this.staleFrameCheck);
            Long lValueOf = Long.valueOf(j);
            Long l = lValueOf.longValue() > 0 ? lValueOf : null;
            this.cycleTriggerAtMs = l != null ? l.longValue() : SystemClock.elapsedRealtime();
            this.cycleReleaseMs = 0L;
            this.cycleOpenStartMs = 0L;
            this.cycleOpenedAtMs = 0L;
            this.cycleConfiguredAtMs = 0L;
            if (string.length() > 0) {
                fpAwaitForBitmap();
                this.stageView.beginCameraSwitch();
            }
        }
        this.spec = blindSpotRenderSpec;
        this.stageView.fpPatchSideZonePaintSpec(blindSpotRenderSpec);
        if (z) {
            this.desiredCameraId = string;
            getCamHandler().post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda23
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotCameraController.updateSpecAndCamera$lambda$21(this.f$0);
                }
            });
        } else {
            if (Intrinsics.areEqual(string, this.desiredCameraId)) {
                return;
            }
            this.desiredCameraId = string;
            getCamHandler().post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotCameraController.updateSpecAndCamera$lambda$22(this.f$0, string);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateSpecAndCamera$lambda$21(BlindSpotCameraController blindSpotCameraController) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff) {
            return;
        }
        blindSpotCameraController.preemptReason = BlindSpotPreemptReason.NONE;
        blindSpotCameraController.recovery.reset();
        blindSpotCameraController.waitingForRelease = false;
        blindSpotCameraController.bgDeniedRetryCount = 0;
        blindSpotCameraController.permanentlyDeniedInBackground = false;
        blindSpotCameraController.registerAvailabilityCallbackLocked();
        blindSpotCameraController.getCamHandler().removeCallbacks(blindSpotCameraController.watchdogTick);
        blindSpotCameraController.getCamHandler().postDelayed(blindSpotCameraController.watchdogTick, WATCHDOG_INTERVAL_MS);
        if (blindSpotCameraController.deferCameraOpen) {
            return;
        }
        blindSpotCameraController.scheduleReopenOnCamThread(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateSpecAndCamera$lambda$22(BlindSpotCameraController blindSpotCameraController, String str) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || !Intrinsics.areEqual(str, blindSpotCameraController.desiredCameraId)) {
            return;
        }
        blindSpotCameraController.preemptReason = BlindSpotPreemptReason.NONE;
        blindSpotCameraController.recovery.reset();
        blindSpotCameraController.waitingForRelease = false;
        blindSpotCameraController.bgDeniedRetryCount = 0;
        blindSpotCameraController.permanentlyDeniedInBackground = false;
        if (blindSpotCameraController.mirrorHandoffInFlight) {
            blindSpotCameraController.deferCameraOpen = true;
            blindSpotCameraController.getCamHandler().removeCallbacks(blindSpotCameraController.reopenRunnable);
            blindSpotCameraController.closeCameraLocked();
        } else {
            if (blindSpotCameraController.deferCameraOpen) {
                return;
            }
            blindSpotCameraController.scheduleReopenOnCamThread(StringsKt.isBlank(str) ? 0L : blindSpotCameraController.switchDebounceMs);
        }
    }

    public final void pauseCameraForHandoff(final Function0<Unit> onReleased) {
        Intrinsics.checkNotNullParameter(onReleased, "onReleased");
        if (this.closed) {
            this.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    onReleased.invoke();
                }
            });
            return;
        }
        this.pausedForHandoff = true;
        this.awaitingImage = false;
        this.uiHandler.removeCallbacks(this.staleFrameCheck);
        this.uiHandler.removeCallbacks(this.startupDeadline);
        this.uiHandler.removeCallbacks(this.preemptionDeadline);
        this.mirrorHandoffInFlight = false;
        this.deferCameraOpen = false;
        this.cameraSequence.incrementAndGet();
        getCamHandler().removeCallbacks(this.reopenRunnable);
        getCamHandler().removeCallbacks(this.watchdogTick);
        getCamHandler().post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.pauseCameraForHandoff$lambda$26(this.f$0, onReleased);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pauseCameraForHandoff$lambda$26(final BlindSpotCameraController blindSpotCameraController, final Function0 function0) {
        blindSpotCameraController.unregisterAvailabilityCallbackLocked();
        blindSpotCameraController.closeCameraLocked();
        blindSpotCameraController.preemptReason = BlindSpotPreemptReason.NONE;
        blindSpotCameraController.fpAfterNodeDrop(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda10
            public final Object invoke() {
                return BlindSpotCameraController.pauseCameraForHandoff$lambda$26$lambda$25(this.f$0, function0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pauseCameraForHandoff$lambda$26$lambda$25(BlindSpotCameraController blindSpotCameraController, final Function0 function0) {
        blindSpotCameraController.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
        return Unit.INSTANCE;
    }

    public final void fpPatchSpecOnly(BlindSpotRenderSpec blindSpotRenderSpec) {
        Intrinsics.checkNotNullParameter(blindSpotRenderSpec, "newSpec");
        if (this.closed) {
            return;
        }
        this.spec = blindSpotRenderSpec;
        this.stageView.fpPatchSideZonePaintSpec(blindSpotRenderSpec);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelRecovery() {
        Runnable runnable = this.pendingRecovery;
        if (runnable != null) {
            getCamHandler().removeCallbacks(runnable);
        }
        this.pendingRecovery = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpReattemptTransient() {
        if (this.closed || this.pausedForHandoff || this.deferCameraOpen || this.permanentlyDeniedInBackground || this.waitingForRelease || this.pendingRecovery != null) {
            return;
        }
        Long lFpTransientWait = this.recovery.fpTransientWait();
        BlindSpotDiagLog.INSTANCE.i(this.host, TAG, "Preview retry cam=" + this.desiredCameraId + " delayMs=" + (lFpTransientWait == null ? "stop" : lFpTransientWait));
        if (lFpTransientWait != null) {
            scheduleRecovery(lFpTransientWait.longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpYieldLens(BlindSpotPreemptReason blindSpotPreemptReason) {
        fpCoverLostSlice(true);
        this.preemptReason = blindSpotPreemptReason;
        this.waitingForRelease = true;
        this.recovery.fpAwaitForOwner();
        closeCameraLocked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpProcessFailure(String str, Throwable th) {
        if (this.closed || this.pausedForHandoff || !Intrinsics.areEqual(str, this.desiredCameraId)) {
            return;
        }
        CameraAccessException cameraAccessException = th instanceof CameraAccessException ? (CameraAccessException) th : null;
        Integer numValueOf = cameraAccessException != null ? Integer.valueOf(cameraAccessException.getReason()) : null;
        if (BlindSpotCameraControllerKt.fpVerifySideZoneBgLensDeniedThrowable(th)) {
            coverLostFrame$default(this, false, 1, null);
            closeCameraLocked();
            String simpleName = th.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            fpProcessBgLensDeniedLocked(str, simpleName);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 5) {
            fpYieldLens(BlindSpotPreemptReason.MAX_CAMERAS_IN_USE);
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == 4) || (numValueOf != null && numValueOf.intValue() == 2)) {
            fpYieldLens(BlindSpotPreemptReason.SINGLE_CAMERA_IN_USE);
            return;
        }
        coverLostFrame$default(this, false, 1, null);
        closeCameraLocked();
        fpReattemptTransient();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleRecovery(long delayMs) {
        if (this.closed || this.pausedForHandoff || this.deferCameraOpen || this.permanentlyDeniedInBackground || this.pendingRecovery != null || this.opening || this.cameraDevice != null) {
            return;
        }
        final int cameraGeneration = getCameraGeneration();
        final String str = this.desiredCameraId;
        Runnable runnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.scheduleRecovery$lambda$28(this.f$0, cameraGeneration, str);
            }
        };
        this.pendingRecovery = runnable;
        getCamHandler().postDelayed(runnable, delayMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleRecovery$lambda$28(BlindSpotCameraController blindSpotCameraController, int i, String str) {
        blindSpotCameraController.pendingRecovery = null;
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || blindSpotCameraController.deferCameraOpen || blindSpotCameraController.permanentlyDeniedInBackground || i != blindSpotCameraController.getCameraGeneration() || !Intrinsics.areEqual(str, blindSpotCameraController.desiredCameraId) || StringsKt.isBlank(str) || blindSpotCameraController.opening || blindSpotCameraController.cameraDevice != null || blindSpotCameraController.recovery.getExhausted()) {
            return;
        }
        if (blindSpotCameraController.waitingForRelease) {
            if (blindSpotCameraController.unavailableCameras.contains(str)) {
                return;
            } else {
                blindSpotCameraController.preemptReason = BlindSpotPreemptReason.NONE;
            }
        }
        blindSpotCameraController.fpGuardLensEnterOrStreamLocked();
    }

    private final void scheduleReopenOnCamThread(long delayMs) {
        if (this.closed || this.pausedForHandoff || this.deferCameraOpen) {
            return;
        }
        getCamHandler().removeCallbacks(this.reopenRunnable);
        if (delayMs <= 0) {
            getCamHandler().post(this.reopenRunnable);
        } else {
            getCamHandler().postDelayed(this.reopenRunnable, delayMs);
        }
    }

    private final void fpGuardLensEnterOrStreamLocked() {
        if (this.listening && !this.closed && !this.pausedForHandoff && !this.deferCameraOpen && !this.permanentlyDeniedInBackground && !this.recovery.getExhausted() && this.pendingRecovery == null && this.preemptReason == BlindSpotPreemptReason.NONE) {
            String str = this.desiredCameraId;
            if (StringsKt.isBlank(str)) {
                closeCameraLocked();
                return;
            }
            CameraDevice cameraDevice = this.cameraDevice;
            if (cameraDevice != null && Intrinsics.areEqual(this.openedCameraId, str)) {
                SurfaceTexture surfaceTexture = this.activeSurfaceTexture;
                if (this.captureSession == null && surfaceTexture != null && this.sessionStartingSurfaceTexture != surfaceTexture) {
                    try {
                        Result.Companion companion = Result.Companion;
                        BlindSpotCameraController blindSpotCameraController = this;
                        surfaceTexture.setDefaultBufferSize(this.previewSize.getWidth(), this.previewSize.getHeight());
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    startPreviewLocked(cameraDevice, surfaceTexture, this.activeFpsRange, getCameraGeneration(), str);
                }
            } else {
                if (this.opening) {
                    return;
                }
                closeCameraLocked();
                openCameraLocked(str);
            }
        }
    }

    private final void registerAvailabilityCallbackLocked() {
        if (this.availabilityCallback != null) {
            return;
        }
        Object systemService = this.appContext.getSystemService("camera");
        CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
        if (cameraManager == null) {
            return;
        }
        CameraManager.AvailabilityCallback availabilityCallback = new CameraManager.AvailabilityCallback() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$registerAvailabilityCallbackLocked$cb$1
            @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
            public void onCameraAvailable(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (this.this$0.availabilityCallback != this || this.this$0.closed || this.this$0.pausedForHandoff) {
                    return;
                }
                this.this$0.unavailableCameras.remove(id);
                if (this.this$0.deferCameraOpen || this.this$0.permanentlyDeniedInBackground || !this.this$0.waitingForRelease || this.this$0.recovery.getExhausted() || this.this$0.unavailableCameras.contains(this.this$0.desiredCameraId) || this.this$0.preemptReason == BlindSpotPreemptReason.NONE) {
                    return;
                }
                if (BlindSpotCameraControllerKt.fpShouldSideZoneReattemptOnLensAvailable(id, this.this$0.desiredCameraId, this.this$0.preemptReason, this.this$0.cameraDevice != null, this.this$0.opening)) {
                    BlindSpotPreemptReason blindSpotPreemptReason = this.this$0.preemptReason;
                    Long lFpAvailableWait = this.this$0.recovery.fpAvailableWait();
                    if (lFpAvailableWait != null) {
                        long jLongValue = lFpAvailableWait.longValue();
                        BlindSpotDiagLog.INSTANCE.i(this.this$0.host, "ZCarPlay-BlindSpotCam", "Camera #" + id + " available (target=#" + this.this$0.desiredCameraId + " prev=" + blindSpotPreemptReason + "); resuming blind-spot");
                        this.this$0.scheduleRecovery(jLongValue);
                    }
                }
            }

            @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
            public void onCameraUnavailable(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (this.this$0.availabilityCallback != this || this.this$0.closed || this.this$0.pausedForHandoff || Intrinsics.areEqual(id, this.this$0.openedCameraId)) {
                    return;
                }
                if (this.this$0.opening && Intrinsics.areEqual(id, this.this$0.desiredCameraId)) {
                    return;
                }
                this.this$0.unavailableCameras.add(id);
                if (Intrinsics.areEqual(id, this.this$0.desiredCameraId) && this.this$0.waitingForRelease && !this.this$0.opening && this.this$0.cameraDevice == null) {
                    if (this.this$0.preemptReason == BlindSpotPreemptReason.NONE) {
                        this.this$0.preemptReason = BlindSpotPreemptReason.SINGLE_CAMERA_IN_USE;
                    }
                    this.this$0.cancelRecovery();
                }
            }
        };
        this.availabilityCallback = availabilityCallback;
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotCameraController blindSpotCameraController = this;
            cameraManager.registerAvailabilityCallback(availabilityCallback, getCamHandler());
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.listening = true;
    }

    private final void unregisterAvailabilityCallbackLocked() {
        this.listening = false;
        this.unavailableCameras.clear();
        CameraManager.AvailabilityCallback availabilityCallback = this.availabilityCallback;
        if (availabilityCallback == null) {
            return;
        }
        this.availabilityCallback = null;
        Object systemService = this.appContext.getSystemService("camera");
        CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
        if (cameraManager == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotCameraController blindSpotCameraController = this;
            cameraManager.unregisterAvailabilityCallback(availabilityCallback);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpSignalState(final String str) {
        final Function1<String, Unit> function1 = this.onCameraStatusChanged;
        if (function1 == null) {
            return;
        }
        this.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.notifyStatus$lambda$32(this.f$0, function1, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyStatus$lambda$32(BlindSpotCameraController blindSpotCameraController, Function1 function1, String str) {
        if (blindSpotCameraController.closed) {
            return;
        }
        function1.invoke(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpDegradeToSerial(String str) {
        serialOnlyCameras.add(str);
        this.deferCameraOpen = this.mirrorHandoffInFlight;
        if (!this.deferCameraOpen) {
            scheduleRecovery(AVAILABLE_RESUME_DELAY_MS);
        }
        BlindSpotDiagLog.INSTANCE.i(this.host, TAG, "Serial handoff fallback cam=" + str + " waiting=" + this.deferCameraOpen);
    }

    private final void openCameraLocked(final String requestedCamId) {
        Object obj;
        StringBuilder sb;
        String str;
        if (this.closed || this.pausedForHandoff || this.deferCameraOpen || this.opening || StringsKt.isBlank(requestedCamId) || !Intrinsics.areEqual(requestedCamId, this.desiredCameraId) || this.recovery.getExhausted() || this.permanentlyDeniedInBackground || this.preemptReason != BlindSpotPreemptReason.NONE || this.pendingRecovery != null) {
            return;
        }
        if (this.closingDevice != null || this.pendingOpenGeneration != null) {
            final int cameraGeneration = getCameraGeneration();
            fpAfterNodeDrop(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda6
                public final Object invoke() {
                    return BlindSpotCameraController.openCameraLocked$lambda$33(cameraGeneration, this, requestedCamId);
                }
            });
            return;
        }
        if (this.unavailableCameras.contains(requestedCamId)) {
            if (this.waitingForRelease) {
                return;
            }
            fpYieldLens(BlindSpotPreemptReason.SINGLE_CAMERA_IN_USE);
            return;
        }
        if (BlindSpotDeviceScanner.INSTANCE.hasCameraPermission(this.appContext)) {
            Object systemService = this.appContext.getSystemService("camera");
            CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
            if (cameraManager == null) {
                return;
            }
            cancelRecovery();
            this.opening = true;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.openingStartedAtMs = jElapsedRealtime;
            this.cycleOpenStartMs = jElapsedRealtime;
            this.cycleOpenedAtMs = 0L;
            this.cycleConfiguredAtMs = 0L;
            SurfaceTexture surfaceTexture = this.activeSurfaceTexture;
            if (surfaceTexture != null && surfaceTexture == this.lastSessionInput) {
                this.activeSurfaceTexture = null;
                this.stageView.renewCameraInput(surfaceTexture);
            }
            final int iIncrementAndGet = this.cameraSequence.incrementAndGet();
            final boolean z = this.mirrorHandoffInFlight;
            this.overlapGeneration = z ? Integer.valueOf(iIncrementAndGet) : null;
            if (this.showOpeningStatus) {
                if (BlindSpotLanguageKt.fpSideZoneChinese(this.appContext)) {
                    sb = new StringBuilder("正在连接镜头 #");
                    sb.append(requestedCamId);
                    str = "...";
                } else {
                    sb = new StringBuilder("Opening camera #");
                    sb.append(requestedCamId);
                    str = "…";
                }
                sb.append(str);
                fpSignalState(sb.toString());
            }
            try {
                CachedCameraProfile cachedCameraProfileFpLocateLensProfileStatic = INSTANCE.fpLocateLensProfileStatic(cameraManager, requestedCamId);
                this.previewSize = cachedCameraProfileFpLocateLensProfileStatic.getPreviewSize();
                this.activeFpsRange = cachedCameraProfileFpLocateLensProfileStatic.fpFetchFpsEndurance();
                final int width = this.previewSize.getWidth();
                final int height = this.previewSize.getHeight();
                this.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        BlindSpotCameraController.openCameraLocked$lambda$34(this.f$0, width, height);
                    }
                });
                SurfaceTexture surfaceTexture2 = this.activeSurfaceTexture;
                if (surfaceTexture2 != null) {
                    try {
                        Result.Companion companion = Result.Companion;
                        BlindSpotCameraController blindSpotCameraController = this;
                        surfaceTexture2.setDefaultBufferSize(width, height);
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Result.box-impl(obj);
                }
                this.pendingOpenGeneration = Integer.valueOf(iIncrementAndGet);
                cameraManager.openCamera(requestedCamId, new CameraDevice.StateCallback() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController.openCameraLocked.4
                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onClosed(CameraDevice camera) {
                        Intrinsics.checkNotNullParameter(camera, "camera");
                        if (BlindSpotCameraController.this.closingDevice != camera) {
                            return;
                        }
                        BlindSpotCameraController.this.closingDevice = null;
                        BlindSpotCameraController.this.fpFinishShut();
                    }

                    private final boolean fpOpDiscardIfStale(CameraDevice cameraDevice) {
                        Integer num = BlindSpotCameraController.this.pendingOpenGeneration;
                        boolean z2 = num != null && num.intValue() == iIncrementAndGet;
                        if (z2) {
                            BlindSpotCameraController.this.pendingOpenGeneration = null;
                        }
                        if (!BlindSpotCameraController.this.closed && !BlindSpotCameraController.this.pausedForHandoff && !BlindSpotCameraController.this.deferCameraOpen && iIncrementAndGet == BlindSpotCameraController.this.getCameraGeneration() && Intrinsics.areEqual(requestedCamId, BlindSpotCameraController.this.desiredCameraId) && (z2 || cameraDevice == BlindSpotCameraController.this.cameraDevice)) {
                            return false;
                        }
                        if (z2) {
                            BlindSpotCameraController.this.fpRetireNode(cameraDevice);
                        } else if (cameraDevice != BlindSpotCameraController.this.closingDevice) {
                            try {
                                Result.Companion companion3 = Result.Companion;
                                AnonymousClass4 anonymousClass4 = this;
                                cameraDevice.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th2));
                            }
                        }
                        return true;
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onOpened(CameraDevice camera) {
                        Intrinsics.checkNotNullParameter(camera, "camera");
                        if (fpOpDiscardIfStale(camera)) {
                            return;
                        }
                        BlindSpotCameraController.this.opening = false;
                        BlindSpotCameraController.this.openingStartedAtMs = 0L;
                        if (BlindSpotCameraController.this.cameraDevice != null && BlindSpotCameraController.this.cameraDevice != camera) {
                            BlindSpotCameraController.this.closeCameraLocked();
                        }
                        BlindSpotCameraController.this.cancelRecovery();
                        BlindSpotCameraController.this.cameraDevice = camera;
                        BlindSpotCameraController.this.openedCameraId = requestedCamId;
                        BlindSpotCameraController.this.preemptReason = BlindSpotPreemptReason.NONE;
                        BlindSpotCameraController.this.waitingForRelease = false;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        BlindSpotCameraController.this.cycleOpenedAtMs = jElapsedRealtime2;
                        BlindSpotCameraController.this.lastFrameAtMs = jElapsedRealtime2;
                        SurfaceTexture surfaceTexture3 = BlindSpotCameraController.this.activeSurfaceTexture;
                        if (surfaceTexture3 != null) {
                            BlindSpotCameraController blindSpotCameraController2 = BlindSpotCameraController.this;
                            try {
                                Result.Companion companion3 = Result.Companion;
                                AnonymousClass4 anonymousClass4 = this;
                                surfaceTexture3.setDefaultBufferSize(blindSpotCameraController2.previewSize.getWidth(), blindSpotCameraController2.previewSize.getHeight());
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th2));
                            }
                            BlindSpotCameraController blindSpotCameraController3 = BlindSpotCameraController.this;
                            blindSpotCameraController3.startPreviewLocked(camera, surfaceTexture3, blindSpotCameraController3.activeFpsRange, iIncrementAndGet, requestedCamId);
                        }
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onDisconnected(CameraDevice camera) {
                        Intrinsics.checkNotNullParameter(camera, "camera");
                        if (fpOpDiscardIfStale(camera)) {
                            return;
                        }
                        if (camera != BlindSpotCameraController.this.cameraDevice) {
                            BlindSpotCameraController.this.fpRetireNode(camera);
                        }
                        BlindSpotPreviewSession blindSpotPreviewSession = BlindSpotCameraController.this.previewSession;
                        long firstFrameAtMs = blindSpotPreviewSession != null ? blindSpotPreviewSession.getFirstFrameAtMs() : 0L;
                        long jElapsedRealtime2 = firstFrameAtMs > 0 ? SystemClock.elapsedRealtime() - firstFrameAtMs : -1L;
                        BlindSpotDiagLog.INSTANCE.i(BlindSpotCameraController.this.host, BlindSpotCameraController.TAG, "Camera #" + requestedCamId + " disconnected/preempted gen=" + iIncrementAndGet + " frameAgeMs=" + jElapsedRealtime2);
                        BlindSpotCameraController.this.fpYieldLens(BlindSpotPreemptReason.SINGLE_CAMERA_IN_USE);
                        BlindSpotCameraController blindSpotCameraController2 = BlindSpotCameraController.this;
                        blindSpotCameraController2.fpSignalState(BlindSpotLanguageKt.fpSideZoneChinese(blindSpotCameraController2.appContext) ? "摄像头暂时被系统占用，释放后自动恢复" : "Camera in use; will resume automatically");
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onError(CameraDevice camera, int error) {
                        Intrinsics.checkNotNullParameter(camera, "camera");
                        if (fpOpDiscardIfStale(camera)) {
                            return;
                        }
                        if (camera != BlindSpotCameraController.this.cameraDevice) {
                            BlindSpotCameraController.this.fpRetireNode(camera);
                        }
                        BlindSpotCameraController.this.opening = false;
                        BlindSpotCameraController.this.openingStartedAtMs = 0L;
                        BlindSpotDiagLog.INSTANCE.i(BlindSpotCameraController.this.host, BlindSpotCameraController.TAG, "Camera " + requestedCamId + " error=" + error + " (handoffInFlight=" + BlindSpotCameraController.this.mirrorHandoffInFlight + ")");
                        if (z && (error == 2 || error == 1)) {
                            BlindSpotCameraController.this.closeCameraLocked();
                            BlindSpotCameraController.this.fpDegradeToSerial(requestedCamId);
                            return;
                        }
                        if (error == 2) {
                            BlindSpotCameraController.this.fpYieldLens(BlindSpotPreemptReason.MAX_CAMERAS_IN_USE);
                            return;
                        }
                        if (error == 1) {
                            BlindSpotCameraController.this.fpYieldLens(BlindSpotPreemptReason.SINGLE_CAMERA_IN_USE);
                            return;
                        }
                        if (BlindSpotCameraControllerKt.isBlindSpotBackgroundCameraDenied$default(error, 0, false, 6, null)) {
                            BlindSpotCameraController.coverLostFrame$default(BlindSpotCameraController.this, false, 1, null);
                            BlindSpotCameraController.this.closeCameraLocked();
                            BlindSpotCameraController.this.fpProcessBgLensDeniedLocked(requestedCamId, "onError=" + error);
                            return;
                        }
                        BlindSpotCameraController.coverLostFrame$default(BlindSpotCameraController.this, false, 1, null);
                        BlindSpotCameraController.this.closeCameraLocked();
                        BlindSpotCameraController.this.fpReattemptTransient();
                    }
                }, getCamHandler());
            } catch (Throwable th2) {
                this.pendingOpenGeneration = null;
                this.opening = false;
                this.openingStartedAtMs = 0L;
                BlindSpotDiagLog.INSTANCE.i(this.host, TAG, "openCamera(" + requestedCamId + ") failed: " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
                closeCameraLocked();
                if (this.closed || this.pausedForHandoff || !Intrinsics.areEqual(requestedCamId, this.desiredCameraId)) {
                    return;
                }
                if (z && (th2 instanceof CameraAccessException)) {
                    CameraAccessException cameraAccessException = th2;
                    if (cameraAccessException.getReason() == 5 || cameraAccessException.getReason() == 4) {
                        fpDegradeToSerial(requestedCamId);
                        return;
                    }
                }
                fpProcessFailure(requestedCamId, th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCameraLocked$lambda$33(int i, BlindSpotCameraController blindSpotCameraController, String str) {
        if (i == blindSpotCameraController.getCameraGeneration() && Intrinsics.areEqual(str, blindSpotCameraController.desiredCameraId)) {
            blindSpotCameraController.fpGuardLensEnterOrStreamLocked();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openCameraLocked$lambda$34(BlindSpotCameraController blindSpotCameraController, int i, int i2) {
        if (blindSpotCameraController.closed) {
            return;
        }
        blindSpotCameraController.stageView.fpAssignPreviewSliceDim(i, i2);
        Function2<Integer, Integer, Unit> function2 = blindSpotCameraController.onPreviewSizeChanged;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpProcessBgLensDeniedLocked(final String str, String str2) {
        if (this.closed || this.pausedForHandoff || !Intrinsics.areEqual(str, this.desiredCameraId)) {
            return;
        }
        this.preemptReason = BlindSpotPreemptReason.NONE;
        int i = this.bgDeniedRetryCount;
        if (i < 1) {
            this.bgDeniedRetryCount = i + 1;
            BlindSpotDiagLog.INSTANCE.i(this.host, TAG, "Camera #" + str + " denied by background policy (" + str2 + "); retrying once in 250ms");
            scheduleRecovery(BG_DENIED_QUICK_RETRY_MS);
            return;
        }
        this.permanentlyDeniedInBackground = true;
        cancelRecovery();
        getCamHandler().removeCallbacks(this.reopenRunnable);
        BlindSpotDiagLog.INSTANCE.i(this.host, TAG, "Camera #" + str + " persistently denied in background (" + str2 + ", hadFrame=" + this.hasDeliveredAnyFrame + "); aborting blank window");
        fpSignalState(BlindSpotLanguageKt.fpSideZoneChinese(this.appContext) ? "后台相机受系统限制，切回 ZCarPlay 可重新激活" : "Camera blocked in background; open ZCarPlay to reactivate");
        final Function0<Unit> function0 = this.onPermanentBackgroundCameraDenied;
        if (function0 != null) {
            final int cameraGeneration = getCameraGeneration();
            this.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda33
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotCameraController.handleBackgroundCameraDeniedLocked$lambda$38$lambda$37(this.f$0, cameraGeneration, str, function0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleBackgroundCameraDeniedLocked$lambda$38$lambda$37(BlindSpotCameraController blindSpotCameraController, int i, String str, Function0 function0) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || i != blindSpotCameraController.getCameraGeneration() || !Intrinsics.areEqual(str, blindSpotCameraController.desiredCameraId)) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPreviewLocked(final CameraDevice camera, final SurfaceTexture surfaceTexture, final Range<Integer> fpsRange, int openGen, String requestedCamId) {
        BlindSpotCameraController blindSpotCameraController;
        final int i;
        final String str;
        Throwable th;
        Integer num;
        Object obj;
        if ((this.sessionStartingSurfaceTexture == surfaceTexture && this.cameraDevice == camera) || this.activeSurfaceTexture != surfaceTexture || openGen != getCameraGeneration() || !Intrinsics.areEqual(requestedCamId, this.desiredCameraId) || this.pausedForHandoff || this.closed) {
            return;
        }
        this.lastSessionInput = surfaceTexture;
        this.sessionStartingSurfaceTexture = surfaceTexture;
        try {
            Surface surface = this.previewSurface;
            try {
                if (surface != null) {
                    try {
                        Result.Companion companion = Result.Companion;
                        BlindSpotCameraController blindSpotCameraController2 = this;
                        surface.release();
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    Result.box-impl(obj);
                }
                Surface surface2 = new Surface(surfaceTexture);
                this.previewSurface = surface2;
                final CaptureRequest.Builder builderCreateCaptureRequest = camera.createCaptureRequest(1);
                builderCreateCaptureRequest.addTarget(surface2);
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
                if (fpsRange != null) {
                    builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, fpsRange);
                }
                Intrinsics.checkNotNullExpressionValue(builderCreateCaptureRequest, "apply(...)");
                blindSpotCameraController = this;
                i = openGen;
                str = requestedCamId;
                try {
                    camera.createCaptureSession(CollectionsKt.listOf(surface2), new CameraCaptureSession.StateCallback() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController.startPreviewLocked.2
                        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                        public void onConfigured(CameraCaptureSession session) {
                            Intrinsics.checkNotNullParameter(session, "session");
                            if (!BlindSpotCameraController.this.closed && !BlindSpotCameraController.this.pausedForHandoff && BlindSpotCameraController.this.cameraDevice == camera && i == BlindSpotCameraController.this.getCameraGeneration() && Intrinsics.areEqual(str, BlindSpotCameraController.this.desiredCameraId) && BlindSpotCameraController.this.activeSurfaceTexture == surfaceTexture) {
                                BlindSpotCameraController.this.cancelRecovery();
                                BlindSpotCameraController.this.captureSession = session;
                                BlindSpotCameraController.this.sessionSurfaceTexture = surfaceTexture;
                                BlindSpotCameraController.this.sessionStartingSurfaceTexture = null;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                BlindSpotCameraController.this.cycleConfiguredAtMs = jElapsedRealtime;
                                BlindSpotCameraController.this.lastFrameAtMs = jElapsedRealtime;
                                BlindSpotCameraController.this.previewSession = new BlindSpotPreviewSession(i, str, surfaceTexture);
                                BlindSpotCameraController.this.getCamHandler().removeCallbacks(BlindSpotCameraController.this.firstFrameCheck);
                                BlindSpotCameraController.this.getCamHandler().postDelayed(BlindSpotCameraController.this.firstFrameCheck, BlindSpotCameraController.FIRST_FRAME_TIMEOUT_MS);
                                try {
                                    session.setRepeatingRequest(builderCreateCaptureRequest.build(), null, BlindSpotCameraController.this.getCamHandler());
                                    BlindSpotCameraController.this.bgDeniedRetryCount = 0;
                                    BlindSpotCameraController.this.permanentlyDeniedInBackground = false;
                                    BlindSpotDiagLog.INSTANCE.i(BlindSpotCameraController.this.host, BlindSpotCameraController.TAG, "Camera " + str + " streaming " + BlindSpotCameraController.this.previewSize.getWidth() + "x" + BlindSpotCameraController.this.previewSize.getHeight() + " fps=" + fpsRange);
                                    return;
                                } catch (Throwable th3) {
                                    BlindSpotDiagLog.INSTANCE.i(BlindSpotCameraController.this.host, BlindSpotCameraController.TAG, "setRepeatingRequest(" + str + ") failed: " + th3.getClass().getSimpleName() + ": " + th3.getMessage());
                                    Integer num2 = BlindSpotCameraController.this.overlapGeneration;
                                    int i2 = i;
                                    if (num2 != null && num2.intValue() == i2 && !BlindSpotCameraControllerKt.fpVerifySideZoneBgLensDeniedThrowable(th3)) {
                                        BlindSpotCameraController.this.closeCameraLocked();
                                        BlindSpotCameraController.this.fpDegradeToSerial(str);
                                        return;
                                    } else {
                                        BlindSpotCameraController.this.fpProcessFailure(str, th3);
                                        return;
                                    }
                                }
                            }
                            try {
                                Result.Companion companion3 = Result.Companion;
                                AnonymousClass2 anonymousClass2 = this;
                                session.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th4) {
                                Result.Companion companion4 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th4));
                            }
                        }

                        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                        public void onConfigureFailed(CameraCaptureSession session) {
                            Intrinsics.checkNotNullParameter(session, "session");
                            try {
                                Result.Companion companion3 = Result.Companion;
                                AnonymousClass2 anonymousClass2 = this;
                                session.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th3) {
                                Result.Companion companion4 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th3));
                            }
                            if (i == BlindSpotCameraController.this.getCameraGeneration() && surfaceTexture == BlindSpotCameraController.this.activeSurfaceTexture && camera == BlindSpotCameraController.this.cameraDevice) {
                                BlindSpotDiagLog.INSTANCE.i(BlindSpotCameraController.this.host, BlindSpotCameraController.TAG, "Camera " + str + " capture session configure failed");
                                BlindSpotCameraController.this.closeCameraLocked();
                                if (BlindSpotCameraController.this.closed || BlindSpotCameraController.this.pausedForHandoff || !Intrinsics.areEqual(str, BlindSpotCameraController.this.desiredCameraId)) {
                                    return;
                                }
                                Integer num2 = BlindSpotCameraController.this.overlapGeneration;
                                int i2 = i;
                                if (num2 != null && num2.intValue() == i2) {
                                    BlindSpotCameraController.this.fpDegradeToSerial(str);
                                } else {
                                    BlindSpotCameraController.this.fpReattemptTransient();
                                }
                            }
                        }
                    }, getCamHandler());
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    BlindSpotDiagLog.INSTANCE.i(blindSpotCameraController.host, TAG, "startPreview failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                    num = blindSpotCameraController.overlapGeneration;
                    if (num != null) {
                        closeCameraLocked();
                        fpDegradeToSerial(str);
                    }
                    fpProcessFailure(str, th);
                }
            } catch (Throwable th4) {
                th = th4;
                blindSpotCameraController = this;
                i = openGen;
                str = requestedCamId;
                BlindSpotDiagLog.INSTANCE.i(blindSpotCameraController.host, TAG, "startPreview failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                num = blindSpotCameraController.overlapGeneration;
                if (num != null && num.intValue() == i && !BlindSpotCameraControllerKt.fpVerifySideZoneBgLensDeniedThrowable(th)) {
                    closeCameraLocked();
                    fpDegradeToSerial(str);
                } else {
                    fpProcessFailure(str, th);
                }
            }
        } catch (Throwable th5) {
            th = th5;
            blindSpotCameraController = this;
            i = openGen;
            str = requestedCamId;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeCameraLocked() {
        Unit unit;
        Unit unit2;
        cancelRecovery();
        this.opening = false;
        this.openingStartedAtMs = 0L;
        getCamHandler().removeCallbacks(this.firstFrameCheck);
        this.previewSession = null;
        CameraCaptureSession cameraCaptureSession = this.captureSession;
        CameraDevice cameraDevice = this.cameraDevice;
        this.captureSession = null;
        this.cameraDevice = null;
        this.openedCameraId = "";
        this.sessionSurfaceTexture = null;
        this.sessionStartingSurfaceTexture = null;
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotCameraController blindSpotCameraController = this;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.close();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (cameraDevice != null) {
            fpRetireNode(cameraDevice);
        }
        try {
            Result.Companion companion3 = Result.Companion;
            BlindSpotCameraController blindSpotCameraController2 = this;
            Surface surface = this.previewSurface;
            if (surface != null) {
                surface.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        this.previewSurface = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void release$default(BlindSpotCameraController blindSpotCameraController, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        blindSpotCameraController.release(function0);
    }

    public final void release(final Function0<Unit> onReleased) {
        if (this.closed) {
            if (onReleased != null) {
                this.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda21
                    @Override // java.lang.Runnable
                    public final void run() {
                        onReleased.invoke();
                    }
                });
                return;
            }
            return;
        }
        this.closed = true;
        this.awaitingImage = false;
        this.uiHandler.removeCallbacks(this.staleFrameCheck);
        this.uiHandler.removeCallbacks(this.startupDeadline);
        this.uiHandler.removeCallbacks(this.preemptionDeadline);
        this.pausedForHandoff = false;
        this.cameraSequence.incrementAndGet();
        this.activeSurfaceTexture = null;
        getCamHandler().removeCallbacks(this.reopenRunnable);
        getCamHandler().removeCallbacks(this.watchdogTick);
        getCamHandler().post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController.release$lambda$49(this.f$0, onReleased);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void release$lambda$49(final BlindSpotCameraController blindSpotCameraController, final Function0 function0) {
        blindSpotCameraController.unregisterAvailabilityCallbackLocked();
        blindSpotCameraController.closeCameraLocked();
        blindSpotCameraController.preemptReason = BlindSpotPreemptReason.NONE;
        if (function0 != null) {
            blindSpotCameraController.fpAfterNodeDrop(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda3
                public final Object invoke() {
                    return BlindSpotCameraController.release$lambda$49$lambda$48$lambda$47(this.f$0, function0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit release$lambda$49$lambda$48$lambda$47(BlindSpotCameraController blindSpotCameraController, final Function0 function0) {
        blindSpotCameraController.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
        return Unit.INSTANCE;
    }
}
