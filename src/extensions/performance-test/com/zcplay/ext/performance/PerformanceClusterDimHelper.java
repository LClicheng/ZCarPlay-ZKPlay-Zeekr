package com.zcplay.ext.performance;

import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.view.Display;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Instrument.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\"\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zcplay/ext/performance/PerformanceClusterDimHelper;", "", "<init>", "()V", "SERVICE_NAME", "", "DESCRIPTOR", "TXN_NOTIFY_PROJECT_SCREEN_SWITCH", "", "shouldToggleDimSwitch", "", "display", "Landroid/view/Display;", "setProjectScreenSwitch", "on", "onLog", "Lkotlin/Function1;", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
final class PerformanceClusterDimHelper {
    private static final String DESCRIPTOR = "ecarx.dimprotocol.custom.service.IDimNaviService";
    public static final PerformanceClusterDimHelper INSTANCE = new PerformanceClusterDimHelper();
    private static final String SERVICE_NAME = "DimNaviService";
    private static final int TXN_NOTIFY_PROJECT_SCREEN_SWITCH = 9;

    private PerformanceClusterDimHelper() {
    }

    public final boolean shouldToggleDimSwitch(Display display) {
        Object obj;
        Intrinsics.checkNotNullParameter(display, "display");
        if (!StringsKt.equals(Build.DEVICE, "msmnile_gvmq", true) || !StringsKt.equals(Build.PRODUCT, "geely_fx11", true) || !StringsKt.equals(Build.MODEL, "CS11_A4", true)) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            PerformanceClusterDimHelper performanceClusterDimHelper = this;
            obj = Result.constructor-impl(display.getMode());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Display.Mode mode = (Display.Mode) obj;
        if (mode == null) {
            return false;
        }
        return display.getDisplayId() != 0 && (display.getFlags() & 8) != 0 && mode.getPhysicalWidth() == 1920 && mode.getPhysicalHeight() == 720;
    }

    public final boolean setProjectScreenSwitch(boolean on, Function1<? super String, Unit> onLog) {
        Object obj;
        Intrinsics.checkNotNullParameter(onLog, "onLog");
        try {
            Result.Companion companion = Result.Companion;
            PerformanceClusterDimHelper performanceClusterDimHelper = this;
            Object objInvoke = Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, SERVICE_NAME);
            obj = Result.constructor-impl(objInvoke instanceof IBinder ? (IBinder) objInvoke : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        IBinder iBinder = (IBinder) (Result.isFailure-impl(obj) ? null : obj);
        if (iBinder == null) {
            return false;
        }
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        Parcel parcelObtain2 = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain2, "obtain(...)");
        try {
            parcelObtain.writeInterfaceToken(DESCRIPTOR);
            parcelObtain.writeInt(on ? 1 : 0);
            iBinder.transact(TXN_NOTIFY_PROJECT_SCREEN_SWITCH, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            onLog.invoke("DIM cluster switch(" + on + ") ok");
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return true;
        } catch (Throwable th2) {
            try {
                onLog.invoke("DIM cluster switch(" + on + ") failed: " + th2.getMessage());
                return false;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
