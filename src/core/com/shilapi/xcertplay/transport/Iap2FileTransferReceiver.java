package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2FileTransferReceiver.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001d\u001e\u001fB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0003H\u0002J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2FileTransferReceiver;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maximumArtworkBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "pending", "Ljava/util/LinkedHashMap;", "Lcom/shilapi/xcertplay/transport/Iap2FileTransferReceiver$Pending;", "Lkotlin/collections/LinkedHashMap;", "accept", "Lcom/shilapi/xcertplay/transport/Iap2FileTransferReceiver$Outcome;", "datagram", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clear", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setup", "id", "data", "flags", "rejected", "start", "cancel", "success", "readU64", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytes", "offset", "readU16", "Outcome", "Pending", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2FileTransferReceiver {
    public static final int DEFAULT_MAXIMUM_ARTWORK_BYTES = 2097152;
    private static final int FILE_TYPE_OFFSET = 10;
    private static final int FLAG_LAST = 64;
    private static final int HEADER_BYTES = 2;
    private static final int MAXIMUM_PENDING_TRANSFERS = 4;
    private static final int NOW_PLAYING_ARTWORK_TYPE = 2;
    private static final int OPCODE_CANCEL = 2;
    private static final int OPCODE_DATA = 0;
    private static final int OPCODE_MASK = 15;
    private static final int OPCODE_SETUP = 4;
    private static final int OPCODE_START = 1;
    private static final int OPCODE_SUCCESS = 5;
    private static final int SIZE_OFFSET = 2;
    private static final int VERSION_2_SETUP_BYTES = 12;
    private final int maximumArtworkBytes;
    private final java.util.LinkedHashMap<java.lang.Integer, com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending> pending;

    public Iap2FileTransferReceiver() {
        this(0, 1, null);
    }

    public Iap2FileTransferReceiver(int i) {
        this.maximumArtworkBytes = i;
        this.pending = new java.util.LinkedHashMap<>();
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ Iap2FileTransferReceiver(int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? DEFAULT_MAXIMUM_ARTWORK_BYTES : i);
    }

    /* JADX INFO: compiled from: Iap2FileTransferReceiver.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2FileTransferReceiver$Outcome;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "replies", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "completed", "Lcom/shilapi/xcertplay/transport/Iap2ArtworkTransfer;", "<init>", "(Ljava/util/List;Lcom/shilapi/xcertplay/transport/Iap2ArtworkTransfer;)V", "getReplies", "()Ljava/util/List;", "getCompleted", "()Lcom/shilapi/xcertplay/transport/Iap2ArtworkTransfer;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Outcome {
        private final com.shilapi.xcertplay.transport.Iap2ArtworkTransfer completed;
        private final java.util.List<byte[]> replies;

        /* JADX WARN: Multi-variable type inference failed */
        public Outcome() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome copy$default(com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome outcome, java.util.List list, com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransfer, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                list = outcome.replies;
            }
            if ((i & 2) != 0) {
                iap2ArtworkTransfer = outcome.completed;
            }
            return outcome.copy(list, iap2ArtworkTransfer);
        }

        public final java.util.List<byte[]> component1() {
            return this.replies;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.transport.Iap2ArtworkTransfer getCompleted() {
            return this.completed;
        }

        public final com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome copy(java.util.List<byte[]> replies, com.shilapi.xcertplay.transport.Iap2ArtworkTransfer completed) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(replies, "replies");
            return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(replies, completed);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome)) {
                return false;
            }
            com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome outcome = (com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.replies, outcome.replies) && kotlin.jvm.internal.Intrinsics.areEqual(this.completed, outcome.completed);
        }

        public int hashCode() {
            int iHashCode = this.replies.hashCode() * 31;
            com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransfer = this.completed;
            return iHashCode + (iap2ArtworkTransfer == null ? 0 : iap2ArtworkTransfer.hashCode());
        }

        public java.lang.String toString() {
            return "Outcome(replies=" + this.replies + ", completed=" + this.completed + ")";
        }

        public Outcome(java.util.List<byte[]> list, com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransfer) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "replies");
            this.replies = list;
            this.completed = iap2ArtworkTransfer;
        }

        public /* synthetic */ Outcome(java.util.List list, com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransfer, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : iap2ArtworkTransfer);
        }

        public final java.util.List<byte[]> fpFetchReplies() {
            return this.replies;
        }

        public final com.shilapi.xcertplay.transport.Iap2ArtworkTransfer getCompleted() {
            return this.completed;
        }
    }

    /* JADX INFO: compiled from: Iap2FileTransferReceiver.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2FileTransferReceiver$Pending;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expectedBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "output", "Ljava/io/ByteArrayOutputStream;", "<init>", "(ILjava/io/ByteArrayOutputStream;)V", "getExpectedBytes", "()I", "getOutput", "()Ljava/io/ByteArrayOutputStream;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Pending {
        private final int expectedBytes;
        private final java.io.ByteArrayOutputStream output;

        public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending copy$default(com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending pending, int i, java.io.ByteArrayOutputStream byteArrayOutputStream, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = pending.expectedBytes;
            }
            if ((i2 & 2) != 0) {
                byteArrayOutputStream = pending.output;
            }
            return pending.copy(i, byteArrayOutputStream);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getExpectedBytes() {
            return this.expectedBytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.io.ByteArrayOutputStream getOutput() {
            return this.output;
        }

        public final com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending copy(int expectedBytes, java.io.ByteArrayOutputStream output) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(output, "output");
            return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending(expectedBytes, output);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending)) {
                return false;
            }
            com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending pending = (com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending) other;
            return this.expectedBytes == pending.expectedBytes && kotlin.jvm.internal.Intrinsics.areEqual(this.output, pending.output);
        }

        public int hashCode() {
            return (java.lang.Integer.hashCode(this.expectedBytes) * 31) + this.output.hashCode();
        }

        public java.lang.String toString() {
            return "Pending(expectedBytes=" + this.expectedBytes + ", output=" + this.output + ")";
        }

        public Pending(int i, java.io.ByteArrayOutputStream byteArrayOutputStream) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(byteArrayOutputStream, "output");
            this.expectedBytes = i;
            this.output = byteArrayOutputStream;
        }

        public final int fpFetchExpectedBytes() {
            return this.expectedBytes;
        }

        public /* synthetic */ Pending(int i, java.io.ByteArrayOutputStream byteArrayOutputStream, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? new java.io.ByteArrayOutputStream(i) : byteArrayOutputStream);
        }

        public final java.io.ByteArrayOutputStream getOutput() {
            return this.output;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome accept(byte[] datagram) {
        com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome outcomeData;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(datagram, "datagram");
        int i = 3;
        java.util.List list = null;
        java.lang.Object[] objArr = 0;
        java.lang.Object[] objArr2 = 0;
        java.lang.Object[] objArr3 = 0;
        java.lang.Object[] objArr4 = 0;
        java.lang.Object[] objArr5 = 0;
        java.lang.Object[] objArr6 = 0;
        java.lang.Object[] objArr7 = 0;
        java.lang.Object[] objArr8 = 0;
        java.lang.Object[] objArr9 = 0;
        java.lang.Object[] objArr10 = 0;
        if (datagram.length < 2) {
            return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(list, objArr10 == true ? 1 : 0, i, objArr9 == true ? 1 : 0);
        }
        int i2 = datagram[0] & 255;
        int i3 = 1;
        byte b = datagram[1];
        int i4 = b & 255;
        int i5 = b & 15;
        if (i5 == 0) {
            outcomeData = data(i2, i4, datagram);
        } else if (i5 != 2) {
            if (i5 == 4) {
                outcomeData = setup(i2, datagram);
            } else {
                outcomeData = new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(objArr8 == true ? 1 : 0, objArr7 == true ? 1 : 0, i, objArr6 == true ? 1 : 0);
            }
        } else {
            if (this.pending.remove(java.lang.Integer.valueOf(i2)) == null) {
                return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
            }
            outcomeData = new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(objArr2 == true ? 1 : 0, new com.shilapi.xcertplay.transport.Iap2ArtworkTransfer(i2, new byte[0]), i3, objArr == true ? 1 : 0);
        }
        return outcomeData;
    }

    public final synchronized void clear() {
        this.pending.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome setup(int id, byte[] datagram) {
        this.pending.remove(java.lang.Integer.valueOf(id));
        int i = 2;
        com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransfer = null;
        java.lang.Object[] objArr = 0;
        java.lang.Object[] objArr2 = 0;
        java.lang.Object[] objArr3 = 0;
        java.lang.Object[] objArr4 = 0;
        java.lang.Object[] objArr5 = 0;
        java.lang.Object[] objArr6 = 0;
        java.lang.Object[] objArr7 = 0;
        if (datagram.length < 12) {
            return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(kotlin.collections.CollectionsKt.listOf(cancel(id)), iap2ArtworkTransfer, i, objArr7 == true ? 1 : 0);
        }
        long jFpScanU64 = fpScanU64(datagram, 2);
        if (fpScanU16(datagram, 10) != 2) {
            return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(kotlin.collections.CollectionsKt.listOf(cancel(id)), objArr6 == true ? 1 : 0, i, objArr5 == true ? 1 : 0);
        }
        if (jFpScanU64 < 0 || jFpScanU64 > this.maximumArtworkBytes) {
            return rejected(id);
        }
        if (jFpScanU64 == 0) {
            return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(kotlin.collections.CollectionsKt.listOf(new byte[][]{start(id), success(id)}), new com.shilapi.xcertplay.transport.Iap2ArtworkTransfer(id, new byte[0]));
        }
        this.pending.put(java.lang.Integer.valueOf(id), new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending((int) jFpScanU64, objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0));
        while (this.pending.size() > 4) {
            java.util.LinkedHashMap<java.lang.Integer, com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending> linkedHashMap = this.pending;
            java.util.Set<java.lang.Integer> setKeySet = linkedHashMap.keySet();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            linkedHashMap.remove(kotlin.collections.CollectionsKt.first(setKeySet));
        }
        return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(kotlin.collections.CollectionsKt.listOf(start(id)), objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome data(int id, int flags, byte[] datagram) {
        com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Pending pending = this.pending.get(java.lang.Integer.valueOf(id));
        int i = 3;
        java.util.List list = null;
        java.lang.Object[] objArr = 0;
        java.lang.Object[] objArr2 = 0;
        java.lang.Object[] objArr3 = 0;
        java.lang.Object[] objArr4 = 0;
        java.lang.Object[] objArr5 = 0;
        if (pending == null) {
            return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(list, objArr5 == true ? 1 : 0, i, objArr4 == true ? 1 : 0);
        }
        int length = datagram.length - 2;
        if (length > pending.fpFetchExpectedBytes() - pending.getOutput().size()) {
            this.pending.remove(java.lang.Integer.valueOf(id));
            return rejected(id);
        }
        pending.getOutput().write(datagram, 2, length);
        if ((flags & 64) == 0 && pending.getOutput().size() < pending.fpFetchExpectedBytes()) {
            return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
        }
        this.pending.remove(java.lang.Integer.valueOf(id));
        if (pending.getOutput().size() != pending.fpFetchExpectedBytes()) {
            return rejected(id);
        }
        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(success(id));
        byte[] byteArray = pending.getOutput().toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(listListOf, new com.shilapi.xcertplay.transport.Iap2ArtworkTransfer(id, byteArray));
    }

    private final com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome rejected(int id) {
        return new com.shilapi.xcertplay.transport.Iap2FileTransferReceiver.Outcome(kotlin.collections.CollectionsKt.listOf(cancel(id)), new com.shilapi.xcertplay.transport.Iap2ArtworkTransfer(id, new byte[0]));
    }

    private final byte[] start(int id) {
        return new byte[]{(byte) id, 1};
    }

    private final byte[] cancel(int id) {
        return new byte[]{(byte) id, 2};
    }

    private final byte[] success(int id) {
        return new byte[]{(byte) id, 5};
    }

    private final long fpScanU64(byte[] bArr, int i) {
        long j = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            if (j < 0) {
                return -1L;
            }
            j = (j << 8) | (((long) bArr[i + i2]) & 255);
        }
        return j;
    }

    private final int fpScanU16(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }
}
