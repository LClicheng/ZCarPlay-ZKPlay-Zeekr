package com.zcplay.ext.performance;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Results.kt */
@Metadata(k = 3, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
final /* synthetic */ class Results$best$1 extends FunctionReferenceImpl implements Function1<File, JSONObject> {
    Results$best$1(Object obj) {
        super(1, obj, Results.class, "read", "read(Ljava/io/File;)Lorg/json/JSONObject;", 0);
    }

    public final JSONObject invoke(File file) {
        Intrinsics.checkNotNullParameter(file, "p0");
        return ((Results) this.receiver).read(file);
    }
}
