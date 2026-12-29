package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: ExtensionStoreClient.kt */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001:\u0010~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0014J\u001c\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001a2\u0006\u0010#\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u001dJ\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020-0(2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u0005J\u0016\u0010/\u001a\u00020-2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u0005J\u0016\u00100\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u0005J(\u00102\u001a\u0004\u0018\u00010-2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020%J\u0016\u00106\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u0005J\u001e\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001d2\f\u00109\u001a\b\u0012\u0004\u0012\u00020-0(H\u0002J\u000e\u0010:\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dJ\u0018\u0010;\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u00104\u001a\u0004\u0018\u00010\u0005J\u001c\u0010>\u001a\u00020\u001f2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010@\u001a\u00020%J\u001a\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'2\u0006\u0010\u001c\u001a\u00020\u001dJ$\u0010B\u001a\b\u0012\u0004\u0012\u00020C0'2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u0005J,\u0010F\u001a\b\u0012\u0004\u0012\u00020G0'2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010H\u001a\u0004\u0018\u00010IJe\u0010J\u001a\b\u0012\u0004\u0012\u00020G0'2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020%2\u0018\u0010N\u001a\u0014\u0012\u0004\u0012\u00020L\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0'0O2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0018\u0010Q\u001a\u0014\u0012\u0004\u0012\u00020L\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0'0OH\u0000¢\u0006\u0002\bRJ\u001c\u0010S\u001a\b\u0012\u0004\u0012\u00020C0'2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020\u0005J\u001c\u0010T\u001a\b\u0012\u0004\u0012\u00020U0'2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020\u0005J*\u0010V\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010C0\u001a0'2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010W\u001a\u00020\u0005J\u0010\u0010X\u001a\u0004\u0018\u00010Y2\u0006\u00104\u001a\u00020\u0005J\u000e\u0010Z\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0014\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001aJ.\u0010\\\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001d2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050^2\b\b\u0002\u0010_\u001a\u00020%H\u0002J>\u0010`\u001a\b\u0012\u0004\u0012\u00020C0'2\u0006\u00108\u001a\u00020\u001d2\u0006\u0010a\u001a\u00020L2\u0006\u0010b\u001a\u00020%2\u0016\b\u0002\u0010c\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010dH\u0002J\u0015\u0010e\u001a\u00020\u00052\u0006\u0010f\u001a\u00020\u0005H\u0000¢\u0006\u0002\bgJ\u001c\u0010h\u001a\b\u0012\u0004\u0012\u00020L0'2\u0006\u0010i\u001a\u00020\u00052\u0006\u0010j\u001a\u00020LJ\u000e\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020\u0005J-\u0010n\u001a\b\u0012\u0004\u0012\u00020L0'2\u0006\u0010o\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\b\u0010j\u001a\u0004\u0018\u00010LH\u0000¢\u0006\u0002\bpJ-\u0010q\u001a\b\u0012\u0004\u0012\u00020L0'2\u0018\u0010r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020Y0sH\u0000¢\u0006\u0002\btJN\u0010u\u001a\b\u0012\u0004\u0012\u00020L0'2\u0006\u0010o\u001a\u00020\u00052\u0006\u0010v\u001a\u00020w2\b\u0010j\u001a\u0004\u0018\u00010Y2\u0006\u0010x\u001a\u00020%2\u001c\b\u0002\u0010y\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020Y\u0018\u00010sH\u0002J\b\u0010z\u001a\u00020\u0005H\u0002J\u0010\u0010{\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u001dH\u0002J\u0010\u0010|\u001a\u00020\u00052\u0006\u0010}\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R$\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010&\u001a\u0016\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018R\u0016\u0010<\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0087\u0001"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEFAULT_BASE_URL", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "BUILTIN_SOURCE_ID", "PREFS", "KEY_BASE_URL", "KEY_SOURCES_JSON", "KEY_ACTIVE_SOURCE_ID", "KEY_TRIAL_BANNER_JSON", "KEY_TRIAL_BANNER_SOURCE", "MAX_JSON_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_IMAGE_BYTES", "CONNECT_TIMEOUT_MS", "READ_TIMEOUT_MS", "trialBannerOverrideForTest", "Lkotlin/Function0;", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$TrialBannerConfig;", "getTrialBannerOverrideForTest", "()Lkotlin/jvm/functions/Function0;", "setTrialBannerOverrideForTest", "(Lkotlin/jvm/functions/Function0;)V", "cachedTrialBanner", "Lkotlin/Pair;", "trialBanner", "context", "Landroid/content/Context;", "saveTrialBanner", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "source", "config", "offlineEnglish", "id", "chineseCatalog", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "catalogOverrideForTest", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$StoreExtension;", "getCatalogOverrideForTest", "setCatalogOverrideForTest", "sources", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$ExtensionSource;", "builtInLabel", "activeSource", "selectSource", "sourceId", "addSource", "label", "url", "setAsDefault", "removeCustomSource", "saveCustomSources", "app", "custom", "baseUrl", "setBaseUrl", "lastPreviews", "Lcom/zcplay/plugin/sdk/CloudExtensionPreviewEntry;", "updatePreviews", "out", "chinese", "fetchCatalog", "activateWithCode", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$DownloadTicket;", "extensionId", "code", "restoreSubscriptions", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$RestoredSubscriptions;", "document", "Landroid/net/Uri;", "restoreAll", "payload", "Lorg/json/JSONObject;", "automatic", "request", "Lkotlin/Function1;", "vehicleIntent", "parse", "restoreAll$shared", "requestDownloadTicket", "createPairSession", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$PairSession;", "pollPairSession", "sessionToken", "downloadQrBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "scheduleRecoveryRegistration", "recoveryRegistration", "rememberPurchases", "received", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "catalog", "parseTicket", "obj", "official", "batch", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "challenge", "key", "challenge$shared", "foundationRequest", "operation", "body", "foundationDownload", "Ljava/net/HttpURLConnection;", "attempt", "requestJson", "method", "requestJson$shared", "sendVehicle", "make", "Lkotlin/Function2;", "sendVehicle$shared", "exchange", "uri", "Ljava/net/URI;", "signed", "encrypt", "deviceModelLabel", "appVersionLabel", "enc", "value", "BillingMode", "ActivationPolicy", "ExtensionSource", "TrialBannerConfig", "StoreExtension", "DownloadTicket", "PairSession", "Result", "RestoredSubscriptions", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExtensionStoreClient {
    public static final java.lang.String BUILTIN_SOURCE_ID = "builtin";
    private static final int CONNECT_TIMEOUT_MS = 8000;
    public static final java.lang.String DEFAULT_BASE_URL = "https://offline.invalid";
    public static final com.shilapi.xcertplay.media.ExtensionStoreClient INSTANCE = new com.shilapi.xcertplay.media.ExtensionStoreClient();
    private static final java.lang.String KEY_ACTIVE_SOURCE_ID = "active_source_id";
    private static final java.lang.String KEY_BASE_URL = "base_url";
    private static final java.lang.String KEY_SOURCES_JSON = "sources_json";
    private static final java.lang.String KEY_TRIAL_BANNER_JSON = "trial_banner_json";
    private static final java.lang.String KEY_TRIAL_BANNER_SOURCE = "trial_banner_source";
    private static final int MAX_IMAGE_BYTES = 2097152;
    private static final int MAX_JSON_BYTES = 262144;
    private static final java.lang.String PREFS = "zcplay_ext_store";
    private static final int READ_TIMEOUT_MS = 12000;
    private static volatile kotlin.Pair<java.lang.String, com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig> cachedTrialBanner;
    private static volatile kotlin.jvm.functions.Function0<? extends com.shilapi.xcertplay.media.ExtensionStoreClient.Result<? extends java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension>>> catalogOverrideForTest;
    private static java.util.List<com.zcplay.plugin.sdk.CloudExtensionPreviewEntry> lastPreviews;
    private static volatile kotlin.jvm.functions.Function0<com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig> trialBannerOverrideForTest;

    /* JADX INFO: compiled from: ExtensionStoreClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$BillingMode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "FREE", "PAID_LIFETIME", "PAID_SUBSCRIPTION", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum BillingMode {
        FREE,
        PAID_LIFETIME,
        PAID_SUBSCRIPTION;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode> getEntries() {
            return $ENTRIES;
        }
    }

    private final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<org.json.JSONObject> fpOpExchange(java.lang.String str, java.net.URI uri, byte[] bArr, boolean z, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, byte[]> function2) {
        return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err("offline");
    }

    public final java.lang.String challenge$shared(java.lang.String key) {
        return null;
    }

    public final java.net.HttpURLConnection fpFoundationPull(java.lang.String str) throws java.io.IOException {
        throw new java.io.IOException("offline");
    }

    public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<org.json.JSONObject> fpFoundationReq(java.lang.String str, org.json.JSONObject jSONObject) {
        return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err("offline");
    }

    public final byte[] fpPullQrBytes(java.lang.String str) {
        return null;
    }

    public final void fpQueueRescueRegistration(android.content.Context context) {
    }

    public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<org.json.JSONObject> sendVehicle$shared(kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, byte[]> make) {
        return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err("offline");
    }

    private ExtensionStoreClient() {
    }

    /* JADX INFO: compiled from: ExtensionStoreClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$ActivationPolicy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_STANDARD, com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_ONCE_PER_VERSION, com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_ONCE_PER_INSTALL, "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ActivationPolicy {
        STANDARD,
        ONCE_PER_VERSION,
        ONCE_PER_INSTALL;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy.Companion INSTANCE = new com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy.Companion(null);

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: compiled from: ExtensionStoreClient.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$ActivationPolicy$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "fromWire", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$ActivationPolicy;", "raw", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy fromWire(java.lang.String raw) {
                java.lang.String upperCase;
                java.lang.String string;
                if (raw == null || (string = kotlin.text.StringsKt.trim(raw).toString()) == null) {
                    upperCase = null;
                } else {
                    upperCase = string.toUpperCase(java.util.Locale.ROOT);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(upperCase, com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_ONCE_PER_VERSION)) {
                    return com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy.ONCE_PER_VERSION;
                }
                return kotlin.jvm.internal.Intrinsics.areEqual(upperCase, com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_ONCE_PER_INSTALL) ? com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy.ONCE_PER_INSTALL : com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy.STANDARD;
            }
        }
    }

    /* JADX INFO: compiled from: ExtensionStoreClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$ExtensionSource;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "label", "url", "builtIn", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getLabel", "getUrl", "getBuiltIn", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExtensionSource {
        private final boolean builtIn;
        private final java.lang.String id;
        private final java.lang.String label;
        private final java.lang.String url;

        public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource copy$default(com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource extensionSource, java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = extensionSource.id;
            }
            if ((i & 2) != 0) {
                str2 = extensionSource.label;
            }
            if ((i & 4) != 0) {
                str3 = extensionSource.url;
            }
            if ((i & 8) != 0) {
                z = extensionSource.builtIn;
            }
            return extensionSource.copy(str, str2, str3, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getBuiltIn() {
            return this.builtIn;
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource copy(java.lang.String id, java.lang.String label, java.lang.String url, boolean builtIn) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
            return new com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource(id, label, url, builtIn);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource)) {
                return false;
            }
            com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource extensionSource = (com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.id, extensionSource.id) && kotlin.jvm.internal.Intrinsics.areEqual(this.label, extensionSource.label) && kotlin.jvm.internal.Intrinsics.areEqual(this.url, extensionSource.url) && this.builtIn == extensionSource.builtIn;
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + this.url.hashCode()) * 31) + java.lang.Boolean.hashCode(this.builtIn);
        }

        public java.lang.String toString() {
            return "ExtensionSource(id=" + this.id + ", label=" + this.label + ", url=" + this.url + ", builtIn=" + this.builtIn + ")";
        }

        public ExtensionSource(java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "label");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "url");
            this.id = str;
            this.label = str2;
            this.url = str3;
            this.builtIn = z;
        }

        public /* synthetic */ ExtensionSource(java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i & 8) != 0 ? false : z);
        }

        public final java.lang.String getId() {
            return this.id;
        }

        public final java.lang.String getLabel() {
            return this.label;
        }

        public final java.lang.String getUrl() {
            return this.url;
        }

        public final boolean fpFetchBuiltIn() {
            return this.builtIn;
        }
    }

    /* JADX INFO: compiled from: ExtensionStoreClient.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$TrialBannerConfig;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "titleZh", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "titleEn", "bodyZh", "bodyEn", "campaignTitleZh", "campaignTitleEn", "campaignBodyZh", "campaignBodyEn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitleZh", "()Ljava/lang/String;", "getTitleEn", "getBodyZh", "getBodyEn", "getCampaignTitleZh", "getCampaignTitleEn", "getCampaignBodyZh", "getCampaignBodyEn", "toJson", "Lorg/json/JSONObject;", "toJson$shared", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrialBannerConfig {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig.Companion INSTANCE = new com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig.Companion(null);
        private final java.lang.String bodyEn;
        private final java.lang.String bodyZh;
        private final java.lang.String campaignBodyEn;
        private final java.lang.String campaignBodyZh;
        private final java.lang.String campaignTitleEn;
        private final java.lang.String campaignTitleZh;
        private final java.lang.String titleEn;
        private final java.lang.String titleZh;

        public TrialBannerConfig() {
            this(null, null, null, null, null, null, null, null, 255, null);
        }

        public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig copy$default(com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig trialBannerConfig, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = trialBannerConfig.titleZh;
            }
            if ((i & 2) != 0) {
                str2 = trialBannerConfig.titleEn;
            }
            if ((i & 4) != 0) {
                str3 = trialBannerConfig.bodyZh;
            }
            if ((i & 8) != 0) {
                str4 = trialBannerConfig.bodyEn;
            }
            if ((i & 16) != 0) {
                str5 = trialBannerConfig.campaignTitleZh;
            }
            if ((i & 32) != 0) {
                str6 = trialBannerConfig.campaignTitleEn;
            }
            if ((i & 64) != 0) {
                str7 = trialBannerConfig.campaignBodyZh;
            }
            if ((i & 128) != 0) {
                str8 = trialBannerConfig.campaignBodyEn;
            }
            java.lang.String str9 = str7;
            java.lang.String str10 = str8;
            java.lang.String str11 = str5;
            java.lang.String str12 = str6;
            return trialBannerConfig.copy(str, str2, str3, str4, str11, str12, str9, str10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getTitleZh() {
            return this.titleZh;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getTitleEn() {
            return this.titleEn;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getBodyZh() {
            return this.bodyZh;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.String getBodyEn() {
            return this.bodyEn;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.String getCampaignTitleZh() {
            return this.campaignTitleZh;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.String getCampaignTitleEn() {
            return this.campaignTitleEn;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final java.lang.String getCampaignBodyZh() {
            return this.campaignBodyZh;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final java.lang.String getCampaignBodyEn() {
            return this.campaignBodyEn;
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig copy(java.lang.String titleZh, java.lang.String titleEn, java.lang.String bodyZh, java.lang.String bodyEn, java.lang.String campaignTitleZh, java.lang.String campaignTitleEn, java.lang.String campaignBodyZh, java.lang.String campaignBodyEn) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(titleZh, "titleZh");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(titleEn, "titleEn");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bodyZh, "bodyZh");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bodyEn, "bodyEn");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(campaignTitleZh, "campaignTitleZh");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(campaignTitleEn, "campaignTitleEn");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(campaignBodyZh, "campaignBodyZh");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(campaignBodyEn, "campaignBodyEn");
            return new com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig(titleZh, titleEn, bodyZh, bodyEn, campaignTitleZh, campaignTitleEn, campaignBodyZh, campaignBodyEn);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig)) {
                return false;
            }
            com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig trialBannerConfig = (com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.titleZh, trialBannerConfig.titleZh) && kotlin.jvm.internal.Intrinsics.areEqual(this.titleEn, trialBannerConfig.titleEn) && kotlin.jvm.internal.Intrinsics.areEqual(this.bodyZh, trialBannerConfig.bodyZh) && kotlin.jvm.internal.Intrinsics.areEqual(this.bodyEn, trialBannerConfig.bodyEn) && kotlin.jvm.internal.Intrinsics.areEqual(this.campaignTitleZh, trialBannerConfig.campaignTitleZh) && kotlin.jvm.internal.Intrinsics.areEqual(this.campaignTitleEn, trialBannerConfig.campaignTitleEn) && kotlin.jvm.internal.Intrinsics.areEqual(this.campaignBodyZh, trialBannerConfig.campaignBodyZh) && kotlin.jvm.internal.Intrinsics.areEqual(this.campaignBodyEn, trialBannerConfig.campaignBodyEn);
        }

        public int hashCode() {
            return (((((((((((((this.titleZh.hashCode() * 31) + this.titleEn.hashCode()) * 31) + this.bodyZh.hashCode()) * 31) + this.bodyEn.hashCode()) * 31) + this.campaignTitleZh.hashCode()) * 31) + this.campaignTitleEn.hashCode()) * 31) + this.campaignBodyZh.hashCode()) * 31) + this.campaignBodyEn.hashCode();
        }

        public java.lang.String toString() {
            return "TrialBannerConfig(titleZh=" + this.titleZh + ", titleEn=" + this.titleEn + ", bodyZh=" + this.bodyZh + ", bodyEn=" + this.bodyEn + ", campaignTitleZh=" + this.campaignTitleZh + ", campaignTitleEn=" + this.campaignTitleEn + ", campaignBodyZh=" + this.campaignBodyZh + ", campaignBodyEn=" + this.campaignBodyEn + ")";
        }

        public TrialBannerConfig(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "titleZh");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "titleEn");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "bodyZh");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "bodyEn");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "campaignTitleZh");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "campaignTitleEn");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str7, "campaignBodyZh");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str8, "campaignBodyEn");
            this.titleZh = str;
            this.titleEn = str2;
            this.bodyZh = str3;
            this.bodyEn = str4;
            this.campaignTitleZh = str5;
            this.campaignTitleEn = str6;
            this.campaignBodyZh = str7;
            this.campaignBodyEn = str8;
        }

        public /* synthetic */ TrialBannerConfig(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str, (i & 2) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str2, (i & 4) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str3, (i & 8) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str4, (i & 16) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str5, (i & 32) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str6, (i & 64) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str7, (i & 128) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str8);
        }

        public final java.lang.String getTitleZh() {
            return this.titleZh;
        }

        public final java.lang.String getTitleEn() {
            return this.titleEn;
        }

        public final java.lang.String fpFetchBodyZh() {
            return this.bodyZh;
        }

        public final java.lang.String fpFetchBodyEn() {
            return this.bodyEn;
        }

        public final java.lang.String fpFetchCampaignHeadingZh() {
            return this.campaignTitleZh;
        }

        public final java.lang.String fpFetchCampaignHeadingEn() {
            return this.campaignTitleEn;
        }

        public final java.lang.String fpFetchCampaignBodyZh() {
            return this.campaignBodyZh;
        }

        public final java.lang.String fpFetchCampaignBodyEn() {
            return this.campaignBodyEn;
        }

        public final org.json.JSONObject toJson$shared() throws org.json.JSONException {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("title_zh", this.titleZh);
            jSONObject.put("title_en", this.titleEn);
            jSONObject.put("body_zh", this.bodyZh);
            jSONObject.put("body_en", this.bodyEn);
            jSONObject.put("campaign_title_zh", this.campaignTitleZh);
            jSONObject.put("campaign_title_en", this.campaignTitleEn);
            jSONObject.put("campaign_body_zh", this.campaignBodyZh);
            jSONObject.put("campaign_body_en", this.campaignBodyEn);
            return jSONObject;
        }

        /* JADX INFO: compiled from: ExtensionStoreClient.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$TrialBannerConfig$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "fromJson", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$TrialBannerConfig;", "obj", "Lorg/json/JSONObject;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig fromJson(org.json.JSONObject obj) {
                if (obj == null) {
                    return new com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig(null, null, null, null, null, null, null, null, 255, null);
                }
                java.lang.String strOptString = obj.optString("title_zh");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                java.lang.String strTake = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString).toString(), 120);
                java.lang.String strOptString2 = obj.optString("title_en");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                java.lang.String strTake2 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString2).toString(), 120);
                java.lang.String strOptString3 = obj.optString("body_zh");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                java.lang.String strTake3 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString3).toString(), 400);
                java.lang.String strOptString4 = obj.optString("body_en");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                java.lang.String strTake4 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString4).toString(), 400);
                java.lang.String strOptString5 = obj.optString("campaign_title_zh");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                java.lang.String strTake5 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString5).toString(), 120);
                java.lang.String strOptString6 = obj.optString("campaign_title_en");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                java.lang.String strTake6 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString6).toString(), 120);
                java.lang.String strOptString7 = obj.optString("campaign_body_zh");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                java.lang.String strTake7 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString7).toString(), 400);
                java.lang.String strOptString8 = obj.optString("campaign_body_en");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                return new com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig(strTake, strTake2, strTake3, strTake4, strTake5, strTake6, strTake7, kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString8).toString(), 400));
            }
        }
    }

    public final void fpAssignTrialStripOverrideForTest(kotlin.jvm.functions.Function0<com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig> function0) {
        trialBannerOverrideForTest = function0;
    }

    public final kotlin.jvm.functions.Function0<com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig> fpFetchTrialStripOverrideForTest() {
        return trialBannerOverrideForTest;
    }

    public final com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig fpTrialStrip(android.content.Context context) {
        java.lang.Object obj;
        com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig trialBannerConfig;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.functions.Function0<com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig> function0 = trialBannerOverrideForTest;
        if (function0 != null && (trialBannerConfig = (com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig) function0.invoke()) != null) {
            return trialBannerConfig;
        }
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        java.lang.String strBaseUrl = baseUrl(context);
        kotlin.Pair<java.lang.String, com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig> pair = cachedTrialBanner;
        if (pair != null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(pair.getFirst(), strBaseUrl)) {
                pair = null;
            }
            if (pair != null) {
                return (com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig) pair.getSecond();
            }
        }
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(sharedPreferences.getString(KEY_TRIAL_BANNER_SOURCE, null), strBaseUrl)) {
            return new com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig(null, null, null, null, null, null, null, null, 255, null);
        }
        java.lang.String string = sharedPreferences.getString(KEY_TRIAL_BANNER_JSON, null);
        if (string == null) {
            return new com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig(null, null, null, null, null, null, null, null, 255, null);
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = this;
            obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig.INSTANCE.fromJson(new org.json.JSONObject(string)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig trialBannerConfig2 = new com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig(null, null, null, null, null, null, null, null, 255, null);
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = trialBannerConfig2;
        }
        com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig trialBannerConfig3 = (com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig) obj;
        cachedTrialBanner = kotlin.TuplesKt.to(strBaseUrl, trialBannerConfig3);
        return trialBannerConfig3;
    }

    public final void fpStoreTrialStrip(android.content.Context context, java.lang.String str, com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig trialBannerConfig) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trialBannerConfig, "config");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        cachedTrialBanner = kotlin.TuplesKt.to(str, trialBannerConfig);
        context.getSharedPreferences(PREFS, 0).edit().putString(KEY_TRIAL_BANNER_SOURCE, str).putString(KEY_TRIAL_BANNER_JSON, trialBannerConfig.toJson$shared().toString()).apply();
    }

    /* JADX INFO: compiled from: ExtensionStoreClient.kt */
    @kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001B«\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0011\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\f\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0011\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u000e\u0010U\u001a\u00020\u00002\u0006\u0010V\u001a\u00020\u0011J\u0015\u0010W\u001a\u00020\u00002\u0006\u0010X\u001a\u00020YH\u0000¢\u0006\u0002\bZJ\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\tHÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\fHÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0011HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0014HÆ\u0003J\u000f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016HÆ\u0003J\t\u0010j\u001a\u00020\u0011HÆ\u0003J\t\u0010k\u001a\u00020\u0014HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0014HÆ\u0003J\t\u0010p\u001a\u00020\u0011HÆ\u0003J\t\u0010q\u001a\u00020\u001fHÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u0011HÆ\u0003J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\t\u0010u\u001a\u00020\fHÆ\u0003J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0011HÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\t\u0010z\u001a\u00020)HÆ\u0003JÏ\u0002\u0010{\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\f2\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00112\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020)HÆ\u0001J\u0013\u0010|\u001a\u00020\u00112\b\u0010}\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010~\u001a\u00020\fHÖ\u0001J\t\u0010\u007f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010-R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010-R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0011\u0010\u0017\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\bA\u0010;R\u0011\u0010\u0018\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bB\u0010>R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010-R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010-R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010-R\u0011\u0010\u001c\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bF\u0010>R\u0011\u0010\u001d\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\bG\u0010;R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010-R\u0011\u0010!\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\bK\u0010;R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010-R\u0011\u0010#\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bM\u00106R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010-R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010-R\u0011\u0010&\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\bP\u0010;R\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010-R\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0010\u0010T\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0080\u0001"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$StoreExtension;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", "summary", "description", "version", "billingMode", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$BillingMode;", "priceLabel", "durationDays", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "purchaseUrl", "purchaseQrUrl", "purchaseGuide", "hasPackage", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "packageSha256", "packageBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "abis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "licensed", "expiresAtMs", "originalPriceLabel", "discountPriceLabel", "discountBadge", "discountEndsAtMs", "discountActive", "activationPolicy", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$ActivationPolicy;", "settingsAnchor", "zkmodAvailable", "zkmodVersion", "zkmodVersionCode", "zkmodSha256", "minAppVersion", "compatible", "compatMessage", "trial", "Lcom/shilapi/xcertplay/media/TrialOffer;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/media/ExtensionStoreClient$BillingMode;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;JLjava/util/List;ZJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLcom/shilapi/xcertplay/media/ExtensionStoreClient$ActivationPolicy;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/shilapi/xcertplay/media/TrialOffer;)V", "getId", "()Ljava/lang/String;", "getName", "getSummary", "getDescription", "getVersion", "getBillingMode", "()Lcom/shilapi/xcertplay/media/ExtensionStoreClient$BillingMode;", "getPriceLabel", "getDurationDays", "()I", "getPurchaseUrl", "getPurchaseQrUrl", "getPurchaseGuide", "getHasPackage", "()Z", "getPackageSha256", "getPackageBytes", "()J", "getAbis", "()Ljava/util/List;", "getLicensed", "getExpiresAtMs", "getOriginalPriceLabel", "getDiscountPriceLabel", "getDiscountBadge", "getDiscountEndsAtMs", "getDiscountActive", "getActivationPolicy", "()Lcom/shilapi/xcertplay/media/ExtensionStoreClient$ActivationPolicy;", "getSettingsAnchor", "getZkmodAvailable", "getZkmodVersion", "getZkmodVersionCode", "getZkmodSha256", "getMinAppVersion", "getCompatible", "getCompatMessage", "getTrial", "()Lcom/shilapi/xcertplay/media/TrialOffer;", "english", "localized", "chinese", "withTranslations", "row", "Lorg/json/JSONObject;", "withTranslations$shared", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "copy", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StoreExtension {
        private final java.util.List<java.lang.String> abis;
        private final com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy;
        private final com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode billingMode;
        private final java.lang.String compatMessage;
        private final boolean compatible;
        private final java.lang.String description;
        private final boolean discountActive;
        private final java.lang.String discountBadge;
        private final long discountEndsAtMs;
        private final java.lang.String discountPriceLabel;
        private final int durationDays;
        private com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension english;
        private final long expiresAtMs;
        private final boolean hasPackage;
        private final java.lang.String id;
        private final boolean licensed;
        private final java.lang.String minAppVersion;
        private final java.lang.String name;
        private final java.lang.String originalPriceLabel;
        private final long packageBytes;
        private final java.lang.String packageSha256;
        private final java.lang.String priceLabel;
        private final java.lang.String purchaseGuide;
        private final java.lang.String purchaseQrUrl;
        private final java.lang.String purchaseUrl;
        private final java.lang.String settingsAnchor;
        private final java.lang.String summary;
        private final com.shilapi.xcertplay.media.TrialOffer trial;
        private final java.lang.String version;
        private final boolean zkmodAvailable;
        private final java.lang.String zkmodSha256;
        private final java.lang.String zkmodVersion;
        private final int zkmodVersionCode;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension copy$default(com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension storeExtension, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode billingMode, java.lang.String str6, int i, java.lang.String str7, java.lang.String str8, java.lang.String str9, boolean z, java.lang.String str10, long j, java.util.List list, boolean z2, long j2, java.lang.String str11, java.lang.String str12, java.lang.String str13, long j3, boolean z3, com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy, java.lang.String str14, boolean z4, java.lang.String str15, int i2, java.lang.String str16, java.lang.String str17, boolean z5, java.lang.String str18, com.shilapi.xcertplay.media.TrialOffer trialOffer, int i3, java.lang.Object obj) {
            com.shilapi.xcertplay.media.TrialOffer trialOffer2;
            java.lang.String str19;
            java.lang.String str20 = (i3 & 1) != 0 ? storeExtension.id : str;
            java.lang.String str21 = (i3 & 2) != 0 ? storeExtension.name : str2;
            java.lang.String str22 = (i3 & 4) != 0 ? storeExtension.summary : str3;
            java.lang.String str23 = (i3 & 8) != 0 ? storeExtension.description : str4;
            java.lang.String str24 = (i3 & 16) != 0 ? storeExtension.version : str5;
            com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode billingMode2 = (i3 & 32) != 0 ? storeExtension.billingMode : billingMode;
            java.lang.String str25 = (i3 & 64) != 0 ? storeExtension.priceLabel : str6;
            int i4 = (i3 & 128) != 0 ? storeExtension.durationDays : i;
            java.lang.String str26 = (i3 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? storeExtension.purchaseUrl : str7;
            java.lang.String str27 = (i3 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? storeExtension.purchaseQrUrl : str8;
            java.lang.String str28 = (i3 & 1024) != 0 ? storeExtension.purchaseGuide : str9;
            boolean z6 = (i3 & 2048) != 0 ? storeExtension.hasPackage : z;
            java.lang.String str29 = (i3 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? storeExtension.packageSha256 : str10;
            java.lang.String str30 = str20;
            java.lang.String str31 = str21;
            long j4 = (i3 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? storeExtension.packageBytes : j;
            java.util.List list2 = (i3 & 16384) != 0 ? storeExtension.abis : list;
            boolean z7 = (i3 & 32768) != 0 ? storeExtension.licensed : z2;
            long j5 = j4;
            long j6 = (i3 & 65536) != 0 ? storeExtension.expiresAtMs : j2;
            java.lang.String str32 = (i3 & 131072) != 0 ? storeExtension.originalPriceLabel : str11;
            long j7 = j6;
            java.lang.String str33 = (i3 & 262144) != 0 ? storeExtension.discountPriceLabel : str12;
            java.lang.String str34 = (i3 & 524288) != 0 ? storeExtension.discountBadge : str13;
            long j8 = (i3 & 1048576) != 0 ? storeExtension.discountEndsAtMs : j3;
            boolean z8 = (i3 & 2097152) != 0 ? storeExtension.discountActive : z3;
            com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy2 = (i3 & 4194304) != 0 ? storeExtension.activationPolicy : activationPolicy;
            boolean z9 = z8;
            java.lang.String str35 = (i3 & 8388608) != 0 ? storeExtension.settingsAnchor : str14;
            boolean z10 = (i3 & com.shilapi.xcertplay.adb.AdbPacket.VERSION) != 0 ? storeExtension.zkmodAvailable : z4;
            java.lang.String str36 = (i3 & 33554432) != 0 ? storeExtension.zkmodVersion : str15;
            int i5 = (i3 & 67108864) != 0 ? storeExtension.zkmodVersionCode : i2;
            java.lang.String str37 = (i3 & 134217728) != 0 ? storeExtension.zkmodSha256 : str16;
            java.lang.String str38 = (i3 & 268435456) != 0 ? storeExtension.minAppVersion : str17;
            boolean z11 = (i3 & 536870912) != 0 ? storeExtension.compatible : z5;
            java.lang.String str39 = (i3 & 1073741824) != 0 ? storeExtension.compatMessage : str18;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                str19 = str39;
                trialOffer2 = storeExtension.trial;
            } else {
                trialOffer2 = trialOffer;
                str19 = str39;
            }
            return storeExtension.copy(str30, str31, str22, str23, str24, billingMode2, str25, i4, str26, str27, str28, z6, str29, j5, list2, z7, j7, str32, str33, str34, j8, z9, activationPolicy2, str35, z10, str36, i5, str37, str38, z11, str19, trialOffer2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final java.lang.String getPurchaseQrUrl() {
            return this.purchaseQrUrl;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final java.lang.String getPurchaseGuide() {
            return this.purchaseGuide;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getHasPackage() {
            return this.hasPackage;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final java.lang.String getPackageSha256() {
            return this.packageSha256;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final long getPackageBytes() {
            return this.packageBytes;
        }

        public final java.util.List<java.lang.String> component15() {
            return this.abis;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final boolean getLicensed() {
            return this.licensed;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final long getExpiresAtMs() {
            return this.expiresAtMs;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final java.lang.String getOriginalPriceLabel() {
            return this.originalPriceLabel;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final java.lang.String getDiscountPriceLabel() {
            return this.discountPriceLabel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final java.lang.String getDiscountBadge() {
            return this.discountBadge;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final long getDiscountEndsAtMs() {
            return this.discountEndsAtMs;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final boolean getDiscountActive() {
            return this.discountActive;
        }

        /* JADX INFO: renamed from: component23, reason: from getter */
        public final com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy getActivationPolicy() {
            return this.activationPolicy;
        }

        /* JADX INFO: renamed from: component24, reason: from getter */
        public final java.lang.String getSettingsAnchor() {
            return this.settingsAnchor;
        }

        /* JADX INFO: renamed from: component25, reason: from getter */
        public final boolean getZkmodAvailable() {
            return this.zkmodAvailable;
        }

        /* JADX INFO: renamed from: component26, reason: from getter */
        public final java.lang.String getZkmodVersion() {
            return this.zkmodVersion;
        }

        /* JADX INFO: renamed from: component27, reason: from getter */
        public final int getZkmodVersionCode() {
            return this.zkmodVersionCode;
        }

        /* JADX INFO: renamed from: component28, reason: from getter */
        public final java.lang.String getZkmodSha256() {
            return this.zkmodSha256;
        }

        /* JADX INFO: renamed from: component29, reason: from getter */
        public final java.lang.String getMinAppVersion() {
            return this.minAppVersion;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component30, reason: from getter */
        public final boolean getCompatible() {
            return this.compatible;
        }

        /* JADX INFO: renamed from: component31, reason: from getter */
        public final java.lang.String getCompatMessage() {
            return this.compatMessage;
        }

        /* JADX INFO: renamed from: component32, reason: from getter */
        public final com.shilapi.xcertplay.media.TrialOffer getTrial() {
            return this.trial;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode getBillingMode() {
            return this.billingMode;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final java.lang.String getPriceLabel() {
            return this.priceLabel;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getDurationDays() {
            return this.durationDays;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final java.lang.String getPurchaseUrl() {
            return this.purchaseUrl;
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension copy(java.lang.String id, java.lang.String name, java.lang.String summary, java.lang.String description, java.lang.String version, com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode billingMode, java.lang.String priceLabel, int durationDays, java.lang.String purchaseUrl, java.lang.String purchaseQrUrl, java.lang.String purchaseGuide, boolean hasPackage, java.lang.String packageSha256, long packageBytes, java.util.List<java.lang.String> abis, boolean licensed, long expiresAtMs, java.lang.String originalPriceLabel, java.lang.String discountPriceLabel, java.lang.String discountBadge, long discountEndsAtMs, boolean discountActive, com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy, java.lang.String settingsAnchor, boolean zkmodAvailable, java.lang.String zkmodVersion, int zkmodVersionCode, java.lang.String zkmodSha256, java.lang.String minAppVersion, boolean compatible, java.lang.String compatMessage, com.shilapi.xcertplay.media.TrialOffer trial) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(summary, "summary");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(billingMode, "billingMode");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(priceLabel, "priceLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(purchaseUrl, "purchaseUrl");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(purchaseQrUrl, "purchaseQrUrl");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(purchaseGuide, "purchaseGuide");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageSha256, "packageSha256");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(abis, "abis");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(originalPriceLabel, "originalPriceLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(discountPriceLabel, "discountPriceLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(discountBadge, "discountBadge");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activationPolicy, "activationPolicy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settingsAnchor, "settingsAnchor");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(zkmodVersion, "zkmodVersion");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(zkmodSha256, "zkmodSha256");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(minAppVersion, "minAppVersion");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(compatMessage, "compatMessage");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trial, "trial");
            return new com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension(id, name, summary, description, version, billingMode, priceLabel, durationDays, purchaseUrl, purchaseQrUrl, purchaseGuide, hasPackage, packageSha256, packageBytes, abis, licensed, expiresAtMs, originalPriceLabel, discountPriceLabel, discountBadge, discountEndsAtMs, discountActive, activationPolicy, settingsAnchor, zkmodAvailable, zkmodVersion, zkmodVersionCode, zkmodSha256, minAppVersion, compatible, compatMessage, trial);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension)) {
                return false;
            }
            com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension storeExtension = (com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.id, storeExtension.id) && kotlin.jvm.internal.Intrinsics.areEqual(this.name, storeExtension.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.summary, storeExtension.summary) && kotlin.jvm.internal.Intrinsics.areEqual(this.description, storeExtension.description) && kotlin.jvm.internal.Intrinsics.areEqual(this.version, storeExtension.version) && this.billingMode == storeExtension.billingMode && kotlin.jvm.internal.Intrinsics.areEqual(this.priceLabel, storeExtension.priceLabel) && this.durationDays == storeExtension.durationDays && kotlin.jvm.internal.Intrinsics.areEqual(this.purchaseUrl, storeExtension.purchaseUrl) && kotlin.jvm.internal.Intrinsics.areEqual(this.purchaseQrUrl, storeExtension.purchaseQrUrl) && kotlin.jvm.internal.Intrinsics.areEqual(this.purchaseGuide, storeExtension.purchaseGuide) && this.hasPackage == storeExtension.hasPackage && kotlin.jvm.internal.Intrinsics.areEqual(this.packageSha256, storeExtension.packageSha256) && this.packageBytes == storeExtension.packageBytes && kotlin.jvm.internal.Intrinsics.areEqual(this.abis, storeExtension.abis) && this.licensed == storeExtension.licensed && this.expiresAtMs == storeExtension.expiresAtMs && kotlin.jvm.internal.Intrinsics.areEqual(this.originalPriceLabel, storeExtension.originalPriceLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.discountPriceLabel, storeExtension.discountPriceLabel) && kotlin.jvm.internal.Intrinsics.areEqual(this.discountBadge, storeExtension.discountBadge) && this.discountEndsAtMs == storeExtension.discountEndsAtMs && this.discountActive == storeExtension.discountActive && this.activationPolicy == storeExtension.activationPolicy && kotlin.jvm.internal.Intrinsics.areEqual(this.settingsAnchor, storeExtension.settingsAnchor) && this.zkmodAvailable == storeExtension.zkmodAvailable && kotlin.jvm.internal.Intrinsics.areEqual(this.zkmodVersion, storeExtension.zkmodVersion) && this.zkmodVersionCode == storeExtension.zkmodVersionCode && kotlin.jvm.internal.Intrinsics.areEqual(this.zkmodSha256, storeExtension.zkmodSha256) && kotlin.jvm.internal.Intrinsics.areEqual(this.minAppVersion, storeExtension.minAppVersion) && this.compatible == storeExtension.compatible && kotlin.jvm.internal.Intrinsics.areEqual(this.compatMessage, storeExtension.compatMessage) && kotlin.jvm.internal.Intrinsics.areEqual(this.trial, storeExtension.trial);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.description.hashCode()) * 31) + this.version.hashCode()) * 31) + this.billingMode.hashCode()) * 31) + this.priceLabel.hashCode()) * 31) + java.lang.Integer.hashCode(this.durationDays)) * 31) + this.purchaseUrl.hashCode()) * 31) + this.purchaseQrUrl.hashCode()) * 31) + this.purchaseGuide.hashCode()) * 31) + java.lang.Boolean.hashCode(this.hasPackage)) * 31) + this.packageSha256.hashCode()) * 31) + java.lang.Long.hashCode(this.packageBytes)) * 31) + this.abis.hashCode()) * 31) + java.lang.Boolean.hashCode(this.licensed)) * 31) + java.lang.Long.hashCode(this.expiresAtMs)) * 31) + this.originalPriceLabel.hashCode()) * 31) + this.discountPriceLabel.hashCode()) * 31) + this.discountBadge.hashCode()) * 31) + java.lang.Long.hashCode(this.discountEndsAtMs)) * 31) + java.lang.Boolean.hashCode(this.discountActive)) * 31) + this.activationPolicy.hashCode()) * 31) + this.settingsAnchor.hashCode()) * 31) + java.lang.Boolean.hashCode(this.zkmodAvailable)) * 31) + this.zkmodVersion.hashCode()) * 31) + java.lang.Integer.hashCode(this.zkmodVersionCode)) * 31) + this.zkmodSha256.hashCode()) * 31) + this.minAppVersion.hashCode()) * 31) + java.lang.Boolean.hashCode(this.compatible)) * 31) + this.compatMessage.hashCode()) * 31) + this.trial.hashCode();
        }

        public java.lang.String toString() {
            return "StoreExtension(id=" + this.id + ", name=" + this.name + ", summary=" + this.summary + ", description=" + this.description + ", version=" + this.version + ", billingMode=" + this.billingMode + ", priceLabel=" + this.priceLabel + ", durationDays=" + this.durationDays + ", purchaseUrl=" + this.purchaseUrl + ", purchaseQrUrl=" + this.purchaseQrUrl + ", purchaseGuide=" + this.purchaseGuide + ", hasPackage=" + this.hasPackage + ", packageSha256=" + this.packageSha256 + ", packageBytes=" + this.packageBytes + ", abis=" + this.abis + ", licensed=" + this.licensed + ", expiresAtMs=" + this.expiresAtMs + ", originalPriceLabel=" + this.originalPriceLabel + ", discountPriceLabel=" + this.discountPriceLabel + ", discountBadge=" + this.discountBadge + ", discountEndsAtMs=" + this.discountEndsAtMs + ", discountActive=" + this.discountActive + ", activationPolicy=" + this.activationPolicy + ", settingsAnchor=" + this.settingsAnchor + ", zkmodAvailable=" + this.zkmodAvailable + ", zkmodVersion=" + this.zkmodVersion + ", zkmodVersionCode=" + this.zkmodVersionCode + ", zkmodSha256=" + this.zkmodSha256 + ", minAppVersion=" + this.minAppVersion + ", compatible=" + this.compatible + ", compatMessage=" + this.compatMessage + ", trial=" + this.trial + ")";
        }

        public StoreExtension(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode billingMode, java.lang.String str6, int i, java.lang.String str7, java.lang.String str8, java.lang.String str9, boolean z, java.lang.String str10, long j, java.util.List<java.lang.String> list, boolean z2, long j2, java.lang.String str11, java.lang.String str12, java.lang.String str13, long j3, boolean z3, com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy, java.lang.String str14, boolean z4, java.lang.String str15, int i2, java.lang.String str16, java.lang.String str17, boolean z5, java.lang.String str18, com.shilapi.xcertplay.media.TrialOffer trialOffer) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "summary");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "description");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "version");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(billingMode, "billingMode");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "priceLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str7, "purchaseUrl");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str8, "purchaseQrUrl");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str9, "purchaseGuide");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str10, "packageSha256");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "abis");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str11, "originalPriceLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str12, "discountPriceLabel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str13, "discountBadge");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activationPolicy, "activationPolicy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str14, "settingsAnchor");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str15, "zkmodVersion");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str16, "zkmodSha256");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str17, "minAppVersion");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str18, "compatMessage");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trialOffer, "trial");
            this.id = str;
            this.name = str2;
            this.summary = str3;
            this.description = str4;
            this.version = str5;
            this.billingMode = billingMode;
            this.priceLabel = str6;
            this.durationDays = i;
            this.purchaseUrl = str7;
            this.purchaseQrUrl = str8;
            this.purchaseGuide = str9;
            this.hasPackage = z;
            this.packageSha256 = str10;
            this.packageBytes = j;
            this.abis = list;
            this.licensed = z2;
            this.expiresAtMs = j2;
            this.originalPriceLabel = str11;
            this.discountPriceLabel = str12;
            this.discountBadge = str13;
            this.discountEndsAtMs = j3;
            this.discountActive = z3;
            this.activationPolicy = activationPolicy;
            this.settingsAnchor = str14;
            this.zkmodAvailable = z4;
            this.zkmodVersion = str15;
            this.zkmodVersionCode = i2;
            this.zkmodSha256 = str16;
            this.minAppVersion = str17;
            this.compatible = z5;
            this.compatMessage = str18;
            this.trial = trialOffer;
        }

        public /* synthetic */ StoreExtension(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode billingMode, java.lang.String str6, int i, java.lang.String str7, java.lang.String str8, java.lang.String str9, boolean z, java.lang.String str10, long j, java.util.List list, boolean z2, long j2, java.lang.String str11, java.lang.String str12, java.lang.String str13, long j3, boolean z3, com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy, java.lang.String str14, boolean z4, java.lang.String str15, int i2, java.lang.String str16, java.lang.String str17, boolean z5, java.lang.String str18, com.shilapi.xcertplay.media.TrialOffer trialOffer, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, billingMode, str6, i, str7, str8, str9, z, str10, j, list, z2, j2, (i3 & 131072) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str11, (i3 & 262144) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str12, (i3 & 524288) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str13, (i3 & 1048576) != 0 ? 0L : j3, (i3 & 2097152) != 0 ? false : z3, (i3 & 4194304) != 0 ? com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy.STANDARD : activationPolicy, (i3 & 8388608) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str14, (i3 & com.shilapi.xcertplay.adb.AdbPacket.VERSION) != 0 ? false : z4, (i3 & 33554432) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str15, (i3 & 67108864) != 0 ? 0 : i2, (i3 & 134217728) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str16, (i3 & 268435456) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str17, (i3 & 536870912) != 0 ? true : z5, (i3 & 1073741824) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str18, (i3 & Integer.MIN_VALUE) != 0 ? new com.shilapi.xcertplay.media.TrialOffer(null, 0, 0L, false, false, null, null, null, false, 511, null) : trialOffer);
        }

        public final java.lang.String getId() {
            return this.id;
        }

        public final java.lang.String getName() {
            return this.name;
        }

        public final java.lang.String getSummary() {
            return this.summary;
        }

        public final java.lang.String getDescription() {
            return this.description;
        }

        public final java.lang.String getVersion() {
            return this.version;
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode fpFetchBillingProfile() {
            return this.billingMode;
        }

        public final java.lang.String getPriceLabel() {
            return this.priceLabel;
        }

        public final int fpFetchDurationDays() {
            return this.durationDays;
        }

        public final java.lang.String fpFetchPurchaseUri() {
            return this.purchaseUrl;
        }

        public final java.lang.String fpFetchPurchaseQrUri() {
            return this.purchaseQrUrl;
        }

        public final java.lang.String fpFetchPurchaseGuide() {
            return this.purchaseGuide;
        }

        public final boolean fpFetchHoldsPackage() {
            return this.hasPackage;
        }

        public final java.lang.String getPackageSha256() {
            return this.packageSha256;
        }

        public final long getPackageBytes() {
            return this.packageBytes;
        }

        public final java.util.List<java.lang.String> getAbis() {
            return this.abis;
        }

        public final boolean fpFetchLicensed() {
            return this.licensed;
        }

        public final long getExpiresAtMs() {
            return this.expiresAtMs;
        }

        public final java.lang.String fpFetchOriginalPriceCaption() {
            return this.originalPriceLabel;
        }

        public final java.lang.String fpFetchDiscountPriceCaption() {
            return this.discountPriceLabel;
        }

        public final java.lang.String fpFetchDiscountPill() {
            return this.discountBadge;
        }

        public final long fpFetchDiscountEndsAtMs() {
            return this.discountEndsAtMs;
        }

        public final boolean fpFetchDiscountLive() {
            return this.discountActive;
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy fpFetchActivationPolicy() {
            return this.activationPolicy;
        }

        public final java.lang.String fpFetchPrefsAnchor() {
            return this.settingsAnchor;
        }

        public final boolean fpFetchZkmodAvailable() {
            return this.zkmodAvailable;
        }

        public final java.lang.String fpFetchZkmodRev() {
            return this.zkmodVersion;
        }

        public final int fpFetchZkmodRevCode() {
            return this.zkmodVersionCode;
        }

        public final java.lang.String fpFetchZkmodSha256() {
            return this.zkmodSha256;
        }

        public final java.lang.String fpFetchMinClientRev() {
            return this.minAppVersion;
        }

        public final boolean fpFetchCompatible() {
            return this.compatible;
        }

        public final java.lang.String fpFetchCompatPacket() {
            return this.compatMessage;
        }

        public final com.shilapi.xcertplay.media.TrialOffer fpFetchTrial() {
            return this.trial;
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension fpOpLocalized(boolean z) {
            if (!z) {
                com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension storeExtension = this.english;
                if (storeExtension != null) {
                    return storeExtension;
                }
                kotlin.Pair<java.lang.String, java.lang.String> pairFpOpOfflineEnglish = com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE.fpOpOfflineEnglish(this.id);
                if (pairFpOpOfflineEnglish != null) {
                    return copy$default(this, null, (java.lang.String) pairFpOpOfflineEnglish.getFirst(), (java.lang.String) pairFpOpOfflineEnglish.getSecond(), (java.lang.String) pairFpOpOfflineEnglish.getSecond(), null, null, null, 0, null, null, null, false, null, 0L, null, false, 0L, null, null, null, 0L, false, null, null, false, null, 0, null, null, false, null, null, -15, null);
                }
            }
            return this;
        }

        private static final java.lang.String withTranslations$translated(org.json.JSONObject jSONObject, java.lang.String str, java.lang.String str2) {
            if (jSONObject.isNull(str + "_en")) {
                return str2;
            }
            java.lang.String strOptString = jSONObject.optString(str + "_en");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            java.lang.String string = kotlin.text.StringsKt.trim(strOptString).toString();
            if (!kotlin.text.StringsKt.isBlank(string)) {
                str2 = string;
            }
            return str2;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private static final java.lang.String withTranslations$price(java.lang.String str) {
            switch (str.hashCode()) {
                case 681356:
                    if (str.equals("免费")) {
                        return "Free";
                    }
                    break;
                case 1172094190:
                    if (str.equals("限时优惠")) {
                        return "Limited-time offer";
                    }
                    break;
                case 1172374957:
                    if (str.equals("限时特惠")) {
                        return "Limited-time offer";
                    }
                    break;
                case 1513986020:
                    if (str.equals("激活码解锁")) {
                        return "Activation code";
                    }
                    break;
            }
            return kotlin.text.StringsKt.replace$default(str, "/ 永久", "/ lifetime", false, 4, (java.lang.Object) null);
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension withTranslations$shared(org.json.JSONObject row) {
            java.lang.String str;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(row, "row");
            java.lang.String strWithTranslations$translated = withTranslations$translated(row, "price_label", withTranslations$price(this.priceLabel));
            if (this.compatible || kotlin.text.StringsKt.isBlank(this.minAppVersion)) {
                str = this.compatMessage;
            } else {
                str = "Install ZCarPlay v" + this.minAppVersion + " or later to use this extension.";
            }
            this.english = copy$default(this, null, withTranslations$translated(row, "name", this.name), withTranslations$translated(row, "summary", this.summary), withTranslations$translated(row, "description", this.description), null, null, strWithTranslations$translated, 0, null, null, withTranslations$translated(row, "purchase_guide", this.purchaseGuide), false, null, 0L, null, false, 0L, withTranslations$translated(row, "original_price_label", kotlin.jvm.internal.Intrinsics.areEqual(this.originalPriceLabel, this.priceLabel) ? strWithTranslations$translated : withTranslations$price(this.originalPriceLabel)), withTranslations$translated(row, "discount_price_label", withTranslations$price(this.discountPriceLabel)), withTranslations$translated(row, "discount_badge", withTranslations$price(this.discountBadge)), 0L, false, null, null, false, null, 0, null, null, false, withTranslations$translated(row, "compat_message", str), null, -1074660431, null);
            return this;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final kotlin.Pair<java.lang.String, java.lang.String> fpOpOfflineEnglish(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        switch (str.hashCode()) {
            case -1599875374:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AIRPLAY_CINEMA)) {
                    return kotlin.TuplesKt.to("AirPlay", "Mirror your iPhone, cast video via DLNA or scan a QR code to cast over the local network. Enjoy 7.1.4 audio and switch between displays.");
                }
                return null;
            case -1170896086:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SECONDARY_CAST)) {
                    return kotlin.TuplesKt.to("Screen Casting", "Cast apps to a secondary or rear display. Rear displays are not supported on dual-8295 models.");
                }
                return null;
            case 293412924:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_MEGAPHONE)) {
                    return kotlin.TuplesKt.to("Exterior Megaphone", "Speak through the exterior speaker from the cabin mic with a compact CarPlay control panel and live volume adjustment, with no speed restriction.");
                }
                return null;
            case 514162236:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR)) {
                    return kotlin.TuplesKt.to("Digital Rearview Mirror", "Stream a live camera feed to a secondary or rear display. Choose the camera and screen, crop the image or mirror it horizontally.");
                }
                return null;
            case 722912081:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_VEHICLE_TELEMETRY)) {
                    return kotlin.TuplesKt.to("Vehicle Data, GPS & Wheel Speed", "See battery level, range, temperature, tire pressures and mileage. Enable sharing in Navigation settings to send GPS and wheel speed data to your iPhone.");
                }
                return null;
            case 993545909:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_CAR_DSP_EQ)) {
                    return kotlin.TuplesKt.to("Acoustic Engine", "A 10-band parametric EQ with built-in presets and surround upmix support.");
                }
                return null;
            case 1107435764:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY)) {
                    return kotlin.TuplesKt.to("Spatial Audio | Dolby Atmos", "Play spatial audio with native APAC decoding and Dolby Atmos support.");
                }
                return null;
            case 1695118940:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_BLIND_SPOT_ASSIST)) {
                    return kotlin.TuplesKt.to("Turn-Signal Blind-Spot Assist", "Automatically pops up dewarped side blind-spot camera view on turn signals with low-speed front-curb PiP on cluster, secondary, or CarPlay floating window.");
                }
                return null;
            case 1842905338:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_MUSIC_SURROUND_UPMIX)) {
                    return kotlin.TuplesKt.to("Multichannel Surround Upmix", "Upmix stereo music to 5.1, 7.1 or 7.1.4 surround in real time. Enable it and adjust presets in Audio settings after installation.");
                }
                return null;
            default:
                return null;
        }
    }

    public final boolean fpOpChineseCatalog(android.content.Context context) {
        android.os.LocaleList applicationLocales;
        java.util.Locale locale;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String language = null;
        if (android.os.Build.VERSION.SDK_INT < 33) {
            java.lang.String string = context.getSharedPreferences("diplay", 0).getString("app_language", null);
            if (string != null) {
                if (kotlin.text.StringsKt.isBlank(string) || kotlin.jvm.internal.Intrinsics.areEqual(string, com.shilapi.xcertplay.AppLocale.SYSTEM)) {
                    string = null;
                }
                if (string != null) {
                    language = kotlin.text.StringsKt.substringBefore$default(string, '-', (java.lang.String) null, 2, (java.lang.Object) null);
                }
            }
        } else {
            android.app.LocaleManager localeManager = (android.app.LocaleManager) context.getSystemService(android.app.LocaleManager.class);
            if (localeManager != null && (applicationLocales = localeManager.getApplicationLocales()) != null) {
                if (applicationLocales.isEmpty()) {
                    applicationLocales = null;
                }
                if (applicationLocales != null && (locale = applicationLocales.get(0)) != null) {
                    language = locale.getLanguage();
                }
            }
        }
        if (language == null) {
            language = context.getResources().getConfiguration().getLocales().get(0).getLanguage();
        }
        return kotlin.text.StringsKt.equals(language, com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE, true);
    }

    /* JADX INFO: compiled from: ExtensionStoreClient.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006/"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$DownloadTicket;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "extensionId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "version", "sha256", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expiresAtMs", "downloadUrl", "activationPolicy", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$ActivationPolicy;", "boundAppVersion", "packageFormat", "transportSeedHex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Lcom/shilapi/xcertplay/media/ExtensionStoreClient$ActivationPolicy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExtensionId", "()Ljava/lang/String;", "getVersion", "getSha256", "getBytes", "()J", "getExpiresAtMs", "getDownloadUrl", "getActivationPolicy", "()Lcom/shilapi/xcertplay/media/ExtensionStoreClient$ActivationPolicy;", "getBoundAppVersion", "getPackageFormat", "getTransportSeedHex", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DownloadTicket {
        private final com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy;
        private final java.lang.String boundAppVersion;
        private final long bytes;
        private final java.lang.String downloadUrl;
        private final long expiresAtMs;
        private final java.lang.String extensionId;
        private final java.lang.String packageFormat;
        private final java.lang.String sha256;
        private final java.lang.String transportSeedHex;
        private final java.lang.String version;

        public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket copy$default(com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket downloadTicket, java.lang.String str, java.lang.String str2, java.lang.String str3, long j, long j2, java.lang.String str4, com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy, java.lang.String str5, java.lang.String str6, java.lang.String str7, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = downloadTicket.extensionId;
            }
            if ((i & 2) != 0) {
                str2 = downloadTicket.version;
            }
            if ((i & 4) != 0) {
                str3 = downloadTicket.sha256;
            }
            if ((i & 8) != 0) {
                j = downloadTicket.bytes;
            }
            if ((i & 16) != 0) {
                j2 = downloadTicket.expiresAtMs;
            }
            if ((i & 32) != 0) {
                str4 = downloadTicket.downloadUrl;
            }
            if ((i & 64) != 0) {
                activationPolicy = downloadTicket.activationPolicy;
            }
            if ((i & 128) != 0) {
                str5 = downloadTicket.boundAppVersion;
            }
            if ((i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
                str6 = downloadTicket.packageFormat;
            }
            if ((i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0) {
                str7 = downloadTicket.transportSeedHex;
            }
            java.lang.String str8 = str7;
            java.lang.String str9 = str5;
            java.lang.String str10 = str4;
            long j3 = j2;
            long j4 = j;
            java.lang.String str11 = str3;
            return downloadTicket.copy(str, str2, str11, j4, j3, str10, activationPolicy, str9, str6, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getExtensionId() {
            return this.extensionId;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final java.lang.String getTransportSeedHex() {
            return this.transportSeedHex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getSha256() {
            return this.sha256;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getBytes() {
            return this.bytes;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getExpiresAtMs() {
            return this.expiresAtMs;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.String getDownloadUrl() {
            return this.downloadUrl;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy getActivationPolicy() {
            return this.activationPolicy;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final java.lang.String getBoundAppVersion() {
            return this.boundAppVersion;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final java.lang.String getPackageFormat() {
            return this.packageFormat;
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket copy(java.lang.String extensionId, java.lang.String version, java.lang.String sha256, long bytes, long expiresAtMs, java.lang.String downloadUrl, com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy, java.lang.String boundAppVersion, java.lang.String packageFormat, java.lang.String transportSeedHex) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extensionId, "extensionId");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sha256, "sha256");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activationPolicy, "activationPolicy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(boundAppVersion, "boundAppVersion");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageFormat, "packageFormat");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transportSeedHex, "transportSeedHex");
            return new com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket(extensionId, version, sha256, bytes, expiresAtMs, downloadUrl, activationPolicy, boundAppVersion, packageFormat, transportSeedHex);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket)) {
                return false;
            }
            com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket downloadTicket = (com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.extensionId, downloadTicket.extensionId) && kotlin.jvm.internal.Intrinsics.areEqual(this.version, downloadTicket.version) && kotlin.jvm.internal.Intrinsics.areEqual(this.sha256, downloadTicket.sha256) && this.bytes == downloadTicket.bytes && this.expiresAtMs == downloadTicket.expiresAtMs && kotlin.jvm.internal.Intrinsics.areEqual(this.downloadUrl, downloadTicket.downloadUrl) && this.activationPolicy == downloadTicket.activationPolicy && kotlin.jvm.internal.Intrinsics.areEqual(this.boundAppVersion, downloadTicket.boundAppVersion) && kotlin.jvm.internal.Intrinsics.areEqual(this.packageFormat, downloadTicket.packageFormat) && kotlin.jvm.internal.Intrinsics.areEqual(this.transportSeedHex, downloadTicket.transportSeedHex);
        }

        public int hashCode() {
            return (((((((((((((((((this.extensionId.hashCode() * 31) + this.version.hashCode()) * 31) + this.sha256.hashCode()) * 31) + java.lang.Long.hashCode(this.bytes)) * 31) + java.lang.Long.hashCode(this.expiresAtMs)) * 31) + this.downloadUrl.hashCode()) * 31) + this.activationPolicy.hashCode()) * 31) + this.boundAppVersion.hashCode()) * 31) + this.packageFormat.hashCode()) * 31) + this.transportSeedHex.hashCode();
        }

        public java.lang.String toString() {
            return "DownloadTicket(extensionId=" + this.extensionId + ", version=" + this.version + ", sha256=" + this.sha256 + ", bytes=" + this.bytes + ", expiresAtMs=" + this.expiresAtMs + ", downloadUrl=" + this.downloadUrl + ", activationPolicy=" + this.activationPolicy + ", boundAppVersion=" + this.boundAppVersion + ", packageFormat=" + this.packageFormat + ", transportSeedHex=" + this.transportSeedHex + ")";
        }

        public DownloadTicket(java.lang.String str, java.lang.String str2, java.lang.String str3, long j, long j2, java.lang.String str4, com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy, java.lang.String str5, java.lang.String str6, java.lang.String str7) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extensionId");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "version");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "sha256");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "downloadUrl");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activationPolicy, "activationPolicy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "boundAppVersion");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "packageFormat");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str7, "transportSeedHex");
            this.extensionId = str;
            this.version = str2;
            this.sha256 = str3;
            this.bytes = j;
            this.expiresAtMs = j2;
            this.downloadUrl = str4;
            this.activationPolicy = activationPolicy;
            this.boundAppVersion = str5;
            this.packageFormat = str6;
            this.transportSeedHex = str7;
        }

        public final java.lang.String getExtensionId() {
            return this.extensionId;
        }

        public final java.lang.String getVersion() {
            return this.version;
        }

        public final java.lang.String getSha256() {
            return this.sha256;
        }

        public final long getBytes() {
            return this.bytes;
        }

        public final long getExpiresAtMs() {
            return this.expiresAtMs;
        }

        public final java.lang.String getDownloadUrl() {
            return this.downloadUrl;
        }

        public /* synthetic */ DownloadTicket(java.lang.String str, java.lang.String str2, java.lang.String str3, long j, long j2, java.lang.String str4, com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicy, java.lang.String str5, java.lang.String str6, java.lang.String str7, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, j, j2, str4, (i & 64) != 0 ? com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy.STANDARD : activationPolicy, (i & 128) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str5, (i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? "zkext" : str6, (i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str7);
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy fpFetchActivationPolicy() {
            return this.activationPolicy;
        }

        public final java.lang.String fpFetchBoundClientRev() {
            return this.boundAppVersion;
        }

        public final java.lang.String fpFetchPackageShape() {
            return this.packageFormat;
        }

        public final java.lang.String fpFetchLinkSeedHex() {
            return this.transportSeedHex;
        }
    }

    /* JADX INFO: compiled from: ExtensionStoreClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$PairSession;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sessionToken", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activateUrl", "expiresInSec", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getSessionToken", "()Ljava/lang/String;", "getActivateUrl", "getExpiresInSec", "()I", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairSession {
        private final java.lang.String activateUrl;
        private final int expiresInSec;
        private final java.lang.String sessionToken;

        public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.PairSession copy$default(com.shilapi.xcertplay.media.ExtensionStoreClient.PairSession pairSession, java.lang.String str, java.lang.String str2, int i, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                str = pairSession.sessionToken;
            }
            if ((i2 & 2) != 0) {
                str2 = pairSession.activateUrl;
            }
            if ((i2 & 4) != 0) {
                i = pairSession.expiresInSec;
            }
            return pairSession.copy(str, str2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getSessionToken() {
            return this.sessionToken;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getActivateUrl() {
            return this.activateUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getExpiresInSec() {
            return this.expiresInSec;
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.PairSession copy(java.lang.String sessionToken, java.lang.String activateUrl, int expiresInSec) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activateUrl, "activateUrl");
            return new com.shilapi.xcertplay.media.ExtensionStoreClient.PairSession(sessionToken, activateUrl, expiresInSec);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.PairSession)) {
                return false;
            }
            com.shilapi.xcertplay.media.ExtensionStoreClient.PairSession pairSession = (com.shilapi.xcertplay.media.ExtensionStoreClient.PairSession) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.sessionToken, pairSession.sessionToken) && kotlin.jvm.internal.Intrinsics.areEqual(this.activateUrl, pairSession.activateUrl) && this.expiresInSec == pairSession.expiresInSec;
        }

        public int hashCode() {
            return (((this.sessionToken.hashCode() * 31) + this.activateUrl.hashCode()) * 31) + java.lang.Integer.hashCode(this.expiresInSec);
        }

        public java.lang.String toString() {
            return "PairSession(sessionToken=" + this.sessionToken + ", activateUrl=" + this.activateUrl + ", expiresInSec=" + this.expiresInSec + ")";
        }

        public PairSession(java.lang.String str, java.lang.String str2, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "sessionToken");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "activateUrl");
            this.sessionToken = str;
            this.activateUrl = str2;
            this.expiresInSec = i;
        }

        public final java.lang.String getSessionToken() {
            return this.sessionToken;
        }

        public final java.lang.String fpFetchActivateUri() {
            return this.activateUrl;
        }

        public final int fpFetchExpiresInSec() {
            return this.expiresInSec;
        }
    }

    /* JADX INFO: compiled from: ExtensionStoreClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$Result;", "T", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Ok", "Err", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$Result$Err;", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$Result$Ok;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Result<T> {
        public /* synthetic */ Result(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ExtensionStoreClient.kt */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$Result$Ok;", "T", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$Result;", "value", "<init>", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/shilapi/xcertplay/media/ExtensionStoreClient$Result$Ok;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Ok<T> extends com.shilapi.xcertplay.media.ExtensionStoreClient.Result<T> {
            private final T value;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok copy$default(com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok ok, java.lang.Object obj, int i, java.lang.Object obj2) {
                if ((i & 1) != 0) {
                    obj = ok.value;
                }
                return ok.copy(obj);
            }

            public final T component1() {
                return this.value;
            }

            public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok<T> copy(T value) {
                return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok<>(value);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) && kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) other).value);
            }

            public int hashCode() {
                T t = this.value;
                if (t == null) {
                    return 0;
                }
                return t.hashCode();
            }

            public java.lang.String toString() {
                return "Ok(value=" + this.value + ")";
            }

            public Ok(T t) {
                super(null);
                this.value = t;
            }

            public final T getValue() {
                return this.value;
            }
        }

        private Result() {
        }

        /* JADX INFO: compiled from: ExtensionStoreClient.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$Result$Err;", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Err extends com.shilapi.xcertplay.media.ExtensionStoreClient.Result {
            private final java.lang.String message;

            public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err copy$default(com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err err, java.lang.String str, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = err.message;
                }
                return err.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getMessage() {
                return this.message;
            }

            public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err copy(java.lang.String message) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err(message);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) && kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public java.lang.String toString() {
                return "Err(message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Err(java.lang.String str) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
            }

            public final java.lang.String getMessage() {
                return this.message;
            }
        }
    }

    public final void fpAssignCatalogOverrideForTest(kotlin.jvm.functions.Function0<? extends com.shilapi.xcertplay.media.ExtensionStoreClient.Result<? extends java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension>>> function0) {
        catalogOverrideForTest = function0;
    }

    public final kotlin.jvm.functions.Function0<com.shilapi.xcertplay.media.ExtensionStoreClient.Result<java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension>>> fpFetchCatalogOverrideForTest() {
        return catalogOverrideForTest;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0065  */
    public final java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource> sources(android.content.Context context, java.lang.String builtInLabel) {
        java.lang.Object obj;
        java.lang.String string;
        java.lang.Object obj2;
        java.lang.Object obj3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(builtInLabel, "builtInLabel");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        android.content.SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(PREFS, 0);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = arrayList;
        arrayList2.add(new com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource(BUILTIN_SOURCE_ID, builtInLabel, DEFAULT_BASE_URL, true));
        java.lang.String string2 = sharedPreferences.getString(KEY_SOURCES_JSON, null);
        java.lang.String str = string2;
        java.lang.String str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        char c = '/';
        if (str != null && !kotlin.text.StringsKt.isBlank(str)) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = this;
                org.json.JSONArray jSONArray = new org.json.JSONArray(string2);
                int length = jSONArray.length();
                int i = 0;
                while (i < length) {
                    org.json.JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        java.lang.String strOptString = jSONObjectOptJSONObject.optString("id");
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        java.lang.String string3 = kotlin.text.StringsKt.trim(strOptString).toString();
                        java.lang.String strOptString2 = jSONObjectOptJSONObject.optString("label");
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        java.lang.String string4 = kotlin.text.StringsKt.trim(strOptString2).toString();
                        java.lang.String strOptString3 = jSONObjectOptJSONObject.optString("url");
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        java.lang.String strTrimEnd = kotlin.text.StringsKt.trimEnd(kotlin.text.StringsKt.trim(strOptString3).toString(), new char[]{c});
                        if (string3.length() > 0 && !kotlin.jvm.internal.Intrinsics.areEqual(string3, BUILTIN_SOURCE_ID) && kotlin.text.StringsKt.startsWith(strTrimEnd, "https://", true)) {
                            java.lang.String str3 = string4;
                            if (str3.length() == 0) {
                                try {
                                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                    obj3 = kotlin.Result.constructor-impl(new java.net.URI(strTrimEnd).getHost());
                                } catch (java.lang.Throwable th) {
                                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                                    obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                }
                                if (kotlin.Result.isFailure-impl(obj3)) {
                                    obj3 = null;
                                }
                                java.lang.String str4 = (java.lang.String) obj3;
                                if (str4 == null) {
                                    str4 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                }
                                java.lang.String str5 = str4;
                                if (str5.length() == 0) {
                                    str5 = strTrimEnd;
                                }
                                str3 = str5;
                            }
                            arrayList.add(new com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource(string3, str3, strTrimEnd, false));
                        }
                    }
                    i++;
                    c = c;
                }
                obj2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            kotlin.Result.box-impl(obj2);
        } else {
            java.lang.String string5 = sharedPreferences.getString(KEY_BASE_URL, null);
            java.lang.String strTrimEnd2 = (string5 == null || (string = kotlin.text.StringsKt.trim(string5).toString()) == null) ? null : kotlin.text.StringsKt.trimEnd(string, new char[]{'/'});
            java.lang.String str6 = strTrimEnd2;
            if (str6 != null && str6.length() != 0 && kotlin.text.StringsKt.startsWith(strTrimEnd2, "https://", true) && !kotlin.text.StringsKt.equals(strTrimEnd2, DEFAULT_BASE_URL, true)) {
                try {
                    kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient2 = this;
                    obj = kotlin.Result.constructor-impl(new java.net.URI(strTrimEnd2).getHost());
                } catch (java.lang.Throwable th3) {
                    kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                }
                java.lang.String str7 = (java.lang.String) (kotlin.Result.isFailure-impl(obj) ? null : obj);
                if (str7 != null) {
                    str2 = str7;
                }
                java.lang.String str8 = str2;
                if (str8.length() == 0) {
                    str8 = strTrimEnd2;
                }
                arrayList2.add(new com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource("custom_legacy", str8, strTrimEnd2, false));
            }
        }
        return arrayList;
    }

    public final com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource fpLiveOrigin(android.content.Context context, java.lang.String str) {
        java.lang.Object next;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "builtInLabel");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource> listSources = sources(context, str);
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        java.lang.String str2 = BUILTIN_SOURCE_ID;
        java.lang.String string = sharedPreferences.getString(KEY_ACTIVE_SOURCE_ID, BUILTIN_SOURCE_ID);
        if (string != null) {
            str2 = string;
        }
        java.util.Iterator<T> it = listSources.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource) next).getId(), str2));
        com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource extensionSource = (com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource) next;
        return extensionSource == null ? (com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource) kotlin.collections.CollectionsKt.first(listSources) : extensionSource;
    }

    public final void selectSource(android.content.Context context, java.lang.String sourceId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        android.content.SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFS, 0).edit();
        java.lang.String str = sourceId;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = BUILTIN_SOURCE_ID;
        }
        editorEdit.putString(KEY_ACTIVE_SOURCE_ID, str).apply();
    }

    public final com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource addSource(android.content.Context context, java.lang.String label, java.lang.String url, boolean setAsDefault) throws org.json.JSONException {
        java.lang.Object obj;
        com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource extensionSource;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        java.lang.String strTrimEnd = kotlin.text.StringsKt.trimEnd(kotlin.text.StringsKt.trim(url).toString(), new char[]{'/'});
        if (!kotlin.text.StringsKt.startsWith(strTrimEnd, "https://", true)) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = this;
            obj = kotlin.Result.constructor-impl(new java.net.URI(strTrimEnd).getHost());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str = (java.lang.String) obj;
        if (str != null) {
            if (kotlin.text.StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                java.lang.String string = kotlin.text.StringsKt.trim(label).toString();
                if (string.length() != 0) {
                    str = string;
                }
                java.lang.String str2 = str;
                android.content.Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource> listSources = sources(context, BUILTIN_SOURCE_ID);
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (java.lang.Object obj2 : listSources) {
                    if (!((com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource) obj2).fpFetchBuiltIn()) {
                        arrayList.add(obj2);
                    }
                }
                java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource> mutableList = kotlin.collections.CollectionsKt.toMutableList(arrayList);
                java.util.Iterator<com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource> it = mutableList.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (kotlin.text.StringsKt.equals(it.next().getUrl(), strTrimEnd, true)) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    extensionSource = com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource.copy$default(mutableList.get(i), null, str2, strTrimEnd, false, 9, null);
                    mutableList.set(i, extensionSource);
                } else {
                    extensionSource = new com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource("src_" + java.lang.System.currentTimeMillis() + "_" + mutableList.size(), str2, strTrimEnd, false);
                    mutableList.add(extensionSource);
                }
                fpStoreCustomSources(context, mutableList);
                if (setAsDefault) {
                    selectSource(context, extensionSource.getId());
                }
                return extensionSource;
            }
        }
        return null;
    }

    public final void fpDropCustomOrigin(android.content.Context context, java.lang.String str) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "sourceId");
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, BUILTIN_SOURCE_ID)) {
            return;
        }
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource> listSources = sources(context, BUILTIN_SOURCE_ID);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : listSources) {
            com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource extensionSource = (com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource) obj;
            if (!extensionSource.fpFetchBuiltIn() && !kotlin.jvm.internal.Intrinsics.areEqual(extensionSource.getId(), str)) {
                arrayList.add(obj);
            }
        }
        fpStoreCustomSources(context, arrayList);
        if (kotlin.jvm.internal.Intrinsics.areEqual(context.getSharedPreferences(PREFS, 0).getString(KEY_ACTIVE_SOURCE_ID, BUILTIN_SOURCE_ID), str)) {
            selectSource(context, BUILTIN_SOURCE_ID);
        }
    }

    private final void fpStoreCustomSources(android.content.Context context, java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource> list) throws org.json.JSONException {
        org.json.JSONArray jSONArray = new org.json.JSONArray();
        for (com.shilapi.xcertplay.media.ExtensionStoreClient.ExtensionSource extensionSource : list) {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("id", extensionSource.getId());
            jSONObject.put("label", extensionSource.getLabel());
            jSONObject.put("url", extensionSource.getUrl());
            jSONArray.put(jSONObject);
        }
        context.getSharedPreferences(PREFS, 0).edit().putString(KEY_SOURCES_JSON, jSONArray.toString()).remove(KEY_BASE_URL).apply();
    }

    public final java.lang.String baseUrl(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return fpLiveOrigin(context, BUILTIN_SOURCE_ID).getUrl();
    }

    public final void fpAssignBaseUri(android.content.Context context, java.lang.String str) throws org.json.JSONException {
        java.lang.String string;
        java.lang.String strTrimEnd;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String str2 = null;
        if (str != null && (string = kotlin.text.StringsKt.trim(str).toString()) != null && (strTrimEnd = kotlin.text.StringsKt.trimEnd(string, new char[]{'/'})) != null && kotlin.text.StringsKt.startsWith(strTrimEnd, "https://", true)) {
            str2 = strTrimEnd;
        }
        if (str2 == null || kotlin.text.StringsKt.equals(str2, DEFAULT_BASE_URL, true)) {
            selectSource(context, BUILTIN_SOURCE_ID);
        } else {
            addSource(context, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, str2, true);
        }
    }

    public final synchronized void fpPatchPreviews(java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension> list, boolean z) {
        java.lang.String string;
        com.zcplay.plugin.sdk.CloudExtensionPreviewEntry cloudExtensionPreviewEntry;
        java.lang.StringBuilder sb;
        java.lang.StringBuilder sb2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "out");
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension storeExtension : list) {
            com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension storeExtensionFpOpLocalized = storeExtension.fpOpLocalized(z);
            com.zcplay.plugin.sdk.PluginSettingsAnchor pluginSettingsAnchorFromCatalogWire = com.zcplay.plugin.sdk.PluginSettingsAnchor.Companion.fromCatalogWire(storeExtensionFpOpLocalized.fpFetchPrefsAnchor());
            if (pluginSettingsAnchorFromCatalogWire == null) {
                cloudExtensionPreviewEntry = null;
            } else {
                if (storeExtension.fpFetchLicensed() || storeExtension.fpFetchBillingProfile() == com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode.FREE || com.shilapi.xcertplay.media.TrialAccess.INSTANCE.fpVerifySelf(storeExtension.getId()) || !storeExtension.fpFetchCompatible() || !storeExtension.fpFetchZkmodAvailable() || !storeExtension.fpFetchTrial().getAvailable() || com.shilapi.xcertplay.media.TrialAccess.INSTANCE.fpOpManaged(storeExtension.getId()) || (storeExtension.fpFetchTrial().fpFetchCampaign() && storeExtension.fpFetchTrial().fpFetchUntil() > 0 && storeExtension.fpFetchTrial().fpFetchUntil() <= jCurrentTimeMillis)) {
                    string = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                } else if (storeExtension.fpFetchTrial().fpFetchCampaign()) {
                    string = z ? "限时免费体验" : "Limited-time trial";
                } else {
                    int minutes = storeExtension.fpFetchTrial().getMinutes();
                    if (1 <= minutes && minutes < 60) {
                        if (z) {
                            int minutes2 = storeExtension.fpFetchTrial().getMinutes();
                            sb2 = new java.lang.StringBuilder();
                            sb2.append("可免费试用 ");
                            sb2.append(minutes2);
                            sb2.append(" 分钟");
                        } else {
                            int minutes3 = storeExtension.fpFetchTrial().getMinutes();
                            sb2 = new java.lang.StringBuilder();
                            sb2.append("Free ");
                            sb2.append(minutes3);
                            sb2.append("m trial");
                        }
                        string = sb2.toString();
                    } else if (storeExtension.fpFetchTrial().getMinutes() >= 60) {
                        java.lang.String strValueOf = storeExtension.fpFetchTrial().getMinutes() % 60 == 0 ? java.lang.String.valueOf(storeExtension.fpFetchTrial().getMinutes() / 60) : java.lang.String.valueOf(((double) storeExtension.fpFetchTrial().getMinutes()) / 60.0d);
                        if (z) {
                            sb = new java.lang.StringBuilder();
                            sb.append("可免费试用 ");
                            sb.append(strValueOf);
                            sb.append(" 小时");
                        } else {
                            sb = new java.lang.StringBuilder();
                            sb.append("Free ");
                            sb.append(strValueOf);
                            sb.append("h trial");
                        }
                        string = sb.toString();
                    } else {
                        string = z ? "可免费试用" : "Free trial";
                    }
                }
                cloudExtensionPreviewEntry = new com.zcplay.plugin.sdk.CloudExtensionPreviewEntry(storeExtensionFpOpLocalized.getId(), storeExtensionFpOpLocalized.getName(), storeExtensionFpOpLocalized.getSummary(), (!storeExtensionFpOpLocalized.fpFetchDiscountLive() || kotlin.text.StringsKt.isBlank(storeExtensionFpOpLocalized.fpFetchDiscountPriceCaption())) ? storeExtensionFpOpLocalized.getPriceLabel() : storeExtensionFpOpLocalized.fpFetchDiscountPriceCaption(), pluginSettingsAnchorFromCatalogWire, string);
            }
            if (cloudExtensionPreviewEntry != null) {
                arrayList.add(cloudExtensionPreviewEntry);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (kotlin.jvm.internal.Intrinsics.areEqual(lastPreviews, arrayList2)) {
            return;
        }
        lastPreviews = arrayList2;
        com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.updateCloudPreviews(arrayList2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension>> fpGrabCatalog(android.content.Context context) throws kotlin.NoWhenBranchMatchedException, java.security.NoSuchAlgorithmException, java.io.UnsupportedEncodingException {
        java.lang.String str;
        java.lang.String str2;
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err err;
        java.lang.String str3;
        com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode billingMode;
        com.shilapi.xcertplay.media.TrialOffer trialOffer;
        java.lang.String str4 = "recovery_ticket";
        java.lang.String str5 = "optString(...)";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.functions.Function0<? extends com.shilapi.xcertplay.media.ExtensionStoreClient.Result<? extends java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension>>> function0 = catalogOverrideForTest;
        if (function0 != null) {
            return (com.shilapi.xcertplay.media.ExtensionStoreClient.Result) function0.invoke();
        }
        android.content.Context applicationContext = context.getApplicationContext();
        android.content.Context context2 = applicationContext == null ? context : applicationContext;
        com.shilapi.xcertplay.media.ExtensionOutcomes.flush$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, context2, null, 2, null);
        java.lang.String strFpPublicNodeUid = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context2);
        java.lang.String strFpOpHardwareHint = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpOpHardwareHint(context2);
        java.lang.String strFpDeployUid = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(context2);
        java.lang.String strFpActiveProcessAbi = com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE.fpActiveProcessAbi();
        java.lang.String strFpNodeModelCaption = fpNodeModelCaption();
        java.lang.String strFpClientRevCaption = fpClientRevCaption(context2);
        java.lang.String strBaseUrl = baseUrl(context2);
        if (com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(new java.net.URI(strBaseUrl + "/api/v1/"))) {
            java.lang.String strEnc = enc(com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.cpu());
            java.lang.String strEnc2 = enc(android.os.Build.VERSION.RELEASE + " (API " + android.os.Build.VERSION.SDK_INT + ")");
            java.lang.String strScope$shared = com.shilapi.xcertplay.media.TrialAccess.INSTANCE.scope$shared(context2);
            java.lang.String str6 = android.os.Build.DISPLAY;
            if (str6 == null) {
                str6 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            java.lang.String strEnc3 = enc(str6);
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            str2 = "&cpu_model=" + strEnc + "&android_version=" + strEnc2 + "&trials=1&delivery=2&trial_scope=" + strScope$shared + "&system_build=" + strEnc3 + "&vehicle_model=" + enc(com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpCarModel(context2));
        } else {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            str2 = str;
        }
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result resultRequestJson$shared = requestJson$shared("GET", strBaseUrl + "/api/v1/catalog?device_id=" + enc(strFpPublicNodeUid) + "&hw_hint=" + enc(strFpOpHardwareHint) + "&install_id=" + enc(strFpDeployUid) + "&abi=" + enc(strFpActiveProcessAbi) + "&device_model=" + enc(strFpNodeModelCaption) + "&app_version=" + enc(strFpClientRevCaption) + str2, null);
        if (resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) {
            return resultRequestJson$shared;
        }
        if (!(resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok)) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = this;
            org.json.JSONArray jSONArrayOptJSONArray = ((org.json.JSONObject) ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) resultRequestJson$shared).getValue()).optJSONArray(com.shilapi.xcertplay.update.UpdateNotices.EXTENSIONS);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new org.json.JSONArray();
            }
            org.json.JSONArray jSONArray = jSONArrayOptJSONArray;
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            java.util.ArrayList arrayList = new java.util.ArrayList(jSONArray.length());
            int length = jSONArray.length();
            int i = 0;
            int i2 = 0;
            com.shilapi.xcertplay.media.ExtensionStoreClient.Result result = resultRequestJson$shared;
            while (i2 < length) {
                org.json.JSONObject jSONObject = jSONArray.getJSONObject(i2);
                if (str2.length() > 0) {
                    try {
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        com.shilapi.xcertplay.media.HubDeviceProof hubDeviceProof = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(jSONObject);
                        hubDeviceProof.fpMemoDrop(context2, jSONObject);
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (java.lang.Throwable th) {
                        kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    }
                }
                if (str2.length() > 0) {
                    str3 = str4;
                    if (jSONObject.has(str3)) {
                        linkedHashMap.put(jSONObject.getString("id"), jSONObject.getString(str3));
                    }
                } else {
                    str3 = str4;
                }
                org.json.JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("abis");
                if (jSONArrayOptJSONArray2 == null) {
                    jSONArrayOptJSONArray2 = new org.json.JSONArray();
                }
                java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(i, jSONArrayOptJSONArray2.length());
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                kotlin.collections.IntIterator it = iterableUntil.iterator();
                while (it.hasNext()) {
                    java.lang.String str7 = str2;
                    java.lang.String strOptString = jSONArrayOptJSONArray2.optString(it.nextInt());
                    if (kotlin.text.StringsKt.isBlank(strOptString)) {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        arrayList2.add(strOptString);
                    }
                    str2 = str7;
                }
                java.lang.String str8 = str2;
                java.util.ArrayList arrayList3 = arrayList2;
                java.lang.String strOptString2 = jSONObject.optString("billing_mode");
                java.lang.String str9 = str5;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString2, str9);
                java.lang.String upperCase = strOptString2.toUpperCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (kotlin.jvm.internal.Intrinsics.areEqual(upperCase, "PAID_LIFETIME")) {
                    billingMode = com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode.PAID_LIFETIME;
                } else {
                    billingMode = kotlin.jvm.internal.Intrinsics.areEqual(upperCase, "PAID_SUBSCRIPTION") ? com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode.PAID_SUBSCRIPTION : com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode.FREE;
                }
                com.shilapi.xcertplay.media.ExtensionStoreClient.BillingMode billingMode2 = billingMode;
                java.util.ArrayList arrayList4 = arrayList;
                if (str8.length() > 0) {
                    com.shilapi.xcertplay.media.TrialAccess trialAccess = com.shilapi.xcertplay.media.TrialAccess.INSTANCE;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(jSONObject);
                    trialOffer = trialAccess.fpScanOffer(context2, jSONObject);
                } else {
                    trialOffer = new com.shilapi.xcertplay.media.TrialOffer(null, 0, 0L, false, false, null, null, null, false, 511, null);
                }
                java.lang.String strOptString3 = jSONObject.optString("id");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, str9);
                java.lang.String strOptString4 = jSONObject.optString("name");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString4, str9);
                java.lang.String strOptString5 = jSONObject.optString("summary");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString5, str9);
                com.shilapi.xcertplay.media.ExtensionStoreClient.Result result2 = result;
                java.lang.String strOptString6 = jSONObject.optString("description");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString6, str9);
                java.lang.String str10 = str3;
                java.lang.String strOptString7 = jSONObject.optString("version", "1.0.0");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString7, str9);
                java.lang.String strOptString8 = jSONObject.optString("price_label");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString8, str9);
                int iOptInt = jSONObject.optInt("duration_days", 0);
                java.lang.String strOptString9 = jSONObject.optString("purchase_url");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString9, str9);
                java.lang.String strOptString10 = jSONObject.optString("purchase_qr_url");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString10, str9);
                java.lang.String strOptString11 = jSONObject.optString("purchase_guide");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString11, str9);
                boolean zOptBoolean = jSONObject.optBoolean("has_package", false);
                java.lang.String strOptString12 = jSONObject.optString("package_sha256");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString12, str9);
                int i3 = length;
                long jOptLong = jSONObject.optLong("package_bytes", 0L);
                boolean zOptBoolean2 = jSONObject.optBoolean("licensed", false);
                long jOptLong2 = jSONObject.optLong("expires_at_ms", 0L);
                java.lang.String strOptString13 = jSONObject.optString("original_price_label");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString13, str9);
                java.lang.String strOptString14 = jSONObject.optString("discount_price_label");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString14, str9);
                java.lang.String strOptString15 = jSONObject.optString("discount_badge");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString15, str9);
                long jOptLong3 = jSONObject.optLong("discount_ends_at_ms", 0L);
                boolean zOptBoolean3 = jSONObject.optBoolean("discount_active", false);
                com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicyFromWire = com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy.INSTANCE.fromWire(jSONObject.optString("activation_policy"));
                java.lang.String str11 = str;
                java.lang.String strOptString16 = jSONObject.optString("settings_anchor", str11);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString16, str9);
                java.lang.String string = kotlin.text.StringsKt.trim(strOptString16).toString();
                boolean zOptBoolean4 = jSONObject.optBoolean("zkmod_available", false);
                java.lang.String strOptString17 = jSONObject.optString("zkmod_version", str11);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString17, str9);
                java.lang.String string2 = kotlin.text.StringsKt.trim(strOptString17).toString();
                int iOptInt2 = jSONObject.optInt("zkmod_version_code", 0);
                java.lang.String strOptString18 = jSONObject.optString("zkmod_sha256", str11);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString18, str9);
                java.lang.String string3 = kotlin.text.StringsKt.trim(strOptString18).toString();
                java.lang.String strOptString19 = jSONObject.optString("min_app_version", str11);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString19, str9);
                java.lang.String string4 = kotlin.text.StringsKt.trim(strOptString19).toString();
                boolean zOptBoolean5 = jSONObject.optBoolean("compatible", true);
                java.lang.String strOptString20 = jSONObject.optString("compat_message", str11);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString20, str9);
                com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension storeExtension = new com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension(strOptString3, strOptString4, strOptString5, strOptString6, strOptString7, billingMode2, strOptString8, iOptInt, strOptString9, strOptString10, strOptString11, zOptBoolean, strOptString12, jOptLong, arrayList3, zOptBoolean2, jOptLong2, strOptString13, strOptString14, strOptString15, jOptLong3, zOptBoolean3, activationPolicyFromWire, string, zOptBoolean4, string2, iOptInt2, string3, string4, zOptBoolean5, kotlin.text.StringsKt.trim(strOptString20).toString(), trialOffer);
                kotlin.jvm.internal.Intrinsics.checkNotNull(jSONObject);
                arrayList4.add(storeExtension.withTranslations$shared(jSONObject));
                i2++;
                str = str11;
                result = result2;
                str4 = str10;
                length = i3;
                i = 0;
                str5 = str9;
                str2 = str8;
            }
            com.shilapi.xcertplay.media.ExtensionStoreClient.Result result3 = result;
            fpPatchPreviews(arrayList, fpOpChineseCatalog(context));
            if (com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(new java.net.URI(strBaseUrl + "/api/v1/"))) {
                fpStoreTrialStrip(context2, strBaseUrl, com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig.INSTANCE.fromJson(((org.json.JSONObject) ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) result3).getValue()).optJSONObject("trial_banner")));
                fpMemoPurchases(context2, linkedHashMap, true);
            } else {
                fpStoreTrialStrip(context2, strBaseUrl, new com.shilapi.xcertplay.media.ExtensionStoreClient.TrialBannerConfig(null, null, null, null, null, null, null, null, 255, null));
            }
            err = kotlin.Result.constructor-impl(new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok(arrayList));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            err = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        java.lang.Throwable th3 = kotlin.Result.exceptionOrNull-impl(err);
        if (th3 != null) {
            java.lang.String message = th3.getMessage();
            if (message == null) {
                message = "parse-error";
            }
            err = new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err(message);
        }
        return (com.shilapi.xcertplay.media.ExtensionStoreClient.Result) err;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket> fpOpActivateWithCode(android.content.Context context, java.lang.String str, java.lang.String str2) throws org.json.JSONException, kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extensionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "code");
        android.content.Context applicationContext = context.getApplicationContext();
        android.content.Context context2 = applicationContext == null ? context : applicationContext;
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("extension_id", str);
        jSONObject.put("code", kotlin.text.StringsKt.trim(str2).toString());
        jSONObject.put("device_id", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context2));
        jSONObject.put("hardware_hint", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpOpHardwareHint(context2));
        jSONObject.put("install_id", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(context2));
        com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = INSTANCE;
        jSONObject.put("device_model", extensionStoreClient.fpNodeModelCaption());
        jSONObject.put("app_version", extensionStoreClient.fpClientRevCaption(context2));
        jSONObject.put("abi", com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE.fpActiveProcessAbi());
        jSONObject.put("format", "zkmod");
        java.lang.String strBaseUrl = baseUrl(context2);
        boolean zFpOpOfficial = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(new java.net.URI(strBaseUrl + "/api/v1/"));
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result resultRequestJson$shared = requestJson$shared("POST", strBaseUrl + "/api/v1/activate", jSONObject);
        if (resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) {
            return resultRequestJson$shared;
        }
        if (resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) {
            return parseTicket$default(this, context2, (org.json.JSONObject) ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) resultRequestJson$shared).getValue(), zFpOpOfficial, null, 8, null);
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: compiled from: ExtensionStoreClient.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionStoreClient$RestoredSubscriptions;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "tickets", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$DownloadTicket;", "moreRecoverable", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/util/List;Z)V", "getTickets", "()Ljava/util/List;", "getMoreRecoverable", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RestoredSubscriptions {
        private final boolean moreRecoverable;
        private final java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket> tickets;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions copy$default(com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions restoredSubscriptions, java.util.List list, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                list = restoredSubscriptions.tickets;
            }
            if ((i & 2) != 0) {
                z = restoredSubscriptions.moreRecoverable;
            }
            return restoredSubscriptions.copy(list, z);
        }

        public final java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket> component1() {
            return this.tickets;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getMoreRecoverable() {
            return this.moreRecoverable;
        }

        public final com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions copy(java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket> tickets, boolean moreRecoverable) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tickets, "tickets");
            return new com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions(tickets, moreRecoverable);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions)) {
                return false;
            }
            com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions restoredSubscriptions = (com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.tickets, restoredSubscriptions.tickets) && this.moreRecoverable == restoredSubscriptions.moreRecoverable;
        }

        public int hashCode() {
            return (this.tickets.hashCode() * 31) + java.lang.Boolean.hashCode(this.moreRecoverable);
        }

        public java.lang.String toString() {
            return "RestoredSubscriptions(tickets=" + this.tickets + ", moreRecoverable=" + this.moreRecoverable + ")";
        }

        public RestoredSubscriptions(java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket> list, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "tickets");
            this.tickets = list;
            this.moreRecoverable = z;
        }

        public final boolean fpFetchMoreRecoverable() {
            return this.moreRecoverable;
        }

        public final java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket> fpFetchTickets() {
            return this.tickets;
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.Result restoreSubscriptions$default(com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient, android.content.Context context, java.lang.String str, android.net.Uri uri, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            uri = null;
        }
        return extensionStoreClient.fpRecoverSubscriptions(context, str, uri);
    }

    public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions> fpRecoverSubscriptions(android.content.Context context, java.lang.String str, android.net.Uri uri) throws org.json.JSONException {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.util.Map mapEmptyMap;
        java.util.Map mapRecover$shared$default;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.Context applicationContext = context.getApplicationContext();
        final android.content.Context context2 = applicationContext == null ? context : applicationContext;
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("device_id", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context2));
        jSONObject.put("hardware_hint", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpOpHardwareHint(context2));
        jSONObject.put("install_id", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(context2));
        com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = INSTANCE;
        jSONObject.put("device_model", extensionStoreClient.fpNodeModelCaption());
        jSONObject.put("app_version", extensionStoreClient.fpClientRevCaption(context2));
        jSONObject.put("abi", com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE.fpActiveProcessAbi());
        jSONObject.put("format", "zkmod");
        java.lang.String str2 = str;
        if (str2 != null && !kotlin.text.StringsKt.isBlank(str2)) {
            jSONObject.put("code", kotlin.text.StringsKt.trim(str2).toString());
        }
        java.lang.String strBaseUrl = baseUrl(context2);
        final boolean zFpOpOfficial = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(new java.net.URI(strBaseUrl + "/api/v1/"));
        if (zFpOpOfficial) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient2 = this;
                obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.media.SubscriptionRecovery.INSTANCE.available$shared(context2));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.util.Map mapEmptyMap2 = kotlin.collections.MapsKt.emptyMap();
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = mapEmptyMap2;
            }
            java.util.Map map = (java.util.Map) obj;
            if (uri == null) {
                mapEmptyMap = kotlin.collections.MapsKt.emptyMap();
            } else {
                try {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient3 = this;
                    obj2 = kotlin.Result.constructor-impl(com.shilapi.xcertplay.media.SubscriptionRecovery.INSTANCE.fpScanDocument(context2, uri));
                } catch (java.lang.Throwable th2) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                }
                if (kotlin.Result.exceptionOrNull-impl(obj2) != null) {
                    return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err("无法读取本机恢复文件");
                }
                mapEmptyMap = (java.util.Map) obj2;
            }
            if ((str2 == null || kotlin.text.StringsKt.isBlank(str2)) && uri == null) {
                mapRecover$shared$default = com.shilapi.xcertplay.media.RecoveryVault.recover$shared$default(com.shilapi.xcertplay.media.RecoveryVault.INSTANCE, context2, jSONObject, true, null, 8, null);
            } else {
                mapRecover$shared$default = kotlin.collections.MapsKt.emptyMap();
            }
            java.util.Map mapPlus = kotlin.collections.MapsKt.plus(kotlin.collections.MapsKt.plus(map, mapRecover$shared$default), mapEmptyMap);
            if (!mapPlus.isEmpty()) {
                jSONObject.put("recovery_tickets", new org.json.JSONObject(mapPlus));
            }
        }
        final java.lang.String str3 = strBaseUrl + "/api/v1/restore";
        final java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result<com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions> resultRestoreAll$shared = restoreAll$shared(jSONObject, zFpOpOfficial && uri == null && (str2 == null || kotlin.text.StringsKt.isBlank(str2)), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.ExtensionStoreClient$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj3) {
                return com.shilapi.xcertplay.media.ExtensionStoreClient.restoreSubscriptions$lambda$35(str3, (org.json.JSONObject) obj3);
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.ExtensionStoreClient$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.media.ExtensionStoreClient.restoreSubscriptions$lambda$36(context2);
            }
        }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.ExtensionStoreClient$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj3) {
                return com.shilapi.xcertplay.media.ExtensionStoreClient.restoreSubscriptions$lambda$37(context2, zFpOpOfficial, linkedHashMap, (org.json.JSONObject) obj3);
            }
        });
        if (zFpOpOfficial && (resultRestoreAll$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok)) {
            rememberPurchases$default(this, context2, linkedHashMap, false, 4, null);
        }
        return resultRestoreAll$shared;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.media.ExtensionStoreClient.Result restoreSubscriptions$lambda$35(java.lang.String str, org.json.JSONObject jSONObject) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return INSTANCE.requestJson$shared("POST", str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String restoreSubscriptions$lambda$36(android.content.Context context) {
        return com.shilapi.xcertplay.media.VehicleLink.INSTANCE.verify$shared(context, com.shilapi.xcertplay.network.WifiScanPauseMain.RESTORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.media.ExtensionStoreClient.Result restoreSubscriptions$lambda$37(android.content.Context context, boolean z, java.util.Map map, org.json.JSONObject jSONObject) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return INSTANCE.fpDecodeTicket(context, jSONObject, z, map);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions> restoreAll$shared(org.json.JSONObject payload, boolean automatic, kotlin.jvm.functions.Function1<? super org.json.JSONObject, ? extends com.shilapi.xcertplay.media.ExtensionStoreClient.Result<? extends org.json.JSONObject>> request, kotlin.jvm.functions.Function0<java.lang.String> vehicleIntent, kotlin.jvm.functions.Function1<? super org.json.JSONObject, ? extends com.shilapi.xcertplay.media.ExtensionStoreClient.Result<com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket>> parse) {
        java.lang.Object obj;
        org.json.JSONObject jSONObject;
        org.json.JSONObject jSONObject2;
        java.lang.Object obj2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(vehicleIntent, "vehicleIntent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parse, "parse");
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result<com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions> result = (com.shilapi.xcertplay.media.ExtensionStoreClient.Result) request.invoke(payload);
        if (result instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) {
            return result;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(result, "null cannot be cast to non-null type com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok<org.json.JSONObject>");
        org.json.JSONObject jSONObject3 = (org.json.JSONObject) ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) result).getValue();
        if (automatic) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = this;
                java.lang.String str = (java.lang.String) vehicleIntent.invoke();
                if (kotlin.text.StringsKt.isBlank(str)) {
                    jSONObject2 = null;
                } else {
                    org.json.JSONObject jSONObject4 = new org.json.JSONObject(payload.toString());
                    jSONObject4.remove("legacy_claim");
                    jSONObject4.remove("recovery_tickets");
                    jSONObject4.put("vehicle_review", 2);
                    jSONObject4.put("vehicle_intent", str);
                    java.lang.Object objInvoke = request.invoke(jSONObject4);
                    com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok ok = objInvoke instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok ? (com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) objInvoke : null;
                    if (ok == null || (jSONObject2 = (org.json.JSONObject) ok.getValue()) == null || jSONObject2.optJSONArray("tickets") == null) {
                        jSONObject2 = null;
                    }
                }
                obj = kotlin.Result.constructor-impl(jSONObject2);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            jSONObject = (org.json.JSONObject) obj;
        } else {
            jSONObject = null;
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        java.util.Iterator it = kotlin.collections.CollectionsKt.listOfNotNull(new org.json.JSONObject[]{jSONObject3, jSONObject}).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            org.json.JSONArray jSONArrayOptJSONArray = ((org.json.JSONObject) it.next()).optJSONArray("tickets");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                boolean z3 = z2;
                for (int i = 0; i < length; i++) {
                    org.json.JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    java.lang.String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("extension_id") : null;
                    if (strOptString == null) {
                        strOptString = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                    }
                    if (jSONObjectOptJSONObject == null || kotlin.text.StringsKt.isBlank(strOptString)) {
                        z3 = true;
                    } else {
                        try {
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient2 = this;
                            obj2 = kotlin.Result.constructor-impl((com.shilapi.xcertplay.media.ExtensionStoreClient.Result) parse.invoke(jSONObjectOptJSONObject));
                        } catch (java.lang.Throwable th2) {
                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                        }
                        if (kotlin.Result.isFailure-impl(obj2)) {
                            obj2 = null;
                        }
                        com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok ok2 = obj2 instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok ? (com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) obj2 : null;
                        com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket downloadTicket = ok2 != null ? (com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket) ok2.getValue() : null;
                        if (downloadTicket == null || !kotlin.jvm.internal.Intrinsics.areEqual(downloadTicket.getExtensionId(), strOptString)) {
                            linkedHashSet.add(strOptString);
                        } else {
                            linkedHashMap.put(strOptString, downloadTicket);
                        }
                    }
                }
                z2 = z3;
            }
        }
        if (jSONObject != null) {
            jSONObject3 = jSONObject;
        }
        boolean zOptBoolean = jSONObject3.optBoolean("more_recoverable");
        java.util.Collection collectionValues = linkedHashMap.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.List list = kotlin.collections.CollectionsKt.toList(collectionValues);
        if (z2 || zOptBoolean) {
            z = true;
            break;
        }
        java.util.LinkedHashSet linkedHashSet2 = linkedHashSet;
        if (!(linkedHashSet2 instanceof java.util.Collection) || !linkedHashSet2.isEmpty()) {
            java.util.Iterator it2 = linkedHashSet2.iterator();
            while (it2.hasNext()) {
                if (!linkedHashMap.containsKey((java.lang.String) it2.next())) {
                    z = true;
                    break;
                }
            }
        }
        return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok(new com.shilapi.xcertplay.media.ExtensionStoreClient.RestoredSubscriptions(list, z));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket> fpReqPullTicket(android.content.Context context, java.lang.String str) throws org.json.JSONException, kotlin.NoWhenBranchMatchedException {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extensionId");
        android.content.Context applicationContext = context.getApplicationContext();
        android.content.Context context2 = applicationContext == null ? context : applicationContext;
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("extension_id", str);
        jSONObject.put("device_id", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context2));
        jSONObject.put("hardware_hint", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpOpHardwareHint(context2));
        jSONObject.put("install_id", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(context2));
        com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = INSTANCE;
        jSONObject.put("device_model", extensionStoreClient.fpNodeModelCaption());
        jSONObject.put("app_version", extensionStoreClient.fpClientRevCaption(context2));
        jSONObject.put("abi", com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE.fpActiveProcessAbi());
        jSONObject.put("format", "zkmod");
        java.lang.String strBaseUrl = baseUrl(context2);
        boolean zFpOpOfficial = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(new java.net.URI(strBaseUrl + "/api/v1/"));
        boolean z = zFpOpOfficial && com.shilapi.xcertplay.media.TrialAccess.INSTANCE.fpVerifySelf(str);
        if (z) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient2 = this;
                java.io.InputStream inputStreamOpen = context2.getAssets().open("bootstrap/extensions/self-updates.json");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                java.io.Reader inputStreamReader = new java.io.InputStreamReader(inputStreamOpen, kotlin.text.Charsets.UTF_8);
                java.io.BufferedReader bufferedReader = inputStreamReader instanceof java.io.BufferedReader ? (java.io.BufferedReader) inputStreamReader : new java.io.BufferedReader(inputStreamReader, com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES);
                try {
                    java.lang.String text = kotlin.io.TextStreamsKt.readText(bufferedReader);
                    kotlin.io.CloseableKt.closeFinally(bufferedReader, (java.lang.Throwable) null);
                    obj = kotlin.Result.constructor-impl(text);
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        kotlin.io.CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (java.lang.Throwable th3) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
            }
            java.lang.String str2 = (java.lang.String) (kotlin.Result.isFailure-impl(obj) ? null : obj);
            if (str2 == null) {
                return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err("Self update certificate missing");
            }
            jSONObject.put("proof", str2);
        }
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result resultRequestJson$shared = requestJson$shared("POST", strBaseUrl + "/api/v1/" + (z ? "trials/self" : "download-ticket"), jSONObject);
        if (resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) {
            return resultRequestJson$shared;
        }
        if (resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) {
            return parseTicket$default(this, context2, (org.json.JSONObject) ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) resultRequestJson$shared).getValue(), zFpOpOfficial, null, 8, null);
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<com.shilapi.xcertplay.media.ExtensionStoreClient.PairSession> fpSpawnPairSess(android.content.Context context, java.lang.String str) throws org.json.JSONException, kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extensionId");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("extension_id", str);
        jSONObject.put("device_id", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context));
        jSONObject.put("hardware_hint", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpOpHardwareHint(context));
        jSONObject.put("install_id", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(context));
        com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = INSTANCE;
        jSONObject.put("device_model", extensionStoreClient.fpNodeModelCaption());
        jSONObject.put("app_version", extensionStoreClient.fpClientRevCaption(context));
        jSONObject.put("abi", com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE.fpActiveProcessAbi());
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result resultRequestJson$shared = requestJson$shared("POST", baseUrl(context) + "/api/v1/pair/create", jSONObject);
        if (resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) {
            return resultRequestJson$shared;
        }
        if (!(resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok)) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok ok = (com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) resultRequestJson$shared;
        java.lang.String strOptString = ((org.json.JSONObject) ok.getValue()).optString("session_token");
        java.lang.String strOptString2 = ((org.json.JSONObject) ok.getValue()).optString("activate_url");
        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
        if (!kotlin.text.StringsKt.isBlank(strOptString)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString2);
            if (!kotlin.text.StringsKt.isBlank(strOptString2)) {
                return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok(new com.shilapi.xcertplay.media.ExtensionStoreClient.PairSession(strOptString, strOptString2, ((org.json.JSONObject) ok.getValue()).optInt("expires_in_sec", 900)));
            }
        }
        return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err("invalid-pair-session");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<kotlin.Pair<java.lang.String, com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket>> fpSamplePairSess(android.content.Context context, java.lang.String str) throws kotlin.NoWhenBranchMatchedException, java.io.UnsupportedEncodingException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "sessionToken");
        android.content.Context applicationContext = context.getApplicationContext();
        android.content.Context context2 = applicationContext == null ? context : applicationContext;
        java.lang.String strFpPublicNodeUid = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context2);
        java.lang.String strFpDeployUid = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(context2);
        java.lang.String strBaseUrl = baseUrl(context2);
        boolean zFpOpOfficial = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(new java.net.URI(strBaseUrl + "/api/v1/"));
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result<org.json.JSONObject> resultRequestJson$shared = requestJson$shared("GET", strBaseUrl + "/api/v1/pair/status?session=" + enc(str) + "&device_id=" + enc(strFpPublicNodeUid) + "&install_id=" + enc(strFpDeployUid) + "&format=zkmod", null);
        if (resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) {
            return resultRequestJson$shared;
        }
        if (!(resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok)) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok ok = (com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) resultRequestJson$shared;
        java.lang.String strOptString = ((org.json.JSONObject) ok.getValue()).optString("status", "pending");
        if (kotlin.jvm.internal.Intrinsics.areEqual(strOptString, "activated")) {
            com.shilapi.xcertplay.media.ExtensionStoreClient.Result<kotlin.Pair<java.lang.String, com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket>> ticket$default = parseTicket$default(this, context2, (org.json.JSONObject) ok.getValue(), zFpOpOfficial, null, 8, null);
            if (ticket$default instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) {
                return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok(kotlin.TuplesKt.to(strOptString, ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) ticket$default).getValue()));
            }
            if (ticket$default instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) {
                return ticket$default;
            }
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok(kotlin.TuplesKt.to(strOptString, (java.lang.Object) null));
    }

    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> fpRescueRegistration() {
        return com.shilapi.xcertplay.media.RecoveryVault.INSTANCE.getStatus();
    }

    static /* synthetic */ void rememberPurchases$default(com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient, android.content.Context context, java.util.Map map, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        extensionStoreClient.fpMemoPurchases(context, map, z);
    }

    private final void fpMemoPurchases(android.content.Context context, java.util.Map<java.lang.String, java.lang.String> map, boolean z) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = this;
            com.shilapi.xcertplay.media.RecoveryVault.INSTANCE.enqueue(context, map, z);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (map.isEmpty()) {
            return;
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient2 = this;
            com.shilapi.xcertplay.media.SubscriptionRecovery.INSTANCE.remember$shared(context, map);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (z) {
            return;
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient3 = this;
            com.shilapi.xcertplay.media.VehicleIdentifierStats.INSTANCE.enrollAfterPurchase$shared(context);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.Result parseTicket$default(com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient, android.content.Context context, org.json.JSONObject jSONObject, boolean z, java.util.Map map, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            map = null;
        }
        return extensionStoreClient.fpDecodeTicket(context, jSONObject, z, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.content.Context] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket> fpDecodeTicket(android.content.Context context, org.json.JSONObject jSONObject, boolean z, java.util.Map<java.lang.String, java.lang.String> map) {
        ?? FpOpOfficial;
        java.lang.Object obj;
        ?? r3;
        ?? r4;
        java.lang.String strOptString = jSONObject.optString("download_url");
        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err("missing-download-url");
        }
        if (z) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = this;
                java.net.URI uri = new java.net.URI(strOptString);
                FpOpOfficial = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(uri);
                try {
                    if (FpOpOfficial != 0) {
                        java.lang.String rawPath = uri.getRawPath();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(rawPath, "getRawPath(...)");
                        if (kotlin.text.StringsKt.startsWith$default(rawPath, "/api/v1/download/", false, 2, (java.lang.Object) null)) {
                            android.content.Context context2 = context;
                            com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpAcceptTicket(context2, jSONObject);
                            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            r3 = context2;
                            r4 = r3;
                            if (kotlin.Result.isFailure-impl(obj)) {
                                return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err("扩展授权校验失败，请重新获取授权");
                            }
                        }
                    }
                    throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                } catch (java.lang.Throwable th) {
                    th = th;
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    r3 = FpOpOfficial;
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
                FpOpOfficial = context;
            }
        } else {
            r4 = context;
        }
        if (z && jSONObject.has("recovery_ticket")) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient2 = this;
                java.lang.String string = jSONObject.getString("extension_id");
                java.lang.String string2 = jSONObject.getString("recovery_ticket");
                if (map == null) {
                    rememberPurchases$default(this, r4, kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to(string, string2)), false, 4, null);
                } else {
                    map.put(string, string2);
                }
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th3) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
            }
        }
        java.lang.String strOptString2 = jSONObject.optString("extension_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        java.lang.String strOptString3 = jSONObject.optString("version", "1.0.0");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        java.lang.String strOptString4 = jSONObject.optString("sha256");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        long jOptLong = jSONObject.optLong("bytes", 0L);
        long jOptLong2 = jSONObject.optLong("expires_at_ms", 0L);
        com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy activationPolicyFromWire = com.shilapi.xcertplay.media.ExtensionStoreClient.ActivationPolicy.INSTANCE.fromWire(jSONObject.optString("activation_policy"));
        java.lang.String strOptString5 = jSONObject.optString("bound_app_version");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        java.lang.String string3 = kotlin.text.StringsKt.trim(strOptString5).toString();
        java.lang.String strOptString6 = jSONObject.optString("package_format", "zkext");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        java.lang.String string4 = kotlin.text.StringsKt.trim(strOptString6).toString();
        java.lang.String strOptString7 = jSONObject.optString("transport_seed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        return new com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok(new com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket(strOptString2, strOptString3, strOptString4, jOptLong, jOptLong2, strOptString, activationPolicyFromWire, string3, string4, kotlin.text.StringsKt.trim(strOptString7).toString()));
    }

    public final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<org.json.JSONObject> requestJson$shared(java.lang.String method, java.lang.String url, org.json.JSONObject body) {
        byte[] bytes;
        java.lang.String string;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        java.net.URI uri = new java.net.URI(url);
        if (body == null || (string = body.toString()) == null) {
            bytes = null;
        } else {
            bytes = string.getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        }
        byte[] bArr = bytes;
        boolean zFpOpOfficial = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(uri);
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result<org.json.JSONObject> resultExchange$default = exchange$default(this, method, uri, bArr, zFpOpOfficial, null, 16, null);
        return (zFpOpOfficial && (resultExchange$default instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) && kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) resultExchange$default).getMessage(), "challenge_expired")) ? exchange$default(this, method, uri, bArr, true, null, 16, null) : resultExchange$default;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ com.shilapi.xcertplay.media.ExtensionStoreClient.Result exchange$default(com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient, java.lang.String str, java.net.URI uri, byte[] bArr, boolean z, kotlin.jvm.functions.Function2 function2, int i, java.lang.Object obj) {
        if ((i & 16) != 0) {
            function2 = null;
        }
        return extensionStoreClient.fpOpExchange(str, uri, bArr, z, function2);
    }

    private final java.lang.String fpNodeModelCaption() {
        java.lang.String str = android.os.Build.MANUFACTURER;
        java.lang.String str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        if (str == null) {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String string = kotlin.text.StringsKt.trim(str).toString();
        java.lang.String str3 = android.os.Build.MODEL;
        if (str3 != null) {
            str2 = str3;
        }
        java.lang.String string2 = kotlin.text.StringsKt.trim(str2).toString();
        if (string.length() == 0 || kotlin.text.StringsKt.startsWith(string2, string, true)) {
            return string2;
        }
        return kotlin.text.StringsKt.trim(string + " " + string2).toString();
    }

    private final java.lang.String fpClientRevCaption(android.content.Context context) {
        return com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpActiveClientRev(context);
    }

    private final java.lang.String enc(java.lang.String value) throws java.io.UnsupportedEncodingException {
        java.lang.String strEncode = java.net.URLEncoder.encode(value, "UTF-8");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }
}
