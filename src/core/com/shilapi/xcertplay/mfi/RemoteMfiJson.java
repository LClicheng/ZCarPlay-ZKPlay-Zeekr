package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: RemoteMfiAuthenticationClient.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/mfi/RemoteMfiJson;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "string", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "json", "name", "optionalString", "integer", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stringPattern", "Lkotlin/text/Regex;", "integerPattern", "decodeJsonString", "encoded", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RemoteMfiJson {
    public static final com.shilapi.xcertplay.mfi.RemoteMfiJson INSTANCE = new com.shilapi.xcertplay.mfi.RemoteMfiJson();

    private RemoteMfiJson() {
    }

    public final java.lang.String string(java.lang.String json, java.lang.String name) throws com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        java.lang.String strFpOpOptionalString = fpOpOptionalString(json, name);
        if (strFpOpOptionalString != null) {
            return strFpOpOptionalString;
        }
        throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Remote MFI response is missing '" + name + "'", null, 2, null);
    }

    public final java.lang.String fpOpOptionalString(java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "json");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "name");
        kotlin.text.MatchResult matchResultFind$default = kotlin.text.Regex.find$default(fpOpStringPattern(str2), str, 0, 2, (java.lang.Object) null);
        if (matchResultFind$default == null) {
            return null;
        }
        return fpUnpackJsonString((java.lang.String) matchResultFind$default.getGroupValues().get(1));
    }

    public final int integer(java.lang.String json, java.lang.String name) throws com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.text.MatchResult matchResultFind$default = kotlin.text.Regex.find$default(fpOpIntegerPattern(name), json, 0, 2, (java.lang.Object) null);
        if (matchResultFind$default == null) {
            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Remote MFI response is missing '" + name + "'", null, 2, null);
        }
        java.lang.Integer intOrNull = kotlin.text.StringsKt.toIntOrNull((java.lang.String) matchResultFind$default.getGroupValues().get(1));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Remote MFI '" + name + "' is not a valid integer", null, 2, null);
    }

    private final kotlin.text.Regex fpOpStringPattern(java.lang.String str) {
        return new kotlin.text.Regex("\\\"" + kotlin.text.Regex.Companion.escape(str) + "\\\"\\s*:\\s*\\\"((?:\\\\.|[^\\\"\\\\])*)\\\"");
    }

    private final kotlin.text.Regex fpOpIntegerPattern(java.lang.String str) {
        return new kotlin.text.Regex("\\\"" + kotlin.text.Regex.Companion.escape(str) + "\\\"\\s*:\\s*(-?\\d+)");
    }

    private final java.lang.String fpUnpackJsonString(java.lang.String str) throws com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != '\\') {
                sb.append(cCharAt);
                i = i2;
            } else {
                if (i2 >= str.length()) {
                    throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Invalid JSON string escape", null, 2, null);
                }
                int i3 = i + 2;
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 == '\"' || cCharAt2 == '/' || cCharAt2 == '\\') {
                    sb.append(cCharAt2);
                    i = i3;
                } else {
                    if (cCharAt2 == 'b') {
                        sb.append('\b');
                    } else if (cCharAt2 == 'f') {
                        sb.append('\f');
                    } else if (cCharAt2 == 'n') {
                        sb.append('\n');
                    } else if (cCharAt2 == 'r') {
                        sb.append('\r');
                    } else if (cCharAt2 == 't') {
                        sb.append('\t');
                    } else if (cCharAt2 == 'u') {
                        i += 6;
                        if (i > str.length()) {
                            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Invalid JSON unicode escape", null, 2, null);
                        }
                        java.lang.String strSubstring = str.substring(i3, i);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        java.lang.Integer intOrNull = kotlin.text.StringsKt.toIntOrNull(strSubstring, 16);
                        if (intOrNull == null) {
                            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Invalid JSON unicode escape", null, 2, null);
                        }
                        sb.append((char) intOrNull.intValue());
                        java.lang.Integer.valueOf(i);
                    } else {
                        throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Unsupported JSON string escape \\" + cCharAt2, null, 2, null);
                    }
                    i = i3;
                }
            }
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
