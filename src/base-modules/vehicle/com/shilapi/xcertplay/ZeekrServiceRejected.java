package com.shilapi.xcertplay;

import kotlin.Metadata;

/* JADX INFO: compiled from: ZeekrMediaCenterProtocol.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrServiceRejected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "code", "", "<init>", "(I)V", "getCode", "()I", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrServiceRejected extends Exception {
    private final int code;

    public ZeekrServiceRejected(int i) {
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }
}
