package com.shilapi.xcertplay.iap2.trace;

/* JADX INFO: compiled from: Iap2FrameFormatter.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u0004\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ-\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J4\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001dH\u0002J \u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 H\u0002J(\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010*\u001a\u00020\t2\u0006\u0010&\u001a\u00020\tH\u0002J\u0010\u0010+\u001a\u00020\t2\u0006\u0010&\u001a\u00020\tH\u0002J\u0010\u0010,\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010&\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/shilapi/xcertplay/iap2/trace/Iap2FrameFormatter;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_PARAMETERS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_STRING_CHARS", "MAX_HEX_BYTES", "format", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "direction", "Lcom/shilapi/xcertplay/iap2/trace/Iap2TraceDirection;", "context", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "formatFailure", "messageId", "failure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Lcom/shilapi/xcertplay/iap2/trace/Iap2TraceDirection;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Throwable;)Ljava/lang/String;", "appendParameters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parameters", "Lcom/shilapi/xcertplay/iap2/wire/Iap2ParameterList;", "specs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/iap2/catalog/Iap2FieldSpec;", "depth", "lines", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "formatKnown", "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "spec", "formatOpaque", "scalar", "name", "size", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytes", "readableString", "quote", "truncate", "hexPreview", "u8", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "indent", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2FrameFormatter {
    public static final com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter INSTANCE = new com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter();
    private static final int MAX_HEX_BYTES = 24;
    private static final int MAX_PARAMETERS = 80;
    private static final int MAX_STRING_CHARS = 240;

    /* JADX INFO: compiled from: Iap2FrameFormatter.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.values().length];
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.VOID.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.I8.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.I16.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U32.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.I32.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U64.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16_LIST.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.BYTES.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING_LIST.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError unused13) {
            }
            try {
                iArr[com.shilapi.xcertplay.iap2.catalog.Iap2WireType.OPAQUE.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final int u8(byte value) {
        return value & 255;
    }

    private Iap2FrameFormatter() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.lang.String format(com.shilapi.xcertplay.iap2.trace.Iap2TraceDirection direction, java.lang.String context, com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) throws kotlin.NoWhenBranchMatchedException {
        com.shilapi.xcertplay.iap2.wire.Iap2ParameterList iap2ParameterList;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(direction, "direction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointFpByUid = com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpByUid(frame.getMessageId());
        byte[] bArrFpEncodedSlice = frame.fpEncodedSlice();
        try {
            iap2ParameterList = com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.INSTANCE.parse(frame.getPayload());
        } catch (com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException unused) {
            iap2ParameterList = null;
        }
        java.util.ArrayList<java.lang.String> arrayList = new java.util.ArrayList();
        if (iap2ParameterList == null) {
            arrayList.add("  body=malformed TLV");
        } else {
            java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec> fields = iap2EndpointFpByUid != null ? iap2EndpointFpByUid.getFields() : null;
            if (fields == null) {
                fields = kotlin.collections.CollectionsKt.emptyList();
            }
            fpOpAppendParameters(iap2ParameterList, fields, 1, arrayList);
        }
        arrayList.add("  raw-body=" + fpOpHexPreview(frame.getPayload()));
        java.lang.String str = iap2EndpointFpByUid != null ? " " + iap2EndpointFpByUid.getName() : null;
        if (str == null) {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder("IAP2 ");
        sb.append(direction.getLabel());
        sb.append(" [");
        sb.append(context);
        sb.append("] 0x");
        java.lang.String string = java.lang.Integer.toString(frame.getMessageId(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(kotlin.text.StringsKt.padStart(string, 4, '0'));
        sb.append(str);
        sb.append(" frame=");
        sb.append(bArrFpEncodedSlice.length);
        sb.append("B body=");
        sb.append(iap2ParameterList == null ? "malformed" : iap2ParameterList.getSize() + " params");
        for (java.lang.String str2 : arrayList) {
            sb.append('\n');
            sb.append(str2);
        }
        return sb.toString();
    }

    public final java.lang.String fpShapeFailure(com.shilapi.xcertplay.iap2.trace.Iap2TraceDirection iap2TraceDirection, java.lang.String str, java.lang.Integer num, java.lang.Throwable th) {
        java.lang.String str2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2TraceDirection, "direction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "failure");
        java.lang.StringBuilder sb = new java.lang.StringBuilder("IAP2 ");
        sb.append(iap2TraceDirection.getLabel());
        sb.append(" [");
        sb.append(str);
        sb.append(']');
        if (num != null) {
            int iIntValue = num.intValue();
            sb.append(" 0x");
            java.lang.String string = java.lang.Integer.toString(iIntValue, kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(kotlin.text.StringsKt.padStart(string, 4, '0'));
            com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointFpByUid = com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints.INSTANCE.fpByUid(iIntValue);
            if (iap2EndpointFpByUid != null) {
                str2 = " " + iap2EndpointFpByUid.getName();
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            sb.append(str2);
        }
        sb.append(" FAILED: ");
        java.lang.String message = th.getMessage();
        if (message == null) {
            message = th.getClass().getSimpleName();
        }
        sb.append(message);
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpOpAppendParameters(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList iap2ParameterList, java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec> list, int i, java.util.List<java.lang.String> list2) throws kotlin.NoWhenBranchMatchedException {
        java.lang.String name;
        java.lang.String strFpShapeKnown;
        java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec> list3 = list;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
        for (java.lang.Object obj : list3) {
            linkedHashMap.put(java.lang.Integer.valueOf(((com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec) obj).getId()), obj);
        }
        for (com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2Parameter : kotlin.collections.CollectionsKt.take(iap2ParameterList.asList(), 80)) {
            com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec iap2FieldSpec = (com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec) linkedHashMap.get(java.lang.Integer.valueOf(iap2Parameter.getId()));
            if (iap2FieldSpec == null || (name = iap2FieldSpec.getName()) == null) {
                name = "param";
            }
            if (iap2FieldSpec == null) {
                strFpShapeKnown = INSTANCE.fpShapeOpaque(iap2Parameter.getPayload());
            } else {
                strFpShapeKnown = INSTANCE.fpShapeKnown(iap2Parameter.getPayload(), iap2FieldSpec, i);
            }
            list2.add(INSTANCE.indent(i) + "[" + iap2Parameter.getId() + "] " + name + ": " + strFpShapeKnown);
        }
        if (iap2ParameterList.getSize() > 80) {
            list2.add(indent(i) + "... " + (iap2ParameterList.getSize() - 80) + " more parameters");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final java.lang.String fpShapeKnown(byte[] bArr, com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec iap2FieldSpec, int i) throws kotlin.NoWhenBranchMatchedException {
        try {
            switch (com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter.WhenMappings.$EnumSwitchMapping$0[iap2FieldSpec.getType().ordinal()]) {
                case 1:
                    if (bArr.length == 0) {
                        return "void";
                    }
                    return "void? " + fpOpHexPreview(bArr);
                case 2:
                    return fpOpScalar("u8", bArr, 1, java.lang.Integer.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU8$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, bArr, 0, 2, null)));
                case 3:
                    return fpOpScalar("i8", bArr, 1, java.lang.Integer.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readI8$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, bArr, 0, 2, null)));
                case 4:
                    return fpOpScalar("u16", bArr, 2, java.lang.Integer.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU16$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, bArr, 0, 2, null)));
                case 5:
                    return fpOpScalar("i16", bArr, 2, java.lang.Integer.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readI16$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, bArr, 0, 2, null)));
                case 6:
                    return fpOpScalar("u32", bArr, 4, java.lang.Long.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU32$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, bArr, 0, 2, null)));
                case 7:
                    return fpOpScalar("i32", bArr, 4, java.lang.Integer.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readI32$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, bArr, 0, 2, null)));
                case 8:
                    return fpOpScalar("u64", bArr, 8, java.lang.Long.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU64$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, bArr, 0, 2, null)));
                case com.shilapi.xcertplay.transport.NcmTrafficCounter.IPV4_PROTOCOL_OFFSET /* 9 */:
                    return kotlin.collections.CollectionsKt.joinToString$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.fpScanU16Catalog(bArr), (java.lang.CharSequence) null, "[", "]", 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter$$ExternalSyntheticLambda0
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter.formatKnown$lambda$7(((java.lang.Integer) obj).intValue());
                        }
                    }, 25, (java.lang.Object) null);
                case 10:
                    return bytes(bArr);
                case 11:
                    return quote(truncate(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.readString(bArr)));
                case 12:
                    return kotlin.collections.CollectionsKt.joinToString$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.fpScanStrings(bArr), (java.lang.CharSequence) null, "[", "]", 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter$$ExternalSyntheticLambda1
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter.formatKnown$lambda$8((java.lang.String) obj);
                        }
                    }, 25, (java.lang.Object) null);
                case 13:
                    com.shilapi.xcertplay.iap2.wire.Iap2ParameterList iap2ParameterList = com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.INSTANCE.parse(bArr);
                    java.util.ArrayList arrayList = new java.util.ArrayList();
                    fpOpAppendParameters(iap2ParameterList, iap2FieldSpec.getChildren(), i + 1, arrayList);
                    if (arrayList.isEmpty()) {
                        return "{}";
                    }
                    return kotlin.collections.CollectionsKt.joinToString$default(arrayList, "\n", "{\n", "\n" + indent(i) + "}", 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 56, (java.lang.Object) null);
                case 14:
                    return fpShapeOpaque(bArr);
                default:
                    throw new kotlin.NoWhenBranchMatchedException();
            }
        } catch (java.lang.Exception unused) {
            return fpShapeOpaque(bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence formatKnown$lambda$7(int i) {
        java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "0x" + kotlin.text.StringsKt.padStart(string, 4, '0');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence formatKnown$lambda$8(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter iap2FrameFormatter = INSTANCE;
        return iap2FrameFormatter.quote(iap2FrameFormatter.truncate(str));
    }

    private final java.lang.String fpShapeOpaque(byte[] bArr) {
        if (bArr.length == 0) {
            return "void";
        }
        java.lang.String strFpOpReadableString = fpOpReadableString(bArr);
        if (strFpOpReadableString != null) {
            com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter iap2FrameFormatter = INSTANCE;
            return iap2FrameFormatter.quote(iap2FrameFormatter.truncate(strFpOpReadableString));
        }
        int length = bArr.length;
        if (length == 1) {
            return "u8=" + u8(bArr[0]) + " (0x" + fpOpHexPreview(bArr) + ")";
        }
        if (length == 2) {
            return "u16=" + com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU16$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, bArr, 0, 2, null) + " (0x" + fpOpHexPreview(bArr) + ")";
        }
        if (length == 4) {
            return "u32=" + com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU32$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, bArr, 0, 2, null) + " (0x" + fpOpHexPreview(bArr) + ")";
        }
        if (length == 8) {
            return "u64=" + com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU64$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, bArr, 0, 2, null) + " (0x" + fpOpHexPreview(bArr) + ")";
        }
        return bytes(bArr);
    }

    private final java.lang.String fpOpScalar(java.lang.String str, byte[] bArr, int i, java.lang.Number number) {
        if (bArr.length != i) {
            throw new java.lang.IllegalArgumentException(("expected " + i + " bytes").toString());
        }
        return str + "=" + number + " (0x" + fpOpHexPreview(bArr) + ")";
    }

    private final java.lang.String bytes(byte[] payload) {
        return "bytes=" + payload.length + " [" + fpOpHexPreview(payload) + "]";
    }

    private final java.lang.String fpOpReadableString(byte[] bArr) {
        if (bArr.length == 0 || kotlin.collections.ArraysKt.last(bArr) != 0) {
            return null;
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length - 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        for (byte b : bArrCopyOf) {
            int i = b & 255;
            if (i < 32 && i != 9) {
                return null;
            }
        }
        java.lang.String strDecodeToString = kotlin.text.StringsKt.decodeToString(bArrCopyOf);
        if (kotlin.text.StringsKt.contains$default(strDecodeToString, (char) 65533, false, 2, (java.lang.Object) null)) {
            return null;
        }
        return strDecodeToString;
    }

    private final java.lang.String quote(java.lang.String value) {
        return "\"" + kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(value, "\\", "\\\\", false, 4, (java.lang.Object) null), "\"", "\\\"", false, 4, (java.lang.Object) null), "\r", "\\r", false, 4, (java.lang.Object) null), "\n", "\\n", false, 4, (java.lang.Object) null), "\t", "\\t", false, 4, (java.lang.Object) null) + "\"";
    }

    private final java.lang.String truncate(java.lang.String value) {
        if (value.length() <= MAX_STRING_CHARS) {
            return value;
        }
        return kotlin.text.StringsKt.take(value, MAX_STRING_CHARS) + "...";
    }

    private final java.lang.String fpOpHexPreview(byte[] bArr) {
        if (bArr.length == 0) {
            return "<empty>";
        }
        java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.ArraysKt.take(bArr, 24), " ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter.hexPreview$lambda$12(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
        if (bArr.length <= 24) {
            return strJoinToString$default;
        }
        return strJoinToString$default + " ... (+" + (bArr.length - 24) + "B)";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence hexPreview$lambda$12(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final java.lang.String indent(int depth) {
        return kotlin.text.StringsKt.repeat("  ", depth);
    }
}
