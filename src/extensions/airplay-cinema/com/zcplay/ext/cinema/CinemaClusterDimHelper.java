package com.zcplay.ext.cinema;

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

/* JADX INFO: compiled from: CinemaSecondaryPresentation.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014J\"\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaClusterDimHelper;", "", "<init>", "()V", "SERVICE_NAME", "", "DESCRIPTOR", "TXN_NOTIFY_PROJECT_SCREEN_SWITCH", "", "isGeelyFx11Cluster", "", "device", "product", "model", "displayId", "width", "height", "flags", "shouldToggleDimSwitch", "display", "Landroid/view/Display;", "setProjectScreenSwitch", "on", "onLog", "Lkotlin/Function1;", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaClusterDimHelper {
    private static final String DESCRIPTOR = "ecarx.dimprotocol.custom.service.IDimNaviService";
    public static final CinemaClusterDimHelper INSTANCE = new CinemaClusterDimHelper();
    private static final String SERVICE_NAME = "DimNaviService";
    private static final int TXN_NOTIFY_PROJECT_SCREEN_SWITCH = 9;

    private CinemaClusterDimHelper() {
    }

    public static /* synthetic */ boolean isGeelyFx11Cluster$default(CinemaClusterDimHelper cinemaClusterDimHelper, String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = Build.DEVICE;
            Intrinsics.checkNotNullExpressionValue(str, "DEVICE");
        }
        String str4 = str;
        if ((i5 & 2) != 0) {
            str2 = Build.PRODUCT;
            Intrinsics.checkNotNullExpressionValue(str2, "PRODUCT");
        }
        String str5 = str2;
        if ((i5 & 4) != 0) {
            str3 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(str3, "MODEL");
        }
        return cinemaClusterDimHelper.fpVerifyGeelyFx11Dash(str4, str5, str3, i, i2, i3, i4);
    }

    public final boolean fpVerifyGeelyFx11Dash(String str, String str2, String str3, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, "device");
        Intrinsics.checkNotNullParameter(str2, "product");
        Intrinsics.checkNotNullParameter(str3, "model");
        return StringsKt.equals(str, "msmnile_gvmq", true) && StringsKt.equals(str2, "geely_fx11", true) && StringsKt.equals(str3, "CS11_A4", true) && i != 0 && (i4 & 8) != 0 && i2 == 1920 && i3 == 720;
    }

    public final boolean shouldToggleDimSwitch(Display display) {
        Object obj;
        Intrinsics.checkNotNullParameter(display, "display");
        try {
            Result.Companion companion = Result.Companion;
            CinemaClusterDimHelper cinemaClusterDimHelper = this;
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
        return isGeelyFx11Cluster$default(this, null, null, null, display.getDisplayId(), mode.getPhysicalWidth(), mode.getPhysicalHeight(), display.getFlags(), 7, null);
    }

    public final boolean setProjectScreenSwitch(boolean on, Function1<? super String, Unit> onLog) {
        Object obj;
        Intrinsics.checkNotNullParameter(onLog, "onLog");
        try {
            Result.Companion companion = Result.Companion;
            CinemaClusterDimHelper cinemaClusterDimHelper = this;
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
            onLog.invoke("DIM cluster projection switch(" + on + ") ok");
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return true;
        } catch (Throwable th2) {
            try {
                onLog.invoke("DIM cluster projection switch(" + on + ") failed: " + th2.getMessage());
                return false;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
