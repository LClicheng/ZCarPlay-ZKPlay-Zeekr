package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ThemeModeDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/ThemeModeDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "lastLoggedState", "Lcom/shilapi/xcertplay/ThemeModeDiagnostics$State;", "lastLoggedAt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "polls", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "callbacks", "observe", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "source", "Lcom/shilapi/xcertplay/ThemeModeDiagnostics$Source;", "uiMode", "appliedNight", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sessionActive", "elapsedMillis", "Source", "State", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ThemeModeDiagnostics {
    private int callbacks;
    private long lastLoggedAt;
    private com.shilapi.xcertplay.ThemeModeDiagnostics.State lastLoggedState;
    private int polls;

    /* JADX INFO: compiled from: ThemeModeDiagnostics.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/ThemeModeDiagnostics$Source;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "force", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getForce", "()Z", "CARPLAY_MODE", "CREATE", "START", "STOP", "POLL", "CALLBACK", "WINDOW_FOCUS", "SESSION_ACTIVE", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Source {
        CARPLAY_MODE("carplay-mode", false, 2, null),
        CREATE("create", true),
        START("start", true),
        STOP("stop", true),
        POLL("poll", false, 2, null),
        CALLBACK("configuration-callback", false, 2, null),
        WINDOW_FOCUS("window-focus", false, 2, null),
        SESSION_ACTIVE("session-active", true);

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
        private final boolean force;
        private final java.lang.String label;

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.ThemeModeDiagnostics.Source> getEntries() {
            return $ENTRIES;
        }

        Source(java.lang.String str, boolean z) {
            this.label = str;
            this.force = z;
        }

        /* synthetic */ Source(java.lang.String str, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? false : z);
        }

        public final boolean getForce() {
            return this.force;
        }

        public final java.lang.String getLabel() {
            return this.label;
        }
    }

    /* JADX INFO: compiled from: ThemeModeDiagnostics.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/ThemeModeDiagnostics$State;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "uiMode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "appliedNight", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sessionActive", "<init>", "(IZZ)V", "getUiMode", "()I", "getAppliedNight", "()Z", "getSessionActive", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class State {
        private final boolean appliedNight;
        private final boolean sessionActive;
        private final int uiMode;

        public static /* synthetic */ com.shilapi.xcertplay.ThemeModeDiagnostics.State copy$default(com.shilapi.xcertplay.ThemeModeDiagnostics.State state, int i, boolean z, boolean z2, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = state.uiMode;
            }
            if ((i2 & 2) != 0) {
                z = state.appliedNight;
            }
            if ((i2 & 4) != 0) {
                z2 = state.sessionActive;
            }
            return state.copy(i, z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getUiMode() {
            return this.uiMode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAppliedNight() {
            return this.appliedNight;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getSessionActive() {
            return this.sessionActive;
        }

        public final com.shilapi.xcertplay.ThemeModeDiagnostics.State copy(int uiMode, boolean appliedNight, boolean sessionActive) {
            return new com.shilapi.xcertplay.ThemeModeDiagnostics.State(uiMode, appliedNight, sessionActive);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.ThemeModeDiagnostics.State)) {
                return false;
            }
            com.shilapi.xcertplay.ThemeModeDiagnostics.State state = (com.shilapi.xcertplay.ThemeModeDiagnostics.State) other;
            return this.uiMode == state.uiMode && this.appliedNight == state.appliedNight && this.sessionActive == state.sessionActive;
        }

        public int hashCode() {
            return (((java.lang.Integer.hashCode(this.uiMode) * 31) + java.lang.Boolean.hashCode(this.appliedNight)) * 31) + java.lang.Boolean.hashCode(this.sessionActive);
        }

        public java.lang.String toString() {
            return "State(uiMode=" + this.uiMode + ", appliedNight=" + this.appliedNight + ", sessionActive=" + this.sessionActive + ")";
        }

        public State(int i, boolean z, boolean z2) {
            this.uiMode = i;
            this.appliedNight = z;
            this.sessionActive = z2;
        }

        public final boolean fpFetchAppliedDark() {
            return this.appliedNight;
        }

        public final boolean fpFetchSessLive() {
            return this.sessionActive;
        }

        public final int fpFetchUiProfile() {
            return this.uiMode;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String observe(com.shilapi.xcertplay.ThemeModeDiagnostics.Source source, int uiMode, boolean appliedNight, boolean sessionActive, long elapsedMillis) throws kotlin.NoWhenBranchMatchedException {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        if (source == com.shilapi.xcertplay.ThemeModeDiagnostics.Source.POLL) {
            this.polls++;
        }
        if (source == com.shilapi.xcertplay.ThemeModeDiagnostics.Source.CALLBACK) {
            this.callbacks++;
        }
        com.shilapi.xcertplay.ThemeModeDiagnostics.State state = new com.shilapi.xcertplay.ThemeModeDiagnostics.State(uiMode, appliedNight, sessionActive);
        if (!source.getForce() && kotlin.jvm.internal.Intrinsics.areEqual(state, this.lastLoggedState) && elapsedMillis - this.lastLoggedAt < 60000) {
            return null;
        }
        java.lang.Boolean boolFpDarkProfileOrNull = com.shilapi.xcertplay.DarkModeKt.fpDarkProfileOrNull(uiMode);
        if (kotlin.jvm.internal.Intrinsics.areEqual(boolFpDarkProfileOrNull, true)) {
            str = "dark";
        } else if (kotlin.jvm.internal.Intrinsics.areEqual(boolFpDarkProfileOrNull, false)) {
            str = "light";
        } else {
            if (boolFpDarkProfileOrNull != null) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            str = "undefined";
        }
        int i = uiMode & 48;
        java.lang.String label = source.getLabel();
        java.lang.String string = java.lang.Integer.toString(uiMode, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        java.lang.String string2 = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        java.lang.String str2 = appliedNight ? "dark" : "light";
        java.lang.String str3 = "THEME_DIAGNOSTIC sample source=" + label + " uiMode=0x" + string + " nightMask=0x" + string2 + " reported=" + str + " applied=" + str2 + " sessionActive=" + sessionActive + " pollsSinceSample=" + this.polls + " callbacksSinceSample=" + this.callbacks;
        this.lastLoggedState = state;
        this.lastLoggedAt = elapsedMillis;
        this.polls = 0;
        this.callbacks = 0;
        return str3;
    }
}
