package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: AndroidMediaSink.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001b\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"intOrNull", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/media/MediaFormat;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Landroid/media/MediaFormat;Ljava/lang/String;)Ljava/lang/Integer;", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AndroidMediaSinkKt {
    public static final java.lang.Integer intOrNull(android.media.MediaFormat mediaFormat, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "key");
        if (!mediaFormat.containsKey(str)) {
            return null;
        }
        try {
            return java.lang.Integer.valueOf(mediaFormat.getInteger(str));
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
