package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CenterMapOverlay.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u0014J\u0006\u0010 \u001a\u00020\u0014J:\u0010$\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\n2\u0014\u0010&\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u00140'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u0006\u0010*\u001a\u00020\u0014J\u0006\u0010+\u001a\u00020\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010!\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u000e\u0010,\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/shilapi/xcertplay/CenterMapOverlay;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SHOW_DELAY_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RELEASE_DELAY_MILLIS", "WIDTH_FRACTION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MIN_WIDTH_FRACTION", "MIN_PINCH_REFERENCE_DP", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "main", "Landroid/os/Handler;", "root", "Landroid/view/View;", "requestShow", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getRequestShow", "()Lkotlin/jvm/functions/Function0;", "setRequestShow", "(Lkotlin/jvm/functions/Function0;)V", "showIfBackground", "Ljava/lang/Runnable;", "permitted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "scheduleShow", "onDiPlayScreenShown", "shown", "getShown", "()Z", "show", com.shilapi.xcertplay.CenterMapOverlay.KEY_ASPECT, "onSurface", "Lkotlin/Function1;", "Landroid/view/Surface;", "onTap", "hide", "diPlayInFront", "PREFS", "KEY_X", "KEY_Y", "KEY_WIDTH", "KEY_ASPECT", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CenterMapOverlay {
    private static final java.lang.String KEY_ASPECT = "aspect";
    private static final java.lang.String KEY_WIDTH = "width";
    private static final java.lang.String KEY_X = "x";
    private static final java.lang.String KEY_Y = "y";
    private static final float MIN_PINCH_REFERENCE_DP = 64.0f;
    private static final double MIN_WIDTH_FRACTION = 0.25d;
    private static final java.lang.String PREFS = "diplay_center_map";
    private static final long RELEASE_DELAY_MILLIS = 1000;
    private static final long SHOW_DELAY_MILLIS = 1200;
    public static final java.lang.String TAG = "DiPlay-CenterMap";
    private static final double WIDTH_FRACTION = 0.36d;
    private static kotlin.jvm.functions.Function0<kotlin.Unit> requestShow;
    private static android.view.View root;
    public static final com.shilapi.xcertplay.CenterMapOverlay INSTANCE = new com.shilapi.xcertplay.CenterMapOverlay();
    private static final android.os.Handler main = new android.os.Handler(android.os.Looper.getMainLooper());
    private static final java.lang.Runnable showIfBackground = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CenterMapOverlay$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            com.shilapi.xcertplay.CenterMapOverlay.showIfBackground$lambda$0();
        }
    };

    private CenterMapOverlay() {
    }

    public final void fpAssignReqPresent(kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        requestShow = function0;
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchReqPresent() {
        return requestShow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showIfBackground$lambda$0() {
        kotlin.jvm.functions.Function0<kotlin.Unit> function0;
        if (INSTANCE.fpDiStreamInFore() || (function0 = requestShow) == null) {
            return;
        }
        function0.invoke();
    }

    public final boolean permitted(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return android.provider.Settings.canDrawOverlays(context);
    }

    public final void fpQueuePresent() {
        android.os.Handler handler = main;
        java.lang.Runnable runnable = showIfBackground;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, SHOW_DELAY_MILLIS);
    }

    public final void fpOnDiStreamSurfaceShown() {
        main.removeCallbacks(showIfBackground);
        hide();
    }

    public final boolean fpFetchShown() {
        return root != null;
    }

    public final boolean show(android.content.Context context, final double aspect, kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> onSurface, final kotlin.jvm.functions.Function0<kotlin.Unit> onTap) {
        final android.view.WindowManager windowManager;
        int iCoerceIn;
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onSurface, "onSurface");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onTap, "onTap");
        if (root != null) {
            return true;
        }
        if (java.lang.Math.abs(aspect) > Double.MAX_VALUE || aspect <= 0.0d) {
            return false;
        }
        if (!permitted(context) || (windowManager = (android.view.WindowManager) context.getSystemService(android.view.WindowManager.class)) == null) {
            return false;
        }
        android.util.DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        final int i = displayMetrics.widthPixels;
        final int i2 = displayMetrics.heightPixels;
        if (i <= 0 || i2 <= 0) {
            return false;
        }
        final int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.min(i, (int) (((double) i2) * aspect)), 1);
        double d = i;
        final int iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn((int) (MIN_WIDTH_FRACTION * d), 1, iCoerceAtLeast);
        final android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        boolean zContains = sharedPreferences.contains(KEY_ASPECT);
        double dLongBitsToDouble = zContains ? java.lang.Double.longBitsToDouble(sharedPreferences.getLong(KEY_ASPECT, 0L)) : aspect;
        if (zContains && java.lang.Math.abs(dLongBitsToDouble - aspect) > 0.1d) {
            iCoerceIn = kotlin.ranges.RangesKt.coerceIn((int) (d * WIDTH_FRACTION), iCoerceIn2, iCoerceAtLeast);
        } else {
            iCoerceIn = kotlin.ranges.RangesKt.coerceIn(sharedPreferences.getInt("width", (int) (d * WIDTH_FRACTION)), iCoerceIn2, iCoerceAtLeast);
        }
        sharedPreferences.edit().putInt("width", iCoerceIn).putLong(KEY_ASPECT, java.lang.Double.doubleToRawLongBits(aspect)).apply();
        int i3 = (int) (((double) iCoerceIn) / aspect);
        final float f = (displayMetrics.density * 24.0f) / 2;
        int i4 = iCoerceIn;
        final android.view.WindowManager.LayoutParams layoutParams = new android.view.WindowManager.LayoutParams(i4, i3, android.os.Build.VERSION.SDK_INT >= 26 ? 2038 : 2002, 16777736, -3);
        layoutParams.gravity = 8388659;
        int i5 = i - i4;
        layoutParams.x = kotlin.ranges.RangesKt.coerceIn(sharedPreferences.getInt(KEY_X, i5 - ((int) (32 * displayMetrics.density))), 0, kotlin.ranges.RangesKt.coerceAtLeast(i5, 0));
        layoutParams.y = kotlin.ranges.RangesKt.coerceIn(sharedPreferences.getInt(KEY_Y, (int) (96 * displayMetrics.density)), 0, kotlin.ranges.RangesKt.coerceAtLeast(i2 - i3, 0));
        layoutParams.setTitle("ZCarPlay centre map");
        kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
        android.view.TextureView textureView = new android.view.TextureView(context);
        textureView.setSurfaceTextureListener(new com.shilapi.xcertplay.CenterMapOverlay$show$video$1$1(objectRef, onSurface));
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(context);
        frameLayout.setBackgroundColor(com.shilapi.xcertplay.MapTuning.NIGHT_MASK);
        frameLayout.setOutlineProvider(new android.view.ViewOutlineProvider() { // from class: com.shilapi.xcertplay.CenterMapOverlay$show$card$1$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(android.view.View view, android.graphics.Outline outline) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), f);
            }
        });
        frameLayout.setClipToOutline(true);
        frameLayout.addView(textureView, new android.widget.FrameLayout.LayoutParams(-1, -1));
        final int scaledTouchSlop = android.view.ViewConfiguration.get(context).getScaledTouchSlop();
        final kotlin.jvm.internal.Ref.FloatRef floatRef = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef2 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
        final kotlin.jvm.internal.Ref.IntRef intRef2 = new kotlin.jvm.internal.Ref.IntRef();
        final kotlin.jvm.internal.Ref.BooleanRef booleanRef = new kotlin.jvm.internal.Ref.BooleanRef();
        final kotlin.jvm.internal.Ref.BooleanRef booleanRef2 = new kotlin.jvm.internal.Ref.BooleanRef();
        final kotlin.jvm.internal.Ref.IntRef intRef3 = new kotlin.jvm.internal.Ref.IntRef();
        intRef3.element = -1;
        final kotlin.jvm.internal.Ref.IntRef intRef4 = new kotlin.jvm.internal.Ref.IntRef();
        intRef4.element = -1;
        final kotlin.jvm.internal.Ref.FloatRef floatRef3 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef4 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.FloatRef floatRef5 = new kotlin.jvm.internal.Ref.FloatRef();
        final kotlin.jvm.internal.Ref.IntRef intRef5 = new kotlin.jvm.internal.Ref.IntRef();
        final kotlin.jvm.internal.Ref.IntRef intRef6 = new kotlin.jvm.internal.Ref.IntRef();
        final kotlin.jvm.internal.Ref.BooleanRef booleanRef3 = new kotlin.jvm.internal.Ref.BooleanRef();
        final float f2 = displayMetrics.density * MIN_PINCH_REFERENCE_DP;
        frameLayout.setOnTouchListener(new android.view.View.OnTouchListener() { // from class: com.shilapi.xcertplay.CenterMapOverlay$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
                return com.shilapi.xcertplay.CenterMapOverlay.show$lambda$7(floatRef, floatRef2, intRef, layoutParams, intRef2, booleanRef, booleanRef2, intRef3, intRef4, booleanRef3, floatRef3, floatRef4, scaledTouchSlop, f2, floatRef5, iCoerceIn2, iCoerceAtLeast, aspect, intRef5, i, intRef6, i2, sharedPreferences, onTap, windowManager, view, motionEvent);
            }
        });
        try {
            windowManager.addView(frameLayout, layoutParams);
            root = frameLayout;
            java.lang.String str2 = "card shown " + i4 + KEY_X + i3 + " at " + layoutParams.x + "," + layoutParams.y;
            str = TAG;
            try {
                com.shilapi.xcertplay.DiagnosticLog.i(str, str2);
                return true;
            } catch (java.lang.RuntimeException e) {
                e = e;
                com.shilapi.xcertplay.DiagnosticLog.w(str, "card failed", e);
                return false;
            }
        } catch (java.lang.RuntimeException e2) {
            e = e2;
            str = TAG;
        }
    }

    static /* synthetic */ void show$beginPinch$default(kotlin.jvm.internal.Ref.IntRef intRef, kotlin.jvm.internal.Ref.IntRef intRef2, kotlin.jvm.internal.Ref.BooleanRef booleanRef, kotlin.jvm.internal.Ref.FloatRef floatRef, kotlin.jvm.internal.Ref.FloatRef floatRef2, kotlin.jvm.internal.Ref.FloatRef floatRef3, android.view.WindowManager.LayoutParams layoutParams, kotlin.jvm.internal.Ref.IntRef intRef3, kotlin.jvm.internal.Ref.IntRef intRef4, android.view.MotionEvent motionEvent, int i, int i2, java.lang.Object obj) {
        show$beginPinch(intRef, intRef2, booleanRef, floatRef, floatRef2, floatRef3, layoutParams, intRef3, intRef4, motionEvent, (i2 & 1024) != 0 ? -1 : i);
    }

    private static final void show$beginPinch(kotlin.jvm.internal.Ref.IntRef intRef, kotlin.jvm.internal.Ref.IntRef intRef2, kotlin.jvm.internal.Ref.BooleanRef booleanRef, kotlin.jvm.internal.Ref.FloatRef floatRef, kotlin.jvm.internal.Ref.FloatRef floatRef2, kotlin.jvm.internal.Ref.FloatRef floatRef3, android.view.WindowManager.LayoutParams layoutParams, kotlin.jvm.internal.Ref.IntRef intRef3, kotlin.jvm.internal.Ref.IntRef intRef4, android.view.MotionEvent motionEvent, int i) {
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, motionEvent.getPointerCount());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : iterableUntil) {
            if (((java.lang.Number) obj).intValue() != i) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        intRef.element = -1;
        intRef2.element = -1;
        booleanRef.element = false;
        if (arrayList2.size() < 2) {
            return;
        }
        int iIntValue = ((java.lang.Number) arrayList2.get(0)).intValue();
        int iIntValue2 = ((java.lang.Number) arrayList2.get(1)).intValue();
        intRef.element = motionEvent.getPointerId(iIntValue);
        intRef2.element = motionEvent.getPointerId(iIntValue2);
        floatRef.element = 0.0f;
        floatRef2.element = 0.0f;
        floatRef3.element = layoutParams.width;
        intRef3.element = layoutParams.x + (layoutParams.width / 2);
        intRef4.element = layoutParams.y + (layoutParams.height / 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x0177  */
    public static final boolean show$lambda$7(kotlin.jvm.internal.Ref.FloatRef floatRef, kotlin.jvm.internal.Ref.FloatRef floatRef2, kotlin.jvm.internal.Ref.IntRef intRef, android.view.WindowManager.LayoutParams layoutParams, kotlin.jvm.internal.Ref.IntRef intRef2, kotlin.jvm.internal.Ref.BooleanRef booleanRef, kotlin.jvm.internal.Ref.BooleanRef booleanRef2, kotlin.jvm.internal.Ref.IntRef intRef3, kotlin.jvm.internal.Ref.IntRef intRef4, kotlin.jvm.internal.Ref.BooleanRef booleanRef3, kotlin.jvm.internal.Ref.FloatRef floatRef3, kotlin.jvm.internal.Ref.FloatRef floatRef4, int i, float f, kotlin.jvm.internal.Ref.FloatRef floatRef5, int i2, int i3, double d, kotlin.jvm.internal.Ref.IntRef intRef5, int i4, kotlin.jvm.internal.Ref.IntRef intRef6, int i5, android.content.SharedPreferences sharedPreferences, kotlin.jvm.functions.Function0 function0, android.view.WindowManager windowManager, android.view.View view, android.view.MotionEvent motionEvent) {
        int pointerId;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            floatRef.element = motionEvent.getRawX();
            floatRef2.element = motionEvent.getRawY();
            intRef.element = layoutParams.x;
            intRef2.element = layoutParams.y;
            booleanRef.element = false;
            booleanRef2.element = false;
            intRef3.element = -1;
            intRef4.element = -1;
            booleanRef3.element = false;
        } else if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked == 5) {
                    booleanRef2.element = true;
                    if (intRef3.element == -1) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(motionEvent);
                        show$beginPinch$default(intRef3, intRef4, booleanRef3, floatRef3, floatRef4, floatRef5, layoutParams, intRef5, intRef6, motionEvent, 0, 1024, null);
                    }
                } else if (actionMasked == 6 && ((pointerId = motionEvent.getPointerId(motionEvent.getActionIndex())) == intRef3.element || pointerId == intRef4.element)) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(motionEvent);
                    show$beginPinch(intRef3, intRef4, booleanRef3, floatRef3, floatRef4, floatRef5, layoutParams, intRef5, intRef6, motionEvent, motionEvent.getActionIndex());
                }
                return true;
            }
            if (booleanRef2.element) {
                int iFindPointerIndex = motionEvent.findPointerIndex(intRef3.element);
                int iFindPointerIndex2 = motionEvent.findPointerIndex(intRef4.element);
                if (iFindPointerIndex >= 0 && iFindPointerIndex2 >= 0) {
                    float fHypot = (float) java.lang.Math.hypot(motionEvent.getX(iFindPointerIndex) - motionEvent.getX(iFindPointerIndex2), motionEvent.getY(iFindPointerIndex) - motionEvent.getY(iFindPointerIndex2));
                    if (floatRef3.element == 0.0f) {
                        floatRef3.element = fHypot;
                        floatRef4.element = fHypot;
                    } else if (booleanRef3.element || java.lang.Math.abs(fHypot - floatRef3.element) > i) {
                        booleanRef3.element = true;
                        floatRef5.element = kotlin.ranges.RangesKt.coerceIn(floatRef5.element * (((fHypot - floatRef4.element) / java.lang.Math.max(floatRef4.element, f)) + 1.0f), i2, i3);
                        floatRef4.element = fHypot;
                        layoutParams.width = (int) floatRef5.element;
                        layoutParams.height = (int) (((double) layoutParams.width) / d);
                        layoutParams.x = kotlin.ranges.RangesKt.coerceIn(intRef5.element - (layoutParams.width / 2), 0, kotlin.ranges.RangesKt.coerceAtLeast(i4 - layoutParams.width, 0));
                        layoutParams.y = kotlin.ranges.RangesKt.coerceIn(intRef6.element - (layoutParams.height / 2), 0, kotlin.ranges.RangesKt.coerceAtLeast(i5 - layoutParams.height, 0));
                        try {
                            kotlin.Result.Companion companion = kotlin.Result.Companion;
                            windowManager.updateViewLayout(view, layoutParams);
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th) {
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                        }
                    }
                }
            } else {
                float rawX = motionEvent.getRawX() - floatRef.element;
                float rawY = motionEvent.getRawY() - floatRef2.element;
                if (booleanRef.element) {
                    booleanRef.element = true;
                    layoutParams.x = kotlin.ranges.RangesKt.coerceIn((int) (intRef.element + rawX), 0, kotlin.ranges.RangesKt.coerceAtLeast(i4 - layoutParams.width, 0));
                    layoutParams.y = kotlin.ranges.RangesKt.coerceIn((int) (intRef2.element + rawY), 0, kotlin.ranges.RangesKt.coerceAtLeast(i5 - layoutParams.height, 0));
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    windowManager.updateViewLayout(view, layoutParams);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    float f2 = i;
                    if (java.lang.Math.abs(rawX) > f2 || java.lang.Math.abs(rawY) > f2) {
                        booleanRef.element = true;
                        layoutParams.x = kotlin.ranges.RangesKt.coerceIn((int) (intRef.element + rawX), 0, kotlin.ranges.RangesKt.coerceAtLeast(i4 - layoutParams.width, 0));
                        layoutParams.y = kotlin.ranges.RangesKt.coerceIn((int) (intRef2.element + rawY), 0, kotlin.ranges.RangesKt.coerceAtLeast(i5 - layoutParams.height, 0));
                        try {
                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                            windowManager.updateViewLayout(view, layoutParams);
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th2) {
                            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                        }
                    }
                }
            }
        } else if (booleanRef2.element || booleanRef.element) {
            sharedPreferences.edit().putInt(KEY_X, layoutParams.x).putInt(KEY_Y, layoutParams.y).putInt("width", layoutParams.width).putLong(KEY_ASPECT, java.lang.Double.doubleToRawLongBits(d)).apply();
            if (booleanRef2.element) {
                com.shilapi.xcertplay.DiagnosticLog.i(TAG, "card resized " + layoutParams.width + KEY_X + layoutParams.height);
            }
        } else {
            function0.invoke();
        }
        return true;
    }

    public final void hide() {
        android.view.View view = root;
        if (view == null) {
            return;
        }
        kotlin.Unit unit = null;
        root = null;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CenterMapOverlay centerMapOverlay = this;
            android.view.WindowManager windowManager = (android.view.WindowManager) view.getContext().getSystemService(android.view.WindowManager.class);
            if (windowManager != null) {
                windowManager.removeViewImmediate(view);
                unit = kotlin.Unit.INSTANCE;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        com.shilapi.xcertplay.DiagnosticLog.i(TAG, "card hidden");
    }

    public final boolean fpDiStreamInFore() {
        android.app.ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new android.app.ActivityManager.RunningAppProcessInfo();
        android.app.ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.importance <= 100;
    }
}
