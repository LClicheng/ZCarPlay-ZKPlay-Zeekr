package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiagnosticRedactor.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/DiagnosticRedactor;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "secret", "Lkotlin/text/Regex;", "mac", "identifier", "address", "namedDevice", "ipv6", "neverExported", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "line", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "redact", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiagnosticRedactor {
    public static final com.shilapi.xcertplay.DiagnosticRedactor INSTANCE = new com.shilapi.xcertplay.DiagnosticRedactor();
    private static final kotlin.text.Regex secret = new kotlin.text.Regex("(?i)(pass(word|phrase)?|token|private.?key|certificate|pair.?record|ssid|body=|payload=|hex=)");
    private static final kotlin.text.Regex mac = new kotlin.text.Regex("(?i)(?<![0-9a-f])(?:[0-9a-f]{2}:){5}[0-9a-f]{2}(?![0-9a-f])");
    private static final kotlin.text.Regex identifier = new kotlin.text.Regex("(?i)\\b[0-9a-f]{24,}\\b|\\b[0-9a-f]{8}-[0-9a-f-]{27,}\\b|\\b[0-9a-f]{8}-[0-9a-f]{16}\\b");
    private static final kotlin.text.Regex address = new kotlin.text.Regex("(?<![0-9])(?:[0-9]{1,3}\\.){3}[0-9]{1,3}(?![0-9])");
    private static final kotlin.text.Regex namedDevice = new kotlin.text.Regex("(?i)(phone|device|peer|host)?name[=:]");
    private static final kotlin.text.Regex ipv6 = new kotlin.text.Regex("(?i)(?:[0-9a-f]{1,4}:)*[0-9a-f]{0,4}::[0-9a-f:]*(?:%[a-z0-9_.-]+)?|(?:[0-9a-f]{1,4}:){7}[0-9a-f]{1,4}");

    private DiagnosticRedactor() {
    }

    public final boolean fpOpNeverExported(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "line");
        java.lang.String str2 = str;
        return kotlin.text.StringsKt.contains$default(str2, com.shilapi.xcertplay.CarPlayHostActivity.PROTOCOL_TRACE_PREFIX, false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str2, "PHONE ", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str2, '\n', false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str2, '\r', false, 2, (java.lang.Object) null);
    }

    public final java.lang.String redact(java.lang.String line) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(line, "line");
        if (fpOpNeverExported(line)) {
            return null;
        }
        java.lang.String str = line;
        if (secret.containsMatchIn(str) || namedDevice.containsMatchIn(str)) {
            return null;
        }
        return kotlin.text.StringsKt.take(ipv6.replace(address.replace(identifier.replace(mac.replace(str, "[address]"), "[identifier]"), "[ip]"), "[ip]"), 700);
    }
}
