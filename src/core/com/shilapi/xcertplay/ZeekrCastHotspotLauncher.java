package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ZeekrCastHotspotLauncher.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u000bJ4\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00150\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrCastHotspotLauncher;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PACKAGE_NAME", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAIN_ACTIVITY", "PSD_MAIN_ACTIVITY", "CHOOSE_ACTIVITY", "AOSP_TETHER_SETTINGS_ACTION", "isZeekrCastInstalled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "candidateIntents", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/content/Intent;", "zeekrInstalled", "open", "start", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onAllFailed", "Lkotlin/Function0;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrCastHotspotLauncher {
    public static final java.lang.String AOSP_TETHER_SETTINGS_ACTION = "com.android.settings.WIFI_TETHER_SETTINGS";
    public static final java.lang.String CHOOSE_ACTIVITY = "com.zeekr.dlnavideo.ChooseActivity";
    public static final com.shilapi.xcertplay.ZeekrCastHotspotLauncher INSTANCE = new com.shilapi.xcertplay.ZeekrCastHotspotLauncher();
    public static final java.lang.String MAIN_ACTIVITY = "com.zeekr.dlnavideo.MainActivity";
    public static final java.lang.String PACKAGE_NAME = "com.zeekr.dlnavideo";
    public static final java.lang.String PSD_MAIN_ACTIVITY = "com.zeekr.dlnavideo.PsdMainActivity";

    private ZeekrCastHotspotLauncher() {
    }

    public final boolean fpVerifyZeekrMirrorInstalled(android.content.Context context) {
        java.lang.Object obj;
        java.lang.Object obj2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.ZeekrCastHotspotLauncher zeekrCastHotspotLauncher = this;
            packageManager.getApplicationInfo(PACKAGE_NAME, 0);
            obj = kotlin.Result.constructor-impl(true);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (((java.lang.Boolean) obj).booleanValue()) {
            return true;
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.ZeekrCastHotspotLauncher zeekrCastHotspotLauncher2 = this;
            obj2 = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(packageManager.getLaunchIntentForPackage(PACKAGE_NAME) != null));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = false;
        }
        return ((java.lang.Boolean) obj2).booleanValue();
    }

    public static /* synthetic */ java.util.List candidateIntents$default(com.shilapi.xcertplay.ZeekrCastHotspotLauncher zeekrCastHotspotLauncher, android.content.Context context, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = zeekrCastHotspotLauncher.fpVerifyZeekrMirrorInstalled(context);
        }
        return zeekrCastHotspotLauncher.fpOpCandidateIntents(context, z);
    }

    public final java.util.List<android.content.Intent> fpOpCandidateIntents(android.content.Context context, boolean z) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = !(context instanceof android.app.Activity);
        if (!z) {
            return kotlin.collections.CollectionsKt.listOf(candidateIntents$prepare(new android.content.Intent(AOSP_TETHER_SETTINGS_ACTION), z2));
        }
        java.util.List listCreateListBuilder = kotlin.collections.CollectionsKt.createListBuilder();
        android.content.Intent intent = new android.content.Intent();
        intent.setComponent(new android.content.ComponentName(PACKAGE_NAME, MAIN_ACTIVITY));
        listCreateListBuilder.add(candidateIntents$prepare(intent, z2));
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(context.getPackageManager().getLaunchIntentForPackage(PACKAGE_NAME));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        android.content.Intent intent2 = (android.content.Intent) obj;
        if (intent2 != null) {
            listCreateListBuilder.add(candidateIntents$prepare(new android.content.Intent(intent2), z2));
        } else {
            android.content.Intent intent3 = new android.content.Intent();
            intent3.setComponent(new android.content.ComponentName(PACKAGE_NAME, CHOOSE_ACTIVITY));
            listCreateListBuilder.add(candidateIntents$prepare(intent3, z2));
        }
        listCreateListBuilder.add(candidateIntents$prepare(new android.content.Intent(AOSP_TETHER_SETTINGS_ACTION), z2));
        return kotlin.collections.CollectionsKt.build(listCreateListBuilder);
    }

    private static final android.content.Intent candidateIntents$prepare(android.content.Intent intent, boolean z) {
        if (z) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.ZeekrCastHotspotLauncher$open$1, reason: invalid class name */
    /* JADX INFO: compiled from: ZeekrCastHotspotLauncher.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<android.content.Intent, kotlin.Unit> {
        AnonymousClass1(java.lang.Object obj) {
            super(1, obj, android.content.Context.class, "startActivity", "startActivity(Landroid/content/Intent;)V", 0);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((android.content.Intent) obj);
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(android.content.Intent intent) {
            ((android.content.Context) this.receiver).startActivity(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean open$default(com.shilapi.xcertplay.ZeekrCastHotspotLauncher zeekrCastHotspotLauncher, android.content.Context context, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function1 = new com.shilapi.xcertplay.ZeekrCastHotspotLauncher.AnonymousClass1(context);
        }
        if ((i & 4) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.ZeekrCastHotspotLauncher$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return kotlin.Unit.INSTANCE;
                }
            };
        }
        return zeekrCastHotspotLauncher.open(context, function1, function0);
    }

    public final boolean open(android.content.Context context, kotlin.jvm.functions.Function1<? super android.content.Intent, kotlin.Unit> start, kotlin.jvm.functions.Function0<kotlin.Unit> onAllFailed) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(start, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onAllFailed, "onAllFailed");
        for (android.content.Intent intent : candidateIntents$default(this, context, false, 2, null)) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.ZeekrCastHotspotLauncher zeekrCastHotspotLauncher = this;
                start.invoke(intent);
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isSuccess-impl(obj)) {
                return true;
            }
        }
        onAllFailed.invoke();
        return false;
    }
}
