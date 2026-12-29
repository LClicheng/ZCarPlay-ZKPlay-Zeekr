package com.shilapi.xcertplay.adb;

/* JADX INFO: compiled from: LocalAdb.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/adb/InteractiveResponseBuffer;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "bytes", "Ljava/io/ByteArrayOutputStream;", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "complete", "getComplete", "()Z", "accept", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "text", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InteractiveResponseBuffer {
    private final java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream();
    private boolean complete;

    public final boolean getComplete() {
        return this.complete;
    }

    public final void accept(byte[] payload) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.complete || this.bytes.size() + payload.length > 4096) {
            throw new java.io.IOException("interactive response limit");
        }
        this.bytes.write(payload);
        java.lang.String string = this.bytes.toString("UTF-8");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(string, "done\n")) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(string);
            if (!kotlin.text.StringsKt.endsWith$default(string, "\ndone\n", false, 2, (java.lang.Object) null)) {
                return;
            }
        }
        this.complete = true;
    }

    public final java.lang.String text() throws java.io.UnsupportedEncodingException {
        java.lang.String string = this.bytes.toString("UTF-8");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return kotlin.text.StringsKt.trimEnd(kotlin.text.StringsKt.removeSuffix(string, "done\n"), new char[]{'\n', '\r'});
    }
}
