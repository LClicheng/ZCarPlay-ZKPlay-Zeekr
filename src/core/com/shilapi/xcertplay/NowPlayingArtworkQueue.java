package com.shilapi.xcertplay;

/* JADX INFO: compiled from: NowPlayingArtworkQueue.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 5*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u00042345B\u0090\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007\u0012M\u0010\t\u001aI\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\n\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020\u0002J\u0006\u0010'\u001a\u00020\u0011J\b\u0010(\u001a\u00020\u0011H\u0002J\u001e\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\bJ\b\u0010,\u001a\u00020\u0011H\u0002J\b\u0010-\u001a\u00020\u0011H\u0002J\u0010\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u000200H\u0002J\u0010\u00101\u001a\u00020!2\u0006\u0010/\u001a\u000200H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000RU\u0010\t\u001aI\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c0\u001bj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u001e\u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f0\u001bj\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/shilapi/xcertplay/NowPlayingArtworkQueue;", "Image", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "worker", "Ljava/util/concurrent/Executor;", "main", "decode", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "publish", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "owner", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", "image", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "discard", "<init>", "(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "lock", "version", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "latest", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pending", "Ljava/util/LinkedHashMap;", "Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$Request;", "Lkotlin/collections/LinkedHashMap;", "ready", "Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$Result;", "workerScheduled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deliveryScheduled", "execute", "task", "Ljava/lang/Runnable;", "newSession", "clear", "clearLocked", "submit", "expected", "bytes", "drain", "deliver", "isCurrent", "info", "Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$RequestInfo;", "isCurrentLocked", "Request", "Result", "RequestInfo", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NowPlayingArtworkQueue<Image> {
    private static final com.shilapi.xcertplay.NowPlayingArtworkQueue.Companion Companion = new com.shilapi.xcertplay.NowPlayingArtworkQueue.Companion(null);

    @java.lang.Deprecated
    public static final int MAX_PENDING = 4;
    private final kotlin.jvm.functions.Function1<byte[], Image> decode;
    private boolean deliveryScheduled;
    private final kotlin.jvm.functions.Function1<Image, kotlin.Unit> discard;
    private final long[] latest;
    private final java.lang.Object lock;
    private final java.util.concurrent.Executor main;
    private java.lang.Object owner;
    private final java.util.LinkedHashMap<java.lang.Integer, com.shilapi.xcertplay.NowPlayingArtworkQueue.Request> pending;
    private final kotlin.jvm.functions.Function3<java.lang.Object, java.lang.Integer, Image, kotlin.Unit> publish;
    private final java.util.LinkedHashMap<java.lang.Integer, com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<Image>> ready;
    private long version;
    private final java.util.concurrent.Executor worker;
    private boolean workerScheduled;

    /* JADX WARN: Multi-variable type inference failed */
    public NowPlayingArtworkQueue(java.util.concurrent.Executor executor, java.util.concurrent.Executor executor2, kotlin.jvm.functions.Function1<? super byte[], ? extends Image> function1, kotlin.jvm.functions.Function3<java.lang.Object, ? super java.lang.Integer, ? super Image, kotlin.Unit> function3, kotlin.jvm.functions.Function1<? super Image, kotlin.Unit> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "worker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor2, "main");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "decode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "publish");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "discard");
        this.worker = executor;
        this.main = executor2;
        this.decode = function1;
        this.publish = function3;
        this.discard = function2;
        this.lock = new java.lang.Object();
        this.latest = new long[com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK];
        this.pending = new java.util.LinkedHashMap<>();
        this.ready = new java.util.LinkedHashMap<>();
    }

    /* JADX INFO: compiled from: NowPlayingArtworkQueue.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0001HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$Request;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "owner", "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "version", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/Object;IJ[B)V", "getOwner", "()Ljava/lang/Object;", "getId", "()I", "getVersion", "()J", "getBytes", "()[B", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Request {
        private final byte[] bytes;
        private final int id;
        private final java.lang.Object owner;
        private final long version;

        public static /* synthetic */ com.shilapi.xcertplay.NowPlayingArtworkQueue.Request copy$default(com.shilapi.xcertplay.NowPlayingArtworkQueue.Request request, java.lang.Object obj, int i, long j, byte[] bArr, int i2, java.lang.Object obj2) {
            if ((i2 & 1) != 0) {
                obj = request.owner;
            }
            if ((i2 & 2) != 0) {
                i = request.id;
            }
            if ((i2 & 4) != 0) {
                j = request.version;
            }
            if ((i2 & 8) != 0) {
                bArr = request.bytes;
            }
            byte[] bArr2 = bArr;
            return request.copy(obj, i, j, bArr2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.Object getOwner() {
            return this.owner;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getBytes() {
            return this.bytes;
        }

        public final com.shilapi.xcertplay.NowPlayingArtworkQueue.Request copy(java.lang.Object owner, int id, long version, byte[] bytes) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
            return new com.shilapi.xcertplay.NowPlayingArtworkQueue.Request(owner, id, version, bytes);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.NowPlayingArtworkQueue.Request)) {
                return false;
            }
            com.shilapi.xcertplay.NowPlayingArtworkQueue.Request request = (com.shilapi.xcertplay.NowPlayingArtworkQueue.Request) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.owner, request.owner) && this.id == request.id && this.version == request.version && kotlin.jvm.internal.Intrinsics.areEqual(this.bytes, request.bytes);
        }

        public int hashCode() {
            return (((((this.owner.hashCode() * 31) + java.lang.Integer.hashCode(this.id)) * 31) + java.lang.Long.hashCode(this.version)) * 31) + java.util.Arrays.hashCode(this.bytes);
        }

        public java.lang.String toString() {
            return "Request(owner=" + this.owner + ", id=" + this.id + ", version=" + this.version + ", bytes=" + java.util.Arrays.toString(this.bytes) + ")";
        }

        public Request(java.lang.Object obj, int i, long j, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "owner");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
            this.owner = obj;
            this.id = i;
            this.version = j;
            this.bytes = bArr;
        }

        public final byte[] getBytes() {
            return this.bytes;
        }

        public final int getId() {
            return this.id;
        }

        public final java.lang.Object getOwner() {
            return this.owner;
        }

        public final long getVersion() {
            return this.version;
        }
    }

    /* JADX INFO: compiled from: NowPlayingArtworkQueue.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\u000bJ*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0001HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$Result;", "Image", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "request", "Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$RequestInfo;", "image", "<init>", "(Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$RequestInfo;Ljava/lang/Object;)V", "getRequest", "()Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$RequestInfo;", "getImage", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$RequestInfo;Ljava/lang/Object;)Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$Result;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Result<Image> {
        private final Image image;
        private final com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.NowPlayingArtworkQueue.Result copy$default(com.shilapi.xcertplay.NowPlayingArtworkQueue.Result result, com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo requestInfo, java.lang.Object obj, int i, java.lang.Object obj2) {
            if ((i & 1) != 0) {
                requestInfo = result.request;
            }
            if ((i & 2) != 0) {
                obj = result.image;
            }
            return result.copy(requestInfo, obj);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo getRequest() {
            return this.request;
        }

        public final Image component2() {
            return this.image;
        }

        public final com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<Image> copy(com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo request, Image image) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
            return new com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<>(request, image);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.NowPlayingArtworkQueue.Result)) {
                return false;
            }
            com.shilapi.xcertplay.NowPlayingArtworkQueue.Result result = (com.shilapi.xcertplay.NowPlayingArtworkQueue.Result) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.request, result.request) && kotlin.jvm.internal.Intrinsics.areEqual(this.image, result.image);
        }

        public int hashCode() {
            int iHashCode = this.request.hashCode() * 31;
            Image image = this.image;
            return iHashCode + (image == null ? 0 : image.hashCode());
        }

        public java.lang.String toString() {
            return "Result(request=" + this.request + ", image=" + this.image + ")";
        }

        public Result(com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo requestInfo, Image image) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requestInfo, "request");
            this.request = requestInfo;
            this.image = image;
        }

        public final Image getImage() {
            return this.image;
        }

        public final com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo getRequest() {
            return this.request;
        }
    }

    /* JADX INFO: compiled from: NowPlayingArtworkQueue.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0001HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$RequestInfo;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "owner", "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "version", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/Object;IJ)V", "getOwner", "()Ljava/lang/Object;", "getId", "()I", "getVersion", "()J", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class RequestInfo {
        private final int id;
        private final java.lang.Object owner;
        private final long version;

        public static /* synthetic */ com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo copy$default(com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo requestInfo, java.lang.Object obj, int i, long j, int i2, java.lang.Object obj2) {
            if ((i2 & 1) != 0) {
                obj = requestInfo.owner;
            }
            if ((i2 & 2) != 0) {
                i = requestInfo.id;
            }
            if ((i2 & 4) != 0) {
                j = requestInfo.version;
            }
            return requestInfo.copy(obj, i, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.Object getOwner() {
            return this.owner;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getVersion() {
            return this.version;
        }

        public final com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo copy(java.lang.Object owner, int id, long version) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
            return new com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo(owner, id, version);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo)) {
                return false;
            }
            com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo requestInfo = (com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.owner, requestInfo.owner) && this.id == requestInfo.id && this.version == requestInfo.version;
        }

        public int hashCode() {
            return (((this.owner.hashCode() * 31) + java.lang.Integer.hashCode(this.id)) * 31) + java.lang.Long.hashCode(this.version);
        }

        public java.lang.String toString() {
            return "RequestInfo(owner=" + this.owner + ", id=" + this.id + ", version=" + this.version + ")";
        }

        public RequestInfo(java.lang.Object obj, int i, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "owner");
            this.owner = obj;
            this.id = i;
            this.version = j;
        }

        public final int getId() {
            return this.id;
        }

        public final java.lang.Object getOwner() {
            return this.owner;
        }

        public final long getVersion() {
            return this.version;
        }
    }

    public final void execute(java.lang.Runnable task) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "task");
        this.worker.execute(task);
    }

    public final java.lang.Object fpNewSess() {
        java.lang.Object obj;
        synchronized (this.lock) {
            fpPurgeLocked();
            obj = new java.lang.Object();
            this.owner = obj;
        }
        return obj;
    }

    public final void clear() {
        synchronized (this.lock) {
            fpPurgeLocked();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpPurgeLocked() {
        this.owner = null;
        this.pending.clear();
        java.util.Collection<com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<Image>> collectionValues = this.ready.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            java.lang.Object image = ((com.shilapi.xcertplay.NowPlayingArtworkQueue.Result) it.next()).getImage();
            if (image != null) {
                this.discard.invoke(image);
            }
        }
        this.ready.clear();
    }

    public final void submit(java.lang.Object expected, int id, byte[] bytes) {
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(expected, "expected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length != 0 && id >= 0 && id < 256 && bytes.length <= 2097152) {
            synchronized (this.lock) {
                if (this.owner != expected) {
                    return;
                }
                long[] jArr = this.latest;
                long j = this.version + 1;
                this.version = j;
                jArr[id] = j;
                this.pending.remove(java.lang.Integer.valueOf(id));
                this.pending.put(java.lang.Integer.valueOf(id), new com.shilapi.xcertplay.NowPlayingArtworkQueue.Request(expected, id, this.version, bytes));
                while (this.pending.size() > 4) {
                    java.util.LinkedHashMap<java.lang.Integer, com.shilapi.xcertplay.NowPlayingArtworkQueue.Request> linkedHashMap = this.pending;
                    java.util.Set<java.lang.Integer> setKeySet = linkedHashMap.keySet();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    linkedHashMap.remove(kotlin.collections.CollectionsKt.first(setKeySet));
                }
                if (this.workerScheduled) {
                    z = false;
                } else {
                    z = true;
                    this.workerScheduled = true;
                }
                if (z) {
                    this.worker.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.NowPlayingArtworkQueue$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.drain();
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drain() {
        boolean z;
        com.shilapi.xcertplay.NowPlayingArtworkQueue.Request request;
        java.lang.Object objInvoke;
        Image image;
        Image image2;
        while (true) {
            synchronized (this.lock) {
                z = false;
                if (this.pending.isEmpty()) {
                    this.workerScheduled = false;
                    return;
                }
                java.util.LinkedHashMap<java.lang.Integer, com.shilapi.xcertplay.NowPlayingArtworkQueue.Request> linkedHashMap = this.pending;
                java.util.Set<java.lang.Integer> setKeySet = linkedHashMap.keySet();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                com.shilapi.xcertplay.NowPlayingArtworkQueue.Request requestRemove = linkedHashMap.remove(kotlin.collections.CollectionsKt.first(setKeySet));
                kotlin.jvm.internal.Intrinsics.checkNotNull(requestRemove);
                request = requestRemove;
            }
            com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo requestInfo = new com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo(request.getOwner(), request.getId(), request.getVersion());
            if (isCurrent(requestInfo)) {
                try {
                    objInvoke = this.decode.invoke(request.getBytes());
                } catch (java.lang.RuntimeException unused) {
                    objInvoke = null;
                }
                synchronized (this.lock) {
                    if (fpVerifyActiveLocked(requestInfo)) {
                        com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<Image> resultRemove = this.ready.remove(java.lang.Integer.valueOf(requestInfo.getId()));
                        if (resultRemove != null && (image2 = resultRemove.getImage()) != null) {
                            this.discard.invoke(image2);
                        }
                        this.ready.put(java.lang.Integer.valueOf(requestInfo.getId()), new com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<>(requestInfo, objInvoke));
                        while (this.ready.size() > 4) {
                            java.util.LinkedHashMap<java.lang.Integer, com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<Image>> linkedHashMap2 = this.ready;
                            java.util.Set<java.lang.Integer> setKeySet2 = linkedHashMap2.keySet();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                            com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<Image> resultRemove2 = linkedHashMap2.remove(kotlin.collections.CollectionsKt.first(setKeySet2));
                            if (resultRemove2 != null && (image = resultRemove2.getImage()) != null) {
                                this.discard.invoke(image);
                            }
                        }
                        if (!this.deliveryScheduled) {
                            z = true;
                            this.deliveryScheduled = true;
                        }
                    } else if (objInvoke != null) {
                        this.discard.invoke(objInvoke);
                    }
                }
                if (z) {
                    this.main.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.NowPlayingArtworkQueue$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.deliver();
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deliver() {
        com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<Image> result;
        while (true) {
            synchronized (this.lock) {
                if (this.ready.isEmpty()) {
                    this.deliveryScheduled = false;
                    return;
                }
                java.util.LinkedHashMap<java.lang.Integer, com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<Image>> linkedHashMap = this.ready;
                java.util.Set<java.lang.Integer> setKeySet = linkedHashMap.keySet();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                com.shilapi.xcertplay.NowPlayingArtworkQueue.Result<Image> resultRemove = linkedHashMap.remove(kotlin.collections.CollectionsKt.first(setKeySet));
                kotlin.jvm.internal.Intrinsics.checkNotNull(resultRemove);
                result = resultRemove;
            }
            if (isCurrent(result.getRequest())) {
                this.publish.invoke(result.getRequest().getOwner(), java.lang.Integer.valueOf(result.getRequest().getId()), result.getImage());
            } else {
                Image image = result.getImage();
                if (image != null) {
                    this.discard.invoke(image);
                }
            }
        }
    }

    private final boolean isCurrent(com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo info) {
        boolean zFpVerifyActiveLocked;
        synchronized (this.lock) {
            zFpVerifyActiveLocked = fpVerifyActiveLocked(info);
        }
        return zFpVerifyActiveLocked;
    }

    private final boolean fpVerifyActiveLocked(com.shilapi.xcertplay.NowPlayingArtworkQueue.RequestInfo requestInfo) {
        return this.owner == requestInfo.getOwner() && this.latest[requestInfo.getId()] == requestInfo.getVersion();
    }

    /* JADX INFO: compiled from: NowPlayingArtworkQueue.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/NowPlayingArtworkQueue$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_PENDING", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
