package com.zcplay.ext.performance;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformancePlugin.kt */
@Metadata(k = 3, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
final /* synthetic */ class Screen$instrument$1 extends FunctionReferenceImpl implements Function1<Context, View> {
    Screen$instrument$1(Object obj) {
        super(1, obj, Screen.class, "makeDashboard", "makeDashboard(Landroid/content/Context;)Landroid/view/View;", 0);
    }

    public final View invoke(Context context) {
        Intrinsics.checkNotNullParameter(context, "p0");
        return ((Screen) this.receiver).makeDashboard(context);
    }
}
