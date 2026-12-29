package com.zcplay.ext.cinema;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import com.zcplay.plugin.sdk.GenericPcmProcessor;
import com.zcplay.plugin.sdk.PcmUpmixerSession;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.SurroundLayoutSpec;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaAudioPipeline.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0014J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 H\u0014J\b\u0010!\u001a\u00020\nH\u0014J\u0018\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaExoAudioProcessor;", "Landroidx/media3/common/audio/BaseAudioProcessor;", "context", "Landroid/content/Context;", "surroundEnabledProvider", "Lkotlin/Function0;", "", "onChannelLabelChanged", "Lkotlin/Function1;", "", "", "surroundInstalledProvider", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "upmixer", "Lcom/zcplay/plugin/sdk/PcmUpmixerSession;", "dspChain", "", "Lcom/zcplay/plugin/sdk/GenericPcmProcessor;", "scratchIn", "", "configuredOutChannels", "", "configuredSampleRate", "onConfigure", "Landroidx/media3/common/audio/AudioProcessor$AudioFormat;", "inputAudioFormat", "queueInput", "inputBuffer", "Ljava/nio/ByteBuffer;", "onFlush", "streamMetadata", "Landroidx/media3/common/audio/AudioProcessor$StreamMetadata;", "onReset", "probeAudioTrackLayout", "sampleRate", "spec", "Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "releaseProcessors", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaExoAudioProcessor extends BaseAudioProcessor {
    private int configuredOutChannels;
    private int configuredSampleRate;
    private final Context context;
    private List<? extends GenericPcmProcessor> dspChain;
    private final Function1<String, Unit> onChannelLabelChanged;
    private byte[] scratchIn;
    private final Function0<Boolean> surroundEnabledProvider;
    private final Function0<Boolean> surroundInstalledProvider;
    private PcmUpmixerSession upmixer;

    public /* synthetic */ CinemaExoAudioProcessor(Context context, Function0 function0, Function1 function1, Function0 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function0, function1, (i & 8) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.CinemaExoAudioProcessor$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Boolean.valueOf(CinemaExoAudioProcessor._init_$lambda$0());
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return CinemaAudioPipeline.INSTANCE.fpVerifySpatialUpmixModInstalled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CinemaExoAudioProcessor(Context context, Function0<Boolean> function0, Function1<? super String, Unit> function1, Function0<Boolean> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "surroundEnabledProvider");
        Intrinsics.checkNotNullParameter(function1, "onChannelLabelChanged");
        Intrinsics.checkNotNullParameter(function2, "surroundInstalledProvider");
        this.context = context;
        this.surroundEnabledProvider = function0;
        this.onChannelLabelChanged = function1;
        this.surroundInstalledProvider = function2;
        this.dspChain = CollectionsKt.emptyList();
        this.scratchIn = new byte[0];
        this.configuredOutChannels = 2;
        this.configuredSampleRate = 48000;
    }

    protected AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat inputAudioFormat) {
        List<? extends GenericPcmProcessor> listEmptyList;
        List<SurroundLayoutSpec> listListOf;
        PcmUpmixerSession pcmUpmixerSessionCreatePcmUpmixer;
        Intrinsics.checkNotNullParameter(inputAudioFormat, "inputAudioFormat");
        releaseProcessors();
        if (inputAudioFormat.encoding != 2 || inputAudioFormat.sampleRate <= 0) {
            AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.NOT_SET;
            Intrinsics.checkNotNullExpressionValue(audioFormat, "NOT_SET");
            return audioFormat;
        }
        this.configuredSampleRate = inputAudioFormat.sampleRate;
        boolean z = ((Boolean) this.surroundEnabledProvider.invoke()).booleanValue() && ((Boolean) this.surroundInstalledProvider.invoke()).booleanValue();
        if (z && inputAudioFormat.channelCount == 2) {
            if (Build.VERSION.SDK_INT >= 32) {
                listListOf = CollectionsKt.listOf(new SurroundLayoutSpec[]{CinemaAudioPipeline.INSTANCE.fpGrid714(), CinemaAudioPipeline.INSTANCE.fpGrid51()});
            } else {
                listListOf = CollectionsKt.listOf(CinemaAudioPipeline.INSTANCE.fpGrid51());
            }
            for (SurroundLayoutSpec surroundLayoutSpec : listListOf) {
                if (fpProbeSoundTrackGrid(inputAudioFormat.sampleRate, surroundLayoutSpec) && (pcmUpmixerSessionCreatePcmUpmixer = PluginRegistry.INSTANCE.createPcmUpmixer(inputAudioFormat.sampleRate, surroundLayoutSpec, CinemaAudioPipeline.INSTANCE.fpBaseTheaterLevels(), surroundLayoutSpec.getMask())) != null) {
                    this.upmixer = pcmUpmixerSessionCreatePcmUpmixer;
                    this.configuredOutChannels = surroundLayoutSpec.getChannels();
                    this.dspChain = PluginRegistry.INSTANCE.createGenericPcmProcessors(this.context, this.configuredSampleRate, this.configuredOutChannels);
                    this.onChannelLabelChanged.invoke(surroundLayoutSpec.getLabel());
                    return new AudioProcessor.AudioFormat(inputAudioFormat.sampleRate, surroundLayoutSpec.getChannels(), 2);
                }
            }
        }
        this.configuredOutChannels = inputAudioFormat.channelCount;
        if (z) {
            listEmptyList = PluginRegistry.INSTANCE.createGenericPcmProcessors(this.context, this.configuredSampleRate, this.configuredOutChannels);
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.dspChain = listEmptyList;
        Function1<String, Unit> function1 = this.onChannelLabelChanged;
        int i = this.configuredOutChannels;
        function1.invoke(i >= 6 ? i + "ch" : "2.0");
        if (!this.dspChain.isEmpty()) {
            return inputAudioFormat;
        }
        AudioProcessor.AudioFormat audioFormat2 = AudioProcessor.AudioFormat.NOT_SET;
        Intrinsics.checkNotNull(audioFormat2);
        return audioFormat2;
    }

    public void queueInput(ByteBuffer inputBuffer) {
        byte[] output;
        Intrinsics.checkNotNullParameter(inputBuffer, "inputBuffer");
        int iRemaining = inputBuffer.remaining();
        if (iRemaining <= 0) {
            return;
        }
        if (this.scratchIn.length < iRemaining) {
            this.scratchIn = new byte[iRemaining];
        }
        inputBuffer.get(this.scratchIn, 0, iRemaining);
        PcmUpmixerSession pcmUpmixerSession = this.upmixer;
        if (pcmUpmixerSession != null) {
            iRemaining = pcmUpmixerSession.process(this.scratchIn, 0, iRemaining);
            output = pcmUpmixerSession.getOutput();
        } else {
            output = this.scratchIn;
        }
        byte[] bArr = output;
        int i = iRemaining;
        if (i <= 0) {
            return;
        }
        for (GenericPcmProcessor genericPcmProcessor : this.dspChain) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaExoAudioProcessor cinemaExoAudioProcessor = this;
                genericPcmProcessor.processInPlace(bArr, 0, i, this.configuredSampleRate, this.configuredOutChannels);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(i);
        Intrinsics.checkNotNullExpressionValue(byteBufferReplaceOutputBuffer, "replaceOutputBuffer(...)");
        byteBufferReplaceOutputBuffer.put(bArr, 0, i);
        byteBufferReplaceOutputBuffer.flip();
    }

    protected void onFlush(AudioProcessor.StreamMetadata streamMetadata) {
        Intrinsics.checkNotNullParameter(streamMetadata, "streamMetadata");
        PcmUpmixerSession pcmUpmixerSession = this.upmixer;
        if (pcmUpmixerSession != null) {
            pcmUpmixerSession.reset();
        }
        for (GenericPcmProcessor genericPcmProcessor : this.dspChain) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaExoAudioProcessor cinemaExoAudioProcessor = this;
                genericPcmProcessor.reset();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    protected void onReset() {
        releaseProcessors();
    }

    private final boolean fpProbeSoundTrackGrid(int i, SurroundLayoutSpec surroundLayoutSpec) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            CinemaExoAudioProcessor cinemaExoAudioProcessor = this;
            int minBufferSize = AudioTrack.getMinBufferSize(i, surroundLayoutSpec.getMask(), 2);
            if (minBufferSize <= 0) {
                return false;
            }
            boolean z = true;
            AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i).setChannelMask(surroundLayoutSpec.getMask()).build()).setBufferSizeInBytes(RangesKt.coerceAtLeast(minBufferSize, surroundLayoutSpec.getChannels() * 1024)).setTransferMode(1).build();
            Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
            if (audioTrackBuild.getState() != 1) {
                z = false;
            }
            audioTrackBuild.release();
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    private final void releaseProcessors() {
        PcmUpmixerSession pcmUpmixerSession = this.upmixer;
        if (pcmUpmixerSession != null) {
            pcmUpmixerSession.reset();
        }
        this.upmixer = null;
        for (GenericPcmProcessor genericPcmProcessor : this.dspChain) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaExoAudioProcessor cinemaExoAudioProcessor = this;
                genericPcmProcessor.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        this.dspChain = CollectionsKt.emptyList();
    }
}
