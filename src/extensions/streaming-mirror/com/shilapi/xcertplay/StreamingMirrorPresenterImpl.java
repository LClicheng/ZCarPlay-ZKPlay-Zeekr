package com.shilapi.xcertplay;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.Presentation;
import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Range;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import android.view.TextureView;
import android.view.Window;
import android.widget.FrameLayout;
import com.shilapi.xcertplay.media.StreamingMirrorPluginManager;
import com.zcplay.ext.streaming.MirrorLanguageKt;
import com.zcplay.ext.streaming.StreamingMirrorButtonView;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b(\bÀ\u0002\u0018\u00002\u00020\u0001:\u000eÇ\u0001È\u0001É\u0001Ê\u0001Ë\u0001Ì\u0001Í\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0006\u0010e\u001a\u00020!J\u000e\u0010f\u001a\u0002022\u0006\u0010g\u001a\u00020BJ\u000e\u0010h\u001a\u0002022\u0006\u0010g\u001a\u00020BJ\u0014\u0010i\u001a\b\u0012\u0004\u0012\u00020(0\u001b2\u0006\u0010g\u001a\u00020BJ\u0014\u0010j\u001a\b\u0012\u0004\u0012\u00020.0\u001b2\u0006\u0010g\u001a\u00020BJ\u0010\u0010k\u001a\u00020!2\u0006\u0010l\u001a\u00020DH\u0002J\u0016\u0010m\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010DH\u0002J\u0014\u0010o\u001a\u00020!2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020!0;J\u0014\u0010q\u001a\u00020!2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020!0;J\b\u0010r\u001a\u00020!H\u0002J\u0015\u0010s\u001a\u00020!2\u0006\u0010t\u001a\u00020RH\u0000¢\u0006\u0002\buJ\u0015\u0010v\u001a\u00020!2\u0006\u0010t\u001a\u00020RH\u0000¢\u0006\u0002\bwJ\u0015\u0010x\u001a\u00020\u001f2\u0006\u0010g\u001a\u00020BH\u0000¢\u0006\u0002\byJ\u0015\u0010z\u001a\u00020\u001f2\u0006\u0010g\u001a\u00020BH\u0000¢\u0006\u0002\b{J\u0015\u0010|\u001a\u0002022\u0006\u0010g\u001a\u00020BH\u0000¢\u0006\u0002\b}J\u0015\u0010~\u001a\u0002022\u0006\u0010g\u001a\u00020BH\u0000¢\u0006\u0002\b\u007fJ \u0010\u0080\u0001\u001a\u00020!2\u0006\u0010g\u001a\u00020B2\u0007\u0010\u0081\u0001\u001a\u00020\u001fH\u0000¢\u0006\u0003\b\u0082\u0001J\u001c\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u001f2\u0006\u0010g\u001a\u00020BH\u0000¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u000f\u0010\u0086\u0001\u001a\u00020\u001fH\u0000¢\u0006\u0003\b\u0087\u0001J\u0017\u0010\u0088\u0001\u001a\u00020\u00052\u0006\u0010g\u001a\u00020BH\u0000¢\u0006\u0003\b\u0089\u0001J\u000f\u0010\u008a\u0001\u001a\u000202H\u0000¢\u0006\u0003\b\u008b\u0001J\u000f\u0010\u008c\u0001\u001a\u000202H\u0000¢\u0006\u0003\b\u008d\u0001J\u000f\u0010\u008e\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b\u008f\u0001J\u0007\u0010\u0090\u0001\u001a\u000202J\u0007\u0010\u0094\u0001\u001a\u000202J\u001a\u0010\u0095\u0001\u001a\u00020!2\u0006\u0010l\u001a\u00020D2\t\b\u0002\u0010\u0096\u0001\u001a\u00020\u0007J\u000f\u0010\u0097\u0001\u001a\u00020!2\u0006\u0010l\u001a\u00020DJ)\u0010\u0098\u0001\u001a\u00020!2\u0006\u0010l\u001a\u00020@2\u0007\u0010\u0081\u0001\u001a\u00020\u001f2\u0007\u0010\u0099\u0001\u001a\u00020\u0005H\u0000¢\u0006\u0003\b\u009a\u0001J\u0017\u0010\u009b\u0001\u001a\u00020!2\u0006\u0010l\u001a\u00020@H\u0000¢\u0006\u0003\b\u009c\u0001J\u0018\u0010\u009d\u0001\u001a\u00020!2\u0007\u0010\u0081\u0001\u001a\u00020\u001fH\u0000¢\u0006\u0003\b\u009e\u0001J4\u0010\u009f\u0001\u001a\u00030 \u00012\u0006\u0010l\u001a\u00020D2\u0007\u0010\u0099\u0001\u001a\u00020\u00052\u0007\u0010\u0081\u0001\u001a\u00020\u001f2\u0007\u0010¡\u0001\u001a\u00020M2\u0007\u0010¢\u0001\u001a\u000202J5\u0010£\u0001\u001a\u0002022\u0006\u0010t\u001a\u00020D2\u0007\u0010\u0099\u0001\u001a\u00020\u00052\u0007\u0010\u0081\u0001\u001a\u00020\u001f2\u0007\u0010¡\u0001\u001a\u00020M2\u0007\u0010¢\u0001\u001a\u000202H\u0002JD\u0010¤\u0001\u001a\u00030 \u00012\u0006\u0010l\u001a\u00020D2\u0007\u0010\u0099\u0001\u001a\u00020\u00052\u0007\u0010\u0081\u0001\u001a\u00020\u001f2\u0007\u0010¡\u0001\u001a\u00020M2\u0007\u0010¢\u0001\u001a\u0002022\f\b\u0002\u0010¥\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0002J\t\u0010§\u0001\u001a\u00020!H\u0002J\u0019\u0010¨\u0001\u001a\u00020!2\u0007\u0010¡\u0001\u001a\u00020M2\u0007\u0010¢\u0001\u001a\u000202J \u0010©\u0001\u001a\u00020!2\u0006\u0010g\u001a\u00020B2\u0007\u0010ª\u0001\u001a\u00020\u0005H\u0000¢\u0006\u0003\b«\u0001J\u001a\u0010¬\u0001\u001a\u00020!2\t\b\u0002\u0010\u00ad\u0001\u001a\u000202H\u0000¢\u0006\u0003\b®\u0001J\u0011\u0010¯\u0001\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0003\b°\u0001J\t\u0010±\u0001\u001a\u0004\u0018\u00010DJ\u0012\u0010²\u0001\u001a\u0002022\t\u0010³\u0001\u001a\u0004\u0018\u00010\\J\u0012\u0010´\u0001\u001a\u0002022\t\u0010µ\u0001\u001a\u0004\u0018\u00010\\J\u0012\u0010¶\u0001\u001a\u00020!2\t\b\u0002\u0010\u00ad\u0001\u001a\u000202J\t\u0010·\u0001\u001a\u00020!H\u0002J&\u0010¸\u0001\u001a\u00020!2\u0007\u0010\u00ad\u0001\u001a\u0002022\u0007\u0010¹\u0001\u001a\u0002022\t\b\u0002\u0010º\u0001\u001a\u000202H\u0002J\u001b\u0010»\u0001\u001a\u00020!2\u0007\u0010¼\u0001\u001a\u00020B2\u0007\u0010½\u0001\u001a\u00020aH\u0002J\t\u0010¾\u0001\u001a\u00020!H\u0002J\u001b\u0010¿\u0001\u001a\u00020!2\u0007\u0010¼\u0001\u001a\u00020B2\u0007\u0010\u0081\u0001\u001a\u00020\u001fH\u0002JJ\u0010À\u0001\u001a\u00020\u001c2\r\u0010Á\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\t\b\u0002\u0010Â\u0001\u001a\u00020\u001f2\t\b\u0002\u0010Ã\u0001\u001a\u00020\u001f2\t\b\u0002\u0010Ä\u0001\u001a\u00020\u001f2\t\b\u0002\u0010Å\u0001\u001a\u00020\u001fH\u0000¢\u0006\u0003\bÆ\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u001d\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\"\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R\u001e\u00101\u001a\u0004\u0018\u000102X\u0086\u000e¢\u0006\u0010\n\u0002\u00107\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u000e\u00108\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0;0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010>\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010C\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0?0FX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001f0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010Q\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010S\u001a\u000202X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001a\u0010X\u001a\u000202X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010U\"\u0004\bZ\u0010WR\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010_X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010c\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010d\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0091\u0001\u001a\u000202X\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010U\"\u0005\b\u0093\u0001\u0010W¨\u0006Î\u0001"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl;", "", "<init>", "()V", "TAG", "", "AUTO_START_DELAY_MS", "", "CAMERA_OPEN_TIMEOUT_MS", "PREEMPT_PROBE_INTERVAL_MS", "UI_PREFS_NAME", "KEY_ROTATION_DEG", "KEY_FILL_MODE", "KEY_LAST_SECONDARY_DISPLAY_ID", "sharedCameraThread", "Landroid/os/HandlerThread;", "getSharedCameraThread", "()Landroid/os/HandlerThread;", "sharedCameraThread$delegate", "Lkotlin/Lazy;", "sharedCameraHandler", "Landroid/os/Handler;", "getSharedCameraHandler", "()Landroid/os/Handler;", "sharedCameraHandler$delegate", "cachedOutputSizes", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Landroid/util/Size;", "cachedFpsRanges", "Lkotlin/Pair;", "", "diagLog", "", "msg", "CROP_PRESETS", "", "getCROP_PRESETS", "()[F", "testCamerasOverride", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$CameraOption;", "getTestCamerasOverride", "()Ljava/util/List;", "setTestCamerasOverride", "(Ljava/util/List;)V", "testDisplaysOverride", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$DisplayOption;", "getTestDisplaysOverride", "setTestDisplaysOverride", "testCameraPermissionOverride", "", "getTestCameraPermissionOverride", "()Ljava/lang/Boolean;", "setTestCameraPermissionOverride", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "mainHandler", "stateListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function0;", "activePresentation", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$MirrorPresentation;", "activeMirrorActivityRef", "Ljava/lang/ref/WeakReference;", "Lcom/shilapi/xcertplay/StreamingMirrorActivity;", "activeAppContext", "Landroid/content/Context;", "activePresentationOwnerRef", "Landroid/app/Activity;", "liveHostActivities", "", "activityRejectedDisplays", "", "activeOverlayBacked", "activeCameraId", "activeDisplayId", "activeCropScale", "", "activeHorizontalFlip", "activeRotationDegrees", "activeFillMode", "mainFloatingHostRef", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$MainDisplayFloatingHost;", "mainFloatingPending", "getMainFloatingPending$ext_streaming_mirror", "()Z", "setMainFloatingPending$ext_streaming_mirror", "(Z)V", "forceClearQuickPauseOnHost", "getForceClearQuickPauseOnHost$ext_streaming_mirror", "setForceClearQuickPauseOnHost$ext_streaming_mirror", "pendingAutoStart", "Ljava/lang/Runnable;", "pendingActivityVerify", "displayListener", "Landroid/hardware/display/DisplayManager$DisplayListener;", "registeredDisplayManager", "Landroid/hardware/display/DisplayManager;", "handoffSuspended", "cachedCameras", "cachedDisplays", "invalidateDeviceCache", "hasCameraPermission", "context", "hasOverlayPermission", "listCameras", "listSecondaryDisplays", "registerHostActivity", "activity", "pickLiveHostActivity", "excluding", "addStateListener", "listener", "removeStateListener", "notifyStateChanged", "registerMainDisplayFloatingHost", "host", "registerMainDisplayFloatingHost$ext_streaming_mirror", "unregisterMainDisplayFloatingHost", "unregisterMainDisplayFloatingHost$ext_streaming_mirror", "loadRotationDegrees", "loadRotationDegrees$ext_streaming_mirror", "cycleRotationDegrees", "cycleRotationDegrees$ext_streaming_mirror", "loadFillMode", "loadFillMode$ext_streaming_mirror", "toggleFillMode", "toggleFillMode$ext_streaming_mirror", "saveLastSecondaryDisplayId", "displayId", "saveLastSecondaryDisplayId$ext_streaming_mirror", "resolvePreferredSecondaryDisplayId", "resolvePreferredSecondaryDisplayId$ext_streaming_mirror", "(Landroid/content/Context;)Ljava/lang/Integer;", "activeSecondaryDisplayId", "activeSecondaryDisplayId$ext_streaming_mirror", "activeSecondaryDisplayLabel", "activeSecondaryDisplayLabel$ext_streaming_mirror", "isSecondaryShowing", "isSecondaryShowing$ext_streaming_mirror", "isMainFloatingShowing", "isMainFloatingShowing$ext_streaming_mirror", "notifyMainFloatingStateChanged", "notifyMainFloatingStateChanged$ext_streaming_mirror", "isShowing", "pausedByQuickToggle", "getPausedByQuickToggle$ext_streaming_mirror", "setPausedByQuickToggle$ext_streaming_mirror", "isActiveOrStarting", "ensureStartedIfEnabled", "delayMs", "onActivityDestroyed", "onMirrorActivityAttached", "cameraId", "onMirrorActivityAttached$ext_streaming_mirror", "onMirrorActivityDetached", "onMirrorActivityDetached$ext_streaming_mirror", "onActivityDisplayRejected", "onActivityDisplayRejected$ext_streaming_mirror", "start", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$StartResult;", "cropScale", "horizontalFlip", "tryStartMirrorActivity", "startPresentationFallback", "preResolvedDisplay", "Landroid/view/Display;", "applyPresentationToActiveTargets", "updateTransform", "switchCameraLive", "newCameraId", "switchCameraLive$ext_streaming_mirror", "stopSecondaryOnly", "stopService", "stopSecondaryOnly$ext_streaming_mirror", "currentMirrorCameraId", "currentMirrorCameraId$ext_streaming_mirror", "currentPresentationHostActivity", "suspendCameraKeepWindowForHandoff", "onReleased", "resumeCameraAfterHandoff", "onFirstFrameReady", "stop", "stopPresentationOnly", "stopInternal", "keepDisplayWatcher", "closeMainFloating", "registerDisplayWatcher", "app", "dm", "unregisterDisplayWatcher", "maybeRecoverDisplay", "selectBestPreviewSize", "available", "preferredWidth", "preferredHeight", "viewW", "viewH", "selectBestPreviewSize$ext_streaming_mirror", "MainDisplayFloatingHost", "CameraFacing", "CameraOption", "DisplayOption", "StartResult", "MirrorCameraController", "MirrorPresentation", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorPresenterImpl {
    private static final long AUTO_START_DELAY_MS = 550;
    private static final long CAMERA_OPEN_TIMEOUT_MS = 6000;
    private static final String KEY_FILL_MODE = "mirror_fill_mode";
    private static final String KEY_LAST_SECONDARY_DISPLAY_ID = "mirror_last_secondary_display_id";
    private static final String KEY_ROTATION_DEG = "mirror_rotation_deg";
    private static final long PREEMPT_PROBE_INTERVAL_MS = 4500;
    private static final String TAG = "ZCarPlay-Mirror";
    private static final String UI_PREFS_NAME = "zcplay_streaming_mirror_ui";
    private static Context activeAppContext;
    private static String activeCameraId;
    private static boolean activeFillMode;
    private static boolean activeHorizontalFlip;
    private static WeakReference<StreamingMirrorActivity> activeMirrorActivityRef;
    private static boolean activeOverlayBacked;
    private static MirrorPresentation activePresentation;
    private static WeakReference<Activity> activePresentationOwnerRef;
    private static int activeRotationDegrees;
    private static volatile List<CameraOption> cachedCameras;
    private static volatile List<DisplayOption> cachedDisplays;
    private static DisplayManager.DisplayListener displayListener;
    private static volatile boolean forceClearQuickPauseOnHost;
    private static volatile boolean handoffSuspended;
    private static WeakReference<MainDisplayFloatingHost> mainFloatingHostRef;
    private static volatile boolean mainFloatingPending;
    private static volatile boolean pausedByQuickToggle;
    private static Runnable pendingActivityVerify;
    private static Runnable pendingAutoStart;
    private static DisplayManager registeredDisplayManager;
    private static volatile Boolean testCameraPermissionOverride;
    private static volatile List<CameraOption> testCamerasOverride;
    private static volatile List<DisplayOption> testDisplaysOverride;
    public static final StreamingMirrorPresenterImpl INSTANCE = new StreamingMirrorPresenterImpl();

    /* JADX INFO: renamed from: sharedCameraThread$delegate, reason: from kotlin metadata */
    private static final Lazy sharedCameraThread = LazyKt.lazy(new Function0() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$$ExternalSyntheticLambda6
        public final Object invoke() {
            return StreamingMirrorPresenterImpl.sharedCameraThread_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: sharedCameraHandler$delegate, reason: from kotlin metadata */
    private static final Lazy sharedCameraHandler = LazyKt.lazy(new Function0() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$$ExternalSyntheticLambda7
        public final Object invoke() {
            return StreamingMirrorPresenterImpl.sharedCameraHandler_delegate$lambda$2();
        }
    });
    private static final ConcurrentHashMap<String, List<Size>> cachedOutputSizes = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, List<Pair<Integer, Integer>>> cachedFpsRanges = new ConcurrentHashMap<>();
    private static final float[] CROP_PRESETS = {1.0f, 1.1f, 1.25f, 1.45f};
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    private static final CopyOnWriteArrayList<Function0<Unit>> stateListeners = new CopyOnWriteArrayList<>();
    private static final List<WeakReference<Activity>> liveHostActivities = new ArrayList();
    private static final Set<Integer> activityRejectedDisplays = new LinkedHashSet();
    private static int activeDisplayId = -1;
    private static float activeCropScale = 1.0f;

    /* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$CameraFacing;", "", "<init>", "(Ljava/lang/String;I)V", "BACK", "FRONT", "EXTERNAL", "UNKNOWN", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum CameraFacing {
        BACK,
        FRONT,
        EXTERNAL,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<CameraFacing> getEntries() {
            return $ENTRIES;
        }
    }

    private StreamingMirrorPresenterImpl() {
    }

    private final HandlerThread getSharedCameraThread() {
        return (HandlerThread) sharedCameraThread.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandlerThread sharedCameraThread_delegate$lambda$1() {
        HandlerThread handlerThread = new HandlerThread("zcarplay-mirror-camera", -1);
        handlerThread.start();
        return handlerThread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getSharedCameraHandler() {
        return (Handler) sharedCameraHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler sharedCameraHandler_delegate$lambda$2() {
        return new Handler(INSTANCE.getSharedCameraThread().getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void diagLog(String msg) {
        Unit unit;
        DiagnosticLog.i(TAG, msg);
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            PluginRuntimeHost runtimeHost = PluginRegistry.INSTANCE.getRuntimeHost();
            if (runtimeHost != null) {
                runtimeHost.log(TAG, msg);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H&J\u0012\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\rH&J(\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H&J \u0010\u0011\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$MainDisplayFloatingHost;", "", "openOrUpdateMainFloatingWindow", "", "cameraId", "", "cropScale", "", "horizontalFlip", "rotationDegrees", "", "fillMode", "closeMainFloatingWindow", "", "markPaused", "releaseLocalCameraForSecondary", "updateMainFloatingTransform", "switchMainFloatingCamera", "isMainFloatingWindowShowing", "isHostReadyForMainFloating", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MainDisplayFloatingHost {
        void closeMainFloatingWindow(boolean markPaused);

        boolean isHostReadyForMainFloating();

        boolean isMainFloatingWindowShowing();

        boolean openOrUpdateMainFloatingWindow(String cameraId, float cropScale, boolean horizontalFlip, int rotationDegrees, boolean fillMode);

        void releaseLocalCameraForSecondary();

        void switchMainFloatingCamera(String cameraId, float cropScale, boolean horizontalFlip);

        void updateMainFloatingTransform(float cropScale, boolean horizontalFlip, int rotationDegrees, boolean fillMode);

        /* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        static /* synthetic */ void closeMainFloatingWindow$default(MainDisplayFloatingHost mainDisplayFloatingHost, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeMainFloatingWindow");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            mainDisplayFloatingHost.closeMainFloatingWindow(z);
        }
    }

    /* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$CameraOption;", "", "id", "", "facing", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$CameraFacing;", "<init>", "(Ljava/lang/String;Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$CameraFacing;)V", "getId", "()Ljava/lang/String;", "getFacing", "()Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$CameraFacing;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CameraOption {
        private final CameraFacing facing;
        private final String id;

        public static /* synthetic */ CameraOption copy$default(CameraOption cameraOption, String str, CameraFacing cameraFacing, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cameraOption.id;
            }
            if ((i & 2) != 0) {
                cameraFacing = cameraOption.facing;
            }
            return cameraOption.copy(str, cameraFacing);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CameraFacing getFacing() {
            return this.facing;
        }

        public final CameraOption copy(String id, CameraFacing facing) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(facing, "facing");
            return new CameraOption(id, facing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CameraOption)) {
                return false;
            }
            CameraOption cameraOption = (CameraOption) other;
            return Intrinsics.areEqual(this.id, cameraOption.id) && this.facing == cameraOption.facing;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.facing.hashCode();
        }

        public String toString() {
            return "CameraOption(id=" + this.id + ", facing=" + this.facing + ")";
        }

        public CameraOption(String str, CameraFacing cameraFacing) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(cameraFacing, "facing");
            this.id = str;
            this.facing = cameraFacing;
        }

        public final String getId() {
            return this.id;
        }

        public final CameraFacing getFacing() {
            return this.facing;
        }
    }

    /* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$DisplayOption;", "", "displayId", "", "name", "", "width", "height", "<init>", "(ILjava/lang/String;II)V", "getDisplayId", "()I", "getName", "()Ljava/lang/String;", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DisplayOption {
        private final int displayId;
        private final int height;
        private final String name;
        private final int width;

        public static /* synthetic */ DisplayOption copy$default(DisplayOption displayOption, int i, String str, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = displayOption.displayId;
            }
            if ((i4 & 2) != 0) {
                str = displayOption.name;
            }
            if ((i4 & 4) != 0) {
                i2 = displayOption.width;
            }
            if ((i4 & 8) != 0) {
                i3 = displayOption.height;
            }
            return displayOption.copy(i, str, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDisplayId() {
            return this.displayId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final DisplayOption copy(int displayId, String name, int width, int height) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new DisplayOption(displayId, name, width, height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayOption)) {
                return false;
            }
            DisplayOption displayOption = (DisplayOption) other;
            return this.displayId == displayOption.displayId && Intrinsics.areEqual(this.name, displayOption.name) && this.width == displayOption.width && this.height == displayOption.height;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.displayId) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height);
        }

        public String toString() {
            return "DisplayOption(displayId=" + this.displayId + ", name=" + this.name + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public DisplayOption(int i, String str, int i2, int i3) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.displayId = i;
            this.name = str;
            this.width = i2;
            this.height = i3;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final String getName() {
            return this.name;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }
    }

    /* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$StartResult;", "", "started", "", "errorCode", "", "<init>", "(ZLjava/lang/String;)V", "getStarted", "()Z", "getErrorCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StartResult {
        private final String errorCode;
        private final boolean started;

        public static /* synthetic */ StartResult copy$default(StartResult startResult, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = startResult.started;
            }
            if ((i & 2) != 0) {
                str = startResult.errorCode;
            }
            return startResult.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getStarted() {
            return this.started;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorCode() {
            return this.errorCode;
        }

        public final StartResult copy(boolean started, String errorCode) {
            return new StartResult(started, errorCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartResult)) {
                return false;
            }
            StartResult startResult = (StartResult) other;
            return this.started == startResult.started && Intrinsics.areEqual(this.errorCode, startResult.errorCode);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.started) * 31;
            String str = this.errorCode;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "StartResult(started=" + this.started + ", errorCode=" + this.errorCode + ")";
        }

        public StartResult(boolean z, String str) {
            this.started = z;
            this.errorCode = str;
        }

        public /* synthetic */ StartResult(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : str);
        }

        public final boolean getStarted() {
            return this.started;
        }

        public final String getErrorCode() {
            return this.errorCode;
        }
    }

    public final float[] getCROP_PRESETS() {
        return CROP_PRESETS;
    }

    public final List<CameraOption> getTestCamerasOverride() {
        return testCamerasOverride;
    }

    public final void setTestCamerasOverride(List<CameraOption> list) {
        testCamerasOverride = list;
    }

    public final List<DisplayOption> getTestDisplaysOverride() {
        return testDisplaysOverride;
    }

    public final void setTestDisplaysOverride(List<DisplayOption> list) {
        testDisplaysOverride = list;
    }

    public final Boolean getTestCameraPermissionOverride() {
        return testCameraPermissionOverride;
    }

    public final void setTestCameraPermissionOverride(Boolean bool) {
        testCameraPermissionOverride = bool;
    }

    public final boolean getMainFloatingPending$ext_streaming_mirror() {
        return mainFloatingPending;
    }

    public final void setMainFloatingPending$ext_streaming_mirror(boolean z) {
        mainFloatingPending = z;
    }

    public final boolean getForceClearQuickPauseOnHost$ext_streaming_mirror() {
        return forceClearQuickPauseOnHost;
    }

    public final void setForceClearQuickPauseOnHost$ext_streaming_mirror(boolean z) {
        forceClearQuickPauseOnHost = z;
    }

    public final void invalidateDeviceCache() {
        cachedCameras = null;
        cachedDisplays = null;
    }

    public final boolean hasCameraPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = testCameraPermissionOverride;
        if (bool != null) {
            return bool.booleanValue();
        }
        return context.checkSelfPermission("android.permission.CAMERA") == 0;
    }

    public final boolean hasOverlayPermission(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            obj = Result.constructor-impl(Boolean.valueOf(Settings.canDrawOverlays(context)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final List<CameraOption> listCameras(Context context) {
        Object obj;
        Object obj2;
        CameraFacing cameraFacing;
        Intrinsics.checkNotNullParameter(context, "context");
        List<CameraOption> list = testCamerasOverride;
        if (list != null) {
            return list;
        }
        List<CameraOption> list2 = cachedCameras;
        if (list2 != null) {
            return list2;
        }
        boolean swapFrontBackFacing = StreamingMirrorPluginManager.INSTANCE.loadRuntimeConfig(context).getSwapFrontBackFacing();
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            Object systemService = context.getSystemService("camera");
            CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
            if (cameraManager == null) {
                return CollectionsKt.emptyList();
            }
            String[] cameraIdList = cameraManager.getCameraIdList();
            Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
            String[] strArr = cameraIdList;
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                try {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl((Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                Integer num = (Integer) obj2;
                if (num != null && num.intValue() == 0) {
                    cameraFacing = swapFrontBackFacing ? CameraFacing.BACK : CameraFacing.FRONT;
                } else if (num != null && num.intValue() == 1) {
                    cameraFacing = swapFrontBackFacing ? CameraFacing.FRONT : CameraFacing.BACK;
                } else {
                    cameraFacing = (num != null && num.intValue() == 2) ? CameraFacing.EXTERNAL : CameraFacing.UNKNOWN;
                }
                Intrinsics.checkNotNull(str);
                arrayList.add(new CameraOption(str, cameraFacing));
            }
            obj = Result.constructor-impl(arrayList);
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.isFailure-impl(obj)) {
                obj = listEmptyList;
            }
            List<CameraOption> list3 = (List) obj;
            if (!list3.isEmpty()) {
                cachedCameras = list3;
            }
            return list3;
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c6 A[Catch: all -> 0x00eb, TryCatch #1 {all -> 0x00eb, blocks: (B:8:0x000f, B:10:0x001f, B:13:0x0025, B:15:0x002a, B:17:0x0041, B:19:0x004c, B:20:0x004f, B:21:0x0052, B:22:0x0074, B:24:0x007a, B:29:0x0096, B:32:0x009d, B:34:0x00a1, B:37:0x00a9, B:39:0x00af, B:41:0x00b9, B:47:0x00db, B:46:0x00c6, B:28:0x008c, B:48:0x00e4, B:25:0x0080), top: B:59:0x000f, inners: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00c6, please report this as an issue */
    public final List<DisplayOption> listSecondaryDisplays(Context context) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        List<DisplayOption> list = testDisplaysOverride;
        if (list != null) {
            return list;
        }
        List<DisplayOption> list2 = cachedDisplays;
        if (list2 != null) {
            return list2;
        }
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            Object systemService = context.getSystemService("display");
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager == null) {
                return CollectionsKt.emptyList();
            }
            Display[] displays = displayManager.getDisplays();
            Intrinsics.checkNotNullExpressionValue(displays, "getDisplays(...)");
            ArrayList arrayList = new ArrayList();
            for (Display display : displays) {
                if (display.getDisplayId() != 0) {
                    arrayList.add(display);
                }
            }
            List<Display> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$listSecondaryDisplays$lambda$18$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((Display) t).getDisplayId()), Integer.valueOf(((Display) t2).getDisplayId()));
                }
            });
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            for (Display display2 : listSortedWith) {
                try {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(display2.getMode());
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                Display.Mode mode = (Display.Mode) obj2;
                int physicalWidth = mode != null ? mode.getPhysicalWidth() : 0;
                int physicalHeight = mode != null ? mode.getPhysicalHeight() : 0;
                int displayId = display2.getDisplayId();
                String name = display2.getName();
                if (name == null) {
                    name = "Display #" + display2.getDisplayId();
                } else {
                    if (StringsKt.isBlank(name)) {
                        name = null;
                    }
                    if (name == null) {
                        name = "Display #" + display2.getDisplayId();
                    }
                }
                arrayList2.add(new DisplayOption(displayId, name, physicalWidth, physicalHeight));
            }
            obj = Result.constructor-impl(arrayList2);
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.isFailure-impl(obj)) {
                obj = listEmptyList;
            }
            List<DisplayOption> list3 = (List) obj;
            cachedDisplays = list3;
            return list3;
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    private final void registerHostActivity(final Activity activity) {
        List<WeakReference<Activity>> list = liveHostActivities;
        CollectionsKt.removeAll(list, new Function1() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(StreamingMirrorPresenterImpl.registerHostActivity$lambda$19(activity, (WeakReference) obj));
            }
        });
        list.add(new WeakReference<>(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean registerHostActivity$lambda$19(Activity activity, WeakReference weakReference) {
        Activity activity2;
        Intrinsics.checkNotNullParameter(weakReference, "it");
        return weakReference.get() == null || weakReference.get() == activity || ((activity2 = (Activity) weakReference.get()) != null && activity2.isDestroyed());
    }

    static /* synthetic */ Activity pickLiveHostActivity$default(StreamingMirrorPresenterImpl streamingMirrorPresenterImpl, Activity activity, int i, Object obj) {
        if ((i & 1) != 0) {
            activity = null;
        }
        return streamingMirrorPresenterImpl.pickLiveHostActivity(activity);
    }

    private final Activity pickLiveHostActivity(Activity excluding) {
        Object next;
        List<WeakReference<Activity>> list = liveHostActivities;
        CollectionsKt.removeAll(list, new Function1() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return Boolean.valueOf(StreamingMirrorPresenterImpl.pickLiveHostActivity$lambda$20((WeakReference) obj));
            }
        });
        List listAsReversedMutable = CollectionsKt.asReversedMutable(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listAsReversedMutable.iterator();
        while (it.hasNext()) {
            Activity activity = (Activity) ((WeakReference) it.next()).get();
            if (activity != null) {
                arrayList.add(activity);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            Activity activity2 = (Activity) next;
            if (activity2 != excluding && !activity2.isFinishing() && !activity2.isDestroyed()) {
                return (Activity) next;
            }
        }
        next = null;
        return (Activity) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pickLiveHostActivity$lambda$20(WeakReference weakReference) {
        Activity activity;
        Activity activity2;
        Intrinsics.checkNotNullParameter(weakReference, "it");
        return weakReference.get() == null || ((activity = (Activity) weakReference.get()) != null && activity.isFinishing()) || ((activity2 = (Activity) weakReference.get()) != null && activity2.isDestroyed());
    }

    public final void addStateListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        stateListeners.addIfAbsent(listener);
    }

    public final void removeStateListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        stateListeners.remove(listener);
    }

    private final void notifyStateChanged() {
        Iterator<Function0<Unit>> it = stateListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Function0<Unit> next = it.next();
            try {
                Result.Companion companion = Result.Companion;
                StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
                next.invoke();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    public final void registerMainDisplayFloatingHost$ext_streaming_mirror(MainDisplayFloatingHost host) {
        Intrinsics.checkNotNullParameter(host, "host");
        mainFloatingHostRef = new WeakReference<>(host);
    }

    public final void unregisterMainDisplayFloatingHost$ext_streaming_mirror(MainDisplayFloatingHost host) {
        Intrinsics.checkNotNullParameter(host, "host");
        WeakReference<MainDisplayFloatingHost> weakReference = mainFloatingHostRef;
        if ((weakReference != null ? weakReference.get() : null) == host) {
            mainFloatingHostRef = null;
        }
    }

    public final int loadRotationDegrees$ext_streaming_mirror(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            obj = Result.constructor-impl(Integer.valueOf(context.getApplicationContext().getSharedPreferences(UI_PREFS_NAME, 0).getInt(KEY_ROTATION_DEG, 0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = 0;
        }
        return StreamingMirrorPresenterImplKt.normalizeMirrorRotationDegrees(((Number) obj).intValue());
    }

    public final int cycleRotationDegrees$ext_streaming_mirror(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iNormalizeMirrorRotationDegrees = StreamingMirrorPresenterImplKt.normalizeMirrorRotationDegrees(loadRotationDegrees$ext_streaming_mirror(context) + 90);
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            context.getApplicationContext().getSharedPreferences(UI_PREFS_NAME, 0).edit().putInt(KEY_ROTATION_DEG, iNormalizeMirrorRotationDegrees).apply();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        activeRotationDegrees = iNormalizeMirrorRotationDegrees;
        applyPresentationToActiveTargets();
        notifyStateChanged();
        return iNormalizeMirrorRotationDegrees;
    }

    public final boolean loadFillMode$ext_streaming_mirror(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            obj = Result.constructor-impl(Boolean.valueOf(context.getApplicationContext().getSharedPreferences(UI_PREFS_NAME, 0).getBoolean(KEY_FILL_MODE, false)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean toggleFillMode$ext_streaming_mirror(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = !loadFillMode$ext_streaming_mirror(context);
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            context.getApplicationContext().getSharedPreferences(UI_PREFS_NAME, 0).edit().putBoolean(KEY_FILL_MODE, z).apply();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        activeFillMode = z;
        applyPresentationToActiveTargets();
        notifyStateChanged();
        return z;
    }

    public final void saveLastSecondaryDisplayId$ext_streaming_mirror(Context context, int displayId) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (displayId <= 0) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            context.getApplicationContext().getSharedPreferences(UI_PREFS_NAME, 0).edit().putInt(KEY_LAST_SECONDARY_DISPLAY_ID, displayId).apply();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final Integer resolvePreferredSecondaryDisplayId$ext_streaming_mirror(Context context) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        List<DisplayOption> listListSecondaryDisplays = listSecondaryDisplays(context);
        if (listListSecondaryDisplays.isEmpty()) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            obj = Result.constructor-impl(Integer.valueOf(context.getApplicationContext().getSharedPreferences(UI_PREFS_NAME, 0).getInt(KEY_LAST_SECONDARY_DISPLAY_ID, -1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = -1;
        }
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue > 0) {
            List<DisplayOption> list = listListSecondaryDisplays;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((DisplayOption) it.next()).getDisplayId() == iIntValue) {
                        return Integer.valueOf(iIntValue);
                    }
                }
            }
        }
        try {
            Result.Companion companion3 = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl2 = this;
            obj2 = Result.constructor-impl(Integer.valueOf(AirPlayPersistence.INSTANCE.loadStreamingMirrorDisplayId(context)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = -1;
        }
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue2 > 0) {
            List<DisplayOption> list2 = listListSecondaryDisplays;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((DisplayOption) it2.next()).getDisplayId() == iIntValue2) {
                        return Integer.valueOf(iIntValue2);
                    }
                }
            }
        }
        return Integer.valueOf(((DisplayOption) CollectionsKt.first(listListSecondaryDisplays)).getDisplayId());
    }

    public final int activeSecondaryDisplayId$ext_streaming_mirror() {
        int i;
        if (!isSecondaryShowing$ext_streaming_mirror() || (i = activeDisplayId) <= 0) {
            return -1;
        }
        return i;
    }

    public final String activeSecondaryDisplayLabel$ext_streaming_mirror(Context context) {
        Object next;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        int iActiveSecondaryDisplayId$ext_streaming_mirror = activeSecondaryDisplayId$ext_streaming_mirror();
        if (iActiveSecondaryDisplayId$ext_streaming_mirror <= 0) {
            return "";
        }
        Iterator<T> it = listSecondaryDisplays(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DisplayOption) next).getDisplayId() != iActiveSecondaryDisplayId$ext_streaming_mirror);
        DisplayOption displayOption = (DisplayOption) next;
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            obj = Result.constructor-impl(AirPlayPersistence.INSTANCE.loadStreamingMirrorDisplayNote(context, iActiveSecondaryDisplayId$ext_streaming_mirror));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.isFailure-impl(obj) ? "" : obj);
        if (!StringsKt.isBlank(str)) {
            return "#" + iActiveSecondaryDisplayId$ext_streaming_mirror + " " + str;
        }
        if (displayOption != null) {
            return "#" + displayOption.getDisplayId() + " " + displayOption.getName();
        }
        StringBuilder sb = MirrorLanguageKt.fpFlipChinese(context) ? new StringBuilder("副屏 #") : new StringBuilder("Display #");
        sb.append(iActiveSecondaryDisplayId$ext_streaming_mirror);
        return sb.toString();
    }

    public final boolean isSecondaryShowing$ext_streaming_mirror() {
        WeakReference<StreamingMirrorActivity> weakReference = activeMirrorActivityRef;
        StreamingMirrorActivity streamingMirrorActivity = weakReference != null ? weakReference.get() : null;
        if (streamingMirrorActivity != null && !streamingMirrorActivity.isFinishing() && !streamingMirrorActivity.isDestroyed() && activeDisplayId > 0) {
            return true;
        }
        MirrorPresentation mirrorPresentation = activePresentation;
        return mirrorPresentation != null && mirrorPresentation.isShowing();
    }

    public final boolean isMainFloatingShowing$ext_streaming_mirror() {
        MainDisplayFloatingHost mainDisplayFloatingHost;
        WeakReference<MainDisplayFloatingHost> weakReference = mainFloatingHostRef;
        return (weakReference == null || (mainDisplayFloatingHost = weakReference.get()) == null || !mainDisplayFloatingHost.isMainFloatingWindowShowing()) ? false : true;
    }

    public final void notifyMainFloatingStateChanged$ext_streaming_mirror() {
        notifyStateChanged();
    }

    public final boolean isShowing() {
        if (isMainFloatingShowing$ext_streaming_mirror()) {
            return true;
        }
        WeakReference<StreamingMirrorActivity> weakReference = activeMirrorActivityRef;
        StreamingMirrorActivity streamingMirrorActivity = weakReference != null ? weakReference.get() : null;
        if (streamingMirrorActivity != null && !streamingMirrorActivity.isFinishing() && !streamingMirrorActivity.isDestroyed()) {
            return true;
        }
        MirrorPresentation mirrorPresentation = activePresentation;
        return mirrorPresentation != null && mirrorPresentation.isShowing();
    }

    public final boolean getPausedByQuickToggle$ext_streaming_mirror() {
        return pausedByQuickToggle;
    }

    public final void setPausedByQuickToggle$ext_streaming_mirror(boolean z) {
        pausedByQuickToggle = z;
    }

    public final boolean isActiveOrStarting() {
        if (isShowing()) {
            return true;
        }
        return (pendingActivityVerify == null || activeDisplayId == -1) ? false : true;
    }

    public static /* synthetic */ void ensureStartedIfEnabled$default(StreamingMirrorPresenterImpl streamingMirrorPresenterImpl, Activity activity, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = AUTO_START_DELAY_MS;
        }
        streamingMirrorPresenterImpl.ensureStartedIfEnabled(activity, j);
    }

    public final void ensureStartedIfEnabled(Activity activity, long delayMs) {
        StreamingMirrorActivity streamingMirrorActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        registerHostActivity(activity);
        Activity activity2 = activity;
        if (StreamingMirrorPluginManager.INSTANCE.isInstalled(activity2)) {
            if (!AirPlayPersistence.INSTANCE.loadStreamingMirrorEnabled(activity2)) {
                pausedByQuickToggle = false;
                return;
            }
            if (pausedByQuickToggle || handoffSuspended || !hasCameraPermission(activity2)) {
                return;
            }
            if (isShowing()) {
                WeakReference<StreamingMirrorActivity> weakReference = activeMirrorActivityRef;
                if (weakReference != null && (streamingMirrorActivity = weakReference.get()) != null) {
                    streamingMirrorActivity.ensureCameraHealthyLive();
                }
                MirrorPresentation mirrorPresentation = activePresentation;
                if (mirrorPresentation != null) {
                    mirrorPresentation.ensureCameraHealthy();
                    return;
                }
                return;
            }
            final WeakReference weakReference2 = new WeakReference(activity);
            Runnable runnable = pendingAutoStart;
            if (runnable != null) {
                mainHandler.removeCallbacks(runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl.ensureStartedIfEnabled$lambda$38(weakReference2);
                }
            };
            pendingAutoStart = runnable2;
            mainHandler.postDelayed(runnable2, delayMs);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureStartedIfEnabled$lambda$38(WeakReference weakReference) {
        StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = INSTANCE;
        pendingAutoStart = null;
        Activity activityPickLiveHostActivity$default = (Activity) weakReference.get();
        if (activityPickLiveHostActivity$default == null && (activityPickLiveHostActivity$default = pickLiveHostActivity$default(streamingMirrorPresenterImpl, null, 1, null)) == null) {
            return;
        }
        Activity activity = activityPickLiveHostActivity$default;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        Activity activity2 = activity;
        if (!StreamingMirrorPluginManager.INSTANCE.isInstalled(activity2) || !AirPlayPersistence.INSTANCE.loadStreamingMirrorEnabled(activity2) || pausedByQuickToggle || handoffSuspended || !streamingMirrorPresenterImpl.hasCameraPermission(activity2) || streamingMirrorPresenterImpl.isShowing()) {
            return;
        }
        List<CameraOption> listListCameras = streamingMirrorPresenterImpl.listCameras(activity2);
        List<DisplayOption> listListSecondaryDisplays = streamingMirrorPresenterImpl.listSecondaryDisplays(activity2);
        String strLoadStreamingMirrorCameraId = AirPlayPersistence.INSTANCE.loadStreamingMirrorCameraId(activity2);
        List<CameraOption> list = listListCameras;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    strLoadStreamingMirrorCameraId = null;
                    break;
                }
            } while (!Intrinsics.areEqual(((CameraOption) it.next()).getId(), strLoadStreamingMirrorCameraId));
        } else {
            strLoadStreamingMirrorCameraId = null;
            break;
        }
        if (strLoadStreamingMirrorCameraId == null) {
            CameraOption cameraOption = (CameraOption) CollectionsKt.firstOrNull(listListCameras);
            String id = cameraOption != null ? cameraOption.getId() : null;
            strLoadStreamingMirrorCameraId = id == null ? "" : id;
        }
        int iLoadStreamingMirrorDisplayId = AirPlayPersistence.INSTANCE.loadStreamingMirrorDisplayId(activity2);
        List<DisplayOption> list2 = listListSecondaryDisplays;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((DisplayOption) it2.next()).getDisplayId()));
        }
        int iResolveMirrorDisplayId = StreamingMirrorPresenterImplKt.resolveMirrorDisplayId(iLoadStreamingMirrorDisplayId, arrayList);
        if (StringsKt.isBlank(strLoadStreamingMirrorCameraId) || iResolveMirrorDisplayId < 0) {
            return;
        }
        INSTANCE.start(activity, strLoadStreamingMirrorCameraId, iResolveMirrorDisplayId, AirPlayPersistence.INSTANCE.loadStreamingMirrorCropScale(activity2), AirPlayPersistence.INSTANCE.loadStreamingMirrorFlip(activity2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onActivityDestroyed$lambda$39(Activity activity, WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "it");
        return weakReference.get() == null || weakReference.get() == activity;
    }

    public final void onActivityDestroyed(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CollectionsKt.removeAll(liveHostActivities, new Function1() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return Boolean.valueOf(StreamingMirrorPresenterImpl.onActivityDestroyed$lambda$39(activity, (WeakReference) obj));
            }
        });
        if (activeOverlayBacked) {
            return;
        }
        WeakReference<Activity> weakReference = activePresentationOwnerRef;
        if ((weakReference != null ? weakReference.get() : null) == activity) {
            if (handoffSuspended) {
                handoffSuspended = false;
                stopPresentationOnly();
                return;
            }
            String str = activeCameraId;
            int i = activeDisplayId;
            float f = activeCropScale;
            boolean z = activeHorizontalFlip;
            Activity activityPickLiveHostActivity = pickLiveHostActivity(activity);
            stopPresentationOnly();
            if (activityPickLiveHostActivity == null || str == null || i == -1 || !AirPlayPersistence.INSTANCE.loadStreamingMirrorEnabled(activityPickLiveHostActivity)) {
                return;
            }
            DiagnosticLog.i(TAG, "Handing off mirror Presentation to surviving host Activity");
            startPresentationFallback$default(this, activityPickLiveHostActivity, str, i, f, z, null, 32, null);
        }
    }

    public final void onMirrorActivityAttached$ext_streaming_mirror(StreamingMirrorActivity activity, int displayId, String cameraId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Runnable runnable = pendingActivityVerify;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        pendingActivityVerify = null;
        activeMirrorActivityRef = new WeakReference<>(activity);
        activeDisplayId = displayId;
        activeCameraId = cameraId;
        notifyStateChanged();
    }

    public final void onMirrorActivityDetached$ext_streaming_mirror(StreamingMirrorActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<StreamingMirrorActivity> weakReference = activeMirrorActivityRef;
        if ((weakReference != null ? weakReference.get() : null) == activity) {
            activeMirrorActivityRef = null;
            notifyStateChanged();
        }
    }

    public final void onActivityDisplayRejected$ext_streaming_mirror(final int displayId) {
        Runnable pending = pendingActivityVerify;
        if (pending != null) { mainHandler.removeCallbacks(pending); pendingActivityVerify = null; }
        activityRejectedDisplays.add(Integer.valueOf(displayId));
        final Activity activityPickLiveHostActivity$default = pickLiveHostActivity$default(this, null, 1, null);
        if (activityPickLiveHostActivity$default == null) {
            return;
        }
        final String strLoadStreamingMirrorCameraId = activeCameraId;
        if (strLoadStreamingMirrorCameraId == null) {
            strLoadStreamingMirrorCameraId = AirPlayPersistence.INSTANCE.loadStreamingMirrorCameraId(activityPickLiveHostActivity$default);
        }
        if (StringsKt.isBlank(strLoadStreamingMirrorCameraId) || !AirPlayPersistence.INSTANCE.loadStreamingMirrorEnabled(activityPickLiveHostActivity$default)) {
            return;
        }
        mainHandler.post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                StreamingMirrorPresenterImpl.onActivityDisplayRejected$lambda$41(activityPickLiveHostActivity$default, strLoadStreamingMirrorCameraId, displayId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityDisplayRejected$lambda$41(Activity activity, String str, int i) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        startPresentationFallback$default(INSTANCE, activity, str, i, activeCropScale, activeHorizontalFlip, null, 32, null);
    }

    public final StartResult start(Activity activity, String cameraId, final int displayId, float cropScale, boolean horizontalFlip) {
        StreamingMirrorActivity streamingMirrorActivity;
        MainDisplayFloatingHost mainDisplayFloatingHost;
        MainDisplayFloatingHost mainDisplayFloatingHost2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        registerHostActivity(activity);
        pausedByQuickToggle = false;
        boolean z = true;
        forceClearQuickPauseOnHost = true;
        Runnable runnable = pendingAutoStart;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        String str = null;
        pendingAutoStart = null;
        if (!hasCameraPermission(activity)) {
            return new StartResult(false, "permission_denied");
        }
        Context applicationContext = activity.getApplicationContext();
        if (StringsKt.isBlank(cameraId)) {
            return new StartResult(false, "no_camera");
        }
        activeAppContext = applicationContext;
        activeCropScale = cropScale;
        activeHorizontalFlip = horizontalFlip;
        Intrinsics.checkNotNull(applicationContext);
        activeRotationDegrees = loadRotationDegrees$ext_streaming_mirror(applicationContext);
        activeFillMode = loadFillMode$ext_streaming_mirror(applicationContext);
        int i = 2;
        if (displayId == 0) {
            stopSecondaryOnly$ext_streaming_mirror(true);
            activeCameraId = cameraId;
            activeDisplayId = 0;
            WeakReference<MainDisplayFloatingHost> weakReference = mainFloatingHostRef;
            if (weakReference == null || (mainDisplayFloatingHost2 = weakReference.get()) == null || !mainDisplayFloatingHost2.isHostReadyForMainFloating()) {
                mainDisplayFloatingHost2 = null;
            }
            if (mainDisplayFloatingHost2 != null && mainDisplayFloatingHost2.openOrUpdateMainFloatingWindow(cameraId, cropScale, horizontalFlip, activeRotationDegrees, activeFillMode)) {
                mainFloatingPending = false;
                notifyStateChanged();
                return new StartResult(z, str, i, str);
            }
            mainFloatingPending = true;
            notifyStateChanged();
            return new StartResult(true, "main_floating_pending");
        }
        Object systemService = applicationContext.getSystemService("display");
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        if (displayManager == null) {
            return new StartResult(false, "no_display");
        }
        Display display = displayManager.getDisplay(displayId);
        if (display == null) {
            return new StartResult(false, "no_display");
        }
        mainFloatingPending = false;
        saveLastSecondaryDisplayId$ext_streaming_mirror(applicationContext, displayId);
        WeakReference<MainDisplayFloatingHost> weakReference2 = mainFloatingHostRef;
        if (weakReference2 != null && (mainDisplayFloatingHost = weakReference2.get()) != null) {
            mainDisplayFloatingHost.releaseLocalCameraForSecondary();
        }
        WeakReference<StreamingMirrorActivity> weakReference3 = activeMirrorActivityRef;
        if (weakReference3 == null || (streamingMirrorActivity = weakReference3.get()) == null || streamingMirrorActivity.isFinishing() || streamingMirrorActivity.isDestroyed()) {
            streamingMirrorActivity = null;
        }
        if (streamingMirrorActivity != null && activeDisplayId == displayId) {
            if (Intrinsics.areEqual(activeCameraId, cameraId)) {
                streamingMirrorActivity.updatePresentationLive(cropScale, horizontalFlip, activeRotationDegrees, activeFillMode);
                streamingMirrorActivity.ensureCameraHealthyLive();
            } else {
                activeCameraId = cameraId;
                streamingMirrorActivity.switchCameraLive(cameraId, cropScale, horizontalFlip);
                streamingMirrorActivity.updatePresentationLive(cropScale, horizontalFlip, activeRotationDegrees, activeFillMode);
            }
            StreamingMirrorService.INSTANCE.start(applicationContext);
            notifyStateChanged();
            return new StartResult(z, str, i, str);
        }
        MirrorPresentation mirrorPresentation = activePresentation;
        if (mirrorPresentation != null && mirrorPresentation.isShowing() && Intrinsics.areEqual(activeCameraId, cameraId) && activeDisplayId == displayId) {
            boolean z2 = handoffSuspended;
            handoffSuspended = false;
            mirrorPresentation.updatePresentation(cropScale, horizontalFlip, activeRotationDegrees, activeFillMode);
            if (z2) {
                mirrorPresentation.resumeCameraAfterHandoff(null);
            } else {
                mirrorPresentation.ensureCameraHealthy();
            }
            StreamingMirrorService.INSTANCE.start(applicationContext);
            notifyStateChanged();
            return new StartResult(z, str, i, str);
        }
        handoffSuspended = false;
        stopInternal(false, false, false);
        StreamingMirrorService.INSTANCE.start(applicationContext);
        StreamingMirrorPluginManager.MirrorRuntimeConfig mirrorRuntimeConfigLoadRuntimeConfig = StreamingMirrorPluginManager.INSTANCE.loadRuntimeConfig(applicationContext);
        if (Build.VERSION.SDK_INT >= 26 && mirrorRuntimeConfigLoadRuntimeConfig.getHostMode() != StreamingMirrorPluginManager.HostMode.PRESENTATION) {
            Set<Integer> set = activityRejectedDisplays;
            if (!set.contains(Integer.valueOf(displayId))) {
                if (tryStartMirrorActivity(activity, cameraId, displayId, cropScale, horizontalFlip)) {
                    activeCameraId = cameraId;
                    activeDisplayId = displayId;
                    registerDisplayWatcher(applicationContext, displayManager);
                    Runnable runnable2 = pendingActivityVerify;
                    if (runnable2 != null) {
                        mainHandler.removeCallbacks(runnable2);
                    }
                    Runnable runnable3 = new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$$ExternalSyntheticLambda5
                        @Override // java.lang.Runnable
                        public final void run() {
                            StreamingMirrorPresenterImpl.start$lambda$46(displayId);
                        }
                    };
                    pendingActivityVerify = runnable3;
                    mainHandler.postDelayed(runnable3, 1200L);
                    DiagnosticLog.i(TAG, "Started streaming mirror via secondary-display Activity: camera=" + cameraId + " display=#" + displayId + " target=" + mirrorRuntimeConfigLoadRuntimeConfig.getPreferredWidth() + "x" + mirrorRuntimeConfigLoadRuntimeConfig.getPreferredHeight());
                    notifyStateChanged();
                    return new StartResult(z, str, i, str);
                }
                set.add(Integer.valueOf(displayId));
            }
        }
        return startPresentationFallback(activity, cameraId, displayId, cropScale, horizontalFlip, display);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$46(int i) {
        StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = INSTANCE;
        pendingActivityVerify = null;
        WeakReference<StreamingMirrorActivity> weakReference = activeMirrorActivityRef;
        StreamingMirrorActivity streamingMirrorActivity = weakReference != null ? weakReference.get() : null;
        if (streamingMirrorActivity == null || streamingMirrorActivity.isFinishing() || streamingMirrorActivity.isDestroyed()) {
            DiagnosticLog.i(TAG, "Secondary-display Activity did not attach on #" + i + "; falling back to Presentation");
            streamingMirrorPresenterImpl.onActivityDisplayRejected$ext_streaming_mirror(i);
        }
    }

    private final boolean tryStartMirrorActivity(Activity host, String cameraId, int displayId, float cropScale, boolean horizontalFlip) {
        Object obj;
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            Intent intent = new Intent(host, (Class<?>) StreamingMirrorActivity.class);
            intent.addFlags(268500992);
            intent.putExtra(StreamingMirrorActivity.EXTRA_CAMERA_ID, cameraId);
            intent.putExtra(StreamingMirrorActivity.EXTRA_DISPLAY_ID, displayId);
            intent.putExtra(StreamingMirrorActivity.EXTRA_CROP_SCALE, cropScale);
            intent.putExtra(StreamingMirrorActivity.EXTRA_HORIZONTAL_FLIP, horizontalFlip);
            intent.putExtra(StreamingMirrorActivity.EXTRA_ROTATION_DEGREES, activeRotationDegrees);
            intent.putExtra(StreamingMirrorActivity.EXTRA_FILL_MODE, activeFillMode);
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchDisplayId(displayId);
            host.startActivity(intent, activityOptionsMakeBasic.toBundle());
            obj = Result.constructor-impl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            DiagnosticLog.i(TAG, "Secondary-display Activity launch unavailable on #" + displayId + " (" + th2.getClass().getSimpleName() + "); using Presentation");
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    static /* synthetic */ StartResult startPresentationFallback$default(StreamingMirrorPresenterImpl streamingMirrorPresenterImpl, Activity activity, String str, int i, float f, boolean z, Display display, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            display = null;
        }
        return streamingMirrorPresenterImpl.startPresentationFallback(activity, str, i, f, z, display);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x00f9, please report this as an issue */
    private final StartResult startPresentationFallback(Activity activity, String cameraId, int displayId, float cropScale, boolean horizontalFlip, Display preResolvedDisplay) {
        Display display;
        boolean z;
        String str;
        Object startResult;
        Throwable th;
        Activity activityCreateDisplayContext;
        Context applicationContext = activity.getApplicationContext();
        Object systemService = applicationContext.getSystemService("display");
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        if (displayManager == null) {
            return new StartResult(false, "no_display");
        }
        if (preResolvedDisplay == null) {
            display = displayManager.getDisplay(displayId);
            if (display == null) {
                return new StartResult(false, "no_display");
            }
        } else {
            display = preResolvedDisplay;
        }
        StreamingMirrorPluginManager streamingMirrorPluginManager = StreamingMirrorPluginManager.INSTANCE;
        Intrinsics.checkNotNull(applicationContext);
        StreamingMirrorPluginManager.MirrorRuntimeConfig mirrorRuntimeConfigLoadRuntimeConfig = streamingMirrorPluginManager.loadRuntimeConfig(applicationContext);
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            boolean z2 = Build.VERSION.SDK_INT >= 26 && hasOverlayPermission(applicationContext);
            if (z2) {
                activityCreateDisplayContext = applicationContext.createDisplayContext(display);
                Intrinsics.checkNotNullExpressionValue(activityCreateDisplayContext, "createDisplayContext(...)");
            } else {
                activityCreateDisplayContext = activity;
            }
            DisplayManager displayManager2 = displayManager;
            try {
                MirrorPresentation mirrorPresentation = new MirrorPresentation(activityCreateDisplayContext, applicationContext, display, cameraId, cropScale, horizontalFlip, activeRotationDegrees, activeFillMode, z2, mirrorRuntimeConfigLoadRuntimeConfig);
                mirrorPresentation.show();
                activePresentation = mirrorPresentation;
                activePresentationOwnerRef = new WeakReference<>(activity);
                activeOverlayBacked = z2;
                activeCameraId = cameraId;
                activeDisplayId = displayId;
                registerDisplayWatcher(applicationContext, displayManager2);
                String str2 = "Started streaming mirror via Presentation: camera=" + cameraId + " display=#" + displayId + " target=" + mirrorRuntimeConfigLoadRuntimeConfig.getPreferredWidth() + "x" + mirrorRuntimeConfigLoadRuntimeConfig.getPreferredHeight() + " overlay=" + z2;
                str = TAG;
                try {
                    DiagnosticLog.i(str, str2);
                    notifyStateChanged();
                    z = true;
                    String str3 = null;
                    try {
                        startResult = Result.constructor-impl(new StartResult(z, str3, 2, str3));
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion2 = Result.Companion;
                        startResult = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    Result.Companion companion3 = Result.Companion;
                    startResult = Result.constructor-impl(ResultKt.createFailure(th));
                    th = Result.exceptionOrNull-impl(startResult);
                    if (th != null) {
                        DiagnosticLog.w(str, "Failed to start streaming mirror: " + th.getMessage(), th);
                        INSTANCE.stop(z);
                        startResult = new StartResult(false, th.getClass().getSimpleName());
                    }
                    return (StartResult) startResult;
                }
            } catch (Throwable th4) {
                th = th4;
                str = TAG;
            }
        } catch (Throwable th5) {
            th = th5;
            z = true;
            str = TAG;
        }
        th = Result.exceptionOrNull-impl(startResult);
        if (th != null) {
            DiagnosticLog.w(str, "Failed to start streaming mirror: " + th.getMessage(), th);
            INSTANCE.stop(z);
            startResult = new StartResult(false, th.getClass().getSimpleName());
        }
        return (StartResult) startResult;
    }

    private final void applyPresentationToActiveTargets() {
        MainDisplayFloatingHost mainDisplayFloatingHost;
        StreamingMirrorActivity streamingMirrorActivity;
        WeakReference<StreamingMirrorActivity> weakReference = activeMirrorActivityRef;
        if (weakReference != null && (streamingMirrorActivity = weakReference.get()) != null) {
            streamingMirrorActivity.updatePresentationLive(activeCropScale, activeHorizontalFlip, activeRotationDegrees, activeFillMode);
        }
        MirrorPresentation mirrorPresentation = activePresentation;
        if (mirrorPresentation != null) {
            mirrorPresentation.updatePresentation(activeCropScale, activeHorizontalFlip, activeRotationDegrees, activeFillMode);
        }
        WeakReference<MainDisplayFloatingHost> weakReference2 = mainFloatingHostRef;
        if (weakReference2 == null || (mainDisplayFloatingHost = weakReference2.get()) == null) {
            return;
        }
        mainDisplayFloatingHost.updateMainFloatingTransform(activeCropScale, activeHorizontalFlip, activeRotationDegrees, activeFillMode);
    }

    public final void updateTransform(float cropScale, boolean horizontalFlip) {
        activeCropScale = cropScale;
        activeHorizontalFlip = horizontalFlip;
        applyPresentationToActiveTargets();
        notifyStateChanged();
    }

    public final void switchCameraLive$ext_streaming_mirror(Context context, String newCameraId) {
        MainDisplayFloatingHost mainDisplayFloatingHost;
        StreamingMirrorActivity streamingMirrorActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newCameraId, "newCameraId");
        if (StringsKt.isBlank(newCameraId)) {
            return;
        }
        AirPlayPersistence.INSTANCE.saveStreamingMirrorCameraId(context, newCameraId);
        activeCameraId = newCameraId;
        float fLoadStreamingMirrorCropScale = AirPlayPersistence.INSTANCE.loadStreamingMirrorCropScale(context);
        boolean zLoadStreamingMirrorFlip = AirPlayPersistence.INSTANCE.loadStreamingMirrorFlip(context);
        activeCropScale = fLoadStreamingMirrorCropScale;
        activeHorizontalFlip = zLoadStreamingMirrorFlip;
        WeakReference<StreamingMirrorActivity> weakReference = activeMirrorActivityRef;
        if (weakReference != null && (streamingMirrorActivity = weakReference.get()) != null) {
            streamingMirrorActivity.switchCameraLive(newCameraId, fLoadStreamingMirrorCropScale, zLoadStreamingMirrorFlip);
        }
        MirrorPresentation mirrorPresentation = activePresentation;
        if (mirrorPresentation != null && mirrorPresentation.isShowing()) {
            mirrorPresentation.switchCamera(newCameraId, fLoadStreamingMirrorCropScale, zLoadStreamingMirrorFlip);
        }
        WeakReference<MainDisplayFloatingHost> weakReference2 = mainFloatingHostRef;
        if (weakReference2 != null && (mainDisplayFloatingHost = weakReference2.get()) != null) {
            mainDisplayFloatingHost.switchMainFloatingCamera(newCameraId, fLoadStreamingMirrorCropScale, zLoadStreamingMirrorFlip);
        }
        notifyStateChanged();
    }

    public static /* synthetic */ void stopSecondaryOnly$ext_streaming_mirror$default(StreamingMirrorPresenterImpl streamingMirrorPresenterImpl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        streamingMirrorPresenterImpl.stopSecondaryOnly$ext_streaming_mirror(z);
    }

    public final void stopSecondaryOnly$ext_streaming_mirror(boolean stopService) {
        stopInternal(stopService, false, false);
    }

    public final String currentMirrorCameraId$ext_streaming_mirror() {
        return activeCameraId;
    }

    public final Activity currentPresentationHostActivity() {
        WeakReference<Activity> weakReference;
        Activity activity;
        MirrorPresentation mirrorPresentation = activePresentation;
        if (mirrorPresentation == null || !mirrorPresentation.isShowing() || (weakReference = activePresentationOwnerRef) == null || (activity = weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) {
            return null;
        }
        return activity;
    }

    public final boolean suspendCameraKeepWindowForHandoff(Runnable onReleased) {
        MirrorPresentation mirrorPresentation = activePresentation;
        if (mirrorPresentation == null || !mirrorPresentation.isShowing()) {
            return false;
        }
        Runnable runnable = pendingAutoStart;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        Unit unit = null;
        pendingAutoStart = null;
        handoffSuspended = true;
        if (!mirrorPresentation.pauseCameraForHandoff(onReleased)) {
            handoffSuspended = false;
            return false;
        }
        DiagnosticLog.i(TAG, "Suspended mirror camera for seamless handoff (window kept on display #" + activeDisplayId + ")");
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            PluginRuntimeHost runtimeHost = PluginRegistry.INSTANCE.getRuntimeHost();
            if (runtimeHost != null) {
                runtimeHost.log(TAG, "Suspended mirror camera for handoff display=#" + activeDisplayId);
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return true;
    }

    public final boolean resumeCameraAfterHandoff(Runnable onFirstFrameReady) {
        Unit unit;
        if (!handoffSuspended) {
            return false;
        }
        handoffSuspended = false;
        Context context = activeAppContext;
        if (pausedByQuickToggle || (context != null && !AirPlayPersistence.INSTANCE.loadStreamingMirrorEnabled(context))) {
            stopPresentationOnly();
            return false;
        }
        MirrorPresentation mirrorPresentation = activePresentation;
        if (mirrorPresentation == null || !mirrorPresentation.isShowing()) {
            return false;
        }
        boolean zResumeCameraAfterHandoff = mirrorPresentation.resumeCameraAfterHandoff(onFirstFrameReady);
        if (zResumeCameraAfterHandoff) {
            DiagnosticLog.i(TAG, "Resumed mirror camera seamlessly on existing Presentation (display #" + activeDisplayId + ")");
            try {
                Result.Companion companion = Result.Companion;
                StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
                PluginRuntimeHost runtimeHost = PluginRegistry.INSTANCE.getRuntimeHost();
                if (runtimeHost != null) {
                    runtimeHost.log(TAG, "Resumed mirror camera on existing Presentation display=#" + activeDisplayId);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
                return zResumeCameraAfterHandoff;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        return zResumeCameraAfterHandoff;
    }

    public static /* synthetic */ void stop$default(StreamingMirrorPresenterImpl streamingMirrorPresenterImpl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        streamingMirrorPresenterImpl.stop(z);
    }

    public final void stop(boolean stopService) {
        handoffSuspended = false;
        Runnable runnable = pendingAutoStart;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        pendingAutoStart = null;
        mainFloatingPending = false;
        stopInternal(stopService, false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopPresentationOnly() {
        handoffSuspended = false;
        MirrorPresentation mirrorPresentation = activePresentation;
        activePresentation = null;
        activePresentationOwnerRef = null;
        activeOverlayBacked = false;
        if (mirrorPresentation != null) {
            try {
                Result.Companion companion = Result.Companion;
                StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
                mirrorPresentation.dismiss();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            notifyStateChanged();
        }
    }

    static /* synthetic */ void stopInternal$default(StreamingMirrorPresenterImpl streamingMirrorPresenterImpl, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 4) != 0) {
            z3 = true;
        }
        streamingMirrorPresenterImpl.stopInternal(z, z2, z3);
    }

    private final void stopInternal(boolean stopService, boolean keepDisplayWatcher, boolean closeMainFloating) {
        Context context;
        WeakReference<MainDisplayFloatingHost> weakReference;
        MainDisplayFloatingHost mainDisplayFloatingHost;
        handoffSuspended = false;
        Runnable runnable = pendingActivityVerify;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        pendingActivityVerify = null;
        if (!keepDisplayWatcher) {
            unregisterDisplayWatcher();
        }
        WeakReference<StreamingMirrorActivity> weakReference2 = activeMirrorActivityRef;
        StreamingMirrorActivity streamingMirrorActivity = weakReference2 != null ? weakReference2.get() : null;
        activeMirrorActivityRef = null;
        if (streamingMirrorActivity != null && !streamingMirrorActivity.isFinishing() && !streamingMirrorActivity.isDestroyed()) {
            streamingMirrorActivity.closeFromPresenter();
        }
        MirrorPresentation mirrorPresentation = activePresentation;
        activePresentation = null;
        if (closeMainFloating || activeDisplayId > 0) {
            activeCameraId = null;
            activeDisplayId = -1;
        }
        activeOverlayBacked = false;
        activePresentationOwnerRef = null;
        if (mirrorPresentation != null) {
            try {
                Result.Companion companion = Result.Companion;
                StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
                mirrorPresentation.dismiss();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            DiagnosticLog.i(TAG, "Stopped streaming mirror");
        }
        if (closeMainFloating && (weakReference = mainFloatingHostRef) != null && (mainDisplayFloatingHost = weakReference.get()) != null) {
            mainDisplayFloatingHost.closeMainFloatingWindow(false);
        }
        if (stopService && (context = activeAppContext) != null) {
            StreamingMirrorService.INSTANCE.stop(context);
        }
        notifyStateChanged();
    }

    private final void registerDisplayWatcher(final Context app, DisplayManager dm) {
        unregisterDisplayWatcher();
        DisplayManager.DisplayListener displayListener2 = new DisplayManager.DisplayListener() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$registerDisplayWatcher$listener$1
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayAdded(int displayId) {
                StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = StreamingMirrorPresenterImpl.INSTANCE;
                StreamingMirrorPresenterImpl.cachedDisplays = null;
                StreamingMirrorPresenterImpl.INSTANCE.maybeRecoverDisplay(app, displayId);
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayRemoved(int displayId) {
                StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = StreamingMirrorPresenterImpl.INSTANCE;
                StreamingMirrorPresenterImpl.cachedDisplays = null;
                if (displayId == StreamingMirrorPresenterImpl.activeDisplayId) {
                    StreamingMirrorPresenterImpl.INSTANCE.stopPresentationOnly();
                }
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayChanged(int displayId) {
                StreamingMirrorActivity streamingMirrorActivity;
                StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = StreamingMirrorPresenterImpl.INSTANCE;
                StreamingMirrorPresenterImpl.cachedDisplays = null;
                if (displayId != StreamingMirrorPresenterImpl.activeDisplayId || StreamingMirrorPresenterImpl.handoffSuspended) {
                    return;
                }
                if (StreamingMirrorPresenterImpl.INSTANCE.isShowing()) {
                    WeakReference weakReference = StreamingMirrorPresenterImpl.activeMirrorActivityRef;
                    if (weakReference != null && (streamingMirrorActivity = (StreamingMirrorActivity) weakReference.get()) != null) {
                        streamingMirrorActivity.ensureCameraHealthyLive();
                    }
                    StreamingMirrorPresenterImpl.MirrorPresentation mirrorPresentation = StreamingMirrorPresenterImpl.activePresentation;
                    if (mirrorPresentation != null) {
                        mirrorPresentation.ensureCameraHealthy();
                        return;
                    }
                    return;
                }
                StreamingMirrorPresenterImpl.INSTANCE.maybeRecoverDisplay(app, displayId);
            }
        };
        displayListener = displayListener2;
        registeredDisplayManager = dm;
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            dm.registerDisplayListener(displayListener2, mainHandler);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void unregisterDisplayWatcher() {
        DisplayManager displayManager = registeredDisplayManager;
        DisplayManager.DisplayListener displayListener2 = displayListener;
        registeredDisplayManager = null;
        displayListener = null;
        if (displayManager == null || displayListener2 == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
            displayManager.unregisterDisplayListener(displayListener2);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void maybeRecoverDisplay(Context app, int displayId) {
        if (displayId > 0 && AirPlayPersistence.INSTANCE.loadStreamingMirrorEnabled(app) && !pausedByQuickToggle && displayId == AirPlayPersistence.INSTANCE.loadStreamingMirrorDisplayId(app) && !isShowing()) {
            String strLoadStreamingMirrorCameraId = AirPlayPersistence.INSTANCE.loadStreamingMirrorCameraId(app);
            if (!StringsKt.isBlank(strLoadStreamingMirrorCameraId) && hasCameraPermission(app)) {
                Activity activityPickLiveHostActivity$default = pickLiveHostActivity$default(this, null, 1, null);
                if (activityPickLiveHostActivity$default != null) {
                    start(activityPickLiveHostActivity$default, strLoadStreamingMirrorCameraId, displayId, activeCropScale, activeHorizontalFlip);
                    return;
                }
                if (Build.VERSION.SDK_INT < 26 || activityRejectedDisplays.contains(Integer.valueOf(displayId))) {
                    return;
                }
                try {
                    Result.Companion companion = Result.Companion;
                    StreamingMirrorPresenterImpl streamingMirrorPresenterImpl = this;
                    Intent intent = new Intent(app, (Class<?>) StreamingMirrorActivity.class);
                    intent.addFlags(268500992);
                    intent.putExtra(StreamingMirrorActivity.EXTRA_CAMERA_ID, strLoadStreamingMirrorCameraId);
                    intent.putExtra(StreamingMirrorActivity.EXTRA_DISPLAY_ID, displayId);
                    intent.putExtra(StreamingMirrorActivity.EXTRA_CROP_SCALE, activeCropScale);
                    intent.putExtra(StreamingMirrorActivity.EXTRA_HORIZONTAL_FLIP, activeHorizontalFlip);
                    ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                    activityOptionsMakeBasic.setLaunchDisplayId(displayId);
                    app.startActivity(intent, activityOptionsMakeBasic.toBundle());
                    Result.constructor-impl(Integer.valueOf(DiagnosticLog.i(TAG, "Recovered secondary-display mirror Activity after display #" + displayId + " wake")));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
        }
    }

    /* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
    @Metadata(d1 = {"\u0000¯\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001D\b\u0000\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010G\u001a\u00020\u0013J\u001e\u0010H\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\t2\u0006\u0010K\u001a\u00020\u000bJ\u0006\u0010L\u001a\u00020\u0013J\u0010\u0010M\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u000102J\u0010\u0010O\u001a\u00020\u000b2\b\u0010P\u001a\u0004\u0018\u000102J\u0016\u0010Q\u001a\u00020\u00132\u0006\u0010J\u001a\u00020\t2\u0006\u0010K\u001a\u00020\u000bJ&\u0010R\u001a\u00020\u00132\u0006\u0010J\u001a\u00020\t2\u0006\u0010K\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020\u000bJ\u0006\u0010U\u001a\u00020#J\b\u0010V\u001a\u00020\u0013H\u0002J\b\u0010W\u001a\u00020\u0013H\u0002J\b\u0010Y\u001a\u00020\u0013H\u0002J\u0010\u0010Z\u001a\u00020\u00132\u0006\u0010[\u001a\u000200H\u0002J\u0010\u0010\\\u001a\u00020\u00132\u0006\u0010[\u001a\u000200H\u0002J%\u0010]\u001a\u00020#2\u0006\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\u000f2\u0006\u0010a\u001a\u00020\u000fH\u0000¢\u0006\u0002\bbJ \u0010c\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010d2\u0006\u0010^\u001a\u00020_2\u0006\u0010e\u001a\u00020\u0007H\u0002J\u0018\u0010f\u001a\u00020\u00132\u0006\u0010`\u001a\u00020\u000f2\u0006\u0010a\u001a\u00020\u000fH\u0002J\u0012\u0010g\u001a\u00020\u00132\b\u0010h\u001a\u0004\u0018\u00010\u0007H\u0002J(\u0010i\u001a\u00020\u00132\u0006\u0010j\u001a\u00020\u00072\u0006\u0010k\u001a\u00020\u001f2\u0006\u0010`\u001a\u00020\u000f2\u0006\u0010a\u001a\u00020\u000fH\u0003J8\u0010l\u001a\u00020\u00132\u0006\u0010m\u001a\u0002062\u0006\u0010k\u001a\u00020\u001f2\u000e\u0010n\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010d2\u0006\u0010o\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u0007H\u0002J\b\u0010p\u001a\u00020\u0013H\u0002J\u0012\u0010q\u001a\u00020\u00132\n\b\u0002\u0010N\u001a\u0004\u0018\u000102R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00103\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u00104R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0004\n\u0002\u0010ER\u000e\u0010F\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006r"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$MirrorCameraController;", "", "appContext", "Landroid/content/Context;", "textureView", "Landroid/view/TextureView;", "initialCameraId", "", "initialCropScale", "", "initialHorizontalFlip", "", "config", "Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$MirrorRuntimeConfig;", "initialRotationDegrees", "", "initialFillMode", "onPreviewSizeChanged", "Lkotlin/Function2;", "", "onCameraStatusChanged", "Lkotlin/Function1;", "<init>", "(Landroid/content/Context;Landroid/view/TextureView;Ljava/lang/String;FZLcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$MirrorRuntimeConfig;IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "uiHandler", "Landroid/os/Handler;", "camHandler", "getCamHandler", "()Landroid/os/Handler;", "desiredCameraId", "activeSurfaceTexture", "Landroid/graphics/SurfaceTexture;", "activeViewW", "activeViewH", "previewSize", "Landroid/util/Size;", "cropScale", "horizontalFlip", "rotationDegrees", "fillMode", "closed", "suspendedForHandoff", "cameraSequence", "Ljava/util/concurrent/atomic/AtomicInteger;", "cameraGeneration", "getCameraGeneration", "()I", "lastFrameAtMs", "", "pendingFirstFrameCallback", "Ljava/lang/Runnable;", "streamingGeneration", "Ljava/lang/Integer;", "cameraDevice", "Landroid/hardware/camera2/CameraDevice;", "captureSession", "Landroid/hardware/camera2/CameraCaptureSession;", "previewSurface", "Landroid/view/Surface;", "opening", "openingStartedAtMs", "preemptReason", "Lcom/shilapi/xcertplay/MirrorPreemptReason;", "lastPreemptProbeAtMs", "reconnectDelayMs", "availabilityCallback", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "watchdogTick", "com/shilapi/xcertplay/StreamingMirrorPresenterImpl$MirrorCameraController$watchdogTick$1", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$MirrorCameraController$watchdogTick$1;", "reopenRunnable", "attach", "switchCamera", "newCameraId", "newCropScale", "newHorizontalFlip", "ensureCameraHealthy", "pauseCameraForHandoff", "onReleased", "resumeCameraAfterHandoff", "onFirstFrameReady", "updateTransform", "updatePresentation", "newRotationDegrees", "newFillMode", "currentPreviewSize", "registerAvailabilityCallbackLocked", "unregisterAvailabilityCallbackLocked", "pendingRecovery", "cancelRecovery", "scheduleRecovery", "delayMs", "scheduleReopenOnCamThread", "choosePreviewSize", "cm", "Landroid/hardware/camera2/CameraManager;", "viewW", "viewH", "choosePreviewSize$ext_streaming_mirror", "chooseFpsRangeLocked", "Landroid/util/Range;", "targetCamId", "applyTransform", "notifyCameraStatus", "message", "openCameraLocked", "requestedCamId", "surfaceTexture", "startPreviewLocked", "camera", "fpsRange", "openGen", "closeCameraLocked", "release", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MirrorCameraController {
        private volatile SurfaceTexture activeSurfaceTexture;
        private volatile int activeViewH;
        private volatile int activeViewW;
        private final Context appContext;
        private CameraManager.AvailabilityCallback availabilityCallback;
        private CameraDevice cameraDevice;
        private final AtomicInteger cameraSequence;
        private CameraCaptureSession captureSession;
        private volatile boolean closed;
        private final StreamingMirrorPluginManager.MirrorRuntimeConfig config;
        private volatile float cropScale;
        private volatile String desiredCameraId;
        private volatile boolean fillMode;
        private volatile boolean horizontalFlip;
        private volatile long lastFrameAtMs;
        private long lastPreemptProbeAtMs;
        private final Function1<String, Unit> onCameraStatusChanged;
        private final Function2<Integer, Integer, Unit> onPreviewSizeChanged;
        private boolean opening;
        private long openingStartedAtMs;
        private volatile Runnable pendingFirstFrameCallback;
        private Runnable pendingRecovery;
        private MirrorPreemptReason preemptReason;
        private volatile Size previewSize;
        private Surface previewSurface;
        private long reconnectDelayMs;
        private final Runnable reopenRunnable;
        private volatile int rotationDegrees;
        private volatile Integer streamingGeneration;
        private volatile boolean suspendedForHandoff;
        private final TextureView textureView;
        private final Handler uiHandler;
        private final StreamingMirrorPresenterImpl$MirrorCameraController$watchdogTick$1 watchdogTick;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v10, types: [com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$watchdogTick$1] */
        public MirrorCameraController(Context context, TextureView textureView, String str, float f, boolean z, StreamingMirrorPluginManager.MirrorRuntimeConfig mirrorRuntimeConfig, int i, boolean z2, Function2<? super Integer, ? super Integer, Unit> function2, Function1<? super String, Unit> function1) {
            Intrinsics.checkNotNullParameter(context, "appContext");
            Intrinsics.checkNotNullParameter(textureView, "textureView");
            Intrinsics.checkNotNullParameter(str, "initialCameraId");
            Intrinsics.checkNotNullParameter(mirrorRuntimeConfig, "config");
            this.appContext = context;
            this.textureView = textureView;
            this.config = mirrorRuntimeConfig;
            this.onPreviewSizeChanged = function2;
            this.onCameraStatusChanged = function1;
            this.uiHandler = new Handler(Looper.getMainLooper());
            this.desiredCameraId = str;
            this.activeViewW = 1;
            this.activeViewH = 1;
            this.previewSize = new Size(mirrorRuntimeConfig.getPreferredWidth(), mirrorRuntimeConfig.getPreferredHeight());
            this.cropScale = RangesKt.coerceIn(f, 1.0f, 1.6f);
            this.horizontalFlip = z;
            this.rotationDegrees = StreamingMirrorPresenterImplKt.normalizeMirrorRotationDegrees(i);
            this.fillMode = z2;
            this.cameraSequence = new AtomicInteger();
            this.preemptReason = MirrorPreemptReason.NONE;
            this.reconnectDelayMs = 1500L;
            this.watchdogTick = new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$watchdogTick$1
                @Override // java.lang.Runnable
                public void run() {
                    String str2;
                    if (this.this$0.closed || this.this$0.suspendedForHandoff) {
                        return;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    boolean z3 = true;
                    if (this.this$0.activeSurfaceTexture == null) {
                        z3 = false;
                    }
                    long j = (!this.this$0.opening || this.this$0.openingStartedAtMs <= 0) ? 0L : jElapsedRealtime - this.this$0.openingStartedAtMs;
                    if (StreamingMirrorPresenterImplKt.shouldMirrorWatchdogReopen(z3, this.this$0.opening, j, 6000L, this.this$0.cameraDevice != null, this.this$0.preemptReason, this.this$0.lastFrameAtMs, jElapsedRealtime, this.this$0.config.getFrameStallThresholdMs(), this.this$0.lastPreemptProbeAtMs, 4500L)) {
                        if (this.this$0.opening) {
                            str2 = "open-timeout(" + j + "ms)";
                        } else if (this.this$0.preemptReason != MirrorPreemptReason.NONE) {
                            str2 = "preempt-probe(" + this.this$0.preemptReason + ")";
                        } else if (this.this$0.cameraDevice == null) {
                            str2 = "no-device";
                        } else {
                            str2 = "frame-stall(" + (jElapsedRealtime - this.this$0.lastFrameAtMs) + "ms)";
                        }
                        StreamingMirrorPresenterImpl.INSTANCE.diagLog("Mirror camera " + this.this$0.desiredCameraId + " watchdog recovery: " + str2);
                        if (this.this$0.preemptReason != MirrorPreemptReason.NONE) {
                            this.this$0.lastPreemptProbeAtMs = jElapsedRealtime;
                        }
                        this.this$0.cameraSequence.incrementAndGet();
                        this.this$0.scheduleReopenOnCamThread(0L);
                    }
                    this.this$0.getCamHandler().postDelayed(this, this.this$0.config.getWatchdogIntervalMs());
                }
            };
            this.reopenRunnable = new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl.MirrorCameraController.reopenRunnable$lambda$0(this.f$0);
                }
            };
        }

        public /* synthetic */ MirrorCameraController(Context context, TextureView textureView, String str, float f, boolean z, StreamingMirrorPluginManager.MirrorRuntimeConfig mirrorRuntimeConfig, int i, boolean z2, Function2 function2, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, textureView, str, f, z, mirrorRuntimeConfig, (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? false : z2, (i2 & 256) != 0 ? null : function2, (i2 & 512) != 0 ? null : function1);
        }

        public static final /* synthetic */ void access$closeCameraLocked(MirrorCameraController mirrorCameraController) {
            mirrorCameraController.closeCameraLocked();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Handler getCamHandler() {
            return StreamingMirrorPresenterImpl.INSTANCE.getSharedCameraHandler();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getCameraGeneration() {
            return this.cameraSequence.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void reopenRunnable$lambda$0(MirrorCameraController mirrorCameraController) {
            SurfaceTexture surfaceTexture;
            if (mirrorCameraController.closed || mirrorCameraController.suspendedForHandoff || (surfaceTexture = mirrorCameraController.activeSurfaceTexture) == null) {
                return;
            }
            String str = mirrorCameraController.desiredCameraId;
            if (StringsKt.isBlank(str)) {
                mirrorCameraController.closeCameraLocked();
            } else {
                mirrorCameraController.closeCameraLocked();
                mirrorCameraController.openCameraLocked(str, surfaceTexture, RangesKt.coerceAtLeast(mirrorCameraController.activeViewW, 1), RangesKt.coerceAtLeast(mirrorCameraController.activeViewH, 1));
            }
        }

        public final void attach() {
            getCamHandler().post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl.MirrorCameraController.attach$lambda$1(this.f$0);
                }
            });
            this.textureView.setSurfaceTextureListener(new StreamingMirrorPresenterImpl$MirrorCameraController$attach$2(this));
            if (!this.textureView.isAvailable() || this.textureView.getSurfaceTexture() == null) {
                return;
            }
            this.activeSurfaceTexture = this.textureView.getSurfaceTexture();
            this.activeViewW = RangesKt.coerceAtLeast(this.textureView.getWidth(), 1);
            this.activeViewH = RangesKt.coerceAtLeast(this.textureView.getHeight(), 1);
            this.lastFrameAtMs = SystemClock.elapsedRealtime();
            if (this.closed || this.suspendedForHandoff) {
                return;
            }
            this.cameraSequence.incrementAndGet();
            scheduleReopenOnCamThread(0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void attach$lambda$1(MirrorCameraController mirrorCameraController) {
            if (mirrorCameraController.closed) {
                return;
            }
            mirrorCameraController.registerAvailabilityCallbackLocked();
            mirrorCameraController.getCamHandler().removeCallbacks(mirrorCameraController.watchdogTick);
            mirrorCameraController.getCamHandler().postDelayed(mirrorCameraController.watchdogTick, mirrorCameraController.config.getWatchdogIntervalMs());
        }

        public final void switchCamera(String newCameraId, float newCropScale, boolean newHorizontalFlip) {
            Intrinsics.checkNotNullParameter(newCameraId, "newCameraId");
            if (this.closed) {
                return;
            }
            this.desiredCameraId = newCameraId;
            this.cropScale = RangesKt.coerceIn(newCropScale, 1.0f, 1.6f);
            this.horizontalFlip = newHorizontalFlip;
            this.cameraSequence.incrementAndGet();
            getCamHandler().post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl.MirrorCameraController.switchCamera$lambda$2(this.f$0);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void switchCamera$lambda$2(MirrorCameraController mirrorCameraController) {
            if (mirrorCameraController.closed) {
                return;
            }
            mirrorCameraController.preemptReason = MirrorPreemptReason.NONE;
            mirrorCameraController.reconnectDelayMs = 1500L;
            if (mirrorCameraController.suspendedForHandoff) {
                return;
            }
            mirrorCameraController.scheduleReopenOnCamThread(0L);
        }

        public final void ensureCameraHealthy() {
            if (this.closed || this.suspendedForHandoff) {
                return;
            }
            SurfaceTexture surfaceTexture = this.textureView.getSurfaceTexture();
            if (this.textureView.isAvailable() && surfaceTexture != null) {
                this.activeSurfaceTexture = surfaceTexture;
                this.activeViewW = RangesKt.coerceAtLeast(this.textureView.getWidth(), 1);
                this.activeViewH = RangesKt.coerceAtLeast(this.textureView.getHeight(), 1);
            }
            getCamHandler().post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl.MirrorCameraController.ensureCameraHealthy$lambda$3(this.f$0);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void ensureCameraHealthy$lambda$3(MirrorCameraController mirrorCameraController) {
            if (mirrorCameraController.closed || mirrorCameraController.suspendedForHandoff || mirrorCameraController.activeSurfaceTexture == null) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = mirrorCameraController.opening;
            if (z) {
                long j = mirrorCameraController.openingStartedAtMs;
                if (j > 0 && jElapsedRealtime - j >= StreamingMirrorPresenterImpl.CAMERA_OPEN_TIMEOUT_MS) {
                    mirrorCameraController.preemptReason = MirrorPreemptReason.NONE;
                    mirrorCameraController.cameraSequence.incrementAndGet();
                    mirrorCameraController.scheduleReopenOnCamThread(0L);
                    return;
                }
            }
            if (mirrorCameraController.cameraDevice != null || z) {
                return;
            }
            mirrorCameraController.scheduleRecovery(200L);
        }

        public final void pauseCameraForHandoff(final Runnable onReleased) {
            if (this.closed) {
                if (onReleased != null) {
                    this.uiHandler.post(onReleased);
                }
            } else {
                this.suspendedForHandoff = true;
                this.pendingFirstFrameCallback = null;
                this.cameraSequence.incrementAndGet();
                getCamHandler().removeCallbacks(this.watchdogTick);
                getCamHandler().removeCallbacks(this.reopenRunnable);
                getCamHandler().post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        StreamingMirrorPresenterImpl.MirrorCameraController.pauseCameraForHandoff$lambda$5(this.f$0, onReleased);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void pauseCameraForHandoff$lambda$5(MirrorCameraController mirrorCameraController, Runnable runnable) {
            mirrorCameraController.unregisterAvailabilityCallbackLocked();
            mirrorCameraController.closeCameraLocked();
            mirrorCameraController.preemptReason = MirrorPreemptReason.NONE;
            if (runnable != null) {
                mirrorCameraController.uiHandler.post(runnable);
            }
        }

        public final boolean resumeCameraAfterHandoff(Runnable onFirstFrameReady) {
            if (this.closed) {
                return false;
            }
            this.suspendedForHandoff = false;
            this.pendingFirstFrameCallback = onFirstFrameReady;
            this.cameraSequence.incrementAndGet();
            SurfaceTexture surfaceTexture = this.textureView.getSurfaceTexture();
            if (this.textureView.isAvailable() && surfaceTexture != null) {
                this.activeSurfaceTexture = surfaceTexture;
                this.activeViewW = RangesKt.coerceAtLeast(this.textureView.getWidth(), 1);
                this.activeViewH = RangesKt.coerceAtLeast(this.textureView.getHeight(), 1);
                this.lastFrameAtMs = SystemClock.elapsedRealtime();
                getCamHandler().post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        StreamingMirrorPresenterImpl.MirrorCameraController.resumeCameraAfterHandoff$lambda$6(this.f$0);
                    }
                });
                return true;
            }
            getCamHandler().post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl.MirrorCameraController.resumeCameraAfterHandoff$lambda$7(this.f$0);
                }
            });
            this.pendingFirstFrameCallback = null;
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void resumeCameraAfterHandoff$lambda$6(MirrorCameraController mirrorCameraController) {
            if (mirrorCameraController.closed || mirrorCameraController.suspendedForHandoff) {
                return;
            }
            mirrorCameraController.preemptReason = MirrorPreemptReason.NONE;
            mirrorCameraController.reconnectDelayMs = 1500L;
            mirrorCameraController.registerAvailabilityCallbackLocked();
            mirrorCameraController.getCamHandler().removeCallbacks(mirrorCameraController.watchdogTick);
            mirrorCameraController.getCamHandler().postDelayed(mirrorCameraController.watchdogTick, mirrorCameraController.config.getWatchdogIntervalMs());
            mirrorCameraController.scheduleReopenOnCamThread(0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void resumeCameraAfterHandoff$lambda$7(MirrorCameraController mirrorCameraController) {
            if (mirrorCameraController.closed || mirrorCameraController.suspendedForHandoff) {
                return;
            }
            mirrorCameraController.preemptReason = MirrorPreemptReason.NONE;
            mirrorCameraController.registerAvailabilityCallbackLocked();
            mirrorCameraController.getCamHandler().removeCallbacks(mirrorCameraController.watchdogTick);
            mirrorCameraController.getCamHandler().postDelayed(mirrorCameraController.watchdogTick, mirrorCameraController.config.getWatchdogIntervalMs());
        }

        public final void updateTransform(float newCropScale, boolean newHorizontalFlip) {
            updatePresentation(newCropScale, newHorizontalFlip, this.rotationDegrees, this.fillMode);
        }

        public final void updatePresentation(float newCropScale, boolean newHorizontalFlip, int newRotationDegrees, boolean newFillMode) {
            this.cropScale = RangesKt.coerceIn(newCropScale, 1.0f, 1.6f);
            this.horizontalFlip = newHorizontalFlip;
            this.rotationDegrees = StreamingMirrorPresenterImplKt.normalizeMirrorRotationDegrees(newRotationDegrees);
            this.fillMode = newFillMode;
            this.uiHandler.post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl.MirrorCameraController.updatePresentation$lambda$8(this.f$0);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void updatePresentation$lambda$8(MirrorCameraController mirrorCameraController) {
            if (mirrorCameraController.closed || mirrorCameraController.textureView.getWidth() <= 0 || mirrorCameraController.textureView.getHeight() <= 0) {
                return;
            }
            mirrorCameraController.applyTransform(mirrorCameraController.textureView.getWidth(), mirrorCameraController.textureView.getHeight());
        }

        /* JADX INFO: renamed from: currentPreviewSize, reason: from getter */
        public final Size getPreviewSize() {
            return this.previewSize;
        }

        private final void registerAvailabilityCallbackLocked() {
            if (this.availabilityCallback != null) {
                return;
            }
            Object systemService = this.appContext.getSystemService("camera");
            CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
            if (cameraManager == null) {
                return;
            }
            CameraManager.AvailabilityCallback availabilityCallback = new CameraManager.AvailabilityCallback() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$registerAvailabilityCallbackLocked$cb$1
                @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
                public void onCameraUnavailable(String id) {
                    Intrinsics.checkNotNullParameter(id, "id");
                }

                @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
                public void onCameraAvailable(String id) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    if (this.this$0.availabilityCallback != this || this.this$0.closed || this.this$0.suspendedForHandoff) {
                        return;
                    }
                    if (StreamingMirrorPresenterImplKt.shouldMirrorRetryOnCameraAvailable(id, this.this$0.desiredCameraId, this.this$0.preemptReason, this.this$0.cameraDevice != null, this.this$0.opening)) {
                        MirrorPreemptReason mirrorPreemptReason = this.this$0.preemptReason;
                        this.this$0.preemptReason = MirrorPreemptReason.NONE;
                        StreamingMirrorPresenterImpl.INSTANCE.diagLog("Camera #" + id + " available (target=#" + this.this$0.desiredCameraId + " prev=" + mirrorPreemptReason + "); resuming mirror");
                        this.this$0.scheduleRecovery(260L);
                    }
                }
            };
            this.availabilityCallback = availabilityCallback;
            try {
                Result.Companion companion = Result.Companion;
                MirrorCameraController mirrorCameraController = this;
                cameraManager.registerAvailabilityCallback(availabilityCallback, getCamHandler());
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        private final void unregisterAvailabilityCallbackLocked() {
            CameraManager.AvailabilityCallback availabilityCallback = this.availabilityCallback;
            if (availabilityCallback == null) {
                return;
            }
            this.availabilityCallback = null;
            Object systemService = this.appContext.getSystemService("camera");
            CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
            if (cameraManager == null) {
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                MirrorCameraController mirrorCameraController = this;
                cameraManager.unregisterAvailabilityCallback(availabilityCallback);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void cancelRecovery() {
            Runnable runnable = this.pendingRecovery;
            if (runnable != null) {
                getCamHandler().removeCallbacks(runnable);
            }
            this.pendingRecovery = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void scheduleRecovery(long delayMs) {
            if (this.closed || this.suspendedForHandoff || this.pendingRecovery != null || this.opening || this.cameraDevice != null) {
                return;
            }
            final int cameraGeneration = getCameraGeneration();
            final String str = this.desiredCameraId;
            Runnable runnable = new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl.MirrorCameraController.scheduleRecovery$lambda$12(this.f$0, cameraGeneration, str);
                }
            };
            this.pendingRecovery = runnable;
            getCamHandler().postDelayed(runnable, delayMs);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void scheduleRecovery$lambda$12(MirrorCameraController mirrorCameraController, int i, String str) {
            SurfaceTexture surfaceTexture;
            mirrorCameraController.pendingRecovery = null;
            if (mirrorCameraController.closed || mirrorCameraController.suspendedForHandoff || i != mirrorCameraController.getCameraGeneration() || !Intrinsics.areEqual(str, mirrorCameraController.desiredCameraId) || StringsKt.isBlank(str) || mirrorCameraController.opening || mirrorCameraController.cameraDevice != null || (surfaceTexture = mirrorCameraController.activeSurfaceTexture) == null) {
                return;
            }
            mirrorCameraController.openCameraLocked(str, surfaceTexture, RangesKt.coerceAtLeast(mirrorCameraController.activeViewW, 1), RangesKt.coerceAtLeast(mirrorCameraController.activeViewH, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void scheduleReopenOnCamThread(long delayMs) {
            if (this.closed || this.suspendedForHandoff) {
                return;
            }
            getCamHandler().removeCallbacks(this.reopenRunnable);
            getCamHandler().postDelayed(this.reopenRunnable, delayMs);
        }

        public final Size choosePreviewSize$ext_streaming_mirror(CameraManager cm, int viewW, int viewH) {
            Object obj;
            Intrinsics.checkNotNullParameter(cm, "cm");
            int preferredWidth = this.config.getPreferredWidth();
            int preferredHeight = this.config.getPreferredHeight();
            String str = this.desiredCameraId;
            try {
                Result.Companion companion = Result.Companion;
                MirrorCameraController mirrorCameraController = this;
                List<Size> list = (List) StreamingMirrorPresenterImpl.cachedOutputSizes.get(str);
                if (list == null) {
                    StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cm.getCameraCharacteristics(str).get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                    Size[] outputSizes = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : null;
                    if (outputSizes == null) {
                        outputSizes = new Size[0];
                    }
                    list = ArraysKt.toList(outputSizes);
                    if (!list.isEmpty()) {
                        StreamingMirrorPresenterImpl.cachedOutputSizes.put(str, list);
                    }
                }
                obj = Result.constructor-impl(StreamingMirrorPresenterImpl.INSTANCE.selectBestPreviewSize$ext_streaming_mirror(list, preferredWidth, preferredHeight, viewW, viewH));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Size size = new Size(preferredWidth, preferredHeight);
            if (Result.isFailure-impl(obj)) {
                obj = size;
            }
            return (Size) obj;
        }

        private final Range<Integer> chooseFpsRangeLocked(CameraManager cm, String targetCamId) {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                MirrorCameraController mirrorCameraController = this;
                ArrayList arrayList = (List) StreamingMirrorPresenterImpl.cachedFpsRanges.get(targetCamId);
                if (arrayList == null) {
                    Range[] rangeArr = (Range[]) cm.getCameraCharacteristics(targetCamId).get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                    if (rangeArr == null) {
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList(rangeArr.length);
                    for (Range range : rangeArr) {
                        arrayList2.add(TuplesKt.to(range.getLower(), range.getUpper()));
                    }
                    arrayList = arrayList2;
                    if (!arrayList.isEmpty()) {
                        StreamingMirrorPresenterImpl.cachedFpsRanges.put(targetCamId, arrayList);
                    }
                }
                Pair<Integer, Integer> pairSelectBestMirrorFpsRange = StreamingMirrorPresenterImplKt.selectBestMirrorFpsRange(arrayList, this.config.getMaxFps());
                if (pairSelectBestMirrorFpsRange == null) {
                    return null;
                }
                obj = Result.constructor-impl(new Range((Comparable) pairSelectBestMirrorFpsRange.getFirst(), (Comparable) pairSelectBestMirrorFpsRange.getSecond()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            return (Range) (Result.isFailure-impl(obj) ? null : obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void applyTransform(int viewW, int viewH) {
            if (viewW <= 0 || viewH <= 0) {
                return;
            }
            MirrorTextureTransformSpec mirrorTextureTransformSpecComputeMirrorTextureTransformSpec = StreamingMirrorPresenterImplKt.computeMirrorTextureTransformSpec(viewW, viewH, this.previewSize.getWidth(), this.previewSize.getHeight(), this.rotationDegrees, this.fillMode, this.cropScale, this.horizontalFlip);
            float f = viewW / 2.0f;
            float f2 = viewH / 2.0f;
            Matrix matrix = new Matrix();
            if (mirrorTextureTransformSpecComputeMirrorTextureTransformSpec.getRotationDegrees() != 0) {
                matrix.setRotate(mirrorTextureTransformSpecComputeMirrorTextureTransformSpec.getRotationDegrees(), f, f2);
            }
            matrix.postScale(mirrorTextureTransformSpecComputeMirrorTextureTransformSpec.getPostScaleX(), mirrorTextureTransformSpecComputeMirrorTextureTransformSpec.getPostScaleY(), f, f2);
            this.textureView.setTransform(matrix);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void notifyCameraStatus(final String message) {
            final Function1<String, Unit> function1 = this.onCameraStatusChanged;
            if (function1 == null) {
                return;
            }
            this.uiHandler.post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl.MirrorCameraController.notifyCameraStatus$lambda$18(this.f$0, function1, message);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void notifyCameraStatus$lambda$18(MirrorCameraController mirrorCameraController, Function1 function1, String str) {
            if (mirrorCameraController.closed) {
                return;
            }
            function1.invoke(str);
        }

        private final void openCameraLocked(String requestedCamId, final SurfaceTexture surfaceTexture, int viewW, int viewH) {
            final MirrorCameraController mirrorCameraController;
            final String str;
            Throwable th;
            if (!this.closed && !this.suspendedForHandoff && !this.opening && !StringsKt.isBlank(requestedCamId) && StreamingMirrorPresenterImpl.INSTANCE.hasCameraPermission(this.appContext)) {
                Object systemService = this.appContext.getSystemService("camera");
                CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
                if (cameraManager != null) {
                    cancelRecovery();
                    this.opening = true;
                    this.openingStartedAtMs = SystemClock.elapsedRealtime();
                    final int iIncrementAndGet = this.cameraSequence.incrementAndGet();
                    notifyCameraStatus(MirrorLanguageKt.fpFlipChinese(this.appContext) ? "正在连接摄像头..." : "Connecting to camera…");
                    try {
                        this.previewSize = choosePreviewSize$ext_streaming_mirror(cameraManager, viewW, viewH);
                        final int width = this.previewSize.getWidth();
                        final int height = this.previewSize.getHeight();
                        final Function2<Integer, Integer, Unit> function2 = this.onPreviewSizeChanged;
                        if (function2 != null) {
                            try {
                                this.uiHandler.post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        StreamingMirrorPresenterImpl.MirrorCameraController.openCameraLocked$lambda$20$lambda$19(this.f$0, function2, width, height);
                                    }
                                });
                            } catch (Throwable th2) {
                                th = th2;
                                mirrorCameraController = this;
                                str = requestedCamId;
                                mirrorCameraController.opening = false;
                                mirrorCameraController.openingStartedAtMs = 0L;
                                StreamingMirrorPresenterImpl.INSTANCE.diagLog("Mirror openCamera(#" + str + ") failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                                closeCameraLocked();
                                if (mirrorCameraController.closed) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                        final Range<Integer> rangeChooseFpsRangeLocked = chooseFpsRangeLocked(cameraManager, requestedCamId);
                        surfaceTexture.setDefaultBufferSize(width, height);
                        this.uiHandler.post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                StreamingMirrorPresenterImpl.MirrorCameraController.openCameraLocked$lambda$21(this.f$0);
                            }
                        });
                        mirrorCameraController = this;
                        str = requestedCamId;
                        try {
                            cameraManager.openCamera(str, new CameraDevice.StateCallback() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$openCameraLocked$3
                                @Override // android.hardware.camera2.CameraDevice.StateCallback
                                public void onOpened(CameraDevice camera) {
                                    Intrinsics.checkNotNullParameter(camera, "camera");
                                    if (!this.this$0.closed && !this.this$0.suspendedForHandoff && iIncrementAndGet == this.this$0.getCameraGeneration() && Intrinsics.areEqual(str, this.this$0.desiredCameraId)) {
                                        this.this$0.opening = false;
                                        this.this$0.openingStartedAtMs = 0L;
                                        if (this.this$0.cameraDevice != null && this.this$0.cameraDevice != camera) {
                                            this.this$0.closeCameraLocked();
                                        }
                                        this.this$0.cancelRecovery();
                                        this.this$0.cameraDevice = camera;
                                        this.this$0.preemptReason = MirrorPreemptReason.NONE;
                                        this.this$0.reconnectDelayMs = 1500L;
                                        this.this$0.lastFrameAtMs = SystemClock.elapsedRealtime();
                                        this.this$0.startPreviewLocked(camera, surfaceTexture, rangeChooseFpsRangeLocked, iIncrementAndGet, str);
                                        return;
                                    }
                                    try {
                                        Result.Companion companion = Result.Companion;
                                        StreamingMirrorPresenterImpl$MirrorCameraController$openCameraLocked$3 streamingMirrorPresenterImpl$MirrorCameraController$openCameraLocked$3 = this;
                                        camera.close();
                                        Result.constructor-impl(Unit.INSTANCE);
                                    } catch (Throwable th3) {
                                        Result.Companion companion2 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th3));
                                    }
                                    if (iIncrementAndGet == this.this$0.getCameraGeneration()) {
                                        this.this$0.opening = false;
                                        this.this$0.openingStartedAtMs = 0L;
                                    }
                                }

                                @Override // android.hardware.camera2.CameraDevice.StateCallback
                                public void onDisconnected(CameraDevice camera) {
                                    Intrinsics.checkNotNullParameter(camera, "camera");
                                    if (camera != this.this$0.cameraDevice) {
                                        try {
                                            Result.Companion companion = Result.Companion;
                                            StreamingMirrorPresenterImpl$MirrorCameraController$openCameraLocked$3 streamingMirrorPresenterImpl$MirrorCameraController$openCameraLocked$3 = this;
                                            camera.close();
                                            Result.constructor-impl(Unit.INSTANCE);
                                        } catch (Throwable th3) {
                                            Result.Companion companion2 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th3));
                                        }
                                    }
                                    if (iIncrementAndGet != this.this$0.getCameraGeneration()) {
                                        return;
                                    }
                                    this.this$0.opening = false;
                                    this.this$0.openingStartedAtMs = 0L;
                                    this.this$0.preemptReason = MirrorPreemptReason.SINGLE_CAMERA_IN_USE;
                                    this.this$0.lastPreemptProbeAtMs = SystemClock.elapsedRealtime();
                                    StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController2 = this.this$0;
                                    mirrorCameraController2.notifyCameraStatus(MirrorLanguageKt.fpFlipChinese(mirrorCameraController2.appContext) ? "摄像头暂时被系统占用，释放后自动恢复" : "Camera in use. The feed will resume automatically.");
                                    StreamingMirrorPresenterImpl.INSTANCE.diagLog("Mirror camera #" + str + " disconnected/preempted");
                                    this.this$0.closeCameraLocked();
                                }

                                @Override // android.hardware.camera2.CameraDevice.StateCallback
                                public void onError(CameraDevice camera, int error) {
                                    Intrinsics.checkNotNullParameter(camera, "camera");
                                    if (camera != this.this$0.cameraDevice) {
                                        try {
                                            Result.Companion companion = Result.Companion;
                                            StreamingMirrorPresenterImpl$MirrorCameraController$openCameraLocked$3 streamingMirrorPresenterImpl$MirrorCameraController$openCameraLocked$3 = this;
                                            camera.close();
                                            Result.constructor-impl(Unit.INSTANCE);
                                        } catch (Throwable th3) {
                                            Result.Companion companion2 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th3));
                                        }
                                    }
                                    if (iIncrementAndGet != this.this$0.getCameraGeneration()) {
                                        return;
                                    }
                                    this.this$0.opening = false;
                                    this.this$0.openingStartedAtMs = 0L;
                                    StreamingMirrorPresenterImpl.INSTANCE.diagLog("Mirror camera #" + str + " error=" + error);
                                    this.this$0.closeCameraLocked();
                                    if (this.this$0.closed || this.this$0.suspendedForHandoff || !Intrinsics.areEqual(str, this.this$0.desiredCameraId)) {
                                        return;
                                    }
                                    if (error == 1) {
                                        this.this$0.preemptReason = MirrorPreemptReason.SINGLE_CAMERA_IN_USE;
                                        this.this$0.lastPreemptProbeAtMs = SystemClock.elapsedRealtime();
                                        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController2 = this.this$0;
                                        mirrorCameraController2.notifyCameraStatus(MirrorLanguageKt.fpFlipChinese(mirrorCameraController2.appContext) ? "摄像头暂时被系统占用，释放后自动恢复" : "Camera in use. The feed will resume automatically.");
                                        return;
                                    }
                                    if (error != 2) {
                                        this.this$0.preemptReason = MirrorPreemptReason.NONE;
                                        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController3 = this.this$0;
                                        mirrorCameraController3.notifyCameraStatus(MirrorLanguageKt.fpFlipChinese(mirrorCameraController3.appContext) ? "摄像头重连中..." : "Reconnecting to camera…");
                                        long j = this.this$0.reconnectDelayMs;
                                        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController4 = this.this$0;
                                        mirrorCameraController4.reconnectDelayMs = RangesKt.coerceAtMost(mirrorCameraController4.reconnectDelayMs * 2, 8000L);
                                        this.this$0.scheduleRecovery(j);
                                        return;
                                    }
                                    this.this$0.preemptReason = MirrorPreemptReason.MAX_CAMERAS_IN_USE;
                                    this.this$0.lastPreemptProbeAtMs = SystemClock.elapsedRealtime();
                                    StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController5 = this.this$0;
                                    mirrorCameraController5.notifyCameraStatus(MirrorLanguageKt.fpFlipChinese(mirrorCameraController5.appContext) ? "摄像头暂时被系统占用，释放后自动恢复" : "Camera in use. The feed will resume automatically.");
                                }
                            }, getCamHandler());
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            mirrorCameraController.opening = false;
                            mirrorCameraController.openingStartedAtMs = 0L;
                            StreamingMirrorPresenterImpl.INSTANCE.diagLog("Mirror openCamera(#" + str + ") failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                            closeCameraLocked();
                            if (mirrorCameraController.closed || mirrorCameraController.suspendedForHandoff || !Intrinsics.areEqual(str, mirrorCameraController.desiredCameraId)) {
                                return;
                            }
                            long j = mirrorCameraController.reconnectDelayMs;
                            mirrorCameraController.reconnectDelayMs = RangesKt.coerceAtMost(2 * j, 8000L);
                            scheduleRecovery(j);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        mirrorCameraController = this;
                        str = requestedCamId;
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void openCameraLocked$lambda$20$lambda$19(MirrorCameraController mirrorCameraController, Function2 function2, int i, int i2) {
            if (mirrorCameraController.closed) {
                return;
            }
            function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void openCameraLocked$lambda$21(MirrorCameraController mirrorCameraController) {
            if (mirrorCameraController.closed || mirrorCameraController.textureView.getWidth() <= 0 || mirrorCameraController.textureView.getHeight() <= 0) {
                return;
            }
            mirrorCameraController.applyTransform(mirrorCameraController.textureView.getWidth(), mirrorCameraController.textureView.getHeight());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void startPreviewLocked(final CameraDevice camera, final SurfaceTexture surfaceTexture, final Range<Integer> fpsRange, final int openGen, String requestedCamId) {
            final MirrorCameraController mirrorCameraController;
            final String str;
            Throwable th;
            Object obj;
            try {
                Surface surface = this.previewSurface;
                try {
                    if (surface != null) {
                        try {
                            Result.Companion companion = Result.Companion;
                            MirrorCameraController mirrorCameraController2 = this;
                            surface.release();
                            obj = Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        Result.box-impl(obj);
                    }
                    Surface surface2 = new Surface(surfaceTexture);
                    this.previewSurface = surface2;
                    final CaptureRequest.Builder builderCreateCaptureRequest = camera.createCaptureRequest(1);
                    builderCreateCaptureRequest.addTarget(surface2);
                    builderCreateCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
                    if (fpsRange != null) {
                        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, fpsRange);
                    }
                    Intrinsics.checkNotNullExpressionValue(builderCreateCaptureRequest, "apply(...)");
                    mirrorCameraController = this;
                    str = requestedCamId;
                    try {
                        camera.createCaptureSession(CollectionsKt.listOf(surface2), new CameraCaptureSession.StateCallback() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$startPreviewLocked$2
                            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                            public void onConfigured(CameraCaptureSession session) {
                                Intrinsics.checkNotNullParameter(session, "session");
                                if (!this.this$0.closed && !this.this$0.suspendedForHandoff && this.this$0.cameraDevice == camera && openGen == this.this$0.getCameraGeneration() && Intrinsics.areEqual(str, this.this$0.desiredCameraId) && surfaceTexture == this.this$0.activeSurfaceTexture) {
                                    this.this$0.cancelRecovery();
                                    this.this$0.captureSession = session;
                                    this.this$0.lastFrameAtMs = SystemClock.elapsedRealtime();
                                    this.this$0.reconnectDelayMs = 1500L;
                                    this.this$0.notifyCameraStatus(null);
                                    try {
                                        session.setRepeatingRequest(builderCreateCaptureRequest.build(), null, this.this$0.getCamHandler());
                                        this.this$0.streamingGeneration = Integer.valueOf(openGen);
                                        StreamingMirrorPresenterImpl.INSTANCE.diagLog("Mirror camera #" + str + " streaming " + this.this$0.previewSize.getWidth() + "x" + this.this$0.previewSize.getHeight() + " fps=" + fpsRange);
                                        return;
                                    } catch (Throwable th3) {
                                        StreamingMirrorPresenterImpl.INSTANCE.diagLog("Mirror setRepeatingRequest(#" + str + ") failed: " + th3.getClass().getSimpleName() + ": " + th3.getMessage());
                                        this.this$0.closeCameraLocked();
                                        if (this.this$0.closed || this.this$0.suspendedForHandoff || !Intrinsics.areEqual(str, this.this$0.desiredCameraId)) {
                                            return;
                                        }
                                        this.this$0.scheduleRecovery(1500L);
                                        return;
                                    }
                                }
                                try {
                                    Result.Companion companion3 = Result.Companion;
                                    StreamingMirrorPresenterImpl$MirrorCameraController$startPreviewLocked$2 streamingMirrorPresenterImpl$MirrorCameraController$startPreviewLocked$2 = this;
                                    session.close();
                                    Result.constructor-impl(Unit.INSTANCE);
                                } catch (Throwable th4) {
                                    Result.Companion companion4 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th4));
                                }
                            }

                            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                            public void onConfigureFailed(CameraCaptureSession session) {
                                Intrinsics.checkNotNullParameter(session, "session");
                                try {
                                    Result.Companion companion3 = Result.Companion;
                                    StreamingMirrorPresenterImpl$MirrorCameraController$startPreviewLocked$2 streamingMirrorPresenterImpl$MirrorCameraController$startPreviewLocked$2 = this;
                                    session.close();
                                    Result.constructor-impl(Unit.INSTANCE);
                                } catch (Throwable th3) {
                                    Result.Companion companion4 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th3));
                                }
                                if (openGen == this.this$0.getCameraGeneration() && surfaceTexture == this.this$0.activeSurfaceTexture && camera == this.this$0.cameraDevice) {
                                    StreamingMirrorPresenterImpl.INSTANCE.diagLog("Mirror camera #" + str + " capture session configure failed");
                                    this.this$0.closeCameraLocked();
                                    if (this.this$0.closed || this.this$0.suspendedForHandoff || !Intrinsics.areEqual(str, this.this$0.desiredCameraId)) {
                                        return;
                                    }
                                    this.this$0.scheduleRecovery(2000L);
                                }
                            }
                        }, getCamHandler());
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        StreamingMirrorPresenterImpl.INSTANCE.diagLog("Mirror startPreview(#" + str + ") failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                        closeCameraLocked();
                        if (mirrorCameraController.closed) {
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    mirrorCameraController = this;
                    str = requestedCamId;
                    StreamingMirrorPresenterImpl.INSTANCE.diagLog("Mirror startPreview(#" + str + ") failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                    closeCameraLocked();
                    if (mirrorCameraController.closed || mirrorCameraController.suspendedForHandoff || !Intrinsics.areEqual(str, mirrorCameraController.desiredCameraId)) {
                        return;
                    }
                    long j = mirrorCameraController.reconnectDelayMs;
                    mirrorCameraController.reconnectDelayMs = RangesKt.coerceAtMost(2 * j, 8000L);
                    scheduleRecovery(j);
                }
            } catch (Throwable th5) {
                th = th5;
                mirrorCameraController = this;
                str = requestedCamId;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void closeCameraLocked() {
            Unit unit;
            Unit unit2;
            Unit unit3;
            this.streamingGeneration = null;
            cancelRecovery();
            this.opening = false;
            this.openingStartedAtMs = 0L;
            CameraCaptureSession cameraCaptureSession = this.captureSession;
            CameraDevice cameraDevice = this.cameraDevice;
            this.captureSession = null;
            this.cameraDevice = null;
            try {
                Result.Companion companion = Result.Companion;
                MirrorCameraController mirrorCameraController = this;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.close();
                    unit3 = Unit.INSTANCE;
                } else {
                    unit3 = null;
                }
                Result.constructor-impl(unit3);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.Companion;
                MirrorCameraController mirrorCameraController2 = this;
                if (cameraDevice != null) {
                    cameraDevice.close();
                    unit2 = Unit.INSTANCE;
                } else {
                    unit2 = null;
                }
                Result.constructor-impl(unit2);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion5 = Result.Companion;
                MirrorCameraController mirrorCameraController3 = this;
                Surface surface = this.previewSurface;
                if (surface != null) {
                    surface.release();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
            this.previewSurface = null;
        }

        public static /* synthetic */ void release$default(MirrorCameraController mirrorCameraController, Runnable runnable, int i, Object obj) {
            if ((i & 1) != 0) {
                runnable = null;
            }
            mirrorCameraController.release(runnable);
        }

        public final void release(final Runnable onReleased) {
            if (this.closed) {
                if (onReleased != null) {
                    this.uiHandler.post(onReleased);
                    return;
                }
                return;
            }
            this.closed = true;
            this.suspendedForHandoff = false;
            this.pendingFirstFrameCallback = null;
            this.activeSurfaceTexture = null;
            this.cameraSequence.incrementAndGet();
            getCamHandler().removeCallbacks(this.watchdogTick);
            getCamHandler().removeCallbacks(this.reopenRunnable);
            getCamHandler().post(new Runnable() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$MirrorCameraController$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorPresenterImpl.MirrorCameraController.release$lambda$30(this.f$0, onReleased);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void release$lambda$30(MirrorCameraController mirrorCameraController, Runnable runnable) {
            mirrorCameraController.unregisterAvailabilityCallbackLocked();
            mirrorCameraController.closeCameraLocked();
            mirrorCameraController.preemptReason = MirrorPreemptReason.NONE;
            if (runnable != null) {
                mirrorCameraController.uiHandler.post(runnable);
            }
        }
    }

    public static /* synthetic */ Size selectBestPreviewSize$ext_streaming_mirror$default(StreamingMirrorPresenterImpl streamingMirrorPresenterImpl, List list, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i = 1920;
        }
        if ((i5 & 4) != 0) {
            i2 = 1080;
        }
        if ((i5 & 8) != 0) {
            i3 = 1920;
        }
        if ((i5 & 16) != 0) {
            i4 = 1080;
        }
        return streamingMirrorPresenterImpl.selectBestPreviewSize$ext_streaming_mirror(list, i, i2, i3, i4);
    }

    public final Size selectBestPreviewSize$ext_streaming_mirror(List<Size> available, int preferredWidth, int preferredHeight, int viewW, int viewH) {
        Intrinsics.checkNotNullParameter(available, "available");
        if (available.isEmpty()) {
            return new Size(preferredWidth, preferredHeight);
        }
        List<Size> list = available;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Size size = (Size) obj;
            if (size.getWidth() <= preferredWidth && size.getHeight() <= preferredHeight) {
                arrayList.add(obj);
            }
        }
        List<Size> list2 = arrayList;
        if (list2.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                Size size2 = (Size) obj2;
                if (size2.getWidth() <= 1920 && size2.getHeight() <= 1280) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = arrayList2;
            if (!arrayList3.isEmpty()) {
                available = arrayList3;
            }
            list2 = available;
        }
        final float f = (viewH <= 0 || viewW <= 0) ? 1.7777778f : viewW / viewH;
        List<Size> list3 = list2;
        Iterator it = list3.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Size size3 = (Size) it.next();
        int width = size3.getWidth() * size3.getHeight();
        while (it.hasNext()) {
            Size size4 = (Size) it.next();
            int height = size4.getHeight() * size4.getWidth();
            if (width < height) {
                width = height;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list3) {
            Size size5 = (Size) obj3;
            if (size5.getWidth() * size5.getHeight() >= ((int) (width * 0.85f))) {
                arrayList4.add(obj3);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$selectBestPreviewSize$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Size size6 = (Size) t;
                Size size7 = (Size) t2;
                return ComparisonsKt.compareValues(Float.valueOf(Math.abs((size6.getWidth() / RangesKt.coerceAtLeast(size6.getHeight(), 1)) - f)), Float.valueOf(Math.abs((size7.getWidth() / RangesKt.coerceAtLeast(size7.getHeight(), 1)) - f)));
            }
        };
        Size size6 = (Size) CollectionsKt.minWithOrNull(arrayList4, new Comparator() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImpl$selectBestPreviewSize$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                Size size7 = (Size) t2;
                Size size8 = (Size) t;
                return ComparisonsKt.compareValues(Integer.valueOf(size7.getWidth() * size7.getHeight()), Integer.valueOf(size8.getWidth() * size8.getHeight()));
            }
        });
        return size6 == null ? new Size(preferredWidth, preferredHeight) : size6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0006\u0010\u001b\u001a\u00020\u0018J\u0010\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\u001f\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001eJ\u0016\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\fJ&\u0010$\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\fJ\u001e\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\fJ\b\u0010)\u001a\u00020\u0018H\u0016R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$MirrorPresentation;", "Landroid/app/Presentation;", "context", "Landroid/content/Context;", "appContext", "display", "Landroid/view/Display;", "cameraId", "", "initialCropScale", "", "initialHorizontalFlip", "", "initialRotationDegrees", "", "initialFillMode", "overlayWindow", "config", "Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$MirrorRuntimeConfig;", "<init>", "(Landroid/content/Context;Landroid/content/Context;Landroid/view/Display;Ljava/lang/String;FZIZZLcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$MirrorRuntimeConfig;)V", "controller", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$MirrorCameraController;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "ensureCameraHealthy", "pauseCameraForHandoff", "onReleased", "Ljava/lang/Runnable;", "resumeCameraAfterHandoff", "onFirstFrameReady", "updateTransform", "newCropScale", "newHorizontalFlip", "updatePresentation", "newRotationDegrees", "newFillMode", "switchCamera", "newCameraId", "dismiss", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class MirrorPresentation extends Presentation {
        private final Context appContext;
        private final String cameraId;
        private final StreamingMirrorPluginManager.MirrorRuntimeConfig config;
        private MirrorCameraController controller;
        private final float initialCropScale;
        private final boolean initialFillMode;
        private final boolean initialHorizontalFlip;
        private final int initialRotationDegrees;
        private final boolean overlayWindow;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MirrorPresentation(Context context, Context context2, Display display, String str, float f, boolean z, int i, boolean z2, boolean z3, StreamingMirrorPluginManager.MirrorRuntimeConfig mirrorRuntimeConfig) {
            super(context, display);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context2, "appContext");
            Intrinsics.checkNotNullParameter(display, "display");
            Intrinsics.checkNotNullParameter(str, "cameraId");
            Intrinsics.checkNotNullParameter(mirrorRuntimeConfig, "config");
            this.appContext = context2;
            this.cameraId = str;
            this.initialCropScale = f;
            this.initialHorizontalFlip = z;
            this.initialRotationDegrees = i;
            this.initialFillMode = z2;
            this.overlayWindow = z3;
            this.config = mirrorRuntimeConfig;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            Window window = getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(StreamingMirrorButtonView.ON_TEXT_PRESSED));
                if (this.overlayWindow && Build.VERSION.SDK_INT >= 26) {
                    window.setType(2038);
                }
                window.addFlags(136);
            }
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setBackgroundColor(StreamingMirrorButtonView.ON_TEXT_PRESSED);
            TextureView textureView = new TextureView(getContext());
            textureView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(textureView);
            setContentView(frameLayout);
            MirrorCameraController mirrorCameraController = new MirrorCameraController(this.appContext, textureView, this.cameraId, this.initialCropScale, this.initialHorizontalFlip, this.config, this.initialRotationDegrees, this.initialFillMode, null, null, 768, null);
            this.controller = mirrorCameraController;
            mirrorCameraController.attach();
        }

        public final void ensureCameraHealthy() {
            MirrorCameraController mirrorCameraController = this.controller;
            if (mirrorCameraController != null) {
                mirrorCameraController.ensureCameraHealthy();
            }
        }

        public final boolean pauseCameraForHandoff(Runnable onReleased) {
            MirrorCameraController mirrorCameraController = this.controller;
            if (mirrorCameraController == null) {
                return false;
            }
            mirrorCameraController.pauseCameraForHandoff(onReleased);
            return true;
        }

        public final boolean resumeCameraAfterHandoff(Runnable onFirstFrameReady) {
            MirrorCameraController mirrorCameraController = this.controller;
            return mirrorCameraController != null && mirrorCameraController.resumeCameraAfterHandoff(onFirstFrameReady);
        }

        public final void updateTransform(float newCropScale, boolean newHorizontalFlip) {
            MirrorCameraController mirrorCameraController = this.controller;
            if (mirrorCameraController != null) {
                mirrorCameraController.updateTransform(newCropScale, newHorizontalFlip);
            }
        }

        public final void updatePresentation(float newCropScale, boolean newHorizontalFlip, int newRotationDegrees, boolean newFillMode) {
            MirrorCameraController mirrorCameraController = this.controller;
            if (mirrorCameraController != null) {
                mirrorCameraController.updatePresentation(newCropScale, newHorizontalFlip, newRotationDegrees, newFillMode);
            }
        }

        public final void switchCamera(String newCameraId, float newCropScale, boolean newHorizontalFlip) {
            Intrinsics.checkNotNullParameter(newCameraId, "newCameraId");
            MirrorCameraController mirrorCameraController = this.controller;
            if (mirrorCameraController != null) {
                mirrorCameraController.switchCamera(newCameraId, newCropScale, newHorizontalFlip);
            }
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            MirrorCameraController mirrorCameraController = this.controller;
            if (mirrorCameraController != null) {
                MirrorCameraController.release$default(mirrorCameraController, null, 1, null);
            }
            this.controller = null;
            super.dismiss();
        }
    }
}
