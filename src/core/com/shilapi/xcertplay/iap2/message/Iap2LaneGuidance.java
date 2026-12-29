package com.shilapi.xcertplay.iap2.message;

/* JADX INFO: compiled from: Iap2LaneGuidance.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\f\u0010\u000f\u001a\u00020\u0005*\u00020\u0010H\u0002J\f\u0010\u0011\u001a\u00020\u0005*\u00020\u0010H\u0002J\f\u0010\u0012\u001a\u00020\u0005*\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/iap2/message/Iap2LaneGuidance;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LANE_INFORMATION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "FIELD_INDEX", "FIELD_STATUS", "FIELD_ANGLE", "FIELD_ANGLE_HIGHLIGHT", "parse", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/iap2/message/LaneGuidanceLane;", "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "u16", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Parameter;", "u8", "s16", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2LaneGuidance {
    private static final int FIELD_ANGLE = 2;
    private static final int FIELD_ANGLE_HIGHLIGHT = 3;
    private static final int FIELD_INDEX = 0;
    private static final int FIELD_STATUS = 1;
    public static final com.shilapi.xcertplay.iap2.message.Iap2LaneGuidance INSTANCE = new com.shilapi.xcertplay.iap2.message.Iap2LaneGuidance();
    private static final int LANE_INFORMATION = 2;

    private Iap2LaneGuidance() {
    }

    public final java.util.List<com.shilapi.xcertplay.iap2.message.LaneGuidanceLane> parse(byte[] payload) {
        java.lang.Object obj;
        java.lang.Object obj2;
        com.shilapi.xcertplay.iap2.message.LaneGuidanceLane laneGuidanceLane;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.iap2.message.Iap2LaneGuidance iap2LaneGuidance = this;
            obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.INSTANCE.parse(payload));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        com.shilapi.xcertplay.iap2.wire.Iap2ParameterList iap2ParameterList = (com.shilapi.xcertplay.iap2.wire.Iap2ParameterList) obj;
        if (iap2ParameterList == null) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> listAll = iap2ParameterList.all(2);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2Parameter : listAll) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.INSTANCE.parse(iap2Parameter.getPayload()));
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            if (kotlin.Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            com.shilapi.xcertplay.iap2.wire.Iap2ParameterList iap2ParameterList2 = (com.shilapi.xcertplay.iap2.wire.Iap2ParameterList) obj2;
            if (iap2ParameterList2 == null) {
                laneGuidanceLane = null;
            } else {
                com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = iap2ParameterList2.first(0);
                int iU16 = iap2ParameterFirst != null ? INSTANCE.u16(iap2ParameterFirst) : 0;
                com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst2 = iap2ParameterList2.first(1);
                int iU8 = iap2ParameterFirst2 != null ? INSTANCE.u8(iap2ParameterFirst2) : 0;
                com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst3 = iap2ParameterList2.first(2);
                int iFpOpS16 = iap2ParameterFirst3 != null ? INSTANCE.fpOpS16(iap2ParameterFirst3) : 0;
                com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst4 = iap2ParameterList2.first(3);
                laneGuidanceLane = new com.shilapi.xcertplay.iap2.message.LaneGuidanceLane(iU16, iU8, iFpOpS16, iap2ParameterFirst4 != null ? java.lang.Integer.valueOf(INSTANCE.fpOpS16(iap2ParameterFirst4)) : null);
            }
            if (laneGuidanceLane != null) {
                arrayList.add(laneGuidanceLane);
            }
        }
        return kotlin.collections.CollectionsKt.sortedWith(arrayList, new java.util.Comparator() { // from class: com.shilapi.xcertplay.iap2.message.Iap2LaneGuidance$parse$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(((com.shilapi.xcertplay.iap2.message.LaneGuidanceLane) t).getIndex()), java.lang.Integer.valueOf(((com.shilapi.xcertplay.iap2.message.LaneGuidanceLane) t2).getIndex()));
            }
        });
    }

    private final int u16(com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2Parameter) {
        if (iap2Parameter.getPayload().length < 2) {
            return 0;
        }
        return (iap2Parameter.getPayload()[1] & 255) | ((iap2Parameter.getPayload()[0] & 255) << 8);
    }

    private final int u8(com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2Parameter) {
        java.lang.Byte bFirstOrNull = kotlin.collections.ArraysKt.firstOrNull(iap2Parameter.getPayload());
        if (bFirstOrNull != null) {
            return bFirstOrNull.byteValue() & 255;
        }
        return 0;
    }

    private final int fpOpS16(com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2Parameter) {
        int iU16 = u16(iap2Parameter);
        return (32768 & iU16) != 0 ? iU16 - 65536 : iU16;
    }
}
