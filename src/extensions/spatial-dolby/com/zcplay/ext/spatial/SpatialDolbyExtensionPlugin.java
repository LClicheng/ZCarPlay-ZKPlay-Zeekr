package com.zcplay.ext.spatial;

import android.content.Context;
import com.shilapi.xcertplay.media.ApacAudioDecoderImpl;
import com.shilapi.xcertplay.media.ApacNative;
import com.shilapi.xcertplay.media.DolbyJocMetadata;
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
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpatialDolbyExtensionPlugin.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016¢\u0006\u0002\u0010\u001eJ0\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\n2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120#H\u0016J&\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\n2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120#H\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/zcplay/ext/spatial/SpatialDolbyExtensionPlugin;", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "Lcom/zcplay/plugin/sdk/AudioPipelineHook;", "<init>", "()V", "meta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "getMeta", "()Lcom/zcplay/plugin/sdk/PluginMeta;", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "nativeLoaded", "", "nativeDir", "Ljava/io/File;", "onPluginAttach", "", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "registry", "Lcom/zcplay/plugin/sdk/PluginRegistry;", "advertiseAudioCapabilities", "Lcom/zcplay/plugin/sdk/AudioCapabilityOverlay;", "context", "Landroid/content/Context;", "inspectDolbyJocMetadata", "accessUnit", "", "([B)Ljava/lang/Boolean;", "createSpatialDecoder", "Lcom/zcplay/plugin/sdk/SpatialAudioDecoderSession;", "nativeLibDir", "onLog", "Lkotlin/Function1;", "ensureNativeLoaded", "dirPath", "Companion", "ext-spatial-dolby"}, k = ApacNative.EXPECTED_API_VERSION, mv = {2, 2, 0}, xi = 48)
public final class SpatialDolbyExtensionPlugin implements ZkExtensionPlugin, AudioPipelineHook {
    public static final String EXTENSION_ID = "spatial_audio_dolby";
    private static final String NATIVE_LIB_NAME = "libzcplay_apac.so";
    private volatile File nativeDir;
    private volatile boolean nativeLoaded;
    private final PluginMeta meta = new PluginMeta(EXTENSION_ID, "ext-spatial-dolby", "杜比与 APAC 空间音频", "2.1.1", 20101, "原生 APAC 空间音频解码、多声道声场映射与 E-AC-3 JOC 杜比全景声解析");
    private final String extensionId = EXTENSION_ID;

    public GenericPcmProcessor createGenericPcmProcessor(Context context, int i, int i2) {
        return super.createGenericPcmProcessor(context, i, i2);
    }

    public PcmUpmixerSession createPcmUpmixer(int i, SurroundLayoutSpec surroundLayoutSpec, SurroundLevelsSpec surroundLevelsSpec, int i2) {
        return super.createPcmUpmixer(i, surroundLayoutSpec, surroundLevelsSpec, i2);
    }

    public void onPluginDetach() {
        super.onPluginDetach();
    }

    public PluginMeta getMeta() {
        return this.meta;
    }

    public String getExtensionId() {
        return this.extensionId;
    }

    public void onPluginAttach(final PluginRuntimeHost host, PluginRegistry registry) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.nativeDir = registry.nativeLibDirFor(EXTENSION_ID);
        File file = this.nativeDir;
        fpGuardNativeLoaded(file != null ? file.getAbsolutePath() : null, new Function1() { // from class: com.zcplay.ext.spatial.SpatialDolbyExtensionPlugin$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return SpatialDolbyExtensionPlugin.onPluginAttach$lambda$0(host, (String) obj);
            }
        });
        registry.registerAudioHook(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPluginAttach$lambda$0(PluginRuntimeHost pluginRuntimeHost, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        pluginRuntimeHost.log("ZCarPlay-SpatialDolby", str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    public AudioCapabilityOverlay advertiseAudioCapabilities(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.nativeLoaded) {
            z = true;
        } else {
            File file = this.nativeDir;
            if (fpGuardNativeLoaded(file != null ? file.getAbsolutePath() : null, new Function1() { // from class: com.zcplay.ext.spatial.SpatialDolbyExtensionPlugin$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return SpatialDolbyExtensionPlugin.advertiseAudioCapabilities$lambda$1((String) obj);
                }
            })) {
                z = true;
            } else {
                z = false;
            }
        }
        return new AudioCapabilityOverlay(true, true, z, (List) null, 8, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit advertiseAudioCapabilities$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public Boolean inspectDolbyJocMetadata(byte[] accessUnit) {
        Intrinsics.checkNotNullParameter(accessUnit, "accessUnit");
        return DolbyJocMetadata.inspect(accessUnit);
    }

    public SpatialAudioDecoderSession createSpatialDecoder(Context context, String nativeLibDir, Function1<? super String, Unit> onLog) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onLog, "onLog");
        if (nativeLibDir == null) {
            File file = this.nativeDir;
            nativeLibDir = file != null ? file.getAbsolutePath() : null;
        }
        if (fpGuardNativeLoaded(nativeLibDir, onLog)) {
            return new ApacAudioDecoderImpl(onLog);
        }
        return null;
    }

    private final synchronized boolean fpGuardNativeLoaded(String str, Function1<? super String, Unit> function1) {
        Object obj;
        boolean z = true;
        if (this.nativeLoaded) {
            return true;
        }
        File file = str != null ? new File(str, NATIVE_LIB_NAME) : null;
        try {
            Result.Companion companion = Result.Companion;
            SpatialDolbyExtensionPlugin spatialDolbyExtensionPlugin = this;
            if (file != null && file.isFile()) {
                System.load(file.getAbsolutePath());
            } else {
                System.loadLibrary("zcplay_apac");
            }
            int iNativeApiVersion = ApacNative.nativeApiVersion();
            if (iNativeApiVersion == 1) {
                this.nativeLoaded = true;
                function1.invoke("APAC spatial plugin loaded native lib api=" + iNativeApiVersion);
            } else {
                function1.invoke("APAC spatial plugin native ABI mismatch got=" + iNativeApiVersion);
                z = false;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            function1.invoke("APAC spatial plugin native load failed: " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }
}
