package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SessionLogFile.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class SessionLogFile$writer$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.SessionLogFile.PendingLine, kotlin.Unit> {
    SessionLogFile$writer$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.SessionLogFile.class, "drain", "drain(Lcom/shilapi/xcertplay/SessionLogFile$PendingLine;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((com.shilapi.xcertplay.SessionLogFile.PendingLine) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(com.shilapi.xcertplay.SessionLogFile.PendingLine pendingLine) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pendingLine, "p0");
        ((com.shilapi.xcertplay.SessionLogFile) this.receiver).drain(pendingLine);
    }
}
