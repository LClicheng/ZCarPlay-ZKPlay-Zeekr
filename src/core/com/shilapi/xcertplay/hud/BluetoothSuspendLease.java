package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: BluetoothSuspendLease.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0001¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0001¢\u0006\u0002\u0010\u0014J\r\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u0011J\u0006\u0010\u0019\u001a\u00020\u0006J\r\u0010\u001a\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0011J\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0011J\u000e\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0011J\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0011H\u0002J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0011H\u0002J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u001bJ\u000f\u0010#\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u001bJ\b\u0010$\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/hud/BluetoothSuspendLease;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "journal", "Lcom/shilapi/xcertplay/hud/BluetoothRestoreJournal;", "readEnabled", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "requestEnabled", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "awaitEnabled", "<init>", "(Lcom/shilapi/xcertplay/hud/BluetoothRestoreJournal;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "stateLock", "commandLock", "owner", "generation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "begin", "requester", "(Ljava/lang/Object;)Ljava/lang/Long;", "end", "recoveryOnAppOpen", "()Ljava/lang/Long;", "beforeHandshake", "isSuspended", "radioEnabled", "()Ljava/lang/Boolean;", "isCurrent", "ticket", "suspend", com.shilapi.xcertplay.network.WifiScanPauseMain.RESTORE, "current", "currentRecovery", "pending", "enabled", "restoreOwned", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BluetoothSuspendLease {
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, java.lang.Boolean> awaitEnabled;
    private final java.lang.Object commandLock;
    private long generation;
    private final com.shilapi.xcertplay.hud.BluetoothRestoreJournal journal;
    private java.lang.Object owner;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> readEnabled;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> requestEnabled;
    private final java.lang.Object stateLock;

    /* JADX WARN: Multi-variable type inference failed */
    public BluetoothSuspendLease(com.shilapi.xcertplay.hud.BluetoothRestoreJournal bluetoothRestoreJournal, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super java.lang.Boolean, java.lang.Boolean> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bluetoothRestoreJournal, "journal");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "readEnabled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "requestEnabled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "awaitEnabled");
        this.journal = bluetoothRestoreJournal;
        this.readEnabled = function0;
        this.requestEnabled = function1;
        this.awaitEnabled = function2;
        this.stateLock = new java.lang.Object();
        this.commandLock = new java.lang.Object();
    }

    public final java.lang.Long begin(java.lang.Object requester) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requester, "requester");
        synchronized (this.stateLock) {
            if (this.owner == requester) {
                return null;
            }
            this.owner = requester;
            long j = this.generation + 1;
            this.generation = j;
            return java.lang.Long.valueOf(j);
        }
    }

    public final java.lang.Long end(java.lang.Object requester) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requester, "requester");
        synchronized (this.stateLock) {
            if (this.owner != requester) {
                return null;
            }
            this.owner = null;
            long j = this.generation + 1;
            this.generation = j;
            return java.lang.Long.valueOf(j);
        }
    }

    public final java.lang.Long fpRescueOnClientEnter() {
        synchronized (this.stateLock) {
            if (this.owner != null) {
                return null;
            }
            return java.lang.Long.valueOf(this.generation);
        }
    }

    public final long fpOpBeforeHandshake() {
        long j;
        synchronized (this.stateLock) {
            this.owner = null;
            j = this.generation + 1;
            this.generation = j;
        }
        return j;
    }

    public final boolean isSuspended() {
        return kotlin.jvm.internal.Intrinsics.areEqual(pending(), true) && kotlin.jvm.internal.Intrinsics.areEqual(enabled(), false);
    }

    public final java.lang.Boolean fpOpRadioEnabled() {
        return enabled();
    }

    public final boolean isCurrent(long ticket) {
        return current(ticket);
    }

    public final boolean suspend(long ticket) {
        java.lang.Object obj;
        java.lang.Object obj2;
        synchronized (this.commandLock) {
            if (!current(ticket)) {
                return false;
            }
            if (!fpRecoverOwned()) {
                return false;
            }
            if (!current(ticket) || !kotlin.jvm.internal.Intrinsics.areEqual(enabled(), true)) {
                return false;
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease = this;
                obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(this.journal.write(true)));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = false;
            }
            if (!((java.lang.Boolean) obj).booleanValue()) {
                return false;
            }
            if (!current(ticket)) {
                fpRecoverOwned();
                return false;
            }
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease2 = this;
                this.requestEnabled.invoke(false);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            try {
                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease3 = this;
                java.lang.Boolean bool = (java.lang.Boolean) this.awaitEnabled.invoke(false);
                bool.booleanValue();
                obj2 = kotlin.Result.constructor-impl(bool);
            } catch (java.lang.Throwable th3) {
                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
            }
            if (kotlin.Result.isFailure-impl(obj2)) {
                obj2 = false;
            }
            if (((java.lang.Boolean) obj2).booleanValue() && current(ticket)) {
                return true;
            }
            fpRecoverOwned();
            return false;
        }
    }

    public final boolean restore(long ticket) {
        synchronized (this.commandLock) {
            if (!fpActiveRescue(ticket)) {
                return false;
            }
            return fpRecoverOwned();
        }
    }

    private final boolean current(long ticket) {
        boolean z;
        synchronized (this.stateLock) {
            z = this.generation == ticket && this.owner != null;
        }
        return z;
    }

    private final boolean fpActiveRescue(long j) {
        boolean z;
        synchronized (this.stateLock) {
            z = this.generation == j && this.owner == null;
        }
        return z;
    }

    private final java.lang.Boolean pending() {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease = this;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(this.journal.pending()));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (java.lang.Boolean) obj;
    }

    private final java.lang.Boolean enabled() {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease = this;
            obj = kotlin.Result.constructor-impl((java.lang.Boolean) this.readEnabled.invoke());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (java.lang.Boolean) obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean fpRecoverOwned() throws kotlin.NoWhenBranchMatchedException {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Boolean boolPending = pending();
        java.lang.Object obj3 = false;
        if (boolPending == null) {
            return false;
        }
        if (!boolPending.booleanValue()) {
            return true;
        }
        java.lang.Boolean boolEnabled = enabled();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(boolEnabled, true)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(boolEnabled, obj3)) {
                if (boolEnabled == null) {
                    return false;
                }
                throw new kotlin.NoWhenBranchMatchedException();
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease = this;
                this.requestEnabled.invoke(true);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease2 = this;
                java.lang.Boolean bool = (java.lang.Boolean) this.awaitEnabled.invoke(true);
                bool.booleanValue();
                obj2 = kotlin.Result.constructor-impl(bool);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            if (kotlin.Result.isFailure-impl(obj2)) {
                obj2 = obj3;
            }
            if (!((java.lang.Boolean) obj2).booleanValue()) {
                return false;
            }
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease3 = this;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(this.journal.write(false)));
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        return ((java.lang.Boolean) (kotlin.Result.isFailure-impl(obj) ? false : obj)).booleanValue();
    }
}
