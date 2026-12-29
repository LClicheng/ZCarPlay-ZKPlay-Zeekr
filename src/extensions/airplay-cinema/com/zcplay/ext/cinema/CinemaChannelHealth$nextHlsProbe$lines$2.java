package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaChannelHealth.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CinemaChannelHealth$nextHlsProbe$lines$2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public static final CinemaChannelHealth$nextHlsProbe$lines$2 INSTANCE = new CinemaChannelHealth$nextHlsProbe$lines$2();

    CinemaChannelHealth$nextHlsProbe$lines$2() {
        super(1, StringsKt.class, "isNotBlank", "isNotBlank(Ljava/lang/CharSequence;)Z", 1);
    }

    public final Boolean invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "p0");
        return Boolean.valueOf(!StringsKt.isBlank(str));
    }
}
