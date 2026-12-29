package com.zcplay.shell.api;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModuleModels.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/zcplay/shell/api/LanTransferSessionInfo;", "", "port", "", "pairingCode", "", "sessionToken", "baseUrls", "", "qrDirectUrl", "expiresAtMs", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;J)V", "getPort", "()I", "getPairingCode", "()Ljava/lang/String;", "getSessionToken", "getBaseUrls", "()Ljava/util/List;", "getQrDirectUrl", "getExpiresAtMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LanTransferSessionInfo {
    private final List<String> baseUrls;
    private final long expiresAtMs;
    private final String pairingCode;
    private final int port;
    private final String qrDirectUrl;
    private final String sessionToken;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LanTransferSessionInfo copy$default(LanTransferSessionInfo lanTransferSessionInfo, int i, String str, String str2, List list, String str3, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lanTransferSessionInfo.port;
        }
        if ((i2 & 2) != 0) {
            str = lanTransferSessionInfo.pairingCode;
        }
        if ((i2 & 4) != 0) {
            str2 = lanTransferSessionInfo.sessionToken;
        }
        if ((i2 & 8) != 0) {
            list = lanTransferSessionInfo.baseUrls;
        }
        if ((i2 & 16) != 0) {
            str3 = lanTransferSessionInfo.qrDirectUrl;
        }
        if ((i2 & 32) != 0) {
            j = lanTransferSessionInfo.expiresAtMs;
        }
        long j2 = j;
        String str4 = str3;
        String str5 = str2;
        return lanTransferSessionInfo.copy(i, str, str5, list, str4, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPairingCode() {
        return this.pairingCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final List<String> component4() {
        return this.baseUrls;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getQrDirectUrl() {
        return this.qrDirectUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final LanTransferSessionInfo copy(int port, String pairingCode, String sessionToken, List<String> baseUrls, String qrDirectUrl, long expiresAtMs) {
        Intrinsics.checkNotNullParameter(pairingCode, "pairingCode");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(baseUrls, "baseUrls");
        Intrinsics.checkNotNullParameter(qrDirectUrl, "qrDirectUrl");
        return new LanTransferSessionInfo(port, pairingCode, sessionToken, baseUrls, qrDirectUrl, expiresAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanTransferSessionInfo)) {
            return false;
        }
        LanTransferSessionInfo lanTransferSessionInfo = (LanTransferSessionInfo) other;
        return this.port == lanTransferSessionInfo.port && Intrinsics.areEqual(this.pairingCode, lanTransferSessionInfo.pairingCode) && Intrinsics.areEqual(this.sessionToken, lanTransferSessionInfo.sessionToken) && Intrinsics.areEqual(this.baseUrls, lanTransferSessionInfo.baseUrls) && Intrinsics.areEqual(this.qrDirectUrl, lanTransferSessionInfo.qrDirectUrl) && this.expiresAtMs == lanTransferSessionInfo.expiresAtMs;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.port) * 31) + this.pairingCode.hashCode()) * 31) + this.sessionToken.hashCode()) * 31) + this.baseUrls.hashCode()) * 31) + this.qrDirectUrl.hashCode()) * 31) + Long.hashCode(this.expiresAtMs);
    }

    public String toString() {
        return "LanTransferSessionInfo(port=" + this.port + ", pairingCode=" + this.pairingCode + ", sessionToken=" + this.sessionToken + ", baseUrls=" + this.baseUrls + ", qrDirectUrl=" + this.qrDirectUrl + ", expiresAtMs=" + this.expiresAtMs + ")";
    }

    public LanTransferSessionInfo(int i, String pairingCode, String sessionToken, List<String> baseUrls, String qrDirectUrl, long j) {
        Intrinsics.checkNotNullParameter(pairingCode, "pairingCode");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(baseUrls, "baseUrls");
        Intrinsics.checkNotNullParameter(qrDirectUrl, "qrDirectUrl");
        this.port = i;
        this.pairingCode = pairingCode;
        this.sessionToken = sessionToken;
        this.baseUrls = baseUrls;
        this.qrDirectUrl = qrDirectUrl;
        this.expiresAtMs = j;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getPairingCode() {
        return this.pairingCode;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final List<String> getBaseUrls() {
        return this.baseUrls;
    }

    public final String getQrDirectUrl() {
        return this.qrDirectUrl;
    }

    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }
}
