package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: MediaFailureSummary.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaFailureSummary;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "describe", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "identifier", "value", "limit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaFailureSummary {
    public static final com.shilapi.xcertplay.media.MediaFailureSummary INSTANCE = new com.shilapi.xcertplay.media.MediaFailureSummary();

    private MediaFailureSummary() {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e4  */
    public final java.lang.String describe(java.lang.Throwable error) throws java.io.IOException {
        java.lang.Object obj;
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        loop0: for (java.lang.Throwable cause = error; arrayList.size() < 3 && cause != null; cause = cause.getCause()) {
            java.util.ArrayList arrayList2 = arrayList;
            if (!(arrayList2 instanceof java.util.Collection) || !arrayList2.isEmpty()) {
                java.util.Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (((java.lang.Throwable) it.next()) == cause) {
                        break loop0;
                    }
                }
            }
            arrayList.add(cause);
        }
        java.util.ArrayList arrayList3 = arrayList;
        java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(arrayList3, "/", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.MediaFailureSummary$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.media.MediaFailureSummary.describe$lambda$1((java.lang.Throwable) obj2);
            }
        }, 30, (java.lang.Object) null);
        java.util.Iterator it2 = kotlin.sequences.SequencesKt.flatMap(kotlin.collections.CollectionsKt.asSequence(arrayList3), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.MediaFailureSummary$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.media.MediaFailureSummary.describe$lambda$2((java.lang.Throwable) obj2);
            }
        }).iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                break;
            }
            java.lang.Object next = it2.next();
            java.lang.StackTraceElement stackTraceElement = (java.lang.StackTraceElement) next;
            java.lang.String className = stackTraceElement.getClassName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            if (!kotlin.text.StringsKt.startsWith$default(className, "android.media.", false, 2, (java.lang.Object) null)) {
                java.lang.String className2 = stackTraceElement.getClassName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
                if (kotlin.text.StringsKt.startsWith$default(className2, "com.shilapi.xcertplay.media.", false, 2, (java.lang.Object) null)) {
                }
            }
            obj = next;
            break;
        }
        java.lang.StackTraceElement stackTraceElement2 = (java.lang.StackTraceElement) obj;
        if (stackTraceElement2 != null) {
            com.shilapi.xcertplay.media.MediaFailureSummary mediaFailureSummary = INSTANCE;
            java.lang.String className3 = stackTraceElement2.getClassName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className3, "getClassName(...)");
            java.lang.String strIdentifier = mediaFailureSummary.identifier(className3, 128);
            java.lang.String methodName = stackTraceElement2.getMethodName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methodName, "getMethodName(...)");
            str = strIdentifier + "." + mediaFailureSummary.identifier(methodName, 64) + ":" + stackTraceElement2.getLineNumber();
            if (str == null) {
                str = "unavailable";
            }
        } else {
            str = "unavailable";
        }
        java.lang.String simpleName = error.getClass().getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return "error=" + identifier(simpleName, 64) + " causes=" + strJoinToString$default + " at=" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence describe$lambda$1(java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.media.MediaFailureSummary mediaFailureSummary = INSTANCE;
        java.lang.String simpleName = th.getClass().getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return mediaFailureSummary.identifier(simpleName, 64);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.sequences.Sequence describe$lambda$2(java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.AppLocale.ITALIAN);
        java.lang.StackTraceElement[] stackTrace = th.getStackTrace();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        return kotlin.collections.ArraysKt.asSequence(stackTrace);
    }

    private final java.lang.String identifier(java.lang.String value, int limit) throws java.io.IOException {
        java.lang.String strTake = kotlin.text.StringsKt.take(value, limit);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int length = strTake.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strTake.charAt(i);
            if (java.lang.Character.isLetterOrDigit(cCharAt) || cCharAt == '.' || cCharAt == '_' || cCharAt == '$') {
                sb.append(cCharAt);
            }
        }
        java.lang.String string = sb.toString();
        if (string.length() == 0) {
            string = "unknown";
        }
        return string;
    }
}
