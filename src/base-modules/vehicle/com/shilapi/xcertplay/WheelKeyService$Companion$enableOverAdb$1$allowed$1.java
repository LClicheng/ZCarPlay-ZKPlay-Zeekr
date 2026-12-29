package com.shilapi.xcertplay;

import com.shilapi.xcertplay.adb.LocalAdb;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class WheelKeyService$Companion$enableOverAdb$1$allowed$1 extends FunctionReferenceImpl implements Function1<String, String> {
    WheelKeyService$Companion$enableOverAdb$1$allowed$1(Object obj) {
        super(1, obj, LocalAdb.class, "shell", "shell(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    public final String invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "p0");
        return ((LocalAdb) this.receiver).shell(str);
    }
}
