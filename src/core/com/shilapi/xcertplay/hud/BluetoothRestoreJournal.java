package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: BluetoothSuspendLease.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/hud/BluetoothRestoreJournal;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pending", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "write", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BluetoothRestoreJournal {
    boolean pending();

    boolean write(boolean pending);
}
