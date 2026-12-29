package com.shilapi.xcertplay;

/* JADX INFO: compiled from: PendingReconnect.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0001J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001J\u0006\u0010\u000b\u001a\u00020\u0007R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/PendingReconnect;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "session", "Ljava/lang/ref/WeakReference;", "mark", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isPending", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "current", "clear", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PendingReconnect {
    public static final com.shilapi.xcertplay.PendingReconnect INSTANCE = new com.shilapi.xcertplay.PendingReconnect();
    private static java.lang.ref.WeakReference<java.lang.Object> session = new java.lang.ref.WeakReference<>(null);

    private PendingReconnect() {
    }

    public final void mark(java.lang.Object session2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session2, "session");
        session = new java.lang.ref.WeakReference<>(session2);
    }

    public final boolean fpVerifyQueued(java.lang.Object obj) {
        return obj != null && obj == session.get();
    }

    public final void clear() {
        session = new java.lang.ref.WeakReference<>(null);
    }
}
