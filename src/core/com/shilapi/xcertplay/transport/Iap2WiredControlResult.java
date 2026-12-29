package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2WiredControlClient.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WiredControlResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "terminal", "Lcom/shilapi/xcertplay/transport/Iap2WiredControlTerminal;", "stage", "Lcom/shilapi/xcertplay/transport/Iap2WiredControlStage;", "forwardedFrames", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "carPlayStartSessionsSent", "<init>", "(Lcom/shilapi/xcertplay/transport/Iap2WiredControlTerminal;Lcom/shilapi/xcertplay/transport/Iap2WiredControlStage;II)V", "getTerminal", "()Lcom/shilapi/xcertplay/transport/Iap2WiredControlTerminal;", "getStage", "()Lcom/shilapi/xcertplay/transport/Iap2WiredControlStage;", "getForwardedFrames", "()I", "getCarPlayStartSessionsSent", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Iap2WiredControlResult {
    private final int carPlayStartSessionsSent;
    private final int forwardedFrames;
    private final com.shilapi.xcertplay.transport.Iap2WiredControlStage stage;
    private final com.shilapi.xcertplay.transport.Iap2WiredControlTerminal terminal;

    public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2WiredControlResult copy$default(com.shilapi.xcertplay.transport.Iap2WiredControlResult iap2WiredControlResult, com.shilapi.xcertplay.transport.Iap2WiredControlTerminal iap2WiredControlTerminal, com.shilapi.xcertplay.transport.Iap2WiredControlStage iap2WiredControlStage, int i, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            iap2WiredControlTerminal = iap2WiredControlResult.terminal;
        }
        if ((i3 & 2) != 0) {
            iap2WiredControlStage = iap2WiredControlResult.stage;
        }
        if ((i3 & 4) != 0) {
            i = iap2WiredControlResult.forwardedFrames;
        }
        if ((i3 & 8) != 0) {
            i2 = iap2WiredControlResult.carPlayStartSessionsSent;
        }
        return iap2WiredControlResult.copy(iap2WiredControlTerminal, iap2WiredControlStage, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final com.shilapi.xcertplay.transport.Iap2WiredControlTerminal getTerminal() {
        return this.terminal;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final com.shilapi.xcertplay.transport.Iap2WiredControlStage getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getForwardedFrames() {
        return this.forwardedFrames;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCarPlayStartSessionsSent() {
        return this.carPlayStartSessionsSent;
    }

    public final com.shilapi.xcertplay.transport.Iap2WiredControlResult copy(com.shilapi.xcertplay.transport.Iap2WiredControlTerminal terminal, com.shilapi.xcertplay.transport.Iap2WiredControlStage stage, int forwardedFrames, int carPlayStartSessionsSent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(terminal, "terminal");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stage, "stage");
        return new com.shilapi.xcertplay.transport.Iap2WiredControlResult(terminal, stage, forwardedFrames, carPlayStartSessionsSent);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.transport.Iap2WiredControlResult)) {
            return false;
        }
        com.shilapi.xcertplay.transport.Iap2WiredControlResult iap2WiredControlResult = (com.shilapi.xcertplay.transport.Iap2WiredControlResult) other;
        return this.terminal == iap2WiredControlResult.terminal && this.stage == iap2WiredControlResult.stage && this.forwardedFrames == iap2WiredControlResult.forwardedFrames && this.carPlayStartSessionsSent == iap2WiredControlResult.carPlayStartSessionsSent;
    }

    public int hashCode() {
        return (((((this.terminal.hashCode() * 31) + this.stage.hashCode()) * 31) + java.lang.Integer.hashCode(this.forwardedFrames)) * 31) + java.lang.Integer.hashCode(this.carPlayStartSessionsSent);
    }

    public java.lang.String toString() {
        return "Iap2WiredControlResult(terminal=" + this.terminal + ", stage=" + this.stage + ", forwardedFrames=" + this.forwardedFrames + ", carPlayStartSessionsSent=" + this.carPlayStartSessionsSent + ")";
    }

    public Iap2WiredControlResult(com.shilapi.xcertplay.transport.Iap2WiredControlTerminal iap2WiredControlTerminal, com.shilapi.xcertplay.transport.Iap2WiredControlStage iap2WiredControlStage, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WiredControlTerminal, "terminal");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WiredControlStage, "stage");
        this.terminal = iap2WiredControlTerminal;
        this.stage = iap2WiredControlStage;
        this.forwardedFrames = i;
        this.carPlayStartSessionsSent = i2;
    }

    public final com.shilapi.xcertplay.transport.Iap2WiredControlTerminal getTerminal() {
        return this.terminal;
    }

    public final com.shilapi.xcertplay.transport.Iap2WiredControlStage getStage() {
        return this.stage;
    }

    public final int fpFetchForwardedFrames() {
        return this.forwardedFrames;
    }

    public final int fpFetchAutoStreamLaunchSessionsSent() {
        return this.carPlayStartSessionsSent;
    }
}
