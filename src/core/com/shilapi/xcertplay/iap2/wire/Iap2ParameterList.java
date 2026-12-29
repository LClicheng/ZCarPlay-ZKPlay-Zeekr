package com.shilapi.xcertplay.iap2.wire;

/* JADX INFO: compiled from: Iap2Wire.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0011\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH\u0086\u0002J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\bJ\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\bJ\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/iap2/wire/Iap2ParameterList;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parameters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/iap2/wire/Iap2Parameter;", "<init>", "(Ljava/util/List;)V", "size", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getSize", "()I", "isEmpty", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "asList", "get", "index", "has", "id", "first", "require", "description", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "all", "encode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "equals", "other", "hashCode", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2ParameterList {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.Companion INSTANCE = new com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.Companion(null);
    private static final com.shilapi.xcertplay.iap2.wire.Iap2ParameterList EMPTY = new com.shilapi.xcertplay.iap2.wire.Iap2ParameterList(kotlin.collections.CollectionsKt.emptyList());
    private static final int MAX_BODY_BYTES = 65529;
    private final java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> parameters;

    public /* synthetic */ Iap2ParameterList(java.util.List list, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    private Iap2ParameterList(java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> list) {
        this.parameters = list;
    }

    public final int getSize() {
        return this.parameters.size();
    }

    public final boolean isEmpty() {
        return this.parameters.isEmpty();
    }

    public final java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> asList() {
        return kotlin.collections.CollectionsKt.toList(this.parameters);
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Parameter get(int index) {
        return this.parameters.get(index);
    }

    public final boolean has(int id) {
        java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> list = this.parameters;
        if ((list instanceof java.util.Collection) && list.isEmpty()) {
            return false;
        }
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((com.shilapi.xcertplay.iap2.wire.Iap2Parameter) it.next()).getId() == id) {
                return true;
            }
        }
        return false;
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Parameter first(int id) {
        java.lang.Object next;
        java.util.Iterator<T> it = this.parameters.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((com.shilapi.xcertplay.iap2.wire.Iap2Parameter) next).getId() == id) {
                return (com.shilapi.xcertplay.iap2.wire.Iap2Parameter) next;
            }
        }
        next = null;
        return (com.shilapi.xcertplay.iap2.wire.Iap2Parameter) next;
    }

    public static /* synthetic */ com.shilapi.xcertplay.iap2.wire.Iap2Parameter require$default(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList iap2ParameterList, int i, java.lang.String str, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str = "parameter 0x" + kotlin.text.StringsKt.padStart(string, 4, '0');
        }
        return iap2ParameterList.require(i, str);
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Parameter require(int id, java.lang.String description) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(id);
        if (iap2ParameterFirst != null) {
            return iap2ParameterFirst;
        }
        throw new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException("Missing required " + description, null, 2, null);
    }

    public final java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> all(int id) {
        java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> list = this.parameters;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            if (((com.shilapi.xcertplay.iap2.wire.Iap2Parameter) obj).getId() == id) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final byte[] encode() {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        for (com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2Parameter : this.parameters) {
            byte[] bArrFpPackParam = com.shilapi.xcertplay.iap2.wire.Iap2CsmFramer.INSTANCE.fpPackParam(iap2Parameter.getId(), iap2Parameter.getBytes());
            if (bArrFpPackParam.length > 65529 - byteArrayOutputStream.size()) {
                throw new java.lang.IllegalArgumentException("Encoded CSM parameters exceed the 65529-byte message body limit".toString());
            }
            byteArrayOutputStream.write(bArrFpPackParam);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public boolean equals(java.lang.Object other) {
        return (other instanceof com.shilapi.xcertplay.iap2.wire.Iap2ParameterList) && kotlin.jvm.internal.Intrinsics.areEqual(this.parameters, ((com.shilapi.xcertplay.iap2.wire.Iap2ParameterList) other).parameters);
    }

    public int hashCode() {
        return this.parameters.hashCode();
    }

    /* JADX INFO: compiled from: Iap2Wire.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u001f\u0010\n\u001a\u00020\u00072\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u000e\"\u00020\r¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/iap2/wire/Iap2ParameterList$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_BODY_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "EMPTY", "Lcom/shilapi/xcertplay/iap2/wire/Iap2ParameterList;", "getEMPTY", "()Lcom/shilapi/xcertplay/iap2/wire/Iap2ParameterList;", "of", "parameters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/iap2/wire/Iap2Parameter;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([Lcom/shilapi/xcertplay/iap2/wire/Iap2Parameter;)Lcom/shilapi/xcertplay/iap2/wire/Iap2ParameterList;", "parse", "encoded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2ParameterList getEMPTY() {
            return com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.EMPTY;
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2ParameterList of(java.lang.Iterable<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> parameters) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parameters, "parameters");
            return new com.shilapi.xcertplay.iap2.wire.Iap2ParameterList(kotlin.collections.CollectionsKt.toList(parameters), null);
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2ParameterList of(com.shilapi.xcertplay.iap2.wire.Iap2Parameter... parameters) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parameters, "parameters");
            return of(kotlin.collections.ArraysKt.asList(parameters));
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2ParameterList parse(byte[] encoded) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(encoded, "encoded");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            int i = 0;
            while (true) {
                kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
                if (i < encoded.length) {
                    if (encoded.length - i < 4) {
                        throw new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException("Truncated CSM parameter header", null, 2, null);
                    }
                    int iFpScanU16 = com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.fpScanU16(encoded, i);
                    if (iFpScanU16 < 4 || iFpScanU16 > encoded.length - i) {
                        throw new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException("Invalid CSM parameter length " + iFpScanU16, null, 2, null);
                    }
                    int iFpScanU17 = com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.fpScanU16(encoded, i + 2);
                    int i2 = i + 4;
                    i += iFpScanU16;
                    arrayList.add(new com.shilapi.xcertplay.iap2.wire.Iap2Parameter(iFpScanU17, kotlin.collections.ArraysKt.copyOfRange(encoded, i2, i)));
                } else {
                    return new com.shilapi.xcertplay.iap2.wire.Iap2ParameterList(arrayList, defaultConstructorMarker);
                }
            }
        }
    }
}
