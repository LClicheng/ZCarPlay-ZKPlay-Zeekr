package com.zcplay.ext.cinema;

import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaSourcesDialog.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CinemaSourcesDialog$showAddressInput$1$1$1 extends FunctionReferenceImpl implements Function1<URL, Unit> {
    public static final CinemaSourcesDialog$showAddressInput$1$1$1 INSTANCE = new CinemaSourcesDialog$showAddressInput$1$1$1();

    CinemaSourcesDialog$showAddressInput$1$1$1() {
        super(1, CinemaSourcesDialogKt.class, "verifyCinemaUrlNetwork", "verifyCinemaUrlNetwork(Ljava/net/URL;)V", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((URL) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(URL url) {
        Intrinsics.checkNotNullParameter(url, "p0");
        CinemaSourcesDialogKt.verifyCinemaUrlNetwork(url);
    }
}
