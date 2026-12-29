package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayVideoSurface.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B/\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0014\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u0004\u0018\u00018\u00002\b\u0010\t\u001a\u0004\u0018\u00018\u0000@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayVideoSurfaceOwner;", "T", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "detach", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "release", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "value", "current", "getCurrent", "()Ljava/lang/Object;", "Ljava/lang/Object;", "owned", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "replace", "surface", "releaseOnDetach", "(Ljava/lang/Object;Z)V", "clear", "(Ljava/lang/Object;)V", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayVideoSurfaceOwner<T> {
    private T current;
    private final kotlin.jvm.functions.Function1<T, kotlin.Unit> detach;
    private boolean owned;
    private final kotlin.jvm.functions.Function1<T, kotlin.Unit> release;

    /* JADX WARN: Multi-variable type inference failed */
    public CarPlayVideoSurfaceOwner(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "detach");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "release");
        this.detach = function1;
        this.release = function2;
    }

    public final T getCurrent() {
        return this.current;
    }

    public final void replace(T surface, boolean releaseOnDetach) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(surface, "surface");
        if (this.current == surface) {
            return;
        }
        clear();
        this.current = surface;
        this.owned = releaseOnDetach;
    }

    public final void clear(T surface) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(surface, "surface");
        if (this.current == surface) {
            clear();
        }
    }

    public final void clear() {
        T t = this.current;
        if (t == null) {
            return;
        }
        boolean z = this.owned;
        this.current = null;
        this.owned = false;
        try {
            this.detach.invoke(t);
        } finally {
            if (z) {
                this.release.invoke(t);
            }
        }
    }
}
