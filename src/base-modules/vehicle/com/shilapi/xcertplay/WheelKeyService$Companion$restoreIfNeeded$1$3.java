package com.shilapi.xcertplay;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class WheelKeyService$Companion$restoreIfNeeded$1$3 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public static final WheelKeyService$Companion$restoreIfNeeded$1$3 INSTANCE = new WheelKeyService$Companion$restoreIfNeeded$1$3();

    WheelKeyService$Companion$restoreIfNeeded$1$3() {
        super(1, Thread.class, "sleep", "sleep(J)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InterruptedException {
        invoke(((Number) obj).longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) throws InterruptedException {
        Thread.sleep(j);
    }
}
