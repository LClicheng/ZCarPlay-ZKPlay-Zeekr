package com.shilapi.xcertplay.settings;

/* JADX INFO: compiled from: ConnectionSettingsSection.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\rJ4\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\rJ:\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00152\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\r¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/settings/ConnectionSettingsSection;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "createMfiTargetChoice", "Lcom/shilapi/xcertplay/settings/SettingsWidgets$ChoiceRowResult;", "Lcom/shilapi/xcertplay/orchestration/MfiTarget;", "context", "Landroid/content/Context;", "selected", "theme", "Lcom/shilapi/xcertplay/settings/SettingsTheme;", "onSelected", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "createWirelessCarPlayRow", "Lcom/shilapi/xcertplay/settings/SettingsWidgets$SwitchRowResult;", "checked", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onChanged", "createHotspotModeChoice", "Lcom/shilapi/xcertplay/orchestration/WirelessHotspotMode;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConnectionSettingsSection {
    public static final com.shilapi.xcertplay.settings.ConnectionSettingsSection INSTANCE = new com.shilapi.xcertplay.settings.ConnectionSettingsSection();

    private ConnectionSettingsSection() {
    }

    public static /* synthetic */ com.shilapi.xcertplay.settings.SettingsWidgets.ChoiceRowResult createMfiTargetChoice$default(com.shilapi.xcertplay.settings.ConnectionSettingsSection connectionSettingsSection, android.content.Context context, com.shilapi.xcertplay.orchestration.MfiTarget mfiTarget, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            settingsTheme = com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY;
        }
        return connectionSettingsSection.fpSpawnMfiDestChoice(context, mfiTarget, settingsTheme, function1);
    }

    public final com.shilapi.xcertplay.settings.SettingsWidgets.ChoiceRowResult<com.shilapi.xcertplay.orchestration.MfiTarget> fpSpawnMfiDestChoice(android.content.Context context, com.shilapi.xcertplay.orchestration.MfiTarget mfiTarget, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.orchestration.MfiTarget, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiTarget, "selected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settingsTheme, "theme");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onSelected");
        com.shilapi.xcertplay.settings.SettingsWidgets settingsWidgets = com.shilapi.xcertplay.settings.SettingsWidgets.INSTANCE;
        java.lang.String string = context.getString(com.shilapi.xcertplay.host.R.string.mfi_certificate_signing_target);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return settingsWidgets.fpSpawnChoiceLine(context, string, kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[]{kotlin.TuplesKt.to(com.shilapi.xcertplay.orchestration.MfiTarget.LOCAL, context.getString(com.shilapi.xcertplay.host.R.string.local_offline)), kotlin.TuplesKt.to(com.shilapi.xcertplay.orchestration.MfiTarget.USB_CH341, context.getString(com.shilapi.xcertplay.host.R.string.usb_ch341))}), mfiTarget, settingsTheme, function1);
    }

    public static /* synthetic */ com.shilapi.xcertplay.settings.SettingsWidgets.SwitchRowResult createWirelessCarPlayRow$default(com.shilapi.xcertplay.settings.ConnectionSettingsSection connectionSettingsSection, android.content.Context context, boolean z, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            settingsTheme = com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY;
        }
        return connectionSettingsSection.fpSpawnRadioAutoStreamLine(context, z, settingsTheme, function1);
    }

    public final com.shilapi.xcertplay.settings.SettingsWidgets.SwitchRowResult fpSpawnRadioAutoStreamLine(android.content.Context context, boolean z, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settingsTheme, "theme");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onChanged");
        com.shilapi.xcertplay.settings.SettingsWidgets settingsWidgets = com.shilapi.xcertplay.settings.SettingsWidgets.INSTANCE;
        java.lang.String string = context.getString(com.shilapi.xcertplay.host.R.string.wireless_carplay_2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        java.lang.String string2 = context.getString(com.shilapi.xcertplay.host.R.string.wireless_carplay_transport);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        java.lang.String string3 = context.getString(com.shilapi.xcertplay.host.R.string.wireless_carplay_transport);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return settingsWidgets.fpSpawnSwitchLine(context, string, string2, z, (64 & 16) != 0 ? com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY : settingsTheme, (64 & 32) != 0 ? string : string3, (64 & 64) != 0, (64 & 128) != 0 ? 18.0f : settingsTheme.getIsOverlay() ? 20.0f : 18.0f, function1);
    }

    public static /* synthetic */ com.shilapi.xcertplay.settings.SettingsWidgets.ChoiceRowResult createHotspotModeChoice$default(com.shilapi.xcertplay.settings.ConnectionSettingsSection connectionSettingsSection, android.content.Context context, com.shilapi.xcertplay.orchestration.WirelessHotspotMode wirelessHotspotMode, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            settingsTheme = com.shilapi.xcertplay.settings.SettingsTheme.OVERLAY;
        }
        return connectionSettingsSection.fpSpawnApProfileChoice(context, wirelessHotspotMode, settingsTheme, function1);
    }

    public final com.shilapi.xcertplay.settings.SettingsWidgets.ChoiceRowResult<com.shilapi.xcertplay.orchestration.WirelessHotspotMode> fpSpawnApProfileChoice(android.content.Context context, com.shilapi.xcertplay.orchestration.WirelessHotspotMode wirelessHotspotMode, com.shilapi.xcertplay.settings.SettingsTheme settingsTheme, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.orchestration.WirelessHotspotMode, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wirelessHotspotMode, "selected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settingsTheme, "theme");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onSelected");
        java.util.List listCreateListBuilder = kotlin.collections.CollectionsKt.createListBuilder();
        listCreateListBuilder.add(kotlin.TuplesKt.to(com.shilapi.xcertplay.orchestration.WirelessHotspotMode.MANUAL, context.getString(com.shilapi.xcertplay.host.R.string.settings_built_in_car_hotspot_recommended)));
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            listCreateListBuilder.add(kotlin.TuplesKt.to(com.shilapi.xcertplay.orchestration.WirelessHotspotMode.WIFI_P2P, context.getString(com.shilapi.xcertplay.host.R.string.wi_fi_p2p_5_ghz)));
        }
        listCreateListBuilder.add(kotlin.TuplesKt.to(com.shilapi.xcertplay.orchestration.WirelessHotspotMode.EXISTING_WIFI, context.getString(com.shilapi.xcertplay.host.R.string.existing_wifi_title)));
        java.util.List listBuild = kotlin.collections.CollectionsKt.build(listCreateListBuilder);
        com.shilapi.xcertplay.settings.SettingsWidgets settingsWidgets = com.shilapi.xcertplay.settings.SettingsWidgets.INSTANCE;
        java.lang.String string = context.getString(com.shilapi.xcertplay.host.R.string.wi_fi_session);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return settingsWidgets.fpSpawnChoiceLine(context, string, listBuild, wirelessHotspotMode, settingsTheme, function1);
    }
}
