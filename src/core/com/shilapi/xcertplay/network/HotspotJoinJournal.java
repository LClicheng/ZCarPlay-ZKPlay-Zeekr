package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotJoinJournal.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001e*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0003\u001c\u001d\u001eBK\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016J\u0014\u0010\u0017\u001a\u00020\u0018*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinJournal;", "C", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Store;", "directory", "Ljava/io/File;", "firmware", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "codec", "Lcom/shilapi/xcertplay/network/HotspotJoinJournal$Codec;", "syncFile", "Lkotlin/Function1;", "Ljava/io/FileOutputStream;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "syncDirectory", "Lkotlin/Function0;", "<init>", "(Ljava/io/File;Ljava/lang/String;Lcom/shilapi/xcertplay/network/HotspotJoinJournal$Codec;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "file", "Landroid/util/AtomicFile;", "load", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Record;", "save", "record", "readBytesBounded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/io/InputStream;", "limit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Codec", "FirmwareChanged", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotJoinJournal<C> implements com.shilapi.xcertplay.network.HotspotJoinTransaction.Store<C> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.network.HotspotJoinJournal.Companion INSTANCE = new com.shilapi.xcertplay.network.HotspotJoinJournal.Companion(null);
    private static final int MAGIC = 1145589809;
    private static final int MAX_BYTES = 532480;
    private static final int MAX_SNAPSHOT = 262144;
    private static final int VERSION = 1;
    private final com.shilapi.xcertplay.network.HotspotJoinJournal.Codec<C> codec;
    private final android.util.AtomicFile file;
    private final java.lang.String firmware;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> syncDirectory;
    private final kotlin.jvm.functions.Function1<java.io.FileOutputStream, kotlin.Unit> syncFile;

    /* JADX INFO: compiled from: HotspotJoinJournal.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0007\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinJournal$Codec;", "C", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "encode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "config", "(Ljava/lang/Object;)[B", "decode", "bytes", "([B)Ljava/lang/Object;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Codec<C> {
        C decode(byte[] bytes);

        byte[] encode(C config);
    }

    /* JADX INFO: compiled from: HotspotJoinJournal.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinJournal$FirmwareChanged;", "Ljava/io/IOException;", "<init>", "()V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FirmwareChanged extends java.io.IOException {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotspotJoinJournal(java.io.File file, java.lang.String str, com.shilapi.xcertplay.network.HotspotJoinJournal.Codec<C> codec, kotlin.jvm.functions.Function1<? super java.io.FileOutputStream, kotlin.Unit> function1, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "directory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "firmware");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "syncFile");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "syncDirectory");
        this.firmware = str;
        this.codec = codec;
        this.syncFile = function1;
        this.syncDirectory = function0;
        this.file = new android.util.AtomicFile(new java.io.File(file, "journal"));
    }

    public /* synthetic */ HotspotJoinJournal(java.io.File file, java.lang.String str, com.shilapi.xcertplay.network.HotspotJoinJournal.Codec codec, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function0 function0, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(file, str, codec, (i & 8) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.HotspotJoinJournal$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.HotspotJoinJournal._init_$lambda$0((java.io.FileOutputStream) obj);
            }
        } : function1, (i & 16) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.HotspotJoinJournal$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return kotlin.Unit.INSTANCE;
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.io.FileOutputStream fileOutputStream) throws java.io.SyncFailedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fileOutputStream, com.shilapi.xcertplay.AppLocale.ITALIAN);
        fileOutputStream.getFD().sync();
        return kotlin.Unit.INSTANCE;
    }

    @Override // com.shilapi.xcertplay.network.HotspotJoinTransaction.Store
    public com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> load() throws java.io.IOException {
        if (!this.file.getBaseFile().exists()) {
            if (!new java.io.File(this.file.getBaseFile().getPath() + ".bak").exists()) {
                return null;
            }
        }
        java.io.FileInputStream fileInputStreamOpenRead = this.file.openRead();
        try {
            java.io.FileInputStream fileInputStream = fileInputStreamOpenRead;
            kotlin.jvm.internal.Intrinsics.checkNotNull(fileInputStream);
            byte[] bArrFpScanBytesBounded = fpScanBytesBounded(fileInputStream, MAX_BYTES);
            kotlin.io.CloseableKt.closeFinally(fileInputStreamOpenRead, (java.lang.Throwable) null);
            if (bArrFpScanBytesBounded.length < 32) {
                throw new java.io.IOException();
            }
            byte[] bArrCopyOf = java.util.Arrays.copyOf(bArrFpScanBytesBounded, bArrFpScanBytesBounded.length - 32);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            if (!java.security.MessageDigest.isEqual(INSTANCE.digest(bArrCopyOf), kotlin.collections.ArraysKt.copyOfRange(bArrFpScanBytesBounded, bArrCopyOf.length, bArrFpScanBytesBounded.length))) {
                throw new java.io.IOException();
            }
            java.io.DataInputStream dataInputStream = new java.io.DataInputStream(new java.io.ByteArrayInputStream(bArrCopyOf));
            try {
                java.io.DataInputStream dataInputStream2 = dataInputStream;
                if (dataInputStream2.readInt() != MAGIC || dataInputStream2.readInt() != 1) {
                    throw new java.io.IOException();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(dataInputStream2.readUTF(), this.firmware)) {
                    throw new com.shilapi.xcertplay.network.HotspotJoinJournal.FirmwareChanged();
                }
                java.lang.String utf = dataInputStream2.readUTF();
                com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage stage = (com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage) kotlin.collections.CollectionsKt.getOrNull(com.shilapi.xcertplay.network.HotspotJoinTransaction.Stage.getEntries(), dataInputStream2.readInt());
                if (stage == null) {
                    throw new java.io.IOException();
                }
                java.lang.Object objLoad$lambda$4$snapshot = load$lambda$4$snapshot(dataInputStream2, this);
                java.lang.Object objLoad$lambda$4$snapshot2 = load$lambda$4$snapshot(dataInputStream2, this);
                if (dataInputStream2.available() != 0) {
                    throw new java.io.IOException();
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(utf);
                com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> record = new com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<>(utf, this.firmware, objLoad$lambda$4$snapshot, objLoad$lambda$4$snapshot2, stage);
                kotlin.io.CloseableKt.closeFinally(dataInputStream, (java.lang.Throwable) null);
                return record;
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(dataInputStream, th);
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            try {
                throw th3;
            } catch (java.lang.Throwable th4) {
                kotlin.io.CloseableKt.closeFinally(fileInputStreamOpenRead, th3);
                throw th4;
            }
        }
    }

    private static final <C> C load$lambda$4$snapshot(java.io.DataInputStream dataInputStream, com.shilapi.xcertplay.network.HotspotJoinJournal<C> hotspotJoinJournal) throws java.io.IOException {
        int i = dataInputStream.readInt();
        if (1 > i || i >= 262145 || i > dataInputStream.available()) {
            throw new java.io.IOException();
        }
        com.shilapi.xcertplay.network.HotspotJoinJournal.Codec<C> codec = ((com.shilapi.xcertplay.network.HotspotJoinJournal) hotspotJoinJournal).codec;
        byte[] bArr = new byte[i];
        dataInputStream.readFully(bArr);
        return codec.decode(bArr);
    }

    @Override // com.shilapi.xcertplay.network.HotspotJoinTransaction.Store
    public void save(com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> record) throws java.lang.Exception {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(record, "record");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(record.getFirmware(), this.firmware)) {
            throw new com.shilapi.xcertplay.network.HotspotJoinJournal.FirmwareChanged();
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
        try {
            java.io.DataOutputStream dataOutputStream2 = dataOutputStream;
            dataOutputStream2.writeInt(MAGIC);
            dataOutputStream2.writeInt(1);
            dataOutputStream2.writeUTF(this.firmware);
            dataOutputStream2.writeUTF(record.getToken());
            dataOutputStream2.writeInt(record.getStage().ordinal());
            java.util.Iterator it = kotlin.collections.CollectionsKt.listOf(new java.lang.Object[]{record.getOriginal(), record.getTarget()}).iterator();
            while (it.hasNext()) {
                byte[] bArrEncode = this.codec.encode((C) it.next());
                int length = bArrEncode.length;
                if (1 > length || length >= 262145) {
                    throw new java.io.IOException();
                }
                dataOutputStream2.writeInt(bArrEncode.length);
                dataOutputStream2.write(bArrEncode);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            kotlin.io.CloseableKt.closeFinally(dataOutputStream, (java.lang.Throwable) null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            java.io.FileOutputStream fileOutputStreamStartWrite = this.file.startWrite();
            try {
                fileOutputStreamStartWrite.write(byteArray);
                com.shilapi.xcertplay.network.HotspotJoinJournal.Companion companion = INSTANCE;
                kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
                fileOutputStreamStartWrite.write(companion.digest(byteArray));
                kotlin.jvm.functions.Function1<java.io.FileOutputStream, kotlin.Unit> function1 = this.syncFile;
                kotlin.jvm.internal.Intrinsics.checkNotNull(fileOutputStreamStartWrite);
                function1.invoke(fileOutputStreamStartWrite);
                this.file.finishWrite(fileOutputStreamStartWrite);
                this.syncDirectory.invoke();
                com.shilapi.xcertplay.network.HotspotJoinTransaction.Record<C> recordLoad = load();
                if (recordLoad == null) {
                    throw new java.io.IOException();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(recordLoad.getToken(), record.getToken()) || recordLoad.getStage() != record.getStage() || !kotlin.jvm.internal.Intrinsics.areEqual(recordLoad.getOriginal(), record.getOriginal()) || !kotlin.jvm.internal.Intrinsics.areEqual(recordLoad.getTarget(), record.getTarget())) {
                    throw new java.io.IOException();
                }
            } catch (java.lang.Exception e) {
                this.file.failWrite(fileOutputStreamStartWrite);
                throw e;
            }
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(dataOutputStream, th);
                throw th2;
            }
        }
    }

    private final byte[] fpScanBytesBounded(java.io.InputStream inputStream, int i) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        byte[] bArr = new byte[com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 >= 0) {
                if (byteArrayOutputStream.size() + i2 > i) {
                    throw new java.io.IOException();
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            }
        }
    }

    /* JADX INFO: compiled from: HotspotJoinJournal.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinJournal$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAGIC", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "VERSION", "MAX_SNAPSHOT", "MAX_BYTES", "digest", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytes", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final byte[] digest(byte[] bytes) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
            byte[] bArrDigest = java.security.MessageDigest.getInstance("SHA-256").digest(bytes);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return bArrDigest;
        }
    }
}
