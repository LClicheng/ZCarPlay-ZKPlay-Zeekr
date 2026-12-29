package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: ExtensionExecutionAccess.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJC\u0010\u000e\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J8\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionExecutionAccess;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "dynamicReady", "getDynamicReady", "()Z", "trial", "Ljava/lang/ThreadLocal;", "Lcom/shilapi/xcertplay/media/ExtensionExecutionAccess$Permit;", "bind", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "withTrial", "T", "c", "Landroid/content/Context;", "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "token", "deadline", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "block", "Lkotlin/Function0;", "withTrial$shared", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "checkAccess", "sha", "isTrial", "stage", "file", "Ljava/io/File;", "free", "allowOffline", "Permit", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExtensionExecutionAccess {
    private static volatile boolean dynamicReady;
    public static final com.shilapi.xcertplay.media.ExtensionExecutionAccess INSTANCE = new com.shilapi.xcertplay.media.ExtensionExecutionAccess();
    private static final java.lang.ThreadLocal<com.shilapi.xcertplay.media.ExtensionExecutionAccess.Permit> trial = new java.lang.ThreadLocal<>();

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkAccess(android.content.Context c, java.lang.String id, java.lang.String sha, boolean isTrial) {
        return true;
    }

    private ExtensionExecutionAccess() {
    }

    public final boolean fpFetchDynamicPrimed() {
        return dynamicReady;
    }

    /* JADX INFO: compiled from: ExtensionExecutionAccess.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionExecutionAccess$Permit;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sha", "deadline", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getSha", "getDeadline", "()J", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Permit {
        private final long deadline;
        private final java.lang.String id;
        private final java.lang.String sha;

        public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionExecutionAccess.Permit copy$default(com.shilapi.xcertplay.media.ExtensionExecutionAccess.Permit permit, java.lang.String str, java.lang.String str2, long j, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = permit.id;
            }
            if ((i & 2) != 0) {
                str2 = permit.sha;
            }
            if ((i & 4) != 0) {
                j = permit.deadline;
            }
            return permit.copy(str, str2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getSha() {
            return this.sha;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDeadline() {
            return this.deadline;
        }

        public final com.shilapi.xcertplay.media.ExtensionExecutionAccess.Permit copy(java.lang.String id, java.lang.String sha, long deadline) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sha, "sha");
            return new com.shilapi.xcertplay.media.ExtensionExecutionAccess.Permit(id, sha, deadline);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.ExtensionExecutionAccess.Permit)) {
                return false;
            }
            com.shilapi.xcertplay.media.ExtensionExecutionAccess.Permit permit = (com.shilapi.xcertplay.media.ExtensionExecutionAccess.Permit) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.id, permit.id) && kotlin.jvm.internal.Intrinsics.areEqual(this.sha, permit.sha) && this.deadline == permit.deadline;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.sha.hashCode()) * 31) + java.lang.Long.hashCode(this.deadline);
        }

        public java.lang.String toString() {
            return "Permit(id=" + this.id + ", sha=" + this.sha + ", deadline=" + this.deadline + ")";
        }

        public Permit(java.lang.String str, java.lang.String str2, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "sha");
            this.id = str;
            this.sha = str2;
            this.deadline = j;
        }

        public final long fpFetchDeadline() {
            return this.deadline;
        }

        public final java.lang.String fpFetchSha() {
            return this.sha;
        }

        public final java.lang.String getId() {
            return this.id;
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.ExtensionExecutionAccess$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExtensionExecutionAccess.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function4<android.content.Context, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean> {
        AnonymousClass1(java.lang.Object obj) {
            super(4, obj, com.shilapi.xcertplay.media.ExtensionExecutionAccess.class, "checkAccess", "checkAccess(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z", 0);
        }

        public final java.lang.Boolean invoke(android.content.Context context, java.lang.String str, java.lang.String str2, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "p0");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p1");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "p2");
            return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.media.ExtensionExecutionAccess) this.receiver).checkAccess(context, str, str2, z));
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4) {
            return invoke((android.content.Context) obj, (java.lang.String) obj2, (java.lang.String) obj3, ((java.lang.Boolean) obj4).booleanValue());
        }
    }

    public final void bind() {
        try {
            com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.bindExtensionPolicyV2(new com.shilapi.xcertplay.media.ExtensionExecutionAccess.AnonymousClass1(this), new kotlin.jvm.functions.Function3() { // from class: com.shilapi.xcertplay.media.ExtensionExecutionAccess$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.ExtensionExecutionAccess.bind$lambda$0((android.content.Context) obj, (java.lang.String) obj2, (java.lang.String) obj3));
                }
            }, new com.shilapi.xcertplay.media.ExtensionExecutionAccess.AnonymousClass3(this));
            dynamicReady = true;
        } catch (java.lang.NoSuchMethodError unused) {
            dynamicReady = false;
            com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.bindExtensionPolicy(new com.shilapi.xcertplay.media.ExtensionExecutionAccess.AnonymousClass5(this), new kotlin.jvm.functions.Function4() { // from class: com.shilapi.xcertplay.media.ExtensionExecutionAccess$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4) {
                    return com.shilapi.xcertplay.media.ExtensionExecutionAccess.bind$lambda$1((android.content.Context) obj, (java.lang.String) obj2, (java.lang.String) obj3, (java.io.File) obj4);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.ExtensionExecutionAccess$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: ExtensionExecutionAccess.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function6<android.content.Context, java.lang.String, java.lang.String, java.io.File, java.lang.Boolean, java.lang.Boolean, kotlin.Unit> {
        AnonymousClass3(java.lang.Object obj) {
            super(6, obj, com.shilapi.xcertplay.media.ExtensionExecutionAccess.class, "stage", "stage(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;ZZ)V", 0);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4, java.lang.Object obj5, java.lang.Object obj6) throws java.security.NoSuchAlgorithmException {
            invoke((android.content.Context) obj, (java.lang.String) obj2, (java.lang.String) obj3, (java.io.File) obj4, ((java.lang.Boolean) obj5).booleanValue(), ((java.lang.Boolean) obj6).booleanValue());
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(android.content.Context context, java.lang.String str, java.lang.String str2, java.io.File file, boolean z, boolean z2) throws java.security.NoSuchAlgorithmException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "p0");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p1");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "p2");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "p3");
            ((com.shilapi.xcertplay.media.ExtensionExecutionAccess) this.receiver).stage(context, str, str2, file, z, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bind$lambda$0(android.content.Context context, java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOfflinePatchGrant(context, str) != null;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.ExtensionExecutionAccess$bind$5, reason: invalid class name */
    /* JADX INFO: compiled from: ExtensionExecutionAccess.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function4<android.content.Context, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean> {
        AnonymousClass5(java.lang.Object obj) {
            super(4, obj, com.shilapi.xcertplay.media.ExtensionExecutionAccess.class, "checkAccess", "checkAccess(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z", 0);
        }

        public final java.lang.Boolean invoke(android.content.Context context, java.lang.String str, java.lang.String str2, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "p0");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p1");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "p2");
            return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.media.ExtensionExecutionAccess) this.receiver).checkAccess(context, str, str2, z));
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4) {
            return invoke((android.content.Context) obj, (java.lang.String) obj2, (java.lang.String) obj3, ((java.lang.Boolean) obj4).booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit bind$lambda$1(android.content.Context context, java.lang.String str, java.lang.String str2, java.io.File file) throws java.security.NoSuchAlgorithmException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "sha");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
        INSTANCE.stage(context, str, str2, file, kotlin.jvm.internal.Intrinsics.areEqual(str, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_PERFORMANCE_TEST), false);
        return kotlin.Unit.INSTANCE;
    }

    public final <T> T withTrial$shared(android.content.Context c, java.lang.String id, java.lang.String token, long deadline, kotlin.jvm.functions.Function0<? extends T> block) throws org.json.JSONException, java.security.NoSuchAlgorithmException, java.security.SignatureException, java.security.InvalidKeyException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        org.json.JSONObject jSONObjectFpOpCheckedTrial = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpCheckedTrial(c, id, token);
        if (jSONObjectFpOpCheckedTrial.getBoolean("revoked") || jSONObjectFpOpCheckedTrial.getLong("expires") <= jSONObjectFpOpCheckedTrial.getLong("issued")) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.lang.ThreadLocal<com.shilapi.xcertplay.media.ExtensionExecutionAccess.Permit> threadLocal = trial;
        if (threadLocal.get() != null) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        bind();
        java.lang.String string = jSONObjectFpOpCheckedTrial.getString("sha");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        threadLocal.set(new com.shilapi.xcertplay.media.ExtensionExecutionAccess.Permit(id, string, deadline));
        try {
            return (T) block.invoke();
        } finally {
            trial.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stage(android.content.Context c, java.lang.String id, java.lang.String sha, java.io.File file, boolean free, boolean allowOffline) throws java.security.NoSuchAlgorithmException {
        org.json.JSONObject jSONObjectFpOpVerifiedGrant;
        if (com.shilapi.xcertplay.media.TrialAccess.INSTANCE.fpVerifySelf(id) || free) {
            jSONObjectFpOpVerifiedGrant = null;
        } else {
            jSONObjectFpOpVerifiedGrant = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpVerifiedGrant(c, id, sha);
            if (jSONObjectFpOpVerifiedGrant == null) {
                jSONObjectFpOpVerifiedGrant = allowOffline ? com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOfflinePatchGrant(c, id) : null;
            }
            if (jSONObjectFpOpVerifiedGrant == null) {
                throw new java.lang.IllegalStateException("Required value was null.".toString());
            }
        }
        com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE;
        java.lang.String strSha256Hex = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.sha256Hex(file);
        long length = file.length();
        long j = jSONObjectFpOpVerifiedGrant != null ? jSONObjectFpOpVerifiedGrant.getLong("expires") : 0L;
        java.lang.String strOptString = jSONObjectFpOpVerifiedGrant != null ? jSONObjectFpOpVerifiedGrant.optString("version") : null;
        java.lang.String str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        if (strOptString == null) {
            strOptString = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String strOptString2 = jSONObjectFpOpVerifiedGrant != null ? jSONObjectFpOpVerifiedGrant.optString("policy") : null;
        if (strOptString2 != null) {
            str = strOptString2;
        }
        if (!extensionDeviceBinding.seal(c, id, file, strSha256Hex, length, j, strOptString, str, true)) {
            throw new java.lang.IllegalStateException("extension-binding-write-failed".toString());
        }
    }
}
