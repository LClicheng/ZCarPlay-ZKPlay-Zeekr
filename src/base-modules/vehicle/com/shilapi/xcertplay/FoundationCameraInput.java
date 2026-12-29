package com.shilapi.xcertplay;

import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.zcplay.plugin.sdk.VehicleCameraInput;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FoundationCameraInput.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J4\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001a0\u0019H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/FoundationCameraInput;", "Lcom/zcplay/plugin/sdk/VehicleCameraInput;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Landroid/hardware/camera2/CameraManager;", "kotlin.jvm.PlatformType", "callbackHandler", "Landroid/os/Handler;", "getCallbackHandler", "()Landroid/os/Handler;", "callbackHandler$delegate", "Lkotlin/Lazy;", "cameraIds", "", "", "open", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "cameraId", "destination", "Landroid/view/Surface;", "onError", "Lkotlin/Function1;", "", "Capture", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FoundationCameraInput implements VehicleCameraInput {

    /* JADX INFO: renamed from: callbackHandler$delegate, reason: from kotlin metadata */
    private final Lazy callbackHandler;
    private final Context context;
    private final CameraManager manager;

    public FoundationCameraInput(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.manager = (CameraManager) context.getSystemService(CameraManager.class);
        this.callbackHandler = LazyKt.lazy(new Function0() { // from class: com.shilapi.xcertplay.FoundationCameraInput$$ExternalSyntheticLambda0
            public final Object invoke() {
                return FoundationCameraInput.callbackHandler_delegate$lambda$1();
            }
        });
    }

    private final Handler getCallbackHandler() {
        return (Handler) this.callbackHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler callbackHandler_delegate$lambda$1() {
        HandlerThread handlerThread = new HandlerThread("zcarplay-camera-input");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    public List<String> cameraIds() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            FoundationCameraInput foundationCameraInput = this;
            CameraManager cameraManager = this.manager;
            String[] cameraIdList = cameraManager != null ? cameraManager.getCameraIdList() : null;
            if (cameraIdList == null) {
                cameraIdList = new String[0];
            }
            obj = Result.constructor-impl(ArraysKt.toList(cameraIdList));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }

    public AutoCloseable open(String cameraId, Surface destination, Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(onError, "onError");
        CameraManager cameraManager = this.manager;
        if (cameraManager != null && destination.isValid() && this.context.checkSelfPermission("android.permission.CAMERA") == 0) {
            Capture capture = new Capture(cameraManager, destination, onError, getCallbackHandler());
            if (capture.start(cameraId)) {
                return capture;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FoundationCameraInput.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tH\u0007J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0012H\u0002J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\tH\u0002J\b\u0010\u001c\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/FoundationCameraInput$Capture;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "manager", "Landroid/hardware/camera2/CameraManager;", "destination", "Landroid/view/Surface;", "onError", "Lkotlin/Function1;", "", "", "handler", "Landroid/os/Handler;", "<init>", "(Landroid/hardware/camera2/CameraManager;Landroid/view/Surface;Lkotlin/jvm/functions/Function1;Landroid/os/Handler;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "device", "Landroid/hardware/camera2/CameraDevice;", "capture", "Landroid/hardware/camera2/CameraCaptureSession;", "start", "", "id", "configure", "camera", "fail", "reason", "close", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class Capture implements AutoCloseable {
        private CameraCaptureSession capture;
        private final AtomicBoolean closed;
        private final Surface destination;
        private CameraDevice device;
        private final Handler handler;
        private final CameraManager manager;
        private final Function1<String, Unit> onError;

        /* JADX WARN: Multi-variable type inference failed */
        public Capture(CameraManager cameraManager, Surface surface, Function1<? super String, Unit> function1, Handler handler) {
            Intrinsics.checkNotNullParameter(cameraManager, "manager");
            Intrinsics.checkNotNullParameter(surface, "destination");
            Intrinsics.checkNotNullParameter(function1, "onError");
            Intrinsics.checkNotNullParameter(handler, "handler");
            this.manager = cameraManager;
            this.destination = surface;
            this.onError = function1;
            this.handler = handler;
            this.closed = new AtomicBoolean(false);
        }

        public final boolean start(String id) {
            Object obj;
            Intrinsics.checkNotNullParameter(id, "id");
            try {
                Result.Companion companion = Result.Companion;
                Capture capture = this;
                this.manager.openCamera(id, new CameraDevice.StateCallback() { // from class: com.shilapi.xcertplay.FoundationCameraInput$Capture$start$1$1
                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onOpened(CameraDevice camera) {
                        Intrinsics.checkNotNullParameter(camera, "camera");
                        if (!this.$this_runCatching.closed.get()) {
                            this.$this_runCatching.device = camera;
                            this.$this_runCatching.configure(camera);
                        } else {
                            camera.close();
                        }
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onDisconnected(CameraDevice camera) {
                        Intrinsics.checkNotNullParameter(camera, "camera");
                        try {
                            Result.Companion companion2 = Result.Companion;
                            FoundationCameraInput$Capture$start$1$1 foundationCameraInput$Capture$start$1$1 = this;
                            camera.close();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        this.$this_runCatching.fail("camera-disconnected");
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onError(CameraDevice camera, int error) {
                        Intrinsics.checkNotNullParameter(camera, "camera");
                        try {
                            Result.Companion companion2 = Result.Companion;
                            FoundationCameraInput$Capture$start$1$1 foundationCameraInput$Capture$start$1$1 = this;
                            camera.close();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        this.$this_runCatching.fail("camera-error-" + error);
                    }
                }, this.handler);
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                fail("camera-open:" + th2.getClass().getSimpleName());
            }
            return Result.isSuccess-impl(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void configure(final CameraDevice camera) {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                Capture capture = this;
                camera.createCaptureSession(CollectionsKt.listOf(this.destination), new CameraCaptureSession.StateCallback() { // from class: com.shilapi.xcertplay.FoundationCameraInput$Capture$configure$1$1
                    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                    public void onConfigured(CameraCaptureSession session) {
                        Object obj2;
                        Intrinsics.checkNotNullParameter(session, "session");
                        if (!this.$this_runCatching.closed.get()) {
                            this.$this_runCatching.capture = session;
                            CameraDevice cameraDevice = camera;
                            FoundationCameraInput.Capture capture2 = this.$this_runCatching;
                            try {
                                Result.Companion companion2 = Result.Companion;
                                FoundationCameraInput$Capture$configure$1$1 foundationCameraInput$Capture$configure$1$1 = this;
                                CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
                                builderCreateCaptureRequest.addTarget(capture2.destination);
                                CaptureRequest captureRequestBuild = builderCreateCaptureRequest.build();
                                Intrinsics.checkNotNullExpressionValue(captureRequestBuild, "build(...)");
                                obj2 = Result.constructor-impl(Integer.valueOf(session.setRepeatingRequest(captureRequestBuild, null, capture2.handler)));
                            } catch (Throwable th) {
                                Result.Companion companion3 = Result.Companion;
                                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                            }
                            FoundationCameraInput.Capture capture3 = this.$this_runCatching;
                            Throwable th2 = Result.exceptionOrNull-impl(obj2);
                            if (th2 != null) {
                                capture3.fail("camera-preview:" + th2.getClass().getSimpleName());
                                return;
                            }
                            return;
                        }
                        session.close();
                    }

                    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                    public void onConfigureFailed(CameraCaptureSession session) {
                        Intrinsics.checkNotNullParameter(session, "session");
                        try {
                            Result.Companion companion2 = Result.Companion;
                            FoundationCameraInput$Capture$configure$1$1 foundationCameraInput$Capture$configure$1$1 = this;
                            session.close();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        this.$this_runCatching.fail("camera-session-failed");
                    }
                }, this.handler);
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                fail("camera-configure:" + th2.getClass().getSimpleName());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void fail(String reason) {
            if (!this.closed.get()) {
                try {
                    Result.Companion companion = Result.Companion;
                    Capture capture = this;
                    this.onError.invoke(reason);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            close();
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.closed.compareAndSet(false, true)) {
                this.handler.post(new Runnable() { // from class: com.shilapi.xcertplay.FoundationCameraInput$Capture$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FoundationCameraInput.Capture.close$lambda$7(this.f$0);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void close$lambda$7(Capture capture) {
            Unit unit;
            Unit unit2;
            try {
                Result.Companion companion = Result.Companion;
                CameraCaptureSession cameraCaptureSession = capture.capture;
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
            try {
                Result.Companion companion3 = Result.Companion;
                CameraDevice cameraDevice = capture.device;
                if (cameraDevice != null) {
                    cameraDevice.close();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            capture.capture = null;
            capture.device = null;
        }
    }
}
