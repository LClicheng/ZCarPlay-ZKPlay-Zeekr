package com.shilapi.xcertplay.settings;

/* JADX INFO: compiled from: DisplaySettingsSection.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\rJ4\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\rJ4\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\rJ4\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\r¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/settings/DisplaySettingsSection;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "createResolutionSlider", "Lcom/shilapi/xcertplay/settings/SettingsWidgets$ResolutionSliderResult;", "context", "Landroid/content/Context;", "initialPercent", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "theme", "Lcom/shilapi/xcertplay/settings/SettingsTheme;", "onPercentChanged", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "createHevcRow", "Lcom/shilapi/xcertplay/settings/SettingsWidgets$SwitchRowResult;", "checked", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onChanged", "createSoftwareHevcRow", "createRightHandDriveRow", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisplaySettingsSection {
    public static final com.shilapi.xcertplay.settings.DisplaySettingsSection INSTANCE = new com.shilapi.xcertplay.settings.DisplaySettingsSection();

    private DisplaySettingsSection() {
    }

    public static /* synthetic */ com.shilapi.xcertplay.settings.SettingsWidgets.ResolutionSliderResult createResolutionSlider$default(com.shilapi.xcertplay.settings.DisplaySettingsSection displaySettingsSection, android.content.Context context, int i, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1 function1, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            settingsTheme = com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY;
        }
        return displaySettingsSection.fpSpawnResolutionSlider(context, i, settingsTheme, function1);
    }

    public final com.shilapi.xcertplay.settings.SettingsWidgets.ResolutionSliderResult fpSpawnResolutionSlider(android.content.Context context, int i, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settingsTheme, "theme");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onPercentChanged");
        return com.shilapi.xcertplay.settings.SettingsWidgets.INSTANCE.fpSpawnResolutionSlider(context, i, settingsTheme, function1);
    }

    public static /* synthetic */ com.shilapi.xcertplay.settings.SettingsWidgets.SwitchRowResult createHevcRow$default(com.shilapi.xcertplay.settings.DisplaySettingsSection displaySettingsSection, android.content.Context context, boolean z, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            settingsTheme = com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY;
        }
        return displaySettingsSection.fpSpawnHevcLine(context, z, settingsTheme, function1);
    }

    public final com.shilapi.xcertplay.settings.SettingsWidgets.SwitchRowResult fpSpawnHevcLine(android.content.Context context, boolean z, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        java.lang.String string;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settingsTheme, "theme");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onChanged");
        com.shilapi.xcertplay.settings.SettingsWidgets settingsWidgets = com.shilapi.xcertplay.settings.SettingsWidgets.INSTANCE;
        if (settingsTheme.getIsOverlay()) {
            string = "HEVC (H.265)";
        } else {
            string = context.getString(com.shilapi.xcertplay.host.R.string.efficient_video);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        java.lang.String string2 = settingsTheme.getIsOverlay() ? context.getString(com.shilapi.xcertplay.host.R.string.hevc_h_265_video_transport) : context.getString(com.shilapi.xcertplay.host.R.string.use_hevc_leave_off_for_the_widest_head_unit_compatibility);
        kotlin.jvm.internal.Intrinsics.checkNotNull(string2);
        java.lang.String string3 = settingsTheme.getIsOverlay() ? context.getString(com.shilapi.xcertplay.host.R.string.hevc_h_265_video_transport) : context.getString(com.shilapi.xcertplay.host.R.string.efficient_video);
        kotlin.jvm.internal.Intrinsics.checkNotNull(string3);
        return settingsWidgets.fpSpawnSwitchLine(context, string, string2, z, (64 & 16) != 0 ? com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY : settingsTheme, (64 & 32) != 0 ? string : string3, (64 & 64) != 0, (64 & 128) != 0 ? 18.0f : settingsTheme.getIsOverlay() ? 20.0f : 18.0f, function1);
    }

    public static /* synthetic */ com.shilapi.xcertplay.settings.SettingsWidgets.SwitchRowResult createSoftwareHevcRow$default(com.shilapi.xcertplay.settings.DisplaySettingsSection displaySettingsSection, android.content.Context context, boolean z, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            settingsTheme = com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY;
        }
        return displaySettingsSection.fpSpawnSoftwareHevcLine(context, z, settingsTheme, function1);
    }

    public final com.shilapi.xcertplay.settings.SettingsWidgets.SwitchRowResult fpSpawnSoftwareHevcLine(android.content.Context context, boolean z, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settingsTheme, "theme");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onChanged");
        com.shilapi.xcertplay.settings.SettingsWidgets settingsWidgets = com.shilapi.xcertplay.settings.SettingsWidgets.INSTANCE;
        java.lang.String string = context.getString(com.shilapi.xcertplay.host.R.string.hevc_software_decoder);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        java.lang.String string2 = context.getString(com.shilapi.xcertplay.host.R.string.use_software_hevc_decoder);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        java.lang.String string3 = context.getString(com.shilapi.xcertplay.host.R.string.use_software_hevc_decoder);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return settingsWidgets.fpSpawnSwitchLine(context, string, string2, z, (64 & 16) != 0 ? com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY : settingsTheme, (64 & 32) != 0 ? string : string3, (64 & 64) != 0, (64 & 128) != 0 ? 18.0f : settingsTheme.getIsOverlay() ? 20.0f : 18.0f, function1);
    }

    public static /* synthetic */ com.shilapi.xcertplay.settings.SettingsWidgets.SwitchRowResult createRightHandDriveRow$default(com.shilapi.xcertplay.settings.DisplaySettingsSection displaySettingsSection, android.content.Context context, boolean z, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            settingsTheme = com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY;
        }
        return displaySettingsSection.fpSpawnRhHandDriveLine(context, z, settingsTheme, function1);
    }

    public final com.shilapi.xcertplay.settings.SettingsWidgets.SwitchRowResult fpSpawnRhHandDriveLine(android.content.Context context, boolean z, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settingsTheme, "theme");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onChanged");
        com.shilapi.xcertplay.settings.SettingsWidgets settingsWidgets = com.shilapi.xcertplay.settings.SettingsWidgets.INSTANCE;
        java.lang.String string = context.getString(com.shilapi.xcertplay.host.R.string.right_hand_drive);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        java.lang.String string2 = context.getString(com.shilapi.xcertplay.host.R.string.place_carplay_s_controls_closer_to_the_driver);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        java.lang.String string3 = context.getString(com.shilapi.xcertplay.host.R.string.right_hand_drive);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return settingsWidgets.fpSpawnSwitchLine(context, string, string2, z, (64 & 16) != 0 ? com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY : settingsTheme, (64 & 32) != 0 ? string : string3, (64 & 64) != 0, (64 & 128) != 0 ? 18.0f : 0.0f, function1);
    }
}
