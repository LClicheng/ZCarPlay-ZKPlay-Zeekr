package com.shilapi.xcertplay;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ZeekrMediaCenterAdapter.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ZeekrMediaCenterAdapter$publish$holder$3$3 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    ZeekrMediaCenterAdapter$publish$holder$3$3(Object obj) {
        super(2, obj, ZeekrMediaCenterAdapter.class, "recordIconRead", "recordIconRead(II)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        ((ZeekrMediaCenterAdapter) this.receiver).recordIconRead(i, i2);
    }
}
