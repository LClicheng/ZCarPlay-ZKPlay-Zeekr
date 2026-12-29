package com.zcplay.plugin.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: compiled from: PluginSettingsContract.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/zcplay/plugin/sdk/CloudExtensionPreviewEntry;", "", "extensionId", "", "name", ErrorBundle.SUMMARY_ENTRY, "priceLabel", "anchor", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "trialLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;Ljava/lang/String;)V", "getExtensionId", "()Ljava/lang/String;", "getName", "getSummary", "getPriceLabel", "getAnchor", "()Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "getTrialLabel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CloudExtensionPreviewEntry {
    private final PluginSettingsAnchor anchor;
    private final String extensionId;
    private final String name;
    private final String priceLabel;
    private final String summary;
    private final String trialLabel;

    public static /* synthetic */ CloudExtensionPreviewEntry copy$default(CloudExtensionPreviewEntry cloudExtensionPreviewEntry, String str, String str2, String str3, String str4, PluginSettingsAnchor pluginSettingsAnchor, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cloudExtensionPreviewEntry.extensionId;
        }
        if ((i & 2) != 0) {
            str2 = cloudExtensionPreviewEntry.name;
        }
        if ((i & 4) != 0) {
            str3 = cloudExtensionPreviewEntry.summary;
        }
        if ((i & 8) != 0) {
            str4 = cloudExtensionPreviewEntry.priceLabel;
        }
        if ((i & 16) != 0) {
            pluginSettingsAnchor = cloudExtensionPreviewEntry.anchor;
        }
        if ((i & 32) != 0) {
            str5 = cloudExtensionPreviewEntry.trialLabel;
        }
        PluginSettingsAnchor pluginSettingsAnchor2 = pluginSettingsAnchor;
        String str6 = str5;
        return cloudExtensionPreviewEntry.copy(str, str2, str3, str4, pluginSettingsAnchor2, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExtensionId() {
        return this.extensionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPriceLabel() {
        return this.priceLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PluginSettingsAnchor getAnchor() {
        return this.anchor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTrialLabel() {
        return this.trialLabel;
    }

    public final CloudExtensionPreviewEntry copy(String extensionId, String name, String summary, String priceLabel, PluginSettingsAnchor anchor, String trialLabel) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(priceLabel, "priceLabel");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(trialLabel, "trialLabel");
        return new CloudExtensionPreviewEntry(extensionId, name, summary, priceLabel, anchor, trialLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudExtensionPreviewEntry)) {
            return false;
        }
        CloudExtensionPreviewEntry cloudExtensionPreviewEntry = (CloudExtensionPreviewEntry) other;
        return Intrinsics.areEqual(this.extensionId, cloudExtensionPreviewEntry.extensionId) && Intrinsics.areEqual(this.name, cloudExtensionPreviewEntry.name) && Intrinsics.areEqual(this.summary, cloudExtensionPreviewEntry.summary) && Intrinsics.areEqual(this.priceLabel, cloudExtensionPreviewEntry.priceLabel) && this.anchor == cloudExtensionPreviewEntry.anchor && Intrinsics.areEqual(this.trialLabel, cloudExtensionPreviewEntry.trialLabel);
    }

    public int hashCode() {
        return (((((((((this.extensionId.hashCode() * 31) + this.name.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.priceLabel.hashCode()) * 31) + this.anchor.hashCode()) * 31) + this.trialLabel.hashCode();
    }

    public String toString() {
        return "CloudExtensionPreviewEntry(extensionId=" + this.extensionId + ", name=" + this.name + ", summary=" + this.summary + ", priceLabel=" + this.priceLabel + ", anchor=" + this.anchor + ", trialLabel=" + this.trialLabel + ")";
    }

    public CloudExtensionPreviewEntry(String extensionId, String name, String summary, String priceLabel, PluginSettingsAnchor anchor, String trialLabel) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(priceLabel, "priceLabel");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(trialLabel, "trialLabel");
        this.extensionId = extensionId;
        this.name = name;
        this.summary = summary;
        this.priceLabel = priceLabel;
        this.anchor = anchor;
        this.trialLabel = trialLabel;
    }

    public final String getExtensionId() {
        return this.extensionId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final String getPriceLabel() {
        return this.priceLabel;
    }

    public final PluginSettingsAnchor getAnchor() {
        return this.anchor;
    }

    public /* synthetic */ CloudExtensionPreviewEntry(String str, String str2, String str3, String str4, PluginSettingsAnchor pluginSettingsAnchor, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, pluginSettingsAnchor, (i & 32) != 0 ? "" : str5);
    }

    public final String getTrialLabel() {
        return this.trialLabel;
    }
}
