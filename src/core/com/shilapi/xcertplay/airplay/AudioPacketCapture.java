package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AudioPacketCapture.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0015H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AudioPacketCapture;", "Ljava/io/Closeable;", "directory", "Ljava/io/File;", "streamType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maxPackets", "maxBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/io/File;IIJ)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "packets", "bytesWritten", "output", "Ljava/io/DataOutputStream;", "file", "getFile", "()Ljava/io/File;", "record", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wire", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rtp", "sample", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([B[BLjava/lang/Integer;Ljava/lang/Throwable;)V", "close", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioPacketCapture implements java.io.Closeable {
    private static final com.shilapi.xcertplay.airplay.AudioPacketCapture.Companion Companion = new com.shilapi.xcertplay.airplay.AudioPacketCapture.Companion(null);

    @java.lang.Deprecated
    public static final int FLUSH_INTERVAL_PACKETS = 16;

    @java.lang.Deprecated
    public static final int HEADER_BYTES = 16;
    private static final byte[] MAGIC;

    @java.lang.Deprecated
    public static final java.lang.String TAG = "xcertplay-usb";

    @java.lang.Deprecated
    public static final int VERSION = 1;
    private long bytesWritten;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private final java.io.File file;
    private final long maxBytes;
    private final int maxPackets;
    private final java.io.DataOutputStream output;
    private int packets;
    private final int streamType;

    public AudioPacketCapture(java.io.File file, int i, int i2, long j) {
        java.io.File file2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "directory");
        this.streamType = i;
        this.maxPackets = i2;
        this.maxBytes = j;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        byte[] bArr = MAGIC;
        this.bytesWritten = bArr.length + 16;
        java.io.DataOutputStream dataOutputStream = null;
        java.io.File file3 = (file.isDirectory() || file.mkdirs()) ? file : null;
        if (file3 == null) {
            file2 = new java.io.File(file, "audio-capture-unavailable-type-" + i + ".xcap");
        } else {
            file2 = new java.io.File(file3, "audio-" + java.lang.System.currentTimeMillis() + "-type-" + i + ".xcap");
        }
        this.file = file2;
        if (file3 != null) {
            try {
                java.io.DataOutputStream dataOutputStream2 = new java.io.DataOutputStream(new java.io.BufferedOutputStream(new java.io.FileOutputStream(file2, false)));
                dataOutputStream2.write(bArr);
                dataOutputStream2.writeInt(1);
                dataOutputStream2.writeInt(i);
                dataOutputStream2.writeLong(java.lang.System.currentTimeMillis());
                dataOutputStream2.flush();
                com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "audio capture started type=" + i + " file=" + file2.getAbsolutePath());
                dataOutputStream = dataOutputStream2;
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "audio capture could not open type=" + this.streamType, e);
            }
        }
        this.output = dataOutputStream;
    }

    public /* synthetic */ AudioPacketCapture(java.io.File file, int i, int i2, long j, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(file, i, (i3 & 4) != 0 ? com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE : i2, (i3 & 8) != 0 ? 16777216L : j);
    }

    public final java.io.File getFile() {
        return this.file;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c A[Catch: all -> 0x00d2, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001e, B:15:0x0029, B:17:0x002f, B:20:0x003e, B:22:0x0045, B:23:0x0046, B:25:0x0054, B:28:0x0059, B:30:0x0064, B:32:0x0067, B:34:0x006e, B:35:0x0072, B:37:0x008b, B:38:0x0090, B:40:0x00a4, B:41:0x00a9, B:43:0x00af, B:47:0x00cc, B:46:0x00b4, B:19:0x003c), top: B:56:0x0016, inners: #1 }] */
    public final void record(byte[] wire, byte[] rtp, java.lang.Integer sample, java.lang.Throwable error) {
        byte[] bytes;
        java.lang.String message;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wire, "wire");
        if (this.output == null || this.closed.get()) {
            return;
        }
        synchronized (this) {
            if (!this.closed.get() && this.packets < this.maxPackets) {
                if (error == null || (message = error.getMessage()) == null) {
                    bytes = new byte[0];
                } else {
                    bytes = message.getBytes(kotlin.text.Charsets.UTF_8);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    if (bytes == null) {
                        bytes = new byte[0];
                    }
                }
                long length = ((long) wire.length) + 24 + ((long) (rtp != null ? rtp.length : 0)) + ((long) bytes.length);
                if (this.bytesWritten + length > this.maxBytes) {
                    close();
                    return;
                }
                try {
                    this.output.writeInt(wire.length);
                    this.output.writeInt(rtp != null ? rtp.length : -1);
                    this.output.writeInt(sample != null ? sample.intValue() : -1);
                    this.output.writeLong(java.lang.System.nanoTime());
                    this.output.writeInt(bytes.length);
                    this.output.write(wire);
                    if (rtp != null) {
                        this.output.write(rtp);
                    }
                    this.output.write(bytes);
                    int i = this.packets + 1;
                    this.packets = i;
                    this.bytesWritten += length;
                    if (i % 16 == 0) {
                        this.output.flush();
                    }
                    if (this.packets >= this.maxPackets) {
                        close();
                    }
                } catch (java.lang.Exception e) {
                    com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "audio capture write failed type=" + this.streamType, e);
                    close();
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            try {
                java.io.DataOutputStream dataOutputStream = this.output;
                if (dataOutputStream != null) {
                    dataOutputStream.flush();
                }
                java.io.DataOutputStream dataOutputStream2 = this.output;
                if (dataOutputStream2 != null) {
                    dataOutputStream2.close();
                }
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "audio capture close failed type=" + this.streamType, e);
            } finally {
                if (this.output != null) {
                    com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "audio capture stopped type=" + this.streamType + " packets=" + this.packets + " bytes=" + this.bytesWritten + " file=" + this.file.getAbsolutePath());
                }
            }
        }
    }

    /* JADX INFO: compiled from: AudioPacketCapture.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AudioPacketCapture$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "VERSION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "HEADER_BYTES", "FLUSH_INTERVAL_PACKETS", "MAGIC", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getMAGIC", "()[B", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final byte[] fpFetchMagic() {
            return com.shilapi.xcertplay.airplay.AudioPacketCapture.MAGIC;
        }
    }

    static {
        byte[] bytes = "XCAUDIO1".getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        MAGIC = bytes;
    }
}
