package com.zcplay.plugin.sdk;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PluginSettingsContract.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginSettingsContributor;", "", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "contributeSettings", "", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "anchor", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "context", "Landroid/content/Context;", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PluginSettingsContributor {
    List<PluginSettingsItem> contributeSettings(PluginSettingsAnchor anchor, Context context);

    String getExtensionId();
}
