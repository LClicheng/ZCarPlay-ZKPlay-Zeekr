package com.zcplay.plugin.sdk;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/MainMusicPreMixHook;", "Lcom/zcplay/plugin/sdk/AudioPipelineHook;", "createPreMixProcessor", "Lcom/zcplay/plugin/sdk/GenericPcmProcessor;", "context", "Landroid/content/Context;", "sampleRate", "", "channels", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MainMusicPreMixHook extends AudioPipelineHook {
    GenericPcmProcessor createPreMixProcessor(Context context, int sampleRate, int channels);

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static AudioCapabilityOverlay advertiseAudioCapabilities(MainMusicPreMixHook mainMusicPreMixHook, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return MainMusicPreMixHook.super.advertiseAudioCapabilities(context);
        }

        @Deprecated
        public static GenericPcmProcessor createGenericPcmProcessor(MainMusicPreMixHook mainMusicPreMixHook, Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(context, "context");
            return MainMusicPreMixHook.super.createGenericPcmProcessor(context, i, i2);
        }

        @Deprecated
        public static PcmUpmixerSession createPcmUpmixer(MainMusicPreMixHook mainMusicPreMixHook, int i, SurroundLayoutSpec layout, SurroundLevelsSpec initialLevels, int i2) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(initialLevels, "initialLevels");
            return MainMusicPreMixHook.super.createPcmUpmixer(i, layout, initialLevels, i2);
        }

        @Deprecated
        public static SpatialAudioDecoderSession createSpatialDecoder(MainMusicPreMixHook mainMusicPreMixHook, Context context, String str, Function1<? super String, Unit> onLog) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onLog, "onLog");
            return MainMusicPreMixHook.super.createSpatialDecoder(context, str, onLog);
        }

        @Deprecated
        public static Boolean inspectDolbyJocMetadata(MainMusicPreMixHook mainMusicPreMixHook, byte[] accessUnit) {
            Intrinsics.checkNotNullParameter(accessUnit, "accessUnit");
            return MainMusicPreMixHook.super.inspectDolbyJocMetadata(accessUnit);
        }
    }
}
