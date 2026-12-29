package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: UsbConfigurationSelection.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J^\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbConfigurationSelection;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "select", "Lcom/shilapi/xcertplay/transport/UsbConfigurationSelection$Outcome;", "target", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "interfaceIds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setConfiguration", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activeConfiguration", "detach", "Lkotlin/Function1;", "reopen", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Outcome", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsbConfigurationSelection {
    public static final com.shilapi.xcertplay.transport.UsbConfigurationSelection INSTANCE = new com.shilapi.xcertplay.transport.UsbConfigurationSelection();

    /* JADX INFO: compiled from: UsbConfigurationSelection.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0018\u001a\u00020\u0019J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JJ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000f¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbConfigurationSelection$Outcome;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "selected", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "before", "after", "detached", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(IZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getTarget", "()I", "getSelected", "()Z", "getBefore", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAfter", "getDetached", "()Ljava/util/List;", "wrongConfiguration", "getWrongConfiguration", "diagnostic", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "component1", "component2", "component3", "component4", "component5", "copy", "(IZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/shilapi/xcertplay/transport/UsbConfigurationSelection$Outcome;", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Outcome {
        private final java.lang.Integer after;
        private final java.lang.Integer before;
        private final java.util.List<java.lang.Integer> detached;
        private final boolean selected;
        private final int target;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome copy$default(com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome outcome, int i, boolean z, java.lang.Integer num, java.lang.Integer num2, java.util.List list, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = outcome.target;
            }
            if ((i2 & 2) != 0) {
                z = outcome.selected;
            }
            if ((i2 & 4) != 0) {
                num = outcome.before;
            }
            if ((i2 & 8) != 0) {
                num2 = outcome.after;
            }
            if ((i2 & 16) != 0) {
                list = outcome.detached;
            }
            java.util.List list2 = list;
            java.lang.Integer num3 = num;
            return outcome.copy(i, z, num3, num2, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.Integer getBefore() {
            return this.before;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.Integer getAfter() {
            return this.after;
        }

        public final java.util.List<java.lang.Integer> component5() {
            return this.detached;
        }

        public final com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome copy(int target, boolean selected, java.lang.Integer before, java.lang.Integer after, java.util.List<java.lang.Integer> detached) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(detached, "detached");
            return new com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome(target, selected, before, after, detached);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome)) {
                return false;
            }
            com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome outcome = (com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome) other;
            return this.target == outcome.target && this.selected == outcome.selected && kotlin.jvm.internal.Intrinsics.areEqual(this.before, outcome.before) && kotlin.jvm.internal.Intrinsics.areEqual(this.after, outcome.after) && kotlin.jvm.internal.Intrinsics.areEqual(this.detached, outcome.detached);
        }

        public int hashCode() {
            int iHashCode = ((java.lang.Integer.hashCode(this.target) * 31) + java.lang.Boolean.hashCode(this.selected)) * 31;
            java.lang.Integer num = this.before;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            java.lang.Integer num2 = this.after;
            return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.detached.hashCode();
        }

        public java.lang.String toString() {
            return "Outcome(target=" + this.target + ", selected=" + this.selected + ", before=" + this.before + ", after=" + this.after + ", detached=" + this.detached + ")";
        }

        public Outcome(int i, boolean z, java.lang.Integer num, java.lang.Integer num2, java.util.List<java.lang.Integer> list) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "detached");
            this.target = i;
            this.selected = z;
            this.before = num;
            this.after = num2;
            this.detached = list;
        }

        public final int getTarget() {
            return this.target;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final java.lang.Integer fpFetchBefore() {
            return this.before;
        }

        public final java.lang.Integer fpFetchAfter() {
            return this.after;
        }

        public final java.util.List<java.lang.Integer> fpFetchDetached() {
            return this.detached;
        }

        public final boolean fpFetchWrongSpec() {
            java.lang.Integer num;
            if (this.selected || (num = this.after) == null) {
                return false;
            }
            return num == null || num.intValue() != this.target;
        }

        public final java.lang.String diagnostic() {
            int i = this.target;
            boolean z = this.selected;
            java.lang.Object obj = this.before;
            if (obj == null) {
                obj = "unknown";
            }
            java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(this.detached, ",", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = "none";
            }
            java.lang.Integer num = this.after;
            return "USB configuration select target=" + i + " ok=" + z + " before=" + obj + " detached=" + ((java.lang.Object) strJoinToString$default) + " after=" + (num != null ? num : "unknown");
        }
    }

    private UsbConfigurationSelection() {
    }

    public final com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome select(int target, java.util.List<java.lang.Integer> interfaceIds, kotlin.jvm.functions.Function0<java.lang.Boolean> setConfiguration, kotlin.jvm.functions.Function0<java.lang.Integer> activeConfiguration, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> detach, kotlin.jvm.functions.Function0<kotlin.Unit> reopen) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(interfaceIds, "interfaceIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(setConfiguration, "setConfiguration");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activeConfiguration, "activeConfiguration");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(detach, "detach");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reopen, "reopen");
        if (((java.lang.Boolean) setConfiguration.invoke()).booleanValue()) {
            return null;
        }
        java.lang.Integer num = (java.lang.Integer) activeConfiguration.invoke();
        if (num != null && num.intValue() == target) {
            return new com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome(target, false, num, num, kotlin.collections.CollectionsKt.emptyList());
        }
        java.util.List listSorted = kotlin.collections.CollectionsKt.sorted(kotlin.collections.CollectionsKt.distinct(interfaceIds));
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : listSorted) {
            if (((java.lang.Boolean) detach.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            reopen.invoke();
        }
        return new com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome(target, ((java.lang.Boolean) setConfiguration.invoke()).booleanValue(), num, (java.lang.Integer) activeConfiguration.invoke(), arrayList2);
    }
}
