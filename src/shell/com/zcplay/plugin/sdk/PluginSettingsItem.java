package com.zcplay.plugin.sdk;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;
import org.bouncycastle.i18n.MessageBundle;

/* JADX INFO: compiled from: PluginSettingsContract.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0012\u0013\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0012\u0010\f\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0004\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "", "<init>", "()V", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "key", "getKey", MessageBundle.TITLE_ENTRY, "getTitle", ErrorBundle.SUMMARY_ENTRY, "getSummary", "order", "", "getOrder", "()I", "ToggleItem", "SingleChoiceItem", "SliderItem", "ActionItem", "Lcom/zcplay/plugin/sdk/PluginSettingsItem$ActionItem;", "Lcom/zcplay/plugin/sdk/PluginSettingsItem$SingleChoiceItem;", "Lcom/zcplay/plugin/sdk/PluginSettingsItem$SliderItem;", "Lcom/zcplay/plugin/sdk/PluginSettingsItem$ToggleItem;", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PluginSettingsItem {
    public /* synthetic */ PluginSettingsItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getExtensionId();

    public abstract String getKey();

    public abstract int getOrder();

    public abstract String getSummary();

    public abstract String getTitle();

    private PluginSettingsItem() {
    }

    /* JADX INFO: compiled from: PluginSettingsContract.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003Je\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0013\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u000bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginSettingsItem$ToggleItem;", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "extensionId", "", "key", MessageBundle.TITLE_ENTRY, ErrorBundle.SUMMARY_ENTRY, "checked", "", "enabled", "order", "", "onChanged", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILkotlin/jvm/functions/Function1;)V", "getExtensionId", "()Ljava/lang/String;", "getKey", "getTitle", "getSummary", "getChecked", "()Z", "getEnabled", "getOrder", "()I", "getOnChanged", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ToggleItem extends PluginSettingsItem {
        private final boolean checked;
        private final boolean enabled;
        private final String extensionId;
        private final String key;
        private final Function1<Boolean, Unit> onChanged;
        private final int order;
        private final String summary;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ToggleItem copy$default(ToggleItem toggleItem, String str, String str2, String str3, String str4, boolean z, boolean z2, int i, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = toggleItem.extensionId;
            }
            if ((i2 & 2) != 0) {
                str2 = toggleItem.key;
            }
            if ((i2 & 4) != 0) {
                str3 = toggleItem.title;
            }
            if ((i2 & 8) != 0) {
                str4 = toggleItem.summary;
            }
            if ((i2 & 16) != 0) {
                z = toggleItem.checked;
            }
            if ((i2 & 32) != 0) {
                z2 = toggleItem.enabled;
            }
            if ((i2 & 64) != 0) {
                i = toggleItem.order;
            }
            if ((i2 & 128) != 0) {
                function1 = toggleItem.onChanged;
            }
            int i3 = i;
            Function1 function2 = function1;
            boolean z3 = z;
            boolean z4 = z2;
            return toggleItem.copy(str, str2, str3, str4, z3, z4, i3, function2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExtensionId() {
            return this.extensionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        public final Function1<Boolean, Unit> component8() {
            return this.onChanged;
        }

        public final ToggleItem copy(String extensionId, String key, String title, String summary, boolean checked, boolean enabled, int order, Function1<? super Boolean, Unit> onChanged) {
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(onChanged, "onChanged");
            return new ToggleItem(extensionId, key, title, summary, checked, enabled, order, onChanged);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToggleItem)) {
                return false;
            }
            ToggleItem toggleItem = (ToggleItem) other;
            return Intrinsics.areEqual(this.extensionId, toggleItem.extensionId) && Intrinsics.areEqual(this.key, toggleItem.key) && Intrinsics.areEqual(this.title, toggleItem.title) && Intrinsics.areEqual(this.summary, toggleItem.summary) && this.checked == toggleItem.checked && this.enabled == toggleItem.enabled && this.order == toggleItem.order && Intrinsics.areEqual(this.onChanged, toggleItem.onChanged);
        }

        public int hashCode() {
            return (((((((((((((this.extensionId.hashCode() * 31) + this.key.hashCode()) * 31) + this.title.hashCode()) * 31) + this.summary.hashCode()) * 31) + Boolean.hashCode(this.checked)) * 31) + Boolean.hashCode(this.enabled)) * 31) + Integer.hashCode(this.order)) * 31) + this.onChanged.hashCode();
        }

        public String toString() {
            return "ToggleItem(extensionId=" + this.extensionId + ", key=" + this.key + ", title=" + this.title + ", summary=" + this.summary + ", checked=" + this.checked + ", enabled=" + this.enabled + ", order=" + this.order + ", onChanged=" + this.onChanged + ")";
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getExtensionId() {
            return this.extensionId;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getKey() {
            return this.key;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getTitle() {
            return this.title;
        }

        public /* synthetic */ ToggleItem(String str, String str2, String str3, String str4, boolean z, boolean z2, int i, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i2 & 8) != 0 ? "" : str4, z, (i2 & 32) != 0 ? true : z2, (i2 & 64) != 0 ? 100 : i, function1);
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getSummary() {
            return this.summary;
        }

        public final boolean getChecked() {
            return this.checked;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public int getOrder() {
            return this.order;
        }

        public final Function1<Boolean, Unit> getOnChanged() {
            return this.onChanged;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ToggleItem(String extensionId, String key, String title, String summary, boolean z, boolean z2, int i, Function1<? super Boolean, Unit> onChanged) {
            super(null);
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(onChanged, "onChanged");
            this.extensionId = extensionId;
            this.key = key;
            this.title = title;
            this.summary = summary;
            this.checked = z;
            this.enabled = z2;
            this.order = i;
            this.onChanged = onChanged;
        }
    }

    /* JADX INFO: compiled from: PluginSettingsContract.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\u0015\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003Ju\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\u000eHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginSettingsItem$SingleChoiceItem;", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "extensionId", "", "key", MessageBundle.TITLE_ENTRY, ErrorBundle.SUMMARY_ENTRY, "options", "", "Lcom/zcplay/plugin/sdk/PluginChoiceOption;", "selectedValue", "enabled", "", "order", "", "onSelected", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZILkotlin/jvm/functions/Function1;)V", "getExtensionId", "()Ljava/lang/String;", "getKey", "getTitle", "getSummary", "getOptions", "()Ljava/util/List;", "getSelectedValue", "getEnabled", "()Z", "getOrder", "()I", "getOnSelected", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SingleChoiceItem extends PluginSettingsItem {
        private final boolean enabled;
        private final String extensionId;
        private final String key;
        private final Function1<String, Unit> onSelected;
        private final List<PluginChoiceOption> options;
        private final int order;
        private final String selectedValue;
        private final String summary;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SingleChoiceItem copy$default(SingleChoiceItem singleChoiceItem, String str, String str2, String str3, String str4, List list, String str5, boolean z, int i, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = singleChoiceItem.extensionId;
            }
            if ((i2 & 2) != 0) {
                str2 = singleChoiceItem.key;
            }
            if ((i2 & 4) != 0) {
                str3 = singleChoiceItem.title;
            }
            if ((i2 & 8) != 0) {
                str4 = singleChoiceItem.summary;
            }
            if ((i2 & 16) != 0) {
                list = singleChoiceItem.options;
            }
            if ((i2 & 32) != 0) {
                str5 = singleChoiceItem.selectedValue;
            }
            if ((i2 & 64) != 0) {
                z = singleChoiceItem.enabled;
            }
            if ((i2 & 128) != 0) {
                i = singleChoiceItem.order;
            }
            if ((i2 & 256) != 0) {
                function1 = singleChoiceItem.onSelected;
            }
            int i3 = i;
            Function1 function2 = function1;
            String str6 = str5;
            boolean z2 = z;
            List list2 = list;
            String str7 = str3;
            return singleChoiceItem.copy(str, str2, str7, str4, list2, str6, z2, i3, function2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExtensionId() {
            return this.extensionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        public final List<PluginChoiceOption> component5() {
            return this.options;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSelectedValue() {
            return this.selectedValue;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        public final Function1<String, Unit> component9() {
            return this.onSelected;
        }

        public final SingleChoiceItem copy(String extensionId, String key, String title, String summary, List<PluginChoiceOption> options, String selectedValue, boolean enabled, int order, Function1<? super String, Unit> onSelected) {
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(selectedValue, "selectedValue");
            Intrinsics.checkNotNullParameter(onSelected, "onSelected");
            return new SingleChoiceItem(extensionId, key, title, summary, options, selectedValue, enabled, order, onSelected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleChoiceItem)) {
                return false;
            }
            SingleChoiceItem singleChoiceItem = (SingleChoiceItem) other;
            return Intrinsics.areEqual(this.extensionId, singleChoiceItem.extensionId) && Intrinsics.areEqual(this.key, singleChoiceItem.key) && Intrinsics.areEqual(this.title, singleChoiceItem.title) && Intrinsics.areEqual(this.summary, singleChoiceItem.summary) && Intrinsics.areEqual(this.options, singleChoiceItem.options) && Intrinsics.areEqual(this.selectedValue, singleChoiceItem.selectedValue) && this.enabled == singleChoiceItem.enabled && this.order == singleChoiceItem.order && Intrinsics.areEqual(this.onSelected, singleChoiceItem.onSelected);
        }

        public int hashCode() {
            return (((((((((((((((this.extensionId.hashCode() * 31) + this.key.hashCode()) * 31) + this.title.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.options.hashCode()) * 31) + this.selectedValue.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Integer.hashCode(this.order)) * 31) + this.onSelected.hashCode();
        }

        public String toString() {
            return "SingleChoiceItem(extensionId=" + this.extensionId + ", key=" + this.key + ", title=" + this.title + ", summary=" + this.summary + ", options=" + this.options + ", selectedValue=" + this.selectedValue + ", enabled=" + this.enabled + ", order=" + this.order + ", onSelected=" + this.onSelected + ")";
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getExtensionId() {
            return this.extensionId;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getKey() {
            return this.key;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getTitle() {
            return this.title;
        }

        public /* synthetic */ SingleChoiceItem(String str, String str2, String str3, String str4, List list, String str5, boolean z, int i, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i2 & 8) != 0 ? "" : str4, list, str5, (i2 & 64) != 0 ? true : z, (i2 & 128) != 0 ? 100 : i, function1);
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getSummary() {
            return this.summary;
        }

        public final List<PluginChoiceOption> getOptions() {
            return this.options;
        }

        public final String getSelectedValue() {
            return this.selectedValue;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public int getOrder() {
            return this.order;
        }

        public final Function1<String, Unit> getOnSelected() {
            return this.onSelected;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SingleChoiceItem(String extensionId, String key, String title, String summary, List<PluginChoiceOption> options, String selectedValue, boolean z, int i, Function1<? super String, Unit> onSelected) {
            super(null);
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(selectedValue, "selectedValue");
            Intrinsics.checkNotNullParameter(onSelected, "onSelected");
            this.extensionId = extensionId;
            this.key = key;
            this.title = title;
            this.summary = summary;
            this.options = options;
            this.selectedValue = selectedValue;
            this.enabled = z;
            this.order = i;
            this.onSelected = onSelected;
        }
    }

    /* JADX INFO: compiled from: PluginSettingsContract.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\u0015\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u0083\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u0010/\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020\bHÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000e\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00064"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginSettingsItem$SliderItem;", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "extensionId", "", "key", MessageBundle.TITLE_ENTRY, ErrorBundle.SUMMARY_ENTRY, "min", "", "max", "value", "unitSuffix", "enabled", "", "order", "onChanged", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;ZILkotlin/jvm/functions/Function1;)V", "getExtensionId", "()Ljava/lang/String;", "getKey", "getTitle", "getSummary", "getMin", "()I", "getMax", "getValue", "getUnitSuffix", "getEnabled", "()Z", "getOrder", "getOnChanged", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SliderItem extends PluginSettingsItem {
        private final boolean enabled;
        private final String extensionId;
        private final String key;
        private final int max;
        private final int min;
        private final Function1<Integer, Unit> onChanged;
        private final int order;
        private final String summary;
        private final String title;
        private final String unitSuffix;
        private final int value;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SliderItem copy$default(SliderItem sliderItem, String str, String str2, String str3, String str4, int i, int i2, int i3, String str5, boolean z, int i4, Function1 function1, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = sliderItem.extensionId;
            }
            if ((i5 & 2) != 0) {
                str2 = sliderItem.key;
            }
            if ((i5 & 4) != 0) {
                str3 = sliderItem.title;
            }
            if ((i5 & 8) != 0) {
                str4 = sliderItem.summary;
            }
            if ((i5 & 16) != 0) {
                i = sliderItem.min;
            }
            if ((i5 & 32) != 0) {
                i2 = sliderItem.max;
            }
            if ((i5 & 64) != 0) {
                i3 = sliderItem.value;
            }
            if ((i5 & 128) != 0) {
                str5 = sliderItem.unitSuffix;
            }
            if ((i5 & 256) != 0) {
                z = sliderItem.enabled;
            }
            if ((i5 & 512) != 0) {
                i4 = sliderItem.order;
            }
            if ((i5 & 1024) != 0) {
                function1 = sliderItem.onChanged;
            }
            int i6 = i4;
            Function1 function2 = function1;
            String str6 = str5;
            boolean z2 = z;
            int i7 = i2;
            int i8 = i3;
            int i9 = i;
            String str7 = str3;
            return sliderItem.copy(str, str2, str7, str4, i9, i7, i8, str6, z2, i6, function2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExtensionId() {
            return this.extensionId;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        public final Function1<Integer, Unit> component11() {
            return this.onChanged;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getMin() {
            return this.min;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getMax() {
            return this.max;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getUnitSuffix() {
            return this.unitSuffix;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public final SliderItem copy(String extensionId, String key, String title, String summary, int min, int max, int value, String unitSuffix, boolean enabled, int order, Function1<? super Integer, Unit> onChanged) {
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(unitSuffix, "unitSuffix");
            Intrinsics.checkNotNullParameter(onChanged, "onChanged");
            return new SliderItem(extensionId, key, title, summary, min, max, value, unitSuffix, enabled, order, onChanged);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SliderItem)) {
                return false;
            }
            SliderItem sliderItem = (SliderItem) other;
            return Intrinsics.areEqual(this.extensionId, sliderItem.extensionId) && Intrinsics.areEqual(this.key, sliderItem.key) && Intrinsics.areEqual(this.title, sliderItem.title) && Intrinsics.areEqual(this.summary, sliderItem.summary) && this.min == sliderItem.min && this.max == sliderItem.max && this.value == sliderItem.value && Intrinsics.areEqual(this.unitSuffix, sliderItem.unitSuffix) && this.enabled == sliderItem.enabled && this.order == sliderItem.order && Intrinsics.areEqual(this.onChanged, sliderItem.onChanged);
        }

        public int hashCode() {
            return (((((((((((((((((((this.extensionId.hashCode() * 31) + this.key.hashCode()) * 31) + this.title.hashCode()) * 31) + this.summary.hashCode()) * 31) + Integer.hashCode(this.min)) * 31) + Integer.hashCode(this.max)) * 31) + Integer.hashCode(this.value)) * 31) + this.unitSuffix.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Integer.hashCode(this.order)) * 31) + this.onChanged.hashCode();
        }

        public String toString() {
            return "SliderItem(extensionId=" + this.extensionId + ", key=" + this.key + ", title=" + this.title + ", summary=" + this.summary + ", min=" + this.min + ", max=" + this.max + ", value=" + this.value + ", unitSuffix=" + this.unitSuffix + ", enabled=" + this.enabled + ", order=" + this.order + ", onChanged=" + this.onChanged + ")";
        }

        public /* synthetic */ SliderItem(String str, String str2, String str3, String str4, int i, int i2, int i3, String str5, boolean z, int i4, Function1 function1, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i5 & 8) != 0 ? "" : str4, i, i2, i3, (i5 & 128) != 0 ? "" : str5, (i5 & 256) != 0 ? true : z, (i5 & 512) != 0 ? 100 : i4, function1);
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getExtensionId() {
            return this.extensionId;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getKey() {
            return this.key;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getTitle() {
            return this.title;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getSummary() {
            return this.summary;
        }

        public final int getMin() {
            return this.min;
        }

        public final int getMax() {
            return this.max;
        }

        public final int getValue() {
            return this.value;
        }

        public final String getUnitSuffix() {
            return this.unitSuffix;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public int getOrder() {
            return this.order;
        }

        public final Function1<Integer, Unit> getOnChanged() {
            return this.onChanged;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SliderItem(String extensionId, String key, String title, String summary, int i, int i2, int i3, String unitSuffix, boolean z, int i4, Function1<? super Integer, Unit> onChanged) {
            super(null);
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(unitSuffix, "unitSuffix");
            Intrinsics.checkNotNullParameter(onChanged, "onChanged");
            this.extensionId = extensionId;
            this.key = key;
            this.title = title;
            this.summary = summary;
            this.min = i;
            this.max = i2;
            this.value = i3;
            this.unitSuffix = unitSuffix;
            this.enabled = z;
            this.order = i4;
            this.onChanged = onChanged;
        }
    }

    /* JADX INFO: compiled from: PluginSettingsContract.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\u0015\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rHÆ\u0003Je\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rHÆ\u0001J\u0013\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\u000bHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginSettingsItem$ActionItem;", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "extensionId", "", "key", MessageBundle.TITLE_ENTRY, ErrorBundle.SUMMARY_ENTRY, "badgeText", "enabled", "", "order", "", "onClick", "Lkotlin/Function1;", "Landroid/content/Context;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/functions/Function1;)V", "getExtensionId", "()Ljava/lang/String;", "getKey", "getTitle", "getSummary", "getBadgeText", "getEnabled", "()Z", "getOrder", "()I", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ActionItem extends PluginSettingsItem {
        private final String badgeText;
        private final boolean enabled;
        private final String extensionId;
        private final String key;
        private final Function1<Context, Unit> onClick;
        private final int order;
        private final String summary;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ActionItem copy$default(ActionItem actionItem, String str, String str2, String str3, String str4, String str5, boolean z, int i, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = actionItem.extensionId;
            }
            if ((i2 & 2) != 0) {
                str2 = actionItem.key;
            }
            if ((i2 & 4) != 0) {
                str3 = actionItem.title;
            }
            if ((i2 & 8) != 0) {
                str4 = actionItem.summary;
            }
            if ((i2 & 16) != 0) {
                str5 = actionItem.badgeText;
            }
            if ((i2 & 32) != 0) {
                z = actionItem.enabled;
            }
            if ((i2 & 64) != 0) {
                i = actionItem.order;
            }
            if ((i2 & 128) != 0) {
                function1 = actionItem.onClick;
            }
            int i3 = i;
            Function1 function2 = function1;
            String str6 = str5;
            boolean z2 = z;
            return actionItem.copy(str, str2, str3, str4, str6, z2, i3, function2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExtensionId() {
            return this.extensionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBadgeText() {
            return this.badgeText;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        public final Function1<Context, Unit> component8() {
            return this.onClick;
        }

        public final ActionItem copy(String extensionId, String key, String title, String summary, String badgeText, boolean enabled, int order, Function1<? super Context, Unit> onClick) {
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(badgeText, "badgeText");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            return new ActionItem(extensionId, key, title, summary, badgeText, enabled, order, onClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionItem)) {
                return false;
            }
            ActionItem actionItem = (ActionItem) other;
            return Intrinsics.areEqual(this.extensionId, actionItem.extensionId) && Intrinsics.areEqual(this.key, actionItem.key) && Intrinsics.areEqual(this.title, actionItem.title) && Intrinsics.areEqual(this.summary, actionItem.summary) && Intrinsics.areEqual(this.badgeText, actionItem.badgeText) && this.enabled == actionItem.enabled && this.order == actionItem.order && Intrinsics.areEqual(this.onClick, actionItem.onClick);
        }

        public int hashCode() {
            return (((((((((((((this.extensionId.hashCode() * 31) + this.key.hashCode()) * 31) + this.title.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.badgeText.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Integer.hashCode(this.order)) * 31) + this.onClick.hashCode();
        }

        public String toString() {
            return "ActionItem(extensionId=" + this.extensionId + ", key=" + this.key + ", title=" + this.title + ", summary=" + this.summary + ", badgeText=" + this.badgeText + ", enabled=" + this.enabled + ", order=" + this.order + ", onClick=" + this.onClick + ")";
        }

        public /* synthetic */ ActionItem(String str, String str2, String str3, String str4, String str5, boolean z, int i, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? true : z, (i2 & 64) != 0 ? 100 : i, function1);
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getExtensionId() {
            return this.extensionId;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getKey() {
            return this.key;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getTitle() {
            return this.title;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public String getSummary() {
            return this.summary;
        }

        public final String getBadgeText() {
            return this.badgeText;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        @Override // com.zcplay.plugin.sdk.PluginSettingsItem
        public int getOrder() {
            return this.order;
        }

        public final Function1<Context, Unit> getOnClick() {
            return this.onClick;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ActionItem(String extensionId, String key, String title, String summary, String badgeText, boolean z, int i, Function1<? super Context, Unit> onClick) {
            super(null);
            Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(badgeText, "badgeText");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.extensionId = extensionId;
            this.key = key;
            this.title = title;
            this.summary = summary;
            this.badgeText = badgeText;
            this.enabled = z;
            this.order = i;
            this.onClick = onClick;
        }
    }
}
