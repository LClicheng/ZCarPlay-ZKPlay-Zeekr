package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2IdentificationClient.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2IdentificationClient;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/iap2/session/Iap2Session;", "<init>", "(Lcom/shilapi/xcertplay/iap2/session/Iap2Session;)V", "identify", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "config", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onProgress", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2IdentificationClient {
    private static final int ACCESSORY_WIFI_CONFIGURATION_INFORMATION = 22275;
    private static final long DEFAULT_TIMEOUT_MILLIS = 10000;
    public static final int IDENTIFICATION_ACCEPTED = 7426;
    public static final int IDENTIFICATION_INFORMATION = 7425;
    public static final int IDENTIFICATION_REJECTED = 7427;
    private static final int LOCATION_INFORMATION = 65531;
    private static final long MAXIMUM_TIMEOUT_MILLIS = 300000;
    private static final int MAX_REJECTED_MESSAGE_IDS = 32;
    private static final long NANOS_PER_MILLISECOND = 1000000;
    public static final int START_IDENTIFICATION = 7424;
    private static final int START_LOCATION_INFORMATION = 65530;
    private static final int STOP_LOCATION_INFORMATION = 65532;
    private final com.shilapi.xcertplay.iap2.session.Iap2Session session;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.Iap2IdentificationClient.Companion INSTANCE = new com.shilapi.xcertplay.transport.Iap2IdentificationClient.Companion(null);
    private static final int POWER_SOURCE_UPDATE = 44547;
    private static final int CARPLAY_START_SESSION = 17153;
    private static final int[] MESSAGES_SENT_BY_ACCESSORY = {43521, 43523, 20480, 20482, 20992, 20995, 44544, 44546, 16727, 16729, 16724, 16726, POWER_SOURCE_UPDATE, CARPLAY_START_SESSION};
    private static final int CARPLAY_AVAILABILITY = 17152;
    private static final int[] MESSAGES_RECEIVED_FROM_PHONE = {43520, 43522, 43524, 43525, 59904, 59905, 20481, com.shilapi.xcertplay.hud.RouteGuidanceState.ROUTE_GUIDANCE_UPDATE, com.shilapi.xcertplay.hud.RouteGuidanceState.ROUTE_GUIDANCE_MANEUVER_UPDATE, 20996, 44545, 16728, com.shilapi.xcertplay.hud.CarPlayCallState.CALL_STATE_UPDATE, CARPLAY_AVAILABILITY};
    private static final java.util.Set<java.lang.Integer> MESSAGE_LIST_PARAMETERS = kotlin.collections.SetsKt.setOf(new java.lang.Integer[]{6, 7});
    private static final java.util.Set<java.lang.Integer> AUTHENTICATION_MESSAGES = kotlin.collections.SetsKt.setOf(new java.lang.Integer[]{43520, 43521, 43522, 43523, 43524, 43525});
    private static final int[] WIRELESS_PHONE_MESSAGES = {19981, 19982, 22274};

    public Iap2IdentificationClient(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Session, "session");
        this.session = iap2Session;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void identify$default(com.shilapi.xcertplay.transport.Iap2IdentificationClient iap2IdentificationClient, com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, long j, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) throws com.shilapi.xcertplay.transport.Iap2IdentificationException, com.shilapi.xcertplay.transport.IphoneUsbException {
        if ((i & 2) != 0) {
            j = 10000;
        }
        if ((i & 4) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2IdentificationClient$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.transport.Iap2IdentificationClient.identify$lambda$0((java.lang.String) obj2);
                }
            };
        }
        iap2IdentificationClient.fpOpIdentify(iap2IdentificationConfig, j, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit identify$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final void fpOpIdentify(com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, long j, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) throws com.shilapi.xcertplay.transport.Iap2IdentificationException, com.shilapi.xcertplay.transport.IphoneUsbException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2IdentificationConfig, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onProgress");
        INSTANCE.exchange$shared(new com.shilapi.xcertplay.transport.Iap2IdentificationClient$identify$2(this.session), new com.shilapi.xcertplay.transport.Iap2IdentificationClient$identify$3(this.session), new com.shilapi.xcertplay.transport.Iap2IdentificationClient$identify$4(this.session), iap2IdentificationConfig, j, function1);
    }

    /* JADX INFO: compiled from: Iap2IdentificationClient.kt */
    @kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ju\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00072\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0007H\u0000¢\u0006\u0002\b\u0013J\u0015\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000bH\u0000¢\u0006\u0002\b J \u0010!\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020\u0015H\u0002J\u0019\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010(*\u00020\u001eH\u0000¢\u0006\u0002\b)J\u001e\u0010*\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00150(J\u0010\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\bH\u0002R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\u00150(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u00150(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2IdentificationClient$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "exchange", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "awaitReady", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "recv", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "send", "Lkotlin/Function2;", "config", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "timeoutMillis", "onProgress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "exchange$shared", "START_IDENTIFICATION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "IDENTIFICATION_INFORMATION", "IDENTIFICATION_ACCEPTED", "IDENTIFICATION_REJECTED", "DEFAULT_TIMEOUT_MILLIS", "MAXIMUM_TIMEOUT_MILLIS", "NANOS_PER_MILLISECOND", "MAX_REJECTED_MESSAGE_IDS", "identificationRejection", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationException$Rejected;", "frame", "identificationRejection$shared", "rejectedMessageList", "Lcom/shilapi/xcertplay/transport/Iap2RejectedMessageList;", "parameters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/iap2/wire/Iap2Parameter;", "id", "omittableMessages", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "omittableMessages$shared", "identificationInformation", "omitted", "remainingMillis", "deadlineNanos", "MESSAGES_SENT_BY_ACCESSORY", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MESSAGES_RECEIVED_FROM_PHONE", "MESSAGE_LIST_PARAMETERS", "AUTHENTICATION_MESSAGES", "POWER_SOURCE_UPDATE", "CARPLAY_AVAILABILITY", "CARPLAY_START_SESSION", "ACCESSORY_WIFI_CONFIGURATION_INFORMATION", "LOCATION_INFORMATION", "START_LOCATION_INFORMATION", "STOP_LOCATION_INFORMATION", "WIRELESS_PHONE_MESSAGES", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void exchange$shared(kotlin.jvm.functions.Function1<? super java.lang.Long, java.lang.Boolean> awaitReady, kotlin.jvm.functions.Function1<? super java.lang.Long, com.shilapi.xcertplay.iap2.wire.Iap2Frame> recv, kotlin.jvm.functions.Function2<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, ? super java.lang.Long, kotlin.Unit> send, com.shilapi.xcertplay.transport.Iap2IdentificationConfig config, long timeoutMillis, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onProgress) throws com.shilapi.xcertplay.transport.Iap2IdentificationException.UnexpectedMessage, com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut, com.shilapi.xcertplay.transport.Iap2IdentificationException.Rejected {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(awaitReady, "awaitReady");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(recv, "recv");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(send, "send");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onProgress, "onProgress");
            if (1 > timeoutMillis || timeoutMillis >= 300001) {
                throw new java.lang.IllegalArgumentException("timeoutMillis must be in 1..300000".toString());
            }
            long jNanoTime = java.lang.System.nanoTime() + (timeoutMillis * 1000000);
            if (!((java.lang.Boolean) awaitReady.invoke(java.lang.Long.valueOf(fpRemainingMs(jNanoTime)))).booleanValue()) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("Timed out waiting for iAP2 control session readiness", null, 2, null);
            }
            java.util.Set<java.lang.Integer> setOmittableMessages$shared = null;
            while (true) {
                com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame = (com.shilapi.xcertplay.iap2.wire.Iap2Frame) recv.invoke(java.lang.Long.valueOf(fpRemainingMs(jNanoTime)));
                if (iap2Frame == null) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("Timed out waiting for iAP2 identification", null, 2, null);
                }
                int messageId = iap2Frame.getMessageId();
                if (messageId == 7424) {
                    send.invoke(fpOpIdentificationInformation(config, setOmittableMessages$shared == null ? kotlin.collections.SetsKt.emptySet() : setOmittableMessages$shared), java.lang.Long.valueOf(fpRemainingMs(jNanoTime)));
                } else {
                    if (messageId == 7426) {
                        return;
                    }
                    if (messageId == 7427) {
                        com.shilapi.xcertplay.transport.Iap2IdentificationException.Rejected rejectedIdentificationRejection$shared = identificationRejection$shared(iap2Frame);
                        if (setOmittableMessages$shared != null) {
                            throw rejectedIdentificationRejection$shared;
                        }
                        setOmittableMessages$shared = omittableMessages$shared(rejectedIdentificationRejection$shared);
                        if (setOmittableMessages$shared != null) {
                            onProgress.invoke("iap2 identification retry without unsupported messages " + com.shilapi.xcertplay.transport.Iap2IdentificationClientKt.fpOpHexadecimalIds(kotlin.collections.CollectionsKt.sorted(setOmittableMessages$shared)));
                            send.invoke(fpOpIdentificationInformation(config, setOmittableMessages$shared), java.lang.Long.valueOf(fpRemainingMs(jNanoTime)));
                        } else {
                            throw rejectedIdentificationRejection$shared;
                        }
                    } else {
                        throw new com.shilapi.xcertplay.transport.Iap2IdentificationException.UnexpectedMessage(iap2Frame.getMessageId());
                    }
                }
            }
        }

        public final com.shilapi.xcertplay.transport.Iap2IdentificationException.Rejected identificationRejection$shared(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
            java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> list = com.shilapi.xcertplay.iap2.body.Iap2BodyReader.INSTANCE.of(frame).list();
            java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
            java.util.Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(java.lang.Integer.valueOf(((com.shilapi.xcertplay.iap2.wire.Iap2Parameter) it.next()).getId()));
            }
            return new com.shilapi.xcertplay.transport.Iap2IdentificationException.Rejected(linkedHashSet, fpRejectedPacketCatalog(list, 6), fpRejectedPacketCatalog(list, 7));
        }

        private final com.shilapi.xcertplay.transport.Iap2RejectedMessageList fpRejectedPacketCatalog(java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> list, int i) {
            int i2;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : list) {
                if (((com.shilapi.xcertplay.iap2.wire.Iap2Parameter) obj).getId() == i) {
                    arrayList.add(obj);
                }
            }
            java.util.ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                return null;
            }
            java.util.ArrayList arrayList3 = new java.util.ArrayList(32);
            java.util.Iterator it = arrayList2.iterator();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (it.hasNext()) {
                byte[] payload = ((com.shilapi.xcertplay.iap2.wire.Iap2Parameter) it.next()).getPayload();
                if (payload.length == 0) {
                    i3++;
                } else if (payload.length % 2 != 0) {
                    i4++;
                } else {
                    int progressionLastElement = kotlin.internal.ProgressionUtilKt.getProgressionLastElement(0, payload.length - 1, 2);
                    if (progressionLastElement >= 0) {
                        while (true) {
                            if (arrayList3.size() < 32) {
                                arrayList3.add(java.lang.Integer.valueOf(((payload[i2] & 255) << 8) | (payload[i2 + 1] & 255)));
                            } else {
                                i5++;
                            }
                            i2 = i2 != progressionLastElement ? i2 + 2 : 0;
                        }
                    }
                }
            }
            return new com.shilapi.xcertplay.transport.Iap2RejectedMessageList(kotlin.collections.CollectionsKt.toList(arrayList3), arrayList2.size(), i3, i4, i5);
        }

        public final java.util.Set<java.lang.Integer> omittableMessages$shared(com.shilapi.xcertplay.transport.Iap2IdentificationException.Rejected rejected) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rejected, "<this>");
            if (!rejected.fpFetchParameterIds().isEmpty() && com.shilapi.xcertplay.transport.Iap2IdentificationClient.MESSAGE_LIST_PARAMETERS.containsAll(rejected.fpFetchParameterIds())) {
                java.util.List<com.shilapi.xcertplay.transport.Iap2RejectedMessageList> listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(new com.shilapi.xcertplay.transport.Iap2RejectedMessageList[]{rejected.getUnsupportedMessagesSent(), rejected.getUnsupportedMessagesReceived()});
                if (!(listListOfNotNull instanceof java.util.Collection) || !listListOfNotNull.isEmpty()) {
                    for (com.shilapi.xcertplay.transport.Iap2RejectedMessageList iap2RejectedMessageList : listListOfNotNull) {
                        if (iap2RejectedMessageList.fpFetchMalformedPayloadTally() > 0 || iap2RejectedMessageList.fpFetchOmittedPacketTally() > 0) {
                            return null;
                        }
                    }
                }
                java.util.ArrayList arrayList = new java.util.ArrayList();
                java.util.Iterator it = listListOfNotNull.iterator();
                while (it.hasNext()) {
                    kotlin.collections.CollectionsKt.addAll(arrayList, ((com.shilapi.xcertplay.transport.Iap2RejectedMessageList) it.next()).fpFetchPacketIds());
                }
                java.util.Set<java.lang.Integer> set = kotlin.collections.CollectionsKt.toSet(arrayList);
                if (!set.isEmpty()) {
                    java.util.Set<java.lang.Integer> set2 = set;
                    if ((set2 instanceof java.util.Collection) && set2.isEmpty()) {
                        return set;
                    }
                    java.util.Iterator<T> it2 = set2.iterator();
                    while (it2.hasNext()) {
                        if (com.shilapi.xcertplay.transport.Iap2IdentificationClient.AUTHENTICATION_MESSAGES.contains(java.lang.Integer.valueOf(((java.lang.Number) it2.next()).intValue()))) {
                        }
                    }
                    return set;
                }
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.iap2.wire.Iap2Frame identificationInformation$default(com.shilapi.xcertplay.transport.Iap2IdentificationClient.Companion companion, com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, java.util.Set set, int i, java.lang.Object obj) {
            if ((i & 2) != 0) {
                set = kotlin.collections.SetsKt.emptySet();
            }
            return companion.fpOpIdentificationInformation(iap2IdentificationConfig, set);
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpOpIdentificationInformation(final com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, java.util.Set<java.lang.Integer> set) {
            java.util.List listPlus;
            java.util.List listPlus2;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2IdentificationConfig, "config");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "omitted");
            final com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentificationFpFetchRadio = iap2IdentificationConfig.fpFetchRadio();
            int[] iArrPlus = iap2IdentificationConfig.fpFetchGeoInformationEnabled() ? kotlin.collections.ArraysKt.plus(com.shilapi.xcertplay.transport.Iap2IdentificationClient.MESSAGES_SENT_BY_ACCESSORY, 65531) : com.shilapi.xcertplay.transport.Iap2IdentificationClient.MESSAGES_SENT_BY_ACCESSORY;
            int[] iArrPlus2 = iap2IdentificationConfig.fpFetchGeoInformationEnabled() ? kotlin.collections.ArraysKt.plus(kotlin.collections.ArraysKt.plus(com.shilapi.xcertplay.transport.Iap2IdentificationClient.MESSAGES_RECEIVED_FROM_PHONE, 65530), 65532) : com.shilapi.xcertplay.transport.Iap2IdentificationClient.MESSAGES_RECEIVED_FROM_PHONE;
            if (iap2IdentificationConfig.fpFetchCarStateEnabled()) {
                iArrPlus = kotlin.collections.ArraysKt.plus(iArrPlus, com.shilapi.xcertplay.transport.Iap2VehicleStatus.VEHICLE_STATUS_UPDATE);
                iArrPlus2 = kotlin.collections.ArraysKt.plus(iArrPlus2, new int[]{com.shilapi.xcertplay.transport.Iap2VehicleStatus.START_VEHICLE_STATUS_UPDATES, com.shilapi.xcertplay.transport.Iap2VehicleStatus.STOP_VEHICLE_STATUS_UPDATES});
            }
            com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
            com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpFetchInformation());
            iap2BodyBuilderOf.string(0, iap2IdentificationConfig.getName());
            iap2BodyBuilderOf.string(1, iap2IdentificationConfig.fpFetchModelIdentifier());
            iap2BodyBuilderOf.string(2, iap2IdentificationConfig.getManufacturer());
            iap2BodyBuilderOf.string(3, iap2IdentificationConfig.getSerialNumber());
            iap2BodyBuilderOf.string(4, iap2IdentificationConfig.fpFetchFirmwareRev());
            iap2BodyBuilderOf.string(5, iap2IdentificationConfig.fpFetchHardwareRev());
            if (iap2WirelessIdentificationFpFetchRadio == null) {
                listPlus = kotlin.collections.ArraysKt.asIterable(iArrPlus);
            } else {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (int i : iArrPlus) {
                    if (i != com.shilapi.xcertplay.transport.Iap2IdentificationClient.POWER_SOURCE_UPDATE) {
                        arrayList.add(java.lang.Integer.valueOf(i));
                    }
                }
                listPlus = kotlin.collections.CollectionsKt.plus(kotlin.collections.ArraysKt.asIterable(kotlin.collections.CollectionsKt.toIntArray(arrayList)), java.lang.Integer.valueOf(com.shilapi.xcertplay.transport.Iap2IdentificationClient.ACCESSORY_WIFI_CONFIGURATION_INFORMATION));
            }
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            for (java.lang.Object obj : listPlus) {
                if (!set.contains(java.lang.Integer.valueOf(((java.lang.Number) obj).intValue()))) {
                    arrayList2.add(obj);
                }
            }
            iap2BodyBuilderOf.fpU16Catalog(6, arrayList2);
            if (iap2WirelessIdentificationFpFetchRadio != null) {
                listPlus2 = kotlin.collections.CollectionsKt.plus(kotlin.collections.ArraysKt.asIterable(iArrPlus2), kotlin.collections.ArraysKt.asIterable(com.shilapi.xcertplay.transport.Iap2IdentificationClient.WIRELESS_PHONE_MESSAGES));
            } else {
                listPlus2 = kotlin.collections.ArraysKt.asIterable(iArrPlus2);
            }
            java.util.ArrayList arrayList3 = new java.util.ArrayList();
            for (java.lang.Object obj2 : listPlus2) {
                if (!set.contains(java.lang.Integer.valueOf(((java.lang.Number) obj2).intValue()))) {
                    arrayList3.add(obj2);
                }
            }
            iap2BodyBuilderOf.fpU16Catalog(7, arrayList3);
            iap2BodyBuilderOf.u8(8, iap2WirelessIdentificationFpFetchRadio == null ? 2 : 0);
            iap2BodyBuilderOf.u16(9, 20);
            iap2BodyBuilderOf.group(10, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2IdentificationClient$Companion$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj3) {
                    return com.shilapi.xcertplay.transport.Iap2IdentificationClient.Companion.identificationInformation$lambda$15$lambda$9(iap2IdentificationConfig, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj3);
                }
            });
            iap2BodyBuilderOf.string(12, iap2IdentificationConfig.getLanguage());
            iap2BodyBuilderOf.strings(13, kotlin.collections.CollectionsKt.listOf(iap2IdentificationConfig.getLanguage()));
            if (iap2WirelessIdentificationFpFetchRadio == null) {
                iap2BodyBuilderOf.group(16, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2IdentificationClient$Companion$$ExternalSyntheticLambda1
                    public final java.lang.Object invoke(java.lang.Object obj3) {
                        return com.shilapi.xcertplay.transport.Iap2IdentificationClient.Companion.identificationInformation$lambda$15$lambda$10(iap2IdentificationConfig, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj3);
                    }
                });
            } else {
                iap2BodyBuilderOf.group(17, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2IdentificationClient$Companion$$ExternalSyntheticLambda2
                    public final java.lang.Object invoke(java.lang.Object obj3) {
                        return com.shilapi.xcertplay.transport.Iap2IdentificationClient.Companion.identificationInformation$lambda$15$lambda$11(iap2WirelessIdentificationFpFetchRadio, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj3);
                    }
                });
                iap2BodyBuilderOf.group(24, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2IdentificationClient$Companion$$ExternalSyntheticLambda3
                    public final java.lang.Object invoke(java.lang.Object obj3) {
                        return com.shilapi.xcertplay.transport.Iap2IdentificationClient.Companion.identificationInformation$lambda$15$lambda$12(iap2WirelessIdentificationFpFetchRadio, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj3);
                    }
                });
            }
            if (iap2IdentificationConfig.fpFetchCarStateEnabled()) {
                com.shilapi.xcertplay.transport.Iap2VehicleStatus.INSTANCE.fpElectricCarComponents(iap2BodyBuilderOf, iap2IdentificationConfig.getManufacturer(), iap2IdentificationConfig.fpFetchChargingConnectors());
            }
            if (iap2IdentificationConfig.fpFetchGeoInformationEnabled()) {
                iap2BodyBuilderOf.group(22, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2IdentificationClient$Companion$$ExternalSyntheticLambda4
                    public final java.lang.Object invoke(java.lang.Object obj3) {
                        return com.shilapi.xcertplay.transport.Iap2IdentificationClient.Companion.identificationInformation$lambda$15$lambda$13(iap2IdentificationConfig, (com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj3);
                    }
                });
            }
            iap2BodyBuilderOf.group(30, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2IdentificationClient$Companion$$ExternalSyntheticLambda5
                public final java.lang.Object invoke(java.lang.Object obj3) {
                    return com.shilapi.xcertplay.transport.Iap2IdentificationClient.Companion.identificationInformation$lambda$15$lambda$14((com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder) obj3);
                }
            });
            return iap2BodyBuilderOf.build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit identificationInformation$lambda$15$lambda$9(com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
            iap2BodyBuilder.u8(0, 1);
            iap2BodyBuilder.string(1, iap2IdentificationConfig.fpFetchOuterAccessoryProtocol());
            iap2BodyBuilder.u8(2, 0);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit identificationInformation$lambda$15$lambda$10(com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
            iap2BodyBuilder.u16(0, 0);
            iap2BodyBuilder.string(1, "USBHostTransport");
            iap2BodyBuilder.m534void(2);
            iap2BodyBuilder.u8(3, iap2IdentificationConfig.fpFetchAutoStreamBusInterfaceNumber());
            iap2BodyBuilder.m534void(4);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit identificationInformation$lambda$15$lambda$11(com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentification, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
            iap2BodyBuilder.u16(0, 0);
            iap2BodyBuilder.string(1, "blue");
            iap2BodyBuilder.m534void(2);
            iap2BodyBuilder.bytes(3, iap2WirelessIdentification.bluetoothMacBytes$shared());
            iap2BodyBuilder.string(4, "blue");
            iap2BodyBuilder.m534void(5);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit identificationInformation$lambda$15$lambda$12(com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentification, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
            iap2BodyBuilder.u16(0, 1);
            iap2BodyBuilder.string(1, iap2WirelessIdentification.getSsid());
            iap2BodyBuilder.m534void(2);
            iap2BodyBuilder.u16(3, 1);
            iap2BodyBuilder.m534void(4);
            iap2BodyBuilder.m534void(5);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit identificationInformation$lambda$15$lambda$13(com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig, com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
            iap2BodyBuilder.u16(0, 0);
            iap2BodyBuilder.string(1, iap2IdentificationConfig.getName());
            iap2BodyBuilder.m534void(17);
            iap2BodyBuilder.m534void(18);
            if (iap2IdentificationConfig.fpFetchCarVelEnabled()) {
                iap2BodyBuilder.m534void(20);
            }
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit identificationInformation$lambda$15$lambda$14(com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilder) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2BodyBuilder, "$this$group");
            iap2BodyBuilder.u16(0, 42);
            iap2BodyBuilder.string(1, "RouteGuidance");
            iap2BodyBuilder.u16(2, 64);
            iap2BodyBuilder.u16(4, 64);
            iap2BodyBuilder.u16(6, 8);
            iap2BodyBuilder.u16(7, 64);
            iap2BodyBuilder.u16(8, 8);
            return kotlin.Unit.INSTANCE;
        }

        private final long fpRemainingMs(long j) throws com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut {
            long jNanoTime = j - java.lang.System.nanoTime();
            if (jNanoTime <= 0) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("iAP2 identification timed out", null, 2, null);
            }
            return java.lang.Math.min(300000L, (jNanoTime + 999999) / 1000000);
        }
    }
}
