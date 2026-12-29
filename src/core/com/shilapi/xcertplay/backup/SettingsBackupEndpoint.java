package com.shilapi.xcertplay.backup;

/* JADX INFO: compiled from: SettingsBackupServer.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/backup/SettingsBackupEndpoint;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "port", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "code", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getPort", "()I", "getToken", "()Ljava/lang/String;", "getCode", "url", "address", "typedAddress", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SettingsBackupEndpoint {
    private final java.lang.String code;
    private final int port;
    private final java.lang.String token;

    public static /* synthetic */ com.shilapi.xcertplay.backup.SettingsBackupEndpoint copy$default(com.shilapi.xcertplay.backup.SettingsBackupEndpoint settingsBackupEndpoint, int i, java.lang.String str, java.lang.String str2, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = settingsBackupEndpoint.port;
        }
        if ((i2 & 2) != 0) {
            str = settingsBackupEndpoint.token;
        }
        if ((i2 & 4) != 0) {
            str2 = settingsBackupEndpoint.code;
        }
        return settingsBackupEndpoint.copy(i, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getCode() {
        return this.code;
    }

    public final com.shilapi.xcertplay.backup.SettingsBackupEndpoint copy(int port, java.lang.String token, java.lang.String code) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(code, "code");
        return new com.shilapi.xcertplay.backup.SettingsBackupEndpoint(port, token, code);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.backup.SettingsBackupEndpoint)) {
            return false;
        }
        com.shilapi.xcertplay.backup.SettingsBackupEndpoint settingsBackupEndpoint = (com.shilapi.xcertplay.backup.SettingsBackupEndpoint) other;
        return this.port == settingsBackupEndpoint.port && kotlin.jvm.internal.Intrinsics.areEqual(this.token, settingsBackupEndpoint.token) && kotlin.jvm.internal.Intrinsics.areEqual(this.code, settingsBackupEndpoint.code);
    }

    public int hashCode() {
        return (((java.lang.Integer.hashCode(this.port) * 31) + this.token.hashCode()) * 31) + this.code.hashCode();
    }

    public java.lang.String toString() {
        return "SettingsBackupEndpoint(port=" + this.port + ", token=" + this.token + ", code=" + this.code + ")";
    }

    public SettingsBackupEndpoint(int i, java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "code");
        this.port = i;
        this.token = str;
        this.code = str2;
    }

    public /* synthetic */ SettingsBackupEndpoint(int i, java.lang.String str, java.lang.String str2, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str2);
    }

    public final java.lang.String getCode() {
        return this.code;
    }

    public final int getPort() {
        return this.port;
    }

    public final java.lang.String getToken() {
        return this.token;
    }

    public final java.lang.String url(java.lang.String address) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
        return "http://" + address + ":" + this.port + "/b/" + this.token + "/";
    }

    public final java.lang.String fpTypedAddr(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "address");
        return str + ":" + this.port;
    }
}
