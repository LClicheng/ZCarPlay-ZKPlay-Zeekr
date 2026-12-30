package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
final /* synthetic */ class Screen$instrument$2 extends FunctionReferenceImpl implements Function0<Unit> {
    Screen$instrument$2(Object obj) {
        super(0, obj, Screen.class, "removeDashboard", "removeDashboard()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m30invoke();
        return Unit.INSTANCE;
    }

    public final void m30invoke() {
        ((Screen) this.receiver).removeDashboard();
    }
}
