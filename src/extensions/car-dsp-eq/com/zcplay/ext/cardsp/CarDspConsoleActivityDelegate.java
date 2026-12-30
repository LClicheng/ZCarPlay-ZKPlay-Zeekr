package com.zcplay.ext.cardsp;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.shell.api.ActivityDelegate;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarDspConsoleActivityDelegate.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspConsoleActivityDelegate;", "Lcom/zcplay/shell/api/ActivityDelegate;", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;)V", "controller", "Lcom/zcplay/ext/cardsp/CarDspConsoleController;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "onDestroy", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspConsoleActivityDelegate implements ActivityDelegate {
    private final Activity activity;
    private final CarDspConsoleController controller;
    private final PluginRuntimeHost host;

    public CarDspConsoleActivityDelegate(Activity activity, PluginRuntimeHost pluginRuntimeHost) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pluginRuntimeHost, "host");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        this.controller = new CarDspConsoleController(activity, pluginRuntimeHost, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleActivityDelegate$$ExternalSyntheticLambda0
            public final Object invoke() {
                return CarDspConsoleActivityDelegate.controller$lambda$0(this.f$0);
            }
        });
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    public boolean onBackPressed() {
        return super.onBackPressed();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.controller.fpOnViewportChanged();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        super.onMultiWindowModeChanged(z, configuration);
        this.controller.fpOnViewportChanged();
    }

    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        super.onPictureInPictureModeChanged(z, configuration);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public void onStart() {
        super.onStart();
    }

    public void onStop() {
        super.onStop();
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit controller$lambda$0(CarDspConsoleActivityDelegate carDspConsoleActivityDelegate) {
        carDspConsoleActivityDelegate.activity.finish();
        return Unit.INSTANCE;
    }

    public void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        this.activity.setContentView(this.controller.fpComposeRootWidget());
        boolean zResolveHostNightMode$ext_car_dsp_eq = CarDspConsoleController.INSTANCE.resolveHostNightMode$ext_car_dsp_eq(this.activity);
        CarDspConsoleController.INSTANCE.applyImmersiveWindow$ext_car_dsp_eq(this.activity.getWindow(), zResolveHostNightMode$ext_car_dsp_eq ? -15986408 : -1314570, zResolveHostNightMode$ext_car_dsp_eq ? -15525340 : -2103312);
    }

    public void onResume() {
        this.controller.fpLaunchLiveMeters();
    }

    public void onPause() {
        this.controller.fpHoldLiveMeters();
    }

    public void onDestroy() {
        this.controller.destroy();
    }
}
