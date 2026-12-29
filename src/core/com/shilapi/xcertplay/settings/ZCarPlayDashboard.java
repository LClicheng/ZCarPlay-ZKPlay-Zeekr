package com.shilapi.xcertplay.settings;

/* JADX INFO: compiled from: ZCarPlayDashboard.kt */
@kotlin.Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u009b\u00012\u00020\u0001:\u0010\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010D\u001a\u00020=2\u0006\u0010E\u001a\u00020F2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020@0?2\b\b\u0002\u0010H\u001a\u00020\u0007J\u008c\u0001\u0010I\u001a\u00020=2\u0006\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020F2\u0006\u0010P\u001a\u00020F2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020F2\u0006\u0010T\u001a\u00020R2\u0006\u0010U\u001a\u00020F2\u0006\u0010V\u001a\u00020R2\u0006\u0010W\u001a\u00020F2\b\b\u0002\u0010X\u001a\u00020F2\b\b\u0002\u0010Y\u001a\u00020R2\b\b\u0002\u0010Z\u001a\u00020FJ\u000e\u0010[\u001a\u00020=2\u0006\u0010\\\u001a\u00020FJ\u000e\u0010]\u001a\u00020=2\u0006\u0010\\\u001a\u00020FJ\u0016\u0010^\u001a\u00020=2\u0006\u0010_\u001a\u00020F2\u0006\u0010`\u001a\u00020FJ6\u0010a\u001a\u00020\u0001\"\u0004\b\u0000\u0010b2\u0012\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002Hb0?0?2\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u0002Hb\u0012\u0004\u0012\u00020f0eH\u0002J\u0018\u0010g\u001a\u00020\u00012\u0006\u0010h\u001a\u00020@2\u0006\u0010i\u001a\u00020\rH\u0002J\u0010\u0010j\u001a\u00020\u00012\u0006\u0010k\u001a\u00020lH\u0002J\u001a\u0010m\u001a\u00020\u00012\u0006\u0010E\u001a\u00020F2\b\b\u0002\u0010n\u001a\u00020FH\u0002J\u0018\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u00020r2\u0006\u0010i\u001a\u00020\rH\u0002J \u0010s\u001a\u00020\u00012\u0006\u0010t\u001a\u0002042\u0006\u0010u\u001a\u00020F2\u0006\u0010v\u001a\u00020fH\u0002J\u0018\u0010w\u001a\u0002012\u0006\u0010x\u001a\u00020F2\u0006\u0010y\u001a\u00020RH\u0002J \u0010z\u001a\u00020=2\u0006\u0010v\u001a\u0002012\u0006\u0010{\u001a\u00020F2\u0006\u0010y\u001a\u00020RH\u0002J\b\u0010|\u001a\u00020\u0001H\u0002J\u001c\u0010}\u001a\u00020f2\b\b\u0002\u0010~\u001a\u00020\r2\b\b\u0002\u0010\u007f\u001a\u00020\rH\u0002J\t\u0010\u0080\u0001\u001a\u00020fH\u0002J\t\u0010\u0081\u0001\u001a\u00020\u0001H\u0002J.\u0010\u0082\u0001\u001a\u00020\u001b2\u0006\u0010\\\u001a\u00020F2\u0007\u0010\u0083\u0001\u001a\u00020\r2\u0007\u0010\u0084\u0001\u001a\u00020\r2\t\b\u0002\u0010\u0085\u0001\u001a\u00020\u0007H\u0002J \u0010\u0086\u0001\u001a\u00020'2\u0006\u0010E\u001a\u00020F2\r\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020=0<H\u0002J \u0010\u0088\u0001\u001a\u00020'2\u0006\u0010E\u001a\u00020F2\r\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020=0<H\u0002J \u0010\u0089\u0001\u001a\u00020'2\u0006\u0010E\u001a\u00020F2\r\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020=0<H\u0002J\u001c\u0010\u008a\u0001\u001a\u0002042\u0006\u0010q\u001a\u00020r2\t\b\u0002\u0010\u0084\u0001\u001a\u00020\rH\u0002J\u0015\u0010\u008b\u0001\u001a\u00030\u008c\u00012\t\b\u0002\u0010\u008d\u0001\u001a\u00020\rH\u0002J\u0013\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0090\u0001\u001a\u00020\u0007H\u0002J\u0015\u0010\u0091\u0001\u001a\u00030\u008f\u00012\t\b\u0002\u0010\u0092\u0001\u001a\u00020\rH\u0002J\u0011\u0010\u0093\u0001\u001a\u00020\r2\u0006\u0010\\\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010 \u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\"\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010$\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u000e\u0010,\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010;\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020@0?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u009c\u0001"}, d2 = {"Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "palette", "Lcom/shilapi/xcertplay/DiPlayPalette;", "night", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "copy", "Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$Copy;", "actions", "Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$Actions;", "railWidthOverrideDp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Lcom/shilapi/xcertplay/DiPlayPalette;ZLcom/shilapi/xcertplay/settings/ZCarPlayDashboard$Copy;Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$Actions;Ljava/lang/Integer;)V", "contentWidthDp", "fontScale", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wide", "shortcutColumns", "largeScreen", "heroWidthDp", "deviceWidthDp", "showHeroArt", "stackDeviceActions", "heroTitleLabel", "Landroid/widget/TextView;", "getHeroTitleLabel", "()Landroid/widget/TextView;", "transportLabel", "getTransportLabel", "statusLabel", "getStatusLabel", "hintLabel", "getHintLabel", "problemLabel", "getProblemLabel", "connectButton", "Landroid/widget/Button;", "getConnectButton", "()Landroid/widget/Button;", "disconnectButton", "getDisconnectButton", "phoneLabel", "deviceTransport", "navigationHeadline", "navigationDetail", "heroPhasePill", "Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$PillViews;", "heroMetaStateValue", "heroTransportIcon", "Landroid/widget/ImageView;", "bluetoothPill", "linkPill", "sessionPill", "connectedDevicePill", "linkRowIcon", "readinessSummaryView", "extensionsAction", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shownVehicleFigures", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$VehicleFigure;", "shownVehicleLive", "vehicleSection", "audioCapabilityView", "updateVehicle", "title", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "figures", "live", "updateSessionState", "running", "active", "hasError", "phoneChosen", "wireless", "phaseText", "bluetoothText", "bluetoothTone", "Lcom/shilapi/xcertplay/settings/ZCarPlayChrome$PillTone;", "linkText", "linkTone", "sessionText", "sessionTone", "summaryHint", "connectedDeviceText", "connectedDeviceTone", "heroTitle", "updateAudio", "value", "updateNavigation", "updateDevice", "phone", "transport", "buildUnifiedTray", "T", "rows", "buildCell", "Lkotlin/Function1;", "Landroid/view/View;", "vehicleCell", "figure", "index", "shortcutCell", "item", "Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$Shortcut;", "sectionHeader", "badge", "iconBadge", "Landroid/widget/FrameLayout;", "kind", "Lcom/shilapi/xcertplay/settings/ZCarPlaySymbol$Kind;", "readinessRow", "icon", "labelText", "pill", "statusPill", "initialText", "tone", "applyPill", "textValue", "recessedSurface", "hairline", "horizontalInsetDp", "topMarginDp", "verticalHairline", "horizontal", "text", "size", "color", "bold", "heroPrimaryAction", "click", "heroSecondaryAction", "devicePillAction", "symbol", "focusRing", "Landroid/graphics/drawable/StateListDrawable;", "radiusDp", "heroActionParams", "Landroid/widget/LinearLayout$LayoutParams;", "first", "params", "top", "dp", "Copy", "Actions", "Shortcut", "PillViews", "VehicleFigure", "EqualHeightPairRow", "HeroActionsRow", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZCarPlayDashboard extends android.widget.LinearLayout {

    @java.lang.Deprecated
    public static final int ACTION_INSET_DP = 20;

    @java.lang.Deprecated
    public static final int ACTION_VERTICAL_INSET_DP = 10;

    @java.lang.Deprecated
    public static final int BADGE_DP = 32;

    @java.lang.Deprecated
    public static final int BADGE_ICON_DP = 17;

    @java.lang.Deprecated
    public static final int BODY_SP = 16;

    @java.lang.Deprecated
    public static final int CAPTION_SP = 13;

    @java.lang.Deprecated
    public static final int COMPACT_ACTION_INSET_DP = 14;
    private static final com.shilapi.xcertplay.settings.ZCarPlayDashboard.Companion Companion = new com.shilapi.xcertplay.settings.ZCarPlayDashboard.Companion(null);

    @java.lang.Deprecated
    public static final int DEVICE_BTN_HEIGHT_DP = 44;

    @java.lang.Deprecated
    public static final int DEVICE_BTN_RADIUS_DP = 12;

    @java.lang.Deprecated
    public static final int DEVICE_BTN_SP = 13;

    @java.lang.Deprecated
    public static final int DEVICE_NAME_SP = 17;

    @java.lang.Deprecated
    public static final int DEVICE_TWO_BTN_MIN_WIDTH_DP = 230;

    @java.lang.Deprecated
    public static final int EYEBROW_SP = 11;

    @java.lang.Deprecated
    public static final int FOCUS_RING_DP = 3;

    @java.lang.Deprecated
    public static final int FOOTER_SP = 12;

    @java.lang.Deprecated
    public static final int HERO_ACTION_GAP_DP = 16;

    @java.lang.Deprecated
    public static final int HERO_ACTION_MIN_WIDTH_DP = 156;

    @java.lang.Deprecated
    public static final int HERO_ACTION_SP = 15;

    @java.lang.Deprecated
    public static final int HERO_ART_MIN_WIDTH_DP = 500;

    @java.lang.Deprecated
    public static final int HERO_COPY_TOP_DP = 14;

    @java.lang.Deprecated
    public static final int HERO_SP = 30;

    @java.lang.Deprecated
    public static final float HERO_WEIGHT = 1.62f;

    @java.lang.Deprecated
    public static final int LINE_GAP_DP = 3;

    @java.lang.Deprecated
    public static final int PILL_SP = 11;

    @java.lang.Deprecated
    public static final int SECTION_SP = 18;

    @java.lang.Deprecated
    public static final int SECTION_TOP_GAP_DP = 18;

    @java.lang.Deprecated
    public static final int SMALL_SP = 14;

    @java.lang.Deprecated
    public static final int TITLE_COMPACT_SP = 22;

    @java.lang.Deprecated
    public static final int TITLE_WIDE_SP = 26;

    @java.lang.Deprecated
    public static final int TRAY_VALUE_SP = 17;

    @java.lang.Deprecated
    public static final int VEHICLE_HINT_SP = 11;

    @java.lang.Deprecated
    public static final int VEHICLE_MULTI_VALUE_SP = 15;

    @java.lang.Deprecated
    public static final int VEHICLE_VALUE_SP = 19;
    private android.widget.TextView audioCapabilityView;
    private final com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews bluetoothPill;
    private final android.widget.Button connectButton;
    private final com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews connectedDevicePill;
    private final int contentWidthDp;
    private final com.shilapi.xcertplay.settings.ZCarPlayDashboard.Copy copy;
    private final android.widget.TextView deviceTransport;
    private final int deviceWidthDp;
    private final android.widget.Button disconnectButton;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> extensionsAction;
    private final float fontScale;
    private final android.widget.TextView heroMetaStateValue;
    private final com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews heroPhasePill;
    private final android.widget.TextView heroTitleLabel;
    private final android.widget.ImageView heroTransportIcon;
    private final int heroWidthDp;
    private final android.widget.TextView hintLabel;
    private final boolean largeScreen;
    private final com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews linkPill;
    private final android.widget.ImageView linkRowIcon;
    private final android.widget.TextView navigationDetail;
    private final android.widget.TextView navigationHeadline;
    private final boolean night;
    private final com.shilapi.xcertplay.DiPlayPalette palette;
    private final android.widget.TextView phoneLabel;
    private final android.widget.TextView problemLabel;
    private final android.widget.TextView readinessSummaryView;
    private final com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews sessionPill;
    private final int shortcutColumns;
    private final boolean showHeroArt;
    private java.util.List<com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure> shownVehicleFigures;
    private boolean shownVehicleLive;
    private final boolean stackDeviceActions;
    private final android.widget.TextView statusLabel;
    private final android.widget.TextView transportLabel;
    private final android.widget.LinearLayout vehicleSection;
    private final boolean wide;

    /* JADX INFO: compiled from: ZCarPlayDashboard.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.values().length];
            try {
                iArr[com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.BATTERY.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.THERMOMETER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.TIRE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.ODOMETER.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ ZCarPlayDashboard(android.content.Context context, com.shilapi.xcertplay.DiPlayPalette diPlayPalette, boolean z, com.shilapi.xcertplay.settings.ZCarPlayDashboard.Copy copy, com.shilapi.xcertplay.settings.ZCarPlayDashboard.Actions actions, java.lang.Integer num, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, diPlayPalette, z, copy, actions, (i & 32) != 0 ? null : num);
    }

    /* JADX INFO: compiled from: ZCarPlayDashboard.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\by\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bå\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0003¢\u0006\u0004\b*\u0010+J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u0003HÆ\u0003J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\u008f\u0003\u0010{\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u0003HÆ\u0001J\u0013\u0010|\u001a\u00020}2\b\u0010~\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u007f\u001a\u00030\u0080\u0001HÖ\u0001J\n\u0010\u0081\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010-R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010-R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010-R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010-R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010-R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010-R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010-R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010-R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010-R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010-R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010-R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010-R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010-R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010-R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010-R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010-R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010-R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010-R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010-R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010-R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010-R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010-R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010-R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010-R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010-R\u0011\u0010&\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010-R\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010-R\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010-R\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010-¨\u0006\u0082\u0001"}, d2 = {"Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$Copy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "welcome", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "subtitle", "transport", "ready", "connect", "hint", "device", "phone", "choose", "usb", "disconnect", "quick", "display", "videoPreference", "audio", "audioSummary", "connection", "diagnostics", "diagnosticsSummary", "version", "navigation", "navigationValue", "status", "audioCapability", "receiverBadge", "vehicleLiveBadge", "readinessTitle", "bluetoothLabel", "linkLabel", "sessionLabel", "connectedDeviceLabel", "stateReadyLabel", "stateConnectedLabel", "stateConnectingLabel", "stateWaitingLabel", "stateAttentionLabel", "stateDisconnectedLabel", "connectionModeCaption", "sessionStateCaption", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getWelcome", "()Ljava/lang/String;", "getSubtitle", "getTransport", "getReady", "getConnect", "getHint", "getDevice", "getPhone", "getChoose", "getUsb", "getDisconnect", "getQuick", "getDisplay", "getVideoPreference", "getAudio", "getAudioSummary", "getConnection", "getDiagnostics", "getDiagnosticsSummary", "getVersion", "getNavigation", "getNavigationValue", "getStatus", "getAudioCapability", "getReceiverBadge", "getVehicleLiveBadge", "getReadinessTitle", "getBluetoothLabel", "getLinkLabel", "getSessionLabel", "getConnectedDeviceLabel", "getStateReadyLabel", "getStateConnectedLabel", "getStateConnectingLabel", "getStateWaitingLabel", "getStateAttentionLabel", "getStateDisconnectedLabel", "getConnectionModeCaption", "getSessionStateCaption", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Copy {
        private final java.lang.String audio;
        private final java.lang.String audioCapability;
        private final java.lang.String audioSummary;
        private final java.lang.String bluetoothLabel;
        private final java.lang.String choose;
        private final java.lang.String connect;
        private final java.lang.String connectedDeviceLabel;
        private final java.lang.String connection;
        private final java.lang.String connectionModeCaption;
        private final java.lang.String device;
        private final java.lang.String diagnostics;
        private final java.lang.String diagnosticsSummary;
        private final java.lang.String disconnect;
        private final java.lang.String display;
        private final java.lang.String hint;
        private final java.lang.String linkLabel;
        private final java.lang.String navigation;
        private final java.lang.String navigationValue;
        private final java.lang.String phone;
        private final java.lang.String quick;
        private final java.lang.String readinessTitle;
        private final java.lang.String ready;
        private final java.lang.String receiverBadge;
        private final java.lang.String sessionLabel;
        private final java.lang.String sessionStateCaption;
        private final java.lang.String stateAttentionLabel;
        private final java.lang.String stateConnectedLabel;
        private final java.lang.String stateConnectingLabel;
        private final java.lang.String stateDisconnectedLabel;
        private final java.lang.String stateReadyLabel;
        private final java.lang.String stateWaitingLabel;
        private final java.lang.String status;
        private final java.lang.String subtitle;
        private final java.lang.String transport;
        private final java.lang.String usb;
        private final java.lang.String vehicleLiveBadge;
        private final java.lang.String version;
        private final java.lang.String videoPreference;
        private final java.lang.String welcome;

        public static /* synthetic */ com.shilapi.xcertplay.settings.ZCarPlayDashboard.Copy copy$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard.Copy copy, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, java.lang.String str9, java.lang.String str10, java.lang.String str11, java.lang.String str12, java.lang.String str13, java.lang.String str14, java.lang.String str15, java.lang.String str16, java.lang.String str17, java.lang.String str18, java.lang.String str19, java.lang.String str20, java.lang.String str21, java.lang.String str22, java.lang.String str23, java.lang.String str24, java.lang.String str25, java.lang.String str26, java.lang.String str27, java.lang.String str28, java.lang.String str29, java.lang.String str30, java.lang.String str31, java.lang.String str32, java.lang.String str33, java.lang.String str34, java.lang.String str35, java.lang.String str36, java.lang.String str37, java.lang.String str38, java.lang.String str39, int i, int i2, java.lang.Object obj) {
            java.lang.String str40;
            java.lang.String str41;
            java.lang.String str42 = (i & 1) != 0 ? copy.welcome : str;
            java.lang.String str43 = (i & 2) != 0 ? copy.subtitle : str2;
            java.lang.String str44 = (i & 4) != 0 ? copy.transport : str3;
            java.lang.String str45 = (i & 8) != 0 ? copy.ready : str4;
            java.lang.String str46 = (i & 16) != 0 ? copy.connect : str5;
            java.lang.String str47 = (i & 32) != 0 ? copy.hint : str6;
            java.lang.String str48 = (i & 64) != 0 ? copy.device : str7;
            java.lang.String str49 = (i & 128) != 0 ? copy.phone : str8;
            java.lang.String str50 = (i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? copy.choose : str9;
            java.lang.String str51 = (i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? copy.usb : str10;
            java.lang.String str52 = (i & 1024) != 0 ? copy.disconnect : str11;
            java.lang.String str53 = (i & 2048) != 0 ? copy.quick : str12;
            java.lang.String str54 = (i & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? copy.display : str13;
            java.lang.String str55 = (i & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? copy.videoPreference : str14;
            java.lang.String str56 = str42;
            java.lang.String str57 = (i & 16384) != 0 ? copy.audio : str15;
            java.lang.String str58 = (i & 32768) != 0 ? copy.audioSummary : str16;
            java.lang.String str59 = (i & 65536) != 0 ? copy.connection : str17;
            java.lang.String str60 = (i & 131072) != 0 ? copy.diagnostics : str18;
            java.lang.String str61 = (i & 262144) != 0 ? copy.diagnosticsSummary : str19;
            java.lang.String str62 = (i & 524288) != 0 ? copy.version : str20;
            java.lang.String str63 = (i & 1048576) != 0 ? copy.navigation : str21;
            java.lang.String str64 = (i & com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.DEFAULT_MAXIMUM_ARTWORK_BYTES) != 0 ? copy.navigationValue : str22;
            java.lang.String str65 = (i & 4194304) != 0 ? copy.status : str23;
            java.lang.String str66 = (i & 8388608) != 0 ? copy.audioCapability : str24;
            java.lang.String str67 = (i & com.shilapi.xcertplay.adb.AdbPacket.VERSION) != 0 ? copy.receiverBadge : str25;
            java.lang.String str68 = (i & 33554432) != 0 ? copy.vehicleLiveBadge : str26;
            java.lang.String str69 = (i & 67108864) != 0 ? copy.readinessTitle : str27;
            java.lang.String str70 = (i & 134217728) != 0 ? copy.bluetoothLabel : str28;
            java.lang.String str71 = (i & 268435456) != 0 ? copy.linkLabel : str29;
            java.lang.String str72 = (i & 536870912) != 0 ? copy.sessionLabel : str30;
            java.lang.String str73 = (i & 1073741824) != 0 ? copy.connectedDeviceLabel : str31;
            java.lang.String str74 = (i & Integer.MIN_VALUE) != 0 ? copy.stateReadyLabel : str32;
            java.lang.String str75 = (i2 & 1) != 0 ? copy.stateConnectedLabel : str33;
            java.lang.String str76 = (i2 & 2) != 0 ? copy.stateConnectingLabel : str34;
            java.lang.String str77 = (i2 & 4) != 0 ? copy.stateWaitingLabel : str35;
            java.lang.String str78 = (i2 & 8) != 0 ? copy.stateAttentionLabel : str36;
            java.lang.String str79 = (i2 & 16) != 0 ? copy.stateDisconnectedLabel : str37;
            java.lang.String str80 = (i2 & 32) != 0 ? copy.connectionModeCaption : str38;
            if ((i2 & 64) != 0) {
                str41 = str80;
                str40 = copy.sessionStateCaption;
            } else {
                str40 = str39;
                str41 = str80;
            }
            return copy.copy(str56, str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str57, str58, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, str71, str72, str73, str74, str75, str76, str77, str78, str79, str41, str40);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getWelcome() {
            return this.welcome;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final java.lang.String getUsb() {
            return this.usb;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final java.lang.String getDisconnect() {
            return this.disconnect;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final java.lang.String getQuick() {
            return this.quick;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final java.lang.String getDisplay() {
            return this.display;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final java.lang.String getVideoPreference() {
            return this.videoPreference;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final java.lang.String getAudio() {
            return this.audio;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final java.lang.String getAudioSummary() {
            return this.audioSummary;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final java.lang.String getConnection() {
            return this.connection;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final java.lang.String getDiagnostics() {
            return this.diagnostics;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final java.lang.String getDiagnosticsSummary() {
            return this.diagnosticsSummary;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final java.lang.String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final java.lang.String getNavigation() {
            return this.navigation;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final java.lang.String getNavigationValue() {
            return this.navigationValue;
        }

        /* JADX INFO: renamed from: component23, reason: from getter */
        public final java.lang.String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component24, reason: from getter */
        public final java.lang.String getAudioCapability() {
            return this.audioCapability;
        }

        /* JADX INFO: renamed from: component25, reason: from getter */
        public final java.lang.String getReceiverBadge() {
            return this.receiverBadge;
        }

        /* JADX INFO: renamed from: component26, reason: from getter */
        public final java.lang.String getVehicleLiveBadge() {
            return this.vehicleLiveBadge;
        }

        /* JADX INFO: renamed from: component27, reason: from getter */
        public final java.lang.String getReadinessTitle() {
            return this.readinessTitle;
        }

        /* JADX INFO: renamed from: component28, reason: from getter */
        public final java.lang.String getBluetoothLabel() {
            return this.bluetoothLabel;
        }

        /* JADX INFO: renamed from: component29, reason: from getter */
        public final java.lang.String getLinkLabel() {
            return this.linkLabel;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getTransport() {
            return this.transport;
        }

        /* JADX INFO: renamed from: component30, reason: from getter */
        public final java.lang.String getSessionLabel() {
            return this.sessionLabel;
        }

        /* JADX INFO: renamed from: component31, reason: from getter */
        public final java.lang.String getConnectedDeviceLabel() {
            return this.connectedDeviceLabel;
        }

        /* JADX INFO: renamed from: component32, reason: from getter */
        public final java.lang.String getStateReadyLabel() {
            return this.stateReadyLabel;
        }

        /* JADX INFO: renamed from: component33, reason: from getter */
        public final java.lang.String getStateConnectedLabel() {
            return this.stateConnectedLabel;
        }

        /* JADX INFO: renamed from: component34, reason: from getter */
        public final java.lang.String getStateConnectingLabel() {
            return this.stateConnectingLabel;
        }

        /* JADX INFO: renamed from: component35, reason: from getter */
        public final java.lang.String getStateWaitingLabel() {
            return this.stateWaitingLabel;
        }

        /* JADX INFO: renamed from: component36, reason: from getter */
        public final java.lang.String getStateAttentionLabel() {
            return this.stateAttentionLabel;
        }

        /* JADX INFO: renamed from: component37, reason: from getter */
        public final java.lang.String getStateDisconnectedLabel() {
            return this.stateDisconnectedLabel;
        }

        /* JADX INFO: renamed from: component38, reason: from getter */
        public final java.lang.String getConnectionModeCaption() {
            return this.connectionModeCaption;
        }

        /* JADX INFO: renamed from: component39, reason: from getter */
        public final java.lang.String getSessionStateCaption() {
            return this.sessionStateCaption;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.String getReady() {
            return this.ready;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.String getConnect() {
            return this.connect;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.String getHint() {
            return this.hint;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final java.lang.String getDevice() {
            return this.device;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final java.lang.String getPhone() {
            return this.phone;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final java.lang.String getChoose() {
            return this.choose;
        }

        public final com.shilapi.xcertplay.settings.ZCarPlayDashboard.Copy copy(java.lang.String welcome, java.lang.String subtitle, java.lang.String transport, java.lang.String ready, java.lang.String connect, java.lang.String hint, java.lang.String device, java.lang.String phone, java.lang.String choose, java.lang.String usb, java.lang.String disconnect, java.lang.String quick, java.lang.String display, java.lang.String videoPreference, java.lang.String audio, java.lang.String audioSummary, java.lang.String connection, java.lang.String diagnostics, java.lang.String diagnosticsSummary, java.lang.String version, java.lang.String navigation, java.lang.String navigationValue, java.lang.String status, java.lang.String audioCapability, java.lang.String receiverBadge, java.lang.String vehicleLiveBadge, java.lang.String readinessTitle, java.lang.String bluetoothLabel, java.lang.String linkLabel, java.lang.String sessionLabel, java.lang.String connectedDeviceLabel, java.lang.String stateReadyLabel, java.lang.String stateConnectedLabel, java.lang.String stateConnectingLabel, java.lang.String stateWaitingLabel, java.lang.String stateAttentionLabel, java.lang.String stateDisconnectedLabel, java.lang.String connectionModeCaption, java.lang.String sessionStateCaption) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(welcome, "welcome");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transport, "transport");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ready, "ready");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connect, "connect");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hint, "hint");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(phone, "phone");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(choose, "choose");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usb, "usb");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(disconnect, "disconnect");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(quick, "quick");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display, "display");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(videoPreference, "videoPreference");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audio, "audio");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioSummary, "audioSummary");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connection, "connection");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diagnosticsSummary, "diagnosticsSummary");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(navigation, "navigation");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(navigationValue, "navigationValue");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(status, "status");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioCapability, "audioCapability");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(receiverBadge, "receiverBadge");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(vehicleLiveBadge, "vehicleLiveBadge");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(readinessTitle, "readinessTitle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bluetoothLabel, "bluetoothLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(linkLabel, "linkLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionLabel, "sessionLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectedDeviceLabel, "connectedDeviceLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stateReadyLabel, "stateReadyLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stateConnectedLabel, "stateConnectedLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stateConnectingLabel, "stateConnectingLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stateWaitingLabel, "stateWaitingLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stateAttentionLabel, "stateAttentionLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stateDisconnectedLabel, "stateDisconnectedLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectionModeCaption, "connectionModeCaption");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionStateCaption, "sessionStateCaption");
            return new com.shilapi.xcertplay.settings.ZCarPlayDashboard.Copy(welcome, subtitle, transport, ready, connect, hint, device, phone, choose, usb, disconnect, quick, display, videoPreference, audio, audioSummary, connection, diagnostics, diagnosticsSummary, version, navigation, navigationValue, status, audioCapability, receiverBadge, vehicleLiveBadge, readinessTitle, bluetoothLabel, linkLabel, sessionLabel, connectedDeviceLabel, stateReadyLabel, stateConnectedLabel, stateConnectingLabel, stateWaitingLabel, stateAttentionLabel, stateDisconnectedLabel, connectionModeCaption, sessionStateCaption);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.settings.ZCarPlayDashboard.Copy)) {
                return false;
            }
            com.shilapi.xcertplay.settings.ZCarPlayDashboard.Copy copy = (com.shilapi.xcertplay.settings.ZCarPlayDashboard.Copy) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.welcome, copy.welcome) && kotlin.jvm.internal.Intrinsics.areEqual(this.subtitle, copy.subtitle) && kotlin.jvm.internal.Intrinsics.areEqual(this.transport, copy.transport) && kotlin.jvm.internal.Intrinsics.areEqual(this.ready, copy.ready) && kotlin.jvm.internal.Intrinsics.areEqual(this.connect, copy.connect) && kotlin.jvm.internal.Intrinsics.areEqual(this.hint, copy.hint) && kotlin.jvm.internal.Intrinsics.areEqual(this.device, copy.device) && kotlin.jvm.internal.Intrinsics.areEqual(this.phone, copy.phone) && kotlin.jvm.internal.Intrinsics.areEqual(this.choose, copy.choose) && kotlin.jvm.internal.Intrinsics.areEqual(this.usb, copy.usb) && kotlin.jvm.internal.Intrinsics.areEqual(this.disconnect, copy.disconnect) && kotlin.jvm.internal.Intrinsics.areEqual(this.quick, copy.quick) && kotlin.jvm.internal.Intrinsics.areEqual(this.display, copy.display) && kotlin.jvm.internal.Intrinsics.areEqual(this.videoPreference, copy.videoPreference) && kotlin.jvm.internal.Intrinsics.areEqual(this.audio, copy.audio) && kotlin.jvm.internal.Intrinsics.areEqual(this.audioSummary, copy.audioSummary) && kotlin.jvm.internal.Intrinsics.areEqual(this.connection, copy.connection) && kotlin.jvm.internal.Intrinsics.areEqual(this.diagnostics, copy.diagnostics) && kotlin.jvm.internal.Intrinsics.areEqual(this.diagnosticsSummary, copy.diagnosticsSummary) && kotlin.jvm.internal.Intrinsics.areEqual(this.version, copy.version) && kotlin.jvm.internal.Intrinsics.areEqual(this.navigation, copy.navigation) && kotlin.jvm.internal.Intrinsics.areEqual(this.navigationValue, copy.navigationValue) && kotlin.jvm.internal.Intrinsics.areEqual(this.status, copy.status) && kotlin.jvm.internal.Intrinsics.areEqual(this.audioCapability, copy.audioCapability) && kotlin.jvm.internal.Intrinsics.areEqual(this.receiverBadge, copy.receiverBadge) && kotlin.jvm.internal.Intrinsics.areEqual(this.vehicleLiveBadge, copy.vehicleLiveBadge) && kotlin.jvm.internal.Intrinsics.areEqual(this.readinessTitle, copy.readinessTitle) && kotlin.jvm.internal.Intrinsics.areEqual(this.bluetoothLabel, copy.bluetoothLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.linkLabel, copy.linkLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.sessionLabel, copy.sessionLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.connectedDeviceLabel, copy.connectedDeviceLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.stateReadyLabel, copy.stateReadyLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.stateConnectedLabel, copy.stateConnectedLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.stateConnectingLabel, copy.stateConnectingLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.stateWaitingLabel, copy.stateWaitingLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.stateAttentionLabel, copy.stateAttentionLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.stateDisconnectedLabel, copy.stateDisconnectedLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.connectionModeCaption, copy.connectionModeCaption) && kotlin.jvm.internal.Intrinsics.areEqual(this.sessionStateCaption, copy.sessionStateCaption);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.welcome.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.transport.hashCode()) * 31) + this.ready.hashCode()) * 31) + this.connect.hashCode()) * 31) + this.hint.hashCode()) * 31) + this.device.hashCode()) * 31) + this.phone.hashCode()) * 31) + this.choose.hashCode()) * 31) + this.usb.hashCode()) * 31) + this.disconnect.hashCode()) * 31) + this.quick.hashCode()) * 31) + this.display.hashCode()) * 31) + this.videoPreference.hashCode()) * 31) + this.audio.hashCode()) * 31) + this.audioSummary.hashCode()) * 31) + this.connection.hashCode()) * 31) + this.diagnostics.hashCode()) * 31) + this.diagnosticsSummary.hashCode()) * 31) + this.version.hashCode()) * 31) + this.navigation.hashCode()) * 31) + this.navigationValue.hashCode()) * 31) + this.status.hashCode()) * 31) + this.audioCapability.hashCode()) * 31) + this.receiverBadge.hashCode()) * 31) + this.vehicleLiveBadge.hashCode()) * 31) + this.readinessTitle.hashCode()) * 31) + this.bluetoothLabel.hashCode()) * 31) + this.linkLabel.hashCode()) * 31) + this.sessionLabel.hashCode()) * 31) + this.connectedDeviceLabel.hashCode()) * 31) + this.stateReadyLabel.hashCode()) * 31) + this.stateConnectedLabel.hashCode()) * 31) + this.stateConnectingLabel.hashCode()) * 31) + this.stateWaitingLabel.hashCode()) * 31) + this.stateAttentionLabel.hashCode()) * 31) + this.stateDisconnectedLabel.hashCode()) * 31) + this.connectionModeCaption.hashCode()) * 31) + this.sessionStateCaption.hashCode();
        }

        public java.lang.String toString() {
            return "Copy(welcome=" + this.welcome + ", subtitle=" + this.subtitle + ", transport=" + this.transport + ", ready=" + this.ready + ", connect=" + this.connect + ", hint=" + this.hint + ", device=" + this.device + ", phone=" + this.phone + ", choose=" + this.choose + ", usb=" + this.usb + ", disconnect=" + this.disconnect + ", quick=" + this.quick + ", display=" + this.display + ", videoPreference=" + this.videoPreference + ", audio=" + this.audio + ", audioSummary=" + this.audioSummary + ", connection=" + this.connection + ", diagnostics=" + this.diagnostics + ", diagnosticsSummary=" + this.diagnosticsSummary + ", version=" + this.version + ", navigation=" + this.navigation + ", navigationValue=" + this.navigationValue + ", status=" + this.status + ", audioCapability=" + this.audioCapability + ", receiverBadge=" + this.receiverBadge + ", vehicleLiveBadge=" + this.vehicleLiveBadge + ", readinessTitle=" + this.readinessTitle + ", bluetoothLabel=" + this.bluetoothLabel + ", linkLabel=" + this.linkLabel + ", sessionLabel=" + this.sessionLabel + ", connectedDeviceLabel=" + this.connectedDeviceLabel + ", stateReadyLabel=" + this.stateReadyLabel + ", stateConnectedLabel=" + this.stateConnectedLabel + ", stateConnectingLabel=" + this.stateConnectingLabel + ", stateWaitingLabel=" + this.stateWaitingLabel + ", stateAttentionLabel=" + this.stateAttentionLabel + ", stateDisconnectedLabel=" + this.stateDisconnectedLabel + ", connectionModeCaption=" + this.connectionModeCaption + ", sessionStateCaption=" + this.sessionStateCaption + ")";
        }

        public Copy(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, java.lang.String str9, java.lang.String str10, java.lang.String str11, java.lang.String str12, java.lang.String str13, java.lang.String str14, java.lang.String str15, java.lang.String str16, java.lang.String str17, java.lang.String str18, java.lang.String str19, java.lang.String str20, java.lang.String str21, java.lang.String str22, java.lang.String str23, java.lang.String str24, java.lang.String str25, java.lang.String str26, java.lang.String str27, java.lang.String str28, java.lang.String str29, java.lang.String str30, java.lang.String str31, java.lang.String str32, java.lang.String str33, java.lang.String str34, java.lang.String str35, java.lang.String str36, java.lang.String str37, java.lang.String str38, java.lang.String str39) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "welcome");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "subtitle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "transport");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "ready");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "connect");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "hint");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str7, "device");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str8, "phone");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str9, "choose");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str10, "usb");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str11, "disconnect");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str12, "quick");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str13, "display");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str14, "videoPreference");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str15, "audio");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str16, "audioSummary");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str17, "connection");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str18, "diagnostics");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str19, "diagnosticsSummary");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str20, "version");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str21, "navigation");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str22, "navigationValue");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str23, "status");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str24, "audioCapability");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str25, "receiverBadge");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str26, "vehicleLiveBadge");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str27, "readinessTitle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str28, "bluetoothLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str29, "linkLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str30, "sessionLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str31, "connectedDeviceLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str32, "stateReadyLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str33, "stateConnectedLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str34, "stateConnectingLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str35, "stateWaitingLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str36, "stateAttentionLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str37, "stateDisconnectedLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str38, "connectionModeCaption");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str39, "sessionStateCaption");
            this.welcome = str;
            this.subtitle = str2;
            this.transport = str3;
            this.ready = str4;
            this.connect = str5;
            this.hint = str6;
            this.device = str7;
            this.phone = str8;
            this.choose = str9;
            this.usb = str10;
            this.disconnect = str11;
            this.quick = str12;
            this.display = str13;
            this.videoPreference = str14;
            this.audio = str15;
            this.audioSummary = str16;
            this.connection = str17;
            this.diagnostics = str18;
            this.diagnosticsSummary = str19;
            this.version = str20;
            this.navigation = str21;
            this.navigationValue = str22;
            this.status = str23;
            this.audioCapability = str24;
            this.receiverBadge = str25;
            this.vehicleLiveBadge = str26;
            this.readinessTitle = str27;
            this.bluetoothLabel = str28;
            this.linkLabel = str29;
            this.sessionLabel = str30;
            this.connectedDeviceLabel = str31;
            this.stateReadyLabel = str32;
            this.stateConnectedLabel = str33;
            this.stateConnectingLabel = str34;
            this.stateWaitingLabel = str35;
            this.stateAttentionLabel = str36;
            this.stateDisconnectedLabel = str37;
            this.connectionModeCaption = str38;
            this.sessionStateCaption = str39;
        }

        public /* synthetic */ Copy(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, java.lang.String str9, java.lang.String str10, java.lang.String str11, java.lang.String str12, java.lang.String str13, java.lang.String str14, java.lang.String str15, java.lang.String str16, java.lang.String str17, java.lang.String str18, java.lang.String str19, java.lang.String str20, java.lang.String str21, java.lang.String str22, java.lang.String str23, java.lang.String str24, java.lang.String str25, java.lang.String str26, java.lang.String str27, java.lang.String str28, java.lang.String str29, java.lang.String str30, java.lang.String str31, java.lang.String str32, java.lang.String str33, java.lang.String str34, java.lang.String str35, java.lang.String str36, java.lang.String str37, java.lang.String str38, java.lang.String str39, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, (i & 1048576) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str21, (i & com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.DEFAULT_MAXIMUM_ARTWORK_BYTES) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str22, (i & 4194304) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str23, (i & 8388608) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str24, (i & com.shilapi.xcertplay.adb.AdbPacket.VERSION) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str25, (i & 33554432) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str26, (i & 67108864) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str27, (i & 134217728) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str28, (i & 268435456) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str29, (i & 536870912) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str30, (i & 1073741824) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str31, (i & Integer.MIN_VALUE) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str32, (i2 & 1) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str33, (i2 & 2) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str34, (i2 & 4) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str35, (i2 & 8) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str36, (i2 & 16) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str37, (i2 & 32) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str38, (i2 & 64) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str39);
        }

        public final java.lang.String fpFetchWelcome() {
            return this.welcome;
        }

        public final java.lang.String getSubtitle() {
            return this.subtitle;
        }

        public final java.lang.String fpFetchLink() {
            return this.transport;
        }

        public final java.lang.String getReady() {
            return this.ready;
        }

        public final java.lang.String fpFetchAttach() {
            return this.connect;
        }

        public final java.lang.String getHint() {
            return this.hint;
        }

        public final java.lang.String getDevice() {
            return this.device;
        }

        public final java.lang.String getPhone() {
            return this.phone;
        }

        public final java.lang.String fpFetchSelect() {
            return this.choose;
        }

        public final java.lang.String fpFetchBus() {
            return this.usb;
        }

        public final java.lang.String fpFetchDetach() {
            return this.disconnect;
        }

        public final java.lang.String fpFetchQuick() {
            return this.quick;
        }

        public final java.lang.String getDisplay() {
            return this.display;
        }

        public final java.lang.String fpFetchVisualOpt() {
            return this.videoPreference;
        }

        public final java.lang.String fpFetchSound() {
            return this.audio;
        }

        public final java.lang.String fpFetchSoundBrief() {
            return this.audioSummary;
        }

        public final java.lang.String getConnection() {
            return this.connection;
        }

        public final java.lang.String fpFetchDiag() {
            return this.diagnostics;
        }

        public final java.lang.String fpFetchDiagBrief() {
            return this.diagnosticsSummary;
        }

        public final java.lang.String getVersion() {
            return this.version;
        }

        public final java.lang.String fpFetchNav() {
            return this.navigation;
        }

        public final java.lang.String fpFetchNavVal() {
            return this.navigationValue;
        }

        public final java.lang.String getStatus() {
            return this.status;
        }

        public final java.lang.String fpFetchSoundCapability() {
            return this.audioCapability;
        }

        public final java.lang.String fpFetchReceiverPill() {
            return this.receiverBadge;
        }

        public final java.lang.String fpFetchCarLivePill() {
            return this.vehicleLiveBadge;
        }

        public final java.lang.String fpFetchReadinessHeading() {
            return this.readinessTitle;
        }

        public final java.lang.String fpFetchBtCaption() {
            return this.bluetoothLabel;
        }

        public final java.lang.String fpFetchLinkCaption() {
            return this.linkLabel;
        }

        public final java.lang.String fpFetchSessCaption() {
            return this.sessionLabel;
        }

        public final java.lang.String fpFetchConnectedNodeCaption() {
            return this.connectedDeviceLabel;
        }

        public final java.lang.String fpFetchPhasePrimedCaption() {
            return this.stateReadyLabel;
        }

        public final java.lang.String fpFetchPhaseConnectedCaption() {
            return this.stateConnectedLabel;
        }

        public final java.lang.String fpFetchPhaseConnectingCaption() {
            return this.stateConnectingLabel;
        }

        public final java.lang.String fpFetchPhaseWaitingCaption() {
            return this.stateWaitingLabel;
        }

        public final java.lang.String fpFetchPhaseAttentionCaption() {
            return this.stateAttentionLabel;
        }

        public final java.lang.String fpFetchPhaseDisconnectedCaption() {
            return this.stateDisconnectedLabel;
        }

        public final java.lang.String fpFetchConnProfileCaption() {
            return this.connectionModeCaption;
        }

        public final java.lang.String fpFetchSessPhaseCaption() {
            return this.sessionStateCaption;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZCarPlayDashboard(android.content.Context context, com.shilapi.xcertplay.DiPlayPalette diPlayPalette, boolean z, com.shilapi.xcertplay.settings.ZCarPlayDashboard.Copy copy, com.shilapi.xcertplay.settings.ZCarPlayDashboard.Actions actions, java.lang.Integer num) {
        int i;
        int i2;
        com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut shortcut;
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diPlayPalette, "palette");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(copy, "copy");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(actions, "actions");
        this.palette = diPlayPalette;
        this.night = z;
        this.copy = copy;
        android.content.res.Configuration configuration = context.getResources().getConfiguration();
        int iFpHomeContentSpanDp = com.shilapi.xcertplay.SettingsLayoutPolicy.INSTANCE.fpHomeContentSpanDp(configuration.screenWidthDp, configuration.fontScale, actions.fpFetchNav() != null, 24, 14, num);
        this.contentWidthDp = iFpHomeContentSpanDp;
        float f = context.getResources().getConfiguration().fontScale;
        this.fontScale = f;
        boolean zFpHomeHoldsTwoColumns = com.shilapi.xcertplay.SettingsLayoutPolicy.INSTANCE.fpHomeHoldsTwoColumns(iFpHomeContentSpanDp, f);
        this.wide = zFpHomeHoldsTwoColumns;
        int iFpOpHomeShortcutColumns = com.shilapi.xcertplay.SettingsLayoutPolicy.INSTANCE.fpOpHomeShortcutColumns(iFpHomeContentSpanDp, f);
        this.shortcutColumns = iFpOpHomeShortcutColumns;
        boolean zFpVerifyLargeSurface = com.shilapi.xcertplay.SettingsLayoutPolicy.INSTANCE.fpVerifyLargeSurface(context.getResources().getConfiguration().screenWidthDp);
        this.largeScreen = zFpVerifyLargeSurface;
        int i3 = zFpHomeHoldsTwoColumns ? (int) (((iFpHomeContentSpanDp - 16) * 1.62f) / 2.62f) : iFpHomeContentSpanDp;
        this.heroWidthDp = i3;
        iFpHomeContentSpanDp = zFpHomeHoldsTwoColumns ? (int) ((iFpHomeContentSpanDp - 16) / 2.62f) : iFpHomeContentSpanDp;
        this.deviceWidthDp = iFpHomeContentSpanDp;
        boolean z2 = i3 >= ((int) (((float) HERO_ART_MIN_WIDTH_DP) * kotlin.ranges.RangesKt.coerceAtLeast(f, 1.0f)));
        this.showHeroArt = z2;
        boolean z3 = iFpHomeContentSpanDp < ((int) (((float) DEVICE_TWO_BTN_MIN_WIDTH_DP) * kotlin.ranges.RangesKt.coerceAtLeast(f, 1.0f)));
        this.stackDeviceActions = z3;
        boolean z4 = z3;
        android.widget.TextView textViewText = text(copy.fpFetchWelcome(), zFpHomeHoldsTwoColumns ? 26 : 22, diPlayPalette.getPrimaryText(), true);
        this.heroTitleLabel = textViewText;
        int i4 = i3;
        android.widget.TextView textViewText2 = text(copy.fpFetchLink(), 16, diPlayPalette.getPrimaryText(), true);
        this.transportLabel = textViewText2;
        this.statusLabel = text(copy.getReady(), 30, diPlayPalette.getPrimaryText(), true);
        boolean z5 = z2;
        android.widget.TextView textViewText$default = text$default(this, copy.getHint(), 14, diPlayPalette.getSecondaryText(), false, 8, null);
        this.hintLabel = textViewText$default;
        android.widget.TextView textViewText$default2 = text$default(this, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, 14, diPlayPalette.getWarning(), false, 8, null);
        textViewText$default2.setVisibility(8);
        this.problemLabel = textViewText$default2;
        android.widget.Button buttonFpHeroMainOp = fpHeroMainOp(copy.fpFetchAttach(), actions.fpFetchAttach());
        this.connectButton = buttonFpHeroMainOp;
        android.widget.Button buttonFpHeroSubOp = fpHeroSubOp(copy.fpFetchDetach(), actions.fpFetchDetach());
        buttonFpHeroSubOp.setVisibility(8);
        this.disconnectButton = buttonFpHeroSubOp;
        android.widget.TextView textViewText3 = text(copy.getPhone(), 17, diPlayPalette.getPrimaryText(), true);
        this.phoneLabel = textViewText3;
        android.widget.TextView textViewText$default3 = text$default(this, copy.fpFetchLink(), 13, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z), false, 8, null);
        this.deviceTransport = textViewText$default3;
        this.navigationHeadline = text(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, 17, diPlayPalette.getPrimaryText(), true);
        android.widget.TextView textViewText$default4 = text$default(this, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, 12, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z), false, 8, null);
        textViewText$default4.setLineSpacing(dp(3), 1.0f);
        this.navigationDetail = textViewText$default4;
        this.extensionsAction = actions.getExtensions();
        this.shownVehicleFigures = kotlin.collections.CollectionsKt.emptyList();
        this.shownVehicleLive = true;
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setTag("zcplay-vehicle");
        this.vehicleSection = linearLayout;
        setOrientation(1);
        setTag("zcplay-dashboard-v10");
        setLayoutParams(new android.widget.LinearLayout.LayoutParams(-1, -2));
        java.lang.String strFpFetchPhaseWaitingCaption = copy.fpFetchPhaseWaitingCaption();
        com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews pillViewsStatusPill = statusPill(strFpFetchPhaseWaitingCaption.length() == 0 ? copy.getReady() : strFpFetchPhaseWaitingCaption, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone.QUIET);
        this.heroPhasePill = pillViewsStatusPill;
        java.lang.String strFpFetchPhaseWaitingCaption2 = copy.fpFetchPhaseWaitingCaption();
        android.widget.TextView textViewText4 = text(strFpFetchPhaseWaitingCaption2.length() == 0 ? copy.getReady() : strFpFetchPhaseWaitingCaption2, 14, diPlayPalette.getPrimaryText(), true);
        this.heroMetaStateValue = textViewText4;
        android.widget.ImageView imageViewFpOpSymbol = fpOpSymbol(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.WIFI, diPlayPalette.getSecondaryText());
        this.heroTransportIcon = imageViewFpOpSymbol;
        int i5 = zFpVerifyLargeSurface ? 144 : i4 >= 640 ? 126 : 108;
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(context);
        linearLayout2.setTag("zcplay-hero-card");
        linearLayout2.setOrientation(1);
        linearLayout2.setBackground(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.heroCard(context, z));
        linearLayout2.setClipToOutline(true);
        linearLayout2.setElevation(dp(0));
        int iDp = dp(zFpHomeHoldsTwoColumns ? 24 : 20);
        linearLayout2.setPadding(iDp, dp(20), iDp, dp(18));
        android.widget.LinearLayout linearLayoutHorizontal = horizontal();
        linearLayoutHorizontal.setGravity(16);
        if (i4 >= ((int) (380 * kotlin.ranges.RangesKt.coerceAtLeast(f, 1.0f)))) {
            android.widget.TextView textViewText5 = text("CARPLAY CONNECTION", 11, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z), true);
            textViewText5.setLetterSpacing(0.12f);
            i = -2;
            android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginEnd(dp(10));
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            linearLayoutHorizontal.addView(textViewText5, layoutParams);
        } else {
            i = -2;
        }
        linearLayoutHorizontal.addView(pillViewsStatusPill.getContainer(), new android.widget.LinearLayout.LayoutParams(i, i));
        linearLayout2.addView(linearLayoutHorizontal);
        android.widget.LinearLayout linearLayout3 = new android.widget.LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout3.addView(textViewText, params(14));
        linearLayout3.addView(textViewText$default, params(8));
        linearLayout3.addView(textViewText$default2, params(6));
        com.shilapi.xcertplay.settings.ZCarPlayDashboard.HeroActionsRow heroActionsRow = new com.shilapi.xcertplay.settings.ZCarPlayDashboard.HeroActionsRow(this, context);
        heroActionsRow.addView(buttonFpHeroMainOp, fpHeroOpParams(true));
        heroActionsRow.addView(buttonFpHeroSubOp, fpHeroOpParams(false));
        linearLayout3.addView(heroActionsRow, params(16));
        if (z5) {
            android.widget.LinearLayout linearLayoutHorizontal2 = horizontal();
            linearLayoutHorizontal2.setGravity(16);
            linearLayoutHorizontal2.addView(linearLayout3, new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
            android.widget.ImageView imageView = new android.widget.ImageView(context);
            imageView.setImageDrawable(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.layeredProjectionArt(z));
            imageView.setScaleType(android.widget.ImageView.ScaleType.FIT_CENTER);
            imageView.setImportantForAccessibility(2);
            android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(dp(i5), dp(i5));
            layoutParams2.setMarginStart(dp(14));
            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            linearLayoutHorizontal2.addView(imageView, layoutParams2);
            linearLayout2.addView(linearLayoutHorizontal2);
        } else {
            linearLayout2.addView(linearLayout3);
        }
        android.view.View view = new android.view.View(context);
        android.widget.LinearLayout.LayoutParams layoutParams3 = new android.widget.LinearLayout.LayoutParams(-1, 0, 1.0f);
        layoutParams3.topMargin = dp(14);
        kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
        linearLayout2.addView(view, layoutParams3);
        android.widget.LinearLayout linearLayoutHorizontal3 = horizontal();
        linearLayoutHorizontal3.setBackground(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.heroBottomBar(context, z));
        linearLayoutHorizontal3.setClipToOutline(true);
        linearLayoutHorizontal3.setPadding(dp(14), dp(10), dp(14), dp(10));
        linearLayoutHorizontal3.setGravity(16);
        android.widget.LinearLayout linearLayout4 = new android.widget.LinearLayout(context);
        linearLayout4.setOrientation(1);
        java.lang.String strFpFetchConnProfileCaption = copy.fpFetchConnProfileCaption();
        linearLayout4.addView(text$default(this, strFpFetchConnProfileCaption.length() == 0 ? copy.getConnection() : strFpFetchConnProfileCaption, 11, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z), false, 8, null));
        android.widget.LinearLayout linearLayoutHorizontal4 = horizontal();
        linearLayoutHorizontal4.setGravity(16);
        android.widget.LinearLayout.LayoutParams layoutParams4 = new android.widget.LinearLayout.LayoutParams(dp(15), dp(15));
        layoutParams4.setMarginEnd(dp(6));
        kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
        linearLayoutHorizontal4.addView(imageViewFpOpSymbol, layoutParams4);
        linearLayoutHorizontal4.addView(textViewText2, new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout4.addView(linearLayoutHorizontal4, params(3));
        android.widget.LinearLayout linearLayout5 = new android.widget.LinearLayout(context);
        linearLayout5.setOrientation(1);
        java.lang.String strFpFetchSessPhaseCaption = copy.fpFetchSessPhaseCaption();
        if (strFpFetchSessPhaseCaption.length() == 0) {
            java.lang.String status = copy.getStatus();
            strFpFetchSessPhaseCaption = status.length() == 0 ? copy.getReady() : status;
        }
        linearLayout5.addView(text$default(this, strFpFetchSessPhaseCaption, 11, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z), false, 8, null));
        linearLayout5.addView(textViewText4, params(3));
        linearLayoutHorizontal3.addView(linearLayout4, new android.widget.LinearLayout.LayoutParams(0, -2, 1.08f));
        android.view.View view2 = new android.view.View(context);
        view2.setBackgroundColor(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.hairlineColor(z));
        android.widget.LinearLayout.LayoutParams layoutParams5 = new android.widget.LinearLayout.LayoutParams(dp(1), dp(30));
        layoutParams5.setMarginStart(dp(12));
        layoutParams5.setMarginEnd(dp(12));
        kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
        linearLayoutHorizontal3.addView(view2, layoutParams5);
        linearLayoutHorizontal3.addView(linearLayout5, new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(linearLayoutHorizontal3);
        java.lang.String strFpFetchPhaseDisconnectedCaption = copy.fpFetchPhaseDisconnectedCaption();
        if (strFpFetchPhaseDisconnectedCaption.length() == 0) {
            java.lang.String strFpFetchPhaseWaitingCaption3 = copy.fpFetchPhaseWaitingCaption();
            strFpFetchPhaseDisconnectedCaption = strFpFetchPhaseWaitingCaption3.length() == 0 ? copy.getReady() : strFpFetchPhaseWaitingCaption3;
        }
        java.lang.String str = strFpFetchPhaseDisconnectedCaption;
        com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews pillViewsStatusPill2 = statusPill(str, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone.QUIET);
        this.bluetoothPill = pillViewsStatusPill2;
        com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews pillViewsStatusPill3 = statusPill(str, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone.QUIET);
        this.linkPill = pillViewsStatusPill3;
        com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews pillViewsStatusPill4 = statusPill(str, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone.QUIET);
        this.sessionPill = pillViewsStatusPill4;
        com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews pillViewsStatusPill5 = statusPill(str, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone.QUIET);
        this.connectedDevicePill = pillViewsStatusPill5;
        android.widget.ImageView imageViewFpOpSymbol2 = fpOpSymbol(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.WIFI, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z));
        this.linkRowIcon = imageViewFpOpSymbol2;
        android.widget.TextView textViewText$default5 = text$default(this, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, 12, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z), false, 8, null);
        textViewText$default5.setVisibility(8);
        this.readinessSummaryView = textViewText$default5;
        android.widget.LinearLayout linearLayoutFpOpRecessedSurface = fpOpRecessedSurface();
        linearLayoutFpOpRecessedSurface.setTag("zcplay-device-card");
        java.lang.String strFpFetchReadinessHeading = copy.fpFetchReadinessHeading();
        java.lang.String device = strFpFetchReadinessHeading.length() == 0 ? copy.getDevice() : strFpFetchReadinessHeading;
        android.widget.LinearLayout linearLayoutHorizontal5 = horizontal();
        linearLayoutHorizontal5.setGravity(16);
        linearLayoutHorizontal5.addView(text(device, 18, diPlayPalette.getPrimaryText(), true), new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayoutHorizontal5.addView(fpOpSymbol(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.PHONE, diPlayPalette.getAccent()), new android.widget.LinearLayout.LayoutParams(dp(20), dp(20)));
        linearLayoutFpOpRecessedSurface.addView(linearLayoutHorizontal5);
        if (copy.fpFetchBtCaption().length() > 0 && copy.fpFetchLinkCaption().length() > 0 && copy.fpFetchSessCaption().length() > 0) {
            linearLayoutFpOpRecessedSurface.addView(fpReadinessLine(fpOpSymbol(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.BLUETOOTH, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z)), copy.fpFetchBtCaption(), pillViewsStatusPill2.getContainer()), params(8));
            linearLayoutFpOpRecessedSurface.addView(hairline$default(this, 0, 0, 3, null));
            linearLayoutFpOpRecessedSurface.addView(fpReadinessLine(imageViewFpOpSymbol2, copy.fpFetchLinkCaption(), pillViewsStatusPill3.getContainer()));
            linearLayoutFpOpRecessedSurface.addView(hairline$default(this, 0, 0, 3, null));
            linearLayoutFpOpRecessedSurface.addView(fpReadinessLine(fpOpSymbol(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.CARPLAY, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z)), copy.fpFetchSessCaption(), pillViewsStatusPill4.getContainer()));
            if (copy.fpFetchConnectedNodeCaption().length() > 0) {
                linearLayoutFpOpRecessedSurface.addView(hairline$default(this, 0, 0, 3, null));
                linearLayoutFpOpRecessedSurface.addView(fpReadinessLine(fpOpSymbol(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.PHONE, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z)), copy.fpFetchConnectedNodeCaption(), pillViewsStatusPill5.getContainer()));
            }
            linearLayoutFpOpRecessedSurface.addView(textViewText$default5, params(8));
            i2 = 8;
            linearLayoutFpOpRecessedSurface = linearLayoutFpOpRecessedSurface;
        } else {
            linearLayoutFpOpRecessedSurface.addView(hairline$default(this, 0, 10, 1, null));
            android.widget.LinearLayout linearLayout6 = new android.widget.LinearLayout(context);
            linearLayout6.setOrientation(1);
            if (copy.getDevice().length() <= 0 || kotlin.jvm.internal.Intrinsics.areEqual(copy.getDevice(), device)) {
                i2 = 8;
            } else {
                i2 = 8;
                linearLayout6.addView(text$default(this, copy.getDevice(), 12, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z), false, 8, null));
            }
            linearLayout6.addView(textViewText3, params(2));
            linearLayout6.addView(textViewText$default3, params(2));
            linearLayoutFpOpRecessedSurface.addView(linearLayout6, params(i2));
        }
        android.view.View view3 = new android.view.View(context);
        android.widget.LinearLayout.LayoutParams layoutParams6 = new android.widget.LinearLayout.LayoutParams(-1, 0, 1.0f);
        layoutParams6.topMargin = dp(12);
        kotlin.Unit unit6 = kotlin.Unit.INSTANCE;
        linearLayoutFpOpRecessedSurface.addView(view3, layoutParams6);
        android.widget.Button buttonFpNodePillOp = fpNodePillOp(copy.fpFetchSelect(), actions.fpFetchSelect());
        android.widget.Button buttonFpNodePillOp2 = fpNodePillOp(copy.fpFetchBus(), actions.fpFetchBus());
        buttonFpNodePillOp2.setEnabled(actions.fpFetchBusEnabled());
        if (!buttonFpNodePillOp2.isEnabled()) {
            buttonFpNodePillOp2.setAlpha(0.45f);
        }
        if (z4) {
            linearLayoutFpOpRecessedSurface.addView(buttonFpNodePillOp, new android.widget.LinearLayout.LayoutParams(-1, -2));
            android.widget.LinearLayout.LayoutParams layoutParams7 = new android.widget.LinearLayout.LayoutParams(-1, -2);
            layoutParams7.topMargin = dp(i2);
            kotlin.Unit unit7 = kotlin.Unit.INSTANCE;
            linearLayoutFpOpRecessedSurface.addView(buttonFpNodePillOp2, layoutParams7);
        } else {
            android.widget.LinearLayout linearLayoutHorizontal6 = horizontal();
            linearLayoutHorizontal6.addView(buttonFpNodePillOp, new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
            android.widget.LinearLayout.LayoutParams layoutParams8 = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams8.setMarginStart(dp(i2));
            kotlin.Unit unit8 = kotlin.Unit.INSTANCE;
            linearLayoutHorizontal6.addView(buttonFpNodePillOp2, layoutParams8);
            linearLayoutFpOpRecessedSurface.addView(linearLayoutHorizontal6);
        }
        if (zFpHomeHoldsTwoColumns) {
            com.shilapi.xcertplay.settings.ZCarPlayDashboard.EqualHeightPairRow equalHeightPairRow = new com.shilapi.xcertplay.settings.ZCarPlayDashboard.EqualHeightPairRow(this, context);
            equalHeightPairRow.addView(linearLayout2, new android.widget.LinearLayout.LayoutParams(0, -2, 1.62f));
            android.widget.LinearLayout.LayoutParams layoutParams9 = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams9.setMarginStart(dp(16));
            kotlin.Unit unit9 = kotlin.Unit.INSTANCE;
            equalHeightPairRow.addView(linearLayoutFpOpRecessedSurface, layoutParams9);
            addView(equalHeightPairRow, params(0));
        } else {
            addView(linearLayout2, params(0));
            addView(linearLayoutFpOpRecessedSurface, params(16));
        }
        addView(linearLayout);
        kotlin.jvm.functions.Function0<kotlin.Unit> function0FpFetchNav = actions.fpFetchNav();
        addView(sectionHeader$default(this, function0FpFetchNav != null ? copy.getStatus() : copy.fpFetchQuick(), null, 2, null), params(18));
        com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut[] shortcutArr = new com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut[4];
        shortcutArr[0] = new com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut(copy.getConnection(), com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.WIFI, 2, copy.fpFetchLink(), actions.getConnection());
        shortcutArr[1] = new com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut(copy.getDisplay(), com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.DISPLAY, 0, copy.fpFetchVisualOpt(), actions.getDisplay());
        shortcutArr[2] = new com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut(copy.fpFetchSound(), com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.AUDIO, 1, copy.fpFetchSoundBrief(), actions.fpFetchSound());
        if (function0FpFetchNav != null) {
            shortcut = new com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut(copy.fpFetchNav(), com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.NAVIGATION, 3, copy.fpFetchNavVal(), function0FpFetchNav);
        } else {
            shortcut = new com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut(copy.fpFetchDiag(), com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.DIAGNOSTICS, 3, copy.fpFetchDiagBrief(), actions.fpFetchDiag());
        }
        shortcutArr[3] = shortcut;
        addView(fpComposeUnifiedTray(kotlin.collections.CollectionsKt.chunked(kotlin.collections.CollectionsKt.listOf(shortcutArr), iFpOpHomeShortcutColumns), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.settings.ZCarPlayDashboard$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.settings.ZCarPlayDashboard._init_$lambda$41(this.f$0, (com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut) obj);
            }
        }), params(10));
        if (function0FpFetchNav == null) {
            addView(text$default(this, copy.getVersion(), 12, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(z), false, 8, null), params(16));
        }
        updateNavigation(copy.fpFetchNavVal());
    }

    /* JADX INFO: compiled from: ZCarPlayDashboard.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J·\u0001\u0010*\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010+\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00061"}, d2 = {"Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$Actions;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "connect", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "usb", "choose", "disconnect", "display", "audio", "connection", "diagnostics", "navigation", com.shilapi.xcertplay.update.UpdateNotices.EXTENSIONS, "usbEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V", "getConnect", "()Lkotlin/jvm/functions/Function0;", "getUsb", "getChoose", "getDisconnect", "getDisplay", "getAudio", "getConnection", "getDiagnostics", "getNavigation", "getExtensions", "getUsbEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Actions {
        private final kotlin.jvm.functions.Function0<kotlin.Unit> audio;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> choose;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> connect;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> connection;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> diagnostics;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> disconnect;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> display;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> extensions;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> navigation;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> usb;
        private final boolean usbEnabled;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.settings.ZCarPlayDashboard.Actions copy$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard.Actions actions, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, kotlin.jvm.functions.Function0 function2, kotlin.jvm.functions.Function0 function3, kotlin.jvm.functions.Function0 function4, kotlin.jvm.functions.Function0 function5, kotlin.jvm.functions.Function0 function6, kotlin.jvm.functions.Function0 function7, kotlin.jvm.functions.Function0 function8, kotlin.jvm.functions.Function0 function9, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                function0 = actions.connect;
            }
            if ((i & 2) != 0) {
                function1 = actions.usb;
            }
            if ((i & 4) != 0) {
                function2 = actions.choose;
            }
            if ((i & 8) != 0) {
                function3 = actions.disconnect;
            }
            if ((i & 16) != 0) {
                function4 = actions.display;
            }
            if ((i & 32) != 0) {
                function5 = actions.audio;
            }
            if ((i & 64) != 0) {
                function6 = actions.connection;
            }
            if ((i & 128) != 0) {
                function7 = actions.diagnostics;
            }
            if ((i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
                function8 = actions.navigation;
            }
            if ((i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0) {
                function9 = actions.extensions;
            }
            if ((i & 1024) != 0) {
                z = actions.usbEnabled;
            }
            kotlin.jvm.functions.Function0 function10 = function9;
            boolean z2 = z;
            kotlin.jvm.functions.Function0 function11 = function7;
            kotlin.jvm.functions.Function0 function12 = function8;
            kotlin.jvm.functions.Function0 function13 = function5;
            kotlin.jvm.functions.Function0 function14 = function6;
            kotlin.jvm.functions.Function0 function15 = function4;
            kotlin.jvm.functions.Function0 function16 = function2;
            return actions.copy(function0, function1, function16, function3, function15, function13, function14, function11, function12, function10, z2);
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component1() {
            return this.connect;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component10() {
            return this.extensions;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getUsbEnabled() {
            return this.usbEnabled;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component2() {
            return this.usb;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component3() {
            return this.choose;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component4() {
            return this.disconnect;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component5() {
            return this.display;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component6() {
            return this.audio;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component7() {
            return this.connection;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component8() {
            return this.diagnostics;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component9() {
            return this.navigation;
        }

        public final com.shilapi.xcertplay.settings.ZCarPlayDashboard.Actions copy(kotlin.jvm.functions.Function0<kotlin.Unit> connect, kotlin.jvm.functions.Function0<kotlin.Unit> usb, kotlin.jvm.functions.Function0<kotlin.Unit> choose, kotlin.jvm.functions.Function0<kotlin.Unit> disconnect, kotlin.jvm.functions.Function0<kotlin.Unit> display, kotlin.jvm.functions.Function0<kotlin.Unit> audio, kotlin.jvm.functions.Function0<kotlin.Unit> connection, kotlin.jvm.functions.Function0<kotlin.Unit> diagnostics, kotlin.jvm.functions.Function0<kotlin.Unit> navigation, kotlin.jvm.functions.Function0<kotlin.Unit> extensions, boolean usbEnabled) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connect, "connect");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usb, "usb");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(choose, "choose");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(disconnect, "disconnect");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display, "display");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audio, "audio");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connection, "connection");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
            return new com.shilapi.xcertplay.settings.ZCarPlayDashboard.Actions(connect, usb, choose, disconnect, display, audio, connection, diagnostics, navigation, extensions, usbEnabled);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.settings.ZCarPlayDashboard.Actions)) {
                return false;
            }
            com.shilapi.xcertplay.settings.ZCarPlayDashboard.Actions actions = (com.shilapi.xcertplay.settings.ZCarPlayDashboard.Actions) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.connect, actions.connect) && kotlin.jvm.internal.Intrinsics.areEqual(this.usb, actions.usb) && kotlin.jvm.internal.Intrinsics.areEqual(this.choose, actions.choose) && kotlin.jvm.internal.Intrinsics.areEqual(this.disconnect, actions.disconnect) && kotlin.jvm.internal.Intrinsics.areEqual(this.display, actions.display) && kotlin.jvm.internal.Intrinsics.areEqual(this.audio, actions.audio) && kotlin.jvm.internal.Intrinsics.areEqual(this.connection, actions.connection) && kotlin.jvm.internal.Intrinsics.areEqual(this.diagnostics, actions.diagnostics) && kotlin.jvm.internal.Intrinsics.areEqual(this.navigation, actions.navigation) && kotlin.jvm.internal.Intrinsics.areEqual(this.extensions, actions.extensions) && this.usbEnabled == actions.usbEnabled;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.connect.hashCode() * 31) + this.usb.hashCode()) * 31) + this.choose.hashCode()) * 31) + this.disconnect.hashCode()) * 31) + this.display.hashCode()) * 31) + this.audio.hashCode()) * 31) + this.connection.hashCode()) * 31) + this.diagnostics.hashCode()) * 31;
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.navigation;
            int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
            kotlin.jvm.functions.Function0<kotlin.Unit> function1 = this.extensions;
            return ((iHashCode2 + (function1 != null ? function1.hashCode() : 0)) * 31) + java.lang.Boolean.hashCode(this.usbEnabled);
        }

        public java.lang.String toString() {
            return "Actions(connect=" + this.connect + ", usb=" + this.usb + ", choose=" + this.choose + ", disconnect=" + this.disconnect + ", display=" + this.display + ", audio=" + this.audio + ", connection=" + this.connection + ", diagnostics=" + this.diagnostics + ", navigation=" + this.navigation + ", extensions=" + this.extensions + ", usbEnabled=" + this.usbEnabled + ")";
        }

        public Actions(kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<kotlin.Unit> function1, kotlin.jvm.functions.Function0<kotlin.Unit> function2, kotlin.jvm.functions.Function0<kotlin.Unit> function3, kotlin.jvm.functions.Function0<kotlin.Unit> function4, kotlin.jvm.functions.Function0<kotlin.Unit> function5, kotlin.jvm.functions.Function0<kotlin.Unit> function6, kotlin.jvm.functions.Function0<kotlin.Unit> function7, kotlin.jvm.functions.Function0<kotlin.Unit> function8, kotlin.jvm.functions.Function0<kotlin.Unit> function9, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "connect");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "usb");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "choose");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "disconnect");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function4, "display");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function5, "audio");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function6, "connection");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function7, "diagnostics");
            this.connect = function0;
            this.usb = function1;
            this.choose = function2;
            this.disconnect = function3;
            this.display = function4;
            this.audio = function5;
            this.connection = function6;
            this.diagnostics = function7;
            this.navigation = function8;
            this.extensions = function9;
            this.usbEnabled = z;
        }

        public /* synthetic */ Actions(kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, kotlin.jvm.functions.Function0 function2, kotlin.jvm.functions.Function0 function3, kotlin.jvm.functions.Function0 function4, kotlin.jvm.functions.Function0 function5, kotlin.jvm.functions.Function0 function6, kotlin.jvm.functions.Function0 function7, kotlin.jvm.functions.Function0 function8, kotlin.jvm.functions.Function0 function9, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(function0, function1, function2, function3, function4, function5, function6, function7, (i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? null : function8, (i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? null : function9, (i & 1024) != 0 ? true : z);
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchAttach() {
            return this.connect;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchBus() {
            return this.usb;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchSelect() {
            return this.choose;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchDetach() {
            return this.disconnect;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> getDisplay() {
            return this.display;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchSound() {
            return this.audio;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> getConnection() {
            return this.connection;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchDiag() {
            return this.diagnostics;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchNav() {
            return this.navigation;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> getExtensions() {
            return this.extensions;
        }

        public final boolean fpFetchBusEnabled() {
            return this.usbEnabled;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ZCarPlayDashboard.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$Shortcut;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "title", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "icon", "Lcom/shilapi/xcertplay/settings/ZCarPlaySymbol$Kind;", "badgeIndex", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "click", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Lcom/shilapi/xcertplay/settings/ZCarPlaySymbol$Kind;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getIcon", "()Lcom/shilapi/xcertplay/settings/ZCarPlaySymbol$Kind;", "getBadgeIndex", "()I", "getValue", "getClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class Shortcut {
        private final int badgeIndex;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> click;
        private final com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind icon;
        private final java.lang.String title;
        private final java.lang.String value;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut copy$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut shortcut, java.lang.String str, com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind kind, int i, java.lang.String str2, kotlin.jvm.functions.Function0 function0, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                str = shortcut.title;
            }
            if ((i2 & 2) != 0) {
                kind = shortcut.icon;
            }
            if ((i2 & 4) != 0) {
                i = shortcut.badgeIndex;
            }
            if ((i2 & 8) != 0) {
                str2 = shortcut.value;
            }
            if ((i2 & 16) != 0) {
                function0 = shortcut.click;
            }
            kotlin.jvm.functions.Function0 function1 = function0;
            int i3 = i;
            return shortcut.copy(str, kind, i3, str2, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBadgeIndex() {
            return this.badgeIndex;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.String getValue() {
            return this.value;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component5() {
            return this.click;
        }

        public final com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut copy(java.lang.String title, com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind icon, int badgeIndex, java.lang.String value, kotlin.jvm.functions.Function0<kotlin.Unit> click) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(title, "title");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(icon, "icon");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(click, "click");
            return new com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut(title, icon, badgeIndex, value, click);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut)) {
                return false;
            }
            com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut shortcut = (com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.title, shortcut.title) && this.icon == shortcut.icon && this.badgeIndex == shortcut.badgeIndex && kotlin.jvm.internal.Intrinsics.areEqual(this.value, shortcut.value) && kotlin.jvm.internal.Intrinsics.areEqual(this.click, shortcut.click);
        }

        public int hashCode() {
            return (((((((this.title.hashCode() * 31) + this.icon.hashCode()) * 31) + java.lang.Integer.hashCode(this.badgeIndex)) * 31) + this.value.hashCode()) * 31) + this.click.hashCode();
        }

        public java.lang.String toString() {
            return "Shortcut(title=" + this.title + ", icon=" + this.icon + ", badgeIndex=" + this.badgeIndex + ", value=" + this.value + ", click=" + this.click + ")";
        }

        public Shortcut(java.lang.String str, com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind kind, int i, java.lang.String str2, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "title");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(kind, "icon");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "value");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "click");
            this.title = str;
            this.icon = kind;
            this.badgeIndex = i;
            this.value = str2;
            this.click = function0;
        }

        public final java.lang.String getTitle() {
            return this.title;
        }

        public final com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind getIcon() {
            return this.icon;
        }

        public final int fpFetchPillSlot() {
            return this.badgeIndex;
        }

        public final java.lang.String getValue() {
            return this.value;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchClick() {
            return this.click;
        }
    }

    /* JADX INFO: compiled from: ZCarPlayDashboard.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$PillViews;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "container", "Landroid/widget/LinearLayout;", "dot", "Landroid/view/View;", "label", "Landroid/widget/TextView;", "<init>", "(Landroid/widget/LinearLayout;Landroid/view/View;Landroid/widget/TextView;)V", "getContainer", "()Landroid/widget/LinearLayout;", "getDot", "()Landroid/view/View;", "getLabel", "()Landroid/widget/TextView;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class PillViews {
        private final android.widget.LinearLayout container;
        private final android.view.View dot;
        private final android.widget.TextView label;

        public static /* synthetic */ com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews copy$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews pillViews, android.widget.LinearLayout linearLayout, android.view.View view, android.widget.TextView textView, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                linearLayout = pillViews.container;
            }
            if ((i & 2) != 0) {
                view = pillViews.dot;
            }
            if ((i & 4) != 0) {
                textView = pillViews.label;
            }
            return pillViews.copy(linearLayout, view, textView);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final android.widget.LinearLayout getContainer() {
            return this.container;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final android.view.View getDot() {
            return this.dot;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final android.widget.TextView getLabel() {
            return this.label;
        }

        public final com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews copy(android.widget.LinearLayout container, android.view.View dot, android.widget.TextView label) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "container");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dot, "dot");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
            return new com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews(container, dot, label);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews)) {
                return false;
            }
            com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews pillViews = (com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.container, pillViews.container) && kotlin.jvm.internal.Intrinsics.areEqual(this.dot, pillViews.dot) && kotlin.jvm.internal.Intrinsics.areEqual(this.label, pillViews.label);
        }

        public int hashCode() {
            return (((this.container.hashCode() * 31) + this.dot.hashCode()) * 31) + this.label.hashCode();
        }

        public java.lang.String toString() {
            return "PillViews(container=" + this.container + ", dot=" + this.dot + ", label=" + this.label + ")";
        }

        public PillViews(android.widget.LinearLayout linearLayout, android.view.View view, android.widget.TextView textView) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(linearLayout, "container");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "dot");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(textView, "label");
            this.container = linearLayout;
            this.dot = view;
            this.label = textView;
        }

        public final android.view.View fpFetchDot() {
            return this.dot;
        }

        public final android.widget.LinearLayout getContainer() {
            return this.container;
        }

        public final android.widget.TextView getLabel() {
            return this.label;
        }
    }

    /* JADX INFO: renamed from: fpFetchHeroHeadingCaption, reason: from getter */
    public final android.widget.TextView getHeroTitleLabel() {
        return this.heroTitleLabel;
    }

    /* JADX INFO: renamed from: fpFetchLinkCaption, reason: from getter */
    public final android.widget.TextView getTransportLabel() {
        return this.transportLabel;
    }

    /* JADX INFO: renamed from: fpFetchStateCaption, reason: from getter */
    public final android.widget.TextView getStatusLabel() {
        return this.statusLabel;
    }

    /* JADX INFO: renamed from: fpFetchHintCaption, reason: from getter */
    public final android.widget.TextView getHintLabel() {
        return this.hintLabel;
    }

    /* JADX INFO: renamed from: fpFetchProblemCaption, reason: from getter */
    public final android.widget.TextView getProblemLabel() {
        return this.problemLabel;
    }

    /* JADX INFO: renamed from: fpFetchAttachCtrl, reason: from getter */
    public final android.widget.Button getConnectButton() {
        return this.connectButton;
    }

    /* JADX INFO: renamed from: fpFetchDetachCtrl, reason: from getter */
    public final android.widget.Button getDisconnectButton() {
        return this.disconnectButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.view.View _init_$lambda$41(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut shortcut) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(shortcut, "item");
        return zcplayDashboard.fpOpShortcutCell(shortcut);
    }

    /* JADX INFO: compiled from: ZCarPlayDashboard.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$VehicleFigure;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "icon", "Lcom/shilapi/xcertplay/settings/ZCarPlaySymbol$Kind;", "title", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "secondary", "trailingHint", "<init>", "(Lcom/shilapi/xcertplay/settings/ZCarPlaySymbol$Kind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Lcom/shilapi/xcertplay/settings/ZCarPlaySymbol$Kind;", "getTitle", "()Ljava/lang/String;", "getValue", "getSecondary", "getTrailingHint", "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class VehicleFigure {
        private final com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind icon;
        private final java.lang.String secondary;
        private final java.lang.String title;
        private final java.lang.String trailingHint;
        private final java.lang.String value;

        public static /* synthetic */ com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure copy$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure vehicleFigure, com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind kind, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                kind = vehicleFigure.icon;
            }
            if ((i & 2) != 0) {
                str = vehicleFigure.title;
            }
            if ((i & 4) != 0) {
                str2 = vehicleFigure.value;
            }
            if ((i & 8) != 0) {
                str3 = vehicleFigure.secondary;
            }
            if ((i & 16) != 0) {
                str4 = vehicleFigure.trailingHint;
            }
            java.lang.String str5 = str4;
            java.lang.String str6 = str2;
            return vehicleFigure.copy(kind, str, str6, str3, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.String getSecondary() {
            return this.secondary;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.String getTrailingHint() {
            return this.trailingHint;
        }

        public final com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure copy(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind icon, java.lang.String title, java.lang.String value, java.lang.String secondary, java.lang.String trailingHint) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(icon, "icon");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(title, "title");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(secondary, "secondary");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trailingHint, "trailingHint");
            return new com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure(icon, title, value, secondary, trailingHint);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure)) {
                return false;
            }
            com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure vehicleFigure = (com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure) other;
            return this.icon == vehicleFigure.icon && kotlin.jvm.internal.Intrinsics.areEqual(this.title, vehicleFigure.title) && kotlin.jvm.internal.Intrinsics.areEqual(this.value, vehicleFigure.value) && kotlin.jvm.internal.Intrinsics.areEqual(this.secondary, vehicleFigure.secondary) && kotlin.jvm.internal.Intrinsics.areEqual(this.trailingHint, vehicleFigure.trailingHint);
        }

        public int hashCode() {
            return (((((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.value.hashCode()) * 31) + this.secondary.hashCode()) * 31) + this.trailingHint.hashCode();
        }

        public java.lang.String toString() {
            return "VehicleFigure(icon=" + this.icon + ", title=" + this.title + ", value=" + this.value + ", secondary=" + this.secondary + ", trailingHint=" + this.trailingHint + ")";
        }

        public VehicleFigure(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind kind, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(kind, "icon");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "title");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "value");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "secondary");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "trailingHint");
            this.icon = kind;
            this.title = str;
            this.value = str2;
            this.secondary = str3;
            this.trailingHint = str4;
        }

        public /* synthetic */ VehicleFigure(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind kind, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(kind, str, str2, (i & 8) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str3, (i & 16) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str4);
        }

        public final com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind getIcon() {
            return this.icon;
        }

        public final java.lang.String getTitle() {
            return this.title;
        }

        public final java.lang.String getValue() {
            return this.value;
        }

        public final java.lang.String fpFetchSub() {
            return this.secondary;
        }

        public final java.lang.String fpFetchTrailingHint() {
            return this.trailingHint;
        }
    }

    public static /* synthetic */ void updateVehicle$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, java.lang.String str, java.util.List list, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        zcplayDashboard.fpPatchCar(str, list, z);
    }

    public final void fpPatchCar(java.lang.String str, java.util.List<com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure> list, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "figures");
        if (kotlin.jvm.internal.Intrinsics.areEqual(list, this.shownVehicleFigures) && z == this.shownVehicleLive) {
            return;
        }
        this.shownVehicleFigures = list;
        this.shownVehicleLive = z;
        this.vehicleSection.removeAllViews();
        int i = 0;
        this.vehicleSection.setVisibility(list.isEmpty() ? 8 : 0);
        if (list.isEmpty()) {
            return;
        }
        this.vehicleSection.addView(sectionHeader(str, z ? this.copy.fpFetchCarLivePill() : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO), params(18));
        java.util.List<com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure> list2 = list;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (java.lang.Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(kotlin.TuplesKt.to(java.lang.Integer.valueOf(i), (com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure) obj));
            i = i2;
        }
        this.vehicleSection.addView(fpComposeUnifiedTray(kotlin.collections.CollectionsKt.chunked(arrayList, this.shortcutColumns), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.settings.ZCarPlayDashboard$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.settings.ZCarPlayDashboard.updateVehicle$lambda$43(this.f$0, (kotlin.Pair) obj2);
            }
        }), params(10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.view.View updateVehicle$lambda$43(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, kotlin.Pair pair) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return zcplayDashboard.fpCarCell((com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure) pair.component2(), ((java.lang.Number) pair.component1()).intValue());
    }

    public final void fpPatchSessPhase(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone pillTone, java.lang.String str3, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone pillTone2, java.lang.String str4, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone pillTone3, java.lang.String str5, java.lang.String str6, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone pillTone4, java.lang.String str7) {
        com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone pillTone5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "phaseText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "bluetoothText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pillTone, "bluetoothTone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "linkText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pillTone2, "linkTone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "sessionText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pillTone3, "sessionTone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "summaryHint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "connectedDeviceText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pillTone4, "connectedDeviceTone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str7, "heroTitle");
        java.lang.String str8 = str7;
        if (str8.length() > 0 && !kotlin.jvm.internal.Intrinsics.areEqual(this.heroTitleLabel.getText().toString(), str7)) {
            this.heroTitleLabel.setText(str8);
        }
        if (z3) {
            pillTone5 = com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone.WARNING;
        } else if (z2) {
            pillTone5 = com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone.GOOD;
        } else if (z) {
            pillTone5 = com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone.WARNING;
        } else {
            pillTone5 = com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone.QUIET;
        }
        applyPill(this.heroPhasePill, str, pillTone5);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.heroMetaStateValue.getText().toString(), str4)) {
            this.heroMetaStateValue.setText(str4);
        }
        this.heroTransportIcon.setImageDrawable(new com.shilapi.xcertplay.settings.ZCarPlaySymbol(z5 ? com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.WIFI : com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.USB, this.palette.getSecondaryText(), 0.0f, 0, 12, null));
        this.linkRowIcon.setImageDrawable(new com.shilapi.xcertplay.settings.ZCarPlaySymbol(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.WIFI, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(this.night), 0.0f, 0, 12, null));
        applyPill(this.bluetoothPill, str2, pillTone);
        applyPill(this.linkPill, str3, pillTone2);
        applyPill(this.sessionPill, str4, pillTone3);
        if (str6.length() > 0) {
            applyPill(this.connectedDevicePill, str6, pillTone4);
        }
        java.lang.String str9 = str5;
        if (str9.length() == 0) {
            this.readinessSummaryView.setVisibility(8);
            return;
        }
        this.readinessSummaryView.setVisibility(0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.readinessSummaryView.getText().toString(), str5)) {
            this.readinessSummaryView.setText(str9);
        }
        this.readinessSummaryView.setTextColor((z3 || (z5 && !z4)) ? this.palette.getWarning() : com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(this.night));
    }

    public final void fpPatchSound(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "value");
        android.widget.TextView textView = this.audioCapabilityView;
        if (textView == null || kotlin.jvm.internal.Intrinsics.areEqual(textView.getText().toString(), str)) {
            return;
        }
        textView.setText(str);
    }

    public final void updateNavigation(java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        java.util.List listLines = kotlin.text.StringsKt.lines(value);
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listLines, 10));
        java.util.Iterator it = listLines.iterator();
        while (it.hasNext()) {
            arrayList.add(kotlin.text.StringsKt.trim((java.lang.String) it.next()).toString());
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.lang.Object obj : arrayList) {
            if (((java.lang.String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        java.util.ArrayList arrayList3 = arrayList2;
        java.lang.String str = (java.lang.String) kotlin.collections.CollectionsKt.firstOrNull(arrayList3);
        if (str == null) {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.drop(arrayList3, 1), "\n", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.navigationHeadline.getText().toString(), str)) {
            this.navigationHeadline.setText(str);
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.navigationDetail.getText().toString(), strJoinToString$default)) {
            this.navigationDetail.setText(strJoinToString$default);
        }
        this.navigationDetail.setVisibility(strJoinToString$default.length() == 0 ? 8 : 0);
    }

    public final void fpPatchNode(java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "transport");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.phoneLabel.getText().toString(), str)) {
            this.phoneLabel.setText(str);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.deviceTransport.getText().toString(), str2)) {
            return;
        }
        this.deviceTransport.setText(str2);
    }

    private final <T> android.widget.LinearLayout fpComposeUnifiedTray(java.util.List<? extends java.util.List<? extends T>> list, kotlin.jvm.functions.Function1<? super T, ? extends android.view.View> function1) {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        linearLayout.setOrientation(1);
        com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
        android.content.Context context = linearLayout.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        linearLayout.setBackground(zcplayChrome.fpOpTraySurface(context, this.night));
        linearLayout.setClipToOutline(true);
        linearLayout.setElevation(dp(0));
        int i = 0;
        for (T t : list) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            java.util.List list2 = (java.util.List) t;
            if (i > 0) {
                linearLayout.addView(hairline$default(this, 18, 0, 2, null));
            }
            android.widget.LinearLayout linearLayoutHorizontal = horizontal();
            linearLayoutHorizontal.setGravity(48);
            int i3 = 0;
            for (T t2 : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                if (i3 > 0) {
                    linearLayoutHorizontal.addView(fpOpVerticalHairline());
                }
                linearLayoutHorizontal.addView((android.view.View) function1.invoke(t2), new android.widget.LinearLayout.LayoutParams(0, -1, 1.0f));
                i3 = i4;
            }
            int size = this.shortcutColumns - list2.size();
            for (int i5 = 0; i5 < size; i5++) {
                linearLayoutHorizontal.addView(fpOpVerticalHairline());
                linearLayoutHorizontal.addView(new android.view.View(linearLayoutHorizontal.getContext()), new android.widget.LinearLayout.LayoutParams(0, 1, 1.0f));
            }
            linearLayout.addView(linearLayoutHorizontal);
            i = i2;
        }
        return linearLayout;
    }

    private final android.widget.LinearLayout fpCarCell(com.shilapi.xcertplay.settings.ZCarPlayDashboard.VehicleFigure vehicleFigure, int i) {
        int i2;
        float f;
        int i3 = com.shilapi.xcertplay.settings.ZCarPlayDashboard.WhenMappings.$EnumSwitchMapping$0[vehicleFigure.getIcon().ordinal()];
        if (i3 == 1) {
            i2 = 2;
        } else if (i3 == 2) {
            i2 = 1;
        } else if (i3 != 3) {
            i2 = i3 != 4 ? i % 4 : 3;
        } else {
            i2 = 0;
        }
        boolean zContains$default = kotlin.text.StringsKt.contains$default(vehicleFigure.getValue(), '\n', false, 2, (java.lang.Object) null);
        boolean z = vehicleFigure.fpFetchTrailingHint().length() > 0;
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setTag("zcplay-vehicle-cell-" + vehicleFigure.getIcon().name());
        linearLayout.setPadding(dp(18), dp(14), dp(18), dp(14));
        android.widget.LinearLayout linearLayoutHorizontal = horizontal();
        linearLayoutHorizontal.setGravity(16);
        linearLayoutHorizontal.addView(fpGlyphPill(vehicleFigure.getIcon(), i2));
        android.widget.TextView textViewText$default = text$default(this, vehicleFigure.getTitle(), 13, this.palette.getSecondaryText(), false, 8, null);
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(dp(10));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayoutHorizontal.addView(textViewText$default, layoutParams);
        linearLayout.addView(linearLayoutHorizontal);
        java.lang.String value = vehicleFigure.getValue();
        int i4 = zContains$default ? 15 : 19;
        com.shilapi.xcertplay.DiPlayPalette diPlayPalette = this.palette;
        android.widget.TextView textViewText = text(value, i4, z ? diPlayPalette.getSecondaryText() : diPlayPalette.getPrimaryText(), true);
        textViewText.setLineSpacing(dp(3), 1.0f);
        if (z) {
            android.widget.LinearLayout linearLayoutHorizontal2 = horizontal();
            linearLayoutHorizontal2.setGravity(16);
            linearLayoutHorizontal2.addView(textViewText, new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
            f = 1.0f;
            android.widget.TextView textViewText$default2 = text$default(this, vehicleFigure.fpFetchTrailingHint(), 11, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(this.night), false, 8, null);
            textViewText$default2.setTag("zcplay-vehicle-hint-" + vehicleFigure.getIcon().name());
            textViewText$default2.setSingleLine(true);
            textViewText$default2.setIncludeFontPadding(false);
            textViewText$default2.setLineSpacing(0.0f, 1.0f);
            textViewText$default2.setGravity(8388629);
            android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginStart(dp(6));
            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            linearLayoutHorizontal2.addView(textViewText$default2, layoutParams2);
            linearLayout.addView(linearLayoutHorizontal2, params(10));
            final kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.extensionsAction;
            if (function0 != null) {
                linearLayout.setClickable(true);
                linearLayout.setFocusable(true);
                linearLayout.setBackground(new android.graphics.drawable.RippleDrawable(android.content.res.ColorStateList.valueOf(this.palette.getRipple()), null, new android.graphics.drawable.ColorDrawable(-1)));
                linearLayout.setForeground(focusRing$default(this, 0, 1, null));
                linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.settings.ZCarPlayDashboard$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view) {
                        function0.invoke();
                    }
                });
            }
        } else {
            f = 1.0f;
            linearLayout.addView(textViewText, params(10));
        }
        if (vehicleFigure.fpFetchSub().length() > 0) {
            android.widget.TextView textViewText$default3 = text$default(this, vehicleFigure.fpFetchSub(), 12, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(this.night), false, 8, null);
            textViewText$default3.setLineSpacing(dp(2), f);
            linearLayout.addView(textViewText$default3, params(4));
        }
        return linearLayout;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0109 A[PHI: r1
      0x0109: PHI (r1v51 java.lang.Integer) = (r1v20 java.lang.Integer), (r1v24 java.lang.Integer) binds: [B:9:0x0107, B:15:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    private final android.widget.LinearLayout fpOpShortcutCell(final com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut shortcut) {
        int iIntValue;
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setTag("zcplay-shortcut-" + shortcut.getIcon().name());
        linearLayout.setPadding(dp(18), dp(14), dp(18), dp(14));
        android.widget.LinearLayout linearLayoutHorizontal = horizontal();
        linearLayoutHorizontal.setGravity(16);
        linearLayoutHorizontal.addView(fpGlyphPill(shortcut.getIcon(), shortcut.fpFetchPillSlot()));
        android.widget.TextView textViewText$default = text$default(this, shortcut.getTitle(), 13, this.palette.getSecondaryText(), false, 8, null);
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(dp(10));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayoutHorizontal.addView(textViewText$default, layoutParams);
        android.widget.ImageView imageViewFpOpSymbol = fpOpSymbol(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.CHEVRON, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(this.night));
        android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(dp(13), dp(13));
        layoutParams2.setMarginStart(dp(6));
        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
        linearLayoutHorizontal.addView(imageViewFpOpSymbol, layoutParams2);
        linearLayout.addView(linearLayoutHorizontal);
        if (shortcut.getIcon() == com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.NAVIGATION) {
            linearLayout.addView(this.navigationHeadline, params(10));
            linearLayout.addView(this.navigationDetail, params(5));
        } else {
            java.lang.Integer numValueOf = java.lang.Integer.valueOf(kotlin.text.StringsKt.indexOf$default(shortcut.getValue(), (char) 65306, 0, false, 6, (java.lang.Object) null));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                numValueOf = java.lang.Integer.valueOf(kotlin.text.StringsKt.indexOf$default(shortcut.getValue(), ": ", 0, false, 6, (java.lang.Object) null));
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = -1;
                }
            }
            if (shortcut.getIcon() == com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.DISPLAY && iIntValue > 0) {
                java.lang.String strSubstring = shortcut.getValue().substring(0, iIntValue);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                java.lang.String string = kotlin.text.StringsKt.trim(strSubstring).toString();
                java.lang.String strSubstring2 = shortcut.getValue().substring(iIntValue + 1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                linearLayout.addView(text(kotlin.text.StringsKt.trim(strSubstring2).toString(), 17, this.palette.getPrimaryText(), true), params(10));
                linearLayout.addView(text$default(this, string, 12, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(this.night), false, 8, null), params(4));
            } else {
                linearLayout.addView(text(shortcut.getValue(), 17, this.palette.getPrimaryText(), true), params(10));
                if (shortcut.getIcon() == com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.AUDIO && this.copy.fpFetchSoundCapability().length() > 0) {
                    android.widget.TextView textViewText$default2 = text$default(this, this.copy.fpFetchSoundCapability(), 12, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFaintCopyTint(this.night), false, 8, null);
                    textViewText$default2.setLineSpacing(dp(3), 1.0f);
                    this.audioCapabilityView = textViewText$default2;
                    linearLayout.addView(textViewText$default2, params(5));
                }
            }
        }
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setContentDescription(shortcut.getTitle());
        linearLayout.setBackground(new android.graphics.drawable.RippleDrawable(android.content.res.ColorStateList.valueOf(this.palette.getRipple()), null, new android.graphics.drawable.ColorDrawable(-1)));
        linearLayout.setForeground(focusRing$default(this, 0, 1, null));
        linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.settings.ZCarPlayDashboard$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.shilapi.xcertplay.settings.ZCarPlayDashboard.shortcutCell$lambda$68$lambda$67(shortcut, view);
            }
        });
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shortcutCell$lambda$68$lambda$67(com.shilapi.xcertplay.settings.ZCarPlayDashboard.Shortcut shortcut, android.view.View view) {
        shortcut.fpFetchClick().invoke();
    }

    private final android.widget.LinearLayout sectionHeader(java.lang.String title, java.lang.String badge) {
        android.widget.LinearLayout linearLayoutHorizontal = horizontal();
        linearLayoutHorizontal.setGravity(16);
        linearLayoutHorizontal.setPaddingRelative(dp(4), 0, dp(4), 0);
        android.view.View view = new android.view.View(linearLayoutHorizontal.getContext());
        com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setBackground(zcplayChrome.sectionAccentBar(context, this.night));
        view.setImportantForAccessibility(2);
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(dp(3), dp(14));
        layoutParams.setMarginEnd(dp(9));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayoutHorizontal.addView(view, layoutParams);
        linearLayoutHorizontal.addView(text(title, 18, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpGroupHeadingTint(this.night), true), new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        if (badge.length() > 0) {
            android.widget.LinearLayout container = statusPill(badge, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone.GOOD).getContainer();
            android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginStart(dp(10));
            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            linearLayoutHorizontal.addView(container, layoutParams2);
        }
        return linearLayoutHorizontal;
    }

    static /* synthetic */ android.widget.LinearLayout sectionHeader$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        return zcplayDashboard.sectionHeader(str, str2);
    }

    private final android.widget.FrameLayout fpGlyphPill(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind kind, int i) {
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(getContext());
        com.shilapi.xcertplay.settings.ZCarPlayChrome.BadgeStyle badgeStyleFpQuickPillStyle = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpQuickPillStyle(this.night, i);
        com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
        android.content.Context context = frameLayout.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        frameLayout.setBackground(zcplayChrome.fpQuickPillBg(context, this.night, i));
        frameLayout.setLayoutParams(new android.widget.LinearLayout.LayoutParams(dp(32), dp(32)));
        android.widget.ImageView imageView = new android.widget.ImageView(frameLayout.getContext());
        imageView.setImageDrawable(new com.shilapi.xcertplay.settings.ZCarPlaySymbol(kind, badgeStyleFpQuickPillStyle.getIcon(), 0.0f, 0, 12, null));
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, new android.widget.FrameLayout.LayoutParams(dp(17), dp(17), 17));
        return frameLayout;
    }

    private final android.widget.LinearLayout fpReadinessLine(android.widget.ImageView imageView, java.lang.String str, android.view.View view) {
        android.widget.LinearLayout linearLayoutHorizontal = horizontal();
        linearLayoutHorizontal.setGravity(16);
        linearLayoutHorizontal.setMinimumHeight(dp(36));
        linearLayoutHorizontal.setPadding(0, dp(3), 0, dp(3));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(dp(16), dp(16));
        layoutParams.setMarginEnd(dp(9));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayoutHorizontal.addView(imageView, layoutParams);
        android.widget.TextView textViewText$default = text$default(this, str, 13, this.palette.getSecondaryText(), false, 8, null);
        textViewText$default.setSingleLine(true);
        linearLayoutHorizontal.addView(textViewText$default, new android.widget.LinearLayout.LayoutParams(-2, -2));
        linearLayoutHorizontal.addView(new android.view.View(linearLayoutHorizontal.getContext()), new android.widget.LinearLayout.LayoutParams(0, 1, 1.0f));
        android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginStart(dp(8));
        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
        linearLayoutHorizontal.addView(view, layoutParams2);
        return linearLayoutHorizontal;
    }

    private final com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews statusPill(java.lang.String initialText, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone tone) {
        android.view.View view = new android.view.View(getContext());
        android.widget.TextView textViewText = text(initialText, 11, this.palette.getSecondaryText(), true);
        textViewText.setLineSpacing(0.0f, 1.0f);
        android.widget.LinearLayout linearLayoutHorizontal = horizontal();
        linearLayoutHorizontal.setGravity(16);
        linearLayoutHorizontal.setPadding(dp(8), dp(3), dp(8), dp(3));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(dp(5), dp(5));
        layoutParams.setMarginEnd(dp(5));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayoutHorizontal.addView(view, layoutParams);
        linearLayoutHorizontal.addView(textViewText);
        com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews pillViews = new com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews(linearLayoutHorizontal, view, textViewText);
        applyPill(pillViews, initialText, tone);
        return pillViews;
    }

    private final void applyPill(com.shilapi.xcertplay.settings.ZCarPlayDashboard.PillViews pill, java.lang.String textValue, com.shilapi.xcertplay.settings.ZCarPlayChrome.PillTone tone) {
        com.shilapi.xcertplay.settings.ZCarPlayChrome.PillStyle pillStyle = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.pillStyle(this.night, tone);
        android.widget.LinearLayout container = pill.getContainer();
        com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
        android.content.Context context = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        container.setBackground(com.shilapi.xcertplay.settings.ZCarPlayChrome.pillDrawable$default(zcplayChrome, context, this.night, tone, 0, 8, null));
        android.view.View viewFpFetchDot = pill.fpFetchDot();
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(pillStyle.getText());
        viewFpFetchDot.setBackground(gradientDrawable);
        pill.getLabel().setTextColor(pillStyle.getText());
        if (kotlin.jvm.internal.Intrinsics.areEqual(pill.getLabel().getText().toString(), textValue)) {
            return;
        }
        pill.getLabel().setText(textValue);
    }

    private final android.widget.LinearLayout fpOpRecessedSurface() {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        linearLayout.setOrientation(1);
        com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
        android.content.Context context = linearLayout.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        linearLayout.setBackground(zcplayChrome.card(context, this.night));
        linearLayout.setClipToOutline(true);
        linearLayout.setElevation(dp(0));
        linearLayout.setPadding(dp(20), dp(18), dp(20), dp(18));
        return linearLayout;
    }

    private final android.view.View fpOpHairline(int i, int i2) {
        android.view.View view = new android.view.View(getContext());
        view.setBackgroundColor(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.hairlineColor(this.night));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, java.lang.Math.max(1, dp(1)));
        layoutParams.setMarginStart(dp(i));
        layoutParams.setMarginEnd(dp(i));
        layoutParams.topMargin = dp(i2);
        view.setLayoutParams(layoutParams);
        return view;
    }

    static /* synthetic */ android.view.View hairline$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, int i, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return zcplayDashboard.fpOpHairline(i, i2);
    }

    private final android.view.View fpOpVerticalHairline() {
        android.view.View view = new android.view.View(getContext());
        view.setBackgroundColor(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.hairlineColor(this.night));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(java.lang.Math.max(1, dp(1)), -1);
        layoutParams.topMargin = dp(14);
        layoutParams.bottomMargin = dp(14);
        view.setLayoutParams(layoutParams);
        return view;
    }

    private final android.widget.LinearLayout horizontal() {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        return linearLayout;
    }

    private final android.widget.TextView text(java.lang.String value, int size, int color, boolean bold) {
        android.widget.TextView textView = new android.widget.TextView(getContext());
        textView.setText(value);
        textView.setTextSize(size);
        textView.setTextColor(color);
        textView.setTypeface(android.graphics.Typeface.create(bold ? "sans-serif-medium" : "sans-serif", 0));
        textView.setLineSpacing(dp(3), 1.0f);
        textView.setGravity(8388627);
        return textView;
    }

    static /* synthetic */ android.widget.TextView text$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, java.lang.String str, int i, int i2, boolean z, int i3, java.lang.Object obj) {
        if ((i3 & 8) != 0) {
            z = false;
        }
        return zcplayDashboard.text(str, i, i2, z);
    }

    /* JADX INFO: compiled from: ZCarPlayDashboard.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$EqualHeightPairRow;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard;Landroid/content/Context;)V", "onMeasure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "widthMeasureSpec", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "heightMeasureSpec", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class EqualHeightPairRow extends android.widget.LinearLayout {
        final /* synthetic */ com.shilapi.xcertplay.settings.ZCarPlayDashboard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EqualHeightPairRow(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, android.content.Context context) {
            super(context);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = zcplayDashboard;
            setOrientation(0);
            setGravity(48);
            setBaselineAligned(false);
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                android.view.ViewGroup.LayoutParams layoutParams = getChildAt(i).getLayoutParams();
                kotlin.jvm.internal.Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((android.widget.LinearLayout.LayoutParams) layoutParams).height = -2;
            }
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            if (getChildCount() < 2) {
                return;
            }
            int childCount2 = getChildCount();
            int iMax = 0;
            for (int i2 = 0; i2 < childCount2; i2++) {
                android.view.View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8) {
                    iMax = java.lang.Math.max(iMax, childAt.getMeasuredHeight());
                }
            }
            if (iMax <= 0) {
                return;
            }
            int childCount3 = getChildCount();
            for (int i3 = 0; i3 < childCount3; i3++) {
                android.view.View childAt2 = getChildAt(i3);
                if (childAt2.getVisibility() != 8) {
                    android.view.ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((android.widget.LinearLayout.LayoutParams) layoutParams2).height = iMax;
                    childAt2.measure(android.view.View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredWidth(), 1073741824), android.view.View.MeasureSpec.makeMeasureSpec(iMax, 1073741824));
                }
            }
            setMeasuredDimension(getMeasuredWidth(), iMax + getPaddingTop() + getPaddingBottom());
        }
    }

    /* JADX INFO: compiled from: ZCarPlayDashboard.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$HeroActionsRow;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard;Landroid/content/Context;)V", "onMeasure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "widthMeasureSpec", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "heightMeasureSpec", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class HeroActionsRow extends android.widget.LinearLayout {
        final /* synthetic */ com.shilapi.xcertplay.settings.ZCarPlayDashboard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeroActionsRow(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, android.content.Context context) {
            super(context);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = zcplayDashboard;
            setOrientation(0);
            setGravity(16);
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard = this.this$0;
            int iDp = zcplayDashboard.dp((zcplayDashboard.wide || this.this$0.showHeroArt) ? 12 : 10);
            if (this.this$0.getConnectButton().getVisibility() == 0 && this.this$0.getDisconnectButton().getVisibility() == 0) {
                int iCoerceAtLeast = android.view.View.MeasureSpec.getMode(widthMeasureSpec) == 0 ? Integer.MAX_VALUE : kotlin.ranges.RangesKt.coerceAtLeast((android.view.View.MeasureSpec.getSize(widthMeasureSpec) - getPaddingLeft()) - getPaddingRight(), 0);
                int iMakeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(0, 0);
                this.this$0.getConnectButton().measure(iMakeMeasureSpec, iMakeMeasureSpec);
                this.this$0.getDisconnectButton().measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int iCoerceAtLeast2 = iCoerceAtLeast != Integer.MAX_VALUE ? kotlin.ranges.RangesKt.coerceAtLeast((iCoerceAtLeast - iDp) / 2, 0) : Integer.MAX_VALUE;
                if (this.this$0.wide || this.this$0.showHeroArt) {
                    iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtMost(java.lang.Math.max(this.this$0.getConnectButton().getMeasuredWidth(), java.lang.Math.max(this.this$0.getDisconnectButton().getMeasuredWidth(), this.this$0.dp(com.shilapi.xcertplay.settings.ZCarPlayDashboard.HERO_ACTION_MIN_WIDTH_DP))), iCoerceAtLeast2);
                }
                int iMax = java.lang.Math.max(this.this$0.getConnectButton().getMeasuredHeight(), java.lang.Math.max(this.this$0.getDisconnectButton().getMeasuredHeight(), this.this$0.dp(52)));
                android.view.ViewGroup.LayoutParams layoutParams = this.this$0.getConnectButton().getLayoutParams();
                kotlin.jvm.internal.Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                android.widget.LinearLayout.LayoutParams layoutParams2 = (android.widget.LinearLayout.LayoutParams) layoutParams;
                layoutParams2.width = iCoerceAtLeast2;
                layoutParams2.height = iMax;
                layoutParams2.weight = 0.0f;
                layoutParams2.setMarginStart(0);
                android.view.ViewGroup.LayoutParams layoutParams3 = this.this$0.getDisconnectButton().getLayoutParams();
                kotlin.jvm.internal.Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                android.widget.LinearLayout.LayoutParams layoutParams4 = (android.widget.LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.width = iCoerceAtLeast2;
                layoutParams4.height = iMax;
                layoutParams4.weight = 0.0f;
                layoutParams4.setMarginStart(iDp);
            } else {
                android.view.ViewGroup.LayoutParams layoutParams5 = this.this$0.getConnectButton().getLayoutParams();
                kotlin.jvm.internal.Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                android.widget.LinearLayout.LayoutParams layoutParams6 = (android.widget.LinearLayout.LayoutParams) layoutParams5;
                com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard2 = this.this$0;
                layoutParams6.width = (zcplayDashboard2.wide || zcplayDashboard2.showHeroArt) ? -2 : -1;
                layoutParams6.height = zcplayDashboard2.dp(52);
                layoutParams6.weight = 0.0f;
                layoutParams6.setMarginStart(0);
            }
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private final android.widget.Button fpHeroMainOp(java.lang.String str, final kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        android.widget.Button button = new android.widget.Button(getContext());
        button.setText(str);
        button.setAllCaps(false);
        button.setIncludeFontPadding(false);
        button.setSingleLine(true);
        button.setTextSize(15.0f);
        button.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        button.setTextColor(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFetchHeroMainCopyTint());
        button.setMinHeight(dp(52));
        button.setMinimumHeight(dp(52));
        button.setMinWidth(dp(HERO_ACTION_MIN_WIDTH_DP));
        button.setMinimumWidth(dp(HERO_ACTION_MIN_WIDTH_DP));
        int iDp = dp(this.wide ? 20 : 14);
        button.setPadding(iDp, dp(10), iDp, dp(10));
        button.setStateListAnimator(null);
        if (this.wide || this.showHeroArt) {
            int iDp2 = dp(18);
            com.shilapi.xcertplay.settings.ZCarPlaySymbol zcplaySymbol = new com.shilapi.xcertplay.settings.ZCarPlaySymbol(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind.CARPLAY, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFetchHeroMainCopyTint(), 0.0f, iDp2, 4, null);
            zcplaySymbol.setBounds(0, 0, iDp2, iDp2);
            button.setCompoundDrawablesRelativeWithIntrinsicBounds(zcplaySymbol, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null);
            button.setCompoundDrawablePadding(dp(8));
        }
        android.content.res.ColorStateList colorStateListValueOf = android.content.res.ColorStateList.valueOf(this.palette.getRipple());
        com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
        android.content.Context context = button.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        button.setBackground(new android.graphics.drawable.RippleDrawable(colorStateListValueOf, zcplayChrome.fpHeroMainFill(context, 14), null));
        button.setForeground(focusRing$default(this, 0, 1, null));
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.settings.ZCarPlayDashboard$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                function0.invoke();
            }
        });
        return button;
    }

    private final android.widget.Button fpHeroSubOp(java.lang.String str, final kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        android.widget.Button button = new android.widget.Button(getContext());
        button.setText(str);
        button.setAllCaps(false);
        button.setIncludeFontPadding(false);
        button.setSingleLine(true);
        button.setTextSize(15.0f);
        button.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        button.setTextColor(this.palette.getPrimaryText());
        button.setMinHeight(dp(52));
        button.setMinimumHeight(dp(52));
        button.setMinWidth(dp(HERO_ACTION_MIN_WIDTH_DP));
        button.setMinimumWidth(dp(HERO_ACTION_MIN_WIDTH_DP));
        int iDp = dp(this.wide ? 20 : 14);
        button.setPadding(iDp, dp(10), iDp, dp(10));
        button.setStateListAnimator(null);
        android.content.res.ColorStateList colorStateListValueOf = android.content.res.ColorStateList.valueOf(this.palette.getRipple());
        com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
        android.content.Context context = button.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        button.setBackground(new android.graphics.drawable.RippleDrawable(colorStateListValueOf, zcplayChrome.fpSubCtrl(context, this.night, 14), null));
        button.setForeground(focusRing$default(this, 0, 1, null));
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.settings.ZCarPlayDashboard$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                function0.invoke();
            }
        });
        return button;
    }

    private final android.widget.Button fpNodePillOp(java.lang.String str, final kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        android.widget.Button button = new android.widget.Button(getContext());
        button.setText(str);
        button.setAllCaps(false);
        button.setIncludeFontPadding(false);
        button.setTextSize(13.0f);
        button.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        button.setTextColor(this.palette.getPrimaryText());
        button.setMinHeight(dp(44));
        button.setMinimumHeight(dp(44));
        button.setPadding(dp(12), dp(8), dp(12), dp(8));
        button.setStateListAnimator(null);
        android.content.res.ColorStateList colorStateListValueOf = android.content.res.ColorStateList.valueOf(this.palette.getRipple());
        com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
        android.content.Context context = button.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        button.setBackground(new android.graphics.drawable.RippleDrawable(colorStateListValueOf, zcplayChrome.subtlePillButton(context, this.night, 12), null));
        button.setForeground(fpSelRing(12));
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.settings.ZCarPlayDashboard$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                function0.invoke();
            }
        });
        return button;
    }

    private final android.widget.ImageView fpOpSymbol(com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind kind, int i) {
        android.widget.ImageView imageView = new android.widget.ImageView(getContext());
        imageView.setImageDrawable(new com.shilapi.xcertplay.settings.ZCarPlaySymbol(kind, i, 0.0f, 0, 12, null));
        imageView.setImportantForAccessibility(2);
        return imageView;
    }

    static /* synthetic */ android.widget.ImageView symbol$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, com.shilapi.xcertplay.settings.ZCarPlaySymbol.Kind kind, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = zcplayDashboard.palette.getAccent();
        }
        return zcplayDashboard.fpOpSymbol(kind, i);
    }

    static /* synthetic */ android.graphics.drawable.StateListDrawable focusRing$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 14;
        }
        return zcplayDashboard.fpSelRing(i);
    }

    private final android.graphics.drawable.StateListDrawable fpSelRing(int i) {
        android.graphics.drawable.StateListDrawable stateListDrawable = new android.graphics.drawable.StateListDrawable();
        int[] iArr = {android.R.attr.state_focused};
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(dp(i));
        gradientDrawable.setStroke(dp(3), this.palette.fpFetchSelRing());
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        stateListDrawable.addState(iArr, gradientDrawable);
        return stateListDrawable;
    }

    private final android.widget.LinearLayout.LayoutParams fpHeroOpParams(boolean z) {
        if (this.wide || this.showHeroArt) {
            android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
            if (!z) {
                layoutParams.setMarginStart(dp(12));
            }
            return layoutParams;
        }
        android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
        if (!z) {
            layoutParams2.setMarginStart(dp(10));
        }
        return layoutParams2;
    }

    static /* synthetic */ android.widget.LinearLayout.LayoutParams params$default(com.shilapi.xcertplay.settings.ZCarPlayDashboard zcplayDashboard, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return zcplayDashboard.params(i);
    }

    private final android.widget.LinearLayout.LayoutParams params(int top) {
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(top);
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int dp(int value) {
        com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
        android.content.Context context = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return zcplayChrome.dp(context, value);
    }

    /* JADX INFO: compiled from: ZCarPlayDashboard.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b \b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/settings/ZCarPlayDashboard$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "HERO_WEIGHT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "HERO_ART_MIN_WIDTH_DP", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEVICE_TWO_BTN_MIN_WIDTH_DP", "HERO_SP", "TITLE_WIDE_SP", "TITLE_COMPACT_SP", "DEVICE_NAME_SP", "VEHICLE_VALUE_SP", "VEHICLE_MULTI_VALUE_SP", "VEHICLE_HINT_SP", "TRAY_VALUE_SP", "SECTION_SP", "BODY_SP", "HERO_ACTION_SP", "HERO_ACTION_MIN_WIDTH_DP", "SMALL_SP", "CAPTION_SP", "DEVICE_BTN_SP", "FOOTER_SP", "PILL_SP", "EYEBROW_SP", "BADGE_DP", "BADGE_ICON_DP", "DEVICE_BTN_HEIGHT_DP", "DEVICE_BTN_RADIUS_DP", "HERO_COPY_TOP_DP", "HERO_ACTION_GAP_DP", "SECTION_TOP_GAP_DP", "ACTION_INSET_DP", "COMPACT_ACTION_INSET_DP", "ACTION_VERTICAL_INSET_DP", "LINE_GAP_DP", "FOCUS_RING_DP", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
