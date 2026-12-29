package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AmbientLightThreshold.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/AmbientLightThreshold;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lux", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "getLux", "()I", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AmbientLightThreshold {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.AmbientLightThreshold.Companion INSTANCE = new com.shilapi.xcertplay.AmbientLightThreshold.Companion(null);
    public static final int DEFAULT_LUX = 30;
    public static final int MAX_LUX = 200000;
    public static final int MIN_LUX = 1;
    private final int lux;

    public AmbientLightThreshold() {
        this(0, 1, null);
    }

    public static /* synthetic */ com.shilapi.xcertplay.AmbientLightThreshold copy$default(com.shilapi.xcertplay.AmbientLightThreshold ambientLightThreshold, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = ambientLightThreshold.lux;
        }
        return ambientLightThreshold.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLux() {
        return this.lux;
    }

    public final com.shilapi.xcertplay.AmbientLightThreshold copy(int lux) {
        return new com.shilapi.xcertplay.AmbientLightThreshold(lux);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof com.shilapi.xcertplay.AmbientLightThreshold) && this.lux == ((com.shilapi.xcertplay.AmbientLightThreshold) other).lux;
    }

    public int hashCode() {
        return java.lang.Integer.hashCode(this.lux);
    }

    public java.lang.String toString() {
        return "AmbientLightThreshold(lux=" + this.lux + ")";
    }

    public AmbientLightThreshold(int i) {
        this.lux = i;
        if (!INSTANCE.isValid(i)) {
            throw new java.lang.IllegalArgumentException("Lux threshold is outside the supported range".toString());
        }
    }

    public /* synthetic */ AmbientLightThreshold(int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 30 : i);
    }

    public final int fpFetchLux() {
        return this.lux;
    }

    /* JADX INFO: compiled from: AmbientLightThreshold.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/AmbientLightThreshold$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEFAULT_LUX", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MIN_LUX", "MAX_LUX", "isValid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lux", "fromStored", "Lcom/shilapi/xcertplay/AmbientLightThreshold;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isValid(int lux) {
            return 1 <= lux && lux < 200001;
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.AmbientLightThreshold fpOpFromStored(int i) {
            if (isValid(i)) {
                return new com.shilapi.xcertplay.AmbientLightThreshold(i);
            }
            return new com.shilapi.xcertplay.AmbientLightThreshold(0, 1, null);
        }
    }
}
