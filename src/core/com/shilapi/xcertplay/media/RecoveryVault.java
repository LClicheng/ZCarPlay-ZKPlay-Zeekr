package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: RecoveryVault.kt */
@kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÀ\u0002\u0018\u00002\u00020\u0001:\u00018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020#H\u0002J+\u0010&\u001a\u00020'2\u0006\u0010%\u001a\u00020#2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020'0)H\u0000¢\u0006\u0002\b*J)\u0010+\u001a\u00020!2\u0006\u0010%\u001a\u00020#2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aH\u0000¢\u0006\u0002\b-J*\u0010.\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\u0006\u00100\u001a\u00020'JA\u00101\u001a\u00020!2\u0006\u0010%\u001a\u00020#2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120)H\u0000¢\u0006\u0002\b3JK\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\u0006\u0010%\u001a\u00020#2\u0006\u00105\u001a\u00020\u00122\b\b\u0002\u00106\u001a\u00020'2\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120)H\u0000¢\u0006\u0002\b7R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R:\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00152\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/shilapi/xcertplay/media/RecoveryVault;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "purpose", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "flags", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "refreshMs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "token", "Lkotlin/text/Regex;", "extension", "worker", "Ljava/util/concurrent/ThreadPoolExecutor;", "hash", "text", "post", "Lorg/json/JSONObject;", "body", "value", "Lkotlin/Pair;", "status", "getStatus", "()Lkotlin/Pair;", "observed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "startup", "Ljava/util/concurrent/atomic/AtomicBoolean;", "delays", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "synced", "onAppOpened", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "syncTag", "app", "syncOnStart", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fetch", "Lkotlin/Function1;", "syncOnStart$shared", "confirmCatalog", "tickets", "confirmCatalog$shared", "enqueue", "received", "catalog", "register", "send", "register$shared", "recover", "payload", "allowLegacy", "recover$shared", "Session", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecoveryVault {
    private static final int flags = 11;
    private static final java.lang.String purpose = "zcplay-vault-v1";
    private static final long refreshMs = 604800000;
    private static volatile kotlin.Pair<java.lang.Integer, java.lang.Integer> status = null;
    private static final java.lang.String synced = "catalogRegistered";
    public static final com.shilapi.xcertplay.media.RecoveryVault INSTANCE = new com.shilapi.xcertplay.media.RecoveryVault();
    private static final kotlin.text.Regex token = new kotlin.text.Regex("[a-f0-9]{64}");
    private static final kotlin.text.Regex extension = new kotlin.text.Regex("[a-z0-9][a-z0-9._-]{1,62}");
    private static final java.util.concurrent.ThreadPoolExecutor worker = new java.util.concurrent.ThreadPoolExecutor(0, 1, 30, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue(), new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.media.RecoveryVault$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.ThreadFactory
        public final java.lang.Thread newThread(java.lang.Runnable runnable) {
            return com.shilapi.xcertplay.media.RecoveryVault.worker$lambda$1(runnable);
        }
    });
    private static java.util.Map<java.lang.String, java.lang.String> observed = kotlin.collections.MapsKt.emptyMap();
    private static final java.util.concurrent.atomic.AtomicBoolean startup = new java.util.concurrent.atomic.AtomicBoolean();
    private static final long[] delays = {3, 15, 60, 300, 900, 3600};

    /* JADX INFO: Access modifiers changed from: private */
    public final org.json.JSONObject post(org.json.JSONObject body) {
        return null;
    }

    public final void enqueue(android.content.Context context, java.util.Map<java.lang.String, java.lang.String> received, boolean catalog) {
    }

    public final void fpOnClientOpened(android.content.Context context) {
    }

    public final void register$shared(android.content.Context app, java.util.Map<java.lang.String, java.lang.String> received, kotlin.jvm.functions.Function1<? super org.json.JSONObject, ? extends org.json.JSONObject> send) {
    }

    public final boolean syncOnStart$shared(android.content.Context app, kotlin.jvm.functions.Function1<? super android.content.Context, java.lang.Boolean> fetch) {
        return false;
    }

    private RecoveryVault() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread worker$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "zcplay-recovery-register");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String hash(java.lang.String text) throws java.security.NoSuchAlgorithmException {
        com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE;
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
        byte[] bytes = text.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return extensionDeviceBinding.bytesToHex$shared(bArrDigest);
    }

    /* JADX INFO: compiled from: RecoveryVault.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\f2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003J(\u0010\u0011\u001a\n \r*\u0004\u0018\u00010\u00120\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u0016\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/media/RecoveryVault$Session;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "device", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "identity", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "key", "Ljavax/crypto/spec/SecretKeySpec;", "locator", "hint", "request", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "action", "version", "install", "cipher", "Ljavax/crypto/Cipher;", "mode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "iv", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ext", "seal", "proof", "open", "encoded", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Session {
        private final java.lang.String device;
        private final java.lang.String hint;
        private final javax.crypto.spec.SecretKeySpec key;
        private final java.lang.String locator;

        public Session(java.lang.String str, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "device");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "identity");
            this.device = str;
            java.util.List listSplit$default = kotlin.text.StringsKt.split$default(str2, new char[]{'|'}, false, 0, 6, (java.lang.Object) null);
            this.hint = kotlin.text.StringsKt.take(com.shilapi.xcertplay.media.RecoveryVault.INSTANCE.hash("zcplay-hw-hint-v1|" + kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.listOf(listSplit$default.get(1)), listSplit$default.subList(3, 8)), "|", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null)), 32);
            char[] charArray = com.shilapi.xcertplay.media.RecoveryVault.INSTANCE.hash(str2).toCharArray();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            byte[] bytes = ("zcplay-vault-v1|" + str).getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            javax.crypto.spec.PBEKeySpec pBEKeySpec = new javax.crypto.spec.PBEKeySpec(charArray, bytes, 100000, com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK);
            try {
                byte[] encoded = javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(pBEKeySpec).getEncoded();
                pBEKeySpec.clearPassword();
                try {
                    this.key = new javax.crypto.spec.SecretKeySpec(_init_$derive(encoded, "encryption"), "AES");
                    com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE;
                    byte[] bArr_init_$derive = _init_$derive(encoded, "lookup");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArr_init_$derive, "_init_$derive(...)");
                    this.locator = extensionDeviceBinding.bytesToHex$shared(bArr_init_$derive);
                } finally {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(encoded);
                    kotlin.collections.ArraysKt.fill$default(encoded, (byte) 0, 0, 0, 6, (java.lang.Object) null);
                }
            } catch (java.lang.Throwable th) {
                pBEKeySpec.clearPassword();
                throw th;
            }
        }

        private static final byte[] _init_$derive(byte[] bArr, java.lang.String str) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
            javax.crypto.Mac mac = javax.crypto.Mac.getInstance("HmacSHA256");
            mac.init(new javax.crypto.spec.SecretKeySpec(bArr, "HmacSHA256"));
            byte[] bytes = ("zcplay-vault-v1|" + str).getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return mac.doFinal(bytes);
        }

        public final org.json.JSONObject request(java.lang.String action, java.lang.String version, java.lang.String install) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(install, "install");
            return new org.json.JSONObject().put("action", action).put("device_id", this.device).put("hardware_hint", this.hint).put("app_version", version).put("install_id", install).put("locator", this.locator);
        }

        private final javax.crypto.Cipher cipher(int mode, byte[] iv, java.lang.String ext) throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(mode, this.key, new javax.crypto.spec.GCMParameterSpec(128, iv));
            byte[] bytes = ("zcplay-vault-v1|" + this.device + "|" + ext).getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            cipher.updateAAD(bytes);
            return cipher;
        }

        public final org.json.JSONObject seal(java.lang.String ext, java.lang.String proof) throws javax.crypto.BadPaddingException, org.json.JSONException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ext, "ext");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proof, "proof");
            byte[] bArr = new byte[12];
            new java.security.SecureRandom().nextBytes(bArr);
            javax.crypto.Cipher cipher = cipher(1, bArr, ext);
            byte[] bytes = proof.getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            org.json.JSONObject jSONObjectPut = new org.json.JSONObject().put("box", android.util.Base64.encodeToString(kotlin.collections.ArraysKt.plus(bArr, bArrDoFinal), 11)).put("tag", com.shilapi.xcertplay.media.RecoveryVault.INSTANCE.hash(proof));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }

        public final java.lang.String open(java.lang.String ext, java.lang.String encoded) {
            java.lang.Object obj;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ext, "ext");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(encoded, "encoded");
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.RecoveryVault.Session session = this;
                if (!com.shilapi.xcertplay.media.RecoveryVault.extension.matches(ext) || encoded.length() != 123) {
                    throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                }
                byte[] bArrDecode = android.util.Base64.decode(encoded, 11);
                if (bArrDecode.length != 92) {
                    throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(bArrDecode);
                byte[] bArrCopyOf = java.util.Arrays.copyOf(bArrDecode, 12);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                byte[] bArrDoFinal = cipher(2, bArrCopyOf, ext).doFinal(bArrDecode, 12, bArrDecode.length - 12);
                kotlin.jvm.internal.Intrinsics.checkNotNull(bArrDoFinal);
                java.lang.String str = new java.lang.String(bArrDoFinal, kotlin.text.Charsets.US_ASCII);
                if (!com.shilapi.xcertplay.media.RecoveryVault.token.matches(str)) {
                    str = null;
                }
                obj = kotlin.Result.constructor-impl(str);
                return (java.lang.String) (kotlin.Result.isFailure-impl(obj) ? null : obj);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }

    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> getStatus() {
        return status;
    }

    private static final void onAppOpened$schedule(final android.os.Handler handler, final android.content.Context context, final int i) {
        handler.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.RecoveryVault$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.media.RecoveryVault.onAppOpened$schedule$lambda$5(i, context, handler);
            }
        }, delays[i] * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAppOpened$schedule$lambda$5(final int i, final android.content.Context context, final android.os.Handler handler) {
        worker.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.RecoveryVault$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.media.RecoveryVault.onAppOpened$schedule$lambda$5$lambda$4(i, context, handler);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAppOpened$schedule$lambda$5$lambda$4(int i, android.content.Context context, android.os.Handler handler) {
        java.lang.Object obj;
        com.shilapi.xcertplay.media.RecoveryVault recoveryVault = INSTANCE;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(syncOnStart$shared$default(recoveryVault, context, null, 2, null)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (((java.lang.Boolean) obj).booleanValue()) {
            startup.set(false);
        } else {
            onAppOpened$schedule(handler, context, kotlin.ranges.RangesKt.coerceAtMost(i + 1, kotlin.collections.ArraysKt.getLastIndex(delays)));
        }
    }

    private final java.lang.String fpReconcileTag(android.content.Context context) {
        return com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpActiveClientRev(context) + "|" + com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean syncOnStart$shared$default(com.shilapi.xcertplay.media.RecoveryVault recoveryVault, android.content.Context context, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.RecoveryVault$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.RecoveryVault.syncOnStart$lambda$7((android.content.Context) obj2));
                }
            };
        }
        return recoveryVault.syncOnStart$shared(context, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean syncOnStart$lambda$7(android.content.Context context) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, com.shilapi.xcertplay.AppLocale.ITALIAN);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            java.lang.Object systemService = context.getSystemService("connectivity");
            kotlin.jvm.internal.Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(((android.net.ConnectivityManager) systemService).getActiveNetwork() != null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = true;
        }
        return ((java.lang.Boolean) obj).booleanValue() && (com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE.fpGrabCatalog(context) instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok);
    }

    public final void confirmCatalog$shared(android.content.Context app, java.util.Map<java.lang.String, java.lang.String> tickets) {
        long jCurrentTimeMillis;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tickets, "tickets");
        boolean z = false;
        android.content.SharedPreferences sharedPreferences = app.getSharedPreferences("zcplay_vault_v1", 0);
        java.lang.String strFpDeployUid = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(app);
        if (!tickets.isEmpty()) {
            java.util.Iterator<java.util.Map.Entry<java.lang.String, java.lang.String>> it = tickets.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                java.util.Map.Entry<java.lang.String, java.lang.String> next = it.next();
                java.lang.String key = next.getKey();
                java.lang.String value = next.getValue();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(sharedPreferences.getString(key, null), INSTANCE.hash(strFpDeployUid + "|" + value))) {
                    break;
                }
                jCurrentTimeMillis = java.lang.System.currentTimeMillis() - sharedPreferences.getLong("time:" + key, 0L);
                if (0 > jCurrentTimeMillis) {
                    break;
                }
            } while (jCurrentTimeMillis < 604800000);
        } else {
            z = true;
            break;
        }
        sharedPreferences.edit().putString(synced, z ? fpReconcileTag(app) : null).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enqueue$lambda$14(boolean z, java.util.Map map, android.content.Context context) {
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pair;
        if (z) {
            observed = kotlin.collections.MapsKt.emptyMap();
        }
        if (map.isEmpty()) {
            com.shilapi.xcertplay.media.RecoveryVault recoveryVault = INSTANCE;
            status = null;
            if (z) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    recoveryVault.confirmCatalog$shared(context, map);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    return;
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    return;
                }
            }
            return;
        }
        com.shilapi.xcertplay.media.RecoveryVault recoveryVault2 = INSTANCE;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            java.lang.String strFpDeployUid = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(context);
            java.util.Map<java.lang.String, java.lang.String> map2 = observed;
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.collections.MapsKt.mapCapacity(map.size()));
            for (java.lang.Object obj : map.entrySet()) {
                linkedHashMap.put(((java.util.Map.Entry) obj).getKey(), recoveryVault2.hash(strFpDeployUid + "|" + ((java.util.Map.Entry) obj).getValue()));
            }
            observed = kotlin.collections.MapsKt.plus(map2, linkedHashMap);
            android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("zcplay_vault_v1", 0);
            enqueue$lambda$14$lambda$13$update(recoveryVault2, sharedPreferences);
            register$shared$default(recoveryVault2, context, map, null, 4, null);
            enqueue$lambda$14$lambda$13$update(recoveryVault2, sharedPreferences);
            if (z || ((pair = status) != null && ((java.lang.Number) pair.getFirst()).intValue() != ((java.lang.Number) pair.getSecond()).intValue())) {
                recoveryVault2.confirmCatalog$shared(context, observed);
            }
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
    }

    private static final void enqueue$lambda$14$lambda$13$update(com.shilapi.xcertplay.media.RecoveryVault recoveryVault, android.content.SharedPreferences sharedPreferences) {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        java.util.Map<java.lang.String, java.lang.String> map = observed;
        int i = 0;
        if (!map.isEmpty()) {
            for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
                java.lang.String key = entry.getKey();
                if (kotlin.jvm.internal.Intrinsics.areEqual(sharedPreferences.getString(key, null), entry.getValue())) {
                    long j = jCurrentTimeMillis - sharedPreferences.getLong("time:" + key, 0L);
                    if (0 <= j && j < 604800000) {
                        i++;
                    }
                }
            }
        }
        status = kotlin.TuplesKt.to(java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(observed.size()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void register$shared$default(com.shilapi.xcertplay.media.RecoveryVault recoveryVault, android.content.Context context, java.util.Map map, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            function1 = new com.shilapi.xcertplay.media.RecoveryVault$register$1(recoveryVault);
        }
        recoveryVault.register$shared(context, map, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ java.util.Map recover$shared$default(com.shilapi.xcertplay.media.RecoveryVault recoveryVault, android.content.Context context, org.json.JSONObject jSONObject, boolean z, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            function1 = new com.shilapi.xcertplay.media.RecoveryVault$recover$1(recoveryVault);
        }
        return recoveryVault.recover$shared(context, jSONObject, z, function1);
    }

    public final java.util.Map<java.lang.String, java.lang.String> recover$shared(android.content.Context app, org.json.JSONObject payload, boolean allowLegacy, kotlin.jvm.functions.Function1<? super org.json.JSONObject, ? extends org.json.JSONObject> send) {
        java.lang.Object obj;
        org.json.JSONObject jSONObjectOptJSONObject;
        int length;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(send, "send");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.RecoveryVault recoveryVault = this;
            if (android.os.Build.VERSION.SDK_INT < 26) {
                return kotlin.collections.MapsKt.emptyMap();
            }
            java.lang.String string = payload.getString("device_id");
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE;
            kotlin.jvm.internal.Intrinsics.checkNotNull(string);
            java.lang.String strRecoveryIdentity$shared = extensionDeviceBinding.recoveryIdentity$shared(app, string);
            if (strRecoveryIdentity$shared == null) {
                return kotlin.collections.MapsKt.emptyMap();
            }
            com.shilapi.xcertplay.media.RecoveryVault.Session session = new com.shilapi.xcertplay.media.RecoveryVault.Session(string, strRecoveryIdentity$shared);
            java.lang.String string2 = payload.getString("app_version");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            java.lang.String string3 = payload.getString("install_id");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            org.json.JSONObject jSONObjectRequest = session.request("read", string2, string3);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(jSONObjectRequest.getString("hardware_hint"), payload.getString("hardware_hint"))) {
                return kotlin.collections.MapsKt.emptyMap();
            }
            if (allowLegacy) {
                jSONObjectRequest.put("legacy", 1);
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(jSONObjectRequest);
            org.json.JSONObject jSONObject = (org.json.JSONObject) send.invoke(jSONObjectRequest);
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("boxes")) != null) {
                org.json.JSONObject jSONObjectOptJSONObject2 = allowLegacy ? jSONObject.optJSONObject("legacy_offers") : null;
                if (jSONObjectOptJSONObject2 != null && 1 <= (length = jSONObjectOptJSONObject2.length()) && length < 65) {
                    org.json.JSONObject jSONObject2 = new org.json.JSONObject();
                    java.util.Iterator<java.lang.String> itKeys = jSONObjectOptJSONObject2.keys();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        java.lang.String next = itKeys.next();
                        org.json.JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                        if (jSONObjectOptJSONObject3 != null) {
                            java.lang.String strOptString = jSONObjectOptJSONObject3.optString("proof");
                            java.lang.String strOptString2 = jSONObjectOptJSONObject3.optString("permit");
                            if (!jSONObjectOptJSONObject.has(next)) {
                                kotlin.text.Regex regex = extension;
                                kotlin.jvm.internal.Intrinsics.checkNotNull(next);
                                org.json.JSONObject jSONObject3 = jSONObjectOptJSONObject2;
                                if (regex.matches(next)) {
                                    kotlin.text.Regex regex2 = token;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
                                    if (regex2.matches(strOptString)) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString2);
                                        if (regex2.matches(strOptString2)) {
                                            jSONObject2.put(next, session.seal(next, strOptString).put("permit", strOptString2).put("until", jSONObjectOptJSONObject3.optLong("until")));
                                        }
                                    }
                                }
                                jSONObjectOptJSONObject2 = jSONObject3;
                            }
                        }
                    }
                    if (jSONObject2.length() > 0) {
                        payload.put("legacy_claim", new org.json.JSONObject().put("locator", jSONObjectRequest.getString("locator")).put("items", jSONObject2));
                    }
                }
                if (jSONObjectOptJSONObject.length() > 512) {
                    throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                }
                java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                java.util.Iterator<java.lang.String> itKeys2 = jSONObjectOptJSONObject.keys();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    java.lang.String next2 = itKeys2.next();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(next2);
                    java.lang.String strOptString3 = jSONObjectOptJSONObject.optString(next2);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    java.lang.String strOpen = session.open(next2, strOptString3);
                    if (strOpen != null) {
                        linkedHashMap.put(next2, strOpen);
                    }
                }
                obj = kotlin.Result.constructor-impl(kotlin.collections.MapsKt.toMap(linkedHashMap));
                java.util.Map mapEmptyMap = kotlin.collections.MapsKt.emptyMap();
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = mapEmptyMap;
                }
                return (java.util.Map) obj;
            }
            return kotlin.collections.MapsKt.emptyMap();
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }
}
