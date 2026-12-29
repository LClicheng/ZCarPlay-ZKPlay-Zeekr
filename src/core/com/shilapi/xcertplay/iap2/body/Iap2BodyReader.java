package com.shilapi.xcertplay.iap2.body;

/* JADX INFO: compiled from: Iap2BodyReader.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 D2\u00020\u0001:\u0001DB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\r\u001a\u00020\u0007J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u0007J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007J\u0015\u0010 \u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0015\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u001cJ\u000e\u0010$\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0015\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u001cJ\u000e\u0010&\u001a\u00020'2\u0006\u0010\r\u001a\u00020\u0007J\u0015\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010)J\u000e\u0010*\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0015\u0010+\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u001cJ\u000e\u0010,\u001a\u00020'2\u0006\u0010\r\u001a\u00020\u0007J\u0015\u0010-\u001a\u0004\u0018\u00010'2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010)J\u000e\u0010.\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u0007J\u0010\u0010/\u001a\u0004\u0018\u00010\u00162\u0006\u0010\r\u001a\u00020\u0007J\u000e\u00100\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0007J\u0010\u00101\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u0007J\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u0010\r\u001a\u00020\u0007J\u0016\u00103\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\u0007J\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\r\u001a\u00020\u0007J\u0016\u00105\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\u0007J\u000e\u00106\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0007J\u0010\u00107\u001a\u0004\u0018\u00010\u00002\u0006\u0010\r\u001a\u00020\u0007J\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014J\u0018\u00109\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u0007H\u0002J \u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u0007H\u0002J\u0018\u0010>\u001a\u00020<2\u0006\u0010=\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u0018\u0010?\u001a\u00020@2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010A\u001a\u00020@H\u0002J\u0010\u0010B\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u0010\u0010C\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006E"}, d2 = {"Lcom/shilapi/xcertplay/iap2/body/Iap2BodyReader;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parameters", "Lcom/shilapi/xcertplay/iap2/wire/Iap2ParameterList;", "<init>", "(Lcom/shilapi/xcertplay/iap2/wire/Iap2ParameterList;)V", "size", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getSize", "()I", "isEmpty", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "has", "id", "first", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Parameter;", "require", "description", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "all", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "raw", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "optionalRaw", "void", "optionalVoid", "u8", "optionalU8", "(I)Ljava/lang/Integer;", "i8", "optionalI8", "bool", "optionalBool", "(I)Ljava/lang/Boolean;", "u16", "optionalU16", "i16", "optionalI16", "u32", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "optionalU32", "(I)Ljava/lang/Long;", "i32", "optionalI32", "u64", "optionalU64", "bytes", "optionalBytes", "string", "optionalString", "strings", "optionalStrings", "u16List", "optionalU16List", "group", "optionalGroup", "list", "scalar", "expectedBytes", "requireSize", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parameter", "requireEmpty", "malformed", "Lcom/shilapi/xcertplay/iap2/wire/Iap2ProtocolException;", "failure", "defaultDescription", "hex", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2BodyReader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.iap2.body.Iap2BodyReader.Companion INSTANCE = new com.shilapi.xcertplay.iap2.body.Iap2BodyReader.Companion(null);
    private final com.shilapi.xcertplay.iap2.wire.Iap2ParameterList parameters;

    public /* synthetic */ Iap2BodyReader(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList iap2ParameterList, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(iap2ParameterList);
    }

    private Iap2BodyReader(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList iap2ParameterList) {
        this.parameters = iap2ParameterList;
    }

    public final int getSize() {
        return this.parameters.getSize();
    }

    public final boolean isEmpty() {
        return this.parameters.isEmpty();
    }

    public final boolean has(int id) {
        return this.parameters.has(id);
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Parameter first(int id) {
        return this.parameters.first(id);
    }

    public static /* synthetic */ com.shilapi.xcertplay.iap2.wire.Iap2Parameter require$default(com.shilapi.xcertplay.iap2.body.Iap2BodyReader iap2BodyReader, int i, java.lang.String str, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            str = iap2BodyReader.fpBaseDescription(i);
        }
        return iap2BodyReader.require(i, str);
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Parameter require(int id, java.lang.String description) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
        return this.parameters.require(id, description);
    }

    public final java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> all(int id) {
        return this.parameters.all(id);
    }

    public final byte[] raw(int id) {
        return require$default(this, id, null, 2, null).getPayload();
    }

    public final byte[] fpOptionalPlain(int i) {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst != null) {
            return iap2ParameterFirst.getPayload();
        }
        return null;
    }

    /* JADX INFO: renamed from: void, reason: not valid java name */
    public final boolean m535void(int id) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        fpOpRequireEmpty(require$default(this, id, null, 2, null), id);
        return true;
    }

    public final boolean fpOpOptionalVoid(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return false;
        }
        fpOpRequireEmpty(iap2ParameterFirst, i);
        return true;
    }

    public final int u8(int id) {
        return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU8$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, fpOpScalar(id, 1), 0, 2, null);
    }

    public final java.lang.Integer fpOpOptionalU8(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return null;
        }
        fpRequireDim(iap2ParameterFirst, i, 1);
        return java.lang.Integer.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU8$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, iap2ParameterFirst.getPayload(), 0, 2, null));
    }

    public final int i8(int id) {
        return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readI8$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, fpOpScalar(id, 1), 0, 2, null);
    }

    public final java.lang.Integer fpOpOptionalI8(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return null;
        }
        fpRequireDim(iap2ParameterFirst, i, 1);
        return java.lang.Integer.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readI8$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, iap2ParameterFirst.getPayload(), 0, 2, null));
    }

    public final boolean bool(int id) {
        return u8(id) != 0;
    }

    public final java.lang.Boolean fpOpOptionalBool(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        java.lang.Integer numFpOpOptionalU8 = fpOpOptionalU8(i);
        if (numFpOpOptionalU8 != null) {
            return java.lang.Boolean.valueOf(numFpOpOptionalU8.intValue() != 0);
        }
        return null;
    }

    public final int u16(int id) {
        return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU16$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, fpOpScalar(id, 2), 0, 2, null);
    }

    public final java.lang.Integer fpOpOptionalU16(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return null;
        }
        fpRequireDim(iap2ParameterFirst, i, 2);
        return java.lang.Integer.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU16$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, iap2ParameterFirst.getPayload(), 0, 2, null));
    }

    public final int i16(int id) {
        return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readI16$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, fpOpScalar(id, 2), 0, 2, null);
    }

    public final java.lang.Integer fpOpOptionalI16(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return null;
        }
        fpRequireDim(iap2ParameterFirst, i, 2);
        return java.lang.Integer.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readI16$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, iap2ParameterFirst.getPayload(), 0, 2, null));
    }

    public final long u32(int id) {
        return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU32$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, fpOpScalar(id, 4), 0, 2, null);
    }

    public final java.lang.Long fpOpOptionalU32(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return null;
        }
        fpRequireDim(iap2ParameterFirst, i, 4);
        return java.lang.Long.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU32$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, iap2ParameterFirst.getPayload(), 0, 2, null));
    }

    public final int i32(int id) {
        return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readI32$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, fpOpScalar(id, 4), 0, 2, null);
    }

    public final java.lang.Integer fpOpOptionalI32(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return null;
        }
        fpRequireDim(iap2ParameterFirst, i, 4);
        return java.lang.Integer.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readI32$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, iap2ParameterFirst.getPayload(), 0, 2, null));
    }

    public final long u64(int id) {
        return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU64$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, fpOpScalar(id, 8), 0, 2, null);
    }

    public final java.lang.Long fpOpOptionalU64(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return null;
        }
        fpRequireDim(iap2ParameterFirst, i, 8);
        return java.lang.Long.valueOf(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.readU64$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE, iap2ParameterFirst.getPayload(), 0, 2, null));
    }

    public final byte[] bytes(int id) {
        return raw(id);
    }

    public final byte[] fpOpOptionalBytes(int i) {
        return fpOptionalPlain(i);
    }

    public final java.lang.String string(int id) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        try {
            return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.readString(raw(id));
        } catch (com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException e) {
            throw malformed(id, e);
        }
    }

    public final java.lang.String fpOpOptionalString(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return null;
        }
        try {
            return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.readString(iap2ParameterFirst.getPayload());
        } catch (com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException e) {
            throw malformed(i, e);
        }
    }

    public final java.util.List<java.lang.String> strings(int id) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        try {
            return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.fpScanStrings(raw(id));
        } catch (com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException e) {
            throw malformed(id, e);
        }
    }

    public final java.util.List<java.lang.String> fpOpOptionalStrings(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return null;
        }
        try {
            return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.fpScanStrings(iap2ParameterFirst.getPayload());
        } catch (com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException e) {
            throw malformed(i, e);
        }
    }

    public final java.util.List<java.lang.Integer> fpU16Catalog(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        try {
            return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.fpScanU16Catalog(raw(i));
        } catch (com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException e) {
            throw malformed(i, e);
        }
    }

    public final java.util.List<java.lang.Integer> fpOptionalU16Catalog(int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterFirst = first(i);
        if (iap2ParameterFirst == null) {
            return null;
        }
        try {
            return com.shilapi.xcertplay.iap2.wire.Iap2WireCodec.INSTANCE.fpScanU16Catalog(iap2ParameterFirst.getPayload());
        } catch (com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException e) {
            throw malformed(i, e);
        }
    }

    public final com.shilapi.xcertplay.iap2.body.Iap2BodyReader group(int id) {
        return new com.shilapi.xcertplay.iap2.body.Iap2BodyReader(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.INSTANCE.parse(raw(id)));
    }

    public final com.shilapi.xcertplay.iap2.body.Iap2BodyReader fpOpOptionalGroup(int i) {
        byte[] bArrFpOptionalPlain = fpOptionalPlain(i);
        if (bArrFpOptionalPlain != null) {
            return new com.shilapi.xcertplay.iap2.body.Iap2BodyReader(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.INSTANCE.parse(bArrFpOptionalPlain));
        }
        return null;
    }

    public final java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Parameter> list() {
        return this.parameters.asList();
    }

    private final byte[] fpOpScalar(int i, int i2) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2ParameterRequire$default = require$default(this, i, null, 2, null);
        fpRequireDim(iap2ParameterRequire$default, i, i2);
        return iap2ParameterRequire$default.getPayload();
    }

    private final void fpRequireDim(com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2Parameter, int i, int i2) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        if (iap2Parameter.getPayload().length == i2) {
            return;
        }
        throw new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException("Parameter 0x" + hex(i) + " expected " + i2 + " bytes, got " + iap2Parameter.getPayload().length, null, 2, null);
    }

    private final void fpOpRequireEmpty(com.shilapi.xcertplay.iap2.wire.Iap2Parameter iap2Parameter, int i) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        if (iap2Parameter.getPayload().length == 0) {
            return;
        }
        throw new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException("Parameter 0x" + hex(i) + " must be void", null, 2, null);
    }

    private final com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException malformed(int id, com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException failure) {
        return new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException("Malformed parameter 0x" + hex(id), failure);
    }

    private final java.lang.String fpBaseDescription(int i) {
        return "parameter 0x" + hex(i);
    }

    private final java.lang.String hex(int id) {
        java.lang.String string = java.lang.Integer.toString(id, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return kotlin.text.StringsKt.padStart(string, 4, '0');
    }

    /* JADX INFO: compiled from: Iap2BodyReader.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/iap2/body/Iap2BodyReader$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "of", "Lcom/shilapi/xcertplay/iap2/body/Iap2BodyReader;", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "body", "Lcom/shilapi/xcertplay/iap2/wire/Iap2ParameterList;", "endpoint", "Lcom/shilapi/xcertplay/iap2/catalog/Iap2Endpoint;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.iap2.body.Iap2BodyReader of(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
            return new com.shilapi.xcertplay.iap2.body.Iap2BodyReader(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList.INSTANCE.parse(frame.getPayload()), null);
        }

        public final com.shilapi.xcertplay.iap2.body.Iap2BodyReader of(com.shilapi.xcertplay.iap2.wire.Iap2ParameterList body) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
            return new com.shilapi.xcertplay.iap2.body.Iap2BodyReader(body, null);
        }

        public final com.shilapi.xcertplay.iap2.body.Iap2BodyReader of(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint endpoint, com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
            if (frame.getMessageId() != endpoint.getId()) {
                java.lang.String string = java.lang.Integer.toString(frame.getMessageId(), kotlin.text.CharsKt.checkRadix(16));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                throw new java.lang.IllegalArgumentException(("Frame 0x" + string + " is not " + endpoint.getName()).toString());
            }
            return of(frame);
        }
    }
}
