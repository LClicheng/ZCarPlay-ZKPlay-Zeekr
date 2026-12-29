package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Instrument.kt */
@Metadata(k = 3, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
final /* synthetic */ class Instrument$showPanel$1$dialog$1$dismiss$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    Instrument$showPanel$1$dialog$1$dismiss$1(Object obj) {
        super(1, obj, Instrument.class, "log", "log(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "p0");
        ((Instrument) this.receiver).log(str);
    }
}
