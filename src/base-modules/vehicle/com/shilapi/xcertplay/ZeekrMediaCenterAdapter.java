package com.shilapi.xcertplay;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.util.AtomicFile;
import android.util.Base64;
import androidx.core.content.FileProvider;
import com.shilapi.xcertplay.host.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ZeekrMediaCenterAdapter.kt */
@Metadata(d1 = {"\u0000å\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007*\u0003VYf\b\u0000\u0018\u0000 §\u00012\u00060\u0001j\u0002`\u0002:\b¤\u0001¥\u0001¦\u0001§\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010i\u001a\u00020\u000eJ\b\u0010j\u001a\u00020\u000eH\u0002J.\u0010n\u001a\u00020\u001d2\u0006\u0010o\u001a\u00020\b2\u0006\u0010p\u001a\u00020'2\n\b\u0002\u0010q\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010r\u001a\u00020\bH\u0002J\u0010\u0010s\u001a\u00020\u000e2\u0006\u0010t\u001a\u00020!H\u0002J\u0018\u0010u\u001a\u00020\u000e2\u0006\u0010v\u001a\u00020!2\u0006\u0010w\u001a\u00020'H\u0002J\u0018\u0010x\u001a\u00020\u000e2\u0006\u0010y\u001a\u00020!2\u0006\u0010v\u001a\u00020!H\u0002J\b\u0010z\u001a\u00020\u000eH\u0002JH\u0010{\u001a\u00020\u000e2\u0006\u0010|\u001a\u00020'2\u0006\u0010}\u001a\u00020'2\u0006\u0010~\u001a\u00020'2\b\u0010\u007f\u001a\u0004\u0018\u00010H2\u000b\b\u0002\u0010\u0080\u0001\u001a\u0004\u0018\u00010'2\u000b\b\u0002\u0010\u0081\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010\u0082\u0001J\u0010\u0010\u0083\u0001\u001a\u00020\u000e2\u0007\u0010\u0084\u0001\u001a\u00020\u001dJ%\u0010\u0085\u0001\u001a\u0004\u0018\u0001082\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010'2\u0007\u0010\u0081\u0001\u001a\u000208H\u0002¢\u0006\u0003\u0010\u0086\u0001J&\u0010\u0087\u0001\u001a\u00020\u000e2\u0007\u0010\u0088\u0001\u001a\u00020'2\u0007\u0010\u0089\u0001\u001a\u00020'2\u000b\b\u0002\u0010\u0080\u0001\u001a\u0004\u0018\u00010'J\u0007\u0010\u008a\u0001\u001a\u00020\u000eJ+\u0010\u008d\u0001\u001a\u00020\u000e2\u0007\u0010\u008e\u0001\u001a\u00020'2\u0019\b\u0002\u0010\u008f\u0001\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rJ\t\u0010\u0090\u0001\u001a\u00020\u000eH\u0002J\u0012\u0010\u0091\u0001\u001a\u00020M2\u0007\u0010\u0092\u0001\u001a\u00020HH\u0002J\u001b\u0010\u0093\u0001\u001a\u00020\u000e2\u0007\u0010\u0094\u0001\u001a\u00020\b2\u0007\u0010\u0095\u0001\u001a\u00020\bH\u0002J\t\u0010\u0096\u0001\u001a\u00020\u000eH\u0002J\u0013\u0010\u0097\u0001\u001a\f \u0012*\u0005\u0018\u00010\u0098\u00010\u0098\u0001H\u0002J(\u0010\u0099\u0001\u001a\u00020\u000e2\u0007\u0010\u0094\u0001\u001a\u00020\b2\u0014\u0010\u009a\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009b\u0001\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0019\u0010\u009c\u0001\u001a\u00020\u000e2\u000e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u009e\u0001H\u0002J\"\u0010\u009f\u0001\u001a\u00020\u000e2\t\b\u0002\u0010\u008e\u0001\u001a\u00020'2\f\b\u0002\u0010 \u0001\u001a\u0005\u0018\u00010¡\u0001H\u0002J\t\u0010¢\u0001\u001a\u00020\u000eH\u0002J\t\u0010£\u0001\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0012*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010:\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010;0;0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010=\u001a\u0004\u0018\u00010'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b>\u0010?R\u000e\u0010B\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010F\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010O\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010A\u001a\u0004\bP\u0010QR\u000e\u0010S\u001a\u00020TX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u00020VX\u0082\u0004¢\u0006\u0004\n\u0002\u0010WR\u0010\u0010X\u001a\u00020YX\u0082\u0004¢\u0006\u0004\n\u0002\u0010ZR\u000e\u0010[\u001a\u00020\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u00020fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010gR\u000e\u0010h\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010k\u001a\u00020\\X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0014\u0010\u008b\u0001\u001a\u00020\u001d8F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006¨\u0001"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "context", "Landroid/content/Context;", "executor", "Ljava/util/concurrent/Executor;", "sourceType", "", "positionClock", "Lcom/shilapi/xcertplay/PlaybackPositionClock;", "partExecutor", "command", "Lkotlin/Function1;", "", "<init>", "(Landroid/content/Context;Ljava/util/concurrent/Executor;ILcom/shilapi/xcertplay/PlaybackPositionClock;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)V", "app", "kotlin.jvm.PlatformType", "main", "Landroid/os/Handler;", "disabled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "queued", "pending", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter$Cover;", "playing", "", "track", "Lcom/shilapi/xcertplay/ZeekrMediaCenterProtocol$Track;", "info", "Landroid/os/IBinder;", "playbackInfo", "Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter$PlaybackInfo;", "publishedTrack", "publishedSnapshot", "publishedUuid", "", "api", "token", "supportBinder", "mediaPart", "widget", "publicationCheckQueued", "publicationCheck", "Ljava/lang/Runnable;", "phase", "bound", "registrationRequested", "clientConfigured", "wheelReceiverRegistered", "playRevision", "Ljava/util/concurrent/atomic/AtomicLong;", "requestedPlayRevision", "", "lastOwnerState", "lyrics", "Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter$Lyrics;", "lyricPending", "appIcon", "getAppIcon", "()Ljava/lang/String;", "appIcon$delegate", "Lkotlin/Lazy;", "pngRead", "drawableRead", "currentMediaId", "coverVersion", "coverBitmap", "Ljava/lang/ref/WeakReference;", "Landroid/graphics/Bitmap;", "coverGeneration", "coverFile", "Ljava/io/File;", "coverUri", "Landroid/net/Uri;", "infoPublishes", "directory", "getDirectory", "()Ljava/io/File;", "directory$delegate", "death", "Landroid/os/IBinder$DeathRecipient;", "wheelReceiver", "com/shilapi/xcertplay/ZeekrMediaCenterAdapter$wheelReceiver$1", "Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter$wheelReceiver$1;", "connection", "com/shilapi/xcertplay/ZeekrMediaCenterAdapter$connection$1", "Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter$connection$1;", "apiCallback", "Lcom/shilapi/xcertplay/SafeZeekrBinder;", "partCallback", "widgetCallback", "progressQueued", "progressRefused", "widgetProgressRefused", "widgetProgressPushes", "progressPushes", "ticks", "progressTick", "com/shilapi/xcertplay/ZeekrMediaCenterAdapter$progressTick$1", "Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter$progressTick$1;", "postPublishProgress", "scheduleProgress", "pushProgress", "client", "getClient$common", "()Lcom/shilapi/xcertplay/SafeZeekrBinder;", "enqueueControl", "index", "source", "completion", "transaction", "registerClient", "service", "configureClient", "current", "path", "registerMediaPart", "support", "schedulePublicationCheck", "updateTrack", "title", "artist", "album", "artwork", "mediaId", "durationMillis", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/Long;)V", "setPlayingState", "isPlaying", "positionMillis", "(Ljava/lang/String;J)Ljava/lang/Long;", "updateLyric", "line", "lrc", "refresh", "isAvailable", "()Z", "recordFocusOwner", "reason", "result", "scheduleUpdate", "prepareCover", "original", "recordIconRead", "code", "uid", "publish", "launchIntent", "Landroid/app/PendingIntent;", "transact", "write", "Landroid/os/Parcel;", "submit", "action", "Lkotlin/Function0;", "fail", "error", "", "cleanup", "close", "Cover", "Lyrics", "PlaybackInfo", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrMediaCenterAdapter implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MAX_LYRICS_CHARS = 32768;
    private static final int MAX_LYRIC_LINE_CHARS = 512;
    private static final String PACKAGE = "com.zeekr.mediacenter";
    private static final long POST_PUBLISH_PROGRESS_DELAY_MILLIS = 80;
    private static final long PROGRESS_MILLIS = 250;
    private static final ThreadPoolExecutor mediaPartWorker;
    private static final ScheduledExecutorService watchdog;
    private static final ThreadPoolExecutor worker;
    private IBinder api;
    private final SafeZeekrBinder apiCallback;
    private final Context app;

    /* JADX INFO: renamed from: appIcon$delegate, reason: from kotlin metadata */
    private final Lazy appIcon;
    private boolean bound;
    private final SafeZeekrBinder client;
    private boolean clientConfigured;
    private final AtomicBoolean closed;
    private final Function1<Integer, Unit> command;
    private final ZeekrMediaCenterAdapter$connection$1 connection;
    private WeakReference<Bitmap> coverBitmap;
    private File coverFile;
    private int coverGeneration;
    private Uri coverUri;
    private long coverVersion;
    private String currentMediaId;
    private final IBinder.DeathRecipient death;

    /* JADX INFO: renamed from: directory$delegate, reason: from kotlin metadata */
    private final Lazy directory;
    private final AtomicBoolean disabled;
    private final AtomicBoolean drawableRead;
    private final Executor executor;
    private volatile IBinder info;
    private int infoPublishes;
    private String lastOwnerState;
    private final AtomicBoolean lyricPending;
    private final AtomicReference<Lyrics> lyrics;
    private final Handler main;
    private IBinder mediaPart;
    private final SafeZeekrBinder partCallback;
    private final Executor partExecutor;
    private final AtomicReference<Cover> pending;
    private volatile String phase;
    private final AtomicLong playRevision;
    private volatile PlaybackInfo playbackInfo;
    private volatile boolean playing;
    private final AtomicBoolean pngRead;
    private final PlaybackPositionClock positionClock;
    private final Runnable postPublishProgress;
    private int progressPushes;
    private final AtomicBoolean progressQueued;
    private boolean progressRefused;
    private final ZeekrMediaCenterAdapter$progressTick$1 progressTick;
    private final Runnable publicationCheck;
    private final AtomicBoolean publicationCheckQueued;
    private ZeekrMediaCenterProtocol.Track publishedSnapshot;
    private PlaybackInfo publishedTrack;
    private String publishedUuid;
    private final AtomicBoolean queued;
    private boolean registrationRequested;
    private long requestedPlayRevision;
    private final int sourceType;
    private IBinder supportBinder;
    private int ticks;
    private volatile IBinder token;
    private volatile ZeekrMediaCenterProtocol.Track track;
    private final ZeekrMediaCenterAdapter$wheelReceiver$1 wheelReceiver;
    private boolean wheelReceiverRegistered;
    private IBinder widget;
    private final SafeZeekrBinder widgetCallback;
    private int widgetProgressPushes;
    private boolean widgetProgressRefused;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v26, types: [com.shilapi.xcertplay.ZeekrMediaCenterAdapter$progressTick$1] */
    public ZeekrMediaCenterAdapter(Context context, Executor executor, int i, PlaybackPositionClock playbackPositionClock, Executor executor2, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(playbackPositionClock, "positionClock");
        Intrinsics.checkNotNullParameter(executor2, "partExecutor");
        Intrinsics.checkNotNullParameter(function1, "command");
        this.executor = executor;
        this.sourceType = i;
        this.positionClock = playbackPositionClock;
        this.partExecutor = executor2;
        this.command = function1;
        this.app = context.getApplicationContext();
        this.main = new Handler(Looper.getMainLooper());
        this.disabled = new AtomicBoolean(false);
        this.closed = new AtomicBoolean(false);
        this.queued = new AtomicBoolean(false);
        this.pending = new AtomicReference<>();
        String str = null;
        String str2 = null;
        this.track = new ZeekrMediaCenterProtocol.Track(str, str2, null, null, false, i, null, 0L, 223, null);
        this.publicationCheckQueued = new AtomicBoolean(false);
        this.publicationCheck = new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ZeekrMediaCenterAdapter.publicationCheck$lambda$4(this.f$0);
            }
        };
        this.phase = "bind";
        this.playRevision = new AtomicLong();
        this.lyrics = new AtomicReference<>(new Lyrics(null, str, str2, 7, null));
        this.lyricPending = new AtomicBoolean(false);
        this.appIcon = LazyKt.lazy(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda4
            public final Object invoke() {
                return ZeekrMediaCenterAdapter.appIcon_delegate$lambda$8(this.f$0);
            }
        });
        this.pngRead = new AtomicBoolean();
        this.drawableRead = new AtomicBoolean();
        this.directory = LazyKt.lazy(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda5
            public final Object invoke() {
                return ZeekrMediaCenterAdapter.directory_delegate$lambda$9(this.f$0);
            }
        });
        this.death = new IBinder.DeathRecipient() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda6
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                ZeekrMediaCenterAdapter.fail$default(this.f$0, null, null, 3, null);
            }
        };
        this.wheelReceiver = new ZeekrMediaCenterAdapter$wheelReceiver$1(this);
        this.connection = new ZeekrMediaCenterAdapter$connection$1(this);
        this.apiCallback = new SafeZeekrBinder(ZeekrMediaCenterProtocol.API_CALLBACK, new Function3() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda7
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(ZeekrMediaCenterAdapter.apiCallback$lambda$12(this.f$0, ((Integer) obj).intValue(), (Parcel) obj2, (Parcel) obj3));
            }
        });
        this.partCallback = new SafeZeekrBinder(ZeekrMediaCenterProtocol.PART_CALLBACK, new Function3() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda8
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(ZeekrMediaCenterAdapter.partCallback$lambda$14(this.f$0, ((Integer) obj).intValue(), (Parcel) obj2, (Parcel) obj3));
            }
        });
        this.widgetCallback = new SafeZeekrBinder(ZeekrMediaCenterProtocol.WIDGET_CALLBACK, new Function3() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda9
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(ZeekrMediaCenterAdapter.widgetCallback$lambda$16(this.f$0, ((Integer) obj).intValue(), (Parcel) obj2, (Parcel) obj3));
            }
        });
        this.progressQueued = new AtomicBoolean(false);
        this.progressTick = new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$progressTick$1
            @Override // java.lang.Runnable
            public void run() {
                if (!this.this$0.playing || this.this$0.disabled.get() || this.this$0.closed.get()) {
                    return;
                }
                this.this$0.main.postDelayed(this, 250L);
                this.this$0.scheduleProgress();
            }
        };
        this.postPublishProgress = new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                ZeekrMediaCenterAdapter.postPublishProgress$lambda$17(this.f$0);
            }
        };
        this.client = new SafeZeekrBinder(ZeekrMediaCenterProtocol.CLIENT, new Function3() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda11
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(ZeekrMediaCenterAdapter.client$lambda$28(this.f$0, ((Integer) obj).intValue(), (Parcel) obj2, (Parcel) obj3));
            }
        });
        submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda12
            public final Object invoke() {
                return ZeekrMediaCenterAdapter._init_$lambda$39(this.f$0);
            }
        });
        watchdog.schedule(new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ZeekrMediaCenterAdapter._init_$lambda$40(this.f$0);
            }
        }, 5L, TimeUnit.SECONDS);
    }

    public /* synthetic */ ZeekrMediaCenterAdapter(Context context, ThreadPoolExecutor threadPoolExecutor, int i, PlaybackPositionClock playbackPositionClock, ThreadPoolExecutor threadPoolExecutor2, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? worker : threadPoolExecutor, (i2 & 4) != 0 ? AirPlayPersistence.INSTANCE.loadZeekrMediaSource(context) : i, (i2 & 8) != 0 ? new PlaybackPositionClock((Function0) null, 1, (DefaultConstructorMarker) null) : playbackPositionClock, (i2 & 16) != 0 ? mediaPartWorker : threadPoolExecutor2, function1);
    }

    /* JADX INFO: compiled from: ZeekrMediaCenterAdapter.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter$Cover;", "", "title", "", "artist", "album", "bitmap", "Landroid/graphics/Bitmap;", "mediaId", "durationMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/String;J)V", "getTitle", "()Ljava/lang/String;", "getArtist", "getAlbum", "getBitmap", "()Landroid/graphics/Bitmap;", "getMediaId", "getDurationMillis", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Cover {
        private final String album;
        private final String artist;
        private final Bitmap bitmap;
        private final long durationMillis;
        private final String mediaId;
        private final String title;

        public static /* synthetic */ Cover copy$default(Cover cover, String str, String str2, String str3, Bitmap bitmap, String str4, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cover.title;
            }
            if ((i & 2) != 0) {
                str2 = cover.artist;
            }
            if ((i & 4) != 0) {
                str3 = cover.album;
            }
            if ((i & 8) != 0) {
                bitmap = cover.bitmap;
            }
            if ((i & 16) != 0) {
                str4 = cover.mediaId;
            }
            if ((i & 32) != 0) {
                j = cover.durationMillis;
            }
            long j2 = j;
            String str5 = str4;
            String str6 = str3;
            return cover.copy(str, str2, str6, bitmap, str5, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getArtist() {
            return this.artist;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAlbum() {
            return this.album;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMediaId() {
            return this.mediaId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getDurationMillis() {
            return this.durationMillis;
        }

        public final Cover copy(String title, String artist, String album, Bitmap bitmap, String mediaId, long durationMillis) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(artist, "artist");
            Intrinsics.checkNotNullParameter(album, "album");
            return new Cover(title, artist, album, bitmap, mediaId, durationMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cover)) {
                return false;
            }
            Cover cover = (Cover) other;
            return Intrinsics.areEqual(this.title, cover.title) && Intrinsics.areEqual(this.artist, cover.artist) && Intrinsics.areEqual(this.album, cover.album) && Intrinsics.areEqual(this.bitmap, cover.bitmap) && Intrinsics.areEqual(this.mediaId, cover.mediaId) && this.durationMillis == cover.durationMillis;
        }

        public int hashCode() {
            int iHashCode = ((((this.title.hashCode() * 31) + this.artist.hashCode()) * 31) + this.album.hashCode()) * 31;
            Bitmap bitmap = this.bitmap;
            int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            String str = this.mediaId;
            return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Long.hashCode(this.durationMillis);
        }

        public String toString() {
            return "Cover(title=" + this.title + ", artist=" + this.artist + ", album=" + this.album + ", bitmap=" + this.bitmap + ", mediaId=" + this.mediaId + ", durationMillis=" + this.durationMillis + ")";
        }

        public Cover(String str, String str2, String str3, Bitmap bitmap, String str4, long j) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "artist");
            Intrinsics.checkNotNullParameter(str3, "album");
            this.title = str;
            this.artist = str2;
            this.album = str3;
            this.bitmap = bitmap;
            this.mediaId = str4;
            this.durationMillis = j;
        }

        public final String getAlbum() {
            return this.album;
        }

        public final String getArtist() {
            return this.artist;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final String getTitle() {
            return this.title;
        }

        public final long getDurationMillis() {
            return this.durationMillis;
        }

        public final String getMediaId() {
            return this.mediaId;
        }
    }

    /* JADX INFO: compiled from: ZeekrMediaCenterAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter$Lyrics;", "", "mediaId", "", "text", "line", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMediaId", "()Ljava/lang/String;", "getText", "getLine", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Lyrics {
        private final String line;
        private final String mediaId;
        private final String text;

        public Lyrics() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Lyrics copy$default(Lyrics lyrics, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lyrics.mediaId;
            }
            if ((i & 2) != 0) {
                str2 = lyrics.text;
            }
            if ((i & 4) != 0) {
                str3 = lyrics.line;
            }
            return lyrics.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMediaId() {
            return this.mediaId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLine() {
            return this.line;
        }

        public final Lyrics copy(String mediaId, String text, String line) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(line, "line");
            return new Lyrics(mediaId, text, line);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Lyrics)) {
                return false;
            }
            Lyrics lyrics = (Lyrics) other;
            return Intrinsics.areEqual(this.mediaId, lyrics.mediaId) && Intrinsics.areEqual(this.text, lyrics.text) && Intrinsics.areEqual(this.line, lyrics.line);
        }

        public int hashCode() {
            String str = this.mediaId;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode()) * 31) + this.line.hashCode();
        }

        public String toString() {
            return "Lyrics(mediaId=" + this.mediaId + ", text=" + this.text + ", line=" + this.line + ")";
        }

        public Lyrics(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str2, "text");
            Intrinsics.checkNotNullParameter(str3, "line");
            this.mediaId = str;
            this.text = str2;
            this.line = str3;
        }

        public /* synthetic */ Lyrics(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
        }

        public final String getLine() {
            return this.line;
        }

        public final String getMediaId() {
            return this.mediaId;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ZeekrMediaCenterAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter$PlaybackInfo;", "", "track", "Lcom/shilapi/xcertplay/ZeekrMediaCenterProtocol$Track;", "mediaId", "", "uuid", "<init>", "(Lcom/shilapi/xcertplay/ZeekrMediaCenterProtocol$Track;Ljava/lang/String;Ljava/lang/String;)V", "getTrack", "()Lcom/shilapi/xcertplay/ZeekrMediaCenterProtocol$Track;", "setTrack", "(Lcom/shilapi/xcertplay/ZeekrMediaCenterProtocol$Track;)V", "getMediaId", "()Ljava/lang/String;", "getUuid", "binder", "Landroid/os/IBinder;", "getBinder", "()Landroid/os/IBinder;", "setBinder", "(Landroid/os/IBinder;)V", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class PlaybackInfo {
        public IBinder binder;
        private final String mediaId;
        private volatile ZeekrMediaCenterProtocol.Track track;
        private final String uuid;

        public PlaybackInfo(ZeekrMediaCenterProtocol.Track track, String str, String str2) {
            Intrinsics.checkNotNullParameter(track, "track");
            Intrinsics.checkNotNullParameter(str2, "uuid");
            this.track = track;
            this.mediaId = str;
            this.uuid = str2;
        }

        public final void fpAssignTrack(ZeekrMediaCenterProtocol.Track track) {
            Intrinsics.checkNotNullParameter(track, "<set-?>");
            this.track = track;
        }

        public final ZeekrMediaCenterProtocol.Track getTrack() {
            return this.track;
        }

        public final String getMediaId() {
            return this.mediaId;
        }

        public final String getUuid() {
            return this.uuid;
        }

        public final void fpAssignBinder(IBinder iBinder) {
            Intrinsics.checkNotNullParameter(iBinder, "<set-?>");
            this.binder = iBinder;
        }

        public final IBinder getBinder() {
            IBinder iBinder = this.binder;
            if (iBinder != null) {
                return iBinder;
            }
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void publicationCheck$lambda$4(final ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        zeekrMediaCenterAdapter.publicationCheckQueued.set(false);
        zeekrMediaCenterAdapter.submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda25
            public final Object invoke() {
                return ZeekrMediaCenterAdapter.publicationCheck$lambda$4$lambda$3(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit publicationCheck$lambda$4$lambda$3(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        Object obj;
        IBinder iBinder = zeekrMediaCenterAdapter.widget;
        if (iBinder == null) {
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.Companion;
            ZeekrMediaCenterProtocol zeekrMediaCenterProtocol = ZeekrMediaCenterProtocol.INSTANCE;
            IBinder iBinder2 = zeekrMediaCenterAdapter.info;
            String packageName = zeekrMediaCenterAdapter.app.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            obj = Result.constructor-impl(zeekrMediaCenterProtocol.fpOpPublication(iBinder, iBinder2, packageName));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
            MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-publication", (String) obj, (Throwable) null, 4, (Object) null);
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            MediaIntegrationDiagnostics.INSTANCE.record("zeekr-publication", "read-failed", th2);
        }
        return Unit.INSTANCE;
    }

    private final String fpFetchClientGlyph() {
        return (String) this.appIcon.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String appIcon_delegate$lambda$8(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            InputStream inputStreamOpenRawResource = zeekrMediaCenterAdapter.app.getResources().openRawResource(R.raw.zcplay_media_icon);
            try {
                InputStream inputStream = inputStreamOpenRawResource;
                Intrinsics.checkNotNull(inputStream);
                byte[] bytes = ByteStreamsKt.readBytes(inputStream);
                CloseableKt.closeFinally(inputStreamOpenRawResource, (Throwable) null);
                obj = Result.constructor-impl(Base64.encodeToString(bytes, 2));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpenRawResource, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj);
        if (th4 != null) {
            MediaIntegrationDiagnostics.INSTANCE.record("zeekr", "app-icon-unavailable", th4);
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File directory_delegate$lambda$9(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        return new File(zeekrMediaCenterAdapter.app.getFilesDir(), "zeekr-media-artwork");
    }

    private final File getDirectory() {
        return (File) this.directory.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean apiCallback$lambda$12(final ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, int i, Parcel parcel, Parcel parcel2) {
        Intrinsics.checkNotNullParameter(parcel, "data");
        Intrinsics.checkNotNullParameter(parcel2, "reply");
        if (i == 1) {
            parcel2.writeNoException();
            parcel2.writeStrongBinder(zeekrMediaCenterAdapter.token);
            return true;
        }
        if (i != 2) {
            return false;
        }
        final IBinder strongBinder = parcel.readStrongBinder();
        parcel2.writeNoException();
        if (strongBinder != null) {
            zeekrMediaCenterAdapter.submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda29
                public final Object invoke() {
                    return ZeekrMediaCenterAdapter.apiCallback$lambda$12$lambda$11(this.f$0, strongBinder);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit apiCallback$lambda$12$lambda$11(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, IBinder iBinder) throws ZeekrServiceRejected {
        zeekrMediaCenterAdapter.fpEnrollPeer(iBinder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean partCallback$lambda$14(final ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, int i, Parcel parcel, Parcel parcel2) {
        Intrinsics.checkNotNullParameter(parcel, "data");
        Intrinsics.checkNotNullParameter(parcel2, "reply");
        if (i != 1) {
            return false;
        }
        final IBinder strongBinder = parcel.readStrongBinder();
        parcel2.writeNoException();
        if (strongBinder != null) {
            zeekrMediaCenterAdapter.submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return ZeekrMediaCenterAdapter.partCallback$lambda$14$lambda$13(this.f$0, strongBinder);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit partCallback$lambda$14$lambda$13(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, IBinder iBinder) {
        zeekrMediaCenterAdapter.phase = "desktop-startup";
        IBinder iBinder2 = zeekrMediaCenterAdapter.token;
        if (iBinder2 == null) {
            return Unit.INSTANCE;
        }
        ZeekrMediaCenterProtocol zeekrMediaCenterProtocol = ZeekrMediaCenterProtocol.INSTANCE;
        PendingIntent pendingIntentFpLaunchAct = zeekrMediaCenterAdapter.fpLaunchAct();
        Intrinsics.checkNotNullExpressionValue(pendingIntentFpLaunchAct, "launchIntent(...)");
        zeekrMediaCenterProtocol.fpPatchStartup(iBinder, iBinder2, pendingIntentFpLaunchAct);
        zeekrMediaCenterAdapter.mediaPart = iBinder;
        MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr", "desktop-startup-registered", (Throwable) null, 4, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean widgetCallback$lambda$16(final ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, int i, Parcel parcel, Parcel parcel2) {
        Intrinsics.checkNotNullParameter(parcel, "data");
        Intrinsics.checkNotNullParameter(parcel2, "reply");
        if (i != 1) {
            return false;
        }
        final IBinder strongBinder = parcel.readStrongBinder();
        parcel2.writeNoException();
        if (strongBinder != null) {
            zeekrMediaCenterAdapter.submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda42
                public final Object invoke() {
                    return ZeekrMediaCenterAdapter.widgetCallback$lambda$16$lambda$15(this.f$0, strongBinder);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit widgetCallback$lambda$16$lambda$15(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, IBinder iBinder) {
        zeekrMediaCenterAdapter.widget = iBinder;
        zeekrMediaCenterAdapter.fpQueuePublicationAudit();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postPublishProgress$lambda$17(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        if (zeekrMediaCenterAdapter.disabled.get() || zeekrMediaCenterAdapter.closed.get()) {
            return;
        }
        zeekrMediaCenterAdapter.scheduleProgress();
    }

    public final void scheduleProgress() {
        if (this.disabled.get() || this.closed.get() || !this.progressQueued.compareAndSet(false, true)) {
            return;
        }
        submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda35
            public final Object invoke() {
                return ZeekrMediaCenterAdapter.scheduleProgress$lambda$18(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scheduleProgress$lambda$18(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        try {
            zeekrMediaCenterAdapter.fpOfferProgress();
            return Unit.INSTANCE;
        } finally {
            zeekrMediaCenterAdapter.progressQueued.set(false);
        }
    }

    private final void fpOfferProgress() {
        PlaybackInfo playbackInfo;
        Object obj;
        Object obj2;
        IBinder iBinder = this.token;
        if (iBinder != null) {
            IBinder iBinder2 = this.clientConfigured ? iBinder : null;
            if (iBinder2 == null || this.requestedPlayRevision == 0 || (playbackInfo = this.publishedTrack) == null) {
                return;
            }
            String uuid = playbackInfo.getUuid();
            Long lPositionMillis = positionMillis(playbackInfo.getMediaId(), playbackInfo.getTrack().getDurationMillis());
            if (lPositionMillis != null) {
                long jLongValue = lPositionMillis.longValue();
                IBinder iBinder3 = this.supportBinder;
                IBinder iBinder4 = (iBinder3 == null || !Intrinsics.areEqual(iBinder3.getInterfaceDescriptor(), ZeekrMediaCenterProtocol.SUPPORT)) ? null : iBinder3;
                if (iBinder4 != null && !this.progressRefused) {
                    try {
                        Result.Companion companion = Result.Companion;
                        ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this;
                        ZeekrMediaCenterProtocol.INSTANCE.updateProgress(iBinder4, iBinder2, jLongValue);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isSuccess-impl(obj2)) {
                        this.progressPushes++;
                    }
                    Throwable th2 = Result.exceptionOrNull-impl(obj2);
                    if (th2 != null) {
                        this.progressRefused = true;
                        MediaIntegrationDiagnostics.INSTANCE.record("zeekr-progress", "push-refused", th2);
                    }
                }
                if (iBinder4 != null && !this.widgetProgressRefused && uuid.length() > 0) {
                    try {
                        Result.Companion companion3 = Result.Companion;
                        ZeekrMediaCenterAdapter zeekrMediaCenterAdapter2 = this;
                        ZeekrMediaCenterProtocol.INSTANCE.fpPatchProgressWithUuid(iBinder4, iBinder2, uuid, jLongValue);
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion4 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    if (Result.isSuccess-impl(obj)) {
                        this.widgetProgressPushes++;
                    }
                    Throwable th4 = Result.exceptionOrNull-impl(obj);
                    if (th4 != null) {
                        this.widgetProgressRefused = true;
                        MediaIntegrationDiagnostics.INSTANCE.record("zeekr-widget-progress", "push-refused", th4);
                    }
                }
                int i = this.ticks + 1;
                this.ticks = i;
                if (i % 240 == 0) {
                    MediaIntegrationDiagnostics mediaIntegrationDiagnostics = MediaIntegrationDiagnostics.INSTANCE;
                    int i2 = this.progressPushes;
                    int i3 = this.widgetProgressPushes;
                    int length = playbackInfo.getTrack().fpFetchLyrics().length();
                    int length2 = this.lyrics.get().getLine().length();
                    long durationMillis = playbackInfo.getTrack().getDurationMillis();
                    boolean z = uuid.length() > 0;
                    MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics, "zeekr-lyric", "minute progress=" + i2 + " widgetProgress=" + i3 + " lrc=" + length + " line=" + length2 + " positionMs=" + jLongValue + " durationMs=" + durationMillis + " uuid=" + z + " infos=" + this.infoPublishes + " covers=" + this.coverVersion, (Throwable) null, 4, (Object) null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: getClient$common, reason: from getter */
    public final SafeZeekrBinder getClient() {
        return this.client;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean client$lambda$28(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, int i, Parcel parcel, Parcel parcel2) {
        String str;
        Long lPositionMillis;
        Intrinsics.checkNotNullParameter(parcel, "data");
        Intrinsics.checkNotNullParameter(parcel2, "reply");
        int i2 = 0;
        if (zeekrMediaCenterAdapter.disabled.get() || zeekrMediaCenterAdapter.closed.get()) {
            return false;
        }
        if (i == 1 || i == 2 || i == 3 || i == 4 || i == 8) {
            boolean zEnqueueControl$default = enqueueControl$default(zeekrMediaCenterAdapter, i == 8 ? 1 : new int[]{1, 2, 4, 5}[i - 1], "sync transaction=" + i, null, 0, 12, null);
            parcel2.writeNoException();
            parcel2.writeInt(zEnqueueControl$default ? 1 : 0);
            return true;
        }
        if (i == 5 || i == 6) {
            boolean zEnqueueControl$default2 = enqueueControl$default(zeekrMediaCenterAdapter, i == 5 ? 7 : 8, "sync transaction=" + i, null, 0, 12, null);
            parcel2.writeNoException();
            parcel2.writeInt(zEnqueueControl$default2 ? 1 : 0);
            return true;
        }
        if (i == 22 || i == 23) {
            boolean z = parcel.readInt() != 0;
            if (z) {
                i2 = i == 22 ? 7 : 8;
            }
            boolean zEnqueueControl$default3 = enqueueControl$default(zeekrMediaCenterAdapter, i2, "sync transaction=" + i + " active=" + z, null, 0, 12, null);
            parcel2.writeNoException();
            parcel2.writeInt(zEnqueueControl$default3 ? 1 : 0);
            return true;
        }
        if (i == 41 || i == 42 || i == 43 || i == 44) {
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            boolean zFpOpEnqueueControl = zeekrMediaCenterAdapter.fpOpEnqueueControl(new int[]{1, 2, 4, 5}[i - 41], "async transaction=" + i + " origin=" + i3 + " display=" + i4, strongBinder, i);
            parcel2.writeNoException();
            parcel2.writeInt(zFpOpEnqueueControl ? 1 : 0);
            return true;
        }
        if (i == 10) {
            parcel2.writeNoException();
            parcel2.writeStrongBinder(zeekrMediaCenterAdapter.info);
            return true;
        }
        if (i == 11) {
            parcel2.writeNoException();
            parcel2.writeIntArray(new int[]{zeekrMediaCenterAdapter.sourceType});
            return true;
        }
        if (i == 12) {
            parcel2.writeNoException();
            parcel2.writeInt(zeekrMediaCenterAdapter.sourceType);
            return true;
        }
        if (i == 13) {
            PlaybackInfo playbackInfo = zeekrMediaCenterAdapter.playbackInfo;
            parcel2.writeNoException();
            parcel2.writeLong((playbackInfo == null || (lPositionMillis = zeekrMediaCenterAdapter.positionMillis(playbackInfo.getMediaId(), playbackInfo.getTrack().getDurationMillis())) == null) ? 0L : lPositionMillis.longValue());
            return true;
        }
        if (i == 14 || i == 28) {
            parcel2.writeNoException();
            parcel2.writeInt(-1);
            return true;
        }
        if (i == 25) {
            String string = parcel.readString();
            MediaIntegrationDiagnostics mediaIntegrationDiagnostics = MediaIntegrationDiagnostics.INSTANCE;
            if (Intrinsics.areEqual(string, zeekrMediaCenterAdapter.app.getPackageName())) {
                str = "self";
            } else {
                String str2 = string;
                if (str2 == null || str2.length() == 0) {
                    str = "unknown";
                } else {
                    str = "other";
                }
            }
            MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics, "zeekr-focus-notification", str, (Throwable) null, 4, (Object) null);
            parcel2.writeNoException();
            return true;
        }
        if (i == 33) {
            MediaIntegrationDiagnostics.recordInput$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-operation", "origin=" + parcel.readInt(), (Throwable) null, 4, (Object) null);
            parcel2.writeNoException();
            return true;
        }
        if (i == 34 || i == 35 || i == 49) {
            parcel2.writeNoException();
            return true;
        }
        if (i == 29) {
            parcel2.writeNoException();
            parcel2.writeStrongBinder(null);
            return true;
        }
        if (5 > i || i >= 51) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(0);
        return true;
    }

    static /* synthetic */ boolean enqueueControl$default(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, int i, String str, IBinder iBinder, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            iBinder = null;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return zeekrMediaCenterAdapter.fpOpEnqueueControl(i, str, iBinder, i2);
    }

    private final boolean fpOpEnqueueControl(final int i, String str, final IBinder iBinder, final int i2) {
        MediaIntegrationDiagnostics.recordInput$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-control", str + " index=" + i + " received", (Throwable) null, 4, (Object) null);
        return this.main.post(new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                ZeekrMediaCenterAdapter.enqueueControl$lambda$34(this.f$0, iBinder, i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enqueueControl$lambda$34(final ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, final IBinder iBinder, int i, final int i2) {
        Object obj;
        final boolean z = false;
        if (!zeekrMediaCenterAdapter.disabled.get() && !zeekrMediaCenterAdapter.closed.get()) {
            try {
                Result.Companion companion = Result.Companion;
                zeekrMediaCenterAdapter.command.invoke(Integer.valueOf(i));
                obj = Result.constructor-impl(true);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                MediaIntegrationDiagnostics.INSTANCE.recordInput("zeekr-control", "dispatch-failed index=" + i, th2);
            }
            if (Result.isFailure-impl(obj)) {
                obj = false;
            }
            if (((Boolean) obj).booleanValue()) {
                z = true;
            }
        }
        if (iBinder != null) {
            zeekrMediaCenterAdapter.submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return ZeekrMediaCenterAdapter.enqueueControl$lambda$34$lambda$33(this.f$0, iBinder, i2, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enqueueControl$lambda$34$lambda$33(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, IBinder iBinder, int i, boolean z) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ZeekrMediaCenterProtocol.INSTANCE.fpOpCompleteControl(iBinder, i, z);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            MediaIntegrationDiagnostics.INSTANCE.recordInput("zeekr-control", "completion-failed", th2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$39(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            PackageInfo packageInfo = zeekrMediaCenterAdapter.app.getPackageManager().getPackageInfo(PACKAGE, 0);
            long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
            MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-service", "version=" + packageInfo.versionName + " code=" + longVersionCode, (Throwable) null, 4, (Object) null);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            MediaIntegrationDiagnostics.INSTANCE.record("zeekr-service", "version-unavailable", th2);
        }
        try {
            Result.Companion companion3 = Result.Companion;
            IntentFilter intentFilter = new IntentFilter(ZeekrMediaCenterProtocol.DIM_CONTROL_ACTION);
            if (Build.VERSION.SDK_INT >= 33) {
                zeekrMediaCenterAdapter.app.registerReceiver(zeekrMediaCenterAdapter.wheelReceiver, intentFilter, 2);
            } else {
                zeekrMediaCenterAdapter.app.registerReceiver(zeekrMediaCenterAdapter.wheelReceiver, intentFilter);
            }
            zeekrMediaCenterAdapter.wheelReceiverRegistered = true;
            MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-dim", "receiver-registered", (Throwable) null, 4, (Object) null);
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            MediaIntegrationDiagnostics.INSTANCE.record("zeekr-dim", "receiver-unavailable", th4);
        }
        MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr", "binding", (Throwable) null, 4, (Object) null);
        boolean zBindService = zeekrMediaCenterAdapter.app.bindService(new Intent("ecarx.xsf.ZEEKR_MEDIA_CENTER_SERVICE").setComponent(new ComponentName(PACKAGE, "ecarx.xsf.mediacenter.ZeekrMediaCenterService")), zeekrMediaCenterAdapter.connection, 1);
        zeekrMediaCenterAdapter.bound = zBindService;
        if (!zBindService) {
            fail$default(zeekrMediaCenterAdapter, "bind-refused", null, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$40(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        if (zeekrMediaCenterAdapter.closed.get() || zeekrMediaCenterAdapter.token != null) {
            return;
        }
        fail$default(zeekrMediaCenterAdapter, "init-timeout", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpEnrollPeer(final IBinder iBinder) throws ZeekrServiceRejected {
        if (this.token != null || this.registrationRequested) {
            return;
        }
        this.registrationRequested = true;
        this.phase = "register";
        this.api = iBinder;
        IBinder iBinder2 = this.supportBinder;
        if (iBinder2 == null || !Intrinsics.areEqual(iBinder2.getInterfaceDescriptor(), ZeekrMediaCenterProtocol.SUPPORT)) {
            iBinder2 = null;
        }
        if (iBinder2 == null) {
            ZeekrMediaCenterProtocol zeekrMediaCenterProtocol = ZeekrMediaCenterProtocol.INSTANCE;
            String packageName = this.app.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            this.token = zeekrMediaCenterProtocol.fpEnrollPeer(iBinder, packageName, this.client);
            IBinder iBinder3 = this.token;
            if (iBinder3 == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            fpConfigurePeer(iBinder3, "direct-compat");
            return;
        }
        final SafeZeekrBinder safeZeekrBinder = new SafeZeekrBinder(ZeekrMediaCenterProtocol.TOKEN_CALLBACK, new Function3() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda36
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(ZeekrMediaCenterAdapter.registerClient$lambda$48(this.f$0, iBinder, ((Integer) obj).intValue(), (Parcel) obj2, (Parcel) obj3));
            }
        });
        SafeZeekrBinder safeZeekrBinder2 = new SafeZeekrBinder(ZeekrMediaCenterProtocol.REGISTER_CALLBACK, new Function3() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda37
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(ZeekrMediaCenterAdapter.registerClient$lambda$49(safeZeekrBinder, this, ((Integer) obj).intValue(), (Parcel) obj2, (Parcel) obj3));
            }
        });
        ZeekrMediaCenterProtocol zeekrMediaCenterProtocol2 = ZeekrMediaCenterProtocol.INSTANCE;
        String packageName2 = this.app.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
        zeekrMediaCenterProtocol2.fpEnrollTrack(iBinder2, packageName2, safeZeekrBinder2);
        MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr", "registration-requested path=sdk-new", (Throwable) null, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean registerClient$lambda$48(final ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, final IBinder iBinder, int i, Parcel parcel, Parcel parcel2) {
        Object obj;
        Intrinsics.checkNotNullParameter(parcel, "data");
        Intrinsics.checkNotNullParameter(parcel2, "reply");
        if (i != 1) {
            return false;
        }
        final IBinder strongBinder = parcel.readStrongBinder();
        parcel2.writeNoException();
        if (strongBinder != null) {
            zeekrMediaCenterAdapter.token = strongBinder;
            if (zeekrMediaCenterAdapter.disabled.get() || zeekrMediaCenterAdapter.closed.get()) {
                try {
                    Result.Companion companion = Result.Companion;
                    zeekrMediaCenterAdapter.executor.execute(new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda13
                        @Override // java.lang.Runnable
                        public final void run() {
                            ZeekrMediaCenterAdapter.registerClient$lambda$48$lambda$46$lambda$45(this.f$0, iBinder, strongBinder);
                        }
                    });
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Result.box-impl(obj);
            } else {
                zeekrMediaCenterAdapter.submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return ZeekrMediaCenterAdapter.registerClient$lambda$48$lambda$47(this.f$0, strongBinder);
                    }
                });
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerClient$lambda$48$lambda$46$lambda$45(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, IBinder iBinder, final IBinder iBinder2) {
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Integer.valueOf(((Number) ZeekrMediaCenterProtocol.INSTANCE.call(iBinder, ZeekrMediaCenterProtocol.SERVICE, 5, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda40
                public final Object invoke(Object obj) {
                    return ZeekrMediaCenterAdapter.registerClient$lambda$48$lambda$46$lambda$45$lambda$44$lambda$42(iBinder2, (Parcel) obj);
                }
            }, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda41
                public final Object invoke(Object obj) {
                    return Integer.valueOf(ZeekrMediaCenterAdapter.registerClient$lambda$48$lambda$46$lambda$45$lambda$44$lambda$43((Parcel) obj));
                }
            })).intValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerClient$lambda$48$lambda$46$lambda$45$lambda$44$lambda$42(IBinder iBinder, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeStrongBinder(iBinder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int registerClient$lambda$48$lambda$46$lambda$45$lambda$44$lambda$43(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        return parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerClient$lambda$48$lambda$47(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, IBinder iBinder) throws ZeekrServiceRejected {
        zeekrMediaCenterAdapter.fpConfigurePeer(iBinder, "sdk-new");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean registerClient$lambda$49(SafeZeekrBinder safeZeekrBinder, ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, int i, Parcel parcel, Parcel parcel2) {
        Intrinsics.checkNotNullParameter(parcel, "<unused var>");
        Intrinsics.checkNotNullParameter(parcel2, "reply");
        if (i == 1) {
            parcel2.writeNoException();
            parcel2.writeStrongBinder(safeZeekrBinder);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeStrongBinder(zeekrMediaCenterAdapter.client);
        return true;
    }

    private final void fpConfigurePeer(final IBinder iBinder, String str) throws ZeekrServiceRejected {
        Object obj;
        if (this.token != iBinder || this.disabled.get() || this.closed.get()) {
            return;
        }
        this.phase = "configure";
        transact(8, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda15
            public final Object invoke(Object obj2) {
                return ZeekrMediaCenterAdapter.configureClient$lambda$50(iBinder, this, (Parcel) obj2);
            }
        });
        transact(32, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda16
            public final Object invoke(Object obj2) {
                return ZeekrMediaCenterAdapter.configureClient$lambda$51(iBinder, (Parcel) obj2);
            }
        });
        this.clientConfigured = true;
        this.publishedTrack = null;
        this.publishedSnapshot = null;
        this.publishedUuid = null;
        MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-icon-png", "not-read source=" + this.sourceType, (Throwable) null, 4, (Object) null);
        MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-icon-resource", "not-read source=" + this.sourceType, (Throwable) null, 4, (Object) null);
        MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr", "client-registered source=" + this.sourceType + " path=" + str + " capabilities=0,2,3", (Throwable) null, 4, (Object) null);
        MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-source", "active=" + this.sourceType + " frozen-until-reconnect", (Throwable) null, 4, (Object) null);
        publish();
        IBinder iBinder2 = this.supportBinder;
        if (iBinder2 != null) {
            IBinder iBinder3 = Intrinsics.areEqual(iBinder2.getInterfaceDescriptor(), ZeekrMediaCenterProtocol.SUPPORT) ? iBinder2 : null;
            if (iBinder3 != null) {
                fpEnrollMediaPart(iBinder3, iBinder);
                this.phase = "desktop-api";
                ZeekrMediaCenterProtocol.INSTANCE.fpOpAcquireMediaPart(iBinder3, this.partCallback);
                try {
                    Result.Companion companion = Result.Companion;
                    ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this;
                    ZeekrMediaCenterProtocol.INSTANCE.fpOpAcquireWidget(iBinder3, this.widgetCallback);
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    MediaIntegrationDiagnostics.INSTANCE.record("zeekr-publication", "api-unavailable", th2);
                }
                Result.box-impl(obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureClient$lambda$50(IBinder iBinder, ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeStrongBinder(iBinder);
        parcel.writeIntArray(new int[]{zeekrMediaCenterAdapter.sourceType});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureClient$lambda$51(IBinder iBinder, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeStrongBinder(iBinder);
        parcel.writeIntArray(new int[]{0, 2, 3});
        return Unit.INSTANCE;
    }

    private final void fpEnrollMediaPart(final IBinder iBinder, final IBinder iBinder2) {
        Object obj;
        final String packageName = this.app.getPackageName();
        ZeekrMediaCenterProtocol zeekrMediaCenterProtocol = ZeekrMediaCenterProtocol.INSTANCE;
        Intrinsics.checkNotNull(packageName);
        final IBinder iBinderFpMediaPartPeer = zeekrMediaCenterProtocol.fpMediaPartPeer(packageName, this.partExecutor);
        try {
            Result.Companion companion = Result.Companion;
            ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this;
            this.partExecutor.execute(new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    ZeekrMediaCenterAdapter.registerMediaPart$lambda$60$lambda$59(this.f$0, iBinder2, iBinder, packageName, iBinderFpMediaPartPeer);
                }
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            MediaIntegrationDiagnostics.INSTANCE.record("zeekr-part", "registration-queue-failed", th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerMediaPart$lambda$60$lambda$59(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, IBinder iBinder, IBinder iBinder2, String str, IBinder iBinder3) {
        Object obj;
        if (zeekrMediaCenterAdapter.closed.get() || zeekrMediaCenterAdapter.disabled.get() || zeekrMediaCenterAdapter.token != iBinder) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            ZeekrMediaCenterProtocol zeekrMediaCenterProtocol = ZeekrMediaCenterProtocol.INSTANCE;
            Intrinsics.checkNotNull(str);
            obj = Result.constructor-impl(Integer.valueOf(zeekrMediaCenterProtocol.fpEnrollMediaPartPeer(iBinder2, str, iBinder3)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
            int iIntValue = ((Number) obj).intValue();
            String str2 = iIntValue == 200 ? "acknowledged" : "sent-without-ack";
            MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-part", "registration=" + str2 + " package=" + str + " sdkCode=" + iIntValue, (Throwable) null, 4, (Object) null);
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            MediaIntegrationDiagnostics.INSTANCE.record("zeekr-part", "registration-failed", th2);
        }
    }

    private final void fpQueuePublicationAudit() {
        if (this.widget == null || this.disabled.get() || this.closed.get() || !this.publicationCheckQueued.compareAndSet(false, true)) {
            return;
        }
        this.main.postDelayed(this.publicationCheck, 500L);
    }

    public static /* synthetic */ void updateTrack$default(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, String str, String str2, String str3, Bitmap bitmap, String str4, Long l, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            l = null;
        }
        zeekrMediaCenterAdapter.updateTrack(str, str2, str3, bitmap, str4, l);
    }

    public final void updateTrack(String title, String artist, String album, Bitmap artwork, String mediaId, Long durationMillis) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(album, "album");
        if (this.disabled.get() || this.closed.get()) {
            return;
        }
        this.pending.set(new Cover(StringsKt.take(title, 1024), StringsKt.take(artist, 1024), StringsKt.take(album, 1024), artwork, mediaId != null ? StringsKt.take(mediaId, 128) : null, durationMillis != null ? RangesKt.coerceAtLeast(durationMillis.longValue(), 0L) : 0L));
        if (this.disabled.get() || this.closed.get()) {
            this.pending.set(null);
        } else {
            scheduleUpdate();
        }
    }

    public final synchronized void setPlayingState(boolean isPlaying) {
        if (this.playing != isPlaying && !this.disabled.get() && !this.closed.get()) {
            if (isPlaying) {
                this.playRevision.incrementAndGet();
            }
            this.playing = isPlaying;
            this.main.removeCallbacks(this.progressTick);
            if (isPlaying) {
                this.main.postDelayed(this.progressTick, PROGRESS_MILLIS);
            }
            scheduleUpdate();
        }
    }

    private final Long positionMillis(String mediaId, long durationMillis) {
        Long lPositionFor = this.positionClock.positionFor(mediaId);
        if (lPositionFor != null) {
            return durationMillis > 0 ? Long.valueOf(RangesKt.coerceAtMost(lPositionFor.longValue(), durationMillis)) : lPositionFor;
        }
        return null;
    }

    public static /* synthetic */ void updateLyric$default(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        zeekrMediaCenterAdapter.updateLyric(str, str2, str3);
    }

    public final void updateLyric(String line, String lrc, String mediaId) {
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(lrc, "lrc");
        if (this.disabled.get() || this.closed.get() || this.positionClock.positionFor(mediaId) == null) {
            return;
        }
        Lyrics lyrics = new Lyrics(mediaId, StringsKt.take(lrc, MAX_LYRICS_CHARS), StringsKt.take(line, MAX_LYRIC_LINE_CHARS));
        Lyrics andSet = this.lyrics.getAndSet(lyrics);
        if (Intrinsics.areEqual(lyrics.getMediaId(), andSet.getMediaId()) && Intrinsics.areEqual(lyrics.getText(), andSet.getText())) {
            return;
        }
        this.lyricPending.set(true);
        scheduleUpdate();
    }

    public final void refresh() {
        scheduleUpdate();
    }

    public final boolean isAvailable() {
        return (this.disabled.get() || this.closed.get()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void recordFocusOwner$default(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        zeekrMediaCenterAdapter.recordFocusOwner(str, function1);
    }

    public final void recordFocusOwner(final String reason, final Function1<? super String, Unit> result) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.disabled.get() || this.closed.get()) {
            try {
                Result.Companion companion = Result.Companion;
                ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this;
                Unit unit = null;
                if (result != null) {
                    result.invoke((Object) null);
                    unit = Unit.INSTANCE;
                }
                Result.constructor-impl(unit);
                return;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                return;
            }
        }
        submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda44
            public final Object invoke() {
                return ZeekrMediaCenterAdapter.recordFocusOwner$lambda$70(this.f$0, result, reason);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recordFocusOwner$lambda$70(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, Function1 function1, String str) {
        Object obj;
        String strTake;
        Object obj2;
        Unit unit;
        IBinder iBinder = zeekrMediaCenterAdapter.api;
        IBinder iBinder2 = zeekrMediaCenterAdapter.token;
        Unit unit2 = null;
        if (iBinder == null || iBinder2 == null) {
            try {
                Result.Companion companion = Result.Companion;
                if (function1 != null) {
                    function1.invoke((Object) null);
                    unit2 = Unit.INSTANCE;
                }
                Result.constructor-impl(unit2);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ZeekrMediaCenterProtocol.INSTANCE.fpActiveSelPeer(iBinder, iBinder2));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Object obj3 = obj;
        if (Result.isSuccess-impl(obj3)) {
            String str2 = (String) obj3;
            if (Intrinsics.areEqual(str2, zeekrMediaCenterAdapter.app.getPackageName())) {
                strTake = "self";
            } else {
                String str3 = str2;
                if (str3 == null || str3.length() == 0) {
                    strTake = "unknown";
                } else {
                    strTake = StringsKt.take(new Regex("[\\r\\n\\t]").replace(str3, " "), 120);
                }
            }
            MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-focus-check", "reason=" + str + " source=" + zeekrMediaCenterAdapter.sourceType + " owner=" + strTake, (Throwable) null, 4, (Object) null);
            try {
                Result.Companion companion5 = Result.Companion;
                if (function1 != null) {
                    function1.invoke(str2);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj2 = Result.constructor-impl(unit);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            Throwable th4 = Result.exceptionOrNull-impl(obj2);
            if (th4 != null) {
                MediaIntegrationDiagnostics.INSTANCE.record("zeekr-focus-check", "result-callback-failed", th4);
            }
        }
        Throwable th5 = Result.exceptionOrNull-impl(obj3);
        if (th5 != null) {
            MediaIntegrationDiagnostics.INSTANCE.record("zeekr-focus-check", "reason=" + str + " query-failed", th5);
            try {
                Result.Companion companion7 = Result.Companion;
                if (function1 != null) {
                    function1.invoke((Object) null);
                    unit2 = Unit.INSTANCE;
                }
                Result.constructor-impl(unit2);
            } catch (Throwable th6) {
                Result.Companion companion8 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th6));
            }
        }
        return Unit.INSTANCE;
    }

    private final void scheduleUpdate() {
        if (this.disabled.get() || this.closed.get()) {
            this.pending.set(null);
        } else if (this.queued.compareAndSet(false, true)) {
            submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda17
                public final Object invoke() {
                    return ZeekrMediaCenterAdapter.scheduleUpdate$lambda$76(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x007b A[Catch: all -> 0x00fc, TryCatch #1 {all -> 0x00fc, blocks: (B:3:0x0003, B:5:0x0014, B:7:0x001a, B:19:0x0059, B:25:0x0075, B:27:0x007b, B:28:0x0084, B:31:0x008b, B:37:0x009a, B:33:0x008f, B:24:0x006b, B:9:0x0026, B:11:0x002a, B:13:0x0036, B:15:0x0046, B:38:0x00c0, B:21:0x005f), top: B:71:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:0x008f A[Catch: all -> 0x00fc, TryCatch #1 {all -> 0x00fc, blocks: (B:3:0x0003, B:5:0x0014, B:7:0x001a, B:19:0x0059, B:25:0x0075, B:27:0x007b, B:28:0x0084, B:31:0x008b, B:37:0x009a, B:33:0x008f, B:24:0x006b, B:9:0x0026, B:11:0x002a, B:13:0x0036, B:15:0x0046, B:38:0x00c0, B:21:0x005f), top: B:71:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0097 A[PHI: r0
      0x0097: PHI (r0v37 android.net.Uri) = (r0v32 android.net.Uri), (r0v39 android.net.Uri) binds: [B:32:0x008d, B:34:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    /* JADX WARN: Code duplicated, block: B:69:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final Unit scheduleUpdate$lambda$76(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        boolean z;
        boolean zAreEqual;
        Bitmap bitmap;
        Object obj;
        Throwable th;
        Uri artwork;
        Uri uri;
        try {
            zeekrMediaCenterAdapter.lyricPending.set(false);
            Cover andSet = zeekrMediaCenterAdapter.pending.getAndSet(null);
            if (andSet != null) {
                if (andSet.getMediaId() != null) {
                    zAreEqual = Intrinsics.areEqual(andSet.getMediaId(), zeekrMediaCenterAdapter.currentMediaId);
                } else {
                    if (zeekrMediaCenterAdapter.currentMediaId == null && !StringsKt.isBlank(andSet.getTitle()) && Intrinsics.areEqual(andSet.getTitle(), zeekrMediaCenterAdapter.track.getTitle()) && Intrinsics.areEqual(andSet.getArtist(), zeekrMediaCenterAdapter.track.getArtist())) {
                        zAreEqual = true;
                    } else {
                        z = false;
                    }
                    bitmap = andSet.getBitmap();
                    if (bitmap != null) {
                        try {
                            Result.Companion companion = Result.Companion;
                            obj = Result.constructor-impl(zeekrMediaCenterAdapter.fpStageCover(bitmap));
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        th = Result.exceptionOrNull-impl(obj);
                        if (th != null) {
                            MediaIntegrationDiagnostics.INSTANCE.record("zeekr-cover", "prepare-failed", th);
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        artwork = (Uri) obj;
                        if (artwork == null) {
                            artwork = zeekrMediaCenterAdapter.track.getArtwork();
                            if (z) {
                                uri = artwork;
                            } else {
                                uri = null;
                            }
                        } else {
                            uri = artwork;
                        }
                        zeekrMediaCenterAdapter.track = new ZeekrMediaCenterProtocol.Track(andSet.getTitle(), andSet.getArtist(), andSet.getAlbum(), uri, zeekrMediaCenterAdapter.playing, zeekrMediaCenterAdapter.sourceType, null, andSet.getDurationMillis(), 64, null);
                        zeekrMediaCenterAdapter.currentMediaId = andSet.getMediaId();
                    } else {
                        artwork = zeekrMediaCenterAdapter.track.getArtwork();
                        if (z) {
                            uri = artwork;
                        } else {
                            uri = null;
                        }
                        zeekrMediaCenterAdapter.track = new ZeekrMediaCenterProtocol.Track(andSet.getTitle(), andSet.getArtist(), andSet.getAlbum(), uri, zeekrMediaCenterAdapter.playing, zeekrMediaCenterAdapter.sourceType, null, andSet.getDurationMillis(), 64, null);
                        zeekrMediaCenterAdapter.currentMediaId = andSet.getMediaId();
                    }
                }
                z = zAreEqual;
                bitmap = andSet.getBitmap();
                if (bitmap != null) {
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(zeekrMediaCenterAdapter.fpStageCover(bitmap));
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        MediaIntegrationDiagnostics.INSTANCE.record("zeekr-cover", "prepare-failed", th);
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    artwork = (Uri) obj;
                    if (artwork == null) {
                        artwork = zeekrMediaCenterAdapter.track.getArtwork();
                        if (z) {
                            uri = artwork;
                        } else {
                            uri = null;
                        }
                    } else {
                        uri = artwork;
                    }
                    zeekrMediaCenterAdapter.track = new ZeekrMediaCenterProtocol.Track(andSet.getTitle(), andSet.getArtist(), andSet.getAlbum(), uri, zeekrMediaCenterAdapter.playing, zeekrMediaCenterAdapter.sourceType, null, andSet.getDurationMillis(), 64, null);
                    zeekrMediaCenterAdapter.currentMediaId = andSet.getMediaId();
                } else {
                    artwork = zeekrMediaCenterAdapter.track.getArtwork();
                    if (z) {
                        uri = artwork;
                    } else {
                        uri = null;
                    }
                    zeekrMediaCenterAdapter.track = new ZeekrMediaCenterProtocol.Track(andSet.getTitle(), andSet.getArtist(), andSet.getAlbum(), uri, zeekrMediaCenterAdapter.playing, zeekrMediaCenterAdapter.sourceType, null, andSet.getDurationMillis(), 64, null);
                    zeekrMediaCenterAdapter.currentMediaId = andSet.getMediaId();
                }
            }
            zeekrMediaCenterAdapter.publish();
            zeekrMediaCenterAdapter.queued.set(false);
            if (zeekrMediaCenterAdapter.pending.get() != null || zeekrMediaCenterAdapter.lyricPending.get() || zeekrMediaCenterAdapter.track.getPlaying() != zeekrMediaCenterAdapter.playing || (zeekrMediaCenterAdapter.token != null && zeekrMediaCenterAdapter.playing && zeekrMediaCenterAdapter.requestedPlayRevision != zeekrMediaCenterAdapter.playRevision.get())) {
                zeekrMediaCenterAdapter.scheduleUpdate();
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            zeekrMediaCenterAdapter.queued.set(false);
            if (zeekrMediaCenterAdapter.pending.get() != null || zeekrMediaCenterAdapter.lyricPending.get() || zeekrMediaCenterAdapter.track.getPlaying() != zeekrMediaCenterAdapter.playing || (zeekrMediaCenterAdapter.token != null && zeekrMediaCenterAdapter.playing && zeekrMediaCenterAdapter.requestedPlayRevision != zeekrMediaCenterAdapter.playRevision.get())) {
                zeekrMediaCenterAdapter.scheduleUpdate();
            }
            throw th3;
        }
    }

    private final Uri fpStageCover(Bitmap bitmap) throws IOException {
        List listSortedWith;
        List<File> listDrop;
        File file;
        int generationId = bitmap.getGenerationId();
        Uri uri = this.coverUri;
        if (uri != null) {
            WeakReference<Bitmap> weakReference = this.coverBitmap;
            if ((weakReference != null ? weakReference.get() : null) != bitmap || this.coverGeneration != generationId || (file = this.coverFile) == null || !file.isFile()) {
                uri = null;
            }
            if (uri != null) {
                return uri;
            }
        }
        Bitmap bitmapBoundedArtwork$common = INSTANCE.boundedArtwork$common(bitmap);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (!bitmapBoundedArtwork$common.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream)) {
                throw new IllegalStateException("Check failed.");
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            bitmapBoundedArtwork$common.recycle();
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(byteArray);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            String strJoinToString$default = ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda38
                public final Object invoke(Object obj) {
                    return ZeekrMediaCenterAdapter.prepareCover$lambda$80(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
            if (!getDirectory().isDirectory() && !getDirectory().mkdirs()) {
                throw new IllegalStateException("Check failed.");
            }
            final File file2 = new File(getDirectory(), "cover-" + strJoinToString$default + ".jpg");
            if (file2.length() != byteArray.length) {
                AtomicFile atomicFile = new AtomicFile(file2);
                FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                try {
                    fileOutputStreamStartWrite.write(byteArray);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    this.coverVersion++;
                } catch (Throwable th) {
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                    throw th;
                }
            }
            Context context = this.app;
            Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".zeekr-artwork", file2);
            this.app.grantUriPermission(PACKAGE, uriForFile, 1);
            this.coverBitmap = new WeakReference<>(bitmap);
            this.coverGeneration = generationId;
            this.coverFile = file2;
            this.coverUri = uriForFile;
            file2.setLastModified(System.currentTimeMillis());
            File[] fileArrListFiles = getDirectory().listFiles(new FileFilter() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda39
                @Override // java.io.FileFilter
                public final boolean accept(File file3) {
                    return ZeekrMediaCenterAdapter.prepareCover$lambda$81(file2, file3);
                }
            });
            if (fileArrListFiles != null && (listSortedWith = ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$prepareCover$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t).lastModified()));
                }
            })) != null && (listDrop = CollectionsKt.drop(listSortedWith, 7)) != null) {
                for (File file3 : listDrop) {
                    try {
                        Result.Companion companion = Result.Companion;
                        ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this;
                        Context context2 = this.app;
                        this.app.revokeUriPermission(FileProvider.getUriForFile(context2, context2.getPackageName() + ".zeekr-artwork", file3), 1);
                        Result.constructor-impl(Boolean.valueOf(file3.delete()));
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                }
            }
            Intrinsics.checkNotNull(uriForFile);
            return uriForFile;
        } catch (Throwable th3) {
            bitmapBoundedArtwork$common.recycle();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence prepareCover$lambda$80(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prepareCover$lambda$81(File file, File file2) {
        if (Intrinsics.areEqual(file2, file)) {
            return false;
        }
        Intrinsics.checkNotNull(file2);
        return Intrinsics.areEqual(FilesKt.getExtension(file2), "jpg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordIconRead(int code, int uid) {
        if (this.closed.get() || this.disabled.get()) {
            return;
        }
        if (code == 26 && this.pngRead.compareAndSet(false, true)) {
            MediaIntegrationDiagnostics mediaIntegrationDiagnostics = MediaIntegrationDiagnostics.INSTANCE;
            int i = this.sourceType;
            String strFpFetchClientGlyph = fpFetchClientGlyph();
            MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics, "zeekr-icon-png", "read callerUid=" + uid + " source=" + i + " encodedChars=" + (strFpFetchClientGlyph != null ? strFpFetchClientGlyph.length() : 0), (Throwable) null, 4, (Object) null);
            return;
        }
        if (code == 44 && this.drawableRead.compareAndSet(false, true)) {
            MediaIntegrationDiagnostics mediaIntegrationDiagnostics2 = MediaIntegrationDiagnostics.INSTANCE;
            int i2 = this.sourceType;
            String string = Integer.toString(R.drawable.ic_zeekr_media_source, CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics2, "zeekr-icon-resource", "read callerUid=" + uid + " source=" + i2 + " resourceId=0x" + string, (Throwable) null, 4, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x027b  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:135:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:136:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fb  */
    private final void publish() {
        String str;
        Object obj;
        String str2;
        boolean z;
        boolean z2;
        Uri artwork;
        boolean z3;
        String str3;
        this.phase = "publish";
        long j = this.playRevision.get();
        Lyrics lyrics = this.lyrics.get();
        if (!Intrinsics.areEqual(lyrics.getMediaId(), this.currentMediaId)) {
            lyrics = null;
        }
        Lyrics lyrics2 = lyrics;
        String text = lyrics2 != null ? lyrics2.getText() : null;
        String str4 = "";
        this.track = ZeekrMediaCenterProtocol.Track.copy$default(this.track, null, null, null, null, this.playing, 0, text == null ? "" : text, 0L, 175, null);
        final String str5 = this.currentMediaId;
        if (StringsKt.isBlank(this.track.getTitle())) {
            str = str4;
        } else if (str5 == null) {
            str4 = "carplay-" + StringsKt.take(LyricCache.Companion.key$default(LyricCache.Companion, this.track.getTitle(), "", (Long) null, 4, (Object) null), 16);
            str = str4;
        } else {
            str = str5;
        }
        final IBinder iBinder = this.token;
        if (iBinder == null) {
            return;
        }
        if (!this.clientConfigured) {
            iBinder = null;
        }
        if (iBinder == null) {
            return;
        }
        final PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo == null) {
            final PlaybackInfo playbackInfo2 = new PlaybackInfo(this.track, str5, str);
            ZeekrMediaCenterProtocol zeekrMediaCenterProtocol = ZeekrMediaCenterProtocol.INSTANCE;
            ZeekrMediaCenterProtocol.Track track = playbackInfo2.getTrack();
            String packageName = this.app.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            PendingIntent pendingIntentFpLaunchAct = fpLaunchAct();
            Intrinsics.checkNotNullExpressionValue(pendingIntentFpLaunchAct, "launchIntent(...)");
            playbackInfo2.fpAssignBinder(zeekrMediaCenterProtocol.playbackInfo(track, packageName, pendingIntentFpLaunchAct, R.drawable.ic_zeekr_media_source, fpFetchClientGlyph(), new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda18
                public final Object invoke() {
                    return Long.valueOf(ZeekrMediaCenterAdapter.publish$lambda$92$lambda$89(playbackInfo2));
                }
            }, new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda19
                public final Object invoke() {
                    return Long.valueOf(ZeekrMediaCenterAdapter.publish$lambda$92$lambda$90(this.f$0, str5, playbackInfo2));
                }
            }, str, new ZeekrMediaCenterAdapter$publish$holder$3$3(this), new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda20
                public final Object invoke() {
                    return playbackInfo2.getTrack();
                }
            }));
            this.playbackInfo = playbackInfo2;
            playbackInfo = playbackInfo2;
        } else {
            if (!Intrinsics.areEqual(playbackInfo.getMediaId(), str5) || !Intrinsics.areEqual(playbackInfo.getUuid(), str)) {
                playbackInfo = null;
            }
            if (playbackInfo != null) {
                playbackInfo.fpAssignTrack(this.track);
            } else {
                final PlaybackInfo playbackInfo3 = new PlaybackInfo(this.track, str5, str);
                ZeekrMediaCenterProtocol zeekrMediaCenterProtocol2 = ZeekrMediaCenterProtocol.INSTANCE;
                ZeekrMediaCenterProtocol.Track track2 = playbackInfo3.getTrack();
                String packageName2 = this.app.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
                PendingIntent pendingIntentFpLaunchAct2 = fpLaunchAct();
                Intrinsics.checkNotNullExpressionValue(pendingIntentFpLaunchAct2, "launchIntent(...)");
                playbackInfo3.fpAssignBinder(zeekrMediaCenterProtocol2.playbackInfo(track2, packageName2, pendingIntentFpLaunchAct2, R.drawable.ic_zeekr_media_source, fpFetchClientGlyph(), new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda18
                    public final Object invoke() {
                        return Long.valueOf(ZeekrMediaCenterAdapter.publish$lambda$92$lambda$89(playbackInfo3));
                    }
                }, new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda19
                    public final Object invoke() {
                        return Long.valueOf(ZeekrMediaCenterAdapter.publish$lambda$92$lambda$90(this.f$0, str5, playbackInfo3));
                    }
                }, str, new ZeekrMediaCenterAdapter$publish$holder$3$3(this), new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda20
                    public final Object invoke() {
                        return playbackInfo3.getTrack();
                    }
                }));
                this.playbackInfo = playbackInfo3;
                playbackInfo = playbackInfo3;
            }
        }
        this.info = playbackInfo.getBinder();
        try {
            Result.Companion companion = Result.Companion;
            ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this;
            ZeekrMediaCenterProtocol zeekrMediaCenterProtocol3 = ZeekrMediaCenterProtocol.INSTANCE;
            IBinder iBinder2 = this.api;
            if (iBinder2 == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            obj = Result.constructor-impl(zeekrMediaCenterProtocol3.fpActiveSelPeer(iBinder2, iBinder));
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                MediaIntegrationDiagnostics.INSTANCE.record("zeekr-owner", "query-failed", th);
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str6 = (String) obj;
            boolean zAreEqual = Intrinsics.areEqual(str6, this.app.getPackageName());
            if (zAreEqual) {
                str2 = "self";
            } else {
                String str7 = str6;
                str2 = (str7 == null || str7.length() == 0) ? "unknown" : "other";
            }
            boolean z4 = zAreEqual && Intrinsics.areEqual(this.lastOwnerState, "other");
            if (!Intrinsics.areEqual(this.lastOwnerState, str2)) {
                MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-owner", str2, (Throwable) null, 4, (Object) null);
            }
            this.lastOwnerState = str2;
            if (this.track.getPlaying()) {
                long j2 = this.requestedPlayRevision;
                if (j != j2) {
                    if (j2 == 0 || !zAreEqual) {
                        String str8 = j2 == 0 ? "new-client" : "source-change";
                        this.phase = "claim-source";
                        transact(6, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda21
                            public final Object invoke(Object obj2) {
                                return ZeekrMediaCenterAdapter.publish$lambda$95(iBinder, (Parcel) obj2);
                            }
                        });
                        MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr", "source-claim-requested reason=" + str8 + " owner=" + str2, (Throwable) null, 4, (Object) null);
                        z = true;
                    } else {
                        z = false;
                    }
                    transact(9, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda22
                        public final Object invoke(Object obj2) {
                            return ZeekrMediaCenterAdapter.publish$lambda$96(iBinder, this, (Parcel) obj2);
                        }
                    });
                    this.requestedPlayRevision = j;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (this.requestedPlayRevision != 0) {
                if (zAreEqual || (str3 = str6) == null || str3.length() == 0 || z) {
                    boolean z5 = (this.publishedTrack == playbackInfo && Intrinsics.areEqual(this.publishedSnapshot, this.track) && Intrinsics.areEqual(this.publishedUuid, str)) ? false : true;
                    if (z || z4 || z5) {
                        ZeekrMediaCenterProtocol.Track track3 = this.publishedSnapshot;
                        String str9 = this.publishedUuid;
                        this.phase = "publish-state";
                        transact(7, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda23
                            public final Object invoke(Object obj2) {
                                return ZeekrMediaCenterAdapter.publish$lambda$97(iBinder, playbackInfo, (Parcel) obj2);
                            }
                        });
                        this.publishedTrack = playbackInfo;
                        this.publishedSnapshot = this.track;
                        this.publishedUuid = str;
                        this.infoPublishes++;
                        if (this.track.fpFetchLyrics().length() <= 0) {
                            z2 = false;
                        } else {
                            if (Intrinsics.areEqual(str9, str)) {
                                if (Intrinsics.areEqual(track3 != null ? track3.fpFetchLyrics() : null, this.track.fpFetchLyrics())) {
                                    z2 = false;
                                }
                            }
                            z2 = true;
                        }
                        if (z2) {
                            MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-lyric", "lrc-published chars=" + this.track.fpFetchLyrics().length() + " trackChanged=" + (!Intrinsics.areEqual(str9, str)), (Throwable) null, 4, (Object) null);
                        }
                        if (Intrinsics.areEqual(str9, str)) {
                            if (!Intrinsics.areEqual(track3 != null ? track3.getArtwork() : null, this.track.getArtwork())) {
                                MediaIntegrationDiagnostics mediaIntegrationDiagnostics = MediaIntegrationDiagnostics.INSTANCE;
                                boolean z6 = !Intrinsics.areEqual(str9, str);
                                if (track3 != null) {
                                    artwork = track3.getArtwork();
                                } else {
                                    artwork = null;
                                }
                                boolean z7 = !Intrinsics.areEqual(artwork, this.track.getArtwork());
                                if (this.track.getArtwork() != null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics, "zeekr-cover-publish", "trackChanged=" + z6 + " coverChanged=" + z7 + " hasCover=" + z3 + " source=" + this.sourceType, (Throwable) null, 4, (Object) null);
                            }
                        } else {
                            MediaIntegrationDiagnostics mediaIntegrationDiagnostics2 = MediaIntegrationDiagnostics.INSTANCE;
                            boolean z8 = !Intrinsics.areEqual(str9, str);
                            if (track3 != null) {
                                artwork = track3.getArtwork();
                            } else {
                                artwork = null;
                            }
                            boolean z9 = !Intrinsics.areEqual(artwork, this.track.getArtwork());
                            if (this.track.getArtwork() != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            MediaIntegrationDiagnostics.record$default(mediaIntegrationDiagnostics2, "zeekr-cover-publish", "trackChanged=" + z8 + " coverChanged=" + z9 + " hasCover=" + z3 + " source=" + this.sourceType, (Throwable) null, 4, (Object) null);
                        }
                        fpOfferProgress();
                        if (z2 || !Intrinsics.areEqual(str9, str)) {
                            this.main.removeCallbacks(this.postPublishProgress);
                            this.main.postDelayed(this.postPublishProgress, POST_PUBLISH_PROGRESS_DELAY_MILLIS);
                        }
                    }
                    fpQueuePublicationAudit();
                }
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long publish$lambda$92$lambda$89(PlaybackInfo playbackInfo) {
        return playbackInfo.getTrack().getDurationMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long publish$lambda$92$lambda$90(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, String str, PlaybackInfo playbackInfo) {
        Long lPositionMillis = zeekrMediaCenterAdapter.positionMillis(str, playbackInfo.getTrack().getDurationMillis());
        if (lPositionMillis != null) {
            return lPositionMillis.longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit publish$lambda$95(IBinder iBinder, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeStrongBinder(iBinder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit publish$lambda$96(IBinder iBinder, ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeStrongBinder(iBinder);
        parcel.writeInt(zeekrMediaCenterAdapter.sourceType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit publish$lambda$97(IBinder iBinder, PlaybackInfo playbackInfo, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeStrongBinder(iBinder);
        parcel.writeStrongBinder(playbackInfo.getBinder());
        return Unit.INSTANCE;
    }

    private final PendingIntent fpLaunchAct() {
        Context context = this.app;
        CarPlayScreen carPlayScreen = CarPlayScreen.INSTANCE;
        Context context2 = this.app;
        Intrinsics.checkNotNullExpressionValue(context2, "app");
        return PendingIntent.getActivity(context, 0, carPlayScreen.intent(context2), 201326592);
    }

    private final void transact(final int code, Function1<? super Parcel, Unit> write) {
        if (code == 5 || !(this.disabled.get() || this.closed.get())) {
            ZeekrMediaCenterProtocol zeekrMediaCenterProtocol = ZeekrMediaCenterProtocol.INSTANCE;
            IBinder iBinder = this.api;
            if (iBinder == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            zeekrMediaCenterProtocol.call(iBinder, ZeekrMediaCenterProtocol.SERVICE, code, write, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda27
                public final Object invoke(Object obj) {
                    return ZeekrMediaCenterAdapter.transact$lambda$98(code, (Parcel) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit transact$lambda$98(int i, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        if ((i == 6 || i == 7) && parcel.readInt() == 0) {
            throw new IllegalStateException("Check failed.");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void submit(final Function0<Unit> action) {
        if (this.disabled.get() || this.closed.get()) {
            return;
        }
        try {
            this.executor.execute(new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda43
                @Override // java.lang.Runnable
                public final void run() {
                    ZeekrMediaCenterAdapter.submit$lambda$100(this.f$0, action);
                }
            });
        } catch (Throwable th) {
            fail("queue-rejected", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submit$lambda$100(final ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, Function0 function0) {
        if (zeekrMediaCenterAdapter.disabled.get() || zeekrMediaCenterAdapter.closed.get()) {
            return;
        }
        ScheduledFuture<?> scheduledFutureSchedule = watchdog.schedule(new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda33
            @Override // java.lang.Runnable
            public final void run() {
                ZeekrMediaCenterAdapter.fail$default(this.f$0, "operation-timeout", null, 2, null);
            }
        }, 1500L, TimeUnit.MILLISECONDS);
        try {
            function0.invoke();
            scheduledFutureSchedule.cancel(false);
        } catch (Throwable th) {
            try {
                zeekrMediaCenterAdapter.fail("operation-failed", th);
            } finally {
                scheduledFutureSchedule.cancel(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void fail$default(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "disconnected";
        }
        if ((i & 2) != 0) {
            th = null;
        }
        zeekrMediaCenterAdapter.fail(str, th);
    }

    private final void fail(String reason, Throwable error) {
        if (this.disabled.compareAndSet(false, true)) {
            MediaIntegrationDiagnostics.INSTANCE.record("zeekr", reason + " phase=" + this.phase, error);
            this.pending.set(null);
            cleanup();
        }
    }

    private final void cleanup() {
        this.main.removeCallbacks(this.publicationCheck);
        this.main.removeCallbacks(this.progressTick);
        this.main.removeCallbacks(this.postPublishProgress);
        this.publicationCheckQueued.set(false);
        try {
            this.executor.execute(new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda28
                @Override // java.lang.Runnable
                public final void run() {
                    ZeekrMediaCenterAdapter.cleanup$lambda$105(this.f$0);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x006c A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #2 {all -> 0x0076, blocks: (B:23:0x0068, B:25:0x006c), top: B:57:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007e A[Catch: all -> 0x00d7, TRY_LEAVE, TryCatch #3 {all -> 0x00d7, blocks: (B:29:0x007a, B:31:0x007e, B:49:0x00d4, B:46:0x00ca, B:48:0x00ce, B:3:0x0002, B:5:0x0006, B:11:0x0023, B:10:0x0019, B:13:0x0028, B:15:0x002c, B:7:0x000a), top: B:53:0x0002, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final void cleanup$lambda$105(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        Context context;
        ZeekrMediaCenterAdapter$connection$1 zeekrMediaCenterAdapter$connection$1;
        IBinder iBinder;
        IBinder iBinder2;
        Object obj;
        try {
            try {
                final IBinder iBinder3 = zeekrMediaCenterAdapter.token;
                if (iBinder3 != null && (iBinder2 = zeekrMediaCenterAdapter.mediaPart) != null) {
                    try {
                        Result.Companion companion = Result.Companion;
                        ZeekrMediaCenterProtocol.INSTANCE.fpEraseStartup(iBinder2, iBinder3);
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Result.box-impl(obj);
                    if (iBinder3 != null) {
                        zeekrMediaCenterAdapter.transact(5, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda34
                            public final Object invoke(Object obj2) {
                                return ZeekrMediaCenterAdapter.cleanup$lambda$105$lambda$103(iBinder3, (Parcel) obj2);
                            }
                        });
                    }
                    if (zeekrMediaCenterAdapter.wheelReceiverRegistered) {
                        Result.Companion companion3 = Result.Companion;
                        zeekrMediaCenterAdapter.app.unregisterReceiver(zeekrMediaCenterAdapter.wheelReceiver);
                        Result.constructor-impl(Unit.INSTANCE);
                    }
                    zeekrMediaCenterAdapter.wheelReceiverRegistered = false;
                    zeekrMediaCenterAdapter.token = null;
                    zeekrMediaCenterAdapter.api = null;
                    zeekrMediaCenterAdapter.info = null;
                    zeekrMediaCenterAdapter.mediaPart = null;
                    zeekrMediaCenterAdapter.widget = null;
                    zeekrMediaCenterAdapter.playbackInfo = null;
                    zeekrMediaCenterAdapter.publishedTrack = null;
                    zeekrMediaCenterAdapter.publishedSnapshot = null;
                    zeekrMediaCenterAdapter.publishedUuid = null;
                    iBinder = zeekrMediaCenterAdapter.supportBinder;
                    if (iBinder != null) {
                        Boolean.valueOf(iBinder.unlinkToDeath(zeekrMediaCenterAdapter.death, 0));
                    }
                    zeekrMediaCenterAdapter.supportBinder = null;
                    if (zeekrMediaCenterAdapter.bound) {
                        context = zeekrMediaCenterAdapter.app;
                        zeekrMediaCenterAdapter$connection$1 = zeekrMediaCenterAdapter.connection;
                        context.unbindService(zeekrMediaCenterAdapter$connection$1);
                    }
                } else {
                    if (iBinder3 != null && zeekrMediaCenterAdapter.api != null) {
                        zeekrMediaCenterAdapter.transact(5, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda34
                            public final Object invoke(Object obj2) {
                                return ZeekrMediaCenterAdapter.cleanup$lambda$105$lambda$103(iBinder3, (Parcel) obj2);
                            }
                        });
                    }
                    if (zeekrMediaCenterAdapter.wheelReceiverRegistered) {
                        try {
                            Result.Companion companion4 = Result.Companion;
                            zeekrMediaCenterAdapter.app.unregisterReceiver(zeekrMediaCenterAdapter.wheelReceiver);
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion5 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                    }
                    zeekrMediaCenterAdapter.wheelReceiverRegistered = false;
                    zeekrMediaCenterAdapter.token = null;
                    zeekrMediaCenterAdapter.api = null;
                    zeekrMediaCenterAdapter.info = null;
                    zeekrMediaCenterAdapter.mediaPart = null;
                    zeekrMediaCenterAdapter.widget = null;
                    zeekrMediaCenterAdapter.playbackInfo = null;
                    zeekrMediaCenterAdapter.publishedTrack = null;
                    zeekrMediaCenterAdapter.publishedSnapshot = null;
                    zeekrMediaCenterAdapter.publishedUuid = null;
                    try {
                        iBinder = zeekrMediaCenterAdapter.supportBinder;
                        if (iBinder != null) {
                            Boolean.valueOf(iBinder.unlinkToDeath(zeekrMediaCenterAdapter.death, 0));
                        }
                    } catch (Throwable unused) {
                        Unit unit = Unit.INSTANCE;
                    }
                    zeekrMediaCenterAdapter.supportBinder = null;
                    if (zeekrMediaCenterAdapter.bound) {
                        context = zeekrMediaCenterAdapter.app;
                        zeekrMediaCenterAdapter$connection$1 = zeekrMediaCenterAdapter.connection;
                        context.unbindService(zeekrMediaCenterAdapter$connection$1);
                    }
                }
            } catch (Throwable unused2) {
                if (zeekrMediaCenterAdapter.wheelReceiverRegistered) {
                    try {
                        Result.Companion companion6 = Result.Companion;
                        zeekrMediaCenterAdapter.app.unregisterReceiver(zeekrMediaCenterAdapter.wheelReceiver);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion7 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                }
                zeekrMediaCenterAdapter.wheelReceiverRegistered = false;
                zeekrMediaCenterAdapter.token = null;
                zeekrMediaCenterAdapter.api = null;
                zeekrMediaCenterAdapter.info = null;
                zeekrMediaCenterAdapter.mediaPart = null;
                zeekrMediaCenterAdapter.widget = null;
                zeekrMediaCenterAdapter.playbackInfo = null;
                zeekrMediaCenterAdapter.publishedTrack = null;
                zeekrMediaCenterAdapter.publishedSnapshot = null;
                zeekrMediaCenterAdapter.publishedUuid = null;
                try {
                    IBinder iBinder4 = zeekrMediaCenterAdapter.supportBinder;
                    if (iBinder4 != null) {
                        Boolean.valueOf(iBinder4.unlinkToDeath(zeekrMediaCenterAdapter.death, 0));
                    }
                } catch (Throwable unused3) {
                    Unit unit2 = Unit.INSTANCE;
                }
                zeekrMediaCenterAdapter.supportBinder = null;
                if (zeekrMediaCenterAdapter.bound) {
                    context = zeekrMediaCenterAdapter.app;
                    zeekrMediaCenterAdapter$connection$1 = zeekrMediaCenterAdapter.connection;
                }
            }
        } catch (Throwable unused4) {
        }
        zeekrMediaCenterAdapter.bound = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cleanup$lambda$105$lambda$103(IBinder iBinder, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeStrongBinder(iBinder);
        return Unit.INSTANCE;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            this.pending.set(null);
            cleanup();
        }
    }

    /* JADX INFO: compiled from: ZeekrMediaCenterAdapter.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter$Companion;", "", "<init>", "()V", "PACKAGE", "", "mediaPartWorker", "Ljava/util/concurrent/ThreadPoolExecutor;", "PROGRESS_MILLIS", "", "POST_PUBLISH_PROGRESS_DELAY_MILLIS", "MAX_LYRIC_LINE_CHARS", "", "MAX_LYRICS_CHARS", "worker", "watchdog", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "boundedArtwork", "Landroid/graphics/Bitmap;", "source", "boundedArtwork$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Bitmap boundedArtwork$common(Bitmap source) {
            Intrinsics.checkNotNullParameter(source, "source");
            float fMin = Math.min(1.0f, 256.0f / Math.max(source.getWidth(), source.getHeight()));
            int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(source.getWidth() * fMin), 1, 256);
            int iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt(source.getHeight() * fMin), 1, 256);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceIn, iCoerceIn2, Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            new Canvas(bitmapCreateBitmap).drawBitmap(source, (Rect) null, new Rect(0, 0, iCoerceIn, iCoerceIn2), new Paint(2));
            return bitmapCreateBitmap;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(8), new ThreadFactory() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda30
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ZeekrMediaCenterAdapter.mediaPartWorker$lambda$107(runnable);
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        mediaPartWorker = threadPoolExecutor;
        worker = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(8), new ThreadFactory() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda31
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ZeekrMediaCenterAdapter.worker$lambda$110(runnable);
            }
        }, new ThreadPoolExecutor.AbortPolicy());
        watchdog = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$$ExternalSyntheticLambda32
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ZeekrMediaCenterAdapter.watchdog$lambda$112(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread mediaPartWorker$lambda$107(Runnable runnable) {
        Thread thread = new Thread(runnable, "zcplay-media-part");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread worker$lambda$110(Runnable runnable) {
        Thread thread = new Thread(runnable, "diplay-zeekr-media");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread watchdog$lambda$112(Runnable runnable) {
        Thread thread = new Thread(runnable, "diplay-zeekr-watchdog");
        thread.setDaemon(true);
        return thread;
    }
}
