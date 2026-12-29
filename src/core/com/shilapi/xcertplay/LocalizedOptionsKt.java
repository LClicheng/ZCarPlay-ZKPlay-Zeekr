package com.shilapi.xcertplay;

/* JADX INFO: compiled from: LocalizedOptions.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\f\u0010\u000b\u001a\u00020\t*\u00020\fH\u0000¨\u0006\r"}, d2 = {"localizedLabel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/CarPlaySize;", "context", "Landroid/content/Context;", "carPlaySizeChoices", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/CarPlaySizeChoice;", "savedMillimeters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/transport/EvChargingConnectors;", "messageResource", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotValidation$Error;", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LocalizedOptionsKt {

    /* JADX INFO: compiled from: LocalizedOptions.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.airplay.CarPlaySize.values().length];
            try {
                iArr[com.shilapi.xcertplay.airplay.CarPlaySize.LARGE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.airplay.CarPlaySize.MEDIUM.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.airplay.CarPlaySize.SMALL.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.shilapi.xcertplay.transport.EvChargingConnectors.values().length];
            try {
                iArr2[com.shilapi.xcertplay.transport.EvChargingConnectors.CCS2_TYPE2.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr2[com.shilapi.xcertplay.transport.EvChargingConnectors.GB_T.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr2[com.shilapi.xcertplay.transport.EvChargingConnectors.CCS1_J1772.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error.values().length];
            try {
                iArr3[com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error.EMPTY_NAME.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr3[com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error.LONG_NAME.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr3[com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error.INVALID_CHARACTER.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                iArr3[com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error.PASSWORD_LENGTH.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final java.lang.String fpLocalizedCaption(com.shilapi.xcertplay.airplay.CarPlaySize carPlaySize, android.content.Context context) throws kotlin.NoWhenBranchMatchedException {
        int i;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlaySize, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        int i2 = com.shilapi.xcertplay.LocalizedOptionsKt.WhenMappings.$EnumSwitchMapping$0[carPlaySize.ordinal()];
        if (i2 == 1) {
            i = com.shilapi.xcertplay.host.R.string.option_size_large;
        } else if (i2 == 2) {
            i = com.shilapi.xcertplay.host.R.string.option_size_medium;
        } else {
            if (i2 != 3) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            i = com.shilapi.xcertplay.host.R.string.option_size_small;
        }
        java.lang.String string = context.getString(i);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    static /* synthetic */ com.shilapi.xcertplay.CarPlaySizeChoice carPlaySizeChoices$named$default(android.content.Context context, java.lang.String str, int i, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        return carPlaySizeChoices$named(context, str, i, z);
    }

    private static final com.shilapi.xcertplay.CarPlaySizeChoice carPlaySizeChoices$named(android.content.Context context, java.lang.String str, int i, boolean z) {
        java.lang.String string = context.getString(com.shilapi.xcertplay.host.R.string.size_option_millimeters, str, java.lang.Integer.valueOf(i));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new com.shilapi.xcertplay.CarPlaySizeChoice(string, i, z);
    }

    public static final java.util.List<com.shilapi.xcertplay.CarPlaySizeChoice> fpAutoStreamDimChoices(android.content.Context context, int i) {
        com.shilapi.xcertplay.CarPlaySizeChoice carPlaySizeChoiceCarPlaySizeChoices$named;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.Iterable<com.shilapi.xcertplay.airplay.CarPlaySize> entries = com.shilapi.xcertplay.airplay.CarPlaySize.getEntries();
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (com.shilapi.xcertplay.airplay.CarPlaySize carPlaySize : entries) {
            android.content.Context context2 = context;
            arrayList.add(carPlaySizeChoices$named$default(context2, fpLocalizedCaption(carPlaySize, context), carPlaySize.getWidthMillimeters(), false, 8, null));
            context = context2;
        }
        android.content.Context context3 = context;
        java.util.ArrayList arrayList2 = arrayList;
        if (com.shilapi.xcertplay.airplay.CarPlaySize.INSTANCE.exact(i) != null) {
            carPlaySizeChoiceCarPlaySizeChoices$named = new com.shilapi.xcertplay.CarPlaySizeChoice(context3.getString(com.shilapi.xcertplay.host.R.string.option_size_custom) + "…", i, true);
        } else {
            java.lang.String string = context3.getString(com.shilapi.xcertplay.host.R.string.option_size_custom);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            carPlaySizeChoiceCarPlaySizeChoices$named = carPlaySizeChoices$named(context3, string, i, true);
        }
        return kotlin.collections.CollectionsKt.plus(arrayList2, carPlaySizeChoiceCarPlaySizeChoices$named);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final java.lang.String fpLocalizedCaptionCore(com.shilapi.xcertplay.transport.EvChargingConnectors evChargingConnectors, android.content.Context context) throws kotlin.NoWhenBranchMatchedException {
        int i;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(evChargingConnectors, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        int i2 = com.shilapi.xcertplay.LocalizedOptionsKt.WhenMappings.$EnumSwitchMapping$1[evChargingConnectors.ordinal()];
        if (i2 == 1) {
            i = com.shilapi.xcertplay.host.R.string.connectors_ccs2_type2;
        } else if (i2 == 2) {
            i = com.shilapi.xcertplay.host.R.string.connectors_gb_t;
        } else {
            if (i2 != 3) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            i = com.shilapi.xcertplay.host.R.string.connectors_ccs1_j1772;
        }
        java.lang.String string = context.getString(i);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int fpPacketResource(com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error error) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, "<this>");
        int i = com.shilapi.xcertplay.LocalizedOptionsKt.WhenMappings.$EnumSwitchMapping$2[error.ordinal()];
        if (i == 1) {
            return com.shilapi.xcertplay.host.R.string.hotspot_error_empty_name;
        }
        if (i == 2) {
            return com.shilapi.xcertplay.host.R.string.hotspot_error_long_name;
        }
        if (i == 3) {
            return com.shilapi.xcertplay.host.R.string.hotspot_error_invalid_character;
        }
        if (i != 4) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return com.shilapi.xcertplay.host.R.string.hotspot_error_password_length;
    }
}
