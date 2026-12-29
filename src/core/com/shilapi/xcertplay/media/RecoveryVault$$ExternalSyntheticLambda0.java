package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: D8$$SyntheticClass */
public final /* synthetic */ class RecoveryVault$$ExternalSyntheticLambda0 implements java.lang.Runnable {
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ java.util.Map f$1;
    public final /* synthetic */ android.content.Context f$2;

    public /* synthetic */ RecoveryVault$$ExternalSyntheticLambda0(boolean z, java.util.Map map, android.content.Context context) {
        this.f$0 = z;
        this.f$1 = map;
        this.f$2 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.shilapi.xcertplay.media.RecoveryVault.enqueue$lambda$14(this.f$0, this.f$1, this.f$2);
    }
}
