package com.zcplay.ext.performance;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformancePlugin.kt */
@Metadata(k = 3, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
final /* synthetic */ class PerformancePlugin$contributeSettings$open$1 extends FunctionReferenceImpl implements Function1<Context, Unit> {
    PerformancePlugin$contributeSettings$open$1(Object obj) {
        super(1, obj, PerformancePlugin.class, "openPerformance", "openPerformance(Landroid/content/Context;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Context) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Context context) {
        Intrinsics.checkNotNullParameter(context, "p0");
        ((PerformancePlugin) this.receiver).openPerformance(context);
    }
}
