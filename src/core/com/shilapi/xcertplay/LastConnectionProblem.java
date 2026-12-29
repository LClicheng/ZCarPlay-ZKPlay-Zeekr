package com.shilapi.xcertplay;

/* JADX INFO: compiled from: LastConnectionProblem.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u000bJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0018\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00192\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/LastConnectionProblem;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "KEY_PROBLEM", "KEY_AT", "follow", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "status", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus;", "clear", "load", "Lcom/shilapi/xcertplay/LastConnectionProblem$Record;", "homeLine", "hideHotspotOff", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", "parse", "Lcom/shilapi/xcertplay/ConnectionProblem;", "token", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Record", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LastConnectionProblem {
    public static final com.shilapi.xcertplay.LastConnectionProblem INSTANCE = new com.shilapi.xcertplay.LastConnectionProblem();
    private static final java.lang.String KEY_AT = "at";
    private static final java.lang.String KEY_PROBLEM = "problem";
    private static final java.lang.String PREFS = "diplay_last_problem";

    /* JADX INFO: compiled from: LastConnectionProblem.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/LastConnectionProblem$Record;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.LastConnectionProblem.KEY_PROBLEM, "Lcom/shilapi/xcertplay/ConnectionProblem;", "atMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/ConnectionProblem;J)V", "getProblem", "()Lcom/shilapi/xcertplay/ConnectionProblem;", "getAtMillis", "()J", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Record {
        private final long atMillis;
        private final com.shilapi.xcertplay.ConnectionProblem problem;

        public static /* synthetic */ com.shilapi.xcertplay.LastConnectionProblem.Record copy$default(com.shilapi.xcertplay.LastConnectionProblem.Record record, com.shilapi.xcertplay.ConnectionProblem connectionProblem, long j, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                connectionProblem = record.problem;
            }
            if ((i & 2) != 0) {
                j = record.atMillis;
            }
            return record.copy(connectionProblem, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.ConnectionProblem getProblem() {
            return this.problem;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getAtMillis() {
            return this.atMillis;
        }

        public final com.shilapi.xcertplay.LastConnectionProblem.Record copy(com.shilapi.xcertplay.ConnectionProblem problem, long atMillis) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(problem, com.shilapi.xcertplay.LastConnectionProblem.KEY_PROBLEM);
            return new com.shilapi.xcertplay.LastConnectionProblem.Record(problem, atMillis);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.LastConnectionProblem.Record)) {
                return false;
            }
            com.shilapi.xcertplay.LastConnectionProblem.Record record = (com.shilapi.xcertplay.LastConnectionProblem.Record) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.problem, record.problem) && this.atMillis == record.atMillis;
        }

        public int hashCode() {
            return (this.problem.hashCode() * 31) + java.lang.Long.hashCode(this.atMillis);
        }

        public java.lang.String toString() {
            return "Record(problem=" + this.problem + ", atMillis=" + this.atMillis + ")";
        }

        public Record(com.shilapi.xcertplay.ConnectionProblem connectionProblem, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectionProblem, com.shilapi.xcertplay.LastConnectionProblem.KEY_PROBLEM);
            this.problem = connectionProblem;
            this.atMillis = j;
        }

        public final com.shilapi.xcertplay.ConnectionProblem fpFetchProblem() {
            return this.problem;
        }

        public final long getAtMillis() {
            return this.atMillis;
        }
    }

    private LastConnectionProblem() {
    }

    public final void follow(android.content.Context context, com.shilapi.xcertplay.orchestration.CarPlayStatus status) {
        com.shilapi.xcertplay.ConnectionProblem.UsbNotListed usbNotListed;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(status, "status");
        if (status instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed) {
            com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed failed = (com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed) status;
            com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCauseFpFetchKnownCause = failed.fpFetchKnownCause();
            if (connectionFailureCauseFpFetchKnownCause != null) {
                usbNotListed = new com.shilapi.xcertplay.ConnectionProblem.Cause(connectionFailureCauseFpFetchKnownCause);
            } else {
                com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailureFpFetchStartupFailure = failed.fpFetchStartupFailure();
                if (wirelessStartupFailureFpFetchStartupFailure == null) {
                    clear(context);
                    return;
                }
                usbNotListed = new com.shilapi.xcertplay.ConnectionProblem.Startup(wirelessStartupFailureFpFetchStartupFailure);
            }
        } else if (!(status instanceof com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed)) {
            return;
        } else {
            usbNotListed = new com.shilapi.xcertplay.ConnectionProblem.UsbNotListed(((com.shilapi.xcertplay.orchestration.CarPlayStatus.IphoneNotListed) status).fpFetchNonHubNodeListed());
        }
        prefs(context).edit().putString(KEY_PROBLEM, usbNotListed.getToken()).putLong(KEY_AT, java.lang.System.currentTimeMillis()).apply();
    }

    public final void clear(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().clear().apply();
    }

    public final com.shilapi.xcertplay.LastConnectionProblem.Record load(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences sharedPreferencesPrefs = prefs(context);
        java.lang.String string = sharedPreferencesPrefs.getString(KEY_PROBLEM, null);
        if (string == null) {
            return null;
        }
        com.shilapi.xcertplay.ConnectionProblem connectionProblem = parse(string);
        long j = sharedPreferencesPrefs.getLong(KEY_AT, -1L);
        if (connectionProblem == null || j < 0) {
            clear(context);
            return null;
        }
        return new com.shilapi.xcertplay.LastConnectionProblem.Record(connectionProblem, j);
    }

    public static /* synthetic */ java.lang.String homeLine$default(com.shilapi.xcertplay.LastConnectionProblem lastConnectionProblem, android.content.Context context, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return lastConnectionProblem.fpOpHomeLine(context, z);
    }

    public final java.lang.String fpOpHomeLine(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.shilapi.xcertplay.LastConnectionProblem.Record recordLoad = load(context);
        if (recordLoad == null) {
            return null;
        }
        if (z && kotlin.jvm.internal.Intrinsics.areEqual(recordLoad.fpFetchProblem(), new com.shilapi.xcertplay.ConnectionProblem.Cause(com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CAR_HOTSPOT_OFF))) {
            return null;
        }
        return context.getString(com.shilapi.xcertplay.host.R.string.last_connection_attempt, android.text.format.DateUtils.formatSameDayTime(recordLoad.getAtMillis(), java.lang.System.currentTimeMillis(), 3, 3), context.getString(recordLoad.fpFetchProblem().line()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String report(android.content.Context context) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.shilapi.xcertplay.LastConnectionProblem.Record recordLoad = load(context);
        if (recordLoad == null) {
            return "Last problem: none recorded";
        }
        android.content.res.Configuration configuration = new android.content.res.Configuration(context.getResources().getConfiguration());
        configuration.setLocale(java.util.Locale.ENGLISH);
        android.content.res.Resources resources = context.createConfigurationContext(configuration).getResources();
        java.lang.String str = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", java.util.Locale.US).format(new java.util.Date(recordLoad.getAtMillis()));
        return "Last problem: " + resources.getString(recordLoad.fpFetchProblem().line()) + " (" + recordLoad.fpFetchProblem().getToken() + ") at " + str;
    }

    private final com.shilapi.xcertplay.ConnectionProblem parse(java.lang.String token) {
        java.lang.Object next;
        java.lang.Object next2;
        com.shilapi.xcertplay.ConnectionProblem usbNotListed = null;
        java.lang.String strSubstringAfter$default = kotlin.text.StringsKt.substringAfter$default(token, ':', (java.lang.String) null, 2, (java.lang.Object) null);
        java.lang.String strSubstringBefore$default = kotlin.text.StringsKt.substringBefore$default(token, ':', (java.lang.String) null, 2, (java.lang.Object) null);
        int iHashCode = strSubstringBefore$default.hashCode();
        if (iHashCode != -1897184643) {
            if (iHashCode != 116100) {
                if (iHashCode == 94434409 && strSubstringBefore$default.equals("cause")) {
                    java.util.Iterator it = com.shilapi.xcertplay.orchestration.ConnectionFailureCause.getEntries().iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                    } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.orchestration.ConnectionFailureCause) next2).name(), strSubstringAfter$default));
                    com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCause = (com.shilapi.xcertplay.orchestration.ConnectionFailureCause) next2;
                    return connectionFailureCause != null ? new com.shilapi.xcertplay.ConnectionProblem.Cause(connectionFailureCause) : null;
                }
            } else if (strSubstringBefore$default.equals("usb")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(strSubstringAfter$default, "none")) {
                    usbNotListed = new com.shilapi.xcertplay.ConnectionProblem.UsbNotListed(false);
                } else if (kotlin.jvm.internal.Intrinsics.areEqual(strSubstringAfter$default, "other")) {
                    usbNotListed = new com.shilapi.xcertplay.ConnectionProblem.UsbNotListed(true);
                }
                return usbNotListed;
            }
        } else if (strSubstringBefore$default.equals("startup")) {
            java.util.Iterator it2 = com.shilapi.xcertplay.network.WirelessStartupFailure.getEntries().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.network.WirelessStartupFailure) next).name(), strSubstringAfter$default));
            com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailure = (com.shilapi.xcertplay.network.WirelessStartupFailure) next;
            return wirelessStartupFailure != null ? new com.shilapi.xcertplay.ConnectionProblem.Startup(wirelessStartupFailure) : null;
        }
        return null;
    }

    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return context.getSharedPreferences(PREFS, 0);
    }
}
