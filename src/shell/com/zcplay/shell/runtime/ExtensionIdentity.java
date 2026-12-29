package com.zcplay.shell.runtime;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.zcplay.shell.api.ModuleDescriptor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ExtensionIdentity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u0000 #2\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ2\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006$"}, d2 = {"Lcom/zcplay/shell/runtime/ExtensionIdentity;", "", TtmlNode.ATTR_ID, "", "free", "", "acceptsOfflineUpdates", "name", "nameEn", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getFree", "()Z", "getAcceptsOfflineUpdates", "getName", "getNameEn", "permits", "self", "trial", "exact", "Lkotlin/Function0;", "offline", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExtensionIdentity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex modulePattern = new Regex("ext-[a-z0-9]+(?:-[a-z0-9]+)*");
    private final boolean acceptsOfflineUpdates;
    private final boolean free;
    private final String id;
    private final String name;
    private final String nameEn;

    public static /* synthetic */ ExtensionIdentity copy$default(ExtensionIdentity extensionIdentity, String str, boolean z, boolean z2, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = extensionIdentity.id;
        }
        if ((i & 2) != 0) {
            z = extensionIdentity.free;
        }
        if ((i & 4) != 0) {
            z2 = extensionIdentity.acceptsOfflineUpdates;
        }
        if ((i & 8) != 0) {
            str2 = extensionIdentity.name;
        }
        if ((i & 16) != 0) {
            str3 = extensionIdentity.nameEn;
        }
        String str4 = str3;
        boolean z3 = z2;
        return extensionIdentity.copy(str, z, z3, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFree() {
        return this.free;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAcceptsOfflineUpdates() {
        return this.acceptsOfflineUpdates;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNameEn() {
        return this.nameEn;
    }

    public final ExtensionIdentity copy(String id, boolean free, boolean acceptsOfflineUpdates, String name, String nameEn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameEn, "nameEn");
        return new ExtensionIdentity(id, free, acceptsOfflineUpdates, name, nameEn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionIdentity)) {
            return false;
        }
        ExtensionIdentity extensionIdentity = (ExtensionIdentity) other;
        return Intrinsics.areEqual(this.id, extensionIdentity.id) && this.free == extensionIdentity.free && this.acceptsOfflineUpdates == extensionIdentity.acceptsOfflineUpdates && Intrinsics.areEqual(this.name, extensionIdentity.name) && Intrinsics.areEqual(this.nameEn, extensionIdentity.nameEn);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + Boolean.hashCode(this.free)) * 31) + Boolean.hashCode(this.acceptsOfflineUpdates)) * 31) + this.name.hashCode()) * 31) + this.nameEn.hashCode();
    }

    public final boolean permits(boolean self, boolean trial, Function0<Boolean> exact, Function0<Boolean> offline) {
        return true;
    }

    public String toString() {
        return "ExtensionIdentity(id=" + this.id + ", free=" + this.free + ", acceptsOfflineUpdates=" + this.acceptsOfflineUpdates + ", name=" + this.name + ", nameEn=" + this.nameEn + ")";
    }

    public ExtensionIdentity(String id, boolean z, boolean z2, String name, String nameEn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameEn, "nameEn");
        this.id = id;
        this.free = z;
        this.acceptsOfflineUpdates = z2;
        this.name = name;
        this.nameEn = nameEn;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getFree() {
        return this.free;
    }

    public final boolean getAcceptsOfflineUpdates() {
        return this.acceptsOfflineUpdates;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameEn() {
        return this.nameEn;
    }

    /* JADX INFO: compiled from: ExtensionIdentity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zcplay/shell/runtime/ExtensionIdentity$Companion;", "", "<init>", "()V", "modulePattern", "Lkotlin/text/Regex;", "resolve", "Lcom/zcplay/shell/runtime/ExtensionIdentity;", "descriptor", "Lcom/zcplay/shell/api/ModuleDescriptor;", "manifest", "Lorg/json/JSONObject;", "legacy", "", "", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ExtensionIdentity resolve(ModuleDescriptor descriptor, JSONObject manifest, Map<String, String> legacy) {
            int length;
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            Intrinsics.checkNotNullParameter(legacy, "legacy");
            String id = descriptor.getId();
            String str = legacy.get(id);
            String strReplace$default = str == null ? StringsKt.replace$default(StringsKt.removePrefix(id, (CharSequence) "ext-"), '-', '_', false, 4, (Object) null) : str;
            if (str == null && (!ExtensionIdentity.modulePattern.matches(id) || 2 > (length = strReplace$default.length()) || length >= 61 || legacy.values().contains(strReplace$default))) {
                throw new IllegalArgumentException("extension-identity-mismatch".toString());
            }
            if (!manifest.has("extensionId") && !manifest.has("extensionAccess") && !manifest.has("offlineUpdates") && str != null) {
                return new ExtensionIdentity(strReplace$default, Intrinsics.areEqual(strReplace$default, "performance_test"), false, strReplace$default, strReplace$default);
            }
            if (!Intrinsics.areEqual(manifest.opt("extensionId"), strReplace$default)) {
                throw new IllegalArgumentException("extension-identity-mismatch".toString());
            }
            Object objOpt = manifest.opt("extensionAccess");
            if (!Intrinsics.areEqual(objOpt, "PAID") && !Intrinsics.areEqual(objOpt, "FREE")) {
                throw new IllegalArgumentException("extension-policy-invalid".toString());
            }
            boolean zAreEqual = Intrinsics.areEqual(objOpt, "FREE");
            if (!Intrinsics.areEqual(manifest.opt("licenseRequired"), Boolean.valueOf(!zAreEqual)) || (str != null && zAreEqual != Intrinsics.areEqual(strReplace$default, "performance_test"))) {
                throw new IllegalArgumentException("extension-policy-conflict".toString());
            }
            boolean zAreEqual2 = Intrinsics.areEqual(manifest.opt("offlineUpdates"), (Object) true);
            if (zAreEqual2 && zAreEqual) {
                throw new IllegalArgumentException("extension-policy-conflict".toString());
            }
            String strOptString = manifest.optString("extensionName");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strTake = StringsKt.take(StringsKt.trim((CharSequence) strOptString).toString(), 64);
            if (strTake.length() == 0) {
                strTake = strReplace$default;
            }
            String str2 = strTake;
            String strOptString2 = manifest.optString("extensionNameEn");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strTake2 = StringsKt.take(StringsKt.trim((CharSequence) strOptString2).toString(), 64);
            if (strTake2.length() == 0) {
                strTake2 = str2;
            }
            return new ExtensionIdentity(strReplace$default, zAreEqual, zAreEqual2, str2, strTake2);
        }
    }
}
