package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotJoinRepairMain.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\tJ\u001b\u0010\n\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinRepairMain;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "main", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "args", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([Ljava/lang/String;)V", "execute", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Result;", "([Ljava/lang/String;)Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Result;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotJoinRepairMain {
    public static final com.shilapi.xcertplay.network.HotspotJoinRepairMain INSTANCE = new com.shilapi.xcertplay.network.HotspotJoinRepairMain();

    private HotspotJoinRepairMain() {
    }

    @kotlin.jvm.JvmStatic
    public static final void main(java.lang.String[] args) {
        com.shilapi.xcertplay.network.HotspotJoinTransaction.Result result;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.HotspotJoinRepairMain$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws java.lang.InterruptedException {
                com.shilapi.xcertplay.network.HotspotJoinRepairMain.main$lambda$0();
            }
        }, "hotspot-helper-deadline");
        thread.setDaemon(true);
        thread.start();
        try {
            result = INSTANCE.execute(args);
        } catch (com.shilapi.xcertplay.network.HotspotJoinJournal.FirmwareChanged unused) {
            result = new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.FIRMWARE_CHANGED, null, true, 2, null);
        } catch (java.io.IOException unused2) {
            result = new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.STORAGE_FAILED, null, true, 2, null);
        } catch (java.lang.Throwable unused3) {
            result = new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.RECOVERY_REQUIRED, null, true, 2, null);
        }
        com.shilapi.xcertplay.network.HotspotJoinTransaction.Status status = result.getStatus();
        java.lang.String token = result.getToken();
        if (token == null) {
            token = "-";
        }
        java.lang.System.out.println((java.lang.Object) ("DIPLAY_HOTSPOT_JOIN_V1|" + status + "|" + token + "|" + (result.fpFetchRollback() ? 1 : 0)));
        java.lang.System.exit(0);
        throw new java.lang.RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void main$lambda$0() throws java.lang.InterruptedException {
        java.lang.Thread.sleep(25000L);
        java.lang.System.exit(2);
        throw new java.lang.RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final com.shilapi.xcertplay.network.HotspotJoinTransaction.Result execute(java.lang.String[] args) throws java.io.IOException, android.system.ErrnoException {
        int iMyUid = android.os.Process.myUid();
        if (iMyUid != 2000 && iMyUid != 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (args.length != 4) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.lang.String str = args[0];
        final java.lang.String str2 = args[1];
        java.lang.String str3 = args[2];
        final java.lang.String str4 = args[3];
        if (!new kotlin.text.Regex("[a-zA-Z][a-zA-Z0-9_]*(?:\\.[a-zA-Z0-9_]+)+").matches(str)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (!kotlin.collections.SetsKt.setOf(new java.lang.String[]{"check", "apply", com.shilapi.xcertplay.network.WifiScanPauseMain.RESTORE, "cancel"}).contains(str2) || !com.shilapi.xcertplay.network.HotspotJoinRepair.INSTANCE.validToken$shared(str3)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(str4, "-") && !com.shilapi.xcertplay.network.HotspotJoinRepair.INSTANCE.validToken$shared(str4)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (android.os.Build.VERSION.SDK_INT < 33) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.UNSUPPORTED, null, false, 6, null);
        }
        android.system.Os.umask(63);
        final java.io.File file = new java.io.File("/data/local/tmp/diplay-hotspot-join-" + str);
        if (!file.exists()) {
            android.system.Os.mkdir(file.getPath(), 448);
        }
        android.system.StructStat structStatLstat = android.system.Os.lstat(file.getPath());
        if (!android.system.OsConstants.S_ISDIR(structStatLstat.st_mode) || structStatLstat.st_uid != iMyUid || (structStatLstat.st_mode & 63) != 0) {
            throw new java.io.IOException();
        }
        java.io.File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new java.io.IOException();
        }
        for (java.io.File file2 : fileArrListFiles) {
            android.system.StructStat structStatLstat2 = android.system.Os.lstat(file2.getPath());
            if (!android.system.OsConstants.S_ISREG(structStatLstat2.st_mode) || structStatLstat2.st_uid != iMyUid || (structStatLstat2.st_mode & 63) != 0) {
                throw new java.io.IOException();
            }
        }
        final java.io.File file3 = new java.io.File(file, "cancel-" + str3);
        if (kotlin.jvm.internal.Intrinsics.areEqual(str2, "cancel")) {
            kotlin.io.FilesKt.writeText$default(file3, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.CANCELLED, null, false, 6, null);
        }
        final long jNanoTime = java.lang.System.nanoTime() + 20000000000L;
        try {
            com.shilapi.xcertplay.network.HotspotJoinTransaction.Result result = (com.shilapi.xcertplay.network.HotspotJoinTransaction.Result) com.shilapi.xcertplay.network.HotspotJoinLock.INSTANCE.run(file, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.HotspotJoinRepairMain$$ExternalSyntheticLambda3
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.network.HotspotJoinRepairMain.execute$lambda$4(file, str2, str4, file3, jNanoTime);
                }
            });
            if (result == null) {
                result = new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.BUSY, null, false, 6, null);
            }
            return result;
        } finally {
            file3.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.network.HotspotJoinTransaction.Result execute$lambda$4(final java.io.File file, java.lang.String str, java.lang.String str2, final java.io.File file2, final long j) throws java.io.IOException {
        try {
            com.shilapi.xcertplay.network.HotspotJoinPlatform hotspotJoinPlatformConnect = com.shilapi.xcertplay.network.HotspotJoinPlatform.INSTANCE.connect();
            com.shilapi.xcertplay.network.HotspotJoinJournal hotspotJoinJournal = new com.shilapi.xcertplay.network.HotspotJoinJournal(file, hotspotJoinPlatformConnect.getFirmwareKey(), hotspotJoinPlatformConnect.getCodec(), null, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.HotspotJoinRepairMain$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.network.HotspotJoinRepairMain.execute$lambda$4$lambda$2(file);
                }
            }, 8, null);
            hotspotJoinJournal.load();
            com.shilapi.xcertplay.network.HotspotJoinTransaction hotspotJoinTransaction = new com.shilapi.xcertplay.network.HotspotJoinTransaction(hotspotJoinPlatformConnect, hotspotJoinJournal, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.HotspotJoinRepairMain$$ExternalSyntheticLambda2
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.HotspotJoinRepairMain.execute$lambda$4$lambda$3(file2, j));
                }
            });
            int iHashCode = str.hashCode();
            if (iHashCode != 93029230) {
                if (iHashCode != 94627080) {
                    if (iHashCode == 1097519758 && str.equals(com.shilapi.xcertplay.network.WifiScanPauseMain.RESTORE)) {
                        return hotspotJoinTransaction.restore(str2);
                    }
                } else if (str.equals("check")) {
                    return hotspotJoinTransaction.prepare();
                }
            } else if (str.equals("apply")) {
                return hotspotJoinTransaction.apply(str2);
            }
            throw new java.lang.IllegalArgumentException();
        } catch (java.lang.Exception unused) {
            return new com.shilapi.xcertplay.network.HotspotJoinTransaction.Result(com.shilapi.xcertplay.network.HotspotJoinTransaction.Status.UNSUPPORTED, null, false, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit execute$lambda$4$lambda$2(java.io.File file) throws android.system.ErrnoException {
        java.util.Iterator it = kotlin.collections.CollectionsKt.listOf(new java.io.File[]{file.getParentFile(), file}).iterator();
        while (it.hasNext()) {
            java.io.FileDescriptor fileDescriptorOpen = android.system.Os.open(((java.io.File) it.next()).getPath(), android.system.OsConstants.O_RDONLY | android.system.OsConstants.O_NOFOLLOW, 0);
            try {
                if (!android.system.OsConstants.S_ISDIR(android.system.Os.fstat(fileDescriptorOpen).st_mode)) {
                    throw new java.io.IOException();
                }
                android.system.Os.fsync(fileDescriptorOpen);
                android.system.Os.close(fileDescriptorOpen);
            } catch (java.lang.Throwable th) {
                android.system.Os.close(fileDescriptorOpen);
                throw th;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean execute$lambda$4$lambda$3(java.io.File file, long j) {
        return file.exists() || java.lang.System.nanoTime() >= j || java.lang.Thread.currentThread().isInterrupted();
    }
}
