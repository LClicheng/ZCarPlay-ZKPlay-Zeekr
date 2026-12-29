package com.shilapi.xcertplay.location;

/* JADX INFO: compiled from: AndroidCarPlayLocationProvider.kt */
@kotlin.Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/shilapi/xcertplay/location/AndroidCarPlayLocationProvider$gnssStatusListener$1", "Landroid/location/GnssStatus$Callback;", "onSatelliteStatusChanged", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "status", "Landroid/location/GnssStatus;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AndroidCarPlayLocationProvider$gnssStatusListener$1 extends android.location.GnssStatus.Callback {
    final /* synthetic */ com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider this$0;

    AndroidCarPlayLocationProvider$gnssStatusListener$1(com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider androidCarPlayLocationProvider) {
        this.this$0 = androidCarPlayLocationProvider;
    }

    @Override // android.location.GnssStatus.Callback
    public void onSatelliteStatusChanged(final android.location.GnssStatus status) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(status, "status");
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, status.getSatelliteCount());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : iterableUntil) {
            if (status.usedInFix(((java.lang.Number) obj).intValue())) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        this.this$0.satellitesUsed = arrayList2.size();
        this.this$0.satellitesAtMillis = java.lang.System.nanoTime() / 1000000;
        com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider androidCarPlayLocationProvider = this.this$0;
        final java.util.ArrayList arrayList3 = arrayList2;
        java.util.Set setEntrySet = kotlin.collections.MapsKt.toSortedMap(kotlin.collections.GroupingKt.eachCount(new kotlin.collections.Grouping<java.lang.Integer, java.lang.Integer>() { // from class: com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider$gnssStatusListener$1$onSatelliteStatusChanged$$inlined$groupingBy$1
            public java.util.Iterator<java.lang.Integer> sourceIterator() {
                return arrayList3.iterator();
            }

            public java.lang.Integer keyOf(java.lang.Integer element) {
                return java.lang.Integer.valueOf(status.getConstellationType(element.intValue()));
            }
        })).entrySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        final com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider androidCarPlayLocationProvider2 = this.this$0;
        java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(setEntrySet, ",", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider$gnssStatusListener$1$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider$gnssStatusListener$1.onSatelliteStatusChanged$lambda$1(androidCarPlayLocationProvider2, (java.util.Map.Entry) obj2);
            }
        }, 30, (java.lang.Object) null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = "none";
        }
        androidCarPlayLocationProvider.constellationsUsed = strJoinToString$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence onSatelliteStatusChanged$lambda$1(com.shilapi.xcertplay.location.AndroidCarPlayLocationProvider androidCarPlayLocationProvider, java.util.Map.Entry entry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, "<destruct>");
        java.lang.Integer num = (java.lang.Integer) entry.getKey();
        java.lang.Integer num2 = (java.lang.Integer) entry.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(num);
        return androidCarPlayLocationProvider.fpConstellationTag(num.intValue()) + "=" + num2;
    }
}
