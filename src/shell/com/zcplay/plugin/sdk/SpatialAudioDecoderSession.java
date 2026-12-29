package com.zcplay.plugin.sdk;

import kotlin.Metadata;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J>\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u0004H&J\b\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u0019H&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0012\u0010\t\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0012\u0010\u000b\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/SpatialAudioDecoderSession;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "sourceChannels", "", "getSourceChannels", "()I", "frameLength", "getFrameLength", "sampleRate", "getSampleRate", "layoutTag", "getLayoutTag", "configureIfNeeded", "", "cookie", "", "decode", "Lcom/zcplay/plugin/sdk/SpatialDecodedFrame;", "packet", "offset", "length", "trimStartFrames", "trimEndFrames", "reset", "", "close", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SpatialAudioDecoderSession extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    boolean configureIfNeeded(byte[] cookie);

    SpatialDecodedFrame decode(byte[] cookie, byte[] packet, int offset, int length, int trimStartFrames, int trimEndFrames);

    int getFrameLength();

    int getLayoutTag();

    int getSampleRate();

    int getSourceChannels();

    void reset();

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ SpatialDecodedFrame decode$default(SpatialAudioDecoderSession spatialAudioDecoderSession, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i5 & 16) != 0) {
            i3 = 0;
        }
        if ((i5 & 32) != 0) {
            i4 = 0;
        }
        return spatialAudioDecoderSession.decode(bArr, bArr2, i, i2, i3, i4);
    }
}
