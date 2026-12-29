package com.zcplay.ext.surround;

import android.content.Context;
import android.content.SharedPreferences;
import com.zcplay.plugin.sdk.AudioCapabilityOverlay;
import com.zcplay.plugin.sdk.AudioPipelineHook;
import com.zcplay.plugin.sdk.GenericPcmProcessor;
import com.zcplay.plugin.sdk.PcmUpmixerSession;
import com.zcplay.plugin.sdk.PluginMeta;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.SpatialAudioDecoderSession;
import com.zcplay.plugin.sdk.SurroundLayoutSpec;
import com.zcplay.plugin.sdk.SurroundLevelsSpec;
import com.zcplay.plugin.sdk.ZkExtensionPlugin;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurroundUpmixExtensionPlugin.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J(\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001bH\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/zcplay/ext/surround/SurroundUpmixExtensionPlugin;", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "Lcom/zcplay/plugin/sdk/AudioPipelineHook;", "<init>", "()V", "meta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "getMeta", "()Lcom/zcplay/plugin/sdk/PluginMeta;", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "runtimeHost", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "onPluginAttach", "", "host", "registry", "Lcom/zcplay/plugin/sdk/PluginRegistry;", "onPluginDetach", "readPersistedSoftLimiterEnabled", "", "readPersistedCleanBassControlEnabled", "createPcmUpmixer", "Lcom/zcplay/plugin/sdk/PcmUpmixerSession;", "sampleRate", "", "layout", "Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "initialLevels", "Lcom/zcplay/plugin/sdk/SurroundLevelsSpec;", "mixedMask", "Companion", "ext-surround-upmix"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SurroundUpmixExtensionPlugin implements ZkExtensionPlugin, AudioPipelineHook {
    public static final String EXTENSION_ID = "music_surround_upmix";
    private volatile PluginRuntimeHost runtimeHost;
    private final PluginMeta meta = new PluginMeta(EXTENSION_ID, "ext-surround-upmix", "多声道音乐环绕混音", "3.3.0", 30300, "纯线性满血 5.1 / 7.1 / 7.1.4 环绕混音引擎（全频同相黄金矩阵、可选低频纯净控制与高阈值兜底保护）");
    private final String extensionId = EXTENSION_ID;

    public AudioCapabilityOverlay advertiseAudioCapabilities(Context context) {
        return super.advertiseAudioCapabilities(context);
    }

    public GenericPcmProcessor createGenericPcmProcessor(Context context, int i, int i2) {
        return super.createGenericPcmProcessor(context, i, i2);
    }

    public SpatialAudioDecoderSession createSpatialDecoder(Context context, String str, Function1<? super String, Unit> function1) {
        return super.createSpatialDecoder(context, str, function1);
    }

    public Boolean inspectDolbyJocMetadata(byte[] bArr) {
        return super.inspectDolbyJocMetadata(bArr);
    }

    public PluginMeta getMeta() {
        return this.meta;
    }

    public String getExtensionId() {
        return this.extensionId;
    }

    public void onPluginAttach(PluginRuntimeHost host, PluginRegistry registry) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.runtimeHost = host;
        registry.registerAudioHook(this);
    }

    public void onPluginDetach() {
        this.runtimeHost = null;
    }

    private final boolean fpScanPersistedSoftLimiterEnabled() {
        Object obj;
        Context applicationContext;
        SharedPreferences sharedPreferences;
        try {
            Result.Companion companion = Result.Companion;
            SurroundUpmixExtensionPlugin surroundUpmixExtensionPlugin = this;
            PluginRuntimeHost pluginRuntimeHost = this.runtimeHost;
            obj = Result.constructor-impl(Boolean.valueOf((pluginRuntimeHost == null || (applicationContext = pluginRuntimeHost.getApplicationContext()) == null || (sharedPreferences = applicationContext.getSharedPreferences("xcertplay_airplay", 0)) == null) ? true : sharedPreferences.getBoolean("music_surround_soft_limiter", true)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = true;
        }
        return ((Boolean) obj).booleanValue();
    }

    private final boolean fpScanPersistedTidyBassControlEnabled() {
        Object obj;
        Context applicationContext;
        SharedPreferences sharedPreferences;
        try {
            Result.Companion companion = Result.Companion;
            SurroundUpmixExtensionPlugin surroundUpmixExtensionPlugin = this;
            PluginRuntimeHost pluginRuntimeHost = this.runtimeHost;
            obj = Result.constructor-impl(Boolean.valueOf((pluginRuntimeHost == null || (applicationContext = pluginRuntimeHost.getApplicationContext()) == null || (sharedPreferences = applicationContext.getSharedPreferences("xcertplay_airplay", 0)) == null) ? false : sharedPreferences.getBoolean("music_surround_clean_bass", false)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public PcmUpmixerSession createPcmUpmixer(int sampleRate, SurroundLayoutSpec layout, SurroundLevelsSpec initialLevels, int mixedMask) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(initialLevels, "initialLevels");
        return new MusicSurroundUpmixerEngine(sampleRate, layout, initialLevels, mixedMask, fpScanPersistedSoftLimiterEnabled(), fpScanPersistedTidyBassControlEnabled());
    }
}
