package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: ExtensionOutcomes.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\f0\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0015J\u0015\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ>\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u00102\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170 J$\u0010!\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170 R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionOutcomes;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "sender", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "maxAge", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "queue", "Landroid/content/SharedPreferences;", "c", "Landroid/content/Context;", "trace", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "url", "trace$shared", "reason", "value", "reason$shared", "submit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "body", "Lorg/json/JSONObject;", "submit$shared", "record", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "state", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "send", "Lkotlin/Function1;", "flush", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExtensionOutcomes {
    private static final long maxAge = 604800000;
    public static final com.shilapi.xcertplay.media.ExtensionOutcomes INSTANCE = new com.shilapi.xcertplay.media.ExtensionOutcomes();
    private static final java.util.concurrent.ExecutorService sender = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.media.ExtensionOutcomes$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.ThreadFactory
        public final java.lang.Thread newThread(java.lang.Runnable runnable) {
            return com.shilapi.xcertplay.media.ExtensionOutcomes.sender$lambda$1(runnable);
        }
    });
    private static final java.util.concurrent.atomic.AtomicBoolean running = new java.util.concurrent.atomic.AtomicBoolean();

    public final void flush(android.content.Context c, kotlin.jvm.functions.Function1<? super org.json.JSONObject, java.lang.Boolean> send) {
    }

    private ExtensionOutcomes() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread sender$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "ZCarPlay-outcomes");
        thread.setDaemon(true);
        return thread;
    }

    private final android.content.SharedPreferences queue(android.content.Context c) {
        return c.getSharedPreferences("zcplay_delivery_results", 0);
    }

    public final java.lang.String trace$shared(java.lang.String url) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionOutcomes extensionOutcomes = this;
            java.net.URI uri = new java.net.URI(url);
            if (com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(uri)) {
                java.lang.String rawPath = uri.getRawPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(rawPath, "getRawPath(...)");
                if (kotlin.text.StringsKt.startsWith$default(rawPath, "/api/v1/download/", false, 2, (java.lang.Object) null)) {
                    java.lang.String rawPath2 = uri.getRawPath();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(rawPath2, "getRawPath(...)");
                    java.lang.String strRemovePrefix = kotlin.text.StringsKt.removePrefix(rawPath2, "/api/v1/download/");
                    if (!new kotlin.text.Regex("[a-zA-Z0-9._=-]{12,8192}").matches(strRemovePrefix)) {
                        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                    }
                    java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
                    byte[] bytes = strRemovePrefix.getBytes(kotlin.text.Charsets.UTF_8);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byte[] bArrDigest = messageDigest.digest(bytes);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    obj = kotlin.Result.constructor-impl(kotlin.collections.ArraysKt.joinToString$default(bArrDigest, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.ExtensionOutcomes$$ExternalSyntheticLambda2
                        public final java.lang.Object invoke(java.lang.Object obj2) {
                            return com.shilapi.xcertplay.media.ExtensionOutcomes.trace$lambda$3$lambda$2(((java.lang.Byte) obj2).byteValue());
                        }
                    }, 30, (java.lang.Object) null));
                    return (java.lang.String) (kotlin.Result.isFailure-impl(obj) ? null : obj);
                }
            }
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence trace$lambda$3$lambda$2(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Byte.valueOf(b)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final java.lang.String reason$shared(java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        java.lang.String lowerCase = value.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        java.lang.String str = lowerCase;
        if (kotlin.text.StringsKt.contains$default(str, "timeout", false, 2, (java.lang.Object) null)) {
            return "timeout";
        }
        if (kotlin.text.StringsKt.contains$default(str, "space", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "storage", false, 2, (java.lang.Object) null)) {
            return "storage";
        }
        if (kotlin.text.StringsKt.contains$default(str, "sha256", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "digest", false, 2, (java.lang.Object) null)) {
            return "checksum";
        }
        if (kotlin.text.StringsKt.contains$default(str, "incompatible", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "dependency", false, 2, (java.lang.Object) null)) {
            return "compatibility";
        }
        if (kotlin.text.StringsKt.contains$default(str, "signature", false, 2, (java.lang.Object) null)) {
            return "signature";
        }
        if (kotlin.text.StringsKt.contains$default(str, "file-too-large", false, 2, (java.lang.Object) null)) {
            return "size";
        }
        if (kotlin.text.StringsKt.contains$default(str, "network", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "unknownhost", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "connect", false, 2, (java.lang.Object) null)) {
            return "network";
        }
        return new kotlin.text.Regex("http-[45][0-9]{2}").matches(str) ? lowerCase : "other";
    }

    public final boolean submit$shared(org.json.JSONObject body) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
        return com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE.requestJson$shared("POST", "https://offline.invalid/api/v1/extension-outcomes", body) instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.ExtensionOutcomes$record$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExtensionOutcomes.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00011 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<org.json.JSONObject, java.lang.Boolean> {
        C00011(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.media.ExtensionOutcomes.class, "submit", "submit$shared(Lorg/json/JSONObject;)Z", 0);
        }

        public final java.lang.Boolean invoke(org.json.JSONObject jSONObject) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "p0");
            return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.media.ExtensionOutcomes) this.receiver).submit$shared(jSONObject));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void record$default(com.shilapi.xcertplay.media.ExtensionOutcomes extensionOutcomes, android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            str3 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String str4 = str3;
        if ((i & 16) != 0) {
            function1 = new com.shilapi.xcertplay.media.ExtensionOutcomes.C00011(extensionOutcomes);
        }
        extensionOutcomes.record(context, str, str2, str4, function1);
    }

    public final void record(android.content.Context c, java.lang.String url, java.lang.String state, java.lang.String error, kotlin.jvm.functions.Function1<? super org.json.JSONObject, java.lang.Boolean> send) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(send, "send");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionOutcomes extensionOutcomes = this;
            java.lang.String strTrace$shared = trace$shared(url);
            if (strTrace$shared == null) {
                return;
            }
            android.content.SharedPreferences sharedPreferencesQueue = queue(c);
            org.json.JSONObject jSONObjectPut = new org.json.JSONObject().put("trace", strTrace$shared).put("state", state).put("reason", kotlin.jvm.internal.Intrinsics.areEqual(state, "installed") ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : reason$shared(error)).put("created_ms", java.lang.System.currentTimeMillis());
            synchronized (this) {
                android.content.SharedPreferences.Editor editorEdit = sharedPreferencesQueue.edit();
                java.util.Map<java.lang.String, ?> all = sharedPreferencesQueue.getAll();
                if (all.size() >= 32) {
                    java.util.Iterator<T> it = all.entrySet().iterator();
                    if (it.hasNext()) {
                        java.lang.Object next = it.next();
                        if (it.hasNext()) {
                            java.util.Map.Entry entry = (java.util.Map.Entry) next;
                            try {
                                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                obj = kotlin.Result.constructor-impl(java.lang.Long.valueOf(new org.json.JSONObject(java.lang.String.valueOf(entry.getValue())).getLong("created_ms")));
                            } catch (java.lang.Throwable th) {
                                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                            }
                            if (kotlin.Result.isFailure-impl(obj)) {
                                obj = 0L;
                            }
                            long jLongValue = ((java.lang.Number) obj).longValue();
                            do {
                                java.lang.Object next2 = it.next();
                                java.util.Map.Entry entry2 = (java.util.Map.Entry) next2;
                                try {
                                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                                    obj2 = kotlin.Result.constructor-impl(java.lang.Long.valueOf(new org.json.JSONObject(java.lang.String.valueOf(entry2.getValue())).getLong("created_ms")));
                                } catch (java.lang.Throwable th2) {
                                    kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                                    obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                                }
                                if (kotlin.Result.isFailure-impl(obj2)) {
                                    obj2 = 0L;
                                }
                                long jLongValue2 = ((java.lang.Number) obj2).longValue();
                                if (jLongValue > jLongValue2) {
                                    next = next2;
                                    jLongValue = jLongValue2;
                                }
                            } while (it.hasNext());
                        }
                        obj3 = next;
                    } else {
                        obj3 = null;
                    }
                    java.util.Map.Entry entry3 = (java.util.Map.Entry) obj3;
                    if (entry3 != null) {
                        editorEdit.remove((java.lang.String) entry3.getKey());
                    }
                }
                editorEdit.putString(strTrace$shared, jSONObjectPut.toString()).apply();
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
            flush(c, send);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.ExtensionOutcomes$flush$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExtensionOutcomes.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<org.json.JSONObject, java.lang.Boolean> {
        AnonymousClass1(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.media.ExtensionOutcomes.class, "submit", "submit$shared(Lorg/json/JSONObject;)Z", 0);
        }

        public final java.lang.Boolean invoke(org.json.JSONObject jSONObject) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "p0");
            return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.media.ExtensionOutcomes) this.receiver).submit$shared(jSONObject));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void flush$default(com.shilapi.xcertplay.media.ExtensionOutcomes extensionOutcomes, android.content.Context context, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function1 = new com.shilapi.xcertplay.media.ExtensionOutcomes.AnonymousClass1(extensionOutcomes);
        }
        extensionOutcomes.flush(context, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void flush$lambda$13$lambda$12(com.shilapi.xcertplay.media.ExtensionOutcomes extensionOutcomes, android.content.Context context, kotlin.jvm.functions.Function1 function1) {
        java.lang.Object obj;
        java.util.Map<java.lang.String, ?> all = extensionOutcomes.queue(context).getAll();
        try {
            android.content.SharedPreferences sharedPreferencesQueue = extensionOutcomes.queue(context);
            kotlin.jvm.internal.Intrinsics.checkNotNull(all);
            for (java.util.Map.Entry<java.lang.String, ?> entry : all.entrySet()) {
                java.lang.String key = entry.getKey();
                java.lang.Object value = entry.getValue();
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(new org.json.JSONObject(java.lang.String.valueOf(value)));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                org.json.JSONObject jSONObject = (org.json.JSONObject) obj;
                if (jSONObject != null && java.lang.System.currentTimeMillis() - jSONObject.optLong("created_ms") <= 604800000) {
                    jSONObject.remove("created_ms");
                    if (!((java.lang.Boolean) function1.invoke(jSONObject)).booleanValue()) {
                        continue;
                    }
                }
                synchronized (extensionOutcomes) {
                    try {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(sharedPreferencesQueue.getString(key, null), value)) {
                            sharedPreferencesQueue.edit().remove(key).apply();
                        }
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    } catch (java.lang.Throwable th2) {
                        throw th2;
                    }
                }
            }
            running.set(false);
            java.util.Set<java.lang.String> setKeySet = extensionOutcomes.queue(context).getAll().keySet();
            if ((setKeySet instanceof java.util.Collection) && setKeySet.isEmpty()) {
                return;
            }
            java.util.Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!all.containsKey((java.lang.String) it.next())) {
                    if (all.isEmpty()) {
                        return;
                    }
                    extensionOutcomes.flush(context, function1);
                    return;
                }
            }
        } catch (java.lang.Exception unused) {
            running.set(false);
            java.util.Set<java.lang.String> setKeySet2 = extensionOutcomes.queue(context).getAll().keySet();
            if ((setKeySet2 instanceof java.util.Collection) && setKeySet2.isEmpty()) {
                return;
            }
            for (java.lang.String str : setKeySet2) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(all);
                if (!all.containsKey(str)) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(all);
                    if (all.isEmpty()) {
                        return;
                    }
                }
            }
        } catch (java.lang.Throwable th3) {
            running.set(false);
            java.util.Set<java.lang.String> setKeySet3 = extensionOutcomes.queue(context).getAll().keySet();
            if (!(setKeySet3 instanceof java.util.Collection) || !setKeySet3.isEmpty()) {
                for (java.lang.String str2 : setKeySet3) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(all);
                    if (!all.containsKey(str2)) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(all);
                        if (!all.isEmpty()) {
                            extensionOutcomes.flush(context, function1);
                            break;
                        }
                        break;
                    }
                }
            }
            throw th3;
        }
    }
}
