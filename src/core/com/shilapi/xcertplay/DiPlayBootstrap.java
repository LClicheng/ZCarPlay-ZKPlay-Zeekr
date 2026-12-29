package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayBootstrap.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/DiPlayBootstrap;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ready", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ensure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "mfiTarget", "Lcom/shilapi/xcertplay/orchestration/MfiTarget;", "deviceId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiPlayBootstrap {
    public static final com.shilapi.xcertplay.DiPlayBootstrap INSTANCE = new com.shilapi.xcertplay.DiPlayBootstrap();
    private static volatile boolean ready;

    private DiPlayBootstrap() {
    }

    public final synchronized void fpGuard(android.content.Context context, com.shilapi.xcertplay.orchestration.MfiTarget mfiTarget) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiTarget, "mfiTarget");
        if (mfiTarget != com.shilapi.xcertplay.orchestration.MfiTarget.LOCAL) {
            return;
        }
        if (ready) {
            return;
        }
        java.io.File file = new java.io.File(context.getNoBackupFilesDir(), com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.DIRECTORY);
        if (!file.exists()) {
            java.io.File file2 = new java.io.File(context.getNoBackupFilesDir(), "offline-mfi-staging");
            kotlin.io.FilesKt.deleteRecursively(file2);
            if (!file2.mkdirs()) {
                throw new java.lang.IllegalStateException("Could not prepare local authentication".toString());
            }
            file2.setReadable(false, false);
            file2.setReadable(true, true);
            file2.setExecutable(false, false);
            file2.setExecutable(true, true);
            try {
                for (java.lang.String str : kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"identity.pk8", "certificate.p7b"})) {
                    java.io.File file3 = new java.io.File(file2, str);
                    java.io.InputStream inputStreamOpen = context.getAssets().open("offline-mfi/" + str);
                    try {
                        java.io.InputStream inputStream = inputStreamOpen;
                        java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file3);
                        try {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(inputStream);
                            kotlin.io.ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, (java.lang.Object) null);
                            kotlin.io.CloseableKt.closeFinally(fileOutputStream, (java.lang.Throwable) null);
                            kotlin.io.CloseableKt.closeFinally(inputStreamOpen, (java.lang.Throwable) null);
                            file3.setReadable(false, false);
                            file3.setReadable(true, true);
                            file3.setWritable(false, false);
                            file3.setWritable(true, true);
                        } catch (java.lang.Throwable th) {
                            try {
                                throw th;
                            } catch (java.lang.Throwable th2) {
                                kotlin.io.CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (java.lang.Throwable th3) {
                        try {
                            throw th3;
                        } catch (java.lang.Throwable th4) {
                            kotlin.io.CloseableKt.closeFinally(inputStreamOpen, th3);
                            throw th4;
                        }
                    }
                }
                com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.Companion.load$default(com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.INSTANCE, file2, null, 2, null);
                if (!file2.renameTo(file)) {
                    throw new java.lang.IllegalStateException("Could not install local authentication".toString());
                }
                kotlin.io.FilesKt.deleteRecursively(file2);
            } catch (java.lang.Throwable th5) {
                kotlin.io.FilesKt.deleteRecursively(file2);
                throw th5;
            }
        }
        com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.Companion.load$default(com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.INSTANCE, file, null, 2, null);
        com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpStoreDebugLogsEnabled(context, false);
        ready = true;
    }

    public final java.lang.String deviceId(com.shilapi.xcertplay.airplay.AirPlayIdentity identity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identity, "identity");
        byte[] bArrDigest = java.security.MessageDigest.getInstance("SHA-256").digest(identity.getPublicKey());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        byte[] byteArray = kotlin.collections.CollectionsKt.toByteArray(kotlin.collections.ArraysKt.take(bArrDigest, 6));
        byteArray[0] = (byte) ((byteArray[0] & 252) | 2);
        return kotlin.collections.ArraysKt.joinToString$default(byteArray, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.DiPlayBootstrap$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.DiPlayBootstrap.deviceId$lambda$4(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence deviceId$lambda$4(byte b) {
        java.lang.String str = java.lang.String.format("%02X", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
