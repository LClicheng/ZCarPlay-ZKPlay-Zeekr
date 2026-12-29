package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiagnosticExportStore.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J2\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u000eJ%\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0017J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J \u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/DiagnosticExportStore;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "saveWithoutPicker", "Lcom/shilapi/xcertplay/DiagnosticExportStore$SavedReport;", "context", "Landroid/content/Context;", "fileName", "report", "saveInDirectory", "directory", "Ljava/io/File;", "savedInApp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "canWritePublicDownloads", "sdkInt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "needsStoragePermission", "publicDownloadsDirectory", "saveToPublicDownloads", "saveToPublicDownloads$common", "privateShareCopy", "Landroid/net/Uri;", "saveToDownloads", "resolver", "Landroid/content/ContentResolver;", "write", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "uri", "SavedReport", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiagnosticExportStore {
    public static final com.shilapi.xcertplay.DiagnosticExportStore INSTANCE = new com.shilapi.xcertplay.DiagnosticExportStore();
    private static final java.lang.String TAG = "DiagnosticExport";

    private DiagnosticExportStore() {
    }

    /* JADX INFO: compiled from: DiagnosticExportStore.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/DiagnosticExportStore$SavedReport;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "uri", "Landroid/net/Uri;", "savedInApp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "savedPath", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/net/Uri;ZLjava/lang/String;)V", "getUri", "()Landroid/net/Uri;", "getSavedInApp", "()Z", "getSavedPath", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SavedReport {
        private final boolean savedInApp;
        private final java.lang.String savedPath;
        private final android.net.Uri uri;

        public static /* synthetic */ com.shilapi.xcertplay.DiagnosticExportStore.SavedReport copy$default(com.shilapi.xcertplay.DiagnosticExportStore.SavedReport savedReport, android.net.Uri uri, boolean z, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                uri = savedReport.uri;
            }
            if ((i & 2) != 0) {
                z = savedReport.savedInApp;
            }
            if ((i & 4) != 0) {
                str = savedReport.savedPath;
            }
            return savedReport.copy(uri, z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final android.net.Uri getUri() {
            return this.uri;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSavedInApp() {
            return this.savedInApp;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getSavedPath() {
            return this.savedPath;
        }

        public final com.shilapi.xcertplay.DiagnosticExportStore.SavedReport copy(android.net.Uri uri, boolean savedInApp, java.lang.String savedPath) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
            return new com.shilapi.xcertplay.DiagnosticExportStore.SavedReport(uri, savedInApp, savedPath);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.DiagnosticExportStore.SavedReport)) {
                return false;
            }
            com.shilapi.xcertplay.DiagnosticExportStore.SavedReport savedReport = (com.shilapi.xcertplay.DiagnosticExportStore.SavedReport) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.uri, savedReport.uri) && this.savedInApp == savedReport.savedInApp && kotlin.jvm.internal.Intrinsics.areEqual(this.savedPath, savedReport.savedPath);
        }

        public int hashCode() {
            int iHashCode = ((this.uri.hashCode() * 31) + java.lang.Boolean.hashCode(this.savedInApp)) * 31;
            java.lang.String str = this.savedPath;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public java.lang.String toString() {
            return "SavedReport(uri=" + this.uri + ", savedInApp=" + this.savedInApp + ", savedPath=" + this.savedPath + ")";
        }

        public SavedReport(android.net.Uri uri, boolean z, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.savedInApp = z;
            this.savedPath = str;
        }

        public /* synthetic */ SavedReport(android.net.Uri uri, boolean z, java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(uri, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str);
        }

        public final android.net.Uri getUri() {
            return this.uri;
        }

        public final boolean fpFetchSavedInClient() {
            return this.savedInApp;
        }

        public final java.lang.String fpFetchSavedLoc() {
            return this.savedPath;
        }
    }

    public final com.shilapi.xcertplay.DiagnosticExportStore.SavedReport fpStoreWithoutPicker(android.content.Context context, java.lang.String str, java.lang.String str2) {
        android.content.Context context2;
        java.lang.String str3;
        java.lang.String str4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "report");
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            try {
                android.content.ContentResolver contentResolver = context.getContentResolver();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                return new com.shilapi.xcertplay.DiagnosticExportStore.SavedReport(fpStoreToDownloads(contentResolver, str, str2), false, null, 6, null);
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "MediaStore Downloads unavailable; trying the public folder directly", e);
            }
        }
        if (canWritePublicDownloads$default(this, context, 0, 2, null)) {
            try {
                return saveToPublicDownloads$common(context, str, str2);
            } catch (java.lang.Exception e2) {
                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "Public Downloads folder unavailable; saving in app storage", e2);
            }
        }
        try {
            java.io.File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                try {
                    return saveInDirectory$default(this, context, new java.io.File(externalFilesDir, "diagnostic-reports"), str, str2, false, 16, null);
                } catch (java.lang.Exception unused) {
                    context2 = context;
                    str3 = str;
                    str4 = str2;
                }
            } else {
                context2 = context;
                str3 = str;
                str4 = str2;
            }
        } catch (java.lang.Exception unused2) {
        }
        return fpStoreInFolder(context2, new java.io.File(context2.getFilesDir(), "diagnostic-reports"), str3, str4, true);
    }

    static /* synthetic */ com.shilapi.xcertplay.DiagnosticExportStore.SavedReport saveInDirectory$default(com.shilapi.xcertplay.DiagnosticExportStore diagnosticExportStore, android.content.Context context, java.io.File file, java.lang.String str, java.lang.String str2, boolean z, int i, java.lang.Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return diagnosticExportStore.fpStoreInFolder(context, file, str, str2, z);
    }

    private final com.shilapi.xcertplay.DiagnosticExportStore.SavedReport fpStoreInFolder(android.content.Context context, java.io.File file, java.lang.String str, java.lang.String str2, boolean z) throws java.lang.Exception {
        java.util.List listDrop;
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new java.io.IOException("Report storage is unavailable");
        }
        java.io.File fileCreateTempFile = java.io.File.createTempFile(kotlin.text.StringsKt.removeSuffix(str, ".txt") + "-", ".txt", file);
        try {
            kotlin.jvm.internal.Intrinsics.checkNotNull(fileCreateTempFile);
            kotlin.io.FilesKt.writeText(fileCreateTempFile, str2, kotlin.text.Charsets.UTF_8);
            android.net.Uri uriForFile = androidx.core.content.FileProvider.getUriForFile(context, context.getPackageName() + ".diagnostic-reports", fileCreateTempFile);
            java.io.File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (java.io.File file2 : fileArrListFiles) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(file2, fileCreateTempFile) && file2.isFile()) {
                        arrayList.add(file2);
                    }
                }
                java.util.List listSortedWith = kotlin.collections.CollectionsKt.sortedWith(arrayList, new java.util.Comparator() { // from class: com.shilapi.xcertplay.DiagnosticExportStore$saveInDirectory$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Long.valueOf(((java.io.File) t2).lastModified()), java.lang.Long.valueOf(((java.io.File) t).lastModified()));
                    }
                });
                if (listSortedWith != null && (listDrop = kotlin.collections.CollectionsKt.drop(listSortedWith, 7)) != null) {
                    java.util.Iterator it = listDrop.iterator();
                    while (it.hasNext()) {
                        ((java.io.File) it.next()).delete();
                    }
                }
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(uriForFile);
            return new com.shilapi.xcertplay.DiagnosticExportStore.SavedReport(uriForFile, z, z ? null : fileCreateTempFile.getAbsolutePath());
        } catch (java.lang.Exception e) {
            fileCreateTempFile.delete();
            throw e;
        }
    }

    public static /* synthetic */ boolean canWritePublicDownloads$default(com.shilapi.xcertplay.DiagnosticExportStore diagnosticExportStore, android.content.Context context, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = android.os.Build.VERSION.SDK_INT;
        }
        return diagnosticExportStore.fpCanEmitPublicDownloads(context, i);
    }

    public final boolean fpCanEmitPublicDownloads(android.content.Context context, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return i >= 30 || context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    public static /* synthetic */ boolean needsStoragePermission$default(com.shilapi.xcertplay.DiagnosticExportStore diagnosticExportStore, android.content.Context context, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = android.os.Build.VERSION.SDK_INT;
        }
        return diagnosticExportStore.fpNeedsStorageGrant(context, i);
    }

    public final boolean fpNeedsStorageGrant(android.content.Context context, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return i < 29 && !fpCanEmitPublicDownloads(context, i);
    }

    public final java.io.File fpPublicDownloadsFolder() {
        return new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS), com.freeplay.analytics.AnalyticsConfig.APP_DISPLAY_NAME);
    }

    public final com.shilapi.xcertplay.DiagnosticExportStore.SavedReport saveToPublicDownloads$common(android.content.Context context, java.lang.String fileName, java.lang.String report) throws java.lang.Exception {
        android.net.Uri uriFpPrivateShareDup;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fileName, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(report, "report");
        java.io.File fileFpPublicDownloadsFolder = fpPublicDownloadsFolder();
        if (!fileFpPublicDownloadsFolder.isDirectory() && !fileFpPublicDownloadsFolder.mkdirs()) {
            throw new java.io.IOException("Downloads/ZCarPlay is unavailable");
        }
        java.lang.String strRemoveSuffix = kotlin.text.StringsKt.removeSuffix(fileName, ".txt");
        java.io.File file = new java.io.File(fileFpPublicDownloadsFolder, fileName);
        int i = 1;
        while (file.exists()) {
            file = new java.io.File(fileFpPublicDownloadsFolder, strRemoveSuffix + "-" + i + ".txt");
            i++;
        }
        try {
            kotlin.io.FilesKt.writeText(file, report, kotlin.text.Charsets.UTF_8);
            if (file.length() == 0 && report.length() > 0) {
                throw new java.io.IOException("Downloads/ZCarPlay did not keep the report");
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.DiagnosticExportStore diagnosticExportStore = this;
                android.media.MediaScannerConnection.scanFile(context.getApplicationContext(), new java.lang.String[]{file.getAbsolutePath()}, new java.lang.String[]{"text/plain"}, null);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            try {
                uriFpPrivateShareDup = androidx.core.content.FileProvider.getUriForFile(context, context.getPackageName() + ".diagnostic-reports", file);
            } catch (java.lang.IllegalArgumentException e) {
                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "Downloads/ZCarPlay is not shareable through the provider; sharing a private copy", e);
                uriFpPrivateShareDup = fpPrivateShareDup(context, fileName, report);
            }
            android.net.Uri uri = uriFpPrivateShareDup;
            kotlin.jvm.internal.Intrinsics.checkNotNull(uri);
            return new com.shilapi.xcertplay.DiagnosticExportStore.SavedReport(uri, false, file.getAbsolutePath(), 2, null);
        } catch (java.lang.Exception e2) {
            file.delete();
            throw e2;
        }
    }

    private final android.net.Uri fpPrivateShareDup(android.content.Context context, java.lang.String str, java.lang.String str2) {
        java.lang.Object obj;
        android.content.Context context2;
        java.lang.String str3;
        java.lang.String str4;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.DiagnosticExportStore diagnosticExportStore = this;
            obj = kotlin.Result.constructor-impl(context.getExternalFilesDir(null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.io.File file = (java.io.File) (kotlin.Result.isFailure-impl(obj) ? null : obj);
        if (file != null) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.DiagnosticExportStore diagnosticExportStore2 = this;
                context2 = context;
                str3 = str;
                str4 = str2;
                try {
                    return saveInDirectory$default(this, context2, new java.io.File(file, "diagnostic-reports"), str3, str4, false, 16, null).getUri();
                } catch (java.lang.Throwable th2) {
                    th = th2;
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    return fpStoreInFolder(context2, new java.io.File(context2.getFilesDir(), "diagnostic-reports"), str3, str4, true).getUri();
                }
            } catch (java.lang.Throwable th3) {
                th = th3;
                context2 = context;
                str3 = str;
                str4 = str2;
            }
        } else {
            context2 = context;
            str3 = str;
            str4 = str2;
        }
        return fpStoreInFolder(context2, new java.io.File(context2.getFilesDir(), "diagnostic-reports"), str3, str4, true).getUri();
    }

    public final android.net.Uri fpStoreToDownloads(android.content.ContentResolver contentResolver, java.lang.String str, java.lang.String str2) throws java.lang.Exception {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contentResolver, "resolver");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "report");
        android.content.ContentValues contentValues = new android.content.ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "text/plain");
        contentValues.put("relative_path", android.os.Environment.DIRECTORY_DOWNLOADS + "/ZCarPlay");
        contentValues.put("is_pending", (java.lang.Integer) 1);
        android.net.Uri uriInsert = contentResolver.insert(android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            throw new java.io.IOException("Downloads could not create the report");
        }
        try {
            write(contentResolver, uriInsert, str2);
            android.content.ContentValues contentValues2 = new android.content.ContentValues();
            contentValues2.put("is_pending", (java.lang.Integer) 0);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            if (contentResolver.update(uriInsert, contentValues2, null, null) == 1) {
                return uriInsert;
            }
            throw new java.io.IOException("Downloads could not publish the report");
        } catch (java.lang.Exception e) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(java.lang.Integer.valueOf(contentResolver.delete(uriInsert, null, null)));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            throw e;
        }
    }

    public final void write(android.content.ContentResolver resolver, android.net.Uri uri, java.lang.String report) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(resolver, "resolver");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(report, "report");
        java.io.OutputStream outputStreamOpenOutputStream = resolver.openOutputStream(uri, "wt");
        if (outputStreamOpenOutputStream == null) {
            throw new java.io.IOException("Report destination is unavailable");
        }
        java.io.Writer outputStreamWriter = new java.io.OutputStreamWriter(outputStreamOpenOutputStream, kotlin.text.Charsets.UTF_8);
        java.io.BufferedWriter bufferedWriter = outputStreamWriter instanceof java.io.BufferedWriter ? (java.io.BufferedWriter) outputStreamWriter : new java.io.BufferedWriter(outputStreamWriter, com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES);
        try {
            bufferedWriter.write(report);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            kotlin.io.CloseableKt.closeFinally(bufferedWriter, (java.lang.Throwable) null);
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(bufferedWriter, th);
                throw th2;
            }
        }
    }
}
