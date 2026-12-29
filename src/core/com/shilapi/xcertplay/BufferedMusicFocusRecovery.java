package com.shilapi.xcertplay;

/* JADX INFO: compiled from: BufferedMusicFocusRecovery.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012&\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0011\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\fJ\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/BufferedMusicFocusRecovery;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "standard", "Lcom/shilapi/xcertplay/StandardMediaSessionAdapter;", "packageName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hasVendorSourceArbitrator", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lookupOwner", "Lkotlin/Function2;", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/StandardMediaSessionAdapter;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "main", "Landroid/os/Handler;", "onPermanentLoss", "onPhoneResume", "resumeCheckRevision", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/lang/Long;", "checkResumedOwner", "revision", "attempt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isSelf", "owner", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BufferedMusicFocusRecovery {

    @java.lang.Deprecated
    public static final long OWNER_RECHECK_MILLIS = 120;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> hasVendorSourceArbitrator;
    private final kotlin.jvm.functions.Function2<java.lang.String, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>, kotlin.Unit> lookupOwner;
    private final android.os.Handler main;
    private final java.lang.String packageName;
    private java.lang.Long resumeCheckRevision;
    private final com.shilapi.xcertplay.StandardMediaSessionAdapter standard;
    private static final com.shilapi.xcertplay.BufferedMusicFocusRecovery.Companion Companion = new com.shilapi.xcertplay.BufferedMusicFocusRecovery.Companion(null);
    private static final long[] RESUME_RECHECK_MILLIS = {120, 350};

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BufferedMusicFocusRecovery(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, java.lang.String str, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>, kotlin.Unit> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(standardMediaSessionAdapter, "standard");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "hasVendorSourceArbitrator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "lookupOwner");
        this.standard = standardMediaSessionAdapter;
        this.packageName = str;
        this.hasVendorSourceArbitrator = function0;
        this.lookupOwner = function2;
        this.main = new android.os.Handler(android.os.Looper.getMainLooper());
    }

    public /* synthetic */ BufferedMusicFocusRecovery(com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter, java.lang.String str, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function2 function2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(standardMediaSessionAdapter, str, (i & 4) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.BufferedMusicFocusRecovery$$ExternalSyntheticLambda4
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.BufferedMusicFocusRecovery._init_$lambda$0());
            }
        } : function0, function2);
    }

    public final void fpOpOnPermanentLoss() {
        java.lang.Object obj;
        final com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLossFpQueuedTrackHandoffLoss = this.standard.fpQueuedTrackHandoffLoss();
        if (musicHandoffLossFpQueuedTrackHandoffLoss != null && ((java.lang.Boolean) this.hasVendorSourceArbitrator.invoke()).booleanValue()) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.BufferedMusicFocusRecovery bufferedMusicFocusRecovery = this;
                this.lookupOwner.invoke("permanent-loss", new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.BufferedMusicFocusRecovery$$ExternalSyntheticLambda5
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.BufferedMusicFocusRecovery.onPermanentLoss$lambda$6$lambda$5(this.f$0, musicHandoffLossFpQueuedTrackHandoffLoss, (java.lang.String) obj2);
                    }
                });
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE.record("zeekr-focus-check", "enqueue-failed", th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onPermanentLoss$lambda$6$lambda$5(final com.shilapi.xcertplay.BufferedMusicFocusRecovery bufferedMusicFocusRecovery, final com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss, java.lang.String str) {
        com.shilapi.xcertplay.StandardMediaSessionAdapter.confirmMusicHandoffOwner$default(bufferedMusicFocusRecovery.standard, musicHandoffLoss, bufferedMusicFocusRecovery.fpVerifySelf(str), false, 4, null);
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, bufferedMusicFocusRecovery.packageName)) {
            bufferedMusicFocusRecovery.main.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.BufferedMusicFocusRecovery$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.BufferedMusicFocusRecovery.onPermanentLoss$lambda$6$lambda$5$lambda$4(this.f$0, musicHandoffLoss);
                }
            }, 120L);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPermanentLoss$lambda$6$lambda$5$lambda$4(final com.shilapi.xcertplay.BufferedMusicFocusRecovery bufferedMusicFocusRecovery, final com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss) {
        java.lang.Object obj;
        if (bufferedMusicFocusRecovery.standard.fpVerifyTrackHandoffLossActive(musicHandoffLoss)) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                bufferedMusicFocusRecovery.lookupOwner.invoke("music-handoff-confirm", new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.BufferedMusicFocusRecovery$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.BufferedMusicFocusRecovery.onPermanentLoss$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1(this.f$0, musicHandoffLoss, (java.lang.String) obj2);
                    }
                });
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE.record("music-handoff", "owner-check-enqueue-failed", th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onPermanentLoss$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1(com.shilapi.xcertplay.BufferedMusicFocusRecovery bufferedMusicFocusRecovery, com.shilapi.xcertplay.StandardMediaSessionAdapter.MusicHandoffLoss musicHandoffLoss, java.lang.String str) {
        bufferedMusicFocusRecovery.standard.fpConfirmTrackHandoffOwner(musicHandoffLoss, bufferedMusicFocusRecovery.fpVerifySelf(str), true);
        return kotlin.Unit.INSTANCE;
    }

    public final void fpOnHandsetContinue() throws java.lang.Throwable {
        if (!((java.lang.Boolean) this.hasVendorSourceArbitrator.invoke()).booleanValue()) {
            this.standard.onPhoneResumeWithoutVendorCheck();
            return;
        }
        java.lang.Long lOnPhoneResume$default = com.shilapi.xcertplay.StandardMediaSessionAdapter.onPhoneResume$default(this.standard, null, 1, null);
        if (lOnPhoneResume$default != null) {
            long jLongValue = lOnPhoneResume$default.longValue();
            java.lang.Long l = this.resumeCheckRevision;
            if (l != null && l.longValue() == jLongValue) {
                return;
            }
            this.resumeCheckRevision = lOnPhoneResume$default;
            fpAuditResumedOwner(jLongValue, 0);
        }
    }

    private final void fpAuditResumedOwner(final long j, final int i) {
        java.lang.Object obj;
        if (!this.standard.fpVerifyHandsetContinueAuditActive(j)) {
            java.lang.Long l = this.resumeCheckRevision;
            if (l != null && l.longValue() == j) {
                this.resumeCheckRevision = null;
                return;
            }
            return;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.BufferedMusicFocusRecovery bufferedMusicFocusRecovery = this;
            this.lookupOwner.invoke(i == 0 ? "phone-resume" : "phone-resume-confirm", new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.BufferedMusicFocusRecovery$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.BufferedMusicFocusRecovery.checkResumedOwner$lambda$10$lambda$9(this.f$0, j, (java.lang.String) obj2);
                }
            });
            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE.record("zeekr-focus-check", "resume-check-failed", th2);
        }
        long[] jArr = RESUME_RECHECK_MILLIS;
        if (i < jArr.length) {
            this.main.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.BufferedMusicFocusRecovery$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.BufferedMusicFocusRecovery.checkResumedOwner$lambda$12(this.f$0, j, i);
                }
            }, jArr[i]);
            return;
        }
        java.lang.Long l2 = this.resumeCheckRevision;
        if (l2 != null && l2.longValue() == j) {
            this.resumeCheckRevision = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit checkResumedOwner$lambda$10$lambda$9(final com.shilapi.xcertplay.BufferedMusicFocusRecovery bufferedMusicFocusRecovery, final long j, java.lang.String str) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, bufferedMusicFocusRecovery.packageName)) {
            bufferedMusicFocusRecovery.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.BufferedMusicFocusRecovery$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.BufferedMusicFocusRecovery.checkResumedOwner$lambda$10$lambda$9$lambda$8(this.f$0, j);
                }
            });
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkResumedOwner$lambda$10$lambda$9$lambda$8(com.shilapi.xcertplay.BufferedMusicFocusRecovery bufferedMusicFocusRecovery, long j) {
        bufferedMusicFocusRecovery.standard.onPhoneResume(java.lang.Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkResumedOwner$lambda$12(com.shilapi.xcertplay.BufferedMusicFocusRecovery bufferedMusicFocusRecovery, long j, int i) {
        bufferedMusicFocusRecovery.fpAuditResumedOwner(j, i + 1);
    }

    private final java.lang.Boolean fpVerifySelf(java.lang.String str) {
        if (str != null) {
            if (kotlin.text.StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return java.lang.Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(str, this.packageName));
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: BufferedMusicFocusRecovery.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/BufferedMusicFocusRecovery$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "OWNER_RECHECK_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RESUME_RECHECK_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getRESUME_RECHECK_MILLIS", "()[J", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long[] fpFetchMs() {
            return com.shilapi.xcertplay.BufferedMusicFocusRecovery.RESUME_RECHECK_MILLIS;
        }
    }
}
