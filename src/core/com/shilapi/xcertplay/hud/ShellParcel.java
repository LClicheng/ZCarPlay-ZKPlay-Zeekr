package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: LocalAdbShell.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/hud/ShellParcel;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "output", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/String;)Ljava/lang/Integer;", "words", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ShellParcel {
    public static final com.shilapi.xcertplay.hud.ShellParcel INSTANCE = new com.shilapi.xcertplay.hud.ShellParcel();

    private ShellParcel() {
    }

    public final java.lang.Integer value(java.lang.String output) {
        java.util.List<java.lang.Long> listFpOpWords = fpOpWords(output);
        if (listFpOpWords.size() < 2 || listFpOpWords.get(0).longValue() != 0) {
            return null;
        }
        return java.lang.Integer.valueOf((int) listFpOpWords.get(1).longValue());
    }

    public final java.util.List<java.lang.Long> fpOpWords(java.lang.String str) {
        java.lang.String strSubstringAfter;
        java.lang.String strSubstringBefore$default;
        if (str == null || (strSubstringAfter = kotlin.text.StringsKt.substringAfter(str, "Parcel(", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO)) == null || (strSubstringBefore$default = kotlin.text.StringsKt.substringBefore$default(strSubstringAfter, '\'', (java.lang.String) null, 2, (java.lang.Object) null)) == null) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.List<java.lang.String> listSplit = new kotlin.text.Regex("\\s+").split(kotlin.text.StringsKt.trim(strSubstringBefore$default).toString(), 0);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str2 : listSplit) {
            if (str2.length() != 8) {
                str2 = null;
            }
            java.lang.Long longOrNull = str2 != null ? kotlin.text.StringsKt.toLongOrNull(str2, 16) : null;
            if (longOrNull != null) {
                arrayList.add(longOrNull);
            }
        }
        return arrayList;
    }
}
