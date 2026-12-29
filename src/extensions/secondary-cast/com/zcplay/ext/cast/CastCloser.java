package com.zcplay.ext.cast;

import android.app.ActivityManager;
import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CastCloser.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007J\u001b\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rH\u0002¢\u0006\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zcplay/ext/cast/CastCloser;", "", "<init>", "()V", "forceStop", "", "packageName", "", "killBackground", "context", "Landroid/content/Context;", "runShell", "command", "", "([Ljava/lang/String;)Z", "SAFE_PKG", "Lkotlin/text/Regex;", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastCloser {
    public static final CastCloser INSTANCE = new CastCloser();
    private static final Regex SAFE_PKG = new Regex("^[a-zA-Z0-9._-]+$");

    private CastCloser() {
    }

    public final boolean fpForceHalt(String str) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        String string = StringsKt.trim(str).toString();
        String str2 = string;
        if (str2.length() == 0 || !SAFE_PKG.matches(str2)) {
            return false;
        }
        String str3 = "am force-stop " + string;
        return fpRunHost(new String[]{"su", "-c", str3}) || fpRunHost(new String[]{"sh", "-c", str3});
    }

    public final boolean fpKillBg(Context context, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "packageName");
        String string = StringsKt.trim(str).toString();
        if (string.length() == 0) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            CastCloser castCloser = this;
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null) {
                return false;
            }
            activityManager.killBackgroundProcesses(string);
            obj = Result.constructor-impl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    private final boolean fpRunHost(String[] strArr) {
        Process processExec;
        boolean z = false;
        Unit unit = null;
        try {
            try {
                processExec = Runtime.getRuntime().exec(strArr);
                try {
                    if (processExec.waitFor() == 0) {
                        StringBuilder sb = new StringBuilder();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                        try {
                            BufferedReader bufferedReader2 = bufferedReader;
                            for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                                sb.append(line);
                            }
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            Locale locale = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                            String lowerCase = string.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (!StringsKt.contains$default(lowerCase, "denied", false, 2, (Object) null) && !StringsKt.contains$default(lowerCase, "securityexception", false, 2, (Object) null) && !StringsKt.contains$default(lowerCase, "error", false, 2, (Object) null)) {
                                z = true;
                            }
                            Result.Companion companion = Result.Companion;
                            CastCloser castCloser = this;
                            if (processExec != null) {
                                processExec.destroy();
                                unit = Unit.INSTANCE;
                            }
                            Result.constructor-impl(unit);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th2;
                            }
                        }
                    } else {
                        try {
                            Result.Companion companion2 = Result.Companion;
                            CastCloser castCloser2 = this;
                            if (processExec != null) {
                                processExec.destroy();
                                unit = Unit.INSTANCE;
                            }
                            Result.constructor-impl(unit);
                            return false;
                        } catch (Throwable th3) {
                            Result.Companion companion3 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th3));
                            return false;
                        }
                    }
                } catch (Throwable unused) {
                    Result.Companion companion4 = Result.Companion;
                    Process process = processExec;
                    if (processExec != null) {
                        processExec.destroy();
                        unit = Unit.INSTANCE;
                    }
                    Result.constructor-impl(unit);
                }
            } catch (Throwable th4) {
                Result.Companion companion5 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
        return z;
    }
}
