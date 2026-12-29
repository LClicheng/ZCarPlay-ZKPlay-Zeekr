package com.shilapi.xcertplay.media;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Process;
import android.view.Surface;
import com.shilapi.xcertplay.DiagnosticLog;
import com.shilapi.xcertplay.airplay.VideoCodec;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.VideoOutputSpec;
import com.zcplay.plugin.sdk.VideoSurfaceProcessor;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VideoDecoder.kt */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\n\b\u0000\u0018\u0000 ³\u00012\u00020\u0001:\u0004²\u0001³\u0001B»\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010U\u001a\u00020VJ\u0006\u0010`\u001a\u00020\fJ\u0016\u0010a\u001a\u00020\f2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020eJ\"\u0010f\u001a\u00020\f2\u0006\u0010g\u001a\u00020e2\b\b\u0002\u0010h\u001a\u00020\u00122\b\b\u0002\u0010i\u001a\u00020\u0012J\u0010\u0010j\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0016\u0010k\u001a\u00020l2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010m\u001a\u00020\tJ\u0016\u0010n\u001a\u00020\t2\u0006\u0010o\u001a\u00020l2\u0006\u0010p\u001a\u00020\u0012J\u000e\u0010t\u001a\u00020\t2\u0006\u0010p\u001a\u00020\u0012J\u0006\u0010u\u001a\u00020\fJ\b\u0010v\u001a\u00020\fH\u0016J\b\u0010w\u001a\u00020\fH\u0002J\u001c\u0010x\u001a\u00020\f2\u0006\u0010y\u001a\u00020\u000f2\n\u0010z\u001a\u00060^j\u0002`_H\u0002J\u0010\u0010|\u001a\u00020\f2\u0006\u0010}\u001a\u00020\tH\u0002J\b\u0010~\u001a\u00020\fH\u0002J\u0011\u0010\u007f\u001a\u00020\f2\u0007\u0010\u0080\u0001\u001a\u00020;H\u0002J\u0012\u0010\u0081\u0001\u001a\u00020\f2\u0007\u0010\u0082\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010\u0083\u0001\u001a\u00020\f2\u0007\u0010\u0082\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010\u0084\u0001\u001a\u00020\f2\u0007\u0010\u0082\u0001\u001a\u00020\u000fH\u0002J6\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u000f2\u000e\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020e0\u0089\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020?H\u0002JB\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u000f2\u000e\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020e0\u0089\u00012\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u008f\u0001\u001a\u00020\tH\u0002J\u0014\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u000f2\u0007\u0010\u0087\u0001\u001a\u00020\u000fH\u0002J\u0011\u0010\u0091\u0001\u001a\u00020\t2\u0006\u0010b\u001a\u000201H\u0002J\u0014\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000f2\u0007\u0010\u0087\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010\u0093\u0001\u001a\u0002012\u0007\u0010\u0087\u0001\u001a\u00020\u000fH\u0002J\u0013\u0010\u0094\u0001\u001a\u00020\u00122\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0002J\u0011\u0010\u0097\u0001\u001a\u00020\f2\u0006\u0010o\u001a\u00020lH\u0002J\u0013\u0010\u0098\u0001\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J%\u0010\u0099\u0001\u001a\u00020\f2\u0006\u0010g\u001a\u00020e2\u0007\u0010\u009a\u0001\u001a\u00020\u00122\t\b\u0002\u0010\u009b\u0001\u001a\u00020\u0012H\u0002J\u0012\u0010\u009c\u0001\u001a\u00020\f2\u0007\u0010\u0082\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u009d\u0001\u001a\u00020\fH\u0002J\u0012\u0010 \u0001\u001a\u00020\u00032\u0007\u0010¡\u0001\u001a\u00020\u0012H\u0002J\u0011\u0010¢\u0001\u001a\u00020\f2\u0006\u0010b\u001a\u000201H\u0002J$\u0010£\u0001\u001a\u00020\t2\u0006\u0010b\u001a\u0002012\u0007\u0010¤\u0001\u001a\u00020\u00032\b\u0010¥\u0001\u001a\u00030\u009f\u0001H\u0002J\u0013\u0010¦\u0001\u001a\u00020\f2\b\u0010§\u0001\u001a\u00030\u0086\u0001H\u0002J\u001b\u0010¨\u0001\u001a\u00020\f2\u0007\u0010©\u0001\u001a\u00020\u000f2\u0007\u0010z\u001a\u00030ª\u0001H\u0002J\t\u0010«\u0001\u001a\u00020\fH\u0002J\t\u0010¬\u0001\u001a\u00020\fH\u0002J\t\u0010\u00ad\u0001\u001a\u00020\fH\u0002J\t\u0010®\u0001\u001a\u00020\fH\u0002J\u0013\u0010¯\u0001\u001a\u00020\f2\b\u0010b\u001a\u0004\u0018\u000101H\u0002J\u001a\u0010°\u0001\u001a\u00020\f2\u0006\u0010W\u001a\u00020X2\u0007\u0010±\u0001\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020JX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020QX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020QX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020QX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020XX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010XX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020[X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\\\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010]\u001a\n\u0018\u00010^j\u0004\u0018\u0001`_X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010q\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\br\u0010sR\u000e\u0010{\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u009e\u0001\u001a\u00030\u009f\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006´\u0001"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoDecoder;", "Ljava/io/Closeable;", "streamType", "", "surface", "Landroid/view/Surface;", "width", "height", "preferSoftwareHevcDecoder", "", "requestKeyFrame", "Lkotlin/Function0;", "", "report", "Lkotlin/Function1;", "", "statsLabel", "pacingDelayNanos", "", "onExit", "operatingRate", "vendorLowLatency", "dedicatedOutputThread", "framesAtOnce", "lowLatencyDecoderFirst", "mtkDecoderTuningEnabled", "<init>", "(ILandroid/view/Surface;IIZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;JLkotlin/jvm/functions/Function1;IZZZZZ)V", "pacer", "Lcom/shilapi/xcertplay/media/FramePacer;", "pacingDelay", "Lcom/shilapi/xcertplay/media/PacingDelay;", "queuedPresentationUs", "", "queuedAtNanos", "queuedPaced", "", "queuedBeforePause", "recentPacedSlots", "", "queuedSlot", "lastQueuedNanos", "inputSizeHint", "resumedAtNanos", "lastQueuedLocalNanos", "queue", "Lcom/shilapi/xcertplay/media/VideoDecodeQueue;", "running", "decoder", "Landroid/media/MediaCodec;", "outputSurface", "frameProcessor", "Lcom/zcplay/plugin/sdk/VideoSurfaceProcessor;", "appliedSurfaceHookToken", "lastObservedSurfaceHookToken", "pluginRegistryListener", "parking", "Lcom/shilapi/xcertplay/media/ParkingOutput;", "lastConfig", "Lcom/shilapi/xcertplay/media/VideoJob$Config;", "renderedFrameLogged", "configuredRate", "maximumMtkMode", "Lcom/shilapi/xcertplay/media/MtkDecoderMode;", "configuredMtkMode", "configuredMtkCodec2LowLatency", "configuredVendorLowLatency", "lowLatencyDecoderRefused", "startedLowLatency", "startedPictureOrder", "submittedFrameLogged", "duplicateConfigLogged", "failureReports", "referenceChain", "Lcom/shilapi/xcertplay/media/VideoReferenceChain;", "backlogRecovery", "Lcom/shilapi/xcertplay/media/VideoBacklogRecovery;", "lastKeyFrameRequestNs", "stats", "Lcom/shilapi/xcertplay/media/VideoStats;", "liveReceived", "Ljava/util/concurrent/atomic/AtomicLong;", "liveRendered", "liveDecodeNanos", "liveDecodeSamples", "liveCounters", "Lcom/shilapi/xcertplay/media/LiveVideoCounters;", "thread", "Ljava/lang/Thread;", "outputThread", "outputLock", "Ljava/lang/Object;", "dequeuing", "outputFailure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "start", "configure", "codec", "Lcom/shilapi/xcertplay/airplay/VideoCodec;", "codecData", "", "submit", "nalus", "senderNanos", "arrivalNanos", "setSurface", "requestDetach", "Lcom/shilapi/xcertplay/media/SurfaceDetachRequest;", "park", "awaitDetach", "request", "deadlineNanos", "exited", "getExited", "()Z", "awaitExitUntil", "refreshPicture", "close", "run", "onJobFailure", "stage", "error", "videoOutputLowPriority", "syncVideoWorkerPriority", "visible", "runOutput", "configureDecoder", "config", "dropOperatingRate", "reason", "dropMtkTuning", "dropMtkCodec2LowLatency", "buildFormat", "Landroid/media/MediaFormat;", "mime", "csd", "", "attempt", "Lcom/shilapi/xcertplay/media/DecoderAttempt;", "mtkMode", "tryConfigure", "Lcom/shilapi/xcertplay/media/VideoDecoder$ConfiguredVideoDecoder;", "atOnce", "findLowLatencyDecoder", "listsPictureOrder", "softwareDecoderName", "createDecoder", "localTimeOf", "frame", "Lcom/shilapi/xcertplay/media/VideoJob$Frame;", "detach", "changeSurface", "feed", "receivedNs", "presentNs", "recover", "requestKeyFrameIfDue", "drainBufferInfo", "Landroid/media/MediaCodec$BufferInfo;", "queuedSlotOf", "presentationUs", "drainOutput", "handleOutput", "index", "info", "logOutputFormat", "format", "reportFailure", "context", "", "releaseDecoder", "releaseDecoderAtCurrentPriority", "reconfigureForSurfaceHooks", "closeFrameProcessor", "awaitNotDequeuing", "joinUninterruptibly", "timeoutMillis", "ConfiguredVideoDecoder", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoDecoder implements Closeable {

    @Deprecated
    public static final long INPUT_TIMEOUT_US = 10000;

    @Deprecated
    public static final int MAX_INPUT_SIZE = 8388608;

    @Deprecated
    public static final long MAX_PACING_AHEAD_NS = 1000000000;

    @Deprecated
    public static final long OUTPUT_EXIT_WAIT_MS = 500;

    @Deprecated
    public static final long OUTPUT_IDLE_WAIT_MS = 500;

    @Deprecated
    public static final long OUTPUT_TIMEOUT_US = 10000;

    @Deprecated
    public static final int PAUSE_HELD_FRAMES = 3;

    @Deprecated
    public static final long SENDER_PAUSE_NS = 120000000;

    @Deprecated
    public static final long STILL_GAP_NS = 500000000;

    @Deprecated
    public static final String TAG = "xcertplay-usb";
    private String appliedSurfaceHookToken;
    private final VideoBacklogRecovery backlogRecovery;
    private boolean configuredMtkCodec2LowLatency;
    private MtkDecoderMode configuredMtkMode;
    private int configuredRate;
    private boolean configuredVendorLowLatency;
    private volatile MediaCodec decoder;
    private MediaCodec dequeuing;
    private final MediaCodec.BufferInfo drainBufferInfo;
    private boolean duplicateConfigLogged;
    private int failureReports;
    private VideoSurfaceProcessor frameProcessor;
    private final boolean framesAtOnce;
    private final int height;
    private int inputSizeHint;
    private VideoJob.Config lastConfig;
    private long lastKeyFrameRequestNs;
    private volatile String lastObservedSurfaceHookToken;
    private long lastQueuedLocalNanos;
    private volatile long lastQueuedNanos;
    private final AtomicLong liveDecodeNanos;
    private final AtomicLong liveDecodeSamples;
    private final AtomicLong liveReceived;
    private final AtomicLong liveRendered;
    private final boolean lowLatencyDecoderFirst;
    private boolean lowLatencyDecoderRefused;
    private MtkDecoderMode maximumMtkMode;
    private final boolean mtkDecoderTuningEnabled;
    private final Function1<VideoDecoder, Unit> onExit;
    private int operatingRate;
    private volatile Exception outputFailure;
    private final Object outputLock;
    private volatile Surface outputSurface;
    private final Thread outputThread;
    private final FramePacer pacer;
    private final PacingDelay pacingDelay;
    private volatile ParkingOutput parking;
    private final Function0<Unit> pluginRegistryListener;
    private final boolean preferSoftwareHevcDecoder;
    private final VideoDecodeQueue queue;
    private final long[] queuedAtNanos;
    private final boolean[] queuedBeforePause;
    private final boolean[] queuedPaced;
    private final long[] queuedPresentationUs;
    private int queuedSlot;
    private final int[] recentPacedSlots;
    private final VideoReferenceChain referenceChain;
    private volatile boolean renderedFrameLogged;
    private final Function1<String, Unit> report;
    private final Function0<Unit> requestKeyFrame;
    private long resumedAtNanos;
    private volatile boolean running;
    private boolean startedLowLatency;
    private boolean startedPictureOrder;
    private final VideoStats stats;
    private final int streamType;
    private boolean submittedFrameLogged;
    private final Thread thread;
    private final boolean vendorLowLatency;
    private volatile boolean videoOutputLowPriority;
    private final int width;
    private static final Companion Companion = new Companion(null);
    private static final byte[] START_CODE = {0, 0, 0, 1};

    /* JADX INFO: compiled from: VideoDecoder.kt */
    @Metadata(k = VideoDecoder.PAUSE_HELD_FRAMES, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetachOutcome.values().length];
            try {
                iArr[DetachOutcome.NOT_RENDERING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetachOutcome.PARKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DetachOutcome.RELEASED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoDecoder(int i, Surface surface, int i2, int i3, boolean z, Function0<Unit> function0, Function1<? super String, Unit> function1, String str, long j, Function1<? super VideoDecoder, Unit> function2, int i4, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        MtkDecoderMode mtkDecoderMode;
        Intrinsics.checkNotNullParameter(function0, "requestKeyFrame");
        Intrinsics.checkNotNullParameter(function1, "report");
        Intrinsics.checkNotNullParameter(function2, "onExit");
        this.streamType = i;
        this.width = i2;
        this.height = i3;
        this.preferSoftwareHevcDecoder = z;
        this.requestKeyFrame = function0;
        this.report = function1;
        this.onExit = function2;
        this.vendorLowLatency = z2;
        this.framesAtOnce = z4;
        this.lowLatencyDecoderFirst = z5;
        this.mtkDecoderTuningEnabled = z6;
        this.pacer = new FramePacer(0, 0, 0, 0.0d, 0L, 0L, 63, null);
        Thread thread = null;
        this.pacingDelay = j > 0 ? new PacingDelay(j, 0L, 0L, 0, 0, 0, 0L, 0L, 0L, 510, null) : null;
        this.queuedPresentationUs = new long[64];
        this.queuedAtNanos = new long[64];
        this.queuedPaced = new boolean[64];
        this.queuedBeforePause = new boolean[64];
        int[] iArr = new int[3];
        for (int i5 = 0; i5 < 3; i5++) {
            iArr[i5] = -1;
        }
        this.recentPacedSlots = iArr;
        this.inputSizeHint = VideoDecoderKt.fpVisualInHint(this.width, this.height);
        this.queue = new VideoDecodeQueue(0, 0, 3, null);
        this.running = true;
        this.outputSurface = surface;
        String str2 = "";
        this.appliedSurfaceHookToken = "";
        this.lastObservedSurfaceHookToken = "";
        this.pluginRegistryListener = new Function0() { // from class: com.shilapi.xcertplay.media.VideoDecoder$$ExternalSyntheticLambda4
            public final Object invoke() {
                return VideoDecoder.pluginRegistryListener$lambda$1(this.f$0);
            }
        };
        this.operatingRate = i4;
        if (this.mtkDecoderTuningEnabled) {
            mtkDecoderMode = MtkDecoderMode.LOW_LATENCY_NO_REORDER;
        } else {
            mtkDecoderMode = MtkDecoderMode.NONE;
        }
        this.maximumMtkMode = mtkDecoderMode;
        this.configuredMtkMode = MtkDecoderMode.NONE;
        this.referenceChain = new VideoReferenceChain();
        this.backlogRecovery = new VideoBacklogRecovery();
        if (str == null) {
            int i6 = this.streamType;
            if (i6 != 110) {
                str2 = " stream=" + i6;
            }
        } else {
            str2 = str;
        }
        this.stats = new VideoStats(str2, null, 2, null);
        this.liveReceived = new AtomicLong();
        this.liveRendered = new AtomicLong();
        this.liveDecodeNanos = new AtomicLong();
        this.liveDecodeSamples = new AtomicLong();
        Thread thread2 = new Thread(new Runnable() { // from class: com.shilapi.xcertplay.media.VideoDecoder$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.run();
            }
        }, "carplay-video");
        thread2.setDaemon(true);
        this.thread = thread2;
        if (z3) {
            thread = new Thread(new Runnable() { // from class: com.shilapi.xcertplay.media.VideoDecoder$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.fpRunOut();
                }
            }, "carplay-video-output");
            thread.setDaemon(true);
        }
        this.outputThread = thread;
        this.outputLock = new Object();
        this.drainBufferInfo = new MediaCodec.BufferInfo();
    }

    public /* synthetic */ VideoDecoder(int i, Surface surface, int i2, int i3, boolean z, Function0 function0, Function1 function1, String str, long j, Function1 function2, int i4, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, surface, i2, i3, z, function0, function1, (i5 & 128) != 0 ? null : str, (i5 & 256) != 0 ? 0L : j, (i5 & 512) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.VideoDecoder$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return VideoDecoder._init_$lambda$0((VideoDecoder) obj);
            }
        } : function2, (i5 & 1024) != 0 ? 0 : i4, (i5 & 2048) != 0 ? false : z2, (i5 & 4096) != 0 ? false : z3, (i5 & 8192) != 0 ? false : z4, (i5 & 16384) != 0 ? false : z5, (i5 & 32768) != 0 ? false : z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(VideoDecoder videoDecoder) {
        Intrinsics.checkNotNullParameter(videoDecoder, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pluginRegistryListener$lambda$1(VideoDecoder videoDecoder) {
        String strVideoSurfaceHookToken = PluginRegistry.INSTANCE.videoSurfaceHookToken();
        if (videoDecoder.running && !Intrinsics.areEqual(strVideoSurfaceHookToken, videoDecoder.lastObservedSurfaceHookToken)) {
            videoDecoder.lastObservedSurfaceHookToken = strVideoSurfaceHookToken;
            videoDecoder.queue.offer(VideoJob.ReconfigureSurfaceHooks.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public final LiveVideoCounters liveCounters() {
        return new LiveVideoCounters(this.liveReceived.get(), this.liveRendered.get(), this.liveDecodeNanos.get(), this.liveDecodeSamples.get());
    }

    public final void start() {
        this.lastObservedSurfaceHookToken = PluginRegistry.INSTANCE.videoSurfaceHookToken();
        PluginRegistry.INSTANCE.addChangeListener(this.pluginRegistryListener);
        this.thread.start();
        Thread thread = this.outputThread;
        if (thread != null) {
            thread.start();
        }
    }

    public final void configure(VideoCodec codec, byte[] codecData) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(codecData, "codecData");
        this.queue.offer(new VideoJob.Config(codec, codecData));
    }

    public static /* synthetic */ void submit$default(VideoDecoder videoDecoder, byte[] bArr, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        if ((i & 4) != 0) {
            j2 = 0;
        }
        videoDecoder.submit(bArr, j, j2);
    }

    public final void submit(byte[] nalus, long senderNanos, long arrivalNanos) {
        Intrinsics.checkNotNullParameter(nalus, "nalus");
        this.stats.fpOpOnReceived(nalus.length);
        this.liveReceived.incrementAndGet();
        this.queue.offer(new VideoJob.Frame(nalus, 0L, senderNanos, arrivalNanos, 2, null));
    }

    public final void setSurface(Surface surface) {
        if (surface != null) {
            this.videoOutputLowPriority = false;
        }
        this.queue.offer(new VideoJob.SurfaceChanged(surface));
    }

    public final SurfaceDetachRequest requestDetach(Surface surface, boolean park) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (Thread.currentThread() == this.thread) {
            throw new IllegalStateException("detach from the decoder worker".toString());
        }
        SurfaceDetachRequest surfaceDetachRequest = new SurfaceDetachRequest(surface, park);
        this.queue.offer(new VideoJob.DetachSurface(surfaceDetachRequest));
        return surfaceDetachRequest;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.VideoDecoder$awaitDetach$1, reason: invalid class name */
    /* JADX INFO: compiled from: VideoDecoder.kt */
    @Metadata(k = VideoDecoder.PAUSE_HELD_FRAMES, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Boolean> {
        AnonymousClass1(Object obj) {
            super(0, obj, Thread.class, "isAlive", "isAlive()Z", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m9invoke() {
            return Boolean.valueOf(((Thread) this.receiver).isAlive());
        }
    }

    public final boolean awaitDetach(SurfaceDetachRequest request, long deadlineNanos) {
        Intrinsics.checkNotNullParameter(request, "request");
        return SurfaceDetachRequest.await$default(request, deadlineNanos - System.nanoTime(), new AnonymousClass1(this.thread), null, 4, null);
    }

    public final boolean getExited() {
        return !this.thread.isAlive();
    }

    public final boolean awaitExitUntil(long deadlineNanos) {
        boolean z = false;
        while (this.thread.isAlive()) {
            try {
                long jNanoTime = (deadlineNanos - System.nanoTime()) / 1000000;
                if (jNanoTime <= 0) {
                    break;
                }
                try {
                    this.thread.join(jNanoTime);
                } catch (InterruptedException unused) {
                    z = true;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return !this.thread.isAlive();
    }

    public final void refreshPicture() {
        this.queue.offer(VideoJob.RefreshPicture.INSTANCE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.running = false;
        PluginRegistry.INSTANCE.removeChangeListener(this.pluginRegistryListener);
        this.thread.interrupt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d A[Catch: LinkageError -> 0x0180, Exception -> 0x01ad, all -> 0x022c, InterruptedException -> 0x0293, TryCatch #5 {InterruptedException -> 0x0293, all -> 0x022c, blocks: (B:13:0x001f, B:15:0x0023, B:17:0x002b, B:22:0x003d, B:24:0x0043, B:26:0x0047, B:30:0x0050, B:32:0x005a, B:37:0x0064, B:42:0x006d, B:44:0x0075, B:45:0x007c, B:47:0x0080, B:85:0x0141, B:87:0x0145, B:89:0x0149, B:90:0x014c, B:92:0x0154, B:93:0x0159, B:95:0x0161, B:97:0x0165, B:99:0x0169, B:101:0x016d, B:104:0x0175, B:48:0x0088, B:50:0x008c, B:52:0x0090, B:54:0x0094, B:60:0x00a7, B:58:0x009d, B:61:0x00b3, B:63:0x00c1, B:65:0x00dc, B:66:0x00e2, B:67:0x00fb, B:69:0x00ff, B:70:0x010a, B:72:0x010e, B:73:0x0119, B:75:0x011d, B:77:0x0121, B:78:0x012d, B:80:0x0131, B:81:0x0135, B:83:0x0139, B:105:0x017a, B:106:0x017f, B:108:0x0181, B:111:0x0187, B:113:0x018d, B:117:0x0195, B:118:0x01ac, B:121:0x01b0, B:123:0x01b6, B:126:0x01bd), top: B:191:0x001f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3 A[Catch: LinkageError -> 0x0180, Exception -> 0x01ad, all -> 0x022c, InterruptedException -> 0x0293, TryCatch #5 {InterruptedException -> 0x0293, all -> 0x022c, blocks: (B:13:0x001f, B:15:0x0023, B:17:0x002b, B:22:0x003d, B:24:0x0043, B:26:0x0047, B:30:0x0050, B:32:0x005a, B:37:0x0064, B:42:0x006d, B:44:0x0075, B:45:0x007c, B:47:0x0080, B:85:0x0141, B:87:0x0145, B:89:0x0149, B:90:0x014c, B:92:0x0154, B:93:0x0159, B:95:0x0161, B:97:0x0165, B:99:0x0169, B:101:0x016d, B:104:0x0175, B:48:0x0088, B:50:0x008c, B:52:0x0090, B:54:0x0094, B:60:0x00a7, B:58:0x009d, B:61:0x00b3, B:63:0x00c1, B:65:0x00dc, B:66:0x00e2, B:67:0x00fb, B:69:0x00ff, B:70:0x010a, B:72:0x010e, B:73:0x0119, B:75:0x011d, B:77:0x0121, B:78:0x012d, B:80:0x0131, B:81:0x0135, B:83:0x0139, B:105:0x017a, B:106:0x017f, B:108:0x0181, B:111:0x0187, B:113:0x018d, B:117:0x0195, B:118:0x01ac, B:121:0x01b0, B:123:0x01b6, B:126:0x01bd), top: B:191:0x001f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e2 A[Catch: LinkageError -> 0x0180, Exception -> 0x01ad, all -> 0x022c, InterruptedException -> 0x0293, TryCatch #5 {InterruptedException -> 0x0293, all -> 0x022c, blocks: (B:13:0x001f, B:15:0x0023, B:17:0x002b, B:22:0x003d, B:24:0x0043, B:26:0x0047, B:30:0x0050, B:32:0x005a, B:37:0x0064, B:42:0x006d, B:44:0x0075, B:45:0x007c, B:47:0x0080, B:85:0x0141, B:87:0x0145, B:89:0x0149, B:90:0x014c, B:92:0x0154, B:93:0x0159, B:95:0x0161, B:97:0x0165, B:99:0x0169, B:101:0x016d, B:104:0x0175, B:48:0x0088, B:50:0x008c, B:52:0x0090, B:54:0x0094, B:60:0x00a7, B:58:0x009d, B:61:0x00b3, B:63:0x00c1, B:65:0x00dc, B:66:0x00e2, B:67:0x00fb, B:69:0x00ff, B:70:0x010a, B:72:0x010e, B:73:0x0119, B:75:0x011d, B:77:0x0121, B:78:0x012d, B:80:0x0131, B:81:0x0135, B:83:0x0139, B:105:0x017a, B:106:0x017f, B:108:0x0181, B:111:0x0187, B:113:0x018d, B:117:0x0195, B:118:0x01ac, B:121:0x01b0, B:123:0x01b6, B:126:0x01bd), top: B:191:0x001f, outer: #0 }] */
    public final void run() {
        boolean z;
        SurfaceDetachRequest request;
        SurfaceDetachRequest request2;
        SurfaceDetachRequest request3;
        long j;
        Class<?> cls;
        String simpleName;
        String simpleName2;
        Class<?> cls2;
        Surface surface;
        MediaCodec mediaCodec;
        String str = "drain";
        Surface surface2 = this.outputSurface;
        if (surface2 == null) {
            z = false;
        } else {
            ParkingOutput parkingOutput = this.parking;
            if (surface2 != (parkingOutput != null ? parkingOutput.getSurface() : null)) {
                z = true;
            } else {
                z = false;
            }
        }
        fpReconcileVisualWorkerPriority(z);
        while (this.running) {
            try {
                try {
                    boolean z2 = this.lastQueuedNanos == 0 || System.nanoTime() - this.lastQueuedNanos > STILL_GAP_NS;
                    VideoDecodeQueue videoDecodeQueue = this.queue;
                    Surface surface3 = this.outputSurface;
                    if (surface3 == null) {
                        j = 500;
                    } else {
                        ParkingOutput parkingOutput2 = this.parking;
                        if (surface3 == (parkingOutput2 != null ? parkingOutput2.getSurface() : null)) {
                            j = 500;
                        } else {
                            j = 50;
                            if (!this.referenceChain.getNeedsKeyFrame() && this.decoder != null) {
                                if (z2) {
                                    j = 100;
                                } else if (this.outputThread == null) {
                                    j = 5;
                                }
                            }
                        }
                    }
                    VideoJob videoJobPoll = videoDecodeQueue.poll(j);
                    Exception exc = this.outputFailure;
                    if (exc != null) {
                        this.outputFailure = null;
                        fpOpOnJobFailure("output", exc);
                    }
                    try {
                        if (videoJobPoll instanceof VideoJob.Config) {
                            fpConfigureUnpacker((VideoJob.Config) videoJobPoll);
                        } else if (videoJobPoll instanceof VideoJob.Frame) {
                            Surface surface4 = this.outputSurface;
                            if (surface4 != null) {
                                ParkingOutput parkingOutput3 = this.parking;
                                if (surface4 != (parkingOutput3 != null ? parkingOutput3.getSurface() : null)) {
                                    if (this.queue.fpHoldsQueuedUnmountFor(this.outputSurface)) {
                                        VideoDecodeQueue.Backlog backlogFpBacklogAfterActive = this.queue.fpBacklogAfterActive();
                                        if (this.referenceChain.getNeedsKeyFrame()) {
                                            feed(((VideoJob.Frame) videoJobPoll).fpFetchNalus(), ((VideoJob.Frame) videoJobPoll).fpFetchReceivedNs(), fpNativeClkOf((VideoJob.Frame) videoJobPoll));
                                        } else {
                                            feed(((VideoJob.Frame) videoJobPoll).fpFetchNalus(), ((VideoJob.Frame) videoJobPoll).fpFetchReceivedNs(), fpNativeClkOf((VideoJob.Frame) videoJobPoll));
                                        }
                                    }
                                }
                                this.referenceChain.reset();
                                this.backlogRecovery.reset();
                            } else if (this.queue.fpHoldsQueuedUnmountFor(this.outputSurface)) {
                                VideoDecodeQueue.Backlog backlogFpBacklogAfterActive2 = this.queue.fpBacklogAfterActive();
                                if (this.referenceChain.getNeedsKeyFrame() || !this.backlogRecovery.observe(System.nanoTime(), ((VideoJob.Frame) videoJobPoll).fpFetchReceivedNs(), backlogFpBacklogAfterActive2.fpFetchQueuedFrames(), backlogFpBacklogAfterActive2.fpFetchNewestQueuedReceivedNs())) {
                                    feed(((VideoJob.Frame) videoJobPoll).fpFetchNalus(), ((VideoJob.Frame) videoJobPoll).fpFetchReceivedNs(), fpNativeClkOf((VideoJob.Frame) videoJobPoll));
                                } else {
                                    recover("video backlog kept growing or exceeded hard limit");
                                }
                            } else {
                                this.referenceChain.reset();
                                this.backlogRecovery.reset();
                            }
                        } else if (videoJobPoll instanceof VideoJob.SurfaceChanged) {
                            fpOpChangeSurface(((VideoJob.SurfaceChanged) videoJobPoll).getSurface());
                        } else if (videoJobPoll instanceof VideoJob.DetachSurface) {
                            detach(((VideoJob.DetachSurface) videoJobPoll).getRequest());
                        } else if (videoJobPoll instanceof VideoJob.RefreshPicture) {
                            if (this.decoder != null) {
                                this.lastKeyFrameRequestNs = System.nanoTime();
                                this.requestKeyFrame.invoke();
                            }
                        } else if (videoJobPoll instanceof VideoJob.ReconfigureSurfaceHooks) {
                            fpOpReconfigureForSurfaceHooks();
                        } else if (videoJobPoll instanceof VideoJob.Resync) {
                            recover("video queue overflow");
                        } else if (videoJobPoll != null) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (this.outputThread == null && (mediaCodec = this.decoder) != null) {
                            drainOutput(mediaCodec);
                        }
                        String strFpTraceIfDue = this.stats.fpTraceIfDue();
                        if (strFpTraceIfDue != null) {
                            this.report.invoke(strFpTraceIfDue);
                        }
                        if (this.referenceChain.getNeedsKeyFrame() && this.lastConfig != null && (surface = this.outputSurface) != null) {
                            ParkingOutput parkingOutput4 = this.parking;
                            if (surface != (parkingOutput4 != null ? parkingOutput4.getSurface() : null)) {
                                fpReqTokSliceIfDue();
                            }
                        }
                    } catch (Exception e) {
                        if (videoJobPoll == null || (cls2 = videoJobPoll.getClass()) == null || (simpleName2 = cls2.getSimpleName()) == null) {
                            simpleName2 = "drain";
                        }
                        fpOpOnJobFailure(simpleName2, e);
                    } catch (LinkageError e2) {
                        if (this.running) {
                            if (videoJobPoll != null && (cls = videoJobPoll.getClass()) != null && (simpleName = cls.getSimpleName()) != null) {
                                str = simpleName;
                            }
                            reportFailure("stage=" + str, e2);
                        }
                        throw e2;
                    }
                } catch (Throwable th) {
                    Result.Companion companion = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                    return;
                }
            } catch (InterruptedException unused) {
                this.running = false;
                PluginRegistry.INSTANCE.removeChangeListener(this.pluginRegistryListener);
                releaseDecoder();
                Thread thread = this.outputThread;
                if (thread != null) {
                    thread.interrupt();
                    joinUninterruptibly(thread, 500L);
                }
                ParkingOutput parkingOutput5 = this.parking;
                if (parkingOutput5 != null) {
                    parkingOutput5.close();
                }
                this.parking = null;
                for (VideoJob videoJob : this.queue.drain()) {
                    VideoJob.DetachSurface detachSurface = videoJob instanceof VideoJob.DetachSurface ? (VideoJob.DetachSurface) videoJob : null;
                    if (detachSurface != null && (request2 = detachSurface.getRequest()) != null) {
                        request2.complete(DetachOutcome.RELEASED);
                    }
                }
                Result.Companion companion2 = Result.Companion;
                this.onExit.invoke(this);
                Result.constructor-impl(Unit.INSTANCE);
                return;
            } catch (Throwable th2) {
                this.running = false;
                PluginRegistry.INSTANCE.removeChangeListener(this.pluginRegistryListener);
                releaseDecoder();
                Thread thread2 = this.outputThread;
                if (thread2 != null) {
                    thread2.interrupt();
                    joinUninterruptibly(thread2, 500L);
                }
                ParkingOutput parkingOutput6 = this.parking;
                if (parkingOutput6 != null) {
                    parkingOutput6.close();
                }
                this.parking = null;
                for (VideoJob videoJob2 : this.queue.drain()) {
                    VideoJob.DetachSurface detachSurface2 = videoJob2 instanceof VideoJob.DetachSurface ? (VideoJob.DetachSurface) videoJob2 : null;
                    if (detachSurface2 != null && (request = detachSurface2.getRequest()) != null) {
                        request.complete(DetachOutcome.RELEASED);
                    }
                }
                try {
                    Result.Companion companion3 = Result.Companion;
                    this.onExit.invoke(this);
                    Result.constructor-impl(Unit.INSTANCE);
                    throw th2;
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th3));
                    throw th2;
                }
            }
        }
        this.running = false;
        PluginRegistry.INSTANCE.removeChangeListener(this.pluginRegistryListener);
        releaseDecoder();
        Thread thread3 = this.outputThread;
        if (thread3 != null) {
            thread3.interrupt();
            joinUninterruptibly(thread3, 500L);
        }
        ParkingOutput parkingOutput7 = this.parking;
        if (parkingOutput7 != null) {
            parkingOutput7.close();
        }
        this.parking = null;
        for (VideoJob videoJob3 : this.queue.drain()) {
            VideoJob.DetachSurface detachSurface3 = videoJob3 instanceof VideoJob.DetachSurface ? (VideoJob.DetachSurface) videoJob3 : null;
            if (detachSurface3 != null && (request3 = detachSurface3.getRequest()) != null) {
                request3.complete(DetachOutcome.RELEASED);
            }
        }
        Result.Companion companion5 = Result.Companion;
        VideoDecoder videoDecoder = this;
        this.onExit.invoke(this);
        Result.constructor-impl(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpOpOnJobFailure(String str, Exception exc) throws NoWhenBranchMatchedException {
        if (this.running) {
            DiagnosticLog.e(TAG, "video decoder job failed: " + str, exc);
        }
        if (this.running) {
            reportFailure("stage=" + str, exc);
        }
        if (exc instanceof IllegalStateException) {
            fpOpDropMtkTuning("codec failed during " + str);
            fpOpDropMtkCodec2LowLatency("codec failed during " + str);
        }
        if (this.configuredRate > 0 && !this.renderedFrameLogged && (exc instanceof MediaCodec.CodecException)) {
            fpDropOperatingFreq("codec failed before its first frame");
        }
        releaseDecoder();
        this.queue.fpDiscardActiveChain();
        this.referenceChain.reset();
        fpReqTokSliceIfDue();
    }

    private final void fpReconcileVisualWorkerPriority(boolean z) {
        this.videoOutputLowPriority = !z;
        int i = !z ? 0 : -8;
        try {
            Result.Companion companion = Result.Companion;
            VideoDecoder videoDecoder = this;
            Process.setThreadPriority(i);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpRunOut() {
        MediaCodec mediaCodec;
        int iDequeueOutputBuffer;
        boolean z = this.videoOutputLowPriority;
        try {
            Result.Companion companion = Result.Companion;
            VideoDecoder videoDecoder = this;
            Process.setThreadPriority(z ? 0 : -8);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (this.running) {
            boolean z2 = this.videoOutputLowPriority;
            if (z2 != z) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    VideoDecoder videoDecoder2 = this;
                    Process.setThreadPriority(z2 ? 0 : -8);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
                z = z2;
            }
            synchronized (this.outputLock) {
                mediaCodec = this.decoder;
                if (mediaCodec == null || this.outputFailure != null) {
                    try {
                        this.outputLock.wait(500L);
                    } catch (InterruptedException unused) {
                        return;
                    }
                } else {
                    if (this.lastQueuedNanos == 0 || System.nanoTime() - this.lastQueuedNanos > STILL_GAP_NS) {
                        try {
                            this.outputLock.wait(100L);
                            if (this.decoder != mediaCodec || !this.running) {
                            }
                        } catch (InterruptedException unused2) {
                            return;
                        }
                    }
                    this.dequeuing = mediaCodec;
                }
                mediaCodec = null;
            }
            if (mediaCodec != null) {
                try {
                    iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
                    e = null;
                } catch (Exception e) {
                    e = e;
                    iDequeueOutputBuffer = -1;
                }
                synchronized (this.outputLock) {
                    this.dequeuing = null;
                    this.outputLock.notifyAll();
                    if (this.decoder == mediaCodec) {
                        if (e != null) {
                            throw e;
                        }
                        try {
                            boolean zFpProcessOut = fpProcessOut(mediaCodec, iDequeueOutputBuffer, bufferInfo);
                            int i = 0;
                            while (zFpProcessOut && this.running && this.decoder == mediaCodec && i < 4) {
                                i++;
                                zFpProcessOut = fpProcessOut(mediaCodec, mediaCodec.dequeueOutputBuffer(bufferInfo, 0L), bufferInfo);
                            }
                        } catch (Exception e2) {
                            if (this.running) {
                                this.outputFailure = e2;
                            }
                        }
                        throw th;
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpConfigureUnpacker(VideoJob.Config config) throws NoWhenBranchMatchedException {
        List listListOfNotNull;
        String strFpLookupLowLatencyUnpacker;
        MtkDecoderMode mtkDecoderMode;
        List<DecoderAttempt> list;
        MediaCodec codec;
        MtkDecoderMode mtkDecoderModeFpFetchMtkProfile;
        String str;
        String str2;
        String str3;
        String str4;
        VideoJob.Config config2 = this.lastConfig;
        if (this.decoder != null) {
            if ((config2 != null ? config2.getCodec() : null) == config.getCodec() && Arrays.equals(config2.fpFetchCodecPayload(), config.fpFetchCodecPayload())) {
                if (this.duplicateConfigLogged) {
                    return;
                }
                this.duplicateConfigLogged = true;
                DiagnosticLog.i(TAG, "video decoder config unchanged; keeping existing decoder");
                return;
            }
        }
        this.lastConfig = config;
        this.duplicateConfigLogged = false;
        releaseDecoder();
        this.referenceChain.reset();
        Surface surface = this.outputSurface;
        if (surface == null) {
            return;
        }
        VideoCodec codec2 = config.getCodec();
        byte[] bArrFpFetchCodecPayload = config.fpFetchCodecPayload();
        String str5 = codec2 == VideoCodec.H265 ? "video/hevc" : "video/avc";
        if (codec2 == VideoCodec.H265) {
            byte[] bArrHevcCodecSpecificData = MediaCodecSupport.INSTANCE.hevcCodecSpecificData(bArrFpFetchCodecPayload);
            if (bArrHevcCodecSpecificData.length == 0) {
                bArrHevcCodecSpecificData = null;
            }
            if (bArrHevcCodecSpecificData == null || (listListOfNotNull = CollectionsKt.listOf(bArrHevcCodecSpecificData)) == null) {
                listListOfNotNull = CollectionsKt.emptyList();
            }
        } else {
            Pair pairAvcParameterSets = MediaCodecSupport.INSTANCE.avcParameterSets(bArrFpFetchCodecPayload);
            byte[] bArr = (byte[]) pairAvcParameterSets.component1();
            byte[] bArr2 = (byte[]) pairAvcParameterSets.component2();
            if (bArr.length == 0) {
                bArr = null;
            }
            byte[] bArrPlus = bArr != null ? ArraysKt.plus(START_CODE, bArr) : null;
            if (bArr2.length == 0) {
                bArr2 = null;
            }
            listListOfNotNull = CollectionsKt.listOfNotNull(new byte[][]{bArrPlus, bArr2 != null ? ArraysKt.plus(START_CODE, bArr2) : null});
        }
        List list2 = listListOfNotNull;
        int i = this.operatingRate;
        boolean z = this.framesAtOnce && codec2 == VideoCodec.H264;
        String strFpCodec2LowLatencyUnpackerTag = (!this.mtkDecoderTuningEnabled || this.lowLatencyDecoderRefused) ? null : MtkDecoderTuning.INSTANCE.fpCodec2LowLatencyUnpackerTag(str5);
        if (strFpCodec2LowLatencyUnpackerTag == null) {
            strFpLookupLowLatencyUnpacker = ((z || this.lowLatencyDecoderFirst) && !this.lowLatencyDecoderRefused) ? fpLookupLowLatencyUnpacker(str5) : null;
        } else {
            strFpLookupLowLatencyUnpacker = strFpCodec2LowLatencyUnpackerTag;
        }
        MtkDecoderMode mtkDecoderMode2 = (!this.mtkDecoderTuningEnabled || MtkDecoderTuning.INSTANCE.fpLegacyAcodecUnpackerTag(str5) == null) ? MtkDecoderMode.NONE : this.maximumMtkMode;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        List<DecoderAttempt> listFpVisualUnpackerAttempts = VideoDecoderKt.fpVisualUnpackerAttempts(i, fpSoftwareUnpackerTag(str5), strFpLookupLowLatencyUnpacker, mtkDecoderMode2);
        String strVideoSurfaceHookToken = PluginRegistry.INSTANCE.videoSurfaceHookToken();
        this.appliedSurfaceHookToken = strVideoSurfaceHookToken;
        this.lastObservedSurfaceHookToken = strVideoSurfaceHookToken;
        ParkingOutput parkingOutput = this.parking;
        if (surface != (parkingOutput != null ? parkingOutput.getSurface() : null)) {
            this.frameProcessor = PluginRegistry.INSTANCE.createVideoSurfaceProcessor(new VideoOutputSpec(this.streamType, this.width, this.height), surface);
        }
        VideoSurfaceProcessor videoSurfaceProcessor = this.frameProcessor;
        if (videoSurfaceProcessor != null) {
            try {
                Result.Companion companion = Result.Companion;
                VideoDecoder videoDecoder = this;
                mtkDecoderMode = mtkDecoderMode2;
                list = listFpVisualUnpackerAttempts;
                try {
                    configureDecoder$configureTarget(list, objectRef, this, str5, list2, z, objectRef2, videoSurfaceProcessor.getInputSurface());
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                mtkDecoderMode = mtkDecoderMode2;
                list = listFpVisualUnpackerAttempts;
            }
            if (objectRef.element == null) {
                fpShutSliceProcessor();
            }
        } else {
            mtkDecoderMode = mtkDecoderMode2;
            list = listFpVisualUnpackerAttempts;
        }
        if (objectRef.element == null) {
            configureDecoder$configureTarget(list, objectRef, this, str5, list2, z, objectRef2, surface);
        }
        ConfiguredVideoDecoder configuredVideoDecoder = (ConfiguredVideoDecoder) objectRef.element;
        if (configuredVideoDecoder == null) {
            this.queue.fpDiscardActiveChain();
            this.report.invoke("decoder configuration failed mime=" + str5 + " size=" + this.width + "x" + this.height);
        }
        if (VideoDecoderKt.fpUpcomingOperatingFreq(i, (DecoderAttempt) objectRef2.element) != i) {
            fpDropOperatingFreq("refused at configure");
        }
        if (!Intrinsics.areEqual(VideoDecoderKt.fpUpcomingLowLatencyUnpacker(strFpLookupLowLatencyUnpacker, (DecoderAttempt) objectRef2.element), strFpLookupLowLatencyUnpacker)) {
            this.report.invoke("low-latency decoder " + strFpLookupLowLatencyUnpacker + " dropped: refused at configure");
            this.lowLatencyDecoderRefused = true;
        }
        boolean z2 = false;
        this.renderedFrameLogged = false;
        this.submittedFrameLogged = false;
        synchronized (this.outputLock) {
            if (configuredVideoDecoder != null) {
                try {
                    codec = configuredVideoDecoder.getCodec();
                } catch (Throwable th3) {
                    throw th3;
                }
            } else {
                codec = null;
            }
            this.decoder = codec;
            this.outputLock.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
        DecoderAttempt decoderAttempt = (DecoderAttempt) objectRef2.element;
        this.configuredRate = decoderAttempt != null ? decoderAttempt.fpFetchOperatingFreq() : 0;
        if (configuredVideoDecoder == null || (mtkDecoderModeFpFetchMtkProfile = configuredVideoDecoder.fpFetchMtkProfile()) == null) {
            mtkDecoderModeFpFetchMtkProfile = MtkDecoderMode.NONE;
        }
        this.configuredMtkMode = mtkDecoderModeFpFetchMtkProfile;
        if (configuredVideoDecoder != null && strFpCodec2LowLatencyUnpackerTag != null && StringsKt.equals(configuredVideoDecoder.getCodecName(), strFpCodec2LowLatencyUnpackerTag, true)) {
            z2 = true;
        }
        this.configuredMtkCodec2LowLatency = z2;
        if (configuredVideoDecoder != null && MtkDecoderTuning.INSTANCE.fpOpSupportsLegacyAcodecKeys(configuredVideoDecoder.getCodecName()) && this.configuredMtkMode.ordinal() < mtkDecoderMode.ordinal()) {
            this.report.invoke("MTK decoder tuning fell back at configure from=" + mtkDecoderMode.getDiagnosticName() + " to=" + this.configuredMtkMode.getDiagnosticName());
            this.maximumMtkMode = this.configuredMtkMode;
        }
        if (configuredVideoDecoder != null) {
            if (i > 0) {
                str = " operatingRate=" + this.configuredRate;
            } else {
                str = "";
            }
            if (this.vendorLowLatency) {
                str2 = " vendorLowLatency=" + this.configuredVendorLowLatency;
            } else {
                str2 = "";
            }
            String str6 = this.outputThread != null ? " outputThread=true" : "";
            if (z) {
                str3 = " lowLatency=" + this.startedLowLatency + " pictureOrder=" + this.startedPictureOrder;
            } else if (strFpLookupLowLatencyUnpacker != null && strFpCodec2LowLatencyUnpackerTag == null) {
                str3 = " lowLatency=" + this.startedLowLatency;
            } else {
                str3 = "";
            }
            if (this.configuredMtkCodec2LowLatency) {
                str4 = " mtkTuning=codec2-low-latency";
            } else if (MtkDecoderTuning.INSTANCE.fpVerifyUnpackerTag(configuredVideoDecoder.getCodecName())) {
                str4 = " mtkTuning=" + this.configuredMtkMode.getDiagnosticName();
            } else {
                str4 = "";
            }
            this.report.invoke("decoder=" + configuredVideoDecoder.getCodecName() + " mime=" + str5 + " size=" + this.width + "x" + this.height + str + str2 + str6 + str3 + str4);
            String codecName = configuredVideoDecoder.getCodecName();
            int i2 = this.width;
            int i3 = this.height;
            StringBuilder sb = new StringBuilder("video decoder configured name=");
            sb.append(codecName);
            sb.append(" mime=");
            sb.append(str5);
            sb.append(" size=");
            sb.append(i2);
            sb.append("x");
            sb.append(i3);
            sb.append(str4);
            DiagnosticLog.i(TAG, sb.toString());
        }
    }

    private static final void configureDecoder$configureTarget(List<DecoderAttempt> list, Ref.ObjectRef<ConfiguredVideoDecoder> objectRef, VideoDecoder videoDecoder, String str, List<byte[]> list2, boolean z, Ref.ObjectRef<DecoderAttempt> objectRef2, Surface surface) {
        for (DecoderAttempt decoderAttempt : list) {
            VideoDecoder videoDecoder2 = videoDecoder;
            String str2 = str;
            List<byte[]> list3 = list2;
            boolean z2 = z;
            Surface surface2 = surface;
            objectRef.element = videoDecoder2.fpAttemptConfigure(str2, list3, surface2, decoderAttempt, z2);
            if (objectRef.element != null) {
                objectRef2.element = decoderAttempt;
                return;
            }
            videoDecoder = videoDecoder2;
            str = str2;
            list2 = list3;
            surface = surface2;
            z = z2;
        }
    }

    private final void fpDropOperatingFreq(String str) {
        this.report.invoke("operating rate " + this.operatingRate + " dropped: " + str);
        this.operatingRate = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpOpDropMtkTuning(String str) throws NoWhenBranchMatchedException {
        MtkDecoderMode mtkDecoderMode = this.configuredMtkMode;
        if (mtkDecoderMode == MtkDecoderMode.NONE) {
            return;
        }
        MtkDecoderMode mtkDecoderModeFallback = mtkDecoderMode.fallback();
        if (mtkDecoderModeFallback.ordinal() < this.maximumMtkMode.ordinal()) {
            this.maximumMtkMode = mtkDecoderModeFallback;
        }
        this.report.invoke("MTK decoder tuning " + mtkDecoderMode.getDiagnosticName() + " dropped: " + str + "; next=" + mtkDecoderModeFallback.getDiagnosticName());
    }

    private final void fpOpDropMtkCodec2LowLatency(String str) {
        if (this.configuredMtkCodec2LowLatency) {
            this.configuredMtkCodec2LowLatency = false;
            this.lowLatencyDecoderRefused = true;
            this.report.invoke("MTK Codec2 low-latency decoder dropped: " + str + "; next=default");
        }
    }

    private final MediaFormat fpComposeShape(String str, List<byte[]> list, DecoderAttempt decoderAttempt, MtkDecoderMode mtkDecoderMode) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, this.width, this.height);
        Intrinsics.checkNotNullExpressionValue(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
        int i = 0;
        if (decoderAttempt.fpFetchTuned()) {
            mediaFormatCreateVideoFormat.setInteger("max-input-size", this.inputSizeHint);
            mediaFormatCreateVideoFormat.setInteger("priority", 0);
            if (decoderAttempt.fpFetchOperatingFreq() > 0) {
                mediaFormatCreateVideoFormat.setInteger("operating-rate", decoderAttempt.fpFetchOperatingFreq());
            }
        }
        Iterator<T> it = MtkDecoderTuningKt.fpShapeKeys(mtkDecoderMode).iterator();
        while (it.hasNext()) {
            mediaFormatCreateVideoFormat.setInteger((String) it.next(), 1);
        }
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            mediaFormatCreateVideoFormat.setByteBuffer("csd-" + i, ByteBuffer.wrap((byte[]) obj));
            i = i2;
        }
        return mediaFormatCreateVideoFormat;
    }

    /* JADX INFO: compiled from: VideoDecoder.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoDecoder$ConfiguredVideoDecoder;", "", "codec", "Landroid/media/MediaCodec;", "codecName", "", "mtkMode", "Lcom/shilapi/xcertplay/media/MtkDecoderMode;", "<init>", "(Landroid/media/MediaCodec;Ljava/lang/String;Lcom/shilapi/xcertplay/media/MtkDecoderMode;)V", "getCodec", "()Landroid/media/MediaCodec;", "getCodecName", "()Ljava/lang/String;", "getMtkMode", "()Lcom/shilapi/xcertplay/media/MtkDecoderMode;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class ConfiguredVideoDecoder {
        private final MediaCodec codec;
        private final String codecName;
        private final MtkDecoderMode mtkMode;

        public static /* synthetic */ ConfiguredVideoDecoder copy$default(ConfiguredVideoDecoder configuredVideoDecoder, MediaCodec mediaCodec, String str, MtkDecoderMode mtkDecoderMode, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaCodec = configuredVideoDecoder.codec;
            }
            if ((i & 2) != 0) {
                str = configuredVideoDecoder.codecName;
            }
            if ((i & 4) != 0) {
                mtkDecoderMode = configuredVideoDecoder.mtkMode;
            }
            return configuredVideoDecoder.copy(mediaCodec, str, mtkDecoderMode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MediaCodec getCodec() {
            return this.codec;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCodecName() {
            return this.codecName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MtkDecoderMode getMtkMode() {
            return this.mtkMode;
        }

        public final ConfiguredVideoDecoder copy(MediaCodec codec, String codecName, MtkDecoderMode mtkMode) {
            Intrinsics.checkNotNullParameter(codec, "codec");
            Intrinsics.checkNotNullParameter(codecName, "codecName");
            Intrinsics.checkNotNullParameter(mtkMode, "mtkMode");
            return new ConfiguredVideoDecoder(codec, codecName, mtkMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfiguredVideoDecoder)) {
                return false;
            }
            ConfiguredVideoDecoder configuredVideoDecoder = (ConfiguredVideoDecoder) other;
            return Intrinsics.areEqual(this.codec, configuredVideoDecoder.codec) && Intrinsics.areEqual(this.codecName, configuredVideoDecoder.codecName) && this.mtkMode == configuredVideoDecoder.mtkMode;
        }

        public int hashCode() {
            return (((this.codec.hashCode() * 31) + this.codecName.hashCode()) * 31) + this.mtkMode.hashCode();
        }

        public String toString() {
            return "ConfiguredVideoDecoder(codec=" + this.codec + ", codecName=" + this.codecName + ", mtkMode=" + this.mtkMode + ")";
        }

        public ConfiguredVideoDecoder(MediaCodec mediaCodec, String str, MtkDecoderMode mtkDecoderMode) {
            Intrinsics.checkNotNullParameter(mediaCodec, "codec");
            Intrinsics.checkNotNullParameter(str, "codecName");
            Intrinsics.checkNotNullParameter(mtkDecoderMode, "mtkMode");
            this.codec = mediaCodec;
            this.codecName = str;
            this.mtkMode = mtkDecoderMode;
        }

        public final MediaCodec getCodec() {
            return this.codec;
        }

        public final String getCodecName() {
            return this.codecName;
        }

        public final MtkDecoderMode fpFetchMtkProfile() {
            return this.mtkMode;
        }
    }

    static /* synthetic */ ConfiguredVideoDecoder tryConfigure$default(VideoDecoder videoDecoder, String str, List list, Surface surface, DecoderAttempt decoderAttempt, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return videoDecoder.fpAttemptConfigure(str, list, surface, decoderAttempt, z);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0161  */
    /* JADX WARN: Code duplicated, block: B:103:0x0162  */
    /* JADX WARN: Code duplicated, block: B:106:0x016b A[Catch: Exception -> 0x0180, TryCatch #7 {Exception -> 0x0180, blocks: (B:88:0x0128, B:93:0x014c, B:96:0x0153, B:100:0x0159, B:104:0x0163, B:106:0x016b, B:111:0x0176, B:92:0x0142, B:89:0x0133), top: B:163:0x0128, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0171  */
    /* JADX WARN: Code duplicated, block: B:109:0x0174  */
    /* JADX WARN: Code duplicated, block: B:138:0x01cd A[Catch: all -> 0x01d9, TryCatch #11 {all -> 0x01d9, blocks: (B:136:0x01c5, B:138:0x01cd, B:140:0x01d4), top: B:171:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:149:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x002d A[Catch: Exception -> 0x01aa, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x01aa, blocks: (B:7:0x0017, B:14:0x002d), top: B:157:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4 A[Catch: Exception -> 0x009c, TRY_LEAVE, TryCatch #9 {Exception -> 0x009c, blocks: (B:39:0x0086, B:41:0x008c, B:49:0x00a4, B:52:0x00ae, B:54:0x00b2, B:57:0x00b9), top: B:167:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae A[Catch: Exception -> 0x009c, TRY_ENTER, TryCatch #9 {Exception -> 0x009c, blocks: (B:39:0x0086, B:41:0x008c, B:49:0x00a4, B:52:0x00ae, B:54:0x00b2, B:57:0x00b9), top: B:167:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00be A[Catch: Exception -> 0x018d, TRY_ENTER, TryCatch #3 {Exception -> 0x018d, blocks: (B:36:0x007c, B:50:0x00a8, B:60:0x00c2, B:61:0x00c9, B:59:0x00be), top: B:155:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:79:0x010c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x0116  */
    /* JADX WARN: Code duplicated, block: B:85:0x0119 A[Catch: Exception -> 0x00e4, TRY_LEAVE, TryCatch #13 {Exception -> 0x00e4, blocks: (B:67:0x00dc, B:80:0x010e, B:85:0x0119), top: B:175:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0152  */
    /* JADX WARN: Code duplicated, block: B:98:0x0157  */
    /* JADX WARN: Code duplicated, block: B:99:0x0158  */
    /* JADX WARN: Instruction removed from duplicated block: B:146:0x01ec, please report this as an issue */
    private final ConfiguredVideoDecoder fpAttemptConfigure(String str, List<byte[]> list, Surface surface, DecoderAttempt decoderAttempt, boolean z) {
        DecoderAttempt decoderAttempt2;
        long jNanoTime;
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2;
        Object obj;
        Throwable th;
        Unit unit;
        MediaCodec mediaCodecCreateByCodecName;
        Object obj2;
        String str2;
        String str3;
        String str4;
        String str5;
        MediaFormat mediaFormatFpComposeShape;
        boolean z2;
        List<String> listEmptyList;
        Iterator<T> it;
        String str6;
        String str7;
        boolean z3;
        Object obj3;
        String str8;
        String str9;
        String str10;
        String codecName;
        String str11;
        MtkDecoderMode mtkDecoderModeFpAppliedMtkUnpackerProfile = MtkDecoderMode.NONE;
        String codecName2 = decoderAttempt.getCodecName();
        String str12 = codecName2 == null ? "default" : codecName2;
        String str13 = "create";
        long jNanoTime2 = System.nanoTime();
        try {
            String codecName3 = decoderAttempt.getCodecName();
            if (codecName3 != null) {
                try {
                    mediaCodecCreateByCodecName = MediaCodec.createByCodecName(codecName3);
                    if (mediaCodecCreateByCodecName == null) {
                        mediaCodecCreateByCodecName = createDecoder(str);
                    }
                    mediaCodec = mediaCodecCreateByCodecName;
                    try {
                        try {
                            Result.Companion companion = Result.Companion;
                            VideoDecoder videoDecoder = this;
                            obj2 = Result.constructor-impl(mediaCodec.getName());
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = null;
                        }
                        str2 = (String) obj2;
                        str3 = "";
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        str5 = str4;
                        if (str5.length() != 0) {
                            str12 = str5;
                        }
                        try {
                            mtkDecoderModeFpAppliedMtkUnpackerProfile = MtkDecoderTuningKt.fpAppliedMtkUnpackerProfile(decoderAttempt.fpFetchMtkProfile(), str4);
                            decoderAttempt2 = decoderAttempt;
                            try {
                                mediaFormatFpComposeShape = fpComposeShape(str, list, decoderAttempt2, mtkDecoderModeFpAppliedMtkUnpackerProfile);
                                str13 = "configure";
                                try {
                                    jNanoTime = System.nanoTime();
                                    try {
                                        if (decoderAttempt2.fpFetchTuned()) {
                                            try {
                                                if (Build.VERSION.SDK_INT >= 30 || !mediaCodec.getCodecInfo().getCapabilitiesForType(str).isFeatureSupported("low-latency")) {
                                                    z2 = false;
                                                } else {
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    mediaFormatFpComposeShape.setInteger("low-latency", 1);
                                                }
                                                if (decoderAttempt2.fpFetchTuned() || !this.vendorLowLatency) {
                                                    listEmptyList = CollectionsKt.emptyList();
                                                } else {
                                                    String name = mediaCodec.getName();
                                                    if (name == null) {
                                                        name = "";
                                                    }
                                                    listEmptyList = VideoDecoderKt.fpOpVendorLowLatencyKeys(name);
                                                }
                                                it = listEmptyList.iterator();
                                                while (it.hasNext()) {
                                                    try {
                                                        str6 = str12;
                                                        try {
                                                            str7 = str13;
                                                            try {
                                                                mediaFormatFpComposeShape.setInteger((String) it.next(), 1);
                                                                str13 = str7;
                                                                str12 = str6;
                                                            } catch (Exception e) {
                                                                e = e;
                                                                str13 = str7;
                                                                str12 = str6;
                                                                Exception exc = e;
                                                                mediaCodec2 = mediaCodec;
                                                                long j = 1000000;
                                                                long jNanoTime3 = (System.nanoTime() - jNanoTime) / j;
                                                                long jNanoTime4 = (System.nanoTime() - jNanoTime2) / j;
                                                                Result.Companion companion3 = Result.Companion;
                                                                if (mediaCodec2 != null) {
                                                                    mediaCodec2.release();
                                                                    unit = Unit.INSTANCE;
                                                                } else {
                                                                    unit = null;
                                                                }
                                                                obj = Result.constructor-impl(unit);
                                                                th = Result.exceptionOrNull-impl(obj);
                                                                if (th != null) {
                                                                    DiagnosticLog.w(TAG, "video decoder candidate release failed name=" + ((Object) str12), th);
                                                                }
                                                                Exception exc2 = exc;
                                                                reportFailure("stage=configure phase=" + str13 + " phaseMs=" + jNanoTime3 + " elapsedMs=" + jNanoTime4 + " tuned=" + decoderAttempt2.fpFetchTuned() + " operatingRate=" + decoderAttempt2.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str, exc2);
                                                                DiagnosticLog.w(TAG, "video decoder configure failed name=" + ((Object) str12) + " phase=" + str13 + " phaseMs=" + jNanoTime3 + " elapsedMs=" + jNanoTime4 + " tuned=" + decoderAttempt.fpFetchTuned() + " operatingRate=" + decoderAttempt.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str + " size=" + this.width + "x" + this.height, exc2);
                                                                return null;
                                                            }
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            str12 = str6;
                                                            Exception exc3 = e;
                                                            mediaCodec2 = mediaCodec;
                                                            long j2 = 1000000;
                                                            long jNanoTime5 = (System.nanoTime() - jNanoTime) / j2;
                                                            long jNanoTime6 = (System.nanoTime() - jNanoTime2) / j2;
                                                            Result.Companion companion4 = Result.Companion;
                                                            if (mediaCodec2 != null) {
                                                                mediaCodec2.release();
                                                                unit = Unit.INSTANCE;
                                                            } else {
                                                                unit = null;
                                                            }
                                                            obj = Result.constructor-impl(unit);
                                                            th = Result.exceptionOrNull-impl(obj);
                                                            if (th != null) {
                                                                DiagnosticLog.w(TAG, "video decoder candidate release failed name=" + ((Object) str12), th);
                                                            }
                                                            Exception exc4 = exc3;
                                                            reportFailure("stage=configure phase=" + str13 + " phaseMs=" + jNanoTime5 + " elapsedMs=" + jNanoTime6 + " tuned=" + decoderAttempt2.fpFetchTuned() + " operatingRate=" + decoderAttempt2.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str, exc4);
                                                            DiagnosticLog.w(TAG, "video decoder configure failed name=" + ((Object) str12) + " phase=" + str13 + " phaseMs=" + jNanoTime5 + " elapsedMs=" + jNanoTime6 + " tuned=" + decoderAttempt.fpFetchTuned() + " operatingRate=" + decoderAttempt.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str + " size=" + this.width + "x" + this.height, exc4);
                                                            return null;
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        mtkDecoderModeFpAppliedMtkUnpackerProfile = mtkDecoderModeFpAppliedMtkUnpackerProfile;
                                                        Exception exc5 = e;
                                                        mediaCodec2 = mediaCodec;
                                                        long j3 = 1000000;
                                                        long jNanoTime7 = (System.nanoTime() - jNanoTime) / j3;
                                                        long jNanoTime8 = (System.nanoTime() - jNanoTime2) / j3;
                                                        Result.Companion companion5 = Result.Companion;
                                                        if (mediaCodec2 != null) {
                                                            mediaCodec2.release();
                                                            unit = Unit.INSTANCE;
                                                        } else {
                                                            unit = null;
                                                        }
                                                        obj = Result.constructor-impl(unit);
                                                        th = Result.exceptionOrNull-impl(obj);
                                                        if (th != null) {
                                                            DiagnosticLog.w(TAG, "video decoder candidate release failed name=" + ((Object) str12), th);
                                                        }
                                                        Exception exc6 = exc5;
                                                        reportFailure("stage=configure phase=" + str13 + " phaseMs=" + jNanoTime7 + " elapsedMs=" + jNanoTime8 + " tuned=" + decoderAttempt2.fpFetchTuned() + " operatingRate=" + decoderAttempt2.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str, exc6);
                                                        DiagnosticLog.w(TAG, "video decoder configure failed name=" + ((Object) str12) + " phase=" + str13 + " phaseMs=" + jNanoTime7 + " elapsedMs=" + jNanoTime8 + " tuned=" + decoderAttempt.fpFetchTuned() + " operatingRate=" + decoderAttempt.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str + " size=" + this.width + "x" + this.height, exc6);
                                                        return null;
                                                    }
                                                }
                                                str6 = str12;
                                                str7 = str13;
                                                try {
                                                    this.configuredVendorLowLatency = !listEmptyList.isEmpty();
                                                    if (!decoderAttempt2.fpFetchTuned() && z && fpListsImgOrder(mediaCodec)) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    if (z3) {
                                                        mediaFormatFpComposeShape.setInteger(VideoDecoderKt.PICTURE_ORDER_PARAMETER, 1);
                                                    }
                                                    try {
                                                        mediaCodec.configure(mediaFormatFpComposeShape, surface, (MediaCrypto) null, 0);
                                                        str13 = "start";
                                                        try {
                                                            jNanoTime = System.nanoTime();
                                                            mediaCodec.start();
                                                            this.startedLowLatency = z2;
                                                            this.startedPictureOrder = z3;
                                                            try {
                                                                Result.Companion companion6 = Result.Companion;
                                                                VideoDecoder videoDecoder2 = this;
                                                                obj3 = Result.constructor-impl(mediaCodec.getName());
                                                            } catch (Throwable th3) {
                                                                Result.Companion companion7 = Result.Companion;
                                                                obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                                                            }
                                                            if (Result.isFailure-impl(obj3)) {
                                                                obj3 = null;
                                                            }
                                                            str8 = (String) obj3;
                                                            if (str8 == null) {
                                                                str3 = str8;
                                                            }
                                                            str9 = str3;
                                                            if (str9.length() == 0) {
                                                                str4 = str9;
                                                            }
                                                            str10 = str4;
                                                            if (str10.length() == 0) {
                                                                codecName = decoderAttempt2.getCodecName();
                                                                if (codecName == null) {
                                                                    str11 = "default";
                                                                } else {
                                                                    str11 = codecName;
                                                                }
                                                                str10 = str11;
                                                            }
                                                            return new ConfiguredVideoDecoder(mediaCodec, str10, mtkDecoderModeFpAppliedMtkUnpackerProfile);
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            str12 = str6;
                                                            Exception exc7 = e;
                                                            mediaCodec2 = mediaCodec;
                                                            long j4 = 1000000;
                                                            long jNanoTime9 = (System.nanoTime() - jNanoTime) / j4;
                                                            long jNanoTime10 = (System.nanoTime() - jNanoTime2) / j4;
                                                            Result.Companion companion8 = Result.Companion;
                                                            if (mediaCodec2 != null) {
                                                                mediaCodec2.release();
                                                                unit = Unit.INSTANCE;
                                                            } else {
                                                                unit = null;
                                                            }
                                                            obj = Result.constructor-impl(unit);
                                                            th = Result.exceptionOrNull-impl(obj);
                                                            if (th != null) {
                                                                DiagnosticLog.w(TAG, "video decoder candidate release failed name=" + ((Object) str12), th);
                                                            }
                                                            Exception exc8 = exc7;
                                                            reportFailure("stage=configure phase=" + str13 + " phaseMs=" + jNanoTime9 + " elapsedMs=" + jNanoTime10 + " tuned=" + decoderAttempt2.fpFetchTuned() + " operatingRate=" + decoderAttempt2.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str, exc8);
                                                            DiagnosticLog.w(TAG, "video decoder configure failed name=" + ((Object) str12) + " phase=" + str13 + " phaseMs=" + jNanoTime9 + " elapsedMs=" + jNanoTime10 + " tuned=" + decoderAttempt.fpFetchTuned() + " operatingRate=" + decoderAttempt.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str + " size=" + this.width + "x" + this.height, exc8);
                                                            return null;
                                                        }
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        str13 = str7;
                                                        str12 = str6;
                                                        Exception exc9 = e;
                                                        mediaCodec2 = mediaCodec;
                                                        long j5 = 1000000;
                                                        long jNanoTime11 = (System.nanoTime() - jNanoTime) / j5;
                                                        long jNanoTime12 = (System.nanoTime() - jNanoTime2) / j5;
                                                        Result.Companion companion9 = Result.Companion;
                                                        if (mediaCodec2 != null) {
                                                            mediaCodec2.release();
                                                            unit = Unit.INSTANCE;
                                                        } else {
                                                            unit = null;
                                                        }
                                                        obj = Result.constructor-impl(unit);
                                                        th = Result.exceptionOrNull-impl(obj);
                                                        if (th != null) {
                                                            DiagnosticLog.w(TAG, "video decoder candidate release failed name=" + ((Object) str12), th);
                                                        }
                                                        Exception exc10 = exc9;
                                                        reportFailure("stage=configure phase=" + str13 + " phaseMs=" + jNanoTime11 + " elapsedMs=" + jNanoTime12 + " tuned=" + decoderAttempt2.fpFetchTuned() + " operatingRate=" + decoderAttempt2.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str, exc10);
                                                        DiagnosticLog.w(TAG, "video decoder configure failed name=" + ((Object) str12) + " phase=" + str13 + " phaseMs=" + jNanoTime11 + " elapsedMs=" + jNanoTime12 + " tuned=" + decoderAttempt.fpFetchTuned() + " operatingRate=" + decoderAttempt.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str + " size=" + this.width + "x" + this.height, exc10);
                                                        return null;
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                }
                                            } catch (Exception e7) {
                                                e = e7;
                                                mtkDecoderModeFpAppliedMtkUnpackerProfile = mtkDecoderModeFpAppliedMtkUnpackerProfile;
                                                Exception exc11 = e;
                                                mediaCodec2 = mediaCodec;
                                                long j6 = 1000000;
                                                long jNanoTime13 = (System.nanoTime() - jNanoTime) / j6;
                                                long jNanoTime14 = (System.nanoTime() - jNanoTime2) / j6;
                                                Result.Companion companion10 = Result.Companion;
                                                if (mediaCodec2 != null) {
                                                    mediaCodec2.release();
                                                    unit = Unit.INSTANCE;
                                                } else {
                                                    unit = null;
                                                }
                                                obj = Result.constructor-impl(unit);
                                                th = Result.exceptionOrNull-impl(obj);
                                                if (th != null) {
                                                    DiagnosticLog.w(TAG, "video decoder candidate release failed name=" + ((Object) str12), th);
                                                }
                                                Exception exc12 = exc11;
                                                reportFailure("stage=configure phase=" + str13 + " phaseMs=" + jNanoTime13 + " elapsedMs=" + jNanoTime14 + " tuned=" + decoderAttempt2.fpFetchTuned() + " operatingRate=" + decoderAttempt2.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str, exc12);
                                                DiagnosticLog.w(TAG, "video decoder configure failed name=" + ((Object) str12) + " phase=" + str13 + " phaseMs=" + jNanoTime13 + " elapsedMs=" + jNanoTime14 + " tuned=" + decoderAttempt.fpFetchTuned() + " operatingRate=" + decoderAttempt.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str + " size=" + this.width + "x" + this.height, exc12);
                                                return null;
                                            }
                                        } else {
                                            z2 = false;
                                            if (z2) {
                                                mediaFormatFpComposeShape.setInteger("low-latency", 1);
                                            }
                                            if (decoderAttempt2.fpFetchTuned()) {
                                                listEmptyList = CollectionsKt.emptyList();
                                            } else {
                                                listEmptyList = CollectionsKt.emptyList();
                                            }
                                            it = listEmptyList.iterator();
                                            while (it.hasNext()) {
                                                str6 = str12;
                                                str7 = str13;
                                                mediaFormatFpComposeShape.setInteger((String) it.next(), 1);
                                                str13 = str7;
                                                str12 = str6;
                                            }
                                            str6 = str12;
                                            str7 = str13;
                                            this.configuredVendorLowLatency = !listEmptyList.isEmpty();
                                            if (!decoderAttempt2.fpFetchTuned()) {
                                                z3 = false;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                mediaFormatFpComposeShape.setInteger(VideoDecoderKt.PICTURE_ORDER_PARAMETER, 1);
                                            }
                                            mediaCodec.configure(mediaFormatFpComposeShape, surface, (MediaCrypto) null, 0);
                                            str13 = "start";
                                            jNanoTime = System.nanoTime();
                                            mediaCodec.start();
                                            this.startedLowLatency = z2;
                                            this.startedPictureOrder = z3;
                                            Result.Companion companion11 = Result.Companion;
                                            VideoDecoder videoDecoder3 = this;
                                            obj3 = Result.constructor-impl(mediaCodec.getName());
                                            if (Result.isFailure-impl(obj3)) {
                                                obj3 = null;
                                            }
                                            str8 = (String) obj3;
                                            if (str8 == null) {
                                                str3 = str8;
                                            }
                                            str9 = str3;
                                            if (str9.length() == 0) {
                                                str4 = str9;
                                            }
                                            str10 = str4;
                                            if (str10.length() == 0) {
                                                codecName = decoderAttempt2.getCodecName();
                                                if (codecName == null) {
                                                    str11 = "default";
                                                } else {
                                                    str11 = codecName;
                                                }
                                                str10 = str11;
                                            }
                                            return new ConfiguredVideoDecoder(mediaCodec, str10, mtkDecoderModeFpAppliedMtkUnpackerProfile);
                                        }
                                    } catch (Exception e8) {
                                        e = e8;
                                        mtkDecoderModeFpAppliedMtkUnpackerProfile = mtkDecoderModeFpAppliedMtkUnpackerProfile;
                                    }
                                } catch (Exception e9) {
                                    e = e9;
                                    mtkDecoderModeFpAppliedMtkUnpackerProfile = mtkDecoderModeFpAppliedMtkUnpackerProfile;
                                    jNanoTime = jNanoTime2;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                mtkDecoderModeFpAppliedMtkUnpackerProfile = mtkDecoderModeFpAppliedMtkUnpackerProfile;
                                jNanoTime = jNanoTime2;
                                Exception exc13 = e;
                                mediaCodec2 = mediaCodec;
                                long j7 = 1000000;
                                long jNanoTime15 = (System.nanoTime() - jNanoTime) / j7;
                                long jNanoTime16 = (System.nanoTime() - jNanoTime2) / j7;
                                Result.Companion companion12 = Result.Companion;
                                if (mediaCodec2 != null) {
                                    mediaCodec2.release();
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                obj = Result.constructor-impl(unit);
                                th = Result.exceptionOrNull-impl(obj);
                                if (th != null) {
                                    DiagnosticLog.w(TAG, "video decoder candidate release failed name=" + ((Object) str12), th);
                                }
                                Exception exc14 = exc13;
                                reportFailure("stage=configure phase=" + str13 + " phaseMs=" + jNanoTime15 + " elapsedMs=" + jNanoTime16 + " tuned=" + decoderAttempt2.fpFetchTuned() + " operatingRate=" + decoderAttempt2.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str, exc14);
                                DiagnosticLog.w(TAG, "video decoder configure failed name=" + ((Object) str12) + " phase=" + str13 + " phaseMs=" + jNanoTime15 + " elapsedMs=" + jNanoTime16 + " tuned=" + decoderAttempt.fpFetchTuned() + " operatingRate=" + decoderAttempt.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str + " size=" + this.width + "x" + this.height, exc14);
                                return null;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            decoderAttempt2 = decoderAttempt;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        decoderAttempt2 = decoderAttempt;
                        mtkDecoderModeFpAppliedMtkUnpackerProfile = mtkDecoderModeFpAppliedMtkUnpackerProfile;
                        jNanoTime = jNanoTime2;
                        Exception exc15 = e;
                        mediaCodec2 = mediaCodec;
                        long j8 = 1000000;
                        long jNanoTime17 = (System.nanoTime() - jNanoTime) / j8;
                        long jNanoTime18 = (System.nanoTime() - jNanoTime2) / j8;
                        Result.Companion companion13 = Result.Companion;
                        if (mediaCodec2 != null) {
                            mediaCodec2.release();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        obj = Result.constructor-impl(unit);
                        th = Result.exceptionOrNull-impl(obj);
                        if (th != null) {
                            DiagnosticLog.w(TAG, "video decoder candidate release failed name=" + ((Object) str12), th);
                        }
                        Exception exc16 = exc15;
                        reportFailure("stage=configure phase=" + str13 + " phaseMs=" + jNanoTime17 + " elapsedMs=" + jNanoTime18 + " tuned=" + decoderAttempt2.fpFetchTuned() + " operatingRate=" + decoderAttempt2.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str, exc16);
                        DiagnosticLog.w(TAG, "video decoder configure failed name=" + ((Object) str12) + " phase=" + str13 + " phaseMs=" + jNanoTime17 + " elapsedMs=" + jNanoTime18 + " tuned=" + decoderAttempt.fpFetchTuned() + " operatingRate=" + decoderAttempt.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str + " size=" + this.width + "x" + this.height, exc16);
                        return null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    decoderAttempt2 = decoderAttempt;
                    mtkDecoderModeFpAppliedMtkUnpackerProfile = mtkDecoderModeFpAppliedMtkUnpackerProfile;
                    jNanoTime = jNanoTime2;
                    mediaCodec = null;
                }
            } else {
                mediaCodecCreateByCodecName = createDecoder(str);
                mediaCodec = mediaCodecCreateByCodecName;
                Result.Companion companion14 = Result.Companion;
                VideoDecoder videoDecoder4 = this;
                obj2 = Result.constructor-impl(mediaCodec.getName());
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                str2 = (String) obj2;
                str3 = "";
                if (str2 == null) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                str5 = str4;
                if (str5.length() != 0) {
                    str12 = str5;
                }
                mtkDecoderModeFpAppliedMtkUnpackerProfile = MtkDecoderTuningKt.fpAppliedMtkUnpackerProfile(decoderAttempt.fpFetchMtkProfile(), str4);
                decoderAttempt2 = decoderAttempt;
                mediaFormatFpComposeShape = fpComposeShape(str, list, decoderAttempt2, mtkDecoderModeFpAppliedMtkUnpackerProfile);
                str13 = "configure";
                jNanoTime = System.nanoTime();
                if (decoderAttempt2.fpFetchTuned()) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        mediaFormatFpComposeShape.setInteger("low-latency", 1);
                    }
                    if (decoderAttempt2.fpFetchTuned()) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    it = listEmptyList.iterator();
                    while (it.hasNext()) {
                        str6 = str12;
                        str7 = str13;
                        mediaFormatFpComposeShape.setInteger((String) it.next(), 1);
                        str13 = str7;
                        str12 = str6;
                    }
                    str6 = str12;
                    str7 = str13;
                    this.configuredVendorLowLatency = !listEmptyList.isEmpty();
                    if (!decoderAttempt2.fpFetchTuned()) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        mediaFormatFpComposeShape.setInteger(VideoDecoderKt.PICTURE_ORDER_PARAMETER, 1);
                    }
                    mediaCodec.configure(mediaFormatFpComposeShape, surface, (MediaCrypto) null, 0);
                    str13 = "start";
                    jNanoTime = System.nanoTime();
                    mediaCodec.start();
                    this.startedLowLatency = z2;
                    this.startedPictureOrder = z3;
                    Result.Companion companion15 = Result.Companion;
                    VideoDecoder videoDecoder5 = this;
                    obj3 = Result.constructor-impl(mediaCodec.getName());
                    if (Result.isFailure-impl(obj3)) {
                        obj3 = null;
                    }
                    str8 = (String) obj3;
                    if (str8 == null) {
                        str3 = str8;
                    }
                    str9 = str3;
                    if (str9.length() == 0) {
                        str4 = str9;
                    }
                    str10 = str4;
                    if (str10.length() == 0) {
                        codecName = decoderAttempt2.getCodecName();
                        if (codecName == null) {
                            str11 = "default";
                        } else {
                            str11 = codecName;
                        }
                        str10 = str11;
                    }
                    return new ConfiguredVideoDecoder(mediaCodec, str10, mtkDecoderModeFpAppliedMtkUnpackerProfile);
                }
                z2 = false;
                if (z2) {
                    mediaFormatFpComposeShape.setInteger("low-latency", 1);
                }
                if (decoderAttempt2.fpFetchTuned()) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                it = listEmptyList.iterator();
                while (it.hasNext()) {
                    str6 = str12;
                    str7 = str13;
                    mediaFormatFpComposeShape.setInteger((String) it.next(), 1);
                    str13 = str7;
                    str12 = str6;
                }
                str6 = str12;
                str7 = str13;
                this.configuredVendorLowLatency = !listEmptyList.isEmpty();
                if (!decoderAttempt2.fpFetchTuned()) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z3) {
                    mediaFormatFpComposeShape.setInteger(VideoDecoderKt.PICTURE_ORDER_PARAMETER, 1);
                }
                mediaCodec.configure(mediaFormatFpComposeShape, surface, (MediaCrypto) null, 0);
                str13 = "start";
                jNanoTime = System.nanoTime();
                mediaCodec.start();
                this.startedLowLatency = z2;
                this.startedPictureOrder = z3;
                Result.Companion companion16 = Result.Companion;
                VideoDecoder videoDecoder6 = this;
                obj3 = Result.constructor-impl(mediaCodec.getName());
                if (Result.isFailure-impl(obj3)) {
                    obj3 = null;
                }
                str8 = (String) obj3;
                if (str8 == null) {
                    str3 = str8;
                }
                str9 = str3;
                if (str9.length() == 0) {
                    str4 = str9;
                }
                str10 = str4;
                if (str10.length() == 0) {
                    codecName = decoderAttempt2.getCodecName();
                    if (codecName == null) {
                        str11 = "default";
                    } else {
                        str11 = codecName;
                    }
                    str10 = str11;
                }
                return new ConfiguredVideoDecoder(mediaCodec, str10, mtkDecoderModeFpAppliedMtkUnpackerProfile);
            }
        } catch (Exception e14) {
            e = e14;
            decoderAttempt2 = decoderAttempt;
            mtkDecoderModeFpAppliedMtkUnpackerProfile = mtkDecoderModeFpAppliedMtkUnpackerProfile;
            jNanoTime = jNanoTime2;
            mediaCodec = null;
        }
        Exception exc17 = e;
        mediaCodec2 = mediaCodec;
        long j9 = 1000000;
        long jNanoTime19 = (System.nanoTime() - jNanoTime) / j9;
        long jNanoTime110 = (System.nanoTime() - jNanoTime2) / j9;
        try {
            Result.Companion companion17 = Result.Companion;
            if (mediaCodec2 != null) {
                mediaCodec2.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.constructor-impl(unit);
        } catch (Throwable th4) {
            Result.Companion companion18 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th4));
        }
        th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            DiagnosticLog.w(TAG, "video decoder candidate release failed name=" + ((Object) str12), th);
        }
        Exception exc18 = exc17;
        reportFailure("stage=configure phase=" + str13 + " phaseMs=" + jNanoTime19 + " elapsedMs=" + jNanoTime110 + " tuned=" + decoderAttempt2.fpFetchTuned() + " operatingRate=" + decoderAttempt2.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str, exc18);
        DiagnosticLog.w(TAG, "video decoder configure failed name=" + ((Object) str12) + " phase=" + str13 + " phaseMs=" + jNanoTime19 + " elapsedMs=" + jNanoTime110 + " tuned=" + decoderAttempt.fpFetchTuned() + " operatingRate=" + decoderAttempt.fpFetchOperatingFreq() + " mtkTuning=" + mtkDecoderModeFpAppliedMtkUnpackerProfile.getDiagnosticName() + " mime=" + str + " size=" + this.width + "x" + this.height, exc18);
        return null;
    }

    private final String fpLookupLowLatencyUnpacker(String str) {
        Object obj;
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            VideoDecoder videoDecoder = this;
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
            ArrayList arrayList = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                MediaCodecInfo mediaCodecInfo2 = mediaCodecInfo;
                if (!mediaCodecInfo2.isEncoder()) {
                    String[] supportedTypes = mediaCodecInfo2.getSupportedTypes();
                    Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                    if (ArraysKt.contains(supportedTypes, str)) {
                        arrayList.add(mediaCodecInfo);
                    }
                }
            }
            ArrayList<MediaCodecInfo> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (MediaCodecInfo mediaCodecInfo3 : arrayList2) {
                String name = mediaCodecInfo3.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                arrayList3.add(new DecoderCandidate(name, mediaCodecInfo3.isHardwareAccelerated(), mediaCodecInfo3.isAlias(), mediaCodecInfo3.getCapabilitiesForType(str).isFeatureSupported("low-latency")));
            }
            obj = Result.constructor-impl(VideoDecoderKt.fpLowLatencyUnpackerTag(arrayList3));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final boolean fpListsImgOrder(MediaCodec mediaCodec) {
        Object obj;
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            VideoDecoder videoDecoder = this;
            obj = Result.constructor-impl(Boolean.valueOf(mediaCodec.getSupportedVendorParameters().contains(VideoDecoderKt.PICTURE_ORDER_PARAMETER)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    private final String fpSoftwareUnpackerTag(String str) {
        MediaCodecInfo mediaCodecInfo;
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        int i = 0;
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
        MediaCodecInfo[] mediaCodecInfoArr = codecInfos;
        int length = mediaCodecInfoArr.length;
        while (true) {
            if (i >= length) {
                mediaCodecInfo = null;
                break;
            }
            mediaCodecInfo = mediaCodecInfoArr[i];
            MediaCodecInfo mediaCodecInfo2 = mediaCodecInfo;
            if (!mediaCodecInfo2.isEncoder() && mediaCodecInfo2.isSoftwareOnly()) {
                String[] supportedTypes = mediaCodecInfo2.getSupportedTypes();
                Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                if (ArraysKt.contains(supportedTypes, str)) {
                    break;
                }
            }
            i++;
        }
        MediaCodecInfo mediaCodecInfo3 = mediaCodecInfo;
        if (mediaCodecInfo3 != null) {
            return mediaCodecInfo3.getName();
        }
        return null;
    }

    private final MediaCodec createDecoder(String mime) throws IOException {
        MediaCodecInfo mediaCodecInfo;
        if (Build.VERSION.SDK_INT >= 29 && Intrinsics.areEqual(mime, "video/hevc") && this.preferSoftwareHevcDecoder) {
            int i = 0;
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
            MediaCodecInfo[] mediaCodecInfoArr = codecInfos;
            int length = mediaCodecInfoArr.length;
            while (true) {
                if (i >= length) {
                    mediaCodecInfo = null;
                    break;
                }
                mediaCodecInfo = mediaCodecInfoArr[i];
                MediaCodecInfo mediaCodecInfo2 = mediaCodecInfo;
                if (!mediaCodecInfo2.isEncoder() && mediaCodecInfo2.isSoftwareOnly()) {
                    String[] supportedTypes = mediaCodecInfo2.getSupportedTypes();
                    Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                    if (ArraysKt.contains(supportedTypes, mime)) {
                        break;
                    }
                }
                i++;
            }
            MediaCodecInfo mediaCodecInfo3 = mediaCodecInfo;
            if (mediaCodecInfo3 != null) {
                try {
                    MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(mediaCodecInfo3.getName());
                    Intrinsics.checkNotNullExpressionValue(mediaCodecCreateByCodecName, "createByCodecName(...)");
                    return mediaCodecCreateByCodecName;
                } catch (Exception e) {
                    DiagnosticLog.w(TAG, "software HEVC decoder unavailable name=" + mediaCodecInfo3.getName(), e);
                }
            }
        }
        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(mime);
        Intrinsics.checkNotNullExpressionValue(mediaCodecCreateDecoderByType, "createDecoderByType(...)");
        return mediaCodecCreateDecoderByType;
    }

    private final long fpNativeClkOf(VideoJob.Frame frame) {
        if (this.pacingDelay == null || frame.fpFetchSenderNanos() <= 0 || frame.fpFetchArrivalNanos() <= 0) {
            return 0L;
        }
        return this.pacer.localTime(frame.fpFetchSenderNanos(), frame.fpFetchArrivalNanos());
    }

    private final void detach(SurfaceDetachRequest request) {
        Object obj;
        synchronized (this.outputLock) {
            DetachOutcome detachOutcome = DetachOutcome.RELEASED;
            try {
                try {
                    DetachOutcome detachOutcomeFpUnmountOp = VideoSurfaceHandoffKt.fpUnmountOp(this.outputSurface, request.getSurface(), request.getPark(), this.decoder != null);
                    int i = WhenMappings.$EnumSwitchMapping$0[detachOutcomeFpUnmountOp.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            ParkingOutput parkingOutput = this.parking;
                            if (parkingOutput == null) {
                                parkingOutput = new ParkingOutput(this.width, this.height);
                                this.parking = parkingOutput;
                            }
                            try {
                                MediaCodec mediaCodec = this.decoder;
                                if (mediaCodec == null) {
                                    throw new IllegalStateException("Required value was null.".toString());
                                }
                                fpOpAwaitNotDequeuing(mediaCodec);
                                mediaCodec.setOutputSurface(parkingOutput.getSurface());
                                fpShutSliceProcessor();
                                this.outputSurface = parkingOutput.getSurface();
                                this.backlogRecovery.reset();
                                fpReconcileVisualWorkerPriority(false);
                                DiagnosticLog.i(TAG, "video decoder parked off screen");
                                try {
                                    Result.Companion companion = Result.Companion;
                                    VideoDecoder videoDecoder = this;
                                    this.report.invoke("video decoder parked off screen");
                                    obj = Result.constructor-impl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.Companion;
                                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                                Result.box-impl(obj);
                            } catch (Exception e) {
                                DiagnosticLog.w(TAG, "video decoder could not park; releasing it", e);
                                detachOutcomeFpUnmountOp = DetachOutcome.RELEASED;
                                this.outputSurface = null;
                                fpReconcileVisualWorkerPriority(false);
                                releaseDecoder();
                                Unit unit = Unit.INSTANCE;
                            }
                        } else {
                            if (i != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.outputSurface = null;
                            fpReconcileVisualWorkerPriority(false);
                            releaseDecoder();
                            DiagnosticLog.i(TAG, "video decoder detached from surface");
                        }
                    }
                    request.complete(detachOutcomeFpUnmountOp);
                    Unit unit2 = Unit.INSTANCE;
                } catch (Throwable th2) {
                    request.complete(detachOutcome);
                    throw th2;
                }
            } catch (Exception e2) {
                DetachOutcome detachOutcome2 = DetachOutcome.RELEASED;
                this.outputSurface = null;
                fpReconcileVisualWorkerPriority(false);
                releaseDecoder();
                throw e2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    private final void fpOpChangeSurface(Surface surface) {
        boolean z;
        synchronized (this.outputLock) {
            Surface surface2 = this.outputSurface;
            if (surface2 == surface) {
                return;
            }
            boolean z2 = true;
            if (surface2 == null) {
                z = false;
            } else {
                ParkingOutput parkingOutput = this.parking;
                if (surface2 == (parkingOutput != null ? parkingOutput.getSurface() : null)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            this.outputSurface = surface;
            if (surface == null) {
                fpReconcileVisualWorkerPriority(false);
                releaseDecoder();
                this.queue.fpDiscardActiveChain();
                DiagnosticLog.i(TAG, "video decoder detached from surface");
                return;
            }
            ParkingOutput parkingOutput2 = this.parking;
            if (surface == (parkingOutput2 != null ? parkingOutput2.getSurface() : null)) {
                z2 = false;
            }
            fpReconcileVisualWorkerPriority(z2);
            MediaCodec mediaCodec = this.decoder;
            if (mediaCodec != null && this.frameProcessor == null && !PluginRegistry.INSTANCE.hasVideoSurfaceHook()) {
                try {
                    fpOpAwaitNotDequeuing(mediaCodec);
                    mediaCodec.setOutputSurface(surface);
                    if (z && this.referenceChain.getNeedsKeyFrame()) {
                        try {
                            Result.Companion companion = Result.Companion;
                            VideoDecoder videoDecoder = this;
                            mediaCodec.flush();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        this.backlogRecovery.reset();
                        fpReqTokSliceIfDue();
                    }
                    DiagnosticLog.i(TAG, "video decoder output surface updated");
                    try {
                        Result.Companion companion3 = Result.Companion;
                        VideoDecoder videoDecoder2 = this;
                        this.report.invoke("video decoder output surface updated");
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    fpCloseParkingIfUnused();
                    return;
                } catch (Exception e) {
                    DiagnosticLog.w(TAG, "video decoder output surface update failed; reconfiguring", e);
                }
            }
            releaseDecoder();
            fpCloseParkingIfUnused();
            this.queue.fpDiscardActiveChain();
            this.referenceChain.reset();
            VideoJob.Config config = this.lastConfig;
            if (config != null) {
                fpConfigureUnpacker(config);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void fpCloseParkingIfUnused() {
        ParkingOutput current = this.parking;
        if (current == null) {
            return;
        }
        Surface target = this.outputSurface;
        if (target != null && target != current.getSurface()) {
            this.parking = null;
            try {
                current.close();
            } catch (Throwable th) {
                DiagnosticLog.w(TAG, "parking output close failed", th);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void feed$default(VideoDecoder videoDecoder, byte[] bArr, long j, long j2, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        videoDecoder.feed(bArr, j, j2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void feed(byte[] nalus, long receivedNs, long presentNs) throws NoWhenBranchMatchedException {
        byte[] annexB = MediaCodecSupport.INSTANCE.toAnnexB(nalus);
        VideoJob.Config config = this.lastConfig;
        if (config == null || this.outputSurface == null) {
            return;
        }
        if (annexB.length == 0) {
            recover("invalid video access unit");
            return;
        }
        if (!this.referenceChain.accepts(annexB, config.getCodec())) {
            fpReqTokSliceIfDue();
            return;
        }
        if (this.decoder == null) {
            fpConfigureUnpacker(config);
        }
        final MediaCodec mediaCodec = this.decoder;
        if (mediaCodec == null) {
            return;
        }
        if (this.referenceChain.getNeedsKeyFrame() && VideoRecoveryFrameAge.INSTANCE.fpVerifyObsolete(System.nanoTime(), receivedNs, this.queue.fpBacklogAfterActive())) {
            this.queue.fpDiscardActiveChain();
            this.backlogRecovery.reset();
            fpReqTokSliceIfDue();
            return;
        }
        if (!this.submittedFrameLogged) {
            this.submittedFrameLogged = true;
            DiagnosticLog.i(TAG, "video decoder first input avcc=" + nalus.length + " annexB=" + annexB.length);
        }
        int iAcquire$default = DecoderInputPump.acquire$default(DecoderInputPump.INSTANCE, new Function0() { // from class: com.shilapi.xcertplay.media.VideoDecoder$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.running);
            }
        }, new Function0() { // from class: com.shilapi.xcertplay.media.VideoDecoder$$ExternalSyntheticLambda1
            public final Object invoke() {
                return VideoDecoder.feed$lambda$50(this.f$0, mediaCodec);
            }
        }, new Function0() { // from class: com.shilapi.xcertplay.media.VideoDecoder$$ExternalSyntheticLambda2
            public final Object invoke() {
                return Integer.valueOf(VideoDecoder.feed$lambda$51(mediaCodec));
            }
        }, null, 0L, 24, null);
        if (iAcquire$default < 0) {
            fpOpDropMtkTuning("video decoder input stalled");
            fpOpDropMtkCodec2LowLatency("video decoder input stalled");
            recover("video decoder input stalled");
            return;
        }
        ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iAcquire$default);
        if (inputBuffer == null) {
            throw new IllegalStateException("Decoder input buffer unavailable".toString());
        }
        inputBuffer.clear();
        if (annexB.length <= inputBuffer.remaining()) {
            inputBuffer.put(annexB);
            long jNanoTime = presentNs > 0 ? presentNs / ((long) 1000) : System.nanoTime() / ((long) 1000);
            synchronized (this.outputLock) {
                long jNanoTime2 = System.nanoTime();
                if (this.lastQueuedNanos != 0 && jNanoTime2 - this.lastQueuedNanos > STILL_GAP_NS) {
                    this.resumedAtNanos = jNanoTime2;
                }
                if (this.outputThread != null && (this.lastQueuedNanos == 0 || jNanoTime2 - this.lastQueuedNanos > STILL_GAP_NS)) {
                    this.outputLock.notifyAll();
                }
                this.lastQueuedNanos = jNanoTime2;
                long[] jArr = this.queuedPresentationUs;
                int i = this.queuedSlot;
                jArr[i] = jNanoTime;
                this.queuedAtNanos[i] = jNanoTime2;
                this.queuedPaced[i] = presentNs > 0;
                this.queuedBeforePause[i] = false;
                if (presentNs > 0) {
                    long j = this.lastQueuedLocalNanos;
                    if (j != 0 && presentNs - j > SENDER_PAUSE_NS) {
                        for (int i2 : this.recentPacedSlots) {
                            if (i2 >= 0) {
                                this.queuedBeforePause[i2] = true;
                            }
                        }
                    }
                    this.lastQueuedLocalNanos = presentNs;
                    int[] iArr = this.recentPacedSlots;
                    ArraysKt.copyInto(iArr, iArr, 1, 0, 2);
                    this.recentPacedSlots[0] = this.queuedSlot;
                }
                this.queuedSlot = (this.queuedSlot + 1) % this.queuedPresentationUs.length;
                Unit unit = Unit.INSTANCE;
            }
            mediaCodec.queueInputBuffer(iAcquire$default, 0, annexB.length, jNanoTime, 0);
            this.referenceChain.fpOpOnQueued();
            if (this.outputThread == null) {
                drainOutput(mediaCodec);
                return;
            }
            return;
        }
        this.inputSizeHint = MAX_INPUT_SIZE;
        recover("video frame exceeded codec input capacity");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit feed$lambda$50(VideoDecoder videoDecoder, MediaCodec mediaCodec) {
        if (videoDecoder.outputThread == null) {
            videoDecoder.drainOutput(mediaCodec);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int feed$lambda$51(MediaCodec mediaCodec) {
        return mediaCodec.dequeueInputBuffer(10000L);
    }

    private final void recover(String reason) {
        DiagnosticLog.w(TAG, "Video recovery: " + reason + "; waiting for keyframe");
        this.stats.fpOnRescue();
        this.report.invoke("recovery: " + reason + "; waiting for keyframe");
        releaseDecoder();
        this.queue.fpDiscardActiveChain();
        this.referenceChain.reset();
        fpReqTokSliceIfDue();
    }

    private final void fpReqTokSliceIfDue() {
        long jNanoTime = System.nanoTime();
        long j = this.lastKeyFrameRequestNs;
        if (j == 0 || jNanoTime - j >= 1000000000) {
            this.lastKeyFrameRequestNs = jNanoTime;
            this.requestKeyFrame.invoke();
        }
    }

    private final int fpOpQueuedSlotOf(long j) {
        int length = this.queuedPresentationUs.length;
        for (int i = 0; i < length; i++) {
            if (this.queuedPresentationUs[i] == j) {
                return i;
            }
        }
        return -1;
    }

    private final void drainOutput(MediaCodec codec) {
        MediaCodec.BufferInfo bufferInfo = this.drainBufferInfo;
        while (this.running && fpProcessOut(codec, codec.dequeueOutputBuffer(bufferInfo, 0L), bufferInfo)) {
        }
    }

    private final boolean fpProcessOut(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        long nanos;
        if (i == -1) {
            return false;
        }
        if (i != -2) {
            if (i >= 0) {
                Surface surface = this.outputSurface;
                if (surface != null) {
                    ParkingOutput parkingOutput = this.parking;
                    if (surface != (parkingOutput != null ? parkingOutput.getSurface() : null)) {
                        long jNanoTime = System.nanoTime();
                        int iFpOpQueuedSlotOf = fpOpQueuedSlotOf(bufferInfo.presentationTimeUs);
                        long j = iFpOpQueuedSlotOf >= 0 ? this.queuedAtNanos[iFpOpQueuedSlotOf] : 0L;
                        boolean z = 1 <= j && j < this.resumedAtNanos;
                        if (j > 0 && !z) {
                            long j2 = jNanoTime - j;
                            this.stats.fpOnUnpackLatency(j2);
                            this.liveDecodeNanos.addAndGet(j2);
                            this.liveDecodeSamples.incrementAndGet();
                        }
                        PacingDelay pacingDelay = this.pacingDelay;
                        boolean z2 = pacingDelay != null && iFpOpQueuedSlotOf >= 0 && this.queuedPaced[iFpOpQueuedSlotOf];
                        long j3 = bufferInfo.presentationTimeUs * ((long) 1000);
                        boolean z3 = z2 && this.queuedBeforePause[iFpOpQueuedSlotOf];
                        if (!z2 || pacingDelay == null) {
                            nanos = 0;
                        } else {
                            if (!z && !z3) {
                                pacingDelay.onFrame(jNanoTime - j3);
                            }
                            this.stats.fpOnPacingWait(pacingDelay.getNanos());
                            nanos = j3 + pacingDelay.getNanos();
                        }
                        long j4 = nanos - jNanoTime;
                        if (1 <= j4 && j4 < 1000000001) {
                            mediaCodec.releaseOutputBuffer(i, nanos);
                        } else {
                            if (pacingDelay != null && !z && !z3) {
                                this.stats.fpOpOnLate();
                            }
                            mediaCodec.releaseOutputBuffer(i, true);
                        }
                        this.stats.fpOpOnRendered();
                        this.liveRendered.incrementAndGet();
                        if (!this.renderedFrameLogged) {
                            this.renderedFrameLogged = true;
                            this.report.invoke("first frame rendered");
                            DiagnosticLog.i(TAG, "video decoder rendered first frame bytes=" + bufferInfo.size);
                        }
                        if ((bufferInfo.flags & 4) != 0) {
                            return false;
                        }
                    }
                }
                mediaCodec.releaseOutputBuffer(i, false);
                if ((bufferInfo.flags & 4) == 0) {
                    return true;
                }
            }
            return false;
        }
        MediaFormat outputFormat = mediaCodec.getOutputFormat();
        Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
        fpTraceOutShape(outputFormat);
        return true;
    }

    private final void fpTraceOutShape(MediaFormat mediaFormat) {
        this.report.invoke("output format requested=" + this.width + "x" + this.height + " coded=" + AndroidMediaSinkKt.intOrNull(mediaFormat, "width") + "x" + AndroidMediaSinkKt.intOrNull(mediaFormat, "height") + " crop=" + AndroidMediaSinkKt.intOrNull(mediaFormat, "crop-left") + "," + AndroidMediaSinkKt.intOrNull(mediaFormat, "crop-top") + "," + AndroidMediaSinkKt.intOrNull(mediaFormat, "crop-right") + "," + AndroidMediaSinkKt.intOrNull(mediaFormat, "crop-bottom") + " stride=" + AndroidMediaSinkKt.intOrNull(mediaFormat, "stride") + " slice=" + AndroidMediaSinkKt.intOrNull(mediaFormat, "slice-height") + " color=" + AndroidMediaSinkKt.intOrNull(mediaFormat, "color-standard") + "/" + AndroidMediaSinkKt.intOrNull(mediaFormat, "color-range") + "/" + AndroidMediaSinkKt.intOrNull(mediaFormat, "color-transfer"));
        Integer numIntOrNull = AndroidMediaSinkKt.intOrNull(mediaFormat, "width");
        Integer numIntOrNull2 = AndroidMediaSinkKt.intOrNull(mediaFormat, "height");
        Integer numIntOrNull3 = AndroidMediaSinkKt.intOrNull(mediaFormat, "stride");
        Integer numIntOrNull4 = AndroidMediaSinkKt.intOrNull(mediaFormat, "slice-height");
        Integer numIntOrNull5 = AndroidMediaSinkKt.intOrNull(mediaFormat, "color-standard");
        Integer numIntOrNull6 = AndroidMediaSinkKt.intOrNull(mediaFormat, "color-range");
        Integer numIntOrNull7 = AndroidMediaSinkKt.intOrNull(mediaFormat, "color-transfer");
        StringBuilder sb = new StringBuilder("video decoder output format size=");
        sb.append(numIntOrNull);
        sb.append("x");
        sb.append(numIntOrNull2);
        sb.append(" stride=");
        sb.append(numIntOrNull3);
        sb.append(" slice=");
        sb.append(numIntOrNull4);
        sb.append(" standard=");
        sb.append(numIntOrNull5);
        sb.append(" range=");
        sb.append(numIntOrNull6);
        sb.append(" transfer=");
        sb.append(numIntOrNull7);
        DiagnosticLog.i(TAG, sb.toString());
    }

    private final void reportFailure(String context, Throwable error) {
        int i = this.failureReports;
        if (i >= 8) {
            return;
        }
        this.failureReports = i + 1;
        try {
            Result.Companion companion = Result.Companion;
            VideoDecoder videoDecoder = this;
            this.report.invoke("decoder failed api=" + Build.VERSION.SDK_INT + " " + context + " " + MediaFailureSummary.INSTANCE.describe(error));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void releaseDecoder() {
        Object obj;
        Object obj2;
        Object obj3;
        int iMyTid = Process.myTid();
        try {
            Result.Companion companion = Result.Companion;
            VideoDecoder videoDecoder = this;
            obj = Result.constructor-impl(Integer.valueOf(Process.getThreadPriority(iMyTid)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        try {
            Result.Companion companion3 = Result.Companion;
            VideoDecoder videoDecoder2 = this;
            Process.setThreadPriority(1);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        try {
            fpDropUnpackerAtActivePriority();
            if (num != null) {
                int iIntValue = num.intValue();
                try {
                    Result.Companion companion5 = Result.Companion;
                    VideoDecoder videoDecoder3 = this;
                    Process.setThreadPriority(iIntValue);
                    obj3 = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                }
            }
        } finally {
            if (num != null) {
                int iIntValue2 = num.intValue();
                try {
                    Result.Companion companion7 = Result.Companion;
                    Process.setThreadPriority(iIntValue2);
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th4));
                }
                Result.box-impl(obj2);
            }
        }
    }

    private final void fpDropUnpackerAtActivePriority() {
        MediaCodec mediaCodec;
        this.backlogRecovery.reset();
        synchronized (this.outputLock) {
            mediaCodec = this.decoder;
            this.decoder = null;
            fpOpAwaitNotDequeuing(mediaCodec);
            Unit unit = Unit.INSTANCE;
        }
        this.configuredRate = 0;
        this.configuredMtkMode = MtkDecoderMode.NONE;
        this.configuredMtkCodec2LowLatency = false;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Exception unused) {
            }
            try {
                mediaCodec.release();
            } catch (Exception unused2) {
            }
        }
        fpShutSliceProcessor();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpOpReconfigureForSurfaceHooks() throws NoWhenBranchMatchedException {
        String strVideoSurfaceHookToken = PluginRegistry.INSTANCE.videoSurfaceHookToken();
        this.lastObservedSurfaceHookToken = strVideoSurfaceHookToken;
        if (Intrinsics.areEqual(strVideoSurfaceHookToken, this.appliedSurfaceHookToken)) {
            return;
        }
        Surface surface = this.outputSurface;
        if (surface != null) {
            ParkingOutput parkingOutput = this.parking;
            if (surface != (parkingOutput != null ? parkingOutput.getSurface() : null)) {
                DiagnosticLog.i(TAG, "video surface hooks changed; reconfiguring decoder pipeline");
                releaseDecoder();
                this.queue.fpDiscardActiveChain();
                this.referenceChain.reset();
                this.appliedSurfaceHookToken = strVideoSurfaceHookToken;
                VideoJob.Config config = this.lastConfig;
                if (config != null) {
                    fpConfigureUnpacker(config);
                    fpReqTokSliceIfDue();
                    return;
                }
                return;
            }
        }
        this.appliedSurfaceHookToken = strVideoSurfaceHookToken;
    }

    private final void fpShutSliceProcessor() {
        VideoSurfaceProcessor videoSurfaceProcessor = this.frameProcessor;
        Unit unit = null;
        this.frameProcessor = null;
        try {
            Result.Companion companion = Result.Companion;
            VideoDecoder videoDecoder = this;
            if (videoSurfaceProcessor != null) {
                videoSurfaceProcessor.close();
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void fpOpAwaitNotDequeuing(MediaCodec mediaCodec) {
        if (mediaCodec == null) {
            return;
        }
        long jNanoTime = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(500L);
        boolean z = false;
        while (this.dequeuing == mediaCodec) {
            long millis = TimeUnit.NANOSECONDS.toMillis(jNanoTime - System.nanoTime());
            if (millis <= 0) {
                break;
            }
            try {
                this.outputLock.wait(millis);
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private final void joinUninterruptibly(Thread thread, long timeoutMillis) {
        long jNanoTime = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMillis);
        boolean z = false;
        while (thread.isAlive()) {
            long millis = TimeUnit.NANOSECONDS.toMillis(jNanoTime - System.nanoTime());
            if (millis <= 0) {
                break;
            }
            try {
                thread.join(millis);
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: compiled from: VideoDecoder.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoDecoder$Companion;", "", "<init>", "()V", "TAG", "", "MAX_INPUT_SIZE", "", "OUTPUT_TIMEOUT_US", "", "OUTPUT_IDLE_WAIT_MS", "OUTPUT_EXIT_WAIT_MS", "INPUT_TIMEOUT_US", "MAX_PACING_AHEAD_NS", "STILL_GAP_NS", "SENDER_PAUSE_NS", "PAUSE_HELD_FRAMES", "START_CODE", "", "getSTART_CODE", "()[B", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final byte[] fpFetchCode() {
            return VideoDecoder.START_CODE;
        }
    }
}
