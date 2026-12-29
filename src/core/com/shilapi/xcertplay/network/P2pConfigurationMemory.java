package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: P2pConfigurationMemory.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u0004\u0018\u00010\nJ%\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\nR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pConfigurationMemory;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "read", "Lcom/shilapi/xcertplay/network/P2pConfigurationMemory$Record;", "remember", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "request", "Lcom/shilapi/xcertplay/network/P2pCreationRequest;", "actualMHz", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stationMHz", "(Lcom/shilapi/xcertplay/network/P2pCreationRequest;ILjava/lang/Integer;)Z", "forget", "record", "Record", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class P2pConfigurationMemory {
    private final android.content.SharedPreferences prefs;

    public P2pConfigurationMemory(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences("carplay_wifi_p2p_success", 0);
    }

    /* JADX INFO: compiled from: P2pConfigurationMemory.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pConfigurationMemory$Record;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "encoded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "request", "Lcom/shilapi/xcertplay/network/P2pCreationRequest;", "stationMHz", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Lcom/shilapi/xcertplay/network/P2pCreationRequest;Ljava/lang/Integer;)V", "getEncoded", "()Ljava/lang/String;", "getRequest", "()Lcom/shilapi/xcertplay/network/P2pCreationRequest;", "getStationMHz", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Lcom/shilapi/xcertplay/network/P2pCreationRequest;Ljava/lang/Integer;)Lcom/shilapi/xcertplay/network/P2pConfigurationMemory$Record;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Record {
        private final java.lang.String encoded;
        private final com.shilapi.xcertplay.network.P2pCreationRequest request;
        private final java.lang.Integer stationMHz;

        public static /* synthetic */ com.shilapi.xcertplay.network.P2pConfigurationMemory.Record copy$default(com.shilapi.xcertplay.network.P2pConfigurationMemory.Record record, java.lang.String str, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest, java.lang.Integer num, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = record.encoded;
            }
            if ((i & 2) != 0) {
                p2pCreationRequest = record.request;
            }
            if ((i & 4) != 0) {
                num = record.stationMHz;
            }
            return record.copy(str, p2pCreationRequest, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getEncoded() {
            return this.encoded;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.network.P2pCreationRequest getRequest() {
            return this.request;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.Integer getStationMHz() {
            return this.stationMHz;
        }

        public final com.shilapi.xcertplay.network.P2pConfigurationMemory.Record copy(java.lang.String encoded, com.shilapi.xcertplay.network.P2pCreationRequest request, java.lang.Integer stationMHz) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(encoded, "encoded");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
            return new com.shilapi.xcertplay.network.P2pConfigurationMemory.Record(encoded, request, stationMHz);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.P2pConfigurationMemory.Record)) {
                return false;
            }
            com.shilapi.xcertplay.network.P2pConfigurationMemory.Record record = (com.shilapi.xcertplay.network.P2pConfigurationMemory.Record) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.encoded, record.encoded) && kotlin.jvm.internal.Intrinsics.areEqual(this.request, record.request) && kotlin.jvm.internal.Intrinsics.areEqual(this.stationMHz, record.stationMHz);
        }

        public int hashCode() {
            int iHashCode = ((this.encoded.hashCode() * 31) + this.request.hashCode()) * 31;
            java.lang.Integer num = this.stationMHz;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public java.lang.String toString() {
            return "Record(encoded=" + this.encoded + ", request=" + this.request + ", stationMHz=" + this.stationMHz + ")";
        }

        public Record(java.lang.String str, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest, java.lang.Integer num) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "encoded");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2pCreationRequest, "request");
            this.encoded = str;
            this.request = p2pCreationRequest;
            this.stationMHz = num;
        }

        public final java.lang.Integer fpFetchStationMHz() {
            return this.stationMHz;
        }

        public final java.lang.String getEncoded() {
            return this.encoded;
        }

        public final com.shilapi.xcertplay.network.P2pCreationRequest getRequest() {
            return this.request;
        }
    }

    public final com.shilapi.xcertplay.network.P2pConfigurationMemory.Record read() {
        java.lang.Object obj;
        com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequestFpOpRememberedFrequency;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.P2pConfigurationMemory p2pConfigurationMemory = this;
            java.lang.String string = this.prefs.getString("confirmed", null);
            if (string == null) {
                return null;
            }
            java.util.List listSplit$default = kotlin.text.StringsKt.split$default(string, new char[]{'|'}, false, 0, 6, (java.lang.Object) null);
            if (listSplit$default.size() != 5) {
                return null;
            }
            int i = java.lang.Integer.parseInt((java.lang.String) listSplit$default.get(1));
            java.lang.String str = (java.lang.String) listSplit$default.get(0);
            if (kotlin.jvm.internal.Intrinsics.areEqual(str, com.shilapi.xcertplay.AppLocale.SYSTEM)) {
                if (i != 0) {
                    return null;
                }
                p2pCreationRequestFpOpRememberedFrequency = new com.shilapi.xcertplay.network.P2pCreationRequest(com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT, null, 2, null);
            } else if (!kotlin.jvm.internal.Intrinsics.areEqual(str, "frequency") || (p2pCreationRequestFpOpRememberedFrequency = com.shilapi.xcertplay.network.P2pStartupRecovery.INSTANCE.fpOpRememberedFrequency(i)) == null) {
                return null;
            }
            if (com.shilapi.xcertplay.network.WirelessHotspotManagerKt.fpWlanFrequencyMhzToCh(java.lang.Integer.parseInt((java.lang.String) listSplit$default.get(2))) == null) {
                return null;
            }
            java.util.UUID.fromString((java.lang.String) listSplit$default.get(4));
            java.lang.Integer numValueOf = java.lang.Integer.valueOf(java.lang.Integer.parseInt((java.lang.String) listSplit$default.get(3)));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            obj = kotlin.Result.constructor-impl(new com.shilapi.xcertplay.network.P2pConfigurationMemory.Record(string, p2pCreationRequestFpOpRememberedFrequency, numValueOf));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return (com.shilapi.xcertplay.network.P2pConfigurationMemory.Record) (kotlin.Result.isFailure-impl(obj) ? null : obj);
    }

    public final boolean fpMemo(com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest, int i, java.lang.Integer num) {
        boolean zCommit;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2pCreationRequest, "request");
        java.lang.String str = p2pCreationRequest.getMode() == com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT ? com.shilapi.xcertplay.AppLocale.SYSTEM : "frequency";
        java.lang.Integer numFpFetchFrequencyMHz = p2pCreationRequest.fpFetchFrequencyMHz();
        int iIntValue = numFpFetchFrequencyMHz != null ? numFpFetchFrequencyMHz.intValue() : 0;
        int iIntValue2 = num != null ? num.intValue() : 0;
        java.lang.String str2 = str + "|" + iIntValue + "|" + i + "|" + iIntValue2 + "|" + java.util.UUID.randomUUID();
        android.content.SharedPreferences sharedPreferences = this.prefs;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sharedPreferences, "prefs");
        synchronized (sharedPreferences) {
            zCommit = this.prefs.edit().putString("confirmed", str2).commit();
        }
        return zCommit;
    }

    public final boolean fpEvict(com.shilapi.xcertplay.network.P2pConfigurationMemory.Record record) {
        java.lang.Object obj;
        boolean zCommit;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(record, "record");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.P2pConfigurationMemory p2pConfigurationMemory = this;
            android.content.SharedPreferences sharedPreferences = this.prefs;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sharedPreferences, "prefs");
            synchronized (sharedPreferences) {
                zCommit = !kotlin.jvm.internal.Intrinsics.areEqual(this.prefs.getString("confirmed", null), record.getEncoded()) ? false : this.prefs.edit().remove("confirmed").commit();
            }
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(zCommit));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }
}
