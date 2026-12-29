package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessReceiveDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"readBoundedDiagnosticFile", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "path", "maxBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class WirelessReceiveDiagnosticsKt {
    public static final java.lang.String readBoundedDiagnosticFile(java.lang.String str, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
        if (android.os.Process.myUid() >= 10000 && (str.startsWith("/sys/class/net/") || str.startsWith("/proc/net/snmp"))) {
            throw new java.io.IOException("selinux_restricted");
        }
        java.io.FileInputStream fileInputStream = new java.io.FileInputStream(new java.io.File(str));
        try {
            java.io.FileInputStream fileInputStream2 = fileInputStream;
            int i2 = i + 1;
            byte[] bArr = new byte[i2];
            int i3 = 0;
            while (i3 < i2) {
                int i4 = fileInputStream2.read(bArr, i3, i2 - i3);
                if (i4 < 0) {
                    break;
                }
                if (i4 == 0) {
                    throw new java.io.IOException();
                }
                i3 += i4;
            }
            if (i3 <= i) {
                java.lang.String str2 = new java.lang.String(bArr, 0, i3, kotlin.text.Charsets.US_ASCII);
                kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
                return str2;
            }
            throw new java.io.IOException();
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }
}
