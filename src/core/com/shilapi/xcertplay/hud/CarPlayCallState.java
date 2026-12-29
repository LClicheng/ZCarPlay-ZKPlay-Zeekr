package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: CarPlayCallState.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u0013\u001a\u00020\u0014J\n\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/hud/CarPlayCallState;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clock", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function0;)V", "calls", "Ljava/util/LinkedHashMap;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/hud/CarPlayCallState$Call;", "Lkotlin/collections/LinkedHashMap;", "last", "Lcom/shilapi/xcertplay/hud/CarPlayCallCard;", "accept", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "current", "clear", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "card", "Call", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayCallState {
    private static final int ACTIVE = 4;
    public static final int CALL_STATE_UPDATE = 16725;
    private static final int CALL_UUID = 4;
    private static final int CONNECTING = 3;
    private static final int DISCONNECTED = 0;
    private static final int DISCONNECTING = 6;
    private static final int DISPLAY_NAME = 1;
    private static final int HELD = 5;
    private static final int REMOTE_ID = 0;
    private static final int RINGING = 2;
    private static final int SENDING = 1;
    private static final int STATUS = 2;
    private final java.util.LinkedHashMap<java.lang.String, com.shilapi.xcertplay.hud.CarPlayCallState.Call> calls;
    private final kotlin.jvm.functions.Function0<java.lang.Long> clock;
    private com.shilapi.xcertplay.hud.CarPlayCallCard last;

    /* JADX WARN: Illegal instructions before constructor call */
    public CarPlayCallState() {
        kotlin.jvm.functions.Function0 function0 = null;
        this(function0, 1, function0);
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.hud.CarPlayCallState$1, reason: invalid class name */
    /* JADX INFO: compiled from: CarPlayCallState.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.hud.CarPlayCallState.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.hud.CarPlayCallState.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m522invoke() {
            return java.lang.Long.valueOf(java.lang.System.currentTimeMillis());
        }
    }

    /* JADX INFO: compiled from: CarPlayCallState.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/hud/CarPlayCallState$Call;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "status", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activeSince", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;Ljava/lang/Long;)V", "getStatus", "()I", "getName", "()Ljava/lang/String;", "getActiveSince", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Long;)Lcom/shilapi/xcertplay/hud/CarPlayCallState$Call;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Call {
        private final java.lang.Long activeSince;
        private final java.lang.String name;
        private final int status;

        public static /* synthetic */ com.shilapi.xcertplay.hud.CarPlayCallState.Call copy$default(com.shilapi.xcertplay.hud.CarPlayCallState.Call call, int i, java.lang.String str, java.lang.Long l, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = call.status;
            }
            if ((i2 & 2) != 0) {
                str = call.name;
            }
            if ((i2 & 4) != 0) {
                l = call.activeSince;
            }
            return call.copy(i, str, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.Long getActiveSince() {
            return this.activeSince;
        }

        public final com.shilapi.xcertplay.hud.CarPlayCallState.Call copy(int status, java.lang.String name, java.lang.Long activeSince) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            return new com.shilapi.xcertplay.hud.CarPlayCallState.Call(status, name, activeSince);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.hud.CarPlayCallState.Call)) {
                return false;
            }
            com.shilapi.xcertplay.hud.CarPlayCallState.Call call = (com.shilapi.xcertplay.hud.CarPlayCallState.Call) other;
            return this.status == call.status && kotlin.jvm.internal.Intrinsics.areEqual(this.name, call.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.activeSince, call.activeSince);
        }

        public int hashCode() {
            int iHashCode = ((java.lang.Integer.hashCode(this.status) * 31) + this.name.hashCode()) * 31;
            java.lang.Long l = this.activeSince;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        public java.lang.String toString() {
            return "Call(status=" + this.status + ", name=" + this.name + ", activeSince=" + this.activeSince + ")";
        }

        public Call(int i, java.lang.String str, java.lang.Long l) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
            this.status = i;
            this.name = str;
            this.activeSince = l;
        }

        public final java.lang.Long fpFetchLiveSince() {
            return this.activeSince;
        }

        public final java.lang.String getName() {
            return this.name;
        }

        public final int getStatus() {
            return this.status;
        }
    }

    public CarPlayCallState(kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "clock");
        this.clock = function0;
        this.calls = new java.util.LinkedHashMap<>();
    }

    public /* synthetic */ CarPlayCallState(com.shilapi.xcertplay.hud.CarPlayCallState.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? com.shilapi.xcertplay.hud.CarPlayCallState.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00fb  */
    public final boolean accept(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        java.lang.Object obj4;
        java.lang.Object obj5;
        java.lang.Long lFpFetchLiveSince;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        if (frame.getMessageId() != 16725) {
            return false;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.CarPlayCallState carPlayCallState = this;
            obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.iap2.body.Iap2BodyReader.INSTANCE.of(frame));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Long l = null;
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader = (com.shilapi.xcertplay.iap2.body.Iap2BodyReader) obj;
        if (iap2BodyReader == null) {
            return false;
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.CarPlayCallState carPlayCallState2 = this;
            obj2 = kotlin.Result.constructor-impl(iap2BodyReader.fpOpOptionalU8(2));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        java.lang.Integer num = (java.lang.Integer) obj2;
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.CarPlayCallState carPlayCallState3 = this;
            obj3 = kotlin.Result.constructor-impl(iap2BodyReader.fpOpOptionalString(0));
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        if (kotlin.Result.isFailure-impl(obj3)) {
            obj3 = null;
        }
        java.lang.String str = (java.lang.String) obj3;
        java.lang.String string = str != null ? kotlin.text.StringsKt.trim(str).toString() : null;
        java.lang.String str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        if (string == null) {
            string = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        try {
            kotlin.Result.Companion companion7 = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.CarPlayCallState carPlayCallState4 = this;
            obj4 = kotlin.Result.constructor-impl(iap2BodyReader.fpOpOptionalString(1));
        } catch (java.lang.Throwable th4) {
            kotlin.Result.Companion companion8 = kotlin.Result.Companion;
            obj4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
        }
        if (kotlin.Result.isFailure-impl(obj4)) {
            obj4 = null;
        }
        java.lang.String str3 = (java.lang.String) obj4;
        java.lang.String string2 = str3 != null ? kotlin.text.StringsKt.trim(str3).toString() : null;
        if (string2 == null) {
            string2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        try {
            kotlin.Result.Companion companion9 = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.CarPlayCallState carPlayCallState5 = this;
            obj5 = kotlin.Result.constructor-impl(iap2BodyReader.fpOpOptionalString(4));
        } catch (java.lang.Throwable th5) {
            kotlin.Result.Companion companion10 = kotlin.Result.Companion;
            obj5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
        }
        if (kotlin.Result.isFailure-impl(obj5)) {
            obj5 = null;
        }
        java.lang.String str4 = (java.lang.String) obj5;
        if (str4 == null) {
            str4 = string;
        } else {
            if (kotlin.text.StringsKt.isBlank(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                str4 = string;
            }
        }
        if (iIntValue == 0 || iIntValue == 6) {
            this.calls.remove(str4);
        } else {
            com.shilapi.xcertplay.hud.CarPlayCallState.Call call = this.calls.get(str4);
            boolean z = iIntValue == 4 || iIntValue == 5;
            java.util.LinkedHashMap<java.lang.String, com.shilapi.xcertplay.hud.CarPlayCallState.Call> linkedHashMap = this.calls;
            java.lang.String str5 = string2;
            if (str5.length() != 0) {
                string = str5;
            }
            java.lang.String str6 = string;
            if (str6.length() == 0) {
                java.lang.String name = call != null ? call.getName() : null;
                if (name != null) {
                    str2 = name;
                }
                str6 = str2;
            }
            java.lang.String str7 = str6;
            if (call != null && (lFpFetchLiveSince = call.fpFetchLiveSince()) != null) {
                l = lFpFetchLiveSince;
            } else if (z) {
                l = (java.lang.Long) this.clock.invoke();
            }
            linkedHashMap.put(str4, new com.shilapi.xcertplay.hud.CarPlayCallState.Call(iIntValue, str7, l));
        }
        com.shilapi.xcertplay.hud.CarPlayCallCard carPlayCallCardCard = card();
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayCallCardCard, this.last)) {
            return false;
        }
        this.last = carPlayCallCardCard;
        return true;
    }

    /* JADX INFO: renamed from: current, reason: from getter */
    public final com.shilapi.xcertplay.hud.CarPlayCallCard getLast() {
        return this.last;
    }

    public final void clear() {
        this.calls.clear();
        this.last = null;
    }

    private final com.shilapi.xcertplay.hud.CarPlayCallCard card() {
        java.lang.Object next;
        java.lang.Object next2;
        java.lang.Object next3;
        com.shilapi.xcertplay.hud.CarPlayCallState.Call call;
        java.lang.Object next4;
        java.util.Collection<com.shilapi.xcertplay.hud.CarPlayCallState.Call> collectionValues = this.calls.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Iterator<T> it = collectionValues.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((com.shilapi.xcertplay.hud.CarPlayCallState.Call) next).getStatus() != 2);
        com.shilapi.xcertplay.hud.CarPlayCallState.Call call2 = (com.shilapi.xcertplay.hud.CarPlayCallState.Call) next;
        if (call2 != null) {
            return new com.shilapi.xcertplay.hud.CarPlayCallCard(com.shilapi.xcertplay.hud.CarPlayCallCard.Phase.RINGING, call2.getName(), null, 4, null);
        }
        java.util.Collection<com.shilapi.xcertplay.hud.CarPlayCallState.Call> collectionValues2 = this.calls.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        java.util.Iterator<T> it2 = collectionValues2.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((com.shilapi.xcertplay.hud.CarPlayCallState.Call) next2).getStatus() != 4);
        com.shilapi.xcertplay.hud.CarPlayCallState.Call call3 = (com.shilapi.xcertplay.hud.CarPlayCallState.Call) next2;
        if (call3 == null) {
            java.util.Collection<com.shilapi.xcertplay.hud.CarPlayCallState.Call> collectionValues3 = this.calls.values();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
            java.util.Iterator<T> it3 = collectionValues3.iterator();
            do {
                if (!it3.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it3.next();
            } while (((com.shilapi.xcertplay.hud.CarPlayCallState.Call) next4).getStatus() != 5);
            call3 = (com.shilapi.xcertplay.hud.CarPlayCallState.Call) next4;
        }
        if (call3 != null) {
            return new com.shilapi.xcertplay.hud.CarPlayCallCard(com.shilapi.xcertplay.hud.CarPlayCallCard.Phase.ACTIVE, call3.getName(), call3.fpFetchLiveSince());
        }
        java.util.Collection<com.shilapi.xcertplay.hud.CarPlayCallState.Call> collectionValues4 = this.calls.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues4, "<get-values>(...)");
        java.util.Iterator<T> it4 = collectionValues4.iterator();
        do {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
            call = (com.shilapi.xcertplay.hud.CarPlayCallState.Call) next3;
            if (call.getStatus() == 1) {
                break;
            }
        } while (call.getStatus() != 3);
        com.shilapi.xcertplay.hud.CarPlayCallState.Call call4 = (com.shilapi.xcertplay.hud.CarPlayCallState.Call) next3;
        if (call4 != null) {
            return new com.shilapi.xcertplay.hud.CarPlayCallCard(com.shilapi.xcertplay.hud.CarPlayCallCard.Phase.DIALING, call4.getName(), null, 4, null);
        }
        return null;
    }
}
