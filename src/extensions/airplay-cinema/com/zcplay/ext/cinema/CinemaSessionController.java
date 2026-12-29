package com.zcplay.ext.cinema;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.hardware.display.DisplayManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.RenderersFactory;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Inet4Address;
import java.net.NetworkInterface;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaSessionController.kt */
@Metadata(d1 = {"\u0000õ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007*\u0001\u007f\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0002J\u0016\u0010\u0016\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0002J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bH\u0002J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0006H\u0002J\b\u0010V\u001a\u0004\u0018\u00010QJ\b\u0010|\u001a\u00020}H\u0002J\t\u0010\u0083\u0001\u001a\u00020\u0013H\u0002J\u001c\u0010\u0084\u0001\u001a\u00020\u00132\u0007\u0010\u0085\u0001\u001a\u0002002\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0082\u0001J\u0007\u0010\u0087\u0001\u001a\u00020\u0013J\u0010\u0010\u0088\u0001\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020eJ\u0010\u0010\u008a\u0001\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020eJ\t\u0010\u008b\u0001\u001a\u00020\u0013H\u0002J\u0018\u0010\u008c\u0001\u001a\u0004\u0018\u00010e2\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010eH\u0002J\u0013\u0010\u008e\u0001\u001a\u00020\u00132\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001H\u0002J\t\u0010\u0091\u0001\u001a\u00020\u0013H\u0002J\"\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130\u00152\u0013\u0010\u0093\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00130\u001eJ\u0007\u0010\u0094\u0001\u001a\u000202J\u0007\u0010\u0095\u0001\u001a\u000202J\u0014\u0010\u0096\u0001\u001a\u0002022\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010eJ'\u0010\u0098\u0001\u001a\u0002022\u000b\b\u0002\u0010\u0099\u0001\u001a\u0004\u0018\u00010+2\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010e¢\u0006\u0003\u0010\u009a\u0001J\u0010\u0010\u009b\u0001\u001a\u0002022\u0007\u0010\u009c\u0001\u001a\u00020+J\u0019\u0010\u009d\u0001\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020e2\u0007\u0010\u009e\u0001\u001a\u00020+J\u0010\u0010\u009f\u0001\u001a\u00020\u00132\u0007\u0010\u009c\u0001\u001a\u00020+J\u0012\u0010 \u0001\u001a\u00020\u00132\t\b\u0002\u0010¡\u0001\u001a\u000202J\t\u0010¢\u0001\u001a\u00020\u0013H\u0002J\u001d\u0010£\u0001\u001a\u00020\u00132\u0007\u0010¤\u0001\u001a\u00020+2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010eH\u0002J\u001a\u0010¥\u0001\u001a\u0002022\u000f\u0010¦\u0001\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010dH\u0002J\u001d\u0010§\u0001\u001a\u0002022\u0007\u0010¤\u0001\u001a\u00020+2\t\u0010¨\u0001\u001a\u0004\u0018\u00010eH\u0002J\u001f\u0010©\u0001\u001a\u00020\u00132\u0007\u0010ª\u0001\u001a\u00020_2\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u0002020\u0015J\u0010\u0010¬\u0001\u001a\u00020\u00132\u0007\u0010ª\u0001\u001a\u00020_J\u0010\u0010\u00ad\u0001\u001a\u0002022\u0007\u0010®\u0001\u001a\u00020\u000bJ\u0010\u0010¯\u0001\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020eJ\u0010\u0010°\u0001\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020eJ\u001b\u0010±\u0001\u001a\u00020\u00132\u0007\u0010®\u0001\u001a\u00020\u000b2\u0007\u0010²\u0001\u001a\u000202H\u0002J\u0012\u0010³\u0001\u001a\u00020\u00132\u0007\u0010´\u0001\u001a\u00020\u000bH\u0002J\u0010\u0010µ\u0001\u001a\u00020\u00132\u0007\u0010ª\u0001\u001a\u00020_J\u0010\u0010¶\u0001\u001a\u00020\u00132\u0007\u0010¤\u0001\u001a\u00020+J\u0010\u0010·\u0001\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020eJ\u0007\u0010¸\u0001\u001a\u00020\u0013J\u0010\u0010¹\u0001\u001a\u00020\u00132\u0007\u0010º\u0001\u001a\u000202J\u0010\u0010»\u0001\u001a\u0002022\u0007\u0010¤\u0001\u001a\u00020+J\u0012\u0010¼\u0001\u001a\u00020\u00132\t\u0010½\u0001\u001a\u0004\u0018\u00010LJ\u001d\u0010¾\u0001\u001a\u00020\u00132\t\u0010¿\u0001\u001a\u0004\u0018\u00010N2\t\b\u0002\u0010À\u0001\u001a\u000202J\u001d\u0010Á\u0001\u001a\u00020\u00132\t\u0010Â\u0001\u001a\u0004\u0018\u00010J2\t\b\u0002\u0010À\u0001\u001a\u000202J\u001d\u0010Ã\u0001\u001a\u00020\u00132\t\u0010¿\u0001\u001a\u0004\u0018\u00010N2\t\u0010Â\u0001\u001a\u0004\u0018\u00010JJ\u0007\u0010Ä\u0001\u001a\u00020+J\u0010\u0010Å\u0001\u001a\u00020\u00132\u0007\u0010Æ\u0001\u001a\u00020+J\b\u0010Ç\u0001\u001a\u00030È\u0001J\u0010\u0010É\u0001\u001a\u00020\u00132\u0007\u0010Ê\u0001\u001a\u00020+J\u0007\u0010Ë\u0001\u001a\u00020\u0013J\u0007\u0010Ì\u0001\u001a\u000202J\u0007\u0010Í\u0001\u001a\u00020\u0013J\t\u0010Î\u0001\u001a\u00020\u0013H\u0002J\u0012\u0010Ï\u0001\u001a\u00020\u00132\u0007\u0010Ð\u0001\u001a\u000202H\u0002J\u0013\u0010Ñ\u0001\u001a\u00020\u00132\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001H\u0002J\t\u0010Ò\u0001\u001a\u00020\u0013H\u0002J\t\u0010Ó\u0001\u001a\u00020\u0013H\u0002J\u0007\u0010Ô\u0001\u001a\u00020\u0013J\t\u0010Õ\u0001\u001a\u00020\u0013H\u0002J\u0007\u0010Ö\u0001\u001a\u00020\u0013J\u0010\u0010×\u0001\u001a\u00020\u00062\u0007\u0010Ø\u0001\u001a\u00020\u0006J\u0010\u0010Ù\u0001\u001a\u00020\u00132\u0007\u0010Ú\u0001\u001a\u000202J\u0010\u0010Û\u0001\u001a\u00020\u00132\u0007\u0010Ú\u0001\u001a\u000202J\t\u0010Ü\u0001\u001a\u00020\u0013H\u0002J\u0010\u0010Ý\u0001\u001a\u00020\u00132\u0007\u0010Ú\u0001\u001a\u000202J\u0007\u0010Þ\u0001\u001a\u00020\u0013J\u0019\u0010ß\u0001\u001a\n\u0012\u0005\u0012\u00030á\u00010à\u00012\b\u0010â\u0001\u001a\u00030\u0090\u0001J\u001a\u0010ã\u0001\u001a\u00020+2\b\u0010â\u0001\u001a\u00030\u0090\u00012\u0007\u0010ä\u0001\u001a\u00020+J)\u0010å\u0001\u001a\u0004\u0018\u00010+2\u000f\u0010æ\u0001\u001a\n\u0012\u0005\u0012\u00030á\u00010à\u00012\u0007\u0010ç\u0001\u001a\u00020+¢\u0006\u0003\u0010è\u0001J\u0019\u0010é\u0001\u001a\u0004\u0018\u00010+2\b\u0010â\u0001\u001a\u00030\u0090\u0001¢\u0006\u0003\u0010ê\u0001J(\u0010ë\u0001\u001a\u0002022\u0007\u0010¤\u0001\u001a\u00020+2\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010e2\t\b\u0002\u0010ì\u0001\u001a\u000202J\u0014\u0010í\u0001\u001a\u0002022\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010eJ\"\u0010î\u0001\u001a\u0002022\u0007\u0010ï\u0001\u001a\u00020Q2\u0010\b\u0002\u0010ð\u0001\u001a\t\u0012\u0004\u0012\u00020Q0à\u0001J \u0010ñ\u0001\u001a\u00020\u00132\u0007\u0010ò\u0001\u001a\u00020Q2\u000e\u0010ð\u0001\u001a\t\u0012\u0004\u0012\u00020Q0à\u0001J\u0012\u0010ó\u0001\u001a\u0002022\u0007\u0010ô\u0001\u001a\u00020FH\u0002J\u0007\u0010õ\u0001\u001a\u00020\u0013J\u0010\u0010ö\u0001\u001a\u00020\u00132\u0007\u0010¤\u0001\u001a\u00020+J\u000f\u0010÷\u0001\u001a\u000202H\u0000¢\u0006\u0003\bø\u0001J\u0007\u0010ù\u0001\u001a\u00020\u0013J\u0007\u0010ú\u0001\u001a\u00020\u0013J\u0010\u0010û\u0001\u001a\u00020\u00132\u0007\u0010ü\u0001\u001a\u00020\u000bJ\u0010\u0010ý\u0001\u001a\u00020\u00132\u0007\u0010þ\u0001\u001a\u00020\u000bJ\u001b\u0010ÿ\u0001\u001a\u0002022\u0007\u0010\u0080\u0002\u001a\u00020Z2\t\b\u0002\u0010\u0081\u0002\u001a\u000202J\u0007\u0010\u0082\u0002\u001a\u00020ZJ\u0007\u0010\u0083\u0002\u001a\u00020\u0013J\t\u0010\u0084\u0002\u001a\u00020\u0013H\u0002J\u0012\u0010\u0085\u0002\u001a\u00020\u00132\u0007\u0010\u0086\u0002\u001a\u00020\u0006H\u0016J\u001c\u0010\u0088\u0002\u001a\u00020\u00132\u0007\u0010®\u0001\u001a\u00020\u000b2\b\u0010\u0089\u0002\u001a\u00030\u008a\u0002H\u0016J7\u0010\u008b\u0002\u001a\u00020\u00132\u0007\u0010®\u0001\u001a\u00020\u000b2\b\u0010\u008c\u0002\u001a\u00030\u008d\u00022\u0007\u0010\u008e\u0002\u001a\u00020+2\u0007\u0010\u008f\u0002\u001a\u00020\u000b2\u0007\u0010\u0090\u0002\u001a\u000202H\u0016J7\u0010\u0091\u0002\u001a\u00020\u00132\u0007\u0010®\u0001\u001a\u00020\u000b2\b\u0010\u008c\u0002\u001a\u00030\u008d\u00022\u0007\u0010\u0092\u0002\u001a\u00020+2\u0007\u0010\u008e\u0002\u001a\u00020+2\u0007\u0010\u0093\u0002\u001a\u00020+H\u0016J\u001b\u0010\u0094\u0002\u001a\u00020\u00132\u0007\u0010\u0095\u0002\u001a\u00020\u00062\u0007\u0010´\u0001\u001a\u00020\u000bH\u0016J\u0013\u0010\u0096\u0002\u001a\u00020\u00132\b\u0010\u0089\u0002\u001a\u00030\u008a\u0002H\u0016J.\u0010\u0097\u0002\u001a\u00020\u00132\b\u0010\u0098\u0002\u001a\u00030\u008d\u00022\u0007\u0010\u0099\u0002\u001a\u00020+2\u0007\u0010\u009a\u0002\u001a\u00020\u000b2\u0007\u0010\u009b\u0002\u001a\u000202H\u0016J.\u0010\u009c\u0002\u001a\u00020\u00132\b\u0010\u009d\u0002\u001a\u00030\u008d\u00022\u0007\u0010\u009e\u0002\u001a\u00020+2\u0007\u0010\u0099\u0002\u001a\u00020+2\u0007\u0010\u009f\u0002\u001a\u00020+H\u0016J7\u0010 \u0002\u001a\u00020\u00132\u0007\u0010®\u0001\u001a\u00020\u000b2\b\u0010\u009d\u0002\u001a\u00030\u008d\u00022\u0007\u0010\u009e\u0002\u001a\u00020+2\u0007\u0010\u0099\u0002\u001a\u00020+2\u0007\u0010\u009f\u0002\u001a\u00020+H\u0002J\u0012\u0010¡\u0002\u001a\u00020\u00132\u0007\u0010´\u0001\u001a\u00020\u000bH\u0016J\u001a\u0010¢\u0002\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00062\u0007\u0010£\u0002\u001a\u00020HH\u0016J\u0012\u0010¤\u0002\u001a\u00020\u00132\u0007\u0010¥\u0002\u001a\u00020HH\u0016J\u0012\u0010¦\u0002\u001a\u00020\u00132\u0007\u0010§\u0002\u001a\u00020HH\u0016J\t\u0010¨\u0002\u001a\u00020\u0013H\u0016J\u001c\u0010©\u0002\u001a\u0015\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H0ª\u0002H\u0016J\u0013\u0010«\u0002\u001a\u00020\u00132\b\u0010¬\u0002\u001a\u00030\u008d\u0002H\u0016J$\u0010\u00ad\u0002\u001a\u00020\u00132\u0007\u0010®\u0002\u001a\u00020\u00062\u0007\u0010¯\u0002\u001a\u00020\u00062\u0007\u0010°\u0002\u001a\u000202H\u0016J\t\u0010±\u0002\u001a\u00020\u0013H\u0016J\u001a\u0010²\u0002\u001a\u00020\u00132\t\u0010\u0080\u0002\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0003\u0010³\u0002J\t\u0010´\u0002\u001a\u00020\u0013H\u0016J\t\u0010µ\u0002\u001a\u00020\u0013H\u0016J\u0012\u0010¶\u0002\u001a\u00020\u00132\u0007\u0010·\u0002\u001a\u00020\u000bH\u0016J\u0012\u0010¸\u0002\u001a\u00020\u00132\u0007\u0010¹\u0002\u001a\u00020+H\u0016J\u0012\u0010º\u0002\u001a\u00020\u00132\u0007\u0010»\u0002\u001a\u000202H\u0016J\u001c\u0010¼\u0002\u001a\u00020\u00132\b\u0010¬\u0002\u001a\u00030\u008d\u00022\u0007\u0010¯\u0002\u001a\u00020\u0006H\u0016J\t\u0010½\u0002\u001a\u00020\u0013H\u0016J\u0012\u0010¾\u0002\u001a\u0002022\u0007\u0010\u0080\u0002\u001a\u00020ZH\u0016J\t\u0010¿\u0002\u001a\u00020\u0013H\u0016J\u0011\u0010À\u0002\u001a\n\u0012\u0005\u0012\u00030á\u00010à\u0001H\u0016J\t\u0010Á\u0002\u001a\u00020+H\u0016J\u0012\u0010Â\u0002\u001a\u0002022\u0007\u0010¤\u0001\u001a\u00020+H\u0016J-\u0010Ã\u0002\u001a\u00020\u00132\u0007\u0010Ä\u0002\u001a\u00020\u00062\t\u0010Å\u0002\u001a\u0004\u0018\u00010\u00062\u000e\u0010Æ\u0002\u001a\t\u0012\u0004\u0012\u00020Q0à\u0001H\u0016J\n\u0010Ç\u0002\u001a\u00030È\u0002H\u0016Jo\u0010É\u0002\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00062\u0007\u0010¯\u0002\u001a\u00020\u00062\b\u0010Ê\u0001\u001a\u00030Ê\u00022\u0007\u0010Ë\u0002\u001a\u00020\u000b2\u0007\u0010°\u0002\u001a\u0002022\t\b\u0002\u0010Ì\u0002\u001a\u0002022\t\b\u0002\u0010Í\u0002\u001a\u0002022\u0016\b\u0002\u0010Î\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060Ï\u00022\t\b\u0002\u0010Ð\u0002\u001a\u000202H\u0002J\t\u0010Ñ\u0002\u001a\u00020\u0013H\u0002J\t\u0010Ò\u0002\u001a\u00020\u0013H\u0002J\u001e\u0010Ô\u0002\u001a\u00020\u00132\u0013\u0010Õ\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR \u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00130\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n &*\u0004\u0018\u00010%0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010QX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010_X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010`\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010c\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010i\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010j\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010k\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0004\n\u0002\u0010lR\u001a\u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020e0d0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010n\u001a\b\u0012\u0004\u0012\u00020+0oX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010p\u001a\u0004\u0018\u00010qX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010r\u001a\u0004\u0018\u00010sX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010v\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010y\u001a\u00020\u001f2\u0006\u0010x\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bz\u0010{R\u0011\u0010~\u001a\u00020\u007fX\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0080\u0001R\u0012\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0002\u001a\u00020_X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ó\u0002\u001a\u00020_X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Ö\u0002"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSessionController;", "Lcom/zcplay/ext/cinema/AirPlayServerListener;", "Lcom/zcplay/ext/cinema/DlnaRendererListener;", "<init>", "()V", "ROUTE_STAGE", "", "ACTION_KEEP_ALIVE", "EXTRA_EXPECTED_DISPLAY_ID", "HOST_PAYLOAD_EXTRA", "SECONDARY_ACTIVITY_FALLBACK_TIMEOUT_MS", "", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler$delegate", "Lkotlin/Lazy;", "postMain", "", "action", "Lkotlin/Function0;", "runOnMain", "postMainDelayed", "runnable", "Ljava/lang/Runnable;", "delayMs", "removeMainCallbacks", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function1;", "Lcom/zcplay/ext/cinema/CinemaUiState;", "stageAttachedCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "receiverStarted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "netExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "refreshNetworkTask", "webRetryCount", "", "checkWebReadiness", "url", "retryWebTask", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "useChinese", "", "getUseChinese", "()Z", "prefs", "Lcom/zcplay/ext/cinema/CinemaPrefs;", "identity", "Lcom/zcplay/ext/cinema/AirPlayIdentity;", "mdns", "Lcom/zcplay/ext/cinema/CinemaMdnsAdvertiser;", "airplayServer", "Lcom/zcplay/ext/cinema/AirPlayRtspServer;", "dlnaRenderer", "Lcom/zcplay/ext/cinema/DlnaMediaRenderer;", "mirrorDecoder", "Lcom/zcplay/ext/cinema/CinemaVideoWorker;", "mirrorAudio", "Lcom/zcplay/ext/cinema/CinemaAudioPipeline;", "exoFocus", "Lcom/zcplay/ext/cinema/CinemaExoFocusController;", "exoPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "pendingStartPositionRatio", "", "attachedSurface", "Landroid/view/Surface;", "attachedSurfaceView", "Landroid/view/SurfaceView;", "attachedTextureView", "Landroid/view/TextureView;", "currentMediaUri", "currentNetworkChannel", "Lcom/zcplay/ext/cinema/CinemaChannel;", "pendingNetworkChannels", "Lkotlin/collections/ArrayDeque;", "bufferTimeout", "Lcom/zcplay/ext/cinema/CinemaBufferTimeout;", "activeNetworkChannel", "currentVolumePercent", "currentMuted", "requestedPlaybackSpeed", "", "remoteSpeedControlled", "mirrorAudioSuspendedForBackground", "activeMirrorSessionId", "floatingAutoExpandOwner", "", "floatingAutoExpandHandler", "mirrorWindow", "Lcom/zcplay/ext/cinema/CinemaMirrorWindowRequest;", "resumedStage", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "windowSession", "MIRROR_WINDOW_TICKET", "floatingStageAttached", "mainStageActivity", "secondaryStageActivity", "sessionDisplayOverride", "Ljava/lang/Integer;", "liveHostActivities", "activityRejectedDisplays", "", "displayListener", "Landroid/hardware/display/DisplayManager$DisplayListener;", "activePresentation", "Lcom/zcplay/ext/cinema/CinemaSecondaryPresentation;", "activePresentationDisplayId", "pendingSecondaryActivityDisplayId", "pendingSecondaryFallbackRunnable", "pluginRegistryListener", "value", "uiState", "getUiState", "()Lcom/zcplay/ext/cinema/CinemaUiState;", "cinemaMediaAudioAttributes", "Landroidx/media3/common/AudioAttributes;", "progressTicker", "com/zcplay/ext/cinema/CinemaSessionController$progressTicker$1", "Lcom/zcplay/ext/cinema/CinemaSessionController$progressTicker$1;", "mirrorLibraryDir", "Ljava/io/File;", "loadMirrorOnBg", "attachHost", "runtimeHost", "nativeDir", "detachHost", "registerHostActivity", "activity", "onHostActivityDestroyed", "pruneDeadHostActivities", "findBestLiveHostActivity", "preferred", "registerDisplayWatcher", "ctx", "Landroid/content/Context;", "unregisterDisplayWatcher", "addStateListener", "listener", "isSecondaryPresentationActive", "openPlaylistDocumentPicker", "openControlStage", "callerActivity", "openStage", "targetDisplayOverride", "(Ljava/lang/Integer;Landroid/app/Activity;)Z", "acceptSecondaryStage", "expectedDisplayId", "registerStageDisplay", "actualDisplayId", "onSecondaryActivityRejected", "dismissSecondaryPresentation", "stopIfNoOtherStage", "cancelPendingSecondaryFallback", "showSecondaryOrRecover", "displayId", "hasLiveStage", "reference", "showSecondaryPresentationOnMain", "preferredActivity", "registerFloatingAutoExpandHandler", "owner", "handler", "onFloatingHostReady", "acceptMirrorWindow", "id", "onStageForeground", "onStageBackground", "tryMirrorWindow", "launch", "showIncomingMirror", "sessionId", "unregisterFloatingAutoExpandHandler", "onStageCreated", "onStageDestroyed", "onFloatingOverlayOpened", "onFloatingOverlayClosed", "stopPlayback", "canAttachStageSurface", "attachSurfaceView", "surfaceView", "attachTextureView", "textureView", "fromSecondaryPresentation", "attachSurface", "surface", "detachSurfaceIfMatches", "cycleVideoRotation", "setVideoRotation", "degrees", "toggleVideoScaleMode", "Lcom/zcplay/ext/cinema/CinemaVideoScaleMode;", "setAudioFocusMode", "mode", "reclaimAudioFocus", "startReceiver", "refreshNetwork", "startReceiverOnBg", "refreshAdvertisingOnBg", "force", "registerNetworkWatcher", "unregisterNetworkWatcher", "scheduleAutoRefresh", "stopReceiver", "stopReceiverOnBg", "restartAdvertisingIfRunning", "updateDeviceName", "rawName", "setHevcMirrorEnabled", "enabled", "setBackgroundReceiverEnabled", "syncSurroundPluginAvailability", "setSurroundEnabled", "toggleSurround", "listDisplays", "", "Lcom/zcplay/ext/cinema/CinemaDisplayChoice;", "context", "resolveEffectiveDisplayId", "configuredId", "resolvePreferredSecondaryDisplayFromList", "displays", "configuredTargetId", "(Ljava/util/List;I)Ljava/lang/Integer;", "resolvePreferredSecondaryDisplayId", "(Landroid/content/Context;)Ljava/lang/Integer;", "selectPlaybackDisplay", "returnToFloatingWindow", "switchDisplayTarget", "playNetworkChannel", "channel", "alternatives", "updateNetworkAlternatives", "active", "tryNextNetworkChannel", "player", "stopAllPlayback", "onStageResumed", "isMirrorAudioSuspendedForBackground", "isMirrorAudioSuspendedForBackground$ext_airplay_cinema", "onMainDisplayBackgrounded", "togglePlayPause", "seekByDeltaMs", "deltaMs", "seekToMs", "posMs", "setPlaybackSpeed", "speed", "fromRemote", "cyclePlaybackSpeed", "resetPlaybackSpeed", "ensureStageVisibleForIncomingCast", "onHandshakeTrace", "message", "mirrorSessionLock", "onMirrorConfigFor", "config", "Lcom/zcplay/ext/cinema/MirrorVideoConfig;", "onMirrorFrameFor", "data", "", "len", "pts", "key", "onMirrorAudioFor", "off", "sr", "onMirrorStarted", "clientIp", "onMirrorVideoConfig", "onMirrorVideoFrame", "annexB", "length", "ptsUs", "isKeyFrame", "onMirrorAudioPcm", "pcm16", "offset", "sampleRate", "writeMirrorAudio", "onMirrorStopped", "onAirPlayVideoPlay", "startPositionRatio", "onAirPlayVideoScrub", "positionSec", "onAirPlayVideoRate", "rate", "onAirPlayVideoStop", "queryAirPlayPlaybackState", "Lkotlin/Triple;", "onAirPlayPhoto", "imageBytes", "onDlnaSetUri", "uri", "title", "autoPlay", "onDlnaPlay", "onDlnaPlayWithSpeed", "(Ljava/lang/Float;)V", "onDlnaPause", "onDlnaStop", "onDlnaSeek", "positionMs", "onDlnaSetVolume", "percent", "onDlnaSetMute", "muted", "onWebCastImage", "onWebToggleSurround", "onWebSetSpeed", "onWebSwitchDisplay", "queryWebDisplays", "queryWebActiveDisplay", "onWebSelectDisplay", "onWebImportSource", "name", "address", "channels", "queryDlnaSnapshot", "Lcom/zcplay/ext/cinema/DlnaPlaybackSnapshot;", "playUrlInExo", "Lcom/zcplay/ext/cinema/CinemaMode;", "startPosMs", "bypassAudioProcessor", "forceHlsMime", "headers", "", "preserveSpeed", "applyExoVolume", "releaseExoPlayer", "stateLock", "updateState", "transform", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaSessionController implements AirPlayServerListener, DlnaRendererListener {
    public static final String ACTION_KEEP_ALIVE = "airplay_cinema_receiver";
    public static final String EXTRA_EXPECTED_DISPLAY_ID = "zcplay_cinema_expected_display_id";
    public static final String HOST_PAYLOAD_EXTRA = "zcplay.plugin.payload";
    public static final String MIRROR_WINDOW_TICKET = "cinema.mirror.window";
    public static final String ROUTE_STAGE = "airplay_cinema_stage";
    private static final long SECONDARY_ACTIVITY_FALLBACK_TIMEOUT_MS = 1200;
    private static volatile long activeMirrorSessionId;
    private static volatile CinemaSecondaryPresentation activePresentation;
    private static volatile int activePresentationDisplayId;
    private static final Set<Integer> activityRejectedDisplays;
    private static volatile AirPlayRtspServer airplayServer;
    private static volatile Surface attachedSurface;
    private static volatile SurfaceView attachedSurfaceView;
    private static volatile TextureView attachedTextureView;
    private static volatile boolean currentMuted;
    private static volatile CinemaChannel currentNetworkChannel;
    private static volatile DisplayManager.DisplayListener displayListener;
    private static volatile DlnaMediaRenderer dlnaRenderer;
    private static volatile CinemaExoFocusController exoFocus;
    private static volatile ExoPlayer exoPlayer;
    private static volatile Function0<Boolean> floatingAutoExpandHandler;
    private static volatile Object floatingAutoExpandOwner;
    private static boolean floatingStageAttached;
    private static volatile PluginRuntimeHost host;
    private static volatile AirPlayIdentity identity;
    private static WeakReference<Activity> mainStageActivity;
    private static volatile CinemaMdnsAdvertiser mdns;
    private static volatile CinemaAudioPipeline mirrorAudio;
    private static volatile boolean mirrorAudioSuspendedForBackground;
    private static volatile CinemaVideoWorker mirrorDecoder;
    private static volatile File mirrorLibraryDir;
    private static final Object mirrorSessionLock;
    private static volatile ConnectivityManager.NetworkCallback networkCallback;
    private static volatile int pendingSecondaryActivityDisplayId;
    private static volatile Runnable pendingSecondaryFallbackRunnable;
    private static volatile double pendingStartPositionRatio;
    private static final Function0<Unit> pluginRegistryListener;
    private static volatile CinemaPrefs prefs;
    private static final CinemaSessionController$progressTicker$1 progressTicker;
    private static volatile boolean remoteSpeedControlled;
    private static WeakReference<Activity> resumedStage;
    private static WeakReference<Activity> secondaryStageActivity;
    private static Integer sessionDisplayOverride;
    private static final Object stateLock;
    private static volatile CinemaUiState uiState;
    private static int webRetryCount;
    private static long windowSession;
    public static final CinemaSessionController INSTANCE = new CinemaSessionController();

    /* JADX INFO: renamed from: mainHandler$delegate, reason: from kotlin metadata */
    private static final Lazy mainHandler = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda123
        public final Object invoke() {
            return CinemaSessionController.mainHandler_delegate$lambda$1();
        }
    });
    private static final CopyOnWriteArrayList<Function1<CinemaUiState, Unit>> listeners = new CopyOnWriteArrayList<>();
    private static final AtomicInteger stageAttachedCount = new AtomicInteger(0);
    private static final AtomicBoolean receiverStarted = new AtomicBoolean(false);
    private static volatile ExecutorService netExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda124
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return CinemaSessionController.netExecutor$lambda$4(runnable);
        }
    });
    private static final Runnable refreshNetworkTask = new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda125
        @Override // java.lang.Runnable
        public final void run() {
            CinemaSessionController.refreshNetworkTask$lambda$6();
        }
    };
    private static final Runnable retryWebTask = new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda126
        @Override // java.lang.Runnable
        public final void run() {
            CinemaSessionController.retryWebTask$lambda$7();
        }
    };
    private static volatile String currentMediaUri = "";
    private static final ArrayDeque<CinemaChannel> pendingNetworkChannels = new ArrayDeque<>();
    private static final CinemaBufferTimeout bufferTimeout = new CinemaBufferTimeout();
    private static int currentVolumePercent = 100;
    private static volatile float requestedPlaybackSpeed = 1.0f;
    private static final CinemaMirrorWindowRequest mirrorWindow = new CinemaMirrorWindowRequest();
    private static final CopyOnWriteArrayList<WeakReference<Activity>> liveHostActivities = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: CinemaSessionController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CinemaMode.values().length];
            try {
                iArr[CinemaMode.DLNA_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CinemaMode.NETWORK_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CinemaSessionController() {
    }

    static {
        Set<Integer> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        activityRejectedDisplays = setSynchronizedSet;
        activePresentationDisplayId = -1;
        pendingSecondaryActivityDisplayId = -1;
        pluginRegistryListener = new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda127
            public final Object invoke() {
                return CinemaSessionController.pluginRegistryListener$lambda$10();
            }
        };
        uiState = new CinemaUiState(false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -1, 15, null);
        progressTicker = new CinemaSessionController$progressTicker$1();
        mirrorSessionLock = new Object();
        stateLock = new Object();
    }

    private final Handler fpFetchMainProc() {
        return (Handler) mainHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler mainHandler_delegate$lambda$1() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Looper mainLooper = Looper.getMainLooper();
            obj = Result.constructor-impl(mainLooper != null ? new Handler(mainLooper) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (Handler) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final void fpEnqueueMain(final Function0<Unit> function0) {
        Handler handlerFpFetchMainProc = fpFetchMainProc();
        if (handlerFpFetchMainProc != null) {
            handlerFpFetchMainProc.post(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda97
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    private final void fpOpRunOnMain(Function0<Unit> function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
        } else {
            fpEnqueueMain(function0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpEnqueueMainDelayed(Runnable runnable, long j) {
        Handler handlerFpFetchMainProc = fpFetchMainProc();
        if (handlerFpFetchMainProc != null) {
            handlerFpFetchMainProc.postDelayed(runnable, j);
        }
    }

    private final void fpDropMainCallbacks(Runnable runnable) {
        Handler handlerFpFetchMainProc = fpFetchMainProc();
        if (handlerFpFetchMainProc != null) {
            handlerFpFetchMainProc.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread netExecutor$lambda$4(Runnable runnable) {
        Thread thread = new Thread(runnable, "ZCarPlay-CinemaNet");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshNetworkTask$lambda$6() {
        if (receiverStarted.get()) {
            netExecutor.execute(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda80
                @Override // java.lang.Runnable
                public final void run() {
                    CinemaSessionController.refreshNetworkTask$lambda$6$lambda$5();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshNetworkTask$lambda$6$lambda$5() {
        if (receiverStarted.get()) {
            INSTANCE.fpSyncAdvertisingOnBg(false);
        }
    }

    private final void fpAuditWebReadiness(String str) {
        Runnable runnable = retryWebTask;
        fpDropMainCallbacks(runnable);
        if (!StringsKt.isBlank(str)) {
            webRetryCount = 0;
            return;
        }
        int i = webRetryCount;
        if (i < 4) {
            fpEnqueueMainDelayed(runnable, 1000 << i);
            webRetryCount++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retryWebTask$lambda$7() {
        if (receiverStarted.get() && StringsKt.isBlank(uiState.fpFetchWebMirrorUri())) {
            refreshNetworkTask.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fpFetchUseChinese() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            PluginRuntimeHost pluginRuntimeHost = host;
            obj = Result.constructor-impl(pluginRuntimeHost != null ? pluginRuntimeHost.getApplicationContext() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return CinemaLanguageKt.fpTheaterChinese((Context) (Result.isFailure-impl(obj) ? null : obj));
    }

    public final CinemaChannel fpLiveNetCh() {
        CinemaChannel cinemaChannel = currentNetworkChannel;
        if (uiState.getMode() == CinemaMode.NETWORK_VIDEO) {
            return cinemaChannel;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pluginRegistryListener$lambda$10() {
        INSTANCE.fpReconcileSpatialModAvailability();
        return Unit.INSTANCE;
    }

    public final CinemaUiState getUiState() {
        return uiState;
    }

    private final AudioAttributes fpTheaterMediaSoundAttributes() {
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
        Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
        return audioAttributesBuild;
    }

    private final void fpPullFlipOnBg() {
        final PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null) {
            return;
        }
        if (FairPlayNative.INSTANCE.isLoaded() && uiState.fpFetchFlipLibrary() == MirrorLibraryState.READY) {
            return;
        }
        FairPlayNative.INSTANCE.ensureLoaded(mirrorLibraryDir, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda116
            public final Object invoke(Object obj) {
                return CinemaSessionController.loadMirrorOnBg$lambda$11(pluginRuntimeHost, (String) obj);
            }
        });
        if (host != pluginRuntimeHost) {
            return;
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda117
            public final Object invoke(Object obj) {
                return CinemaSessionController.loadMirrorOnBg$lambda$12((CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadMirrorOnBg$lambda$11(PluginRuntimeHost pluginRuntimeHost, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState loadMirrorOnBg$lambda$12(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "state");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, FairPlayNative.INSTANCE.getMirrorState$ext_airplay_cinema(), false, null, false, null, null, cinemaUiState.fpFetchFlipLibrary() != MirrorLibraryState.READY ? "" : cinemaUiState.fpFetchHandshakeHint(), null, null, null, -67108865, 14, null);
    }

    public final void attachHost(PluginRuntimeHost runtimeHost, File nativeDir) {
        Intrinsics.checkNotNullParameter(runtimeHost, "runtimeHost");
        mirrorLibraryDir = nativeDir;
        host = runtimeHost;
        final CinemaPrefs cinemaPrefs = new CinemaPrefs(runtimeHost.pluginPreferences(AirPlayCinemaExtensionPlugin.EXTENSION_ID));
        prefs = cinemaPrefs;
        identity = new AirPlayIdentity(cinemaPrefs.fpFetchOrSpawnEd25519Seed());
        final boolean zFpVerifySpatialUpmixModInstalled = CinemaAudioPipeline.INSTANCE.fpVerifySpatialUpmixModInstalled();
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda75
            public final Object invoke(Object obj) {
                return CinemaSessionController.attachHost$lambda$13(cinemaPrefs, zFpVerifySpatialUpmixModInstalled, (CinemaUiState) obj);
            }
        });
        PluginRegistry.INSTANCE.addChangeListener(pluginRegistryListener);
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            registerDisplayWatcher(runtimeHost.getApplicationContext());
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (cinemaPrefs.fpFetchBgReceiverEnabled()) {
            fpLaunchReceiver();
            PluginRuntimeHost.startPluginForegroundService$default(runtimeHost, AirPlayCinemaExtensionPlugin.EXTENSION_ID, ACTION_KEEP_ALIVE, (Bundle) null, 4, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState attachHost$lambda$13(CinemaPrefs cinemaPrefs, boolean z, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, cinemaPrefs.getDeviceName(), null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, cinemaPrefs.fpFetchSpatialEnabled() && z, z, null, 0, 0, null, FairPlayNative.INSTANCE.getMirrorState$ext_airplay_cinema(), false, null, false, null, null, null, null, null, null, -70254597, 15, null);
    }

    public final void fpUnmountPeer() {
        PluginRegistry.INSTANCE.removeChangeListener(pluginRegistryListener);
        fpAbortQueuedSubDegrade();
        fpDismissSubPresentation(false);
        unregisterDisplayWatcher();
        fpHaltEveryPlayback();
        fpWithdrawNetWatcher();
        fpHaltReceiver();
        fpShutdownNetExec();
        listeners.clear();
        liveHostActivities.clear();
        activityRejectedDisplays.clear();
        mirrorWindow.cancel();
        windowSession = 0L;
        resumedStage = null;
        floatingStageAttached = false;
        mainStageActivity = null;
        secondaryStageActivity = null;
        sessionDisplayOverride = null;
        floatingAutoExpandOwner = null;
        floatingAutoExpandHandler = null;
        activeMirrorSessionId = 0L;
        CinemaCarPlayBridge.INSTANCE.fpAssignFlipSoundLive(false);
        CinemaCarPlayBridge.INSTANCE.fpAssignExoSoundLive(false);
        host = null;
        mirrorLibraryDir = null;
        prefs = null;
        identity = null;
    }

    public final void registerHostActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        fpPruneDeadPeerActivities();
        CopyOnWriteArrayList<WeakReference<Activity>> copyOnWriteArrayList = liveHostActivities;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == activity) {
                    return;
                }
            }
        }
        liveHostActivities.add(new WeakReference<>(activity));
    }

    public final void fpOnPeerActivityDestroyed(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CollectionsKt.removeAll(liveHostActivities, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda98
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CinemaSessionController.onHostActivityDestroyed$lambda$16(activity, (WeakReference) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onHostActivityDestroyed$lambda$16(Activity activity, WeakReference weakReference) {
        Activity activity2 = (Activity) weakReference.get();
        return activity2 == null || activity2 == activity || activity2.isFinishing() || activity2.isDestroyed();
    }

    private final void fpPruneDeadPeerActivities() {
        CollectionsKt.removeAll(liveHostActivities, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda96
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CinemaSessionController.pruneDeadHostActivities$lambda$17((WeakReference) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pruneDeadHostActivities$lambda$17(WeakReference weakReference) {
        Activity activity = (Activity) weakReference.get();
        return activity == null || activity.isFinishing() || activity.isDestroyed();
    }

    static /* synthetic */ Activity findBestLiveHostActivity$default(CinemaSessionController cinemaSessionController, Activity activity, int i, Object obj) {
        if ((i & 1) != 0) {
            activity = null;
        }
        return cinemaSessionController.fpLookupBestLivePeerActivity(activity);
    }

    private final Activity fpLookupBestLivePeerActivity(Activity activity) {
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            return activity;
        }
        fpPruneDeadPeerActivities();
        int size = liveHostActivities.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return null;
            }
            WeakReference weakReference = (WeakReference) CollectionsKt.getOrNull(liveHostActivities, size);
            Activity activity2 = weakReference != null ? (Activity) weakReference.get() : null;
            if (activity2 != null && !activity2.isFinishing() && !activity2.isDestroyed()) {
                return activity2;
            }
        }
    }

    private final void registerDisplayWatcher(Context ctx) {
        if (displayListener != null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            Object systemService = ctx.getSystemService("display");
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager == null) {
                return;
            }
            CinemaSessionController$registerDisplayWatcher$1$listener$1 cinemaSessionController$registerDisplayWatcher$1$listener$1 = new CinemaSessionController$registerDisplayWatcher$1$listener$1(this);
            displayManager.registerDisplayListener(cinemaSessionController$registerDisplayWatcher$1$listener$1, fpFetchMainProc());
            displayListener = cinemaSessionController$registerDisplayWatcher$1$listener$1;
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void unregisterDisplayWatcher() {
        Object obj;
        DisplayManager.DisplayListener displayListener2 = displayListener;
        if (displayListener2 == null) {
            return;
        }
        Unit unit = null;
        displayListener = null;
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            PluginRuntimeHost pluginRuntimeHost = host;
            obj = Result.constructor-impl(pluginRuntimeHost != null ? pluginRuntimeHost.getApplicationContext() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Context context = (Context) obj;
        if (context == null) {
            return;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            CinemaSessionController cinemaSessionController2 = this;
            Object systemService = context.getSystemService("display");
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager != null) {
                displayManager.unregisterDisplayListener(displayListener2);
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    public final Function0<Unit> addStateListener(final Function1<? super CinemaUiState, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listeners.addIfAbsent(listener);
        listener.invoke(uiState);
        return new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda95
            public final Object invoke() {
                return CinemaSessionController.addStateListener$lambda$21(listener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addStateListener$lambda$21(Function1 function1) {
        listeners.remove(function1);
        return Unit.INSTANCE;
    }

    public final boolean fpVerifySubPresentationLive() {
        CinemaSecondaryPresentation cinemaSecondaryPresentation;
        return (activePresentationDisplayId == -1 || (cinemaSecondaryPresentation = activePresentation) == null || !cinemaSecondaryPresentation.isShowing()) ? false : true;
    }

    public final boolean fpEnterPlaylistDocumentPicker() {
        Object obj;
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            obj = Result.constructor-impl(Boolean.valueOf(PluginRuntimeHost.launchPluginActivity$default(pluginRuntimeHost, AirPlayCinemaExtensionPlugin.EXTENSION_ID, CinemaPlaylistDocumentDelegate.ROUTE, (Bundle) null, 4, (Object) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public static /* synthetic */ boolean openControlStage$default(CinemaSessionController cinemaSessionController, Activity activity, int i, Object obj) {
        if ((i & 1) != 0) {
            activity = null;
        }
        return cinemaSessionController.fpEnterControlStage(activity);
    }

    public final boolean fpEnterControlStage(Activity activity) {
        Object obj;
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null) {
            return false;
        }
        if (activity != null) {
            registerHostActivity(activity);
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            obj = Result.constructor-impl(Boolean.valueOf(PluginRuntimeHost.launchPluginActivity$default(pluginRuntimeHost, AirPlayCinemaExtensionPlugin.EXTENSION_ID, ROUTE_STAGE, (Bundle) null, 4, (Object) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public static /* synthetic */ boolean openStage$default(CinemaSessionController cinemaSessionController, Integer num, Activity activity, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            activity = null;
        }
        return cinemaSessionController.fpEnterStage(num, activity);
    }

    public final boolean fpEnterStage(Integer num, final Activity activity) {
        CinemaPrefs cinemaPrefs;
        Object obj;
        Object obj2;
        Object obj3;
        CinemaSecondaryPresentation cinemaSecondaryPresentation;
        final PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null || (cinemaPrefs = prefs) == null) {
            return false;
        }
        if (activity != null) {
            registerHostActivity(activity);
        }
        final int iFpLocateEffectivePanelUid = fpLocateEffectivePanelUid(pluginRuntimeHost.getApplicationContext(), num != null ? num.intValue() : cinemaPrefs.fpFetchDestPanelUid());
        if (iFpLocateEffectivePanelUid <= 0) {
            fpAbortQueuedSubDegrade();
            fpDismissSubPresentation(false);
            updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda8
                public final Object invoke(Object obj4) {
                    return CinemaSessionController.openStage$lambda$25((CinemaUiState) obj4);
                }
            });
            return PluginRuntimeHost.launchPluginActivity$default(pluginRuntimeHost, AirPlayCinemaExtensionPlugin.EXTENSION_ID, ROUTE_STAGE, (Bundle) null, 4, (Object) null);
        }
        fpLaunchReceiver();
        if ((activePresentationDisplayId != iFpLocateEffectivePanelUid || (cinemaSecondaryPresentation = activePresentation) == null || !cinemaSecondaryPresentation.isShowing()) && pendingSecondaryActivityDisplayId != iFpLocateEffectivePanelUid && (uiState.fpFetchLivePanelUid() != iFpLocateEffectivePanelUid || !fpHoldsLiveStage(secondaryStageActivity))) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaSessionController cinemaSessionController = this;
                Object systemService = pluginRuntimeHost.getApplicationContext().getSystemService("display");
                obj = Result.constructor-impl(systemService instanceof DisplayManager ? (DisplayManager) systemService : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            DisplayManager displayManager = (DisplayManager) obj;
            try {
                Result.Companion companion3 = Result.Companion;
                CinemaSessionController cinemaSessionController2 = this;
                obj2 = Result.constructor-impl(displayManager != null ? displayManager.getDisplay(iFpLocateEffectivePanelUid) : null);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Display display = (Display) (Result.isFailure-impl(obj2) ? null : obj2);
            if (activityRejectedDisplays.contains(Integer.valueOf(iFpLocateEffectivePanelUid)) || (display != null && CinemaClusterDimHelper.INSTANCE.shouldToggleDimSwitch(display))) {
                fpAbortQueuedSubDegrade();
                fpOpRunOnMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda9
                    public final Object invoke() {
                        return CinemaSessionController.openStage$lambda$28(iFpLocateEffectivePanelUid, activity);
                    }
                });
            } else {
                fpAbortQueuedSubDegrade();
                pendingSecondaryActivityDisplayId = iFpLocateEffectivePanelUid;
                Runnable runnable = new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        CinemaSessionController.openStage$lambda$29(iFpLocateEffectivePanelUid, pluginRuntimeHost, activity);
                    }
                };
                pendingSecondaryFallbackRunnable = runnable;
                fpEnqueueMainDelayed(runnable, SECONDARY_ACTIVITY_FALLBACK_TIMEOUT_MS);
                Bundle bundle = new Bundle();
                bundle.putInt(EXTRA_EXPECTED_DISPLAY_ID, iFpLocateEffectivePanelUid);
                try {
                    Result.Companion companion5 = Result.Companion;
                    CinemaSessionController cinemaSessionController3 = this;
                    obj3 = Result.constructor-impl(Boolean.valueOf(pluginRuntimeHost.launchSecondaryDisplayActivity(AirPlayCinemaExtensionPlugin.EXTENSION_ID, ROUTE_STAGE, iFpLocateEffectivePanelUid, bundle)));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                }
                if (Result.isFailure-impl(obj3)) {
                    obj3 = false;
                }
                if (!((Boolean) obj3).booleanValue()) {
                    fpAbortQueuedSubDegrade();
                    activityRejectedDisplays.add(Integer.valueOf(iFpLocateEffectivePanelUid));
                    pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", "launchSecondaryDisplayActivity returned false on display#" + iFpLocateEffectivePanelUid + ", falling back to Presentation");
                    fpOpRunOnMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return CinemaSessionController.openStage$lambda$32(iFpLocateEffectivePanelUid, activity);
                        }
                    });
                }
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState openStage$lambda$25(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -8388609, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openStage$lambda$28(int i, Activity activity) {
        INSTANCE.fpPresentSubOrRestore(i, activity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openStage$lambda$29(int i, PluginRuntimeHost pluginRuntimeHost, Activity activity) {
        if (pendingSecondaryActivityDisplayId == i) {
            CinemaSessionController cinemaSessionController = INSTANCE;
            pendingSecondaryActivityDisplayId = -1;
            pendingSecondaryFallbackRunnable = null;
            activityRejectedDisplays.add(Integer.valueOf(i));
            pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", "Secondary Activity attach timeout on display#" + i + ", falling back to Presentation");
            cinemaSessionController.fpPresentSubOrRestore(i, activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openStage$lambda$32(int i, Activity activity) {
        INSTANCE.fpPresentSubOrRestore(i, activity);
        return Unit.INSTANCE;
    }

    public final boolean fpAcceptSubStage(int i) {
        if (i == pendingSecondaryActivityDisplayId) {
            return true;
        }
        if (i != uiState.fpFetchLivePanelUid() || fpVerifySubPresentationLive()) {
            return false;
        }
        Integer num = sessionDisplayOverride;
        return num == null || num.intValue() != 0;
    }

    public final void fpEnrollStagePanel(Activity activity, final int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        registerHostActivity(activity);
        if (i == 0) {
            mainStageActivity = new WeakReference<>(activity);
            Integer num = sessionDisplayOverride;
            if (num != null && num.intValue() == 0) {
                selectPlaybackDisplay$default(this, 0, activity, false, 4, null);
                return;
            }
            return;
        }
        fpAbortQueuedSubDegrade();
        activityRejectedDisplays.remove(Integer.valueOf(i));
        dismissSecondaryPresentation$default(this, false, 1, null);
        WeakReference<Activity> weakReference = secondaryStageActivity;
        Activity activity2 = weakReference != null ? weakReference.get() : null;
        secondaryStageActivity = new WeakReference<>(activity);
        if (activity2 != null && activity2 != activity) {
            activity2.finish();
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda69
            public final Object invoke(Object obj) {
                return CinemaSessionController.registerStageDisplay$lambda$33(i, (CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState registerStageDisplay$lambda$33(int i, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, i, 0, null, null, false, null, false, null, null, null, null, "", null, -8388609, 11, null);
    }

    public final void fpOnSubActivityRejected(final int i) {
        if (i != pendingSecondaryActivityDisplayId) {
            return;
        }
        fpAbortQueuedSubDegrade();
        activityRejectedDisplays.add(Integer.valueOf(i));
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", "Secondary Activity redirected off display#" + i + ", switching to Presentation");
        }
        fpOpRunOnMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda49
            public final Object invoke() {
                return CinemaSessionController.onSecondaryActivityRejected$lambda$34(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSecondaryActivityRejected$lambda$34(int i) {
        INSTANCE.fpPresentSubOrRestore(i, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void dismissSecondaryPresentation$default(CinemaSessionController cinemaSessionController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        cinemaSessionController.fpDismissSubPresentation(z);
    }

    public final void fpDismissSubPresentation(final boolean z) {
        fpAbortQueuedSubDegrade();
        fpOpRunOnMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda118
            public final Object invoke() {
                return CinemaSessionController.dismissSecondaryPresentation$lambda$38(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dismissSecondaryPresentation$lambda$38(boolean z) {
        CinemaSecondaryPresentation cinemaSecondaryPresentation = activePresentation;
        if (cinemaSecondaryPresentation != null) {
            activePresentation = null;
            activePresentationDisplayId = -1;
            try {
                Result.Companion companion = Result.Companion;
                cinemaSecondaryPresentation.dismiss();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(stageAttachedCount.decrementAndGet(), 0);
            CinemaSessionController cinemaSessionController = INSTANCE;
            cinemaSessionController.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda15
                public final Object invoke(Object obj) {
                    return CinemaSessionController.dismissSecondaryPresentation$lambda$38$lambda$36((CinemaUiState) obj);
                }
            });
            if (z && iCoerceAtLeast == 0) {
                cinemaSessionController.fpHaltEveryPlayback();
                CinemaPrefs cinemaPrefs = prefs;
                if (!(cinemaPrefs != null ? cinemaPrefs.fpFetchBgReceiverEnabled() : false)) {
                    cinemaSessionController.fpHaltReceiver();
                }
            }
        } else {
            CinemaSessionController cinemaSessionController2 = INSTANCE;
            if (uiState.fpFetchSubPresentationPanelUid() != -1) {
                cinemaSessionController2.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda16
                    public final Object invoke(Object obj) {
                        return CinemaSessionController.dismissSecondaryPresentation$lambda$38$lambda$37((CinemaUiState) obj);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState dismissSecondaryPresentation$lambda$38$lambda$36(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, -1, "", null, false, null, false, null, null, null, null, null, null, -58720257, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState dismissSecondaryPresentation$lambda$38$lambda$37(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, -1, "", null, false, null, false, null, null, null, null, null, null, -58720257, 15, null);
    }

    private final void fpAbortQueuedSubDegrade() {
        pendingSecondaryActivityDisplayId = -1;
        Runnable runnable = pendingSecondaryFallbackRunnable;
        if (runnable != null) {
            INSTANCE.fpDropMainCallbacks(runnable);
        }
        pendingSecondaryFallbackRunnable = null;
    }

    private final void fpPresentSubOrRestore(int i, Activity activity) {
        if (fpPresentSubPresentationOnMain(i, activity) || fpHoldsLiveStage(mainStageActivity) || fpHoldsLiveStage(secondaryStageActivity) || fpVerifySubPresentationLive()) {
            return;
        }
        fpEnterControlStage(activity);
    }

    private final boolean fpHoldsLiveStage(WeakReference<Activity> weakReference) {
        Activity activity;
        return (weakReference == null || (activity = weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0125  */
    /* JADX WARN: Code duplicated, block: B:79:0x0152  */
    /* JADX WARN: Code duplicated, block: B:81:0x0158  */
    /* JADX WARN: Code duplicated, block: B:82:0x0160  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final boolean fpPresentSubPresentationOnMain(final int i, Activity activity) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean z;
        String message;
        StringBuilder sb;
        String str;
        final String string;
        StringBuilder sb2;
        CinemaSecondaryPresentation cinemaSecondaryPresentation;
        final PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null) {
            return false;
        }
        Context applicationContext = pluginRuntimeHost.getApplicationContext();
        final Function1 function1 = new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda85
            public final Object invoke(Object obj4) {
                return CinemaSessionController.showSecondaryPresentationOnMain$lambda$41(pluginRuntimeHost, (String) obj4);
            }
        };
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            Object systemService = applicationContext.getSystemService("display");
            obj = Result.constructor-impl(systemService instanceof DisplayManager ? (DisplayManager) systemService : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        DisplayManager displayManager = (DisplayManager) obj;
        try {
            Result.Companion companion3 = Result.Companion;
            CinemaSessionController cinemaSessionController2 = this;
            obj2 = Result.constructor-impl(displayManager != null ? displayManager.getDisplay(i) : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        final Display display = (Display) obj2;
        if (display == null) {
            function1.invoke("Secondary Presentation aborted: display#" + i + " not found");
            updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda86
                public final Object invoke(Object obj4) {
                    return CinemaSessionController.showSecondaryPresentationOnMain$lambda$44(i, (CinemaUiState) obj4);
                }
            });
            return false;
        }
        if (activePresentationDisplayId == i && (cinemaSecondaryPresentation = activePresentation) != null && cinemaSecondaryPresentation.isShowing()) {
            return true;
        }
        boolean zHasOverlayPermission = CinemaSecondaryPresentation.INSTANCE.hasOverlayPermission(applicationContext);
        Activity activityFpLookupBestLivePeerActivity = fpLookupBestLivePeerActivity(activity);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Function3 function3 = new Function3() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda87
            public final Object invoke(Object obj4, Object obj5, Object obj6) {
                return Boolean.valueOf(CinemaSessionController.showSecondaryPresentationOnMain$lambda$49(display, function1, objectRef, i, objectRef2, (Context) obj4, ((Boolean) obj5).booleanValue(), (String) obj6));
            }
        };
        try {
            Result.Companion companion5 = Result.Companion;
            CinemaSessionController cinemaSessionController3 = this;
            obj3 = Result.constructor-impl(applicationContext.createDisplayContext(display));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        Object obj4 = applicationContext;
        if (!Result.isFailure-impl(obj3)) {
            obj4 = obj3;
        }
        Context context = (Context) obj4;
        if (zHasOverlayPermission) {
            Intrinsics.checkNotNull(context);
            if (((Boolean) function3.invoke(context, true, "overlay-display-ctx")).booleanValue() || (activityFpLookupBestLivePeerActivity != null && ((Boolean) function3.invoke(activityFpLookupBestLivePeerActivity, false, "activity-fallback")).booleanValue())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (activityFpLookupBestLivePeerActivity == null || !((Boolean) function3.invoke(activityFpLookupBestLivePeerActivity, false, "activity-ctx")).booleanValue()) {
                Intrinsics.checkNotNull(context);
                if (!((Boolean) function3.invoke(context, true, "overlay-last-resort")).booleanValue()) {
                    z = false;
                }
            }
            z = true;
        }
        final CinemaSecondaryPresentation cinemaSecondaryPresentation2 = (CinemaSecondaryPresentation) objectRef.element;
        if (!z || cinemaSecondaryPresentation2 == null) {
            if (!zHasOverlayPermission) {
                string = fpFetchUseChinese() ? "仪表/副屏投屏失败，请授予应用悬浮窗权限后重试" : "Allow ZCarPlay to display over other apps, then try again.";
            } else {
                if (fpFetchUseChinese()) {
                    Throwable th4 = (Throwable) objectRef2.element;
                    if (th4 == null || (message = th4.getMessage()) == null) {
                        message = "系统拒绝";
                    }
                    sb = new StringBuilder("仪表/副屏 (#");
                    sb.append(i);
                    str = ") 无法创建投影窗口：";
                } else {
                    Throwable th5 = (Throwable) objectRef2.element;
                    if (th5 == null || (message = th5.getMessage()) == null) {
                        message = "Access denied";
                    }
                    sb = new StringBuilder("Could not cast to display #");
                    sb.append(i);
                    str = " · ";
                }
                sb.append(str);
                sb.append(message);
                string = sb.toString();
            }
            updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda88
                public final Object invoke(Object obj5) {
                    return CinemaSessionController.showSecondaryPresentationOnMain$lambda$51(string, (CinemaUiState) obj5);
                }
            });
            return false;
        }
        CinemaSecondaryPresentation cinemaSecondaryPresentation3 = activePresentation;
        WeakReference<Activity> weakReference = secondaryStageActivity;
        Activity activity2 = weakReference != null ? weakReference.get() : null;
        String name = display.getName();
        if (name == null) {
            if (fpFetchUseChinese()) {
                sb2 = new StringBuilder("副屏 #");
            } else {
                sb2 = new StringBuilder("Display #");
            }
            sb2.append(i);
            name = sb2.toString();
        } else {
            if (StringsKt.isBlank(name)) {
                name = null;
            }
            if (name == null) {
                if (fpFetchUseChinese()) {
                    sb2 = new StringBuilder("副屏 #");
                } else {
                    sb2 = new StringBuilder("Display #");
                }
                sb2.append(i);
                name = sb2.toString();
            }
        }
        if (CinemaClusterDimHelper.INSTANCE.shouldToggleDimSwitch(display)) {
            StringBuilder sb3 = fpFetchUseChinese() ? new StringBuilder("仪表屏 (") : new StringBuilder("Cluster (");
            sb3.append(name);
            sb3.append(")");
            name = sb3.toString();
        }
        final String str2 = name;
        activePresentation = cinemaSecondaryPresentation2;
        activePresentationDisplayId = i;
        mirrorAudioSuspendedForBackground = false;
        stageAttachedCount.incrementAndGet();
        cinemaSecondaryPresentation2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda89
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                CinemaSessionController.showSecondaryPresentationOnMain$lambda$53(cinemaSecondaryPresentation2, dialogInterface);
            }
        });
        if (cinemaSecondaryPresentation3 != null) {
            try {
                Result.Companion companion7 = Result.Companion;
                CinemaSessionController cinemaSessionController4 = this;
                cinemaSecondaryPresentation3.dismiss();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th6) {
                Result.Companion companion8 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th6));
            }
            stageAttachedCount.decrementAndGet();
        }
        if (fpHoldsLiveStage(mainStageActivity)) {
            secondaryStageActivity = null;
            if (activity2 != null) {
                activity2.finish();
            }
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda90
            public final Object invoke(Object obj5) {
                return CinemaSessionController.showSecondaryPresentationOnMain$lambda$55(i, str2, (CinemaUiState) obj5);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSecondaryPresentationOnMain$lambda$41(PluginRuntimeHost pluginRuntimeHost, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState showSecondaryPresentationOnMain$lambda$44(int i, CinemaUiState cinemaUiState) {
        StringBuilder sb;
        String str;
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        if (INSTANCE.fpFetchUseChinese()) {
            sb = new StringBuilder("未检测到目标副屏 (#");
            sb.append(i);
            str = ")";
        } else {
            sb = new StringBuilder("Display #");
            sb.append(i);
            str = " not found";
        }
        sb.append(str);
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, sb.toString(), null, -1, 11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showSecondaryPresentationOnMain$lambda$49(Display display, Function1 function1, Ref.ObjectRef objectRef, int i, Ref.ObjectRef objectRef2, Context context, boolean z, String str) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(str, "tag");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(new CinemaSecondaryPresentation(context, display, z, function1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Unit unit = null;
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        CinemaSecondaryPresentation cinemaSecondaryPresentation = (CinemaSecondaryPresentation) obj;
        try {
            Result.Companion companion3 = Result.Companion;
            if (cinemaSecondaryPresentation == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            cinemaSecondaryPresentation.show();
            objectRef.element = cinemaSecondaryPresentation;
            function1.invoke("CinemaSecondaryPresentation shown on display#" + i + " via " + str + " (overlay=" + z + ")");
            obj2 = Result.constructor-impl(true);
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                try {
                    Result.Companion companion4 = Result.Companion;
                    if (cinemaSecondaryPresentation != null) {
                        cinemaSecondaryPresentation.dismiss();
                        unit = Unit.INSTANCE;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th3) {
                    Result.Companion companion5 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th3));
                }
                objectRef2.element = th2;
                function1.invoke("CinemaSecondaryPresentation failed on display#" + i + " via " + str + ": " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = false;
            }
            return ((Boolean) obj2).booleanValue();
        } catch (Throwable th4) {
            Result.Companion companion6 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState showSecondaryPresentationOnMain$lambda$51(String str, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, str, null, -1, 11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSecondaryPresentationOnMain$lambda$53(CinemaSecondaryPresentation cinemaSecondaryPresentation, DialogInterface dialogInterface) {
        if (activePresentation == cinemaSecondaryPresentation) {
            INSTANCE.fpDismissSubPresentation(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState showSecondaryPresentationOnMain$lambda$55(int i, String str, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, i, i, str, null, false, null, false, null, null, null, null, "", null, -58720257, 11, null);
    }

    public final void fpEnrollFloatSmartExpandProc(Object obj, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(obj, "owner");
        Intrinsics.checkNotNullParameter(function0, "handler");
        floatingAutoExpandOwner = obj;
        floatingAutoExpandHandler = function0;
        fpOnFloatPeerPrimed(obj);
    }

    public final void fpOnFloatPeerPrimed(final Object obj) {
        Intrinsics.checkNotNullParameter(obj, "owner");
        final long ticket = mirrorWindow.getTicket();
        if (ticket != 0) {
            fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda12
                public final Object invoke() {
                    return CinemaSessionController.onFloatingHostReady$lambda$56(obj, ticket);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFloatingHostReady$lambda$56(Object obj, long j) {
        if (floatingAutoExpandOwner == obj) {
            INSTANCE.fpAttemptFlipViewport(j, false);
        }
        return Unit.INSTANCE;
    }

    public final boolean fpAcceptFlipViewport(long j) {
        return windowSession == activeMirrorSessionId && uiState.getMode() == CinemaMode.MIRRORING && mirrorWindow.fpOpAcceptActivity(j);
    }

    public final void fpOnStageFg(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        resumedStage = new WeakReference<>(activity);
        if (uiState.fpFetchLivePanelUid() == 0) {
            mirrorWindow.cancel();
        }
    }

    public final void fpOnStageBg(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference = resumedStage;
        if ((weakReference != null ? weakReference.get() : null) == activity) {
            resumedStage = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    private final void fpAttemptFlipViewport(final long j, boolean z) {
        Object obj;
        CinemaMirrorWindowRequest cinemaMirrorWindowRequest = mirrorWindow;
        if (cinemaMirrorWindowRequest.fpOpMayExpand(j) && activeMirrorSessionId == windowSession && uiState.getMode() == CinemaMode.MIRRORING) {
            WeakReference<Activity> weakReference = resumedStage;
            Activity activity = weakReference != null ? weakReference.get() : null;
            if ((activity != null && !activity.isFinishing() && !activity.isDestroyed()) || fpVerifySubPresentationLive()) {
                cinemaMirrorWindowRequest.cancel();
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                CinemaSessionController cinemaSessionController = this;
                Function0<Boolean> function0 = floatingAutoExpandHandler;
                obj = Result.constructor-impl(function0 != null ? (Boolean) function0.invoke() : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Intrinsics.areEqual(Result.isFailure-impl(obj) ? null : obj, true)) {
                mirrorWindow.cancel();
                return;
            }
            if (z) {
                CinemaMirrorWindowRequest cinemaMirrorWindowRequest2 = mirrorWindow;
                if (cinemaMirrorWindowRequest2.fpReqActivity(j)) {
                    PluginRuntimeHost pluginRuntimeHost = host;
                    if (pluginRuntimeHost != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong(MIRROR_WINDOW_TICKET, j);
                        Unit unit = Unit.INSTANCE;
                        if (!pluginRuntimeHost.launchPluginActivity(AirPlayCinemaExtensionPlugin.EXTENSION_ID, ROUTE_STAGE, bundle)) {
                            cinemaMirrorWindowRequest2.fpOpActivityNotVisible(j);
                        }
                    } else {
                        cinemaMirrorWindowRequest2.fpOpActivityNotVisible(j);
                    }
                    fpEnqueueMainDelayed(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda67
                        @Override // java.lang.Runnable
                        public final void run() {
                            CinemaSessionController.tryMirrorWindow$lambda$59(j);
                        }
                    }, 1500L);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryMirrorWindow$lambda$59(long j) {
        CinemaMirrorWindowRequest cinemaMirrorWindowRequest = mirrorWindow;
        if (cinemaMirrorWindowRequest.getTicket() == j) {
            cinemaMirrorWindowRequest.fpOpActivityNotVisible(j);
            INSTANCE.fpAttemptFlipViewport(j, false);
        }
    }

    private final void fpPresentIncomingFlip(final long j) {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda47
            public final Object invoke() {
                return CinemaSessionController.showIncomingMirror$lambda$61(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showIncomingMirror$lambda$61(long j) {
        Context applicationContext;
        if (activeMirrorSessionId == j) {
            CinemaSessionController cinemaSessionController = INSTANCE;
            if (uiState.getMode() == CinemaMode.MIRRORING) {
                PluginRuntimeHost pluginRuntimeHost = host;
                if (pluginRuntimeHost == null || (applicationContext = pluginRuntimeHost.getApplicationContext()) == null) {
                    return Unit.INSTANCE;
                }
                CinemaPrefs cinemaPrefs = prefs;
                if (cinemaPrefs == null) {
                    return Unit.INSTANCE;
                }
                Integer num = sessionDisplayOverride;
                if (cinemaSessionController.fpLocateEffectivePanelUid(applicationContext, num != null ? num.intValue() : cinemaPrefs.fpFetchDestPanelUid()) > 0) {
                    cinemaSessionController.fpGuardStageVisibleForIncomingMirror();
                    return Unit.INSTANCE;
                }
                if (windowSession == j && j != 0) {
                    return Unit.INSTANCE;
                }
                windowSession = j;
                final long jBegin = mirrorWindow.begin();
                cinemaSessionController.fpAttemptFlipViewport(jBegin, false);
                cinemaSessionController.fpEnqueueMainDelayed(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda82
                    @Override // java.lang.Runnable
                    public final void run() {
                        CinemaSessionController.showIncomingMirror$lambda$61$lambda$60(jBegin);
                    }
                }, 700L);
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showIncomingMirror$lambda$61$lambda$60(long j) {
        INSTANCE.fpAttemptFlipViewport(j, true);
    }

    public final void fpWithdrawFloatSmartExpandProc(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "owner");
        if (floatingAutoExpandOwner == obj) {
            floatingAutoExpandOwner = null;
            floatingAutoExpandHandler = null;
        }
    }

    public final void fpOpOnStageCreated(final int i) {
        mirrorAudioSuspendedForBackground = false;
        stageAttachedCount.incrementAndGet();
        if (!fpVerifySubPresentationLive() && (i != 0 || !fpHoldsLiveStage(secondaryStageActivity))) {
            updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda27
                public final Object invoke(Object obj) {
                    return CinemaSessionController.onStageCreated$lambda$62(i, (CinemaUiState) obj);
                }
            });
        }
        fpLaunchReceiver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onStageCreated$lambda$62(int i, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, i, 0, null, null, false, null, false, null, null, null, null, null, null, -8388609, 15, null);
    }

    public final void fpOpOnStageDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference = mainStageActivity;
        if ((weakReference != null ? weakReference.get() : null) == activity) {
            mainStageActivity = null;
        }
        WeakReference<Activity> weakReference2 = secondaryStageActivity;
        if ((weakReference2 != null ? weakReference2.get() : null) == activity) {
            secondaryStageActivity = null;
            if (!fpVerifySubPresentationLive()) {
                updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda66
                    public final Object invoke(Object obj) {
                        return CinemaSessionController.onStageDestroyed$lambda$63((CinemaUiState) obj);
                    }
                });
            }
        }
        if (RangesKt.coerceAtLeast(stageAttachedCount.decrementAndGet(), 0) == 0 && !fpVerifySubPresentationLive() && pendingSecondaryActivityDisplayId == -1) {
            sessionDisplayOverride = null;
            fpHaltEveryPlayback();
            CinemaPrefs cinemaPrefs = prefs;
            if (cinemaPrefs != null ? cinemaPrefs.fpFetchBgReceiverEnabled() : false) {
                return;
            }
            fpHaltReceiver();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onStageDestroyed$lambda$63(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -8388609, 15, null);
    }

    public final void fpOnFloatLayerOpened() {
        floatingStageAttached = true;
        mirrorAudioSuspendedForBackground = false;
        stageAttachedCount.incrementAndGet();
        fpLaunchReceiver();
    }

    public final void fpOnFloatLayerClosed(boolean z) {
        if (z) {
            mirrorWindow.cancel();
        }
        floatingStageAttached = false;
        if (RangesKt.coerceAtLeast(stageAttachedCount.decrementAndGet(), 0) == 0 && z && !fpVerifySubPresentationLive()) {
            fpHaltEveryPlayback();
            CinemaPrefs cinemaPrefs = prefs;
            if (cinemaPrefs != null ? cinemaPrefs.fpFetchBgReceiverEnabled() : false) {
                return;
            }
            fpHaltReceiver();
        }
    }

    public final boolean fpCanMountStageSurface(int i) {
        return !fpVerifySubPresentationLive() && uiState.fpFetchLivePanelUid() == i;
    }

    public final void fpMountSurfaceWidget(final SurfaceView surfaceView) {
        if (surfaceView == null || !fpVerifySubPresentationLive()) {
            attachedSurfaceView = surfaceView;
            if (surfaceView != null) {
                attachedTextureView = null;
            }
            fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda33
                public final Object invoke() {
                    return CinemaSessionController.attachSurfaceView$lambda$64(surfaceView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachSurfaceView$lambda$64(SurfaceView surfaceView) {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 == null) {
            return Unit.INSTANCE;
        }
        if (surfaceView != null) {
            exoPlayer2.setVideoSurfaceView(surfaceView);
        } else if (attachedTextureView == null) {
            exoPlayer2.clearVideoSurface();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void attachTextureView$default(CinemaSessionController cinemaSessionController, TextureView textureView, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        cinemaSessionController.fpMountTextureWidget(textureView, z);
    }

    public final void fpMountTextureWidget(final TextureView textureView, boolean z) {
        if (textureView == null || z || !fpVerifySubPresentationLive()) {
            attachedTextureView = textureView;
            if (textureView != null) {
                attachedSurfaceView = null;
            }
            fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda35
                public final Object invoke() {
                    return CinemaSessionController.attachTextureView$lambda$65(textureView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachTextureView$lambda$65(TextureView textureView) {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 == null) {
            return Unit.INSTANCE;
        }
        if (textureView != null) {
            exoPlayer2.setVideoTextureView(textureView);
        } else if (attachedSurfaceView == null) {
            exoPlayer2.clearVideoSurface();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void attachSurface$default(CinemaSessionController cinemaSessionController, Surface surface, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        cinemaSessionController.attachSurface(surface, z);
    }

    public final void attachSurface(final Surface surface, boolean fromSecondaryPresentation) {
        if (surface == null || fromSecondaryPresentation || !fpVerifySubPresentationLive()) {
            attachedSurface = surface;
            CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
            if (cinemaVideoWorker != null) {
                cinemaVideoWorker.attachSurface(surface);
            }
            if (attachedSurfaceView == null && attachedTextureView == null) {
                fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda79
                    public final Object invoke() {
                        return CinemaSessionController.attachSurface$lambda$66(surface);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachSurface$lambda$66(Surface surface) {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.setVideoSurface(surface);
        }
        return Unit.INSTANCE;
    }

    public final void fpUnmountSurfaceIfMatches(TextureView textureView, Surface surface) {
        boolean z = textureView != null && attachedTextureView == textureView;
        boolean z2 = surface != null && attachedSurface == surface;
        if (z) {
            attachedTextureView = null;
            fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda121
                public final Object invoke() {
                    return CinemaSessionController.detachSurfaceIfMatches$lambda$67();
                }
            });
        }
        if (z2) {
            attachedSurface = null;
            CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
            if (cinemaVideoWorker != null) {
                cinemaVideoWorker.attachSurface(null);
            }
            if (attachedSurfaceView == null && attachedTextureView == null) {
                fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda122
                    public final Object invoke() {
                        return CinemaSessionController.detachSurfaceIfMatches$lambda$68();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit detachSurfaceIfMatches$lambda$67() {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 == null) {
            return Unit.INSTANCE;
        }
        if (attachedTextureView == null && attachedSurfaceView == null) {
            exoPlayer2.clearVideoSurface();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit detachSurfaceIfMatches$lambda$68() {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.setVideoSurface((Surface) null);
        }
        return Unit.INSTANCE;
    }

    public final int fpCycleVisualRotation() {
        int iFpCanonTheaterRotationDegrees = CinemaUiViewsKt.fpCanonTheaterRotationDegrees(uiState.fpFetchVisualRotationDegrees() + 90);
        fpAssignVisualRotation(iFpCanonTheaterRotationDegrees);
        return iFpCanonTheaterRotationDegrees;
    }

    public final void fpAssignVisualRotation(int i) {
        final int iFpCanonTheaterRotationDegrees = CinemaUiViewsKt.fpCanonTheaterRotationDegrees(i);
        if (uiState.fpFetchVisualRotationDegrees() == iFpCanonTheaterRotationDegrees) {
            return;
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda48
            public final Object invoke(Object obj) {
                return CinemaSessionController.setVideoRotation$lambda$69(iFpCanonTheaterRotationDegrees, (CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState setVideoRotation$lambda$69(int i, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, i, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -4097, 15, null);
    }

    public final CinemaVideoScaleMode fpFlipVisualScaleProfile() {
        final CinemaVideoScaleMode cinemaVideoScaleMode;
        if (uiState.fpFetchVisualScaleProfile() == CinemaVideoScaleMode.FIT) {
            cinemaVideoScaleMode = CinemaVideoScaleMode.FILL;
        } else {
            cinemaVideoScaleMode = CinemaVideoScaleMode.FIT;
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda36
            public final Object invoke(Object obj) {
                return CinemaSessionController.toggleVideoScaleMode$lambda$70(cinemaVideoScaleMode, (CinemaUiState) obj);
            }
        });
        return cinemaVideoScaleMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState toggleVideoScaleMode$lambda$70(CinemaVideoScaleMode cinemaVideoScaleMode, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, cinemaVideoScaleMode, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -8193, 15, null);
    }

    public final void fpAssignSoundSelProfile(int i) {
        int i2 = i == 1 ? 1 : 0;
        CinemaPrefs cinemaPrefs = prefs;
        if (cinemaPrefs != null) {
            cinemaPrefs.fpAssignSoundSelProfile(i2);
        }
        CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
        if (cinemaAudioPipeline != null) {
            cinemaAudioPipeline.fpOnSelProfileChanged(i2);
        }
        if (i2 == 1) {
            updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda14
                public final Object invoke(Object obj) {
                    return CinemaSessionController.setAudioFocusMode$lambda$71((CinemaUiState) obj);
                }
            });
        }
        CinemaExoFocusController cinemaExoFocusController = exoFocus;
        if (cinemaExoFocusController != null) {
            cinemaExoFocusController.fpOnSelProfileChanged(i2);
        }
        fpCommitExoGain();
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState setAudioFocusMode$lambda$71(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -16385, 15, null);
    }

    public final void fpReclaimSoundSel() {
        mirrorAudioSuspendedForBackground = false;
        CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
        if (cinemaAudioPipeline != null) {
            cinemaAudioPipeline.fpReclaimSoundSelManually();
        }
        if (exoPlayer != null && uiState.getMode().isUrlVideo()) {
            CinemaExoFocusController cinemaExoFocusController = exoFocus;
            if (cinemaExoFocusController != null) {
                cinemaExoFocusController.fpOpReclaimManually();
                return;
            }
            return;
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda103
            public final Object invoke(Object obj) {
                return CinemaSessionController.reclaimAudioFocus$lambda$72((CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState reclaimAudioFocus$lambda$72(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -16385, 15, null);
    }

    public final boolean fpLaunchReceiver() {
        if (host == null || prefs == null || identity == null) {
            return false;
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda38
            public final Object invoke(Object obj) {
                return CinemaSessionController.startReceiver$lambda$73((CinemaUiState) obj);
            }
        });
        netExecutor.execute(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda39
            @Override // java.lang.Runnable
            public final void run() {
                CinemaSessionController.startReceiver$lambda$74();
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState startReceiver$lambda$73(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        if (cinemaUiState.fpFetchReceiverRunning()) {
            return cinemaUiState;
        }
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, INSTANCE.fpFetchUseChinese() ? "正在启动 AirPlay / DLNA 无线广播..." : "Starting AirPlay and DLNA discovery…", null, null, null, null, null, -1073741825, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReceiver$lambda$74() {
        INSTANCE.fpLaunchReceiverOnBg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState refreshNetwork$lambda$75(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, INSTANCE.fpFetchUseChinese() ? "正在刷新 Wi-Fi / 热点广播..." : "Refreshing Wi-Fi discovery…", null, null, null, null, null, -1073741825, 15, null);
    }

    public final void fpSyncNet() {
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return CinemaSessionController.refreshNetwork$lambda$75((CinemaUiState) obj);
            }
        });
        netExecutor.execute(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CinemaSessionController.refreshNetwork$lambda$76();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshNetwork$lambda$76() {
        CinemaSessionController cinemaSessionController = INSTANCE;
        webRetryCount = 0;
        if (!receiverStarted.get()) {
            cinemaSessionController.fpLaunchReceiverOnBg();
        } else {
            cinemaSessionController.fpPullFlipOnBg();
            cinemaSessionController.fpSyncAdvertisingOnBg(true);
        }
    }

    private final synchronized void fpLaunchReceiverOnBg() {
        CinemaMdnsAdvertiser cinemaMdnsAdvertiser;
        StringBuilder sb;
        MdnsAdvertiseResult mdnsAdvertiseResult;
        Inet4Address inet4Address;
        fpPullFlipOnBg();
        AtomicBoolean atomicBoolean = receiverStarted;
        if (atomicBoolean.get()) {
            fpSyncAdvertisingOnBg(false);
            return;
        }
        final PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null) {
            return;
        }
        final CinemaPrefs cinemaPrefs = prefs;
        if (cinemaPrefs == null) {
            return;
        }
        AirPlayIdentity airPlayIdentity = identity;
        if (airPlayIdentity == null) {
            return;
        }
        Context applicationContext = pluginRuntimeHost.getApplicationContext();
        Function1 function1 = new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda50
            public final Object invoke(Object obj) {
                return CinemaSessionController.startReceiverOnBg$lambda$77(pluginRuntimeHost, (String) obj);
            }
        };
        String strFpFetchOrSpawnNodeMac = cinemaPrefs.fpFetchOrSpawnNodeMac();
        Pair<NetworkInterface, Inet4Address> pairFpOpSelectBestLanIpv4 = CinemaMdnsAdvertiser.INSTANCE.fpOpSelectBestLanIpv4();
        String hostAddress = (pairFpOpSelectBestLanIpv4 == null || (inet4Address = (Inet4Address) pairFpOpSelectBestLanIpv4.getSecond()) == null) ? null : inet4Address.getHostAddress();
        if (hostAddress == null) {
            hostAddress = "";
        }
        CinemaVideoWorker cinemaVideoWorker = new CinemaVideoWorker(function1, new Function2() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda55
            public final Object invoke(Object obj, Object obj2) {
                return CinemaSessionController.startReceiverOnBg$lambda$79(((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }, null, 0, 0, 0, 0, 0L, CinemaAudioPipeline.MASK_5_1, null);
        Surface surface = attachedSurface;
        if (surface != null) {
            cinemaVideoWorker.attachSurface(surface);
        }
        mirrorDecoder = cinemaVideoWorker;
        mirrorAudio = new CinemaAudioPipeline(applicationContext, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda56
            public final Object invoke() {
                return Boolean.valueOf(CinemaSessionController.startReceiverOnBg$lambda$82());
            }
        }, function1, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda57
            public final Object invoke() {
                return Integer.valueOf(CinemaSessionController.startReceiverOnBg$lambda$83());
            }
        }, null, null, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda58
            public final Object invoke(Object obj) {
                return CinemaSessionController.startReceiverOnBg$lambda$85(((Boolean) obj).booleanValue());
            }
        }, null, null, null, 944, null);
        exoFocus = new CinemaExoFocusController(applicationContext, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda59
            public final Object invoke() {
                return Integer.valueOf(CinemaSessionController.startReceiverOnBg$lambda$86());
            }
        }, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda60
            public final Object invoke(Object obj) {
                return CinemaSessionController.startReceiverOnBg$lambda$87(((Float) obj).floatValue());
            }
        }, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda61
            public final Object invoke() {
                return CinemaSessionController.startReceiverOnBg$lambda$89();
            }
        }, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda62
            public final Object invoke() {
                return CinemaSessionController.startReceiverOnBg$lambda$91();
            }
        }, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda63
            public final Object invoke(Object obj) {
                return CinemaSessionController.startReceiverOnBg$lambda$93(((Boolean) obj).booleanValue());
            }
        }, function1, null, null, null, null, 1920, null);
        final AirPlayRtspServer airPlayRtspServer = new AirPlayRtspServer(cinemaPrefs.getAirplayPort(), new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda51
            public final Object invoke() {
                return CinemaSessionController.startReceiverOnBg$lambda$94();
            }
        }, strFpFetchOrSpawnNodeMac, airPlayIdentity, this, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda52
            public final Object invoke() {
                return Boolean.valueOf(CinemaSessionController.startReceiverOnBg$lambda$95());
            }
        }, function1);
        final boolean zStart = airPlayRtspServer.start();
        airplayServer = airPlayRtspServer;
        DlnaMediaRenderer dlnaMediaRenderer = new DlnaMediaRenderer(cinemaPrefs.getDlnaPort(), cinemaPrefs.fpFetchOrSpawnDlnaUdn(), new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda53
            public final Object invoke() {
                return CinemaSessionController.startReceiverOnBg$lambda$96();
            }
        }, new File(applicationContext.getCacheDir(), "zcplay_airplay_cinema_uploads"), this, function1);
        dlnaMediaRenderer.start(pairFpOpSelectBestLanIpv4);
        dlnaRenderer = dlnaMediaRenderer;
        CinemaMdnsAdvertiser cinemaMdnsAdvertiser2 = new CinemaMdnsAdvertiser(applicationContext, function1);
        int iFpFetchActualEp = (!zStart || airPlayRtspServer.getActualPort() <= 0) ? 0 : airPlayRtspServer.getActualPort();
        if (iFpFetchActualEp > 0) {
            cinemaMdnsAdvertiser = cinemaMdnsAdvertiser2;
            mdnsAdvertiseResult = cinemaMdnsAdvertiser.start(cinemaPrefs.getDeviceName(), strFpFetchOrSpawnNodeMac, airPlayIdentity.getPublicKeyHex(), iFpFetchActualEp, cinemaPrefs.fpFetchHevcFlipEnabled());
        } else {
            cinemaMdnsAdvertiser = cinemaMdnsAdvertiser2;
            if (fpFetchUseChinese()) {
                String strFpFetchFinalWireFault = airPlayRtspServer.getLastBindError();
                if (StringsKt.isBlank(strFpFetchFinalWireFault)) {
                    strFpFetchFinalWireFault = "未知错误";
                }
                sb = new StringBuilder("AirPlay 端口绑定失败：");
                sb.append((Object) strFpFetchFinalWireFault);
            } else {
                String strFpFetchFinalWireFault2 = airPlayRtspServer.getLastBindError();
                if (StringsKt.isBlank(strFpFetchFinalWireFault2)) {
                    strFpFetchFinalWireFault2 = "Unknown error";
                }
                sb = new StringBuilder("AirPlay port failed · ");
                sb.append((Object) strFpFetchFinalWireFault2);
            }
            mdnsAdvertiseResult = new MdnsAdvertiseResult(false, hostAddress, sb.toString(), "bind-failed");
        }
        mdns = cinemaMdnsAdvertiser;
        atomicBoolean.set(true);
        fpEnrollNetWatcher(applicationContext);
        String strFpFetchMainIpv4 = mdnsAdvertiseResult.fpFetchMainIpv4();
        if (StringsKt.isBlank(strFpFetchMainIpv4)) {
            String strFpFetchBoundIp = dlnaMediaRenderer.getBoundIp();
            if (strFpFetchBoundIp == null) {
                strFpFetchBoundIp = "";
            }
            String str = strFpFetchBoundIp;
            if (!StringsKt.isBlank(str)) {
                hostAddress = str;
            }
            strFpFetchMainIpv4 = hostAddress;
        }
        final String str2 = strFpFetchMainIpv4;
        final int iFpFetchActualEp2 = dlnaMediaRenderer.getActualPort();
        final String strFpWebAddr = dlnaMediaRenderer.fpWebAddr(str2);
        final MdnsAdvertiseResult mdnsAdvertiseResult2 = mdnsAdvertiseResult;
        final int i = iFpFetchActualEp;
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda54
            public final Object invoke(Object obj) {
                return CinemaSessionController.startReceiverOnBg$lambda$101(cinemaPrefs, str2, strFpWebAddr, i, iFpFetchActualEp2, zStart, airPlayRtspServer, mdnsAdvertiseResult2, (CinemaUiState) obj);
            }
        });
        fpAuditWebReadiness(strFpWebAddr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReceiverOnBg$lambda$77(PluginRuntimeHost pluginRuntimeHost, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReceiverOnBg$lambda$79(final int i, final int i2) {
        CinemaSessionController cinemaSessionController = INSTANCE;
        if (uiState.getMode() == CinemaMode.MIRRORING && (uiState.getVideoWidth() != i || uiState.getVideoHeight() != i2)) {
            cinemaSessionController.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda91
                public final Object invoke(Object obj) {
                    return CinemaSessionController.startReceiverOnBg$lambda$79$lambda$78(i, i2, (CinemaUiState) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState startReceiverOnBg$lambda$79$lambda$78(int i, int i2, CinemaUiState cinemaUiState) {
        String str;
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        String strSubstringAfterLast = StringsKt.substringAfterLast(cinemaUiState.getSubtitle(), " · ", "H.264");
        boolean zFpFetchUseChinese = INSTANCE.fpFetchUseChinese();
        if (i >= i2) {
            str = zFpFetchUseChinese ? "横屏" : "Landscape";
        } else {
            str = zFpFetchUseChinese ? "竖屏" : "Portrait";
        }
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, i + "×" + i2 + " · " + str + " · " + strSubstringAfterLast, null, null, 0L, 0, 0, i, i2, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -3089, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startReceiverOnBg$lambda$82() {
        CinemaPrefs cinemaPrefs = prefs;
        if (cinemaPrefs != null) {
            return cinemaPrefs.fpFetchSpatialEnabled();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int startReceiverOnBg$lambda$83() {
        CinemaPrefs cinemaPrefs = prefs;
        if (cinemaPrefs != null) {
            return cinemaPrefs.fpFetchSoundSelProfile();
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReceiverOnBg$lambda$85(final boolean z) {
        INSTANCE.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda94
            public final Object invoke(Object obj) {
                return CinemaSessionController.startReceiverOnBg$lambda$85$lambda$84(z, (CinemaUiState) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState startReceiverOnBg$lambda$85$lambda$84(boolean z, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, z, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -16385, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int startReceiverOnBg$lambda$86() {
        CinemaPrefs cinemaPrefs = prefs;
        if (cinemaPrefs != null) {
            return cinemaPrefs.fpFetchSoundSelProfile();
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReceiverOnBg$lambda$87(float f) {
        INSTANCE.fpCommitExoGain();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReceiverOnBg$lambda$89() {
        INSTANCE.fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda34
            public final Object invoke() {
                return CinemaSessionController.startReceiverOnBg$lambda$89$lambda$88();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReceiverOnBg$lambda$89$lambda$88() {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.pause();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReceiverOnBg$lambda$91() {
        INSTANCE.fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda65
            public final Object invoke() {
                return CinemaSessionController.startReceiverOnBg$lambda$91$lambda$90();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReceiverOnBg$lambda$91$lambda$90() {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 == null) {
            return Unit.INSTANCE;
        }
        INSTANCE.fpCommitExoGain();
        if (!exoPlayer2.isPlaying() && uiState.getMode().isUrlVideo()) {
            exoPlayer2.play();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReceiverOnBg$lambda$93(final boolean z) {
        if (exoPlayer != null) {
            INSTANCE.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda111
                public final Object invoke(Object obj) {
                    return CinemaSessionController.startReceiverOnBg$lambda$93$lambda$92(z, (CinemaUiState) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState startReceiverOnBg$lambda$93$lambda$92(boolean z, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, z, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -16385, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String startReceiverOnBg$lambda$94() {
        String deviceName;
        CinemaPrefs cinemaPrefs = prefs;
        return (cinemaPrefs == null || (deviceName = cinemaPrefs.getDeviceName()) == null) ? "AirPlay" : deviceName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startReceiverOnBg$lambda$95() {
        CinemaPrefs cinemaPrefs = prefs;
        if (cinemaPrefs != null) {
            return cinemaPrefs.fpFetchHevcFlipEnabled();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String startReceiverOnBg$lambda$96() {
        String deviceName;
        CinemaPrefs cinemaPrefs = prefs;
        return (cinemaPrefs == null || (deviceName = cinemaPrefs.getDeviceName()) == null) ? "AirPlay" : deviceName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState startReceiverOnBg$lambda$101(CinemaPrefs cinemaPrefs, String str, String str2, int i, int i2, boolean z, AirPlayRtspServer airPlayRtspServer, MdnsAdvertiseResult mdnsAdvertiseResult, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        String deviceName = cinemaPrefs.getDeviceName();
        MirrorLibraryState mirrorState$ext_airplay_cinema = FairPlayNative.INSTANCE.getMirrorState$ext_airplay_cinema();
        boolean z2 = z && airPlayRtspServer.fpVerifyListening();
        String strFpFetchHandshakeHint = "";
        String strFpFetchFinalWireFault = z ? "" : airPlayRtspServer.getLastBindError();
        boolean active = mdnsAdvertiseResult.getActive();
        String summary = mdnsAdvertiseResult.getSummary();
        String strFpFetchProfileTag = mdnsAdvertiseResult.fpFetchProfileTag();
        if (z) {
            strFpFetchHandshakeHint = cinemaUiState.fpFetchHandshakeHint();
        }
        return CinemaUiState.copy$default(cinemaUiState, true, null, deviceName, null, null, str, str2, 0L, i, i2, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, mirrorState$ext_airplay_cinema, z2, strFpFetchFinalWireFault, active, summary, strFpFetchProfileTag, strFpFetchHandshakeHint, null, null, null, 67107994, 14, null);
    }

    private final synchronized void fpSyncAdvertisingOnBg(boolean z) {
        final boolean zStart;
        AirPlayIdentity airPlayIdentity;
        CinemaPrefs cinemaPrefs;
        Object obj;
        int i;
        String str;
        String str2;
        int i2;
        final MdnsAdvertiseResult mdnsAdvertiseResult;
        Unit unitValueOf;
        Inet4Address inet4Address;
        final PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null) {
            return;
        }
        CinemaPrefs cinemaPrefs2 = prefs;
        if (cinemaPrefs2 == null) {
            return;
        }
        AirPlayIdentity airPlayIdentity2 = identity;
        if (airPlayIdentity2 == null) {
            return;
        }
        final AirPlayRtspServer airPlayRtspServer = airplayServer;
        if (airPlayRtspServer != null) {
            zStart = airPlayRtspServer.fpVerifyListening() ? true : airPlayRtspServer.start();
        } else {
            zStart = false;
        }
        int iFpFetchActualEp = (!zStart || airPlayRtspServer == null || airPlayRtspServer.getActualPort() <= 0) ? 0 : airPlayRtspServer.getActualPort();
        CinemaMdnsAdvertiser cinemaMdnsAdvertiser = mdns;
        if (cinemaMdnsAdvertiser == null) {
            cinemaMdnsAdvertiser = new CinemaMdnsAdvertiser(pluginRuntimeHost.getApplicationContext(), new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda19
                public final Object invoke(Object obj2) {
                    return CinemaSessionController.refreshAdvertisingOnBg$lambda$102(pluginRuntimeHost, (String) obj2);
                }
            });
            mdns = cinemaMdnsAdvertiser;
        }
        CinemaMdnsAdvertiser cinemaMdnsAdvertiser2 = cinemaMdnsAdvertiser;
        Pair<NetworkInterface, Inet4Address> pairFpOpSelectBestLanIpv4 = CinemaMdnsAdvertiser.INSTANCE.fpOpSelectBestLanIpv4();
        String hostAddress = (pairFpOpSelectBestLanIpv4 == null || (inet4Address = (Inet4Address) pairFpOpSelectBestLanIpv4.getSecond()) == null) ? null : inet4Address.getHostAddress();
        if (hostAddress == null) {
            hostAddress = "";
        }
        DlnaMediaRenderer dlnaMediaRenderer = dlnaRenderer;
        if (z || iFpFetchActualEp <= 0 || !uiState.fpFetchMdnsLive()) {
            airPlayIdentity = airPlayIdentity2;
            cinemaPrefs = cinemaPrefs2;
        } else {
            boolean zFpFetchHevcFlipEnabled = cinemaPrefs2.fpFetchHevcFlipEnabled();
            airPlayIdentity = airPlayIdentity2;
            cinemaPrefs = cinemaPrefs2;
            String str3 = CinemaMdnsAdvertiser.INSTANCE.fpSanitizeNodeTag(cinemaPrefs.getDeviceName()) + "|" + hostAddress + "|" + iFpFetchActualEp + "|hevc=" + (zFpFetchHevcFlipEnabled ? 1 : 0);
            boolean z2 = dlnaMediaRenderer != null && dlnaMediaRenderer.fpFetchHttpPrimed() && dlnaMediaRenderer.fpFetchLiveSsdpTally() > 0 && Intrinsics.areEqual(dlnaMediaRenderer.getBoundIp(), hostAddress) && Intrinsics.areEqual(uiState.fpFetchWebMirrorUri(), dlnaMediaRenderer.fpWebAddr(hostAddress));
            if (!StringsKt.isBlank(hostAddress) && Intrinsics.areEqual(cinemaMdnsAdvertiser2.getLastAdvertiseSignature(), str3) && z2) {
                return;
            }
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            if (dlnaMediaRenderer == null || !dlnaMediaRenderer.fpFetchHttpPrimed()) {
                unitValueOf = dlnaMediaRenderer != null ? Boolean.valueOf(dlnaMediaRenderer.start(pairFpOpSelectBestLanIpv4)) : null;
            } else {
                dlnaMediaRenderer.fpSyncNet(pairFpOpSelectBestLanIpv4, z);
                unitValueOf = Unit.INSTANCE;
            }
            obj = Result.constructor-impl(unitValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", "Web cast refresh failed: " + th2.getClass().getSimpleName());
        }
        if (iFpFetchActualEp > 0) {
            str = hostAddress;
            i = iFpFetchActualEp;
            mdnsAdvertiseResult = cinemaMdnsAdvertiser2.start(cinemaPrefs.getDeviceName(), cinemaPrefs.fpFetchOrSpawnNodeMac(), airPlayIdentity.getPublicKeyHex(), i, cinemaPrefs.fpFetchHevcFlipEnabled());
            i2 = 0;
        } else {
            i = iFpFetchActualEp;
            str = hostAddress;
            if (fpFetchUseChinese()) {
                String strFpFetchFinalWireFault = airPlayRtspServer != null ? airPlayRtspServer.getLastBindError() : null;
                if (strFpFetchFinalWireFault == null) {
                    strFpFetchFinalWireFault = "";
                }
                String str4 = strFpFetchFinalWireFault;
                if (StringsKt.isBlank(str4)) {
                    str4 = "未监听";
                }
                str2 = "AirPlay 端口绑定失败：" + ((Object) str4);
            } else {
                String strFpFetchFinalWireFault2 = airPlayRtspServer != null ? airPlayRtspServer.getLastBindError() : null;
                if (strFpFetchFinalWireFault2 == null) {
                    strFpFetchFinalWireFault2 = "";
                }
                String str5 = strFpFetchFinalWireFault2;
                if (StringsKt.isBlank(str5)) {
                    str5 = "Not listening";
                }
                str2 = "AirPlay port failed · " + ((Object) str5);
            }
            i2 = 0;
            mdnsAdvertiseResult = new MdnsAdvertiseResult(false, str, str2, "bind-failed");
        }
        final int iFpFetchActualEp2 = dlnaMediaRenderer != null ? dlnaMediaRenderer.getActualPort() : i2;
        String strFpFetchMainIpv4 = mdnsAdvertiseResult.fpFetchMainIpv4();
        if (StringsKt.isBlank(strFpFetchMainIpv4)) {
            String str6 = str;
            if (StringsKt.isBlank(str6)) {
                String strFpFetchBoundIp = dlnaMediaRenderer != null ? dlnaMediaRenderer.getBoundIp() : null;
                if (strFpFetchBoundIp == null) {
                    strFpFetchBoundIp = "";
                }
                str6 = strFpFetchBoundIp;
            }
            strFpFetchMainIpv4 = str6;
        }
        final String str7 = strFpFetchMainIpv4;
        String strFpWebAddr = dlnaMediaRenderer != null ? dlnaMediaRenderer.fpWebAddr(str7) : null;
        if (strFpWebAddr == null) {
            strFpWebAddr = "";
        }
        final String str8 = strFpWebAddr;
        final int i3 = i;
        final CinemaPrefs cinemaPrefs3 = cinemaPrefs;
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda20
            public final Object invoke(Object obj2) {
                return CinemaSessionController.refreshAdvertisingOnBg$lambda$110(cinemaPrefs3, str7, str8, i3, iFpFetchActualEp2, zStart, airPlayRtspServer, mdnsAdvertiseResult, (CinemaUiState) obj2);
            }
        });
        fpAuditWebReadiness(str8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshAdvertisingOnBg$lambda$102(PluginRuntimeHost pluginRuntimeHost, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final CinemaUiState refreshAdvertisingOnBg$lambda$110(CinemaPrefs cinemaPrefs, String str, String str2, int i, int i2, boolean z, AirPlayRtspServer airPlayRtspServer, MdnsAdvertiseResult mdnsAdvertiseResult, CinemaUiState cinemaUiState) {
        boolean z2;
        String str3;
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        String deviceName = cinemaPrefs.getDeviceName();
        if (z && airPlayRtspServer != null) {
            z2 = airPlayRtspServer.fpVerifyListening();
        }
        boolean z3 = z2;
        if (z) {
            str3 = "";
        } else {
            String strFpFetchFinalWireFault = airPlayRtspServer != null ? airPlayRtspServer.getLastBindError() : null;
            if (strFpFetchFinalWireFault == null) {
                str3 = "";
            } else {
                str3 = strFpFetchFinalWireFault;
            }
        }
        return CinemaUiState.copy$default(cinemaUiState, false, null, deviceName, null, null, str, str2, 0L, i, i2, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, z3, str3, mdnsAdvertiseResult.getActive(), mdnsAdvertiseResult.getSummary(), mdnsAdvertiseResult.fpFetchProfileTag(), null, null, null, null, 134216859, 15, null);
    }

    private final void fpEnrollNetWatcher(Context context) {
        if (networkCallback != null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                return;
            }
            ConnectivityManager.NetworkCallback networkCallback2 = new ConnectivityManager.NetworkCallback() { // from class: com.zcplay.ext.cinema.CinemaSessionController$registerNetworkWatcher$1$cb$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    Intrinsics.checkNotNullParameter(network, "network");
                    this.$this_runCatching.fpQueueSmartSync();
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    Intrinsics.checkNotNullParameter(network, "network");
                    this.$this_runCatching.fpQueueSmartSync();
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                    Intrinsics.checkNotNullParameter(network, "network");
                    Intrinsics.checkNotNullParameter(linkProperties, "linkProperties");
                    this.$this_runCatching.fpQueueSmartSync();
                }
            };
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), networkCallback2);
            networkCallback = networkCallback2;
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void fpWithdrawNetWatcher() {
        Context applicationContext;
        ConnectivityManager.NetworkCallback networkCallback2 = networkCallback;
        if (networkCallback2 == null) {
            return;
        }
        Unit unit = null;
        networkCallback = null;
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null || (applicationContext = pluginRuntimeHost.getApplicationContext()) == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            Object systemService = applicationContext.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(networkCallback2);
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpQueueSmartSync() {
        if (receiverStarted.get()) {
            Runnable runnable = refreshNetworkTask;
            fpDropMainCallbacks(runnable);
            fpEnqueueMainDelayed(runnable, 650L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopReceiver$lambda$113() {
        INSTANCE.fpHaltReceiverOnBg();
    }

    public final void fpHaltReceiver() {
        netExecutor.execute(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda44
            @Override // java.lang.Runnable
            public final void run() {
                CinemaSessionController.stopReceiver$lambda$113();
            }
        });
    }

    private final synchronized void fpHaltReceiverOnBg() {
        activeMirrorSessionId = 0L;
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda6
            public final Object invoke() {
                return CinemaSessionController.stopReceiverOnBg$lambda$114();
            }
        });
        receiverStarted.set(false);
        fpDropMainCallbacks(refreshNetworkTask);
        fpDropMainCallbacks(retryWebTask);
        webRetryCount = 0;
        fpWithdrawNetWatcher();
        CinemaMdnsAdvertiser cinemaMdnsAdvertiser = mdns;
        if (cinemaMdnsAdvertiser != null) {
            cinemaMdnsAdvertiser.stop();
        }
        mdns = null;
        AirPlayRtspServer airPlayRtspServer = airplayServer;
        if (airPlayRtspServer != null) {
            airPlayRtspServer.stop();
        }
        airplayServer = null;
        DlnaMediaRenderer dlnaMediaRenderer = dlnaRenderer;
        if (dlnaMediaRenderer != null) {
            dlnaMediaRenderer.stop();
        }
        dlnaRenderer = null;
        CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
        if (cinemaVideoWorker != null) {
            cinemaVideoWorker.close();
        }
        mirrorDecoder = null;
        CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
        if (cinemaAudioPipeline != null) {
            cinemaAudioPipeline.release();
        }
        mirrorAudio = null;
        CinemaExoFocusController cinemaExoFocusController = exoFocus;
        if (cinemaExoFocusController != null) {
            cinemaExoFocusController.release();
        }
        exoFocus = null;
        requestedPlaybackSpeed = 1.0f;
        remoteSpeedControlled = false;
        fpDropExoPlayer();
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return CinemaSessionController.stopReceiverOnBg$lambda$115((CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stopReceiverOnBg$lambda$114() {
        if (activeMirrorSessionId == 0) {
            mirrorWindow.cancel();
            windowSession = 0L;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState stopReceiverOnBg$lambda$115(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, CinemaMode.IDLE, null, "", "", "", "", 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 1.0f, false, false, false, "待机", 0, 0, null, null, false, "", false, INSTANCE.fpFetchUseChinese() ? "已停止" : "Stopped", "", "", null, null, null, 129203588, 6, null);
    }

    public final void fpOpRestartAdvertisingIfRunning() {
        if (receiverStarted.get()) {
            netExecutor.execute(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    CinemaSessionController.restartAdvertisingIfRunning$lambda$116();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restartAdvertisingIfRunning$lambda$116() {
        INSTANCE.fpSyncAdvertisingOnBg(true);
    }

    public final String fpPatchNodeTag(String str) {
        Intrinsics.checkNotNullParameter(str, "rawName");
        final String strFpSanitizeNodeTag = CinemaMdnsAdvertiser.INSTANCE.fpSanitizeNodeTag(str);
        CinemaPrefs cinemaPrefs = prefs;
        if (cinemaPrefs != null) {
            cinemaPrefs.setDeviceName(strFpSanitizeNodeTag);
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return CinemaSessionController.updateDeviceName$lambda$117(strFpSanitizeNodeTag, (CinemaUiState) obj);
            }
        });
        fpOpRestartAdvertisingIfRunning();
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        return strFpSanitizeNodeTag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState updateDeviceName$lambda$117(String str, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, str, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -5, 15, null);
    }

    public final void fpAssignHevcFlipEnabled(boolean z) {
        CinemaPrefs cinemaPrefs = prefs;
        if (cinemaPrefs != null) {
            cinemaPrefs.fpAssignHevcFlipEnabled(z);
        }
        fpOpRestartAdvertisingIfRunning();
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
    }

    public final void fpAssignBgReceiverEnabled(boolean z) {
        CinemaPrefs cinemaPrefs;
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null || (cinemaPrefs = prefs) == null) {
            return;
        }
        cinemaPrefs.fpAssignBgReceiverEnabled(z);
        if (z) {
            fpLaunchReceiver();
            PluginRuntimeHost.startPluginForegroundService$default(pluginRuntimeHost, AirPlayCinemaExtensionPlugin.EXTENSION_ID, ACTION_KEEP_ALIVE, (Bundle) null, 4, (Object) null);
        } else {
            pluginRuntimeHost.stopPluginService(AirPlayCinemaExtensionPlugin.EXTENSION_ID);
            if (stageAttachedCount.get() <= 0) {
                fpHaltReceiver();
            }
        }
        pluginRuntimeHost.notifySettingsChanged();
    }

    private final void fpReconcileSpatialModAvailability() {
        final boolean zFpVerifySpatialUpmixModInstalled = CinemaAudioPipeline.INSTANCE.fpVerifySpatialUpmixModInstalled();
        CinemaPrefs cinemaPrefs = prefs;
        final boolean z = false;
        if ((cinemaPrefs != null ? cinemaPrefs.fpFetchSpatialEnabled() : false) && zFpVerifySpatialUpmixModInstalled) {
            z = true;
        }
        if (uiState.fpFetchSpatialModInstalled() == zFpVerifySpatialUpmixModInstalled && uiState.fpFetchSpatialEnabled() == z) {
            return;
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda84
            public final Object invoke(Object obj) {
                return CinemaSessionController.syncSurroundPluginAvailability$lambda$118(z, zFpVerifySpatialUpmixModInstalled, (CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState syncSurroundPluginAvailability$lambda$118(boolean z, boolean z2, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, z, z2, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -3145729, 15, null);
    }

    public final void fpAssignSpatialEnabled(final boolean z) {
        final String url;
        CinemaPrefs cinemaPrefs = prefs;
        if (cinemaPrefs == null) {
            return;
        }
        final boolean zFpVerifySpatialUpmixModInstalled = CinemaAudioPipeline.INSTANCE.fpVerifySpatialUpmixModInstalled();
        final Unit unit = null;
        if (z && !zFpVerifySpatialUpmixModInstalled) {
            cinemaPrefs.fpAssignSpatialEnabled(false);
            updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda113
                public final Object invoke(Object obj) {
                    return CinemaSessionController.setSurroundEnabled$lambda$119((CinemaUiState) obj);
                }
            });
            try {
                Result.Companion companion = Result.Companion;
                CinemaSessionController cinemaSessionController = this;
                PluginRuntimeHost pluginRuntimeHost = host;
                if (pluginRuntimeHost != null) {
                    pluginRuntimeHost.openExtensionStore(CinemaAudioPipeline.SURROUND_UPMIX_EXTENSION_ID);
                    unit = Unit.INSTANCE;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            PluginRuntimeHost pluginRuntimeHost2 = host;
            if (pluginRuntimeHost2 != null) {
                pluginRuntimeHost2.notifySettingsChanged();
                return;
            }
            return;
        }
        cinemaPrefs.fpAssignSpatialEnabled(z);
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda114
            public final Object invoke(Object obj) {
                return CinemaSessionController.setSurroundEnabled$lambda$121(z, zFpVerifySpatialUpmixModInstalled, (CinemaUiState) obj);
            }
        });
        final CinemaMode mode = uiState.getMode();
        unit = mode == CinemaMode.NETWORK_VIDEO ? currentNetworkChannel : null;
        if (unit == null || (url = unit.getUrl()) == null) {
            url = currentMediaUri;
        }
        if (mode.isUrlVideo() && !StringsKt.isBlank(url)) {
            fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda115
                public final Object invoke() {
                    return CinemaSessionController.setSurroundEnabled$lambda$123(url, mode, z, unit);
                }
            });
        }
        PluginRuntimeHost pluginRuntimeHost3 = host;
        if (pluginRuntimeHost3 != null) {
            pluginRuntimeHost3.notifySettingsChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState setSurroundEnabled$lambda$119(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, INSTANCE.fpFetchUseChinese() ? "需先安装「多声道音乐环绕混音」插件后方可开启 7.1.4 环绕" : "Install Multichannel Surround Upmix to enable 7.1.4 surround", null, null, -3145729, 13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState setSurroundEnabled$lambda$121(boolean z, boolean z2, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, z, z2, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -3145729, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setSurroundEnabled$lambda$123(String str, CinemaMode cinemaMode, boolean z, CinemaChannel cinemaChannel) {
        ExoPlayer exoPlayer2 = exoPlayer;
        long currentPosition = exoPlayer2 != null ? exoPlayer2.getCurrentPosition() : 0L;
        ExoPlayer exoPlayer3 = exoPlayer;
        boolean playWhenReady = exoPlayer3 != null ? exoPlayer3.getPlayWhenReady() : true;
        CinemaSessionController cinemaSessionController = INSTANCE;
        String title = uiState.getTitle();
        boolean z2 = !z;
        Map<String, String> headers = cinemaChannel != null ? cinemaChannel.getHeaders() : null;
        if (headers == null) {
            headers = MapsKt.emptyMap();
        }
        playUrlInExo$default(cinemaSessionController, str, title, cinemaMode, currentPosition, playWhenReady, z2, false, headers, true, 64, null);
        return Unit.INSTANCE;
    }

    public final void fpFlipSpatial() {
        if (!CinemaAudioPipeline.INSTANCE.fpVerifySpatialUpmixModInstalled()) {
            fpAssignSpatialEnabled(true);
        } else {
            CinemaPrefs cinemaPrefs = prefs;
            fpAssignSpatialEnabled(!(cinemaPrefs != null ? cinemaPrefs.fpFetchSpatialEnabled() : false));
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd  */
    public final List<CinemaDisplayChoice> fpCatalogDisplays(Context context) {
        Object obj;
        int displayId;
        StringBuilder sb;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            CinemaSessionController cinemaSessionController = this;
            Object systemService = context.getSystemService("display");
            obj = Result.constructor-impl(systemService instanceof DisplayManager ? (DisplayManager) systemService : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        DisplayManager displayManager = (DisplayManager) obj;
        if (displayManager == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ArrayIteratorKt.iterator(displayManager.getDisplays());
        while (it.hasNext()) {
            Display display = (Display) it.next();
            Display.Mode mode = display.getMode();
            int physicalWidth = mode != null ? mode.getPhysicalWidth() : 1920;
            int physicalHeight = mode != null ? mode.getPhysicalHeight() : 1080;
            if (display.getDisplayId() == 0) {
                StringBuilder sb2 = CinemaLanguageKt.fpTheaterChinese(context) ? new StringBuilder("主屏 (") : new StringBuilder("Main display (");
                sb2.append(physicalWidth);
                sb2.append("x");
                sb2.append(physicalHeight);
                sb2.append(")");
                string = sb2.toString();
            } else {
                String name = display.getName();
                if (name == null) {
                    if (CinemaLanguageKt.fpTheaterChinese(context)) {
                        displayId = display.getDisplayId();
                        sb = new StringBuilder("副屏 #");
                    } else {
                        displayId = display.getDisplayId();
                        sb = new StringBuilder("Display #");
                    }
                    sb.append(displayId);
                    name = sb.toString();
                } else {
                    if (StringsKt.isBlank(name)) {
                        name = null;
                    }
                    if (name == null) {
                        if (CinemaLanguageKt.fpTheaterChinese(context)) {
                            displayId = display.getDisplayId();
                            sb = new StringBuilder("副屏 #");
                        } else {
                            displayId = display.getDisplayId();
                            sb = new StringBuilder("Display #");
                        }
                        sb.append(displayId);
                        name = sb.toString();
                    }
                }
                string = name + " (" + physicalWidth + "x" + physicalHeight + ")";
            }
            arrayList.add(new CinemaDisplayChoice(display.getDisplayId(), string, physicalWidth, physicalHeight));
        }
        return arrayList;
    }

    public final int fpLocateEffectivePanelUid(Context context, int i) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        List<CinemaDisplayChoice> listFpCatalogDisplays = fpCatalogDisplays(context);
        if (i != -1) {
            if (i > 0) {
                List<CinemaDisplayChoice> list = listFpCatalogDisplays;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((CinemaDisplayChoice) it.next()).getDisplayId() == i) {
                            return i;
                        }
                    }
                }
            }
            return 0;
        }
        Iterator<T> it2 = listFpCatalogDisplays.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((CinemaDisplayChoice) next).getDisplayId() <= 0);
        CinemaDisplayChoice cinemaDisplayChoice = (CinemaDisplayChoice) next;
        if (cinemaDisplayChoice != null) {
            return cinemaDisplayChoice.getDisplayId();
        }
        return 0;
    }

    public final Integer fpLocatePreferredSubPanelFromCatalog(List<CinemaDisplayChoice> list, int i) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "displays");
        if (i > 0) {
            List<CinemaDisplayChoice> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((CinemaDisplayChoice) it.next()).getDisplayId() == i) {
                        return Integer.valueOf(i);
                    }
                }
            }
        }
        Iterator<T> it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((CinemaDisplayChoice) next).getDisplayId() <= 0);
        CinemaDisplayChoice cinemaDisplayChoice = (CinemaDisplayChoice) next;
        if (cinemaDisplayChoice != null) {
            return Integer.valueOf(cinemaDisplayChoice.getDisplayId());
        }
        return null;
    }

    public final Integer fpLocatePreferredSubPanelUid(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<CinemaDisplayChoice> listFpCatalogDisplays = fpCatalogDisplays(context);
        CinemaPrefs cinemaPrefs = prefs;
        return fpLocatePreferredSubPanelFromCatalog(listFpCatalogDisplays, cinemaPrefs != null ? cinemaPrefs.fpFetchDestPanelUid() : -1);
    }

    public static /* synthetic */ boolean selectPlaybackDisplay$default(CinemaSessionController cinemaSessionController, int i, Activity activity, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            activity = null;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return cinemaSessionController.fpSelectPlaybackPanel(i, activity, z);
    }

    public final boolean fpSelectPlaybackPanel(int i, Activity activity, boolean z) {
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null) {
            return false;
        }
        if (i != 0) {
            List<CinemaDisplayChoice> listFpCatalogDisplays = fpCatalogDisplays(pluginRuntimeHost.getApplicationContext());
            if (!(listFpCatalogDisplays instanceof Collection) || !listFpCatalogDisplays.isEmpty()) {
                Iterator<T> it = listFpCatalogDisplays.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((CinemaDisplayChoice) it.next()).getDisplayId() != i);
            }
            updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda76
                public final Object invoke(Object obj) {
                    return CinemaSessionController.selectPlaybackDisplay$lambda$131((CinemaUiState) obj);
                }
            });
            return false;
        }
        mirrorWindow.cancel();
        sessionDisplayOverride = Integer.valueOf(i);
        if (i == 0) {
            if (!z && !fpHoldsLiveStage(mainStageActivity)) {
                return fpEnterControlStage(activity);
            }
            dismissSecondaryPresentation$default(this, false, 1, null);
            WeakReference<Activity> weakReference = secondaryStageActivity;
            Activity activity2 = weakReference != null ? weakReference.get() : null;
            secondaryStageActivity = null;
            if (activity2 != null) {
                activity2.finish();
            }
            updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda77
                public final Object invoke(Object obj) {
                    return CinemaSessionController.selectPlaybackDisplay$lambda$132((CinemaUiState) obj);
                }
            });
            return true;
        }
        if (fpVerifySubPresentationLive() && activePresentationDisplayId == i) {
            return true;
        }
        if (z || fpHoldsLiveStage(mainStageActivity)) {
            fpAbortQueuedSubDegrade();
            if (fpPresentSubPresentationOnMain(i, activity)) {
                return true;
            }
        }
        return fpEnterStage(Integer.valueOf(i), activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState selectPlaybackDisplay$lambda$131(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, INSTANCE.fpFetchUseChinese() ? "该屏幕已断开，请重新选择" : "Display disconnected. Select another display.", null, -1, 11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState selectPlaybackDisplay$lambda$132(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, "", null, -8388609, 11, null);
    }

    public static /* synthetic */ boolean switchDisplayTarget$default(CinemaSessionController cinemaSessionController, Activity activity, int i, Object obj) {
        if ((i & 1) != 0) {
            activity = null;
        }
        return cinemaSessionController.fpSwitchPanelDest(activity);
    }

    public final boolean fpSwitchPanelDest(Activity activity) {
        PluginRuntimeHost pluginRuntimeHost = host;
        int iIntValue = 0;
        if (pluginRuntimeHost == null) {
            return false;
        }
        if (uiState.fpFetchLivePanelUid() == 0) {
            Integer numFpLocatePreferredSubPanelUid = fpLocatePreferredSubPanelUid(pluginRuntimeHost.getApplicationContext());
            if (numFpLocatePreferredSubPanelUid == null) {
                return false;
            }
            iIntValue = numFpLocatePreferredSubPanelUid.intValue();
        }
        return selectPlaybackDisplay$default(this, iIntValue, activity, false, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean playNetworkChannel$default(CinemaSessionController cinemaSessionController, CinemaChannel cinemaChannel, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return cinemaSessionController.playNetworkChannel(cinemaChannel, list);
    }

    public final boolean playNetworkChannel(final CinemaChannel channel, final List<CinemaChannel> alternatives) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(alternatives, "alternatives");
        if (host == null || CinemaPlaylistReader.httpUrl$default(CinemaPlaylistReader.INSTANCE, channel.getUrl(), null, 2, null) == null) {
            return false;
        }
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda108
            public final Object invoke() {
                return CinemaSessionController.playNetworkChannel$lambda$136(alternatives, channel);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit playNetworkChannel$lambda$136(List list, final CinemaChannel cinemaChannel) {
        Object obj;
        CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
        if (cinemaVideoWorker != null) {
            cinemaVideoWorker.stopSession();
        }
        CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
        if (cinemaAudioPipeline != null) {
            cinemaAudioPipeline.release();
        }
        CinemaSessionController cinemaSessionController = INSTANCE;
        activeMirrorSessionId = 0L;
        currentMediaUri = "";
        ArrayDeque<CinemaChannel> arrayDeque = pendingNetworkChannels;
        arrayDeque.clear();
        arrayDeque.addAll(CollectionsKt.take(list, 4));
        currentNetworkChannel = cinemaChannel;
        currentVolumePercent = 100;
        currentMuted = false;
        cinemaSessionController.fpGuardStageVisibleForIncomingMirror();
        try {
            Result.Companion companion = Result.Companion;
            playUrlInExo$default(cinemaSessionController, cinemaChannel.getUrl(), cinemaChannel.getTitle(), CinemaMode.NETWORK_VIDEO, 0L, true, false, false, cinemaChannel.getHeaders(), false, 352, null);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            PluginRuntimeHost pluginRuntimeHost = host;
            if (pluginRuntimeHost != null) {
                pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", "Network player initialization failed: " + th2.getClass().getSimpleName());
            }
            CinemaSessionController cinemaSessionController2 = INSTANCE;
            cinemaSessionController2.fpDropExoPlayer();
            cinemaSessionController2.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda119
                public final Object invoke(Object obj2) {
                    return CinemaSessionController.playNetworkChannel$lambda$136$lambda$135$lambda$134(cinemaChannel, (CinemaUiState) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState playNetworkChannel$lambda$136$lambda$135$lambda$134(CinemaChannel cinemaChannel, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, CinemaMode.NETWORK_VIDEO, null, cinemaChannel.getTitle(), cinemaChannel.getGroup(), null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, INSTANCE.fpFetchUseChinese() ? "播放器初始化失败，请重试或返回频道列表" : "Could not start the player. Try again or return to Channels.", null, null, -229403, 5, null);
    }

    public final void fpPatchNetAlternatives(final CinemaChannel cinemaChannel, final List<CinemaChannel> list) {
        Intrinsics.checkNotNullParameter(cinemaChannel, "active");
        Intrinsics.checkNotNullParameter(list, "alternatives");
        fpOpRunOnMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda22
            public final Object invoke() {
                return CinemaSessionController.updateNetworkAlternatives$lambda$137(cinemaChannel, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateNetworkAlternatives$lambda$137(CinemaChannel cinemaChannel, List list) {
        CinemaChannel cinemaChannelFpLiveNetCh = INSTANCE.fpLiveNetCh();
        if (!Intrinsics.areEqual(cinemaChannelFpLiveNetCh != null ? cinemaChannelFpLiveNetCh.fpFetchBookmarkTok() : null, cinemaChannel.fpFetchBookmarkTok())) {
            return Unit.INSTANCE;
        }
        ArrayDeque<CinemaChannel> arrayDeque = pendingNetworkChannels;
        arrayDeque.clear();
        arrayDeque.addAll(CollectionsKt.take(list, 4));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fpAttemptUpcomingNetCh(ExoPlayer exoPlayer2) {
        final CinemaChannel cinemaChannel;
        CinemaSessionController cinemaSessionController;
        Object obj;
        if (exoPlayer != exoPlayer2 || !exoPlayer2.getPlayWhenReady()) {
            return false;
        }
        while (true) {
            Collection collection = pendingNetworkChannels;
            if (!collection.isEmpty()) {
                CinemaChannel cinemaChannel2 = (CinemaChannel) collection.removeFirst();
                CinemaChannelCheck cinemaChannelCheck = CinemaChannelHealth.INSTANCE.get(cinemaChannel2);
                if (cinemaChannelCheck == null || cinemaChannelCheck.fpFetchReachable()) {
                    currentNetworkChannel = cinemaChannel2;
                    try {
                        Result.Companion companion = Result.Companion;
                        CinemaSessionController cinemaSessionController2 = this;
                        String url = cinemaChannel2.getUrl();
                        String title = cinemaChannel2.getTitle();
                        CinemaMode cinemaMode = CinemaMode.NETWORK_VIDEO;
                        Map<String, String> headers = cinemaChannel2.getHeaders();
                        cinemaChannel = cinemaChannel2;
                        cinemaSessionController = this;
                        try {
                            playUrlInExo$default(cinemaSessionController, url, title, cinemaMode, 0L, true, false, false, headers, false, 352, null);
                            if (exoPlayer != null) {
                                obj = Result.constructor-impl(Unit.INSTANCE);
                            } else {
                                throw new IllegalStateException("Check failed.");
                            }
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cinemaChannel = cinemaChannel2;
                        cinemaSessionController = this;
                    }
                    if (Result.exceptionOrNull-impl(obj) != null) {
                        CinemaChannelHealth.INSTANCE.put(cinemaChannel, new CinemaChannelCheck(false, "播放器初始化失败", 0L, 4, null));
                        INSTANCE.fpDropExoPlayer();
                    }
                    if (Result.isSuccess-impl(obj)) {
                        cinemaSessionController.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda31
                            public final Object invoke(Object obj2) {
                                return CinemaSessionController.tryNextNetworkChannel$lambda$140(cinemaChannel, (CinemaUiState) obj2);
                            }
                        });
                        return true;
                    }
                }
            } else {
                if (exoPlayer == exoPlayer2) {
                    return false;
                }
                updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda32
                    public final Object invoke(Object obj2) {
                        return CinemaSessionController.tryNextNetworkChannel$lambda$141((CinemaUiState) obj2);
                    }
                });
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState tryNextNetworkChannel$lambda$140(CinemaChannel cinemaChannel, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, (INSTANCE.fpFetchUseChinese() ? "当前源不可播，正在尝试 " : "Stream unavailable. Trying ") + cinemaChannel.getTitle(), null, null, -1, 13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState tryNextNetworkChannel$lambda$141(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, INSTANCE.fpFetchUseChinese() ? "备用线路无法播放，请选择其他频道" : "No alternate streams available. Choose another channel.", null, null, -32769, 13, null);
    }

    public final void fpHaltEveryPlayback() {
        activeMirrorSessionId = 0L;
        mirrorAudioSuspendedForBackground = false;
        requestedPlaybackSpeed = 1.0f;
        remoteSpeedControlled = false;
        CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
        if (cinemaVideoWorker != null) {
            cinemaVideoWorker.stopSession();
        }
        CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
        if (cinemaAudioPipeline != null) {
            cinemaAudioPipeline.release();
        }
        fpDropExoPlayer();
        currentMediaUri = "";
        currentNetworkChannel = null;
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda28
            public final Object invoke() {
                return CinemaSessionController.stopAllPlayback$lambda$142();
            }
        });
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda29
            public final Object invoke(Object obj) {
                return CinemaSessionController.stopAllPlayback$lambda$143((CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stopAllPlayback$lambda$142() {
        pendingNetworkChannels.clear();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState stopAllPlayback$lambda$143(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, CinemaMode.IDLE, null, "", "", null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 1.0f, false, false, false, "待机", 0, 0, null, null, false, null, false, null, null, null, "", null, null, -5230619, 5, null);
    }

    public final void fpOpOnStageResumed(int i) {
        if (i == 0 || uiState.fpFetchLivePanelUid() == i) {
            mirrorAudioSuspendedForBackground = false;
        }
    }

    public final boolean isMirrorAudioSuspendedForBackground$ext_airplay_cinema() {
        return mirrorAudioSuspendedForBackground;
    }

    public final void fpOnMainPanelBackgrounded() {
        if (fpVerifySubPresentationLive() || fpHoldsLiveStage(secondaryStageActivity) || pendingSecondaryActivityDisplayId > 0) {
            return;
        }
        mirrorAudioSuspendedForBackground = true;
        CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
        if (cinemaAudioPipeline != null) {
            cinemaAudioPipeline.release();
        }
        CinemaExoFocusController cinemaExoFocusController = exoFocus;
        if (cinemaExoFocusController != null) {
            cinemaExoFocusController.fpOpOnPlaybackStoppedOrPaused(true);
        }
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda46
            public final Object invoke() {
                return CinemaSessionController.onMainDisplayBackgrounded$lambda$144();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMainDisplayBackgrounded$lambda$144() {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 == null) {
            return Unit.INSTANCE;
        }
        exoPlayer2.pause();
        return Unit.INSTANCE;
    }

    public final void fpFlipStreamHold() {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda5
            public final Object invoke() {
                return CinemaSessionController.togglePlayPause$lambda$145();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit togglePlayPause$lambda$145() {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 == null) {
            return Unit.INSTANCE;
        }
        if (exoPlayer2.getPlayWhenReady() && exoPlayer2.getPlaybackState() != 1 && exoPlayer2.getPlaybackState() != 4) {
            exoPlayer2.pause();
            CinemaExoFocusController cinemaExoFocusController = exoFocus;
            if (cinemaExoFocusController != null) {
                cinemaExoFocusController.fpOpOnPlaybackStoppedOrPaused(false);
            }
        } else {
            CinemaExoFocusController cinemaExoFocusController2 = exoFocus;
            if (cinemaExoFocusController2 != null ? cinemaExoFocusController2.fpOpOnPlaybackRequested(true) : true) {
                INSTANCE.fpCommitExoGain();
                if (exoPlayer2.getPlaybackState() == 1) {
                    exoPlayer2.prepare();
                }
                if (exoPlayer2.getPlaybackState() == 4) {
                    exoPlayer2.seekToDefaultPosition();
                }
                exoPlayer2.play();
            }
        }
        return Unit.INSTANCE;
    }

    public final void fpJumpByDeltaMs(final long j) {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda30
            public final Object invoke() {
                return CinemaSessionController.seekByDeltaMs$lambda$146(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit seekByDeltaMs$lambda$146(long j) {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 == null) {
            return Unit.INSTANCE;
        }
        exoPlayer2.seekTo(RangesKt.coerceAtLeast(exoPlayer2.getCurrentPosition() + j, 0L));
        return Unit.INSTANCE;
    }

    public final void fpJumpToMs(final long j) {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda92
            public final Object invoke() {
                return CinemaSessionController.seekToMs$lambda$147(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit seekToMs$lambda$147(long j) {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.seekTo(RangesKt.coerceAtLeast(j, 0L));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean setPlaybackSpeed$default(CinemaSessionController cinemaSessionController, float f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return cinemaSessionController.setPlaybackSpeed(f, z);
    }

    public final boolean setPlaybackSpeed(float speed, boolean fromRemote) {
        final float fSanitize = CinemaPlaybackSpeed.INSTANCE.sanitize(speed);
        boolean z = false;
        if (!uiState.fpFetchCanAdjustPlaybackVel()) {
            if (!CinemaPlaybackSpeed.INSTANCE.isDefault(fSanitize)) {
                return false;
            }
            requestedPlaybackSpeed = 1.0f;
            remoteSpeedControlled = false;
            fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda99
                public final Object invoke() {
                    return CinemaSessionController.setPlaybackSpeed$lambda$148();
                }
            });
            updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda100
                public final Object invoke(Object obj) {
                    return CinemaSessionController.setPlaybackSpeed$lambda$149((CinemaUiState) obj);
                }
            });
            return true;
        }
        requestedPlaybackSpeed = fSanitize;
        if (fromRemote && !CinemaPlaybackSpeed.INSTANCE.isDefault(fSanitize)) {
            z = true;
        }
        remoteSpeedControlled = z;
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda101
            public final Object invoke() {
                return CinemaSessionController.setPlaybackSpeed$lambda$150(fSanitize);
            }
        });
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda102
            public final Object invoke(Object obj) {
                return CinemaSessionController.setPlaybackSpeed$lambda$151(fSanitize, (CinemaUiState) obj);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setPlaybackSpeed$lambda$148() {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.setPlaybackParameters(PlaybackParameters.DEFAULT);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState setPlaybackSpeed$lambda$149(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 1.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -262145, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setPlaybackSpeed$lambda$150(float f) {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.setPlaybackParameters(new PlaybackParameters(f, 1.0f));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState setPlaybackSpeed$lambda$151(float f, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -262145, 15, null);
    }

    public final float fpCyclePlaybackVel() {
        if (!uiState.fpFetchCanAdjustPlaybackVel()) {
            return uiState.getPlaybackSpeed();
        }
        float fFpUpcomingInCycle = CinemaPlaybackSpeed.INSTANCE.fpUpcomingInCycle(uiState.getPlaybackSpeed());
        setPlaybackSpeed(fFpUpcomingInCycle, false);
        return fFpUpcomingInCycle;
    }

    public final void fpRewindPlaybackVel() {
        setPlaybackSpeed(1.0f, false);
    }

    private final void fpGuardStageVisibleForIncomingMirror() {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda45
            public final Object invoke() {
                return CinemaSessionController.ensureStageVisibleForIncomingCast$lambda$153();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureStageVisibleForIncomingCast$lambda$153() {
        CinemaPrefs cinemaPrefs;
        Object obj;
        PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost != null && (cinemaPrefs = prefs) != null) {
            CinemaSessionController cinemaSessionController = INSTANCE;
            if (cinemaSessionController.fpHoldsLiveStage(mainStageActivity) && sessionDisplayOverride == null && !cinemaSessionController.fpVerifySubPresentationLive() && !cinemaSessionController.fpHoldsLiveStage(secondaryStageActivity)) {
                int iFpLocateEffectivePanelUid = cinemaSessionController.fpLocateEffectivePanelUid(pluginRuntimeHost.getApplicationContext(), cinemaPrefs.fpFetchDestPanelUid());
                if (iFpLocateEffectivePanelUid > 0) {
                    WeakReference<Activity> weakReference = mainStageActivity;
                    selectPlaybackDisplay$default(cinemaSessionController, iFpLocateEffectivePanelUid, weakReference != null ? weakReference.get() : null, false, 4, null);
                    sessionDisplayOverride = null;
                }
                return Unit.INSTANCE;
            }
            if (stageAttachedCount.get() <= 0) {
                if (cinemaSessionController.fpLocateEffectivePanelUid(pluginRuntimeHost.getApplicationContext(), cinemaPrefs.fpFetchDestPanelUid()) <= 0) {
                    try {
                        Result.Companion companion = Result.Companion;
                        Function0<Boolean> function0 = floatingAutoExpandHandler;
                        obj = Result.constructor-impl(Boolean.valueOf(function0 != null ? ((Boolean) function0.invoke()).booleanValue() : false));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = false;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                }
                openStage$default(INSTANCE, null, null, 3, null);
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onHandshakeTrace$lambda$154(String str, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return cinemaUiState.getMode() == CinemaMode.MIRRORING ? cinemaUiState : CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, str, null, null, null, -1, 14, null);
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onHandshakeTrace(final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda23
            public final Object invoke(Object obj) {
                return CinemaSessionController.onHandshakeTrace$lambda$154(message, (CinemaUiState) obj);
            }
        });
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onMirrorConfigFor(long id, MirrorVideoConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (mirrorSessionLock) {
            if (id == activeMirrorSessionId) {
                CinemaSessionController cinemaSessionController = INSTANCE;
                if (uiState.getMode() == CinemaMode.MIRRORING) {
                    cinemaSessionController.onMirrorVideoConfig(config);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onMirrorFrameFor(long id, byte[] data, int len, long pts, boolean key) {
        Intrinsics.checkNotNullParameter(data, "data");
        synchronized (mirrorSessionLock) {
            if (id == activeMirrorSessionId) {
                CinemaSessionController cinemaSessionController = INSTANCE;
                if (uiState.getMode() == CinemaMode.MIRRORING) {
                    cinemaSessionController.onMirrorVideoFrame(data, len, pts, key);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onMirrorAudioFor(long id, byte[] data, int off, int len, int sr) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (id == activeMirrorSessionId) {
            fpEmitFlipSound(id, data, off, len, sr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c A[Catch: all -> 0x0050, TryCatch #0 {, blocks: (B:6:0x000e, B:8:0x0014, B:10:0x0018, B:11:0x001b, B:12:0x001d, B:14:0x002c, B:15:0x002f), top: B:21:0x000e }] */
    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onMirrorStarted(final String clientIp, long sessionId) {
        CinemaVideoWorker cinemaVideoWorker;
        CinemaAudioPipeline cinemaAudioPipeline;
        Intrinsics.checkNotNullParameter(clientIp, "clientIp");
        synchronized (mirrorSessionLock) {
            if (sessionId != 0) {
                if (activeMirrorSessionId != sessionId && (cinemaVideoWorker = mirrorDecoder) != null) {
                    cinemaVideoWorker.stopSession();
                }
                activeMirrorSessionId = sessionId;
                CinemaSessionController cinemaSessionController = INSTANCE;
                mirrorAudioSuspendedForBackground = false;
                requestedPlaybackSpeed = 1.0f;
                remoteSpeedControlled = false;
                cinemaAudioPipeline = mirrorAudio;
                if (cinemaAudioPipeline != null) {
                    cinemaAudioPipeline.release();
                }
                cinemaSessionController.fpDropExoPlayer();
                currentMediaUri = "";
                currentNetworkChannel = null;
                cinemaSessionController.fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda17
                    public final Object invoke() {
                        return CinemaSessionController.onMirrorStarted$lambda$159$lambda$157();
                    }
                });
                cinemaSessionController.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda18
                    public final Object invoke(Object obj) {
                        return CinemaSessionController.onMirrorStarted$lambda$159$lambda$158(clientIp, (CinemaUiState) obj);
                    }
                });
                cinemaSessionController.fpPresentIncomingFlip(sessionId);
                Unit unit = Unit.INSTANCE;
            } else {
                CinemaSessionController cinemaSessionController2 = INSTANCE;
                mirrorAudioSuspendedForBackground = false;
                requestedPlaybackSpeed = 1.0f;
                remoteSpeedControlled = false;
                cinemaAudioPipeline = mirrorAudio;
                if (cinemaAudioPipeline != null) {
                    cinemaAudioPipeline.release();
                }
                cinemaSessionController2.fpDropExoPlayer();
                currentMediaUri = "";
                currentNetworkChannel = null;
                cinemaSessionController2.fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda17
                    public final Object invoke() {
                        return CinemaSessionController.onMirrorStarted$lambda$159$lambda$157();
                    }
                });
                cinemaSessionController2.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda18
                    public final Object invoke(Object obj) {
                        return CinemaSessionController.onMirrorStarted$lambda$159$lambda$158(clientIp, (CinemaUiState) obj);
                    }
                });
                cinemaSessionController2.fpPresentIncomingFlip(sessionId);
                Unit unit2 = Unit.INSTANCE;
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMirrorStarted$lambda$159$lambda$157() {
        pendingNetworkChannels.clear();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onMirrorStarted$lambda$159$lambda$158(String str, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        CinemaMode cinemaMode = CinemaMode.MIRRORING;
        CinemaSessionController cinemaSessionController = INSTANCE;
        String str2 = cinemaSessionController.fpFetchUseChinese() ? "iPhone 屏幕镜像" : "iPhone Screen Mirroring";
        StringBuilder sb = cinemaSessionController.fpFetchUseChinese() ? new StringBuilder("无线连接 · ") : new StringBuilder("Wireless · ");
        sb.append(str);
        String string = sb.toString();
        StringBuilder sb2 = cinemaSessionController.fpFetchUseChinese() ? new StringBuilder("镜像已连接 (") : new StringBuilder("Mirroring connected (");
        sb2.append(str);
        sb2.append(")");
        return CinemaUiState.copy$default(cinemaUiState, false, cinemaMode, null, str2, string, null, null, 0L, 0, 0, 0, 0, 0, null, false, true, 0L, 0L, 1.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, sb2.toString(), null, null, null, -835611, 6, null);
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onMirrorVideoConfig(final MirrorVideoConfig config) {
        final String str;
        Intrinsics.checkNotNullParameter(config, "config");
        CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
        if (cinemaVideoWorker != null) {
            cinemaVideoWorker.onConfig(config);
        }
        if (config.getWidth() >= config.getHeight()) {
            str = fpFetchUseChinese() ? "横屏" : "Landscape";
        } else {
            str = fpFetchUseChinese() ? "竖屏" : "Portrait";
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda24
            public final Object invoke(Object obj) {
                return CinemaSessionController.onMirrorVideoConfig$lambda$160(config, str, (CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onMirrorVideoConfig$lambda$160(MirrorVideoConfig mirrorVideoConfig, String str, CinemaUiState cinemaUiState) {
        String str2;
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        int width = mirrorVideoConfig.getWidth();
        int height = mirrorVideoConfig.getHeight();
        if (mirrorVideoConfig.fpFetchSuspended()) {
            str2 = INSTANCE.fpFetchUseChinese() ? "iPhone 已锁屏暂停" : "Paused while iPhone is locked";
        } else {
            str2 = mirrorVideoConfig.getWidth() + "×" + mirrorVideoConfig.getHeight() + " · " + str + " · " + (mirrorVideoConfig.fpVerifyH265() ? "HEVC" : "H.264");
        }
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, str2, null, null, 0L, 0, 0, width, height, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -3089, 15, null);
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onMirrorVideoFrame(byte[] annexB, int length, long ptsUs, boolean isKeyFrame) {
        Intrinsics.checkNotNullParameter(annexB, "annexB");
        CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
        if (cinemaVideoWorker != null) {
            cinemaVideoWorker.onFrame(annexB, length, ptsUs, isKeyFrame);
        }
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onMirrorAudioPcm(byte[] pcm16, int offset, int length, int sampleRate) {
        Intrinsics.checkNotNullParameter(pcm16, "pcm16");
        fpEmitFlipSound(activeMirrorSessionId, pcm16, offset, length, sampleRate);
    }

    private final void fpEmitFlipSound(final long j, byte[] bArr, int i, int i2, int i3) {
        CinemaAudioPipeline cinemaAudioPipeline;
        if (mirrorAudioSuspendedForBackground || uiState.getMode() != CinemaMode.MIRRORING || (cinemaAudioPipeline = mirrorAudio) == null) {
            return;
        }
        cinemaAudioPipeline.fpEmitStereoPcm16(bArr, i, i2, i3, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda106
            public final Object invoke() {
                return Boolean.valueOf(CinemaSessionController.writeMirrorAudio$lambda$161(j));
            }
        });
        if (j != activeMirrorSessionId) {
            return;
        }
        final String activeChannelLabel = cinemaAudioPipeline.getActiveChannelLabel();
        if (Intrinsics.areEqual(activeChannelLabel, uiState.fpFetchChCaption())) {
            return;
        }
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda107
            public final Object invoke(Object obj) {
                return CinemaSessionController.writeMirrorAudio$lambda$162(activeChannelLabel, (CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean writeMirrorAudio$lambda$161(long j) {
        return j == activeMirrorSessionId && !mirrorAudioSuspendedForBackground && uiState.getMode() == CinemaMode.MIRRORING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState writeMirrorAudio$lambda$162(String str, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, str, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -4194305, 15, null);
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onMirrorStopped(long sessionId) {
        synchronized (mirrorSessionLock) {
            if (sessionId != 0) {
                if (sessionId != activeMirrorSessionId) {
                    PluginRuntimeHost pluginRuntimeHost = host;
                    if (pluginRuntimeHost != null) {
                        pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", "Ignoring stale onMirrorStopped(sessionId=" + sessionId + ", active=" + activeMirrorSessionId + ")");
                    }
                    return;
                }
            }
            CinemaSessionController cinemaSessionController = INSTANCE;
            activeMirrorSessionId = 0L;
            CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
            if (cinemaVideoWorker != null) {
                cinemaVideoWorker.stopSession();
            }
            CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
            if (cinemaAudioPipeline != null) {
                cinemaAudioPipeline.release();
            }
            if (uiState.getMode() == CinemaMode.MIRRORING) {
                cinemaSessionController.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return CinemaSessionController.onMirrorStopped$lambda$164$lambda$163((CinemaUiState) obj);
                    }
                });
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onMirrorStopped$lambda$164$lambda$163(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, CinemaMode.IDLE, null, "", "", null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, "待机", 0, 0, null, null, false, null, false, null, null, "", null, null, null, -4247579, 14, null);
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onAirPlayVideoPlay(final String url, double startPositionRatio) {
        Intrinsics.checkNotNullParameter(url, "url");
        CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
        if (cinemaVideoWorker != null) {
            cinemaVideoWorker.stopSession();
        }
        CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
        if (cinemaAudioPipeline != null) {
            cinemaAudioPipeline.release();
        }
        currentMediaUri = url;
        pendingStartPositionRatio = RangesKt.coerceIn(startPositionRatio, 0.0d, 0.99d);
        fpGuardStageVisibleForIncomingMirror();
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda112
            public final Object invoke() {
                return CinemaSessionController.onAirPlayVideoPlay$lambda$165(url);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAirPlayVideoPlay$lambda$165(String str) {
        CinemaSessionController cinemaSessionController = INSTANCE;
        playUrlInExo$default(cinemaSessionController, str, cinemaSessionController.fpFetchUseChinese() ? "AirPlay 在线视频" : "AirPlay video", CinemaMode.AIRPLAY_VIDEO, 0L, true, false, false, null, false, 480, null);
        return Unit.INSTANCE;
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onAirPlayVideoScrub(double positionSec) {
        fpJumpToMs((long) (positionSec * 1000.0d));
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onAirPlayVideoRate(final double rate) {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda83
            public final Object invoke() {
                return CinemaSessionController.onAirPlayVideoRate$lambda$168(rate);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAirPlayVideoRate$lambda$168(double d) {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 == null) {
            return Unit.INSTANCE;
        }
        if (d <= 0.01d) {
            exoPlayer2.pause();
            CinemaExoFocusController cinemaExoFocusController = exoFocus;
            if (cinemaExoFocusController != null) {
                cinemaExoFocusController.fpOpOnPlaybackStoppedOrPaused(false);
            }
        } else {
            final float fSanitize = CinemaPlaybackSpeed.INSTANCE.sanitize((float) d);
            if (!exoPlayer2.isCurrentMediaItemLive()) {
                if (!CinemaPlaybackSpeed.INSTANCE.isDefault(fSanitize)) {
                    CinemaSessionController cinemaSessionController = INSTANCE;
                    requestedPlaybackSpeed = fSanitize;
                    remoteSpeedControlled = true;
                    cinemaSessionController.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda25
                        public final Object invoke(Object obj) {
                            return CinemaSessionController.onAirPlayVideoRate$lambda$168$lambda$166(fSanitize, (CinemaUiState) obj);
                        }
                    });
                } else if (remoteSpeedControlled) {
                    CinemaSessionController cinemaSessionController2 = INSTANCE;
                    requestedPlaybackSpeed = 1.0f;
                    remoteSpeedControlled = false;
                    cinemaSessionController2.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda26
                        public final Object invoke(Object obj) {
                            return CinemaSessionController.onAirPlayVideoRate$lambda$168$lambda$167((CinemaUiState) obj);
                        }
                    });
                }
            }
            CinemaExoFocusController cinemaExoFocusController2 = exoFocus;
            if (cinemaExoFocusController2 != null ? cinemaExoFocusController2.fpOpOnPlaybackRequested(false) : true) {
                INSTANCE.fpCommitExoGain();
                if (exoPlayer2.getPlaybackState() == 1) {
                    exoPlayer2.prepare();
                }
                if (exoPlayer2.getPlaybackState() == 4) {
                    exoPlayer2.seekToDefaultPosition();
                }
                exoPlayer2.setPlaybackParameters(new PlaybackParameters(requestedPlaybackSpeed, 1.0f));
                exoPlayer2.play();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onAirPlayVideoRate$lambda$168$lambda$166(float f, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -262145, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onAirPlayVideoRate$lambda$168$lambda$167(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 1.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -262145, 15, null);
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onAirPlayVideoStop() {
        if (uiState.getMode() != CinemaMode.MIRRORING) {
            fpHaltEveryPlayback();
        }
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public Triple<Double, Double, Double> queryAirPlayPlaybackState() {
        CinemaUiState cinemaUiState = uiState;
        return new Triple<>(Double.valueOf(cinemaUiState.getDurationMs() / 1000.0d), Double.valueOf(cinemaUiState.getPositionMs() / 1000.0d), Double.valueOf(cinemaUiState.isPlaying() ? cinemaUiState.getPlaybackSpeed() : 0.0d));
    }

    @Override // com.zcplay.ext.cinema.AirPlayServerListener
    public void onAirPlayPhoto(final byte[] imageBytes) {
        Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
        if (cinemaVideoWorker != null) {
            cinemaVideoWorker.stopSession();
        }
        CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
        if (cinemaAudioPipeline != null) {
            cinemaAudioPipeline.release();
        }
        requestedPlaybackSpeed = 1.0f;
        remoteSpeedControlled = false;
        fpDropExoPlayer();
        currentMediaUri = "";
        currentNetworkChannel = null;
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda109
            public final Object invoke() {
                return CinemaSessionController.onAirPlayPhoto$lambda$169();
            }
        });
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda110
            public final Object invoke(Object obj) {
                return CinemaSessionController.onAirPlayPhoto$lambda$170(imageBytes, (CinemaUiState) obj);
            }
        });
        fpGuardStageVisibleForIncomingMirror();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAirPlayPhoto$lambda$169() {
        pendingNetworkChannels.clear();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onAirPlayPhoto$lambda$170(byte[] bArr, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, CinemaMode.PHOTO, null, INSTANCE.fpFetchUseChinese() ? "AirPlay 相册投屏" : "AirPlay photos", (bArr.length / 1024) + " KB", null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 1.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, bArr, -819227, 7, null);
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onDlnaSetUri(final String uri, final String title, final boolean autoPlay) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(title, "title");
        CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
        if (cinemaVideoWorker != null) {
            cinemaVideoWorker.stopSession();
        }
        CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
        if (cinemaAudioPipeline != null) {
            cinemaAudioPipeline.release();
        }
        currentMediaUri = uri;
        pendingStartPositionRatio = 0.0d;
        fpGuardStageVisibleForIncomingMirror();
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda78
            public final Object invoke() {
                return CinemaSessionController.onDlnaSetUri$lambda$171(uri, title, autoPlay);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDlnaSetUri$lambda$171(String str, String str2, boolean z) {
        playUrlInExo$default(INSTANCE, str, str2, CinemaMode.DLNA_VIDEO, 0L, z, false, false, null, false, 480, null);
        return Unit.INSTANCE;
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onDlnaPlay() {
        onDlnaPlayWithSpeed(null);
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onDlnaPlayWithSpeed(final Float speed) {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda37
            public final Object invoke() {
                return CinemaSessionController.onDlnaPlayWithSpeed$lambda$175(speed);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDlnaPlayWithSpeed$lambda$175(Float f) {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 != null) {
            if (f != null && !exoPlayer2.isCurrentMediaItemLive()) {
                final float fSanitize = CinemaPlaybackSpeed.INSTANCE.sanitize(f.floatValue());
                if (!CinemaPlaybackSpeed.INSTANCE.isDefault(fSanitize)) {
                    CinemaSessionController cinemaSessionController = INSTANCE;
                    requestedPlaybackSpeed = fSanitize;
                    remoteSpeedControlled = true;
                    cinemaSessionController.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda104
                        public final Object invoke(Object obj) {
                            return CinemaSessionController.onDlnaPlayWithSpeed$lambda$175$lambda$172(fSanitize, (CinemaUiState) obj);
                        }
                    });
                } else if (remoteSpeedControlled) {
                    CinemaSessionController cinemaSessionController2 = INSTANCE;
                    requestedPlaybackSpeed = 1.0f;
                    remoteSpeedControlled = false;
                    cinemaSessionController2.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda105
                        public final Object invoke(Object obj) {
                            return CinemaSessionController.onDlnaPlayWithSpeed$lambda$175$lambda$173((CinemaUiState) obj);
                        }
                    });
                }
            }
            CinemaExoFocusController cinemaExoFocusController = exoFocus;
            if (cinemaExoFocusController != null ? cinemaExoFocusController.fpOpOnPlaybackRequested(false) : true) {
                INSTANCE.fpCommitExoGain();
                if (exoPlayer2.getPlaybackState() == 1) {
                    exoPlayer2.prepare();
                }
                if (exoPlayer2.getPlaybackState() == 4) {
                    exoPlayer2.seekToDefaultPosition();
                }
                exoPlayer2.setPlaybackParameters(new PlaybackParameters(requestedPlaybackSpeed, 1.0f));
                exoPlayer2.play();
            }
        } else if (!StringsKt.isBlank(currentMediaUri)) {
            CinemaSessionController cinemaSessionController3 = INSTANCE;
            cinemaSessionController3.fpGuardStageVisibleForIncomingMirror();
            String str = currentMediaUri;
            String title = uiState.getTitle();
            if (StringsKt.isBlank(title)) {
                title = cinemaSessionController3.fpFetchUseChinese() ? "DLNA 投屏视频" : "DLNA video";
            }
            playUrlInExo$default(cinemaSessionController3, str, title, CinemaMode.DLNA_VIDEO, 0L, true, false, false, null, false, 480, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onDlnaPlayWithSpeed$lambda$175$lambda$172(float f, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -262145, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onDlnaPlayWithSpeed$lambda$175$lambda$173(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 1.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -262145, 15, null);
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onDlnaPause() {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda68
            public final Object invoke() {
                return CinemaSessionController.onDlnaPause$lambda$176();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDlnaPause$lambda$176() {
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.pause();
        }
        CinemaExoFocusController cinemaExoFocusController = exoFocus;
        if (cinemaExoFocusController != null) {
            cinemaExoFocusController.fpOpOnPlaybackStoppedOrPaused(false);
        }
        return Unit.INSTANCE;
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onDlnaStop() {
        fpHaltEveryPlayback();
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onDlnaSeek(long positionMs) {
        fpJumpToMs(positionMs);
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onDlnaSetVolume(int percent) {
        currentVolumePercent = RangesKt.coerceIn(percent, 0, 100);
        fpCommitExoGain();
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onDlnaSetMute(boolean muted) {
        currentMuted = muted;
        fpCommitExoGain();
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onWebCastImage(final byte[] imageBytes, final String title) {
        Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        Intrinsics.checkNotNullParameter(title, "title");
        CinemaVideoWorker cinemaVideoWorker = mirrorDecoder;
        if (cinemaVideoWorker != null) {
            cinemaVideoWorker.stopSession();
        }
        CinemaAudioPipeline cinemaAudioPipeline = mirrorAudio;
        if (cinemaAudioPipeline != null) {
            cinemaAudioPipeline.release();
        }
        requestedPlaybackSpeed = 1.0f;
        remoteSpeedControlled = false;
        fpDropExoPlayer();
        currentMediaUri = "";
        currentNetworkChannel = null;
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda42
            public final Object invoke() {
                return CinemaSessionController.onWebCastImage$lambda$177();
            }
        });
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda43
            public final Object invoke(Object obj) {
                return CinemaSessionController.onWebCastImage$lambda$178(title, imageBytes, (CinemaUiState) obj);
            }
        });
        fpGuardStageVisibleForIncomingMirror();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onWebCastImage$lambda$177() {
        pendingNetworkChannels.clear();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onWebCastImage$lambda$178(String str, byte[] bArr, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, CinemaMode.PHOTO, null, str, INSTANCE.fpFetchUseChinese() ? "扫码照片直投" : "QR photo casting", null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 1.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, bArr, -819227, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onWebToggleSurround$lambda$179() {
        INSTANCE.fpFlipSpatial();
        return Unit.INSTANCE;
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onWebToggleSurround() {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda21
            public final Object invoke() {
                return CinemaSessionController.onWebToggleSurround$lambda$179();
            }
        });
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public boolean onWebSetSpeed(float speed) {
        return setPlaybackSpeed(speed, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onWebSwitchDisplay$lambda$180() {
        switchDisplayTarget$default(INSTANCE, null, 1, null);
        return Unit.INSTANCE;
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onWebSwitchDisplay() {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda40
            public final Object invoke() {
                return CinemaSessionController.onWebSwitchDisplay$lambda$180();
            }
        });
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public List<CinemaDisplayChoice> queryWebDisplays() {
        Context applicationContext;
        PluginRuntimeHost pluginRuntimeHost = host;
        List<CinemaDisplayChoice> listFpCatalogDisplays = (pluginRuntimeHost == null || (applicationContext = pluginRuntimeHost.getApplicationContext()) == null) ? null : fpCatalogDisplays(applicationContext);
        if (listFpCatalogDisplays == null) {
            listFpCatalogDisplays = CollectionsKt.emptyList();
        }
        return CollectionsKt.sortedWith(listFpCatalogDisplays, new Comparator() { // from class: com.zcplay.ext.cinema.CinemaSessionController$queryWebDisplays$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((CinemaDisplayChoice) t).getDisplayId()), Integer.valueOf(((CinemaDisplayChoice) t2).getDisplayId()));
            }
        });
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public int queryWebActiveDisplay() {
        return uiState.fpFetchLivePanelUid();
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public boolean onWebSelectDisplay(final int displayId) {
        List<CinemaDisplayChoice> listQueryWebDisplays = queryWebDisplays();
        if ((listQueryWebDisplays instanceof Collection) && listQueryWebDisplays.isEmpty()) {
            return false;
        }
        Iterator<T> it = listQueryWebDisplays.iterator();
        while (it.hasNext()) {
            if (((CinemaDisplayChoice) it.next()).getDisplayId() == displayId) {
                fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda93
                    public final Object invoke() {
                        return CinemaSessionController.onWebSelectDisplay$lambda$184(displayId);
                    }
                });
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onWebSelectDisplay$lambda$184(int i) {
        CinemaSessionController cinemaSessionController = INSTANCE;
        selectPlaybackDisplay$default(cinemaSessionController, i, null, floatingStageAttached && !cinemaSessionController.fpHoldsLiveStage(mainStageActivity), 2, null);
        return Unit.INSTANCE;
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public void onWebImportSource(String name, String address, List<CinemaChannel> channels) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(channels, "channels");
        PluginRuntimeHost pluginRuntimeHost = host;
        Context applicationContext = pluginRuntimeHost != null ? pluginRuntimeHost.getApplicationContext() : null;
        if (applicationContext == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        new CinemaSourceLibrary(applicationContext).m102import(name, address, channels);
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda120
            public final Object invoke(Object obj) {
                return CinemaSessionController.onWebImportSource$lambda$185((CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onWebImportSource$lambda$185(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, cinemaUiState.fpFetchOriginRevision() + 1, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -129, 15, null);
    }

    @Override // com.zcplay.ext.cinema.DlnaRendererListener
    public DlnaPlaybackSnapshot queryDlnaSnapshot() {
        String str;
        CinemaUiState cinemaUiState = uiState;
        if (cinemaUiState.getMode() == CinemaMode.IDLE) {
            str = "STOPPED";
        } else if (cinemaUiState.isPlaying()) {
            str = "PLAYING";
        } else {
            str = cinemaUiState.getDurationMs() > 0 ? "PAUSED_PLAYBACK" : "TRANSITIONING";
        }
        String str2 = str;
        String str3 = currentMediaUri;
        String title = cinemaUiState.getTitle();
        long durationMs = cinemaUiState.getDurationMs();
        long positionMs = cinemaUiState.getPositionMs();
        float playbackSpeed = cinemaUiState.getPlaybackSpeed();
        boolean zFpFetchCanAdjustPlaybackVel = cinemaUiState.fpFetchCanAdjustPlaybackVel();
        int i = currentVolumePercent;
        boolean z = currentMuted;
        boolean zFpFetchSpatialEnabled = cinemaUiState.fpFetchSpatialEnabled();
        int iFpFetchAirplayEp = cinemaUiState.fpFetchAirplayEp();
        boolean zFpFetchAirplayListening = cinemaUiState.fpFetchAirplayListening();
        boolean zFpFetchMdnsLive = cinemaUiState.fpFetchMdnsLive();
        String strFpFetchMdnsState = cinemaUiState.fpFetchMdnsState();
        String strFpFetchHandshakeHint = cinemaUiState.fpFetchFlipLibrary() == MirrorLibraryState.READY ? cinemaUiState.fpFetchHandshakeHint() : cinemaUiState.fpFetchFlipLibrary().getMessage();
        AirPlayRtspServer airPlayRtspServer = airplayServer;
        return new DlnaPlaybackSnapshot(str2, str3, title, durationMs, positionMs, i, z, zFpFetchSpatialEnabled, iFpFetchAirplayEp, zFpFetchAirplayListening, zFpFetchMdnsLive, strFpFetchMdnsState, strFpFetchHandshakeHint, airPlayRtspServer != null ? airPlayRtspServer.fpFetchTotalAcceptedConnections() : 0, playbackSpeed, zFpFetchCanAdjustPlaybackVel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void playUrlInExo$default(CinemaSessionController cinemaSessionController, String str, String str2, CinemaMode cinemaMode, long j, boolean z, boolean z2, boolean z3, Map map, boolean z4, int i, Object obj) {
        if ((i & 32) != 0) {
            z2 = false;
        }
        if ((i & 64) != 0) {
            z3 = false;
        }
        if ((i & 128) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 256) != 0) {
            z4 = false;
        }
        cinemaSessionController.fpStreamUriInExo(str, str2, cinemaMode, j, z, z2, z3, map, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:67:0x01b5  */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$playerBuilder$renderersFactory$1] */
    public final void fpStreamUriInExo(String str, final String str2, final CinemaMode cinemaMode, final long j, final boolean z, boolean z2, boolean z3, Map<String, String> map, boolean z4) {
        String str3;
        ExoPlayer.Builder mediaSourceFactory;
        boolean zFpOpOnPlaybackRequested;
        boolean z5;
        boolean z6;
        String str4;
        String path;
        final PluginRuntimeHost pluginRuntimeHost = host;
        if (pluginRuntimeHost == null) {
            return;
        }
        final Context applicationContext = pluginRuntimeHost.getApplicationContext();
        Function1 function1 = new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda70
            public final Object invoke(Object obj) {
                return CinemaSessionController.playUrlInExo$lambda$186(pluginRuntimeHost, (String) obj);
            }
        };
        if (!z4) {
            requestedPlaybackSpeed = 1.0f;
            remoteSpeedControlled = false;
        }
        fpDropExoPlayer();
        DefaultHttpDataSource.Factory readTimeoutMs = new DefaultHttpDataSource.Factory().setAllowCrossProtocolRedirects(true).setConnectTimeoutMs(15000).setReadTimeoutMs(20000);
        String str5 = map.get("User-Agent");
        if (str5 == null) {
            str5 = CinemaNetworkErrorKt.CINEMA_DEFAULT_USER_AGENT;
        }
        DataSource.Factory userAgent = readTimeoutMs.setUserAgent(str5);
        Intrinsics.checkNotNullExpressionValue(userAgent, "setUserAgent(...)");
        if (!map.isEmpty()) {
            userAgent.setDefaultRequestProperties(MapsKt.minus(CinemaNetworkErrorKt.fpTheaterPlaybackHeaders(map), "User-Agent"));
        }
        MediaSource.Factory defaultMediaSourceFactory = new DefaultMediaSourceFactory(new DefaultDataSource.Factory(applicationContext, userAgent));
        LoadControl loadControlBuild = new DefaultLoadControl.Builder().setBufferDurationsMs(15000, 45000, 1500, CinemaPlaylistReader.MAX_CHANNELS).build();
        Intrinsics.checkNotNullExpressionValue(loadControlBuild, "build(...)");
        CinemaPrefs cinemaPrefs = prefs;
        boolean z7 = z2 || !((cinemaPrefs != null ? cinemaPrefs.fpFetchSpatialEnabled() : false) && CinemaAudioPipeline.INSTANCE.fpVerifySpatialUpmixModInstalled());
        if (z7) {
            updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda71
                public final Object invoke(Object obj) {
                    return CinemaSessionController.playUrlInExo$lambda$187((CinemaUiState) obj);
                }
            });
            mediaSourceFactory = new ExoPlayer.Builder(applicationContext).setLoadControl(loadControlBuild).setMediaSourceFactory(defaultMediaSourceFactory);
            str3 = "build(...)";
        } else {
            str3 = "build(...)";
            final CinemaExoAudioProcessor cinemaExoAudioProcessor = new CinemaExoAudioProcessor(applicationContext, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda72
                public final Object invoke() {
                    return Boolean.valueOf(CinemaSessionController.playUrlInExo$lambda$188());
                }
            }, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda73
                public final Object invoke(Object obj) {
                    return CinemaSessionController.playUrlInExo$lambda$190((String) obj);
                }
            }, null, 8, null);
            RenderersFactory enableDecoderFallback = new DefaultRenderersFactory(applicationContext) { // from class: com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$playerBuilder$renderersFactory$1
                protected AudioSink buildAudioSink(Context context, boolean enableFloatOutput, boolean enableAudioTrackPlaybackParams) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    AudioSink audioSinkBuild = new DefaultAudioSink.Builder(context).setAudioProcessorChain(new CinemaExoAudioProcessorChain(cinemaExoAudioProcessor, null, 2, null)).setEnableFloatOutput(false).setEnableAudioOutputPlaybackParameters(false).build();
                    Intrinsics.checkNotNullExpressionValue(audioSinkBuild, "build(...)");
                    return audioSinkBuild;
                }
            }.setEnableDecoderFallback(true);
            Intrinsics.checkNotNullExpressionValue(enableDecoderFallback, "setEnableDecoderFallback(...)");
            mediaSourceFactory = new ExoPlayer.Builder(applicationContext, enableDecoderFallback).setLoadControl(loadControlBuild).setMediaSourceFactory(defaultMediaSourceFactory);
        }
        Intrinsics.checkNotNull(mediaSourceFactory);
        ExoPlayer exoPlayerBuild = mediaSourceFactory.build();
        Intrinsics.checkNotNullExpressionValue(exoPlayerBuild, str3);
        exoPlayerBuild.setAudioAttributes(fpTheaterMediaSoundAttributes(), false);
        TextureView textureView = attachedTextureView;
        SurfaceView surfaceView = attachedSurfaceView;
        if (textureView != null) {
            exoPlayerBuild.setVideoTextureView(textureView);
        } else if (surfaceView != null) {
            exoPlayerBuild.setVideoSurfaceView(surfaceView);
        } else {
            Surface surface = attachedSurface;
            if (surface != null) {
                exoPlayerBuild.setVideoSurface(surface);
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        if (cinemaMode == CinemaMode.NETWORK_VIDEO) {
            exoPlayerBuild.addAnalyticsListener(new AnalyticsListener() { // from class: com.zcplay.ext.cinema.CinemaSessionController$playUrlInExo$2
                public void onLoadError(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException error, boolean wasCanceled) {
                    Intrinsics.checkNotNullParameter(eventTime, "eventTime");
                    Intrinsics.checkNotNullParameter(loadEventInfo, "loadEventInfo");
                    Intrinsics.checkNotNullParameter(mediaLoadData, "mediaLoadData");
                    Intrinsics.checkNotNullParameter(error, "error");
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeExceptionFpLookupResp = CinemaHttpFailure.INSTANCE.fpLookupResp(error);
                    if (invalidResponseCodeExceptionFpLookupResp == null) {
                        return;
                    }
                    objectRef.element = invalidResponseCodeExceptionFpLookupResp.dataSpec.uri;
                    objectRef2.element = Integer.valueOf(invalidResponseCodeExceptionFpLookupResp.responseCode);
                    objectRef3.element = Integer.valueOf(mediaLoadData.dataType);
                }
            });
        }
        exoPlayerBuild.addListener(new CinemaSessionController$playUrlInExo$3(exoPlayerBuild, cinemaMode, function1, z2, z3, objectRef3, z7, str, str2, j, z, map, objectRef, objectRef2));
        exoPlayer = exoPlayerBuild;
        if (z) {
            CinemaExoFocusController cinemaExoFocusController = exoFocus;
            zFpOpOnPlaybackRequested = cinemaExoFocusController != null ? cinemaExoFocusController.fpOpOnPlaybackRequested(false) : true;
        } else {
            zFpOpOnPlaybackRequested = false;
        }
        fpCommitExoGain();
        MediaItem.Builder uri = new MediaItem.Builder().setUri(str);
        Intrinsics.checkNotNullExpressionValue(uri, "setUri(...)");
        if (z3) {
            z5 = true;
        } else {
            URL urlHttpUrl$default = CinemaPlaylistReader.httpUrl$default(CinemaPlaylistReader.INSTANCE, str, null, 2, null);
            if (urlHttpUrl$default == null || (path = urlHttpUrl$default.getPath()) == null) {
                z5 = true;
            } else {
                z5 = true;
                if (StringsKt.endsWith(path, ".m3u8", true) || StringsKt.endsWith(path, ".m3u", true)) {
                    z6 = true;
                }
                if (!z6) {
                    str4 = str;
                    if (!StringsKt.contains(str4, ".m3u8", z5) && !StringsKt.contains(str4, "format=hls", z5) && !StringsKt.contains(str4, "type=m3u8", z5) && !StringsKt.contains(str4, "iqiyi.com/mus/", z5)) {
                        z5 = false;
                    }
                }
            }
            z6 = false;
            if (!z6) {
                str4 = str;
                if (!StringsKt.contains(str4, ".m3u8", z5)) {
                    z5 = false;
                }
            }
        }
        if (z5) {
            uri.setMimeType("application/x-mpegURL");
        }
        exoPlayerBuild.setMediaItem(uri.build());
        exoPlayerBuild.prepare();
        if (!CinemaPlaybackSpeed.INSTANCE.isDefault(requestedPlaybackSpeed)) {
            exoPlayerBuild.setPlaybackParameters(new PlaybackParameters(requestedPlaybackSpeed, 1.0f));
        }
        if (j > 0) {
            exoPlayerBuild.seekTo(j);
        }
        exoPlayerBuild.setPlayWhenReady(zFpOpOnPlaybackRequested);
        function1.invoke("ExoPlayer preparing mode=" + cinemaMode + " hls=" + z5 + " bypassAudio=" + z2 + " speed=" + requestedPlaybackSpeed + " allowAutoPlay=" + zFpOpOnPlaybackRequested);
        final boolean z8 = zFpOpOnPlaybackRequested;
        updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda74
            public final Object invoke(Object obj) {
                return CinemaSessionController.playUrlInExo$lambda$194(cinemaMode, z, z8, str2, j, (CinemaUiState) obj);
            }
        });
        CinemaSessionController$progressTicker$1 cinemaSessionController$progressTicker$1 = progressTicker;
        fpDropMainCallbacks(cinemaSessionController$progressTicker$1);
        fpEnqueueMainDelayed(cinemaSessionController$progressTicker$1, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit playUrlInExo$lambda$186(PluginRuntimeHost pluginRuntimeHost, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        pluginRuntimeHost.log("ZCarPlay-AirPlayCinema", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState playUrlInExo$lambda$187(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, "2.0", 0, 0, null, null, false, null, false, null, null, null, null, null, null, -4194305, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playUrlInExo$lambda$188() {
        CinemaPrefs cinemaPrefs = prefs;
        if (cinemaPrefs != null) {
            return cinemaPrefs.fpFetchSpatialEnabled();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit playUrlInExo$lambda$190(final String str) {
        Intrinsics.checkNotNullParameter(str, "label");
        INSTANCE.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda41
            public final Object invoke(Object obj) {
                return CinemaSessionController.playUrlInExo$lambda$190$lambda$189(str, (CinemaUiState) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState playUrlInExo$lambda$190$lambda$189(String str, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return CinemaUiState.copy$default(cinemaUiState, false, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, false, false, 0L, 0L, 0.0f, false, false, false, str, 0, 0, null, null, false, null, false, null, null, null, null, null, null, -4194305, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState playUrlInExo$lambda$194(CinemaMode cinemaMode, boolean z, boolean z2, String str, long j, CinemaUiState cinemaUiState) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        int i = WhenMappings.$EnumSwitchMapping$0[cinemaMode.ordinal()];
        if (i == 1) {
            str2 = INSTANCE.fpFetchUseChinese() ? "DLNA 投屏" : "DLNA casting";
        } else if (i == 2) {
            CinemaChannel cinemaChannel = currentNetworkChannel;
            String group = cinemaChannel != null ? cinemaChannel.getGroup() : null;
            if (group == null) {
                group = "";
            }
            String str4 = group;
            if (StringsKt.isBlank(str4)) {
                str4 = INSTANCE.fpFetchUseChinese() ? "网络频道" : "Channels";
            }
            str2 = str4;
        } else {
            str2 = INSTANCE.fpFetchUseChinese() ? "AirPlay 视频" : "AirPlay video";
        }
        String str5 = str2;
        float f = requestedPlaybackSpeed;
        if (!z || z2) {
            str3 = INSTANCE.fpFetchUseChinese() ? "正在连接并缓冲视频流..." : "Connecting and buffering…";
        } else {
            str3 = INSTANCE.fpFetchUseChinese() ? "CarPlay 音乐播放中 · 已礼让声道（点「恢复声音」切换）" : "CarPlay is playing music. Tap Unmute to switch audio.";
        }
        return CinemaUiState.copy$default(cinemaUiState, false, cinemaMode, null, str, str5, null, null, 0L, 0, 0, 0, 0, 0, null, false, z2, j, 0L, f, false, false, false, null, 0, 0, null, null, false, null, false, null, null, null, str3, null, null, -1015835, 5, null);
    }

    private final void fpCommitExoGain() {
        fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda64
            public final Object invoke() {
                return CinemaSessionController.applyExoVolume$lambda$195();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit applyExoVolume$lambda$195() {
        float fCoerceIn = currentMuted ? 0.0f : RangesKt.coerceIn(currentVolumePercent / 100.0f, 0.0f, 1.0f);
        CinemaExoFocusController cinemaExoFocusController = exoFocus;
        float focusGain = cinemaExoFocusController != null ? cinemaExoFocusController.getFocusGain() : 1.0f;
        ExoPlayer exoPlayer2 = exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.setVolume(RangesKt.coerceIn(fCoerceIn * focusGain, 0.0f, 1.0f));
        }
        return Unit.INSTANCE;
    }

    private final void fpDropExoPlayer() {
        bufferTimeout.expired(0L, false);
        pendingStartPositionRatio = 0.0d;
        CinemaExoFocusController cinemaExoFocusController = exoFocus;
        if (cinemaExoFocusController != null) {
            cinemaExoFocusController.release();
        }
        CinemaCarPlayBridge.INSTANCE.fpAssignExoSoundLive(false);
        fpDropMainCallbacks(progressTicker);
        final ExoPlayer exoPlayer2 = exoPlayer;
        exoPlayer = null;
        if (exoPlayer2 != null) {
            fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda3
                public final Object invoke() {
                    return CinemaSessionController.releaseExoPlayer$lambda$199(exoPlayer2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit releaseExoPlayer$lambda$199(ExoPlayer exoPlayer2) {
        try {
            Result.Companion companion = Result.Companion;
            exoPlayer2.stop();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            exoPlayer2.clearVideoSurface();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.Companion;
            exoPlayer2.release();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateState(Function1<? super CinemaUiState, CinemaUiState> transform) {
        synchronized (stateLock) {
            CinemaSessionController cinemaSessionController = INSTANCE;
            final CinemaUiState cinemaUiState = (CinemaUiState) transform.invoke(uiState);
            if (cinemaUiState == uiState) {
                return;
            }
            uiState = cinemaUiState;
            cinemaSessionController.fpEnqueueMain(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSessionController$$ExternalSyntheticLambda81
                public final Object invoke() {
                    return CinemaSessionController.updateState$lambda$202$lambda$201(cinemaUiState);
                }
            });
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateState$lambda$202$lambda$201(CinemaUiState cinemaUiState) {
        Iterator<Function1<CinemaUiState, Unit>> it = listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Function1<CinemaUiState, Unit> next = it.next();
            try {
                Result.Companion companion = Result.Companion;
                next.invoke(cinemaUiState);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }
}
