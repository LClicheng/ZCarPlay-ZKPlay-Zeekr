package com.zcplay.ext.cast;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CastLauncher.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/zcplay/ext/cast/CastLauncher;", "", "<init>", "()V", "launchApp", "Lcom/zcplay/ext/cast/CastLaunchResult;", "context", "Landroid/content/Context;", "packageName", "", "displayId", "", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastLauncher {
    public static final CastLauncher INSTANCE = new CastLauncher();

    private CastLauncher() {
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    public final CastLaunchResult fpLaunchClient(Context context, String str, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "packageName");
        if (i <= 0) {
            return new CastLaunchResult(false, "请先选择目标副屏");
        }
        try {
            Result.Companion companion = Result.Companion;
            CastLauncher castLauncher = this;
            obj = Result.constructor-impl(context.getPackageManager().getLaunchIntentForPackage(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        String str2 = null;
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Intent intent = (Intent) obj;
        if (intent == null) {
            return new CastLaunchResult(false, "该应用没有可启动的入口");
        }
        intent.addFlags(268435456);
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                activityOptionsMakeBasic.setLaunchDisplayId(i);
                context.startActivity(intent, activityOptionsMakeBasic.toBundle());
            } else {
                context.startActivity(intent);
            }
            return new CastLaunchResult(true, str2, 2, str2);
        } catch (SecurityException e) {
            String message = e.getMessage();
            if (message == null) {
                str2 = "SecurityException";
            } else {
                str2 = StringsKt.isBlank(message) ? null : message;
                if (str2 == null) {
                    str2 = "SecurityException";
                }
            }
            return new CastLaunchResult(false, "系统拒绝向该屏幕投放（" + str2 + "）");
        } catch (Throwable th2) {
            return new CastLaunchResult(false, "投放失败（" + th2.getClass().getSimpleName() + "）");
        }
    }
}
