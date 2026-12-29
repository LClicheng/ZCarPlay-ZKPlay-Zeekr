package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: BluetoothRfcommDuplexStream.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"PERMISSION_ERRNO", "Lkotlin/text/Regex;", "refusedIoctl", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BluetoothRfcommDuplexStreamKt {
    private static final kotlin.text.Regex PERMISSION_ERRNO = new kotlin.text.Regex("\\bE(ACCES|PERM)\\b");

    public static final boolean fpOpRefusedIoctl(java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        java.util.Iterator it = kotlin.sequences.SequencesKt.take(kotlin.sequences.SequencesKt.generateSequence(th, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStreamKt$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStreamKt.refusedIoctl$lambda$0((java.lang.Throwable) obj);
            }
        }), 8).iterator();
        while (it.hasNext()) {
            java.lang.String message = ((java.lang.Throwable) it.next()).getMessage();
            if (message != null) {
                if (PERMISSION_ERRNO.containsMatchIn(message)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Throwable refusedIoctl$lambda$0(java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return th.getCause();
    }
}
