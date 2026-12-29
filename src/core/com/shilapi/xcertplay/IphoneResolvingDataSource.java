package com.shilapi.xcertplay;

/* JADX INFO: compiled from: IphoneResolvingDataSource.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0004\b\u0001\u0018\u0000 \"2\u00020\u0001:\u0002!\"B'\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0016\b\u0002\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J \u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001f0\u001eH\u0016J\b\u0010 \u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/shilapi/xcertplay/IphoneResolvingDataSource;", "Landroidx/media3/datasource/DataSource;", "upstream", "resolveOnIphone", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/CarPlayVideo$LoadedUrl;", "<init>", "(Landroidx/media3/datasource/DataSource;Lkotlin/jvm/functions/Function1;)V", "current", "addTransferListener", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "transferListener", "Landroidx/media3/datasource/TransferListener;", "open", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "dataSpec", "Landroidx/media3/datasource/DataSpec;", "redirects", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "openSource", "source", "read", "buffer", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offset", "length", "getUri", "Landroid/net/Uri;", "getResponseHeaders", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "close", "Factory", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IphoneResolvingDataSource implements androidx.media3.datasource.DataSource {
    private static final com.shilapi.xcertplay.IphoneResolvingDataSource.Companion Companion = new com.shilapi.xcertplay.IphoneResolvingDataSource.Companion(null);
    private static final java.util.Set<java.lang.String> DIRECT_SCHEMES = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"http", "https", "data"});

    @java.lang.Deprecated
    public static final int MAX_REDIRECTS = 5;

    @java.lang.Deprecated
    public static final java.lang.String TAG = "DiPlay-Video";
    private androidx.media3.datasource.DataSource current;
    private final kotlin.jvm.functions.Function1<java.lang.String, com.shilapi.xcertplay.CarPlayVideo.LoadedUrl> resolveOnIphone;
    private final androidx.media3.datasource.DataSource upstream;

    /* JADX WARN: Multi-variable type inference failed */
    public IphoneResolvingDataSource(androidx.media3.datasource.DataSource dataSource, kotlin.jvm.functions.Function1<? super java.lang.String, com.shilapi.xcertplay.CarPlayVideo.LoadedUrl> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dataSource, "upstream");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "resolveOnIphone");
        this.upstream = dataSource;
        this.resolveOnIphone = function1;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.IphoneResolvingDataSource$1, reason: invalid class name */
    /* JADX INFO: compiled from: IphoneResolvingDataSource.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.String, com.shilapi.xcertplay.CarPlayVideo.LoadedUrl> {
        AnonymousClass1(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.CarPlayVideo.class, "resolveOnIphone", "resolveOnIphone(Ljava/lang/String;)Lcom/shilapi/xcertplay/CarPlayVideo$LoadedUrl;", 0);
        }

        public final com.shilapi.xcertplay.CarPlayVideo.LoadedUrl invoke(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
            return ((com.shilapi.xcertplay.CarPlayVideo) this.receiver).resolveOnIphone(str);
        }
    }

    public /* synthetic */ IphoneResolvingDataSource(androidx.media3.datasource.DataSource dataSource, com.shilapi.xcertplay.IphoneResolvingDataSource.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(dataSource, (i & 2) != 0 ? new com.shilapi.xcertplay.IphoneResolvingDataSource.AnonymousClass1(com.shilapi.xcertplay.CarPlayVideo.INSTANCE) : anonymousClass1);
    }

    public void addTransferListener(androidx.media3.datasource.TransferListener transferListener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transferListener, "transferListener");
        this.upstream.addTransferListener(transferListener);
    }

    public long open(androidx.media3.datasource.DataSpec dataSpec) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dataSpec, "dataSpec");
        if (this.current != null) {
            throw new java.lang.IllegalStateException("already open".toString());
        }
        return open(dataSpec, 0);
    }

    private final long open(androidx.media3.datasource.DataSpec dataSpec, int redirects) throws java.io.IOException {
        java.lang.String lowerCase;
        java.lang.Integer status;
        java.lang.String string = dataSpec.uri.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        java.lang.String scheme = dataSpec.uri.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (!com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.fpVerifyPlayableUri(string, true)) {
            throw new java.io.IOException("Unsupported video URL scheme");
        }
        if (kotlin.collections.CollectionsKt.contains(DIRECT_SCHEMES, lowerCase)) {
            return fpEnterOrigin(this.upstream, dataSpec);
        }
        com.shilapi.xcertplay.CarPlayVideo.LoadedUrl loadedUrl = (com.shilapi.xcertplay.CarPlayVideo.LoadedUrl) this.resolveOnIphone.invoke(string);
        if (loadedUrl == null) {
            throw new java.io.IOException("iPhone did not load the " + lowerCase + " URL");
        }
        java.lang.Integer status2 = loadedUrl.getStatus();
        byte[] data = loadedUrl.getData();
        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-Video", "iPhone loaded " + lowerCase + " URL status=" + status2 + " bytes=" + (data != null ? java.lang.Integer.valueOf(data.length) : null) + " redirect=" + (loadedUrl.getLocation() != null));
        java.lang.String location = loadedUrl.getLocation();
        if (location != null) {
            if (redirects >= 5) {
                throw new java.io.IOException("Too many iPhone URL redirects");
            }
            androidx.media3.datasource.DataSpec dataSpecWithUri = dataSpec.withUri(android.net.Uri.parse(location));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(dataSpecWithUri, "withUri(...)");
            return open(dataSpecWithUri, redirects + 1);
        }
        if (loadedUrl.getStatus() == null || (((status = loadedUrl.getStatus()) != null && status.intValue() == 0) || new kotlin.ranges.IntRange(200, 299).contains(loadedUrl.getStatus().intValue()))) {
            byte[] data2 = loadedUrl.getData();
            if (data2 != null) {
                return fpEnterOrigin((androidx.media3.datasource.DataSource) new androidx.media3.datasource.ByteArrayDataSource(data2), dataSpec);
            }
            throw new java.io.IOException("iPhone sent no data");
        }
        throw new java.io.IOException("iPhone status " + loadedUrl.getStatus());
    }

    private final long fpEnterOrigin(androidx.media3.datasource.DataSource dataSource, androidx.media3.datasource.DataSpec dataSpec) throws java.lang.Exception {
        this.current = dataSource;
        try {
            return dataSource.open(dataSpec);
        } catch (java.lang.Exception e) {
            try {
                close();
            } catch (java.lang.Exception e2) {
                kotlin.ExceptionsKt.addSuppressed(e, e2);
            }
            throw e;
        }
    }

    public int read(byte[] buffer, int offset, int length) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        androidx.media3.datasource.DataSource dataSource = this.current;
        if (dataSource != null) {
            return dataSource.read(buffer, offset, length);
        }
        throw new java.io.IOException("not open");
    }

    public android.net.Uri getUri() {
        androidx.media3.datasource.DataSource dataSource = this.current;
        if (dataSource != null) {
            return dataSource.getUri();
        }
        return null;
    }

    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
        java.util.Map<java.lang.String, java.util.List<java.lang.String>> responseHeaders;
        androidx.media3.datasource.DataSource dataSource = this.current;
        return (dataSource == null || (responseHeaders = dataSource.getResponseHeaders()) == null) ? kotlin.collections.MapsKt.emptyMap() : responseHeaders;
    }

    public void close() {
        try {
            androidx.media3.datasource.DataSource dataSource = this.current;
            if (dataSource != null) {
                dataSource.close();
            }
        } finally {
            this.current = null;
        }
    }

    /* JADX INFO: compiled from: IphoneResolvingDataSource.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/IphoneResolvingDataSource$Factory;", "Landroidx/media3/datasource/DataSource$Factory;", "upstream", "<init>", "(Landroidx/media3/datasource/DataSource$Factory;)V", "createDataSource", "Landroidx/media3/datasource/DataSource;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory implements androidx.media3.datasource.DataSource.Factory {
        private final androidx.media3.datasource.DataSource.Factory upstream;

        public Factory(androidx.media3.datasource.DataSource.Factory factory) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(factory, "upstream");
            this.upstream = factory;
        }

        public androidx.media3.datasource.DataSource createDataSource() {
            androidx.media3.datasource.DataSource dataSourceCreateDataSource = this.upstream.createDataSource();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(dataSourceCreateDataSource, "createDataSource(...)");
            kotlin.jvm.functions.Function1 function1 = null;
            return new com.shilapi.xcertplay.IphoneResolvingDataSource(dataSourceCreateDataSource, function1, 2, function1);
        }
    }

    /* JADX INFO: compiled from: IphoneResolvingDataSource.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/IphoneResolvingDataSource$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_REDIRECTS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DIRECT_SCHEMES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getDIRECT_SCHEMES", "()Ljava/util/Set;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.util.Set<java.lang.String> fpFetchSchemes() {
            return com.shilapi.xcertplay.IphoneResolvingDataSource.DIRECT_SCHEMES;
        }
    }
}
