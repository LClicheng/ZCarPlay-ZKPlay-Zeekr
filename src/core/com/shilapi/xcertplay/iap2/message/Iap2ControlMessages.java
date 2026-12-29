package com.shilapi.xcertplay.iap2.message;

/* JADX INFO: compiled from: Iap2Messages.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0002\u0010\rJ\u0006\u0010\u000e\u001a\u00020\u0005J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/iap2/message/Iap2ControlMessages;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "powerSourceUpdate", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "availableCurrentMilliAmps", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "charging", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "availableSiphoningCurrentMilliAmps", "reserveCurrentMilliAmps", "maxNonSiphoningCurrentExceeded", "(ILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "startNowPlayingUpdates", "subscriptions", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "locationInformation", "nmeaSentence", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2ControlMessages {
    public static final com.shilapi.xcertplay.iap2.message.Iap2ControlMessages INSTANCE = new com.shilapi.xcertplay.iap2.message.Iap2ControlMessages();

    private Iap2ControlMessages() {
    }

    public static /* synthetic */ com.shilapi.xcertplay.iap2.wire.Iap2Frame powerSourceUpdate$default(com.shilapi.xcertplay.iap2.message.Iap2ControlMessages iap2ControlMessages, int i, java.lang.Boolean bool, java.lang.Integer num, java.lang.Integer num2, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            bool = null;
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            num2 = null;
        }
        if ((i2 & 16) != 0) {
            z = false;
        }
        return iap2ControlMessages.fpPowerOriginPatch(i, bool, num, num2, z);
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpPowerOriginPatch(int i, java.lang.Boolean bool, java.lang.Integer num, java.lang.Integer num2, boolean z) {
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchPatch2());
        iap2BodyBuilderOf.u16(0, i);
        iap2BodyBuilderOf.fpOpOptionalU8(1, bool != null ? java.lang.Integer.valueOf(bool.booleanValue() ? 1 : 0) : null);
        iap2BodyBuilderOf.fpOpOptionalU16(3, num);
        iap2BodyBuilderOf.fpOpOptionalU16(4, num2);
        iap2BodyBuilderOf.fpOpOptionalVoid(5, z);
        return iap2BodyBuilderOf.build();
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpLaunchNowPlayingUpdates() {
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchUpdatesImpl());
        iap2BodyBuilderOf.group(0, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.message.Iap2ControlMessages$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.iap2.message.Iap2ControlMessages.startNowPlayingUpdates$lambda$5$lambda$2((com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj);
            }
        });
        iap2BodyBuilderOf.group(1, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.message.Iap2ControlMessages$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.iap2.message.Iap2ControlMessages.startNowPlayingUpdates$lambda$5$lambda$4((com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj);
            }
        });
        return iap2BodyBuilderOf.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startNowPlayingUpdates$lambda$5$lambda$2(com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
        java.util.Iterator it = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{0, 1, 4, 6, 12, 26}).iterator();
        while (it.hasNext()) {
            iap2BodyBuilder.m534void(((java.lang.Number) it.next()).intValue());
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startNowPlayingUpdates$lambda$5$lambda$4(com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
        java.util.Iterator it = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{0, 1, 7}).iterator();
        while (it.hasNext()) {
            iap2BodyBuilder.m534void(((java.lang.Number) it.next()).intValue());
        }
        return kotlin.Unit.INSTANCE;
    }

    public final java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Frame> fpOpSubscriptions() {
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchUpdatesStep());
        iap2BodyBuilderOf.u16(0, 42);
        iap2BodyBuilderOf.m534void(1);
        iap2BodyBuilderOf.m534void(2);
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages2 = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf2 = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchUpdatesFlow());
        iap2BodyBuilderOf2.m534void(4);
        iap2BodyBuilderOf2.m534void(5);
        iap2BodyBuilderOf2.m534void(6);
        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages3 = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf3 = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchUpdatesCore());
        iap2BodyBuilderOf3.m534void(0);
        iap2BodyBuilderOf3.m534void(4);
        iap2BodyBuilderOf3.m534void(5);
        kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages4 = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf4 = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchUpdates());
        iap2BodyBuilderOf4.m534void(0);
        iap2BodyBuilderOf4.m534void(1);
        iap2BodyBuilderOf4.m534void(2);
        iap2BodyBuilderOf4.m534void(3);
        iap2BodyBuilderOf4.m534void(4);
        iap2BodyBuilderOf4.m534void(11);
        kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
        return kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.wire.Iap2Frame[]{fpLaunchNowPlayingUpdates(), iap2BodyBuilderOf.build(), iap2BodyBuilderOf2.build(), iap2BodyBuilderOf3.build(), iap2BodyBuilderOf4.build()});
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpGeoInformation(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "nmeaSentence");
        if (str.length() <= 0) {
            throw new java.lang.IllegalArgumentException("NMEA sentence must not be empty".toString());
        }
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchInformationCore());
        iap2BodyBuilderOf.string(0, str);
        return iap2BodyBuilderOf.build();
    }
}
