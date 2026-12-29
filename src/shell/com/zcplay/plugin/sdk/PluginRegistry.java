package com.zcplay.plugin.sdk;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.zcplay.shell.api.ActivityDelegate;
import com.zcplay.shell.api.ServiceDelegate;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginRegistry.kt */
@Metadata(d1 = {"\u0000à\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002³\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0006J*\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020-2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0015J2\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020-2\b\u0010@\u001a\u0004\u0018\u00010\u00152\b\u0010A\u001a\u0004\u0018\u00010\u0015J\u0010\u0010B\u001a\u0004\u0018\u00010\u00152\u0006\u0010C\u001a\u00020\u0006J\u0010\u0010D\u001a\u0004\u0018\u00010\u00152\u0006\u0010C\u001a\u00020\u0006J\u000e\u0010E\u001a\u00020\t2\u0006\u0010C\u001a\u00020\u0006J\u000e\u0010F\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020\u0006J\f\u0010G\u001a\b\u0012\u0004\u0012\u00020I0HJ\u0016\u0010J\u001a\u00020\t2\u0006\u0010C\u001a\u00020\u00062\u0006\u0010K\u001a\u00020\u0006J\u0014\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010M2\u0006\u0010K\u001a\u00020\u0006J\u000e\u0010N\u001a\u00020\t2\u0006\u0010O\u001a\u00020\u0019J\u000e\u0010P\u001a\u00020\t2\u0006\u0010Q\u001a\u00020\u001bJ\u000e\u0010R\u001a\u00020\t2\u0006\u0010Q\u001a\u00020\u001dJ\u000e\u0010S\u001a\u00020\t2\u0006\u0010Q\u001a\u00020\u001fJ\u000e\u0010T\u001a\u00020\t2\u0006\u0010Q\u001a\u00020!J\u000e\u0010U\u001a\u00020\t2\u0006\u0010Q\u001a\u00020#J\u000e\u0010V\u001a\u00020\t2\u0006\u0010Q\u001a\u00020%J\u001e\u0010W\u001a\b\u0012\u0004\u0012\u00020X0H2\u0006\u0010Y\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010\\J\u0014\u0010]\u001a\u00020\t2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020(0HJ\u0014\u0010_\u001a\b\u0012\u0004\u0012\u00020(0H2\u0006\u0010Y\u001a\u00020ZJ\u000e\u0010`\u001a\u00020a2\u0006\u0010[\u001a\u00020\\J\u0015\u0010b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010c\u001a\u00020d¢\u0006\u0002\u0010eJ2\u0010f\u001a\u0004\u0018\u00010g2\u0006\u0010[\u001a\u00020\\2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0iJ*\u0010j\u001a\u0004\u0018\u00010k2\u0006\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020q2\b\b\u0002\u0010r\u001a\u00020mJ$\u0010s\u001a\b\u0012\u0004\u0012\u00020t0H2\u0006\u0010[\u001a\u00020\\2\u0006\u0010l\u001a\u00020m2\u0006\u0010u\u001a\u00020mJ$\u0010v\u001a\b\u0012\u0004\u0012\u00020t0H2\u0006\u0010[\u001a\u00020\\2\u0006\u0010l\u001a\u00020m2\u0006\u0010u\u001a\u00020mJ\u0007\u0010\u0083\u0001\u001a\u00020\u000eJ\u0007\u0010\u0084\u0001\u001a\u00020\u0006J\u001e\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\b\u0010\u0087\u0001\u001a\u00030\u0088\u00012\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001J(\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010H2\u0006\u0010[\u001a\u00020\\2\u0007\u0010\u008d\u0001\u001a\u00020m2\u0007\u0010\u008e\u0001\u001a\u00020\u000eJ\u000f\u0010\u008f\u0001\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0006J\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001J'\u0010\u0092\u0001\u001a\u00020\t2\u0006\u0010[\u001a\u00020\\2\u0016\u0010\u0093\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0094\u0001J\u0011\u0010\u0095\u0001\u001a\u00020\t2\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001J\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u0001J\u0019\u0010\u009a\u0001\u001a\u00020\u000e2\u0007\u0010\u009b\u0001\u001a\u00020m2\u0007\u0010\u009c\u0001\u001a\u00020\u000eJ\u001f\u0010\u009d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010H2\u0006\u0010[\u001a\u00020\\2\u0007\u0010\u008e\u0001\u001a\u00020\u000eJ!\u0010\u009e\u0001\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010H2\b\u0010 \u0001\u001a\u00030¡\u00012\u0007\u0010\u008e\u0001\u001a\u00020\u000eJ%\u0010¢\u0001\u001a\u0005\u0018\u00010£\u00012\u0006\u0010C\u001a\u00020\u00062\u0007\u0010¤\u0001\u001a\u00020\u00062\b\u0010 \u0001\u001a\u00030¡\u0001J%\u0010¥\u0001\u001a\u0005\u0018\u00010¦\u00012\u0006\u0010C\u001a\u00020\u00062\u0007\u0010§\u0001\u001a\u00020\u00062\b\u0010¨\u0001\u001a\u00030©\u0001J\u0016\u0010ª\u0001\u001a\u00020\t2\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\t0*J\u0016\u0010¬\u0001\u001a\u00020\t2\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\t0*J\u0016\u0010\u00ad\u0001\u001a\u00020\t2\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\t0*J\u0016\u0010®\u0001\u001a\u00020\t2\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\t0*J\u0007\u0010¯\u0001\u001a\u00020\tJ\u0007\u0010°\u0001\u001a\u00020\tJ\t\u0010±\u0001\u001a\u00020\tH\u0002J\t\u0010²\u0001\u001a\u00020\tH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001d0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020!0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020#0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0*0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0*0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101RL\u00102\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b4\u0012\b\b5\u0012\u0004\b\b(6\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b4\u0012\b\b5\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\t\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010w\u001a\u0004\u0018\u00010xX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001f\u0010}\u001a\u0004\u0018\u00010~X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006´\u0001"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginRegistry;", "", "<init>", "()V", "limits", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "limitTrial", "", TtmlNode.ATTR_ID, "deadline", "clearTrialLimit", "allowed", "", "registered", "plugins", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "pluginClassLoaders", "Ljava/lang/ClassLoader;", "pluginAssetsDirs", "Ljava/io/File;", "pluginNativeLibDirs", "componentClassToExtId", "settingsContributors", "Lcom/zcplay/plugin/sdk/PluginSettingsContributor;", "audioHooks", "Lcom/zcplay/plugin/sdk/AudioPipelineHook;", "videoHooks", "Lcom/zcplay/plugin/sdk/VideoDisplayHook;", "protocolHooks", "Lcom/zcplay/plugin/sdk/ProtocolHook;", "vehicleHooks", "Lcom/zcplay/plugin/sdk/VehicleBusHook;", "uiHooks", "Lcom/zcplay/plugin/sdk/UiContainerHook;", "backgroundHooks", "Lcom/zcplay/plugin/sdk/BackgroundTaskHook;", "cloudPreviews", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/zcplay/plugin/sdk/CloudExtensionPreviewEntry;", "changeListeners", "Lkotlin/Function0;", "pluginLifecycleListeners", "runtimeHost", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "getRuntimeHost", "()Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "setRuntimeHost", "(Lcom/zcplay/plugin/sdk/PluginRuntimeHost;)V", "diagnosticLogSink", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "tag", "message", "getDiagnosticLogSink", "()Lkotlin/jvm/functions/Function2;", "setDiagnosticLogSink", "(Lkotlin/jvm/functions/Function2;)V", "registerPlugin", "plugin", "classLoader", "host", "nativeLibDir", "assetsDir", "nativeLibDirFor", "extensionId", "assetsDirFor", "unregisterPlugin", "isExtensionLoaded", "loadedPlugins", "", "Lcom/zcplay/plugin/sdk/PluginMeta;", "registerComponentClass", "className", "resolveExtensionClass", "Ljava/lang/Class;", "registerSettingsContributor", "contributor", "registerAudioHook", "hook", "registerVideoHook", "registerProtocolHook", "registerVehicleHook", "registerUiHook", "registerBackgroundHook", "settingsItemsFor", "Lcom/zcplay/plugin/sdk/PluginSettingsItem;", "anchor", "Lcom/zcplay/plugin/sdk/PluginSettingsAnchor;", "context", "Landroid/content/Context;", "updateCloudPreviews", "entries", "cloudPreviewsFor", "mergedAudioCapabilities", "Lcom/zcplay/plugin/sdk/AudioCapabilityOverlay;", "inspectDolbyJoc", "accessUnit", "", "([B)Ljava/lang/Boolean;", "createSpatialDecoder", "Lcom/zcplay/plugin/sdk/SpatialAudioDecoderSession;", "onLog", "Lkotlin/Function1;", "createPcmUpmixer", "Lcom/zcplay/plugin/sdk/PcmUpmixerSession;", "sampleRate", "", TtmlNode.TAG_LAYOUT, "Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "initialLevels", "Lcom/zcplay/plugin/sdk/SurroundLevelsSpec;", "mixedMask", "createGenericPcmProcessors", "Lcom/zcplay/plugin/sdk/GenericPcmProcessor;", "channels", "createMusicPreMixProcessors", "vehicleCameraInput", "Lcom/zcplay/plugin/sdk/VehicleCameraInput;", "getVehicleCameraInput", "()Lcom/zcplay/plugin/sdk/VehicleCameraInput;", "setVehicleCameraInput", "(Lcom/zcplay/plugin/sdk/VehicleCameraInput;)V", "navigationGuidance", "Lcom/zcplay/plugin/sdk/NavigationGuidance;", "getNavigationGuidance", "()Lcom/zcplay/plugin/sdk/NavigationGuidance;", "setNavigationGuidance", "(Lcom/zcplay/plugin/sdk/NavigationGuidance;)V", "hasVideoSurfaceHook", "videoSurfaceHookToken", "createVideoSurfaceProcessor", "Lcom/zcplay/plugin/sdk/VideoSurfaceProcessor;", "spec", "Lcom/zcplay/plugin/sdk/VideoOutputSpec;", "destination", "Landroid/view/Surface;", "createSecondaryOverlays", "Landroid/view/View;", "displayId", "darkMode", "hasLiveStream", "streamingMirror", "Lcom/zcplay/plugin/sdk/StreamingMirrorController;", "patchAirPlayInfoPlist", "info", "", "dispatchSessionEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/zcplay/plugin/sdk/SessionLifecycleEvent;", "vehicleTelemetry", "Lcom/zcplay/plugin/sdk/VehicleTelemetryController;", "dispatchWheelKey", "keyCode", "isLongPress", "createHomeCards", "createCarPlayOverlays", "Lcom/zcplay/plugin/sdk/CarPlayOverlayHandle;", "activity", "Landroid/app/Activity;", "createPluginActivityDelegate", "Lcom/zcplay/shell/api/ActivityDelegate;", "route", "createPluginServiceDelegate", "Lcom/zcplay/shell/api/ServiceDelegate;", "action", NotificationCompat.CATEGORY_SERVICE, "Landroid/app/Service;", "addChangeListener", "listener", "removeChangeListener", "addPluginLifecycleListener", "removePluginLifecycleListener", "notifySettingsChanged", "clearForTest", "notifyPluginLifecycleChanged", "notifyChanged", "ChainedVideoSurfaceProcessor", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PluginRegistry {
    private static volatile Function2<? super String, ? super String, Unit> diagnosticLogSink;
    private static volatile NavigationGuidance navigationGuidance;
    private static volatile PluginRuntimeHost runtimeHost;
    private static volatile VehicleCameraInput vehicleCameraInput;
    public static final PluginRegistry INSTANCE = new PluginRegistry();
    private static final ConcurrentHashMap<String, Long> limits = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, ZkExtensionPlugin> plugins = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, ClassLoader> pluginClassLoaders = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, File> pluginAssetsDirs = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, File> pluginNativeLibDirs = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, String> componentClassToExtId = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, PluginSettingsContributor> settingsContributors = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, AudioPipelineHook> audioHooks = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, VideoDisplayHook> videoHooks = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, ProtocolHook> protocolHooks = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, VehicleBusHook> vehicleHooks = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, UiContainerHook> uiHooks = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, BackgroundTaskHook> backgroundHooks = new ConcurrentHashMap<>();
    private static final CopyOnWriteArrayList<CloudExtensionPreviewEntry> cloudPreviews = new CopyOnWriteArrayList<>();
    private static final CopyOnWriteArrayList<Function0<Unit>> changeListeners = new CopyOnWriteArrayList<>();
    private static final CopyOnWriteArrayList<Function0<Unit>> pluginLifecycleListeners = new CopyOnWriteArrayList<>();

    private PluginRegistry() {
    }

    public final void limitTrial(String id, long deadline) {
        Intrinsics.checkNotNullParameter(id, "id");
        limits.put(id, Long.valueOf(deadline));
        notifyPluginLifecycleChanged();
    }

    public final void clearTrialLimit(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (limits.remove(id) != null) {
            notifyPluginLifecycleChanged();
        }
    }

    public final boolean allowed(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Long l = limits.get(id);
        if (l == null) {
            return true;
        }
        long jLongValue = l.longValue();
        return jLongValue > 0 && SystemClock.elapsedRealtime() < jLongValue;
    }

    public final boolean registered(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return plugins.containsKey(id);
    }

    public final PluginRuntimeHost getRuntimeHost() {
        return runtimeHost;
    }

    public final void setRuntimeHost(PluginRuntimeHost pluginRuntimeHost) {
        runtimeHost = pluginRuntimeHost;
    }

    public final Function2<String, String, Unit> getDiagnosticLogSink() {
        return diagnosticLogSink;
    }

    public final void setDiagnosticLogSink(Function2<? super String, ? super String, Unit> function2) {
        diagnosticLogSink = function2;
    }

    public static /* synthetic */ void registerPlugin$default(PluginRegistry pluginRegistry, ZkExtensionPlugin zkExtensionPlugin, ClassLoader classLoader, PluginRuntimeHost pluginRuntimeHost, File file, int i, Object obj) {
        if ((i & 8) != 0) {
            file = null;
        }
        pluginRegistry.registerPlugin(zkExtensionPlugin, classLoader, pluginRuntimeHost, file);
    }

    public final void registerPlugin(ZkExtensionPlugin plugin, ClassLoader classLoader, PluginRuntimeHost host, File nativeLibDir) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(host, "host");
        registerPlugin(plugin, classLoader, host, nativeLibDir, null);
    }

    public final void registerPlugin(ZkExtensionPlugin plugin, ClassLoader classLoader, PluginRuntimeHost host, File nativeLibDir, File assetsDir) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(host, "host");
        String extensionId = plugin.getMeta().getExtensionId();
        unregisterPlugin(extensionId);
        plugins.put(extensionId, plugin);
        pluginClassLoaders.put(extensionId, classLoader);
        if (nativeLibDir != null) {
            pluginNativeLibDirs.put(extensionId, nativeLibDir);
        }
        if (assetsDir != null) {
            pluginAssetsDirs.put(extensionId, assetsDir);
        }
        plugin.onPluginAttach(host, this);
        notifyPluginLifecycleChanged();
        notifyChanged();
    }

    public final File nativeLibDirFor(String extensionId) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        return pluginNativeLibDirs.get(extensionId);
    }

    public final File assetsDirFor(String extensionId) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        return pluginAssetsDirs.get(extensionId);
    }

    public final void unregisterPlugin(final String extensionId) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        ZkExtensionPlugin zkExtensionPluginRemove = plugins.remove(extensionId);
        pluginClassLoaders.remove(extensionId);
        pluginNativeLibDirs.remove(extensionId);
        pluginAssetsDirs.remove(extensionId);
        settingsContributors.remove(extensionId);
        audioHooks.remove(extensionId);
        videoHooks.remove(extensionId);
        protocolHooks.remove(extensionId);
        vehicleHooks.remove(extensionId);
        uiHooks.remove(extensionId);
        backgroundHooks.remove(extensionId);
        Set<Map.Entry<String, String>> setEntrySet = componentClassToExtId.entrySet();
        final Function1 function1 = new Function1() { // from class: com.zcplay.plugin.sdk.PluginRegistry$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PluginRegistry.unregisterPlugin$lambda$1(extensionId, (Map.Entry) obj));
            }
        };
        setEntrySet.removeIf(new Predicate() { // from class: com.zcplay.plugin.sdk.PluginRegistry$$ExternalSyntheticLambda5
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Boolean) function1.invoke(obj)).booleanValue();
            }
        });
        if (zkExtensionPluginRemove != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                PluginRegistry pluginRegistry = this;
                zkExtensionPluginRemove.onPluginDetach();
                Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            notifyPluginLifecycleChanged();
            notifyChanged();
        }
    }

    static final boolean unregisterPlugin$lambda$1(String str, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getValue(), str);
    }

    public final boolean isExtensionLoaded(String extensionId) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        return plugins.containsKey(extensionId) && allowed(extensionId);
    }

    public final List<PluginMeta> loadedPlugins() {
        Collection<ZkExtensionPlugin> collectionValues = plugins.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (INSTANCE.allowed(((ZkExtensionPlugin) obj).getMeta().getExtensionId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ZkExtensionPlugin) it.next()).getMeta());
        }
        return CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.zcplay.plugin.sdk.PluginRegistry$loadedPlugins$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PluginMeta) t).getExtensionId(), ((PluginMeta) t2).getExtensionId());
            }
        });
    }

    public final void registerComponentClass(String extensionId, String className) {
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(className, "className");
        componentClassToExtId.put(className, extensionId);
    }

    public final Class<?> resolveExtensionClass(String className) {
        Object objM511constructorimpl;
        Object objM511constructorimpl2;
        Intrinsics.checkNotNullParameter(className, "className");
        String str = componentClassToExtId.get(className);
        if (str != null && !allowed(str)) {
            return null;
        }
        if (str != null) {
            ClassLoader classLoader = pluginClassLoaders.get(str);
            if (classLoader == null) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                PluginRegistry pluginRegistry = this;
                objM511constructorimpl2 = Result.m511constructorimpl(classLoader.loadClass(className));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            return (Class) (Result.m517isFailureimpl(objM511constructorimpl2) ? null : objM511constructorimpl2);
        }
        for (Map.Entry<String, ClassLoader> entry : pluginClassLoaders.entrySet()) {
            String key = entry.getKey();
            ClassLoader value = entry.getValue();
            if (allowed(key)) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    PluginRegistry pluginRegistry2 = this;
                    objM511constructorimpl = Result.m511constructorimpl(value.loadClass(className));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m517isFailureimpl(objM511constructorimpl)) {
                    objM511constructorimpl = null;
                }
                Class<?> cls = (Class) objM511constructorimpl;
                if (cls != null) {
                    return cls;
                }
            }
        }
        return null;
    }

    public final void registerSettingsContributor(PluginSettingsContributor contributor) {
        Intrinsics.checkNotNullParameter(contributor, "contributor");
        settingsContributors.put(contributor.getExtensionId(), contributor);
    }

    public final void registerAudioHook(AudioPipelineHook hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        audioHooks.put(hook.getExtensionId(), hook);
    }

    public final void registerVideoHook(VideoDisplayHook hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        videoHooks.put(hook.getExtensionId(), hook);
    }

    public final void registerProtocolHook(ProtocolHook hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        protocolHooks.put(hook.getExtensionId(), hook);
    }

    public final void registerVehicleHook(VehicleBusHook hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        vehicleHooks.put(hook.getExtensionId(), hook);
    }

    public final void registerUiHook(UiContainerHook hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        uiHooks.put(hook.getExtensionId(), hook);
    }

    public final void registerBackgroundHook(BackgroundTaskHook hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        backgroundHooks.put(hook.getExtensionId(), hook);
    }

    public final List<PluginSettingsItem> settingsItemsFor(PluginSettingsAnchor anchor, Context context) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Collection<PluginSettingsContributor> collectionValues = settingsContributors.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList<PluginSettingsContributor> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (INSTANCE.allowed(((PluginSettingsContributor) obj).getExtensionId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (PluginSettingsContributor pluginSettingsContributor : arrayList) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(pluginSettingsContributor.contributeSettings(anchor, context));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl);
            if (thM514exceptionOrNullimpl != null) {
                Throwable cause = thM514exceptionOrNullimpl.getCause();
                String str = cause != null ? " cause=" + cause.getClass().getSimpleName() + ": " + cause.getMessage() : null;
                if (str == null) {
                    str = "";
                }
                Function2<? super String, ? super String, Unit> function2 = diagnosticLogSink;
                if (function2 != null) {
                    function2.invoke("ZCarPlay-Plugin", "contributeSettings failed ext=" + pluginSettingsContributor.getExtensionId() + " anchor=" + anchor + ": " + thM514exceptionOrNullimpl.getClass().getSimpleName() + ": " + thM514exceptionOrNullimpl.getMessage() + str);
                }
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                objM511constructorimpl = listEmptyList;
            }
            CollectionsKt.addAll(arrayList2, (Iterable) objM511constructorimpl);
        }
        return CollectionsKt.sortedWith(arrayList2, ComparisonsKt.compareBy(new Function1() { // from class: com.zcplay.plugin.sdk.PluginRegistry$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PluginRegistry.settingsItemsFor$lambda$14((PluginSettingsItem) obj2);
            }
        }, new Function1() { // from class: com.zcplay.plugin.sdk.PluginRegistry$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PluginRegistry.settingsItemsFor$lambda$15((PluginSettingsItem) obj2);
            }
        }, new Function1() { // from class: com.zcplay.plugin.sdk.PluginRegistry$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PluginRegistry.settingsItemsFor$lambda$16((PluginSettingsItem) obj2);
            }
        }));
    }

    static final Comparable settingsItemsFor$lambda$14(PluginSettingsItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getOrder());
    }

    static final Comparable settingsItemsFor$lambda$15(PluginSettingsItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getExtensionId();
    }

    static final Comparable settingsItemsFor$lambda$16(PluginSettingsItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    public final void updateCloudPreviews(List<CloudExtensionPreviewEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        CopyOnWriteArrayList<CloudExtensionPreviewEntry> copyOnWriteArrayList = cloudPreviews;
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(entries);
        notifyChanged();
    }

    public final List<CloudExtensionPreviewEntry> cloudPreviewsFor(PluginSettingsAnchor anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        CopyOnWriteArrayList<CloudExtensionPreviewEntry> copyOnWriteArrayList = cloudPreviews;
        ArrayList arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            CloudExtensionPreviewEntry cloudExtensionPreviewEntry = (CloudExtensionPreviewEntry) obj;
            if (cloudExtensionPreviewEntry.getAnchor() == anchor && !INSTANCE.isExtensionLoaded(cloudExtensionPreviewEntry.getExtensionId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final AudioCapabilityOverlay mergedAudioCapabilities(Context context) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (AudioPipelineHook audioPipelineHook : audioHooks.values()) {
            Intrinsics.checkNotNullExpressionValue(audioPipelineHook, "next(...)");
            AudioPipelineHook audioPipelineHook2 = audioPipelineHook;
            if (allowed(audioPipelineHook2.getExtensionId())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRegistry pluginRegistry = this;
                    objM511constructorimpl = Result.m511constructorimpl(audioPipelineHook2.advertiseAudioCapabilities(context));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m517isFailureimpl(objM511constructorimpl)) {
                    objM511constructorimpl = null;
                }
                AudioCapabilityOverlay audioCapabilityOverlay = (AudioCapabilityOverlay) objM511constructorimpl;
                if (audioCapabilityOverlay != null) {
                    if (audioCapabilityOverlay.getSupportDolbyDigital()) {
                        z = true;
                    }
                    if (audioCapabilityOverlay.getSupportDolbyDigitalPlus()) {
                        z2 = true;
                    }
                    if (audioCapabilityOverlay.getSupportApacSpatial()) {
                        z3 = true;
                    }
                    linkedHashSet.addAll(audioCapabilityOverlay.getExtraMultichannelMasks());
                }
            }
        }
        return new AudioCapabilityOverlay(z, z2, z3, CollectionsKt.toList(linkedHashSet));
    }

    public final Boolean inspectDolbyJoc(byte[] accessUnit) {
        Boolean bool;
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(accessUnit, "accessUnit");
        Iterator<AudioPipelineHook> it = audioHooks.values().iterator();
        while (true) {
            bool = null;
            if (!it.hasNext()) {
                break;
            }
            AudioPipelineHook next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            AudioPipelineHook audioPipelineHook = next;
            if (allowed(audioPipelineHook.getExtensionId())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRegistry pluginRegistry = this;
                    objM511constructorimpl = Result.m511constructorimpl(audioPipelineHook.inspectDolbyJocMetadata(accessUnit));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                }
                bool = (Boolean) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
                if (bool != null) {
                    break;
                }
            }
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpatialAudioDecoderSession createSpatialDecoder$default(PluginRegistry pluginRegistry, Context context, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.zcplay.plugin.sdk.PluginRegistry$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PluginRegistry.createSpatialDecoder$lambda$20((String) obj2);
                }
            };
        }
        return pluginRegistry.createSpatialDecoder(context, str, function1);
    }

    static final Unit createSpatialDecoder$lambda$20(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final SpatialAudioDecoderSession createSpatialDecoder(Context context, String nativeLibDir, Function1<? super String, Unit> onLog) {
        SpatialAudioDecoderSession spatialAudioDecoderSession;
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onLog, "onLog");
        Iterator<AudioPipelineHook> it = audioHooks.values().iterator();
        while (true) {
            spatialAudioDecoderSession = null;
            if (!it.hasNext()) {
                break;
            }
            AudioPipelineHook next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            AudioPipelineHook audioPipelineHook = next;
            if (allowed(audioPipelineHook.getExtensionId())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRegistry pluginRegistry = this;
                    objM511constructorimpl = Result.m511constructorimpl(audioPipelineHook.createSpatialDecoder(context, nativeLibDir, onLog));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                }
                spatialAudioDecoderSession = (SpatialAudioDecoderSession) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
                if (spatialAudioDecoderSession != null) {
                    break;
                }
            }
        }
        return spatialAudioDecoderSession;
    }

    public static /* synthetic */ PcmUpmixerSession createPcmUpmixer$default(PluginRegistry pluginRegistry, int i, SurroundLayoutSpec surroundLayoutSpec, SurroundLevelsSpec surroundLevelsSpec, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = surroundLayoutSpec.getMask();
        }
        return pluginRegistry.createPcmUpmixer(i, surroundLayoutSpec, surroundLevelsSpec, i2);
    }

    public final PcmUpmixerSession createPcmUpmixer(int sampleRate, SurroundLayoutSpec layout, SurroundLevelsSpec initialLevels, int mixedMask) {
        PcmUpmixerSession pcmUpmixerSession;
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(initialLevels, "initialLevels");
        Iterator<AudioPipelineHook> it = audioHooks.values().iterator();
        while (true) {
            pcmUpmixerSession = null;
            if (!it.hasNext()) {
                break;
            }
            AudioPipelineHook next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            AudioPipelineHook audioPipelineHook = next;
            if (allowed(audioPipelineHook.getExtensionId())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRegistry pluginRegistry = this;
                    objM511constructorimpl = Result.m511constructorimpl(audioPipelineHook.createPcmUpmixer(sampleRate, layout, initialLevels, mixedMask));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                }
                pcmUpmixerSession = (PcmUpmixerSession) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
                if (pcmUpmixerSession != null) {
                    break;
                }
            }
        }
        return pcmUpmixerSession;
    }

    public final List<GenericPcmProcessor> createGenericPcmProcessors(Context context, int sampleRate, int channels) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Collection<AudioPipelineHook> collectionValues = audioHooks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (INSTANCE.allowed(((AudioPipelineHook) obj).getExtensionId())) {
                arrayList.add(obj);
            }
        }
        List<AudioPipelineHook> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.zcplay.plugin.sdk.PluginRegistry$createGenericPcmProcessors$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((AudioPipelineHook) t).getExtensionId(), ((AudioPipelineHook) t2).getExtensionId());
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (AudioPipelineHook audioPipelineHook : listSortedWith) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(audioPipelineHook.createGenericPcmProcessor(context, sampleRate, channels));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                objM511constructorimpl = null;
            }
            GenericPcmProcessor genericPcmProcessor = (GenericPcmProcessor) objM511constructorimpl;
            if (genericPcmProcessor != null) {
                arrayList2.add(genericPcmProcessor);
            }
        }
        return arrayList2;
    }

    public final List<GenericPcmProcessor> createMusicPreMixProcessors(Context context, int sampleRate, int channels) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Collection<AudioPipelineHook> collectionValues = audioHooks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (INSTANCE.allowed(((AudioPipelineHook) obj).getExtensionId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof MainMusicPreMixHook) {
                arrayList2.add(obj2);
            }
        }
        List<MainMusicPreMixHook> listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.zcplay.plugin.sdk.PluginRegistry$createMusicPreMixProcessors$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((MainMusicPreMixHook) t).getExtensionId(), ((MainMusicPreMixHook) t2).getExtensionId());
            }
        });
        ArrayList arrayList3 = new ArrayList();
        for (MainMusicPreMixHook mainMusicPreMixHook : listSortedWith) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(mainMusicPreMixHook.createPreMixProcessor(context, sampleRate, channels));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                objM511constructorimpl = null;
            }
            GenericPcmProcessor genericPcmProcessor = (GenericPcmProcessor) objM511constructorimpl;
            if (genericPcmProcessor != null) {
                arrayList3.add(genericPcmProcessor);
            }
        }
        return arrayList3;
    }

    public final VehicleCameraInput getVehicleCameraInput() {
        return vehicleCameraInput;
    }

    public final void setVehicleCameraInput(VehicleCameraInput vehicleCameraInput2) {
        vehicleCameraInput = vehicleCameraInput2;
    }

    public final NavigationGuidance getNavigationGuidance() {
        return navigationGuidance;
    }

    public final void setNavigationGuidance(NavigationGuidance navigationGuidance2) {
        navigationGuidance = navigationGuidance2;
    }

    public final boolean hasVideoSurfaceHook() {
        Collection<VideoDisplayHook> collectionValues = videoHooks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<VideoDisplayHook> collection = collectionValues;
        if (collection.isEmpty()) {
            return false;
        }
        for (VideoDisplayHook videoDisplayHook : collection) {
            if ((videoDisplayHook instanceof VideoSurfaceHook) && INSTANCE.allowed(videoDisplayHook.getExtensionId())) {
                return true;
            }
        }
        return false;
    }

    public final String videoSurfaceHookToken() {
        Collection<VideoDisplayHook> collectionValues = videoHooks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (INSTANCE.allowed(((VideoDisplayHook) obj).getExtensionId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof VideoSurfaceHook) {
                arrayList2.add(obj2);
            }
        }
        return CollectionsKt.joinToString$default(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.zcplay.plugin.sdk.PluginRegistry$videoSurfaceHookToken$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((VideoSurfaceHook) t).getExtensionId(), ((VideoSurfaceHook) t2).getExtensionId());
            }
        }), ",", null, null, 0, null, new Function1() { // from class: com.zcplay.plugin.sdk.PluginRegistry$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return PluginRegistry.videoSurfaceHookToken$lambda$34((VideoSurfaceHook) obj3);
            }
        }, 30, null);
    }

    static final CharSequence videoSurfaceHookToken$lambda$34(VideoSurfaceHook it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getExtensionId() + "@" + System.identityHashCode(it);
    }

    public final VideoSurfaceProcessor createVideoSurfaceProcessor(VideoOutputSpec spec, Surface destination) {
        Object objM511constructorimpl;
        Object objM511constructorimpl2;
        Object objM511constructorimpl3;
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Collection<VideoDisplayHook> collectionValues = videoHooks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (INSTANCE.allowed(((VideoDisplayHook) obj).getExtensionId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof VideoSurfaceHook) {
                arrayList2.add(obj2);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.zcplay.plugin.sdk.PluginRegistry$createVideoSurfaceProcessor$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((VideoSurfaceHook) t).getExtensionId(), ((VideoSurfaceHook) t2).getExtensionId());
            }
        });
        if (listSortedWith.isEmpty()) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList(listSortedWith.size());
        for (VideoSurfaceHook videoSurfaceHook : CollectionsKt.asReversed(listSortedWith)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                PluginRegistry pluginRegistry = this;
                objM511constructorimpl = Result.m511constructorimpl(videoSurfaceHook.createVideoSurfaceProcessor(spec, destination));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                objM511constructorimpl = null;
            }
            VideoSurfaceProcessor videoSurfaceProcessor = (VideoSurfaceProcessor) objM511constructorimpl;
            if (videoSurfaceProcessor != null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    PluginRegistry pluginRegistry2 = this;
                    objM511constructorimpl2 = Result.m511constructorimpl(Boolean.valueOf(videoSurfaceProcessor.getInputSurface().isValid()));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m517isFailureimpl(objM511constructorimpl2)) {
                    objM511constructorimpl2 = false;
                }
                if (((Boolean) objM511constructorimpl2).booleanValue()) {
                    arrayList3.add(videoSurfaceProcessor);
                    destination = videoSurfaceProcessor.getInputSurface();
                } else {
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        PluginRegistry pluginRegistry3 = this;
                        videoSurfaceProcessor.close();
                        objM511constructorimpl3 = Result.m511constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.INSTANCE;
                        objM511constructorimpl3 = Result.m511constructorimpl(ResultKt.createFailure(th3));
                    }
                    Result.m510boximpl(objM511constructorimpl3);
                }
            }
        }
        int size = arrayList3.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (VideoSurfaceProcessor) arrayList3.get(0);
        }
        return new ChainedVideoSurfaceProcessor(arrayList3);
    }

    /* JADX INFO: compiled from: PluginRegistry.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/zcplay/plugin/sdk/PluginRegistry$ChainedVideoSurfaceProcessor;", "Lcom/zcplay/plugin/sdk/VideoSurfaceProcessor;", "stagesTailToHead", "", "<init>", "(Ljava/util/List;)V", "inputSurface", "Landroid/view/Surface;", "getInputSurface", "()Landroid/view/Surface;", "close", "", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ChainedVideoSurfaceProcessor implements VideoSurfaceProcessor {
        private final List<VideoSurfaceProcessor> stagesTailToHead;

        /* JADX WARN: Multi-variable type inference failed */
        public ChainedVideoSurfaceProcessor(List<? extends VideoSurfaceProcessor> stagesTailToHead) {
            Intrinsics.checkNotNullParameter(stagesTailToHead, "stagesTailToHead");
            this.stagesTailToHead = stagesTailToHead;
        }

        @Override // com.zcplay.plugin.sdk.VideoSurfaceProcessor
        public Surface getInputSurface() {
            return ((VideoSurfaceProcessor) CollectionsKt.last((List) this.stagesTailToHead)).getInputSurface();
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            for (VideoSurfaceProcessor videoSurfaceProcessor : CollectionsKt.asReversed(this.stagesTailToHead)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ChainedVideoSurfaceProcessor chainedVideoSurfaceProcessor = this;
                    videoSurfaceProcessor.close();
                    Result.m511constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m511constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public final List<View> createSecondaryOverlays(Context context, int displayId, boolean darkMode) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Collection<VideoDisplayHook> collectionValues = videoHooks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (INSTANCE.allowed(((VideoDisplayHook) obj).getExtensionId())) {
                arrayList.add(obj);
            }
        }
        List<VideoDisplayHook> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.zcplay.plugin.sdk.PluginRegistry$createSecondaryOverlays$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((VideoDisplayHook) t).getExtensionId(), ((VideoDisplayHook) t2).getExtensionId());
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (VideoDisplayHook videoDisplayHook : listSortedWith) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(videoDisplayHook.createSecondaryOverlayView(context, displayId, darkMode));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                objM511constructorimpl = null;
            }
            View view = (View) objM511constructorimpl;
            if (view != null) {
                arrayList2.add(view);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    public final boolean hasLiveStream(String id) {
        Object objM511constructorimpl;
        boolean z;
        StreamingMirrorController streamingMirrorController;
        Intrinsics.checkNotNullParameter(id, "id");
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginRegistry pluginRegistry = this;
            VideoDisplayHook videoDisplayHook = videoHooks.get(id);
            if (videoDisplayHook == null || (streamingMirrorController = videoDisplayHook.streamingMirrorController()) == null) {
                z = false;
            } else {
                z = true;
                if (!streamingMirrorController.isRunning()) {
                    z = false;
                }
            }
            objM511constructorimpl = Result.m511constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = false;
        }
        return ((Boolean) objM511constructorimpl).booleanValue();
    }

    public final StreamingMirrorController streamingMirror() {
        StreamingMirrorController streamingMirrorController;
        Object objM511constructorimpl;
        Iterator<VideoDisplayHook> it = videoHooks.values().iterator();
        while (true) {
            streamingMirrorController = null;
            if (!it.hasNext()) {
                break;
            }
            VideoDisplayHook next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            VideoDisplayHook videoDisplayHook = next;
            if (allowed(videoDisplayHook.getExtensionId())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRegistry pluginRegistry = this;
                    objM511constructorimpl = Result.m511constructorimpl(videoDisplayHook.streamingMirrorController());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                }
                streamingMirrorController = (StreamingMirrorController) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
                if (streamingMirrorController != null) {
                    break;
                }
            }
        }
        return streamingMirrorController;
    }

    public final void patchAirPlayInfoPlist(Context context, Map<String, Object> info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        for (ProtocolHook protocolHook : protocolHooks.values()) {
            Intrinsics.checkNotNullExpressionValue(protocolHook, "next(...)");
            ProtocolHook protocolHook2 = protocolHook;
            if (allowed(protocolHook2.getExtensionId())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRegistry pluginRegistry = this;
                    protocolHook2.patchAirPlayInfoPlist(context, info);
                    Result.m511constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m511constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public final void dispatchSessionEvent(SessionLifecycleEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        for (ProtocolHook protocolHook : protocolHooks.values()) {
            Intrinsics.checkNotNullExpressionValue(protocolHook, "next(...)");
            ProtocolHook protocolHook2 = protocolHook;
            if (allowed(protocolHook2.getExtensionId())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRegistry pluginRegistry = this;
                    protocolHook2.onSessionEvent(event);
                    Result.m511constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m511constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public final VehicleTelemetryController vehicleTelemetry() {
        VehicleTelemetryController vehicleTelemetryController;
        Object objM511constructorimpl;
        Iterator<VehicleBusHook> it = vehicleHooks.values().iterator();
        while (true) {
            vehicleTelemetryController = null;
            if (!it.hasNext()) {
                break;
            }
            VehicleBusHook next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            VehicleBusHook vehicleBusHook = next;
            if (allowed(vehicleBusHook.getExtensionId())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRegistry pluginRegistry = this;
                    objM511constructorimpl = Result.m511constructorimpl(vehicleBusHook.vehicleTelemetryController());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                }
                vehicleTelemetryController = (VehicleTelemetryController) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
                if (vehicleTelemetryController != null) {
                    break;
                }
            }
        }
        return vehicleTelemetryController;
    }

    public final boolean dispatchWheelKey(int keyCode, boolean isLongPress) {
        Object objM511constructorimpl;
        for (VehicleBusHook vehicleBusHook : vehicleHooks.values()) {
            Intrinsics.checkNotNullExpressionValue(vehicleBusHook, "next(...)");
            VehicleBusHook vehicleBusHook2 = vehicleBusHook;
            if (allowed(vehicleBusHook2.getExtensionId())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRegistry pluginRegistry = this;
                    objM511constructorimpl = Result.m511constructorimpl(Boolean.valueOf(vehicleBusHook2.onWheelKeyEvent(keyCode, isLongPress)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m517isFailureimpl(objM511constructorimpl)) {
                    objM511constructorimpl = false;
                }
                if (((Boolean) objM511constructorimpl).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final List<View> createHomeCards(Context context, boolean darkMode) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Collection<UiContainerHook> collectionValues = uiHooks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (INSTANCE.allowed(((UiContainerHook) obj).getExtensionId())) {
                arrayList.add(obj);
            }
        }
        List<UiContainerHook> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.zcplay.plugin.sdk.PluginRegistry$createHomeCards$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((UiContainerHook) t).getExtensionId(), ((UiContainerHook) t2).getExtensionId());
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (UiContainerHook uiContainerHook : listSortedWith) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(uiContainerHook.createHomeCard(context, darkMode));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                objM511constructorimpl = null;
            }
            View view = (View) objM511constructorimpl;
            if (view != null) {
                arrayList2.add(view);
            }
        }
        return arrayList2;
    }

    public final List<CarPlayOverlayHandle> createCarPlayOverlays(Activity activity, boolean darkMode) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Collection<UiContainerHook> collectionValues = uiHooks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (INSTANCE.allowed(((UiContainerHook) obj).getExtensionId())) {
                arrayList.add(obj);
            }
        }
        List<UiContainerHook> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.zcplay.plugin.sdk.PluginRegistry$createCarPlayOverlays$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((UiContainerHook) t).getExtensionId(), ((UiContainerHook) t2).getExtensionId());
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (UiContainerHook uiContainerHook : listSortedWith) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(uiContainerHook.createCarPlayOverlay(activity, darkMode));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                objM511constructorimpl = null;
            }
            CarPlayOverlayHandle carPlayOverlayHandle = (CarPlayOverlayHandle) objM511constructorimpl;
            if (carPlayOverlayHandle != null) {
                arrayList2.add(carPlayOverlayHandle);
            }
        }
        return arrayList2;
    }

    public final ActivityDelegate createPluginActivityDelegate(String extensionId, String route, Activity activity) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(activity, "activity");
        UiContainerHook uiContainerHook = uiHooks.get(extensionId);
        if (uiContainerHook == null) {
            return null;
        }
        if (!INSTANCE.allowed(extensionId)) {
            uiContainerHook = null;
        }
        if (uiContainerHook == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(uiContainerHook.createActivityDelegate(route, activity));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        return (ActivityDelegate) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
    }

    public final ServiceDelegate createPluginServiceDelegate(String extensionId, String action, Service service) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(service, "service");
        BackgroundTaskHook backgroundTaskHook = backgroundHooks.get(extensionId);
        if (backgroundTaskHook == null) {
            return null;
        }
        if (!INSTANCE.allowed(extensionId)) {
            backgroundTaskHook = null;
        }
        if (backgroundTaskHook == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(backgroundTaskHook.createServiceDelegate(action, service));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        return (ServiceDelegate) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
    }

    public final void addChangeListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        changeListeners.addIfAbsent(listener);
    }

    public final void removeChangeListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        changeListeners.remove(listener);
    }

    public final void addPluginLifecycleListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        pluginLifecycleListeners.addIfAbsent(listener);
    }

    public final void removePluginLifecycleListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        pluginLifecycleListeners.remove(listener);
    }

    public final void notifySettingsChanged() {
        notifyChanged();
    }

    public final void clearForTest() {
        limits.clear();
        vehicleCameraInput = null;
        navigationGuidance = null;
        diagnosticLogSink = null;
        Set<String> setKeySet = plugins.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str : CollectionsKt.toList(setKeySet)) {
            PluginRegistry pluginRegistry = INSTANCE;
            Intrinsics.checkNotNull(str);
            pluginRegistry.unregisterPlugin(str);
        }
        cloudPreviews.clear();
        changeListeners.clear();
        pluginLifecycleListeners.clear();
    }

    private final void notifyPluginLifecycleChanged() {
        Iterator<Function0<Unit>> it = pluginLifecycleListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Function0<Unit> next = it.next();
            try {
                Result.Companion companion = Result.INSTANCE;
                PluginRegistry pluginRegistry = this;
                next.invoke();
                Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    private final void notifyChanged() {
        Iterator<Function0<Unit>> it = changeListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Function0<Unit> next = it.next();
            try {
                Result.Companion companion = Result.INSTANCE;
                PluginRegistry pluginRegistry = this;
                next.invoke();
                Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
