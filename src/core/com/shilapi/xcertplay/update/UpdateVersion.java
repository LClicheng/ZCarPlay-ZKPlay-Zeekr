package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateVersion.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J)\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateVersion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "VERSION", "Lkotlin/text/Regex;", "decode", "Lcom/shilapi/xcertplay/update/UpdateVersion$Version;", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parse", "Lkotlin/Triple;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parse$common", "isNewer", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "remote", "installed", "isNewer$common", "Version", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateVersion {
    public static final com.shilapi.xcertplay.update.UpdateVersion INSTANCE = new com.shilapi.xcertplay.update.UpdateVersion();
    private static final kotlin.text.Regex VERSION = new kotlin.text.Regex("v?(\\d+)\\.(\\d+)\\.(\\d+)(?:-(?:TestV(\\d+)|(alpha|beta|rc)\\.(\\d+)))?", kotlin.text.RegexOption.IGNORE_CASE);

    private UpdateVersion() {
    }

    /* JADX INFO: compiled from: UpdateVersion.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateVersion$Version;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "core", "Lkotlin/Triple;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stage", "sequence", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/Triple;IJ)V", "getCore", "()Lkotlin/Triple;", "getStage", "()I", "getSequence", "()J", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Version {
        private final kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Integer> core;
        private final long sequence;
        private final int stage;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.update.UpdateVersion.Version copy$default(com.shilapi.xcertplay.update.UpdateVersion.Version version, kotlin.Triple triple, int i, long j, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                triple = version.core;
            }
            if ((i2 & 2) != 0) {
                i = version.stage;
            }
            if ((i2 & 4) != 0) {
                j = version.sequence;
            }
            return version.copy(triple, i, j);
        }

        public final kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Integer> component1() {
            return this.core;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStage() {
            return this.stage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getSequence() {
            return this.sequence;
        }

        public final com.shilapi.xcertplay.update.UpdateVersion.Version copy(kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Integer> core, int stage, long sequence) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(core, "core");
            return new com.shilapi.xcertplay.update.UpdateVersion.Version(core, stage, sequence);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.update.UpdateVersion.Version)) {
                return false;
            }
            com.shilapi.xcertplay.update.UpdateVersion.Version version = (com.shilapi.xcertplay.update.UpdateVersion.Version) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.core, version.core) && this.stage == version.stage && this.sequence == version.sequence;
        }

        public int hashCode() {
            return (((this.core.hashCode() * 31) + java.lang.Integer.hashCode(this.stage)) * 31) + java.lang.Long.hashCode(this.sequence);
        }

        public java.lang.String toString() {
            return "Version(core=" + this.core + ", stage=" + this.stage + ", sequence=" + this.sequence + ")";
        }

        public Version(kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Integer> triple, int i, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(triple, "core");
            this.core = triple;
            this.stage = i;
            this.sequence = j;
        }

        public final kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Integer> fpFetchEngine() {
            return this.core;
        }

        public final long getSequence() {
            return this.sequence;
        }

        public final int getStage() {
            return this.stage;
        }
    }

    private final com.shilapi.xcertplay.update.UpdateVersion.Version decode(java.lang.String value) {
        java.util.List groupValues;
        long jLongValue;
        kotlin.text.MatchResult matchResultMatchEntire = VERSION.matchEntire(value);
        if (matchResultMatchEntire != null && (groupValues = matchResultMatchEntire.getGroupValues()) != null) {
            int i = 1;
            java.lang.Integer intOrNull = kotlin.text.StringsKt.toIntOrNull((java.lang.String) groupValues.get(1));
            if (intOrNull != null) {
                intOrNull.intValue();
                java.lang.Integer intOrNull2 = kotlin.text.StringsKt.toIntOrNull((java.lang.String) groupValues.get(2));
                if (intOrNull2 != null) {
                    intOrNull2.intValue();
                    java.lang.Integer intOrNull3 = kotlin.text.StringsKt.toIntOrNull((java.lang.String) groupValues.get(3));
                    if (intOrNull3 != null) {
                        intOrNull3.intValue();
                        kotlin.Triple triple = new kotlin.Triple(intOrNull, intOrNull2, intOrNull3);
                        if (((java.lang.CharSequence) groupValues.get(4)).length() > 0) {
                            i = 0;
                        } else if (!kotlin.text.StringsKt.equals((java.lang.String) groupValues.get(5), "alpha", true)) {
                            if (kotlin.text.StringsKt.equals((java.lang.String) groupValues.get(5), "beta", true)) {
                                i = 2;
                            } else {
                                i = kotlin.text.StringsKt.equals((java.lang.String) groupValues.get(5), "rc", true) ? 3 : 4;
                            }
                        }
                        if (((java.lang.CharSequence) groupValues.get(4)).length() > 0) {
                            java.lang.Long longOrNull = kotlin.text.StringsKt.toLongOrNull((java.lang.String) groupValues.get(4));
                            if (longOrNull == null) {
                                return null;
                            }
                            jLongValue = longOrNull.longValue();
                        } else if (((java.lang.CharSequence) groupValues.get(6)).length() > 0) {
                            java.lang.Long longOrNull2 = kotlin.text.StringsKt.toLongOrNull((java.lang.String) groupValues.get(6));
                            if (longOrNull2 == null) {
                                return null;
                            }
                            jLongValue = longOrNull2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        return new com.shilapi.xcertplay.update.UpdateVersion.Version(triple, i, jLongValue);
                    }
                }
            }
        }
        return null;
    }

    public final kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Integer> parse$common(java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        com.shilapi.xcertplay.update.UpdateVersion.Version versionDecode = decode(value);
        if (versionDecode != null) {
            return versionDecode.fpFetchEngine();
        }
        return null;
    }

    public final boolean isNewer$common(java.lang.String remote, java.lang.String installed) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(remote, "remote");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(installed, "installed");
        com.shilapi.xcertplay.update.UpdateVersion.Version versionDecode = decode(remote);
        if (versionDecode == null) {
            return false;
        }
        com.shilapi.xcertplay.update.UpdateVersion.Version versionDecode2 = decode(installed);
        if (versionDecode2 == null) {
            return true;
        }
        if (((java.lang.Number) versionDecode.fpFetchEngine().getFirst()).intValue() != ((java.lang.Number) versionDecode2.fpFetchEngine().getFirst()).intValue()) {
            return ((java.lang.Number) versionDecode.fpFetchEngine().getFirst()).intValue() > ((java.lang.Number) versionDecode2.fpFetchEngine().getFirst()).intValue();
        }
        if (((java.lang.Number) versionDecode.fpFetchEngine().getSecond()).intValue() != ((java.lang.Number) versionDecode2.fpFetchEngine().getSecond()).intValue()) {
            return ((java.lang.Number) versionDecode.fpFetchEngine().getSecond()).intValue() > ((java.lang.Number) versionDecode2.fpFetchEngine().getSecond()).intValue();
        }
        if (((java.lang.Number) versionDecode.fpFetchEngine().getThird()).intValue() != ((java.lang.Number) versionDecode2.fpFetchEngine().getThird()).intValue()) {
            return ((java.lang.Number) versionDecode.fpFetchEngine().getThird()).intValue() > ((java.lang.Number) versionDecode2.fpFetchEngine().getThird()).intValue();
        }
        if (versionDecode.getStage() != versionDecode2.getStage()) {
            return versionDecode.getStage() > versionDecode2.getStage();
        }
        return versionDecode.getSequence() > versionDecode2.getSequence();
    }
}
