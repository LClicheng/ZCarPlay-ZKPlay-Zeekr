package com.zcplay.plugin.sdk;

import android.content.Context;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eJ0\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J,\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0018H\u0016J\"\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u0018H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/AudioPipelineHook;", "", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "advertiseAudioCapabilities", "Lcom/zcplay/plugin/sdk/AudioCapabilityOverlay;", "context", "Landroid/content/Context;", "inspectDolbyJocMetadata", "", "accessUnit", "", "([B)Ljava/lang/Boolean;", "createSpatialDecoder", "Lcom/zcplay/plugin/sdk/SpatialAudioDecoderSession;", "nativeLibDir", "onLog", "Lkotlin/Function1;", "", "createPcmUpmixer", "Lcom/zcplay/plugin/sdk/PcmUpmixerSession;", "sampleRate", "", TtmlNode.TAG_LAYOUT, "Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "initialLevels", "Lcom/zcplay/plugin/sdk/SurroundLevelsSpec;", "mixedMask", "createGenericPcmProcessor", "Lcom/zcplay/plugin/sdk/GenericPcmProcessor;", "channels", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AudioPipelineHook {
    default AudioCapabilityOverlay advertiseAudioCapabilities(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    default GenericPcmProcessor createGenericPcmProcessor(Context context, int sampleRate, int channels) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    default PcmUpmixerSession createPcmUpmixer(int sampleRate, SurroundLayoutSpec layout, SurroundLevelsSpec initialLevels, int mixedMask) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(initialLevels, "initialLevels");
        return null;
    }

    default SpatialAudioDecoderSession createSpatialDecoder(Context context, String nativeLibDir, Function1<? super String, Unit> onLog) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onLog, "onLog");
        return null;
    }

    String getExtensionId();

    default Boolean inspectDolbyJocMetadata(byte[] accessUnit) {
        Intrinsics.checkNotNullParameter(accessUnit, "accessUnit");
        return null;
    }

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static AudioCapabilityOverlay advertiseAudioCapabilities(AudioPipelineHook audioPipelineHook, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AudioPipelineHook.super.advertiseAudioCapabilities(context);
        }

        @Deprecated
        public static Boolean inspectDolbyJocMetadata(AudioPipelineHook audioPipelineHook, byte[] accessUnit) {
            Intrinsics.checkNotNullParameter(accessUnit, "accessUnit");
            return AudioPipelineHook.super.inspectDolbyJocMetadata(accessUnit);
        }

        @Deprecated
        public static SpatialAudioDecoderSession createSpatialDecoder(AudioPipelineHook audioPipelineHook, Context context, String str, Function1<? super String, Unit> onLog) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onLog, "onLog");
            return AudioPipelineHook.super.createSpatialDecoder(context, str, onLog);
        }

        @Deprecated
        public static PcmUpmixerSession createPcmUpmixer(AudioPipelineHook audioPipelineHook, int i, SurroundLayoutSpec layout, SurroundLevelsSpec initialLevels, int i2) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(initialLevels, "initialLevels");
            return AudioPipelineHook.super.createPcmUpmixer(i, layout, initialLevels, i2);
        }

        @Deprecated
        public static GenericPcmProcessor createGenericPcmProcessor(AudioPipelineHook audioPipelineHook, Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AudioPipelineHook.super.createGenericPcmProcessor(context, i, i2);
        }
    }

    static /* synthetic */ PcmUpmixerSession createPcmUpmixer$default(AudioPipelineHook audioPipelineHook, int i, SurroundLayoutSpec surroundLayoutSpec, SurroundLevelsSpec surroundLevelsSpec, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPcmUpmixer");
        }
        if ((i3 & 8) != 0) {
            i2 = surroundLayoutSpec.getMask();
        }
        return audioPipelineHook.createPcmUpmixer(i, surroundLayoutSpec, surroundLevelsSpec, i2);
    }
}
