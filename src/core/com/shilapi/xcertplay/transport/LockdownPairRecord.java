package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownPairRecord.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#BQ\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010 \u001a\u00020!J\b\u0010\"\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\t\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001a¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairRecord;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hostId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "systemBuid", "wifiMacAddress", "devicePublicKeyPem", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceCertificatePem", "hostPrivateKeyPem", "hostCertificatePem", "rootPrivateKeyPem", "rootCertificatePem", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B[B[B[B[B[B)V", "getHostId", "()Ljava/lang/String;", "getSystemBuid", "getWifiMacAddress", "storedDevicePublicKeyPem", "storedDeviceCertificatePem", "storedHostPrivateKeyPem", "storedHostCertificatePem", "storedRootPrivateKeyPem", "storedRootCertificatePem", "getDevicePublicKeyPem", "()[B", "getDeviceCertificatePem", "getHostPrivateKeyPem", "getHostCertificatePem", "getRootPrivateKeyPem", "getRootCertificatePem", "toPairRequestDictionary", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Dictionary;", "toString", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LockdownPairRecord {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.LockdownPairRecord.Companion INSTANCE = new com.shilapi.xcertplay.transport.LockdownPairRecord.Companion(null);
    private final java.lang.String hostId;
    private final byte[] storedDeviceCertificatePem;
    private final byte[] storedDevicePublicKeyPem;
    private final byte[] storedHostCertificatePem;
    private final byte[] storedHostPrivateKeyPem;
    private final byte[] storedRootCertificatePem;
    private final byte[] storedRootPrivateKeyPem;
    private final java.lang.String systemBuid;
    private final java.lang.String wifiMacAddress;

    public /* synthetic */ LockdownPairRecord(java.lang.String str, java.lang.String str2, java.lang.String str3, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, bArr, bArr2, bArr3, bArr4, bArr5, bArr6);
    }

    private LockdownPairRecord(java.lang.String str, java.lang.String str2, java.lang.String str3, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        this.hostId = str;
        this.systemBuid = str2;
        this.wifiMacAddress = str3;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        this.storedDevicePublicKeyPem = bArrCopyOf;
        byte[] bArrCopyOf2 = java.util.Arrays.copyOf(bArr2, bArr2.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
        this.storedDeviceCertificatePem = bArrCopyOf2;
        byte[] bArrCopyOf3 = java.util.Arrays.copyOf(bArr3, bArr3.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf3, "copyOf(...)");
        this.storedHostPrivateKeyPem = bArrCopyOf3;
        byte[] bArrCopyOf4 = java.util.Arrays.copyOf(bArr4, bArr4.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf4, "copyOf(...)");
        this.storedHostCertificatePem = bArrCopyOf4;
        byte[] bArrCopyOf5 = java.util.Arrays.copyOf(bArr5, bArr5.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf5, "copyOf(...)");
        this.storedRootPrivateKeyPem = bArrCopyOf5;
        byte[] bArrCopyOf6 = java.util.Arrays.copyOf(bArr6, bArr6.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf6, "copyOf(...)");
        this.storedRootCertificatePem = bArrCopyOf6;
    }

    /* JADX INFO: renamed from: fpFetchPeerUid, reason: from getter */
    public final java.lang.String getHostId() {
        return this.hostId;
    }

    /* JADX INFO: renamed from: fpFetchSysBuid, reason: from getter */
    public final java.lang.String getSystemBuid() {
        return this.systemBuid;
    }

    public final java.lang.String getWifiMacAddress() {
        return this.wifiMacAddress;
    }

    public final byte[] fpFetchNodePublicTokPem() {
        byte[] bArr = this.storedDevicePublicKeyPem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpFetchNodeCertificatePem() {
        byte[] bArr = this.storedDeviceCertificatePem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpFetchPeerPrivateTokPem() {
        byte[] bArr = this.storedHostPrivateKeyPem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpFetchPeerCertificatePem() {
        byte[] bArr = this.storedHostCertificatePem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpFetchRootPrivateTokPem() {
        byte[] bArr = this.storedRootPrivateKeyPem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpFetchRootCertificatePem() {
        byte[] bArr = this.storedRootCertificatePem;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary fpToPairReqDictionary() {
        return new com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("DeviceCertificate", new com.shilapi.xcertplay.transport.LockdownPlistValue.Data(fpFetchNodeCertificatePem())), kotlin.TuplesKt.to("HostCertificate", new com.shilapi.xcertplay.transport.LockdownPlistValue.Data(fpFetchPeerCertificatePem())), kotlin.TuplesKt.to("HostID", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(this.hostId)), kotlin.TuplesKt.to("RootCertificate", new com.shilapi.xcertplay.transport.LockdownPlistValue.Data(fpFetchRootCertificatePem())), kotlin.TuplesKt.to("SystemBUID", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(this.systemBuid))}));
    }

    public java.lang.String toString() {
        return "LockdownPairRecord(redacted)";
    }

    /* JADX INFO: compiled from: LockdownPairRecord.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ5\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairRecord$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", com.shilapi.xcertplay.network.WifiScanPauseMain.RESTORE, "Lcom/shilapi/xcertplay/transport/LockdownPairRecord;", "hostId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "systemBuid", "wifiMacAddress", "devicePublicKeyPem", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceCertificatePem", "hostPrivateKeyPem", "hostCertificatePem", "rootPrivateKeyPem", "rootCertificatePem", "create", "material", "Lcom/shilapi/xcertplay/transport/CertificateMaterial;", "create$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.transport.LockdownPairRecord restore(java.lang.String hostId, java.lang.String systemBuid, java.lang.String wifiMacAddress, byte[] devicePublicKeyPem, byte[] deviceCertificatePem, byte[] hostPrivateKeyPem, byte[] hostCertificatePem, byte[] rootPrivateKeyPem, byte[] rootCertificatePem) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostId, "hostId");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(systemBuid, "systemBuid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifiMacAddress, "wifiMacAddress");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(devicePublicKeyPem, "devicePublicKeyPem");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceCertificatePem, "deviceCertificatePem");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostPrivateKeyPem, "hostPrivateKeyPem");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostCertificatePem, "hostCertificatePem");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootPrivateKeyPem, "rootPrivateKeyPem");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootCertificatePem, "rootCertificatePem");
            if (kotlin.text.StringsKt.isBlank(hostId)) {
                throw new java.lang.IllegalArgumentException("hostId must not be blank".toString());
            }
            if (kotlin.text.StringsKt.isBlank(systemBuid)) {
                throw new java.lang.IllegalArgumentException("systemBuid must not be blank".toString());
            }
            if (kotlin.text.StringsKt.isBlank(wifiMacAddress)) {
                throw new java.lang.IllegalArgumentException("wifiMacAddress must not be blank".toString());
            }
            java.util.Iterator it = kotlin.collections.CollectionsKt.listOf(new byte[][]{devicePublicKeyPem, deviceCertificatePem, hostPrivateKeyPem, hostCertificatePem, rootPrivateKeyPem, rootCertificatePem}).iterator();
            while (it.hasNext()) {
                if (((byte[]) it.next()).length == 0) {
                    throw new java.lang.IllegalArgumentException("PEM material must not be empty".toString());
                }
            }
            return new com.shilapi.xcertplay.transport.LockdownPairRecord(hostId, systemBuid, wifiMacAddress, devicePublicKeyPem, deviceCertificatePem, hostPrivateKeyPem, hostCertificatePem, rootPrivateKeyPem, rootCertificatePem, null);
        }

        public final com.shilapi.xcertplay.transport.LockdownPairRecord create$shared(java.lang.String hostId, java.lang.String systemBuid, java.lang.String wifiMacAddress, byte[] devicePublicKeyPem, com.shilapi.xcertplay.transport.CertificateMaterial material) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostId, "hostId");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(systemBuid, "systemBuid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifiMacAddress, "wifiMacAddress");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(devicePublicKeyPem, "devicePublicKeyPem");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(material, "material");
            return new com.shilapi.xcertplay.transport.LockdownPairRecord(hostId, systemBuid, wifiMacAddress, devicePublicKeyPem, material.fpFetchNodeCertificatePem(), material.fpFetchPeerPrivateTokPem(), material.fpFetchPeerCertificatePem(), material.fpFetchRootPrivateTokPem(), material.fpFetchRootCertificatePem(), null);
        }
    }
}
