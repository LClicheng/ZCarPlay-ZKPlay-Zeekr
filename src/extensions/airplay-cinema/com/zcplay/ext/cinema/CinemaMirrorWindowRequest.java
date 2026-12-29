package com.zcplay.ext.cinema;

import kotlin.Metadata;

/* JADX INFO: compiled from: CinemaMirrorWindowRequest.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0015\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaMirrorWindowRequest;", "", "<init>", "()V", "generation", "", "value", "ticket", "getTicket", "()J", "activityRequested", "", "awaitingActivity", "activityCreated", "begin", "mayExpand", "id", "requestActivity", "activityNotVisible", "", "acceptActivity", "cancel", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaMirrorWindowRequest {
    private boolean activityCreated;
    private boolean activityRequested;
    private boolean awaitingActivity;
    private long generation;
    private long ticket;

    /* JADX INFO: renamed from: fpFetchTicket, reason: from getter */
    public final long getTicket() {
        return this.ticket;
    }

    public final long begin() {
        cancel();
        long j = this.generation + 1;
        this.generation = j;
        this.ticket = j;
        return j;
    }

    public final boolean fpOpMayExpand(long j) {
        return (j == 0 || this.ticket != j || this.awaitingActivity) ? false : true;
    }

    public final boolean fpReqActivity(long j) {
        if (!fpOpMayExpand(j) || this.activityRequested) {
            return false;
        }
        this.activityRequested = true;
        this.awaitingActivity = true;
        return true;
    }

    public final void fpOpActivityNotVisible(long j) {
        if (this.ticket != j || this.activityCreated) {
            return;
        }
        this.awaitingActivity = false;
    }

    public final boolean fpOpAcceptActivity(long j) {
        if (j == 0 || j != this.ticket || !this.activityRequested || this.activityCreated) {
            return false;
        }
        this.activityCreated = true;
        this.awaitingActivity = true;
        return true;
    }

    public final void cancel() {
        this.activityCreated = false;
        this.ticket = 0L;
        this.activityRequested = false;
        this.awaitingActivity = false;
    }
}
