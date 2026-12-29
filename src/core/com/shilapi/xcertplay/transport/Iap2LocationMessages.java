package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2LocationClient.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LocationMessages;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "START_LOCATION_INFORMATION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "LOCATION_INFORMATION", "STOP_LOCATION_INFORMATION", "VEHICLE_SPEED_DATA", "requestedComponents", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "sentences", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nmea", "sentences$shared", "locationInformation", "nmeaSentence", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2LocationMessages {
    public static final com.shilapi.xcertplay.transport.Iap2LocationMessages INSTANCE = new com.shilapi.xcertplay.transport.Iap2LocationMessages();
    public static final int LOCATION_INFORMATION = 65531;
    public static final int START_LOCATION_INFORMATION = 65530;
    public static final int STOP_LOCATION_INFORMATION = 65532;
    public static final int VEHICLE_SPEED_DATA = 4;

    private Iap2LocationMessages() {
    }

    public final java.util.Set<java.lang.Integer> fpOpRequestedComponents(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "frame");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.transport.Iap2LocationMessages iap2LocationMessages = this;
            java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> listAsList = iap2Frame.body().asList();
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listAsList, 10));
            java.util.Iterator<T> it = listAsList.iterator();
            while (it.hasNext()) {
                arrayList.add(java.lang.Integer.valueOf(((com.shilapi.xcertplay.iap2.wire.Iap2Parameter) it.next()).getId()));
            }
            obj = kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.toSortedSet(arrayList));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.util.Set setEmptySet = kotlin.collections.SetsKt.emptySet();
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = setEmptySet;
        }
        return (java.util.Set) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sentences$lambda$2(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return !kotlin.text.StringsKt.isBlank(str);
    }

    public final java.util.List<java.lang.String> sentences$shared(java.lang.String nmea) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nmea, "nmea");
        return kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.filter(new kotlin.text.Regex("(?<=\\n)").splitToSequence(nmea, 0), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2LocationMessages$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.Iap2LocationMessages.sentences$lambda$2((java.lang.String) obj));
            }
        }));
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpGeoInformation(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "nmeaSentence");
        if (str.length() <= 0) {
            throw new java.lang.IllegalArgumentException("NMEA sentence must not be empty".toString());
        }
        if (sentences$shared(str).size() != 1) {
            throw new java.lang.IllegalArgumentException("One NMEA sentence per LocationInformation message".toString());
        }
        return com.shilapi.xcertplay.iap2.message.Iap2ControlMessages.INSTANCE.fpGeoInformation(str);
    }
}
