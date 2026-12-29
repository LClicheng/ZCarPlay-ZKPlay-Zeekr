package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CinemaStageActivityDelegate.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CinemaStageActivityDelegate$showPlaybackDisplayPicker$1 extends FunctionReferenceImpl implements Function0<Unit> {
    CinemaStageActivityDelegate$showPlaybackDisplayPicker$1(Object obj) {
        super(0, obj, CinemaStageActivityDelegate.class, "scheduleHudHide", "scheduleHudHide()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m127invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m127invoke() {
        ((CinemaStageActivityDelegate) this.receiver).scheduleHudHide();
    }
}
