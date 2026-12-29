package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateApkExport.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateApkExport;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "APK_MIME", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DOWNLOADS_DIRECTORY", "copy", "Lcom/shilapi/xcertplay/update/UpdateApkExport$Saved;", "context", "Landroid/content/Context;", "apk", "Ljava/io/File;", "copyToDirectory", "directory", "copyToDownloads", "resolver", "Landroid/content/ContentResolver;", "Saved", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateApkExport {
    private static final java.lang.String APK_MIME = "application/vnd.android.package-archive";
    public static final com.shilapi.xcertplay.update.UpdateApkExport INSTANCE = new com.shilapi.xcertplay.update.UpdateApkExport();
    private static final java.lang.String DOWNLOADS_DIRECTORY = android.os.Environment.DIRECTORY_DOWNLOADS + "/ZCarPlay";

    private UpdateApkExport() {
    }

    /* JADX INFO: compiled from: UpdateApkExport.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateApkExport$Saved;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "path", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "uri", "Landroid/net/Uri;", "<init>", "(Ljava/lang/String;Landroid/net/Uri;)V", "getPath", "()Ljava/lang/String;", "getUri", "()Landroid/net/Uri;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Saved {
        private final java.lang.String path;
        private final android.net.Uri uri;

        public Saved(java.lang.String str, android.net.Uri uri) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
            this.path = str;
            this.uri = uri;
        }

        public final java.lang.String getPath() {
            return this.path;
        }

        public final android.net.Uri getUri() {
            return this.uri;
        }
    }

    public final com.shilapi.xcertplay.update.UpdateApkExport.Saved copy(android.content.Context context, java.io.File apk) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apk, "apk");
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            try {
                android.content.ContentResolver contentResolver = context.getContentResolver();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                return fpDupToDownloads(contentResolver, apk);
            } catch (java.lang.Exception unused) {
            }
        }
        try {
            java.io.File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return null;
            }
            java.lang.String absolutePath = fpDupToFolder(new java.io.File(externalFilesDir, "update"), apk).getAbsolutePath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return new com.shilapi.xcertplay.update.UpdateApkExport.Saved(absolutePath, null);
        } catch (java.lang.Exception unused2) {
            return null;
        }
    }

    private final java.io.File fpDupToFolder(java.io.File file, java.io.File file2) throws java.io.IOException {
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new java.io.IOException("Update storage is unavailable");
        }
        java.io.File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.io.File file3 : fileArrListFiles) {
                if (file3.isFile() && !kotlin.jvm.internal.Intrinsics.areEqual(file3.getName(), file2.getName())) {
                    arrayList.add(file3);
                }
            }
            java.util.Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((java.io.File) it.next()).delete();
            }
        }
        return kotlin.io.FilesKt.copyTo$default(file2, new java.io.File(file, file2.getName()), true, 0, 4, (java.lang.Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b7 A[Catch: Exception -> 0x00f9, TryCatch #4 {Exception -> 0x00f9, blocks: (B:15:0x0091, B:17:0x0097, B:23:0x00a9, B:33:0x00bb, B:30:0x00b3, B:31:0x00b6, B:32:0x00b7, B:35:0x00d3, B:36:0x00db, B:50:0x00ec, B:51:0x00ef, B:52:0x00f0, B:53:0x00f8, B:28:0x00b1, B:48:0x00ea, B:18:0x009a, B:20:0x00a3), top: B:74:0x0053, inners: #1, #6, #9 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.net.Uri] */
    private final com.shilapi.xcertplay.update.UpdateApkExport.Saved fpDupToDownloads(android.content.ContentResolver contentResolver, java.io.File file) throws java.lang.Exception {
        java.lang.String name;
        android.net.Uri uri = android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI;
        java.lang.String str = DOWNLOADS_DIRECTORY;
        contentResolver.delete(uri, "relative_path=? AND mime_type=?", new java.lang.String[]{str + "/", APK_MIME});
        android.content.ContentValues contentValues = new android.content.ContentValues();
        contentValues.put("_display_name", file.getName());
        contentValues.put("mime_type", APK_MIME);
        contentValues.put("relative_path", str);
        android.net.Uri uriInsert = 1;
        contentValues.put("is_pending", (java.lang.Integer) 1);
        uriInsert = contentResolver.insert(android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == 0) {
            throw new java.io.IOException("Downloads could not create the update");
        }
        try {
            java.io.OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert, "wt");
            try {
                if (outputStreamOpenOutputStream == null) {
                    throw new java.io.IOException("Update destination is unavailable");
                }
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
                try {
                    java.io.OutputStream outputStream = outputStreamOpenOutputStream;
                    try {
                        kotlin.io.ByteStreamsKt.copyTo$default(fileInputStream, outputStream, 0, 2, (java.lang.Object) null);
                        kotlin.io.CloseableKt.closeFinally(outputStream, (java.lang.Throwable) null);
                        kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
                        android.content.ContentValues contentValues2 = new android.content.ContentValues();
                        contentValues2.put("is_pending", (java.lang.Integer) 0);
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        if (contentResolver.update(uriInsert, contentValues2, null, null) != 1) {
                            throw new java.io.IOException("Downloads could not publish the update");
                        }
                        uriInsert = uriInsert;
                        android.database.Cursor cursorQuery = contentResolver.query(uriInsert, new java.lang.String[]{"_display_name"}, null, null, null);
                        if (cursorQuery != null) {
                            android.database.Cursor cursor = cursorQuery;
                            try {
                                android.database.Cursor cursor2 = cursor;
                                name = cursor2.moveToFirst() ? cursor2.getString(0) : null;
                                kotlin.io.CloseableKt.closeFinally(cursor, (java.lang.Throwable) null);
                                if (name == null) {
                                    name = file.getName();
                                }
                            } catch (java.lang.Throwable th) {
                                try {
                                    throw th;
                                } catch (java.lang.Throwable th2) {
                                    kotlin.io.CloseableKt.closeFinally(cursor, th);
                                    throw th2;
                                }
                            }
                        } else {
                            name = file.getName();
                        }
                        return new com.shilapi.xcertplay.update.UpdateApkExport.Saved(str + "/" + name, uriInsert);
                    } catch (java.lang.Throwable th3) {
                        try {
                            throw th3;
                        } catch (java.lang.Throwable th4) {
                            try {
                                kotlin.io.CloseableKt.closeFinally(outputStream, th3);
                                throw th4;
                            } catch (java.lang.Throwable th5) {
                                th = th5;
                                java.lang.Throwable th6 = th;
                                try {
                                    throw th6;
                                } catch (java.lang.Throwable th7) {
                                    kotlin.io.CloseableKt.closeFinally(fileInputStream, th6);
                                    throw th7;
                                }
                            }
                        }
                    }
                } catch (java.lang.Throwable th8) {
                    th = th8;
                }
            } catch (java.lang.Exception e) {
                e = e;
                java.lang.Exception exc = e;
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(java.lang.Integer.valueOf(contentResolver.delete(uriInsert, null, null)));
                    throw exc;
                } catch (java.lang.Throwable th9) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th9));
                    throw exc;
                }
            }
        } catch (java.lang.Exception e2) {
            e = e2;
            uriInsert = uriInsert;
        }
    }
}
