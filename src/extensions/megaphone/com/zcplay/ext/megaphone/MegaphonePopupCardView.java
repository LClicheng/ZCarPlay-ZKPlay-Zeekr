package com.zcplay.ext.megaphone;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MegaphoneFloatingOverlayView.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001Br\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012K\u0010\t\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000bJ\u0006\u00104\u001a\u00020\u000bJ\u000e\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0005J\u000e\u00107\u001a\u00020\b2\u0006\u00108\u001a\u000209J\b\u0010:\u001a\u00020\bH\u0002J\b\u0010;\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000RS\u0010\t\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphonePopupCardView;", "Landroid/widget/LinearLayout;", "activity", "Landroid/app/Activity;", "initialNight", "", "onRequestCollapse", "Lkotlin/Function0;", "", "onDragMoved", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "leftPx", "topPx", "save", "<init>", "(Landroid/app/Activity;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "zh", "ui", "Lcom/zcplay/ext/megaphone/MegaphoneUiScaler;", "night", "headerBar", "statusDot", "Landroid/view/View;", "titleText", "Landroid/widget/TextView;", "closeBtn", "bigMicButton", "Lcom/zcplay/ext/megaphone/MegaphoneBigMicButtonView;", "getBigMicButton", "()Lcom/zcplay/ext/megaphone/MegaphoneBigMicButtonView;", "statusCaption", "volumeTray", "speakerIcon", "Lcom/zcplay/ext/megaphone/MegaphoneMiniSpeakerIconView;", "volumeLabel", "volumePercentText", "volumeSeekBar", "Landroid/widget/SeekBar;", "getVolumeSeekBar", "()Landroid/widget/SeekBar;", "updatingSliderProgrammatically", "dragDownRawX", "", "dragDownRawY", "dragStartLeft", "dragStartTop", "draggingHeader", "preferredPanelWidthPx", "viewportW", "estimatedPanelHeightPx", "updateAppearance", "isNight", "renderSnapshot", "snapshot", "Lcom/zcplay/ext/megaphone/MegaphoneSnapshot;", "applyTheme", "installHeaderDragHandler", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphonePopupCardView extends LinearLayout {
    private final Activity activity;
    private final MegaphoneBigMicButtonView bigMicButton;
    private final TextView closeBtn;
    private float dragDownRawX;
    private float dragDownRawY;
    private int dragStartLeft;
    private int dragStartTop;
    private boolean draggingHeader;
    private final LinearLayout headerBar;
    private boolean night;
    private final Function3<Integer, Integer, Boolean, Unit> onDragMoved;
    private final Function0<Unit> onRequestCollapse;
    private final MegaphoneMiniSpeakerIconView speakerIcon;
    private final TextView statusCaption;
    private final View statusDot;
    private final TextView titleText;
    private final MegaphoneUiScaler ui;
    private boolean updatingSliderProgrammatically;
    private final TextView volumeLabel;
    private final TextView volumePercentText;
    private final SeekBar volumeSeekBar;
    private final LinearLayout volumeTray;
    private final boolean zh;

    /* JADX INFO: compiled from: MegaphoneFloatingOverlayView.kt */
    @Metadata(k = MegaphonePrefs.BOOST_MAX, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MegaphoneState.values().length];
            try {
                iArr[MegaphoneState.SPEAKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MegaphoneState.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MegaphoneState.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MegaphonePopupCardView(Activity activity, boolean z, Function0<Unit> function0, Function3<? super Integer, ? super Integer, ? super Boolean, Unit> function3) throws NoWhenBranchMatchedException {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function0, "onRequestCollapse");
        Intrinsics.checkNotNullParameter(function3, "onDragMoved");
        this.activity = activity;
        this.onRequestCollapse = function0;
        this.onDragMoved = function3;
        boolean zFpHornChinese = MegaphonePrefsKt.fpHornChinese(activity);
        this.zh = zFpHornChinese;
        MegaphoneUiScaler megaphoneUiScaler = new MegaphoneUiScaler(activity, MegaphoneTheme.INSTANCE.resolveScale(activity));
        this.ui = megaphoneUiScaler;
        this.night = z;
        setOrientation(1);
        setClipToOutline(true);
        setElevation(megaphoneUiScaler.dpF(18.0f));
        setClickable(true);
        setFocusable(true);
        View view = new View(activity);
        this.statusDot = view;
        TextView textView = new TextView(activity);
        textView.setText(zFpHornChinese ? "车外喊话" : "Megaphone");
        textView.setTextSize(0, megaphoneUiScaler.spPx(13.0f));
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setMaxLines(1);
        this.titleText = textView;
        final TextView textView2 = new TextView(activity);
        textView2.setText(zFpHornChinese ? "收起" : "Hide");
        textView2.setGravity(17);
        textView2.setTextSize(0, megaphoneUiScaler.spPx(11.5f));
        textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView2.setPadding(megaphoneUiScaler.dp(10), megaphoneUiScaler.dp(4), megaphoneUiScaler.dp(10), megaphoneUiScaler.dp(4));
        textView2.setClickable(true);
        textView2.setFocusable(true);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.megaphone.MegaphonePopupCardView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MegaphonePopupCardView.lambda$3$lambda$2(textView2, this, view2);
            }
        });
        this.closeBtn = textView2;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(megaphoneUiScaler.dp(12), megaphoneUiScaler.dp(7), megaphoneUiScaler.dp(8), megaphoneUiScaler.dp(7));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(megaphoneUiScaler.dp(7), megaphoneUiScaler.dp(7));
        layoutParams.setMarginEnd(megaphoneUiScaler.dp(7));
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        this.headerBar = linearLayout;
        installHeaderDragHandler();
        addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setPadding(megaphoneUiScaler.dp(14), megaphoneUiScaler.dp(10), megaphoneUiScaler.dp(14), megaphoneUiScaler.dp(12));
        final MegaphoneBigMicButtonView megaphoneBigMicButtonView = new MegaphoneBigMicButtonView(activity, megaphoneUiScaler, this.night);
        megaphoneBigMicButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.megaphone.MegaphonePopupCardView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MegaphonePopupCardView.lambda$9$lambda$8(megaphoneBigMicButtonView, this, view2);
            }
        });
        this.bigMicButton = megaphoneBigMicButtonView;
        linearLayout2.addView(megaphoneBigMicButtonView, new LinearLayout.LayoutParams(megaphoneUiScaler.dp(98), megaphoneUiScaler.dp(98)));
        TextView textView3 = new TextView(activity);
        textView3.setGravity(17);
        textView3.setTextSize(0, megaphoneUiScaler.spPx(11.5f));
        textView3.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView3.setMaxLines(1);
        this.statusCaption = textView3;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = megaphoneUiScaler.dp(4);
        layoutParams2.bottomMargin = megaphoneUiScaler.dp(10);
        Unit unit2 = Unit.INSTANCE;
        linearLayout2.addView(textView3, layoutParams2);
        MegaphoneMiniSpeakerIconView megaphoneMiniSpeakerIconView = new MegaphoneMiniSpeakerIconView(activity, megaphoneUiScaler, this.night);
        this.speakerIcon = megaphoneMiniSpeakerIconView;
        TextView textView4 = new TextView(activity);
        textView4.setText(zFpHornChinese ? "车外音量" : "Volume");
        textView4.setTextSize(0, megaphoneUiScaler.spPx(11.5f));
        textView4.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView4.setMaxLines(1);
        this.volumeLabel = textView4;
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(0, megaphoneUiScaler.spPx(12.0f));
        textView5.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView5.setMaxLines(1);
        this.volumePercentText = textView5;
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(megaphoneUiScaler.dp(15), megaphoneUiScaler.dp(15));
        layoutParams3.setMarginEnd(megaphoneUiScaler.dp(5));
        Unit unit3 = Unit.INSTANCE;
        linearLayout3.addView(megaphoneMiniSpeakerIconView, layoutParams3);
        linearLayout3.addView(textView4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout3.addView(textView5, new LinearLayout.LayoutParams(-2, -2));
        SeekBar seekBar = new SeekBar(activity);
        seekBar.setMax(100);
        seekBar.setPadding(megaphoneUiScaler.dp(8), megaphoneUiScaler.dp(4), megaphoneUiScaler.dp(8), megaphoneUiScaler.dp(4));
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.zcplay.ext.megaphone.MegaphonePopupCardView$9$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int progress, boolean fromUser) {
                this.this$0.volumePercentText.setText(progress + "%");
                if (!fromUser || this.this$0.updatingSliderProgrammatically) {
                    return;
                }
                MegaphoneRuntime.INSTANCE.setVolume(this.this$0.activity, progress, false);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
                if (seekBar2 != null) {
                    MegaphoneRuntime.INSTANCE.setVolume(this.this$0.activity, seekBar2.getProgress(), true);
                }
            }
        });
        this.volumeSeekBar = seekBar;
        LinearLayout linearLayout4 = new LinearLayout(activity);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(megaphoneUiScaler.dp(10), megaphoneUiScaler.dp(7), megaphoneUiScaler.dp(10), megaphoneUiScaler.dp(6));
        linearLayout4.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = megaphoneUiScaler.dp(2);
        Unit unit4 = Unit.INSTANCE;
        linearLayout4.addView(seekBar, layoutParams4);
        this.volumeTray = linearLayout4;
        linearLayout2.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
        addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        applyTheme();
        fpPaintSnapshot(MegaphoneRuntime.INSTANCE.snapshot(activity));
    }

    /* JADX INFO: renamed from: fpFetchBigCaptureCtrl, reason: from getter */
    public final MegaphoneBigMicButtonView getBigMicButton() {
        return this.bigMicButton;
    }

    /* JADX INFO: renamed from: fpFetchGainJumpStrip, reason: from getter */
    public final SeekBar getVolumeSeekBar() {
        return this.volumeSeekBar;
    }

    static final void lambda$3$lambda$2(TextView textView, MegaphonePopupCardView megaphonePopupCardView, View view) {
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(textView.performHapticFeedback(4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        megaphonePopupCardView.onRequestCollapse.invoke();
    }

    static final void lambda$9$lambda$8(MegaphoneBigMicButtonView megaphoneBigMicButtonView, MegaphonePopupCardView megaphonePopupCardView, View view) {
        megaphoneBigMicButtonView.animate().cancel();
        megaphoneBigMicButtonView.setScaleX(0.93f);
        megaphoneBigMicButtonView.setScaleY(0.93f);
        megaphoneBigMicButtonView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(110L).start();
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(megaphoneBigMicButtonView.performHapticFeedback(4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        MegaphoneRuntime.INSTANCE.fpFlipSpeaking(megaphonePopupCardView.activity);
    }

    public final int fpPreferredPanelSpanPx(int i) {
        return RangesKt.coerceAtMost(this.ui.dp(216), RangesKt.coerceAtLeast(i - (this.ui.dp(12) * 2), this.ui.dp(180)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027 A[PHI: r0
      0x0027: PHI (r0v3 java.lang.Integer) = (r0v2 java.lang.Integer), (r0v8 java.lang.Integer) binds: [B:6:0x0014, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    public final int fpEstimatedPanelTallPx() {
        Integer num;
        Integer numValueOf = Integer.valueOf(getHeight());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(getMeasuredHeight());
            num = numValueOf.intValue() > 0 ? numValueOf : null;
        }
        return num != null ? num.intValue() : this.ui.dp(236);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateAppearance(boolean isNight) throws NoWhenBranchMatchedException {
        if (this.night == isNight) {
            return;
        }
        this.night = isNight;
        applyTheme();
        fpPaintSnapshot(MegaphoneRuntime.INSTANCE.snapshot(this.activity));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fpPaintSnapshot(MegaphoneSnapshot megaphoneSnapshot) throws NoWhenBranchMatchedException {
        int iFpOpLiveDot;
        String str;
        int iFpOpCopperAccent;
        Intrinsics.checkNotNullParameter(megaphoneSnapshot, "snapshot");
        this.bigMicButton.fpPatchRuntime(megaphoneSnapshot.getState(), megaphoneSnapshot.fpFetchTierPercent());
        int i = WhenMappings.$EnumSwitchMapping$0[megaphoneSnapshot.getState().ordinal()];
        if (i == 1) {
            iFpOpLiveDot = MegaphoneTheme.INSTANCE.fpOpLiveDot(this.night);
        } else if (i == 2) {
            iFpOpLiveDot = MegaphoneTheme.INSTANCE.warnDot(this.night);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iFpOpLiveDot = MegaphoneTheme.INSTANCE.fpOpIdleDot(this.night);
        }
        this.statusDot.setBackground(MegaphoneTheme.INSTANCE.dotDrawable(iFpOpLiveDot));
        TextView textView = this.statusCaption;
        int i2 = WhenMappings.$EnumSwitchMapping$0[megaphoneSnapshot.getState().ordinal()];
        if (i2 == 1) {
            str = this.zh ? "喊话中 · 点击关闭" : "Speaking · Tap to stop";
        } else if (i2 == 2) {
            str = this.zh ? "正在开启…" : "Starting…";
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = this.zh ? "点击麦克风说话" : "Tap mic to speak";
        }
        textView.setText(str);
        TextView textView2 = this.statusCaption;
        int i3 = WhenMappings.$EnumSwitchMapping$0[megaphoneSnapshot.getState().ordinal()];
        if (i3 == 1) {
            iFpOpCopperAccent = MegaphoneTheme.INSTANCE.fpOpCopperAccent(this.night);
        } else if (i3 == 2) {
            iFpOpCopperAccent = MegaphoneTheme.INSTANCE.warnDot(this.night);
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iFpOpCopperAccent = MegaphoneTheme.INSTANCE.secondaryText(this.night);
        }
        textView2.setTextColor(iFpOpCopperAccent);
        this.volumePercentText.setText(megaphoneSnapshot.getVolume() + "%");
        if (this.volumeSeekBar.getProgress() != megaphoneSnapshot.getVolume()) {
            this.updatingSliderProgrammatically = true;
            this.volumeSeekBar.setProgress(megaphoneSnapshot.getVolume());
            this.updatingSliderProgrammatically = false;
        }
    }

    private final void applyTheme() {
        setBackground(MegaphoneTheme.INSTANCE.glassCard(this.ui, this.night, 20));
        this.headerBar.setBackground(MegaphoneTheme.INSTANCE.fpRecessedTop(this.ui, this.night));
        this.titleText.setTextColor(MegaphoneTheme.INSTANCE.primaryText(this.night));
        this.closeBtn.setTextColor(MegaphoneTheme.INSTANCE.primaryText(this.night));
        this.closeBtn.setBackground(MegaphoneTheme.INSTANCE.subtlePillButton(this.ui, this.night, 8));
        this.bigMicButton.updateAppearance(this.night);
        this.volumeTray.setBackground(MegaphoneTheme.INSTANCE.recessedCard(this.ui, this.night, 12));
        this.speakerIcon.updateAppearance(this.night);
        this.volumeLabel.setTextColor(MegaphoneTheme.INSTANCE.secondaryText(this.night));
        this.volumePercentText.setTextColor(MegaphoneTheme.INSTANCE.fpOpCopperAccent(this.night));
        int iFpOpCopperAccent = MegaphoneTheme.INSTANCE.fpOpCopperAccent(this.night);
        int i = this.night ? 869590004 : 980320920;
        this.volumeSeekBar.setProgressTintList(ColorStateList.valueOf(iFpOpCopperAccent));
        this.volumeSeekBar.setProgressBackgroundTintList(ColorStateList.valueOf(i));
        this.volumeSeekBar.setThumbTintList(ColorStateList.valueOf(this.night ? -798810 : iFpOpCopperAccent));
        SeekBar seekBar = this.volumeSeekBar;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setSize(this.ui.dp(15), this.ui.dp(15));
        if (this.night) {
            iFpOpCopperAccent = -798810;
        }
        gradientDrawable.setColor(iFpOpCopperAccent);
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(this.ui.dp(2), 2), this.night ? -14735825 : -1);
        seekBar.setThumb(gradientDrawable);
    }

    private final void installHeaderDragHandler() {
        final float scaledTouchSlop = ViewConfiguration.get(this.activity).getScaledTouchSlop();
        this.headerBar.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.megaphone.MegaphonePopupCardView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MegaphonePopupCardView.installHeaderDragHandler$lambda$22(this.f$0, scaledTouchSlop, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean installHeaderDragHandler$lambda$22(MegaphonePopupCardView megaphonePopupCardView, float f, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            megaphonePopupCardView.dragDownRawX = motionEvent.getRawX();
            megaphonePopupCardView.dragDownRawY = motionEvent.getRawY();
            ViewGroup.LayoutParams layoutParams = megaphonePopupCardView.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            megaphonePopupCardView.dragStartLeft = layoutParams2 != null ? layoutParams2.leftMargin : megaphonePopupCardView.getLeft();
            megaphonePopupCardView.dragStartTop = layoutParams2 != null ? layoutParams2.topMargin : megaphonePopupCardView.getTop();
            megaphonePopupCardView.draggingHeader = false;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float rawX = motionEvent.getRawX() - megaphonePopupCardView.dragDownRawX;
                float rawY = motionEvent.getRawY() - megaphonePopupCardView.dragDownRawY;
                if (!megaphonePopupCardView.draggingHeader && ((float) Math.hypot(rawX, rawY)) > f) {
                    megaphonePopupCardView.draggingHeader = true;
                    ViewParent parent = megaphonePopupCardView.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
                if (megaphonePopupCardView.draggingHeader) {
                    megaphonePopupCardView.onDragMoved.invoke(Integer.valueOf(MathKt.roundToInt(megaphonePopupCardView.dragStartLeft + rawX)), Integer.valueOf(MathKt.roundToInt(megaphonePopupCardView.dragStartTop + rawY)), false);
                }
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        if (megaphonePopupCardView.draggingHeader) {
            float rawX2 = motionEvent.getRawX() - megaphonePopupCardView.dragDownRawX;
            float rawY2 = motionEvent.getRawY() - megaphonePopupCardView.dragDownRawY;
            megaphonePopupCardView.draggingHeader = false;
            ViewParent parent2 = megaphonePopupCardView.getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            megaphonePopupCardView.onDragMoved.invoke(Integer.valueOf(MathKt.roundToInt(megaphonePopupCardView.dragStartLeft + rawX2)), Integer.valueOf(MathKt.roundToInt(megaphonePopupCardView.dragStartTop + rawY2)), Boolean.valueOf(motionEvent.getActionMasked() == 1));
        }
        return true;
    }
}
