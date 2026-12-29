package com.shilapi.xcertplay;

/* JADX INFO: compiled from: NavigationWheelKeyPolicy.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJJ\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/NavigationWheelKeyPolicy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "consumed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/NavigationWheelKeyPolicy$Press;", "owns", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "device", "downTime", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onKey", "action", "repeat", "eligible", "adjust", "Lkotlin/Function1;", "Press", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NavigationWheelKeyPolicy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.NavigationWheelKeyPolicy.Companion INSTANCE = new com.shilapi.xcertplay.NavigationWheelKeyPolicy.Companion(null);
    private final java.util.Set<com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press> consumed = new java.util.LinkedHashSet();

    /* JADX INFO: compiled from: NavigationWheelKeyPolicy.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/NavigationWheelKeyPolicy$Press;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "device", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", "downTime", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(IIJ)V", "getDevice", "()I", "getKey", "getDownTime", "()J", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Press {
        private final int device;
        private final long downTime;
        private final int key;

        public static /* synthetic */ com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press copy$default(com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press press, int i, int i2, long j, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                i = press.device;
            }
            if ((i3 & 2) != 0) {
                i2 = press.key;
            }
            if ((i3 & 4) != 0) {
                j = press.downTime;
            }
            return press.copy(i, i2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDevice() {
            return this.device;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDownTime() {
            return this.downTime;
        }

        public final com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press copy(int device, int key, long downTime) {
            return new com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press(device, key, downTime);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press)) {
                return false;
            }
            com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press press = (com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press) other;
            return this.device == press.device && this.key == press.key && this.downTime == press.downTime;
        }

        public int hashCode() {
            return (((java.lang.Integer.hashCode(this.device) * 31) + java.lang.Integer.hashCode(this.key)) * 31) + java.lang.Long.hashCode(this.downTime);
        }

        public java.lang.String toString() {
            return "Press(device=" + this.device + ", key=" + this.key + ", downTime=" + this.downTime + ")";
        }

        public Press(int i, int i2, long j) {
            this.device = i;
            this.key = i2;
            this.downTime = j;
        }

        public final int getDevice() {
            return this.device;
        }

        public final long getDownTime() {
            return this.downTime;
        }

        public final int getKey() {
            return this.key;
        }
    }

    public final boolean owns(int key, int device, long downTime) {
        return this.consumed.contains(new com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press(device, key, downTime));
    }

    public final boolean onKey(int action, int key, int device, long downTime, int repeat, boolean eligible, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> adjust) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(adjust, "adjust");
        java.lang.Integer numVolumeStep = INSTANCE.volumeStep(key);
        if (numVolumeStep != null) {
            numVolumeStep.intValue();
            com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press press = new com.shilapi.xcertplay.NavigationWheelKeyPolicy.Press(device, key, downTime);
            if (action == 1) {
                return this.consumed.remove(press);
            }
            if (action != 0) {
                return false;
            }
            if (this.consumed.contains(press)) {
                if (eligible) {
                    adjust.invoke(numVolumeStep);
                }
                return true;
            }
            if (repeat == 0 && eligible && ((java.lang.Boolean) adjust.invoke(numVolumeStep)).booleanValue()) {
                this.consumed.add(press);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: NavigationWheelKeyPolicy.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/NavigationWheelKeyPolicy$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "volumeStep", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", "(I)Ljava/lang/Integer;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.lang.Integer volumeStep(int key) {
            if (key != 24) {
                if (key != 25) {
                    if (key != 291) {
                        if (key != 292) {
                            if (key != 307) {
                                if (key != 308) {
                                    return null;
                                }
                            }
                        }
                    }
                }
                return -1;
            }
            return 1;
        }
    }
}
