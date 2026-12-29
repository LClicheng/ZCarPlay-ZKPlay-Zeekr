package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateChecksums.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\b\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u000eJ1\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateChecksums;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LINE", "Lkotlin/text/Regex;", "parse", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "text", "parse$common", "sha256Hex", "file", "Ljava/io/File;", "sha256Hex$common", "source", "Ljava/io/InputStream;", "matches", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expected", "fileName", "actualHex", "matches$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateChecksums {
    public static final com.shilapi.xcertplay.update.UpdateChecksums INSTANCE = new com.shilapi.xcertplay.update.UpdateChecksums();
    private static final kotlin.text.Regex LINE = new kotlin.text.Regex("^([0-9a-fA-F]{64})\\s+([^\\s].*)$");

    private UpdateChecksums() {
    }

    public final java.util.Map<java.lang.String, java.lang.String> parse$common(java.lang.String text) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
        return kotlin.collections.MapsKt.toMap(kotlin.sequences.SequencesKt.mapNotNull(kotlin.text.StringsKt.lineSequence(text), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.update.UpdateChecksums$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.update.UpdateChecksums.parse$lambda$1((java.lang.String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Pair parse$lambda$1(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "line");
        kotlin.text.MatchResult matchResultFind$default = kotlin.text.Regex.find$default(LINE, kotlin.text.StringsKt.trim(str).toString(), 0, 2, (java.lang.Object) null);
        if (matchResultFind$default == null) {
            return null;
        }
        java.lang.String string = kotlin.text.StringsKt.trim((java.lang.String) matchResultFind$default.getGroupValues().get(2)).toString();
        java.lang.String lowerCase = ((java.lang.String) matchResultFind$default.getGroupValues().get(1)).toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return kotlin.TuplesKt.to(string, lowerCase);
    }

    public final java.lang.String sha256Hex$common(java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
        java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
        try {
            java.lang.String strSha256Hex$common = INSTANCE.sha256Hex$common(fileInputStream);
            kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
            return strSha256Hex$common;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final java.lang.String sha256Hex$common(java.io.InputStream source) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
        byte[] bArr = new byte[65536];
        while (true) {
            int i = source.read(bArr);
            if (i >= 0) {
                messageDigest.update(bArr, 0, i);
            } else {
                byte[] bArrDigest = messageDigest.digest();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                return kotlin.collections.ArraysKt.joinToString$default(bArrDigest, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.update.UpdateChecksums$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.update.UpdateChecksums.sha256Hex$lambda$3(((java.lang.Byte) obj).byteValue());
                    }
                }, 30, (java.lang.Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence sha256Hex$lambda$3(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Byte.valueOf(b)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean matches$common(java.util.Map<java.lang.String, java.lang.String> expected, java.lang.String fileName, java.lang.String actualHex) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(expected, "expected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fileName, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(actualHex, "actualHex");
        java.lang.String str = expected.get(fileName);
        if (str == null) {
            return false;
        }
        java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        byte[] bytes = lowerCase.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        java.lang.String lowerCase2 = actualHex.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        byte[] bytes2 = lowerCase2.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return java.security.MessageDigest.isEqual(bytes, bytes2);
    }
}
