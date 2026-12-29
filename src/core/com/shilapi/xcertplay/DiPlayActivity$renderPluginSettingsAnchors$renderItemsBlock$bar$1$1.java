package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\f"}, d2 = {"com/shilapi/xcertplay/DiPlayActivity$renderPluginSettingsAnchors$renderItemsBlock$bar$1$1", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "onProgressChanged", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sb", "Landroid/widget/SeekBar;", "p", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fromUser", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onStartTrackingTouch", "onStopTrackingTouch", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiPlayActivity$renderPluginSettingsAnchors$renderItemsBlock$bar$1$1 implements android.widget.SeekBar.OnSeekBarChangeListener {
    final /* synthetic */ com.zcplay.plugin.sdk.PluginSettingsItem $item;
    final /* synthetic */ android.widget.TextView $valueLabel;
    final /* synthetic */ com.shilapi.xcertplay.DiPlayActivity this$0;

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(android.widget.SeekBar sb) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(android.widget.SeekBar sb) {
    }

    DiPlayActivity$renderPluginSettingsAnchors$renderItemsBlock$bar$1$1(com.zcplay.plugin.sdk.PluginSettingsItem pluginSettingsItem, android.widget.TextView textView, com.shilapi.xcertplay.DiPlayActivity diPlayActivity) {
        this.$item = pluginSettingsItem;
        this.$valueLabel = textView;
        this.this$0 = diPlayActivity;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(android.widget.SeekBar sb, int p, boolean fromUser) {
        final int min = this.$item.getMin() + p;
        this.$valueLabel.setText(this.$item.getTitle() + "：" + min + this.$item.getUnitSuffix());
        if (fromUser) {
            com.shilapi.xcertplay.DiPlayActivity diPlayActivity = this.this$0;
            java.lang.String extensionId = this.$item.getExtensionId();
            java.lang.String key = this.$item.getKey();
            final com.zcplay.plugin.sdk.PluginSettingsItem pluginSettingsItem = this.$item;
            diPlayActivity.fpRunModPrefCb(extensionId, key, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.DiPlayActivity$renderPluginSettingsAnchors$renderItemsBlock$bar$1$1$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.DiPlayActivity$renderPluginSettingsAnchors$renderItemsBlock$bar$1$1.onProgressChanged$lambda$0(pluginSettingsItem, min);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onProgressChanged$lambda$0(com.zcplay.plugin.sdk.PluginSettingsItem pluginSettingsItem, int i) {
        ((com.zcplay.plugin.sdk.PluginSettingsItem.SliderItem) pluginSettingsItem).getOnChanged().invoke(java.lang.Integer.valueOf(i));
        return kotlin.Unit.INSTANCE;
    }
}
