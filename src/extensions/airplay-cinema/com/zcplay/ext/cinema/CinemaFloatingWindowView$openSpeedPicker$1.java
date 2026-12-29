package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CinemaFloatingWindowView.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CinemaFloatingWindowView$openSpeedPicker$1 extends FunctionReferenceImpl implements Function0<Unit> {
    CinemaFloatingWindowView$openSpeedPicker$1(Object obj) {
        super(0, obj, CinemaFloatingWindowView.class, "rescheduleIfPlaying", "rescheduleIfPlaying()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m41invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m41invoke() {
        ((CinemaFloatingWindowView) this.receiver).rescheduleIfPlaying();
    }
}
