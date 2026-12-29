package com.shilapi.xcertplay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.TextureView;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.shilapi.xcertplay.media.StreamingMirrorPluginManager;
import com.zcplay.ext.streaming.StreamingMirrorButtonView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StreamingMirrorActivity.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\u0007H\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bJ&\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u000bJ\u001e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bJ\u0006\u0010\u001d\u001a\u00020\u000eJ\u0006\u0010\u001e\u001a\u00020\u000eJ\b\u0010\u001f\u001a\u00020\u000eH\u0014J\b\u0010 \u001a\u00020\u000eH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorActivity;", "Landroid/app/Activity;", "<init>", "()V", "controller", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$MirrorCameraController;", "expectedDisplayId", "", "currentCameraId", "", "rejectedWrongDisplay", "", "currentDisplayId", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "updateTransformLive", "cropScale", "", "horizontalFlip", "updatePresentationLive", "rotationDegrees", "fillMode", "switchCameraLive", "cameraId", "ensureCameraHealthyLive", "closeFromPresenter", "onResume", "onDestroy", "Companion", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorActivity extends Activity {
    public static final String EXTRA_CAMERA_ID = "camera_id";
    public static final String EXTRA_CROP_SCALE = "crop_scale";
    public static final String EXTRA_DISPLAY_ID = "display_id";
    public static final String EXTRA_FILL_MODE = "fill_mode";
    public static final String EXTRA_HORIZONTAL_FLIP = "horizontal_flip";
    public static final String EXTRA_ROTATION_DEGREES = "rotation_degrees";
    private static final String TAG = "ZCarPlay-MirrorAct";
    private StreamingMirrorPresenterImpl.MirrorCameraController controller;
    private boolean rejectedWrongDisplay;
    private int expectedDisplayId = -1;
    private String currentCameraId = "";

    private final int currentDisplayId() {
        Display defaultDisplay;
        if (Build.VERSION.SDK_INT >= 30) {
            Display display = getDisplay();
            if (display != null) {
                return display.getDisplayId();
            }
            return -1;
        }
        WindowManager windowManager = getWindowManager();
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return -1;
        }
        return defaultDisplay.getDisplayId();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        int iLoadRotationDegrees$ext_streaming_mirror;
        boolean zLoadFillMode$ext_streaming_mirror;
        super.onCreate(savedInstanceState);
        StreamingMirrorActivity streamingMirrorActivity = this;
        AirPlayPersistence.INSTANCE.syncDiagnosticReportingState(streamingMirrorActivity);
        Intent intent = getIntent();
        this.expectedDisplayId = intent != null ? intent.getIntExtra(EXTRA_DISPLAY_ID, -1) : -1;
        int iCurrentDisplayId = currentDisplayId();
        int i = this.expectedDisplayId;
        if (i > 0 && iCurrentDisplayId >= 0 && iCurrentDisplayId != i) {
            this.rejectedWrongDisplay = true;
            DiagnosticLog.i(TAG, "Display #" + i + " redirected Activity to #" + iCurrentDisplayId + "; falling back to Presentation");
            finish();
            overridePendingTransition(0, 0);
            StreamingMirrorPresenterImpl.INSTANCE.onActivityDisplayRejected$ext_streaming_mirror(this.expectedDisplayId);
            return;
        }
        Window window = getWindow();
        if (window != null) {
            window.addFlags(128);
            window.getDecorView().setSystemUiVisibility(5894);
        }
        FrameLayout frameLayout = new FrameLayout(streamingMirrorActivity);
        frameLayout.setBackgroundColor(StreamingMirrorButtonView.ON_TEXT_PRESSED);
        TextureView textureView = new TextureView(streamingMirrorActivity);
        textureView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(textureView);
        setContentView(frameLayout);
        Intent intent2 = getIntent();
        String stringExtra = intent2 != null ? intent2.getStringExtra(EXTRA_CAMERA_ID) : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        Intent intent3 = getIntent();
        float floatExtra = intent3 != null ? intent3.getFloatExtra(EXTRA_CROP_SCALE, 1.0f) : 1.0f;
        Intent intent4 = getIntent();
        boolean booleanExtra = intent4 != null ? intent4.getBooleanExtra(EXTRA_HORIZONTAL_FLIP, false) : false;
        Intent intent5 = getIntent();
        if (intent5 != null) {
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = StreamingMirrorPresenterImpl.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            iLoadRotationDegrees$ext_streaming_mirror = intent5.getIntExtra(EXTRA_ROTATION_DEGREES, streamingMirrorPresenterImpl.loadRotationDegrees$ext_streaming_mirror(applicationContext));
        } else {
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl2 = StreamingMirrorPresenterImpl.INSTANCE;
            Context applicationContext2 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            iLoadRotationDegrees$ext_streaming_mirror = streamingMirrorPresenterImpl2.loadRotationDegrees$ext_streaming_mirror(applicationContext2);
        }
        int i2 = iLoadRotationDegrees$ext_streaming_mirror;
        Intent intent6 = getIntent();
        if (intent6 != null) {
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl3 = StreamingMirrorPresenterImpl.INSTANCE;
            Context applicationContext3 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            zLoadFillMode$ext_streaming_mirror = intent6.getBooleanExtra(EXTRA_FILL_MODE, streamingMirrorPresenterImpl3.loadFillMode$ext_streaming_mirror(applicationContext3));
        } else {
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl4 = StreamingMirrorPresenterImpl.INSTANCE;
            Context applicationContext4 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
            zLoadFillMode$ext_streaming_mirror = streamingMirrorPresenterImpl4.loadFillMode$ext_streaming_mirror(applicationContext4);
        }
        boolean z = zLoadFillMode$ext_streaming_mirror;
        this.currentCameraId = str;
        Context applicationContext5 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
        StreamingMirrorPluginManager streamingMirrorPluginManager = StreamingMirrorPluginManager.INSTANCE;
        Context applicationContext6 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext6, "getApplicationContext(...)");
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = new StreamingMirrorPresenterImpl.MirrorCameraController(applicationContext5, textureView, str, floatExtra, booleanExtra, streamingMirrorPluginManager.loadRuntimeConfig(applicationContext6), i2, z, null, null, 768, null);
        this.controller = mirrorCameraController;
        mirrorCameraController.attach();
        StreamingMirrorPresenterImpl.INSTANCE.onMirrorActivityAttached$ext_streaming_mirror(this, this.expectedDisplayId, str);
        DiagnosticLog.i(TAG, "StreamingMirrorActivity active on display #" + iCurrentDisplayId + " camera=" + str);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null || this.rejectedWrongDisplay) {
            return;
        }
        setIntent(intent);
        String stringExtra = intent.getStringExtra(EXTRA_CAMERA_ID);
        if (stringExtra == null) {
            stringExtra = "";
        }
        float floatExtra = intent.getFloatExtra(EXTRA_CROP_SCALE, 1.0f);
        boolean booleanExtra = intent.getBooleanExtra(EXTRA_HORIZONTAL_FLIP, false);
        if (!StringsKt.isBlank(stringExtra) && !Intrinsics.areEqual(stringExtra, this.currentCameraId)) {
            this.currentCameraId = stringExtra;
            StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.controller;
            if (mirrorCameraController != null) {
                mirrorCameraController.switchCamera(stringExtra, floatExtra, booleanExtra);
                return;
            }
            return;
        }
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController2 = this.controller;
        if (mirrorCameraController2 != null) {
            mirrorCameraController2.updateTransform(floatExtra, booleanExtra);
        }
    }

    public final void updateTransformLive(float cropScale, boolean horizontalFlip) {
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.controller;
        if (mirrorCameraController != null) {
            mirrorCameraController.updateTransform(cropScale, horizontalFlip);
        }
    }

    public final void updatePresentationLive(float cropScale, boolean horizontalFlip, int rotationDegrees, boolean fillMode) {
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.controller;
        if (mirrorCameraController != null) {
            mirrorCameraController.updatePresentation(cropScale, horizontalFlip, rotationDegrees, fillMode);
        }
    }

    public final void switchCameraLive(String cameraId, float cropScale, boolean horizontalFlip) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        this.currentCameraId = cameraId;
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.controller;
        if (mirrorCameraController != null) {
            mirrorCameraController.switchCamera(cameraId, cropScale, horizontalFlip);
        }
    }

    public final void ensureCameraHealthyLive() {
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.controller;
        if (mirrorCameraController != null) {
            mirrorCameraController.ensureCameraHealthy();
        }
    }

    public final void closeFromPresenter() {
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.controller;
        this.controller = null;
        if (mirrorCameraController != null) {
            StreamingMirrorPresenterImpl.MirrorCameraController.release$default(mirrorCameraController, null, 1, null);
        }
        runOnUiThread(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                StreamingMirrorActivity.closeFromPresenter$lambda$3(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void closeFromPresenter$lambda$3(StreamingMirrorActivity streamingMirrorActivity) {
        if (streamingMirrorActivity.isFinishing() || streamingMirrorActivity.isDestroyed()) {
            return;
        }
        streamingMirrorActivity.finishAndRemoveTask();
        streamingMirrorActivity.overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    protected void onResume() {
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController;
        super.onResume();
        if (this.rejectedWrongDisplay || (mirrorCameraController = this.controller) == null) {
            return;
        }
        mirrorCameraController.ensureCameraHealthy();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.controller;
        if (mirrorCameraController != null) {
            StreamingMirrorPresenterImpl.MirrorCameraController.release$default(mirrorCameraController, null, 1, null);
        }
        this.controller = null;
        if (!this.rejectedWrongDisplay) {
            StreamingMirrorPresenterImpl.INSTANCE.onMirrorActivityDetached$ext_streaming_mirror(this);
        }
        super.onDestroy();
    }
}
