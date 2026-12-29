package com.shilapi.xcertplay.settings;

/* JADX INFO: compiled from: SettingsTheme.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBQ\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/settings/SettingsTheme;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isOverlay", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "textPrimary", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "textSecondary", "accent", "accentTrack", "trackOff", "buttonText", "ripple", "focusRing", "<init>", "(ZIIIIIIII)V", "()Z", "getTextPrimary", "()I", "getTextSecondary", "getAccent", "getAccentTrack", "getTrackOff", "getButtonText", "getRipple", "getFocusRing", "dp", "context", "Landroid/content/Context;", "value", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SettingsTheme {
    public static final com.shilapi.xcertplay.settings.SettingsTheme CARD;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.settings.SettingsTheme.Companion INSTANCE;
    public static final com.shilapi.xcertplay.settings.SettingsTheme OVERLAY;
    public static final java.util.List<com.shilapi.xcertplay.settings.SettingsTheme> entries;
    private final int accent;
    private final int accentTrack;
    private final int buttonText;
    private final int focusRing;
    private final boolean isOverlay;
    private final int ripple;
    private final int textPrimary;
    private final int textSecondary;
    private final int trackOff;

    public /* synthetic */ SettingsTheme(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(z, i, i2, i3, i4, i5, i6, i7, i8);
    }

    private SettingsTheme(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.isOverlay = z;
        this.textPrimary = i;
        this.textSecondary = i2;
        this.accent = i3;
        this.accentTrack = i4;
        this.trackOff = i5;
        this.buttonText = i6;
        this.ripple = i7;
        this.focusRing = i8;
    }

    /* JADX INFO: renamed from: fpVerifyLayer, reason: from getter */
    public final boolean getIsOverlay() {
        return this.isOverlay;
    }

    /* JADX INFO: renamed from: fpFetchCopyMain, reason: from getter */
    public final int getTextPrimary() {
        return this.textPrimary;
    }

    /* JADX INFO: renamed from: fpFetchCopySub, reason: from getter */
    public final int getTextSecondary() {
        return this.textSecondary;
    }

    public final int getAccent() {
        return this.accent;
    }

    /* JADX INFO: renamed from: fpFetchAccentTrack, reason: from getter */
    public final int getAccentTrack() {
        return this.accentTrack;
    }

    /* JADX INFO: renamed from: fpFetchTrackOff, reason: from getter */
    public final int getTrackOff() {
        return this.trackOff;
    }

    /* JADX INFO: renamed from: fpFetchCtrlCopy, reason: from getter */
    public final int getButtonText() {
        return this.buttonText;
    }

    public final int getRipple() {
        return this.ripple;
    }

    /* JADX INFO: renamed from: fpFetchSelRing, reason: from getter */
    public final int getFocusRing() {
        return this.focusRing;
    }

    public final int dp(android.content.Context context, int value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return (int) (value * context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: compiled from: SettingsTheme.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u000eR\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/settings/SettingsTheme$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "CARD", "Lcom/shilapi/xcertplay/settings/SettingsTheme;", "OVERLAY", "entries", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "card", "palette", "Lcom/shilapi/xcertplay/DiPlayPalette;", "card$common", "overlay", "overlay$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.settings.SettingsTheme card$common(com.shilapi.xcertplay.DiPlayPalette palette) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(palette, "palette");
            return new com.shilapi.xcertplay.settings.SettingsTheme(false, palette.getPrimaryText(), palette.getSecondaryText(), palette.getAccent(), palette.fpFetchAccentTrack(), palette.fpFetchTrackOff(), palette.getOnAccent(), palette.getRipple(), palette.fpFetchSelRing(), null);
        }

        public final com.shilapi.xcertplay.settings.SettingsTheme overlay$common(com.shilapi.xcertplay.DiPlayPalette palette) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(palette, "palette");
            return new com.shilapi.xcertplay.settings.SettingsTheme(true, palette.fpFetchLayerMainCopy(), palette.fpFetchLayerSubCopy(), palette.fpFetchLayerAccent(), palette.fpFetchLayerAccentTrack(), palette.fpFetchLayerTrackOff(), palette.fpFetchLayerOnAccent(), palette.getRipple(), palette.fpFetchSelRing(), null);
        }
    }

    static {
        com.shilapi.xcertplay.settings.SettingsTheme.Companion companion = new com.shilapi.xcertplay.settings.SettingsTheme.Companion(null);
        INSTANCE = companion;
        com.shilapi.xcertplay.settings.SettingsTheme settingsThemeCard$common = companion.card$common(com.shilapi.xcertplay.DiPlayPalette.INSTANCE.fpFetchDark());
        CARD = settingsThemeCard$common;
        com.shilapi.xcertplay.settings.SettingsTheme settingsThemeOverlay$common = companion.overlay$common(com.shilapi.xcertplay.DiPlayPalette.INSTANCE.fpFetchDark());
        OVERLAY = settingsThemeOverlay$common;
        entries = kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.settings.SettingsTheme[]{settingsThemeCard$common, settingsThemeOverlay$common});
    }
}
