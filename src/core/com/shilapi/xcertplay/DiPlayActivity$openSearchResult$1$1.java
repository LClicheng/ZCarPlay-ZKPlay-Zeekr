package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class DiPlayActivity$openSearchResult$1$1 implements java.lang.Runnable {
    final /* synthetic */ android.view.View $target;

    DiPlayActivity$openSearchResult$1$1(android.view.View view) {
        this.$target = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$target.setPressed(false);
    }
}
