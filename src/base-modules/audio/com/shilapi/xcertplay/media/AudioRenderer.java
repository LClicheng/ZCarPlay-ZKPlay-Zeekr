package com.shilapi.xcertplay.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.view.Surface;
import com.shilapi.xcertplay.DiagnosticLog;
import com.shilapi.xcertplay.airplay.AudioCodecKind;
import com.shilapi.xcertplay.airplay.AudioFormat;
import com.shilapi.xcertplay.airplay.BytesKt;
import com.zcplay.plugin.sdk.PcmUpmixerSession;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.SpatialAudioDecoderSession;
import com.zcplay.plugin.sdk.SpatialDecodedFrame;
import com.zcplay.plugin.sdk.SurroundLayoutSpec;
import java.io.Closeable;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.LongBinaryOperator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: AudioRenderer.kt */
@Metadata(d1 = {"\u0000Ø\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\t\b\u0000\u0018\u0000 £\u00032\u00020\u0001:\u0006¡\u0003¢\u0003£\u0003BÝ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u000f\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\u0007\u0010\u0093\u0001\u001a\u00020\u0017J\u0013\u0010º\u0001\u001a\u00020\u00112\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J\u0013\u0010»\u0001\u001a\u00020\u00112\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J\u0015\u0010ô\u0001\u001a\u00020\u00112\n\u0010õ\u0001\u001a\u0005\u0018\u00010ö\u0001H\u0002J\u0007\u0010\u008f\u0002\u001a\u00020\u0011J\u0019\u0010\u0090\u0002\u001a\u00020\u00112\u0007\u0010\u0091\u0002\u001a\u00020<2\u0007\u0010\u0092\u0002\u001a\u00020\bJ\t\u0010\u0093\u0002\u001a\u00020\u0011H\u0016J\u0016\u0010\u0094\u0002\u001a\u00020\u00052\r\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013J\u0007\u0010\u0095\u0002\u001a\u00020\u0011J\u0007\u0010\u0096\u0002\u001a\u00020\u0011J)\u0010\u0097\u0002\u001a\u00020\u00112\u0007\u0010\u0098\u0002\u001a\u00020v2\u0007\u0010\u0099\u0002\u001a\u00020\u00052\u0006\u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020xJ\u0011\u0010\u009a\u0002\u001a\u00020\u00112\b\u0010\u009b\u0002\u001a\u00030\u0083\u0001J\t\u0010\u009c\u0002\u001a\u00020\u0011H\u0002J\u0012\u0010\u009d\u0002\u001a\u00020\u00112\u0007\u0010\u009e\u0002\u001a\u00020\u0010H\u0002J\t\u0010\u009f\u0002\u001a\u00020\u0011H\u0002J\u0013\u0010 \u0002\u001a\u00020\u00112\b\u0010¡\u0002\u001a\u00030¢\u0002H\u0002J\u001c\u0010£\u0002\u001a\u00030¢\u00022\u0007\u0010¤\u0002\u001a\u00020\u00102\u0007\u0010¥\u0002\u001a\u00020\u0005H\u0002J\u0012\u0010¦\u0002\u001a\u00020\u00112\u0007\u0010¤\u0002\u001a\u00020\u0010H\u0002J+\u0010§\u0002\u001a\u0005\u0018\u00010\u0086\u00012\r\u0010¨\u0002\u001a\b0©\u0002j\u0003`ª\u00022\u000e\u0010«\u0002\u001a\t\u0012\u0005\u0012\u00030¢\u00020\u0013H\u0002J\u0010\u0010¬\u0002\u001a\u00020\u00112\u0007\u0010\u00ad\u0002\u001a\u00020\u0005J\u0011\u0010®\u0002\u001a\u00020\u00112\b\u0010¯\u0002\u001a\u00030«\u0001J\u0010\u0010°\u0002\u001a\u00020\u00112\u0007\u0010\u00ad\u0002\u001a\u00020\u0005J\u0010\u0010±\u0002\u001a\u00020\u00112\u0007\u0010\u00ad\u0002\u001a\u00020\u0005J\u0014\u0010²\u0002\u001a\u00020\u00112\t\u0010³\u0002\u001a\u0004\u0018\u00010}H\u0002J\u0014\u0010´\u0002\u001a\u00020\u00112\t\u0010³\u0002\u001a\u0004\u0018\u00010}H\u0002J\t\u0010µ\u0002\u001a\u00020\u0011H\u0002J\t\u0010¶\u0002\u001a\u00020\u0011H\u0002J\t\u0010·\u0002\u001a\u00020\u0011H\u0002J\u0014\u0010¸\u0002\u001a\u00030¹\u00022\b\u0010º\u0002\u001a\u00030Â\u0001H\u0002J\u001d\u0010»\u0002\u001a\u00020\u00112\b\u0010º\u0002\u001a\u00030Â\u00012\b\u0010¼\u0002\u001a\u00030¹\u0002H\u0002J\u0012\u0010½\u0002\u001a\u00020\b2\u0007\u0010¾\u0002\u001a\u00020eH\u0002J\u0010\u0010¿\u0002\u001a\u00020\u00112\u0007\u0010À\u0002\u001a\u00020\bJ\t\u0010Á\u0002\u001a\u00020\u0011H\u0002J$\u0010Â\u0002\u001a\u00020\u00112\u0007\u0010Ã\u0002\u001a\u00020<2\u0007\u0010Ä\u0002\u001a\u00020\b2\u0007\u0010Å\u0002\u001a\u00020\bH\u0002J\u001c\u0010Æ\u0002\u001a\u00020c2\b\u0010Ç\u0002\u001a\u00030È\u00022\u0007\u0010É\u0002\u001a\u00020\bH\u0002J\n\u0010Ê\u0002\u001a\u00030È\u0002H\u0002J\u0013\u0010Æ\u0002\u001a\u00020c2\b\u0010Ç\u0002\u001a\u00030È\u0002H\u0002J\t\u0010Ë\u0002\u001a\u00020\u0011H\u0002J\t\u0010Ì\u0002\u001a\u00020\u0011H\u0002J&\u0010Í\u0002\u001a\r Ï\u0002*\u0005\u0018\u00010Î\u00020Î\u00022\u0007\u0010Ð\u0002\u001a\u00020\b2\u0007\u0010Ñ\u0002\u001a\u00020\bH\u0002J\t\u0010Ò\u0002\u001a\u00020\bH\u0002J\t\u0010Ó\u0002\u001a\u00020<H\u0002J\u0012\u0010Ô\u0002\u001a\u00020\b2\u0007\u0010¾\u0002\u001a\u00020eH\u0002J\u0013\u0010Õ\u0002\u001a\u00020\b2\b\u0010Ö\u0002\u001a\u00030×\u0002H\u0002J\t\u0010Ø\u0002\u001a\u00020<H\u0002J\t\u0010Ù\u0002\u001a\u00020<H\u0002J\t\u0010Ú\u0002\u001a\u00020<H\u0002J\u0012\u0010Û\u0002\u001a\u00020\u00112\u0007\u0010Ü\u0002\u001a\u00020JH\u0002J\u0014\u0010Ý\u0002\u001a\u0004\u0018\u0001002\u0007\u0010Þ\u0002\u001a\u00020\bH\u0002J\"\u0010ß\u0002\u001a\u0005\u0018\u00010\u0086\u00012\t\b\u0002\u0010à\u0002\u001a\u00020\b2\t\b\u0002\u0010á\u0002\u001a\u00020\bH\u0002J\u001b\u0010â\u0002\u001a\u00020\u00112\u0007\u0010\u0091\u0002\u001a\u00020<2\u0007\u0010ã\u0002\u001a\u00020\u0017H\u0002J\u0013\u0010ä\u0002\u001a\u00020\u00112\b\u0010¡\u0002\u001a\u00030å\u0002H\u0002J\t\u0010æ\u0002\u001a\u00020\u0011H\u0002J\u0013\u0010ç\u0002\u001a\u00020\u00112\b\u0010¡\u0002\u001a\u00030å\u0002H\u0002J&\u0010è\u0002\u001a\u00020\u00112\u0007\u0010é\u0002\u001a\u00020<2\u0007\u0010ê\u0002\u001a\u00020\u00102\t\b\u0002\u0010ë\u0002\u001a\u00020\u0005H\u0002J\u0013\u0010ì\u0002\u001a\u00020\u00112\b\u0010í\u0002\u001a\u00030\u0086\u0001H\u0002J.\u0010î\u0002\u001a\u00020\u00112\u0007\u0010ï\u0002\u001a\u00020<2\u0007\u0010Ä\u0002\u001a\u00020\b2\u0007\u0010ð\u0002\u001a\u00020\b2\b\u0010ñ\u0002\u001a\u00030ò\u0002H\u0002J\u0012\u0010ó\u0002\u001a\u00020\u00172\u0007\u0010\u0092\u0002\u001a\u00020\bH\u0002J\u001b\u0010ô\u0002\u001a\u00020\u00112\u0007\u0010õ\u0002\u001a\u00020<2\u0007\u0010ö\u0002\u001a\u00020\u0017H\u0002J\u0013\u0010÷\u0002\u001a\u00020\u00112\b\u0010ø\u0002\u001a\u00030\u0086\u0001H\u0002J\u001c\u0010ù\u0002\u001a\u00020\u00052\b\u0010ø\u0002\u001a\u00030\u0086\u00012\u0007\u0010Ü\u0002\u001a\u00020JH\u0002J\u0012\u0010ú\u0002\u001a\u00020\u00112\u0007\u0010û\u0002\u001a\u00020\u0017H\u0002JA\u0010ü\u0002\u001a\u00020\u00112\t\u0010ý\u0002\u001a\u0004\u0018\u00010<2\u0007\u0010þ\u0002\u001a\u00020\b2\u0007\u0010õ\u0002\u001a\u00020<2\u0007\u0010ÿ\u0002\u001a\u00020\b2\u0007\u0010\u0080\u0003\u001a\u00020\b2\u0007\u0010ö\u0002\u001a\u00020\u0017H\u0002J\u0013\u0010\u0081\u0003\u001a\u00020\u00112\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0002J3\u0010\u0082\u0003\u001a\u00020\u00112\u0007\u0010Ã\u0002\u001a\u00020<2\t\b\u0002\u0010Ä\u0002\u001a\u00020\b2\t\b\u0002\u0010Å\u0002\u001a\u00020\b2\t\b\u0002\u0010\u0083\u0003\u001a\u00020\u0005H\u0002J\u0013\u0010\u0084\u0003\u001a\u00020\u00052\b\u0010\u0085\u0003\u001a\u00030\u0088\u0001H\u0002J.\u0010\u0086\u0003\u001a\u00020\b2\b\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u0007\u0010Ã\u0002\u001a\u00020<2\u0007\u0010Ä\u0002\u001a\u00020\b2\u0007\u0010Å\u0002\u001a\u00020\bH\u0002J\u0013\u0010\u0087\u0003\u001a\u00020\u00112\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J\u0013\u0010\u0088\u0003\u001a\u00020\u00112\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J\u000b\u0010\u0089\u0003\u001a\u0004\u0018\u000102H\u0002J\t\u0010\u008a\u0003\u001a\u00020\u0011H\u0002J\u0012\u0010\u008b\u0003\u001a\u00020\u00052\u0007\u0010\u008c\u0003\u001a\u00020\u0017H\u0002J\u0013\u0010\u008d\u0003\u001a\u00020\u00112\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J-\u0010\u008e\u0003\u001a\u00020\u00052\u0007\u0010Ã\u0002\u001a\u00020<2\u0007\u0010Ä\u0002\u001a\u00020\b2\u0007\u0010Å\u0002\u001a\u00020\b2\u0007\u0010\u008f\u0003\u001a\u00020\bH\u0002J\u0015\u0010\u0090\u0003\u001a\u00020\u00112\n\u0010õ\u0001\u001a\u0005\u0018\u00010ö\u0001H\u0002J\u0013\u0010\u0091\u0003\u001a\u00020\u00112\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J\u001c\u0010\u0092\u0003\u001a\u00030\u0093\u00032\u0007\u0010\u0094\u0003\u001a\u00020\u00172\u0007\u0010\u0095\u0003\u001a\u00020\u0017H\u0002J\t\u0010\u0096\u0003\u001a\u00020\u0011H\u0002J\u0014\u0010\u0097\u0003\u001a\u00020\u00112\t\b\u0002\u0010\u0098\u0003\u001a\u00020\u0005H\u0002J\u0013\u0010\u0099\u0003\u001a\u00020\u00112\b\u0010\u009a\u0003\u001a\u00030\u009b\u0003H\u0002J$\u0010\u009c\u0003\u001a\u00020\u00112\u0007\u0010Ã\u0002\u001a\u00020<2\u0007\u0010Ä\u0002\u001a\u00020\b2\u0007\u0010Å\u0002\u001a\u00020\bH\u0002J-\u0010\u009d\u0003\u001a\u00020\u00112\u0007\u0010\u009e\u0003\u001a\u00020<2\u0007\u0010Ä\u0002\u001a\u00020\b2\u0007\u0010Å\u0002\u001a\u00020\b2\u0007\u0010\u009f\u0003\u001a\u00020<H\u0002J\t\u0010 \u0003\u001a\u00020\u0011H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R \u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0605X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010?X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u0004\u0018\u00010UX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010UX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010W\u001a\u0004\u0018\u00010XX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u000e\u0010]\u001a\u00020^X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020kX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010l\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010mR\u0014\u0010n\u001a\b\u0012\u0004\u0012\u00020J0oX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010p\u001a\u0004\u0018\u00010qX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010u\u001a\u0004\u0018\u00010vX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020xX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020xX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020}X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0089\u0001\u001a\u00030\u008a\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u008c\u0001\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010mR\u000f\u0010\u008d\u0001\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u008e\u0001\u001a\u00030\u008f\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010¡\u0001\u001a\u00030¢\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010£\u0001\u001a\u00030¢\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010¤\u0001\u001a\u00030¢\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010¥\u0001\u001a\u00030¦\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010§\u0001\u001a\u00030¦\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010©\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010ª\u0001\u001a\u00030«\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010®\u0001\u001a\u0004\u0018\u00010}X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010¯\u0001\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0005\n\u0003\u0010°\u0001R\u0012\u0010±\u0001\u001a\u0005\u0018\u00010²\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010³\u0001\u001a\u0004\u0018\u00010}X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010´\u0001\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0005\n\u0003\u0010°\u0001R\u0012\u0010µ\u0001\u001a\u0005\u0018\u00010²\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010·\u0001\u001a\u0005\u0018\u00010¸\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010¹\u0001\u001a\u0005\u0018\u00010¸\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010¼\u0001\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010½\u0001\u001a\u0004\u0018\u00010?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¾\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¿\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010À\u0001\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Á\u0001\u001a\u00030Â\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010Ã\u0001\u001a\u00020\b8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u000f\u0010Æ\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ç\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010È\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010É\u0001\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010mR\u000f\u0010Ê\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ë\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010Ì\u0001\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0005\n\u0003\u0010Í\u0001R\u000f\u0010Î\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ï\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ð\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ñ\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ò\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ó\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Ô\u0001\u001a\u00030Õ\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ö\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010×\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ø\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010Ù\u0001\u001a\u0005\u0018\u00010Ú\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R'\u0010Û\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÜ\u0001\u0010Ý\u0001\"\u0006\bÞ\u0001\u0010ß\u0001R'\u0010à\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bá\u0001\u0010Ý\u0001\"\u0006\bâ\u0001\u0010ß\u0001R4\u0010ã\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011\u0018\u00010ä\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R-\u0010é\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bê\u0001\u0010ë\u0001\"\u0006\bì\u0001\u0010í\u0001R\u0012\u0010î\u0001\u001a\u0005\u0018\u00010ï\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ð\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ñ\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ò\u0001\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ó\u0001\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010÷\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ø\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010ù\u0001\u001a\u00020\u00058@X\u0080\u0004¢\u0006\b\u001a\u0006\bú\u0001\u0010û\u0001R\"\u0010ý\u0001\u001a\u00020\u00172\u0007\u0010ü\u0001\u001a\u00020\u0017@BX\u0080\u000e¢\u0006\n\n\u0000\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u000f\u0010\u0080\u0002\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0002\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0002\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0002\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0002\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0002\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0002\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0002\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0002\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0002\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0002\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0002\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u008d\u0002\u001a\u00030\u008e\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006¤\u0003"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioRenderer;", "Ljava/io/Closeable;", "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "advancedAudioChannelMapping", "", "audioFocusEnabled", "mediaChannel", "", "navigationChannel", "audioFocusCoordinator", "Lcom/shilapi/xcertplay/media/AudioFocusCoordinator;", "navigationStreamType", "mediaBufferMillis", "report", "Lkotlin/Function1;", "", "", "onFirstMediaPcm", "Lkotlin/Function0;", "onNavigationAudioData", "onNavigationPlaybackStarted", "onNavigationPlaybackProgress", "", "onNavigationPlaybackEnded", "speakerphoneCall", "echoReference", "Lcom/shilapi/xcertplay/media/EchoReference;", "voiceFilter", "appContext", "Landroid/content/Context;", "<init>", "(Lcom/shilapi/xcertplay/airplay/AudioFormat;ZZIILcom/shilapi/xcertplay/media/AudioFocusCoordinator;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLcom/shilapi/xcertplay/media/EchoReference;ZLandroid/content/Context;)V", "getFormat", "()Lcom/shilapi/xcertplay/airplay/AudioFormat;", "softwareOpusDecoder", "Lcom/shilapi/xcertplay/media/SoftwareOpusDecoder;", "apacDecoder", "Lcom/zcplay/plugin/sdk/SpatialAudioDecoderSession;", "apacRetry", "Lcom/shilapi/xcertplay/media/ApacDecodeRetry;", "apacSoundCheck", "Lcom/shilapi/xcertplay/media/SoundCheckGainProcessor;", "apacActiveKind", "lastApacExpansionMask", "lastApacExpansionRoute", "apacCachedRemixerSourceMask", "apacCachedRemixer", "Lcom/shilapi/xcertplay/media/PcmChannelRemixer;", "apacStereoUpmixer", "Lcom/zcplay/plugin/sdk/PcmUpmixerSession;", "apacStereoUpmixLimit", "apacAacTrimQueue", "Ljava/util/ArrayDeque;", "Lkotlin/Pair;", "apacAacSampleRate", "apacAacChannels", "apacResampler441To48", "Lcom/shilapi/xcertplay/media/StereoResampler441To48;", "apacMonoExpandBuf", "", "apacLiveFormat", "apacSignal", "Lcom/shilapi/xcertplay/media/PcmSignalMeter;", "apacDecodeCalls", "apacDecodeNanos", "apacDecodeMaxNanos", "codecOpNanos", "codecOpMaxNanos", "codecWindowOutputs", "upmixCalls", "upmixNanos", "upmixMaxNanos", "pendingAacPacket", "Lcom/shilapi/xcertplay/media/AudioRenderer$AudioPacket;", "decodedGeometryRequired", "pcmChannels", "pcmChannelMask", "channelRemixer", "dolbySignal", "multichannelPcmSignal", "dolbyInputSyncVerified", "dolbyJocVerified", "dolbyInputFailures", "echoPlayoutClock", "Lcom/shilapi/xcertplay/media/EchoPlayoutClock;", "farEndPlayoutClock", "farEndPlayoutWindow", "Lcom/shilapi/xcertplay/media/FarEndPlayoutWindow;", "getFarEndPlayoutWindow$shared", "()Lcom/shilapi/xcertplay/media/FarEndPlayoutWindow;", "setFarEndPlayoutWindow$shared", "(Lcom/shilapi/xcertplay/media/FarEndPlayoutWindow;)V", "echoTimestamp", "Landroid/media/AudioTimestamp;", "echoClockReported", "echoHardwareClockReported", "Lcom/shilapi/xcertplay/media/VoiceFilter;", "trackAttributes", "Landroid/media/AudioAttributes;", "mappedChannel", "Lcom/shilapi/xcertplay/media/AudioChannel;", "navigationFocusPlayback", "lastNavigationAudibleFrame", "navigationHasAudiblePcm", "lastNavigationBlockAudible", "navigationPlaybackToken", "Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker$Token;", "actualLegacyStreamType", "Ljava/lang/Integer;", "queue", "Ljava/util/concurrent/LinkedBlockingQueue;", "mediaLagGuard", "Lcom/shilapi/xcertplay/media/MediaPacketLagGuard;", "newestRtpSample", "lagRecoveryReports", "nonBlockingMusicWrites", "mediaBusLayouts", "Lcom/shilapi/xcertplay/media/MediaBusLayouts;", "upmixOutput", "Lcom/shilapi/xcertplay/media/MusicOutputSelection;", "dolbyOutput", "running", "started", "startLock", "", "assistantFinishDeadlineNs", "mediaSpeechSilenceDeadlineNs", "lastMediaSpeechAudibleFrame", "assistantFinishCallback", "lifecycleLock", "Ljava/util/concurrent/locks/ReentrantLock;", "generation", "codec", "Landroid/media/MediaCodec;", "track", "Landroid/media/AudioTrack;", "mainHandler", "Landroid/os/Handler;", "navigationAttenuationDb", "appliedNavigationAttenuationDb", "pcm", "codecBufferInfo", "Landroid/media/MediaCodec$BufferInfo;", "adtsHeader", "playbackStarted", "estimatedOutputLatencyMs", "estimatedOutputLatencyMillis", "prebufferBytes", "startThresholdBytes", "fadeApplied", "droppedPacketsLogged", "firstAacPayloadLogged", "firstOpusInvalidPacketLogged", "firstInputQueuedLogged", "inputQueued", "inputDropped", "invalidOpusPackets", "decoderUnavailablePackets", "outputBuffers", "firstPcmLogged", "packetsReceived", "Ljava/util/concurrent/atomic/AtomicInteger;", "packetsDropped", "packetsDroppedTotal", "lastArrivalNs", "Ljava/util/concurrent/atomic/AtomicLong;", "maxArrivalGapMs", "frameBytes", "requestedMusicSurround", "requestedMusicSurroundLevels", "Lcom/shilapi/xcertplay/media/MusicSurroundLevels;", "requestedMusicSurroundSoftLimiter", "requestedMusicSurroundCleanBass", "lastSoftLimiterTarget", "lastSoftLimiterApplied", "Ljava/lang/Boolean;", "cachedSoftLimiterMethod", "Ljava/lang/reflect/Method;", "lastCleanBassTarget", "lastCleanBassApplied", "cachedCleanBassMethod", "musicSurroundEnabled", "preMixInsert", "Lcom/shilapi/xcertplay/media/MusicPcmInsert;", "postMixInsert", "bindMusicInserts", "closeMusicTrack", "musicSurround", "assistantSignal", "nextMediaRoutedSpeechStatusNs", "assistantVoiceLogged", "assistantUsesVoiceCommunicationOutput", "outputLayout", "Lcom/shilapi/xcertplay/media/MusicSurroundLayout;", "prebufferWriteBytes", "getPrebufferWriteBytes", "()I", "totalWrittenFrames", "writtenFramesThisWindow", "writeErrorsThisWindow", "lastWriteErrorCode", "zeroWritesThisWindow", "partialWritesThisWindow", "lastPlaybackHeadFrames", "Ljava/lang/Long;", "maxWriteMs", "statsWindowStartNs", "statsLastUnderruns", "trimLastUnderruns", "lastTrimRecoveryReportNs", "bytesPerSecond", "bufferProgress", "Lcom/shilapi/xcertplay/media/AudioBufferProgress;", "underrunsAtPlaybackStart", "headAtPlaybackStart", "droppedAtLastTrim", "clockTrim", "Lcom/shilapi/xcertplay/media/MediaClockTrim;", "onRoutedToEarpiece", "getOnRoutedToEarpiece", "()Lkotlin/jvm/functions/Function0;", "setOnRoutedToEarpiece", "(Lkotlin/jvm/functions/Function0;)V", "onReleased", "getOnReleased", "setOnReleased", "onNavigationPlaybackProgressAudible", "Lkotlin/Function2;", "getOnNavigationPlaybackProgressAudible", "()Lkotlin/jvm/functions/Function2;", "setOnNavigationPlaybackProgressAudible", "(Lkotlin/jvm/functions/Function2;)V", "onTrackReleasing", "getOnTrackReleasing", "()Lkotlin/jvm/functions/Function1;", "setOnTrackReleasing", "(Lkotlin/jvm/functions/Function1;)V", "routingListener", "Landroid/media/AudioRouting$OnRoutingChangedListener;", "cachedRouteType", "cachedRouteId", "cachedRouteChannelCounts", "cachedRouteChannelMasks", "updateCachedRoute", "device", "Landroid/media/AudioDeviceInfo;", "lastPcmWriteNs", "rebufferCount", "acceptingPackets", "getAcceptingPackets$shared", "()Z", "value", "stoppedNs", "getStoppedNs$shared", "()J", "recoveredAtNs", "deadTrackRecoveries", "lastDeadTrackRecoveryNs", "softUnderrunCount", "softUnderrunsInWindow", "softUnderrunWindowStartNs", "softUnderrunReportCount", "rebufferPauseReportCount", "rebufferRecoverReportCount", "queueFullReportCount", "diagnosticStage", "lastDecoderOutputMetadata", "decoderOutputReports", "thread", "Ljava/lang/Thread;", "start", "submit", "rtp", "sample", "close", "finishAssistant", "shortenMediaSpeechDrain", "routeAssistantToVoiceCommunication", "configureMusicOutput", "layouts", "nonBlockingWrites", "configureLifecycleLock", "lock", "ensureRunning", "lifecycle", "event", "run", "configureNativeMediaOutput", "decoded", "Landroid/media/MediaFormat;", "buildAudioCodecFormat", "mime", "realtimePriority", "configureCodec", "createSoftwareAacFallbackCodec", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "formatBuilder", "configureMusicSurround", "enabled", "configureMusicSurroundLevels", "levels", "configureMusicSurroundSoftLimiter", "configureMusicSurroundCleanBass", "syncSoftLimiter", "mixer", "syncCleanBassControl", "applyMusicSurroundChange", "resetMediaPlaybackState", "createTrack", "prepareTrack", "Lcom/shilapi/xcertplay/media/AudioRenderer$PreparedTrack;", "layout", "installTrack", "ready", "channelOverride", "channel", "setNavigationAttenuationDb", "db", "applyNavigationAttenuation", "attenuateNavigation", "data", "offset", "length", "audioAttributesFor", "selection", "Lcom/shilapi/xcertplay/media/AudioChannelSelection;", "streamOverride", "mappedSelection", "requestAudioFocus", "abandonAudioFocus", "pcmFormat", "Landroid/media/AudioFormat;", "kotlin.jvm.PlatformType", "encoding", "channelMask", "streamType", "aacAudioSpecificConfig", "usageFor", "contentTypeFor", "contentType", "Lcom/shilapi/xcertplay/media/AudioContentType;", "opusHead", "opusCodecDelay", "opusSeekPreRoll", "handle", "packet", "remixerForApacMask", "sourceMask", "ensureApacStereoAacCodec", "sampleRate", "channels", "handleApacStreamPacket", "timestampUs", "writeApacFrame", "Lcom/zcplay/plugin/sdk/SpatialDecodedFrame;", "resetApacMixers", "expandApacOutput", "recordApacFailure", "cookie", "reason", "packetError", "drainApacStereoAacCodec", "aacCodec", "writeApacStereoPcm", "src", "bytes", "liveCodec", "Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", "sampleTimestampUs", "feedCodec", "payload", "presentationTimeUs", "pumpAacPipeline", "activeCodec", "tryQueueAacPacketNonBlocking", "recordCodecOp", "elapsedNs", "feedCodecWithPrefix", "prefix", "prefixLength", "payloadOffset", "payloadLength", "drainCodec", "writePcm", "alreadyMatchedToTrack", "recoverDeadTrack", "dead", "writeTrackPcm", "startPlayback", "observeMediaBus", "apacStereoUpmixerForRoute", "primeMediaBus", "assistantOutputFinished", "now", "reportNavigationPlayback", "pcmHasAudibleSignal", "threshold", "checkCallRoute", "trimClock", "queuedFrameNsSince", "", "sinceNs", "nowNs", "maintainPlaybackBuffer", "logStatsIfDue", "force", "reportFailure", "error", "", "applyFadeIn", "byteSwapS16Into", "source", "target", "release", "AudioPacket", "PreparedTrack", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class AudioRenderer implements Closeable {

    @Deprecated
    public static final int AAC_OBJECT_TYPE_LC = 2;

    @Deprecated
    public static final int AAC_PIPELINE_BATCH = 4;

    @Deprecated
    public static final long ASSISTANT_DECODER_TAIL_NS = 30000000;

    @Deprecated
    public static final long ASSISTANT_DRAIN_TIMEOUT_NS = 1100000000;

    @Deprecated
    public static final int ASSISTANT_START_MS = 40;

    @Deprecated
    public static final int ASSISTANT_VOICE_PEAK_MIN = 64;

    @Deprecated
    public static final long ASSISTANT_WRITE_WAIT_NS = 200000000;

    @Deprecated
    public static final long AUDIO_INPUT_WAIT_NS = 100000000;

    @Deprecated
    public static final long AUDIO_POLL_MILLIS = 10;

    @Deprecated
    public static final long BUFFERED_HAL_LATENCY_MS = 120;

    @Deprecated
    public static final long BUFFER_TAIL_WAIT_NS = 500000000;

    @Deprecated
    public static final long DEAD_TRACK_RECOVERY_COOLDOWN_NS = 500000000;

    @Deprecated
    public static final int DECODED_BUFFER_LOG_INTERVAL = 50;

    @Deprecated
    public static final long INPUT_TIMEOUT_US = 1500;

    @Deprecated
    public static final int MAX_DEAD_TRACK_RECOVERIES = 3;

    @Deprecated
    public static final long MAX_MEDIA_LATENCY_MS = 2500;

    @Deprecated
    public static final int MAX_QUEUED_PACKETS = 192;

    @Deprecated
    public static final int MAX_QUEUE_FULL_REPORTS = 5;

    @Deprecated
    public static final int MAX_REBUFFER_REPORTS = 5;

    @Deprecated
    public static final long MEDIA_MIN_FIFO_MS = 600;

    @Deprecated
    public static final long MEDIA_SPEECH_HANDOFF_TAIL_NS = 60000000;

    @Deprecated
    public static final long MUSIC_WRITE_WAIT_NS = 350000000;

    @Deprecated
    public static final int NAVIGATION_AUDIBLE_PEAK_MIN = 48;

    @Deprecated
    public static final long OPUS_CODEC_DELAY_NANOS = 6500000;

    @Deprecated
    public static final long OPUS_SEEK_PRE_ROLL_NANOS = 80000000;

    @Deprecated
    public static final int PREBUFFER_WRITE_CHUNK_BYTES = 2048;

    @Deprecated
    public static final long REALTIME_BURST_MIN_FIFO_MS = 750;

    @Deprecated
    public static final long REALTIME_BURST_MIN_START_MS = 480;

    @Deprecated
    public static final long REALTIME_BURST_MIN_TARGET_MS = 360;

    @Deprecated
    public static final long REALTIME_HAL_LATENCY_MS = 120;

    @Deprecated
    public static final int SOFT_UNDERRUN_LIMIT = 6;

    @Deprecated
    public static final long SOFT_UNDERRUN_WINDOW_NS = 10000000000L;

    @Deprecated
    public static final String STATS_TAG = "DiPlay-AudioStats";

    @Deprecated
    public static final long STATS_WINDOW_NS = 5000000000L;

    @Deprecated
    public static final String TAG = "xcertplay-usb";
    private Integer actualLegacyStreamType;
    private final byte[] adtsHeader;
    private final boolean advancedAudioChannelMapping;
    private int apacAacChannels;
    private int apacAacSampleRate;
    private final ArrayDeque<Pair<Integer, Integer>> apacAacTrimQueue;
    private int apacActiveKind;
    private PcmChannelRemixer apacCachedRemixer;
    private int apacCachedRemixerSourceMask;
    private int apacDecodeCalls;
    private long apacDecodeMaxNanos;
    private long apacDecodeNanos;
    private SpatialAudioDecoderSession apacDecoder;
    private AudioFormat apacLiveFormat;
    private byte[] apacMonoExpandBuf;
    private final StereoResampler441To48 apacResampler441To48;
    private final ApacDecodeRetry apacRetry;
    private final PcmSignalMeter apacSignal;
    private final SoundCheckGainProcessor apacSoundCheck;
    private int apacStereoUpmixLimit;
    private PcmUpmixerSession apacStereoUpmixer;
    private final Context appContext;
    private Integer appliedNavigationAttenuationDb;
    private Function0<Unit> assistantFinishCallback;
    private volatile long assistantFinishDeadlineNs;
    private final PcmSignalMeter assistantSignal;
    private boolean assistantUsesVoiceCommunicationOutput;
    private boolean assistantVoiceLogged;
    private final AudioFocusCoordinator audioFocusCoordinator;
    private final boolean audioFocusEnabled;
    private AudioBufferProgress bufferProgress;
    private int bytesPerSecond;
    private Method cachedCleanBassMethod;
    private volatile String cachedRouteChannelCounts;
    private volatile String cachedRouteChannelMasks;
    private volatile int cachedRouteId;
    private volatile int cachedRouteType;
    private Method cachedSoftLimiterMethod;
    private PcmChannelRemixer channelRemixer;
    private MediaClockTrim clockTrim;
    private MediaCodec codec;
    private final MediaCodec.BufferInfo codecBufferInfo;
    private long codecOpMaxNanos;
    private long codecOpNanos;
    private int codecWindowOutputs;
    private int deadTrackRecoveries;
    private final boolean decodedGeometryRequired;
    private int decoderOutputReports;
    private int decoderUnavailablePackets;
    private String diagnosticStage;
    private int dolbyInputFailures;
    private boolean dolbyInputSyncVerified;
    private boolean dolbyJocVerified;
    private MusicOutputSelection dolbyOutput;
    private final PcmSignalMeter dolbySignal;
    private int droppedAtLastTrim;
    private boolean droppedPacketsLogged;
    private boolean echoClockReported;
    private boolean echoHardwareClockReported;
    private final EchoPlayoutClock echoPlayoutClock;
    private final EchoReference echoReference;
    private final AudioTimestamp echoTimestamp;
    private volatile long estimatedOutputLatencyMs;
    private boolean fadeApplied;
    private final EchoPlayoutClock farEndPlayoutClock;
    private volatile FarEndPlayoutWindow farEndPlayoutWindow;
    private boolean firstAacPayloadLogged;
    private boolean firstInputQueuedLogged;
    private boolean firstOpusInvalidPacketLogged;
    private boolean firstPcmLogged;
    private final AudioFormat format;
    private int frameBytes;
    private final long generation;
    private int headAtPlaybackStart;
    private int inputDropped;
    private int inputQueued;
    private int invalidOpusPackets;
    private int lagRecoveryReports;
    private int lastApacExpansionMask;
    private int lastApacExpansionRoute;
    private final AtomicLong lastArrivalNs;
    private Boolean lastCleanBassApplied;
    private Object lastCleanBassTarget;
    private long lastDeadTrackRecoveryNs;
    private String lastDecoderOutputMetadata;
    private long lastMediaSpeechAudibleFrame;
    private long lastNavigationAudibleFrame;
    private boolean lastNavigationBlockAudible;
    private long lastPcmWriteNs;
    private Long lastPlaybackHeadFrames;
    private Boolean lastSoftLimiterApplied;
    private Object lastSoftLimiterTarget;
    private long lastTrimRecoveryReportNs;
    private Integer lastWriteErrorCode;
    private ReentrantLock lifecycleLock;
    private final Handler mainHandler;
    private volatile AudioChannel mappedChannel;
    private final AtomicLong maxArrivalGapMs;
    private long maxWriteMs;
    private final int mediaBufferMillis;
    private MediaBusLayouts mediaBusLayouts;
    private final int mediaChannel;
    private final MediaPacketLagGuard mediaLagGuard;
    private volatile long mediaSpeechSilenceDeadlineNs;
    private final PcmSignalMeter multichannelPcmSignal;
    private PcmUpmixerSession musicSurround;
    private boolean musicSurroundEnabled;
    private volatile int navigationAttenuationDb;
    private final int navigationChannel;
    private boolean navigationFocusPlayback;
    private boolean navigationHasAudiblePcm;
    private final NavigationPlaybackTracker.Token navigationPlaybackToken;
    private final int navigationStreamType;
    private volatile int newestRtpSample;
    private long nextMediaRoutedSpeechStatusNs;
    private boolean nonBlockingMusicWrites;
    private final Function0<Unit> onFirstMediaPcm;
    private final Function0<Unit> onNavigationAudioData;
    private final Function0<Unit> onNavigationPlaybackEnded;
    private final Function1<Long, Unit> onNavigationPlaybackProgress;
    private volatile Function2<? super Long, ? super Boolean, Unit> onNavigationPlaybackProgressAudible;
    private final Function0<Unit> onNavigationPlaybackStarted;
    private volatile Function0<Unit> onReleased;
    private volatile Function0<Unit> onRoutedToEarpiece;
    private volatile Function1<? super String, Unit> onTrackReleasing;
    private int outputBuffers;
    private MusicSurroundLayout outputLayout;
    private final AtomicInteger packetsDropped;
    private final AtomicInteger packetsDroppedTotal;
    private final AtomicInteger packetsReceived;
    private int partialWritesThisWindow;
    private byte[] pcm;
    private int pcmChannelMask;
    private int pcmChannels;
    private AudioPacket pendingAacPacket;
    private volatile boolean playbackStarted;
    private MusicPcmInsert postMixInsert;
    private MusicPcmInsert preMixInsert;
    private int prebufferBytes;
    private final LinkedBlockingQueue<AudioPacket> queue;
    private int queueFullReportCount;
    private int rebufferCount;
    private int rebufferPauseReportCount;
    private int rebufferRecoverReportCount;
    private long recoveredAtNs;
    private final Function1<String, Unit> report;
    private volatile boolean requestedMusicSurround;
    private volatile boolean requestedMusicSurroundCleanBass;
    private volatile MusicSurroundLevels requestedMusicSurroundLevels;
    private volatile boolean requestedMusicSurroundSoftLimiter;
    private AudioRouting.OnRoutingChangedListener routingListener;
    private volatile boolean running;
    private int softUnderrunCount;
    private int softUnderrunReportCount;
    private long softUnderrunWindowStartNs;
    private int softUnderrunsInWindow;
    private SoftwareOpusDecoder softwareOpusDecoder;
    private final boolean speakerphoneCall;
    private final Object startLock;
    private int startThresholdBytes;
    private volatile boolean started;
    private int statsLastUnderruns;
    private long statsWindowStartNs;
    private volatile long stoppedNs;
    private final Thread thread;
    private long totalWrittenFrames;
    private AudioTrack track;
    private AudioAttributes trackAttributes;
    private int trimLastUnderruns;
    private int underrunsAtPlaybackStart;
    private int upmixCalls;
    private long upmixMaxNanos;
    private long upmixNanos;
    private MusicOutputSelection upmixOutput;
    private final VoiceFilter voiceFilter;
    private int writeErrorsThisWindow;
    private long writtenFramesThisWindow;
    private int zeroWritesThisWindow;
    private static final Companion Companion = new Companion(null);
    private static final Set<Integer> MAIN_MEDIA_STREAMS = SetsKt.setOf(new Integer[]{100, Integer.valueOf(AudioChannelMapper.STREAM_TYPE_MAIN_HIGH_AUDIO), 103});
    private static final AtomicLong NEXT_GENERATION = new AtomicLong();
    private static final String[] SOFTWARE_AAC_DECODERS = {"c2.android.aac.decoder", "OMX.google.aac.decoder"};

    /* JADX INFO: compiled from: AudioRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[AudioCodecKind.values().length];
            try {
                iArr[AudioCodecKind.AAC_LC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AudioCodecKind.OPUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AudioCodecKind.LPCM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AudioCodecKind.APAC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AudioCodecKind.AC3.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AudioCodecKind.EAC3.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AudioCodecKind.EAC3_JOC.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AudioChannel.values().length];
            try {
                iArr2[AudioChannel.MEDIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AudioChannel.NAVIGATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[AudioChannel.PHONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[AudioChannel.ASSISTANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[AudioContentType.values().length];
            try {
                iArr3[AudioContentType.MUSIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[AudioContentType.SPEECH.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[MusicOutputMode.values().length];
            try {
                iArr4[MusicOutputMode.AUDIO_TRACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[MusicOutputMode.PLAYBACK_ROUTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[MusicOutputMode.MANUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00fe A[PHI: r4
      0x00fe: PHI (r4v62 java.lang.Integer) = (r4v14 java.lang.Integer), (r4v18 java.lang.Integer) binds: [B:21:0x00fc, B:27:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x020e  */
    /* JADX WARN: Multi-variable type inference failed */
    public AudioRenderer(AudioFormat audioFormat, boolean z, boolean z2, int i, int i2, AudioFocusCoordinator audioFocusCoordinator, int i3, int i4, Function1<? super String, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Function0<Unit> function3, Function1<? super Long, Unit> function4, Function0<Unit> function5, boolean z3, EchoReference echoReference, boolean z4, Context context) {
        int iIntValue;
        MediaPacketLagGuard mediaPacketLagGuardFpForSpeech;
        Intrinsics.checkNotNullParameter(audioFormat, "format");
        Intrinsics.checkNotNullParameter(audioFocusCoordinator, "audioFocusCoordinator");
        Intrinsics.checkNotNullParameter(function1, "report");
        Intrinsics.checkNotNullParameter(function0, "onFirstMediaPcm");
        Intrinsics.checkNotNullParameter(function2, "onNavigationAudioData");
        Intrinsics.checkNotNullParameter(function3, "onNavigationPlaybackStarted");
        Intrinsics.checkNotNullParameter(function4, "onNavigationPlaybackProgress");
        Intrinsics.checkNotNullParameter(function5, "onNavigationPlaybackEnded");
        this.format = audioFormat;
        this.advancedAudioChannelMapping = z;
        this.audioFocusEnabled = z2;
        this.mediaChannel = i;
        this.navigationChannel = i2;
        this.audioFocusCoordinator = audioFocusCoordinator;
        this.navigationStreamType = i3;
        this.mediaBufferMillis = i4;
        this.report = function1;
        this.onFirstMediaPcm = function0;
        this.onNavigationAudioData = function2;
        this.onNavigationPlaybackStarted = function3;
        this.onNavigationPlaybackProgress = function4;
        this.onNavigationPlaybackEnded = function5;
        this.speakerphoneCall = z3;
        this.echoReference = echoReference;
        this.appContext = context;
        this.apacRetry = new ApacDecodeRetry();
        this.apacSoundCheck = new SoundCheckGainProcessor(RangesKt.coerceAtLeast(audioFormat.getSampleRate(), 8000));
        this.lastApacExpansionRoute = -1;
        this.apacStereoUpmixLimit = -1;
        this.apacAacTrimQueue = new ArrayDeque<>();
        this.apacResampler441To48 = new StereoResampler441To48();
        this.apacMonoExpandBuf = new byte[0];
        this.apacSignal = audioFormat.getCodec() == AudioCodecKind.APAC ? new PcmSignalMeter() : null;
        this.decodedGeometryRequired = audioFormat.getCodec().getDolby() || (audioFormat.getCodec() == AudioCodecKind.AAC_LC && Intrinsics.areEqual(audioFormat.getAudioType(), "media") && audioFormat.getChannels() > 2);
        this.pcmChannels = RangesKt.coerceAtLeast(audioFormat.getChannels(), 1);
        Integer numValueOf = Integer.valueOf(audioFormat.getChannelMask());
        numValueOf = numValueOf.intValue() == 0 ? null : numValueOf;
        if (numValueOf == null) {
            MusicSurroundLayout musicSurroundLayoutFpOpForChannels = MusicSurroundLayout.INSTANCE.fpOpForChannels(this.pcmChannels);
            numValueOf = musicSurroundLayoutFpOpForChannels != null ? Integer.valueOf(musicSurroundLayoutFpOpForChannels.getMask()) : null;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = numValueOf.intValue();
        }
        this.pcmChannelMask = iIntValue;
        this.dolbySignal = audioFormat.getCodec().getDolby() ? new PcmSignalMeter() : null;
        this.multichannelPcmSignal = (audioFormat.getCodec() == AudioCodecKind.LPCM && Intrinsics.areEqual(audioFormat.getAudioType(), "media") && audioFormat.getChannels() > 2) ? new PcmSignalMeter() : null;
        this.echoPlayoutClock = echoReference != null ? new EchoPlayoutClock(echoReference.getSampleRate()) : null;
        this.farEndPlayoutClock = (echoReference != null || audioFormat.getSampleRate() <= 0) ? null : new EchoPlayoutClock(audioFormat.getSampleRate());
        this.echoTimestamp = new AudioTimestamp();
        this.voiceFilter = (!z4 || audioFormat.getSampleRate() <= 0) ? null : new VoiceFilter(audioFormat.getSampleRate(), this.pcmChannels, 0.0d, 4, null);
        this.navigationPlaybackToken = NavigationPlayback.INSTANCE.open$shared();
        this.queue = new LinkedBlockingQueue<>(MAX_QUEUED_PACKETS);
        String audioType = audioFormat.getAudioType();
        int iHashCode = audioType.hashCode();
        if (iHashCode != -213420651) {
            if (iHashCode != 103772132) {
                if (iHashCode == 783201304 && audioType.equals("telephony")) {
                    mediaPacketLagGuardFpForSpeech = MediaPacketLagGuard.INSTANCE.fpForSpeech(audioFormat.getRtpClockRate());
                }
            } else if (audioType.equals("media")) {
                mediaPacketLagGuardFpForSpeech = new MediaPacketLagGuard(audioFormat.getRtpClockRate(), 0L, 0L, 0L, 0L, 0L, 62, null);
            }
            mediaPacketLagGuardFpForSpeech = null;
        } else if (audioType.equals("speechrecognition")) {
            mediaPacketLagGuardFpForSpeech = MediaPacketLagGuard.INSTANCE.fpForSpeech(audioFormat.getRtpClockRate());
        } else {
            mediaPacketLagGuardFpForSpeech = null;
        }
        this.mediaLagGuard = mediaPacketLagGuardFpForSpeech;
        this.upmixOutput = new MusicOutputSelection(MusicOutputMode.PLAYBACK_ROUTE, 0, 2, null);
        this.dolbyOutput = new MusicOutputSelection(MusicOutputMode.AUDIO_TRACK, 0, 2, null);
        this.running = true;
        this.startLock = new Object();
        this.generation = NEXT_GENERATION.incrementAndGet();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.pcm = new byte[65536];
        this.codecBufferInfo = new MediaCodec.BufferInfo();
        this.adtsHeader = new byte[7];
        this.packetsReceived = new AtomicInteger();
        this.packetsDropped = new AtomicInteger();
        this.packetsDroppedTotal = new AtomicInteger();
        this.lastArrivalNs = new AtomicLong();
        this.maxArrivalGapMs = new AtomicLong();
        this.frameBytes = audioFormat.getChannels() >= 2 ? 4 : 2;
        this.requestedMusicSurroundLevels = MusicSurroundLevels.INSTANCE.getSTANDARD();
        this.requestedMusicSurroundSoftLimiter = true;
        this.assistantSignal = Intrinsics.areEqual(audioFormat.getAudioType(), "speechrecognition") ? new PcmSignalMeter() : null;
        this.outputLayout = audioFormat.getChannels() >= 2 ? MusicSurroundLayout.INSTANCE.fpFetchStereo() : MusicSurroundLayout.INSTANCE.fpFetchMono();
        this.bufferProgress = new AudioBufferProgress(this.frameBytes);
        this.cachedRouteType = -1;
        this.cachedRouteId = -1;
        this.cachedRouteChannelCounts = "unknown";
        this.cachedRouteChannelMasks = "unknown";
        this.diagnosticStage = "starting";
        Thread thread = new Thread(new Runnable() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.run();
            }
        }, "carplay-audio");
        thread.setDaemon(true);
        this.thread = thread;
    }

    public final AudioFormat getFormat() {
        return this.format;
    }

    public /* synthetic */ AudioRenderer(AudioFormat audioFormat, boolean z, boolean z2, int i, int i2, AudioFocusCoordinator audioFocusCoordinator, int i3, int i4, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function1 function4, Function0 function5, boolean z3, EchoReference echoReference, boolean z4, Context context, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(audioFormat, z, z2, i, i2, audioFocusCoordinator, i3, i4, function1, (i5 & 512) != 0 ? new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda28
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i5 & 1024) != 0 ? new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda29
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function2, (i5 & 2048) != 0 ? new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda30
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function3, (i5 & OpusEncoder.MAX_INPUT_BYTES) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda31
            public final Object invoke(Object obj) {
                return AudioRenderer._init_$lambda$3(((Long) obj).longValue());
            }
        } : function4, (i5 & 8192) != 0 ? new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda32
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function5, (i5 & 16384) != 0 ? false : z3, (32768 & i5) != 0 ? null : echoReference, (65536 & i5) != 0 ? false : z4, (i5 & 131072) != 0 ? null : context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(long j) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AudioRenderer.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioRenderer$AudioPacket;", "", "rtp", "", "sample", "", "arrivedNs", "", "<init>", "([BIJ)V", "getRtp", "()[B", "getSample", "()I", "getArrivedNs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    static final /* data */ class AudioPacket {
        private final long arrivedNs;
        private final byte[] rtp;
        private final int sample;

        public static /* synthetic */ AudioPacket copy$default(AudioPacket audioPacket, byte[] bArr, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bArr = audioPacket.rtp;
            }
            if ((i2 & 2) != 0) {
                i = audioPacket.sample;
            }
            if ((i2 & 4) != 0) {
                j = audioPacket.arrivedNs;
            }
            return audioPacket.copy(bArr, i, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getRtp() {
            return this.rtp;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSample() {
            return this.sample;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getArrivedNs() {
            return this.arrivedNs;
        }

        public final AudioPacket copy(byte[] rtp, int sample, long arrivedNs) {
            Intrinsics.checkNotNullParameter(rtp, "rtp");
            return new AudioPacket(rtp, sample, arrivedNs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioPacket)) {
                return false;
            }
            AudioPacket audioPacket = (AudioPacket) other;
            return Intrinsics.areEqual(this.rtp, audioPacket.rtp) && this.sample == audioPacket.sample && this.arrivedNs == audioPacket.arrivedNs;
        }

        public int hashCode() {
            return (((Arrays.hashCode(this.rtp) * 31) + Integer.hashCode(this.sample)) * 31) + Long.hashCode(this.arrivedNs);
        }

        public String toString() {
            return "AudioPacket(rtp=" + Arrays.toString(this.rtp) + ", sample=" + this.sample + ", arrivedNs=" + this.arrivedNs + ")";
        }

        public AudioPacket(byte[] bArr, int i, long j) {
            Intrinsics.checkNotNullParameter(bArr, "rtp");
            this.rtp = bArr;
            this.sample = i;
            this.arrivedNs = j;
        }

        public final long fpFetchArrivedNs() {
            return this.arrivedNs;
        }

        public final int fpFetchSample() {
            return this.sample;
        }

        public final byte[] getRtp() {
            return this.rtp;
        }
    }

    /* JADX INFO: renamed from: getFarEndPlayoutWindow$shared, reason: from getter */
    public final FarEndPlayoutWindow getFarEndPlayoutWindow() {
        return this.farEndPlayoutWindow;
    }

    public final void setFarEndPlayoutWindow$shared(FarEndPlayoutWindow farEndPlayoutWindow) {
        this.farEndPlayoutWindow = farEndPlayoutWindow;
    }

    public final long estimatedOutputLatencyMillis() {
        if (this.running && this.playbackStarted) {
            return this.estimatedOutputLatencyMs;
        }
        return 0L;
    }

    private final void fpWireTrackInserts(AudioTrack audioTrack) {
        final Context context = this.appContext;
        boolean z = Intrinsics.areEqual(this.format.getAudioType(), "media") || Intrinsics.areEqual(this.format.getAudioType(), "compatibility");
        boolean z2 = Build.VERSION.SDK_INT >= 29 && audioTrack.isOffloadedPlayback();
        if (context != null && z && this.mappedChannel == AudioChannel.MEDIA && MAIN_MEDIA_STREAMS.contains(Integer.valueOf(this.format.getPayloadType())) && audioTrack.getAudioFormat() == 2 && !z2) {
            this.preMixInsert = new MusicPcmInsert(new Function2() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda19
                public final Object invoke(Object obj, Object obj2) {
                    return AudioRenderer.bindMusicInserts$lambda$8(context, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
            final MusicPcmInsert musicPcmInsert = new MusicPcmInsert(new Function2() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda20
                public final Object invoke(Object obj, Object obj2) {
                    return AudioRenderer.bindMusicInserts$lambda$9(context, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
            musicPcmInsert.fpAssignOnDiag(new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda21
                public final Object invoke(Object obj) {
                    return AudioRenderer.bindMusicInserts$lambda$12$lambda$11(musicPcmInsert, this, (String) obj);
                }
            });
            this.postMixInsert = musicPcmInsert;
            return;
        }
        if (z) {
            try {
                Result.Companion companion = Result.Companion;
                AudioRenderer audioRenderer = this;
                Function1<String, Unit> function1 = this.report;
                boolean z3 = context != null;
                function1.invoke("Audio: music inserts skipped hasApp=" + z3 + " audioType=" + this.format.getAudioType() + " channel=" + this.mappedChannel + " payloadType=" + this.format.getPayloadType() + " enc=" + audioTrack.getAudioFormat() + " offload=" + z2);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List bindMusicInserts$lambda$8(Context context, int i, int i2) {
        return PluginRegistry.INSTANCE.createMusicPreMixProcessors(context, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List bindMusicInserts$lambda$9(Context context, int i, int i2) {
        return PluginRegistry.INSTANCE.createGenericPcmProcessors(context, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindMusicInserts$lambda$12$lambda$11(MusicPcmInsert musicPcmInsert, AudioRenderer audioRenderer, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        try {
            Result.Companion companion = Result.Companion;
            audioRenderer.report.invoke(str);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    private final void fpShutTrackTrack(AudioTrack audioTrack) {
        MusicPcmInsert musicPcmInsert = this.preMixInsert;
        if (musicPcmInsert != null) {
            musicPcmInsert.close();
        }
        MusicPcmInsert musicPcmInsert2 = this.postMixInsert;
        if (musicPcmInsert2 != null) {
            musicPcmInsert2.close();
        }
        this.preMixInsert = null;
        this.postMixInsert = null;
        AudioOutputCapabilities.INSTANCE.trackClosed$shared(audioTrack);
    }

    private final int fpFetchPrebufferEmitBytes() {
        return RangesKt.coerceAtLeast(2048 / this.frameBytes, 1) * this.frameBytes;
    }

    public final Function0<Unit> fpFetchOnRoutedToEarpiece() {
        return this.onRoutedToEarpiece;
    }

    public final void setOnRoutedToEarpiece(Function0<Unit> function0) {
        this.onRoutedToEarpiece = function0;
    }

    public final Function0<Unit> fpFetchOnReleased() {
        return this.onReleased;
    }

    public final void setOnReleased(Function0<Unit> function0) {
        this.onReleased = function0;
    }

    public final Function2<Long, Boolean, Unit> fpFetchOnNavPlaybackProgressAudible() {
        return this.onNavigationPlaybackProgressAudible;
    }

    public final void setOnNavigationPlaybackProgressAudible(Function2<? super Long, ? super Boolean, Unit> function2) {
        this.onNavigationPlaybackProgressAudible = function2;
    }

    public final Function1<String, Unit> fpFetchOnTrackReleasing() {
        return this.onTrackReleasing;
    }

    public final void setOnTrackReleasing(Function1<? super String, Unit> function1) {
        this.onTrackReleasing = function1;
    }

    private final void fpPatchCachedCourse(AudioDeviceInfo audioDeviceInfo) {
        if (audioDeviceInfo == null) {
            return;
        }
        this.cachedRouteType = audioDeviceInfo.getType();
        this.cachedRouteId = audioDeviceInfo.getId();
        int[] channelCounts = audioDeviceInfo.getChannelCounts();
        Intrinsics.checkNotNullExpressionValue(channelCounts, "getChannelCounts(...)");
        String strJoinToString$default = ArraysKt.joinToString$default(channelCounts, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = "unknown";
        }
        this.cachedRouteChannelCounts = strJoinToString$default;
        int[] channelMasks = audioDeviceInfo.getChannelMasks();
        Intrinsics.checkNotNullExpressionValue(channelMasks, "getChannelMasks(...)");
        String strJoinToString$default2 = ArraysKt.joinToString$default(channelMasks, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        this.cachedRouteChannelMasks = strJoinToString$default2.length() != 0 ? strJoinToString$default2 : "unknown";
    }

    /* JADX INFO: renamed from: getAcceptingPackets$shared, reason: from getter */
    public final boolean getRunning() {
        return this.running;
    }

    /* JADX INFO: renamed from: getStoppedNs$shared, reason: from getter */
    public final long getStoppedNs() {
        return this.stoppedNs;
    }

    public final void start() {
        synchronized (this.startLock) {
            if (this.running && !this.started) {
                this.started = true;
                this.thread.start();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void submit(byte[] rtp, int sample) {
        int i;
        int iRecover;
        Intrinsics.checkNotNullParameter(rtp, "rtp");
        if (this.running && this.assistantFinishDeadlineNs == 0) {
            if (this.running && this.mappedChannel == AudioChannel.NAVIGATION && !this.playbackStarted) {
                this.onNavigationAudioData.invoke();
            }
            long jNanoTime = System.nanoTime();
            if (this.started) {
                this.packetsReceived.incrementAndGet();
                long andSet = this.lastArrivalNs.getAndSet(jNanoTime);
                if (andSet != 0) {
                    this.maxArrivalGapMs.accumulateAndGet((jNanoTime - andSet) / 1000000, new LongBinaryOperator() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda3
                        @Override // java.util.function.LongBinaryOperator
                        public final long applyAsLong(long j, long j2) {
                            return Math.max(j, j2);
                        }
                    });
                }
                this.newestRtpSample = sample;
                MediaPacketLagGuard mediaPacketLagGuard = this.mediaLagGuard;
                if (mediaPacketLagGuard != null) {
                    i = sample;
                    iRecover = mediaPacketLagGuard.recover(this.queue, i, new PropertyReference1Impl() { // from class: com.shilapi.xcertplay.media.AudioRenderer$submit$removed$1
                        public Object get(Object obj) {
                            return Integer.valueOf(((AudioRenderer.AudioPacket) obj).fpFetchSample());
                        }
                    }, jNanoTime);
                } else {
                    i = sample;
                    iRecover = 0;
                }
                if (iRecover > 0) {
                    this.packetsDropped.addAndGet(iRecover);
                    this.packetsDroppedTotal.addAndGet(iRecover);
                    int i2 = this.lagRecoveryReports;
                    if (i2 < 5) {
                        this.lagRecoveryReports = i2 + 1;
                        this.report.invoke("Audio: stale media packet backlog recovered audioType=" + this.format.getAudioType() + " packetsDiscarded=" + iRecover + " remaining=" + this.queue.size());
                    }
                }
            } else {
                i = sample;
            }
            if (this.started && this.queue.offer(new AudioPacket(rtp, i, jNanoTime))) {
                return;
            }
            if (this.started) {
                this.packetsDropped.incrementAndGet();
                this.packetsDroppedTotal.incrementAndGet();
            }
            if (!this.started || this.droppedPacketsLogged) {
                return;
            }
            this.droppedPacketsLogged = true;
            DiagnosticLog.w("xcertplay-usb", "audio queue full; dropping newest packets to bound latency");
            int i3 = this.queueFullReportCount;
            if (i3 < 5) {
                this.queueFullReportCount = i3 + 1;
                this.report.invoke("Audio: queue full audioType=" + this.format.getAudioType() + " count=" + this.queueFullReportCount);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.startLock) {
            this.running = false;
            this.thread.interrupt();
            Unit unit = Unit.INSTANCE;
        }
        NavigationPlayback.INSTANCE.close$shared(this.navigationPlaybackToken);
    }

    public final boolean finishAssistant(Function0<Unit> onReleased) {
        boolean z;
        Intrinsics.checkNotNullParameter(onReleased, "onReleased");
        synchronized (this.startLock) {
            if (this.running && this.started && this.assistantSignal != null && this.assistantFinishDeadlineNs == 0) {
                this.assistantFinishCallback = onReleased;
                this.assistantFinishDeadlineNs = System.nanoTime() + ASSISTANT_DRAIN_TIMEOUT_NS;
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void shortenMediaSpeechDrain() {
        if (this.format.getSpeechUsesMediaOutput()) {
            synchronized (this.startLock) {
                if (this.running && this.assistantFinishDeadlineNs != 0 && this.mediaSpeechSilenceDeadlineNs == 0) {
                    this.mediaSpeechSilenceDeadlineNs = System.nanoTime() + 60000000;
                    Unit unit = Unit.INSTANCE;
                    try {
                        Result.Companion companion = Result.Companion;
                        AudioRenderer audioRenderer = this;
                        this.report.invoke("Audio: media speech handoff first-media-pcm silenceWaitMs=60");
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    }

    public final void routeAssistantToVoiceCommunication() {
        this.assistantUsesVoiceCommunicationOutput = true;
    }

    public final void configureMusicOutput(MediaBusLayouts layouts, boolean nonBlockingWrites, MusicOutputSelection upmixOutput, MusicOutputSelection dolbyOutput) {
        Intrinsics.checkNotNullParameter(layouts, "layouts");
        Intrinsics.checkNotNullParameter(upmixOutput, "upmixOutput");
        Intrinsics.checkNotNullParameter(dolbyOutput, "dolbyOutput");
        this.nonBlockingMusicWrites = nonBlockingWrites;
        this.mediaBusLayouts = layouts;
        this.upmixOutput = upmixOutput;
        this.dolbyOutput = dolbyOutput;
    }

    public final void configureLifecycleLock(ReentrantLock lock) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.lifecycleLock = lock;
    }

    private final void fpGuardRunning() throws InterruptedException {
        if (!this.running || Thread.currentThread().isInterrupted()) {
            throw new InterruptedException("audio renderer stopped");
        }
    }

    private final void lifecycle(String event) {
        try {
            Result.Companion companion = Result.Companion;
            AudioRenderer audioRenderer = this;
            this.report.invoke("Audio lifecycle: type=" + this.format.getPayloadType() + " audioType=" + this.format.getAudioType() + " generation=" + this.generation + " event=" + event);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:179:0x0332 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:211:0x039a A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:214:0x03a6 A[Catch: all -> 0x03af, DONT_GENERATE, TryCatch #11 {all -> 0x03af, blocks: (B:212:0x03a0, B:214:0x03a6, B:215:0x03ab), top: B:253:0x03a0 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x03bb A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:251:0x036b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x018c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x017b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0112 A[Catch: LinkageError -> 0x0220, Exception -> 0x0222, InterruptedException -> 0x02d6, all -> 0x0366, TryCatch #5 {all -> 0x0366, blocks: (B:13:0x0030, B:22:0x00d9, B:23:0x00e7, B:24:0x00ea, B:96:0x021c, B:97:0x021f, B:25:0x00ee, B:26:0x00f4, B:27:0x00fa, B:28:0x0100, B:29:0x0106, B:30:0x010b, B:32:0x0112, B:33:0x011c, B:35:0x0120, B:37:0x0131, B:40:0x0137, B:50:0x0165, B:52:0x0175, B:54:0x017b, B:41:0x013b, B:43:0x0149, B:44:0x014c, B:46:0x0154, B:48:0x015e, B:49:0x0162, B:106:0x022b, B:108:0x022f, B:109:0x0235, B:112:0x0238, B:114:0x023c, B:156:0x02d6, B:21:0x00d0), top: B:246:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0120 A[Catch: LinkageError -> 0x0220, Exception -> 0x0222, InterruptedException -> 0x02d6, all -> 0x0366, TryCatch #5 {all -> 0x0366, blocks: (B:13:0x0030, B:22:0x00d9, B:23:0x00e7, B:24:0x00ea, B:96:0x021c, B:97:0x021f, B:25:0x00ee, B:26:0x00f4, B:27:0x00fa, B:28:0x0100, B:29:0x0106, B:30:0x010b, B:32:0x0112, B:33:0x011c, B:35:0x0120, B:37:0x0131, B:40:0x0137, B:50:0x0165, B:52:0x0175, B:54:0x017b, B:41:0x013b, B:43:0x0149, B:44:0x014c, B:46:0x0154, B:48:0x015e, B:49:0x0162, B:106:0x022b, B:108:0x022f, B:109:0x0235, B:112:0x0238, B:114:0x023c, B:156:0x02d6, B:21:0x00d0), top: B:246:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0131 A[Catch: LinkageError -> 0x0220, Exception -> 0x0222, InterruptedException -> 0x02d6, all -> 0x0366, TryCatch #5 {all -> 0x0366, blocks: (B:13:0x0030, B:22:0x00d9, B:23:0x00e7, B:24:0x00ea, B:96:0x021c, B:97:0x021f, B:25:0x00ee, B:26:0x00f4, B:27:0x00fa, B:28:0x0100, B:29:0x0106, B:30:0x010b, B:32:0x0112, B:33:0x011c, B:35:0x0120, B:37:0x0131, B:40:0x0137, B:50:0x0165, B:52:0x0175, B:54:0x017b, B:41:0x013b, B:43:0x0149, B:44:0x014c, B:46:0x0154, B:48:0x015e, B:49:0x0162, B:106:0x022b, B:108:0x022f, B:109:0x0235, B:112:0x0238, B:114:0x023c, B:156:0x02d6, B:21:0x00d0), top: B:246:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0134  */
    /* JADX WARN: Code duplicated, block: B:40:0x0137 A[Catch: LinkageError -> 0x0220, Exception -> 0x0222, InterruptedException -> 0x02d6, all -> 0x0366, TryCatch #5 {all -> 0x0366, blocks: (B:13:0x0030, B:22:0x00d9, B:23:0x00e7, B:24:0x00ea, B:96:0x021c, B:97:0x021f, B:25:0x00ee, B:26:0x00f4, B:27:0x00fa, B:28:0x0100, B:29:0x0106, B:30:0x010b, B:32:0x0112, B:33:0x011c, B:35:0x0120, B:37:0x0131, B:40:0x0137, B:50:0x0165, B:52:0x0175, B:54:0x017b, B:41:0x013b, B:43:0x0149, B:44:0x014c, B:46:0x0154, B:48:0x015e, B:49:0x0162, B:106:0x022b, B:108:0x022f, B:109:0x0235, B:112:0x0238, B:114:0x023c, B:156:0x02d6, B:21:0x00d0), top: B:246:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x013b A[Catch: LinkageError -> 0x0220, Exception -> 0x0222, InterruptedException -> 0x02d6, all -> 0x0366, TryCatch #5 {all -> 0x0366, blocks: (B:13:0x0030, B:22:0x00d9, B:23:0x00e7, B:24:0x00ea, B:96:0x021c, B:97:0x021f, B:25:0x00ee, B:26:0x00f4, B:27:0x00fa, B:28:0x0100, B:29:0x0106, B:30:0x010b, B:32:0x0112, B:33:0x011c, B:35:0x0120, B:37:0x0131, B:40:0x0137, B:50:0x0165, B:52:0x0175, B:54:0x017b, B:41:0x013b, B:43:0x0149, B:44:0x014c, B:46:0x0154, B:48:0x015e, B:49:0x0162, B:106:0x022b, B:108:0x022f, B:109:0x0235, B:112:0x0238, B:114:0x023c, B:156:0x02d6, B:21:0x00d0), top: B:246:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0149 A[Catch: LinkageError -> 0x0220, Exception -> 0x0222, InterruptedException -> 0x02d6, all -> 0x0366, TryCatch #5 {all -> 0x0366, blocks: (B:13:0x0030, B:22:0x00d9, B:23:0x00e7, B:24:0x00ea, B:96:0x021c, B:97:0x021f, B:25:0x00ee, B:26:0x00f4, B:27:0x00fa, B:28:0x0100, B:29:0x0106, B:30:0x010b, B:32:0x0112, B:33:0x011c, B:35:0x0120, B:37:0x0131, B:40:0x0137, B:50:0x0165, B:52:0x0175, B:54:0x017b, B:41:0x013b, B:43:0x0149, B:44:0x014c, B:46:0x0154, B:48:0x015e, B:49:0x0162, B:106:0x022b, B:108:0x022f, B:109:0x0235, B:112:0x0238, B:114:0x023c, B:156:0x02d6, B:21:0x00d0), top: B:246:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0154 A[Catch: LinkageError -> 0x0220, Exception -> 0x0222, InterruptedException -> 0x02d6, all -> 0x0366, TryCatch #5 {all -> 0x0366, blocks: (B:13:0x0030, B:22:0x00d9, B:23:0x00e7, B:24:0x00ea, B:96:0x021c, B:97:0x021f, B:25:0x00ee, B:26:0x00f4, B:27:0x00fa, B:28:0x0100, B:29:0x0106, B:30:0x010b, B:32:0x0112, B:33:0x011c, B:35:0x0120, B:37:0x0131, B:40:0x0137, B:50:0x0165, B:52:0x0175, B:54:0x017b, B:41:0x013b, B:43:0x0149, B:44:0x014c, B:46:0x0154, B:48:0x015e, B:49:0x0162, B:106:0x022b, B:108:0x022f, B:109:0x0235, B:112:0x0238, B:114:0x023c, B:156:0x02d6, B:21:0x00d0), top: B:246:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x015e A[Catch: LinkageError -> 0x0220, Exception -> 0x0222, InterruptedException -> 0x02d6, all -> 0x0366, TryCatch #5 {all -> 0x0366, blocks: (B:13:0x0030, B:22:0x00d9, B:23:0x00e7, B:24:0x00ea, B:96:0x021c, B:97:0x021f, B:25:0x00ee, B:26:0x00f4, B:27:0x00fa, B:28:0x0100, B:29:0x0106, B:30:0x010b, B:32:0x0112, B:33:0x011c, B:35:0x0120, B:37:0x0131, B:40:0x0137, B:50:0x0165, B:52:0x0175, B:54:0x017b, B:41:0x013b, B:43:0x0149, B:44:0x014c, B:46:0x0154, B:48:0x015e, B:49:0x0162, B:106:0x022b, B:108:0x022f, B:109:0x0235, B:112:0x0238, B:114:0x023c, B:156:0x02d6, B:21:0x00d0), top: B:246:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0162 A[Catch: LinkageError -> 0x0220, Exception -> 0x0222, InterruptedException -> 0x02d6, all -> 0x0366, TryCatch #5 {all -> 0x0366, blocks: (B:13:0x0030, B:22:0x00d9, B:23:0x00e7, B:24:0x00ea, B:96:0x021c, B:97:0x021f, B:25:0x00ee, B:26:0x00f4, B:27:0x00fa, B:28:0x0100, B:29:0x0106, B:30:0x010b, B:32:0x0112, B:33:0x011c, B:35:0x0120, B:37:0x0131, B:40:0x0137, B:50:0x0165, B:52:0x0175, B:54:0x017b, B:41:0x013b, B:43:0x0149, B:44:0x014c, B:46:0x0154, B:48:0x015e, B:49:0x0162, B:106:0x022b, B:108:0x022f, B:109:0x0235, B:112:0x0238, B:114:0x023c, B:156:0x02d6, B:21:0x00d0), top: B:246:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0175 A[Catch: LinkageError -> 0x0220, Exception -> 0x0222, InterruptedException -> 0x02d6, all -> 0x0366, TryCatch #5 {all -> 0x0366, blocks: (B:13:0x0030, B:22:0x00d9, B:23:0x00e7, B:24:0x00ea, B:96:0x021c, B:97:0x021f, B:25:0x00ee, B:26:0x00f4, B:27:0x00fa, B:28:0x0100, B:29:0x0106, B:30:0x010b, B:32:0x0112, B:33:0x011c, B:35:0x0120, B:37:0x0131, B:40:0x0137, B:50:0x0165, B:52:0x0175, B:54:0x017b, B:41:0x013b, B:43:0x0149, B:44:0x014c, B:46:0x0154, B:48:0x015e, B:49:0x0162, B:106:0x022b, B:108:0x022f, B:109:0x0235, B:112:0x0238, B:114:0x023c, B:156:0x02d6, B:21:0x00d0), top: B:246:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01be  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cd A[Catch: all -> 0x01d8, TryCatch #27 {all -> 0x01d8, blocks: (B:68:0x01c4, B:70:0x01cd, B:72:0x01d4), top: B:275:0x01c4 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01d3  */
    public final void run() throws Throwable {
        Throwable th;
        boolean z;
        Function0<Unit> function0;
        Unit unit;
        Function0<Unit> function1;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        Function0<Unit> function2;
        Unit unit5;
        MediaCodec mediaCodec;
        AudioPacket audioPacketPoll;
        MediaCodec mediaCodec2;
        try {
            Result.Companion companion = Result.Companion;
            AudioRenderer audioRenderer = this;
            Process.setThreadPriority(-19);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        ReentrantLock reentrantLock = this.lifecycleLock;
        try {
            try {
                fpGuardRunning();
                if (reentrantLock != null) {
                    lifecycle("waiting-for-previous-release");
                    reentrantLock.lockInterruptibly();
                    z = true;
                } else {
                    z = false;
                }
                try {
                    fpGuardRunning();
                    lifecycle("initializing");
                    this.musicSurroundEnabled = this.requestedMusicSurround;
                    try {
                        Result.Companion companion3 = Result.Companion;
                        AudioRenderer audioRenderer2 = this;
                        Function1<String, Unit> function3 = this.report;
                        int i = Build.VERSION.SDK_INT;
                        int payloadType = this.format.getPayloadType();
                        String audioType = this.format.getAudioType();
                        AudioCodecKind codec = this.format.getCodec();
                        int sampleRate = this.format.getSampleRate();
                        int channels = this.format.getChannels();
                        String str = this.advancedAudioChannelMapping ? "automotive" : "mobile";
                        function3.invoke("Audio: starting api=" + i + " type=" + payloadType + " audioType=" + audioType + " codec=" + codec + " rate=" + sampleRate + " channels=" + channels + " mapping=" + str + " mediaChannel=" + this.mediaChannel + " navigationChannel=" + this.navigationChannel + " focus=" + this.audioFocusEnabled);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion4 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    switch (WhenMappings.$EnumSwitchMapping$0[this.format.getCodec().ordinal()]) {
                        case 1:
                            configureCodec("audio/mp4a-latm");
                            fpGuardRunning();
                            if (!this.decodedGeometryRequired) {
                                fpSpawnTrack();
                                this.diagnosticStage = "focus";
                                requestAudioFocus();
                            }
                            while (this.running) {
                                fpCommitNavAttenuation();
                                this.diagnosticStage = "packet";
                                if (this.format.getCodec() == AudioCodecKind.AAC_LC) {
                                    mediaCodec = this.codec;
                                } else {
                                    mediaCodec = null;
                                }
                                if (mediaCodec != null) {
                                    fpOpPumpAacPipeline(mediaCodec);
                                } else {
                                    audioPacketPoll = this.queue.poll(10L, TimeUnit.MILLISECONDS);
                                    if (audioPacketPoll != null) {
                                        handle(audioPacketPoll);
                                    }
                                    this.diagnosticStage = "decoder-output";
                                    mediaCodec2 = this.codec;
                                    if (mediaCodec2 != null) {
                                        if (this.format.getCodec() == AudioCodecKind.APAC) {
                                            fpOpDrainApacStereoAacCodec(mediaCodec2);
                                        } else {
                                            fpOpDrainCodec(mediaCodec2);
                                        }
                                    }
                                }
                                this.diagnosticStage = "buffer-maintenance";
                                long jNanoTime = System.nanoTime();
                                if (this.assistantFinishDeadlineNs == 0 && fpAssistantOutFinished(jNanoTime)) {
                                    synchronized (this.startLock) {
                                        this.stoppedNs = System.nanoTime();
                                        this.running = false;
                                        function1 = this.assistantFinishCallback;
                                        this.assistantFinishCallback = null;
                                    }
                                    try {
                                        try {
                                            Result.Companion companion5 = Result.Companion;
                                            AudioRenderer audioRenderer3 = this;
                                            fpTraceStatsIfDue(true);
                                            Result.constructor-impl(Unit.INSTANCE);
                                            break;
                                        } catch (Throwable th4) {
                                            Result.Companion companion6 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th4));
                                        }
                                        release();
                                        lifecycle("released");
                                        if (z) {
                                            Intrinsics.checkNotNull(reentrantLock);
                                            reentrantLock.unlock();
                                        }
                                        try {
                                            Result.Companion companion7 = Result.Companion;
                                            AudioRenderer audioRenderer4 = this;
                                            function2 = this.onReleased;
                                            if (function2 != null) {
                                                function2.invoke();
                                                unit5 = Unit.INSTANCE;
                                            } else {
                                                unit5 = null;
                                            }
                                            break;
                                        } catch (Throwable th5) {
                                        }
                                        if (function1 == null) {
                                            return;
                                        }
                                        return;
                                    } finally {
                                        lifecycle("released");
                                        if (z) {
                                            Intrinsics.checkNotNull(reentrantLock);
                                            reentrantLock.unlock();
                                        }
                                        try {
                                            Result.Companion companion8 = Result.Companion;
                                            Function0<Unit> function4 = this.onReleased;
                                            if (function4 != null) {
                                                function4.invoke();
                                                unit4 = Unit.INSTANCE;
                                            } else {
                                                unit4 = null;
                                            }
                                            Result.constructor-impl(unit4);
                                            break;
                                        } catch (Throwable th6) {
                                            Result.Companion companion9 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th6));
                                        }
                                        if (function1 != null) {
                                            function1.invoke();
                                        }
                                    }
                                }
                                fpMaintainPlaybackRing();
                                this.diagnosticStage = "stats";
                                logStatsIfDue$default(this, false, 1, null);
                            }
                            synchronized (this.startLock) {
                                this.stoppedNs = System.nanoTime();
                                this.running = false;
                                function1 = this.assistantFinishCallback;
                                this.assistantFinishCallback = null;
                                Result.Companion companion10 = Result.Companion;
                                AudioRenderer audioRenderer5 = this;
                                fpTraceStatsIfDue(true);
                                Result.constructor-impl(Unit.INSTANCE);
                                release();
                                lifecycle("released");
                                if (z) {
                                    Intrinsics.checkNotNull(reentrantLock);
                                    reentrantLock.unlock();
                                }
                                Result.Companion companion11 = Result.Companion;
                                AudioRenderer audioRenderer6 = this;
                                function2 = this.onReleased;
                                if (function2 != null) {
                                    function2.invoke();
                                    unit5 = Unit.INSTANCE;
                                } else {
                                    unit5 = null;
                                }
                                if (function1 == null) {
                                    return;
                                }
                                return;
                            }
                        case 2:
                            configureCodec("audio/opus");
                            fpGuardRunning();
                            if (!this.decodedGeometryRequired) {
                                fpSpawnTrack();
                                this.diagnosticStage = "focus";
                                requestAudioFocus();
                            }
                            while (this.running) {
                                fpCommitNavAttenuation();
                                this.diagnosticStage = "packet";
                                if (this.format.getCodec() == AudioCodecKind.AAC_LC) {
                                    mediaCodec = this.codec;
                                } else {
                                    mediaCodec = null;
                                }
                                if (mediaCodec != null) {
                                    fpOpPumpAacPipeline(mediaCodec);
                                } else {
                                    audioPacketPoll = this.queue.poll(10L, TimeUnit.MILLISECONDS);
                                    if (audioPacketPoll != null) {
                                        handle(audioPacketPoll);
                                    }
                                    this.diagnosticStage = "decoder-output";
                                    mediaCodec2 = this.codec;
                                    if (mediaCodec2 != null) {
                                        if (this.format.getCodec() == AudioCodecKind.APAC) {
                                            fpOpDrainApacStereoAacCodec(mediaCodec2);
                                        } else {
                                            fpOpDrainCodec(mediaCodec2);
                                        }
                                    }
                                }
                                this.diagnosticStage = "buffer-maintenance";
                                long jNanoTime2 = System.nanoTime();
                                if (this.assistantFinishDeadlineNs == 0) {
                                }
                                fpMaintainPlaybackRing();
                                this.diagnosticStage = "stats";
                                logStatsIfDue$default(this, false, 1, null);
                            }
                            synchronized (this.startLock) {
                                this.stoppedNs = System.nanoTime();
                                this.running = false;
                                function1 = this.assistantFinishCallback;
                                this.assistantFinishCallback = null;
                                Result.Companion companion12 = Result.Companion;
                                AudioRenderer audioRenderer7 = this;
                                fpTraceStatsIfDue(true);
                                Result.constructor-impl(Unit.INSTANCE);
                                release();
                                lifecycle("released");
                                if (z) {
                                    Intrinsics.checkNotNull(reentrantLock);
                                    reentrantLock.unlock();
                                }
                                Result.Companion companion13 = Result.Companion;
                                AudioRenderer audioRenderer8 = this;
                                function2 = this.onReleased;
                                if (function2 != null) {
                                    function2.invoke();
                                    unit5 = Unit.INSTANCE;
                                } else {
                                    unit5 = null;
                                }
                                if (function1 == null) {
                                    return;
                                }
                                return;
                            }
                        case 3:
                        case 4:
                            fpGuardRunning();
                            if (!this.decodedGeometryRequired) {
                                fpSpawnTrack();
                                this.diagnosticStage = "focus";
                                requestAudioFocus();
                            }
                            while (this.running) {
                                fpCommitNavAttenuation();
                                this.diagnosticStage = "packet";
                                if (this.format.getCodec() == AudioCodecKind.AAC_LC) {
                                    mediaCodec = this.codec;
                                } else {
                                    mediaCodec = null;
                                }
                                if (mediaCodec != null) {
                                    fpOpPumpAacPipeline(mediaCodec);
                                } else {
                                    audioPacketPoll = this.queue.poll(10L, TimeUnit.MILLISECONDS);
                                    if (audioPacketPoll != null) {
                                        handle(audioPacketPoll);
                                    }
                                    this.diagnosticStage = "decoder-output";
                                    mediaCodec2 = this.codec;
                                    if (mediaCodec2 != null) {
                                        if (this.format.getCodec() == AudioCodecKind.APAC) {
                                            fpOpDrainApacStereoAacCodec(mediaCodec2);
                                        } else {
                                            fpOpDrainCodec(mediaCodec2);
                                        }
                                    }
                                }
                                this.diagnosticStage = "buffer-maintenance";
                                long jNanoTime3 = System.nanoTime();
                                if (this.assistantFinishDeadlineNs == 0) {
                                }
                                fpMaintainPlaybackRing();
                                this.diagnosticStage = "stats";
                                logStatsIfDue$default(this, false, 1, null);
                            }
                            synchronized (this.startLock) {
                                this.stoppedNs = System.nanoTime();
                                this.running = false;
                                function1 = this.assistantFinishCallback;
                                this.assistantFinishCallback = null;
                                Result.Companion companion14 = Result.Companion;
                                AudioRenderer audioRenderer9 = this;
                                fpTraceStatsIfDue(true);
                                Result.constructor-impl(Unit.INSTANCE);
                                release();
                                lifecycle("released");
                                if (z) {
                                    Intrinsics.checkNotNull(reentrantLock);
                                    reentrantLock.unlock();
                                }
                                Result.Companion companion15 = Result.Companion;
                                AudioRenderer audioRenderer10 = this;
                                function2 = this.onReleased;
                                if (function2 != null) {
                                    function2.invoke();
                                    unit5 = Unit.INSTANCE;
                                } else {
                                    unit5 = null;
                                }
                                if (function1 == null) {
                                    return;
                                }
                                return;
                            }
                        case 5:
                            configureCodec("audio/ac3");
                            fpGuardRunning();
                            if (!this.decodedGeometryRequired) {
                                fpSpawnTrack();
                                this.diagnosticStage = "focus";
                                requestAudioFocus();
                            }
                            while (this.running) {
                                fpCommitNavAttenuation();
                                this.diagnosticStage = "packet";
                                if (this.format.getCodec() == AudioCodecKind.AAC_LC) {
                                    mediaCodec = this.codec;
                                } else {
                                    mediaCodec = null;
                                }
                                if (mediaCodec != null) {
                                    fpOpPumpAacPipeline(mediaCodec);
                                } else {
                                    audioPacketPoll = this.queue.poll(10L, TimeUnit.MILLISECONDS);
                                    if (audioPacketPoll != null) {
                                        handle(audioPacketPoll);
                                    }
                                    this.diagnosticStage = "decoder-output";
                                    mediaCodec2 = this.codec;
                                    if (mediaCodec2 != null) {
                                        if (this.format.getCodec() == AudioCodecKind.APAC) {
                                            fpOpDrainApacStereoAacCodec(mediaCodec2);
                                        } else {
                                            fpOpDrainCodec(mediaCodec2);
                                        }
                                    }
                                }
                                this.diagnosticStage = "buffer-maintenance";
                                long jNanoTime4 = System.nanoTime();
                                if (this.assistantFinishDeadlineNs == 0) {
                                }
                                fpMaintainPlaybackRing();
                                this.diagnosticStage = "stats";
                                logStatsIfDue$default(this, false, 1, null);
                            }
                            synchronized (this.startLock) {
                                this.stoppedNs = System.nanoTime();
                                this.running = false;
                                function1 = this.assistantFinishCallback;
                                this.assistantFinishCallback = null;
                                Result.Companion companion16 = Result.Companion;
                                AudioRenderer audioRenderer11 = this;
                                fpTraceStatsIfDue(true);
                                Result.constructor-impl(Unit.INSTANCE);
                                release();
                                lifecycle("released");
                                if (z) {
                                    Intrinsics.checkNotNull(reentrantLock);
                                    reentrantLock.unlock();
                                }
                                Result.Companion companion17 = Result.Companion;
                                AudioRenderer audioRenderer12 = this;
                                function2 = this.onReleased;
                                if (function2 != null) {
                                    function2.invoke();
                                    unit5 = Unit.INSTANCE;
                                } else {
                                    unit5 = null;
                                }
                                if (function1 == null) {
                                    return;
                                }
                                return;
                            }
                        case 6:
                            configureCodec("audio/eac3");
                            fpGuardRunning();
                            if (!this.decodedGeometryRequired) {
                                fpSpawnTrack();
                                this.diagnosticStage = "focus";
                                requestAudioFocus();
                            }
                            while (this.running) {
                                fpCommitNavAttenuation();
                                this.diagnosticStage = "packet";
                                if (this.format.getCodec() == AudioCodecKind.AAC_LC) {
                                    mediaCodec = this.codec;
                                } else {
                                    mediaCodec = null;
                                }
                                if (mediaCodec != null) {
                                    fpOpPumpAacPipeline(mediaCodec);
                                } else {
                                    audioPacketPoll = this.queue.poll(10L, TimeUnit.MILLISECONDS);
                                    if (audioPacketPoll != null) {
                                        handle(audioPacketPoll);
                                    }
                                    this.diagnosticStage = "decoder-output";
                                    mediaCodec2 = this.codec;
                                    if (mediaCodec2 != null) {
                                        if (this.format.getCodec() == AudioCodecKind.APAC) {
                                            fpOpDrainApacStereoAacCodec(mediaCodec2);
                                        } else {
                                            fpOpDrainCodec(mediaCodec2);
                                        }
                                    }
                                }
                                this.diagnosticStage = "buffer-maintenance";
                                long jNanoTime5 = System.nanoTime();
                                if (this.assistantFinishDeadlineNs == 0) {
                                }
                                fpMaintainPlaybackRing();
                                this.diagnosticStage = "stats";
                                logStatsIfDue$default(this, false, 1, null);
                            }
                            synchronized (this.startLock) {
                                this.stoppedNs = System.nanoTime();
                                this.running = false;
                                function1 = this.assistantFinishCallback;
                                this.assistantFinishCallback = null;
                                Result.Companion companion18 = Result.Companion;
                                AudioRenderer audioRenderer13 = this;
                                fpTraceStatsIfDue(true);
                                Result.constructor-impl(Unit.INSTANCE);
                                release();
                                lifecycle("released");
                                if (z) {
                                    Intrinsics.checkNotNull(reentrantLock);
                                    reentrantLock.unlock();
                                }
                                Result.Companion companion19 = Result.Companion;
                                AudioRenderer audioRenderer14 = this;
                                function2 = this.onReleased;
                                if (function2 != null) {
                                    function2.invoke();
                                    unit5 = Unit.INSTANCE;
                                } else {
                                    unit5 = null;
                                }
                                if (function1 == null) {
                                    return;
                                }
                                return;
                            }
                        case 7:
                            configureCodec("audio/eac3-joc");
                            fpGuardRunning();
                            if (!this.decodedGeometryRequired) {
                                fpSpawnTrack();
                                this.diagnosticStage = "focus";
                                requestAudioFocus();
                            }
                            while (this.running) {
                                fpCommitNavAttenuation();
                                this.diagnosticStage = "packet";
                                if (this.format.getCodec() == AudioCodecKind.AAC_LC) {
                                    mediaCodec = this.codec;
                                } else {
                                    mediaCodec = null;
                                }
                                if (mediaCodec != null) {
                                    fpOpPumpAacPipeline(mediaCodec);
                                } else {
                                    audioPacketPoll = this.queue.poll(10L, TimeUnit.MILLISECONDS);
                                    if (audioPacketPoll != null) {
                                        handle(audioPacketPoll);
                                    }
                                    this.diagnosticStage = "decoder-output";
                                    mediaCodec2 = this.codec;
                                    if (mediaCodec2 != null) {
                                        if (this.format.getCodec() == AudioCodecKind.APAC) {
                                            fpOpDrainApacStereoAacCodec(mediaCodec2);
                                        } else {
                                            fpOpDrainCodec(mediaCodec2);
                                        }
                                    }
                                }
                                this.diagnosticStage = "buffer-maintenance";
                                long jNanoTime6 = System.nanoTime();
                                if (this.assistantFinishDeadlineNs == 0) {
                                }
                                fpMaintainPlaybackRing();
                                this.diagnosticStage = "stats";
                                logStatsIfDue$default(this, false, 1, null);
                            }
                            synchronized (this.startLock) {
                                this.stoppedNs = System.nanoTime();
                                this.running = false;
                                function1 = this.assistantFinishCallback;
                                this.assistantFinishCallback = null;
                                Result.Companion companion110 = Result.Companion;
                                AudioRenderer audioRenderer15 = this;
                                fpTraceStatsIfDue(true);
                                Result.constructor-impl(Unit.INSTANCE);
                                release();
                                lifecycle("released");
                                if (z) {
                                    Intrinsics.checkNotNull(reentrantLock);
                                    reentrantLock.unlock();
                                }
                                Result.Companion companion111 = Result.Companion;
                                AudioRenderer audioRenderer16 = this;
                                function2 = this.onReleased;
                                if (function2 != null) {
                                    function2.invoke();
                                    unit5 = Unit.INSTANCE;
                                } else {
                                    unit5 = null;
                                }
                                if (function1 == null) {
                                    return;
                                }
                                return;
                            }
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } catch (InterruptedException unused) {
                    lifecycle("cancelled");
                    synchronized (this.startLock) {
                        this.stoppedNs = System.nanoTime();
                        this.running = false;
                        function1 = this.assistantFinishCallback;
                        this.assistantFinishCallback = null;
                    }
                    try {
                        try {
                            Result.Companion companion20 = Result.Companion;
                            fpTraceStatsIfDue(true);
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th7) {
                            Result.Companion companion21 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th7));
                        }
                        release();
                    } finally {
                        lifecycle("released");
                        if (z) {
                            Intrinsics.checkNotNull(reentrantLock);
                            reentrantLock.unlock();
                        }
                        try {
                            Result.Companion companion22 = Result.Companion;
                            Function0<Unit> function5 = this.onReleased;
                            if (function5 != null) {
                                function5.invoke();
                                unit3 = Unit.INSTANCE;
                            } else {
                                unit3 = null;
                            }
                            Result.constructor-impl(unit3);
                        } catch (Throwable th8) {
                            Result.Companion companion23 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th8));
                        }
                        if (function1 != null) {
                            function1.invoke();
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    if (this.running) {
                        DiagnosticLog.e("xcertplay-usb", "audio renderer worker failed", e);
                        reportFailure(e);
                    }
                    synchronized (this.startLock) {
                        this.stoppedNs = System.nanoTime();
                        this.running = false;
                        function1 = this.assistantFinishCallback;
                        this.assistantFinishCallback = null;
                    }
                    try {
                        try {
                            Result.Companion companion24 = Result.Companion;
                            fpTraceStatsIfDue(true);
                            Result.constructor-impl(Unit.INSTANCE);
                        } finally {
                            lifecycle("released");
                            if (z) {
                                Intrinsics.checkNotNull(reentrantLock);
                                reentrantLock.unlock();
                            }
                            try {
                                Result.Companion companion25 = Result.Companion;
                                Function0<Unit> function6 = this.onReleased;
                                if (function6 != null) {
                                    function6.invoke();
                                    unit2 = Unit.INSTANCE;
                                } else {
                                    unit2 = null;
                                }
                                Result.constructor-impl(unit2);
                            } catch (Throwable th9) {
                                Result.Companion companion26 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th9));
                            }
                            if (function1 != null) {
                                function1.invoke();
                            }
                        }
                    } catch (Throwable th10) {
                        Result.Companion companion27 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th10));
                    }
                    release();
                } catch (LinkageError e2) {
                    e = e2;
                    if (this.running) {
                        reportFailure(e);
                    }
                    throw e;
                }
            } catch (Throwable th11) {
                th = th11;
                synchronized (this.startLock) {
                    this.stoppedNs = System.nanoTime();
                    this.running = false;
                    function0 = this.assistantFinishCallback;
                    unit = null;
                    this.assistantFinishCallback = null;
                }
                try {
                    try {
                        Result.Companion companion28 = Result.Companion;
                        fpTraceStatsIfDue(true);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th12) {
                        Result.Companion companion29 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th12));
                    }
                    release();
                    if (function0 != null) {
                        throw th;
                    }
                    throw th;
                } finally {
                    lifecycle("released");
                    if (0 != 0) {
                        Intrinsics.checkNotNull(reentrantLock);
                        reentrantLock.unlock();
                    }
                    try {
                        Result.Companion companion30 = Result.Companion;
                        Function0<Unit> function7 = this.onReleased;
                        if (function7 != null) {
                            function7.invoke();
                            unit = Unit.INSTANCE;
                        }
                        Result.constructor-impl(unit);
                    } catch (Throwable th13) {
                        Result.Companion companion31 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th13));
                    }
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        } catch (InterruptedException unused2) {
            z = false;
        } catch (Exception e3) {
            e = e3;
            z = false;
        } catch (LinkageError e4) {
            e = e4;
        } catch (Throwable th14) {
            th = th14;
            synchronized (this.startLock) {
                this.stoppedNs = System.nanoTime();
                this.running = false;
                function0 = this.assistantFinishCallback;
                unit = null;
                this.assistantFinishCallback = null;
                Result.Companion companion210 = Result.Companion;
                fpTraceStatsIfDue(true);
                Result.constructor-impl(Unit.INSTANCE);
                release();
                if (function0 != null) {
                    throw th;
                }
                throw th;
            }
        }
    }

    private final void fpConfigureNativeMediaOut(MediaFormat mediaFormat) throws Throwable {
        int iIntValue;
        Object obj;
        Object obj2;
        int integer = mediaFormat.getInteger("sample-rate");
        int integer2 = mediaFormat.getInteger("channel-count");
        Integer numIntOrNull = AndroidMediaSinkKt.intOrNull(mediaFormat, "pcm-encoding");
        int iIntValue2 = numIntOrNull != null ? numIntOrNull.intValue() : 2;
        if (integer != this.format.getSampleRate()) {
            throw new IllegalStateException(("Media decoder output rate changed: " + integer).toString());
        }
        if (iIntValue2 != 2) {
            throw new IllegalStateException(("Unsupported native media PCM encoding: " + iIntValue2).toString());
        }
        Integer numIntOrNull2 = AndroidMediaSinkKt.intOrNull(mediaFormat, "channel-mask");
        if (numIntOrNull2 == null || numIntOrNull2.intValue() == 0) {
            numIntOrNull2 = null;
        }
        if (numIntOrNull2 != null) {
            iIntValue = numIntOrNull2.intValue();
        } else {
            MusicSurroundLayout musicSurroundLayoutFpOpForChannels = MusicSurroundLayout.INSTANCE.fpOpForChannels(integer2);
            Integer numValueOf = musicSurroundLayoutFpOpForChannels != null ? Integer.valueOf(musicSurroundLayoutFpOpForChannels.getMask()) : null;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                throw new IllegalStateException(("Native media output channel layout missing for " + integer2 + " channels").toString());
            }
        }
        if (Integer.bitCount(iIntValue) != integer2) {
            throw new IllegalStateException("Native media output channel-mask/count mismatch".toString());
        }
        AudioTrack audioTrack = this.track;
        if (audioTrack != null && this.pcmChannels == integer2 && this.pcmChannelMask == iIntValue) {
            return;
        }
        if (audioTrack != null) {
            AudioRouting.OnRoutingChangedListener onRoutingChangedListener = this.routingListener;
            if (onRoutingChangedListener != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    AudioRenderer audioRenderer = this;
                    audioTrack.removeOnRoutingChangedListener(onRoutingChangedListener);
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Result.box-impl(obj);
            }
            this.routingListener = null;
            this.audioFocusCoordinator.release(audioTrack);
            fpShutTrackTrack(audioTrack);
            try {
                Result.Companion companion3 = Result.Companion;
                AudioRenderer audioRenderer2 = this;
                audioTrack.pause();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion5 = Result.Companion;
                AudioRenderer audioRenderer3 = this;
                audioTrack.flush();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
            try {
                Result.Companion companion7 = Result.Companion;
                AudioRenderer audioRenderer4 = this;
                audioTrack.release();
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th4));
            }
            Result.box-impl(obj2);
        }
        this.track = null;
        this.pcmChannels = integer2;
        this.pcmChannelMask = iIntValue;
        this.playbackStarted = false;
        this.prebufferBytes = 0;
        this.totalWrittenFrames = 0L;
        this.fadeApplied = false;
        this.lastPlaybackHeadFrames = null;
        this.report.invoke((this.format.getCodec().getDolby() ? "Dolby" : "Multichannel AAC") + " decode: actual PCM rate=" + integer + " channels=" + integer2 + " mask=" + iIntValue + " encoding=" + iIntValue2 + " maskSource=" + (numIntOrNull2 == null ? "inferred-from-count" : "decoder") + " jocRequested=" + (this.format.getCodec() == AudioCodecKind.EAC3_JOC) + "; output-count-is-authoritative");
        fpSpawnTrack();
        requestAudioFocus();
    }

    private final MediaFormat fpComposeSoundCodecShape(String str, boolean z) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("sample-rate", this.format.getSampleRate());
        mediaFormat.setInteger("channel-count", this.format.getChannels());
        mediaFormat.setInteger("max-input-size", 65536);
        if (z) {
            mediaFormat.setInteger("priority", 0);
        }
        if (this.decodedGeometryRequired) {
            mediaFormat.setInteger("pcm-encoding", 2);
        }
        if (Intrinsics.areEqual(str, "audio/mp4a-latm")) {
            mediaFormat.setInteger("is-adts", 1);
            mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(fpAacSoundSpecificSpec()));
            return mediaFormat;
        }
        if (Intrinsics.areEqual(str, "audio/opus")) {
            mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(fpOpOpusHead()));
            mediaFormat.setByteBuffer("csd-1", ByteBuffer.wrap(fpOpusCodecWait()));
            mediaFormat.setByteBuffer("csd-2", ByteBuffer.wrap(fpOpusJumpPreRoll()));
        }
        return mediaFormat;
    }

    private final void configureCodec(final String mime) throws Exception {
        MediaCodec mediaCodecFpSpawnSoftwareAacDegradeCodec;
        MediaCodec mediaCodec;
        fpGuardRunning();
        this.diagnosticStage = "decoder-format";
        if (Intrinsics.areEqual(mime, "audio/mp4a-latm")) {
            DiagnosticLog.i("xcertplay-usb", "audio AAC config rate=" + this.format.getSampleRate() + " channels=" + this.format.getChannels() + " csd0=" + BytesKt.toHexString(fpAacSoundSpecificSpec()));
        }
        try {
            Object objCreate = MediaCodecStartup.INSTANCE.create(new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda9
                public final Object invoke() {
                    return AudioRenderer.configureCodec$lambda$42(this.f$0, mime);
                }
            }, new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda10
                public final Object invoke(Object obj) {
                    return AudioRenderer.configureCodec$lambda$44(this.f$0, mime, (MediaCodec) obj);
                }
            }, new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda11
                public final Object invoke(Object obj) {
                    return AudioRenderer.configureCodec$lambda$45(this.f$0, (MediaCodec) obj);
                }
            }, new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda12
                public final Object invoke(Object obj) {
                    return AudioRenderer.configureCodec$lambda$46((MediaCodec) obj);
                }
            });
            MediaCodec mediaCodec2 = (MediaCodec) objCreate;
            try {
                Result.Companion companion = Result.Companion;
                AudioRenderer audioRenderer = this;
                String name = mediaCodec2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                DiagnosticLog.i("xcertplay-usb", "audio decoder configured mime=" + mime + " name=" + name);
                this.report.invoke("Audio: decoder ready audioType=" + this.format.getAudioType() + " codec=" + this.format.getCodec() + " name=" + name);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            mediaCodec = (MediaCodec) objCreate;
        } catch (InterruptedException e) {
            throw e;
        } catch (Exception e2) {
            Exception exc = e2;
            DiagnosticLog.e("xcertplay-usb", "audio decoder configuration failed mime=" + mime, exc);
            reportFailure(exc);
            if (this.format.getCodec() == AudioCodecKind.OPUS) {
                SoftwareOpusDecoder softwareOpusDecoder = new SoftwareOpusDecoder(this.format.getSampleRate(), this.format.getChannels(), new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj) {
                        return AudioRenderer.configureCodec$lambda$49((Throwable) obj);
                    }
                });
                if (!softwareOpusDecoder.getAvailable()) {
                    throw e2;
                }
                this.softwareOpusDecoder = softwareOpusDecoder;
                this.report.invoke("Audio: decoder fallback audioType=" + this.format.getAudioType() + " codec=OPUS implementation=software reason=" + e2.getClass().getSimpleName());
                mediaCodecFpSpawnSoftwareAacDegradeCodec = null;
            } else if (this.format.getCodec() != AudioCodecKind.AAC_LC || (mediaCodecFpSpawnSoftwareAacDegradeCodec = fpSpawnSoftwareAacDegradeCodec(e2, new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda14
                public final Object invoke() {
                    return AudioRenderer.configureCodec$lambda$50(this.f$0, mime);
                }
            })) == null) {
                throw e2;
            }
            mediaCodec = mediaCodecFpSpawnSoftwareAacDegradeCodec;
        }
        this.codec = mediaCodec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaCodec configureCodec$lambda$42(AudioRenderer audioRenderer, String str) throws InterruptedException {
        Object obj;
        Object next;
        audioRenderer.fpGuardRunning();
        audioRenderer.diagnosticStage = "decoder-create";
        Iterator<T> it = AudioOutputCapabilities.INSTANCE.getSnapshot().getDolby().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((AudioOutputCapabilities.DolbyDecoder) next).getMime(), str));
        AudioOutputCapabilities.DolbyDecoder dolbyDecoder = (AudioOutputCapabilities.DolbyDecoder) next;
        for (Object obj2 : AudioOutputCapabilities.INSTANCE.getSnapshot().fpFetchAac()) {
            if (((AudioOutputCapabilities.AacDecoder) obj2).getConfiguredChannels() == audioRenderer.format.getChannels()) {
                obj = obj2;
                break;
            }
        }
        AudioOutputCapabilities.AacDecoder aacDecoder = (AudioOutputCapabilities.AacDecoder) obj;
        if (audioRenderer.format.getCodec().getDolby() && dolbyDecoder != null) {
            return MediaCodec.createByCodecName(dolbyDecoder.getName());
        }
        if (audioRenderer.format.getCodec() == AudioCodecKind.AAC_LC && audioRenderer.format.getChannels() > 2 && aacDecoder != null) {
            return MediaCodec.createByCodecName(aacDecoder.getName());
        }
        return MediaCodec.createDecoderByType(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureCodec$lambda$44(AudioRenderer audioRenderer, String str, MediaCodec mediaCodec) throws InterruptedException {
        Intrinsics.checkNotNullParameter(mediaCodec, "it");
        audioRenderer.fpGuardRunning();
        audioRenderer.diagnosticStage = "decoder-configure";
        try {
            try {
                mediaCodec.configure(audioRenderer.fpComposeSoundCodecShape(str, true), (Surface) null, (MediaCrypto) null, 0);
            } catch (Throwable th) {
                Result.Companion companion = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                mediaCodec.configure(audioRenderer.fpComposeSoundCodecShape(str, false), (Surface) null, (MediaCrypto) null, 0);
            }
        } catch (RuntimeException unused) {
            Result.Companion companion2 = Result.Companion;
            mediaCodec.reset();
            Result.constructor-impl(Unit.INSTANCE);
            mediaCodec.configure(audioRenderer.fpComposeSoundCodecShape(str, false), (Surface) null, (MediaCrypto) null, 0);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureCodec$lambda$45(AudioRenderer audioRenderer, MediaCodec mediaCodec) throws InterruptedException {
        Intrinsics.checkNotNullParameter(mediaCodec, "it");
        audioRenderer.fpGuardRunning();
        audioRenderer.diagnosticStage = "decoder-start";
        mediaCodec.start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureCodec$lambda$46(MediaCodec mediaCodec) {
        Intrinsics.checkNotNullParameter(mediaCodec, "it");
        mediaCodec.release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureCodec$lambda$49(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        DiagnosticLog.w("xcertplay-usb", "software Opus packet decode failed", th);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaFormat configureCodec$lambda$50(AudioRenderer audioRenderer, String str) {
        return audioRenderer.fpComposeSoundCodecShape(str, false);
    }

    private final MediaCodec fpSpawnSoftwareAacDegradeCodec(Exception exc, final Function0<MediaFormat> function0) throws InterruptedException {
        String[] strArr = SOFTWARE_AAC_DECODERS;
        int length = strArr.length;
        int i = 0;
        while (true) {
            MediaCodec mediaCodec = null;
            if (i >= length) {
                return null;
            }
            final String str = strArr[i];
            fpGuardRunning();
            try {
                mediaCodec = (MediaCodec) MediaCodecStartup.INSTANCE.create(new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda23
                    public final Object invoke() {
                        return AudioRenderer.createSoftwareAacFallbackCodec$lambda$51(this.f$0, str);
                    }
                }, new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda24
                    public final Object invoke(Object obj) {
                        return AudioRenderer.createSoftwareAacFallbackCodec$lambda$52(this.f$0, function0, (MediaCodec) obj);
                    }
                }, new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda25
                    public final Object invoke(Object obj) {
                        return AudioRenderer.createSoftwareAacFallbackCodec$lambda$53(this.f$0, (MediaCodec) obj);
                    }
                }, new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda26
                    public final Object invoke(Object obj) {
                        return AudioRenderer.createSoftwareAacFallbackCodec$lambda$54((MediaCodec) obj);
                    }
                });
            } catch (InterruptedException e) {
                throw e;
            } catch (Throwable unused) {
            }
            if (mediaCodec != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    AudioRenderer audioRenderer = this;
                    this.report.invoke("Audio: decoder fallback audioType=" + this.format.getAudioType() + " codec=AAC_LC implementation=software name=" + str + " reason=" + exc.getClass().getSimpleName());
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                return mediaCodec;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaCodec createSoftwareAacFallbackCodec$lambda$51(AudioRenderer audioRenderer, String str) throws InterruptedException {
        audioRenderer.fpGuardRunning();
        return MediaCodec.createByCodecName(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createSoftwareAacFallbackCodec$lambda$52(AudioRenderer audioRenderer, Function0 function0, MediaCodec mediaCodec) throws InterruptedException {
        Intrinsics.checkNotNullParameter(mediaCodec, "it");
        audioRenderer.fpGuardRunning();
        mediaCodec.configure((MediaFormat) function0.invoke(), (Surface) null, (MediaCrypto) null, 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createSoftwareAacFallbackCodec$lambda$53(AudioRenderer audioRenderer, MediaCodec mediaCodec) throws InterruptedException {
        Intrinsics.checkNotNullParameter(mediaCodec, "it");
        audioRenderer.fpGuardRunning();
        mediaCodec.start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createSoftwareAacFallbackCodec$lambda$54(MediaCodec mediaCodec) {
        Intrinsics.checkNotNullParameter(mediaCodec, "it");
        mediaCodec.release();
        return Unit.INSTANCE;
    }

    public final void configureMusicSurround(boolean enabled) {
        this.requestedMusicSurround = enabled;
    }

    public final void configureMusicSurroundLevels(MusicSurroundLevels levels) {
        Intrinsics.checkNotNullParameter(levels, "levels");
        this.requestedMusicSurroundLevels = levels;
    }

    public final void configureMusicSurroundSoftLimiter(boolean enabled) {
        this.requestedMusicSurroundSoftLimiter = enabled;
    }

    public final void configureMusicSurroundCleanBass(boolean enabled) {
        this.requestedMusicSurroundCleanBass = enabled;
    }

    private final void fpReconcileSoftLimiter(Object obj) {
        Object obj2;
        Object obj3;
        if (obj == null) {
            return;
        }
        boolean z = this.requestedMusicSurroundSoftLimiter;
        if (obj == this.lastSoftLimiterTarget && Intrinsics.areEqual(this.lastSoftLimiterApplied, Boolean.valueOf(z))) {
            return;
        }
        if (obj != this.lastSoftLimiterTarget) {
            this.lastSoftLimiterTarget = obj;
            try {
                Result.Companion companion = Result.Companion;
                AudioRenderer audioRenderer = this;
                obj3 = Result.constructor-impl(obj.getClass().getMethod("setSoftLimiterEnabled", Boolean.TYPE));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            this.cachedSoftLimiterMethod = (Method) obj3;
        }
        this.lastSoftLimiterApplied = Boolean.valueOf(z);
        Method method = this.cachedSoftLimiterMethod;
        if (method != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                AudioRenderer audioRenderer2 = this;
                obj2 = Result.constructor-impl(method.invoke(obj, Boolean.valueOf(z)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Result.box-impl(obj2);
        }
    }

    private final void fpReconcileTidyBassControl(Object obj) {
        Object obj2;
        Object obj3;
        if (obj == null) {
            return;
        }
        boolean z = this.requestedMusicSurroundCleanBass;
        if (obj == this.lastCleanBassTarget && Intrinsics.areEqual(this.lastCleanBassApplied, Boolean.valueOf(z))) {
            return;
        }
        if (obj != this.lastCleanBassTarget) {
            this.lastCleanBassTarget = obj;
            try {
                Result.Companion companion = Result.Companion;
                AudioRenderer audioRenderer = this;
                obj3 = Result.constructor-impl(obj.getClass().getMethod("setCleanBassControlEnabled", Boolean.TYPE));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            this.cachedCleanBassMethod = (Method) obj3;
        }
        this.lastCleanBassApplied = Boolean.valueOf(z);
        Method method = this.cachedCleanBassMethod;
        if (method != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                AudioRenderer audioRenderer2 = this;
                obj2 = Result.constructor-impl(method.invoke(obj, Boolean.valueOf(z)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Result.box-impl(obj2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpCommitTrackSpatialChange() throws Exception {
        AudioTrack audioTrack;
        Object obj;
        Unit unit;
        boolean z = this.requestedMusicSurround;
        if (z == this.musicSurroundEnabled || !Intrinsics.areEqual(this.format.getAudioType(), "media") || this.format.getCodec().getDolby()) {
            return;
        }
        boolean z2 = true;
        if (this.format.getCodec() == AudioCodecKind.APAC) {
            this.musicSurroundEnabled = z;
            this.apacStereoUpmixer = null;
            this.apacStereoUpmixLimit = -1;
            fpApacStereoUpmixerForCourse();
            try {
                Result.Companion companion = Result.Companion;
                AudioRenderer audioRenderer = this;
                Function1<String, Unit> function1 = this.report;
                if (this.apacStereoUpmixer == null) {
                    z2 = false;
                }
                function1.invoke("Audio: upmix switched requested=" + z + " applied=" + z2 + " input=AAC_LC channels=" + this.outputLayout.getChannels());
                Result.constructor-impl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                return;
            }
        }
        if (this.format.getChannels() == 2 && this.pcmChannels == 2 && (audioTrack = this.track) != null) {
            boolean z3 = this.musicSurroundEnabled;
            this.musicSurroundEnabled = z;
            if (z || this.outputLayout.getChannels() != 2) {
                fpTrackMediaBus(audioTrack);
                try {
                    Result.Companion companion3 = Result.Companion;
                    AudioRenderer audioRenderer2 = this;
                    Function1<? super String, Unit> function2 = this.onTrackReleasing;
                    if (function2 != null) {
                        function2.invoke("media-track-swap");
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
                this.track = null;
                AudioRouting.OnRoutingChangedListener onRoutingChangedListener = this.routingListener;
                if (onRoutingChangedListener != null) {
                    try {
                        Result.Companion companion5 = Result.Companion;
                        AudioRenderer audioRenderer3 = this;
                        audioTrack.removeOnRoutingChangedListener(onRoutingChangedListener);
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    Result.box-impl(obj);
                }
                this.routingListener = null;
                this.audioFocusCoordinator.release(audioTrack);
                fpShutTrackTrack(audioTrack);
                try {
                    Result.Companion companion7 = Result.Companion;
                    AudioRenderer audioRenderer4 = this;
                    audioTrack.pause();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th4));
                }
                try {
                    Result.Companion companion9 = Result.Companion;
                    AudioRenderer audioRenderer5 = this;
                    audioTrack.flush();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    Result.Companion companion10 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th5));
                }
                try {
                    Result.Companion companion11 = Result.Companion;
                    AudioRenderer audioRenderer6 = this;
                    audioTrack.release();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th6) {
                    Result.Companion companion12 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th6));
                }
                fpRewindMediaPlaybackPhase();
                try {
                    fpSpawnTrack();
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        throw e;
                    }
                    this.musicSurroundEnabled = z3;
                    if (this.requestedMusicSurround == z) {
                        this.requestedMusicSurround = z3;
                    }
                    try {
                        Result.Companion companion13 = Result.Companion;
                        this.report.invoke("Audio: upmix track switch failed requested=" + z + " error=" + e.getClass().getSimpleName() + "; restoring previous mode");
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th7) {
                        Result.Companion companion14 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th7));
                    }
                    fpSpawnTrack();
                }
                requestAudioFocus();
                try {
                    Result.Companion companion15 = Result.Companion;
                    AudioRenderer audioRenderer7 = this;
                    Function1<String, Unit> function3 = this.report;
                    if (this.musicSurround == null) {
                        z2 = false;
                    }
                    function3.invoke("Audio: upmix switched requested=" + z + " applied=" + z2 + " input=" + this.format.getCodec() + " channels=" + this.outputLayout.getChannels());
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th8) {
                    Result.Companion companion16 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th8));
                }
            }
        }
    }

    private final void fpRewindMediaPlaybackPhase() {
        this.playbackStarted = false;
        this.prebufferBytes = 0;
        this.fadeApplied = false;
        this.totalWrittenFrames = 0L;
        this.writtenFramesThisWindow = 0L;
        this.lastPlaybackHeadFrames = null;
        this.lastPcmWriteNs = 0L;
        this.statsLastUnderruns = 0;
        this.trimLastUnderruns = 0;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0317  */
    /* JADX WARN: Code duplicated, block: B:146:0x031e A[Catch: all -> 0x053d, TryCatch #20 {all -> 0x053d, blocks: (B:137:0x02ec, B:139:0x030b, B:144:0x031a, B:146:0x031e, B:148:0x0325, B:151:0x032a, B:152:0x0348, B:153:0x0349), top: B:324:0x02ec }] */
    /* JADX WARN: Code duplicated, block: B:164:0x037d A[Catch: all -> 0x03c5, TryCatch #3 {all -> 0x03c5, blocks: (B:162:0x0371, B:164:0x037d), top: B:290:0x0371 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0383  */
    /* JADX WARN: Code duplicated, block: B:192:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:194:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:195:0x03f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0402 A[Catch: all -> 0x0416, TryCatch #15 {all -> 0x0416, blocks: (B:196:0x03fa, B:198:0x0402, B:200:0x040a), top: B:314:0x03fa }] */
    /* JADX WARN: Code duplicated, block: B:200:0x040a A[Catch: all -> 0x0416, TRY_LEAVE, TryCatch #15 {all -> 0x0416, blocks: (B:196:0x03fa, B:198:0x0402, B:200:0x040a), top: B:314:0x03fa }] */
    /* JADX WARN: Code duplicated, block: B:205:0x041e  */
    /* JADX WARN: Code duplicated, block: B:210:0x0441  */
    /* JADX WARN: Code duplicated, block: B:211:0x0444  */
    /* JADX WARN: Code duplicated, block: B:214:0x0460  */
    /* JADX WARN: Code duplicated, block: B:215:0x0462  */
    /* JADX WARN: Code duplicated, block: B:227:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:256:0x0560  */
    /* JADX WARN: Code duplicated, block: B:258:0x0564  */
    /* JADX WARN: Code duplicated, block: B:266:0x0586  */
    /* JADX WARN: Code duplicated, block: B:268:0x058a  */
    /* JADX WARN: Code duplicated, block: B:270:0x0596  */
    /* JADX WARN: Code duplicated, block: B:274:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:298:0x04d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x0358 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x03fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x042e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x05a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x05a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x05a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x0538 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x0606 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:205:0x041e, please report this as an issue */
    private final void fpSpawnTrack() throws Throwable {
        ArrayList arrayListCandidates;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        Iterator<MusicSurroundLayout> it;
        MusicOutputSelection musicOutputSelection;
        List<MusicSurroundLayout> list;
        Throwable th;
        AudioTrack audioTrack;
        Object obj;
        int i;
        PcmUpmixerSession pcmUpmixerSessionCreatePcmUpmixer$default;
        AudioTrack track;
        boolean z4;
        Object mode;
        PcmChannelRemixer pcmChannelRemixer;
        String str;
        boolean z5;
        fpGuardRunning();
        int i2 = 2;
        boolean z6 = this.pcmChannels > 2 && Intrinsics.areEqual(this.format.getAudioType(), "media");
        boolean z7 = this.format.getCodec().getDolby() || this.format.getCodec() == AudioCodecKind.APAC;
        boolean z8 = this.musicSurroundEnabled && Intrinsics.areEqual(this.format.getAudioType(), "media") && this.format.getChannels() == 2 && this.pcmChannels == 2 && !z7;
        MusicOutputSelection musicOutputSelection2 = z8 ? this.upmixOutput : (z6 && z7) ? this.dolbyOutput : null;
        if ((musicOutputSelection2 != null ? musicOutputSelection2.getMode() : null) == MusicOutputMode.PLAYBACK_ROUTE) {
            fpOpPrimeMediaBus();
        }
        fpGuardRunning();
        if (z6) {
            List<AudioOutputCapabilities.Layout> listFpFetchLayouts = AudioOutputCapabilities.INSTANCE.getSnapshot().fpFetchLayouts();
            if (this.pcmChannelMask == 0 && this.format.getCodec() != AudioCodecKind.APAC) {
                throw new IllegalStateException("Multichannel output has no positional mask".toString());
            }
            List<AudioOutputCapabilities.Layout> list2 = listFpFetchLayouts;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(MusicSurroundLayout.INSTANCE.fpOpFromMask(((AudioOutputCapabilities.Layout) it2.next()).getMask()));
            }
            ArrayList arrayList3 = arrayList2;
            Integer numValueOf = Integer.valueOf(this.pcmChannelMask);
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            List listPlus = CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(arrayList3, CollectionsKt.listOfNotNull(numValueOf != null ? MusicSurroundLayout.INSTANCE.fpOpFromMask(numValueOf.intValue()) : null)), MusicSurroundLayout.INSTANCE.fpFetch71()), MusicSurroundLayout.INSTANCE.fpFetch51()), MusicSurroundLayout.INSTANCE.fpFetchStereo());
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : listPlus) {
                if (hashSet.add(Integer.valueOf(((MusicSurroundLayout) obj2).getMask()))) {
                    arrayList4.add(obj2);
                }
            }
            arrayListCandidates = arrayList4;
        } else {
            arrayListCandidates = MusicSurroundLayout.INSTANCE.candidates(z8, this.format.getAudioType(), this.pcmChannels, Build.VERSION.SDK_INT);
        }
        boolean z9 = z6 || z8;
        if (musicOutputSelection2 != null) {
            MediaBusLayouts mediaBusLayouts = this.mediaBusLayouts;
            if (mediaBusLayouts == null) {
                mediaBusLayouts = new MediaBusLayouts();
            }
            List<MusicSurroundLayout> listCandidates = mediaBusLayouts.candidates(arrayListCandidates, musicOutputSelection2);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : listCandidates) {
                MusicSurroundLayout musicSurroundLayout = (MusicSurroundLayout) obj3;
                if (!z7 || musicSurroundLayout.getChannels() <= this.pcmChannels) {
                    arrayList5.add(obj3);
                }
            }
            arrayListCandidates = arrayList5;
        } else if (z6 && this.nonBlockingMusicWrites) {
            MediaBusLayouts mediaBusLayouts2 = this.mediaBusLayouts;
            List<Integer> listFpFetchPositionalMasks = mediaBusLayouts2 != null ? mediaBusLayouts2.fpFetchPositionalMasks() : null;
            if (listFpFetchPositionalMasks == null) {
                listFpFetchPositionalMasks = CollectionsKt.emptyList();
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : listFpFetchPositionalMasks) {
                if (Integer.bitCount(((Number) obj4).intValue()) > 2) {
                    arrayList6.add(obj4);
                }
            }
            ArrayList arrayList7 = arrayList6;
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
            Iterator it3 = arrayList7.iterator();
            while (it3.hasNext()) {
                arrayList8.add(MusicSurroundLayout.INSTANCE.fpOpFromMask(((Number) it3.next()).intValue()));
            }
            List listPlus2 = CollectionsKt.plus(arrayList8, arrayListCandidates);
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList9 = new ArrayList();
            for (Object obj5 : listPlus2) {
                if (hashSet2.add(Integer.valueOf(((MusicSurroundLayout) obj5).getMask()))) {
                    arrayList9.add(obj5);
                }
            }
            arrayListCandidates = CollectionsKt.sortedWith(arrayList9, new Comparator() { // from class: com.shilapi.xcertplay.media.AudioRenderer$createTrack$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((MusicSurroundLayout) t2).getChannels()), Integer.valueOf(((MusicSurroundLayout) t).getChannels()));
                }
            });
        } else if (z6) {
            arrayListCandidates = CollectionsKt.sortedWith(arrayListCandidates, new Comparator() { // from class: com.shilapi.xcertplay.media.AudioRenderer$createTrack$$inlined$sortedByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((MusicSurroundLayout) t2).getChannels()), Integer.valueOf(((MusicSurroundLayout) t).getChannels()));
                }
            });
        }
        if (z8) {
            List listPlus3 = CollectionsKt.plus(arrayListCandidates, MusicSurroundLayout.INSTANCE.fpFetchStereo());
            HashSet hashSet3 = new HashSet();
            ArrayList arrayList10 = new ArrayList();
            for (Object obj6 : listPlus3) {
                if (hashSet3.add(Integer.valueOf(((MusicSurroundLayout) obj6).getMask()))) {
                    arrayList10.add(obj6);
                }
            }
            arrayList = arrayList10;
        } else {
            arrayList = arrayListCandidates;
        }
        Iterator<MusicSurroundLayout> it4 = arrayList.iterator();
        Throwable th2 = null;
        while (it4.hasNext()) {
            MusicSurroundLayout next = it4.next();
            try {
                fpGuardRunning();
                boolean z10 = this.format.getCodec() == AudioCodecKind.APAC;
                if (z10 || z6) {
                    i = 1;
                    pcmUpmixerSessionCreatePcmUpmixer$default = null;
                    this.musicSurround = pcmUpmixerSessionCreatePcmUpmixer$default;
                    if (z8 && next.getChannels() > 2 && this.musicSurround == null) {
                        throw new IllegalStateException(("Upmixer unavailable for " + next.getLabel()).toString());
                    }
                    PreparedTrack preparedTrackFpStageTrack = fpStageTrack(next);
                    fpDeployTrack(next, preparedTrackFpStageTrack);
                    track = preparedTrackFpStageTrack.getTrack();
                    if (z9) {
                        try {
                            Result.Companion companion = Result.Companion;
                            AudioRenderer audioRenderer = this;
                            Function1<String, Unit> function1 = this.report;
                            String label = next.getLabel();
                            z = z9;
                            try {
                                int channels = next.getChannels();
                                z2 = z6;
                                try {
                                    int mask = next.getMask();
                                    z3 = z8;
                                    try {
                                        boolean z11 = !Intrinsics.areEqual(next, CollectionsKt.firstOrNull(arrayListCandidates));
                                        if (musicOutputSelection2 != null || (mode = musicOutputSelection2.getMode()) == null) {
                                            mode = "DEFAULT";
                                        }
                                        it = it4;
                                        Object obj7 = mode;
                                        musicOutputSelection = musicOutputSelection2;
                                        try {
                                            StringBuilder sb = new StringBuilder();
                                            z4 = z10;
                                            try {
                                                sb.append("Audio: media output selected layout=");
                                                sb.append(label);
                                                sb.append(" channels=");
                                                sb.append(channels);
                                                sb.append(" mask=");
                                                sb.append(mask);
                                                sb.append(" fallback=");
                                                sb.append(z11);
                                                sb.append(" policy=");
                                                sb.append(obj7);
                                                function1.invoke(sb.toString());
                                                Result.constructor-impl(Unit.INSTANCE);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                try {
                                                    Result.Companion companion2 = Result.Companion;
                                                    Result.constructor-impl(ResultKt.createFailure(th));
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    list = arrayListCandidates;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            z4 = z10;
                                            Result.Companion companion3 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th));
                                            if (!z4) {
                                                if (z2) {
                                                    if (this.pcmChannelMask != next.getMask()) {
                                                    }
                                                    this.channelRemixer = pcmChannelRemixer;
                                                    fpRewindApacMixers();
                                                    AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                                    fpWireTrackInserts(track);
                                                    if (z2) {
                                                        Result.Companion companion4 = Result.Companion;
                                                        AudioRenderer audioRenderer2 = this;
                                                        Function1<String, Unit> function2 = this.report;
                                                        if (this.format.getCodec().getDolby()) {
                                                            str = "Dolby";
                                                        } else {
                                                            str = "Native media";
                                                        }
                                                        AudioCodecKind codec = this.format.getCodec();
                                                        int i3 = this.pcmChannels;
                                                        int i4 = this.pcmChannelMask;
                                                        int channelCount = track.getChannelCount();
                                                        int mask2 = next.getMask();
                                                        String label2 = next.getLabel();
                                                        if (this.channelRemixer != null) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        list = arrayListCandidates;
                                                        function2.invoke(str + " output: codec=" + codec + " decodedChannels=" + i3 + " decodedMask=" + i4 + " trackChannels=" + channelCount + " trackMask=" + mask2 + " layout=" + label2 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                                        Result.constructor-impl(Unit.INSTANCE);
                                                    } else {
                                                        list = arrayListCandidates;
                                                    }
                                                    if (this.musicSurround == null) {
                                                        Result.Companion companion5 = Result.Companion;
                                                        AudioRenderer audioRenderer3 = this;
                                                        this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                                        Result.constructor-impl(Unit.INSTANCE);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (z3) {
                                                    try {
                                                        if (next.getChannels() == i) {
                                                            pcmChannelRemixer = this.pcmChannelMask != next.getMask() ? new PcmChannelRemixer(this.pcmChannelMask, next.getMask()) : null;
                                                        }
                                                        this.channelRemixer = pcmChannelRemixer;
                                                        fpRewindApacMixers();
                                                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                                        fpWireTrackInserts(track);
                                                        if (z2) {
                                                            Result.Companion companion6 = Result.Companion;
                                                            AudioRenderer audioRenderer4 = this;
                                                            Function1<String, Unit> function3 = this.report;
                                                            if (this.format.getCodec().getDolby()) {
                                                                str = "Dolby";
                                                            } else {
                                                                str = "Native media";
                                                            }
                                                            AudioCodecKind codec2 = this.format.getCodec();
                                                            int i5 = this.pcmChannels;
                                                            int i6 = this.pcmChannelMask;
                                                            int channelCount2 = track.getChannelCount();
                                                            int mask3 = next.getMask();
                                                            String label3 = next.getLabel();
                                                            if (this.channelRemixer != null) {
                                                                z5 = true;
                                                            } else {
                                                                z5 = false;
                                                            }
                                                            list = arrayListCandidates;
                                                            function3.invoke(str + " output: codec=" + codec2 + " decodedChannels=" + i5 + " decodedMask=" + i6 + " trackChannels=" + channelCount2 + " trackMask=" + mask3 + " layout=" + label3 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                                            Result.constructor-impl(Unit.INSTANCE);
                                                        } else {
                                                            list = arrayListCandidates;
                                                        }
                                                        if (this.musicSurround == null) {
                                                            Result.Companion companion7 = Result.Companion;
                                                            AudioRenderer audioRenderer5 = this;
                                                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                                            Result.constructor-impl(Unit.INSTANCE);
                                                            return;
                                                        }
                                                        return;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        list = arrayListCandidates;
                                                        if (!(th instanceof InterruptedException)) {
                                                            throw th;
                                                        }
                                                        audioTrack = this.track;
                                                        if (audioTrack != null) {
                                                            fpShutTrackTrack(audioTrack);
                                                            Result.Companion companion8 = Result.Companion;
                                                            audioTrack.release();
                                                            obj = Result.constructor-impl(Unit.INSTANCE);
                                                            Result.box-impl(obj);
                                                        }
                                                        this.track = null;
                                                        if (!z2) {
                                                            i2 = 2;
                                                        } else {
                                                            if (this.musicSurroundEnabled) {
                                                                throw th;
                                                            }
                                                            if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                                                                throw th;
                                                            }
                                                            i2 = 2;
                                                            if (this.format.getChannels() != 2) {
                                                                throw th;
                                                            }
                                                        }
                                                        Result.Companion companion9 = Result.Companion;
                                                        this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                                                        Result.constructor-impl(Unit.INSTANCE);
                                                        th2 = th;
                                                        z9 = z;
                                                        z6 = z2;
                                                        z8 = z3;
                                                        musicOutputSelection2 = musicOutputSelection;
                                                        it4 = it;
                                                        arrayListCandidates = list;
                                                    }
                                                }
                                                this.channelRemixer = pcmChannelRemixer;
                                                fpRewindApacMixers();
                                                AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                                fpWireTrackInserts(track);
                                                if (z2) {
                                                    Result.Companion companion10 = Result.Companion;
                                                    AudioRenderer audioRenderer6 = this;
                                                    Function1<String, Unit> function4 = this.report;
                                                    if (this.format.getCodec().getDolby()) {
                                                        str = "Dolby";
                                                    } else {
                                                        str = "Native media";
                                                    }
                                                    AudioCodecKind codec3 = this.format.getCodec();
                                                    int i7 = this.pcmChannels;
                                                    int i8 = this.pcmChannelMask;
                                                    int channelCount3 = track.getChannelCount();
                                                    int mask4 = next.getMask();
                                                    String label4 = next.getLabel();
                                                    if (this.channelRemixer != null) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    list = arrayListCandidates;
                                                    function4.invoke(str + " output: codec=" + codec3 + " decodedChannels=" + i7 + " decodedMask=" + i8 + " trackChannels=" + channelCount3 + " trackMask=" + mask4 + " layout=" + label4 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                                    Result.constructor-impl(Unit.INSTANCE);
                                                } else {
                                                    list = arrayListCandidates;
                                                }
                                                if (this.musicSurround == null) {
                                                    Result.Companion companion11 = Result.Companion;
                                                    AudioRenderer audioRenderer7 = this;
                                                    this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                                    Result.constructor-impl(Unit.INSTANCE);
                                                    return;
                                                }
                                                return;
                                            }
                                            try {
                                                this.channelRemixer = pcmChannelRemixer;
                                                fpRewindApacMixers();
                                                AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                                fpWireTrackInserts(track);
                                                if (z2) {
                                                    try {
                                                        Result.Companion companion12 = Result.Companion;
                                                        AudioRenderer audioRenderer8 = this;
                                                        Function1<String, Unit> function5 = this.report;
                                                        if (this.format.getCodec().getDolby()) {
                                                            str = "Dolby";
                                                        } else {
                                                            str = "Native media";
                                                        }
                                                        AudioCodecKind codec4 = this.format.getCodec();
                                                        int i9 = this.pcmChannels;
                                                        int i10 = this.pcmChannelMask;
                                                        int channelCount4 = track.getChannelCount();
                                                        int mask5 = next.getMask();
                                                        String label5 = next.getLabel();
                                                        if (this.channelRemixer != null) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        list = arrayListCandidates;
                                                        try {
                                                            function5.invoke(str + " output: codec=" + codec4 + " decodedChannels=" + i9 + " decodedMask=" + i10 + " trackChannels=" + channelCount4 + " trackMask=" + mask5 + " layout=" + label5 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                                            Result.constructor-impl(Unit.INSTANCE);
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            try {
                                                                Result.Companion companion13 = Result.Companion;
                                                                Result.constructor-impl(ResultKt.createFailure(th));
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                if (!(th instanceof InterruptedException)) {
                                                                    throw th;
                                                                }
                                                                audioTrack = this.track;
                                                                if (audioTrack != null) {
                                                                    fpShutTrackTrack(audioTrack);
                                                                    try {
                                                                        Result.Companion companion14 = Result.Companion;
                                                                        audioTrack.release();
                                                                        obj = Result.constructor-impl(Unit.INSTANCE);
                                                                    } catch (Throwable th9) {
                                                                        Result.Companion companion15 = Result.Companion;
                                                                        obj = Result.constructor-impl(ResultKt.createFailure(th9));
                                                                    }
                                                                    Result.box-impl(obj);
                                                                }
                                                                this.track = null;
                                                                if (!z2) {
                                                                    i2 = 2;
                                                                } else {
                                                                    if (this.musicSurroundEnabled) {
                                                                        throw th;
                                                                    }
                                                                    if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                                                                        throw th;
                                                                    }
                                                                    i2 = 2;
                                                                    if (this.format.getChannels() != 2) {
                                                                        throw th;
                                                                    }
                                                                }
                                                                try {
                                                                    Result.Companion companion16 = Result.Companion;
                                                                    this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                                                                    Result.constructor-impl(Unit.INSTANCE);
                                                                } catch (Throwable th10) {
                                                                    Result.Companion companion17 = Result.Companion;
                                                                    Result.constructor-impl(ResultKt.createFailure(th10));
                                                                }
                                                                th2 = th;
                                                                z9 = z;
                                                                z6 = z2;
                                                                z8 = z3;
                                                                musicOutputSelection2 = musicOutputSelection;
                                                                it4 = it;
                                                                arrayListCandidates = list;
                                                            }
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        list = arrayListCandidates;
                                                    }
                                                } else {
                                                    list = arrayListCandidates;
                                                }
                                                try {
                                                    if (this.musicSurround == null) {
                                                        return;
                                                    }
                                                    try {
                                                        Result.Companion companion18 = Result.Companion;
                                                        AudioRenderer audioRenderer9 = this;
                                                        try {
                                                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                                            Result.constructor-impl(Unit.INSTANCE);
                                                            return;
                                                        } catch (Throwable th12) {
                                                            th = th12;
                                                            try {
                                                                Result.Companion companion19 = Result.Companion;
                                                                Result.constructor-impl(ResultKt.createFailure(th));
                                                                return;
                                                            } catch (Throwable th13) {
                                                                th = th13;
                                                                th = th;
                                                                if (!(th instanceof InterruptedException)) {
                                                                    throw th;
                                                                }
                                                                audioTrack = this.track;
                                                                if (audioTrack != null) {
                                                                    fpShutTrackTrack(audioTrack);
                                                                    Result.Companion companion110 = Result.Companion;
                                                                    audioTrack.release();
                                                                    obj = Result.constructor-impl(Unit.INSTANCE);
                                                                    Result.box-impl(obj);
                                                                }
                                                                this.track = null;
                                                                if (!z2) {
                                                                    i2 = 2;
                                                                } else {
                                                                    if (this.musicSurroundEnabled) {
                                                                        throw th;
                                                                    }
                                                                    if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                                                                        throw th;
                                                                    }
                                                                    i2 = 2;
                                                                    if (this.format.getChannels() != 2) {
                                                                        throw th;
                                                                    }
                                                                }
                                                                Result.Companion companion111 = Result.Companion;
                                                                this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                                                                Result.constructor-impl(Unit.INSTANCE);
                                                                th2 = th;
                                                                z9 = z;
                                                                z6 = z2;
                                                                z8 = z3;
                                                                musicOutputSelection2 = musicOutputSelection;
                                                                it4 = it;
                                                                arrayListCandidates = list;
                                                            }
                                                        }
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                    }
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                    th = th;
                                                    if (!(th instanceof InterruptedException)) {
                                                        throw th;
                                                    }
                                                    audioTrack = this.track;
                                                    if (audioTrack != null) {
                                                        fpShutTrackTrack(audioTrack);
                                                        Result.Companion companion112 = Result.Companion;
                                                        audioTrack.release();
                                                        obj = Result.constructor-impl(Unit.INSTANCE);
                                                        Result.box-impl(obj);
                                                    }
                                                    this.track = null;
                                                    if (!z2) {
                                                        i2 = 2;
                                                    } else {
                                                        if (this.musicSurroundEnabled) {
                                                            throw th;
                                                        }
                                                        if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                                                            throw th;
                                                        }
                                                        i2 = 2;
                                                        if (this.format.getChannels() != 2) {
                                                            throw th;
                                                        }
                                                    }
                                                    Result.Companion companion113 = Result.Companion;
                                                    this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                                                    Result.constructor-impl(Unit.INSTANCE);
                                                    th2 = th;
                                                    z9 = z;
                                                    z6 = z2;
                                                    z8 = z3;
                                                    musicOutputSelection2 = musicOutputSelection;
                                                    it4 = it;
                                                    arrayListCandidates = list;
                                                }
                                            } catch (Throwable th16) {
                                                th = th16;
                                                list = arrayListCandidates;
                                                th = th;
                                                if (!(th instanceof InterruptedException)) {
                                                    throw th;
                                                }
                                                audioTrack = this.track;
                                                if (audioTrack != null) {
                                                    fpShutTrackTrack(audioTrack);
                                                    Result.Companion companion114 = Result.Companion;
                                                    audioTrack.release();
                                                    obj = Result.constructor-impl(Unit.INSTANCE);
                                                    Result.box-impl(obj);
                                                }
                                                this.track = null;
                                                if (!z2) {
                                                    i2 = 2;
                                                } else {
                                                    if (this.musicSurroundEnabled) {
                                                        throw th;
                                                    }
                                                    if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                                                        throw th;
                                                    }
                                                    i2 = 2;
                                                    if (this.format.getChannels() != 2) {
                                                        throw th;
                                                    }
                                                }
                                                Result.Companion companion115 = Result.Companion;
                                                this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                                                Result.constructor-impl(Unit.INSTANCE);
                                                th2 = th;
                                                z9 = z;
                                                z6 = z2;
                                                z8 = z3;
                                                musicOutputSelection2 = musicOutputSelection;
                                                it4 = it;
                                                arrayListCandidates = list;
                                            }
                                            if (!(th instanceof InterruptedException)) {
                                                throw th;
                                            }
                                            audioTrack = this.track;
                                            if (audioTrack != null) {
                                                fpShutTrackTrack(audioTrack);
                                                Result.Companion companion116 = Result.Companion;
                                                audioTrack.release();
                                                obj = Result.constructor-impl(Unit.INSTANCE);
                                                Result.box-impl(obj);
                                            }
                                            this.track = null;
                                            if (!z2) {
                                                i2 = 2;
                                            } else {
                                                if (this.musicSurroundEnabled) {
                                                    throw th;
                                                }
                                                if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                                                    throw th;
                                                }
                                                i2 = 2;
                                                if (this.format.getChannels() != 2) {
                                                    throw th;
                                                }
                                            }
                                            Result.Companion companion117 = Result.Companion;
                                            this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                                            Result.constructor-impl(Unit.INSTANCE);
                                            th2 = th;
                                            z9 = z;
                                            z6 = z2;
                                            z8 = z3;
                                            musicOutputSelection2 = musicOutputSelection;
                                            it4 = it;
                                            arrayListCandidates = list;
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        it = it4;
                                        musicOutputSelection = musicOutputSelection2;
                                        z4 = z10;
                                        Result.Companion companion20 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th));
                                        if (!z4) {
                                            this.channelRemixer = pcmChannelRemixer;
                                            fpRewindApacMixers();
                                            AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                            fpWireTrackInserts(track);
                                            if (z2) {
                                                Result.Companion companion118 = Result.Companion;
                                                AudioRenderer audioRenderer10 = this;
                                                Function1<String, Unit> function6 = this.report;
                                                if (this.format.getCodec().getDolby()) {
                                                    str = "Dolby";
                                                } else {
                                                    str = "Native media";
                                                }
                                                AudioCodecKind codec5 = this.format.getCodec();
                                                int i11 = this.pcmChannels;
                                                int i12 = this.pcmChannelMask;
                                                int channelCount5 = track.getChannelCount();
                                                int mask6 = next.getMask();
                                                String label6 = next.getLabel();
                                                if (this.channelRemixer != null) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                list = arrayListCandidates;
                                                function6.invoke(str + " output: codec=" + codec5 + " decodedChannels=" + i11 + " decodedMask=" + i12 + " trackChannels=" + channelCount5 + " trackMask=" + mask6 + " layout=" + label6 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                                Result.constructor-impl(Unit.INSTANCE);
                                            } else {
                                                list = arrayListCandidates;
                                            }
                                            if (this.musicSurround == null) {
                                                Result.Companion companion119 = Result.Companion;
                                                AudioRenderer audioRenderer11 = this;
                                                this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                                Result.constructor-impl(Unit.INSTANCE);
                                                return;
                                            }
                                            return;
                                        }
                                        if (z2) {
                                            if (this.pcmChannelMask != next.getMask()) {
                                            }
                                            this.channelRemixer = pcmChannelRemixer;
                                            fpRewindApacMixers();
                                            AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                            fpWireTrackInserts(track);
                                            if (z2) {
                                                Result.Companion companion1110 = Result.Companion;
                                                AudioRenderer audioRenderer12 = this;
                                                Function1<String, Unit> function7 = this.report;
                                                if (this.format.getCodec().getDolby()) {
                                                    str = "Dolby";
                                                } else {
                                                    str = "Native media";
                                                }
                                                AudioCodecKind codec6 = this.format.getCodec();
                                                int i13 = this.pcmChannels;
                                                int i14 = this.pcmChannelMask;
                                                int channelCount6 = track.getChannelCount();
                                                int mask7 = next.getMask();
                                                String label7 = next.getLabel();
                                                if (this.channelRemixer != null) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                list = arrayListCandidates;
                                                function7.invoke(str + " output: codec=" + codec6 + " decodedChannels=" + i13 + " decodedMask=" + i14 + " trackChannels=" + channelCount6 + " trackMask=" + mask7 + " layout=" + label7 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                                Result.constructor-impl(Unit.INSTANCE);
                                            } else {
                                                list = arrayListCandidates;
                                            }
                                            if (this.musicSurround == null) {
                                                Result.Companion companion1111 = Result.Companion;
                                                AudioRenderer audioRenderer13 = this;
                                                this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                                Result.constructor-impl(Unit.INSTANCE);
                                                return;
                                            }
                                            return;
                                        }
                                        if (z3) {
                                            if (next.getChannels() == i) {
                                                if (this.pcmChannelMask != next.getMask()) {
                                                }
                                            }
                                            this.channelRemixer = pcmChannelRemixer;
                                            fpRewindApacMixers();
                                            AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                            fpWireTrackInserts(track);
                                            if (z2) {
                                                Result.Companion companion1112 = Result.Companion;
                                                AudioRenderer audioRenderer14 = this;
                                                Function1<String, Unit> function8 = this.report;
                                                if (this.format.getCodec().getDolby()) {
                                                    str = "Dolby";
                                                } else {
                                                    str = "Native media";
                                                }
                                                AudioCodecKind codec7 = this.format.getCodec();
                                                int i15 = this.pcmChannels;
                                                int i16 = this.pcmChannelMask;
                                                int channelCount7 = track.getChannelCount();
                                                int mask8 = next.getMask();
                                                String label8 = next.getLabel();
                                                if (this.channelRemixer != null) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                list = arrayListCandidates;
                                                function8.invoke(str + " output: codec=" + codec7 + " decodedChannels=" + i15 + " decodedMask=" + i16 + " trackChannels=" + channelCount7 + " trackMask=" + mask8 + " layout=" + label8 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                                Result.constructor-impl(Unit.INSTANCE);
                                            } else {
                                                list = arrayListCandidates;
                                            }
                                            if (this.musicSurround == null) {
                                                Result.Companion companion1113 = Result.Companion;
                                                AudioRenderer audioRenderer15 = this;
                                                this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                                Result.constructor-impl(Unit.INSTANCE);
                                                return;
                                            }
                                            return;
                                        }
                                        this.channelRemixer = pcmChannelRemixer;
                                        fpRewindApacMixers();
                                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                        fpWireTrackInserts(track);
                                        if (z2) {
                                            Result.Companion companion1114 = Result.Companion;
                                            AudioRenderer audioRenderer16 = this;
                                            Function1<String, Unit> function9 = this.report;
                                            if (this.format.getCodec().getDolby()) {
                                                str = "Dolby";
                                            } else {
                                                str = "Native media";
                                            }
                                            AudioCodecKind codec8 = this.format.getCodec();
                                            int i17 = this.pcmChannels;
                                            int i18 = this.pcmChannelMask;
                                            int channelCount8 = track.getChannelCount();
                                            int mask9 = next.getMask();
                                            String label9 = next.getLabel();
                                            if (this.channelRemixer != null) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            list = arrayListCandidates;
                                            function9.invoke(str + " output: codec=" + codec8 + " decodedChannels=" + i17 + " decodedMask=" + i18 + " trackChannels=" + channelCount8 + " trackMask=" + mask9 + " layout=" + label9 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                            Result.constructor-impl(Unit.INSTANCE);
                                        } else {
                                            list = arrayListCandidates;
                                        }
                                        if (this.musicSurround == null) {
                                            Result.Companion companion1115 = Result.Companion;
                                            AudioRenderer audioRenderer17 = this;
                                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                            Result.constructor-impl(Unit.INSTANCE);
                                            return;
                                        }
                                        return;
                                        if (!(th instanceof InterruptedException)) {
                                            throw th;
                                        }
                                        audioTrack = this.track;
                                        if (audioTrack != null) {
                                            fpShutTrackTrack(audioTrack);
                                            Result.Companion companion1116 = Result.Companion;
                                            audioTrack.release();
                                            obj = Result.constructor-impl(Unit.INSTANCE);
                                            Result.box-impl(obj);
                                        }
                                        this.track = null;
                                        if (!z2) {
                                            i2 = 2;
                                        } else {
                                            if (this.musicSurroundEnabled) {
                                                throw th;
                                            }
                                            if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                                                throw th;
                                            }
                                            i2 = 2;
                                            if (this.format.getChannels() != 2) {
                                                throw th;
                                            }
                                        }
                                        Result.Companion companion1117 = Result.Companion;
                                        this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                                        Result.constructor-impl(Unit.INSTANCE);
                                        th2 = th;
                                        z9 = z;
                                        z6 = z2;
                                        z8 = z3;
                                        musicOutputSelection2 = musicOutputSelection;
                                        it4 = it;
                                        arrayListCandidates = list;
                                    }
                                } catch (Throwable th18) {
                                    th = th18;
                                    z3 = z8;
                                    it = it4;
                                    musicOutputSelection = musicOutputSelection2;
                                    z4 = z10;
                                    Result.Companion companion21 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th));
                                    if (!z4) {
                                        this.channelRemixer = pcmChannelRemixer;
                                        fpRewindApacMixers();
                                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                        fpWireTrackInserts(track);
                                        if (z2) {
                                            Result.Companion companion1118 = Result.Companion;
                                            AudioRenderer audioRenderer18 = this;
                                            Function1<String, Unit> function10 = this.report;
                                            if (this.format.getCodec().getDolby()) {
                                                str = "Dolby";
                                            } else {
                                                str = "Native media";
                                            }
                                            AudioCodecKind codec9 = this.format.getCodec();
                                            int i19 = this.pcmChannels;
                                            int i110 = this.pcmChannelMask;
                                            int channelCount9 = track.getChannelCount();
                                            int mask10 = next.getMask();
                                            String label10 = next.getLabel();
                                            if (this.channelRemixer != null) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            list = arrayListCandidates;
                                            function10.invoke(str + " output: codec=" + codec9 + " decodedChannels=" + i19 + " decodedMask=" + i110 + " trackChannels=" + channelCount9 + " trackMask=" + mask10 + " layout=" + label10 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                            Result.constructor-impl(Unit.INSTANCE);
                                        } else {
                                            list = arrayListCandidates;
                                        }
                                        if (this.musicSurround == null) {
                                            Result.Companion companion1119 = Result.Companion;
                                            AudioRenderer audioRenderer19 = this;
                                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                            Result.constructor-impl(Unit.INSTANCE);
                                            return;
                                        }
                                        return;
                                    }
                                    if (z2) {
                                        if (this.pcmChannelMask != next.getMask()) {
                                        }
                                        this.channelRemixer = pcmChannelRemixer;
                                        fpRewindApacMixers();
                                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                        fpWireTrackInserts(track);
                                        if (z2) {
                                            Result.Companion companion11110 = Result.Companion;
                                            AudioRenderer audioRenderer110 = this;
                                            Function1<String, Unit> function11 = this.report;
                                            if (this.format.getCodec().getDolby()) {
                                                str = "Dolby";
                                            } else {
                                                str = "Native media";
                                            }
                                            AudioCodecKind codec10 = this.format.getCodec();
                                            int i111 = this.pcmChannels;
                                            int i112 = this.pcmChannelMask;
                                            int channelCount10 = track.getChannelCount();
                                            int mask11 = next.getMask();
                                            String label11 = next.getLabel();
                                            if (this.channelRemixer != null) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            list = arrayListCandidates;
                                            function11.invoke(str + " output: codec=" + codec10 + " decodedChannels=" + i111 + " decodedMask=" + i112 + " trackChannels=" + channelCount10 + " trackMask=" + mask11 + " layout=" + label11 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                            Result.constructor-impl(Unit.INSTANCE);
                                        } else {
                                            list = arrayListCandidates;
                                        }
                                        if (this.musicSurround == null) {
                                            Result.Companion companion11111 = Result.Companion;
                                            AudioRenderer audioRenderer111 = this;
                                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                            Result.constructor-impl(Unit.INSTANCE);
                                            return;
                                        }
                                        return;
                                    }
                                    if (z3) {
                                        if (next.getChannels() == i) {
                                            if (this.pcmChannelMask != next.getMask()) {
                                            }
                                        }
                                        this.channelRemixer = pcmChannelRemixer;
                                        fpRewindApacMixers();
                                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                        fpWireTrackInserts(track);
                                        if (z2) {
                                            Result.Companion companion11112 = Result.Companion;
                                            AudioRenderer audioRenderer112 = this;
                                            Function1<String, Unit> function12 = this.report;
                                            if (this.format.getCodec().getDolby()) {
                                                str = "Dolby";
                                            } else {
                                                str = "Native media";
                                            }
                                            AudioCodecKind codec11 = this.format.getCodec();
                                            int i113 = this.pcmChannels;
                                            int i114 = this.pcmChannelMask;
                                            int channelCount11 = track.getChannelCount();
                                            int mask12 = next.getMask();
                                            String label12 = next.getLabel();
                                            if (this.channelRemixer != null) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            list = arrayListCandidates;
                                            function12.invoke(str + " output: codec=" + codec11 + " decodedChannels=" + i113 + " decodedMask=" + i114 + " trackChannels=" + channelCount11 + " trackMask=" + mask12 + " layout=" + label12 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                            Result.constructor-impl(Unit.INSTANCE);
                                        } else {
                                            list = arrayListCandidates;
                                        }
                                        if (this.musicSurround == null) {
                                            Result.Companion companion11113 = Result.Companion;
                                            AudioRenderer audioRenderer113 = this;
                                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                            Result.constructor-impl(Unit.INSTANCE);
                                            return;
                                        }
                                        return;
                                    }
                                    this.channelRemixer = pcmChannelRemixer;
                                    fpRewindApacMixers();
                                    AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                    fpWireTrackInserts(track);
                                    if (z2) {
                                        Result.Companion companion11114 = Result.Companion;
                                        AudioRenderer audioRenderer114 = this;
                                        Function1<String, Unit> function13 = this.report;
                                        if (this.format.getCodec().getDolby()) {
                                            str = "Dolby";
                                        } else {
                                            str = "Native media";
                                        }
                                        AudioCodecKind codec12 = this.format.getCodec();
                                        int i115 = this.pcmChannels;
                                        int i116 = this.pcmChannelMask;
                                        int channelCount12 = track.getChannelCount();
                                        int mask13 = next.getMask();
                                        String label13 = next.getLabel();
                                        if (this.channelRemixer != null) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        list = arrayListCandidates;
                                        function13.invoke(str + " output: codec=" + codec12 + " decodedChannels=" + i115 + " decodedMask=" + i116 + " trackChannels=" + channelCount12 + " trackMask=" + mask13 + " layout=" + label13 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                        Result.constructor-impl(Unit.INSTANCE);
                                    } else {
                                        list = arrayListCandidates;
                                    }
                                    if (this.musicSurround == null) {
                                        Result.Companion companion11115 = Result.Companion;
                                        AudioRenderer audioRenderer115 = this;
                                        this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                        Result.constructor-impl(Unit.INSTANCE);
                                        return;
                                    }
                                    return;
                                    if (!(th instanceof InterruptedException)) {
                                        throw th;
                                    }
                                    audioTrack = this.track;
                                    if (audioTrack != null) {
                                        fpShutTrackTrack(audioTrack);
                                        Result.Companion companion11116 = Result.Companion;
                                        audioTrack.release();
                                        obj = Result.constructor-impl(Unit.INSTANCE);
                                        Result.box-impl(obj);
                                    }
                                    this.track = null;
                                    if (!z2) {
                                        i2 = 2;
                                    } else {
                                        if (this.musicSurroundEnabled) {
                                            throw th;
                                        }
                                        if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                                            throw th;
                                        }
                                        i2 = 2;
                                        if (this.format.getChannels() != 2) {
                                            throw th;
                                        }
                                    }
                                    Result.Companion companion11117 = Result.Companion;
                                    this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                                    Result.constructor-impl(Unit.INSTANCE);
                                    th2 = th;
                                    z9 = z;
                                    z6 = z2;
                                    z8 = z3;
                                    musicOutputSelection2 = musicOutputSelection;
                                    it4 = it;
                                    arrayListCandidates = list;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                z2 = z6;
                                z3 = z8;
                                it = it4;
                                musicOutputSelection = musicOutputSelection2;
                                z4 = z10;
                                Result.Companion companion22 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th));
                                if (!z4) {
                                    this.channelRemixer = pcmChannelRemixer;
                                    fpRewindApacMixers();
                                    AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                    fpWireTrackInserts(track);
                                    if (z2) {
                                        Result.Companion companion11118 = Result.Companion;
                                        AudioRenderer audioRenderer116 = this;
                                        Function1<String, Unit> function14 = this.report;
                                        if (this.format.getCodec().getDolby()) {
                                            str = "Dolby";
                                        } else {
                                            str = "Native media";
                                        }
                                        AudioCodecKind codec13 = this.format.getCodec();
                                        int i117 = this.pcmChannels;
                                        int i118 = this.pcmChannelMask;
                                        int channelCount13 = track.getChannelCount();
                                        int mask14 = next.getMask();
                                        String label14 = next.getLabel();
                                        if (this.channelRemixer != null) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        list = arrayListCandidates;
                                        function14.invoke(str + " output: codec=" + codec13 + " decodedChannels=" + i117 + " decodedMask=" + i118 + " trackChannels=" + channelCount13 + " trackMask=" + mask14 + " layout=" + label14 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                        Result.constructor-impl(Unit.INSTANCE);
                                    } else {
                                        list = arrayListCandidates;
                                    }
                                    if (this.musicSurround == null) {
                                        Result.Companion companion11119 = Result.Companion;
                                        AudioRenderer audioRenderer117 = this;
                                        this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                        Result.constructor-impl(Unit.INSTANCE);
                                        return;
                                    }
                                    return;
                                }
                                if (z2) {
                                    if (this.pcmChannelMask != next.getMask()) {
                                    }
                                    this.channelRemixer = pcmChannelRemixer;
                                    fpRewindApacMixers();
                                    AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                    fpWireTrackInserts(track);
                                    if (z2) {
                                        Result.Companion companion111110 = Result.Companion;
                                        AudioRenderer audioRenderer118 = this;
                                        Function1<String, Unit> function15 = this.report;
                                        if (this.format.getCodec().getDolby()) {
                                            str = "Dolby";
                                        } else {
                                            str = "Native media";
                                        }
                                        AudioCodecKind codec14 = this.format.getCodec();
                                        int i119 = this.pcmChannels;
                                        int i1110 = this.pcmChannelMask;
                                        int channelCount14 = track.getChannelCount();
                                        int mask15 = next.getMask();
                                        String label15 = next.getLabel();
                                        if (this.channelRemixer != null) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        list = arrayListCandidates;
                                        function15.invoke(str + " output: codec=" + codec14 + " decodedChannels=" + i119 + " decodedMask=" + i1110 + " trackChannels=" + channelCount14 + " trackMask=" + mask15 + " layout=" + label15 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                        Result.constructor-impl(Unit.INSTANCE);
                                    } else {
                                        list = arrayListCandidates;
                                    }
                                    if (this.musicSurround == null) {
                                        Result.Companion companion111111 = Result.Companion;
                                        AudioRenderer audioRenderer119 = this;
                                        this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                        Result.constructor-impl(Unit.INSTANCE);
                                        return;
                                    }
                                    return;
                                }
                                if (z3) {
                                    if (next.getChannels() == i) {
                                        if (this.pcmChannelMask != next.getMask()) {
                                        }
                                    }
                                    this.channelRemixer = pcmChannelRemixer;
                                    fpRewindApacMixers();
                                    AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                    fpWireTrackInserts(track);
                                    if (z2) {
                                        Result.Companion companion111112 = Result.Companion;
                                        AudioRenderer audioRenderer1110 = this;
                                        Function1<String, Unit> function16 = this.report;
                                        if (this.format.getCodec().getDolby()) {
                                            str = "Dolby";
                                        } else {
                                            str = "Native media";
                                        }
                                        AudioCodecKind codec15 = this.format.getCodec();
                                        int i1111 = this.pcmChannels;
                                        int i1112 = this.pcmChannelMask;
                                        int channelCount15 = track.getChannelCount();
                                        int mask16 = next.getMask();
                                        String label16 = next.getLabel();
                                        if (this.channelRemixer != null) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        list = arrayListCandidates;
                                        function16.invoke(str + " output: codec=" + codec15 + " decodedChannels=" + i1111 + " decodedMask=" + i1112 + " trackChannels=" + channelCount15 + " trackMask=" + mask16 + " layout=" + label16 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                        Result.constructor-impl(Unit.INSTANCE);
                                    } else {
                                        list = arrayListCandidates;
                                    }
                                    if (this.musicSurround == null) {
                                        Result.Companion companion111113 = Result.Companion;
                                        AudioRenderer audioRenderer1111 = this;
                                        this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                        Result.constructor-impl(Unit.INSTANCE);
                                        return;
                                    }
                                    return;
                                }
                                this.channelRemixer = pcmChannelRemixer;
                                fpRewindApacMixers();
                                AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                fpWireTrackInserts(track);
                                if (z2) {
                                    Result.Companion companion111114 = Result.Companion;
                                    AudioRenderer audioRenderer1112 = this;
                                    Function1<String, Unit> function17 = this.report;
                                    if (this.format.getCodec().getDolby()) {
                                        str = "Dolby";
                                    } else {
                                        str = "Native media";
                                    }
                                    AudioCodecKind codec16 = this.format.getCodec();
                                    int i1113 = this.pcmChannels;
                                    int i1114 = this.pcmChannelMask;
                                    int channelCount16 = track.getChannelCount();
                                    int mask17 = next.getMask();
                                    String label17 = next.getLabel();
                                    if (this.channelRemixer != null) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    list = arrayListCandidates;
                                    function17.invoke(str + " output: codec=" + codec16 + " decodedChannels=" + i1113 + " decodedMask=" + i1114 + " trackChannels=" + channelCount16 + " trackMask=" + mask17 + " layout=" + label17 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                    Result.constructor-impl(Unit.INSTANCE);
                                } else {
                                    list = arrayListCandidates;
                                }
                                if (this.musicSurround == null) {
                                    Result.Companion companion111115 = Result.Companion;
                                    AudioRenderer audioRenderer1113 = this;
                                    this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                    Result.constructor-impl(Unit.INSTANCE);
                                    return;
                                }
                                return;
                                if (!(th instanceof InterruptedException)) {
                                    throw th;
                                }
                                audioTrack = this.track;
                                if (audioTrack != null) {
                                    fpShutTrackTrack(audioTrack);
                                    Result.Companion companion111116 = Result.Companion;
                                    audioTrack.release();
                                    obj = Result.constructor-impl(Unit.INSTANCE);
                                    Result.box-impl(obj);
                                }
                                this.track = null;
                                if (!z2) {
                                    i2 = 2;
                                } else {
                                    if (this.musicSurroundEnabled) {
                                        throw th;
                                    }
                                    if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                                        throw th;
                                    }
                                    i2 = 2;
                                    if (this.format.getChannels() != 2) {
                                        throw th;
                                    }
                                }
                                Result.Companion companion111117 = Result.Companion;
                                this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                                Result.constructor-impl(Unit.INSTANCE);
                                th2 = th;
                                z9 = z;
                                z6 = z2;
                                z8 = z3;
                                musicOutputSelection2 = musicOutputSelection;
                                it4 = it;
                                arrayListCandidates = list;
                            }
                        } catch (Throwable th20) {
                            th = th20;
                            z = z9;
                        }
                    } else {
                        z = z9;
                        z2 = z6;
                        z3 = z8;
                        it = it4;
                        musicOutputSelection = musicOutputSelection2;
                        z4 = z10;
                    }
                    if (!z4) {
                        this.channelRemixer = pcmChannelRemixer;
                        fpRewindApacMixers();
                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                        fpWireTrackInserts(track);
                        if (z2) {
                            Result.Companion companion111118 = Result.Companion;
                            AudioRenderer audioRenderer1114 = this;
                            Function1<String, Unit> function18 = this.report;
                            if (this.format.getCodec().getDolby()) {
                                str = "Dolby";
                            } else {
                                str = "Native media";
                            }
                            AudioCodecKind codec17 = this.format.getCodec();
                            int i1115 = this.pcmChannels;
                            int i1116 = this.pcmChannelMask;
                            int channelCount17 = track.getChannelCount();
                            int mask18 = next.getMask();
                            String label18 = next.getLabel();
                            if (this.channelRemixer != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            list = arrayListCandidates;
                            function18.invoke(str + " output: codec=" + codec17 + " decodedChannels=" + i1115 + " decodedMask=" + i1116 + " trackChannels=" + channelCount17 + " trackMask=" + mask18 + " layout=" + label18 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                            Result.constructor-impl(Unit.INSTANCE);
                        } else {
                            list = arrayListCandidates;
                        }
                        if (this.musicSurround == null) {
                            Result.Companion companion111119 = Result.Companion;
                            AudioRenderer audioRenderer1115 = this;
                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                            Result.constructor-impl(Unit.INSTANCE);
                            return;
                        }
                        return;
                    }
                    if (z2) {
                        if (this.pcmChannelMask != next.getMask()) {
                        }
                        this.channelRemixer = pcmChannelRemixer;
                        fpRewindApacMixers();
                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                        fpWireTrackInserts(track);
                        if (z2) {
                            Result.Companion companion1111110 = Result.Companion;
                            AudioRenderer audioRenderer1116 = this;
                            Function1<String, Unit> function19 = this.report;
                            if (this.format.getCodec().getDolby()) {
                                str = "Dolby";
                            } else {
                                str = "Native media";
                            }
                            AudioCodecKind codec18 = this.format.getCodec();
                            int i1117 = this.pcmChannels;
                            int i1118 = this.pcmChannelMask;
                            int channelCount18 = track.getChannelCount();
                            int mask19 = next.getMask();
                            String label19 = next.getLabel();
                            if (this.channelRemixer != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            list = arrayListCandidates;
                            function19.invoke(str + " output: codec=" + codec18 + " decodedChannels=" + i1117 + " decodedMask=" + i1118 + " trackChannels=" + channelCount18 + " trackMask=" + mask19 + " layout=" + label19 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                            Result.constructor-impl(Unit.INSTANCE);
                        } else {
                            list = arrayListCandidates;
                        }
                        if (this.musicSurround == null) {
                            Result.Companion companion1111111 = Result.Companion;
                            AudioRenderer audioRenderer1117 = this;
                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                            Result.constructor-impl(Unit.INSTANCE);
                            return;
                        }
                        return;
                    }
                    if (z3) {
                        if (next.getChannels() == i) {
                            if (this.pcmChannelMask != next.getMask()) {
                            }
                        }
                        this.channelRemixer = pcmChannelRemixer;
                        fpRewindApacMixers();
                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                        fpWireTrackInserts(track);
                        if (z2) {
                            Result.Companion companion1111112 = Result.Companion;
                            AudioRenderer audioRenderer1118 = this;
                            Function1<String, Unit> function110 = this.report;
                            if (this.format.getCodec().getDolby()) {
                                str = "Dolby";
                            } else {
                                str = "Native media";
                            }
                            AudioCodecKind codec19 = this.format.getCodec();
                            int i1119 = this.pcmChannels;
                            int i11110 = this.pcmChannelMask;
                            int channelCount19 = track.getChannelCount();
                            int mask110 = next.getMask();
                            String label110 = next.getLabel();
                            if (this.channelRemixer != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            list = arrayListCandidates;
                            function110.invoke(str + " output: codec=" + codec19 + " decodedChannels=" + i1119 + " decodedMask=" + i11110 + " trackChannels=" + channelCount19 + " trackMask=" + mask110 + " layout=" + label110 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                            Result.constructor-impl(Unit.INSTANCE);
                        } else {
                            list = arrayListCandidates;
                        }
                        if (this.musicSurround == null) {
                            Result.Companion companion1111113 = Result.Companion;
                            AudioRenderer audioRenderer1119 = this;
                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                            Result.constructor-impl(Unit.INSTANCE);
                            return;
                        }
                        return;
                    }
                    this.channelRemixer = pcmChannelRemixer;
                    fpRewindApacMixers();
                    AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                    fpWireTrackInserts(track);
                    if (z2) {
                        Result.Companion companion1111114 = Result.Companion;
                        AudioRenderer audioRenderer11110 = this;
                        Function1<String, Unit> function111 = this.report;
                        if (this.format.getCodec().getDolby()) {
                            str = "Dolby";
                        } else {
                            str = "Native media";
                        }
                        AudioCodecKind codec110 = this.format.getCodec();
                        int i11111 = this.pcmChannels;
                        int i11112 = this.pcmChannelMask;
                        int channelCount110 = track.getChannelCount();
                        int mask111 = next.getMask();
                        String label111 = next.getLabel();
                        if (this.channelRemixer != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        list = arrayListCandidates;
                        function111.invoke(str + " output: codec=" + codec110 + " decodedChannels=" + i11111 + " decodedMask=" + i11112 + " trackChannels=" + channelCount110 + " trackMask=" + mask111 + " layout=" + label111 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                        Result.constructor-impl(Unit.INSTANCE);
                    } else {
                        list = arrayListCandidates;
                    }
                    if (this.musicSurround == null) {
                        Result.Companion companion1111115 = Result.Companion;
                        AudioRenderer audioRenderer11111 = this;
                        this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                        Result.constructor-impl(Unit.INSTANCE);
                        return;
                    }
                    return;
                }
                try {
                    if (this.pcmChannels != i2 || next.getChannels() <= i2) {
                        i = 1;
                    } else {
                        i = 1;
                        try {
                            pcmUpmixerSessionCreatePcmUpmixer$default = PluginRegistry.createPcmUpmixer$default(PluginRegistry.INSTANCE, this.format.getSampleRate(), new SurroundLayoutSpec(next.getChannels(), next.getMask(), next.getLabel()), this.requestedMusicSurroundLevels.fpOpToSdkSpec(), 0, 8, (Object) null);
                            if (pcmUpmixerSessionCreatePcmUpmixer$default != null) {
                                fpReconcileSoftLimiter(pcmUpmixerSessionCreatePcmUpmixer$default);
                                fpReconcileTidyBassControl(pcmUpmixerSessionCreatePcmUpmixer$default);
                            }
                            this.musicSurround = pcmUpmixerSessionCreatePcmUpmixer$default;
                            if (z8) {
                                throw new IllegalStateException(("Upmixer unavailable for " + next.getLabel()).toString());
                            }
                            PreparedTrack preparedTrackFpStageTrack2 = fpStageTrack(next);
                            fpDeployTrack(next, preparedTrackFpStageTrack2);
                            track = preparedTrackFpStageTrack2.getTrack();
                            if (z9) {
                                Result.Companion companion23 = Result.Companion;
                                AudioRenderer audioRenderer20 = this;
                                Function1<String, Unit> function20 = this.report;
                                String label20 = next.getLabel();
                                z = z9;
                                int channels2 = next.getChannels();
                                z2 = z6;
                                int mask20 = next.getMask();
                                z3 = z8;
                                boolean z12 = !Intrinsics.areEqual(next, CollectionsKt.firstOrNull(arrayListCandidates));
                                if (musicOutputSelection2 != null) {
                                    mode = "DEFAULT";
                                } else {
                                    mode = "DEFAULT";
                                }
                                it = it4;
                                Object obj8 = mode;
                                musicOutputSelection = musicOutputSelection2;
                                StringBuilder sb2 = new StringBuilder();
                                z4 = z10;
                                sb2.append("Audio: media output selected layout=");
                                sb2.append(label20);
                                sb2.append(" channels=");
                                sb2.append(channels2);
                                sb2.append(" mask=");
                                sb2.append(mask20);
                                sb2.append(" fallback=");
                                sb2.append(z12);
                                sb2.append(" policy=");
                                sb2.append(obj8);
                                function20.invoke(sb2.toString());
                                Result.constructor-impl(Unit.INSTANCE);
                            } else {
                                z = z9;
                                z2 = z6;
                                z3 = z8;
                                it = it4;
                                musicOutputSelection = musicOutputSelection2;
                                z4 = z10;
                            }
                            if (!z4) {
                                this.channelRemixer = pcmChannelRemixer;
                                fpRewindApacMixers();
                                AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                fpWireTrackInserts(track);
                                if (z2) {
                                    Result.Companion companion1111116 = Result.Companion;
                                    AudioRenderer audioRenderer11112 = this;
                                    Function1<String, Unit> function112 = this.report;
                                    if (this.format.getCodec().getDolby()) {
                                        str = "Dolby";
                                    } else {
                                        str = "Native media";
                                    }
                                    AudioCodecKind codec111 = this.format.getCodec();
                                    int i11113 = this.pcmChannels;
                                    int i11114 = this.pcmChannelMask;
                                    int channelCount111 = track.getChannelCount();
                                    int mask112 = next.getMask();
                                    String label112 = next.getLabel();
                                    if (this.channelRemixer != null) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    list = arrayListCandidates;
                                    function112.invoke(str + " output: codec=" + codec111 + " decodedChannels=" + i11113 + " decodedMask=" + i11114 + " trackChannels=" + channelCount111 + " trackMask=" + mask112 + " layout=" + label112 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                    Result.constructor-impl(Unit.INSTANCE);
                                } else {
                                    list = arrayListCandidates;
                                }
                                if (this.musicSurround == null) {
                                    Result.Companion companion1111117 = Result.Companion;
                                    AudioRenderer audioRenderer11113 = this;
                                    this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                    Result.constructor-impl(Unit.INSTANCE);
                                    return;
                                }
                                return;
                            }
                            if (z2) {
                                if (this.pcmChannelMask != next.getMask()) {
                                }
                                this.channelRemixer = pcmChannelRemixer;
                                fpRewindApacMixers();
                                AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                fpWireTrackInserts(track);
                                if (z2) {
                                    Result.Companion companion1111118 = Result.Companion;
                                    AudioRenderer audioRenderer11114 = this;
                                    Function1<String, Unit> function113 = this.report;
                                    if (this.format.getCodec().getDolby()) {
                                        str = "Dolby";
                                    } else {
                                        str = "Native media";
                                    }
                                    AudioCodecKind codec112 = this.format.getCodec();
                                    int i11115 = this.pcmChannels;
                                    int i11116 = this.pcmChannelMask;
                                    int channelCount112 = track.getChannelCount();
                                    int mask113 = next.getMask();
                                    String label113 = next.getLabel();
                                    if (this.channelRemixer != null) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    list = arrayListCandidates;
                                    function113.invoke(str + " output: codec=" + codec112 + " decodedChannels=" + i11115 + " decodedMask=" + i11116 + " trackChannels=" + channelCount112 + " trackMask=" + mask113 + " layout=" + label113 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                    Result.constructor-impl(Unit.INSTANCE);
                                } else {
                                    list = arrayListCandidates;
                                }
                                if (this.musicSurround == null) {
                                    Result.Companion companion1111119 = Result.Companion;
                                    AudioRenderer audioRenderer11115 = this;
                                    this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                    Result.constructor-impl(Unit.INSTANCE);
                                    return;
                                }
                                return;
                            }
                            if (z3) {
                                if (next.getChannels() == i) {
                                    if (this.pcmChannelMask != next.getMask()) {
                                    }
                                }
                                this.channelRemixer = pcmChannelRemixer;
                                fpRewindApacMixers();
                                AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                                fpWireTrackInserts(track);
                                if (z2) {
                                    Result.Companion companion11111110 = Result.Companion;
                                    AudioRenderer audioRenderer11116 = this;
                                    Function1<String, Unit> function114 = this.report;
                                    if (this.format.getCodec().getDolby()) {
                                        str = "Dolby";
                                    } else {
                                        str = "Native media";
                                    }
                                    AudioCodecKind codec113 = this.format.getCodec();
                                    int i11117 = this.pcmChannels;
                                    int i11118 = this.pcmChannelMask;
                                    int channelCount113 = track.getChannelCount();
                                    int mask114 = next.getMask();
                                    String label114 = next.getLabel();
                                    if (this.channelRemixer != null) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    list = arrayListCandidates;
                                    function114.invoke(str + " output: codec=" + codec113 + " decodedChannels=" + i11117 + " decodedMask=" + i11118 + " trackChannels=" + channelCount113 + " trackMask=" + mask114 + " layout=" + label114 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                    Result.constructor-impl(Unit.INSTANCE);
                                } else {
                                    list = arrayListCandidates;
                                }
                                if (this.musicSurround == null) {
                                    Result.Companion companion11111111 = Result.Companion;
                                    AudioRenderer audioRenderer11117 = this;
                                    this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                    Result.constructor-impl(Unit.INSTANCE);
                                    return;
                                }
                                return;
                            }
                            this.channelRemixer = pcmChannelRemixer;
                            fpRewindApacMixers();
                            AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                            fpWireTrackInserts(track);
                            if (z2) {
                                Result.Companion companion11111112 = Result.Companion;
                                AudioRenderer audioRenderer11118 = this;
                                Function1<String, Unit> function115 = this.report;
                                if (this.format.getCodec().getDolby()) {
                                    str = "Dolby";
                                } else {
                                    str = "Native media";
                                }
                                AudioCodecKind codec114 = this.format.getCodec();
                                int i11119 = this.pcmChannels;
                                int i111110 = this.pcmChannelMask;
                                int channelCount114 = track.getChannelCount();
                                int mask115 = next.getMask();
                                String label115 = next.getLabel();
                                if (this.channelRemixer != null) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                list = arrayListCandidates;
                                function115.invoke(str + " output: codec=" + codec114 + " decodedChannels=" + i11119 + " decodedMask=" + i111110 + " trackChannels=" + channelCount114 + " trackMask=" + mask115 + " layout=" + label115 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                                Result.constructor-impl(Unit.INSTANCE);
                            } else {
                                list = arrayListCandidates;
                            }
                            if (this.musicSurround == null) {
                                Result.Companion companion11111113 = Result.Companion;
                                AudioRenderer audioRenderer11119 = this;
                                this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                                Result.constructor-impl(Unit.INSTANCE);
                                return;
                            }
                            return;
                        } catch (Throwable th21) {
                            th = th21;
                            z = z9;
                            z2 = z6;
                            z3 = z8;
                            it = it4;
                            musicOutputSelection = musicOutputSelection2;
                            list = arrayListCandidates;
                            th = th;
                            if (!(th instanceof InterruptedException)) {
                                throw th;
                            }
                            audioTrack = this.track;
                            if (audioTrack != null) {
                                fpShutTrackTrack(audioTrack);
                                Result.Companion companion1111120 = Result.Companion;
                                audioTrack.release();
                                obj = Result.constructor-impl(Unit.INSTANCE);
                                Result.box-impl(obj);
                            }
                            this.track = null;
                            if (!z2) {
                                i2 = 2;
                            } else {
                                if (this.musicSurroundEnabled) {
                                    throw th;
                                }
                                if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                                    throw th;
                                }
                                i2 = 2;
                                if (this.format.getChannels() != 2) {
                                    throw th;
                                }
                            }
                            Result.Companion companion1111121 = Result.Companion;
                            this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                            Result.constructor-impl(Unit.INSTANCE);
                            th2 = th;
                            z9 = z;
                            z6 = z2;
                            z8 = z3;
                            musicOutputSelection2 = musicOutputSelection;
                            it4 = it;
                            arrayListCandidates = list;
                        }
                    }
                    pcmUpmixerSessionCreatePcmUpmixer$default = null;
                    this.musicSurround = pcmUpmixerSessionCreatePcmUpmixer$default;
                    if (z8) {
                        throw new IllegalStateException(("Upmixer unavailable for " + next.getLabel()).toString());
                    }
                    PreparedTrack preparedTrackFpStageTrack3 = fpStageTrack(next);
                    fpDeployTrack(next, preparedTrackFpStageTrack3);
                    track = preparedTrackFpStageTrack3.getTrack();
                    if (z9) {
                        Result.Companion companion24 = Result.Companion;
                        AudioRenderer audioRenderer21 = this;
                        Function1<String, Unit> function21 = this.report;
                        String label21 = next.getLabel();
                        z = z9;
                        int channels3 = next.getChannels();
                        z2 = z6;
                        int mask21 = next.getMask();
                        z3 = z8;
                        boolean z13 = !Intrinsics.areEqual(next, CollectionsKt.firstOrNull(arrayListCandidates));
                        if (musicOutputSelection2 != null) {
                            mode = "DEFAULT";
                        } else {
                            mode = "DEFAULT";
                        }
                        it = it4;
                        Object obj9 = mode;
                        musicOutputSelection = musicOutputSelection2;
                        StringBuilder sb3 = new StringBuilder();
                        z4 = z10;
                        sb3.append("Audio: media output selected layout=");
                        sb3.append(label21);
                        sb3.append(" channels=");
                        sb3.append(channels3);
                        sb3.append(" mask=");
                        sb3.append(mask21);
                        sb3.append(" fallback=");
                        sb3.append(z13);
                        sb3.append(" policy=");
                        sb3.append(obj9);
                        function21.invoke(sb3.toString());
                        Result.constructor-impl(Unit.INSTANCE);
                    } else {
                        z = z9;
                        z2 = z6;
                        z3 = z8;
                        it = it4;
                        musicOutputSelection = musicOutputSelection2;
                        z4 = z10;
                    }
                    if (!z4) {
                        this.channelRemixer = pcmChannelRemixer;
                        fpRewindApacMixers();
                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                        fpWireTrackInserts(track);
                        if (z2) {
                            Result.Companion companion11111114 = Result.Companion;
                            AudioRenderer audioRenderer111110 = this;
                            Function1<String, Unit> function116 = this.report;
                            if (this.format.getCodec().getDolby()) {
                                str = "Dolby";
                            } else {
                                str = "Native media";
                            }
                            AudioCodecKind codec115 = this.format.getCodec();
                            int i111111 = this.pcmChannels;
                            int i111112 = this.pcmChannelMask;
                            int channelCount115 = track.getChannelCount();
                            int mask116 = next.getMask();
                            String label116 = next.getLabel();
                            if (this.channelRemixer != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            list = arrayListCandidates;
                            function116.invoke(str + " output: codec=" + codec115 + " decodedChannels=" + i111111 + " decodedMask=" + i111112 + " trackChannels=" + channelCount115 + " trackMask=" + mask116 + " layout=" + label116 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                            Result.constructor-impl(Unit.INSTANCE);
                        } else {
                            list = arrayListCandidates;
                        }
                        if (this.musicSurround == null) {
                            Result.Companion companion11111115 = Result.Companion;
                            AudioRenderer audioRenderer111111 = this;
                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                            Result.constructor-impl(Unit.INSTANCE);
                            return;
                        }
                        return;
                    }
                    if (z2) {
                        if (this.pcmChannelMask != next.getMask()) {
                        }
                        this.channelRemixer = pcmChannelRemixer;
                        fpRewindApacMixers();
                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                        fpWireTrackInserts(track);
                        if (z2) {
                            Result.Companion companion11111116 = Result.Companion;
                            AudioRenderer audioRenderer111112 = this;
                            Function1<String, Unit> function117 = this.report;
                            if (this.format.getCodec().getDolby()) {
                                str = "Dolby";
                            } else {
                                str = "Native media";
                            }
                            AudioCodecKind codec116 = this.format.getCodec();
                            int i111113 = this.pcmChannels;
                            int i111114 = this.pcmChannelMask;
                            int channelCount116 = track.getChannelCount();
                            int mask117 = next.getMask();
                            String label117 = next.getLabel();
                            if (this.channelRemixer != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            list = arrayListCandidates;
                            function117.invoke(str + " output: codec=" + codec116 + " decodedChannels=" + i111113 + " decodedMask=" + i111114 + " trackChannels=" + channelCount116 + " trackMask=" + mask117 + " layout=" + label117 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                            Result.constructor-impl(Unit.INSTANCE);
                        } else {
                            list = arrayListCandidates;
                        }
                        if (this.musicSurround == null) {
                            Result.Companion companion11111117 = Result.Companion;
                            AudioRenderer audioRenderer111113 = this;
                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                            Result.constructor-impl(Unit.INSTANCE);
                            return;
                        }
                        return;
                    }
                    if (z3) {
                        if (next.getChannels() == i) {
                            if (this.pcmChannelMask != next.getMask()) {
                            }
                        }
                        this.channelRemixer = pcmChannelRemixer;
                        fpRewindApacMixers();
                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                        fpWireTrackInserts(track);
                        if (z2) {
                            Result.Companion companion11111118 = Result.Companion;
                            AudioRenderer audioRenderer111114 = this;
                            Function1<String, Unit> function118 = this.report;
                            if (this.format.getCodec().getDolby()) {
                                str = "Dolby";
                            } else {
                                str = "Native media";
                            }
                            AudioCodecKind codec117 = this.format.getCodec();
                            int i111115 = this.pcmChannels;
                            int i111116 = this.pcmChannelMask;
                            int channelCount117 = track.getChannelCount();
                            int mask118 = next.getMask();
                            String label118 = next.getLabel();
                            if (this.channelRemixer != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            list = arrayListCandidates;
                            function118.invoke(str + " output: codec=" + codec117 + " decodedChannels=" + i111115 + " decodedMask=" + i111116 + " trackChannels=" + channelCount117 + " trackMask=" + mask118 + " layout=" + label118 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                            Result.constructor-impl(Unit.INSTANCE);
                        } else {
                            list = arrayListCandidates;
                        }
                        if (this.musicSurround == null) {
                            Result.Companion companion11111119 = Result.Companion;
                            AudioRenderer audioRenderer111115 = this;
                            this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                            Result.constructor-impl(Unit.INSTANCE);
                            return;
                        }
                        return;
                    }
                    this.channelRemixer = pcmChannelRemixer;
                    fpRewindApacMixers();
                    AudioOutputCapabilities.INSTANCE.trackOpened$shared(track);
                    fpWireTrackInserts(track);
                    if (z2) {
                        Result.Companion companion111111110 = Result.Companion;
                        AudioRenderer audioRenderer111116 = this;
                        Function1<String, Unit> function119 = this.report;
                        if (this.format.getCodec().getDolby()) {
                            str = "Dolby";
                        } else {
                            str = "Native media";
                        }
                        AudioCodecKind codec118 = this.format.getCodec();
                        int i111117 = this.pcmChannels;
                        int i111118 = this.pcmChannelMask;
                        int channelCount118 = track.getChannelCount();
                        int mask119 = next.getMask();
                        String label119 = next.getLabel();
                        if (this.channelRemixer != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        list = arrayListCandidates;
                        function119.invoke(str + " output: codec=" + codec118 + " decodedChannels=" + i111117 + " decodedMask=" + i111118 + " trackChannels=" + channelCount118 + " trackMask=" + mask119 + " layout=" + label119 + " converted=" + z5 + " upmix=false; physical-speaker-routing-requires-vehicle-validation");
                        Result.constructor-impl(Unit.INSTANCE);
                    } else {
                        list = arrayListCandidates;
                    }
                    if (this.musicSurround == null) {
                        Result.Companion companion111111111 = Result.Companion;
                        AudioRenderer audioRenderer111117 = this;
                        this.report.invoke("Audio: music upmix layout=" + next.getLabel() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " frameBytes=" + this.frameBytes + " fallback=" + (!Intrinsics.areEqual(next, CollectionsKt.first(list))));
                        Result.constructor-impl(Unit.INSTANCE);
                        return;
                    }
                    return;
                } catch (Throwable th22) {
                    th = th22;
                    z = z9;
                    z2 = z6;
                    z3 = z8;
                    it = it4;
                    musicOutputSelection = musicOutputSelection2;
                    list = arrayListCandidates;
                    th = th;
                    if (!(th instanceof InterruptedException)) {
                        throw th;
                    }
                    audioTrack = this.track;
                    if (audioTrack != null) {
                        fpShutTrackTrack(audioTrack);
                        Result.Companion companion1111122 = Result.Companion;
                        audioTrack.release();
                        obj = Result.constructor-impl(Unit.INSTANCE);
                        Result.box-impl(obj);
                    }
                    this.track = null;
                    if (!z2) {
                        i2 = 2;
                    } else {
                        if (this.musicSurroundEnabled) {
                            throw th;
                        }
                        if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                            throw th;
                        }
                        i2 = 2;
                        if (this.format.getChannels() != 2) {
                            throw th;
                        }
                    }
                    Result.Companion companion1111123 = Result.Companion;
                    this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
                    Result.constructor-impl(Unit.INSTANCE);
                    th2 = th;
                    z9 = z;
                    z6 = z2;
                    z8 = z3;
                    musicOutputSelection2 = musicOutputSelection;
                    it4 = it;
                    arrayListCandidates = list;
                }
            } catch (Throwable th23) {
                th = th23;
                z = z9;
                z2 = z6;
                z3 = z8;
                it = it4;
                musicOutputSelection = musicOutputSelection2;
            }
            if (!(th instanceof InterruptedException)) {
                throw th;
            }
            audioTrack = this.track;
            if (audioTrack != null) {
                fpShutTrackTrack(audioTrack);
                Result.Companion companion1111124 = Result.Companion;
                audioTrack.release();
                obj = Result.constructor-impl(Unit.INSTANCE);
                Result.box-impl(obj);
            }
            this.track = null;
            if (!z2) {
                i2 = 2;
            } else {
                if (this.musicSurroundEnabled) {
                    throw th;
                }
                if (Intrinsics.areEqual(this.format.getAudioType(), "media")) {
                    throw th;
                }
                i2 = 2;
                if (this.format.getChannels() != 2) {
                    throw th;
                }
            }
            Result.Companion companion1111125 = Result.Companion;
            this.report.invoke("Audio: media output rejected layout=" + next.getLabel() + " channels=" + next.getChannels() + " mask=" + next.getMask() + " reason=" + th.getClass().getSimpleName() + "; trying next layout");
            Result.constructor-impl(Unit.INSTANCE);
            th2 = th;
            z9 = z;
            z6 = z2;
            z8 = z3;
            musicOutputSelection2 = musicOutputSelection;
            it4 = it;
            arrayListCandidates = list;
        }
        if (th2 != null) {
            throw th2;
        }
        throw new IllegalStateException("No playable PCM output layout");
    }

    /* JADX INFO: compiled from: AudioRenderer.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioRenderer$PreparedTrack;", "", "track", "Landroid/media/AudioTrack;", "selection", "Lcom/shilapi/xcertplay/media/AudioChannelSelection;", "attributes", "Landroid/media/AudioAttributes;", "legacyStream", "", "routeLabel", "", "startBytes", "capacityBytes", "bufferedApac", "", "realtimeCompressedMedia", "<init>", "(Landroid/media/AudioTrack;Lcom/shilapi/xcertplay/media/AudioChannelSelection;Landroid/media/AudioAttributes;Ljava/lang/Integer;Ljava/lang/String;IIZZ)V", "getTrack", "()Landroid/media/AudioTrack;", "getSelection", "()Lcom/shilapi/xcertplay/media/AudioChannelSelection;", "getAttributes", "()Landroid/media/AudioAttributes;", "getLegacyStream", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRouteLabel", "()Ljava/lang/String;", "getStartBytes", "()I", "getCapacityBytes", "getBufferedApac", "()Z", "getRealtimeCompressedMedia", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final class PreparedTrack {
        private final AudioAttributes attributes;
        private final boolean bufferedApac;
        private final int capacityBytes;
        private final Integer legacyStream;
        private final boolean realtimeCompressedMedia;
        private final String routeLabel;
        private final AudioChannelSelection selection;
        private final int startBytes;
        private final AudioTrack track;

        public PreparedTrack(AudioTrack audioTrack, AudioChannelSelection audioChannelSelection, AudioAttributes audioAttributes, Integer num, String str, int i, int i2, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(audioTrack, "track");
            Intrinsics.checkNotNullParameter(audioChannelSelection, "selection");
            Intrinsics.checkNotNullParameter(audioAttributes, "attributes");
            Intrinsics.checkNotNullParameter(str, "routeLabel");
            this.track = audioTrack;
            this.selection = audioChannelSelection;
            this.attributes = audioAttributes;
            this.legacyStream = num;
            this.routeLabel = str;
            this.startBytes = i;
            this.capacityBytes = i2;
            this.bufferedApac = z;
            this.realtimeCompressedMedia = z2;
        }

        public final AudioTrack getTrack() {
            return this.track;
        }

        public final AudioChannelSelection getSelection() {
            return this.selection;
        }

        public final AudioAttributes getAttributes() {
            return this.attributes;
        }

        /* JADX INFO: renamed from: fpFetchLegacyStream, reason: from getter */
        public final Integer getLegacyStream() {
            return this.legacyStream;
        }

        /* JADX INFO: renamed from: fpFetchCourseCaption, reason: from getter */
        public final String getRouteLabel() {
            return this.routeLabel;
        }

        /* JADX INFO: renamed from: fpFetchLaunchBytes, reason: from getter */
        public final int getStartBytes() {
            return this.startBytes;
        }

        /* JADX INFO: renamed from: fpFetchCapacityBytes, reason: from getter */
        public final int getCapacityBytes() {
            return this.capacityBytes;
        }

        /* JADX INFO: renamed from: fpFetchBufferedApac, reason: from getter */
        public final boolean getBufferedApac() {
            return this.bufferedApac;
        }

        /* JADX INFO: renamed from: fpFetchRealtimeCompressedMedia, reason: from getter */
        public final boolean getRealtimeCompressedMedia() {
            return this.realtimeCompressedMedia;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x012d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0142  */
    /* JADX WARN: Code duplicated, block: B:57:0x0145  */
    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:62:0x01af A[Catch: all -> 0x01f9, TryCatch #1 {all -> 0x01f9, blocks: (B:60:0x01a5, B:62:0x01af, B:64:0x01b9, B:66:0x01e1, B:67:0x01ec, B:68:0x01ed, B:69:0x01f8), top: B:86:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b9 A[Catch: all -> 0x01f9, TryCatch #1 {all -> 0x01f9, blocks: (B:60:0x01a5, B:62:0x01af, B:64:0x01b9, B:66:0x01e1, B:67:0x01ec, B:68:0x01ed, B:69:0x01f8), top: B:86:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01e1 A[Catch: all -> 0x01f9, TryCatch #1 {all -> 0x01f9, blocks: (B:60:0x01a5, B:62:0x01af, B:64:0x01b9, B:66:0x01e1, B:67:0x01ec, B:68:0x01ed, B:69:0x01f8), top: B:86:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ed A[Catch: all -> 0x01f9, TryCatch #1 {all -> 0x01f9, blocks: (B:60:0x01a5, B:62:0x01af, B:64:0x01b9, B:66:0x01e1, B:67:0x01ec, B:68:0x01ed, B:69:0x01f8), top: B:86:0x01a5 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x015e, please report this as an issue */
    private final PreparedTrack fpStageTrack(MusicSurroundLayout musicSurroundLayout) throws InterruptedException {
        int i;
        final MediaAudioBuffer.Plan plan;
        MediaAudioBuffer.Plan planCopy$default;
        Ref.ObjectRef objectRef;
        final AudioChannelSelection audioChannelSelection;
        final AudioRenderer audioRenderer;
        final Ref.ObjectRef objectRef2;
        final Ref.ObjectRef objectRef3;
        MediaAudioBuffer.Plan plan2;
        AudioTrack audioTrackPrepareTrack$buildUsageTrackWithHeapFallback;
        String str;
        fpGuardRunning();
        this.diagnosticStage = "track-buffer-size";
        final int mask = musicSurroundLayout.getMask();
        int minBufferSize = AudioTrack.getMinBufferSize(this.format.getSampleRate(), mask, 2);
        if (minBufferSize <= 0) {
            DiagnosticLog.e("xcertplay-usb", "AudioTrack buffer size unavailable rate=" + this.format.getSampleRate() + " channels=" + this.format.getChannels());
            try {
                Result.Companion companion = Result.Companion;
                AudioRenderer audioRenderer2 = this;
                this.report.invoke("Audio: track unavailable api=" + Build.VERSION.SDK_INT + " stage=" + this.diagnosticStage + " audioType=" + this.format.getAudioType() + " codec=" + this.format.getCodec() + " rate=" + this.format.getSampleRate() + " channels=" + this.format.getChannels() + " minBufferResult=" + minBufferSize);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            throw new IllegalStateException("AudioTrack buffer unavailable for " + musicSurroundLayout.getLabel());
        }
        AudioChannelSelection audioChannelSelectionFpOpMappedSelection = fpOpMappedSelection();
        final int iFpChOverride = fpChOverride(audioChannelSelectionFpOpMappedSelection.getChannel());
        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        Integer numValueOf = Integer.valueOf(iFpChOverride);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        objectRef4.element = numValueOf;
        final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
        objectRef5.element = fpSoundAttributesForCore(audioChannelSelectionFpOpMappedSelection, iFpChOverride);
        final MediaAudioBuffer.Plan plan3 = MediaAudioBuffer.INSTANCE.plan(audioChannelSelectionFpOpMappedSelection.getChannel() == AudioChannel.MEDIA, this.format.getSampleRate(), musicSurroundLayout.getChannels(), minBufferSize, this.mediaBufferMillis);
        final int sampleRate = this.format.getSampleRate() * musicSurroundLayout.getChannels() * 2;
        boolean z = this.nonBlockingMusicWrites && this.format.getCodec() == AudioCodecKind.APAC && Build.VERSION.SDK_INT >= 31;
        boolean z2 = audioChannelSelectionFpOpMappedSelection.getChannel() == AudioChannel.MEDIA && this.format.getPayloadType() == 102 && this.format.getCodec() != AudioCodecKind.LPCM;
        if (audioChannelSelectionFpOpMappedSelection.getChannel() != AudioChannel.MEDIA || Build.VERSION.SDK_INT < 31) {
            i = 0;
        } else {
            i = (int) ((((long) sampleRate) * (z2 ? 750L : 600L)) / 1000);
        }
        int i2 = z2 ? (int) ((((long) sampleRate) * 480) / 1000) : 0;
        int i3 = (int) ((((long) sampleRate) * 6) / 5);
        try {
            if (z) {
                planCopy$default = MediaAudioBuffer.Plan.copy$default(plan3, Math.max(plan3.fpFetchTrackRingBytes(), i3), 0, 2, null);
            } else if (z2) {
                planCopy$default = plan3.copy(Math.max(plan3.fpFetchTrackRingBytes() + (sampleRate / 5), i), Math.max(plan3.fpFetchLaunchBytes(), i2));
            } else {
                if (i > 0) {
                    planCopy$default = MediaAudioBuffer.Plan.copy$default(plan3, Math.max(plan3.fpFetchTrackRingBytes(), i), 0, 2, null);
                } else {
                    plan = plan3;
                }
                objectRef = new Ref.ObjectRef();
                this.diagnosticStage = "track-build";
                if (iFpChOverride == 0) {
                    objectRef5.element = fpSoundAttributesFor(audioChannelSelectionFpOpMappedSelection);
                    if (this.assistantUsesVoiceCommunicationOutput) {
                        str = "siri-voice-communication";
                    } else if (this.format.getSpeechUsesMediaOutput()) {
                        str = "speech-media-output";
                    } else {
                        str = "usage";
                    }
                    objectRef.element = str;
                    MediaAudioBuffer.Plan plan4 = plan;
                    plan2 = plan4;
                    audioTrackPrepareTrack$buildUsageTrackWithHeapFallback = prepareTrack$buildUsageTrackWithHeapFallback(plan4, plan3, sampleRate, objectRef5, this, 2, mask);
                    objectRef2 = objectRef;
                    audioChannelSelection = audioChannelSelectionFpOpMappedSelection;
                    objectRef3 = objectRef4;
                    audioRenderer = this;
                } else {
                    final int i4 = 2;
                    objectRef.element = "streamType=" + iFpChOverride;
                    LegacyAudioFallback legacyAudioFallback = LegacyAudioFallback.INSTANCE;
                    Function0 function0 = new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda15
                        public final Object invoke() {
                            return AudioRenderer.prepareTrack$lambda$93(iFpChOverride, this, mask, i4, plan);
                        }
                    };
                    Function1 function1 = new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda16
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(AudioRenderer.prepareTrack$lambda$94((AudioTrack) obj));
                        }
                    };
                    Function1 function2 = new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda17
                        public final Object invoke(Object obj) {
                            return AudioRenderer.prepareTrack$lambda$95((AudioTrack) obj);
                        }
                    };
                    final MediaAudioBuffer.Plan plan5 = plan;
                    audioChannelSelection = audioChannelSelectionFpOpMappedSelection;
                    audioRenderer = this;
                    objectRef2 = objectRef;
                    objectRef3 = objectRef4;
                    Function0 function3 = new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda18
                        public final Object invoke() {
                            return AudioRenderer.prepareTrack$lambda$96(this.f$0, objectRef2, iFpChOverride, objectRef3, objectRef5, audioChannelSelection, plan5, plan3, sampleRate, i4, mask);
                        }
                    };
                    objectRef5 = objectRef5;
                    plan2 = plan5;
                    audioTrackPrepareTrack$buildUsageTrackWithHeapFallback = (AudioTrack) legacyAudioFallback.build(function0, function1, function2, function3);
                }
                audioRenderer.fpGuardRunning();
                if (audioTrackPrepareTrack$buildUsageTrackWithHeapFallback.getState() == 1) {
                    throw new IllegalStateException("AudioTrack not initialized".toString());
                }
                if (audioTrackPrepareTrack$buildUsageTrackWithHeapFallback.getChannelCount() == musicSurroundLayout.getChannels()) {
                    throw new IllegalStateException("AudioTrack channel count differs from requested layout".toString());
                }
                return new PreparedTrack(audioTrackPrepareTrack$buildUsageTrackWithHeapFallback, audioChannelSelection, AudioFocusCoordinatorKt.fpSoundTrackAttributesForSel(audioTrackPrepareTrack$buildUsageTrackWithHeapFallback, (AudioAttributes) objectRef5.element), (Integer) objectRef3.element, (String) objectRef2.element, plan2.fpFetchLaunchBytes(), audioTrackPrepareTrack$buildUsageTrackWithHeapFallback.getBufferSizeInFrames() * musicSurroundLayout.getChannels() * 2, z, z2);
            }
            audioRenderer.fpGuardRunning();
            if (audioTrackPrepareTrack$buildUsageTrackWithHeapFallback.getState() == 1) {
                throw new IllegalStateException("AudioTrack not initialized".toString());
            }
            if (audioTrackPrepareTrack$buildUsageTrackWithHeapFallback.getChannelCount() == musicSurroundLayout.getChannels()) {
                throw new IllegalStateException("AudioTrack channel count differs from requested layout".toString());
            }
            return new PreparedTrack(audioTrackPrepareTrack$buildUsageTrackWithHeapFallback, audioChannelSelection, AudioFocusCoordinatorKt.fpSoundTrackAttributesForSel(audioTrackPrepareTrack$buildUsageTrackWithHeapFallback, (AudioAttributes) objectRef5.element), (Integer) objectRef3.element, (String) objectRef2.element, plan2.fpFetchLaunchBytes(), audioTrackPrepareTrack$buildUsageTrackWithHeapFallback.getBufferSizeInFrames() * musicSurroundLayout.getChannels() * 2, z, z2);
        } catch (Throwable th2) {
            try {
                Result.Companion companion3 = Result.Companion;
                audioTrackPrepareTrack$buildUsageTrackWithHeapFallback.release();
                Result.constructor-impl(Unit.INSTANCE);
                throw th2;
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
                throw th2;
            }
        }
        plan = planCopy$default;
        objectRef = new Ref.ObjectRef();
        this.diagnosticStage = "track-build";
        if (iFpChOverride == 0) {
            objectRef5.element = fpSoundAttributesFor(audioChannelSelectionFpOpMappedSelection);
            if (this.assistantUsesVoiceCommunicationOutput) {
                str = "siri-voice-communication";
            } else if (this.format.getSpeechUsesMediaOutput()) {
                str = "speech-media-output";
            } else {
                str = "usage";
            }
            objectRef.element = str;
            MediaAudioBuffer.Plan plan6 = plan;
            plan2 = plan6;
            audioTrackPrepareTrack$buildUsageTrackWithHeapFallback = prepareTrack$buildUsageTrackWithHeapFallback(plan6, plan3, sampleRate, objectRef5, this, 2, mask);
            objectRef2 = objectRef;
            audioChannelSelection = audioChannelSelectionFpOpMappedSelection;
            objectRef3 = objectRef4;
            audioRenderer = this;
        } else {
            final int i5 = 2;
            objectRef.element = "streamType=" + iFpChOverride;
            LegacyAudioFallback legacyAudioFallback2 = LegacyAudioFallback.INSTANCE;
            Function0 function4 = new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda15
                public final Object invoke() {
                    return AudioRenderer.prepareTrack$lambda$93(iFpChOverride, this, mask, i5, plan);
                }
            };
            Function1 function5 = new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda16
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(AudioRenderer.prepareTrack$lambda$94((AudioTrack) obj));
                }
            };
            Function1 function6 = new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda17
                public final Object invoke(Object obj) {
                    return AudioRenderer.prepareTrack$lambda$95((AudioTrack) obj);
                }
            };
            final MediaAudioBuffer.Plan plan7 = plan;
            audioChannelSelection = audioChannelSelectionFpOpMappedSelection;
            audioRenderer = this;
            objectRef2 = objectRef;
            objectRef3 = objectRef4;
            Function0 function7 = new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda18
                public final Object invoke() {
                    return AudioRenderer.prepareTrack$lambda$96(this.f$0, objectRef2, iFpChOverride, objectRef3, objectRef5, audioChannelSelection, plan7, plan3, sampleRate, i5, mask);
                }
            };
            objectRef5 = objectRef5;
            plan2 = plan7;
            audioTrackPrepareTrack$buildUsageTrackWithHeapFallback = (AudioTrack) legacyAudioFallback2.build(function4, function5, function6, function7);
        }
    }

    private static final AudioTrack prepareTrack$buildUsageTrack(Ref.ObjectRef<AudioAttributes> objectRef, AudioRenderer audioRenderer, int i, int i2, int i3) {
        AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes((AudioAttributes) objectRef.element).setAudioFormat(audioRenderer.fpPcmShape(i, i2)).setTransferMode(1).setBufferSizeInBytes(i3).build();
        Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
        return audioTrackBuild;
    }

    private static final AudioTrack prepareTrack$buildUsageTrackWithHeapFallback(MediaAudioBuffer.Plan plan, MediaAudioBuffer.Plan plan2, int i, Ref.ObjectRef<AudioAttributes> objectRef, AudioRenderer audioRenderer, int i2, int i3) {
        try {
            return prepareTrack$buildUsageTrack(objectRef, audioRenderer, i2, i3, plan.fpFetchTrackRingBytes());
        } catch (RuntimeException e) {
            int iMin = Math.min(plan.fpFetchTrackRingBytes(), Math.max(plan2.fpFetchTrackRingBytes(), i));
            if (iMin < plan.fpFetchTrackRingBytes()) {
                return prepareTrack$buildUsageTrack(objectRef, audioRenderer, i2, i3, iMin);
            }
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioTrack prepareTrack$lambda$93(int i, AudioRenderer audioRenderer, int i2, int i3, MediaAudioBuffer.Plan plan) {
        return new AudioTrack(i, audioRenderer.format.getSampleRate(), i2, i3, plan.fpFetchTrackRingBytes(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prepareTrack$lambda$94(AudioTrack audioTrack) {
        Intrinsics.checkNotNullParameter(audioTrack, "it");
        return audioTrack.getState() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareTrack$lambda$95(AudioTrack audioTrack) {
        Intrinsics.checkNotNullParameter(audioTrack, "it");
        audioTrack.release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioTrack prepareTrack$lambda$96(AudioRenderer audioRenderer, Ref.ObjectRef objectRef, int i, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, AudioChannelSelection audioChannelSelection, MediaAudioBuffer.Plan plan, MediaAudioBuffer.Plan plan2, int i2, int i3, int i4) {
        audioRenderer.diagnosticStage = "track-fallback-build";
        objectRef.element = "streamType=" + i + "(fallback=usage)";
        objectRef2.element = null;
        DiagnosticLog.w("xcertplay-usb", "streamType=" + i + " rejected by this ROM; falling back to usage-based track");
        objectRef3.element = audioRenderer.fpSoundAttributesFor(audioChannelSelection);
        return prepareTrack$buildUsageTrackWithHeapFallback(plan, plan2, i2, objectRef3, audioRenderer, i3, i4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:104:0x030c  */
    /* JADX WARN: Code duplicated, block: B:107:0x040a  */
    /* JADX WARN: Code duplicated, block: B:108:0x040d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0417  */
    /* JADX WARN: Code duplicated, block: B:114:0x042d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0430  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0201  */
    /* JADX WARN: Code duplicated, block: B:70:0x0207  */
    /* JADX WARN: Code duplicated, block: B:79:0x0242  */
    /* JADX WARN: Code duplicated, block: B:80:0x024f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0259  */
    /* JADX WARN: Code duplicated, block: B:84:0x0277  */
    /* JADX WARN: Code duplicated, block: B:88:0x028e A[Catch: all -> 0x02e8, TryCatch #6 {all -> 0x02e8, blocks: (B:86:0x027b, B:88:0x028e, B:90:0x0299, B:92:0x029d, B:94:0x02a8, B:98:0x02b3), top: B:130:0x027b }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0297  */
    /* JADX WARN: Code duplicated, block: B:92:0x029d A[Catch: all -> 0x02e8, TryCatch #6 {all -> 0x02e8, blocks: (B:86:0x027b, B:88:0x028e, B:90:0x0299, B:92:0x029d, B:94:0x02a8, B:98:0x02b3), top: B:130:0x027b }] */
    /* JADX WARN: Code duplicated, block: B:93:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:97:0x02b1  */
    private final void fpDeployTrack(MusicSurroundLayout musicSurroundLayout, PreparedTrack preparedTrack) throws NoWhenBranchMatchedException {
        Object obj;
        AudioChannelSelection audioChannelSelection;
        int i;
        long sampleRate;
        long j;
        MediaClockTrim mediaClockTrim;
        Object obj2;
        String str;
        AudioChannelMappingMode audioChannelMappingMode;
        String str2;
        AudioAttributes audioAttributes;
        Integer numValueOf;
        AudioAttributes audioAttributes2;
        Integer numValueOf2;
        String str3;
        Object obj3;
        Object obj4;
        AudioTrack track = preparedTrack.getTrack();
        AudioChannelSelection selection = preparedTrack.getSelection();
        String routeLabel = preparedTrack.getRouteLabel();
        int iFpChOverride = fpChOverride(selection.getChannel());
        int capacityBytes = preparedTrack.getCapacityBytes();
        this.track = track;
        this.outputLayout = musicSurroundLayout;
        this.frameBytes = musicSurroundLayout.getChannels() * 2;
        this.bufferProgress = new AudioBufferProgress(this.frameBytes);
        this.bytesPerSecond = this.format.getSampleRate() * this.frameBytes;
        this.mappedChannel = selection.getChannel();
        this.actualLegacyStreamType = preparedTrack.getLegacyStream();
        this.trackAttributes = preparedTrack.getAttributes();
        try {
            Result.Companion companion = Result.Companion;
            AudioRenderer audioRenderer = this;
            fpPatchCachedCourse(track.getRoutedDevice());
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda22
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                AudioRenderer.installTrack$lambda$101(this.f$0, audioRouting);
            }
        };
        try {
            Result.Companion companion3 = Result.Companion;
            AudioRenderer audioRenderer2 = this;
            track.addOnRoutingChangedListener(onRoutingChangedListener, this.mainHandler);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isSuccess-impl(obj)) {
            this.routingListener = onRoutingChangedListener;
        }
        fpCommitNavAttenuation();
        this.diagnosticStage = "track-capacity";
        this.startThresholdBytes = MediaAudioBuffer.INSTANCE.fpLaunchBytesFor(preparedTrack.getStartBytes(), capacityBytes, fpFetchPrebufferEmitBytes());
        if (this.mappedChannel != AudioChannel.MEDIA || Build.VERSION.SDK_INT < 31) {
            audioChannelSelection = selection;
            i = iFpChOverride;
        } else {
            int iCoerceAtLeast = RangesKt.coerceAtLeast(this.startThresholdBytes / this.frameBytes, 1);
            try {
                Result.Companion companion5 = Result.Companion;
                AudioRenderer audioRenderer3 = this;
                obj4 = Result.constructor-impl(Integer.valueOf(track.setStartThresholdInFrames(iCoerceAtLeast)));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                obj4 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            if (Result.isFailure-impl(obj4)) {
                obj4 = null;
            }
            Integer num = (Integer) obj4;
            if (preparedTrack.getBufferedApac()) {
                try {
                    Result.Companion companion7 = Result.Companion;
                    AudioRenderer audioRenderer4 = this;
                    audioChannelSelection = selection;
                    try {
                        i = iFpChOverride;
                        try {
                            this.report.invoke("Audio: APAC reserve frames=" + track.getBufferSizeInFrames() + " startFrames=" + iCoerceAtLeast + " nativeStartFrames=" + num);
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th4) {
                            th = th4;
                            Result.Companion companion8 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        i = iFpChOverride;
                        Result.Companion companion9 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                        if (this.assistantSignal == null) {
                            if (this.mappedChannel != AudioChannel.NAVIGATION) {
                                int iCoerceIn = RangesKt.coerceIn(this.startThresholdBytes / this.frameBytes, 1, RangesKt.coerceAtLeast(track.getBufferSizeInFrames(), 1));
                                try {
                                    Result.Companion companion10 = Result.Companion;
                                    AudioRenderer audioRenderer5 = this;
                                    Result.constructor-impl(Integer.valueOf(track.setStartThresholdInFrames(iCoerceIn)));
                                } catch (Throwable th6) {
                                    Result.Companion companion11 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th6));
                                }
                            } else {
                                int iCoerceIn2 = RangesKt.coerceIn(this.startThresholdBytes / this.frameBytes, 1, RangesKt.coerceAtLeast(track.getBufferSizeInFrames(), 1));
                                Result.Companion companion12 = Result.Companion;
                                AudioRenderer audioRenderer6 = this;
                                Result.constructor-impl(Integer.valueOf(track.setStartThresholdInFrames(iCoerceIn2)));
                            }
                        } else if (this.mappedChannel != AudioChannel.NAVIGATION) {
                            int iCoerceIn3 = RangesKt.coerceIn(this.startThresholdBytes / this.frameBytes, 1, RangesKt.coerceAtLeast(track.getBufferSizeInFrames(), 1));
                            Result.Companion companion13 = Result.Companion;
                            AudioRenderer audioRenderer7 = this;
                            Result.constructor-impl(Integer.valueOf(track.setStartThresholdInFrames(iCoerceIn3)));
                        } else {
                            int iCoerceIn4 = RangesKt.coerceIn(this.startThresholdBytes / this.frameBytes, 1, RangesKt.coerceAtLeast(track.getBufferSizeInFrames(), 1));
                            Result.Companion companion14 = Result.Companion;
                            AudioRenderer audioRenderer8 = this;
                            Result.constructor-impl(Integer.valueOf(track.setStartThresholdInFrames(iCoerceIn4)));
                        }
                        if (preparedTrack.getRealtimeCompressedMedia()) {
                            sampleRate = (((long) this.format.getSampleRate()) * 360) / 1000;
                        } else {
                            sampleRate = 0;
                        }
                        j = sampleRate;
                        if (this.mappedChannel == AudioChannel.MEDIA) {
                            mediaClockTrim = new MediaClockTrim(this.format.getSampleRate(), this.startThresholdBytes / this.frameBytes, 0.0d, true, j, 4, null);
                        } else {
                            mediaClockTrim = null;
                        }
                        this.clockTrim = mediaClockTrim;
                        Result.Companion companion15 = Result.Companion;
                        AudioRenderer audioRenderer9 = this;
                        int i2 = Build.VERSION.SDK_INT;
                        int state = track.getState();
                        int sampleRate2 = track.getSampleRate();
                        audioAttributes = this.trackAttributes;
                        if (audioAttributes != null) {
                            numValueOf = Integer.valueOf(audioAttributes.getUsage());
                        } else {
                            numValueOf = null;
                        }
                        audioAttributes2 = this.trackAttributes;
                        if (audioAttributes2 != null) {
                            numValueOf2 = Integer.valueOf(audioAttributes2.getContentType());
                        } else {
                            numValueOf2 = null;
                        }
                        if (Build.VERSION.SDK_INT >= 29) {
                            str3 = "track";
                        } else {
                            str3 = "configured";
                        }
                        obj2 = Result.constructor-impl("api=" + i2 + " trackState=" + state + " trackRate=" + sampleRate2 + " usage=" + numValueOf + " contentType=" + numValueOf2 + " attributesSource=" + str3);
                        str = "api=" + Build.VERSION.SDK_INT + " trackMetadata=unavailable";
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = str;
                        }
                        Function1<String, Unit> function1 = this.report;
                        String audioType = this.format.getAudioType();
                        AudioCodecKind codec = this.format.getCodec();
                        int sampleRate3 = this.format.getSampleRate();
                        int channels = this.format.getChannels();
                        long j2 = ((long) capacityBytes) * 1000;
                        int i3 = this.bytesPerSecond;
                        function1.invoke("Audio: ready audioType=" + audioType + " codec=" + codec + " rate=" + sampleRate3 + " channels=" + channels + " route=" + routeLabel + " bufferMs=" + (j2 / ((long) i3)) + " startMs=" + ((((long) this.startThresholdBytes) * 1000) / ((long) i3)) + " " + ((String) obj2));
                        int payloadType = this.format.getPayloadType();
                        String audioType2 = this.format.getAudioType();
                        AudioCodecKind codec2 = this.format.getCodec();
                        int sampleRate4 = this.format.getSampleRate();
                        int channels2 = this.format.getChannels();
                        int i4 = this.bytesPerSecond;
                        DiagnosticLog.i("xcertplay-usb", "audio track prepared type=" + payloadType + " audioType=" + audioType2 + " codec=" + codec2 + " rate=" + sampleRate4 + " channels=" + channels2 + " route=" + routeLabel + " buffer=" + (j2 / ((long) i4)) + "ms start=" + ((((long) this.startThresholdBytes) * 1000) / ((long) i4)));
                        int payloadType2 = this.format.getPayloadType();
                        String audioType3 = this.format.getAudioType();
                        if (this.advancedAudioChannelMapping) {
                            audioChannelMappingMode = AudioChannelMappingMode.AUTOMOTIVE_BUS;
                        } else {
                            audioChannelMappingMode = AudioChannelMappingMode.MOBILE_COMPATIBLE;
                        }
                        AudioChannel channel = audioChannelSelection.getChannel();
                        AudioAttributes audioAttributes3 = this.trackAttributes;
                        Integer numValueOf3 = audioAttributes3 != null ? Integer.valueOf(audioAttributes3.getUsage()) : null;
                        int iFpContentKindFor = fpContentKindFor(audioChannelSelection.getContentType());
                        if (this.audioFocusEnabled) {
                            str2 = "on";
                        } else {
                            str2 = "off";
                        }
                        DiagnosticLog.i("xcertplay-usb", "audio route type=" + payloadType2 + " audioType=" + audioType3 + " mode=" + audioChannelMappingMode + " channel=" + channel + " usage=" + numValueOf3 + " contentType=" + iFpContentKindFor + " streamOverride=" + i + " focus=" + str2);
                    }
                } catch (Throwable th7) {
                    th = th7;
                    audioChannelSelection = selection;
                }
            } else {
                audioChannelSelection = selection;
                i = iFpChOverride;
                try {
                    Result.Companion companion16 = Result.Companion;
                    AudioRenderer audioRenderer10 = this;
                    this.report.invoke("Audio: media start threshold reserveFrames=" + track.getBufferSizeInFrames() + " startFrames=" + iCoerceAtLeast + " nativeStartFrames=" + num);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th8) {
                    Result.Companion companion17 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th8));
                }
            }
        }
        if (this.assistantSignal == null && Build.VERSION.SDK_INT >= 31) {
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast((this.format.getSampleRate() * 40) / MediaAudioBuffer.MOST_STABLE_MILLIS, 1);
            try {
                Result.Companion companion18 = Result.Companion;
                AudioRenderer audioRenderer11 = this;
                obj3 = Result.constructor-impl(Integer.valueOf(track.setStartThresholdInFrames(iCoerceAtLeast2)));
            } catch (Throwable th9) {
                Result.Companion companion19 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th9));
            }
            if (Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            Integer num2 = (Integer) obj3;
            this.startThresholdBytes = Math.min(this.startThresholdBytes, this.frameBytes * iCoerceAtLeast2);
            try {
                Result.Companion companion20 = Result.Companion;
                AudioRenderer audioRenderer12 = this;
                this.report.invoke("Audio: Siri start threshold targetFrames=" + iCoerceAtLeast2 + " nativeFrames=" + num2);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th10) {
                Result.Companion companion21 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th10));
            }
        } else if ((this.mappedChannel != AudioChannel.NAVIGATION || this.mappedChannel == AudioChannel.PHONE) && Build.VERSION.SDK_INT >= 31) {
            int iCoerceIn5 = RangesKt.coerceIn(this.startThresholdBytes / this.frameBytes, 1, RangesKt.coerceAtLeast(track.getBufferSizeInFrames(), 1));
            Result.Companion companion110 = Result.Companion;
            AudioRenderer audioRenderer13 = this;
            Result.constructor-impl(Integer.valueOf(track.setStartThresholdInFrames(iCoerceIn5)));
        }
        if (preparedTrack.getRealtimeCompressedMedia()) {
            sampleRate = (((long) this.format.getSampleRate()) * 360) / 1000;
        } else {
            sampleRate = 0;
        }
        j = sampleRate;
        if (this.mappedChannel == AudioChannel.MEDIA) {
            mediaClockTrim = new MediaClockTrim(this.format.getSampleRate(), this.startThresholdBytes / this.frameBytes, 0.0d, true, j, 4, null);
        } else {
            mediaClockTrim = null;
        }
        this.clockTrim = mediaClockTrim;
        try {
            Result.Companion companion111 = Result.Companion;
            AudioRenderer audioRenderer14 = this;
            int i5 = Build.VERSION.SDK_INT;
            int state2 = track.getState();
            int sampleRate5 = track.getSampleRate();
            audioAttributes = this.trackAttributes;
            if (audioAttributes != null) {
                numValueOf = Integer.valueOf(audioAttributes.getUsage());
            } else {
                numValueOf = null;
            }
            audioAttributes2 = this.trackAttributes;
            if (audioAttributes2 != null) {
                numValueOf2 = Integer.valueOf(audioAttributes2.getContentType());
            } else {
                numValueOf2 = null;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                str3 = "track";
            } else {
                str3 = "configured";
            }
            obj2 = Result.constructor-impl("api=" + i5 + " trackState=" + state2 + " trackRate=" + sampleRate5 + " usage=" + numValueOf + " contentType=" + numValueOf2 + " attributesSource=" + str3);
        } catch (Throwable th11) {
            Result.Companion companion22 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th11));
        }
        str = "api=" + Build.VERSION.SDK_INT + " trackMetadata=unavailable";
        if (Result.isFailure-impl(obj2)) {
            obj2 = str;
        }
        Function1<String, Unit> function2 = this.report;
        String audioType4 = this.format.getAudioType();
        AudioCodecKind codec3 = this.format.getCodec();
        int sampleRate6 = this.format.getSampleRate();
        int channels3 = this.format.getChannels();
        long j3 = ((long) capacityBytes) * 1000;
        int i6 = this.bytesPerSecond;
        function2.invoke("Audio: ready audioType=" + audioType4 + " codec=" + codec3 + " rate=" + sampleRate6 + " channels=" + channels3 + " route=" + routeLabel + " bufferMs=" + (j3 / ((long) i6)) + " startMs=" + ((((long) this.startThresholdBytes) * 1000) / ((long) i6)) + " " + ((String) obj2));
        int payloadType3 = this.format.getPayloadType();
        String audioType5 = this.format.getAudioType();
        AudioCodecKind codec4 = this.format.getCodec();
        int sampleRate7 = this.format.getSampleRate();
        int channels4 = this.format.getChannels();
        int i7 = this.bytesPerSecond;
        DiagnosticLog.i("xcertplay-usb", "audio track prepared type=" + payloadType3 + " audioType=" + audioType5 + " codec=" + codec4 + " rate=" + sampleRate7 + " channels=" + channels4 + " route=" + routeLabel + " buffer=" + (j3 / ((long) i7)) + "ms start=" + ((((long) this.startThresholdBytes) * 1000) / ((long) i7)));
        int payloadType4 = this.format.getPayloadType();
        String audioType6 = this.format.getAudioType();
        if (this.advancedAudioChannelMapping) {
            audioChannelMappingMode = AudioChannelMappingMode.AUTOMOTIVE_BUS;
        } else {
            audioChannelMappingMode = AudioChannelMappingMode.MOBILE_COMPATIBLE;
        }
        AudioChannel channel2 = audioChannelSelection.getChannel();
        AudioAttributes audioAttributes4 = this.trackAttributes;
        Integer numValueOf4 = audioAttributes4 != null ? Integer.valueOf(audioAttributes4.getUsage()) : null;
        int iFpContentKindFor2 = fpContentKindFor(audioChannelSelection.getContentType());
        if (this.audioFocusEnabled) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        DiagnosticLog.i("xcertplay-usb", "audio route type=" + payloadType4 + " audioType=" + audioType6 + " mode=" + audioChannelMappingMode + " channel=" + channel2 + " usage=" + numValueOf4 + " contentType=" + iFpContentKindFor2 + " streamOverride=" + i + " focus=" + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installTrack$lambda$101(AudioRenderer audioRenderer, AudioRouting audioRouting) {
        AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        audioRenderer.fpPatchCachedCourse(routedDevice);
        if (audioRenderer.mappedChannel == AudioChannel.PHONE) {
            audioRenderer.fpAuditCallCourse(routedDevice);
        }
    }

    private final int fpChOverride(AudioChannel audioChannel) {
        int i = WhenMappings.$EnumSwitchMapping$1[audioChannel.ordinal()];
        if (i == 1) {
            return this.mediaChannel;
        }
        if (i != 2) {
            return 0;
        }
        return this.navigationChannel;
    }

    public final void setNavigationAttenuationDb(int db) {
        this.navigationAttenuationDb = NavigationAudioGain.INSTANCE.clamp(db);
    }

    private final void fpCommitNavAttenuation() {
        if (this.mappedChannel != AudioChannel.NAVIGATION) {
            return;
        }
        int i = this.navigationAttenuationDb;
        if (i == 0 && this.appliedNavigationAttenuationDb == null) {
            return;
        }
        Integer num = this.appliedNavigationAttenuationDb;
        if (num != null && num.intValue() == i) {
            return;
        }
        this.appliedNavigationAttenuationDb = Integer.valueOf(i);
        try {
            Result.Companion companion = Result.Companion;
            AudioRenderer audioRenderer = this;
            this.report.invoke("Audio: navigation attenuation=" + i + "dB applied=true");
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void fpAttenuateNav(byte[] bArr, int i, int i2) {
        if (this.mappedChannel != AudioChannel.NAVIGATION) {
            return;
        }
        NavigationAudioGain.INSTANCE.fpOpScalePcm16(bArr, i, i2, this.navigationAttenuationDb);
    }

    private final AudioAttributes fpSoundAttributesForCore(AudioChannelSelection audioChannelSelection, int i) {
        AudioAttributes audioAttributesAttributes = LegacyAudioFallback.INSTANCE.attributes(i);
        return audioAttributesAttributes == null ? fpSoundAttributesFor(audioChannelSelection) : audioAttributesAttributes;
    }

    private final AudioChannelSelection fpOpMappedSelection() {
        AudioChannelMappingMode audioChannelMappingMode;
        if (this.advancedAudioChannelMapping) {
            audioChannelMappingMode = AudioChannelMappingMode.AUTOMOTIVE_BUS;
        } else {
            audioChannelMappingMode = AudioChannelMappingMode.MOBILE_COMPATIBLE;
        }
        AudioChannelSelection audioChannelSelectionMap$default = AudioChannelMapper.map$default(AudioChannelMapper.INSTANCE, this.format.getAudioType(), this.format.getPayloadType(), audioChannelMappingMode, 0, 8, null);
        return this.speakerphoneCall ? AudioChannelMapper.INSTANCE.fpStreamCallOnOut(audioChannelSelectionMap$default) : audioChannelSelectionMap$default;
    }

    private final AudioAttributes fpSoundAttributesFor(AudioChannelSelection audioChannelSelection) {
        int iFpOpUsageFor;
        if (this.assistantUsesVoiceCommunicationOutput) {
            iFpOpUsageFor = 2;
        } else {
            iFpOpUsageFor = this.format.getSpeechUsesMediaOutput() ? 1 : fpOpUsageFor(audioChannelSelection.getChannel());
        }
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(iFpOpUsageFor).setContentType(fpContentKindFor(audioChannelSelection.getContentType())).build();
        Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
        return audioAttributesBuild;
    }

    private final void requestAudioFocus() {
        AudioChannel audioChannel;
        AudioAttributes audioAttributes;
        if (!this.running || (audioChannel = this.mappedChannel) == null || (audioAttributes = this.trackAttributes) == null) {
            return;
        }
        if (audioChannel == AudioChannel.NAVIGATION) {
            DiagnosticLog.i("xcertplay-usb", "audio focus skipped channel=NAVIGATION; overlays without ducking");
            return;
        }
        AudioTrack audioTrack = this.track;
        if (audioTrack != null) {
            this.audioFocusCoordinator.acquire(audioTrack, audioChannel, audioAttributes);
        }
    }

    private final void abandonAudioFocus() {
        AudioTrack audioTrack = this.track;
        if (audioTrack != null) {
            this.audioFocusCoordinator.release(audioTrack);
        }
    }

    private final android.media.AudioFormat fpPcmShape(int i, int i2) {
        return new android.media.AudioFormat.Builder().setSampleRate(this.format.getSampleRate()).setChannelMask(i2).setEncoding(i).build();
    }

    private final int fpStreamKind() {
        AudioChannelMappingMode audioChannelMappingMode;
        if (this.advancedAudioChannelMapping) {
            audioChannelMappingMode = AudioChannelMappingMode.AUTOMOTIVE_BUS;
        } else {
            audioChannelMappingMode = AudioChannelMappingMode.MOBILE_COMPATIBLE;
        }
        return AudioChannelMapper.INSTANCE.map(this.format.getAudioType(), this.format.getPayloadType(), audioChannelMappingMode, this.navigationStreamType).getStreamType();
    }

    private final byte[] fpAacSoundSpecificSpec() {
        return MediaCodecSupport.INSTANCE.aacAudioSpecificConfig(this.format.getSampleRate(), this.format.getChannels());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int fpOpUsageFor(AudioChannel audioChannel) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[audioChannel.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 12;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return Build.VERSION.SDK_INT >= 26 ? 16 : 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int fpContentKindFor(AudioContentType audioContentType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$2[audioContentType.ordinal()];
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final byte[] fpOpOpusHead() {
        byte[] bArr = new byte[19];
        byte[] bytes = "OpusHead".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        ArraysKt.copyInto$default(bytes, bArr, 0, 0, 0, 12, (Object) null);
        bArr[8] = 1;
        bArr[9] = (byte) this.format.getChannels();
        bArr[10] = 56;
        bArr[11] = 1;
        bArr[12] = (byte) this.format.getSampleRate();
        bArr[13] = (byte) (this.format.getSampleRate() >>> 8);
        bArr[14] = (byte) (this.format.getSampleRate() >>> 16);
        bArr[15] = (byte) (this.format.getSampleRate() >>> 24);
        return bArr;
    }

    private final byte[] fpOpusCodecWait() {
        byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(OPUS_CODEC_DELAY_NANOS).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    private final byte[] fpOpusJumpPreRoll() {
        byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(80000000L).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handle(AudioPacket packet) throws Exception {
        if (this.queue.isEmpty()) {
            this.droppedPacketsLogged = false;
        }
        byte[] rtp = packet.getRtp();
        long jFpOpSampleTimestampUs = fpOpSampleTimestampUs(packet.fpFetchSample());
        switch (WhenMappings.$EnumSwitchMapping$0[this.format.getCodec().ordinal()]) {
            case 1:
                int length = rtp.length - 12;
                if (length > 0) {
                    if (!this.firstAacPayloadLogged) {
                        this.firstAacPayloadLogged = true;
                        DiagnosticLog.i("xcertplay-usb", "audio AAC access unit bytes=" + length);
                    }
                    MediaCodecSupport.INSTANCE.writeAdtsHeader(this.adtsHeader, length, this.format.getSampleRate(), this.format.getChannels());
                    fpOpFeedCodecWithPrefix(this.adtsHeader, 7, rtp, 12, length, jFpOpSampleTimestampUs);
                    return;
                }
                return;
            case 2:
                byte[] bArrCopyOfRange = ArraysKt.copyOfRange(rtp, 12, rtp.length);
                if (OpusPacketValidation.INSTANCE.fpOpSamplesAt48K(bArrCopyOfRange) == null) {
                    this.invalidOpusPackets++;
                    if (this.firstOpusInvalidPacketLogged) {
                        return;
                    }
                    this.firstOpusInvalidPacketLogged = true;
                    DiagnosticLog.i("xcertplay-usb", "audio Opus skipping invalid packet bytes=" + bArrCopyOfRange.length);
                    return;
                }
                SoftwareOpusDecoder softwareOpusDecoder = this.softwareOpusDecoder;
                if (softwareOpusDecoder == null) {
                    fpOpFeedCodec(bArrCopyOfRange, jFpOpSampleTimestampUs);
                    return;
                }
                this.inputQueued++;
                byte[] bArrDecode = softwareOpusDecoder.decode(bArrCopyOfRange);
                if (bArrDecode == null) {
                    this.inputDropped++;
                    return;
                } else {
                    this.outputBuffers++;
                    writePcm$default(this, bArrDecode, 0, 0, false, 14, null);
                    return;
                }
            case 3:
                int iCoerceAtLeast = RangesKt.coerceAtLeast(rtp.length - 12, 0);
                if (iCoerceAtLeast > 0) {
                    if (iCoerceAtLeast > this.pcm.length) {
                        this.pcm = new byte[iCoerceAtLeast];
                    }
                    fpOpByteSwapS16Into(rtp, 12, iCoerceAtLeast, this.pcm);
                    PcmSignalMeter pcmSignalMeter = this.multichannelPcmSignal;
                    if (pcmSignalMeter != null) {
                        pcmSignalMeter.append(this.pcm, 0, iCoerceAtLeast);
                    }
                    writePcm$default(this, this.pcm, 0, iCoerceAtLeast, false, 8, null);
                    return;
                }
                return;
            case 4:
                fpProcessApacStreamPacket(rtp, jFpOpSampleTimestampUs);
                return;
            case 5:
            case 6:
            case 7:
                byte[] bArrCopyOfRange2 = ArraysKt.copyOfRange(rtp, 12, rtp.length);
                DolbyBitstream.Header headerInspect = DolbyBitstream.INSTANCE.inspect(bArrCopyOfRange2);
                if (headerInspect != null) {
                    if ((this.format.getCodec() == AudioCodecKind.AC3) == (headerInspect.getCodec() == AudioCodecKind.AC3)) {
                        if (!this.dolbyInputSyncVerified) {
                            this.dolbyInputSyncVerified = true;
                            Function1<String, Unit> function1 = this.report;
                            AudioCodecKind codec = headerInspect.getCodec();
                            int iFpFetchBsid = headerInspect.fpFetchBsid();
                            int length2 = bArrCopyOfRange2.length;
                            int sampleRate = headerInspect.getSampleRate();
                            int samples = headerInspect.getSamples();
                            Object joc = headerInspect.getJoc();
                            if (joc == null) {
                                joc = "unknown";
                            }
                            function1.invoke("Dolby input: verified syncframe codec=" + codec + " bsid=" + iFpFetchBsid + " bytes=" + length2 + " sampleRate=" + sampleRate + " frameSamples=" + samples + " jocMetadata=" + joc);
                        }
                        if (Intrinsics.areEqual(headerInspect.getJoc(), true) && !this.dolbyJocVerified) {
                            this.dolbyJocVerified = true;
                            this.report.invoke("Dolby input: JOC extension confirmed in authenticated EAC3 syncframe; waiting for decoded PCM and playback");
                        }
                        fpOpFeedCodec(bArrCopyOfRange2, jFpOpSampleTimestampUs);
                        return;
                    }
                }
                int i = this.dolbyInputFailures;
                this.dolbyInputFailures = i + 1;
                if (i < 4) {
                    this.report.invoke("Dolby input: rejected packet bytes=" + bArrCopyOfRange2.length + " reason=invalid-or-mismatched-syncframe");
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final PcmChannelRemixer fpOpRemixerForApacMask(int i) {
        PcmChannelRemixer pcmChannelRemixer;
        if (i == this.outputLayout.getMask()) {
            return null;
        }
        if (this.apacCachedRemixerSourceMask == i && (pcmChannelRemixer = this.apacCachedRemixer) != null) {
            return pcmChannelRemixer;
        }
        PcmChannelRemixer pcmChannelRemixer2 = new PcmChannelRemixer(i, this.outputLayout.getMask());
        this.apacCachedRemixerSourceMask = i;
        this.apacCachedRemixer = pcmChannelRemixer2;
        return pcmChannelRemixer2;
    }

    static /* synthetic */ MediaCodec ensureApacStereoAacCodec$default(AudioRenderer audioRenderer, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 48000;
        }
        if ((i3 & 2) != 0) {
            i2 = 2;
        }
        return audioRenderer.fpGuardApacStereoAacCodec(i, i2);
    }

    private final MediaCodec fpGuardApacStereoAacCodec(final int i, final int i2) throws InterruptedException {
        MediaCodec mediaCodec = this.codec;
        if (mediaCodec != null && this.apacAacSampleRate == i && this.apacAacChannels == i2) {
            return mediaCodec;
        }
        MediaCodec mediaCodec2 = null;
        if (mediaCodec != null) {
            try {
                Result.Companion companion = Result.Companion;
                AudioRenderer audioRenderer = this;
                fpOpDrainApacStereoAacCodec(mediaCodec);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.Companion;
                AudioRenderer audioRenderer2 = this;
                mediaCodec.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion5 = Result.Companion;
                AudioRenderer audioRenderer3 = this;
                mediaCodec.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
            this.codec = null;
            this.apacAacTrimQueue.clear();
            this.apacResampler441To48.reset();
        }
        fpGuardRunning();
        this.diagnosticStage = "decoder-format";
        final byte[] bArrAacAudioSpecificConfig = MediaCodecSupport.INSTANCE.aacAudioSpecificConfig(i, i2);
        try {
            Object objCreate = MediaCodecStartup.INSTANCE.create(new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda4
                public final Object invoke() {
                    return AudioRenderer.ensureApacStereoAacCodec$lambda$121();
                }
            }, new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda5
                public final Object invoke(Object obj) {
                    return AudioRenderer.ensureApacStereoAacCodec$lambda$123(this.f$0, i, i2, bArrAacAudioSpecificConfig, (MediaCodec) obj);
                }
            }, new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda6
                public final Object invoke(Object obj) {
                    return AudioRenderer.ensureApacStereoAacCodec$lambda$124(this.f$0, (MediaCodec) obj);
                }
            }, new Function1() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda7
                public final Object invoke(Object obj) {
                    return AudioRenderer.ensureApacStereoAacCodec$lambda$125((MediaCodec) obj);
                }
            });
            MediaCodec mediaCodec3 = (MediaCodec) objCreate;
            this.codec = mediaCodec3;
            this.apacAacSampleRate = i;
            this.apacAacChannels = i2;
            try {
                Result.Companion companion7 = Result.Companion;
                AudioRenderer audioRenderer4 = this;
                this.report.invoke("APAC stream: AAC fallback decoder ready name=" + mediaCodec3.getName() + " rate=" + i + " ch=" + i2);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
            return (MediaCodec) objCreate;
        } catch (InterruptedException e) {
            throw e;
        } catch (Exception e2) {
            Exception exc = e2;
            DiagnosticLog.e("xcertplay-usb", "APAC stream AAC fallback decoder init failed rate=" + i + " ch=" + i2, exc);
            reportFailure(exc);
            MediaCodec mediaCodecFpSpawnSoftwareAacDegradeCodec = fpSpawnSoftwareAacDegradeCodec(e2, new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda8
                public final Object invoke() {
                    return AudioRenderer.ensureApacStereoAacCodec$lambda$128(i, i2, bArrAacAudioSpecificConfig);
                }
            });
            if (mediaCodecFpSpawnSoftwareAacDegradeCodec != null) {
                this.codec = mediaCodecFpSpawnSoftwareAacDegradeCodec;
                this.apacAacSampleRate = i;
                this.apacAacChannels = i2;
                mediaCodec2 = mediaCodecFpSpawnSoftwareAacDegradeCodec;
            }
            return mediaCodec2;
        }
    }

    private static final MediaFormat ensureApacStereoAacCodec$apacStereoFormat(int i, int i2, byte[] bArr, boolean z) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", "audio/mp4a-latm");
        mediaFormat.setInteger("sample-rate", i);
        mediaFormat.setInteger("channel-count", i2);
        mediaFormat.setInteger("max-input-size", 65536);
        if (z) {
            mediaFormat.setInteger("priority", 0);
        }
        mediaFormat.setInteger("is-adts", 1);
        mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
        return mediaFormat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaCodec ensureApacStereoAacCodec$lambda$121() {
        return MediaCodec.createDecoderByType("audio/mp4a-latm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureApacStereoAacCodec$lambda$123(AudioRenderer audioRenderer, int i, int i2, byte[] bArr, MediaCodec mediaCodec) throws InterruptedException {
        Intrinsics.checkNotNullParameter(mediaCodec, "it");
        audioRenderer.fpGuardRunning();
        try {
            try {
                mediaCodec.configure(ensureApacStereoAacCodec$apacStereoFormat(i, i2, bArr, true), (Surface) null, (MediaCrypto) null, 0);
            } catch (RuntimeException unused) {
                Result.Companion companion = Result.Companion;
                mediaCodec.reset();
                Result.constructor-impl(Unit.INSTANCE);
                mediaCodec.configure(ensureApacStereoAacCodec$apacStereoFormat(i, i2, bArr, false), (Surface) null, (MediaCrypto) null, 0);
                return Unit.INSTANCE;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
            mediaCodec.configure(ensureApacStereoAacCodec$apacStereoFormat(i, i2, bArr, false), (Surface) null, (MediaCrypto) null, 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureApacStereoAacCodec$lambda$124(AudioRenderer audioRenderer, MediaCodec mediaCodec) throws InterruptedException {
        Intrinsics.checkNotNullParameter(mediaCodec, "it");
        audioRenderer.fpGuardRunning();
        mediaCodec.start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureApacStereoAacCodec$lambda$125(MediaCodec mediaCodec) {
        Intrinsics.checkNotNullParameter(mediaCodec, "it");
        mediaCodec.release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaFormat ensureApacStereoAacCodec$lambda$128(int i, int i2, byte[] bArr) {
        return ensureApacStereoAacCodec$apacStereoFormat(i, i2, bArr, false);
    }

    private final void fpProcessApacStreamPacket(byte[] bArr, long j) throws Exception {
        AudioRenderer audioRenderer;
        ApacStreamEnvelope.Unpacked unpackedFpOpUnpackFromRtp = ApacStreamEnvelope.INSTANCE.fpOpUnpackFromRtp(bArr);
        if (unpackedFpOpUnpackFromRtp == null) {
            this.inputDropped++;
            return;
        }
        int i = this.apacActiveKind;
        if (i != 0 && i != unpackedFpOpUnpackFromRtp.getKind()) {
            if (ApacStreamEnvelope.INSTANCE.isAacKind(this.apacActiveKind)) {
                MediaCodec mediaCodec = this.codec;
                if (mediaCodec != null) {
                    fpOpDrainApacStereoAacCodec(mediaCodec);
                    try {
                        Result.Companion companion = Result.Companion;
                        AudioRenderer audioRenderer2 = this;
                        mediaCodec.flush();
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    this.apacAacTrimQueue.clear();
                    this.apacResampler441To48.reset();
                }
            } else if (this.apacActiveKind == 1) {
                SpatialAudioDecoderSession spatialAudioDecoderSession = this.apacDecoder;
                if (spatialAudioDecoderSession != null) {
                    spatialAudioDecoderSession.reset();
                }
                this.apacRetry.clear();
            }
            this.fadeApplied = false;
            this.report.invoke("APAC stream: seamless switch to " + ApacStreamEnvelope.INSTANCE.kindLabel(unpackedFpOpUnpackFromRtp.getKind()) + " indexHint=" + unpackedFpOpUnpackFromRtp.getFormatIndex() + " trackLayout=" + this.outputLayout.getLabel() + " trackChannels=" + this.outputLayout.getChannels());
        }
        this.apacActiveKind = unpackedFpOpUnpackFromRtp.getKind();
        this.apacSoundCheck.fpPatchDest(unpackedFpOpUnpackFromRtp.getSoundCheckGain());
        if (unpackedFpOpUnpackFromRtp.getKind() == 3) {
            int payloadLength = unpackedFpOpUnpackFromRtp.getPayloadLength() / 4;
            if (payloadLength > 0) {
                int iCoerceIn = RangesKt.coerceIn(unpackedFpOpUnpackFromRtp.getTrimStartFrames(), 0, payloadLength);
                int i2 = payloadLength - iCoerceIn;
                int iCoerceIn2 = i2 - RangesKt.coerceIn(unpackedFpOpUnpackFromRtp.getTrimEndFrames(), 0, i2);
                if (iCoerceIn2 > 0) {
                    int i3 = iCoerceIn2 * 4;
                    if (i3 > this.pcm.length) {
                        this.pcm = new byte[i3];
                    }
                    int payloadOffset = unpackedFpOpUnpackFromRtp.getPayloadOffset() + (iCoerceIn * 4);
                    for (int i4 = 0; i4 < i3; i4 += 4) {
                        byte[] bArr2 = this.pcm;
                        bArr2[i4] = bArr[payloadOffset + 1];
                        bArr2[i4 + 1] = bArr[payloadOffset];
                        bArr2[i4 + 2] = bArr[payloadOffset + 3];
                        bArr2[i4 + 3] = bArr[payloadOffset + 2];
                        payloadOffset += 4;
                    }
                    this.inputQueued++;
                    this.outputBuffers++;
                    fpEmitApacStereoPcm(this.pcm, 0, i3, AudioCodecKind.LPCM);
                }
            }
        } else if (ApacStreamEnvelope.INSTANCE.isAacKind(unpackedFpOpUnpackFromRtp.getKind())) {
            if (unpackedFpOpUnpackFromRtp.getPayloadLength() > 0) {
                int iAacSampleRate = ApacStreamEnvelope.INSTANCE.aacSampleRate(unpackedFpOpUnpackFromRtp.getKind());
                int iFpOpAacChannels = ApacStreamEnvelope.INSTANCE.fpOpAacChannels(unpackedFpOpUnpackFromRtp.getKind());
                final MediaCodec mediaCodecFpGuardApacStereoAacCodec = fpGuardApacStereoAacCodec(iAacSampleRate, iFpOpAacChannels);
                if (mediaCodecFpGuardApacStereoAacCodec == null) {
                    this.decoderUnavailablePackets++;
                    return;
                }
                byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArr, unpackedFpOpUnpackFromRtp.getPayloadOffset(), unpackedFpOpUnpackFromRtp.getPayloadOffset() + unpackedFpOpUnpackFromRtp.getPayloadLength());
                this.apacAacTrimQueue.addLast(TuplesKt.to(Integer.valueOf(unpackedFpOpUnpackFromRtp.getTrimStartFrames()), Integer.valueOf(unpackedFpOpUnpackFromRtp.getTrimEndFrames())));
                while (this.apacAacTrimQueue.size() > 192) {
                    this.apacAacTrimQueue.pollFirst();
                }
                byte[] bArrAdtsFrame = MediaCodecSupport.INSTANCE.adtsFrame(bArrCopyOfRange, iAacSampleRate, iFpOpAacChannels);
                int iAcquire$default = DecoderInputPump.acquire$default(DecoderInputPump.INSTANCE, new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda33
                    public final Object invoke() {
                        return Boolean.valueOf(this.f$0.running);
                    }
                }, new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda34
                    public final Object invoke() {
                        return AudioRenderer.handleApacStreamPacket$lambda$135(this.f$0, mediaCodecFpGuardApacStereoAacCodec);
                    }
                }, new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda35
                    public final Object invoke() {
                        return Integer.valueOf(AudioRenderer.handleApacStreamPacket$lambda$136(mediaCodecFpGuardApacStereoAacCodec));
                    }
                }, (Function0) null, AUDIO_INPUT_WAIT_NS, 8, (Object) null);
                if (iAcquire$default < 0) {
                    this.inputDropped++;
                    this.apacAacTrimQueue.pollLast();
                    return;
                }
                ByteBuffer inputBuffer = mediaCodecFpGuardApacStereoAacCodec.getInputBuffer(iAcquire$default);
                if (inputBuffer != null) {
                    inputBuffer.clear();
                    if (bArrAdtsFrame.length <= inputBuffer.remaining()) {
                        inputBuffer.put(bArrAdtsFrame);
                        mediaCodecFpGuardApacStereoAacCodec.queueInputBuffer(iAcquire$default, 0, bArrAdtsFrame.length, j, 0);
                        int i5 = this.inputQueued;
                        this.inputQueued = i5 + 1;
                        Integer.valueOf(i5);
                    } else {
                        mediaCodecFpGuardApacStereoAacCodec.queueInputBuffer(iAcquire$default, 0, 0, 0L, 0);
                        this.inputDropped++;
                        this.apacAacTrimQueue.pollLast();
                    }
                    fpOpDrainApacStereoAacCodec(mediaCodecFpGuardApacStereoAacCodec);
                }
            }
        } else {
            byte[] cookie = unpackedFpOpUnpackFromRtp.getCookie();
            if (cookie == null || !ApacPluginManager.INSTANCE.isAvailable()) {
                this.decoderUnavailablePackets++;
                return;
            }
            if (!this.apacRetry.fpOpCanAttempt(cookie, System.nanoTime())) {
                this.inputDropped++;
                return;
            }
            SpatialAudioDecoderSession spatialAudioDecoderSessionCreateSpatialDecoder$default = this.apacDecoder;
            if (spatialAudioDecoderSessionCreateSpatialDecoder$default == null) {
                Context context = this.appContext;
                if (context == null || (spatialAudioDecoderSessionCreateSpatialDecoder$default = PluginRegistry.createSpatialDecoder$default(PluginRegistry.INSTANCE, context, (String) null, this.report, 2, (Object) null)) == null) {
                    spatialAudioDecoderSessionCreateSpatialDecoder$default = null;
                } else {
                    this.apacDecoder = spatialAudioDecoderSessionCreateSpatialDecoder$default;
                }
                if (spatialAudioDecoderSessionCreateSpatialDecoder$default == null) {
                    this.decoderUnavailablePackets++;
                    recordApacFailure$default(this, cookie, "decoder-unavailable", false, 4, null);
                    return;
                }
            }
            try {
                if (!spatialAudioDecoderSessionCreateSpatialDecoder$default.configureIfNeeded(cookie)) {
                    this.inputDropped++;
                    recordApacFailure$default(this, cookie, "configuration", false, 4, null);
                    return;
                }
                audioRenderer = this;
                try {
                    long jNanoTime = System.nanoTime();
                    try {
                        SpatialDecodedFrame spatialDecodedFrameDecode = spatialAudioDecoderSessionCreateSpatialDecoder$default.decode(cookie, bArr, unpackedFpOpUnpackFromRtp.getPayloadOffset(), unpackedFpOpUnpackFromRtp.getPayloadLength(), unpackedFpOpUnpackFromRtp.getTrimStartFrames(), unpackedFpOpUnpackFromRtp.getTrimEndFrames());
                        cookie = cookie;
                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                        audioRenderer.apacDecodeCalls++;
                        audioRenderer.apacDecodeNanos += jNanoTime2;
                        audioRenderer.apacDecodeMaxNanos = Math.max(audioRenderer.apacDecodeMaxNanos, jNanoTime2);
                        if (spatialDecodedFrameDecode == null) {
                            audioRenderer.inputDropped++;
                            audioRenderer.fpCaptureApacFailure(cookie, "packet", true);
                            return;
                        } else {
                            audioRenderer.apacRetry.clear();
                            audioRenderer.inputQueued++;
                            audioRenderer.fpEmitApacSlice(spatialDecodedFrameDecode);
                            return;
                        }
                    } catch (LinkageError e) {
                        e = e;
                        cookie = cookie;
                    }
                } catch (LinkageError e2) {
                    e = e2;
                }
            } catch (LinkageError e3) {
                e = e3;
                audioRenderer = this;
            }
            audioRenderer.decoderUnavailablePackets++;
            String simpleName = e.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            recordApacFailure$default(audioRenderer, cookie, simpleName, false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleApacStreamPacket$lambda$135(AudioRenderer audioRenderer, MediaCodec mediaCodec) throws Exception {
        audioRenderer.fpOpDrainApacStereoAacCodec(mediaCodec);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int handleApacStreamPacket$lambda$136(MediaCodec mediaCodec) {
        return mediaCodec.dequeueInputBuffer(1500L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpEmitApacSlice(SpatialDecodedFrame spatialDecodedFrame) throws Exception {
        AudioTrack audioTrack;
        if (spatialDecodedFrame.getLength() <= 0) {
            return;
        }
        if (spatialDecodedFrame.getAndroidMask() <= 0 || (spatialDecodedFrame.getAndroidMask() & 3) != 0 || spatialDecodedFrame.getChannels() != Integer.bitCount(spatialDecodedFrame.getAndroidMask()) || spatialDecodedFrame.getLength() > spatialDecodedFrame.getData().length || ((long) spatialDecodedFrame.getFrames()) * ((long) spatialDecodedFrame.getChannels()) * ((long) 2) != spatialDecodedFrame.getLength()) {
            this.inputDropped++;
            return;
        }
        if (spatialDecodedFrame.getSampleRate() == this.format.getSampleRate() && spatialDecodedFrame.getChannels() > this.outputLayout.getChannels()) {
            fpExpandApacOut(spatialDecodedFrame);
        }
        this.outputBuffers++;
        this.apacSoundCheck.fpCommitInPlace(spatialDecodedFrame.getData(), 0, spatialDecodedFrame.getLength(), spatialDecodedFrame.getChannels());
        PcmSignalMeter pcmSignalMeter = this.apacSignal;
        if (pcmSignalMeter != null) {
            pcmSignalMeter.append(spatialDecodedFrame.getData(), 0, spatialDecodedFrame.getLength());
        }
        AudioFormat audioFormat = new AudioFormat(AudioCodecKind.APAC, spatialDecodedFrame.getSampleRate(), spatialDecodedFrame.getChannels(), this.format.getPayloadType(), "media", 0, spatialDecodedFrame.getAndroidMask(), false, 160, (DefaultConstructorMarker) null);
        if (!Intrinsics.areEqual(this.apacLiveFormat, audioFormat)) {
            this.apacLiveFormat = audioFormat;
            if (this.playbackStarted && (audioTrack = this.track) != null) {
                AudioOutputCapabilities.playing$shared$default(AudioOutputCapabilities.INSTANCE, audioTrack, audioFormat, false, 4, null);
            }
        }
        PcmChannelRemixer pcmChannelRemixerFpOpRemixerForApacMask = fpOpRemixerForApacMask(spatialDecodedFrame.getAndroidMask());
        if (pcmChannelRemixerFpOpRemixerForApacMask == null) {
            fpEmitPcm(spatialDecodedFrame.getData(), 0, spatialDecodedFrame.getLength(), true);
        } else {
            fpEmitPcm(pcmChannelRemixerFpOpRemixerForApacMask.getOutput(), 0, pcmChannelRemixerFpOpRemixerForApacMask.process(spatialDecodedFrame.getData(), 0, spatialDecodedFrame.getLength()), true);
        }
    }

    private final void fpRewindApacMixers() {
        this.apacStereoUpmixer = null;
        this.apacStereoUpmixLimit = -1;
        this.apacCachedRemixerSourceMask = 0;
        this.apacCachedRemixer = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpExpandApacOut(SpatialDecodedFrame spatialDecodedFrame) throws NoWhenBranchMatchedException, InterruptedException {
        Object obj;
        Unit unit;
        AudioTrack audioTrack = this.track;
        if (audioTrack != null && this.mappedChannel == AudioChannel.MEDIA && this.format.getCodec() == AudioCodecKind.APAC) {
            int androidMask = spatialDecodedFrame.getAndroidMask();
            if (androidMask == this.lastApacExpansionMask && this.cachedRouteId == this.lastApacExpansionRoute) {
                return;
            }
            this.lastApacExpansionMask = androidMask;
            this.lastApacExpansionRoute = this.cachedRouteId;
            if (this.dolbyOutput.getMode() == MusicOutputMode.PLAYBACK_ROUTE) {
                fpTrackMediaBus(audioTrack);
            }
            MusicSurroundLayout musicSurroundLayoutFpOpFromMask = MusicSurroundLayout.INSTANCE.fpOpFromMask(androidMask);
            List<AudioOutputCapabilities.Layout> listFpFetchLayouts = AudioOutputCapabilities.INSTANCE.getSnapshot().fpFetchLayouts();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFpFetchLayouts, 10));
            Iterator<T> it = listFpFetchLayouts.iterator();
            while (it.hasNext()) {
                arrayList.add(MusicSurroundLayout.INSTANCE.fpOpFromMask(((AudioOutputCapabilities.Layout) it.next()).getMask()));
            }
            ArrayList arrayList2 = arrayList;
            MediaBusLayouts mediaBusLayouts = this.mediaBusLayouts;
            if (mediaBusLayouts == null) {
                mediaBusLayouts = new MediaBusLayouts();
            }
            Iterator<MusicSurroundLayout> it2 = mediaBusLayouts.candidates(CollectionsKt.plus(CollectionsKt.listOf(musicSurroundLayoutFpOpFromMask), arrayList2), this.dolbyOutput).iterator();
            while (it2.hasNext()) {
                MusicSurroundLayout next = it2.next();
                if (next.getChannels() > this.outputLayout.getChannels() && next.getChannels() <= spatialDecodedFrame.getChannels()) {
                    try {
                        PreparedTrack preparedTrackFpStageTrack = fpStageTrack(next);
                        AudioOutputCapabilities.INSTANCE.trackOpened$shared(preparedTrackFpStageTrack.getTrack());
                        this.audioFocusCoordinator.acquire(preparedTrackFpStageTrack.getTrack(), AudioChannel.MEDIA, preparedTrackFpStageTrack.getAttributes());
                        try {
                            Result.Companion companion = Result.Companion;
                            AudioRenderer audioRenderer = this;
                            Function1<? super String, Unit> function1 = this.onTrackReleasing;
                            if (function1 != null) {
                                function1.invoke("media-track-swap");
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.constructor-impl(unit);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = this.routingListener;
                        if (onRoutingChangedListener != null) {
                            try {
                                Result.Companion companion3 = Result.Companion;
                                AudioRenderer audioRenderer2 = this;
                                audioTrack.removeOnRoutingChangedListener(onRoutingChangedListener);
                                obj = Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.Companion;
                                obj = Result.constructor-impl(ResultKt.createFailure(th2));
                            }
                            Result.box-impl(obj);
                        }
                        this.routingListener = null;
                        this.audioFocusCoordinator.release(audioTrack);
                        fpShutTrackTrack(audioTrack);
                        try {
                            Result.Companion companion5 = Result.Companion;
                            AudioRenderer audioRenderer3 = this;
                            audioTrack.pause();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th3));
                        }
                        try {
                            Result.Companion companion7 = Result.Companion;
                            AudioRenderer audioRenderer4 = this;
                            audioTrack.flush();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th4) {
                            Result.Companion companion8 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th4));
                        }
                        try {
                            Result.Companion companion9 = Result.Companion;
                            AudioRenderer audioRenderer5 = this;
                            audioTrack.release();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th5) {
                            Result.Companion companion10 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th5));
                        }
                        this.pcmChannels = spatialDecodedFrame.getChannels();
                        this.pcmChannelMask = androidMask;
                        fpRewindMediaPlaybackPhase();
                        fpRewindApacMixers();
                        fpDeployTrack(next, preparedTrackFpStageTrack);
                        fpWireTrackInserts(preparedTrackFpStageTrack.getTrack());
                        this.report.invoke("APAC output: expanded decodedChannels=" + spatialDecodedFrame.getChannels() + " outputChannels=" + next.getChannels() + " mask=" + next.getMask() + " policy=" + this.dolbyOutput.getMode());
                        return;
                    } catch (InterruptedException e) {
                        throw e;
                    } catch (Exception e2) {
                        this.report.invoke("APAC output: rejected mask=" + next.getMask() + " channels=" + next.getChannels() + " reason=" + e2.getClass().getSimpleName());
                    }
                }
            }
        }
    }

    static /* synthetic */ void recordApacFailure$default(AudioRenderer audioRenderer, byte[] bArr, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        audioRenderer.fpCaptureApacFailure(bArr, str, z);
    }

    private final void fpCaptureApacFailure(byte[] bArr, String str, boolean z) {
        long jFailed = this.apacRetry.failed(bArr, System.nanoTime(), z);
        if (jFailed == 0) {
            return;
        }
        this.report.invoke("APAC decode: retryMs=" + jFailed + " reason=" + str + " cookieBytes=" + bArr.length);
        SpatialAudioDecoderSession spatialAudioDecoderSession = this.apacDecoder;
        Unit unit = null;
        this.apacDecoder = null;
        try {
            Result.Companion companion = Result.Companion;
            AudioRenderer audioRenderer = this;
            if (spatialAudioDecoderSession != null) {
                spatialAudioDecoderSession.close();
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    private final void fpOpDrainApacStereoAacCodec(MediaCodec mediaCodec) throws Exception {
        int iDequeueOutputBuffer;
        boolean z;
        byte[] bArr;
        this.diagnosticStage = "decoder-output";
        MediaCodec.BufferInfo bufferInfo = this.codecBufferInfo;
        while (this.running && (iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L)) != -1) {
            if (iDequeueOutputBuffer != -2) {
                if (iDequeueOutputBuffer < 0) {
                    return;
                }
                int i = bufferInfo.size;
                if (i > 0) {
                    try {
                        this.outputBuffers++;
                        ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                        if (outputBuffer != null) {
                            if (i > this.pcm.length) {
                                this.pcm = new byte[i];
                            }
                            outputBuffer.position(bufferInfo.offset);
                            outputBuffer.limit(bufferInfo.offset + i);
                            outputBuffer.get(this.pcm, 0, i);
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        throw th;
                    }
                } else {
                    z = false;
                }
                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if (z) {
                    Pair<Integer, Integer> pairPollFirst = this.apacAacTrimQueue.pollFirst();
                    int iCoerceIn = RangesKt.coerceIn(this.apacAacChannels, 1, 2);
                    int i2 = iCoerceIn * 2;
                    int i3 = i / i2;
                    int iCoerceIn2 = RangesKt.coerceIn(pairPollFirst != null ? ((Number) pairPollFirst.getFirst()).intValue() : 0, 0, i3);
                    int i4 = i3 - iCoerceIn2;
                    int iCoerceIn3 = i4 - RangesKt.coerceIn(pairPollFirst != null ? ((Number) pairPollFirst.getSecond()).intValue() : 0, 0, i4);
                    if (iCoerceIn3 > 0) {
                        int i5 = iCoerceIn2 * i2;
                        int i6 = i2 * iCoerceIn3;
                        if (iCoerceIn == 1) {
                            i6 = iCoerceIn3 * 4;
                            if (this.apacMonoExpandBuf.length < i6) {
                                this.apacMonoExpandBuf = new byte[i6];
                            }
                            int i7 = 0;
                            for (int i8 = 0; i8 < iCoerceIn3; i8++) {
                                byte[] bArr2 = this.pcm;
                                int i9 = i5 + 1;
                                byte b = bArr2[i5];
                                i5 += 2;
                                byte b2 = bArr2[i9];
                                byte[] bArr3 = this.apacMonoExpandBuf;
                                bArr3[i7] = b;
                                bArr3[i7 + 1] = b2;
                                int i10 = i7 + 3;
                                bArr3[i7 + 2] = b;
                                i7 += 4;
                                bArr3[i10] = b2;
                            }
                            bArr = this.apacMonoExpandBuf;
                            i5 = 0;
                        } else {
                            bArr = this.pcm;
                        }
                        if (this.apacAacSampleRate == 44100) {
                            int iProcess = this.apacResampler441To48.process(bArr, i5, i6);
                            if (iProcess > 0) {
                                fpEmitApacStereoPcm(this.apacResampler441To48.getOutput(), 0, iProcess, AudioCodecKind.AAC_LC);
                            }
                        } else {
                            fpEmitApacStereoPcm(bArr, i5, i6, AudioCodecKind.AAC_LC);
                        }
                    }
                }
                if ((bufferInfo.flags & 4) != 0) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpEmitApacStereoPcm(byte[] bArr, int i, int i2, AudioCodecKind audioCodecKind) throws Exception {
        AudioTrack audioTrack;
        if (i2 <= 0) {
            return;
        }
        this.apacSoundCheck.fpCommitInPlace(bArr, i, i2, 2);
        PcmSignalMeter pcmSignalMeter = this.apacSignal;
        if (pcmSignalMeter != null) {
            pcmSignalMeter.append(bArr, i, i2);
        }
        AudioFormat audioFormat = new AudioFormat(audioCodecKind, 48000, 2, this.format.getPayloadType(), "media", 0, 0, false, 224, (DefaultConstructorMarker) null);
        if (!Intrinsics.areEqual(this.apacLiveFormat, audioFormat)) {
            this.apacLiveFormat = audioFormat;
            if (this.playbackStarted && (audioTrack = this.track) != null) {
                AudioOutputCapabilities.playing$shared$default(AudioOutputCapabilities.INSTANCE, audioTrack, audioFormat, false, 4, null);
            }
        }
        fpCommitTrackSpatialChange();
        if (this.outputLayout.getChannels() == 2) {
            fpEmitPcm(bArr, i, i2, true);
            return;
        }
        PcmUpmixerSession pcmUpmixerSessionFpApacStereoUpmixerForCourse = fpApacStereoUpmixerForCourse();
        if (pcmUpmixerSessionFpApacStereoUpmixerForCourse != null) {
            pcmUpmixerSessionFpApacStereoUpmixerForCourse.setLevels(this.requestedMusicSurroundLevels.fpOpToSdkSpec());
            fpReconcileSoftLimiter(pcmUpmixerSessionFpApacStereoUpmixerForCourse);
            fpReconcileTidyBassControl(pcmUpmixerSessionFpApacStereoUpmixerForCourse);
            fpEmitPcm(pcmUpmixerSessionFpApacStereoUpmixerForCourse.getOutput(), 0, pcmUpmixerSessionFpApacStereoUpmixerForCourse.process(bArr, i, i2), true);
            return;
        }
        PcmChannelRemixer pcmChannelRemixerFpOpRemixerForApacMask = fpOpRemixerForApacMask(12);
        if (pcmChannelRemixerFpOpRemixerForApacMask != null) {
            fpEmitPcm(pcmChannelRemixerFpOpRemixerForApacMask.getOutput(), 0, pcmChannelRemixerFpOpRemixerForApacMask.process(bArr, i, i2), true);
        }
    }

    private final long fpOpSampleTimestampUs(int i) {
        return OpusPacketValidationKt.fpSoundRtpTimestampUs(i, this.format.getRtpClockRate());
    }

    private final void fpOpFeedCodec(byte[] bArr, long j) throws Exception {
        fpOpFeedCodecWithPrefix(null, 0, bArr, 0, bArr.length, j);
    }

    private final void fpOpPumpAacPipeline(MediaCodec mediaCodec) throws Exception {
        AudioPacket audioPacketPoll;
        AudioPacket audioPacketPoll2 = this.pendingAacPacket;
        if (audioPacketPoll2 != null) {
            this.pendingAacPacket = null;
        } else {
            audioPacketPoll2 = this.queue.poll(10L, TimeUnit.MILLISECONDS);
        }
        if (audioPacketPoll2 != null) {
            if (this.queue.isEmpty()) {
                this.droppedPacketsLogged = false;
            }
            if (!fpAttemptFifoAacPacketNonBlocking(mediaCodec, audioPacketPoll2)) {
                handle(audioPacketPoll2);
            } else {
                for (int i = 1; this.running && i < 4 && (audioPacketPoll = this.queue.poll()) != null; i++) {
                    if (!fpAttemptFifoAacPacketNonBlocking(mediaCodec, audioPacketPoll)) {
                        this.pendingAacPacket = audioPacketPoll;
                        break;
                    }
                }
            }
        }
        this.diagnosticStage = "decoder-output";
        fpOpDrainCodec(mediaCodec);
    }

    private final boolean fpAttemptFifoAacPacketNonBlocking(MediaCodec mediaCodec, AudioPacket audioPacket) {
        byte[] rtp = audioPacket.getRtp();
        int length = rtp.length;
        int i = length - 12;
        if (i <= 0) {
            return true;
        }
        this.diagnosticStage = "decoder-input";
        long jNanoTime = System.nanoTime();
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
        if (iDequeueInputBuffer < 0) {
            fpCaptureCodecOp(System.nanoTime() - jNanoTime);
            return false;
        }
        if (!this.firstAacPayloadLogged) {
            this.firstAacPayloadLogged = true;
            DiagnosticLog.i("xcertplay-usb", "audio AAC access unit bytes=" + i);
        }
        MediaCodecSupport.INSTANCE.writeAdtsHeader(this.adtsHeader, i, this.format.getSampleRate(), this.format.getChannels());
        ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer);
        if (inputBuffer != null) {
            inputBuffer.clear();
            int i2 = length - 5;
            if (i2 <= inputBuffer.remaining()) {
                inputBuffer.put(this.adtsHeader, 0, 7);
                inputBuffer.put(rtp, 12, i);
                mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, i2, fpOpSampleTimestampUs(audioPacket.fpFetchSample()), 0);
                this.inputQueued++;
                if (!this.firstInputQueuedLogged) {
                    this.firstInputQueuedLogged = true;
                    DiagnosticLog.i("xcertplay-usb", "audio decoder first input codec=" + this.format.getCodec() + " bytes=" + i2);
                }
            } else {
                mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 0);
                this.inputDropped++;
            }
        }
        fpCaptureCodecOp(System.nanoTime() - jNanoTime);
        return true;
    }

    private final void fpCaptureCodecOp(long j) {
        this.codecOpNanos += j;
        if (j > this.codecOpMaxNanos) {
            this.codecOpMaxNanos = j;
        }
    }

    private final void fpOpFeedCodecWithPrefix(byte[] bArr, int i, byte[] bArr2, int i2, int i3, long j) throws Exception {
        MediaCodec mediaCodec;
        final MediaCodec mediaCodec2 = this.codec;
        if (mediaCodec2 == null) {
            this.decoderUnavailablePackets++;
            return;
        }
        this.diagnosticStage = "decoder-input";
        int iAcquire$default = DecoderInputPump.acquire$default(DecoderInputPump.INSTANCE, new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.running);
            }
        }, new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda1
            public final Object invoke() {
                return AudioRenderer.feedCodecWithPrefix$lambda$154(this.f$0, mediaCodec2);
            }
        }, new Function0() { // from class: com.shilapi.xcertplay.media.AudioRenderer$$ExternalSyntheticLambda2
            public final Object invoke() {
                return Integer.valueOf(AudioRenderer.feedCodecWithPrefix$lambda$155(mediaCodec2, this));
            }
        }, (Function0) null, AUDIO_INPUT_WAIT_NS, 8, (Object) null);
        if (iAcquire$default < 0) {
            int i4 = this.inputDropped + 1;
            this.inputDropped = i4;
            if (i4 == 1) {
                DiagnosticLog.w("xcertplay-usb", "audio decoder input unavailable codec=" + this.format.getCodec() + " queued=" + this.inputQueued + " dropped=" + this.inputDropped);
                return;
            }
            return;
        }
        long jNanoTime = System.nanoTime();
        ByteBuffer inputBuffer = mediaCodec2.getInputBuffer(iAcquire$default);
        if (inputBuffer == null) {
            return;
        }
        inputBuffer.clear();
        int i5 = i + i3;
        if (i5 <= inputBuffer.remaining()) {
            if (bArr != null && i > 0) {
                inputBuffer.put(bArr, 0, i);
            }
            if (i3 > 0) {
                inputBuffer.put(bArr2, i2, i3);
            }
            mediaCodec = mediaCodec2;
            mediaCodec.queueInputBuffer(iAcquire$default, 0, i5, j, 0);
            this.inputQueued++;
            if (!this.firstInputQueuedLogged) {
                this.firstInputQueuedLogged = true;
                DiagnosticLog.i("xcertplay-usb", "audio decoder first input codec=" + this.format.getCodec() + " bytes=" + i5);
            }
        } else {
            mediaCodec = mediaCodec2;
            mediaCodec.queueInputBuffer(iAcquire$default, 0, 0, 0L, 0);
            this.inputDropped++;
        }
        fpCaptureCodecOp(System.nanoTime() - jNanoTime);
        fpOpDrainCodec(mediaCodec);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit feedCodecWithPrefix$lambda$154(AudioRenderer audioRenderer, MediaCodec mediaCodec) throws Exception {
        audioRenderer.fpOpDrainCodec(mediaCodec);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int feedCodecWithPrefix$lambda$155(MediaCodec mediaCodec, AudioRenderer audioRenderer) {
        long jNanoTime = System.nanoTime();
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(1500L);
        audioRenderer.fpCaptureCodecOp(System.nanoTime() - jNanoTime);
        return iDequeueInputBuffer;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x014c  */
    private final void fpOpDrainCodec(MediaCodec mediaCodec) throws Exception {
        this.diagnosticStage = "decoder-output";
        MediaCodec.BufferInfo bufferInfo = this.codecBufferInfo;
        while (this.running) {
            this.diagnosticStage = "decoder-output";
            long jNanoTime = System.nanoTime();
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -1) {
                return;
            }
            boolean z = true;
            if (iDequeueOutputBuffer == -2) {
                fpCaptureCodecOp(System.nanoTime() - jNanoTime);
                if (this.decodedGeometryRequired) {
                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                    Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                    fpConfigureNativeMediaOut(outputFormat);
                }
                if (this.decoderOutputReports < 4) {
                    try {
                        Result.Companion companion = Result.Companion;
                        AudioRenderer audioRenderer = this;
                        MediaFormat outputFormat2 = mediaCodec.getOutputFormat();
                        Intrinsics.checkNotNullExpressionValue(outputFormat2, "getOutputFormat(...)");
                        String str = "rate=" + AndroidMediaSinkKt.intOrNull(outputFormat2, "sample-rate") + " channels=" + AndroidMediaSinkKt.intOrNull(outputFormat2, "channel-count") + " pcmEncoding=" + AndroidMediaSinkKt.intOrNull(outputFormat2, "pcm-encoding");
                        if (!Intrinsics.areEqual(str, this.lastDecoderOutputMetadata)) {
                            this.lastDecoderOutputMetadata = str;
                            this.decoderOutputReports++;
                            this.report.invoke("Audio: decoded format audioType=" + this.format.getAudioType() + " codec=" + this.format.getCodec() + " " + str);
                        }
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                }
            } else {
                if (iDequeueOutputBuffer < 0) {
                    return;
                }
                int i = bufferInfo.size;
                if (i > 0) {
                    int i2 = this.outputBuffers + 1;
                    this.outputBuffers = i2;
                    this.codecWindowOutputs++;
                    if (i2 == 1 || i2 % 50 == 0) {
                        DiagnosticLog.i("xcertplay-usb", "audio decoder output codec=" + this.format.getCodec() + " buffers=" + this.outputBuffers + " bytes=" + i + " queued=" + this.inputQueued + " dropped=" + this.inputDropped);
                    }
                }
                if (i > 0) {
                    try {
                        ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                        if (outputBuffer != null) {
                            if (i > this.pcm.length) {
                                this.pcm = new byte[i];
                            }
                            outputBuffer.position(bufferInfo.offset);
                            outputBuffer.limit(bufferInfo.offset + i);
                            outputBuffer.get(this.pcm, 0, i);
                        } else {
                            z = false;
                        }
                    } catch (Throwable th2) {
                        mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        throw th2;
                    }
                } else {
                    z = false;
                }
                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                fpCaptureCodecOp(System.nanoTime() - jNanoTime);
                if (z) {
                    writePcm$default(this, this.pcm, 0, i, false, 8, null);
                }
                if ((bufferInfo.flags & 4) != 0) {
                    return;
                }
            }
        }
    }

    static /* synthetic */ void writePcm$default(AudioRenderer audioRenderer, byte[] bArr, int i, int i2, boolean z, int i3, Object obj) throws Exception {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        audioRenderer.fpEmitPcm(bArr, i, i2, z);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x0161  */
    /* JADX WARN: Code duplicated, block: B:78:0x0164  */
    /* JADX WARN: Code duplicated, block: B:80:0x0167  */
    /* JADX WARN: Code duplicated, block: B:81:0x016a  */
    /* JADX WARN: Code duplicated, block: B:83:0x016d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0179  */
    /* JADX WARN: Code duplicated, block: B:87:0x019a  */
    /* JADX WARN: Code duplicated, block: B:89:0x019f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01b2  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:114:0x01ee
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    private final void fpEmitPcm(byte[] r35, int r36, int r37, boolean r38) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.media.AudioRenderer.fpEmitPcm(byte[], int, int, boolean):void");
    }

    private final boolean fpRestoreDeadTrack(AudioTrack audioTrack) throws Throwable {
        Object obj;
        if (!this.running) {
            return false;
        }
        this.track = null;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = this.routingListener;
        if (onRoutingChangedListener != null) {
            try {
                Result.Companion companion = Result.Companion;
                AudioRenderer audioRenderer = this;
                audioTrack.removeOnRoutingChangedListener(onRoutingChangedListener);
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Result.box-impl(obj);
        }
        this.routingListener = null;
        this.audioFocusCoordinator.release(audioTrack);
        fpShutTrackTrack(audioTrack);
        try {
            Result.Companion companion3 = Result.Companion;
            AudioRenderer audioRenderer2 = this;
            audioTrack.pause();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.Companion;
            AudioRenderer audioRenderer3 = this;
            audioTrack.flush();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        try {
            Result.Companion companion7 = Result.Companion;
            AudioRenderer audioRenderer4 = this;
            audioTrack.release();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th4));
        }
        fpRewindMediaPlaybackPhase();
        while (this.running && this.deadTrackRecoveries < 3) {
            long jNanoTime = System.nanoTime();
            long j = this.lastDeadTrackRecoveryNs;
            long j2 = 500000000 - (jNanoTime - j);
            if (j != 0 && j2 > 0) {
                TimeUnit.NANOSECONDS.sleep(j2);
            }
            fpGuardRunning();
            this.lastDeadTrackRecoveryNs = System.nanoTime();
            this.deadTrackRecoveries++;
            try {
                fpSpawnTrack();
                fpGuardRunning();
                requestAudioFocus();
                this.recoveredAtNs = System.nanoTime();
                this.report.invoke("Audio: dead track recovered audioType=" + this.format.getAudioType() + " count=" + this.deadTrackRecoveries);
                return true;
            } catch (InterruptedException e) {
                throw e;
            } catch (Exception e2) {
                this.report.invoke("Audio: track retry=" + this.deadTrackRecoveries + " error=" + e2.getClass().getSimpleName());
            }
        }
        fpGuardRunning();
        throw new IllegalStateException(("Audio output still unavailable after " + this.deadTrackRecoveries + " attempts").toString());
    }

    private final int fpEmitTrackPcm(AudioTrack audioTrack, byte[] bArr, int i, int i2) throws InterruptedException {
        boolean z = this.nonBlockingMusicWrites;
        int i3 = 0;
        if (!z && this.assistantSignal == null) {
            return audioTrack.write(bArr, i, i2, 0);
        }
        long jNanoTime = System.nanoTime() + (z ? MUSIC_WRITE_WAIT_NS : 200000000L);
        long j = this.nonBlockingMusicWrites ? 4L : 2L;
        while (this.running) {
            int iWrite = audioTrack.write(bArr, i, i2, 1);
            if (iWrite != 0) {
                return iWrite;
            }
            long jNanoTime2 = System.nanoTime();
            int i4 = i3;
            long j2 = this.assistantFinishDeadlineNs;
            if (jNanoTime2 >= jNanoTime || (j2 != 0 && jNanoTime2 >= j2)) {
                return i4;
            }
            Thread.sleep(j);
            if (this.nonBlockingMusicWrites && j < 8) {
                j += 2;
            }
            i3 = i4;
        }
        return i3;
    }

    private final void fpLaunchPlayback(AudioTrack audioTrack) {
        int i;
        this.diagnosticStage = "track-play";
        this.underrunsAtPlaybackStart = audioTrack.getUnderrunCount();
        this.headAtPlaybackStart = audioTrack.getPlaybackHeadPosition();
        MediaClockTrim mediaClockTrim = this.clockTrim;
        if (mediaClockTrim != null) {
            mediaClockTrim.fpGaugeAgain();
        }
        if (this.mappedChannel == AudioChannel.NAVIGATION && !this.navigationFocusPlayback) {
            this.navigationFocusPlayback = true;
            this.onNavigationPlaybackStarted.invoke();
        }
        audioTrack.play();
        this.playbackStarted = true;
        fpTrackMediaBus(audioTrack);
        AudioOutputCapabilities audioOutputCapabilities = AudioOutputCapabilities.INSTANCE;
        AudioFormat audioFormat = this.apacLiveFormat;
        if (audioFormat == null) {
            audioFormat = this.format;
        }
        AudioOutputCapabilities.playing$shared$default(audioOutputCapabilities, audioTrack, audioFormat, false, 4, null);
        fpDigestNavPlayback(audioTrack);
        if (this.rebufferCount <= 0 || (i = this.rebufferRecoverReportCount) >= 5) {
            return;
        }
        this.rebufferRecoverReportCount = i + 1;
        this.report.invoke("Audio: rebuffer recovered audioType=" + this.format.getAudioType() + " rebufferCount=" + this.rebufferCount);
    }

    private final void fpTrackMediaBus(AudioTrack audioTrack) {
        MediaBusLayouts mediaBusLayouts = this.mediaBusLayouts;
        if (mediaBusLayouts == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            AudioRenderer audioRenderer = this;
            Unit unit = null;
            String strObserve$default = MediaBusLayouts.observe$default(mediaBusLayouts, audioTrack, false, 2, null);
            if (strObserve$default != null) {
                this.report.invoke(strObserve$default);
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final PcmUpmixerSession fpApacStereoUpmixerForCourse() throws NoWhenBranchMatchedException {
        int channels;
        Object next;
        MusicSurroundLayout musicSurroundLayout;
        Integer numFpFetchChLimit;
        PcmUpmixerSession pcmUpmixerSession = null;
        if (this.musicSurroundEnabled && this.outputLayout.getChannels() > 2) {
            MediaBusLayouts mediaBusLayouts = this.mediaBusLayouts;
            int i = WhenMappings.$EnumSwitchMapping$3[this.upmixOutput.getMode().ordinal()];
            if (i == 1) {
                channels = this.outputLayout.getChannels();
            } else if (i == 2) {
                channels = (mediaBusLayouts == null || (numFpFetchChLimit = mediaBusLayouts.fpFetchChLimit()) == null) ? this.outputLayout.getChannels() : numFpFetchChLimit.intValue();
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Integer numValueOf = Integer.valueOf(Integer.bitCount(this.upmixOutput.getMask()));
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                channels = numValueOf != null ? numValueOf.intValue() : this.outputLayout.getChannels();
            }
            if (channels == this.apacStereoUpmixLimit) {
                return this.apacStereoUpmixer;
            }
            this.apacStereoUpmixLimit = channels;
            if (this.outputLayout.getChannels() > channels || this.upmixOutput.getMode() == MusicOutputMode.MANUAL) {
                if (mediaBusLayouts == null) {
                    mediaBusLayouts = new MediaBusLayouts();
                }
                Iterator<T> it = mediaBusLayouts.candidates(CollectionsKt.listOf(this.outputLayout), this.upmixOutput).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    MusicSurroundLayout musicSurroundLayout2 = (MusicSurroundLayout) next;
                    if (musicSurroundLayout2.getChannels() > 2 && (musicSurroundLayout2.getMask() & this.outputLayout.getMask()) == musicSurroundLayout2.getMask()) {
                        break;
                    }
                }
                musicSurroundLayout = (MusicSurroundLayout) next;
            } else {
                musicSurroundLayout = this.outputLayout;
            }
            if (musicSurroundLayout != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    AudioRenderer audioRenderer = this;
                    this.report.invoke("Audio: music upmix layout=" + musicSurroundLayout.getLabel() + " outputChannels=" + musicSurroundLayout.getChannels() + " mask=" + musicSurroundLayout.getMask() + " sharedTrackChannels=" + this.outputLayout.getChannels());
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                PcmUpmixerSession pcmUpmixerSessionCreatePcmUpmixer = PluginRegistry.INSTANCE.createPcmUpmixer(this.format.getSampleRate(), new SurroundLayoutSpec(this.outputLayout.getChannels(), this.outputLayout.getMask(), this.outputLayout.getLabel()), this.requestedMusicSurroundLevels.fpOpToSdkSpec(), musicSurroundLayout.getMask());
                if (pcmUpmixerSessionCreatePcmUpmixer != null) {
                    fpReconcileSoftLimiter(pcmUpmixerSessionCreatePcmUpmixer);
                    fpReconcileTidyBassControl(pcmUpmixerSessionCreatePcmUpmixer);
                    pcmUpmixerSession = pcmUpmixerSessionCreatePcmUpmixer;
                }
            }
            this.apacStereoUpmixer = pcmUpmixerSession;
        }
        return pcmUpmixerSession;
    }

    private final void fpOpPrimeMediaBus() throws Throwable {
        MediaBusLayouts mediaBusLayouts = this.mediaBusLayouts;
        if (mediaBusLayouts == null) {
            return;
        }
        AudioChannelSelection audioChannelSelectionFpOpMappedSelection = fpOpMappedSelection();
        String strPrime = mediaBusLayouts.prime(this.format.getSampleRate(), fpChOverride(audioChannelSelectionFpOpMappedSelection.getChannel()), fpSoundAttributesFor(audioChannelSelectionFpOpMappedSelection));
        if (strPrime != null) {
            this.report.invoke(strPrime);
        }
    }

    private final boolean fpAssistantOutFinished(long j) {
        long j2 = this.assistantFinishDeadlineNs;
        boolean z = j >= j2;
        if (!z && (!this.queue.isEmpty() || j < j2 - 1070000000)) {
            return false;
        }
        AudioTrack audioTrack = this.track;
        if (!z && audioTrack != null && !this.playbackStarted && this.prebufferBytes > 0) {
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    Result.Companion companion = Result.Companion;
                    AudioRenderer audioRenderer = this;
                    Result.constructor-impl(Integer.valueOf(audioTrack.setStartThresholdInFrames(RangesKt.coerceAtLeast(this.prebufferBytes / this.frameBytes, 1))));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            fpLaunchPlayback(audioTrack);
        }
        long playbackHeadPosition = audioTrack != null ? ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L : 0L;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(this.totalWrittenFrames - playbackHeadPosition, 0L);
        long j3 = this.mediaSpeechSilenceDeadlineNs;
        boolean z2 = jCoerceAtLeast > 0 && j3 != 0 && j >= j3 && playbackHeadPosition >= this.lastMediaSpeechAudibleFrame;
        if (!z && jCoerceAtLeast > 0 && !z2) {
            return false;
        }
        String str = this.format.getSpeechUsesMediaOutput() ? "media speech" : "Siri";
        try {
            Result.Companion companion3 = Result.Companion;
            AudioRenderer audioRenderer2 = this;
            this.report.invoke("Audio: " + str + " output finished pendingFrames=" + jCoerceAtLeast + " timeout=" + z + " queuedPackets=" + this.queue.size() + (z2 ? " silenceTrimmed=true" : ""));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        return true;
    }

    private final void fpDigestNavPlayback(AudioTrack audioTrack) {
        long j;
        if (this.running) {
            boolean z = this.mappedChannel == AudioChannel.PHONE || this.mappedChannel == AudioChannel.ASSISTANT;
            if (this.mappedChannel == AudioChannel.NAVIGATION || z) {
                try {
                    Result.Companion companion = Result.Companion;
                    AudioRenderer audioRenderer = this;
                    int playbackHeadPosition = audioTrack.getPlaybackHeadPosition();
                    long jFpOpQueuedBytes = ((((this.bufferProgress.fpOpQueuedBytes(playbackHeadPosition) / ((long) this.frameBytes)) * 1000) + ((long) this.format.getSampleRate())) - 1) / ((long) this.format.getSampleRate());
                    if (this.mappedChannel == AudioChannel.NAVIGATION) {
                        boolean z2 = this.lastNavigationBlockAudible;
                        if (z2) {
                            j = jFpOpQueuedBytes;
                        } else if (this.navigationHasAudiblePcm) {
                            jFpOpQueuedBytes = (((RangesKt.coerceAtLeast(this.lastNavigationAudibleFrame - (((long) playbackHeadPosition) & 4294967295L), 0L) * 1000) + ((long) this.format.getSampleRate())) - 1) / ((long) this.format.getSampleRate());
                            j = jFpOpQueuedBytes;
                        } else {
                            j = 0;
                        }
                        if (z2 || j > 0) {
                            NavigationPlayback.INSTANCE.played$shared(this.navigationPlaybackToken, this.actualLegacyStreamType, j, false);
                        }
                        Function2<? super Long, ? super Boolean, Unit> function2 = this.onNavigationPlaybackProgressAudible;
                        if (function2 != null) {
                            function2.invoke(Long.valueOf(j), Boolean.valueOf(z2));
                        } else {
                            this.onNavigationPlaybackProgress.invoke(Long.valueOf(j));
                        }
                    } else {
                        NavigationPlayback.INSTANCE.played$shared(this.navigationPlaybackToken, this.actualLegacyStreamType, jFpOpQueuedBytes, true);
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
        }
    }

    private final boolean fpPcmHoldsAudibleSignal(byte[] bArr, int i, int i2, int i3) {
        int i4 = (i2 + i) - 1;
        while (i < i4) {
            int i5 = (bArr[i] & 255) | (bArr[i + 1] << 8);
            if (i5 < 0) {
                i5 = -i5;
            }
            if (i5 >= i3) {
                return true;
            }
            i += 2;
        }
        return false;
    }

    private final void fpAuditCallCourse(AudioDeviceInfo audioDeviceInfo) {
        Function0<Unit> function0;
        if (audioDeviceInfo == null || audioDeviceInfo.getType() != 1 || (function0 = this.onRoutedToEarpiece) == null) {
            return;
        }
        function0.invoke();
    }

    private final void fpClipClock(AudioTrack audioTrack) {
        Object obj;
        MediaClockTrim mediaClockTrim = this.clockTrim;
        if (mediaClockTrim == null) {
            return;
        }
        long jNanoTime = System.nanoTime();
        int underrunCount = audioTrack.getUnderrunCount();
        if (underrunCount > this.trimLastUnderruns) {
            mediaClockTrim.onUnderrun(jNanoTime);
            long j = this.lastTrimRecoveryReportNs;
            if (j == 0 || jNanoTime - j >= STATS_WINDOW_NS) {
                this.lastTrimRecoveryReportNs = jNanoTime;
                this.report.invoke("Audio: clock recovery after underrun audioType=" + this.format.getAudioType() + " delta=" + (underrunCount - this.trimLastUnderruns));
            }
        }
        this.trimLastUnderruns = underrunCount;
        MediaPacketLagGuard mediaPacketLagGuard = this.mediaLagGuard;
        long jFpQueuedFrames = ((mediaPacketLagGuard != null ? mediaPacketLagGuard.fpQueuedFrames(this.queue, this.newestRtpSample, new PropertyReference1Impl() { // from class: com.shilapi.xcertplay.media.AudioRenderer$trimClock$compressedRtpFrames$1
            public Object get(Object obj2) {
                return Integer.valueOf(((AudioRenderer.AudioPacket) obj2).fpFetchSample());
            }
        }) : 0L) * ((long) this.format.getSampleRate())) / ((long) RangesKt.coerceAtLeast(this.format.getRtpClockRate(), 1));
        int i = this.packetsDroppedTotal.get() + this.inputDropped;
        if (i != this.droppedAtLastTrim) {
            this.droppedAtLastTrim = i;
            mediaClockTrim.fpGaugeAgain();
        }
        int playbackHeadPosition = audioTrack.getPlaybackHeadPosition();
        mediaClockTrim.sample(this.bufferProgress.fpOpQueuedBytes(playbackHeadPosition) / ((long) this.frameBytes), jNanoTime, jFpQueuedFrames, playbackHeadPosition != this.headAtPlaybackStart, fpQueuedSliceNsSince(mediaClockTrim.getLastSampleNs(), jNanoTime));
        Integer numFpFreqDue = mediaClockTrim.fpFreqDue(jNanoTime);
        if (numFpFreqDue != null) {
            int iIntValue = numFpFreqDue.intValue();
            try {
                Result.Companion companion = Result.Companion;
                AudioRenderer audioRenderer = this;
                obj = Result.constructor-impl(Integer.valueOf(audioTrack.setPlaybackRate(iIntValue)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = -1;
            }
            int iIntValue2 = ((Number) obj).intValue();
            if (iIntValue2 != 0) {
                this.clockTrim = null;
                this.report.invoke("Audio: clock trim off audioType=" + this.format.getAudioType() + " rate=" + iIntValue + " result=" + iIntValue2);
            }
        }
    }

    private final double fpQueuedSliceNsSince(long j, long j2) {
        boolean z = true;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.format.getRtpClockRate(), 1);
        double sampleRate = 0.0d;
        if (this.queue.size() < 2) {
            return 0.0d;
        }
        Iterator<AudioPacket> it = this.queue.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = 0;
        while (it.hasNext()) {
            AudioPacket next = it.next();
            int iFpFetchSample = next.fpFetchSample();
            if (z) {
                z = false;
            } else if (next.fpFetchArrivedNs() > j) {
                long jFpFetchSample = (((long) next.fpFetchSample()) - ((long) i)) & 4294967295L;
                if (jFpFetchSample <= iCoerceAtLeast) {
                    sampleRate += ((jFpFetchSample * ((double) this.format.getSampleRate())) / ((double) iCoerceAtLeast)) * (j2 - next.fpFetchArrivedNs());
                }
            }
            i = iFpFetchSample;
        }
        return sampleRate;
    }

    private final void fpMaintainPlaybackRing() {
        int i;
        AudioTrack audioTrack = this.track;
        if (audioTrack == null) {
            return;
        }
        boolean z = this.pendingAacPacket == null && this.queue.isEmpty();
        if (this.bufferProgress.fpOpShouldRebuffer(this.mappedChannel == AudioChannel.MEDIA, this.playbackStarted, audioTrack.getUnderrunCount() > this.underrunsAtPlaybackStart, z, audioTrack.getPlaybackHeadPosition(), ((long) this.startThresholdBytes) / 2)) {
            long jNanoTime = System.nanoTime();
            if (jNanoTime - this.softUnderrunWindowStartNs > SOFT_UNDERRUN_WINDOW_NS) {
                this.softUnderrunWindowStartNs = jNanoTime;
                this.softUnderrunsInWindow = 0;
            }
            if (this.clockTrim != null && (i = this.softUnderrunsInWindow) < 6) {
                this.softUnderrunsInWindow = i + 1;
                this.softUnderrunCount++;
                this.underrunsAtPlaybackStart = audioTrack.getUnderrunCount();
                this.fadeApplied = false;
                int i2 = this.softUnderrunReportCount;
                if (i2 < 5) {
                    this.softUnderrunReportCount = i2 + 1;
                    this.report.invoke("Audio: underrun ridden out audioType=" + this.format.getAudioType() + " count=" + this.softUnderrunCount + " inWindow=" + this.softUnderrunsInWindow);
                    return;
                }
                return;
            }
            audioTrack.pause();
            this.playbackStarted = false;
            this.prebufferBytes = (int) RangesKt.coerceAtMost(this.bufferProgress.fpOpQueuedBytes(audioTrack.getPlaybackHeadPosition()), this.startThresholdBytes);
            this.lastPcmWriteNs = System.nanoTime();
            this.rebufferCount++;
            int i3 = this.rebufferPauseReportCount;
            if (i3 < 5) {
                this.rebufferPauseReportCount = i3 + 1;
                int i4 = this.bytesPerSecond;
                long j = i4 > 0 ? (((long) this.prebufferBytes) * 1000) / ((long) i4) : 0L;
                this.report.invoke("Audio: rebuffer paused audioType=" + this.format.getAudioType() + " rebufferCount=" + this.rebufferCount + " retainedMs=" + j);
            }
        }
        if (this.playbackStarted || this.prebufferBytes <= 0 || !z || System.nanoTime() - this.lastPcmWriteNs < 500000000) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31 && this.prebufferBytes < this.startThresholdBytes) {
            try {
                Result.Companion companion = Result.Companion;
                AudioRenderer audioRenderer = this;
                Result.constructor-impl(Integer.valueOf(audioTrack.setStartThresholdInFrames(RangesKt.coerceIn(this.prebufferBytes / this.frameBytes, 1, RangesKt.coerceAtLeast(audioTrack.getBufferSizeInFrames(), 1)))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        fpLaunchPlayback(audioTrack);
    }

    static /* synthetic */ void logStatsIfDue$default(AudioRenderer audioRenderer, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        audioRenderer.fpTraceStatsIfDue(z);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x067a  */
    private final void fpTraceStatsIfDue(boolean z) {
        Long lValueOf;
        String strName;
        long j;
        int sampleRate;
        String str;
        AudioTrack audioTrack;
        String str2;
        String str3;
        String str4;
        AudioTrack audioTrack2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        Object obj;
        String strJoinToString$default;
        AudioDeviceInfo routedDevice;
        int[] channelMasks;
        String strJoinToString$default2;
        AudioDeviceInfo routedDevice2;
        int[] channelCounts;
        Object obj2;
        AudioDeviceInfo routedDevice3;
        AudioDeviceInfo routedDevice4;
        String str12;
        String str13;
        AudioCodecKind codec;
        AudioDeviceInfo routedDevice5;
        int[] channelCounts2;
        String strJoinToString$default3;
        AudioCodecKind codec2;
        Unit unit;
        AudioDeviceInfo routedDevice6;
        long jNanoTime = System.nanoTime();
        if (this.statsWindowStartNs == 0) {
            this.statsWindowStartNs = jNanoTime;
        }
        if (z || jNanoTime - this.statsWindowStartNs >= STATS_WINDOW_NS) {
            AudioTrack audioTrack3 = this.track;
            int underrunCount = audioTrack3 != null ? audioTrack3.getUnderrunCount() : 0;
            long j2 = this.lastArrivalNs.get();
            AudioTrack audioTrack4 = this.track;
            Long lValueOf2 = audioTrack4 != null ? Long.valueOf(((long) audioTrack4.getPlaybackHeadPosition()) & 4294967295L) : null;
            if (lValueOf2 != null) {
                long jLongValue = lValueOf2.longValue();
                Long l = this.lastPlaybackHeadFrames;
                this.lastPlaybackHeadFrames = Long.valueOf(jLongValue);
                lValueOf = l != null ? Long.valueOf((jLongValue - l.longValue()) & 4294967295L) : null;
            } else {
                lValueOf = null;
            }
            Long lValueOf3 = lValueOf2 != null ? Long.valueOf(RangesKt.coerceAtLeast(this.totalWrittenFrames - lValueOf2.longValue(), 0L)) : null;
            if (this.mappedChannel == AudioChannel.PHONE && this.cachedRouteType == -1) {
                try {
                    Result.Companion companion = Result.Companion;
                    AudioRenderer audioRenderer = this;
                    if (audioTrack4 == 0 || (routedDevice6 = audioTrack4.getRoutedDevice()) == null) {
                        unit = null;
                    } else {
                        fpPatchCachedCourse(routedDevice6);
                        fpAuditCallCourse(routedDevice6);
                        Unit unit2 = Unit.INSTANCE;
                        unit = Unit.INSTANCE;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            if (this.mappedChannel == AudioChannel.PHONE) {
                strName = "CALL";
            } else {
                AudioChannel audioChannel = this.mappedChannel;
                strName = audioChannel != null ? audioChannel.name() : null;
            }
            String audioType = this.format.getAudioType();
            int i = this.cachedRouteType;
            int i2 = this.cachedRouteId;
            AudioCodecKind codec3 = this.format.getCodec();
            int state = audioTrack4 != 0 ? audioTrack4.getState() : -1;
            int playState = audioTrack4 != 0 ? audioTrack4.getPlayState() : -1;
            if (audioTrack4 != 0) {
                sampleRate = audioTrack4.getSampleRate();
                j = j2;
            } else {
                j = j2;
                sampleRate = this.format.getSampleRate();
            }
            int bufferSizeInFrames = audioTrack4 != 0 ? audioTrack4.getBufferSizeInFrames() : -1;
            Long l2 = lValueOf2;
            int andSet = this.packetsReceived.getAndSet(0);
            int andSet2 = this.packetsDropped.getAndSet(0);
            int i3 = underrunCount - this.statsLastUnderruns;
            int size = this.queue.size();
            boolean z3 = this.playbackStarted;
            long andSet3 = this.maxArrivalGapMs.getAndSet(0L);
            long j3 = j == 0 ? -1L : (jNanoTime - j) / 1000000;
            long j4 = this.maxWriteMs;
            long j5 = this.writtenFramesThisWindow;
            long j6 = this.totalWrittenFrames;
            long jLongValue2 = l2 != null ? l2.longValue() : -1L;
            long jLongValue3 = lValueOf != null ? lValueOf.longValue() : -1L;
            long jLongValue4 = lValueOf3 != 0 ? lValueOf3.longValue() : -1L;
            int i4 = this.writeErrorsThisWindow;
            Object obj3 = this.lastWriteErrorCode;
            if (obj3 == null) {
                obj3 = "none";
            }
            Object obj4 = obj3;
            int i5 = this.zeroWritesThisWindow;
            int i6 = this.partialWritesThisWindow;
            int i7 = this.inputDropped;
            int i8 = this.outputBuffers;
            int i9 = this.rebufferCount;
            MediaClockTrim mediaClockTrim = this.clockTrim;
            int rate = mediaClockTrim != null ? mediaClockTrim.getRate() : -1;
            StringBuilder sb = new StringBuilder("audio stats audioType=");
            sb.append(audioType);
            sb.append(" channel=");
            sb.append(strName);
            sb.append(" routeType=");
            sb.append(i);
            sb.append(" routeId=");
            sb.append(i2);
            sb.append(" codec=");
            sb.append(codec3);
            sb.append(" trackState=");
            sb.append(state);
            sb.append(" playState=");
            sb.append(playState);
            sb.append(" sampleRate=");
            sb.append(sampleRate);
            sb.append(" trackBufferFrames=");
            sb.append(bufferSizeInFrames);
            sb.append(" rx=");
            sb.append(andSet);
            sb.append(" dropped=");
            sb.append(andSet2);
            sb.append(" underruns=+");
            sb.append(i3);
            sb.append(" queue=");
            sb.append(size);
            sb.append(" playing=");
            sb.append(z3);
            sb.append(" maxGapMs=");
            sb.append(andSet3);
            sb.append(" sinceRxMs=");
            sb.append(j3);
            sb.append(" maxWriteMs=");
            sb.append(j4);
            String str14 = " writtenFrames=";
            sb.append(" writtenFrames=");
            sb.append(j5);
            sb.append(" totalWrittenFrames=");
            sb.append(j6);
            sb.append(" playbackHeadFrames=");
            sb.append(jLongValue2);
            sb.append(" playbackAdvanceFrames=");
            sb.append(jLongValue3);
            sb.append(" estimatedQueuedFrames=");
            sb.append(jLongValue4);
            sb.append(" writeErrors=");
            sb.append(i4);
            sb.append(" lastWriteError=");
            sb.append(obj4);
            sb.append(" zeroWrites=");
            sb.append(i5);
            sb.append(" partialWrites=");
            sb.append(i6);
            sb.append(" decoderDroppedTotal=");
            sb.append(i7);
            sb.append(" outputBuffersTotal=");
            sb.append(i8);
            sb.append(" rebuffers=");
            sb.append(i9);
            sb.append(" playbackRate=");
            sb.append(rate);
            sb.append(" ended=");
            boolean z4 = z;
            sb.append(z4);
            String string = sb.toString();
            DiagnosticLog.i(STATS_TAG, string);
            this.report.invoke(string);
            if (Intrinsics.areEqual(this.format.getAudioType(), "media") && this.playbackStarted && audioTrack4 != 0) {
                fpTrackMediaBus(audioTrack4);
                AudioOutputCapabilities audioOutputCapabilities = AudioOutputCapabilities.INSTANCE;
                AudioFormat audioFormat = this.apacLiveFormat;
                if (audioFormat == null) {
                    audioFormat = this.format;
                }
                audioTrack = audioTrack4;
                str = " codec=";
                AudioOutputCapabilities.playing$shared$default(audioOutputCapabilities, audioTrack, audioFormat, false, 4, null);
            } else {
                str = " codec=";
                audioTrack = audioTrack4;
            }
            PcmSignalMeter pcmSignalMeter = this.apacSignal;
            if (pcmSignalMeter != null) {
                Function1<String, Unit> function1 = this.report;
                AudioFormat audioFormat2 = this.apacLiveFormat;
                if (audioFormat2 == null || (codec2 = audioFormat2.getCodec()) == null) {
                    codec2 = this.format.getCodec();
                }
                audioTrack2 = audioTrack;
                AudioFormat audioFormat3 = this.apacLiveFormat;
                if (audioFormat3 == null) {
                    audioFormat3 = this.format;
                }
                int channels = audioFormat3.getChannels();
                int channelCount = audioTrack2 != null ? audioTrack2.getChannelCount() : 0;
                AudioFormat audioFormat4 = this.apacLiveFormat;
                int channelMask = audioFormat4 != null ? audioFormat4.getChannelMask() : 0;
                String str15 = this.cachedRouteChannelCounts;
                String str16 = this.cachedRouteChannelMasks;
                int mask = this.outputLayout.getMask();
                String label = this.outputLayout.getLabel();
                int playState2 = audioTrack2 != null ? audioTrack2.getPlayState() : -1;
                long jLongValue5 = lValueOf != null ? lValueOf.longValue() : -1L;
                int i10 = this.writeErrorsThisWindow;
                int i11 = this.apacDecodeCalls;
                long jCoerceAtLeast = this.apacDecodeNanos / ((long) RangesKt.coerceAtLeast(i11, 1));
                long j7 = MediaAudioBuffer.MOST_STABLE_MILLIS;
                long j8 = jCoerceAtLeast / j7;
                long j9 = this.apacDecodeMaxNanos / j7;
                String strFpDrainBrief = pcmSignalMeter.fpDrainBrief();
                StringBuilder sb2 = new StringBuilder("APAC playback: liveCodec=");
                sb2.append(codec2);
                sb2.append(" liveChannels=");
                sb2.append(channels);
                sb2.append(" outputChannels=");
                sb2.append(channelCount);
                sb2.append(" decodedMask=");
                sb2.append(channelMask);
                sb2.append(" routeChannels=");
                sb2.append(str15);
                sb2.append(" routeMasks=");
                sb2.append(str16);
                sb2.append(" outputMask=");
                sb2.append(mask);
                sb2.append(" layout=");
                sb2.append(label);
                sb2.append(" playState=");
                sb2.append(playState2);
                sb2.append(" headAdvance=");
                sb2.append(jLongValue5);
                str2 = " writeErrors=";
                sb2.append(str2);
                sb2.append(i10);
                sb2.append(" decodeCalls=");
                sb2.append(i11);
                sb2.append(" decodeAvgUs=");
                sb2.append(j8);
                sb2.append(" decodeMaxUs=");
                sb2.append(j9);
                str4 = " ";
                sb2.append(str4);
                sb2.append(strFpDrainBrief);
                str3 = " ended=";
                sb2.append(str3);
                z4 = z;
                sb2.append(z4);
                function1.invoke(sb2.toString());
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            } else {
                str2 = " writeErrors=";
                str14 = " writtenFrames=";
                str3 = " ended=";
                str4 = " ";
                audioTrack2 = audioTrack;
            }
            this.apacDecodeCalls = 0;
            this.apacDecodeNanos = 0L;
            this.apacDecodeMaxNanos = 0L;
            PcmSignalMeter pcmSignalMeter2 = this.dolbySignal;
            if (pcmSignalMeter2 != null) {
                Function1<String, Unit> function2 = this.report;
                AudioCodecKind codec4 = this.format.getCodec();
                boolean z5 = this.dolbyInputSyncVerified;
                boolean z6 = this.dolbyJocVerified;
                int i12 = this.pcmChannels;
                int channelCount2 = audioTrack2 != null ? audioTrack2.getChannelCount() : 0;
                int mask2 = this.outputLayout.getMask();
                int playState3 = audioTrack2 != null ? audioTrack2.getPlayState() : -1;
                long jLongValue6 = lValueOf != null ? lValueOf.longValue() : -1L;
                int i13 = this.writeErrorsThisWindow;
                int i14 = this.cachedRouteType;
                int i15 = this.cachedRouteId;
                String str17 = this.cachedRouteChannelCounts;
                String strFpDrainBrief2 = pcmSignalMeter2.fpDrainBrief();
                StringBuilder sb3 = new StringBuilder("Dolby playback: codec=");
                sb3.append(codec4);
                sb3.append(" syncVerified=");
                sb3.append(z5);
                sb3.append(" jocVerified=");
                sb3.append(z6);
                sb3.append(" decodedChannels=");
                sb3.append(i12);
                sb3.append(" outputChannels=");
                sb3.append(channelCount2);
                sb3.append(" outputMask=");
                sb3.append(mask2);
                sb3.append(" playState=");
                sb3.append(playState3);
                sb3.append(" headAdvance=");
                sb3.append(jLongValue6);
                str2 = str2;
                sb3.append(str2);
                sb3.append(i13);
                str8 = " routeType=";
                sb3.append(str8);
                sb3.append(i14);
                str7 = " routeId=";
                sb3.append(str7);
                sb3.append(i15);
                str6 = " routeChannels=";
                sb3.append(str6);
                sb3.append(str17);
                str5 = str4;
                sb3.append(str5);
                sb3.append(strFpDrainBrief2);
                sb3.append(" upmix=false ended=");
                z4 = z;
                sb3.append(z4);
                function2.invoke(sb3.toString());
                Unit unit5 = Unit.INSTANCE;
                Unit unit6 = Unit.INSTANCE;
            } else {
                str5 = str4;
                str6 = " routeChannels=";
                str7 = r8;
                str8 = r4;
            }
            PcmSignalMeter pcmSignalMeter3 = this.multichannelPcmSignal;
            if (pcmSignalMeter3 != null) {
                Function1<String, Unit> function3 = this.report;
                int channels2 = this.format.getChannels();
                int channelMask2 = this.format.getChannelMask();
                int channelCount3 = audioTrack2 != null ? audioTrack2.getChannelCount() : 0;
                str10 = "unknown";
                int mask3 = this.outputLayout.getMask();
                int playState4 = audioTrack2 != null ? audioTrack2.getPlayState() : -1;
                long jLongValue7 = lValueOf != null ? lValueOf.longValue() : -1L;
                int i16 = this.writeErrorsThisWindow;
                String str18 = (audioTrack2 == null || (routedDevice5 = audioTrack2.getRoutedDevice()) == null || (channelCounts2 = routedDevice5.getChannelCounts()) == null || (strJoinToString$default3 = ArraysKt.joinToString$default(channelCounts2, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)) == null) ? str10 : strJoinToString$default3;
                String strFpDrainBrief3 = pcmSignalMeter3.fpDrainBrief();
                StringBuilder sb4 = new StringBuilder("LPCM playback: inputChannels=");
                sb4.append(channels2);
                sb4.append(" inputMask=");
                sb4.append(channelMask2);
                sb4.append(" outputChannels=");
                sb4.append(channelCount3);
                sb4.append(" outputMask=");
                sb4.append(mask3);
                sb4.append(" playState=");
                sb4.append(playState4);
                sb4.append(" headAdvance=");
                sb4.append(jLongValue7);
                sb4.append(str2);
                sb4.append(i16);
                sb4.append(str6);
                sb4.append(str18);
                str9 = str5;
                sb4.append(str9);
                sb4.append(strFpDrainBrief3);
                sb4.append(" upmix=false ended=");
                z2 = z;
                sb4.append(z2);
                function3.invoke(sb4.toString());
                Unit unit7 = Unit.INSTANCE;
                Unit unit8 = Unit.INSTANCE;
            } else {
                str7 = str7;
                str9 = str5;
                z2 = z4;
                str10 = "unknown";
            }
            PcmUpmixerSession pcmUpmixerSession = this.musicSurround;
            if (pcmUpmixerSession == null) {
                pcmUpmixerSession = this.apacStereoUpmixer;
                if (pcmUpmixerSession == null) {
                    pcmUpmixerSession = null;
                } else {
                    AudioFormat audioFormat5 = this.apacLiveFormat;
                    if ((audioFormat5 != null ? audioFormat5.getCodec() : null) != AudioCodecKind.AAC_LC) {
                        AudioFormat audioFormat6 = this.apacLiveFormat;
                        if ((audioFormat6 != null ? audioFormat6.getCodec() : null) != AudioCodecKind.LPCM) {
                            pcmUpmixerSession = null;
                        }
                    }
                }
            }
            if (pcmUpmixerSession != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    AudioRenderer audioRenderer2 = this;
                    Function1<String, Unit> function4 = this.report;
                    String label2 = this.outputLayout.getLabel();
                    int channelCount4 = audioTrack2 != null ? audioTrack2.getChannelCount() : this.outputLayout.getChannels();
                    int mask4 = this.outputLayout.getMask();
                    if (audioTrack2 == null || (routedDevice2 = audioTrack2.getRoutedDevice()) == null || (channelCounts = routedDevice2.getChannelCounts()) == null || (strJoinToString$default = ArraysKt.joinToString$default(channelCounts, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) {
                        strJoinToString$default = str10;
                    }
                    String str19 = (audioTrack2 == null || (routedDevice = audioTrack2.getRoutedDevice()) == null || (channelMasks = routedDevice.getChannelMasks()) == null || (strJoinToString$default2 = ArraysKt.joinToString$default(channelMasks, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) ? str10 : strJoinToString$default2;
                    long j10 = this.totalWrittenFrames;
                    String strDiagnosticSummary = pcmUpmixerSession.diagnosticSummary();
                    StringBuilder sb5 = new StringBuilder("Audio: music surround layout=");
                    sb5.append(label2);
                    sb5.append(" inputChannels=2 outputChannels=");
                    sb5.append(channelCount4);
                    sb5.append(" mask=");
                    sb5.append(mask4);
                    sb5.append(" deviceChannels=");
                    sb5.append(strJoinToString$default);
                    sb5.append(" deviceMasks=");
                    sb5.append(str19);
                    sb5.append(str14);
                    sb5.append(j10);
                    sb5.append(str9);
                    sb5.append(strDiagnosticSummary);
                    str11 = str3;
                    try {
                        sb5.append(str11);
                        sb5.append(z2);
                        function4.invoke(sb5.toString());
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion4 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str11 = str3;
                }
                Result.box-impl(obj);
            } else {
                str11 = str3;
            }
            PcmSignalMeter pcmSignalMeter4 = this.assistantSignal;
            if (pcmSignalMeter4 != null) {
                try {
                    Result.Companion companion5 = Result.Companion;
                    AudioRenderer audioRenderer3 = this;
                    Function1<String, Unit> function5 = this.report;
                    String strFpDrainBrief4 = pcmSignalMeter4.fpDrainBrief();
                    AudioAttributes audioAttributes = this.trackAttributes;
                    function5.invoke("Audio: assistant PCM " + strFpDrainBrief4 + " usage=" + (audioAttributes != null ? Integer.valueOf(audioAttributes.getUsage()) : null) + str8 + ((audioTrack2 == null || (routedDevice4 = audioTrack2.getRoutedDevice()) == null) ? -1 : routedDevice4.getType()) + str7 + ((audioTrack2 == null || (routedDevice3 = audioTrack2.getRoutedDevice()) == null) ? -1 : routedDevice3.getId()) + str11 + z2);
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion6 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th4));
                }
                Result.box-impl(obj2);
            }
            if (this.format.getCodec() != AudioCodecKind.LPCM) {
                if (this.format.getCodec() == AudioCodecKind.APAC) {
                    if (this.apacActiveKind == 3) {
                        str12 = "lpcm-direct";
                    } else {
                        str12 = ApacStreamEnvelope.INSTANCE.isAacKind(this.apacActiveKind) ? "mediacodec-aac" : "jni-apac";
                    }
                } else {
                    str12 = this.softwareOpusDecoder != null ? "software" : "mediacodec";
                }
                int i17 = this.codecWindowOutputs;
                if (i17 > 0 || this.upmixCalls > 0) {
                    long jCoerceAtLeast2 = this.codecOpNanos / ((long) RangesKt.coerceAtLeast(i17, 1));
                    long j11 = MediaAudioBuffer.MOST_STABLE_MILLIS;
                    str13 = " codecAvgUs=" + (jCoerceAtLeast2 / j11) + " codecMaxUs=" + (this.codecOpMaxNanos / j11) + " upmixAvgUs=" + ((this.upmixNanos / ((long) RangesKt.coerceAtLeast(this.upmixCalls, 1))) / j11) + " upmixMaxUs=" + (this.upmixMaxNanos / j11);
                } else {
                    str13 = "";
                }
                String audioType2 = this.format.getAudioType();
                AudioFormat audioFormat7 = this.apacLiveFormat;
                if (audioFormat7 == null || (codec = audioFormat7.getCodec()) == null) {
                    codec = this.format.getCodec();
                }
                Object objFpOpMediaGain = this.audioFocusCoordinator.fpOpMediaGain(audioTrack2);
                if (objFpOpMediaGain == null) {
                    objFpOpMediaGain = "n/a";
                }
                String str20 = "Audio: decoder stats audioType=" + audioType2 + str + codec + " implementation=" + str12 + " mediaGain=" + objFpOpMediaGain + " inputQueuedTotal=" + this.inputQueued + " inputDroppedTotal=" + this.inputDropped + " invalidOpusPacketsTotal=" + this.invalidOpusPackets + " decoderUnavailablePacketsTotal=" + this.decoderUnavailablePackets + " outputBuffersTotal=" + this.outputBuffers + str13 + str11 + z2;
                DiagnosticLog.i(STATS_TAG, str20);
                try {
                    Result.Companion companion7 = Result.Companion;
                    AudioRenderer audioRenderer4 = this;
                    this.report.invoke(str20);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    Result.Companion companion8 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th5));
                }
            }
            this.codecOpNanos = 0L;
            this.codecOpMaxNanos = 0L;
            this.codecWindowOutputs = 0;
            this.upmixCalls = 0;
            this.upmixNanos = 0L;
            this.upmixMaxNanos = 0L;
            this.statsLastUnderruns = underrunCount;
            this.maxWriteMs = 0L;
            this.writtenFramesThisWindow = 0L;
            this.writeErrorsThisWindow = 0;
            this.lastWriteErrorCode = null;
            this.zeroWritesThisWindow = 0;
            this.partialWritesThisWindow = 0;
            this.statsWindowStartNs = jNanoTime;
        }
    }

    private final void reportFailure(Throwable error) {
        try {
            Result.Companion companion = Result.Companion;
            AudioRenderer audioRenderer = this;
            this.report.invoke("Audio: renderer failed api=" + Build.VERSION.SDK_INT + " audioType=" + this.format.getAudioType() + " codec=" + this.format.getCodec() + " stage=" + this.diagnosticStage + " " + MediaFailureSummary.INSTANCE.describe(error));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void fpCommitFadeIn(byte[] bArr, int i, int i2) {
        int iMin = Math.min((i2 - (i2 % 2)) / 2, Math.max(1, this.format.getSampleRate() / 100));
        int i3 = 0;
        while (i3 < iMin) {
            int i4 = (i3 * 2) + i;
            int i5 = i4 + 1;
            i3++;
            int i6 = (int) ((((long) ((bArr[i4] & 255) | (bArr[i5] << 8))) * ((long) i3)) / ((long) iMin));
            bArr[i4] = (byte) i6;
            bArr[i5] = (byte) (i6 >> 8);
        }
    }

    private final void fpOpByteSwapS16Into(byte[] bArr, int i, int i2, byte[] bArr2) {
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2) {
                break;
            }
            int i5 = i + i3;
            bArr2[i3] = bArr[i5 + 1];
            bArr2[i4] = bArr[i5];
            i3 += 2;
        }
        if (i3 < i2) {
            bArr2[i3] = bArr[i + i3];
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009e A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0002, B:6:0x000d, B:7:0x0010, B:9:0x0016, B:10:0x0019, B:12:0x002f, B:13:0x0032, B:15:0x0038, B:17:0x003e, B:19:0x0044, B:29:0x006a, B:35:0x008b, B:36:0x008e, B:37:0x0090, B:38:0x0093, B:39:0x0096, B:41:0x009e, B:42:0x00a3, B:34:0x0081, B:28:0x0061, B:43:0x00a6, B:45:0x00ac, B:16:0x003b, B:31:0x0071, B:21:0x004a, B:23:0x0053, B:25:0x005c), top: B:64:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0002, B:6:0x000d, B:7:0x0010, B:9:0x0016, B:10:0x0019, B:12:0x002f, B:13:0x0032, B:15:0x0038, B:17:0x003e, B:19:0x0044, B:29:0x006a, B:35:0x008b, B:36:0x008e, B:37:0x0090, B:38:0x0093, B:39:0x0096, B:41:0x009e, B:42:0x00a3, B:34:0x0081, B:28:0x0061, B:43:0x00a6, B:45:0x00ac, B:16:0x003b, B:31:0x0071, B:21:0x004a, B:23:0x0053, B:25:0x005c), top: B:64:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final synchronized void release() {
        Unit unit;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener;
        Object obj;
        this.pendingAacPacket = null;
        this.queue.clear();
        SoftwareOpusDecoder softwareOpusDecoder = this.softwareOpusDecoder;
        if (softwareOpusDecoder != null) {
            softwareOpusDecoder.close();
        }
        this.softwareOpusDecoder = null;
        SpatialAudioDecoderSession spatialAudioDecoderSession = this.apacDecoder;
        if (spatialAudioDecoderSession != null) {
            spatialAudioDecoderSession.close();
        }
        this.apacDecoder = null;
        this.apacAacTrimQueue.clear();
        NavigationPlayback.INSTANCE.close$shared(this.navigationPlaybackToken);
        if (!this.format.getSpeechUsesMediaOutput()) {
            abandonAudioFocus();
        }
        MediaCodec mediaCodec = this.codec;
        this.codec = null;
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
        AudioTrack audioTrack = this.track;
        this.track = null;
        if (audioTrack != null) {
            if (this.mappedChannel == AudioChannel.NAVIGATION) {
                try {
                    Result.Companion companion = Result.Companion;
                    AudioRenderer audioRenderer = this;
                    Function1<? super String, Unit> function1 = this.onTrackReleasing;
                    if (function1 != null) {
                        function1.invoke("navigation-track-release");
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                fpShutTrackTrack(audioTrack);
                onRoutingChangedListener = this.routingListener;
                if (onRoutingChangedListener != null) {
                    try {
                        Result.Companion companion3 = Result.Companion;
                        AudioRenderer audioRenderer2 = this;
                        audioTrack.removeOnRoutingChangedListener(onRoutingChangedListener);
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    Result.box-impl(obj);
                }
                this.routingListener = null;
                try {
                    audioTrack.pause();
                } catch (Exception unused3) {
                }
                try {
                    audioTrack.flush();
                } catch (Exception unused4) {
                }
                if (this.format.getSpeechUsesMediaOutput()) {
                    this.audioFocusCoordinator.release(audioTrack);
                }
                try {
                    audioTrack.release();
                } catch (Exception unused5) {
                }
                if (this.mappedChannel == AudioChannel.NAVIGATION) {
                    this.navigationFocusPlayback = false;
                    this.onNavigationPlaybackEnded.invoke();
                }
            } else {
                fpShutTrackTrack(audioTrack);
                onRoutingChangedListener = this.routingListener;
                if (onRoutingChangedListener != null) {
                    Result.Companion companion5 = Result.Companion;
                    AudioRenderer audioRenderer3 = this;
                    audioTrack.removeOnRoutingChangedListener(onRoutingChangedListener);
                    obj = Result.constructor-impl(Unit.INSTANCE);
                    Result.box-impl(obj);
                }
                this.routingListener = null;
                audioTrack.pause();
                audioTrack.flush();
                if (this.format.getSpeechUsesMediaOutput()) {
                    this.audioFocusCoordinator.release(audioTrack);
                }
                audioTrack.release();
                if (this.mappedChannel == AudioChannel.NAVIGATION) {
                    this.navigationFocusPlayback = false;
                    this.onNavigationPlaybackEnded.invoke();
                }
            }
        } else if (this.mappedChannel == AudioChannel.NAVIGATION) {
            this.navigationFocusPlayback = false;
            this.onNavigationPlaybackEnded.invoke();
        }
        throw th;
    }

    /* JADX INFO: compiled from: AudioRenderer.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u0011\n\u0002\b\u000e\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0)¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u000e\u0010-\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioRenderer$Companion;", "", "<init>", "()V", "MAIN_MEDIA_STREAMS", "", "", "getMAIN_MEDIA_STREAMS", "()Ljava/util/Set;", "NEXT_GENERATION", "Ljava/util/concurrent/atomic/AtomicLong;", "getNEXT_GENERATION", "()Ljava/util/concurrent/atomic/AtomicLong;", "TAG", "", "AAC_OBJECT_TYPE_LC", "OPUS_CODEC_DELAY_NANOS", "", "OPUS_SEEK_PRE_ROLL_NANOS", "INPUT_TIMEOUT_US", "AAC_PIPELINE_BATCH", "AUDIO_INPUT_WAIT_NS", "AUDIO_POLL_MILLIS", "BUFFER_TAIL_WAIT_NS", "ASSISTANT_START_MS", "ASSISTANT_VOICE_PEAK_MIN", "NAVIGATION_AUDIBLE_PEAK_MIN", "ASSISTANT_WRITE_WAIT_NS", "MUSIC_WRITE_WAIT_NS", "ASSISTANT_DRAIN_TIMEOUT_NS", "ASSISTANT_DECODER_TAIL_NS", "MEDIA_SPEECH_HANDOFF_TAIL_NS", "MAX_QUEUED_PACKETS", "PREBUFFER_WRITE_CHUNK_BYTES", "STATS_TAG", "STATS_WINDOW_NS", "DECODED_BUFFER_LOG_INTERVAL", "MAX_REBUFFER_REPORTS", "MAX_DEAD_TRACK_RECOVERIES", "DEAD_TRACK_RECOVERY_COOLDOWN_NS", "SOFTWARE_AAC_DECODERS", "", "getSOFTWARE_AAC_DECODERS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "SOFT_UNDERRUN_LIMIT", "MEDIA_MIN_FIFO_MS", "REALTIME_BURST_MIN_START_MS", "REALTIME_BURST_MIN_FIFO_MS", "REALTIME_BURST_MIN_TARGET_MS", "SOFT_UNDERRUN_WINDOW_NS", "MAX_QUEUE_FULL_REPORTS", "REALTIME_HAL_LATENCY_MS", "BUFFERED_HAL_LATENCY_MS", "MAX_MEDIA_LATENCY_MS", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<Integer> fpFetchStreams() {
            return AudioRenderer.MAIN_MEDIA_STREAMS;
        }

        public final AtomicLong fpFetchGeneration() {
            return AudioRenderer.NEXT_GENERATION;
        }

        public final String[] fpFetchDecoders() {
            return AudioRenderer.SOFTWARE_AAC_DECODERS;
        }
    }
}
