package com.shilapi.xcertplay.hotspot;

/* JADX INFO: compiled from: HotspotAutoFillPanel.kt */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\b\u0000\u0018\u0000 e2\u00020\u0001:\u0001eB±\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012$\u0010\u0006\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\u0007\u0012$\u0010\r\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u0016\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J \u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fH\u0002J \u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000fH\u0002J\u0012\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\tH\u0002J\u001c\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020\b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\bH\u0002J \u0010O\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010P\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\fH\u0002J\u0018\u0010Q\u001a\u00020\u000b2\b\u0010R\u001a\u0004\u0018\u00010\b2\u0006\u0010S\u001a\u00020\tJ\b\u0010T\u001a\u00020\u000bH\u0002J\u000e\u0010U\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\tJ\u0016\u0010W\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\b2\u0006\u0010X\u001a\u00020\u000fJ\u0018\u0010Y\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020\u000f2\u0006\u0010[\u001a\u00020\u000fH\u0014J.\u0010\\\u001a\u00020\u000b*\u00020\f2\u0006\u0010K\u001a\u00020\b2\u0006\u0010]\u001a\u00020\u000f2\u0006\u0010^\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010_\u001a\u00020\u000b*\u00020,2\u0006\u0010`\u001a\u00020\u000f2\u0006\u0010^\u001a\u00020\u000fH\u0002J\u0018\u0010a\u001a\u00020\u000f2\u0006\u0010b\u001a\u00020:2\u0006\u0010]\u001a\u00020\u000fH\u0002J\u0018\u0010c\u001a\u00020\u000b2\u0006\u0010]\u001a\u00020\u000f2\u0006\u0010d\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\r\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010L\u001a\u0004\u0018\u00010\b2\b\u0010K\u001a\u0004\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bM\u0010N¨\u0006f"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillPanel;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "copy", "Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillCopy$Panel;", "button", "Lkotlin/Function3;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/widget/Button;", "label", "Lkotlin/Function4;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/widget/TextView;", "textColor", "muted", "openHotspot", "sync", "showAddress", "Lkotlin/Function1;", "close", "<init>", "(Landroid/content/Context;Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillCopy$Panel;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function4;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "night", "line", "copper", "dp", "n", "sp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "surface", "Landroid/graphics/drawable/GradientDrawable;", "start", "end", "radius", "icon", "Landroid/graphics/drawable/ShapeDrawable;", "path", "side", "tint", "strip", "Landroid/widget/LinearLayout;", "vertical", "heading", "title", "badge", "card", "header", "wifi", "Landroid/widget/ImageView;", "body", "actions", "actionScroll", "Landroid/widget/ScrollView;", "divider", "Landroid/view/View;", "open", "share", "connectHint", "syncHint", "connect", "bluetooth", "scan", "scanTitle", "link", "codeBox", "code", "waiting", "caption", "status", "lastWidth", "lastHeight", "value", "address", "getAddress", "()Ljava/lang/String;", "action", "hint", "setEndpoint", "url", "running", "renderCode", "setSyncing", "busy", "showStatus", "color", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setAction", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, "size", "sizeHeading", "available", "heightOf", "view", "arrange", com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotAutoFillPanel extends android.widget.FrameLayout {

    @java.lang.Deprecated
    public static final int ACTION_ICON = 20;

    @java.lang.Deprecated
    public static final int BADGE_PAD = 7;

    @java.lang.Deprecated
    public static final int BADGE_RADIUS = 8;

    @java.lang.Deprecated
    public static final int BAR_HEIGHT = 22;

    @java.lang.Deprecated
    public static final int BAR_WIDTH = 4;

    @java.lang.Deprecated
    public static final java.lang.String BLUETOOTH_ICON = "M6 7l11 10-5.5 4.5v-19L17 7 6 17";

    @java.lang.Deprecated
    public static final int COLUMN_BUTTON = 142;

    @java.lang.Deprecated
    public static final int COLUMN_CODE = 252;

    @java.lang.Deprecated
    public static final int COLUMN_HEADER = 68;

    @java.lang.Deprecated
    public static final int COMPACT_PAD = 14;

    @java.lang.Deprecated
    public static final java.lang.String CROSS = "M6 6L18 18M18 6L6 18";
    private static final com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel.Companion Companion = new com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel.Companion(null);

    @java.lang.Deprecated
    public static final int EXPANDED = 950;

    @java.lang.Deprecated
    public static final int FULL_BUTTON = 56;

    @java.lang.Deprecated
    public static final int FULL_GAP = 34;

    @java.lang.Deprecated
    public static final int FULL_HEADER = 82;

    @java.lang.Deprecated
    public static final int FULL_PAD = 32;

    @java.lang.Deprecated
    public static final int FULL_TOP = 26;

    @java.lang.Deprecated
    public static final int ICON_SIZE = 24;

    @java.lang.Deprecated
    public static final int LABEL_GAP = 10;

    @java.lang.Deprecated
    public static final int LINK = 114;

    @java.lang.Deprecated
    public static final java.lang.String LINK_ICON = "M9 15l6-6m-2-2 2-2a4.24 4.24 0 1 1 6 6l-3.2 3.2a4.22 4.22 0 0 1-5.6.32M11 17l-2 2a4.24 4.24 0 1 1-6-6l3.2-3.2a4.24 4.24 0 0 1 5.6-.32";

    @java.lang.Deprecated
    public static final int LONG_BUTTON = 320;

    @java.lang.Deprecated
    public static final int LOW_HEADER = 58;

    @java.lang.Deprecated
    public static final int MAX_COLUMN = 564;

    @java.lang.Deprecated
    public static final int MAX_WIDTH = 898;

    @java.lang.Deprecated
    public static final int MIN_CODE = 192;

    @java.lang.Deprecated
    public static final int NARROW = 450;

    @java.lang.Deprecated
    public static final int NORMAL_GAP = 16;

    @java.lang.Deprecated
    public static final int NORMAL_PAD = 20;

    @java.lang.Deprecated
    public static final java.lang.String OPEN_ICON = "M13 5h6v6M19 5l-9 9M9 5H6a2 2 0 0 0-2 2v11c0 1.1.9 2 2 2h11c1.1 0 2-.9 2-2v-3";

    @java.lang.Deprecated
    public static final int SHORT = 510;

    @java.lang.Deprecated
    public static final int SHORT_LINK = 84;

    @java.lang.Deprecated
    public static final int SHORT_WIDE = 470;

    @java.lang.Deprecated
    public static final int SMALL_GAP = 5;

    @java.lang.Deprecated
    public static final int TIGHT_BUTTON = 106;

    @java.lang.Deprecated
    public static final int TIGHT_SCAN = 300;

    @java.lang.Deprecated
    public static final int TOUCH = 48;

    @java.lang.Deprecated
    public static final int WIDE = 720;

    @java.lang.Deprecated
    public static final int WIDE_CODE = 248;

    @java.lang.Deprecated
    public static final int WIFI_SIZE = 30;
    private final android.widget.ScrollView actionScroll;
    private final android.widget.LinearLayout actions;
    private java.lang.String address;
    private final android.widget.LinearLayout bluetooth;
    private final android.widget.LinearLayout body;
    private final android.widget.TextView caption;
    private final android.widget.LinearLayout card;
    private final android.widget.ImageView code;
    private final android.widget.FrameLayout codeBox;
    private final android.widget.LinearLayout connect;
    private final android.widget.TextView connectHint;
    private final int copper;
    private final com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Panel copy;
    private final android.view.View divider;
    private final android.widget.LinearLayout header;
    private final kotlin.jvm.functions.Function4<java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Boolean, android.widget.TextView> label;
    private int lastHeight;
    private int lastWidth;
    private final int line;
    private final android.widget.Button link;
    private final int muted;
    private final boolean night;
    private final android.widget.Button open;
    private final android.widget.LinearLayout scan;
    private final android.widget.LinearLayout scanTitle;
    private final android.widget.Button share;
    private java.lang.String status;
    private final android.widget.TextView syncHint;
    private final int textColor;
    private final android.widget.TextView title;
    private final android.widget.TextView waiting;
    private final android.widget.ImageView wifi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HotspotAutoFillPanel(android.content.Context context, com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Panel panel, kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Boolean, ? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? extends android.widget.Button> function3, kotlin.jvm.functions.Function4<? super java.lang.String, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Boolean, ? extends android.widget.TextView> function4, int i, int i2, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<kotlin.Unit> function1, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function2, final kotlin.jvm.functions.Function0<kotlin.Unit> function5) {
        android.graphics.drawable.GradientDrawable gradientDrawableSurface;
        android.graphics.drawable.GradientDrawable gradientDrawableSurface2;
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(panel, "copy");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "button");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function4, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "openHotspot");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "sync");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "showAddress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function5, "close");
        this.copy = panel;
        this.label = function4;
        this.textColor = i;
        this.muted = i2;
        com.shilapi.xcertplay.AppAppearanceOwner appAppearanceOwner = context instanceof com.shilapi.xcertplay.AppAppearanceOwner ? (com.shilapi.xcertplay.AppAppearanceOwner) context : null;
        boolean appNight = appAppearanceOwner != null ? appAppearanceOwner.getAppNight() : android.graphics.Color.luminance(i) > 0.5f;
        this.night = appNight;
        int i3 = appNight ? 633525485 : 642146169;
        this.line = i3;
        int i4 = appNight ? -1197949 : -8041954;
        this.copper = i4;
        android.widget.LinearLayout linearLayoutFpOpStrip = fpOpStrip(true);
        this.card = linearLayoutFpOpStrip;
        boolean z = appNight;
        android.widget.LinearLayout linearLayoutStrip$default = strip$default(this, false, 1, null);
        this.header = linearLayoutStrip$default;
        android.widget.TextView textView = (android.widget.TextView) function4.invoke(panel.getTitle(), 24, java.lang.Integer.valueOf(i), true);
        textView.setSingleLine();
        textView.setHorizontallyScrolling(false);
        this.title = textView;
        android.widget.ImageView imageView = new android.widget.ImageView(context);
        imageView.setImageResource(com.shilapi.xcertplay.host.R.drawable.ic_dp_connection);
        imageView.setColorFilter(i4);
        this.wifi = imageView;
        android.widget.LinearLayout linearLayoutStrip$default2 = strip$default(this, false, 1, null);
        this.body = linearLayoutStrip$default2;
        android.widget.LinearLayout linearLayoutFpOpStrip2 = fpOpStrip(true);
        this.actions = linearLayoutFpOpStrip2;
        android.widget.ScrollView scrollView = new android.widget.ScrollView(context);
        scrollView.addView(linearLayoutFpOpStrip2, new android.widget.FrameLayout.LayoutParams(-1, -2));
        this.actionScroll = scrollView;
        android.view.View view = new android.view.View(context);
        view.setBackgroundColor(i3);
        this.divider = view;
        android.widget.Button button = (android.widget.Button) function3.invoke(panel.getOpen(), true, function0);
        this.open = button;
        android.widget.Button button2 = (android.widget.Button) function3.invoke(panel.getSync(), false, function1);
        this.share = button2;
        android.widget.TextView textView2 = (android.widget.TextView) function4.invoke(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, 16, java.lang.Integer.valueOf(i2), false);
        this.connectHint = textView2;
        android.widget.TextView textView3 = (android.widget.TextView) function4.invoke(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, 16, java.lang.Integer.valueOf(i2), false);
        textView3.setAccessibilityLiveRegion(1);
        this.syncHint = textView3;
        android.widget.LinearLayout linearLayoutAction = action(heading$default(this, panel.getFirst(), null, 2, null), textView2, button);
        this.connect = linearLayoutAction;
        android.widget.LinearLayout linearLayoutAction2 = action(heading(panel.getBluetooth(), panel.getMethodA()), textView3, button2);
        this.bluetooth = linearLayoutAction2;
        android.widget.LinearLayout linearLayoutFpOpStrip3 = fpOpStrip(true);
        this.scan = linearLayoutFpOpStrip3;
        android.widget.LinearLayout linearLayoutHeading = heading(panel.getScan(), panel.getMethodB());
        this.scanTitle = linearLayoutHeading;
        android.widget.Button button3 = new android.widget.Button(context, null, android.R.attr.borderlessButtonStyle);
        button3.setAllCaps(false);
        button3.setIncludeFontPadding(false);
        button3.setStateListAnimator(null);
        button3.setTypeface(button2.getTypeface());
        button3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel.link$lambda$15$lambda$14(this.f$0, function2, view2);
            }
        });
        button3.setTextColor(i4);
        button3.setMinHeight(0);
        button3.setMinimumWidth(0);
        button3.setMinWidth(0);
        this.link = button3;
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(context);
        this.codeBox = frameLayout;
        android.widget.ImageView imageView2 = new android.widget.ImageView(context);
        imageView2.setContentDescription(panel.getScan());
        imageView2.setScaleType(android.widget.ImageView.ScaleType.FIT_CENTER);
        imageView2.addOnLayoutChangeListener(new android.view.View.OnLayoutChangeListener() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(android.view.View view2, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel.code$lambda$17$lambda$16(this.f$0, view2, i5, i6, i7, i8, i9, i10, i11, i12);
            }
        });
        this.code = imageView2;
        android.widget.TextView textView4 = (android.widget.TextView) function4.invoke(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, 15, java.lang.Integer.valueOf(i2), false);
        textView4.setGravity(17);
        this.waiting = textView4;
        android.widget.TextView textView5 = (android.widget.TextView) function4.invoke(panel.getScanHint(), 15, java.lang.Integer.valueOf(i2), false);
        textView5.setGravity(17);
        this.caption = textView5;
        setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                function5.invoke();
            }
        });
        setImportantForAccessibility(2);
        linearLayoutFpOpStrip.setClickable(true);
        linearLayoutFpOpStrip.setImportantForAccessibility(2);
        if (z) {
            gradientDrawableSurface = surface(-13617600, -14998997, 26);
        } else {
            gradientDrawableSurface = surface(-1, -1445642, 26);
        }
        linearLayoutFpOpStrip.setBackground(gradientDrawableSurface);
        addView(linearLayoutFpOpStrip, new android.widget.FrameLayout.LayoutParams(-2, -2, 17));
        linearLayoutFpOpStrip.addView(linearLayoutStrip$default, new android.widget.LinearLayout.LayoutParams(-1, -2));
        linearLayoutStrip$default.addView(imageView);
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(dp(10));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayoutStrip$default.addView(textView, layoutParams);
        android.widget.ImageButton imageButton = new android.widget.ImageButton(context);
        imageButton.setBackground(com.shilapi.xcertplay.settings.ZCarPlayChrome.secondaryButton$default(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE, context, z, 0, 4, null));
        imageButton.setImageDrawable(icon(CROSS, dp(24), i));
        imageButton.setContentDescription(context.getString(com.shilapi.xcertplay.host.R.string.close));
        imageButton.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                function5.invoke();
            }
        });
        linearLayoutStrip$default.addView(imageButton, new android.widget.LinearLayout.LayoutParams(dp(48), dp(48)));
        android.view.View view2 = new android.view.View(context);
        view2.setBackgroundColor(i3);
        linearLayoutFpOpStrip.addView(view2, new android.widget.LinearLayout.LayoutParams(-1, dp(1)));
        linearLayoutFpOpStrip.addView(linearLayoutStrip$default2, new android.widget.LinearLayout.LayoutParams(-1, -2));
        linearLayoutStrip$default2.addView(scrollView, new android.widget.LinearLayout.LayoutParams(-1, -2));
        linearLayoutFpOpStrip2.addView(linearLayoutAction);
        linearLayoutFpOpStrip2.addView(view, new android.widget.LinearLayout.LayoutParams(-1, dp(1)));
        linearLayoutFpOpStrip2.addView(linearLayoutAction2);
        linearLayoutStrip$default2.addView(linearLayoutFpOpStrip3, new android.widget.LinearLayout.LayoutParams(-1, -2));
        if (z) {
            gradientDrawableSurface2 = surface(-15130841, -15459549, 22);
        } else {
            gradientDrawableSurface2 = surface(-920070, -1971985, 22);
        }
        linearLayoutFpOpStrip3.setBackground(gradientDrawableSurface2);
        linearLayoutFpOpStrip3.addView(linearLayoutHeading, new android.widget.LinearLayout.LayoutParams(-1, dp(48)));
        linearLayoutHeading.addView(button3, new android.widget.LinearLayout.LayoutParams(-2, -1));
        linearLayoutFpOpStrip3.addView(frameLayout, new android.widget.LinearLayout.LayoutParams(-1, 0, 1.0f));
        frameLayout.addView(imageView2, new android.widget.FrameLayout.LayoutParams(-2, -2, 17));
        frameLayout.addView(textView4, new android.widget.FrameLayout.LayoutParams(-1, -1));
        linearLayoutFpOpStrip3.addView(textView5, new android.widget.LinearLayout.LayoutParams(-1, -2));
        fpAssignEndpoint(null, true);
    }

    private final int dp(int n) {
        com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
        android.content.Context context = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return zcplayChrome.dp(context, n);
    }

    private final float sp(int n) {
        return android.util.TypedValue.applyDimension(2, n, getResources().getDisplayMetrics());
    }

    private final android.graphics.drawable.GradientDrawable surface(int start, int end, int radius) {
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TL_BR, new int[]{start, end});
        gradientDrawable.setCornerRadius(dp(radius));
        gradientDrawable.setStroke(dp(1), this.line);
        return gradientDrawable;
    }

    private final android.graphics.drawable.ShapeDrawable icon(java.lang.String path, int side, int tint) {
        android.graphics.drawable.ShapeDrawable shapeDrawable = new android.graphics.drawable.ShapeDrawable(new android.graphics.drawable.shapes.PathShape(androidx.core.graphics.PathParser.createPathFromPathData(path), 24.0f, 24.0f));
        android.graphics.Paint paint = shapeDrawable.getPaint();
        paint.setColor(tint);
        paint.setAntiAlias(true);
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStrokeWidth(1.9f);
        paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint.setStrokeJoin(android.graphics.Paint.Join.ROUND);
        shapeDrawable.setIntrinsicWidth(side);
        shapeDrawable.setIntrinsicHeight(side);
        shapeDrawable.setBounds(0, 0, side, side);
        return shapeDrawable;
    }

    private final android.widget.LinearLayout fpOpStrip(boolean z) {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        linearLayout.setOrientation(z ? 1 : 0);
        linearLayout.setGravity(16);
        return linearLayout;
    }

    static /* synthetic */ android.widget.LinearLayout strip$default(com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return hotspotAutoFillPanel.fpOpStrip(z);
    }

    static /* synthetic */ android.widget.LinearLayout heading$default(com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return hotspotAutoFillPanel.heading(str, str2);
    }

    private final android.widget.LinearLayout heading(java.lang.String title, java.lang.String badge) {
        android.widget.LinearLayout linearLayoutStrip$default = strip$default(this, false, 1, null);
        if (badge != null) {
            java.lang.Object objInvoke = this.label.invoke(badge, 13, java.lang.Integer.valueOf(this.copper), true);
            android.widget.TextView textView = (android.widget.TextView) objInvoke;
            textView.setSingleLine();
            textView.setIncludeFontPadding(false);
            textView.setPadding(dp(7), dp(5), dp(7), dp(5));
            textView.setBackground(surface(602255225, 367374201, 8));
            linearLayoutStrip$default.addView((android.view.View) objInvoke);
        } else {
            android.view.View view = new android.view.View(linearLayoutStrip$default.getContext());
            com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
            android.content.Context context = view.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setBackground(zcplayChrome.sectionAccentBar(context, this.night));
            linearLayoutStrip$default.addView(view, new android.widget.LinearLayout.LayoutParams(dp(4), dp(22)));
        }
        java.lang.Object objInvoke2 = this.label.invoke(title, 20, java.lang.Integer.valueOf(this.textColor), true);
        android.widget.TextView textView2 = (android.widget.TextView) objInvoke2;
        textView2.setSingleLine();
        textView2.setHorizontallyScrolling(false);
        textView2.setIncludeFontPadding(false);
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(dp(10));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayoutStrip$default.addView((android.view.View) objInvoke2, layoutParams);
        return linearLayoutStrip$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void link$lambda$15$lambda$14(com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel, kotlin.jvm.functions.Function1 function1, android.view.View view) {
        java.lang.String str = hotspotAutoFillPanel.address;
        if (str != null) {
            function1.invoke(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void code$lambda$17$lambda$16(com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel, android.view.View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 - i != i7 - i5) {
            hotspotAutoFillPanel.fpPaintCode();
        }
    }

    public final java.lang.String getAddress() {
        return this.address;
    }

    private final android.widget.LinearLayout action(android.widget.LinearLayout heading, android.widget.TextView hint, android.widget.Button button) {
        android.widget.LinearLayout linearLayoutStrip$default = strip$default(this, false, 1, null);
        android.widget.LinearLayout linearLayoutFpOpStrip = fpOpStrip(true);
        linearLayoutFpOpStrip.addView(heading, new android.widget.LinearLayout.LayoutParams(-1, -2));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(5);
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayoutFpOpStrip.addView(hint, layoutParams);
        linearLayoutStrip$default.addView(linearLayoutFpOpStrip);
        linearLayoutStrip$default.addView(button);
        return linearLayoutStrip$default;
    }

    public final void fpAssignEndpoint(java.lang.String str, boolean z) {
        java.lang.String waiting = z ? this.copy.getWaiting() : this.copy.getUnavailable();
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, this.address)) {
            if (this.link.isEnabled() == (str != null) && (str != null || kotlin.jvm.internal.Intrinsics.areEqual(this.waiting.getText(), waiting))) {
                return;
            }
        }
        this.address = str;
        this.link.setEnabled(str != null);
        this.link.setAlpha(str == null ? 0.4f : 1.0f);
        this.caption.setVisibility(str == null ? 4 : 0);
        this.waiting.setText(waiting);
        fpPaintCode();
    }

    private final void fpPaintCode() {
        android.graphics.Bitmap bitmap;
        java.lang.Object obj;
        java.lang.String str = this.address;
        if (str == null || this.code.getWidth() <= 0) {
            bitmap = null;
        } else {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel = this;
                obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.backup.SettingsQrCode.INSTANCE.encode(str, this.code.getWidth()));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            bitmap = (android.graphics.Bitmap) obj;
        }
        if (bitmap == null) {
            this.code.setImageDrawable(null);
        } else {
            this.code.setImageBitmap(bitmap);
        }
        if (str != null && this.code.getWidth() > 0 && bitmap == null) {
            this.waiting.setText(this.copy.getUseUrl());
        }
        this.waiting.setVisibility(bitmap == null ? 0 : 8);
    }

    public final void fpAssignSyncing(boolean z) {
        this.share.setEnabled(!z);
        this.lastWidth = 0;
        requestLayout();
    }

    public final void fpPresentState(java.lang.String str, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "value");
        this.status = str;
        this.syncHint.setTextColor(i);
        this.lastWidth = 0;
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = android.view.View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = android.view.View.MeasureSpec.getSize(heightMeasureSpec);
        if (size > 0 && size2 > 0 && (size != this.lastWidth || size2 != this.lastHeight)) {
            this.lastWidth = size;
            this.lastHeight = size2;
            fpOpArrange(size, size2);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    private final void setAction(android.widget.Button button, java.lang.String str, int i, int i2, java.lang.String str2) {
        button.setText(str);
        button.setSingleLine();
        button.setHorizontallyScrolling(false);
        int iDp = str2 == null ? 0 : dp(20);
        button.setCompoundDrawablePadding(str2 == null ? 0 : dp(7));
        int compoundDrawablePadding = button.getCompoundDrawablePadding() + iDp;
        button.setCompoundDrawablesRelative(str2 != null ? icon(str2, iDp, button.getCurrentTextColor()) : null, null, null, null);
        int i3 = i - compoundDrawablePadding;
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanelKt.fpFitCaption(button, i3 - dp(10), sp(i2));
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(((int) ((i3 - button.getPaint().measureText(str)) / 2)) - dp(1), 0);
        button.setPadding(iCoerceAtLeast, 0, iCoerceAtLeast, 0);
    }

    private final void fpDimHeading(android.widget.LinearLayout linearLayout, int i, int i2) {
        android.view.View childAt = linearLayout.getChildAt(0);
        childAt.measure(0, 0);
        android.view.View childAt2 = linearLayout.getChildAt(1);
        kotlin.jvm.internal.Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.TextView");
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanelKt.fpFitCaption((android.widget.TextView) childAt2, (i - childAt.getMeasuredWidth()) - dp(15), sp(i2));
    }

    private final int fpTallOf(android.view.View view, int i) {
        view.measure(android.view.View.MeasureSpec.makeMeasureSpec(kotlin.ranges.RangesKt.coerceAtLeast(i, 1), 1073741824), 0);
        return view.getMeasuredHeight();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0163  */
    /* JADX WARN: Code duplicated, block: B:103:0x0168  */
    /* JADX WARN: Code duplicated, block: B:106:0x0186  */
    /* JADX WARN: Code duplicated, block: B:107:0x0189  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:111:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:114:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:123:0x0200  */
    /* JADX WARN: Code duplicated, block: B:125:0x0207  */
    /* JADX WARN: Code duplicated, block: B:127:0x020b  */
    /* JADX WARN: Code duplicated, block: B:128:0x020e  */
    /* JADX WARN: Code duplicated, block: B:130:0x021a  */
    /* JADX WARN: Code duplicated, block: B:132:0x021d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0227  */
    /* JADX WARN: Code duplicated, block: B:135:0x022a  */
    /* JADX WARN: Code duplicated, block: B:136:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x022f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0232  */
    /* JADX WARN: Code duplicated, block: B:145:0x0246  */
    /* JADX WARN: Code duplicated, block: B:148:0x024c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0253 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0255  */
    /* JADX WARN: Code duplicated, block: B:151:0x0260  */
    /* JADX WARN: Code duplicated, block: B:154:0x026c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0271  */
    /* JADX WARN: Code duplicated, block: B:157:0x0277  */
    /* JADX WARN: Code duplicated, block: B:158:0x027d  */
    /* JADX WARN: Code duplicated, block: B:161:0x029d  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:167:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:171:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:176:0x0307  */
    /* JADX WARN: Code duplicated, block: B:179:0x0318  */
    /* JADX WARN: Code duplicated, block: B:184:0x032e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x0330  */
    /* JADX WARN: Code duplicated, block: B:186:0x0333  */
    /* JADX WARN: Code duplicated, block: B:191:0x034b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0350  */
    /* JADX WARN: Code duplicated, block: B:196:0x0362  */
    /* JADX WARN: Code duplicated, block: B:198:0x0366  */
    /* JADX WARN: Code duplicated, block: B:199:0x036b  */
    /* JADX WARN: Code duplicated, block: B:202:0x0379  */
    /* JADX WARN: Code duplicated, block: B:203:0x037c  */
    /* JADX WARN: Code duplicated, block: B:206:0x0384  */
    /* JADX WARN: Code duplicated, block: B:209:0x0396  */
    /* JADX WARN: Code duplicated, block: B:210:0x0399  */
    /* JADX WARN: Code duplicated, block: B:213:0x03be  */
    /* JADX WARN: Code duplicated, block: B:215:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:220:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:223:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:225:0x0403  */
    /* JADX WARN: Code duplicated, block: B:226:0x0405  */
    /* JADX WARN: Code duplicated, block: B:232:0x0441  */
    /* JADX WARN: Code duplicated, block: B:235:0x0455  */
    /* JADX WARN: Code duplicated, block: B:236:0x0459  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:78:0x010b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0121  */
    /* JADX WARN: Code duplicated, block: B:83:0x0126  */
    /* JADX WARN: Code duplicated, block: B:84:0x012a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0134  */
    /* JADX WARN: Code duplicated, block: B:88:0x0137  */
    /* JADX WARN: Code duplicated, block: B:94:0x0142  */
    /* JADX WARN: Code duplicated, block: B:97:0x0159  */
    /* JADX WARN: Code duplicated, block: B:98:0x015b  */
    private final void fpOpArrange(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Panel panel;
        java.lang.String title;
        int i8;
        int i9;
        int iCoerceAtLeast;
        int iRoundToInt;
        int i10;
        int i11;
        int iCoerceAtLeast2;
        boolean z;
        int i12;
        boolean z2;
        int i13;
        java.lang.String str;
        boolean z3;
        boolean z4;
        float f;
        int iDp;
        int i14;
        int iMin;
        int i15;
        int iMin2;
        int iDp2;
        int i16;
        int iDp3;
        boolean z5;
        int i17;
        com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Panel panel2;
        java.lang.String open;
        java.lang.String str2;
        boolean z6;
        int i18;
        int i19;
        android.widget.Button button;
        java.lang.String sync;
        java.util.Iterator it;
        com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Panel panel3;
        java.lang.String connectHint;
        java.lang.String bluetoothHint;
        com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Panel panel4;
        float f2;
        int i20;
        int iDp4;
        int iFpTallOf;
        int iMin3;
        int iMax;
        int i21;
        android.widget.LinearLayout.LayoutParams layoutParams;
        android.widget.LinearLayout linearLayout;
        int i22;
        android.widget.LinearLayout.LayoutParams layoutParams2;
        int i23;
        int i24;
        float f3;
        boolean z7 = i2 < dp(SHORT);
        boolean z8 = i < dp(NARROW);
        int i25 = (i >= dp(720) || (i >= dp(SHORT_WIDE) && z7)) ? 1 : 0;
        boolean z9 = i25 == 0 || z7 || i < dp(EXPANDED);
        int iDp5 = dp((z8 || z7) ? 5 : 10);
        if (z7 || z8) {
            i3 = 14;
        } else {
            i3 = z9 ? 20 : 32;
        }
        int iDp6 = dp(i3);
        int i26 = iDp5 * 2;
        int iMin4 = java.lang.Math.min(i - i26, dp(i25 != 0 ? MAX_WIDTH : MAX_COLUMN));
        int iCoerceAtLeast3 = kotlin.ranges.RangesKt.coerceAtLeast(iMin4 - (iDp6 * 2), 1);
        if (z7 || z8) {
            i4 = 10;
        } else {
            i4 = z9 ? 16 : 34;
        }
        int iDp7 = dp(i4);
        if (!z7 && !z8) {
            if (z9) {
                i6 = 68;
            } else {
                i5 = 82;
            }
            int iDp8 = dp(i6);
            if (z8) {
                i7 = 24;
            } else {
                i7 = 30;
            }
            int iDp9 = dp(i7);
            this.wifi.setLayoutParams(new android.widget.LinearLayout.LayoutParams(iDp9, iDp9));
            android.widget.TextView textView = this.title;
            panel = this.copy;
            if (z8) {
                title = panel.getShortTitle();
            } else {
                title = panel.getTitle();
            }
            textView.setText(title);
            android.widget.TextView textView2 = this.title;
            int iDp10 = (iCoerceAtLeast3 - iDp9) - dp(68);
            if (z9) {
                i8 = 20;
            } else {
                i8 = 24;
            }
            com.shilapi.xcertplay.hotspot.HotspotAutoFillPanelKt.fpFitCaption(textView2, iDp10, sp(i8));
            this.header.getLayoutParams().height = iDp8;
            this.card.setPadding(iDp6, 0, iDp6, iDp6);
            if (!z7 || z8) {
                i9 = 10;
            } else {
                i9 = z9 ? 16 : 26;
            }
            int iDp11 = dp(i9);
            iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(((((i2 - i26) - iDp8) - dp(1)) - iDp6) - iDp11, 1);
            if (i25 != 0) {
                float f4 = iCoerceAtLeast3 - iDp7;
                if (z7) {
                    f3 = 0.51f;
                } else {
                    f3 = 0.48f;
                }
                iRoundToInt = kotlin.math.MathKt.roundToInt(f4 * f3);
            } else {
                iRoundToInt = iCoerceAtLeast3;
            }
            if (i25 != 0) {
                iCoerceAtLeast3 = (iCoerceAtLeast3 - iDp7) - iRoundToInt;
            }
            i10 = iCoerceAtLeast3;
            if (!z7 || z8) {
                i11 = 10;
            } else {
                i11 = 16;
            }
            int iDp12 = dp(i11);
            iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(iRoundToInt - (iDp12 * 2), 1);
            if (iCoerceAtLeast2 < dp(300)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i12 = 16;
            } else if (z9) {
                i12 = 18;
            } else {
                i12 = 20;
            }
            z2 = z;
            this.scan.setPadding(iDp12, dp(5), iDp12, dp(10));
            int i27 = (iCoerceAtLeast2 * 2) / 5;
            if (z2) {
                i13 = 84;
            } else {
                i13 = LINK;
            }
            int iMin5 = java.lang.Math.min(i27, dp(i13));
            this.link.getLayoutParams().width = iMin5;
            android.widget.Button button2 = this.link;
            java.lang.String address = this.copy.getAddress();
            if (z2) {
                str = null;
            } else {
                str = LINK_ICON;
            }
            int i28 = i12;
            z3 = z7;
            z4 = z8;
            setAction(button2, address, iMin5, 14, str);
            fpDimHeading(this.scanTitle, iCoerceAtLeast2 - iMin5, i28);
            android.widget.TextView textView3 = this.caption;
            if (z9) {
                f = 14.0f;
            } else {
                f = 15.0f;
            }
            textView3.setTextSize(f);
            iDp = dp(73) + fpTallOf(this.caption, iCoerceAtLeast2);
            if (i25 != 0) {
                i14 = WIDE_CODE;
            } else {
                i14 = COLUMN_CODE;
            }
            int iMin6 = java.lang.Math.min(iCoerceAtLeast2, dp(i14));
            iMin = java.lang.Math.min(iMin6, dp(192));
            if (i25 != 0) {
                i15 = iCoerceAtLeast;
            } else {
                i15 = ((iCoerceAtLeast - iDp7) - iDp) - iMin;
            }
            if (i25 == 0) {
                int i29 = i10 / 2;
                if (z4) {
                    i24 = TIGHT_BUTTON;
                } else {
                    i24 = COLUMN_BUTTON;
                }
                iMin2 = java.lang.Math.min(i29, dp(i24));
            } else {
                iMin2 = i10;
            }
            if (i25 == 0) {
                iDp2 = (i10 - iMin2) - dp(10);
            } else {
                iDp2 = i10;
            }
            if (z3) {
                i16 = 48;
            } else if (z9) {
                i16 = 52;
            } else {
                i16 = 56;
            }
            iDp3 = dp(i16);
            if (i25 != 0 || iMin2 < dp(LONG_BUTTON)) {
                z5 = true;
            } else {
                z5 = false;
            }
            i17 = 17;
            if (z4) {
                i17 = 14;
            } else if (z9) {
                i17 = 15;
            }
            android.widget.Button button3 = this.open;
            panel2 = this.copy;
            if (z5) {
                open = panel2.getShortOpen();
            } else {
                open = panel2.getOpen();
            }
            if (z4) {
                str2 = null;
            } else {
                str2 = OPEN_ICON;
            }
            z6 = z9;
            i18 = iDp2;
            i19 = i15;
            setAction(button3, open, iMin2, i17, str2);
            button = this.share;
            if (!button.isEnabled()) {
                sync = this.copy.getSyncing();
            } else if (z5) {
                sync = this.copy.getShortSync();
            } else {
                sync = this.copy.getSync();
            }
            setAction(button, sync, iMin2, i17, z4 ? null : BLUETOOTH_ICON);
            it = kotlin.collections.CollectionsKt.listOf(new android.widget.LinearLayout[]{this.connect, this.bluetooth}).iterator();
            while (it.hasNext()) {
                linearLayout = (android.widget.LinearLayout) it.next();
                linearLayout.setOrientation(i25);
                android.view.View childAt = linearLayout.getChildAt(0);
                kotlin.jvm.internal.Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
                android.widget.LinearLayout linearLayout2 = (android.widget.LinearLayout) childAt;
                java.util.Iterator it2 = it;
                linearLayout2.setLayoutParams(new android.widget.LinearLayout.LayoutParams(i18, -2));
                android.view.View childAt2 = linearLayout2.getChildAt(0);
                kotlin.jvm.internal.Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.LinearLayout");
                android.widget.LinearLayout linearLayout3 = (android.widget.LinearLayout) childAt2;
                if (!z4 || z3) {
                    i22 = 16;
                } else {
                    i22 = i28;
                }
                fpDimHeading(linearLayout3, i18, i22);
                android.view.View childAt3 = linearLayout.getChildAt(1);
                layoutParams2 = new android.widget.LinearLayout.LayoutParams(iMin2, iDp3);
                if (i25 == 0) {
                    layoutParams2.setMarginStart(dp(10));
                    if (linearLayout != this.bluetooth && this.status != null) {
                        layoutParams2.gravity = 48;
                    }
                } else {
                    if (z3) {
                        i23 = 5;
                    } else {
                        i23 = 16;
                    }
                    layoutParams2.topMargin = dp(i23);
                }
                childAt3.setLayoutParams(layoutParams2);
                it = it2;
            }
            android.widget.TextView textView4 = this.connectHint;
            panel3 = this.copy;
            if (z6) {
                connectHint = panel3.getBriefConnect();
            } else {
                connectHint = panel3.getConnectHint();
            }
            textView4.setText(connectHint);
            android.widget.TextView textView5 = this.syncHint;
            bluetoothHint = this.status;
            if (bluetoothHint == null) {
                panel4 = this.copy;
                if (z6) {
                    bluetoothHint = panel4.getBriefBluetooth();
                } else {
                    bluetoothHint = panel4.getBluetoothHint();
                }
            }
            textView5.setText(bluetoothHint);
            android.widget.TextView textView6 = this.connectHint;
            if (z6) {
                f2 = 14.0f;
            } else {
                f2 = 16.0f;
            }
            textView6.setTextSize(f2);
            this.syncHint.setTextSize(z6 ? 14.0f : 16.0f);
            this.connectHint.setVisibility(0);
            this.syncHint.setVisibility(0);
            if (z6) {
                i20 = 10;
            } else {
                i20 = 16;
            }
            iDp4 = dp(i20);
            android.view.View view = this.divider;
            android.widget.LinearLayout.LayoutParams layoutParams3 = new android.widget.LinearLayout.LayoutParams(-1, dp(1));
            layoutParams3.setMargins(0, iDp4, 0, iDp4);
            view.setLayoutParams(layoutParams3);
            iFpTallOf = fpTallOf(this.actions, i10);
            if (iFpTallOf > i19) {
                this.connectHint.setVisibility(8);
                if (this.status == null) {
                    this.syncHint.setVisibility(8);
                }
                iFpTallOf = fpTallOf(this.actions, i10);
            }
            iMin3 = java.lang.Math.min(kotlin.ranges.RangesKt.coerceAtLeast(i19, dp(48)), java.lang.Math.min(iFpTallOf, iCoerceAtLeast));
            if (i25 == 0) {
                iCoerceAtLeast = (iCoerceAtLeast - iDp7) - iMin3;
            }
            int iCoerceAtLeast4 = kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.min(iMin6, iCoerceAtLeast - iDp), 1);
            iMax = iCoerceAtLeast4 + iDp;
            if (i25 != 0) {
                iMax = java.lang.Math.max(iMax, iMin3);
            }
            if (i25 != 0) {
                i21 = iMax;
            } else {
                i21 = iMax + iDp7 + iMin3;
            }
            if (i25 != 0 && iMax > iFpTallOf) {
                int i30 = iDp4 + ((iMax - iFpTallOf) / 2);
                android.view.View view2 = this.divider;
                android.widget.LinearLayout.LayoutParams layoutParams4 = new android.widget.LinearLayout.LayoutParams(-1, dp(1));
                layoutParams4.setMargins(0, i30, 0, i30);
                view2.setLayoutParams(layoutParams4);
            }
            this.body.setOrientation(i25 ^ 1);
            android.widget.LinearLayout linearLayout4 = this.body;
            android.widget.LinearLayout.LayoutParams layoutParams5 = new android.widget.LinearLayout.LayoutParams(-1, i21);
            layoutParams5.topMargin = iDp11;
            linearLayout4.setLayoutParams(layoutParams5);
            android.widget.ScrollView scrollView = this.actionScroll;
            if (i25 != 0) {
                iMin3 = i21;
            }
            scrollView.setLayoutParams(new android.widget.LinearLayout.LayoutParams(i10, iMin3));
            android.widget.LinearLayout linearLayout5 = this.scan;
            layoutParams = new android.widget.LinearLayout.LayoutParams(iRoundToInt, iMax);
            if (i25 != 0) {
                layoutParams.setMarginStart(iDp7);
            } else {
                layoutParams.topMargin = iDp7;
            }
            linearLayout5.setLayoutParams(layoutParams);
            this.code.setLayoutParams(new android.widget.FrameLayout.LayoutParams(iCoerceAtLeast4, iCoerceAtLeast4, 17));
            this.codeBox.setPadding(0, 0, 0, dp(10));
            this.card.setLayoutParams(new android.widget.FrameLayout.LayoutParams(iMin4, -2, 17));
        }
        i5 = 58;
        i6 = i5;
        int iDp13 = dp(i6);
        if (z8) {
            i7 = 24;
        } else {
            i7 = 30;
        }
        int iDp14 = dp(i7);
        this.wifi.setLayoutParams(new android.widget.LinearLayout.LayoutParams(iDp14, iDp14));
        android.widget.TextView textView7 = this.title;
        panel = this.copy;
        if (z8) {
            title = panel.getShortTitle();
        } else {
            title = panel.getTitle();
        }
        textView7.setText(title);
        android.widget.TextView textView8 = this.title;
        int iDp15 = (iCoerceAtLeast3 - iDp14) - dp(68);
        if (z9) {
            i8 = 20;
        } else {
            i8 = 24;
        }
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanelKt.fpFitCaption(textView8, iDp15, sp(i8));
        this.header.getLayoutParams().height = iDp13;
        this.card.setPadding(iDp6, 0, iDp6, iDp6);
        if (z7) {
            i9 = 10;
        } else {
            i9 = 10;
        }
        int iDp16 = dp(i9);
        iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(((((i2 - i26) - iDp13) - dp(1)) - iDp6) - iDp16, 1);
        if (i25 != 0) {
            float f5 = iCoerceAtLeast3 - iDp7;
            if (z7) {
                f3 = 0.51f;
            } else {
                f3 = 0.48f;
            }
            iRoundToInt = kotlin.math.MathKt.roundToInt(f5 * f3);
        } else {
            iRoundToInt = iCoerceAtLeast3;
        }
        if (i25 != 0) {
            iCoerceAtLeast3 = (iCoerceAtLeast3 - iDp7) - iRoundToInt;
        }
        i10 = iCoerceAtLeast3;
        if (z7) {
            i11 = 10;
        } else {
            i11 = 10;
        }
        int iDp17 = dp(i11);
        iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(iRoundToInt - (iDp17 * 2), 1);
        if (iCoerceAtLeast2 < dp(300)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i12 = 16;
        } else if (z9) {
            i12 = 18;
        } else {
            i12 = 20;
        }
        z2 = z;
        this.scan.setPadding(iDp17, dp(5), iDp17, dp(10));
        int i210 = (iCoerceAtLeast2 * 2) / 5;
        if (z2) {
            i13 = 84;
        } else {
            i13 = LINK;
        }
        int iMin7 = java.lang.Math.min(i210, dp(i13));
        this.link.getLayoutParams().width = iMin7;
        android.widget.Button button4 = this.link;
        java.lang.String address2 = this.copy.getAddress();
        if (z2) {
            str = null;
        } else {
            str = LINK_ICON;
        }
        int i211 = i12;
        z3 = z7;
        z4 = z8;
        setAction(button4, address2, iMin7, 14, str);
        fpDimHeading(this.scanTitle, iCoerceAtLeast2 - iMin7, i211);
        android.widget.TextView textView9 = this.caption;
        if (z9) {
            f = 14.0f;
        } else {
            f = 15.0f;
        }
        textView9.setTextSize(f);
        iDp = dp(73) + fpTallOf(this.caption, iCoerceAtLeast2);
        if (i25 != 0) {
            i14 = WIDE_CODE;
        } else {
            i14 = COLUMN_CODE;
        }
        int iMin8 = java.lang.Math.min(iCoerceAtLeast2, dp(i14));
        iMin = java.lang.Math.min(iMin8, dp(192));
        if (i25 != 0) {
            i15 = iCoerceAtLeast;
        } else {
            i15 = ((iCoerceAtLeast - iDp7) - iDp) - iMin;
        }
        if (i25 == 0) {
            int i212 = i10 / 2;
            if (z4) {
                i24 = TIGHT_BUTTON;
            } else {
                i24 = COLUMN_BUTTON;
            }
            iMin2 = java.lang.Math.min(i212, dp(i24));
        } else {
            iMin2 = i10;
        }
        if (i25 == 0) {
            iDp2 = (i10 - iMin2) - dp(10);
        } else {
            iDp2 = i10;
        }
        if (z3) {
            i16 = 48;
        } else if (z9) {
            i16 = 52;
        } else {
            i16 = 56;
        }
        iDp3 = dp(i16);
        if (i25 != 0) {
            z5 = true;
        } else {
            z5 = true;
        }
        i17 = 17;
        if (z4) {
            i17 = 14;
        } else if (z9) {
            i17 = 15;
        }
        android.widget.Button button5 = this.open;
        panel2 = this.copy;
        if (z5) {
            open = panel2.getShortOpen();
        } else {
            open = panel2.getOpen();
        }
        if (z4) {
            str2 = null;
        } else {
            str2 = OPEN_ICON;
        }
        z6 = z9;
        i18 = iDp2;
        i19 = i15;
        setAction(button5, open, iMin2, i17, str2);
        button = this.share;
        if (!button.isEnabled()) {
            sync = this.copy.getSyncing();
        } else if (z5) {
            sync = this.copy.getShortSync();
        } else {
            sync = this.copy.getSync();
        }
        setAction(button, sync, iMin2, i17, z4 ? null : BLUETOOTH_ICON);
        it = kotlin.collections.CollectionsKt.listOf(new android.widget.LinearLayout[]{this.connect, this.bluetooth}).iterator();
        while (it.hasNext()) {
            linearLayout = (android.widget.LinearLayout) it.next();
            linearLayout.setOrientation(i25);
            android.view.View childAt4 = linearLayout.getChildAt(0);
            kotlin.jvm.internal.Intrinsics.checkNotNull(childAt4, "null cannot be cast to non-null type android.widget.LinearLayout");
            android.widget.LinearLayout linearLayout6 = (android.widget.LinearLayout) childAt4;
            java.util.Iterator it3 = it;
            linearLayout6.setLayoutParams(new android.widget.LinearLayout.LayoutParams(i18, -2));
            android.view.View childAt5 = linearLayout6.getChildAt(0);
            kotlin.jvm.internal.Intrinsics.checkNotNull(childAt5, "null cannot be cast to non-null type android.widget.LinearLayout");
            android.widget.LinearLayout linearLayout7 = (android.widget.LinearLayout) childAt5;
            if (z4) {
                i22 = 16;
            } else {
                i22 = 16;
            }
            fpDimHeading(linearLayout7, i18, i22);
            android.view.View childAt6 = linearLayout.getChildAt(1);
            layoutParams2 = new android.widget.LinearLayout.LayoutParams(iMin2, iDp3);
            if (i25 == 0) {
                layoutParams2.setMarginStart(dp(10));
                if (linearLayout != this.bluetooth) {
                }
            } else {
                if (z3) {
                    i23 = 5;
                } else {
                    i23 = 16;
                }
                layoutParams2.topMargin = dp(i23);
            }
            childAt6.setLayoutParams(layoutParams2);
            it = it3;
        }
        android.widget.TextView textView10 = this.connectHint;
        panel3 = this.copy;
        if (z6) {
            connectHint = panel3.getBriefConnect();
        } else {
            connectHint = panel3.getConnectHint();
        }
        textView10.setText(connectHint);
        android.widget.TextView textView11 = this.syncHint;
        bluetoothHint = this.status;
        if (bluetoothHint == null) {
            panel4 = this.copy;
            if (z6) {
                bluetoothHint = panel4.getBriefBluetooth();
            } else {
                bluetoothHint = panel4.getBluetoothHint();
            }
        }
        textView11.setText(bluetoothHint);
        android.widget.TextView textView12 = this.connectHint;
        if (z6) {
            f2 = 14.0f;
        } else {
            f2 = 16.0f;
        }
        textView12.setTextSize(f2);
        this.syncHint.setTextSize(z6 ? 14.0f : 16.0f);
        this.connectHint.setVisibility(0);
        this.syncHint.setVisibility(0);
        if (z6) {
            i20 = 10;
        } else {
            i20 = 16;
        }
        iDp4 = dp(i20);
        android.view.View view3 = this.divider;
        android.widget.LinearLayout.LayoutParams layoutParams6 = new android.widget.LinearLayout.LayoutParams(-1, dp(1));
        layoutParams6.setMargins(0, iDp4, 0, iDp4);
        view3.setLayoutParams(layoutParams6);
        iFpTallOf = fpTallOf(this.actions, i10);
        if (iFpTallOf > i19) {
            this.connectHint.setVisibility(8);
            if (this.status == null) {
                this.syncHint.setVisibility(8);
            }
            iFpTallOf = fpTallOf(this.actions, i10);
        }
        iMin3 = java.lang.Math.min(kotlin.ranges.RangesKt.coerceAtLeast(i19, dp(48)), java.lang.Math.min(iFpTallOf, iCoerceAtLeast));
        if (i25 == 0) {
            iCoerceAtLeast = (iCoerceAtLeast - iDp7) - iMin3;
        }
        int iCoerceAtLeast5 = kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.min(iMin8, iCoerceAtLeast - iDp), 1);
        iMax = iCoerceAtLeast5 + iDp;
        if (i25 != 0) {
            iMax = java.lang.Math.max(iMax, iMin3);
        }
        if (i25 != 0) {
            i21 = iMax;
        } else {
            i21 = iMax + iDp7 + iMin3;
        }
        if (i25 != 0) {
            int i31 = iDp4 + ((iMax - iFpTallOf) / 2);
            android.view.View view4 = this.divider;
            android.widget.LinearLayout.LayoutParams layoutParams7 = new android.widget.LinearLayout.LayoutParams(-1, dp(1));
            layoutParams7.setMargins(0, i31, 0, i31);
            view4.setLayoutParams(layoutParams7);
        }
        this.body.setOrientation(i25 ^ 1);
        android.widget.LinearLayout linearLayout8 = this.body;
        android.widget.LinearLayout.LayoutParams layoutParams8 = new android.widget.LinearLayout.LayoutParams(-1, i21);
        layoutParams8.topMargin = iDp16;
        linearLayout8.setLayoutParams(layoutParams8);
        android.widget.ScrollView scrollView2 = this.actionScroll;
        if (i25 != 0) {
            iMin3 = i21;
        }
        scrollView2.setLayoutParams(new android.widget.LinearLayout.LayoutParams(i10, iMin3));
        android.widget.LinearLayout linearLayout9 = this.scan;
        layoutParams = new android.widget.LinearLayout.LayoutParams(iRoundToInt, iMax);
        if (i25 != 0) {
            layoutParams.setMarginStart(iDp7);
        } else {
            layoutParams.topMargin = iDp7;
        }
        linearLayout9.setLayoutParams(layoutParams);
        this.code.setLayoutParams(new android.widget.FrameLayout.LayoutParams(iCoerceAtLeast5, iCoerceAtLeast5, 17));
        this.codeBox.setPadding(0, 0, 0, dp(10));
        this.card.setLayoutParams(new android.widget.FrameLayout.LayoutParams(iMin4, -2, 17));
    }

    /* JADX INFO: compiled from: HotspotAutoFillPanel.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020*X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020*X\u0086T¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillPanel$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_WIDTH", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_COLUMN", "EXPANDED", "WIDE", "NARROW", "SHORT_WIDE", "SHORT", "FULL_PAD", "NORMAL_PAD", "COMPACT_PAD", "FULL_GAP", "FULL_TOP", "NORMAL_GAP", "LABEL_GAP", "BADGE_PAD", "BADGE_RADIUS", "SMALL_GAP", "TOUCH", "FULL_HEADER", "COLUMN_HEADER", "LOW_HEADER", "FULL_BUTTON", "COLUMN_BUTTON", "TIGHT_BUTTON", "LONG_BUTTON", "LINK", "SHORT_LINK", "TIGHT_SCAN", "WIDE_CODE", "COLUMN_CODE", "MIN_CODE", "BAR_WIDTH", "BAR_HEIGHT", "WIFI_SIZE", "ICON_SIZE", "ACTION_ICON", "CROSS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "OPEN_ICON", "BLUETOOTH_ICON", "LINK_ICON", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
