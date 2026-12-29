package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateViews.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0014H\u0002J\u0006\u0010#\u001a\u00020\tJ\u0006\u0010$\u001a\u00020\tJ\u0006\u0010%\u001a\u00020\tJ\b\u0010&\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/update/CarUpdateCard;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activity", "Landroid/app/Activity;", "ready", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "blocked", "open", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "night", "openExtensions", "<init>", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "main", "Landroid/os/Handler;", "banner", "Landroid/view/View;", "active", "nextCheck", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "retryMs", "recorded", "stableAt", "visibleUntil", "shown", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/update/UpdateNotice;", "shownTrials", "Lcom/shilapi/xcertplay/update/TrialOfferNotice;", "tick", "Ljava/lang/Runnable;", "changed", "schedule", "ms", "resume", "stop", "hide", "evaluate", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarUpdateCard {
    private boolean active;
    private final android.app.Activity activity;
    private android.view.View banner;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> blocked;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> changed;
    private final android.os.Handler main;
    private long nextCheck;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> night;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> open;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> openExtensions;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> ready;
    private boolean recorded;
    private long retryMs;
    private java.util.List<com.shilapi.xcertplay.update.UpdateNotice> shown;
    private java.util.List<com.shilapi.xcertplay.update.TrialOfferNotice> shownTrials;
    private long stableAt;
    private final java.lang.Runnable tick;
    private long visibleUntil;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return true;
    }

    public CarUpdateCard(android.app.Activity activity, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function0<java.lang.Boolean> function1, kotlin.jvm.functions.Function0<kotlin.Unit> function2, kotlin.jvm.functions.Function0<java.lang.Boolean> function3, kotlin.jvm.functions.Function0<kotlin.Unit> function4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "ready");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "blocked");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "open");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "night");
        this.activity = activity;
        this.ready = function0;
        this.blocked = function1;
        this.open = function2;
        this.night = function3;
        this.openExtensions = function4;
        this.main = new android.os.Handler(android.os.Looper.getMainLooper());
        this.retryMs = 15000L;
        this.shown = kotlin.collections.CollectionsKt.emptyList();
        this.shownTrials = kotlin.collections.CollectionsKt.emptyList();
        this.tick = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.update.CarUpdateCard$$ExternalSyntheticLambda5
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws kotlin.NoWhenBranchMatchedException {
                this.f$0.evaluate();
            }
        };
        this.changed = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.update.CarUpdateCard$$ExternalSyntheticLambda6
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.update.CarUpdateCard.changed$lambda$2(this.f$0);
            }
        };
    }

    public /* synthetic */ CarUpdateCard(android.app.Activity activity, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, kotlin.jvm.functions.Function0 function2, kotlin.jvm.functions.Function0 function3, kotlin.jvm.functions.Function0 function4, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, function0, function1, function2, (i & 16) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.update.CarUpdateCard$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.update.CarUpdateCard._init_$lambda$0());
            }
        } : function3, (i & 32) != 0 ? null : function4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit changed$lambda$2(com.shilapi.xcertplay.update.CarUpdateCard carUpdateCard) {
        carUpdateCard.schedule(150L);
        return kotlin.Unit.INSTANCE;
    }

    private final void schedule(long ms) {
        this.main.removeCallbacks(this.tick);
        if (this.active) {
            this.main.postDelayed(this.tick, ms);
        }
    }

    public final void resume() {
        if (this.active) {
            return;
        }
        this.active = true;
        com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.listen(this.changed);
        com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.refresh(this.activity);
        schedule(1000L);
    }

    public final void stop() {
        this.active = false;
        com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.remove(this.changed);
        this.main.removeCallbacks(this.tick);
        hide();
        this.stableAt = 0L;
        this.nextCheck = 0L;
        this.retryMs = 15000L;
    }

    public final void hide() {
        android.view.View view = this.banner;
        if (view != null) {
            android.view.ViewParent parent = view.getParent();
            android.view.ViewGroup viewGroup = parent instanceof android.view.ViewGroup ? (android.view.ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        this.banner = null;
        this.shown = kotlin.collections.CollectionsKt.emptyList();
        this.shownTrials = kotlin.collections.CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:61:0x010b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0120  */
    /* JADX WARN: Code duplicated, block: B:64:0x012a  */
    public final void evaluate() throws kotlin.NoWhenBranchMatchedException {
        long j;
        android.view.View view;
        if (this.active) {
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            if (!((java.lang.Boolean) this.ready.invoke()).booleanValue()) {
                hide();
                this.stableAt = 0L;
                schedule(1000L);
                return;
            }
            if (this.stableAt == 0) {
                this.stableAt = jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.nextCheck && jElapsedRealtime - this.stableAt >= 2000) {
                long j2 = this.retryMs;
                this.nextCheck = jElapsedRealtime + j2;
                this.retryMs = kotlin.ranges.RangesKt.coerceAtMost(j2 * ((long) 2), 300000L);
                com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.fpAuditWhenPrimed(this.activity);
            }
            if (this.banner != null) {
                if (this.shown.isEmpty()) {
                    java.util.List<com.shilapi.xcertplay.update.TrialOfferNotice> list = this.shownTrials;
                    if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
                        java.util.Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.fpFetchTrialOffers().contains((com.shilapi.xcertplay.update.TrialOfferNotice) it.next())) {
                                    if (!((java.lang.Boolean) this.blocked.invoke()).booleanValue()) {
                                        j = this.visibleUntil;
                                        if (jElapsedRealtime >= j) {
                                            hide();
                                            return;
                                        }
                                        if (!this.recorded) {
                                            if (!this.shown.isEmpty()) {
                                                com.shilapi.xcertplay.update.UpdateNotices.record$default(com.shilapi.xcertplay.update.UpdateNotices.INSTANCE, this.activity, this.shown, com.shilapi.xcertplay.update.UpdateNotices.Response.SHOWN, 0L, 8, null);
                                            } else if (!this.shownTrials.isEmpty()) {
                                                com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.fpCaptureTrialStrip(this.activity, this.shownTrials, com.shilapi.xcertplay.update.UpdateNotices.Response.SHOWN);
                                            }
                                            this.recorded = true;
                                        }
                                        schedule(400L);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    java.util.List<com.shilapi.xcertplay.update.UpdateNotice> list2 = this.shown;
                    if ((list2 instanceof java.util.Collection) && list2.isEmpty()) {
                        if (!((java.lang.Boolean) this.blocked.invoke()).booleanValue()) {
                            j = this.visibleUntil;
                            if (jElapsedRealtime >= j) {
                                hide();
                                return;
                            }
                            if (!this.recorded) {
                                if (!this.shown.isEmpty()) {
                                    com.shilapi.xcertplay.update.UpdateNotices.record$default(com.shilapi.xcertplay.update.UpdateNotices.INSTANCE, this.activity, this.shown, com.shilapi.xcertplay.update.UpdateNotices.Response.SHOWN, 0L, 8, null);
                                } else if (!this.shownTrials.isEmpty()) {
                                    com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.fpCaptureTrialStrip(this.activity, this.shownTrials, com.shilapi.xcertplay.update.UpdateNotices.Response.SHOWN);
                                }
                                this.recorded = true;
                            }
                            schedule(400L);
                            return;
                        }
                    } else {
                        java.util.Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (!com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.getRows().contains((com.shilapi.xcertplay.update.UpdateNotice) it2.next())) {
                                }
                            } else if (!((java.lang.Boolean) this.blocked.invoke()).booleanValue() && this.activity.hasWindowFocus()) {
                                j = this.visibleUntil;
                                if (jElapsedRealtime >= j) {
                                    hide();
                                    return;
                                }
                                if (!this.recorded && jElapsedRealtime >= j - ((long) 6000) && (view = this.banner) != null && view.isShown()) {
                                    if (!this.shown.isEmpty()) {
                                        com.shilapi.xcertplay.update.UpdateNotices.record$default(com.shilapi.xcertplay.update.UpdateNotices.INSTANCE, this.activity, this.shown, com.shilapi.xcertplay.update.UpdateNotices.Response.SHOWN, 0L, 8, null);
                                    } else if (!this.shownTrials.isEmpty()) {
                                        com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.fpCaptureTrialStrip(this.activity, this.shownTrials, com.shilapi.xcertplay.update.UpdateNotices.Response.SHOWN);
                                    }
                                    this.recorded = true;
                                }
                                schedule(400L);
                                return;
                            }
                        }
                    }
                }
                hide();
            }
            if (jElapsedRealtime - this.stableAt < com.shilapi.xcertplay.LrcParser.MIN_SPAN_MILLIS || com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.fpOpFetching()) {
                schedule(1000L);
                return;
            }
            final java.util.List<com.shilapi.xcertplay.update.UpdateNotice> listDue$default = com.shilapi.xcertplay.update.UpdateNotices.due$default(com.shilapi.xcertplay.update.UpdateNotices.INSTANCE, this.activity, 0L, 2, null);
            if (!listDue$default.isEmpty()) {
                if (((java.lang.Boolean) this.blocked.invoke()).booleanValue() || !this.activity.hasWindowFocus()) {
                    schedule(2000L);
                    return;
                }
                this.shown = listDue$default;
                this.shownTrials = kotlin.collections.CollectionsKt.emptyList();
                android.view.ViewGroup viewGroup = (android.view.ViewGroup) this.activity.findViewById(android.R.id.content);
                if (viewGroup == null) {
                    return;
                }
                float f = this.activity.getResources().getDisplayMetrics().density;
                com.shilapi.xcertplay.update.CarUpdateBanner carUpdateBanner = new com.shilapi.xcertplay.update.CarUpdateBanner(this.activity, listDue$default, ((java.lang.Boolean) this.night.invoke()).booleanValue(), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.update.CarUpdateCard$$ExternalSyntheticLambda1
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.update.CarUpdateCard.evaluate$lambda$6(this.f$0, listDue$default);
                    }
                }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.update.CarUpdateCard$$ExternalSyntheticLambda2
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.update.CarUpdateCard.evaluate$lambda$7(this.f$0, listDue$default);
                    }
                });
                android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-1, -2, 49);
                layoutParams.setMargins(evaluate$dp(f, 12), evaluate$dp(f, 14), evaluate$dp(f, 12), 0);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                viewGroup.addView(carUpdateBanner, layoutParams);
                this.recorded = false;
                this.banner = carUpdateBanner;
                this.visibleUntil = jElapsedRealtime + ((long) 8000);
                schedule(400L);
                return;
            }
            final kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.openExtensions;
            final java.util.List<com.shilapi.xcertplay.update.TrialOfferNotice> listDueTrialOffers$default = function0 != null ? com.shilapi.xcertplay.update.UpdateNotices.dueTrialOffers$default(com.shilapi.xcertplay.update.UpdateNotices.INSTANCE, this.activity, 0L, 2, null) : kotlin.collections.CollectionsKt.emptyList();
            if (listDueTrialOffers$default.isEmpty()) {
                if (com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.fpFetchNeedsReattempt()) {
                    schedule(kotlin.ranges.RangesKt.coerceAtLeast(this.nextCheck - jElapsedRealtime, 1000L));
                    return;
                }
                return;
            }
            if (jElapsedRealtime - this.stableAt < com.shilapi.xcertplay.ClusterMusicView.TEMPORARY_MILLIS) {
                schedule(1000L);
                return;
            }
            if (((java.lang.Boolean) this.blocked.invoke()).booleanValue() || !this.activity.hasWindowFocus()) {
                schedule(2000L);
                return;
            }
            this.shown = kotlin.collections.CollectionsKt.emptyList();
            this.shownTrials = listDueTrialOffers$default;
            android.view.ViewGroup viewGroup2 = (android.view.ViewGroup) this.activity.findViewById(android.R.id.content);
            if (viewGroup2 == null) {
                return;
            }
            float f2 = this.activity.getResources().getDisplayMetrics().density;
            com.shilapi.xcertplay.update.CarTrialOfferBanner carTrialOfferBanner = new com.shilapi.xcertplay.update.CarTrialOfferBanner(this.activity, listDueTrialOffers$default, ((java.lang.Boolean) this.night.invoke()).booleanValue(), false, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.update.CarUpdateCard$$ExternalSyntheticLambda3
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.update.CarUpdateCard.evaluate$lambda$10(this.f$0, listDueTrialOffers$default);
                }
            }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.update.CarUpdateCard$$ExternalSyntheticLambda4
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.update.CarUpdateCard.evaluate$lambda$11(this.f$0, listDueTrialOffers$default, function0);
                }
            }, 8, null);
            carTrialOfferBanner.setTag("zcplay-trial-offer-banner");
            com.shilapi.xcertplay.update.CarTrialOfferBanner carTrialOfferBanner2 = carTrialOfferBanner;
            android.widget.FrameLayout.LayoutParams layoutParams2 = new android.widget.FrameLayout.LayoutParams(-1, -2, 49);
            layoutParams2.setMargins(evaluate$dp$9(f2, 12), evaluate$dp$9(f2, 14), evaluate$dp$9(f2, 12), 0);
            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            viewGroup2.addView(carTrialOfferBanner2, layoutParams2);
            this.recorded = false;
            this.banner = carTrialOfferBanner2;
            this.visibleUntil = jElapsedRealtime + ((long) 8000);
            schedule(400L);
        }
    }

    private static final int evaluate$dp(float f, int i) {
        return kotlin.math.MathKt.roundToInt(i * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final kotlin.Unit evaluate$lambda$6(com.shilapi.xcertplay.update.CarUpdateCard carUpdateCard, java.util.List list) throws kotlin.NoWhenBranchMatchedException {
        com.shilapi.xcertplay.update.UpdateNotices.record$default(com.shilapi.xcertplay.update.UpdateNotices.INSTANCE, carUpdateCard.activity, list, com.shilapi.xcertplay.update.UpdateNotices.Response.LATER, 0L, 8, null);
        carUpdateCard.hide();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final kotlin.Unit evaluate$lambda$7(com.shilapi.xcertplay.update.CarUpdateCard carUpdateCard, java.util.List list) throws kotlin.NoWhenBranchMatchedException {
        com.shilapi.xcertplay.update.UpdateNotices.record$default(com.shilapi.xcertplay.update.UpdateNotices.INSTANCE, carUpdateCard.activity, list, com.shilapi.xcertplay.update.UpdateNotices.Response.REVIEWED, 0L, 8, null);
        carUpdateCard.hide();
        carUpdateCard.open.invoke();
        return kotlin.Unit.INSTANCE;
    }

    private static final int evaluate$dp$9(float f, int i) {
        return kotlin.math.MathKt.roundToInt(i * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit evaluate$lambda$10(com.shilapi.xcertplay.update.CarUpdateCard carUpdateCard, java.util.List list) {
        com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.fpCaptureTrialStrip(carUpdateCard.activity, list, com.shilapi.xcertplay.update.UpdateNotices.Response.LATER);
        carUpdateCard.hide();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit evaluate$lambda$11(com.shilapi.xcertplay.update.CarUpdateCard carUpdateCard, java.util.List list, kotlin.jvm.functions.Function0 function0) {
        com.shilapi.xcertplay.update.UpdateNotices.INSTANCE.fpCaptureTrialStrip(carUpdateCard.activity, list, com.shilapi.xcertplay.update.UpdateNotices.Response.REVIEWED);
        carUpdateCard.hide();
        if (function0 != null) {
            function0.invoke();
        }
        return kotlin.Unit.INSTANCE;
    }
}
