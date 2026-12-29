package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: WirelessConnectionProof.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u001b\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\u0011J\u000e\u0010\t\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006J\u001b\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006J\u001b\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0015\u001a\u00020\u000eJ\b\u0010\u0016\u001a\u00020\u000eH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/WirelessConnectionProof;", "S", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "generation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Ljava/lang/Object;", "authenticated", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rendered", "confirmation", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "begin", "activate", "(ILjava/lang/Object;)V", "hasActiveSession", "hasRenderedFrame", "end", "clear", "confirmIfReady", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WirelessConnectionProof<S> {
    private boolean authenticated;
    private kotlin.jvm.functions.Function0<kotlin.Unit> confirmation;
    private int generation = -1;
    private boolean rendered;
    private S session;

    public final synchronized void begin(int generation, kotlin.jvm.functions.Function0<kotlin.Unit> confirmation) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(confirmation, "confirmation");
        clear();
        this.generation = generation;
        this.confirmation = confirmation;
    }

    public final synchronized void fpOpActivate(int i, S s) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(s, "session");
        if (this.generation == i && this.session != s) {
            this.session = s;
            this.authenticated = false;
            this.rendered = false;
        }
    }

    public final synchronized void fpOpAuthenticated(int i) {
        if (this.generation == i && this.session != null) {
            this.authenticated = true;
            fpConfirmIfPrimed();
        }
    }

    public final synchronized void fpOpRendered(int i, S s) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(s, "session");
        if (this.generation == i && this.session == s) {
            this.rendered = true;
            fpConfirmIfPrimed();
        }
    }

    public final synchronized boolean hasActiveSession(int generation) {
        return this.generation == generation && this.session != null;
    }

    public final synchronized boolean fpHoldsRenderedSlice(int i) {
        return this.generation == i && this.session != null && this.rendered;
    }

    public final synchronized void end(int generation, S session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        if (this.generation == generation && this.session == session) {
            this.session = null;
            this.authenticated = false;
            this.rendered = false;
        }
    }

    public final synchronized void clear() {
        this.generation = -1;
        this.session = null;
        this.authenticated = false;
        this.rendered = false;
        this.confirmation = null;
    }

    private final void fpConfirmIfPrimed() {
        kotlin.jvm.functions.Function0<kotlin.Unit> function0;
        if (this.authenticated && this.rendered && (function0 = this.confirmation) != null) {
            this.confirmation = null;
            function0.invoke();
        }
    }
}
