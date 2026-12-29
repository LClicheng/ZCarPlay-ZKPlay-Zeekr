package com.zcplay.ext.blindspot;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 ½\u00012\u00020\u0001:\u0006½\u0001¾\u0001¿\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001eH\u0002J\u0006\u0010O\u001a\u00020(J\u0006\u0010Q\u001a\u00020(J\u000e\u0010U\u001a\u00020(2\u0006\u0010V\u001a\u00020\u0000J\u0018\u0010W\u001a\u00020(2\u0006\u0010X\u001a\u00020<2\u0006\u0010Y\u001a\u00020\u001eH\u0002J\u0010\u0010Z\u001a\u00020(2\u0006\u0010X\u001a\u00020<H\u0002J\u0018\u0010[\u001a\u00020(2\u0006\u0010\\\u001a\u00020-2\u0006\u0010]\u001a\u00020^H\u0002Jv\u0010\u0087\u0001\u001a\u00020(2\u001f\u0010\u0088\u0001\u001a\u001a\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020(0,2\u0019\u0010\u0089\u0001\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020(0/2\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020(012\u0013\u0010\u008b\u0001\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020(032\r\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020(01J\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010-J\u0007\u0010\u008e\u0001\u001a\u00020!J\u0007\u0010\u008f\u0001\u001a\u00020!J\u0007\u0010\u0090\u0001\u001a\u00020\u0007J\u0019\u0010\u0091\u0001\u001a\u00020(2\u0007\u0010\u0092\u0001\u001a\u00020!2\u0007\u0010\u0093\u0001\u001a\u00020!J\u0010\u0010\u0094\u0001\u001a\u00020(2\u0007\u0010\u0095\u0001\u001a\u00020oJ\u0010\u0010\u0096\u0001\u001a\u00020(2\u0007\u0010\u0097\u0001\u001a\u00020-J\u0019\u0010\u0098\u0001\u001a\u00020(2\u0007\u0010\u0092\u0001\u001a\u00020!2\u0007\u0010\u0093\u0001\u001a\u00020!J\t\u0010\u0099\u0001\u001a\u00020(H\u0002J\t\u0010\u009a\u0001\u001a\u00020(H\u0002J\"\u0010\u009b\u0001\u001a\u00020(2\u0007\u0010\u009c\u0001\u001a\u00020\u00012\u0007\u0010\u0092\u0001\u001a\u00020!2\u0007\u0010\u0093\u0001\u001a\u00020!J&\u0010\u009d\u0001\u001a\u00020(2\u0007\u0010\u009e\u0001\u001a\u00020!2\u0007\u0010\u009f\u0001\u001a\u00020\f2\t\b\u0002\u0010 \u0001\u001a\u00020\u0007H\u0002J\u0012\u0010¡\u0001\u001a\u00020(2\t\b\u0002\u0010¢\u0001\u001a\u00020\u001eJ\u0012\u0010£\u0001\u001a\u00020\u00072\u0007\u0010\u009c\u0001\u001a\u00020\u0001H\u0002J\t\u0010¤\u0001\u001a\u00020(H\u0002J\t\u0010¥\u0001\u001a\u00020\u0007H\u0002J\t\u0010¦\u0001\u001a\u00020(H\u0002J\t\u0010§\u0001\u001a\u00020(H\u0002J\t\u0010¨\u0001\u001a\u00020(H\u0002J\u0012\u0010©\u0001\u001a\u00020\u00072\u0007\u0010ª\u0001\u001a\u00020\u0007H\u0002J$\u0010«\u0001\u001a\u00020\u00072\u0007\u0010¬\u0001\u001a\u00020`2\u0007\u0010\u00ad\u0001\u001a\u00020?2\u0007\u0010®\u0001\u001a\u00020oH\u0002J%\u0010¯\u0001\u001a\u00020\u00072\u0007\u0010°\u0001\u001a\u00020!2\b\u0010±\u0001\u001a\u00030²\u00012\u0007\u0010®\u0001\u001a\u00020oH\u0002J.\u0010³\u0001\u001a\u00020(2\u0007\u0010´\u0001\u001a\u00020!2\u0007\u0010°\u0001\u001a\u00020!2\b\u0010±\u0001\u001a\u00030²\u00012\u0007\u0010®\u0001\u001a\u00020oH\u0002J\u0012\u0010µ\u0001\u001a\u00020(2\u0007\u0010¶\u0001\u001a\u00020\u0016H\u0002J\u0012\u0010·\u0001\u001a\u00020(2\u0007\u0010¸\u0001\u001a\u00020\u000eH\u0002J\u001b\u0010¹\u0001\u001a\u00020(2\u0007\u0010º\u0001\u001a\u00020!2\u0007\u0010»\u0001\u001a\u00020!H\u0002J\t\u0010¼\u0001\u001a\u00020(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010+\u001a\u001c\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020(\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010.\u001a\u0016\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020(\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00100\u001a\n\u0012\u0004\u0012\u00020(\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00102\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020(\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00104\u001a\n\u0012\u0004\u0012\u00020(\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010=\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020?0>X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010B\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0007\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010G\u001a\n\u0012\u0004\u0012\u00020(\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010L\u001a\n\u0012\u0004\u0012\u00020(\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR\u000e\u0010P\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010R\u001a\n\u0012\u0004\u0012\u00020(\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010I\"\u0004\bT\u0010KR\u000e\u0010_\u001a\u00020`X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010g\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020oX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020qX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006À\u0001"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "", "density", "", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "skipInitialClear", "", "directSurfaceCallback", "<init>", "(FLcom/zcplay/plugin/sdk/PluginRuntimeHost;ZZ)V", "mainHandler", "Landroid/os/Handler;", "quadBuffer", "Ljava/nio/FloatBuffer;", "meshScratch", "", "mainMeshBuffer", "pipMeshBuffer", "meshIndexBuffer", "Ljava/nio/ShortBuffer;", "cachedMeshKey", "Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine$MeshCacheKey;", "pendingCameraFrame", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingSpecRedraw", "renderScheduled", "sessionSeq", "Ljava/util/concurrent/atomic/AtomicInteger;", "perfWindowStartMs", "", "perfLastFrameMs", "perfFrameCount", "", "perfMaxIntervalMs", "perfMaxDrawMs", "perfLoggedForSession", "renderTickRunnable", "Ljava/lang/Runnable;", "recordFramePerfLocked", "", "nowMs", "drawMs", "onCameraSurfaceReady", "Lkotlin/Function3;", "Landroid/graphics/SurfaceTexture;", "onViewportSizeChanged", "Lkotlin/Function2;", "onCameraSurfaceDestroyed", "Lkotlin/Function0;", "onFrameRendered", "Lkotlin/Function1;", "onGlUnavailable", "glThread", "Landroid/os/HandlerThread;", "glHandler", "config", "Landroid/opengl/EGLConfig;", "outputs", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine$Output;", "windows", "", "Landroid/opengl/EGLSurface;", "source", "output", "acceptsInput", "getAcceptsInput", "()Lkotlin/jvm/functions/Function1;", "setAcceptsInput", "(Lkotlin/jvm/functions/Function1;)V", "onSharedFrame", "getOnSharedFrame", "()Lkotlin/jvm/functions/Function0;", "setOnSharedFrame", "(Lkotlin/jvm/functions/Function0;)V", "onSourceUnavailable", "getOnSourceUnavailable", "setOnSourceUnavailable", "hideUnavailableSource", "canShare", "stopSharing", "onSharedFailure", "getOnSharedFailure", "setOnSharedFailure", "follow", "producer", "removeOutput", "target", "timeoutMs", "destroyOutputLocked", "drawOutputsLocked", "input", "side", "Lcom/zcplay/ext/blindspot/BlindSpotSide;", "eglDisplay", "Landroid/opengl/EGLDisplay;", "eglContext", "Landroid/opengl/EGLContext;", "eglSurface", "passthroughProgram", "dewarpProgram", "cameraTexId", "cameraSurfaceTexture", "texMatrix", "glReady", "viewportW", "viewportH", "previewW", "previewH", "blindSpotSpec", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "lastGlVisualKey", "Lcom/zcplay/ext/blindspot/BlindSpotGlVisualKey;", "hasEverDrawnFrame", "ptPosLoc", "ptUvLoc", "ptTexMatrixLoc", "ptToneLoc", "dwToneLoc", "ptHudRadiusLoc", "ptViewSizeLoc", "ptDispSizeLoc", "ptRotationLoc", "ptFlipXLoc", "dwPosLoc", "dwScreenUvLoc", "dwImgUvLoc", "dwValidLoc", "dwTexMatrixLoc", "dwIsPipLoc", "dwPipHighlightLoc", "dwVpSizePxLoc", "dwCornerRadiusPxLoc", "dwBorderPxLoc", "setCallbacks", "onAvailable", "onSizeChanged", "onDestroyed", "onFrameUpdated", "onUnavailable", "currentCameraSurfaceTexture", "currentViewportWidth", "currentViewportHeight", "hasActiveSession", "setCameraFrameSize", "w", "h", "updateBlindSpotSpec", "spec", "renewCameraInput", "previous", "onViewportResized", "scheduleCoalescedRender", "requestRedraw", "startGlSession", "nativeWindow", "publishCameraInput", "seq", "handler", "initial", "stopGlSession", "awaitEglDetachMs", "initEglAndShaders", "initExternalCameraTexture", "ensurePassthroughProgramLocked", "resolvePassthroughUniformLocations", "resolveDewarpUniformLocations", "drawClearFrameLocked", "drawFrameLocked", "consumeNewFrame", "renderWindowLocked", "dpy", "surface", "bs", "drawRawInViewportLocked", "fullVh", "eff", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "drawBlindSpotDewarpLocked", "fullVw", "rebuildDewarpMeshesLocked", "key", "bindMeshAndDraw", "vertexBuffer", "bindQuadAndDraw", "posLoc", "uvLoc", "releaseEglResources", "Companion", "MeshCacheKey", "Output", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotDewarpGlEngine {
    private static final float BASE_DY_CENTER = 0.32f;
    private static final double BASE_HFOV_RAD = 1.3962634015954636d;
    private static final float FOCAL_NORM_X = 0.2935f;
    private static final double MAIN_YAW_DEG = 53.0d;
    private static final double PIP_YAW_DEG = 50.0d;
    private static final String TAG = "ZCarPlay-BlindSpotGL";
    private volatile Function1<? super SurfaceTexture, Boolean> acceptsInput;
    private volatile BlindSpotRenderSpec blindSpotSpec;
    private MeshCacheKey cachedMeshKey;
    private volatile SurfaceTexture cameraSurfaceTexture;
    private int cameraTexId;
    private boolean canShare;
    private EGLConfig config;
    private final float density;
    private int dewarpProgram;
    private final boolean directSurfaceCallback;
    private int dwBorderPxLoc;
    private int dwCornerRadiusPxLoc;
    private int dwImgUvLoc;
    private int dwIsPipLoc;
    private int dwPipHighlightLoc;
    private int dwPosLoc;
    private int dwScreenUvLoc;
    private int dwTexMatrixLoc;
    private int dwToneLoc;
    private int dwValidLoc;
    private int dwVpSizePxLoc;
    private EGLContext eglContext;
    private EGLDisplay eglDisplay;
    private EGLSurface eglSurface;
    private volatile Handler glHandler;
    private volatile boolean glReady;
    private HandlerThread glThread;
    private volatile boolean hasEverDrawnFrame;
    private final PluginRuntimeHost host;
    private volatile BlindSpotGlVisualKey lastGlVisualKey;
    private final Handler mainHandler;
    private final FloatBuffer mainMeshBuffer;
    private final ShortBuffer meshIndexBuffer;
    private final float[] meshScratch;
    private Function0<Unit> onCameraSurfaceDestroyed;
    private Function3<? super SurfaceTexture, ? super Integer, ? super Integer, Unit> onCameraSurfaceReady;
    private Function1<? super SurfaceTexture, Unit> onFrameRendered;
    private Function0<Unit> onGlUnavailable;
    private Function0<Unit> onSharedFailure;
    private Function0<Unit> onSharedFrame;
    private Function0<Unit> onSourceUnavailable;
    private Function2<? super Integer, ? super Integer, Unit> onViewportSizeChanged;
    private volatile Output output;
    private final CopyOnWriteArrayList<Output> outputs;
    private int passthroughProgram;
    private final AtomicBoolean pendingCameraFrame;
    private final AtomicBoolean pendingSpecRedraw;
    private int perfFrameCount;
    private long perfLastFrameMs;
    private boolean perfLoggedForSession;
    private long perfMaxDrawMs;
    private long perfMaxIntervalMs;
    private long perfWindowStartMs;
    private final FloatBuffer pipMeshBuffer;
    private volatile int previewH;
    private volatile int previewW;
    private int ptDispSizeLoc;
    private int ptFlipXLoc;
    private int ptHudRadiusLoc;
    private int ptPosLoc;
    private int ptRotationLoc;
    private int ptTexMatrixLoc;
    private int ptToneLoc;
    private int ptUvLoc;
    private int ptViewSizeLoc;
    private final FloatBuffer quadBuffer;
    private final AtomicBoolean renderScheduled;
    private final Runnable renderTickRunnable;
    private final AtomicInteger sessionSeq;
    private final boolean skipInitialClear;
    private BlindSpotDewarpGlEngine source;
    private final float[] texMatrix;
    private volatile int viewportH;
    private volatile int viewportW;
    private final Map<Output, EGLSurface> windows;
    private static final double CAMERA_TILT_RAD = 0.6632251157578452d;
    private static final float COS_P0 = (float) Math.cos(CAMERA_TILT_RAD);
    private static final float SIN_P0 = (float) Math.sin(CAMERA_TILT_RAD);
    private static final float BASE_TAN_HALF_H = (float) Math.tan(0.6981317007977318d);
    private static final float[] FULLSCREEN_QUAD = {-1.0f, 1.0f, 0.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, -1.0f, 1.0f, 1.0f};

    public BlindSpotDewarpGlEngine(float f, PluginRuntimeHost pluginRuntimeHost, boolean z, boolean z2) {
        this.density = f;
        this.host = pluginRuntimeHost;
        this.skipInitialClear = z;
        this.directSurfaceCallback = z2;
        this.mainHandler = new Handler(Looper.getMainLooper());
        float[] fArr = FULLSCREEN_QUAD;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        Intrinsics.checkNotNullExpressionValue(floatBufferAsFloatBuffer, "apply(...)");
        this.quadBuffer = floatBufferAsFloatBuffer;
        float[] fArr2 = new float[4851];
        this.meshScratch = fArr2;
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        Intrinsics.checkNotNullExpressionValue(floatBufferAsFloatBuffer2, "asFloatBuffer(...)");
        this.mainMeshBuffer = floatBufferAsFloatBuffer2;
        FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        Intrinsics.checkNotNullExpressionValue(floatBufferAsFloatBuffer3, "asFloatBuffer(...)");
        this.pipMeshBuffer = floatBufferAsFloatBuffer3;
        ShortBuffer shortBufferAsShortBuffer = ByteBuffer.allocateDirect(7680).order(ByteOrder.nativeOrder()).asShortBuffer();
        shortBufferAsShortBuffer.put(BlindSpotDewarpGlViewKt.fpComposeDewarpMeshIndices());
        shortBufferAsShortBuffer.position(0);
        Intrinsics.checkNotNullExpressionValue(shortBufferAsShortBuffer, "apply(...)");
        this.meshIndexBuffer = shortBufferAsShortBuffer;
        this.pendingCameraFrame = new AtomicBoolean(false);
        this.pendingSpecRedraw = new AtomicBoolean(false);
        this.renderScheduled = new AtomicBoolean(false);
        this.sessionSeq = new AtomicInteger(0);
        this.renderTickRunnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotDewarpGlEngine.renderTickRunnable$lambda$2(this.f$0);
            }
        };
        this.outputs = new CopyOnWriteArrayList<>();
        this.windows = new LinkedHashMap();
        this.canShare = true;
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        Intrinsics.checkNotNullExpressionValue(eGLDisplay, "EGL_NO_DISPLAY");
        this.eglDisplay = eGLDisplay;
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
        this.eglContext = eGLContext;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        Intrinsics.checkNotNullExpressionValue(eGLSurface, "EGL_NO_SURFACE");
        this.eglSurface = eGLSurface;
        this.texMatrix = new float[16];
        this.viewportW = 1;
        this.viewportH = 1;
        this.previewW = 1920;
        this.previewH = 1536;
        this.blindSpotSpec = new BlindSpotRenderSpec(null, false, false, false, false, 0.0f, false, null, false, false, null, 2047, null);
        this.lastGlVisualKey = BlindSpotDewarpGlViewKt.fpToGlVisualTok(this.blindSpotSpec);
        this.ptPosLoc = -1;
        this.ptUvLoc = -1;
        this.ptTexMatrixLoc = -1;
        this.ptToneLoc = -1;
        this.dwToneLoc = -1;
        this.ptHudRadiusLoc = -1;
        this.ptViewSizeLoc = -1;
        this.ptDispSizeLoc = -1;
        this.ptRotationLoc = -1;
        this.ptFlipXLoc = -1;
        this.dwPosLoc = -1;
        this.dwScreenUvLoc = -1;
        this.dwImgUvLoc = -1;
        this.dwValidLoc = -1;
        this.dwTexMatrixLoc = -1;
        this.dwIsPipLoc = -1;
        this.dwPipHighlightLoc = -1;
        this.dwVpSizePxLoc = -1;
        this.dwCornerRadiusPxLoc = -1;
        this.dwBorderPxLoc = -1;
    }

    public /* synthetic */ BlindSpotDewarpGlEngine(float f, PluginRuntimeHost pluginRuntimeHost, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, (i & 2) != 0 ? null : pluginRuntimeHost, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }

    /* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\"\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\u0081\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001J\u0013\u0010.\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u000202HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001f¨\u00063"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine$MeshCacheKey;", "", "effW", "", "effH", "pipW", "pipH", "previewW", "previewH", "isRight", "", "effectivePipVisible", "sensorRot", "horizontalFlip", "zoom", "", "pitchDeg", "<init>", "(IIIIIIZZIZFF)V", "getEffW", "()I", "getEffH", "getPipW", "getPipH", "getPreviewW", "getPreviewH", "()Z", "getEffectivePipVisible", "getSensorRot", "getHorizontalFlip", "getZoom", "()F", "getPitchDeg", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class MeshCacheKey {
        private final int effH;
        private final int effW;
        private final boolean effectivePipVisible;
        private final boolean horizontalFlip;
        private final boolean isRight;
        private final int pipH;
        private final int pipW;
        private final float pitchDeg;
        private final int previewH;
        private final int previewW;
        private final int sensorRot;
        private final float zoom;

        public static /* synthetic */ MeshCacheKey copy$default(MeshCacheKey meshCacheKey, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, int i7, boolean z3, float f, float f2, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i = meshCacheKey.effW;
            }
            if ((i8 & 2) != 0) {
                i2 = meshCacheKey.effH;
            }
            if ((i8 & 4) != 0) {
                i3 = meshCacheKey.pipW;
            }
            if ((i8 & 8) != 0) {
                i4 = meshCacheKey.pipH;
            }
            if ((i8 & 16) != 0) {
                i5 = meshCacheKey.previewW;
            }
            if ((i8 & 32) != 0) {
                i6 = meshCacheKey.previewH;
            }
            if ((i8 & 64) != 0) {
                z = meshCacheKey.isRight;
            }
            if ((i8 & 128) != 0) {
                z2 = meshCacheKey.effectivePipVisible;
            }
            if ((i8 & 256) != 0) {
                i7 = meshCacheKey.sensorRot;
            }
            if ((i8 & 512) != 0) {
                z3 = meshCacheKey.horizontalFlip;
            }
            if ((i8 & 1024) != 0) {
                f = meshCacheKey.zoom;
            }
            if ((i8 & 2048) != 0) {
                f2 = meshCacheKey.pitchDeg;
            }
            float f3 = f;
            float f4 = f2;
            int i9 = i7;
            boolean z4 = z3;
            boolean z5 = z;
            boolean z6 = z2;
            int i10 = i5;
            int i11 = i6;
            return meshCacheKey.copy(i, i2, i3, i4, i10, i11, z5, z6, i9, z4, f3, f4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getEffW() {
            return this.effW;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getHorizontalFlip() {
            return this.horizontalFlip;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final float getZoom() {
            return this.zoom;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final float getPitchDeg() {
            return this.pitchDeg;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEffH() {
            return this.effH;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getPipW() {
            return this.pipW;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPipH() {
            return this.pipH;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getPreviewW() {
            return this.previewW;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getPreviewH() {
            return this.previewH;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsRight() {
            return this.isRight;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getEffectivePipVisible() {
            return this.effectivePipVisible;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getSensorRot() {
            return this.sensorRot;
        }

        public final MeshCacheKey copy(int effW, int effH, int pipW, int pipH, int previewW, int previewH, boolean isRight, boolean effectivePipVisible, int sensorRot, boolean horizontalFlip, float zoom, float pitchDeg) {
            return new MeshCacheKey(effW, effH, pipW, pipH, previewW, previewH, isRight, effectivePipVisible, sensorRot, horizontalFlip, zoom, pitchDeg);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MeshCacheKey)) {
                return false;
            }
            MeshCacheKey meshCacheKey = (MeshCacheKey) other;
            return this.effW == meshCacheKey.effW && this.effH == meshCacheKey.effH && this.pipW == meshCacheKey.pipW && this.pipH == meshCacheKey.pipH && this.previewW == meshCacheKey.previewW && this.previewH == meshCacheKey.previewH && this.isRight == meshCacheKey.isRight && this.effectivePipVisible == meshCacheKey.effectivePipVisible && this.sensorRot == meshCacheKey.sensorRot && this.horizontalFlip == meshCacheKey.horizontalFlip && Float.compare(this.zoom, meshCacheKey.zoom) == 0 && Float.compare(this.pitchDeg, meshCacheKey.pitchDeg) == 0;
        }

        public int hashCode() {
            return (((((((((((((((((((((Integer.hashCode(this.effW) * 31) + Integer.hashCode(this.effH)) * 31) + Integer.hashCode(this.pipW)) * 31) + Integer.hashCode(this.pipH)) * 31) + Integer.hashCode(this.previewW)) * 31) + Integer.hashCode(this.previewH)) * 31) + Boolean.hashCode(this.isRight)) * 31) + Boolean.hashCode(this.effectivePipVisible)) * 31) + Integer.hashCode(this.sensorRot)) * 31) + Boolean.hashCode(this.horizontalFlip)) * 31) + Float.hashCode(this.zoom)) * 31) + Float.hashCode(this.pitchDeg);
        }

        public String toString() {
            return "MeshCacheKey(effW=" + this.effW + ", effH=" + this.effH + ", pipW=" + this.pipW + ", pipH=" + this.pipH + ", previewW=" + this.previewW + ", previewH=" + this.previewH + ", isRight=" + this.isRight + ", effectivePipVisible=" + this.effectivePipVisible + ", sensorRot=" + this.sensorRot + ", horizontalFlip=" + this.horizontalFlip + ", zoom=" + this.zoom + ", pitchDeg=" + this.pitchDeg + ")";
        }

        public MeshCacheKey(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, int i7, boolean z3, float f, float f2) {
            this.effW = i;
            this.effH = i2;
            this.pipW = i3;
            this.pipH = i4;
            this.previewW = i5;
            this.previewH = i6;
            this.isRight = z;
            this.effectivePipVisible = z2;
            this.sensorRot = i7;
            this.horizontalFlip = z3;
            this.zoom = f;
            this.pitchDeg = f2;
        }

        public final int fpFetchEffW() {
            return this.effW;
        }

        public final int fpFetchEffH() {
            return this.effH;
        }

        public final int fpFetchPipW() {
            return this.pipW;
        }

        public final int fpFetchPipH() {
            return this.pipH;
        }

        public final int fpFetchPreviewW() {
            return this.previewW;
        }

        public final int fpFetchPreviewH() {
            return this.previewH;
        }

        public final boolean fpVerifyRh() {
            return this.isRight;
        }

        public final boolean fpFetchEffectivePipVisible() {
            return this.effectivePipVisible;
        }

        public final int fpFetchSensorRot() {
            return this.sensorRot;
        }

        public final boolean fpFetchHorizontalFlip() {
            return this.horizontalFlip;
        }

        public final float getZoom() {
            return this.zoom;
        }

        public final float fpFetchPitchDeg() {
            return this.pitchDeg;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderTickRunnable$lambda$2(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine) {
        SurfaceTexture surfaceTexture;
        blindSpotDewarpGlEngine.renderScheduled.set(false);
        if (blindSpotDewarpGlEngine.glReady) {
            boolean andSet = blindSpotDewarpGlEngine.pendingCameraFrame.getAndSet(false);
            boolean andSet2 = blindSpotDewarpGlEngine.pendingSpecRedraw.getAndSet(false);
            if ((andSet || andSet2) && (surfaceTexture = blindSpotDewarpGlEngine.cameraSurfaceTexture) != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (blindSpotDewarpGlEngine.fpSketchSliceLocked(andSet) && andSet && blindSpotDewarpGlEngine.glReady && blindSpotDewarpGlEngine.cameraSurfaceTexture == surfaceTexture) {
                    blindSpotDewarpGlEngine.fpCaptureSlicePerfLocked(jElapsedRealtime, RangesKt.coerceAtLeast(SystemClock.elapsedRealtime() - jElapsedRealtime, 0L));
                    Function1<? super SurfaceTexture, Unit> function1 = blindSpotDewarpGlEngine.onFrameRendered;
                    if (function1 != null) {
                        function1.invoke(surfaceTexture);
                    }
                }
            }
        }
    }

    private final void fpCaptureSlicePerfLocked(long j, long j2) {
        if (this.perfLoggedForSession) {
            return;
        }
        if (this.perfWindowStartMs == 0) {
            this.perfWindowStartMs = j;
            this.perfLastFrameMs = j;
            this.perfFrameCount = 1;
            this.perfMaxIntervalMs = 0L;
            this.perfMaxDrawMs = j2;
            return;
        }
        long jCoerceAtLeast = RangesKt.coerceAtLeast(j - this.perfLastFrameMs, 0L);
        if (jCoerceAtLeast > this.perfMaxIntervalMs) {
            this.perfMaxIntervalMs = jCoerceAtLeast;
        }
        if (j2 > this.perfMaxDrawMs) {
            this.perfMaxDrawMs = j2;
        }
        this.perfLastFrameMs = j;
        int i = this.perfFrameCount;
        int i2 = i + 1;
        this.perfFrameCount = i2;
        long j3 = j - this.perfWindowStartMs;
        if (j3 < BlindSpotPrefs.DEFAULT_HOLD_MS || i2 < 2) {
            return;
        }
        this.perfLoggedForSession = true;
        double dCoerceAtLeast = (((double) i) * 1000.0d) / RangesKt.coerceAtLeast(j3, 1L);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dCoerceAtLeast)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        BlindSpotDiagLog.INSTANCE.i(this.host, TAG, "GL perf(2s): " + str + "fps frames=" + this.perfFrameCount + " outputs=" + (this.windows.size() + 1) + " maxGap=" + this.perfMaxIntervalMs + "ms maxDraw=" + this.perfMaxDrawMs + "ms");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine$Output;", "", "target", "Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "window", "<init>", "(Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;Ljava/lang/Object;)V", "getTarget", "()Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "getWindow", "()Ljava/lang/Object;", "notified", "Landroid/graphics/SurfaceTexture;", "getNotified", "()Landroid/graphics/SurfaceTexture;", "setNotified", "(Landroid/graphics/SurfaceTexture;)V", "failed", "", "getFailed", "()Z", "setFailed", "(Z)V", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class Output {
        private boolean failed;
        private volatile SurfaceTexture notified;
        private final BlindSpotDewarpGlEngine target;
        private final Object window;

        public Output(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, Object obj) {
            Intrinsics.checkNotNullParameter(blindSpotDewarpGlEngine, "target");
            Intrinsics.checkNotNullParameter(obj, "window");
            this.target = blindSpotDewarpGlEngine;
            this.window = obj;
        }

        public final BlindSpotDewarpGlEngine getTarget() {
            return this.target;
        }

        public final Object getWindow() {
            return this.window;
        }

        public final void fpAssignNotified(SurfaceTexture surfaceTexture) {
            this.notified = surfaceTexture;
        }

        /* JADX INFO: renamed from: fpFetchNotified, reason: from getter */
        public final SurfaceTexture getNotified() {
            return this.notified;
        }

        /* JADX INFO: renamed from: fpFetchFailed, reason: from getter */
        public final boolean getFailed() {
            return this.failed;
        }

        public final void setFailed(boolean z) {
            this.failed = z;
        }
    }

    public final void fpAssignAcceptsIn(Function1<? super SurfaceTexture, Boolean> function1) {
        this.acceptsInput = function1;
    }

    public final Function1<SurfaceTexture, Boolean> fpFetchAcceptsIn() {
        return this.acceptsInput;
    }

    public final void fpAssignOnSharedSlice(Function0<Unit> function0) {
        this.onSharedFrame = function0;
    }

    public final Function0<Unit> fpFetchOnSharedSlice() {
        return this.onSharedFrame;
    }

    public final void fpAssignOnOriginUnavailable(Function0<Unit> function0) {
        this.onSourceUnavailable = function0;
    }

    public final Function0<Unit> fpFetchOnOriginUnavailable() {
        return this.onSourceUnavailable;
    }

    public final void fpConcealUnavailableOrigin() {
        Function0<Unit> function0 = this.onSourceUnavailable;
        if (function0 != null) {
            function0.invoke();
        }
        Iterator<Output> it = this.outputs.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Output next = it.next();
            if (next.getTarget().output == next) {
                next.fpAssignNotified(null);
                Function0<Unit> function1 = next.getTarget().onSourceUnavailable;
                if (function1 != null) {
                    function1.invoke();
                }
            }
        }
    }

    public final void fpHaltSharing() {
        this.canShare = false;
        for (final Output output : this.outputs) {
            this.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotDewarpGlEngine.stopSharing$lambda$4$lambda$3(output);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopSharing$lambda$4$lambda$3(Output output) {
        Function0<Unit> function0;
        if (output.getTarget().output != output || (function0 = output.getTarget().onSharedFailure) == null) {
            return;
        }
        function0.invoke();
    }

    public final void fpAssignOnSharedFailure(Function0<Unit> function0) {
        this.onSharedFailure = function0;
    }

    public final Function0<Unit> fpFetchOnSharedFailure() {
        return this.onSharedFailure;
    }

    public final void follow(BlindSpotDewarpGlEngine producer) {
        Intrinsics.checkNotNullParameter(producer, "producer");
        if (fpHoldsLiveSess() || producer == this || producer.source != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.source = producer;
    }

    private final void fpDropOut(final Output output, long j) {
        this.outputs.remove(output);
        Handler handler = this.glHandler;
        if (handler == null) {
            return;
        }
        final CountDownLatch countDownLatch = j > 0 ? new CountDownLatch(1) : null;
        if (!handler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotDewarpGlEngine.removeOutput$lambda$5(this.f$0, output, countDownLatch);
            }
        }) || countDownLatch == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotDewarpGlEngine blindSpotDewarpGlEngine = this;
            Result.constructor-impl(Boolean.valueOf(countDownLatch.await(j, TimeUnit.MILLISECONDS)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeOutput$lambda$5(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, Output output, CountDownLatch countDownLatch) {
        try {
            blindSpotDewarpGlEngine.fpDestroyOutLocked(output);
        } finally {
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    private final void fpDestroyOutLocked(Output output) {
        EGLSurface eGLSurfaceRemove = this.windows.remove(output);
        if (eGLSurfaceRemove == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotDewarpGlEngine blindSpotDewarpGlEngine = this;
            Result.constructor-impl(Boolean.valueOf(EGL14.eglDestroySurface(this.eglDisplay, eGLSurfaceRemove)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        output.fpAssignNotified(null);
    }

    private final void fpSketchOutputsLocked(SurfaceTexture surfaceTexture, final BlindSpotSide blindSpotSide) {
        Object obj;
        final BlindSpotDewarpGlEngine blindSpotDewarpGlEngine = this;
        final SurfaceTexture surfaceTexture2 = surfaceTexture;
        EGLConfig eGLConfig = blindSpotDewarpGlEngine.config;
        if (eGLConfig == null || blindSpotDewarpGlEngine.outputs.isEmpty()) {
            return;
        }
        Iterator<Output> it = blindSpotDewarpGlEngine.outputs.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            final Output next = it.next();
            final BlindSpotDewarpGlEngine target = next.getTarget();
            BlindSpotRenderSpec blindSpotRenderSpec = target.blindSpotSpec;
            if (target.output == next && !next.getFailed()) {
                if (blindSpotRenderSpec.fpFetchLiveSide() != blindSpotSide) {
                    continue;
                } else {
                    try {
                        Result.Companion companion = Result.Companion;
                        Map<Output, EGLSurface> map = blindSpotDewarpGlEngine.windows;
                        EGLSurface eGLSurfaceEglCreateWindowSurface = map.get(next);
                        if (eGLSurfaceEglCreateWindowSurface == null) {
                            Object window = next.getWindow();
                            if ((window instanceof Surface) && !((Surface) window).isValid()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(blindSpotDewarpGlEngine.eglDisplay, eGLConfig, window, new int[]{12344}, 0);
                            if (eGLSurfaceEglCreateWindowSurface == null || Intrinsics.areEqual(eGLSurfaceEglCreateWindowSurface, EGL14.EGL_NO_SURFACE)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            target.dewarpProgram = blindSpotDewarpGlEngine.dewarpProgram;
                            target.fpLocateDewarpUniformLocations();
                            target.passthroughProgram = 0;
                            map.put(next, eGLSurfaceEglCreateWindowSurface);
                        }
                        EGLSurface eGLSurface = eGLSurfaceEglCreateWindowSurface;
                        if (!EGL14.eglMakeCurrent(blindSpotDewarpGlEngine.eglDisplay, eGLSurface, eGLSurface, blindSpotDewarpGlEngine.eglContext)) {
                            throw new IllegalStateException("Check failed.");
                        }
                        try {
                            if (!blindSpotRenderSpec.fpFetchFisheyeDewarpEnabled() && target.passthroughProgram == 0) {
                                if (!blindSpotDewarpGlEngine.fpGuardPassthroughProgramLocked()) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                target.passthroughProgram = blindSpotDewarpGlEngine.passthroughProgram;
                                target.fpLocatePassthroughUniformLocations();
                            }
                            target.previewW = blindSpotDewarpGlEngine.previewW;
                            target.previewH = blindSpotDewarpGlEngine.previewH;
                            target.cameraTexId = blindSpotDewarpGlEngine.cameraTexId;
                            ArraysKt.copyInto$default(blindSpotDewarpGlEngine.texMatrix, target.texMatrix, 0, 0, 0, 14, (Object) null);
                            boolean zFpPaintViewportLocked = target.fpPaintViewportLocked(blindSpotDewarpGlEngine.eglDisplay, eGLSurface, blindSpotRenderSpec);
                            EGLDisplay eGLDisplay = blindSpotDewarpGlEngine.eglDisplay;
                            EGLSurface eGLSurface2 = blindSpotDewarpGlEngine.eglSurface;
                            if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, blindSpotDewarpGlEngine.eglContext)) {
                                obj = Result.constructor-impl(Boolean.valueOf(zFpPaintViewportLocked));
                            } else {
                                throw new IllegalStateException("Check failed.");
                            }
                        } catch (Throwable th) {
                            EGLDisplay eGLDisplay2 = blindSpotDewarpGlEngine.eglDisplay;
                            EGLSurface eGLSurface3 = blindSpotDewarpGlEngine.eglSurface;
                            if (!EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface3, eGLSurface3, blindSpotDewarpGlEngine.eglContext)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = false;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        Intrinsics.checkNotNull(next);
                        blindSpotDewarpGlEngine.fpDestroyOutLocked(next);
                        next.setFailed(true);
                        blindSpotDewarpGlEngine.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                BlindSpotDewarpGlEngine.drawOutputsLocked$lambda$10(this.f$0, next);
                            }
                        });
                    } else if (next.getNotified() != surfaceTexture2) {
                        next.fpAssignNotified(surfaceTexture2);
                        blindSpotDewarpGlEngine.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda4
                            @Override // java.lang.Runnable
                            public final void run() {
                                BlindSpotDewarpGlEngine.drawOutputsLocked$lambda$11(this.f$0, next, surfaceTexture2, blindSpotDewarpGlEngine, blindSpotSide);
                            }
                        });
                    }
                }
            }
            blindSpotDewarpGlEngine = this;
            surfaceTexture2 = surfaceTexture;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drawOutputsLocked$lambda$10(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, Output output) {
        Function0<Unit> function0;
        if (blindSpotDewarpGlEngine.output != output || (function0 = blindSpotDewarpGlEngine.onSharedFailure) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drawOutputsLocked$lambda$11(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, Output output, SurfaceTexture surfaceTexture, BlindSpotDewarpGlEngine blindSpotDewarpGlEngine2, BlindSpotSide blindSpotSide) {
        Function0<Unit> function0;
        if (blindSpotDewarpGlEngine.output == output && surfaceTexture == blindSpotDewarpGlEngine2.cameraSurfaceTexture && blindSpotDewarpGlEngine.blindSpotSpec.fpFetchLiveSide() == blindSpotSide) {
            Function1<? super SurfaceTexture, Boolean> function1 = blindSpotDewarpGlEngine2.acceptsInput;
            if ((function1 == null || ((Boolean) function1.invoke(surfaceTexture)).booleanValue()) && (function0 = blindSpotDewarpGlEngine.onSharedFrame) != null) {
                function0.invoke();
            }
        }
    }

    public final void setCallbacks(Function3<? super SurfaceTexture, ? super Integer, ? super Integer, Unit> onAvailable, Function2<? super Integer, ? super Integer, Unit> onSizeChanged, Function0<Unit> onDestroyed, Function1<? super SurfaceTexture, Unit> onFrameUpdated, Function0<Unit> onUnavailable) {
        Intrinsics.checkNotNullParameter(onAvailable, "onAvailable");
        Intrinsics.checkNotNullParameter(onSizeChanged, "onSizeChanged");
        Intrinsics.checkNotNullParameter(onDestroyed, "onDestroyed");
        Intrinsics.checkNotNullParameter(onFrameUpdated, "onFrameUpdated");
        Intrinsics.checkNotNullParameter(onUnavailable, "onUnavailable");
        this.onCameraSurfaceReady = onAvailable;
        this.onViewportSizeChanged = onSizeChanged;
        this.onCameraSurfaceDestroyed = onDestroyed;
        this.onFrameRendered = onFrameUpdated;
        this.onGlUnavailable = onUnavailable;
    }

    public final SurfaceTexture currentCameraSurfaceTexture() {
        if (this.glReady) {
            return this.cameraSurfaceTexture;
        }
        return null;
    }

    /* JADX INFO: renamed from: fpActiveViewportSpan, reason: from getter */
    public final int getViewportW() {
        return this.viewportW;
    }

    /* JADX INFO: renamed from: fpActiveViewportTall, reason: from getter */
    public final int getViewportH() {
        return this.viewportH;
    }

    public final boolean fpHoldsLiveSess() {
        return (this.glHandler == null && this.output == null) ? false : true;
    }

    public final void setCameraFrameSize(int w, int h) {
        if (w <= 0 || h <= 0) {
            return;
        }
        if (this.previewW == w && this.previewH == h) {
            return;
        }
        this.previewW = w;
        this.previewH = h;
        requestRedraw();
    }

    public final void updateBlindSpotSpec(BlindSpotRenderSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.blindSpotSpec = spec;
        BlindSpotGlVisualKey blindSpotGlVisualKeyFpToGlVisualTok = BlindSpotDewarpGlViewKt.fpToGlVisualTok(spec);
        if (Intrinsics.areEqual(blindSpotGlVisualKeyFpToGlVisualTok, this.lastGlVisualKey)) {
            return;
        }
        this.lastGlVisualKey = blindSpotGlVisualKeyFpToGlVisualTok;
        requestRedraw();
    }

    public final void renewCameraInput(final SurfaceTexture previous) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        final Handler handler = this.glHandler;
        if (handler == null) {
            return;
        }
        final int i = this.sessionSeq.get();
        handler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotDewarpGlEngine.renewCameraInput$lambda$12(this.f$0, i, previous, handler);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renewCameraInput$lambda$12(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, int i, SurfaceTexture surfaceTexture, Handler handler) {
        if (blindSpotDewarpGlEngine.glReady && i == blindSpotDewarpGlEngine.sessionSeq.get() && blindSpotDewarpGlEngine.cameraSurfaceTexture == surfaceTexture) {
            surfaceTexture.setOnFrameAvailableListener(null);
            surfaceTexture.release();
            blindSpotDewarpGlEngine.cameraSurfaceTexture = null;
            blindSpotDewarpGlEngine.pendingCameraFrame.set(false);
            blindSpotDewarpGlEngine.hasEverDrawnFrame = false;
            GLES20.glDeleteTextures(1, new int[]{blindSpotDewarpGlEngine.cameraTexId}, 0);
            blindSpotDewarpGlEngine.fpBootOuterLensTexture();
            publishCameraInput$default(blindSpotDewarpGlEngine, i, handler, false, 4, null);
        }
    }

    public final void fpOpOnViewportResized(int i, int i2) {
        this.viewportW = RangesKt.coerceAtLeast(i, 1);
        this.viewportH = RangesKt.coerceAtLeast(i2, 1);
        Function2<? super Integer, ? super Integer, Unit> function2 = this.onViewportSizeChanged;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(this.viewportW), Integer.valueOf(this.viewportH));
        }
        requestRedraw();
    }

    private final void fpQueueCoalescedPaint() {
        Handler handler = this.glHandler;
        if (handler != null && this.renderScheduled.compareAndSet(false, true)) {
            handler.post(this.renderTickRunnable);
        }
    }

    private final void requestRedraw() {
        BlindSpotDewarpGlEngine blindSpotDewarpGlEngine = this.source;
        if (blindSpotDewarpGlEngine == null) {
            this.pendingSpecRedraw.set(true);
            fpQueueCoalescedPaint();
        } else if (this.output != null) {
            blindSpotDewarpGlEngine.requestRedraw();
        }
    }

    public final void fpLaunchGlSess(final Object obj, int i, int i2) {
        Intrinsics.checkNotNullParameter(obj, "nativeWindow");
        fpHaltGlSess(180L);
        this.viewportW = RangesKt.coerceAtLeast(i, 1);
        this.viewportH = RangesKt.coerceAtLeast(i2, 1);
        BlindSpotDewarpGlEngine blindSpotDewarpGlEngine = this.source;
        if (blindSpotDewarpGlEngine != null) {
            final Output output = new Output(this, obj);
            this.output = output;
            if (blindSpotDewarpGlEngine.canShare) {
                blindSpotDewarpGlEngine.outputs.add(output);
                blindSpotDewarpGlEngine.requestRedraw();
                return;
            } else {
                this.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BlindSpotDewarpGlEngine.startGlSession$lambda$15$lambda$14(this.f$0, output);
                    }
                });
                return;
            }
        }
        final int iIncrementAndGet = this.sessionSeq.incrementAndGet();
        HandlerThread handlerThread = new HandlerThread("zcarplay-blindspot-gl", -1);
        handlerThread.start();
        final Handler handler = new Handler(handlerThread.getLooper());
        this.glThread = handlerThread;
        this.glHandler = handler;
        this.cachedMeshKey = null;
        this.hasEverDrawnFrame = false;
        this.perfWindowStartMs = 0L;
        this.perfLastFrameMs = 0L;
        this.perfFrameCount = 0;
        this.perfMaxIntervalMs = 0L;
        this.perfMaxDrawMs = 0L;
        this.perfLoggedForSession = false;
        this.pendingCameraFrame.set(false);
        this.pendingSpecRedraw.set(false);
        this.renderScheduled.set(false);
        handler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotDewarpGlEngine.startGlSession$lambda$18(iIncrementAndGet, this, obj, handler);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startGlSession$lambda$15$lambda$14(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, Output output) {
        Function0<Unit> function0;
        if (blindSpotDewarpGlEngine.output != output || (function0 = blindSpotDewarpGlEngine.onSharedFailure) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startGlSession$lambda$18(final int i, final BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, Object obj, Handler handler) {
        if (i != blindSpotDewarpGlEngine.sessionSeq.get()) {
            return;
        }
        if (!blindSpotDewarpGlEngine.fpBootEglAndShaders(obj)) {
            blindSpotDewarpGlEngine.fpDropEglResources();
            blindSpotDewarpGlEngine.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotDewarpGlEngine.startGlSession$lambda$18$lambda$17(i, blindSpotDewarpGlEngine);
                }
            });
        } else {
            blindSpotDewarpGlEngine.fpPublishLensIn(i, handler, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startGlSession$lambda$18$lambda$17(int i, BlindSpotDewarpGlEngine blindSpotDewarpGlEngine) {
        Function0<Unit> function0;
        if (i != blindSpotDewarpGlEngine.sessionSeq.get() || (function0 = blindSpotDewarpGlEngine.onGlUnavailable) == null) {
            return;
        }
        function0.invoke();
    }

    static /* synthetic */ void publishCameraInput$default(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, int i, Handler handler, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        blindSpotDewarpGlEngine.fpPublishLensIn(i, handler, z);
    }

    private final void fpPublishLensIn(final int i, Handler handler, boolean z) {
        Function3<? super SurfaceTexture, ? super Integer, ? super Integer, Unit> function3;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(this.cameraTexId);
        this.cameraSurfaceTexture = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda7
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                BlindSpotDewarpGlEngine.publishCameraInput$lambda$19(this.f$0, i, surfaceTexture, surfaceTexture2);
            }
        }, handler);
        this.glReady = true;
        if (z && !this.skipInitialClear) {
            fpSketchPurgeSliceLocked();
        }
        if (this.directSurfaceCallback) {
            if (this.glReady && i == this.sessionSeq.get() && this.cameraSurfaceTexture == surfaceTexture && (function3 = this.onCameraSurfaceReady) != null) {
                function3.invoke(surfaceTexture, Integer.valueOf(this.viewportW), Integer.valueOf(this.viewportH));
                return;
            }
            return;
        }
        this.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotDewarpGlEngine.publishCameraInput$lambda$20(this.f$0, i, surfaceTexture);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void publishCameraInput$lambda$19(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, int i, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        if (blindSpotDewarpGlEngine.glReady && i == blindSpotDewarpGlEngine.sessionSeq.get() && blindSpotDewarpGlEngine.cameraSurfaceTexture == surfaceTexture) {
            blindSpotDewarpGlEngine.pendingCameraFrame.set(true);
            blindSpotDewarpGlEngine.fpQueueCoalescedPaint();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void publishCameraInput$lambda$20(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, int i, SurfaceTexture surfaceTexture) {
        Function3<? super SurfaceTexture, ? super Integer, ? super Integer, Unit> function3;
        if (blindSpotDewarpGlEngine.glReady && i == blindSpotDewarpGlEngine.sessionSeq.get() && blindSpotDewarpGlEngine.cameraSurfaceTexture == surfaceTexture && (function3 = blindSpotDewarpGlEngine.onCameraSurfaceReady) != null) {
            function3.invoke(surfaceTexture, Integer.valueOf(blindSpotDewarpGlEngine.viewportW), Integer.valueOf(blindSpotDewarpGlEngine.viewportH));
        }
    }

    public static /* synthetic */ void stopGlSession$default(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        blindSpotDewarpGlEngine.fpHaltGlSess(j);
    }

    public final void fpHaltGlSess(long j) {
        Function0<Unit> function0;
        this.sessionSeq.incrementAndGet();
        BlindSpotDewarpGlEngine blindSpotDewarpGlEngine = this.source;
        if (blindSpotDewarpGlEngine != null) {
            Output output = this.output;
            this.output = null;
            if (output != null) {
                blindSpotDewarpGlEngine.fpDropOut(output, j);
                return;
            }
            return;
        }
        boolean z = this.glReady || this.glHandler != null;
        this.glReady = false;
        if (z && (function0 = this.onCameraSurfaceDestroyed) != null) {
            function0.invoke();
        }
        Handler handler = this.glHandler;
        final HandlerThread handlerThread = this.glThread;
        this.glHandler = null;
        this.glThread = null;
        if (handler == null || handlerThread == null) {
            fpDropEglResources();
            return;
        }
        if (j > 0) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            Runnable runnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotDewarpGlEngine.stopGlSession$lambda$23(this.f$0, countDownLatch, handlerThread);
                }
            };
            if (handler.postAtFrontOfQueue(runnable) || handler.post(runnable)) {
                try {
                    Result.Companion companion = Result.Companion;
                    BlindSpotDewarpGlEngine blindSpotDewarpGlEngine2 = this;
                    Result.constructor-impl(Boolean.valueOf(countDownLatch.await(j, TimeUnit.MILLISECONDS)));
                    return;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                    return;
                }
            }
            return;
        }
        handler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlEngine$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotDewarpGlEngine.stopGlSession$lambda$26(this.f$0, handlerThread);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopGlSession$lambda$23(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, CountDownLatch countDownLatch, HandlerThread handlerThread) {
        try {
            blindSpotDewarpGlEngine.fpDropEglResources();
        } finally {
            try {
                Result.Companion companion = Result.Companion;
                Result.constructor-impl(Boolean.valueOf(handlerThread.quitSafely()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            countDownLatch.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopGlSession$lambda$26(BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, HandlerThread handlerThread) {
        blindSpotDewarpGlEngine.fpDropEglResources();
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(handlerThread.quitSafely()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final boolean fpBootEglAndShaders(Object obj) {
        Unit unit;
        EGLConfig eGLConfig;
        try {
            if ((obj instanceof Surface) && !((Surface) obj).isValid()) {
                return false;
            }
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            if (Intrinsics.areEqual(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
                return false;
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                return false;
            }
            Intrinsics.checkNotNull(eGLDisplayEglGetDisplay);
            this.eglDisplay = eGLDisplayEglGetDisplay;
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            if (!EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) || iArr2[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
                return false;
            }
            this.config = eGLConfig;
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
            if (eGLContextEglCreateContext != null && !Intrinsics.areEqual(eGLContextEglCreateContext, EGL14.EGL_NO_CONTEXT)) {
                this.eglContext = eGLContextEglCreateContext;
                EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfig, obj, new int[]{12344}, 0);
                if (eGLSurfaceEglCreateWindowSurface != null && !Intrinsics.areEqual(eGLSurfaceEglCreateWindowSurface, EGL14.EGL_NO_SURFACE)) {
                    this.eglSurface = eGLSurfaceEglCreateWindowSurface;
                    if (!EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext)) {
                        return false;
                    }
                    int iFpComposeProgram = BlindSpotGlShaderUtils.INSTANCE.fpComposeProgram(BlindSpotGlShaderUtils.VERTEX_SHADER_DEWARP_MESH, BlindSpotGlShaderUtils.FRAGMENT_SHADER_DEWARP_MESH);
                    this.dewarpProgram = iFpComposeProgram;
                    if (iFpComposeProgram == 0) {
                        return false;
                    }
                    fpLocateDewarpUniformLocations();
                    fpBootOuterLensTexture();
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            try {
                Result.Companion companion = Result.Companion;
                PluginRuntimeHost pluginRuntimeHost = this.host;
                if (pluginRuntimeHost != null) {
                    pluginRuntimeHost.log(TAG, "EGL init unavailable: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            return false;
        }
    }

    private final void fpBootOuterLensTexture() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        this.cameraTexId = i;
        GLES20.glBindTexture(36197, i);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        Matrix.setIdentityM(this.texMatrix, 0);
    }

    private final boolean fpGuardPassthroughProgramLocked() {
        if (this.passthroughProgram != 0) {
            return true;
        }
        int iFpComposeProgram = BlindSpotGlShaderUtils.INSTANCE.fpComposeProgram(BlindSpotGlShaderUtils.VERTEX_SHADER, BlindSpotGlShaderUtils.FRAGMENT_SHADER_PASSTHROUGH);
        this.passthroughProgram = iFpComposeProgram;
        if (iFpComposeProgram == 0) {
            return false;
        }
        fpLocatePassthroughUniformLocations();
        return true;
    }

    private final void fpLocatePassthroughUniformLocations() {
        this.ptPosLoc = GLES20.glGetAttribLocation(this.passthroughProgram, "aPosition");
        this.ptUvLoc = GLES20.glGetAttribLocation(this.passthroughProgram, "aScreenUv");
        this.ptTexMatrixLoc = GLES20.glGetUniformLocation(this.passthroughProgram, "uTexMatrix");
        this.ptToneLoc = GLES20.glGetUniformLocation(this.passthroughProgram, "uHudTone");
        this.ptHudRadiusLoc = GLES20.glGetUniformLocation(this.passthroughProgram, "uHudRadius");
        this.ptViewSizeLoc = GLES20.glGetUniformLocation(this.passthroughProgram, "uViewSize");
        this.ptDispSizeLoc = GLES20.glGetUniformLocation(this.passthroughProgram, "uDispSize");
        this.ptRotationLoc = GLES20.glGetUniformLocation(this.passthroughProgram, "uRotation");
        this.ptFlipXLoc = GLES20.glGetUniformLocation(this.passthroughProgram, "uFlipX");
    }

    private final void fpLocateDewarpUniformLocations() {
        this.dwPosLoc = GLES20.glGetAttribLocation(this.dewarpProgram, "aPosition");
        this.dwScreenUvLoc = GLES20.glGetAttribLocation(this.dewarpProgram, "aScreenUv");
        this.dwImgUvLoc = GLES20.glGetAttribLocation(this.dewarpProgram, "aImgUv");
        this.dwValidLoc = GLES20.glGetAttribLocation(this.dewarpProgram, "aValid");
        this.dwTexMatrixLoc = GLES20.glGetUniformLocation(this.dewarpProgram, "uTexMatrix");
        this.dwToneLoc = GLES20.glGetUniformLocation(this.dewarpProgram, "uHudTone");
        this.dwIsPipLoc = GLES20.glGetUniformLocation(this.dewarpProgram, "uIsPip");
        this.dwPipHighlightLoc = GLES20.glGetUniformLocation(this.dewarpProgram, "uPipHighlight");
        this.dwVpSizePxLoc = GLES20.glGetUniformLocation(this.dewarpProgram, "uVpSizePx");
        this.dwCornerRadiusPxLoc = GLES20.glGetUniformLocation(this.dewarpProgram, "uCornerRadiusPx");
        this.dwBorderPxLoc = GLES20.glGetUniformLocation(this.dewarpProgram, "uBorderPx");
    }

    private final void fpSketchPurgeSliceLocked() {
        if (Intrinsics.areEqual(this.eglDisplay, EGL14.EGL_NO_DISPLAY) || Intrinsics.areEqual(this.eglSurface, EGL14.EGL_NO_SURFACE)) {
            return;
        }
        GLES20.glDisable(3089);
        GLES20.glViewport(0, 0, RangesKt.coerceAtLeast(this.viewportW, 1), RangesKt.coerceAtLeast(this.viewportH, 1));
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        EGL14.eglSwapBuffers(this.eglDisplay, this.eglSurface);
    }

    private final boolean fpSketchSliceLocked(boolean z) {
        boolean zFpPaintViewportLocked = false;
        if (!Intrinsics.areEqual(this.eglDisplay, EGL14.EGL_NO_DISPLAY) && !Intrinsics.areEqual(this.eglSurface, EGL14.EGL_NO_SURFACE)) {
            SurfaceTexture surfaceTexture = this.cameraSurfaceTexture;
            if (surfaceTexture == null) {
                return false;
            }
            if (z) {
                try {
                    surfaceTexture.updateTexImage();
                    surfaceTexture.getTransformMatrix(this.texMatrix);
                } catch (RuntimeException unused) {
                    return false;
                }
            } else if (!this.hasEverDrawnFrame) {
                return false;
            }
            BlindSpotRenderSpec blindSpotRenderSpec = this.blindSpotSpec;
            Function1<? super SurfaceTexture, Boolean> function1 = this.acceptsInput;
            if (function1 != null && !((Boolean) function1.invoke(surfaceTexture)).booleanValue()) {
                return false;
            }
            zFpPaintViewportLocked = fpPaintViewportLocked(this.eglDisplay, this.eglSurface, blindSpotRenderSpec);
            if (zFpPaintViewportLocked) {
                if (z) {
                    this.hasEverDrawnFrame = true;
                }
                if (blindSpotRenderSpec.fpFetchLiveSide() == this.blindSpotSpec.fpFetchLiveSide()) {
                    Function1<? super SurfaceTexture, Boolean> function2 = this.acceptsInput;
                    if (function2 != null && !((Boolean) function2.invoke(surfaceTexture)).booleanValue()) {
                        return zFpPaintViewportLocked;
                    }
                    fpSketchOutputsLocked(surfaceTexture, blindSpotRenderSpec.fpFetchLiveSide());
                }
            }
        }
        return zFpPaintViewportLocked;
    }

    private final boolean fpPaintViewportLocked(EGLDisplay eGLDisplay, EGLSurface eGLSurface, BlindSpotRenderSpec blindSpotRenderSpec) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.viewportW, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.viewportH, 1);
        BlindSpotViewportRect blindSpotViewportRectFpDeriveEffectiveStageViewport = BlindSpotDewarpGlViewKt.fpDeriveEffectiveStageViewport(iCoerceAtLeast, iCoerceAtLeast2, blindSpotRenderSpec.fpFetchDashCenterFit169());
        GLES20.glDisable(3089);
        GLES20.glViewport(0, 0, iCoerceAtLeast, iCoerceAtLeast2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, blindSpotRenderSpec.fpFetchHudProjection() ? 0.0f : 1.0f);
        GLES20.glClear(16384);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.cameraTexId);
        if (blindSpotRenderSpec.fpFetchFisheyeDewarpEnabled()) {
            fpSketchSideZoneDewarpLocked(iCoerceAtLeast, iCoerceAtLeast2, blindSpotViewportRectFpDeriveEffectiveStageViewport, blindSpotRenderSpec);
        } else if (!fpSketchPlainInViewportLocked(iCoerceAtLeast2, blindSpotViewportRectFpDeriveEffectiveStageViewport, blindSpotRenderSpec)) {
            return false;
        }
        return EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
    }

    private final boolean fpSketchPlainInViewportLocked(int i, BlindSpotViewportRect blindSpotViewportRect, BlindSpotRenderSpec blindSpotRenderSpec) {
        BlindSpotSideCalibration blindSpotSideCalibrationFpFetchCalibration = blindSpotRenderSpec.fpFetchCalibration();
        if (!fpGuardPassthroughProgramLocked()) {
            return false;
        }
        Pair<Float, Float> pairFpDerivePlainPanelDim = BlindSpotDewarpGlViewKt.fpDerivePlainPanelDim(blindSpotViewportRect.getWidth(), blindSpotViewportRect.getHeight(), this.previewW, this.previewH, blindSpotSideCalibrationFpFetchCalibration.getRotationDegrees(), blindSpotSideCalibrationFpFetchCalibration.getZoom());
        float fFloatValue = ((Number) pairFpDerivePlainPanelDim.component1()).floatValue();
        float fFloatValue2 = ((Number) pairFpDerivePlainPanelDim.component2()).floatValue();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i - blindSpotViewportRect.getBottom(), 0);
        GLES20.glDisable(3042);
        GLES20.glViewport(blindSpotViewportRect.getLeft(), iCoerceAtLeast, blindSpotViewportRect.getWidth(), blindSpotViewportRect.getHeight());
        GLES20.glUseProgram(this.passthroughProgram);
        GLES20.glUniformMatrix4fv(this.ptTexMatrixLoc, 1, false, this.texMatrix, 0);
        GLES20.glUniform2f(this.ptToneLoc, blindSpotRenderSpec.fpFetchOutTone().fpFetchContrast() / 100.0f, blindSpotRenderSpec.fpFetchOutTone().fpFetchSaturation() / 100.0f);
        GLES20.glUniform1f(this.ptHudRadiusLoc, blindSpotRenderSpec.fpFetchHudProjection() ? BlindSpotHudProjectionLayoutKt.fpSideZoneHudRadius(blindSpotViewportRect.getWidth(), blindSpotViewportRect.getHeight()) : 0.0f);
        GLES20.glUniform2f(this.ptViewSizeLoc, blindSpotViewportRect.getWidth(), blindSpotViewportRect.getHeight());
        GLES20.glUniform2f(this.ptDispSizeLoc, fFloatValue, fFloatValue2);
        GLES20.glUniform1i(this.ptRotationLoc, BlindSpotPrefsKt.fpCanonSideZoneRotationDegrees(blindSpotSideCalibrationFpFetchCalibration.getRotationDegrees()));
        GLES20.glUniform1f(this.ptFlipXLoc, blindSpotSideCalibrationFpFetchCalibration.fpFetchHorizontalFlip() ? -1.0f : 1.0f);
        fpWireQuadAndSketch(this.ptPosLoc, this.ptUvLoc);
        return true;
    }

    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    private final void fpSketchSideZoneDewarpLocked(int i, int i2, BlindSpotViewportRect blindSpotViewportRect, BlindSpotRenderSpec blindSpotRenderSpec) {
        BlindSpotViewportRect blindSpotViewportRect2;
        BlindSpotPipRect blindSpotPipRectFpDeriveSideZonePipRect;
        ?? r14;
        float fCoerceIn;
        boolean zFpVerifyRhSide = blindSpotRenderSpec.fpVerifyRhSide();
        BlindSpotSideCalibration blindSpotSideCalibrationFpFetchCalibration = blindSpotRenderSpec.fpFetchCalibration();
        int iFpCanonSideZoneRotationDegrees = BlindSpotPrefsKt.fpCanonSideZoneRotationDegrees(blindSpotSideCalibrationFpFetchCalibration.getRotationDegrees());
        float fCoerceIn2 = RangesKt.coerceIn(blindSpotSideCalibrationFpFetchCalibration.getZoom(), 0.75f, 1.6f);
        float fCoerceIn3 = RangesKt.coerceIn(blindSpotSideCalibrationFpFetchCalibration.fpFetchPitchDeg(), -18.0f, 18.0f);
        if (blindSpotRenderSpec.fpFetchEffectivePipVisible()) {
            blindSpotViewportRect2 = blindSpotViewportRect;
            blindSpotPipRectFpDeriveSideZonePipRect = BlindSpotDewarpGlViewKt.fpDeriveSideZonePipRect(blindSpotViewportRect2, blindSpotSideCalibrationFpFetchCalibration.fpFetchPipNormX(), blindSpotSideCalibrationFpFetchCalibration.fpFetchPipNormY(), blindSpotSideCalibrationFpFetchCalibration.fpFetchPipSpanFraction(), blindSpotRenderSpec.fpFetchHudProjection());
        } else {
            blindSpotViewportRect2 = blindSpotViewportRect;
            blindSpotPipRectFpDeriveSideZonePipRect = null;
        }
        BlindSpotPipRect blindSpotPipRect = blindSpotPipRectFpDeriveSideZonePipRect;
        int iCoerceAtLeast = blindSpotPipRect != null ? RangesKt.coerceAtLeast(MathKt.roundToInt(blindSpotPipRect.width()), 16) : 0;
        int iCoerceAtLeast2 = blindSpotPipRect != null ? RangesKt.coerceAtLeast(MathKt.roundToInt(blindSpotPipRect.height()), 16) : 0;
        MeshCacheKey meshCacheKey = this.cachedMeshKey;
        if (meshCacheKey != null && meshCacheKey.fpFetchEffW() == blindSpotViewportRect2.getWidth() && meshCacheKey.fpFetchEffH() == blindSpotViewportRect2.getHeight() && meshCacheKey.fpFetchPipW() == iCoerceAtLeast && meshCacheKey.fpFetchPipH() == iCoerceAtLeast2 && meshCacheKey.fpFetchPreviewW() == this.previewW && meshCacheKey.fpFetchPreviewH() == this.previewH && meshCacheKey.fpVerifyRh() == zFpVerifyRhSide && meshCacheKey.fpFetchEffectivePipVisible() == blindSpotRenderSpec.fpFetchEffectivePipVisible() && meshCacheKey.fpFetchSensorRot() == iFpCanonSideZoneRotationDegrees && meshCacheKey.fpFetchHorizontalFlip() == blindSpotSideCalibrationFpFetchCalibration.fpFetchHorizontalFlip() && meshCacheKey.getZoom() == fCoerceIn2 && meshCacheKey.fpFetchPitchDeg() == fCoerceIn3) {
            r14 = 0;
        } else {
            r14 = 0;
            MeshCacheKey meshCacheKey2 = new MeshCacheKey(blindSpotViewportRect2.getWidth(), blindSpotViewportRect2.getHeight(), iCoerceAtLeast, iCoerceAtLeast2, this.previewW, this.previewH, zFpVerifyRhSide, blindSpotRenderSpec.fpFetchEffectivePipVisible(), iFpCanonSideZoneRotationDegrees, blindSpotSideCalibrationFpFetchCalibration.fpFetchHorizontalFlip(), fCoerceIn2, fCoerceIn3);
            fpOpRebuildDewarpMeshesLocked(meshCacheKey2);
            this.cachedMeshKey = meshCacheKey2;
        }
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(i2 - blindSpotViewportRect2.getBottom(), (int) r14);
        GLES20.glDisable(3042);
        GLES20.glViewport(blindSpotViewportRect2.getLeft(), iCoerceAtLeast3, blindSpotViewportRect2.getWidth(), blindSpotViewportRect2.getHeight());
        GLES20.glUseProgram(this.dewarpProgram);
        GLES20.glUniform2f(this.dwToneLoc, blindSpotRenderSpec.fpFetchOutTone().fpFetchContrast() / 100.0f, blindSpotRenderSpec.fpFetchOutTone().fpFetchSaturation() / 100.0f);
        GLES20.glUniformMatrix4fv(this.dwTexMatrixLoc, 1, r14, this.texMatrix, r14);
        GLES20.glUniform1i(this.dwIsPipLoc, r14);
        GLES20.glUniform1i(this.dwPipHighlightLoc, r14);
        GLES20.glUniform2f(this.dwVpSizePxLoc, blindSpotViewportRect2.getWidth(), blindSpotViewportRect2.getHeight());
        GLES20.glUniform1f(this.dwCornerRadiusPxLoc, blindSpotRenderSpec.fpFetchHudProjection() ? BlindSpotHudProjectionLayoutKt.fpSideZoneHudRadius(blindSpotViewportRect2.getWidth(), blindSpotViewportRect2.getHeight()) : 0.0f);
        GLES20.glUniform1f(this.dwBorderPxLoc, 0.0f);
        fpWireMeshAndSketch(this.mainMeshBuffer);
        if (blindSpotPipRect == null || iCoerceAtLeast <= 0 || iCoerceAtLeast2 <= 0) {
            return;
        }
        int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(blindSpotPipRect.getLeft()), (int) r14, RangesKt.coerceAtLeast(i - iCoerceAtLeast, (int) r14));
        int iCoerceIn2 = RangesKt.coerceIn(i2 - MathKt.roundToInt(blindSpotPipRect.getBottom()), (int) r14, RangesKt.coerceAtLeast(i2 - iCoerceAtLeast2, (int) r14));
        float fMin = Math.min(iCoerceAtLeast, iCoerceAtLeast2) * 0.18f;
        float fCoerceIn4 = RangesKt.coerceIn(this.density * 12.0f, Math.min(8.0f, fMin), fMin);
        if (blindSpotRenderSpec.fpFetchHudProjection()) {
            fCoerceIn = RangesKt.coerceIn(Math.min(iCoerceAtLeast, iCoerceAtLeast2) * 0.025f, 1.0f, 2.0f);
        } else if (blindSpotRenderSpec.fpFetchPipDragHighlight()) {
            fCoerceIn = RangesKt.coerceIn(this.density * 2.6f, 2.2f, 4.2f);
        } else {
            fCoerceIn = RangesKt.coerceIn(this.density * 1.6f, 1.5f, 3.0f);
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glViewport(iCoerceIn, iCoerceIn2, iCoerceAtLeast, iCoerceAtLeast2);
        GLES20.glUniform1i(this.dwIsPipLoc, 1);
        GLES20.glUniform1i(this.dwPipHighlightLoc, blindSpotRenderSpec.fpFetchPipDragHighlight() ? 1 : 0);
        GLES20.glUniform2f(this.dwVpSizePxLoc, iCoerceAtLeast, iCoerceAtLeast2);
        GLES20.glUniform1f(this.dwCornerRadiusPxLoc, fCoerceIn4);
        GLES20.glUniform1f(this.dwBorderPxLoc, fCoerceIn);
        fpWireMeshAndSketch(this.pipMeshBuffer);
        GLES20.glDisable(3042);
    }

    private final void fpOpRebuildDewarpMeshesLocked(MeshCacheKey meshCacheKey) {
        float fCoerceAtLeast = (RangesKt.coerceAtLeast(meshCacheKey.fpFetchPreviewW(), 1) / RangesKt.coerceAtLeast(meshCacheKey.fpFetchPreviewH(), 1)) * FOCAL_NORM_X;
        double dFpFetchPitchDeg = ((double) meshCacheKey.fpFetchPitchDeg()) * 0.017453292519943295d;
        float fCoerceIn = RangesKt.coerceIn(((float) Math.tan(dFpFetchPitchDeg)) + BASE_DY_CENTER, -0.25f, 0.95f);
        double d = ((meshCacheKey.fpVerifyRh() ? MAIN_YAW_DEG : -53.0d) * 3.141592653589793d) / 180.0d;
        float f = BASE_TAN_HALF_H;
        float zoom = f / meshCacheKey.getZoom();
        float fFpFetchEffH = zoom * (meshCacheKey.fpFetchEffH() / RangesKt.coerceAtLeast(meshCacheKey.fpFetchEffW(), 1));
        float f2 = meshCacheKey.fpFetchHorizontalFlip() ? 1.0f : -1.0f;
        float[] fArr = this.meshScratch;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        float f3 = COS_P0;
        float f4 = SIN_P0;
        BlindSpotDewarpGlViewKt.fpOpFillDewarpMeshVertices(fArr, fCos, fSin, f3, f4, zoom, fFpFetchEffH, fCoerceIn, f2, FOCAL_NORM_X, fCoerceAtLeast, meshCacheKey.fpFetchSensorRot());
        this.mainMeshBuffer.position(0);
        this.mainMeshBuffer.put(this.meshScratch);
        this.mainMeshBuffer.position(0);
        if (!meshCacheKey.fpFetchEffectivePipVisible() || meshCacheKey.fpFetchPipW() <= 0 || meshCacheKey.fpFetchPipH() <= 0) {
            return;
        }
        double d2 = ((meshCacheKey.fpVerifyRh() ? -50.0d : PIP_YAW_DEG) * 3.141592653589793d) / 180.0d;
        float fCoerceIn2 = f / RangesKt.coerceIn(meshCacheKey.getZoom(), 0.85f, 1.25f);
        BlindSpotDewarpGlViewKt.fpOpFillDewarpMeshVertices(this.meshScratch, (float) Math.cos(d2), (float) Math.sin(d2), f3, f4, fCoerceIn2, (meshCacheKey.fpFetchPipH() / RangesKt.coerceAtLeast(meshCacheKey.fpFetchPipW(), 1)) * fCoerceIn2, RangesKt.coerceIn(((float) Math.tan(dFpFetchPitchDeg * 0.6d)) + BASE_DY_CENTER, -0.15f, 0.9f), meshCacheKey.fpFetchHorizontalFlip() ? -1.0f : 1.0f, FOCAL_NORM_X, fCoerceAtLeast, meshCacheKey.fpFetchSensorRot());
        this.pipMeshBuffer.position(0);
        this.pipMeshBuffer.put(this.meshScratch);
        this.pipMeshBuffer.position(0);
    }

    private final void fpWireMeshAndSketch(FloatBuffer floatBuffer) {
        floatBuffer.position(0);
        GLES20.glEnableVertexAttribArray(this.dwPosLoc);
        FloatBuffer floatBuffer2 = floatBuffer;
        GLES20.glVertexAttribPointer(this.dwPosLoc, 2, 5126, false, 28, (Buffer) floatBuffer2);
        floatBuffer.position(2);
        GLES20.glEnableVertexAttribArray(this.dwScreenUvLoc);
        GLES20.glVertexAttribPointer(this.dwScreenUvLoc, 2, 5126, false, 28, (Buffer) floatBuffer2);
        floatBuffer.position(4);
        GLES20.glEnableVertexAttribArray(this.dwImgUvLoc);
        GLES20.glVertexAttribPointer(this.dwImgUvLoc, 2, 5126, false, 28, (Buffer) floatBuffer2);
        floatBuffer.position(6);
        GLES20.glEnableVertexAttribArray(this.dwValidLoc);
        GLES20.glVertexAttribPointer(this.dwValidLoc, 1, 5126, false, 28, (Buffer) floatBuffer2);
        this.meshIndexBuffer.position(0);
        GLES20.glDrawElements(4, BlindSpotDewarpGlViewKt.DEWARP_MESH_INDEX_COUNT, 5123, this.meshIndexBuffer);
        GLES20.glDisableVertexAttribArray(this.dwPosLoc);
        GLES20.glDisableVertexAttribArray(this.dwScreenUvLoc);
        GLES20.glDisableVertexAttribArray(this.dwImgUvLoc);
        GLES20.glDisableVertexAttribArray(this.dwValidLoc);
    }

    private final void fpWireQuadAndSketch(int i, int i2) {
        this.quadBuffer.position(0);
        GLES20.glEnableVertexAttribArray(i);
        GLES20.glVertexAttribPointer(i, 2, 5126, false, 16, (Buffer) this.quadBuffer);
        this.quadBuffer.position(2);
        GLES20.glEnableVertexAttribArray(i2);
        GLES20.glVertexAttribPointer(i2, 2, 5126, false, 16, (Buffer) this.quadBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i);
        GLES20.glDisableVertexAttribArray(i2);
    }

    private final void fpDropEglResources() {
        Unit unit;
        Unit unit2;
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotDewarpGlEngine blindSpotDewarpGlEngine = this;
            SurfaceTexture surfaceTexture = this.cameraSurfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.setOnFrameAvailableListener(null);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            BlindSpotDewarpGlEngine blindSpotDewarpGlEngine2 = this;
            SurfaceTexture surfaceTexture2 = this.cameraSurfaceTexture;
            if (surfaceTexture2 != null) {
                surfaceTexture2.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        this.cameraSurfaceTexture = null;
        this.hasEverDrawnFrame = false;
        this.config = null;
        if (Intrinsics.areEqual(this.eglDisplay, EGL14.EGL_NO_DISPLAY)) {
            return;
        }
        Iterator it = CollectionsKt.toList(this.windows.keySet()).iterator();
        while (it.hasNext()) {
            fpDestroyOutLocked((Output) it.next());
        }
        if (this.cameraTexId != 0) {
            try {
                Result.Companion companion5 = Result.Companion;
                BlindSpotDewarpGlEngine blindSpotDewarpGlEngine3 = this;
                GLES20.glDeleteTextures(1, new int[]{this.cameraTexId}, 0);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
            this.cameraTexId = 0;
        }
        if (this.passthroughProgram != 0) {
            try {
                Result.Companion companion7 = Result.Companion;
                BlindSpotDewarpGlEngine blindSpotDewarpGlEngine4 = this;
                GLES20.glDeleteProgram(this.passthroughProgram);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
            this.passthroughProgram = 0;
        }
        if (this.dewarpProgram != 0) {
            try {
                Result.Companion companion9 = Result.Companion;
                BlindSpotDewarpGlEngine blindSpotDewarpGlEngine5 = this;
                GLES20.glDeleteProgram(this.dewarpProgram);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th5));
            }
            this.dewarpProgram = 0;
        }
        try {
            Result.Companion companion11 = Result.Companion;
            BlindSpotDewarpGlEngine blindSpotDewarpGlEngine6 = this;
            Result.constructor-impl(Boolean.valueOf(EGL14.eglMakeCurrent(this.eglDisplay, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT)));
        } catch (Throwable th6) {
            Result.Companion companion12 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th6));
        }
        if (!Intrinsics.areEqual(this.eglSurface, EGL14.EGL_NO_SURFACE)) {
            try {
                Result.Companion companion13 = Result.Companion;
                BlindSpotDewarpGlEngine blindSpotDewarpGlEngine7 = this;
                Result.constructor-impl(Boolean.valueOf(EGL14.eglDestroySurface(this.eglDisplay, this.eglSurface)));
            } catch (Throwable th7) {
                Result.Companion companion14 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th7));
            }
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            Intrinsics.checkNotNullExpressionValue(eGLSurface, "EGL_NO_SURFACE");
            this.eglSurface = eGLSurface;
        }
        if (!Intrinsics.areEqual(this.eglContext, EGL14.EGL_NO_CONTEXT)) {
            try {
                Result.Companion companion15 = Result.Companion;
                BlindSpotDewarpGlEngine blindSpotDewarpGlEngine8 = this;
                Result.constructor-impl(Boolean.valueOf(EGL14.eglDestroyContext(this.eglDisplay, this.eglContext)));
            } catch (Throwable th8) {
                Result.Companion companion16 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th8));
            }
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
            this.eglContext = eGLContext;
        }
        try {
            Result.Companion companion17 = Result.Companion;
            BlindSpotDewarpGlEngine blindSpotDewarpGlEngine9 = this;
            Result.constructor-impl(Boolean.valueOf(EGL14.eglTerminate(this.eglDisplay)));
        } catch (Throwable th9) {
            Result.Companion companion18 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th9));
        }
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        Intrinsics.checkNotNullExpressionValue(eGLDisplay, "EGL_NO_DISPLAY");
        this.eglDisplay = eGLDisplay;
    }
}
