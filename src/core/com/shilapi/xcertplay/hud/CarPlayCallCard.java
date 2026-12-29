package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: CarPlayCallState.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/hud/CarPlayCallCard;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "phase", "Lcom/shilapi/xcertplay/hud/CarPlayCallCard$Phase;", "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activeSinceMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/hud/CarPlayCallCard$Phase;Ljava/lang/String;Ljava/lang/Long;)V", "getPhase", "()Lcom/shilapi/xcertplay/hud/CarPlayCallCard$Phase;", "getName", "()Ljava/lang/String;", "getActiveSinceMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Lcom/shilapi/xcertplay/hud/CarPlayCallCard$Phase;Ljava/lang/String;Ljava/lang/Long;)Lcom/shilapi/xcertplay/hud/CarPlayCallCard;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "Phase", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarPlayCallCard {
    private final java.lang.Long activeSinceMillis;
    private final java.lang.String name;
    private final com.shilapi.xcertplay.hud.CarPlayCallCard.Phase phase;

    /* JADX INFO: compiled from: CarPlayCallState.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/hud/CarPlayCallCard$Phase;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "RINGING", "DIALING", "ACTIVE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Phase {
        RINGING,
        DIALING,
        ACTIVE;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.hud.CarPlayCallCard.Phase> getEntries() {
            return $ENTRIES;
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.hud.CarPlayCallCard copy$default(com.shilapi.xcertplay.hud.CarPlayCallCard carPlayCallCard, com.shilapi.xcertplay.hud.CarPlayCallCard.Phase phase, java.lang.String str, java.lang.Long l, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            phase = carPlayCallCard.phase;
        }
        if ((i & 2) != 0) {
            str = carPlayCallCard.name;
        }
        if ((i & 4) != 0) {
            l = carPlayCallCard.activeSinceMillis;
        }
        return carPlayCallCard.copy(phase, str, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final com.shilapi.xcertplay.hud.CarPlayCallCard.Phase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.Long getActiveSinceMillis() {
        return this.activeSinceMillis;
    }

    public final com.shilapi.xcertplay.hud.CarPlayCallCard copy(com.shilapi.xcertplay.hud.CarPlayCallCard.Phase phase, java.lang.String name, java.lang.Long activeSinceMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(phase, "phase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        return new com.shilapi.xcertplay.hud.CarPlayCallCard(phase, name, activeSinceMillis);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.hud.CarPlayCallCard)) {
            return false;
        }
        com.shilapi.xcertplay.hud.CarPlayCallCard carPlayCallCard = (com.shilapi.xcertplay.hud.CarPlayCallCard) other;
        return this.phase == carPlayCallCard.phase && kotlin.jvm.internal.Intrinsics.areEqual(this.name, carPlayCallCard.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.activeSinceMillis, carPlayCallCard.activeSinceMillis);
    }

    public int hashCode() {
        int iHashCode = ((this.phase.hashCode() * 31) + this.name.hashCode()) * 31;
        java.lang.Long l = this.activeSinceMillis;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public java.lang.String toString() {
        return "CarPlayCallCard(phase=" + this.phase + ", name=" + this.name + ", activeSinceMillis=" + this.activeSinceMillis + ")";
    }

    public CarPlayCallCard(com.shilapi.xcertplay.hud.CarPlayCallCard.Phase phase, java.lang.String str, java.lang.Long l) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(phase, "phase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        this.phase = phase;
        this.name = str;
        this.activeSinceMillis = l;
    }

    public /* synthetic */ CarPlayCallCard(com.shilapi.xcertplay.hud.CarPlayCallCard.Phase phase, java.lang.String str, java.lang.Long l, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(phase, str, (i & 4) != 0 ? null : l);
    }

    public final java.lang.Long fpFetchLiveSinceMs() {
        return this.activeSinceMillis;
    }

    public final java.lang.String getName() {
        return this.name;
    }

    public final com.shilapi.xcertplay.hud.CarPlayCallCard.Phase getPhase() {
        return this.phase;
    }
}
