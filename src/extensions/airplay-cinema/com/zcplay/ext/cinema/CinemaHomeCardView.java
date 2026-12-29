package com.zcplay.ext.cinema;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaUiViews.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0014J\b\u0010\u0018\u001a\u00020\u0011H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaHomeCardView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "darkMode", "", "<init>", "(Landroid/content/Context;Z)V", "zh", "pillContainer", "pillDot", "Landroid/view/View;", "pillText", "Landroid/widget/TextView;", "statusLabel", "detachListener", "Lkotlin/Function0;", "", "applyPill", "tone", "Lcom/zcplay/ext/cinema/CinemaTheme$PillTone;", "label", "", "onAttachedToWindow", "onDetachedFromWindow", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaHomeCardView extends LinearLayout {
    private final boolean darkMode;
    private Function0<Unit> detachListener;
    private final LinearLayout pillContainer;
    private final View pillDot;
    private final TextView pillText;
    private final TextView statusLabel;
    private final boolean zh;

    /* JADX INFO: compiled from: CinemaUiViews.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CinemaMode.values().length];
            try {
                iArr[CinemaMode.MIRRORING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CinemaMode.DLNA_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CinemaMode.AIRPLAY_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CinemaMode.NETWORK_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CinemaMode.PHOTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CinemaMode.IDLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaHomeCardView(final Context context, boolean z) throws NoWhenBranchMatchedException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.darkMode = z;
        boolean zFpTheaterChinese = CinemaLanguageKt.fpTheaterChinese(context);
        this.zh = zFpTheaterChinese;
        setOrientation(0);
        setGravity(16);
        setPadding(_init_$dp(context, 20), _init_$dp(context, 16), _init_$dp(context, 20), _init_$dp(context, 16));
        setBackground(CinemaTheme.glassCard$default(CinemaTheme.INSTANCE, context, z, 22, false, 8, (Object) null));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginEnd(_init_$dp(context, 16));
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        View view = new View(context);
        view.setBackground(CinemaTheme.INSTANCE.sectionAccentBar(context, z));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(_init_$dp(context, 3), _init_$dp(context, 16));
        layoutParams2.setMarginEnd(_init_$dp(context, 9));
        view.setLayoutParams(layoutParams2);
        TextView textView = new TextView(context);
        textView.setText(zFpTheaterChinese ? "无线影院投屏" : "Wireless Cinema");
        textView.setTextColor(CinemaTheme.INSTANCE.primaryText(z));
        textView.setTextSize(2, 17.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        View view2 = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(_init_$dp(context, 6), _init_$dp(context, 6));
        layoutParams3.setMarginEnd(_init_$dp(context, 6));
        view2.setLayoutParams(layoutParams3);
        this.pillDot = view2;
        TextView textView2 = new TextView(context);
        textView2.setTextSize(2, 11.5f);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
        this.pillText = textView2;
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setPadding(_init_$dp(context, 9), _init_$dp(context, 3), _init_$dp(context, 9), _init_$dp(context, 3));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMarginStart(_init_$dp(context, 10));
        linearLayout3.setLayoutParams(layoutParams4);
        linearLayout3.addView(view2);
        linearLayout3.addView(textView2);
        this.pillContainer = linearLayout3;
        applyPill(CinemaTheme.PillTone.QUIET, zFpTheaterChinese ? "待机" : "Idle");
        linearLayout2.addView(view);
        linearLayout2.addView(textView);
        linearLayout2.addView(linearLayout3);
        TextView textView3 = new TextView(context);
        textView3.setText(zFpTheaterChinese ? "iPhone 屏幕镜像 · DLNA 视频投屏 · 扫码直投 · 独立影院声道" : "iPhone Screen Mirroring · DLNA · QR casting · Cinema audio");
        textView3.setTextColor(CinemaTheme.INSTANCE.secondaryText(z));
        textView3.setTextSize(2, 13.0f);
        textView3.setPadding(0, _init_$dp(context, 6), 0, 0);
        this.statusLabel = textView3;
        linearLayout.addView(linearLayout2);
        linearLayout.addView(textView3);
        TextView textView4 = new TextView(context);
        textView4.setText(zFpTheaterChinese ? "进入影院" : "Open Cinema");
        textView4.setTextColor(CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint());
        textView4.setTextSize(2, 14.0f);
        textView4.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView4.setGravity(17);
        textView4.setPadding(_init_$dp(context, 20), _init_$dp(context, 11), _init_$dp(context, 20), _init_$dp(context, 11));
        textView4.setBackground(CinemaTheme.INSTANCE.primaryCopperButton(context, 14));
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaHomeCardView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                Context context2 = context;
                CinemaSessionController.INSTANCE.fpEnterControlStage(context2 instanceof Activity ? (Activity) context2 : null);
            }
        });
        addView(linearLayout);
        addView(textView4);
        setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaHomeCardView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                CinemaHomeCardView._init_$lambda$14(context, view3);
            }
        });
    }

    private static final int _init_$dp(Context context, int i) {
        return CinemaTheme.INSTANCE.dp(context, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$14(Context context, View view) {
        CinemaSessionController.INSTANCE.fpEnterControlStage(context instanceof Activity ? (Activity) context : null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void applyPill(CinemaTheme.PillTone tone, String label) throws NoWhenBranchMatchedException {
        CinemaTheme.PillStyle pillStyle = CinemaTheme.INSTANCE.pillStyle(this.darkMode, tone);
        LinearLayout linearLayout = this.pillContainer;
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        linearLayout.setBackground(cinemaTheme.pillDrawable(context, this.darkMode, tone, 8));
        this.pillDot.setBackground(CinemaTheme.INSTANCE.dotDrawable(pillStyle.getText()));
        this.pillText.setTextColor(pillStyle.getText());
        this.pillText.setText(label);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.detachListener = CinemaSessionController.INSTANCE.addStateListener(new Function1() { // from class: com.zcplay.ext.cinema.CinemaHomeCardView$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return CinemaHomeCardView.onAttachedToWindow$lambda$15(this.f$0, (CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onAttachedToWindow$lambda$15(CinemaHomeCardView cinemaHomeCardView, CinemaUiState cinemaUiState) throws NoWhenBranchMatchedException {
        StringBuilder sb;
        String str;
        Intrinsics.checkNotNullParameter(cinemaUiState, "state");
        switch (WhenMappings.$EnumSwitchMapping$0[cinemaUiState.getMode().ordinal()]) {
            case 1:
                cinemaHomeCardView.applyPill(CinemaTheme.PillTone.GOOD, cinemaHomeCardView.zh ? "镜像中" : "Mirrored");
                cinemaHomeCardView.statusLabel.setText(cinemaHomeCardView.zh ? cinemaUiState.getSubtitle() + " · 声道 " + cinemaUiState.fpFetchChCaption() : cinemaUiState.getSubtitle() + " · Audio " + CinemaLanguageKt.fpTheaterState(cinemaUiState.fpFetchChCaption(), false));
                break;
            case 2:
            case 3:
            case 4:
                cinemaHomeCardView.applyPill(CinemaTheme.PillTone.GOOD, cinemaHomeCardView.zh ? "投屏播放中" : "Casting");
                cinemaHomeCardView.statusLabel.setText(cinemaHomeCardView.zh ? cinemaUiState.getTitle() + " · 声道 " + cinemaUiState.fpFetchChCaption() : cinemaUiState.getTitle() + " · Audio " + CinemaLanguageKt.fpTheaterState(cinemaUiState.fpFetchChCaption(), false));
                break;
            case 5:
                cinemaHomeCardView.applyPill(CinemaTheme.PillTone.GOOD, cinemaHomeCardView.zh ? "相册投屏" : "Photos");
                cinemaHomeCardView.statusLabel.setText(cinemaUiState.getTitle());
                break;
            case 6:
                if (cinemaUiState.fpFetchMdnsLive()) {
                    cinemaHomeCardView.applyPill(CinemaTheme.PillTone.GOOD, cinemaHomeCardView.zh ? "广播就绪" : "Ready to cast");
                    TextView textView = cinemaHomeCardView.statusLabel;
                    if (cinemaHomeCardView.zh) {
                        String deviceName = cinemaUiState.getDeviceName();
                        String strFpFetchLanIp = cinemaUiState.fpFetchLanIp();
                        sb = new StringBuilder();
                        sb.append(deviceName);
                        sb.append(" (");
                        sb.append(strFpFetchLanIp);
                        str = ") · 支持屏幕镜像 / DLNA / 扫码直投";
                    } else {
                        String deviceName2 = cinemaUiState.getDeviceName();
                        String strFpFetchLanIp2 = cinemaUiState.fpFetchLanIp();
                        sb = new StringBuilder();
                        sb.append(deviceName2);
                        sb.append(" (");
                        sb.append(strFpFetchLanIp2);
                        str = ") · Mirroring / DLNA / QR casting";
                    }
                    sb.append(str);
                    textView.setText(sb.toString());
                } else if (cinemaUiState.fpFetchReceiverRunning()) {
                    cinemaHomeCardView.applyPill(CinemaTheme.PillTone.WARNING, cinemaHomeCardView.zh ? "等待网络" : "Waiting for network");
                    cinemaHomeCardView.statusLabel.setText(CinemaLanguageKt.fpTheaterState(cinemaUiState.fpFetchMdnsState(), cinemaHomeCardView.zh));
                } else {
                    cinemaHomeCardView.applyPill(CinemaTheme.PillTone.QUIET, cinemaHomeCardView.zh ? "点击启动" : "Tap to start");
                    cinemaHomeCardView.statusLabel.setText(cinemaHomeCardView.zh ? "iPhone 屏幕镜像 · DLNA 视频投屏 · 扫码直投 · 独立影院声道" : "iPhone Screen Mirroring · DLNA · QR casting · Cinema audio");
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Function0<Unit> function0 = this.detachListener;
        if (function0 != null) {
            function0.invoke();
        }
        this.detachListener = null;
        super.onDetachedFromWindow();
    }
}
