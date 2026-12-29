package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AndroidAmbientLight.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/AndroidAmbientLight;", "Lcom/shilapi/xcertplay/CarPlayNightModeController$LightSource;", "Landroid/hardware/SensorEventListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Landroid/hardware/SensorManager;", "kotlin.jvm.PlatformType", "sensor", "Landroid/hardware/Sensor;", "handler", "Landroid/os/Handler;", "onLux", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "available", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getAvailable", "()Z", "start", "stop", "onSensorChanged", "event", "Landroid/hardware/SensorEvent;", "onAccuracyChanged", "accuracy", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AndroidAmbientLight implements com.shilapi.xcertplay.CarPlayNightModeController.LightSource, android.hardware.SensorEventListener {
    private final android.os.Handler handler;
    private final android.hardware.SensorManager manager;
    private kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> onLux;
    private final android.hardware.Sensor sensor;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(android.hardware.Sensor sensor, int accuracy) {
    }

    public AndroidAmbientLight(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.hardware.SensorManager sensorManager = (android.hardware.SensorManager) context.getSystemService(android.hardware.SensorManager.class);
        this.manager = sensorManager;
        this.sensor = sensorManager != null ? sensorManager.getDefaultSensor(5) : null;
        this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
    }

    @Override // com.shilapi.xcertplay.CarPlayNightModeController.LightSource
    public boolean getAvailable() {
        return this.sensor != null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    @Override // com.shilapi.xcertplay.CarPlayNightModeController.LightSource
    public boolean start(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> onLux) {
        java.lang.Object obj;
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onLux, "onLux");
        stop();
        android.hardware.Sensor sensor = this.sensor;
        if (sensor == null) {
            return false;
        }
        this.onLux = onLux;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.AndroidAmbientLight androidAmbientLight = this;
            android.hardware.SensorManager sensorManager = this.manager;
            if (sensorManager != null) {
                boolean zRegisterListener = sensorManager.registerListener(this, sensor, 3, this.handler);
                z = true;
                if (!zRegisterListener) {
                    z = false;
                }
            } else {
                z = false;
            }
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        boolean zBooleanValue = ((java.lang.Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            stop();
        }
        return zBooleanValue;
    }

    @Override // com.shilapi.xcertplay.CarPlayNightModeController.LightSource
    public void stop() {
        this.onLux = null;
        android.hardware.SensorManager sensorManager = this.manager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(android.hardware.SensorEvent event) {
        kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> function1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (event.sensor.getType() != 5 || (function1 = this.onLux) == null) {
            return;
        }
        float[] fArr = event.values;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(fArr, "values");
        java.lang.Float fFirstOrNull = kotlin.collections.ArraysKt.firstOrNull(fArr);
        function1.invoke(java.lang.Float.valueOf(fFirstOrNull != null ? fFirstOrNull.floatValue() : Float.NaN));
    }
}
