package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaChannelHealth.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CinemaChannelHealth$nextHlsProbe$lines$1 extends FunctionReferenceImpl implements Function1<String, String> {
    public static final CinemaChannelHealth$nextHlsProbe$lines$1 INSTANCE = new CinemaChannelHealth$nextHlsProbe$lines$1();

    CinemaChannelHealth$nextHlsProbe$lines$1() {
        super(1, StringsKt.class, "trim", "trim(Ljava/lang/String;)Ljava/lang/String;", 1);
    }

    public final String invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "p0");
        return StringsKt.trim(str).toString();
    }
}
