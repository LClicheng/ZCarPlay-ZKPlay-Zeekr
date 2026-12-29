package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SettingsContact.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001d\u001a\u00020\u0005J\b\u0010\u001e\u001a\u00020\u0005H\u0002J:\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\t2\u0014\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00130$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012J\u0014\u0010&\u001a\u00020\u00132\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0014\u0010(\u001a\u00020\u00132\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0012\u0010)\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010\u0018H\u0002J\u000e\u0010+\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!J\u0015\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0005H\u0000¢\u0006\u0002\b/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00060"}, d2 = {"Lcom/shilapi/xcertplay/SettingsContact;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "FOOTER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ABOUT", "PREFS", "TTL", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RETRY", "LIMIT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "email", "Lkotlin/text/Regex;", "paths", "listeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "running", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nextTry", "value", "Lcom/shilapi/xcertplay/ContactCard;", "current", "getCurrent", "()Lcom/shilapi/xcertplay/ContactCard;", "parse", "raw", "request", "load", "context", "Landroid/content/Context;", "now", "display", "Lkotlin/Function1;", "get", "listen", "listener", "remove", "publish", "card", "refresh", "drawPath", "Landroid/graphics/Path;", "data", "drawPath$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SettingsContact {
    public static final java.lang.String ABOUT = "zcplay-contact-about";
    public static final java.lang.String FOOTER = "zcplay-contact-footer";
    private static final int LIMIT = 4096;
    public static final java.lang.String PREFS = "zcplay.contact.v1";
    public static final long RETRY = 300000;
    public static final long TTL = 21600000;
    private static volatile com.shilapi.xcertplay.ContactCard current;
    private static long nextTry;
    private static boolean running;
    public static final com.shilapi.xcertplay.SettingsContact INSTANCE = new com.shilapi.xcertplay.SettingsContact();
    private static final kotlin.text.Regex email = new kotlin.text.Regex("[a-zA-Z0-9_+.%'-]+@[A-Za-z0-9.-]+[.][A-Za-z]{2,63}");
    private static final kotlin.text.Regex paths = new kotlin.text.Regex("[MLQCZ0-9 .]{1,768}");
    private static final java.util.concurrent.CopyOnWriteArraySet<kotlin.jvm.functions.Function0<kotlin.Unit>> listeners = new java.util.concurrent.CopyOnWriteArraySet<>();

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String request() {
        return null;
    }

    public final synchronized void refresh(android.content.Context context) {
    }

    private SettingsContact() {
    }

    public final com.shilapi.xcertplay.ContactCard getCurrent() {
        return current;
    }

    public final com.shilapi.xcertplay.ContactCard parse(java.lang.String raw) throws org.json.JSONException {
        java.lang.String host;
        int port;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(raw, "raw");
        if (raw.length() > 4096) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        org.json.JSONTokener jSONTokener = new org.json.JSONTokener(raw);
        java.lang.Object objNextValue = jSONTokener.nextValue();
        java.lang.String str = null;
        org.json.JSONObject jSONObject = objNextValue instanceof org.json.JSONObject ? (org.json.JSONObject) objNextValue : null;
        if (jSONObject == null) {
            throw new java.lang.IllegalStateException("contact response".toString());
        }
        if (jSONTokener.nextClean() != 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(jSONObject.opt("v"), 1) || !(jSONObject.opt("enabled") instanceof java.lang.Boolean)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(jSONObject.opt("enabled"), false)) {
            if (jSONObject.length() == 2) {
                return null;
            }
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.lang.Object objOpt = jSONObject.opt("value");
        java.lang.String str2 = objOpt instanceof java.lang.String ? (java.lang.String) objOpt : null;
        if (str2 == null) {
            throw new java.lang.IllegalStateException("contact".toString());
        }
        int length = str2.length();
        if (1 <= length && length < 513) {
            java.lang.String str3 = str2;
            for (int i = 0; i < str3.length(); i++) {
                char cCharAt = str3.charAt(i);
                if ('!' <= cCharAt && cCharAt < 127) {
                }
            }
            java.lang.Object objOpt2 = jSONObject.opt("kind");
            if (kotlin.jvm.internal.Intrinsics.areEqual(objOpt2, "email")) {
                if (str2.length() <= 254) {
                    java.lang.String str4 = str2;
                    if (email.matches(str4) && !kotlin.text.StringsKt.contains$default(str4, "..", false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.startsWith$default(str4, '.', false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default(str4, ".@", false, 2, (java.lang.Object) null)) {
                        java.util.List<java.lang.String> listSplit$default = kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.substringAfter$default(str2, '@', (java.lang.String) null, 2, (java.lang.Object) null), new char[]{'.'}, false, 0, 6, (java.lang.Object) null);
                        if (!(listSplit$default instanceof java.util.Collection) || !listSplit$default.isEmpty()) {
                            for (java.lang.String str5 : listSplit$default) {
                                java.lang.String str6 = str5;
                                if (str6.length() <= 0 || kotlin.text.StringsKt.startsWith$default(str6, '-', false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.endsWith$default(str6, '-', false, 2, (java.lang.Object) null) || str5.length() > 63) {
                                }
                            }
                        }
                    }
                }
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(objOpt2, "url")) {
                java.net.URI uri = new java.net.URI(str2);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(uri.getScheme(), "https") || (host = uri.getHost()) == null || kotlin.text.StringsKt.isBlank(host) || uri.getUserInfo() != null || (uri.getPort() != -1 && (1 > (port = uri.getPort()) || port >= 65536))) {
                    throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                }
            } else {
                throw new java.lang.IllegalStateException("contact kind".toString());
            }
            java.lang.Object objOpt3 = jSONObject.opt("path");
            java.lang.String str7 = objOpt3 instanceof java.lang.String ? (java.lang.String) objOpt3 : null;
            java.lang.String str8 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            if (str7 == null) {
                str7 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            if (str7.length() <= 768 && paths.matches(str7)) {
                str = str7;
            }
            if (str != null) {
                str8 = str;
            }
            return new com.shilapi.xcertplay.ContactCard(str2, str8);
        }
        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
    }

    public final long load(android.content.Context context, long now, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.ContactCard, kotlin.Unit> display, kotlin.jvm.functions.Function0<java.lang.String> get) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        android.content.SharedPreferences.Editor editorEdit;
        android.content.SharedPreferences.Editor editorPutString;
        android.content.SharedPreferences.Editor editorPutLong;
        java.lang.String string;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display, "display");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(get, "get");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.SettingsContact settingsContact = this;
            obj = kotlin.Result.constructor-impl(context.getSharedPreferences(PREFS, 0));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Boolean boolValueOf = null;
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        android.content.SharedPreferences sharedPreferences = (android.content.SharedPreferences) obj;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.SettingsContact settingsContact2 = this;
            obj2 = kotlin.Result.constructor-impl((sharedPreferences == null || (string = sharedPreferences.getString("data", null)) == null) ? null : kotlin.TuplesKt.to(parse(string), java.lang.Long.valueOf(sharedPreferences.getLong("time", 0L))));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        kotlin.Pair pair = (kotlin.Pair) obj2;
        if (pair != null) {
            display.invoke(pair.getFirst());
            long jLongValue = now - ((java.lang.Number) pair.getSecond()).longValue();
            if (0 <= jLongValue && jLongValue < TTL) {
                return TTL - jLongValue;
            }
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.SettingsContact settingsContact3 = this;
            java.lang.String str = (java.lang.String) get.invoke();
            obj3 = kotlin.Result.constructor-impl(kotlin.TuplesKt.to(str, parse(str)));
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        if (kotlin.Result.isFailure-impl(obj3)) {
            obj3 = null;
        }
        kotlin.Pair pair2 = (kotlin.Pair) obj3;
        if (pair2 == null) {
            return 300000L;
        }
        try {
            kotlin.Result.Companion companion7 = kotlin.Result.Companion;
            com.shilapi.xcertplay.SettingsContact settingsContact4 = this;
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("data", (java.lang.String) pair2.getFirst())) != null && (editorPutLong = editorPutString.putLong("time", now)) != null) {
                boolValueOf = java.lang.Boolean.valueOf(editorPutLong.commit());
            }
            kotlin.Result.constructor-impl(boolValueOf);
        } catch (java.lang.Throwable th4) {
            kotlin.Result.Companion companion8 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
        }
        display.invoke(pair2.getSecond());
        return TTL;
    }

    public final void listen(kotlin.jvm.functions.Function0<kotlin.Unit> listener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        listeners.add(listener);
    }

    public final void remove(kotlin.jvm.functions.Function0<kotlin.Unit> listener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        listeners.remove(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publish(com.shilapi.xcertplay.ContactCard card) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(card, current)) {
            return;
        }
        current = card;
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.SettingsContact$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.SettingsContact.publish$lambda$12();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void publish$lambda$12() {
        java.util.Iterator<T> it = listeners.iterator();
        while (it.hasNext()) {
            kotlin.jvm.functions.Function0 function0 = (kotlin.jvm.functions.Function0) it.next();
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                function0.invoke();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refresh$lambda$16$lambda$15(com.shilapi.xcertplay.SettingsContact settingsContact, android.content.Context context) {
        com.shilapi.xcertplay.SettingsContact settingsContact2;
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            settingsContact2 = settingsContact;
            try {
                obj = kotlin.Result.constructor-impl(java.lang.Long.valueOf(settingsContact2.load(context, java.lang.System.currentTimeMillis(), new com.shilapi.xcertplay.SettingsContact$refresh$1$1$delay$1$1(settingsContact), new com.shilapi.xcertplay.SettingsContact$refresh$1$1$delay$1$2(settingsContact))));
            } catch (java.lang.Throwable th) {
                th = th;
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
            settingsContact2 = settingsContact;
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = 300000L;
        }
        long jLongValue = ((java.lang.Number) obj).longValue();
        synchronized (settingsContact2) {
            nextTry = android.os.SystemClock.elapsedRealtime() + jLongValue;
            running = false;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final android.graphics.Path drawPath$common(java.lang.String data) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        if (data.length() > 768 || !paths.matches(data)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.util.List listSplit$default = kotlin.text.StringsKt.split$default(data, new char[]{' '}, false, 0, 6, (java.lang.Object) null);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.first(listSplit$default), "M")) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        android.graphics.Path path = new android.graphics.Path();
        kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
        while (intRef.element < listSplit$default.size()) {
            int i = intRef.element;
            intRef.element = i + 1;
            java.lang.String str = (java.lang.String) listSplit$default.get(i);
            int iHashCode = str.hashCode();
            if (iHashCode != 67) {
                if (iHashCode != 81) {
                    if (iHashCode != 90) {
                        if (iHashCode != 76) {
                            if (iHashCode != 77 || !str.equals("M")) {
                                throw new java.lang.IllegalStateException("invalid path".toString());
                            }
                            path.moveTo(drawPath$n(listSplit$default, intRef), drawPath$n(listSplit$default, intRef));
                        } else {
                            if (!str.equals("L")) {
                                throw new java.lang.IllegalStateException("invalid path".toString());
                            }
                            path.lineTo(drawPath$n(listSplit$default, intRef), drawPath$n(listSplit$default, intRef));
                        }
                    } else {
                        if (!str.equals("Z")) {
                            throw new java.lang.IllegalStateException("invalid path".toString());
                        }
                        path.close();
                    }
                } else {
                    if (!str.equals("Q")) {
                        throw new java.lang.IllegalStateException("invalid path".toString());
                    }
                    path.quadTo(drawPath$n(listSplit$default, intRef), drawPath$n(listSplit$default, intRef), drawPath$n(listSplit$default, intRef), drawPath$n(listSplit$default, intRef));
                }
            } else {
                if (!str.equals("C")) {
                    throw new java.lang.IllegalStateException("invalid path".toString());
                }
                path.cubicTo(drawPath$n(listSplit$default, intRef), drawPath$n(listSplit$default, intRef), drawPath$n(listSplit$default, intRef), drawPath$n(listSplit$default, intRef), drawPath$n(listSplit$default, intRef), drawPath$n(listSplit$default, intRef));
            }
        }
        return path;
    }

    private static final float drawPath$n(java.util.List<java.lang.String> list, kotlin.jvm.internal.Ref.IntRef intRef) {
        int i = intRef.element;
        intRef.element = i + 1;
        float f = java.lang.Float.parseFloat(list.get(i));
        if (0.0f > f || f > 24.0f) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        return f;
    }
}
