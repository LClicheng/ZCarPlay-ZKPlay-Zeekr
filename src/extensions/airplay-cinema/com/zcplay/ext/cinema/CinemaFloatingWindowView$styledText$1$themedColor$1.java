package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CinemaFloatingWindowView.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CinemaFloatingWindowView$styledText$1$themedColor$1 extends FunctionReferenceImpl implements Function1<Boolean, Integer> {
    CinemaFloatingWindowView$styledText$1$themedColor$1(Object obj) {
        super(1, obj, CinemaTheme.class, "primaryText", "primaryText(Z)I", 0);
    }

    public final Integer invoke(boolean z) {
        return Integer.valueOf(((CinemaTheme) this.receiver).primaryText(z));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Boolean) obj).booleanValue());
    }
}
