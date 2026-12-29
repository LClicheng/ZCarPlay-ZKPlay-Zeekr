package com.shilapi.xcertplay.setup;

/* JADX INFO: compiled from: SetupGuide.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000eJ\u0018\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00142\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/setup/SetupGuide;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "STEP_CONNECTION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "STEP_IPHONE", "STEP_FEATURES", "STEP_DONE", "STEP_COUNT", "features", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/setup/SetupGuide$Entry;", "applyGenerationDefaults", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "applyFirstSetupDefaults", "phoneChosen", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "seen", "markSeen", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shouldOpenOnLaunch", "Feature", "Status", "Entry", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SetupGuide {
    public static final com.shilapi.xcertplay.setup.SetupGuide INSTANCE = new com.shilapi.xcertplay.setup.SetupGuide();
    public static final int STEP_CONNECTION = 0;
    public static final int STEP_COUNT = 4;
    public static final int STEP_DONE = 3;
    public static final int STEP_FEATURES = 2;
    public static final int STEP_IPHONE = 1;

    /* JADX INFO: compiled from: SetupGuide.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/setup/SetupGuide$Feature;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "AUTO_CONNECT", "LOCATION", "CLUSTER_MAP", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Feature {
        AUTO_CONNECT,
        LOCATION,
        CLUSTER_MAP;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.setup.SetupGuide.Feature> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SetupGuide.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/setup/SetupGuide$Status;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "TESTED", "EXPERIMENTAL", "HIDDEN", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
        TESTED,
        EXPERIMENTAL,
        HIDDEN;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.setup.SetupGuide.Status> getEntries() {
            return $ENTRIES;
        }
    }

    public final boolean fpShouldEnterOnLaunch(boolean z, boolean z2) {
        return (z || z2) ? false : true;
    }

    private SetupGuide() {
    }

    /* JADX INFO: compiled from: SetupGuide.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/setup/SetupGuide$Entry;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "feature", "Lcom/shilapi/xcertplay/setup/SetupGuide$Feature;", "status", "Lcom/shilapi/xcertplay/setup/SetupGuide$Status;", "needsAdb", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/setup/SetupGuide$Feature;Lcom/shilapi/xcertplay/setup/SetupGuide$Status;Z)V", "getFeature", "()Lcom/shilapi/xcertplay/setup/SetupGuide$Feature;", "getStatus", "()Lcom/shilapi/xcertplay/setup/SetupGuide$Status;", "getNeedsAdb", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Entry {
        private final com.shilapi.xcertplay.setup.SetupGuide.Feature feature;
        private final boolean needsAdb;
        private final com.shilapi.xcertplay.setup.SetupGuide.Status status;

        public static /* synthetic */ com.shilapi.xcertplay.setup.SetupGuide.Entry copy$default(com.shilapi.xcertplay.setup.SetupGuide.Entry entry, com.shilapi.xcertplay.setup.SetupGuide.Feature feature, com.shilapi.xcertplay.setup.SetupGuide.Status status, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                feature = entry.feature;
            }
            if ((i & 2) != 0) {
                status = entry.status;
            }
            if ((i & 4) != 0) {
                z = entry.needsAdb;
            }
            return entry.copy(feature, status, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.setup.SetupGuide.Feature getFeature() {
            return this.feature;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.setup.SetupGuide.Status getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getNeedsAdb() {
            return this.needsAdb;
        }

        public final com.shilapi.xcertplay.setup.SetupGuide.Entry copy(com.shilapi.xcertplay.setup.SetupGuide.Feature feature, com.shilapi.xcertplay.setup.SetupGuide.Status status, boolean needsAdb) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(feature, "feature");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(status, "status");
            return new com.shilapi.xcertplay.setup.SetupGuide.Entry(feature, status, needsAdb);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.setup.SetupGuide.Entry)) {
                return false;
            }
            com.shilapi.xcertplay.setup.SetupGuide.Entry entry = (com.shilapi.xcertplay.setup.SetupGuide.Entry) other;
            return this.feature == entry.feature && this.status == entry.status && this.needsAdb == entry.needsAdb;
        }

        public int hashCode() {
            return (((this.feature.hashCode() * 31) + this.status.hashCode()) * 31) + java.lang.Boolean.hashCode(this.needsAdb);
        }

        public java.lang.String toString() {
            return "Entry(feature=" + this.feature + ", status=" + this.status + ", needsAdb=" + this.needsAdb + ")";
        }

        public Entry(com.shilapi.xcertplay.setup.SetupGuide.Feature feature, com.shilapi.xcertplay.setup.SetupGuide.Status status, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(feature, "feature");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(status, "status");
            this.feature = feature;
            this.status = status;
            this.needsAdb = z;
        }

        public final boolean fpFetchNeedsDbg() {
            return this.needsAdb;
        }

        public final com.shilapi.xcertplay.setup.SetupGuide.Feature getFeature() {
            return this.feature;
        }

        public final com.shilapi.xcertplay.setup.SetupGuide.Status getStatus() {
            return this.status;
        }
    }

    public final java.util.List<com.shilapi.xcertplay.setup.SetupGuide.Entry> features() {
        return kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.setup.SetupGuide.Entry[]{new com.shilapi.xcertplay.setup.SetupGuide.Entry(com.shilapi.xcertplay.setup.SetupGuide.Feature.AUTO_CONNECT, com.shilapi.xcertplay.setup.SetupGuide.Status.TESTED, false), new com.shilapi.xcertplay.setup.SetupGuide.Entry(com.shilapi.xcertplay.setup.SetupGuide.Feature.LOCATION, com.shilapi.xcertplay.setup.SetupGuide.Status.TESTED, false), new com.shilapi.xcertplay.setup.SetupGuide.Entry(com.shilapi.xcertplay.setup.SetupGuide.Feature.CLUSTER_MAP, com.shilapi.xcertplay.setup.SetupGuide.Status.EXPERIMENTAL, false)});
    }

    public final boolean fpCommitGenerationDefaults(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpCommitSetupNavSoundChBase(context, 0);
    }

    public final boolean fpCommitInitialSetupDefaults(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return fpShouldEnterOnLaunch(seen(context), z) && fpCommitGenerationDefaults(context);
    }

    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return context.getSharedPreferences("diplay", 0);
    }

    public final boolean seen(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("setup_guide_seen", false);
    }

    public final void markSeen(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("setup_guide_seen", true).apply();
    }
}
