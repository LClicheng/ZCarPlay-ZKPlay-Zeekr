package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiagnosticReportingState.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/DiagnosticReportingState;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "configured", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "enabledFlag", "isEnabled", "()Z", "setEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "enabled", "resetForTest", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiagnosticReportingState {
    public static final com.shilapi.xcertplay.DiagnosticReportingState INSTANCE = new com.shilapi.xcertplay.DiagnosticReportingState();
    private static volatile boolean configured;
    private static volatile boolean enabledFlag;

    private DiagnosticReportingState() {
    }

    public final boolean isEnabled() {
        return !configured || enabledFlag;
    }

    public final void setEnabled(boolean enabled) {
        configured = true;
        enabledFlag = enabled;
    }

    public final void resetForTest() {
        configured = false;
        enabledFlag = false;
    }
}
