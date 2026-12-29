package com.zcplay.shell.api;

import kotlin.Metadata;

/* JADX INFO: compiled from: ModuleModels.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/shell/api/LanTransferHandle;", "", "session", "Lcom/zcplay/shell/api/LanTransferSessionInfo;", "getSession", "()Lcom/zcplay/shell/api/LanTransferSessionInfo;", "stop", "", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LanTransferHandle {
    LanTransferSessionInfo getSession();

    void stop();
}
