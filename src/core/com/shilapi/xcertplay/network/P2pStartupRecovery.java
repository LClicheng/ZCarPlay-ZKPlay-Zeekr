package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: P2pStartupRecovery.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007JE\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0002\u0010\u0010J-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010\u0014Jy\u0010\u0015\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180\u001a¢\u0006\u0002\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pStartupRecovery;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "rememberedFrequency", "Lcom/shilapi/xcertplay/network/P2pCreationRequest;", "frequency", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "plan", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stationFrequency", "preferred", "preferredChannel", "bandRequests", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fiveGhz", "(Ljava/lang/Integer;Lcom/shilapi/xcertplay/network/P2pCreationRequest;IZZ)Ljava/util/List;", "bandPlan", "band", "Lcom/shilapi/xcertplay/network/WifiP2pBand;", "(Ljava/lang/Integer;Lcom/shilapi/xcertplay/network/WifiP2pBand;Z)Ljava/util/List;", "create", "beforeRetry", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "busyCause", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/network/P2pCreateRejected;", "Ljava/io/IOException;", "request", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lcom/shilapi/xcertplay/network/P2pCreationRequest;IZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/shilapi/xcertplay/network/P2pCreationRequest;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class P2pStartupRecovery {
    public static final com.shilapi.xcertplay.network.P2pStartupRecovery INSTANCE = new com.shilapi.xcertplay.network.P2pStartupRecovery();

    private P2pStartupRecovery() {
    }

    public final com.shilapi.xcertplay.network.P2pCreationRequest fpOpRememberedFrequency(int i) {
        if (2412 <= i && i < 2463 && (i - 2412) % 5 == 0) {
            return new com.shilapi.xcertplay.network.P2pCreationRequest(com.shilapi.xcertplay.network.P2pCreationMode.FIXED_2_GHZ, java.lang.Integer.valueOf(i));
        }
        if (kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{5180, 5200, 5220, 5240, 5745, 5765, 5785, 5805, 5825}).contains(java.lang.Integer.valueOf(i))) {
            return new com.shilapi.xcertplay.network.P2pCreationRequest(com.shilapi.xcertplay.network.P2pCreationMode.FIXED_5_GHZ, java.lang.Integer.valueOf(i));
        }
        return null;
    }

    public static /* synthetic */ java.util.List plan$default(com.shilapi.xcertplay.network.P2pStartupRecovery p2pStartupRecovery, java.lang.Integer num, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest, int i, boolean z, boolean z2, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            p2pCreationRequest = null;
        }
        com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest2 = p2pCreationRequest;
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return p2pStartupRecovery.plan(num, p2pCreationRequest2, i, (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? true : z2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:41:0x0110  */
    public final java.util.List<com.shilapi.xcertplay.network.P2pCreationRequest> plan(java.lang.Integer stationFrequency, com.shilapi.xcertplay.network.P2pCreationRequest preferred, int preferredChannel, boolean bandRequests, boolean fiveGhz) {
        com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequestFpOpRememberedFrequency;
        boolean z;
        java.lang.Integer numFpFetchFrequencyMHz;
        java.util.List listCreateListBuilder = kotlin.collections.CollectionsKt.createListBuilder();
        java.lang.Integer numFrequencyMhz = com.shilapi.xcertplay.network.WifiP2pChannels.INSTANCE.frequencyMhz(preferredChannel);
        if (numFrequencyMhz != null) {
            listCreateListBuilder.add(new com.shilapi.xcertplay.network.P2pCreationRequest(com.shilapi.xcertplay.network.P2pCreationMode.PREFERRED_CHANNEL, java.lang.Integer.valueOf(numFrequencyMhz.intValue())));
        } else {
            com.shilapi.xcertplay.network.WifiP2pBand wifiP2pBandBand = com.shilapi.xcertplay.network.WifiP2pChannels.INSTANCE.band(preferredChannel);
            if (wifiP2pBandBand != null) {
                listCreateListBuilder.addAll(INSTANCE.fpFreqPlan(stationFrequency, wifiP2pBandBand, bandRequests));
            } else {
                boolean z2 = stationFrequency != null && new kotlin.ranges.IntRange(2412, 2462).contains(stationFrequency.intValue()) && (stationFrequency.intValue() - 2412) % 5 == 0;
                boolean zContains = kotlin.collections.CollectionsKt.contains(kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{5180, 5200, 5220, 5240, 5745, 5765, 5785, 5805, 5825}), stationFrequency);
                java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
                boolean z3 = stationFrequency != null && new kotlin.ranges.IntRange(5150, 5895).contains(stationFrequency.intValue());
                if (preferred == null || (numFpFetchFrequencyMHz = preferred.fpFetchFrequencyMHz()) == null || (p2pCreationRequestFpOpRememberedFrequency = INSTANCE.fpOpRememberedFrequency(numFpFetchFrequencyMHz.intValue())) == null) {
                    p2pCreationRequestFpOpRememberedFrequency = null;
                } else if (!fiveGhz) {
                    java.lang.Integer numFpFetchFrequencyMHz2 = p2pCreationRequestFpOpRememberedFrequency.fpFetchFrequencyMHz();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(numFpFetchFrequencyMHz2);
                    int iIntValue = numFpFetchFrequencyMHz2.intValue();
                    if (5150 <= iIntValue && iIntValue < 5896) {
                        p2pCreationRequestFpOpRememberedFrequency = null;
                    }
                }
                if (z3 && p2pCreationRequestFpOpRememberedFrequency != null) {
                    java.lang.Integer numFpFetchFrequencyMHz3 = p2pCreationRequestFpOpRememberedFrequency.fpFetchFrequencyMHz();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(numFpFetchFrequencyMHz3);
                    int iIntValue2 = numFpFetchFrequencyMHz3.intValue();
                    z = 5150 <= iIntValue2 && iIntValue2 < 5896 && !kotlin.jvm.internal.Intrinsics.areEqual(p2pCreationRequestFpOpRememberedFrequency.fpFetchFrequencyMHz(), stationFrequency);
                }
                if ((preferred != null ? preferred.getMode() : null) == com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT && preferred.fpFetchFrequencyMHz() == null && !z3) {
                    listCreateListBuilder.add(preferred);
                } else if (p2pCreationRequestFpOpRememberedFrequency != null && !z) {
                    com.shilapi.xcertplay.network.P2pCreationMode mode = p2pCreationRequestFpOpRememberedFrequency.getMode();
                    java.lang.Integer numFpFetchFrequencyMHz4 = p2pCreationRequestFpOpRememberedFrequency.fpFetchFrequencyMHz();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(numFpFetchFrequencyMHz4);
                    plan$lambda$7$channel(linkedHashSet, listCreateListBuilder, mode, numFpFetchFrequencyMHz4.intValue());
                }
                if (z2) {
                    com.shilapi.xcertplay.network.P2pCreationMode p2pCreationMode = com.shilapi.xcertplay.network.P2pCreationMode.ALIGNED_2_GHZ;
                    if (stationFrequency == null) {
                        throw new java.lang.IllegalArgumentException("Required value was null.".toString());
                    }
                    plan$lambda$7$channel(linkedHashSet, listCreateListBuilder, p2pCreationMode, stationFrequency.intValue());
                }
                if (zContains) {
                    com.shilapi.xcertplay.network.P2pCreationMode p2pCreationMode2 = com.shilapi.xcertplay.network.P2pCreationMode.ALIGNED_5_GHZ;
                    if (stationFrequency == null) {
                        throw new java.lang.IllegalArgumentException("Required value was null.".toString());
                    }
                    plan$lambda$7$channel(linkedHashSet, listCreateListBuilder, p2pCreationMode2, stationFrequency.intValue());
                }
                if (z2 || z3) {
                    plan$lambda$7$twoGhz(linkedHashSet, listCreateListBuilder);
                    plan$lambda$7$fiveGhzChannels(fiveGhz, linkedHashSet, listCreateListBuilder);
                } else {
                    plan$lambda$7$fiveGhzChannels(fiveGhz, linkedHashSet, listCreateListBuilder);
                    plan$lambda$7$twoGhz(linkedHashSet, listCreateListBuilder);
                }
                if (z) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p2pCreationRequestFpOpRememberedFrequency);
                    com.shilapi.xcertplay.network.P2pCreationMode mode2 = p2pCreationRequestFpOpRememberedFrequency.getMode();
                    java.lang.Integer numFpFetchFrequencyMHz5 = p2pCreationRequestFpOpRememberedFrequency.fpFetchFrequencyMHz();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(numFpFetchFrequencyMHz5);
                    plan$lambda$7$channel(linkedHashSet, listCreateListBuilder, mode2, numFpFetchFrequencyMHz5.intValue());
                }
                java.util.List list = listCreateListBuilder;
                if ((list instanceof java.util.Collection) && list.isEmpty()) {
                    listCreateListBuilder.add(new com.shilapi.xcertplay.network.P2pCreationRequest(com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT, null, 2, null));
                } else {
                    java.util.Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((com.shilapi.xcertplay.network.P2pCreationRequest) it.next()).getMode() == com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT) {
                        }
                    }
                    listCreateListBuilder.add(new com.shilapi.xcertplay.network.P2pCreationRequest(com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT, null, 2, null));
                }
            }
        }
        return kotlin.collections.CollectionsKt.build(listCreateListBuilder);
    }

    private static final void plan$lambda$7$channel(java.util.Set<java.lang.Integer> set, java.util.List<com.shilapi.xcertplay.network.P2pCreationRequest> list, com.shilapi.xcertplay.network.P2pCreationMode p2pCreationMode, int i) {
        if (set.add(java.lang.Integer.valueOf(i))) {
            list.add(new com.shilapi.xcertplay.network.P2pCreationRequest(p2pCreationMode, java.lang.Integer.valueOf(i)));
        }
    }

    private static final void plan$lambda$7$twoGhz(java.util.Set<java.lang.Integer> set, java.util.List<com.shilapi.xcertplay.network.P2pCreationRequest> list) {
        java.util.Iterator it = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{2437, 2412, 2462}).iterator();
        while (it.hasNext()) {
            plan$lambda$7$channel(set, list, com.shilapi.xcertplay.network.P2pCreationMode.FIXED_2_GHZ, ((java.lang.Number) it.next()).intValue());
        }
    }

    private static final void plan$lambda$7$fiveGhzChannels(boolean z, java.util.Set<java.lang.Integer> set, java.util.List<com.shilapi.xcertplay.network.P2pCreationRequest> list) {
        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{5180, 5745});
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : listListOf) {
            ((java.lang.Number) obj).intValue();
            if (z) {
                arrayList.add(obj);
            }
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            plan$lambda$7$channel(set, list, com.shilapi.xcertplay.network.P2pCreationMode.FIXED_5_GHZ, ((java.lang.Number) it.next()).intValue());
        }
    }

    private final java.util.List<com.shilapi.xcertplay.network.P2pCreationRequest> fpFreqPlan(java.lang.Integer num, com.shilapi.xcertplay.network.WifiP2pBand wifiP2pBand, boolean z) {
        com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequestFpOpRememberedFrequency;
        java.lang.Integer numFpFetchFrequencyMHz;
        boolean z2 = wifiP2pBand == com.shilapi.xcertplay.network.WifiP2pBand.FIVE_GHZ;
        if (num == null || (p2pCreationRequestFpOpRememberedFrequency = fpOpRememberedFrequency(num.intValue())) == null || !wifiP2pBand.contains(p2pCreationRequestFpOpRememberedFrequency.fpFetchFrequencyMHz())) {
            p2pCreationRequestFpOpRememberedFrequency = null;
        }
        com.shilapi.xcertplay.network.P2pCreationMode p2pCreationMode = z2 ? com.shilapi.xcertplay.network.P2pCreationMode.FIXED_5_GHZ : com.shilapi.xcertplay.network.P2pCreationMode.FIXED_2_GHZ;
        java.util.List listListOf = z2 ? kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{5180, 5745, 5220, 5785}) : kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{2437, 2412, 2462});
        java.util.List listCreateListBuilder = kotlin.collections.CollectionsKt.createListBuilder();
        if (p2pCreationRequestFpOpRememberedFrequency != null) {
            listCreateListBuilder.add(new com.shilapi.xcertplay.network.P2pCreationRequest(z2 ? com.shilapi.xcertplay.network.P2pCreationMode.ALIGNED_5_GHZ : com.shilapi.xcertplay.network.P2pCreationMode.ALIGNED_2_GHZ, p2pCreationRequestFpOpRememberedFrequency.fpFetchFrequencyMHz()));
        }
        if (z) {
            listCreateListBuilder.add(new com.shilapi.xcertplay.network.P2pCreationRequest(z2 ? com.shilapi.xcertplay.network.P2pCreationMode.BAND_5_GHZ : com.shilapi.xcertplay.network.P2pCreationMode.BAND_2_GHZ, null, 2, null));
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : listListOf) {
            if (!((p2pCreationRequestFpOpRememberedFrequency == null || (numFpFetchFrequencyMHz = p2pCreationRequestFpOpRememberedFrequency.fpFetchFrequencyMHz()) == null || ((java.lang.Number) obj).intValue() != numFpFetchFrequencyMHz.intValue()) ? false : true)) {
                arrayList.add(obj);
            }
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            listCreateListBuilder.add(new com.shilapi.xcertplay.network.P2pCreationRequest(p2pCreationMode, java.lang.Integer.valueOf(((java.lang.Number) it.next()).intValue())));
        }
        return kotlin.collections.CollectionsKt.build(listCreateListBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.network.P2pCreationRequest create$default(com.shilapi.xcertplay.network.P2pStartupRecovery p2pStartupRecovery, java.lang.Integer num, kotlin.jvm.functions.Function0 function0, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest, int i, boolean z, boolean z2, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            p2pCreationRequest = null;
        }
        com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest2 = p2pCreationRequest;
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return p2pStartupRecovery.create(num, function0, p2pCreationRequest2, i, (i2 & 16) != 0 ? true : z, (i2 & 32) != 0 ? true : z2, (i2 & 64) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.P2pStartupRecovery.create.1
            public final java.lang.Void invoke(com.shilapi.xcertplay.network.P2pCreateRejected p2pCreateRejected) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2pCreateRejected, com.shilapi.xcertplay.AppLocale.ITALIAN);
                return null;
            }
        } : function1, function2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[LOOP:0: B:3:0x0031->B:26:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Code duplicated, block: B:60:0x007d A[SYNTHETIC] */
    public final com.shilapi.xcertplay.network.P2pCreationRequest create(java.lang.Integer stationFrequency, kotlin.jvm.functions.Function0<kotlin.Unit> beforeRetry, com.shilapi.xcertplay.network.P2pCreationRequest preferred, int preferredChannel, boolean bandRequests, boolean fiveGhz, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.network.P2pCreateRejected, ? extends java.io.IOException> busyCause, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.network.P2pCreationRequest, kotlin.Unit> request) throws java.io.IOException {
        java.lang.String message;
        java.io.IOException iOException;
        java.lang.String str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(beforeRetry, "beforeRetry");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(busyCause, "busyCause");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        java.util.List<com.shilapi.xcertplay.network.P2pCreationRequest> listPlan = plan(stationFrequency, preferred, preferredChannel, bandRequests, fiveGhz);
        com.shilapi.xcertplay.network.P2pCreateRejected e = null;
        int i = 0;
        for (com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest : listPlan) {
            int i2 = i + 1;
            boolean z = false;
            while (true) {
                try {
                    request.invoke(p2pCreationRequest);
                    return p2pCreationRequest;
                } catch (com.shilapi.xcertplay.network.P2pConfigBuildCompatibilityFailure e2) {
                    if (preferredChannel != 0) {
                        java.lang.String message2 = e2.getMessage();
                        if (message2 != null) {
                            str = message2;
                        }
                        throw new com.shilapi.xcertplay.network.P2pChannelUnavailableException(preferredChannel, str, e2);
                    }
                    if (p2pCreationRequest.getMode() == com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT) {
                        throw e2;
                    }
                    beforeRetry.invoke();
                    com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest2 = new com.shilapi.xcertplay.network.P2pCreationRequest(com.shilapi.xcertplay.network.P2pCreationMode.SYSTEM_DEFAULT, null, 2, null);
                    request.invoke(p2pCreationRequest2);
                    return p2pCreationRequest2;
                } catch (com.shilapi.xcertplay.network.P2pCreateRejected e3) {
                    e = e3;
                    if (e.getReason() == 2 && (iOException = (java.io.IOException) busyCause.invoke(e)) != null) {
                        throw iOException;
                    }
                    if (e.getReason() == 4 || e.getReason() == 1) {
                        throw e;
                    }
                    if (e.getReason() == 2 && !z) {
                        beforeRetry.invoke();
                        z = true;
                    } else {
                        if (i < kotlin.collections.CollectionsKt.getLastIndex(listPlan)) {
                            if (preferredChannel != 0) {
                                message = e.getMessage();
                                if (message != null) {
                                    str = message;
                                }
                                throw new com.shilapi.xcertplay.network.P2pChannelUnavailableException(preferredChannel, str, e);
                            }
                            throw e;
                        }
                        beforeRetry.invoke();
                        i = i2;
                    }
                }
            }
            if (i < kotlin.collections.CollectionsKt.getLastIndex(listPlan)) {
                if (preferredChannel != 0) {
                    message = e.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    throw new com.shilapi.xcertplay.network.P2pChannelUnavailableException(preferredChannel, str, e);
                }
                throw e;
            }
            beforeRetry.invoke();
            i = i2;
        }
        if (e == null) {
            throw new java.lang.IllegalStateException("No Wi-Fi Direct creation mode attempted".toString());
        }
        throw e;
    }
}
