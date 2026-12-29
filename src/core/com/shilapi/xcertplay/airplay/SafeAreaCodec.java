package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: SafeArea.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/airplay/SafeAreaCodec;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "encode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rect", "Lcom/shilapi/xcertplay/airplay/SafeAreaRect;", "decode", "value", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SafeAreaCodec {
    public static final com.shilapi.xcertplay.airplay.SafeAreaCodec INSTANCE = new com.shilapi.xcertplay.airplay.SafeAreaCodec();

    private SafeAreaCodec() {
    }

    public final java.lang.String encode(com.shilapi.xcertplay.airplay.SafeAreaRect rect) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rect, "rect");
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{java.lang.Integer.valueOf(rect.getLeft()), java.lang.Integer.valueOf(rect.getTop()), java.lang.Integer.valueOf(rect.getRight()), java.lang.Integer.valueOf(rect.getBottom())}), ",", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
    }

    public final com.shilapi.xcertplay.airplay.SafeAreaRect decode(java.lang.String value) {
        java.util.List listSplit$default;
        if (value == null || (listSplit$default = kotlin.text.StringsKt.split$default(value, new char[]{','}, false, 0, 6, (java.lang.Object) null)) == null || listSplit$default.size() != 4) {
            return null;
        }
        try {
            return new com.shilapi.xcertplay.airplay.SafeAreaRect(java.lang.Integer.parseInt((java.lang.String) listSplit$default.get(0)), java.lang.Integer.parseInt((java.lang.String) listSplit$default.get(1)), java.lang.Integer.parseInt((java.lang.String) listSplit$default.get(2)), java.lang.Integer.parseInt((java.lang.String) listSplit$default.get(3)));
        } catch (java.lang.IllegalArgumentException unused) {
            return null;
        }
    }
}
