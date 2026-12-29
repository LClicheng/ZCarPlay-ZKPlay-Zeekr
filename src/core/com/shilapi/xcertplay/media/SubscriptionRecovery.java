package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: SubscriptionRecovery.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u00015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0017H\u0002J$\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cJ\"\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fJ\n\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002J+\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0002\b$J\u001a\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\u000e\u0010&\u001a\u00020'2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010(\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u001a\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010\u0010\u001a\u00020\u0011J\u001c\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b/J)\u00100\u001a\u0002012\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0017H\u0000¢\u0006\u0002\b3J\u0016\u00104\u001a\u0002012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/shilapi/xcertplay/media/SubscriptionRecovery;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fileName", "folder", "limit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "extensionId", "Lkotlin/text/Regex;", "token", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "app", "Landroid/content/Context;", "key", "Ljavax/crypto/spec/SecretKeySpec;", "encode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "grants", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "decode", "bytes", "readDocument", "uri", "Landroid/net/Uri;", "readFile", "file", "Ljava/io/File;", "downloadFolder", "backupName", "savedDownloads", "directory", "savedDownloads$shared", "saveDownload", "hasExportableGrants", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "exportToHeadUnitStorage", "savePublicBackup", "scanLocalRecoveryFiles", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/media/SubscriptionRecovery$RecoveryCandidate;", "privateGrants", "available", "available$shared", "remember", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "received", "remember$shared", "exportDocument", "RecoveryCandidate", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SubscriptionRecovery {
    public static final java.lang.String fileName = "ZCarPlay-recovery.zkr";
    private static final java.lang.String folder = "Download/ZCarPlay/";
    private static final int limit = 65536;
    private static final java.lang.String name = "ZCarPlay-recovery";
    public static final com.shilapi.xcertplay.media.SubscriptionRecovery INSTANCE = new com.shilapi.xcertplay.media.SubscriptionRecovery();
    private static final kotlin.text.Regex extensionId = new kotlin.text.Regex("[a-z0-9][a-z0-9._-]{1,62}");
    private static final kotlin.text.Regex token = new kotlin.text.Regex("[0-9a-f]{64}");
    private static final kotlin.text.Regex backupName = new kotlin.text.Regex("[A-Za-z]+-recovery(?: ?\\([0-9]+\\))?\\.zkr", kotlin.text.RegexOption.IGNORE_CASE);

    private SubscriptionRecovery() {
    }

    private final android.content.SharedPreferences prefs(android.content.Context app) {
        return app.getSharedPreferences("zcplay_recovery_v1", 0);
    }

    /* JADX INFO: compiled from: SubscriptionRecovery.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/media/SubscriptionRecovery$RecoveryCandidate;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "displayName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "locationHint", "uri", "Landroid/net/Uri;", "lastModifiedMs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;J)V", "getDisplayName", "()Ljava/lang/String;", "getLocationHint", "getUri", "()Landroid/net/Uri;", "getLastModifiedMs", "()J", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RecoveryCandidate {
        private final java.lang.String displayName;
        private final long lastModifiedMs;
        private final java.lang.String locationHint;
        private final android.net.Uri uri;

        public static /* synthetic */ com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate copy$default(com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate recoveryCandidate, java.lang.String str, java.lang.String str2, android.net.Uri uri, long j, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = recoveryCandidate.displayName;
            }
            if ((i & 2) != 0) {
                str2 = recoveryCandidate.locationHint;
            }
            if ((i & 4) != 0) {
                uri = recoveryCandidate.uri;
            }
            if ((i & 8) != 0) {
                j = recoveryCandidate.lastModifiedMs;
            }
            android.net.Uri uri2 = uri;
            return recoveryCandidate.copy(str, str2, uri2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getLocationHint() {
            return this.locationHint;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final android.net.Uri getUri() {
            return this.uri;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getLastModifiedMs() {
            return this.lastModifiedMs;
        }

        public final com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate copy(java.lang.String displayName, java.lang.String locationHint, android.net.Uri uri, long lastModifiedMs) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(displayName, "displayName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locationHint, "locationHint");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
            return new com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate(displayName, locationHint, uri, lastModifiedMs);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate)) {
                return false;
            }
            com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate recoveryCandidate = (com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.displayName, recoveryCandidate.displayName) && kotlin.jvm.internal.Intrinsics.areEqual(this.locationHint, recoveryCandidate.locationHint) && kotlin.jvm.internal.Intrinsics.areEqual(this.uri, recoveryCandidate.uri) && this.lastModifiedMs == recoveryCandidate.lastModifiedMs;
        }

        public int hashCode() {
            return (((((this.displayName.hashCode() * 31) + this.locationHint.hashCode()) * 31) + this.uri.hashCode()) * 31) + java.lang.Long.hashCode(this.lastModifiedMs);
        }

        public java.lang.String toString() {
            return "RecoveryCandidate(displayName=" + this.displayName + ", locationHint=" + this.locationHint + ", uri=" + this.uri + ", lastModifiedMs=" + this.lastModifiedMs + ")";
        }

        public RecoveryCandidate(java.lang.String str, java.lang.String str2, android.net.Uri uri, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "displayName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "locationHint");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
            this.displayName = str;
            this.locationHint = str2;
            this.uri = uri;
            this.lastModifiedMs = j;
        }

        public final java.lang.String getDisplayName() {
            return this.displayName;
        }

        public final java.lang.String fpFetchGeoHint() {
            return this.locationHint;
        }

        public final android.net.Uri getUri() {
            return this.uri;
        }

        public final long fpFetchFinalModifiedMs() {
            return this.lastModifiedMs;
        }
    }

    private final javax.crypto.spec.SecretKeySpec key(android.content.Context app) {
        if (android.os.Build.VERSION.SDK_INT < 26) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.lang.String string = android.provider.Settings.Secure.getString(app.getContentResolver(), "android_id");
        java.lang.String str = string;
        if (str != null && !kotlin.text.StringsKt.isBlank(str) && !kotlin.jvm.internal.Intrinsics.areEqual(string, "9774d56d682e549c")) {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) != '0') {
                    byte[] bytes = ("zcplay-recovery-file-v1|" + app.getPackageName() + "|" + string).getBytes(kotlin.text.Charsets.UTF_8);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    return new javax.crypto.spec.SecretKeySpec(java.security.MessageDigest.getInstance("SHA-256").digest(bytes), "AES");
                }
            }
        }
        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
    }

    private final byte[] encode(android.content.Context app, java.util.Map<java.lang.String, java.lang.String> grants) throws javax.crypto.BadPaddingException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, key(app));
        if (cipher.getIV().length != 12) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] iv = cipher.getIV();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(iv, "getIV(...)");
        byte[] bArrPlus = kotlin.collections.ArraysKt.plus(new byte[]{1}, iv);
        java.lang.String string = new org.json.JSONObject(grants).toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return kotlin.collections.ArraysKt.plus(bArrPlus, bArrDoFinal);
    }

    private final java.util.Map<java.lang.String, java.lang.String> decode(android.content.Context app, byte[] bytes) throws javax.crypto.BadPaddingException, org.json.JSONException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        int length = bytes.length;
        if (30 > length || length >= 65537 || bytes[0] != 1) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, key(app), new javax.crypto.spec.GCMParameterSpec(128, kotlin.collections.ArraysKt.copyOfRange(bytes, 1, 13)));
        byte[] bArrDoFinal = cipher.doFinal(bytes, 13, bytes.length - 13);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        org.json.JSONObject jSONObject = new org.json.JSONObject(new java.lang.String(bArrDoFinal, kotlin.text.Charsets.UTF_8));
        int length2 = jSONObject.length();
        if (1 > length2 || length2 >= 513) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.util.Iterator<java.lang.String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        kotlin.sequences.Sequence sequenceAsSequence = kotlin.sequences.SequencesKt.asSequence(itKeys);
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.lang.Object obj : sequenceAsSequence) {
            java.util.LinkedHashMap linkedHashMap2 = linkedHashMap;
            java.lang.String str = (java.lang.String) obj;
            if (!extensionId.matches(str)) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            java.lang.String string = jSONObject.getString(str);
            kotlin.text.Regex regex = token;
            kotlin.jvm.internal.Intrinsics.checkNotNull(string);
            if (!regex.matches(string)) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            linkedHashMap2.put(obj, string);
        }
        return linkedHashMap;
    }

    public final java.util.Map<java.lang.String, java.lang.String> fpScanDocument(android.content.Context context, android.net.Uri uri) throws java.io.FileNotFoundException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
        if (kotlin.jvm.internal.Intrinsics.areEqual(uri.getScheme(), "file")) {
            java.lang.String path = uri.getPath();
            if (path == null) {
                throw new java.lang.IllegalArgumentException("Required value was null.".toString());
            }
            return readFile(context, new java.io.File(path));
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(uri.getScheme(), "content")) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.io.InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            throw new java.lang.IllegalArgumentException("Required value was null.".toString());
        }
        java.io.InputStream inputStream = inputStreamOpenInputStream;
        try {
            java.io.InputStream inputStream2 = inputStream;
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            byte[] bArr = new byte[com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES];
            while (true) {
                int i = inputStream2.read(bArr);
                if (i >= 0) {
                    if (byteArrayOutputStream.size() + i > 65536) {
                        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    kotlin.io.CloseableKt.closeFinally(inputStream, (java.lang.Throwable) null);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
                    return decode(context, byteArray);
                }
            }
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    public final java.util.Map<java.lang.String, java.lang.String> readFile(android.content.Context app, java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
        if (file.isFile() && file.canRead()) {
            long length = file.length();
            if (30 <= length && length < 65537) {
                return decode(app, kotlin.io.FilesKt.readBytes(file));
            }
        }
        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000e  */
    private final java.io.File fpPullFolder() {
        java.lang.Object obj;
        java.io.File file;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.SubscriptionRecovery subscriptionRecovery = this;
            java.io.File externalStoragePublicDirectory = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS);
            if (externalStoragePublicDirectory == null) {
                file = null;
            } else {
                file = new java.io.File(externalStoragePublicDirectory, com.freeplay.analytics.AnalyticsConfig.APP_DISPLAY_NAME);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(file.getCanonicalFile().getParentFile(), externalStoragePublicDirectory.getCanonicalFile())) {
                    file = null;
                }
            }
            obj = kotlin.Result.constructor-impl(file);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return (java.io.File) (kotlin.Result.isFailure-impl(obj) ? null : obj);
    }

    public final java.util.Map<java.lang.String, java.lang.String> savedDownloads$shared(android.content.Context app, java.io.File directory) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        if (directory == null) {
            return kotlin.collections.MapsKt.emptyMap();
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.SubscriptionRecovery subscriptionRecovery = this;
            java.io.File canonicalFile = directory.getCanonicalFile();
            java.io.File[] fileArrListFiles = directory.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new java.io.File[0];
            }
            kotlin.sequences.Sequence sequenceFilter = kotlin.sequences.SequencesKt.filter(kotlin.collections.ArraysKt.asSequence(fileArrListFiles), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.SubscriptionRecovery$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.SubscriptionRecovery.savedDownloads$lambda$12$lambda$6((java.io.File) obj2));
                }
            });
            final java.util.Comparator comparator = new java.util.Comparator() { // from class: com.shilapi.xcertplay.media.SubscriptionRecovery$savedDownloads$lambda$12$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Long.valueOf(((java.io.File) t2).lastModified()), java.lang.Long.valueOf(((java.io.File) t).lastModified()));
                }
            };
            for (java.io.File file : kotlin.sequences.SequencesKt.take(kotlin.sequences.SequencesKt.sortedWith(sequenceFilter, new java.util.Comparator() { // from class: com.shilapi.xcertplay.media.SubscriptionRecovery$savedDownloads$lambda$12$$inlined$thenByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : kotlin.comparisons.ComparisonsKt.compareValues(((java.io.File) t2).getName(), ((java.io.File) t).getName());
                }
            }), 32)) {
                try {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(file.getCanonicalFile().getParentFile(), canonicalFile)) {
                        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(file);
                    obj = kotlin.Result.constructor-impl(readFile(app, file));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                java.util.Map map = (java.util.Map) obj;
                if (map != null) {
                    for (java.util.Map.Entry entry : map.entrySet()) {
                        java.lang.String str = (java.lang.String) entry.getKey();
                        java.lang.String str2 = (java.lang.String) entry.getValue();
                        if (!linkedHashMap.containsKey(str)) {
                            linkedHashMap.put(str, str2);
                        }
                    }
                }
            }
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean savedDownloads$lambda$12$lambda$6(java.io.File file) {
        kotlin.text.Regex regex = backupName;
        java.lang.String name2 = file.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        if (!regex.matches(name2) || !file.isFile() || !file.canRead()) {
            return false;
        }
        long length = file.length();
        return 30 <= length && length < 65537;
    }

    private final java.lang.String fpStorePull(android.content.Context context, byte[] bArr) {
        java.lang.Object obj;
        java.lang.String str;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.SubscriptionRecovery subscriptionRecovery = this;
            java.io.File fileFpPullFolder = fpPullFolder();
            if (fileFpPullFolder == null) {
                str = null;
            } else {
                if (!fileFpPullFolder.isDirectory() && !fileFpPullFolder.mkdirs()) {
                    throw new java.lang.IllegalStateException("Check failed.");
                }
                java.io.File file = new java.io.File(fileFpPullFolder, fileName);
                if (file.exists()) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(file.getCanonicalFile().getParentFile(), fileFpPullFolder.getCanonicalFile())) {
                        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                    }
                    readFile(context, file);
                }
                java.io.File fileCreateTempFile = java.io.File.createTempFile("zcarplay-recovery-", ".tmp", fileFpPullFolder);
                try {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(fileCreateTempFile);
                    java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileCreateTempFile);
                    try {
                        java.io.FileOutputStream fileOutputStream2 = fileOutputStream;
                        fileOutputStream2.write(bArr);
                        fileOutputStream2.getFD().sync();
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        kotlin.io.CloseableKt.closeFinally(fileOutputStream, (java.lang.Throwable) null);
                        if (android.os.Build.VERSION.SDK_INT >= 26) {
                            java.nio.file.Files.move(fileCreateTempFile.toPath(), file.toPath(), java.nio.file.StandardCopyOption.ATOMIC_MOVE, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                        } else if (!fileCreateTempFile.renameTo(file)) {
                            throw new java.lang.IllegalStateException("Check failed.");
                        }
                        fileCreateTempFile.delete();
                        str = "Download/ZCarPlay/ZCarPlay-recovery.zkr";
                    } catch (java.lang.Throwable th) {
                        try {
                            throw th;
                        } catch (java.lang.Throwable th2) {
                            kotlin.io.CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (java.lang.Throwable th3) {
                    fileCreateTempFile.delete();
                    throw th3;
                }
            }
            obj = kotlin.Result.constructor-impl(str);
        } catch (java.lang.Throwable th4) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
        }
        return (java.lang.String) (kotlin.Result.isFailure-impl(obj) ? null : obj);
    }

    public final boolean fpHoldsExportableGrants(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        return !available$shared(context).isEmpty();
    }

    public final synchronized java.lang.String fpDumpToHeadUnitStorage(android.content.Context context) {
        java.lang.String strFpStorePublicSnap;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        java.util.Map<java.lang.String, java.lang.String> mapAvailable$shared = available$shared(context);
        if (mapAvailable$shared.isEmpty()) {
            throw new java.lang.IllegalStateException("NO_GRANTS");
        }
        strFpStorePublicSnap = fpStorePublicSnap(context, encode(context, mapAvailable$shared));
        if (strFpStorePublicSnap == null) {
            throw new java.lang.IllegalStateException("WRITE_FAILED");
        }
        return strFpStorePublicSnap;
    }

    private final java.lang.String fpStorePublicSnap(android.content.Context context, byte[] bArr) {
        java.lang.Object obj;
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.SubscriptionRecovery subscriptionRecovery = this;
                android.content.ContentResolver contentResolver = context.getContentResolver();
                android.content.ContentValues contentValues = new android.content.ContentValues();
                contentValues.put("_display_name", fileName);
                contentValues.put("mime_type", com.shilapi.xcertplay.airplay.AirPlaySession.OCTET_CONTENT_TYPE);
                contentValues.put("relative_path", "Download/ZCarPlay/");
                contentValues.put("is_pending", (java.lang.Integer) 1);
                android.net.Uri uriInsert = contentResolver.insert(android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
                if (uriInsert == null) {
                    throw new java.lang.IllegalStateException("mediastore-insert-failed".toString());
                }
                try {
                    java.io.OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                    if (outputStreamOpenOutputStream == null) {
                        throw new java.lang.IllegalArgumentException("Required value was null.".toString());
                    }
                    java.io.OutputStream outputStream = outputStreamOpenOutputStream;
                    try {
                        outputStream.write(bArr);
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        kotlin.io.CloseableKt.closeFinally(outputStream, (java.lang.Throwable) null);
                        android.content.ContentValues contentValues2 = new android.content.ContentValues();
                        contentValues2.put("is_pending", (java.lang.Integer) 0);
                        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                        if (contentResolver.update(uriInsert, contentValues2, null, null) != 1) {
                            throw new java.lang.IllegalStateException("Check failed.");
                        }
                        android.content.SharedPreferences sharedPreferencesPrefs = prefs(context);
                        java.lang.String string = sharedPreferencesPrefs.getString("owned_uri", null);
                        if (sharedPreferencesPrefs.edit().putString("owned_uri", uriInsert.toString()).putBoolean("saved", true).commit() && string != null && !kotlin.jvm.internal.Intrinsics.areEqual(string, uriInsert.toString())) {
                            try {
                                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(java.lang.Integer.valueOf(contentResolver.delete(android.net.Uri.parse(string), null, null)));
                            } catch (java.lang.Throwable th) {
                                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                            }
                        }
                        obj = kotlin.Result.constructor-impl("Download/ZCarPlay/ZCarPlay-recovery.zkr");
                    } catch (java.lang.Throwable th2) {
                        try {
                            throw th2;
                        } catch (java.lang.Throwable th3) {
                            kotlin.io.CloseableKt.closeFinally(outputStream, th2);
                            throw th3;
                        }
                    }
                } catch (java.lang.Exception e) {
                    try {
                        kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(java.lang.Integer.valueOf(contentResolver.delete(uriInsert, null, null)));
                    } catch (java.lang.Throwable th4) {
                        kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                    }
                    throw e;
                }
            } catch (java.lang.Throwable th5) {
                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
            }
            java.lang.String str = (java.lang.String) (kotlin.Result.isFailure-impl(obj) ? null : obj);
            if (str != null) {
                return str;
            }
        }
        return fpStorePull(context, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x03c1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v2, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v2, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v28 */
    /* JADX WARN: Type inference failed for: r17v29 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v30 */
    /* JADX WARN: Type inference failed for: r17v31 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v2, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r18v20 */
    /* JADX WARN: Type inference failed for: r18v21 */
    /* JADX WARN: Type inference failed for: r18v22 */
    /* JADX WARN: Type inference failed for: r18v23 */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v26 */
    /* JADX WARN: Type inference failed for: r18v27 */
    /* JADX WARN: Type inference failed for: r18v28 */
    /* JADX WARN: Type inference failed for: r18v29 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    public final java.util.List<com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate> fpSweepNativeRescueFiles(android.content.Context context) {
        ?? r18;
        ?? r17;
        ?? contentResolver;
        int i;
        ?? r19;
        ?? r110;
        ?? r16;
        kotlin.Unit unit;
        java.lang.Throwable th;
        ?? r111;
        ?? r112;
        ?? r113;
        ?? r6;
        ?? r7;
        ?? r8;
        kotlin.Unit unit2;
        java.lang.String str;
        java.lang.Object obj;
        kotlin.Unit unit3;
        ?? r114;
        ?? r2;
        ?? r3 = "getName(...)";
        ?? r9 = "U盘/";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        ?? arrayList = new java.util.ArrayList();
        java.util.HashSet hashSet = new java.util.HashSet();
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.SubscriptionRecovery subscriptionRecovery = this;
                android.net.Uri uri = android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uri, "EXTERNAL_CONTENT_URI");
                contentResolver = context.getContentResolver();
                r18 = new java.lang.String[]{"_id", "_display_name", "relative_path", "date_modified"};
                r17 = uri;
                android.database.Cursor cursorQuery = contentResolver.query(r17, r18, "_display_name LIKE ?", new java.lang.String[]{"%.zkr"}, "date_modified DESC, _id DESC");
                try {
                    if (cursorQuery != null) {
                        android.database.Cursor cursor = cursorQuery;
                        try {
                            android.database.Cursor cursor2 = cursor;
                            r3 = r3;
                            r9 = r9;
                            arrayList = arrayList;
                            while (cursor2.moveToNext()) {
                                ?? r15 = r9;
                                contentResolver = arrayList;
                                try {
                                    long j = cursor2.getLong(0);
                                    try {
                                        java.lang.String string = cursor2.getString(1);
                                        if (string == null) {
                                            string = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                        }
                                        java.lang.String str2 = string;
                                        if (kotlin.text.StringsKt.isBlank(str2)) {
                                            str2 = fileName;
                                        }
                                        java.lang.String str3 = str2;
                                        r17 = r15;
                                        try {
                                            java.lang.String string2 = cursor2.getString(2);
                                            if (string2 == null) {
                                                string2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                            }
                                            r18 = r3;
                                            try {
                                                char[] cArr = new char[1];
                                                i = 0;
                                                try {
                                                    cArr[0] = '/';
                                                    java.lang.String strTrimEnd = kotlin.text.StringsKt.trimEnd(string2, cArr);
                                                    if (kotlin.text.StringsKt.isBlank(strTrimEnd)) {
                                                        strTrimEnd = "Download";
                                                    }
                                                    java.lang.String str4 = strTrimEnd;
                                                    long j2 = cursor2.getLong(3) * 1000;
                                                    android.net.Uri uriWithAppendedId = android.content.ContentUris.withAppendedId(r17, j);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                                                    if (hashSet.add("ms:" + str4 + "/" + str3)) {
                                                        ((java.util.Collection) contentResolver).add(new com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate(str3, str4, uriWithAppendedId, j2));
                                                    }
                                                    arrayList = contentResolver;
                                                    r9 = r17;
                                                    r3 = r18;
                                                } catch (java.lang.Throwable th2) {
                                                    th = th2;
                                                    th = th;
                                                    try {
                                                        throw th;
                                                    } catch (java.lang.Throwable th3) {
                                                        kotlin.io.CloseableKt.closeFinally(cursor, th);
                                                        throw th3;
                                                    }
                                                }
                                            } catch (java.lang.Throwable th4) {
                                                th = th4;
                                                contentResolver = contentResolver;
                                                r17 = r17;
                                                r18 = r18;
                                                i = 0;
                                                th = th;
                                                throw th;
                                            }
                                        } catch (java.lang.Throwable th5) {
                                            th = th5;
                                            r18 = r3;
                                            contentResolver = contentResolver;
                                            r17 = r17;
                                        }
                                    } catch (java.lang.Throwable th6) {
                                        th = th6;
                                        r18 = r3;
                                        r17 = r15;
                                        contentResolver = contentResolver;
                                    }
                                } catch (java.lang.Throwable th7) {
                                    th = th7;
                                    r18 = r3;
                                    i = 0;
                                    r17 = r15;
                                    th = th;
                                    throw th;
                                }
                            }
                            r18 = r3;
                            r17 = r9;
                            contentResolver = arrayList;
                            i = 0;
                            kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                            kotlin.io.CloseableKt.closeFinally(cursor, (java.lang.Throwable) null);
                            unit = kotlin.Unit.INSTANCE;
                            r16 = contentResolver;
                            r110 = r17;
                            r19 = r18;
                        } catch (java.lang.Throwable th8) {
                            th = th8;
                            r18 = r3;
                            r17 = r9;
                            contentResolver = arrayList;
                        }
                    } else {
                        r19 = "getName(...)";
                        r110 = "U盘/";
                        r16 = arrayList;
                        i = 0;
                        unit = null;
                    }
                    kotlin.Result.constructor-impl(unit);
                    r113 = r16;
                    r112 = r110;
                    r111 = r19;
                } catch (java.lang.Throwable th9) {
                    th = th9;
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    r113 = contentResolver;
                    r112 = r17;
                    r111 = r18;
                }
            } catch (java.lang.Throwable th10) {
                th = th10;
                r18 = "getName(...)";
                r17 = "U盘/";
                contentResolver = arrayList;
                i = 0;
            }
        } else {
            r111 = "getName(...)";
            r112 = "U盘/";
            r113 = arrayList;
            i = 0;
        }
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.SubscriptionRecovery subscriptionRecovery2 = this;
            java.io.File externalStorageDirectory = android.os.Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null) {
                linkedHashSet.add(kotlin.TuplesKt.to(new java.io.File(externalStorageDirectory, "Download/ZCarPlay"), "Download/ZCarPlay"));
                linkedHashSet.add(kotlin.TuplesKt.to(new java.io.File(externalStorageDirectory, "Download"), "Download"));
                linkedHashSet.add(kotlin.TuplesKt.to(new java.io.File(externalStorageDirectory, "Documents"), "Documents"));
                linkedHashSet.add(kotlin.TuplesKt.to(new java.io.File(externalStorageDirectory, com.freeplay.analytics.AnalyticsConfig.APP_DISPLAY_NAME), com.freeplay.analytics.AnalyticsConfig.APP_DISPLAY_NAME));
                linkedHashSet.add(kotlin.TuplesKt.to(externalStorageDirectory, "内部存储"));
            }
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th11) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th11));
        }
        java.io.File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            linkedHashSet.add(kotlin.TuplesKt.to(externalFilesDir, "应用目录"));
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.SubscriptionRecovery subscriptionRecovery3 = this;
            java.io.File[] fileArrListFiles = new java.io.File("/storage").listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                int i2 = i;
                while (i2 < length) {
                    java.io.File file = fileArrListFiles[i2];
                    if (!file.isDirectory() || kotlin.jvm.internal.Intrinsics.areEqual(file.getName(), "self") || kotlin.jvm.internal.Intrinsics.areEqual(file.getName(), "emulated")) {
                        r114 = r112;
                        r114 = r112;
                        r114 = r112;
                        r2 = r114;
                    } else {
                        r114 = r112;
                        java.io.File file2 = new java.io.File(file, com.freeplay.analytics.AnalyticsConfig.APP_DISPLAY_NAME);
                        java.lang.String name2 = file.getName();
                        ?? sb = new java.lang.StringBuilder();
                        r2 = r114;
                        sb.append(r2);
                        sb.append(name2);
                        sb.append("/ZCarPlay");
                        linkedHashSet.add(kotlin.TuplesKt.to(file2, sb.toString()));
                        linkedHashSet.add(kotlin.TuplesKt.to(new java.io.File(file, "Download/ZCarPlay"), r2 + file.getName() + "/Download/ZCarPlay"));
                        linkedHashSet.add(kotlin.TuplesKt.to(new java.io.File(file, "Download"), r2 + file.getName() + "/Download"));
                        linkedHashSet.add(kotlin.TuplesKt.to(file, r2 + file.getName()));
                    }
                    i2++;
                    r114 = r2;
                }
                r114 = r112;
                unit3 = kotlin.Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            kotlin.Result.constructor-impl(unit3);
        } catch (java.lang.Throwable th12) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th12));
        }
        java.util.Iterator it = linkedHashSet.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            java.lang.Object next = it.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            kotlin.Pair pair = (kotlin.Pair) next;
            java.io.File file3 = (java.io.File) pair.component1();
            java.lang.String str5 = (java.lang.String) pair.component2();
            if (file3.isDirectory() && file3.canRead()) {
                try {
                    kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.media.SubscriptionRecovery subscriptionRecovery4 = this;
                    java.io.File[] fileArrListFiles2 = file3.listFiles();
                    if (fileArrListFiles2 != null) {
                        int length2 = fileArrListFiles2.length;
                        int i3 = i;
                        while (i3 < length2) {
                            java.io.File file4 = fileArrListFiles2[i3];
                            if (file4.isFile() && file4.canRead()) {
                                r111 = r111;
                                java.lang.String name3 = file4.getName();
                                r6 = r111;
                                try {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name3, (java.lang.String) r6);
                                    try {
                                        if (kotlin.text.StringsKt.endsWith(name3, ".zkr", true)) {
                                            long length3 = file4.length();
                                            if (30 > length3 || length3 >= 65537) {
                                                str = str5;
                                            } else {
                                                try {
                                                    kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                                                    obj = kotlin.Result.constructor-impl(file4.getCanonicalFile());
                                                } catch (java.lang.Throwable th13) {
                                                    kotlin.Result.Companion companion9 = kotlin.Result.Companion;
                                                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th13));
                                                }
                                                if (kotlin.Result.isFailure-impl(obj)) {
                                                    obj = file4;
                                                }
                                                java.io.File file5 = (java.io.File) obj;
                                                java.lang.String str6 = "file:" + file5.getAbsolutePath();
                                                java.lang.String str7 = "ms:" + str5 + "/" + file4.getName();
                                                if (!hashSet.add(str6) || hashSet.contains(str7)) {
                                                    str = str5;
                                                } else {
                                                    java.lang.String name4 = file4.getName();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name4, (java.lang.String) r6);
                                                    android.net.Uri uriFromFile = android.net.Uri.fromFile(file5);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
                                                    str = str5;
                                                    ((java.util.Collection) r113).add(new com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate(name4, str, uriFromFile, file5.lastModified()));
                                                }
                                            }
                                        } else {
                                            str = str5;
                                        }
                                    } catch (java.lang.Throwable th14) {
                                        th = th14;
                                        kotlin.Result.Companion companion10 = kotlin.Result.Companion;
                                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                        r7 = r6;
                                        r111 = r7;
                                    }
                                } catch (java.lang.Throwable th15) {
                                    th = th15;
                                    r6 = r6;
                                    kotlin.Result.Companion companion11 = kotlin.Result.Companion;
                                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                    r7 = r6;
                                    r111 = r7;
                                }
                            } else {
                                r111 = r111;
                                r111 = r111;
                                str = str5;
                                r6 = r111;
                            }
                            i3++;
                            r111 = r6;
                            str5 = str;
                        }
                        r111 = r111;
                        r8 = r111;
                        unit2 = kotlin.Unit.INSTANCE;
                    } else {
                        r8 = r111;
                        unit2 = null;
                    }
                    kotlin.Result.constructor-impl(unit2);
                    r7 = r8;
                } catch (java.lang.Throwable th16) {
                    th = th16;
                    r6 = r111;
                }
                r111 = r7;
            }
        }
        return kotlin.collections.CollectionsKt.sortedWith((java.lang.Iterable) r113, new java.util.Comparator() { // from class: com.shilapi.xcertplay.media.SubscriptionRecovery$scanLocalRecoveryFiles$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Long.valueOf(((com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate) t2).fpFetchFinalModifiedMs()), java.lang.Long.valueOf(((com.shilapi.xcertplay.media.SubscriptionRecovery.RecoveryCandidate) t).fpFetchFinalModifiedMs()));
            }
        });
    }

    private final java.util.Map<java.lang.String, java.lang.String> fpOpPrivateGrants(android.content.Context context) {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.SubscriptionRecovery subscriptionRecovery = this;
            java.lang.String string = prefs(context).getString("grants", null);
            if (string == null) {
                return kotlin.collections.MapsKt.emptyMap();
            }
            byte[] bArrDecode = android.util.Base64.decode(string, 2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            obj = kotlin.Result.constructor-impl(decode(context, bArrDecode));
            java.util.Map mapEmptyMap = kotlin.collections.MapsKt.emptyMap();
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = mapEmptyMap;
            }
            return (java.util.Map) obj;
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public final synchronized java.util.Map<java.lang.String, java.lang.String> available$shared(android.content.Context app) {
        java.util.LinkedHashMap linkedHashMap;
        java.lang.Object obj;
        try {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
            linkedHashMap = new java.util.LinkedHashMap();
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.media.SubscriptionRecovery subscriptionRecovery = this;
                    android.net.Uri uri = android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uri, "EXTERNAL_CONTENT_URI");
                    android.database.Cursor cursorQuery = app.getContentResolver().query(uri, new java.lang.String[]{"_id"}, "(relative_path=? AND _display_name LIKE ?) OR (relative_path=? AND _display_name LIKE ?)", new java.lang.String[]{"Download/ZCarPlay/", "ZCarPlay-recovery%.zkr", "Download/FreePlay/", "%-recovery%.zkr"}, "date_modified DESC, _id DESC");
                    kotlin.Unit unit = null;
                    if (cursorQuery != null) {
                        android.database.Cursor cursor = cursorQuery;
                        try {
                            android.database.Cursor cursor2 = cursor;
                            while (cursor2.moveToNext()) {
                                android.net.Uri uriWithAppendedId = android.content.ContentUris.withAppendedId(uri, cursor2.getLong(0));
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                                try {
                                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                    obj = kotlin.Result.constructor-impl(fpScanDocument(app, uriWithAppendedId));
                                } catch (java.lang.Throwable th) {
                                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                }
                                if (kotlin.Result.isFailure-impl(obj)) {
                                    obj = null;
                                }
                                java.util.Map map = (java.util.Map) obj;
                                if (map != null) {
                                    for (java.util.Map.Entry entry : map.entrySet()) {
                                        java.lang.String str = (java.lang.String) entry.getKey();
                                        java.lang.String str2 = (java.lang.String) entry.getValue();
                                        if (!linkedHashMap.containsKey(str)) {
                                            linkedHashMap.put(str, str2);
                                        }
                                    }
                                }
                            }
                            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                            kotlin.io.CloseableKt.closeFinally(cursor, (java.lang.Throwable) null);
                            unit = kotlin.Unit.INSTANCE;
                        } catch (java.lang.Throwable th2) {
                            try {
                                throw th2;
                            } catch (java.lang.Throwable th3) {
                                kotlin.io.CloseableKt.closeFinally(cursor, th2);
                                throw th3;
                            }
                        }
                    }
                    kotlin.Result.constructor-impl(unit);
                } catch (java.lang.Throwable th4) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                }
            }
            for (java.util.Map.Entry<java.lang.String, java.lang.String> entry2 : savedDownloads$shared(app, fpPullFolder()).entrySet()) {
                java.lang.String key = entry2.getKey();
                java.lang.String value = entry2.getValue();
                if (!linkedHashMap.containsKey(key)) {
                    linkedHashMap.put(key, value);
                }
            }
            linkedHashMap.putAll(fpOpPrivateGrants(app));
        } catch (java.lang.Throwable th5) {
            throw th5;
        }
        return linkedHashMap;
    }

    public final void fpDumpDocument(android.content.Context context, android.net.Uri uri) throws java.io.FileNotFoundException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
        java.util.Map<java.lang.String, java.lang.String> mapAvailable$shared = available$shared(context);
        if (mapAvailable$shared.isEmpty()) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.io.OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
        if (outputStreamOpenOutputStream == null) {
            throw new java.lang.IllegalArgumentException("Required value was null.".toString());
        }
        java.io.OutputStream outputStream = outputStreamOpenOutputStream;
        try {
            outputStream.write(INSTANCE.encode(context, mapAvailable$shared));
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            kotlin.io.CloseableKt.closeFinally(outputStream, (java.lang.Throwable) null);
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(outputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00af A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1 A[Catch: all -> 0x00fb, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x001a, B:6:0x0020, B:8:0x003c, B:10:0x0046, B:11:0x0052, B:15:0x005a, B:24:0x0095, B:28:0x009f, B:33:0x00b1, B:35:0x00ba, B:37:0x00d5, B:39:0x00db, B:42:0x00eb, B:43:0x00f2, B:44:0x00f3, B:45:0x00fa, B:18:0x006a, B:19:0x0072, B:21:0x0078), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba A[Catch: all -> 0x00fb, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x001a, B:6:0x0020, B:8:0x003c, B:10:0x0046, B:11:0x0052, B:15:0x005a, B:24:0x0095, B:28:0x009f, B:33:0x00b1, B:35:0x00ba, B:37:0x00d5, B:39:0x00db, B:42:0x00eb, B:43:0x00f2, B:44:0x00f3, B:45:0x00fa, B:18:0x006a, B:19:0x0072, B:21:0x0078), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d5 A[Catch: all -> 0x00fb, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x001a, B:6:0x0020, B:8:0x003c, B:10:0x0046, B:11:0x0052, B:15:0x005a, B:24:0x0095, B:28:0x009f, B:33:0x00b1, B:35:0x00ba, B:37:0x00d5, B:39:0x00db, B:42:0x00eb, B:43:0x00f2, B:44:0x00f3, B:45:0x00fa, B:18:0x006a, B:19:0x0072, B:21:0x0078), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00db A[Catch: all -> 0x00fb, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x001a, B:6:0x0020, B:8:0x003c, B:10:0x0046, B:11:0x0052, B:15:0x005a, B:24:0x0095, B:28:0x009f, B:33:0x00b1, B:35:0x00ba, B:37:0x00d5, B:39:0x00db, B:42:0x00eb, B:43:0x00f2, B:44:0x00f3, B:45:0x00fa, B:18:0x006a, B:19:0x0072, B:21:0x0078), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb A[Catch: all -> 0x00fb, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x001a, B:6:0x0020, B:8:0x003c, B:10:0x0046, B:11:0x0052, B:15:0x005a, B:24:0x0095, B:28:0x009f, B:33:0x00b1, B:35:0x00ba, B:37:0x00d5, B:39:0x00db, B:42:0x00eb, B:43:0x00f2, B:44:0x00f3, B:45:0x00fa, B:18:0x006a, B:19:0x0072, B:21:0x0078), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3 A[Catch: all -> 0x00fb, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x001a, B:6:0x0020, B:8:0x003c, B:10:0x0046, B:11:0x0052, B:15:0x005a, B:24:0x0095, B:28:0x009f, B:33:0x00b1, B:35:0x00ba, B:37:0x00d5, B:39:0x00db, B:42:0x00eb, B:43:0x00f2, B:44:0x00f3, B:45:0x00fa, B:18:0x006a, B:19:0x0072, B:21:0x0078), top: B:49:0x0001 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00af, please report this as an issue */
    public final synchronized void remember$shared(android.content.Context app, java.util.Map<java.lang.String, java.lang.String> received) {
        java.util.Map<java.lang.String, java.lang.String> mapPlus;
        byte[] bArrEncode;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(received, "received");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : received.entrySet()) {
            java.lang.String key = entry.getKey();
            java.lang.String value = entry.getValue();
            if (extensionId.matches(key) && token.matches(value)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        android.content.SharedPreferences sharedPreferencesPrefs = prefs(app);
        java.util.Map<java.lang.String, java.lang.String> mapFpOpPrivateGrants = fpOpPrivateGrants(app);
        if (!linkedHashMap.isEmpty()) {
            java.util.Iterator it = linkedHashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    java.util.Map.Entry entry2 = (java.util.Map.Entry) it.next();
                    java.lang.String str = (java.lang.String) entry2.getKey();
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(mapFpOpPrivateGrants.get(str), (java.lang.String) entry2.getValue())) {
                    }
                }
                mapPlus = kotlin.collections.MapsKt.plus(available$shared(app), linkedHashMap);
                if (mapPlus.size() > 512) {
                    return;
                }
                bArrEncode = encode(app, mapPlus);
                if (bArrEncode.length <= 65536) {
                    throw new java.lang.IllegalStateException("Check failed.");
                }
                if (sharedPreferencesPrefs.edit().putString("grants", android.util.Base64.encodeToString(bArrEncode, 2)).putBoolean("saved", false).commit()) {
                    throw new java.lang.IllegalStateException("Check failed.");
                }
                if (fpStorePublicSnap(app, bArrEncode) != null) {
                    sharedPreferencesPrefs.edit().putBoolean("saved", true).apply();
                }
            }
        }
        if (sharedPreferencesPrefs.getBoolean("saved", false)) {
            return;
        }
        mapPlus = kotlin.collections.MapsKt.plus(available$shared(app), linkedHashMap);
        if (mapPlus.size() > 512) {
            return;
        }
        bArrEncode = encode(app, mapPlus);
        if (bArrEncode.length <= 65536) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        if (sharedPreferencesPrefs.edit().putString("grants", android.util.Base64.encodeToString(bArrEncode, 2)).putBoolean("saved", false).commit()) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        if (fpStorePublicSnap(app, bArrEncode) != null) {
            sharedPreferencesPrefs.edit().putBoolean("saved", true).apply();
        }
    }
}
