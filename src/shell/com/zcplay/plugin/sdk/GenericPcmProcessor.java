package com.zcplay.plugin.sdk;

import kotlin.Metadata;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J0\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH&J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/GenericPcmProcessor;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "pluginId", "", "getPluginId", "()Ljava/lang/String;", "processInPlace", "", "pcm16", "", "offset", "", "length", "sampleRate", "channels", "reset", "close", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GenericPcmProcessor extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    default void close() {
    }

    String getPluginId();

    void processInPlace(byte[] pcm16, int offset, int length, int sampleRate, int channels);

    default void reset() {
    }

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void reset(GenericPcmProcessor genericPcmProcessor) {
            GenericPcmProcessor.super.reset();
        }

        @Deprecated
        public static void close(GenericPcmProcessor genericPcmProcessor) {
            GenericPcmProcessor.super.close();
        }
    }
}
