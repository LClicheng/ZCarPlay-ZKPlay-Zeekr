package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: MediaCodecStartup.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaCodecStartup;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "create", "T", "Lkotlin/Function0;", "configure", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "start", "release", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaCodecStartup {
    public static final com.shilapi.xcertplay.media.MediaCodecStartup INSTANCE = new com.shilapi.xcertplay.media.MediaCodecStartup();

    private MediaCodecStartup() {
    }

    public final <T> T create(kotlin.jvm.functions.Function0<? extends T> create, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> configure, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> start, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> release) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(create, "create");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configure, "configure");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(start, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(release, "release");
        T t = (T) create.invoke();
        try {
            configure.invoke(t);
            start.invoke(t);
            return t;
        } catch (java.lang.Throwable th) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                release.invoke(t);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            throw th;
        }
    }
}
