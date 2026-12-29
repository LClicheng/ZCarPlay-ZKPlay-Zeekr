package com.zcplay.ext.blindspot;

import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotPrefs.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\n\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotDiagLog;", "", "<init>", "()V", "diagLogMethod", "Ljava/lang/reflect/Method;", "diagLogResolved", "", "i", "", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "tag", "", "msg", "resolveDiagLogMethod", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotDiagLog {
    public static final BlindSpotDiagLog INSTANCE = new BlindSpotDiagLog();
    private static volatile Method diagLogMethod;
    private static volatile boolean diagLogResolved;

    private BlindSpotDiagLog() {
    }

    public final void i(PluginRuntimeHost host, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Method methodFpLocateDiagTraceMethod = fpLocateDiagTraceMethod();
        Unit unit = null;
        if (methodFpLocateDiagTraceMethod != null) {
            try {
                Result.Companion companion = Result.Companion;
                BlindSpotDiagLog blindSpotDiagLog = this;
                Result.constructor-impl(methodFpLocateDiagTraceMethod.invoke(null, tag, msg));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        try {
            Result.Companion companion3 = Result.Companion;
            BlindSpotDiagLog blindSpotDiagLog2 = this;
            if (host != null) {
                host.log(tag, msg);
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    private final Method fpLocateDiagTraceMethod() {
        Object obj;
        if (diagLogResolved) {
            return diagLogMethod;
        }
        synchronized (this) {
            if (diagLogResolved) {
                return diagLogMethod;
            }
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(Class.forName("com.shilapi.xcertplay.DiagnosticLog").getMethod("i", String.class, String.class));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            diagLogMethod = (Method) obj;
            diagLogResolved = true;
            return diagLogMethod;
        }
    }
}
