package com.shilapi.xcertplay.adb;

/* JADX INFO: compiled from: AdbPacket.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/adb/AdbPacket;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "command", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "arg0", "arg1", "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(III[B)V", "getCommand", "()I", "getArg0", "getArg1", "getPayload", "()[B", "encode", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdbPacket {
    public static final int AUTH = 1213486401;
    public static final int AUTH_PUBLIC_KEY = 3;
    public static final int AUTH_SIGNATURE = 2;
    public static final int AUTH_TOKEN = 1;
    public static final int CLSE = 1163086915;
    public static final int CNXN = 1314410051;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.adb.AdbPacket.Companion INSTANCE = new com.shilapi.xcertplay.adb.AdbPacket.Companion(null);
    private static final int HEADER_BYTES = 24;
    public static final int MAX_PAYLOAD = 262144;
    public static final int OKAY = 1497451343;
    public static final int OPEN = 1313165391;
    public static final int STLS = 1397511251;
    public static final int VERSION = 16777216;
    public static final int WRTE = 1163154007;
    private final int arg0;
    private final int arg1;
    private final int command;
    private final byte[] payload;

    public AdbPacket(int i, int i2, int i3, byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "payload");
        this.command = i;
        this.arg0 = i2;
        this.arg1 = i3;
        this.payload = bArr;
    }

    /* JADX INFO: renamed from: fpFetchArg0, reason: from getter */
    public final int getArg0() {
        return this.arg0;
    }

    /* JADX INFO: renamed from: fpFetchArg1, reason: from getter */
    public final int getArg1() {
        return this.arg1;
    }

    public final int getCommand() {
        return this.command;
    }

    public final byte[] getPayload() {
        return this.payload;
    }

    public final byte[] encode() {
        java.nio.ByteBuffer byteBufferOrder = java.nio.ByteBuffer.allocate(this.payload.length + 24).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(this.command);
        byteBufferOrder.putInt(this.arg0);
        byteBufferOrder.putInt(this.arg1);
        byteBufferOrder.putInt(this.payload.length);
        int i = 0;
        for (byte b : this.payload) {
            i += b & 255;
        }
        byteBufferOrder.putInt(i);
        byteBufferOrder.putInt(~this.command);
        byteBufferOrder.put(this.payload);
        byte[] bArrArray = byteBufferOrder.array();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    /* JADX INFO: compiled from: AdbPacket.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/adb/AdbPacket$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "CNXN", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "AUTH", "OPEN", "OKAY", "CLSE", "WRTE", "STLS", "VERSION", "MAX_PAYLOAD", "AUTH_TOKEN", "AUTH_SIGNATURE", "AUTH_PUBLIC_KEY", "HEADER_BYTES", "read", "Lcom/shilapi/xcertplay/adb/AdbPacket;", "input", "Ljava/io/InputStream;", "readFully", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "count", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.adb.AdbPacket read(java.io.InputStream input) throws java.io.IOException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
            java.nio.ByteBuffer byteBufferOrder = java.nio.ByteBuffer.wrap(readFully(input, 24)).order(java.nio.ByteOrder.LITTLE_ENDIAN);
            int i = byteBufferOrder.getInt();
            int i2 = byteBufferOrder.getInt();
            int i3 = byteBufferOrder.getInt();
            int i4 = byteBufferOrder.getInt();
            byteBufferOrder.getInt();
            if (byteBufferOrder.getInt() != (~i) || i4 < 0 || i4 >= 262145) {
                throw new java.io.IOException("bad ADB header");
            }
            return new com.shilapi.xcertplay.adb.AdbPacket(i, i2, i3, readFully(input, i4));
        }

        private final byte[] readFully(java.io.InputStream input, int count) throws java.io.IOException {
            byte[] bArr = new byte[count];
            int i = 0;
            while (i < count) {
                int i2 = input.read(bArr, i, count - i);
                if (i2 < 0) {
                    throw new java.io.EOFException("ADB stream ended");
                }
                i += i2;
            }
            return bArr;
        }
    }
}
