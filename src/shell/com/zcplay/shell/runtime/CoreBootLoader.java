package com.zcplay.shell.runtime;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.text.util.LocalePreferences;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.zcplay.plugin.sdk.EncryptedExtensionVault;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.ZkExtensionPlugin;
import com.zcplay.shell.api.LanTransferHandle;
import com.zcplay.shell.api.LanTransferSessionInfo;
import com.zcplay.shell.api.LoadedModuleHandle;
import com.zcplay.shell.api.ModuleDescriptor;
import com.zcplay.shell.api.ModuleInstallResult;
import com.zcplay.shell.api.ModuleSlotStatus;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CoreBootLoader.kt */
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002Þ\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u00105\u001a\u0004\u0018\u00010\u00052\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u001fJ\u0016\u0010G\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u0014JR\u0010J\u001a\u00020B2$\u0010K\u001a \u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0?2$\u0010L\u001a \u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020B0?J~\u0010M\u001a\u00020B2$\u0010K\u001a \u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0?2\u001e\u0010N\u001a\u001a\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f0D20\u0010L\u001a,\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020B0FJ\u001d\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u0005H\u0000¢\u0006\u0002\bTJ \u0010U\u001a\u00020\u001f2\u0006\u0010V\u001a\u00020@2\u0006\u0010W\u001a\u00020P2\u0006\u0010X\u001a\u00020\u0005H\u0002J\u0010\u0010Y\u001a\u00020B2\u0006\u0010Z\u001a\u00020[H\u0002J\u0016\u0010\\\u001a\u00020]2\u0006\u0010V\u001a\u00020@2\u0006\u0010^\u001a\u00020_J;\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u00052\u0006\u0010b\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020\u001f2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u001f0eH\u0000¢\u0006\u0002\bfJ\u000e\u0010g\u001a\u00020\u001f2\u0006\u00106\u001a\u00020\u0005J\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050=J\u0016\u0010j\u001a\u00020\u00162\u0006\u0010k\u001a\u00020\u00162\u0006\u0010l\u001a\u00020mJ/\u0010n\u001a\u00020\u001f2\u0006\u0010o\u001a\u00020\u000e2\b\u0010p\u001a\u0004\u0018\u00010\u00052\u0006\u0010q\u001a\u00020\u00142\u0006\u0010r\u001a\u00020\u001fH\u0000¢\u0006\u0002\bsJ \u0010t\u001a\u00020\u001f2\u0006\u0010o\u001a\u00020\u000e2\u0006\u0010u\u001a\u00020\u00162\u0006\u0010v\u001a\u00020mH\u0002J\f\u0010w\u001a\b\u0012\u0004\u0012\u00020x0\u0010J\u0006\u0010y\u001a\u00020zJ\u0006\u0010{\u001a\u00020|J\u000e\u0010}\u001a\u00020B2\u0006\u0010~\u001a\u00020|J!\u0010\u007f\u001a\u00020B2\u0007\u0010\u0080\u0001\u001a\u00020\u00052\u0007\u0010\u0081\u0001\u001a\u00020\u00052\u0007\u0010\u0082\u0001\u001a\u00020\u0005J\u001d\u0010\u0083\u0001\u001a\u00020B2\u0007\u0010\u0084\u0001\u001a\u00020\f2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0005H\u0002J\u0007\u0010\u0086\u0001\u001a\u00020BJ\u000f\u0010\u0087\u0001\u001a\u00020B2\u0006\u0010V\u001a\u00020@J\u0007\u0010\u0088\u0001\u001a\u00020\u001fJ\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010xJ\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010[J\u0007\u0010\u008b\u0001\u001a\u00020\u0005J\u0007\u0010\u008c\u0001\u001a\u00020\u001fJ\u0007\u0010\u008d\u0001\u001a\u00020\u001fJ(\u0010\u008e\u0001\u001a\u00030\u008f\u00012\b\u0010\u0090\u0001\u001a\u00030\u0091\u00012\u0007\u0010\u0092\u0001\u001a\u00020\u00052\u000b\b\u0002\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0005J\u0007\u0010\u0094\u0001\u001a\u00020\u001fJ4\u0010\u0095\u0001\u001a\u00030\u0096\u00012\t\b\u0002\u0010\u0097\u0001\u001a\u00020&2\u001f\b\u0002\u0010\u0098\u0001\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030\u008f\u0001\u0012\u0004\u0012\u00020B\u0018\u00010\u0099\u0001J]\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0\u009b\u00012\u0006\u0010V\u001a\u00020@2\u0007\u0010\u009c\u0001\u001a\u00020\u00052\u0007\u0010\u009d\u0001\u001a\u00020\u00052\u0007\u0010\u009e\u0001\u001a\u00020_2\n\b\u0002\u0010\u009f\u0001\u001a\u00030 \u00012\n\b\u0002\u0010¡\u0001\u001a\u00030¢\u00012\t\b\u0002\u0010£\u0001\u001a\u00020\u001f¢\u0006\u0006\b¤\u0001\u0010¥\u0001JT\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010V\u001a\u00020@2\u0007\u0010\u009d\u0001\u001a\u00020\u00052\n\b\u0002\u0010\u009f\u0001\u001a\u00030 \u00012\n\b\u0002\u0010¡\u0001\u001a\u00030¢\u00012\u001c\b\u0002\u0010§\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001f0\u0099\u0001J\u000f\u0010ª\u0001\u001a\u00020B2\u0006\u00106\u001a\u00020\u0005J>\u0010«\u0001\u001a\u00020B2\u0007\u0010¬\u0001\u001a\u00020@2\u0007\u0010\u00ad\u0001\u001a\u00020\u00052\u000e\u0010®\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050¯\u00012\u0013\u0010U\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f0°\u0001Jo\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010V\u001a\u00020@2\u0007\u0010\u009d\u0001\u001a\u00020\u00052\b\u0010\u009f\u0001\u001a\u00030 \u00012\b\u0010¡\u0001\u001a\u00030¢\u00012\u001a\u0010§\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001f0\u0099\u00012\u0014\u0010²\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f0°\u00012\u0007\u0010³\u0001\u001a\u00020\u001fH\u0002J)\u0010´\u0001\u001a\u00020B2\u0006\u0010V\u001a\u00020@2\u0007\u0010\u009c\u0001\u001a\u00020\u00052\u0007\u0010µ\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0003\b¶\u0001J*\u0010·\u0001\u001a\u00020B2\u0007\u0010¸\u0001\u001a\u00020\u00142\u0007\u0010\u009c\u0001\u001a\u00020\u00052\u0007\u0010µ\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0003\b¹\u0001J\u0011\u0010º\u0001\u001a\u00020B2\u0006\u0010V\u001a\u00020@H\u0002J!\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010V\u001a\u00020@2\n\b\u0002\u0010\u009f\u0001\u001a\u00030 \u0001J[\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010V\u001a\u00020@2\b\u0010\u009f\u0001\u001a\u00030 \u00012 \u0010½\u0001\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0e0¾\u0001012\u0016\b\u0002\u0010²\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f0°\u0001H\u0002J\u0018\u0010¿\u0001\u001a\u00020B2\u0006\u0010V\u001a\u00020@2\u0007\u0010\u009c\u0001\u001a\u00020\u0005J)\u0010À\u0001\u001a\u00030Á\u00012\u0006\u0010V\u001a\u00020@2\u0006\u00106\u001a\u00020\u00052\u0006\u0010^\u001a\u00020_2\u0007\u0010Â\u0001\u001a\u00020\u0014J#\u0010Ä\u0001\u001a\u00020B2\u0006\u0010V\u001a\u00020@2\b\u0010Å\u0001\u001a\u00030Á\u00012\b\u0010Æ\u0001\u001a\u00030Ç\u0001J\u0017\u0010È\u0001\u001a\u0004\u0018\u00010\u001f2\u0006\u00106\u001a\u00020\u0005¢\u0006\u0003\u0010É\u0001J\u000f\u0010Ê\u0001\u001a\u00020B2\u0006\u00106\u001a\u00020\u0005J\u001c\u0010Ë\u0001\u001a\u00020\u00052\u0007\u0010Ì\u0001\u001a\u00020\u001b2\b\u0010\u009f\u0001\u001a\u00030 \u0001H\u0002J\u0013\u0010Í\u0001\u001a\u00030Î\u00012\u0007\u0010Ì\u0001\u001a\u00020\u001bH\u0002J\u0013\u0010Ï\u0001\u001a\u00030Ç\u00012\u0007\u0010Ð\u0001\u001a\u00020_H\u0002J\u0012\u0010Ñ\u0001\u001a\u00020\u00052\u0007\u0010\u009e\u0001\u001a\u00020_H\u0002J\u001e\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010Ó\u0001\u001a\u00020\u00052\n\b\u0002\u0010Ô\u0001\u001a\u00030Õ\u0001J\u0012\u0010Ö\u0001\u001a\u0004\u0018\u00010\u00142\u0007\u0010×\u0001\u001a\u00020\u0005J\u000f\u0010Ø\u0001\u001a\u00020\u00052\u0006\u0010V\u001a\u00020@J\u001e\u0010Ù\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050=2\u0007\u0010Ú\u0001\u001a\u00020\u0014H\u0002J\u0010\u0010Û\u0001\u001a\u00030 \u00012\u0006\u0010V\u001a\u00020@J\u000f\u0010Ü\u0001\u001a\u00020B2\u0006\u0010V\u001a\u00020@J\u0007\u0010Ý\u0001\u001a\u00020BR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u001e\u0010#\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001e\u0010'\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020&@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0010\u0010,\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b01X\u0082\u0004¢\u0006\u0002\n\u0000R&\u00102\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050403X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000503X\u0082\u0004¢\u0006\u0002\n\u0000RN\u00109\u001aB\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n ;*\u0004\u0018\u00010\u001f0\u001f ;* \u0012\f\u0012\n ;*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n ;*\u0004\u0018\u00010\u001f0\u001f\u0018\u00010:0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050=X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010>\u001a\"\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010A\u001a\"\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020B\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010C\u001a\u001c\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R:\u0010E\u001a.\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020B\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010i\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050=03X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010¨\u0001\u001a\u000b\u0012\u0004\u0012\u00020B\u0018\u00010©\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010Ã\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b01X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006ß\u0001"}, d2 = {"Lcom/zcplay/shell/runtime/CoreBootLoader;", "", "<init>", "()V", "SHELL_STORAGE_DIR", "", "EXT_NATIVE_CACHE_DIR", "verifier", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier;", "getVerifier", "()Lcom/zcplay/shell/runtime/ZkModSignatureVerifier;", "slotStore", "Lcom/zcplay/shell/runtime/AtomicSlotStore;", "foundationSlots", "Lcom/zcplay/shell/runtime/FoundationSlots;", "bootedFoundation", "", "Lcom/zcplay/shell/runtime/FoundationSlots$Slot;", "bootedFoundationReleaseSha256", "runtimeRootDir", "Ljava/io/File;", "shellClassLoader", "Ljava/lang/ClassLoader;", "value", "coreClassLoader", "getCoreClassLoader", "()Ljava/lang/ClassLoader;", "Lcom/zcplay/shell/api/LoadedModuleHandle;", "activeCoreHandle", "getActiveCoreHandle", "()Lcom/zcplay/shell/api/LoadedModuleHandle;", "", "isCoreReady", "()Z", "isInSafeMode", "safeModeReason", "getSafeModeReason", "()Ljava/lang/String;", "", "bundledCoreVersionCode", "getBundledCoreVersionCode", "()I", "allowBundledExtensions", "getAllowBundledExtensions", "lastSourceApkPath", "lastHostNativeLibDir", "bootstrapped", "healthCheckScheduled", "activeExtensions", "", "extensionNames", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/Pair;", "extensionDisplayName", TtmlNode.ATTR_ID, LocalePreferences.CalendarType.CHINESE, "lastExtensionRestoreErrors", "processLoadedExtDirs", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "builtInExtensionIds", "", "accessCheck", "Lkotlin/Function4;", "Landroid/content/Context;", "stageBinding", "", "offlineCheck", "Lkotlin/Function3;", "stageV2", "Lkotlin/Function6;", "commitExtensionFile", "source", "target", "bindExtensionPolicy", "check", "stage", "bindExtensionPolicyV2", "offline", "identify", "Lcom/zcplay/shell/runtime/ExtensionIdentity;", "archive", "Lcom/zcplay/shell/runtime/DualEngineClassLoader$CheckedArchive;", "requested", "identify$shell_runtime", "permitted", "context", "identity", "sha", "checkDependencies", "descriptor", "Lcom/zcplay/shell/api/ModuleDescriptor;", "inspectExtension", "Lcom/zcplay/shell/runtime/ExtensionImportInfo;", "raw", "", "checkExtensionAccess", "module", "trial", "builtIn", "verify", "Lkotlin/Function0;", "checkExtensionAccess$shell_runtime", "isBuiltIn", "extensionRestoreErrors", "coreStringsCache", "bootstrapClassLoader", "baseClassLoader", "aInfo", "Landroid/content/pm/ApplicationInfo;", "seedBundledFoundation", "foundation", "apkPath", "workingDir", "useCachedResult", "seedBundledFoundation$shell_runtime", "tryBootFoundation", "parent", "info", "foundationStatus", "Lcom/zcplay/shell/api/ModuleSlotStatus;", "foundationInventory", "Lorg/json/JSONObject;", "foundationRemoteReceipts", "Lorg/json/JSONArray;", "acknowledgeFoundationReceipts", "delivered", "recordFoundationUpdateFailure", "attempt", NotificationCompat.CATEGORY_STATUS, "detail", "maybeSeedBundledCore", "store", "sourceApkPath", "markBootHealthy", "refreshBundledExtensionsFlag", "recordUnhandledCrash", "coreStatus", "activeCoreDescriptor", "activeCoreSha256", "hasBundledCore", "resetCorePackage", "installCorePackage", "Lcom/zcplay/shell/api/ModuleInstallResult;", "stream", "Ljava/io/InputStream;", "sourceLabel", "expectedSha256", "rollbackCore", "startCoreLanTransferServer", "Lcom/zcplay/shell/api/LanTransferHandle;", "preferredPort", "onCompleted", "Lkotlin/Function2;", "installAndLoadExtensionBytes", "Lkotlin/Result;", "extensionId", "deviceFingerprint", "rawZkModBytes", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "keyProvider", "Lcom/zcplay/plugin/sdk/EncryptedExtensionVault$VaultKeyProvider;", "sealToVault", "installAndLoadExtensionBytes-bMdYcbs", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[BLcom/zcplay/plugin/sdk/PluginRuntimeHost;Lcom/zcplay/plugin/sdk/EncryptedExtensionVault$VaultKeyProvider;Z)Ljava/lang/Object;", "loadAllSealedExtensions", "canLoad", "deferredExtensions", "Ljava/util/concurrent/FutureTask;", "awaitExtension", "startLocalExtensions", "app", "fingerprint", "defer", "", "Lkotlin/Function1;", "restoreSelected", "selected", "prune", "pruneStaleExtensionCacheDirs", "activeDir", "pruneStaleExtensionCacheDirs$shell_runtime", "pruneStaleExtensionCacheDirsInRoot", "cacheRootDir", "pruneStaleExtensionCacheDirsInRoot$shell_runtime", "pruneAllStaleExtensionCacheDirs", "bootstrapSelfBundledExtensions", "restoreAvailableExtensions", "sources", "", "removeExtension", "prepareTrial", "Lcom/zcplay/shell/runtime/CoreBootLoader$TrialCandidate;", "dir", "trialHandles", "attachTrial", "candidate", "deadline", "", "cinemaPlaybackActive", "(Ljava/lang/String;)Ljava/lang/Boolean;", "releaseTrial", "instantiateAndRegisterPlugin", "handle", "instantiatePlugin", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "manifestCode", "bytes", "resolveCanonicalExtensionIdHint", "coreStringOverride", "key", "locale", "Ljava/util/Locale;", "coreAssetFile", "relativePath", "adbHelperClasspath", "loadStringJson", "file", "defaultPluginHost", "requestProcessRestart", "resetForTest", "TrialCandidate", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CoreBootLoader {
    private static final String EXT_NATIVE_CACHE_DIR = "zcplay_ext_native_cache";
    private static final String SHELL_STORAGE_DIR = "zcplay_core_shell";
    private static volatile Function4<? super Context, ? super String, ? super String, ? super Boolean, Boolean> accessCheck;
    private static volatile LoadedModuleHandle activeCoreHandle;
    private static volatile boolean allowBundledExtensions;
    private static volatile boolean bootstrapped;
    private static volatile int bundledCoreVersionCode;
    private static volatile ClassLoader coreClassLoader;
    private static volatile FutureTask<Unit> deferredExtensions;
    private static FoundationSlots foundationSlots;
    private static boolean healthCheckScheduled;
    private static volatile boolean isCoreReady;
    private static volatile boolean isInSafeMode;
    private static volatile String lastHostNativeLibDir;
    private static volatile String lastSourceApkPath;
    private static Function3<? super Context, ? super String, ? super String, Boolean> offlineCheck;
    private static volatile File runtimeRootDir;
    private static volatile ClassLoader shellClassLoader;
    private static volatile AtomicSlotStore slotStore;
    private static volatile Function4<? super Context, ? super String, ? super String, ? super File, Unit> stageBinding;
    private static Function6<? super Context, ? super String, ? super String, ? super File, ? super Boolean, ? super Boolean, Unit> stageV2;
    public static final CoreBootLoader INSTANCE = new CoreBootLoader();
    private static final ZkModSignatureVerifier verifier = ZCarPlayShellConfig.INSTANCE.createPinnedVerifier();
    private static volatile List<FoundationSlots.Slot> bootedFoundation = CollectionsKt.emptyList();
    private static volatile String bootedFoundationReleaseSha256 = "";
    private static volatile String safeModeReason = "";
    private static final Map<String, LoadedModuleHandle> activeExtensions = new LinkedHashMap();
    private static final ConcurrentHashMap<String, Pair<String, String>> extensionNames = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, String> lastExtensionRestoreErrors = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap.KeySetView<String, Boolean> processLoadedExtDirs = ConcurrentHashMap.newKeySet();
    private static final Map<String, String> builtInExtensionIds = MapsKt.mapOf(TuplesKt.to("ext-spatial-dolby", "spatial_audio_dolby"), TuplesKt.to("ext-surround-upmix", "music_surround_upmix"), TuplesKt.to("ext-streaming-mirror", "streaming_mirror"), TuplesKt.to("ext-vehicle-telemetry", "vehicle_telemetry_gps"), TuplesKt.to("ext-secondary-cast", "secondary_cast"), TuplesKt.to("ext-car-dsp-eq", "car_dsp_eq"), TuplesKt.to("ext-airplay-cinema", "airplay_cinema"), TuplesKt.to("ext-performance", "performance_test"), TuplesKt.to("ext-blind-spot", "blind_spot_assist"), TuplesKt.to("ext-megaphone", "megaphone"));
    private static final ConcurrentHashMap<String, Map<String, String>> coreStringsCache = new ConcurrentHashMap<>();
    private static final Map<String, LoadedModuleHandle> trialHandles = new LinkedHashMap();

    static final boolean checkExtensionAccess$lambda$10() {
        return false;
    }

    static final boolean loadAllSealedExtensions$lambda$64(String str, File file) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(file, "<unused var>");
        return true;
    }

    static final boolean loadAllSealedExtensions$lambda$65(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    static final boolean prepareTrial$lambda$104() {
        return false;
    }

    static final boolean restoreAvailableExtensions$lambda$78(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    private CoreBootLoader() {
    }

    public final ZkModSignatureVerifier getVerifier() {
        return verifier;
    }

    public final ClassLoader getCoreClassLoader() {
        return coreClassLoader;
    }

    public final LoadedModuleHandle getActiveCoreHandle() {
        return activeCoreHandle;
    }

    public final boolean isCoreReady() {
        return isCoreReady;
    }

    public final boolean isInSafeMode() {
        return isInSafeMode;
    }

    public final String getSafeModeReason() {
        return safeModeReason;
    }

    public final int getBundledCoreVersionCode() {
        return bundledCoreVersionCode;
    }

    public final boolean getAllowBundledExtensions() {
        return allowBundledExtensions;
    }

    public final String extensionDisplayName(String id, boolean chinese) {
        Intrinsics.checkNotNullParameter(id, "id");
        Pair<String, String> pair = extensionNames.get(id);
        if (pair == null) {
            return null;
        }
        String first = chinese ? pair.getFirst() : pair.getSecond();
        if (StringsKt.isBlank(first) || Intrinsics.areEqual(first, id)) {
            return null;
        }
        return first;
    }

    public final boolean commitExtensionFile(File source, File target) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        if (source.renameTo(target)) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 26 || !target.isFile()) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootLoader coreBootLoader = this;
            Files.move(source.toPath(), target.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            objM511constructorimpl = Result.m511constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = false;
        }
        return ((Boolean) objM511constructorimpl).booleanValue();
    }

    public final synchronized void bindExtensionPolicy(Function4<? super Context, ? super String, ? super String, ? super Boolean, Boolean> check, Function4<? super Context, ? super String, ? super String, ? super File, Unit> stage) {
        Intrinsics.checkNotNullParameter(check, "check");
        Intrinsics.checkNotNullParameter(stage, "stage");
        accessCheck = check;
        stageBinding = stage;
        offlineCheck = null;
        stageV2 = null;
    }

    public final synchronized void bindExtensionPolicyV2(Function4<? super Context, ? super String, ? super String, ? super Boolean, Boolean> check, Function3<? super Context, ? super String, ? super String, Boolean> offline, Function6<? super Context, ? super String, ? super String, ? super File, ? super Boolean, ? super Boolean, Unit> stage) {
        Intrinsics.checkNotNullParameter(check, "check");
        Intrinsics.checkNotNullParameter(offline, "offline");
        Intrinsics.checkNotNullParameter(stage, "stage");
        accessCheck = check;
        stageBinding = null;
        offlineCheck = offline;
        stageV2 = stage;
    }

    public final ExtensionIdentity identify$shell_runtime(DualEngineClassLoader.CheckedArchive archive, String requested) {
        Intrinsics.checkNotNullParameter(archive, "archive");
        Intrinsics.checkNotNullParameter(requested, "requested");
        ExtensionIdentity extensionIdentityResolve = ExtensionIdentity.INSTANCE.resolve(archive.getDescriptor(), new JSONObject(new String(archive.getManifestBytes(), Charsets.UTF_8)), builtInExtensionIds);
        String str = requested;
        if (StringsKt.isBlank(str) || Intrinsics.areEqual(StringsKt.trim((CharSequence) str).toString(), extensionIdentityResolve.getId())) {
            return extensionIdentityResolve;
        }
        throw new IllegalArgumentException("extension-identity-mismatch".toString());
    }

    private final boolean permitted(final Context context, final ExtensionIdentity identity, final String sha) {
        return identity.permits(isBuiltIn(identity.getId()), false, new Function0() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CoreBootLoader.permitted$lambda$3(context, identity, sha));
            }
        }, new Function0() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CoreBootLoader.permitted$lambda$4(context, identity, sha));
            }
        });
    }

    static final boolean permitted$lambda$3(Context context, ExtensionIdentity extensionIdentity, String str) {
        Function4<? super Context, ? super String, ? super String, ? super Boolean, Boolean> function4 = accessCheck;
        return function4 != null && function4.invoke(context, extensionIdentity.getId(), str, false).booleanValue();
    }

    static final boolean permitted$lambda$4(Context context, ExtensionIdentity extensionIdentity, String str) {
        Function3<? super Context, ? super String, ? super String, Boolean> function3 = offlineCheck;
        return function3 != null && function3.invoke(context, extensionIdentity.getId(), str).booleanValue();
    }

    private final void fpAuditDependencies(ModuleDescriptor moduleDescriptor) {
        ModuleDescriptor descriptor;
        List<FoundationSlots.Slot> list = bootedFoundation;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (FoundationSlots.Slot slot : list) {
            Pair pair = TuplesKt.to(slot.getDescriptor().getId(), Integer.valueOf(slot.getDescriptor().getVersionCode()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        LoadedModuleHandle loadedModuleHandle = activeCoreHandle;
        if (loadedModuleHandle != null && (descriptor = loadedModuleHandle.getDescriptor()) != null) {
            mutableMap.put(descriptor.getId(), Integer.valueOf(descriptor.getVersionCode()));
        }
        for (LoadedModuleHandle loadedModuleHandle2 : activeExtensions.values()) {
            mutableMap.put(loadedModuleHandle2.getDescriptor().getId(), Integer.valueOf(loadedModuleHandle2.getDescriptor().getVersionCode()));
        }
        for (Map.Entry<String, Integer> entry : moduleDescriptor.getDependsOn().entrySet()) {
            String key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            Integer num = (Integer) mutableMap.get(key);
            if ((num != null ? num.intValue() : 0) < iIntValue) {
                throw new MissingExtensionDependency(key, iIntValue);
            }
        }
    }

    public final synchronized ExtensionImportInfo inspectExtension(Context context, byte[] raw) {
        DualEngineClassLoader.CheckedArchive checkedArchiveVerifyArchive$shell_runtime;
        ExtensionIdentity extensionIdentityIdentify$shell_runtime;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(raw, "raw");
        checkedArchiveVerifyArchive$shell_runtime = DualEngineClassLoader.INSTANCE.verifyArchive$shell_runtime(raw, verifier);
        extensionIdentityIdentify$shell_runtime = identify$shell_runtime(checkedArchiveVerifyArchive$shell_runtime, "");
        return new ExtensionImportInfo(extensionIdentityIdentify$shell_runtime.getId(), extensionIdentityIdentify$shell_runtime.getName(), extensionIdentityIdentify$shell_runtime.getNameEn(), checkedArchiveVerifyArchive$shell_runtime.getDescriptor().getVersion(), extensionIdentityIdentify$shell_runtime.getFree(), isBuiltIn(extensionIdentityIdentify$shell_runtime.getId()), permitted(context, extensionIdentityIdentify$shell_runtime, ZkModSignatureVerifier.INSTANCE.sha256Hex(raw)), checkedArchiveVerifyArchive$shell_runtime.getDescriptor().getId(), checkedArchiveVerifyArchive$shell_runtime.getDescriptor().getDependsOn());
    }

    public final void checkExtensionAccess$shell_runtime(String module, String id, boolean trial, boolean builtIn, Function0<Boolean> verify) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(verify, "verify");
        if (!Intrinsics.areEqual(builtInExtensionIds.get(module), id)) {
            throw new IllegalArgumentException("extension-identity-mismatch".toString());
        }
        if (!new ExtensionIdentity(id, Intrinsics.areEqual(id, "performance_test"), false, id, id).permits(builtIn, trial, verify, new Function0() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CoreBootLoader.checkExtensionAccess$lambda$10());
            }
        })) {
            throw new IllegalArgumentException("extension-license-required".toString());
        }
    }

    public final boolean isBuiltIn(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return allowBundledExtensions && builtInExtensionIds.values().contains(id);
    }

    public final Map<String, String> extensionRestoreErrors() {
        return MapsKt.toMap(lastExtensionRestoreErrors);
    }

    public final synchronized ClassLoader bootstrapClassLoader(ClassLoader baseClassLoader, ApplicationInfo aInfo) {
        ClassLoader classLoader;
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(baseClassLoader, "baseClassLoader");
        Intrinsics.checkNotNullParameter(aInfo, "aInfo");
        if (bootstrapped) {
            ClassLoader classLoader2 = coreClassLoader;
            if (classLoader2 == null) {
                classLoader2 = baseClassLoader;
            }
            return classLoader2;
        }
        bootstrapped = true;
        shellClassLoader = baseClassLoader;
        lastSourceApkPath = aInfo.sourceDir;
        lastHostNativeLibDir = aInfo.nativeLibraryDir;
        allowBundledExtensions = ZCarPlayShellConfig.INSTANCE.allowBundledExtensions(aInfo);
        File file = new File(aInfo.dataDir, "no_backup");
        file.mkdirs();
        File file2 = new File(file, SHELL_STORAGE_DIR);
        file2.mkdirs();
        runtimeRootDir = file2;
        AtomicSlotStore atomicSlotStore = new AtomicSlotStore(file2);
        slotStore = atomicSlotStore;
        FoundationSlots foundationSlots2 = new FoundationSlots(file2);
        foundationSlots = foundationSlots2;
        boolean zBootstrapClassLoader$prepareBundledFoundation = bootstrapClassLoader$prepareBundledFoundation(foundationSlots2, aInfo, file2, true);
        if (fpAttemptBootFoundation(foundationSlots2, baseClassLoader, aInfo)) {
            ClassLoader classLoader3 = coreClassLoader;
            if (classLoader3 == null) {
                classLoader3 = baseClassLoader;
            }
            return classLoader3;
        }
        if (zBootstrapClassLoader$prepareBundledFoundation) {
            bootstrapClassLoader$prepareBundledFoundation(foundationSlots2, aInfo, file2, false);
            if (fpAttemptBootFoundation(foundationSlots2, baseClassLoader, aInfo)) {
                ClassLoader classLoader4 = coreClassLoader;
                if (classLoader4 == null) {
                    classLoader4 = baseClassLoader;
                }
                return classLoader4;
            }
        }
        fpMaybeSeedBundledEngine(atomicSlotStore, aInfo.sourceDir);
        AtomicSlotStore.BootDecision bootDecisionBeginBoot = atomicSlotStore.beginBoot("zcplay-core");
        ModuleDescriptor moduleDescriptorActiveDescriptor = atomicSlotStore.activeDescriptor("zcplay-core");
        if (bootDecisionBeginBoot.getActiveSlotDir() != null && moduleDescriptorActiveDescriptor != null && bootDecisionBeginBoot.getActiveSlotKey() != null) {
            if (bootDecisionBeginBoot.getRolledBackFrom() != null) {
                safeModeReason = "核心热更新包连续异常，已自动回滚至稳定版本 " + moduleDescriptorActiveDescriptor.getVersion();
            }
            try {
                LoadedModuleHandle loadedModuleHandleLoad = DualEngineClassLoader.INSTANCE.load(bootDecisionBeginBoot.getActiveSlotKey(), bootDecisionBeginBoot.getActiveSlotDir(), moduleDescriptorActiveDescriptor, baseClassLoader, aInfo.nativeLibraryDir, aInfo.sourceDir);
                activeCoreHandle = loadedModuleHandleLoad;
                coreClassLoader = loadedModuleHandleLoad.getClassLoader();
                isCoreReady = true;
                isInSafeMode = false;
                coreStringsCache.clear();
                classLoader = loadedModuleHandleLoad.getClassLoader();
            } catch (Throwable th) {
                if (atomicSlotStore.recordCrashAndMaybeRollback$shell_runtime("zcplay-core", bootDecisionBeginBoot.getActiveSlotKey(), true)) {
                    Pair<String, File> pairActiveSlotDir = atomicSlotStore.activeSlotDir("zcplay-core");
                    ModuleDescriptor moduleDescriptorActiveDescriptor2 = atomicSlotStore.activeDescriptor("zcplay-core");
                    if (pairActiveSlotDir != null && moduleDescriptorActiveDescriptor2 != null) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM511constructorimpl = Result.m511constructorimpl(DualEngineClassLoader.INSTANCE.load(pairActiveSlotDir.getFirst(), pairActiveSlotDir.getSecond(), moduleDescriptorActiveDescriptor2, baseClassLoader, aInfo.nativeLibraryDir, aInfo.sourceDir));
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th2));
                        }
                        if (Result.m517isFailureimpl(objM511constructorimpl)) {
                            objM511constructorimpl = null;
                        }
                        LoadedModuleHandle loadedModuleHandle = (LoadedModuleHandle) objM511constructorimpl;
                        if (loadedModuleHandle != null) {
                            activeCoreHandle = loadedModuleHandle;
                            coreClassLoader = loadedModuleHandle.getClassLoader();
                            isCoreReady = true;
                            isInSafeMode = false;
                            return loadedModuleHandle.getClassLoader();
                        }
                    }
                }
                isCoreReady = false;
                isInSafeMode = true;
                safeModeReason = "核心包加载失败：" + th.getClass().getSimpleName() + ": " + th.getMessage();
                coreClassLoader = null;
                classLoader = baseClassLoader;
            }
            return classLoader;
        }
        isCoreReady = false;
        isInSafeMode = !StringsKt.isBlank(safeModeReason);
        coreClassLoader = null;
        return baseClassLoader;
    }

    private static final boolean bootstrapClassLoader$prepareBundledFoundation(FoundationSlots foundationSlots2, ApplicationInfo applicationInfo, File file, boolean z) {
        Object objM511constructorimpl;
        CoreBootLoader coreBootLoader = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(Boolean.valueOf(coreBootLoader.seedBundledFoundation$shell_runtime(foundationSlots2, applicationInfo.sourceDir, file, z)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m514exceptionOrNullimpl(objM511constructorimpl) != null) {
            if (StringsKt.isBlank(safeModeReason)) {
                safeModeReason = "基础模块内置包读取失败";
            }
            objM511constructorimpl = false;
        }
        return ((Boolean) objM511constructorimpl).booleanValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean seedBundledFoundation$shell_runtime(FoundationSlots foundation, String apkPath, File workingDir, boolean useCachedResult) throws IOException {
        Object next;
        ModuleDescriptor descriptor;
        Integer numVerifiedSeedVersion;
        Intrinsics.checkNotNullParameter(foundation, "foundation");
        Intrinsics.checkNotNullParameter(workingDir, "workingDir");
        String str = apkPath;
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        File file = new File(apkPath);
        if (!file.isFile()) {
            file = null;
        }
        if (file == null) {
            return false;
        }
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipFile zipFile2 = zipFile;
            ZipEntry entry = zipFile2.getEntry(ZCarPlayShellConfig.BUNDLED_FOUNDATION_ASSET_PATH);
            if (entry == null) {
                CloseableKt.closeFinally(zipFile, null);
                return false;
            }
            ZkModSignatureVerifier.Companion companion = ZkModSignatureVerifier.INSTANCE;
            byte[] bytes = CollectionsKt.joinToString$default(CollectionsKt.listOf(2, file.getAbsolutePath(), Long.valueOf(file.length()), Long.valueOf(file.lastModified()), Long.valueOf(entry.getSize()), Long.valueOf(entry.getCompressedSize()), Long.valueOf(entry.getCrc())), "\n", null, null, 0, null, null, 62, null).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strSha256Hex = companion.sha256Hex(bytes);
            if (useCachedResult && (numVerifiedSeedVersion = foundation.verifiedSeedVersion(strSha256Hex)) != null) {
                bundledCoreVersionCode = numVerifiedSeedVersion.intValue();
                CloseableKt.closeFinally(zipFile, null);
                return true;
            }
            File fileCreateTempFile = File.createTempFile("foundation-seed-", ".zkbundle", workingDir);
            try {
                InputStream inputStream = zipFile2.getInputStream(entry);
                try {
                    InputStream inputStream2 = inputStream;
                    Intrinsics.checkNotNull(fileCreateTempFile);
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        Intrinsics.checkNotNull(inputStream2);
                        ByteStreamsKt.copyTo$default(inputStream2, fileOutputStream, 0, 2, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStream, null);
                        ZkModPackageParser zkModPackageParser = ZkModPackageParser.INSTANCE;
                        ZkModSignatureVerifier zkModSignatureVerifier = verifier;
                        File parentFile = fileCreateTempFile.getParentFile();
                        Intrinsics.checkNotNull(parentFile);
                        ZkModPackageParser.BundleParseResult andVerifyBundle$default = ZkModPackageParser.parseAndVerifyBundle$default(zkModPackageParser, fileCreateTempFile, zkModSignatureVerifier, 2, parentFile, false, 16, null);
                        if (!(andVerifyBundle$default instanceof ZkModPackageParser.BundleParseResult.Ok)) {
                            if (andVerifyBundle$default instanceof ZkModPackageParser.BundleParseResult.Err) {
                                throw new IllegalStateException(((ZkModPackageParser.BundleParseResult.Err) andVerifyBundle$default).getReason().toString());
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        Iterator<T> it = ((ZkModPackageParser.BundleParseResult.Ok) andVerifyBundle$default).getPackages().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((ZkModPackageParser.VerifiedPackage) next).getDescriptor().getId(), "zcplay-core"));
                        ZkModPackageParser.VerifiedPackage verifiedPackage = (ZkModPackageParser.VerifiedPackage) next;
                        bundledCoreVersionCode = (verifiedPackage == null || (descriptor = verifiedPackage.getDescriptor()) == null) ? 0 : descriptor.getVersionCode();
                        ModuleInstallResult moduleInstallResultInstall = foundation.install(((ZkModPackageParser.BundleParseResult.Ok) andVerifyBundle$default).getPackages(), "bundled_foundation", true, true, ZkModSignatureVerifier.INSTANCE.sha256Hex(fileCreateTempFile));
                        try {
                            if (!(moduleInstallResultInstall instanceof ModuleInstallResult.Installed)) {
                                if (moduleInstallResultInstall instanceof ModuleInstallResult.Rejected) {
                                    String reason = ((ModuleInstallResult.Rejected) moduleInstallResultInstall).getReason();
                                    switch (reason.hashCode()) {
                                        case 38320159:
                                            if (reason.equals("bundled-foundation-is-not-newer")) {
                                            }
                                            break;
                                        case 214121001:
                                            if (reason.equals("bundled-foundation-rolled-back")) {
                                            }
                                            break;
                                        case 1063219484:
                                            if (!reason.equals("foundation-downgrade-use-rollback")) {
                                            }
                                            break;
                                        case 1077242093:
                                            if (!reason.equals("foundation-version-blacklisted")) {
                                            }
                                            break;
                                        default:
                                            break;
                                    }
                                } else if (!(moduleInstallResultInstall instanceof ModuleInstallResult.Failed)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                fileCreateTempFile.delete();
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(zipFile, null);
                                return false;
                            }
                            Result.Companion companion2 = Result.INSTANCE;
                            foundation.rememberVerifiedSeed(strSha256Hex, bundledCoreVersionCode);
                            Result.m511constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            Result.m511constructorimpl(ResultKt.createFailure(th));
                        }
                        fileCreateTempFile.delete();
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipFile, null);
                        return false;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        CloseableKt.closeFinally(inputStream, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                fileCreateTempFile.delete();
                throw th6;
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                CloseableKt.closeFinally(zipFile, th7);
                throw th8;
            }
        }
    }

    private final boolean fpAttemptBootFoundation(FoundationSlots foundationSlots2, ClassLoader classLoader, ApplicationInfo applicationInfo) {
        Object objM511constructorimpl;
        Object objM511constructorimpl2;
        Object objM511constructorimpl3;
        Object objM511constructorimpl4;
        Class<?> cls;
        for (int i = 0; i < 2; i++) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(foundationSlots2.selectForBoot());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m514exceptionOrNullimpl(objM511constructorimpl) != null) {
                safeModeReason = "基础模块槽位读取失败";
                break;
            }
            List<FoundationSlots.Slot> list = (List) objM511constructorimpl;
            if (list.isEmpty()) {
                return false;
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM511constructorimpl2 = Result.m511constructorimpl(DualEngineClassLoader.INSTANCE.loadFoundation$shell_runtime(list, classLoader, applicationInfo.nativeLibraryDir, applicationInfo.sourceDir));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th2));
            }
            String simpleName = null;
            LoadedModuleHandle loadedModuleHandle = (LoadedModuleHandle) (Result.m517isFailureimpl(objM511constructorimpl2) ? null : objM511constructorimpl2);
            if (loadedModuleHandle != null) {
                bootedFoundation = list;
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM511constructorimpl3 = Result.m511constructorimpl(foundationSlots2.releaseSha256(list));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM511constructorimpl3 = Result.m511constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m517isFailureimpl(objM511constructorimpl3)) {
                    objM511constructorimpl3 = "";
                }
                bootedFoundationReleaseSha256 = (String) objM511constructorimpl3;
                activeCoreHandle = loadedModuleHandle;
                coreClassLoader = loadedModuleHandle.getClassLoader();
                isCoreReady = true;
                isInSafeMode = false;
                coreStringsCache.clear();
                return true;
            }
            Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl2);
            if (thM514exceptionOrNullimpl != null && (cls = thM514exceptionOrNullimpl.getClass()) != null) {
                simpleName = cls.getSimpleName();
            }
            safeModeReason = "基础模块加载失败：" + simpleName;
            try {
                Result.Companion companion7 = Result.INSTANCE;
                foundationSlots2.rejectFailedBoot(list);
                objM511constructorimpl4 = Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                objM511constructorimpl4 = Result.m511constructorimpl(ResultKt.createFailure(th4));
            }
            if (Result.m514exceptionOrNullimpl(objM511constructorimpl4) != null) {
                return false;
            }
        }
        return false;
    }

    public final List<ModuleSlotStatus> foundationStatus() {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootLoader coreBootLoader = this;
            FoundationSlots foundationSlots2 = foundationSlots;
            List<ModuleSlotStatus> listStatuses = foundationSlots2 != null ? foundationSlots2.statuses() : null;
            if (listStatuses == null) {
                listStatuses = CollectionsKt.emptyList();
            }
            objM511constructorimpl = Result.m511constructorimpl(listStatuses);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = listEmptyList;
        }
        return (List) objM511constructorimpl;
    }

    public final JSONObject foundationInventory() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (FoundationSlots.Slot slot : bootedFoundation) {
            ModuleDescriptor descriptor = slot.getDescriptor();
            jSONObject.put(descriptor.getId(), new JSONObject().put("versionCode", descriptor.getVersionCode()).put("sha256", slot.getArchiveSha256()).put("dependsOn", new JSONObject(descriptor.getDependsOn())));
        }
        return jSONObject;
    }

    public final JSONArray foundationRemoteReceipts() {
        JSONArray jSONArrayRemoteReceipts;
        FoundationSlots foundationSlots2 = foundationSlots;
        return (foundationSlots2 == null || (jSONArrayRemoteReceipts = foundationSlots2.remoteReceipts()) == null) ? new JSONArray() : jSONArrayRemoteReceipts;
    }

    public final void acknowledgeFoundationReceipts(JSONArray delivered) {
        Intrinsics.checkNotNullParameter(delivered, "delivered");
        FoundationSlots foundationSlots2 = foundationSlots;
        if (foundationSlots2 != null) {
            foundationSlots2.acknowledgeReceipts(delivered);
        }
    }

    public final void recordFoundationUpdateFailure(String attempt, String status, String detail) {
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        FoundationSlots foundationSlots2 = foundationSlots;
        if (foundationSlots2 != null) {
            foundationSlots2.recordRemoteFailure(attempt, status, detail);
        }
    }

    private final void fpMaybeSeedBundledEngine(AtomicSlotStore atomicSlotStore, String str) {
        Object next;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        File file = new File(str);
        if (file.isFile()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                CoreBootLoader coreBootLoader = this;
                ZipFile zipFile = new ZipFile(file);
                try {
                    ZipFile zipFile2 = zipFile;
                    ZipEntry entry = zipFile2.getEntry(ZCarPlayShellConfig.BUNDLED_CORE_ASSET_PATH);
                    if (entry == null) {
                        CloseableKt.closeFinally(zipFile, null);
                        return;
                    }
                    File file2 = new File(runtimeRootDir, "seed_core.zkmod.tmp");
                    InputStream inputStream = zipFile2.getInputStream(entry);
                    try {
                        InputStream inputStream2 = inputStream;
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            Intrinsics.checkNotNull(inputStream2);
                            ByteStreamsKt.copyTo$default(inputStream2, fileOutputStream, 0, 2, null);
                            CloseableKt.closeFinally(fileOutputStream, null);
                            CloseableKt.closeFinally(inputStream, null);
                            try {
                                ZkModPackageParser.ParseResult andVerifyModule$default = ZkModPackageParser.parseAndVerifyModule$default(ZkModPackageParser.INSTANCE, file2, verifier, 2, false, 8, null);
                                if ((andVerifyModule$default instanceof ZkModPackageParser.ParseResult.Ok) && Intrinsics.areEqual(((ZkModPackageParser.ParseResult.Ok) andVerifyModule$default).getPkg().getDescriptor().getId(), "zcplay-core")) {
                                    ModuleDescriptor descriptor = ((ZkModPackageParser.ParseResult.Ok) andVerifyModule$default).getPkg().getDescriptor();
                                    bundledCoreVersionCode = descriptor.getVersionCode();
                                    ModuleDescriptor moduleDescriptorActiveDescriptor = atomicSlotStore.activeDescriptor("zcplay-core");
                                    Pair<String, File> pairActiveSlotDir = atomicSlotStore.activeSlotDir("zcplay-core");
                                    String first = pairActiveSlotDir != null ? pairActiveSlotDir.getFirst() : null;
                                    Iterator<T> it = atomicSlotStore.listStatuses().iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (!Intrinsics.areEqual(((ModuleSlotStatus) next).getModuleId(), "zcplay-core"));
                                    ModuleSlotStatus moduleSlotStatus = (ModuleSlotStatus) next;
                                    Set<String> blacklistedSlotKeys = moduleSlotStatus != null ? moduleSlotStatus.getBlacklistedSlotKeys() : null;
                                    if (blacklistedSlotKeys == null) {
                                        blacklistedSlotKeys = SetsKt.emptySet();
                                    }
                                    if (moduleDescriptorActiveDescriptor == null || descriptor.getVersionCode() > moduleDescriptorActiveDescriptor.getVersionCode()) {
                                        String strComponent1 = atomicSlotStore.stageVerifiedPackage(((ZkModPackageParser.ParseResult.Ok) andVerifyModule$default).getPkg()).component1();
                                        if (!blacklistedSlotKeys.contains(strComponent1) && !Intrinsics.areEqual(strComponent1, first)) {
                                            atomicSlotStore.activateSlot(((ZkModPackageParser.ParseResult.Ok) andVerifyModule$default).getPkg(), strComponent1, "bundled_seed", true);
                                        }
                                    }
                                }
                                file2.delete();
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(zipFile, null);
                                Result.m511constructorimpl(Unit.INSTANCE);
                                return;
                            } catch (Throwable th) {
                                file2.delete();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            CloseableKt.closeFinally(inputStream, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        CloseableKt.closeFinally(zipFile, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th8));
            }
            Result.Companion companion3 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th8));
        }
    }

    public final synchronized void markBootHealthy() {
        if (!healthCheckScheduled && isCoreReady) {
            final List<FoundationSlots.Slot> list = bootedFoundation;
            final LoadedModuleHandle loadedModuleHandle = activeCoreHandle;
            if (loadedModuleHandle == null) {
                return;
            }
            healthCheckScheduled = new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda20
                @Override // java.lang.Runnable
                public final void run() {
                    CoreBootLoader.markBootHealthy$lambda$40(list, loadedModuleHandle);
                }
            }, 5000L);
        }
    }

    static final void markBootHealthy$lambda$40(List list, LoadedModuleHandle loadedModuleHandle) {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Unit unit = null;
            if (list.isEmpty()) {
                AtomicSlotStore atomicSlotStore = slotStore;
                if (atomicSlotStore != null) {
                    atomicSlotStore.markHealthy$shell_runtime("zcplay-core", loadedModuleHandle.getSlotKey());
                    unit = Unit.INSTANCE;
                }
            } else {
                FoundationSlots foundationSlots2 = foundationSlots;
                if (foundationSlots2 != null) {
                    foundationSlots2.markHealthy(list);
                    unit = Unit.INSTANCE;
                }
            }
            objM511constructorimpl = Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl);
        if (thM514exceptionOrNullimpl != null) {
            synchronized (INSTANCE) {
                healthCheckScheduled = false;
                Unit unit2 = Unit.INSTANCE;
            }
            Log.w("ZCarPlayShell", "Cannot confirm running module selection", thM514exceptionOrNullimpl);
        }
    }

    public final synchronized void refreshBundledExtensionsFlag(Context context) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        if (allowBundledExtensions) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootLoader coreBootLoader = this;
            objM511constructorimpl = Result.m511constructorimpl(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = null;
        }
        ApplicationInfo applicationInfo = (ApplicationInfo) objM511constructorimpl;
        if (applicationInfo == null) {
            return;
        }
        if (ZCarPlayShellConfig.INSTANCE.allowBundledExtensions(applicationInfo)) {
            allowBundledExtensions = true;
        }
    }

    public final boolean recordUnhandledCrash() {
        List<FoundationSlots.Slot> list = bootedFoundation;
        if (!list.isEmpty()) {
            FoundationSlots foundationSlots2 = foundationSlots;
            if (foundationSlots2 != null) {
                return foundationSlots2.recordCrash(list);
            }
            return false;
        }
        LoadedModuleHandle loadedModuleHandle = activeCoreHandle;
        if (loadedModuleHandle != null) {
            AtomicSlotStore atomicSlotStore = slotStore;
            Boolean boolValueOf = atomicSlotStore != null ? Boolean.valueOf(AtomicSlotStore.recordCrashAndMaybeRollback$shell_runtime$default(atomicSlotStore, "zcplay-core", loadedModuleHandle.getSlotKey(), false, 4, null)) : null;
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return false;
    }

    public final ModuleSlotStatus coreStatus() {
        Object obj;
        Object next;
        List<ModuleSlotStatus> listListStatuses;
        Iterator<T> it = foundationStatus().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ModuleSlotStatus) next).getModuleId(), "zcplay-core"));
        ModuleSlotStatus moduleSlotStatus = (ModuleSlotStatus) next;
        if (moduleSlotStatus != null) {
            return moduleSlotStatus;
        }
        AtomicSlotStore atomicSlotStore = slotStore;
        if (atomicSlotStore == null || (listListStatuses = atomicSlotStore.listStatuses()) == null) {
            return null;
        }
        for (Object obj2 : listListStatuses) {
            if (Intrinsics.areEqual(((ModuleSlotStatus) obj2).getModuleId(), "zcplay-core")) {
                obj = obj2;
                break;
            }
        }
        return (ModuleSlotStatus) obj;
    }

    public final ModuleDescriptor activeCoreDescriptor() {
        List<FoundationSlots.Slot> listSelected;
        Object next;
        ModuleDescriptor descriptor;
        LoadedModuleHandle loadedModuleHandle = activeCoreHandle;
        if (loadedModuleHandle != null && (descriptor = loadedModuleHandle.getDescriptor()) != null) {
            return descriptor;
        }
        FoundationSlots foundationSlots2 = foundationSlots;
        if (foundationSlots2 != null && (listSelected = foundationSlots2.selected()) != null) {
            Iterator<T> it = listSelected.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((FoundationSlots.Slot) next).getDescriptor().getId(), "zcplay-core"));
            FoundationSlots.Slot slot = (FoundationSlots.Slot) next;
            if (slot != null) {
                return slot.getDescriptor();
            }
        }
        AtomicSlotStore atomicSlotStore = slotStore;
        if (atomicSlotStore != null) {
            return atomicSlotStore.activeDescriptor("zcplay-core");
        }
        return null;
    }

    public final String activeCoreSha256() {
        Object next;
        String archiveSha256 = bootedFoundationReleaseSha256;
        if (archiveSha256.length() == 0) {
            Iterator<T> it = bootedFoundation.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((FoundationSlots.Slot) next).getDescriptor().getId(), "zcplay-core"));
            FoundationSlots.Slot slot = (FoundationSlots.Slot) next;
            archiveSha256 = slot != null ? slot.getArchiveSha256() : null;
            if (archiveSha256 == null) {
                archiveSha256 = "";
            }
        }
        String str = archiveSha256;
        if (str.length() == 0) {
            AtomicSlotStore atomicSlotStore = slotStore;
            String strActivePackageSha256 = atomicSlotStore != null ? atomicSlotStore.activePackageSha256("zcplay-core") : null;
            str = strActivePackageSha256 != null ? strActivePackageSha256 : "";
        }
        return str;
    }

    public final boolean hasBundledCore() {
        return bundledCoreVersionCode > 0;
    }

    public final synchronized boolean resetCorePackage() {
        AtomicSlotStore atomicSlotStore = slotStore;
        if (atomicSlotStore == null) {
            return false;
        }
        FoundationSlots foundationSlots2 = foundationSlots;
        if (foundationSlots2 != null) {
            foundationSlots2.reset();
        }
        return atomicSlotStore.remove("zcplay-core");
    }

    public static /* synthetic */ ModuleInstallResult installCorePackage$default(CoreBootLoader coreBootLoader, InputStream inputStream, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return coreBootLoader.installCorePackage(inputStream, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.zcplay.shell.runtime.ZkModSignatureVerifier$Companion] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r2v12, types: [com.zcplay.shell.runtime.ZkModPackageParser] */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v32, types: [com.zcplay.shell.runtime.ZkModSignatureVerifier$Companion] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.File] */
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
    public final synchronized ModuleInstallResult installCorePackage(InputStream stream, String sourceLabel, String expectedSha256) {
        ModuleInstallResult.Failed failed;
        ?? r12;
        Throwable th;
        ModuleInstallResult.Rejected rejectedInstall$default;
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(sourceLabel, "sourceLabel");
        AtomicSlotStore atomicSlotStore = slotStore;
        if (atomicSlotStore == null) {
            return new ModuleInstallResult.Failed("Shell storage not initialized", null, null, 6, null);
        }
        File file = runtimeRootDir;
        if (file == null) {
            return new ModuleInstallResult.Failed("Shell root dir missing", null, null, 6, null);
        }
        ?? file2 = new File(file, "incoming_core_" + System.currentTimeMillis() + ".zkmod");
        try {
            try {
                InputStream inputStream = stream;
                try {
                    InputStream inputStream2 = inputStream;
                    FileOutputStream fileOutputStream = new FileOutputStream((File) file2);
                    try {
                        FileOutputStream fileOutputStream2 = fileOutputStream;
                        byte[] bArr = new byte[65536];
                        long j = 0;
                        while (true) {
                            int i = inputStream2.read(bArr);
                            if (i >= 0) {
                                j += (long) i;
                                if (j > 75497472) {
                                    throw new IllegalArgumentException("更新包超出大小限制".toString());
                                }
                                try {
                                    fileOutputStream2.write(bArr, 0, i);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                th = th2;
                            } else {
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(fileOutputStream, null);
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(inputStream, null);
                                String string = (expectedSha256 == null || (strRemovePrefix = StringsKt.removePrefix(expectedSha256, (CharSequence) "sha256:")) == null) ? null : StringsKt.trim((CharSequence) strRemovePrefix).toString();
                                if (string == null) {
                                    string = "";
                                }
                                if (string.length() > 0 && !StringsKt.equals(ZkModSignatureVerifier.INSTANCE.sha256Hex(file2), string, true)) {
                                    ModuleInstallResult.Rejected rejected = new ModuleInstallResult.Rejected("核心包完整性校验失败（SHA-256 不匹配）", "zcplay-core");
                                    file2.delete();
                                    return rejected;
                                }
                                FoundationSlots foundationSlots2 = foundationSlots;
                                if (foundationSlots2 == null) {
                                    ModuleInstallResult.Failed failed2 = new ModuleInstallResult.Failed("Foundation storage not initialized", null, null, 6, null);
                                    file2.delete();
                                    return failed2;
                                }
                                ?? IsBundleArchive = ZkModPackageParser.INSTANCE.isBundleArchive(file2);
                                try {
                                    if (IsBundleArchive != 0) {
                                        try {
                                            ZkModPackageParser.BundleParseResult andVerifyBundle$default = ZkModPackageParser.parseAndVerifyBundle$default(ZkModPackageParser.INSTANCE, file2, verifier, 2, file, false, 16, null);
                                            if (andVerifyBundle$default instanceof ZkModPackageParser.BundleParseResult.Err) {
                                                rejectedInstall$default = new ModuleInstallResult.Rejected(((ZkModPackageParser.BundleParseResult.Err) andVerifyBundle$default).getReason(), null, 2, null);
                                            } else {
                                                if (!(andVerifyBundle$default instanceof ZkModPackageParser.BundleParseResult.Ok)) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                rejectedInstall$default = FoundationSlots.install$default(foundationSlots2, ((ZkModPackageParser.BundleParseResult.Ok) andVerifyBundle$default).getPackages(), sourceLabel, true, false, ZkModSignatureVerifier.INSTANCE.sha256Hex(file2), 8, null);
                                            }
                                            file2.delete();
                                            return rejectedInstall$default;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            IsBundleArchive = file2;
                                            file2 = IsBundleArchive;
                                            try {
                                                failed = new ModuleInstallResult.Failed("核心包安装失败：" + th.getMessage(), ExceptionsKt.stackTraceToString(th), "zcplay-core");
                                                r12 = file2;
                                                r12.delete();
                                                return failed;
                                            } catch (Throwable th4) {
                                                file2.delete();
                                                throw th4;
                                            }
                                        }
                                    }
                                    try {
                                        ZkModPackageParser.ParseResult andVerifyModule$default = ZkModPackageParser.parseAndVerifyModule$default(ZkModPackageParser.INSTANCE, file2, verifier, 2, false, 8, null);
                                        ?? r13 = file2;
                                        if (andVerifyModule$default instanceof ZkModPackageParser.ParseResult.Err) {
                                            failed = new ModuleInstallResult.Rejected(((ZkModPackageParser.ParseResult.Err) andVerifyModule$default).getReason(), ((ZkModPackageParser.ParseResult.Err) andVerifyModule$default).getModuleId());
                                            r12 = r13;
                                            break;
                                        }
                                        if (!(andVerifyModule$default instanceof ZkModPackageParser.ParseResult.Ok)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        ModuleDescriptor descriptor = ((ZkModPackageParser.ParseResult.Ok) andVerifyModule$default).getPkg().getDescriptor();
                                        if (FoundationSlots.INSTANCE.getMODULES().containsKey(descriptor.getId()) && FoundationSlots.INSTANCE.readAbi(((ZkModPackageParser.ParseResult.Ok) andVerifyModule$default).getPkg().getManifestRawBytes()) > 0) {
                                            ModuleInstallResult moduleInstallResultInstall$default = FoundationSlots.install$default(foundationSlots2, CollectionsKt.listOf(((ZkModPackageParser.ParseResult.Ok) andVerifyModule$default).getPkg()), sourceLabel, false, false, null, 24, null);
                                            r13.delete();
                                            return moduleInstallResultInstall$default;
                                        }
                                        if (!foundationStatus().isEmpty()) {
                                            ModuleInstallResult.Rejected rejected2 = new ModuleInstallResult.Rejected("foundation-managed-use-foundation-package", descriptor.getId());
                                            r13.delete();
                                            return rejected2;
                                        }
                                        if (!Intrinsics.areEqual(descriptor.getId(), "zcplay-core")) {
                                            ModuleInstallResult.Rejected rejected3 = new ModuleInstallResult.Rejected("仅支持安装 ZCarPlay 核心包，收到：" + descriptor.getId(), descriptor.getId());
                                            r13.delete();
                                            return rejected3;
                                        }
                                        String strComponent1 = atomicSlotStore.stageVerifiedPackage(((ZkModPackageParser.ParseResult.Ok) andVerifyModule$default).getPkg()).component1();
                                        if (!AtomicSlotStore.activateSlot$default(atomicSlotStore, ((ZkModPackageParser.ParseResult.Ok) andVerifyModule$default).getPkg(), strComponent1, sourceLabel, false, 8, null)) {
                                            failed = new ModuleInstallResult.Rejected("该版本曾触发崩溃保护黑名单，已拒绝激活", descriptor.getId());
                                            r12 = r13;
                                            break;
                                        }
                                        failed = new ModuleInstallResult.Installed(descriptor, strComponent1, descriptor.getReloadMode(), false);
                                        r12 = r13;
                                        break;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        file2 = file2;
                                        failed = new ModuleInstallResult.Failed("核心包安装失败：" + th.getMessage(), ExceptionsKt.stackTraceToString(th), "zcplay-core");
                                        r12 = file2;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            }
                            try {
                                throw th;
                            } catch (Throwable th7) {
                                try {
                                    CloseableKt.closeFinally(fileOutputStream, th);
                                    throw th7;
                                } catch (Throwable th8) {
                                    th = th8;
                                    Throwable th9 = th;
                                    try {
                                        throw th9;
                                    } catch (Throwable th10) {
                                        CloseableKt.closeFinally(inputStream, th9);
                                        throw th10;
                                    }
                                }
                            }
                        }
                        r12.delete();
                        return failed;
                    } catch (Throwable th11) {
                        th = th11;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    file2 = file2;
                }
            } catch (Throwable th13) {
                th = th13;
                failed = new ModuleInstallResult.Failed("核心包安装失败：" + th.getMessage(), ExceptionsKt.stackTraceToString(th), "zcplay-core");
                r12 = file2;
                r12.delete();
                return failed;
            }
        } catch (Throwable th14) {
            th = th14;
            file2 = file2;
        }
    }

    public final synchronized boolean rollbackCore() {
        boolean zRollback;
        zRollback = false;
        if (!foundationStatus().isEmpty()) {
            FoundationSlots foundationSlots2 = foundationSlots;
            if (foundationSlots2 != null) {
                AtomicSlotStore atomicSlotStore = slotStore;
                zRollback = foundationSlots2.rollback((atomicSlotStore != null ? atomicSlotStore.activeDescriptor("zcplay-core") : null) != null);
            }
        } else {
            AtomicSlotStore atomicSlotStore2 = slotStore;
            if (atomicSlotStore2 != null) {
                zRollback = atomicSlotStore2.rollback("zcplay-core");
            }
        }
        return zRollback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LanTransferHandle startCoreLanTransferServer$default(CoreBootLoader coreBootLoader, int i, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 18765;
        }
        if ((i2 & 2) != 0) {
            function2 = null;
        }
        return coreBootLoader.startCoreLanTransferServer(i, function2);
    }

    public final LanTransferHandle startCoreLanTransferServer(int preferredPort, final Function2<? super String, ? super ModuleInstallResult, Unit> onCompleted) throws UnknownHostException {
        LanModuleTransferServer lanModuleTransferServer = new LanModuleTransferServer(new Function3() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CoreBootLoader.startCoreLanTransferServer$lambda$52(onCompleted, (InputStream) obj, (String) obj2, (String) obj3);
            }
        }, new Function0() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CollectionsKt.listOfNotNull(CoreBootLoader.INSTANCE.coreStatus());
            }
        }, new Function1() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CoreBootLoader.startCoreLanTransferServer$lambda$54((String) obj));
            }
        }, null, preferredPort, 0L, 40, null);
        LanModuleTransferServer.SessionInfo sessionInfoStart = lanModuleTransferServer.start();
        return new LanTransferHandle(new LanTransferSessionInfo(sessionInfoStart.getPort(), sessionInfoStart.getPairingCode(), sessionInfoStart.getSessionToken(), sessionInfoStart.getBaseUrls(), sessionInfoStart.getQrDirectUrl(), sessionInfoStart.getExpiresAtMs()), lanModuleTransferServer) { // from class: com.zcplay.shell.runtime.CoreBootLoader.startCoreLanTransferServer.1
            final /* synthetic */ LanModuleTransferServer $server;
            private final LanTransferSessionInfo session;

            {
                this.$server = lanModuleTransferServer;
                this.session = lanTransferSessionInfo;
            }

            @Override // com.zcplay.shell.api.LanTransferHandle
            public LanTransferSessionInfo getSession() {
                return this.session;
            }

            @Override // com.zcplay.shell.api.LanTransferHandle
            public void stop() {
                this.$server.close();
            }
        };
    }

    static final List startCoreLanTransferServer$lambda$52(Function2 function2, InputStream stream, String fileName, String source) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(source, "source");
        ModuleInstallResult moduleInstallResultInstallCorePackage$default = installCorePackage$default(INSTANCE, stream, source, null, 4, null);
        if (function2 != null) {
            function2.invoke(fileName, moduleInstallResultInstallCorePackage$default);
        }
        return CollectionsKt.listOf(moduleInstallResultInstallCorePackage$default);
    }

    static final boolean startCoreLanTransferServer$lambda$54(String modId) {
        Intrinsics.checkNotNullParameter(modId, "modId");
        if (Intrinsics.areEqual(modId, "zcplay-core")) {
            return INSTANCE.rollbackCore();
        }
        return false;
    }

    /* JADX INFO: renamed from: installAndLoadExtensionBytes-bMdYcbs$default, reason: not valid java name */
    public static /* synthetic */ Object m499installAndLoadExtensionBytesbMdYcbs$default(CoreBootLoader coreBootLoader, Context context, String str, String str2, byte[] bArr, PluginRuntimeHost pluginRuntimeHost, EncryptedExtensionVault.VaultKeyProvider vaultKeyProvider, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            pluginRuntimeHost = coreBootLoader.defaultPluginHost(context);
        }
        PluginRuntimeHost pluginRuntimeHost2 = pluginRuntimeHost;
        if ((i & 32) != 0) {
            vaultKeyProvider = EncryptedExtensionVault.AndroidKeyStoreVaultKeyProvider.INSTANCE;
        }
        return coreBootLoader.m500installAndLoadExtensionBytesbMdYcbs(context, str, str2, bArr, pluginRuntimeHost2, vaultKeyProvider, (i & 64) != 0 ? true : z);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x020e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[Catch: all -> 0x029d, SYNTHETIC, TryCatch #12 {all -> 0x029d, blocks: (B:5:0x002f, B:7:0x0038, B:9:0x003c, B:10:0x0040, B:12:0x0063, B:17:0x009f, B:20:0x00a6, B:23:0x00ba, B:25:0x00d4, B:27:0x00e2, B:73:0x01b1, B:75:0x01d8, B:76:0x01dd, B:85:0x01f8, B:86:0x01fd, B:88:0x0202, B:94:0x0228, B:96:0x022e, B:97:0x0236, B:93:0x021e, B:98:0x0237, B:99:0x0238, B:100:0x028c, B:102:0x028e, B:103:0x0291, B:105:0x0293, B:106:0x0296, B:16:0x0095, B:107:0x0297, B:108:0x029c, B:22:0x00b6, B:21:0x00ad, B:13:0x0089, B:90:0x020e), top: B:138:0x002f, outer: #2, inners: #4, #6, #7, #11 }] */
    /* JADX WARN: Code duplicated, block: B:142:? A[Catch: all -> 0x029d, SYNTHETIC, TryCatch #12 {all -> 0x029d, blocks: (B:5:0x002f, B:7:0x0038, B:9:0x003c, B:10:0x0040, B:12:0x0063, B:17:0x009f, B:20:0x00a6, B:23:0x00ba, B:25:0x00d4, B:27:0x00e2, B:73:0x01b1, B:75:0x01d8, B:76:0x01dd, B:85:0x01f8, B:86:0x01fd, B:88:0x0202, B:94:0x0228, B:96:0x022e, B:97:0x0236, B:93:0x021e, B:98:0x0237, B:99:0x0238, B:100:0x028c, B:102:0x028e, B:103:0x0291, B:105:0x0293, B:106:0x0296, B:16:0x0095, B:107:0x0297, B:108:0x029c, B:22:0x00b6, B:21:0x00ad, B:13:0x0089, B:90:0x020e), top: B:138:0x002f, outer: #2, inners: #4, #6, #7, #11 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01f8 A[Catch: all -> 0x029d, TryCatch #12 {all -> 0x029d, blocks: (B:5:0x002f, B:7:0x0038, B:9:0x003c, B:10:0x0040, B:12:0x0063, B:17:0x009f, B:20:0x00a6, B:23:0x00ba, B:25:0x00d4, B:27:0x00e2, B:73:0x01b1, B:75:0x01d8, B:76:0x01dd, B:85:0x01f8, B:86:0x01fd, B:88:0x0202, B:94:0x0228, B:96:0x022e, B:97:0x0236, B:93:0x021e, B:98:0x0237, B:99:0x0238, B:100:0x028c, B:102:0x028e, B:103:0x0291, B:105:0x0293, B:106:0x0296, B:16:0x0095, B:107:0x0297, B:108:0x029c, B:22:0x00b6, B:21:0x00ad, B:13:0x0089, B:90:0x020e), top: B:138:0x002f, outer: #2, inners: #4, #6, #7, #11 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0202 A[Catch: all -> 0x029d, TRY_LEAVE, TryCatch #12 {all -> 0x029d, blocks: (B:5:0x002f, B:7:0x0038, B:9:0x003c, B:10:0x0040, B:12:0x0063, B:17:0x009f, B:20:0x00a6, B:23:0x00ba, B:25:0x00d4, B:27:0x00e2, B:73:0x01b1, B:75:0x01d8, B:76:0x01dd, B:85:0x01f8, B:86:0x01fd, B:88:0x0202, B:94:0x0228, B:96:0x022e, B:97:0x0236, B:93:0x021e, B:98:0x0237, B:99:0x0238, B:100:0x028c, B:102:0x028e, B:103:0x0291, B:105:0x0293, B:106:0x0296, B:16:0x0095, B:107:0x0297, B:108:0x029c, B:22:0x00b6, B:21:0x00ad, B:13:0x0089, B:90:0x020e), top: B:138:0x002f, outer: #2, inners: #4, #6, #7, #11 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x022e A[Catch: all -> 0x029d, TryCatch #12 {all -> 0x029d, blocks: (B:5:0x002f, B:7:0x0038, B:9:0x003c, B:10:0x0040, B:12:0x0063, B:17:0x009f, B:20:0x00a6, B:23:0x00ba, B:25:0x00d4, B:27:0x00e2, B:73:0x01b1, B:75:0x01d8, B:76:0x01dd, B:85:0x01f8, B:86:0x01fd, B:88:0x0202, B:94:0x0228, B:96:0x022e, B:97:0x0236, B:93:0x021e, B:98:0x0237, B:99:0x0238, B:100:0x028c, B:102:0x028e, B:103:0x0291, B:105:0x0293, B:106:0x0296, B:16:0x0095, B:107:0x0297, B:108:0x029c, B:22:0x00b6, B:21:0x00ad, B:13:0x0089, B:90:0x020e), top: B:138:0x002f, outer: #2, inners: #4, #6, #7, #11 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0237 A[Catch: all -> 0x029d, TryCatch #12 {all -> 0x029d, blocks: (B:5:0x002f, B:7:0x0038, B:9:0x003c, B:10:0x0040, B:12:0x0063, B:17:0x009f, B:20:0x00a6, B:23:0x00ba, B:25:0x00d4, B:27:0x00e2, B:73:0x01b1, B:75:0x01d8, B:76:0x01dd, B:85:0x01f8, B:86:0x01fd, B:88:0x0202, B:94:0x0228, B:96:0x022e, B:97:0x0236, B:93:0x021e, B:98:0x0237, B:99:0x0238, B:100:0x028c, B:102:0x028e, B:103:0x0291, B:105:0x0293, B:106:0x0296, B:16:0x0095, B:107:0x0297, B:108:0x029c, B:22:0x00b6, B:21:0x00ad, B:13:0x0089, B:90:0x020e), top: B:138:0x002f, outer: #2, inners: #4, #6, #7, #11 }] */
    /* JADX INFO: renamed from: installAndLoadExtensionBytes-bMdYcbs, reason: not valid java name */
    public final synchronized Object m500installAndLoadExtensionBytesbMdYcbs(Context context, String extensionId, String deviceFingerprint, byte[] rawZkModBytes, PluginRuntimeHost host, EncryptedExtensionVault.VaultKeyProvider keyProvider, boolean sealToVault) {
        Object objM511constructorimpl;
        Object objM511constructorimpl2;
        Context context2;
        String str;
        File file;
        File file2;
        LoadedModuleHandle loadedModuleHandle;
        boolean z;
        String str2;
        PluginRuntimeHost pluginRuntimeHost;
        Throwable th;
        Throwable th2;
        Map<String, LoadedModuleHandle> map;
        Object objM511constructorimpl3;
        Throwable thM514exceptionOrNullimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(deviceFingerprint, "deviceFingerprint");
        Intrinsics.checkNotNullParameter(rawZkModBytes, "rawZkModBytes");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootLoader coreBootLoader = this;
            ClassLoader classLoader = coreClassLoader;
            if (classLoader == null && (classLoader = shellClassLoader) == null) {
                classLoader = context.getClassLoader();
            }
            DualEngineClassLoader.CheckedArchive checkedArchiveVerifyArchive$shell_runtime = DualEngineClassLoader.INSTANCE.verifyArchive$shell_runtime(rawZkModBytes, verifier);
            ExtensionIdentity extensionIdentityIdentify$shell_runtime = identify$shell_runtime(checkedArchiveVerifyArchive$shell_runtime, extensionId);
            String id = extensionIdentityIdentify$shell_runtime.getId();
            String strSha256Hex = ZkModSignatureVerifier.INSTANCE.sha256Hex(rawZkModBytes);
            fpAuditDependencies(checkedArchiveVerifyArchive$shell_runtime.getDescriptor());
            if (!permitted(context, extensionIdentityIdentify$shell_runtime, strSha256Hex)) {
                throw new PendingExtensionLicense(id);
            }
            final File fileResolve = FilesKt.resolve(new File(new File(context.getNoBackupFilesDir(), EXT_NATIVE_CACHE_DIR), new Regex("[^a-zA-Z0-9._-]").replace(id, "_")), strSha256Hex);
            fileResolve.mkdirs();
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl2 = Result.m511constructorimpl(fileResolve.getCanonicalPath());
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl2)) {
                objM511constructorimpl2 = null;
            }
            final String str3 = (String) objM511constructorimpl2;
            Function0 function0 = new Function0() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CoreBootLoader.installAndLoadExtensionBytes_bMdYcbs$lambda$63$lambda$59(str3, this, fileResolve);
                }
            };
            try {
                DualEngineClassLoader dualEngineClassLoader = DualEngineClassLoader.INSTANCE;
                Intrinsics.checkNotNull(classLoader);
                LoadedModuleHandle loadedModuleHandleLoadChecked$shell_runtime = dualEngineClassLoader.loadChecked$shell_runtime(checkedArchiveVerifyArchive$shell_runtime, classLoader, fileResolve);
                try {
                    ZkExtensionPlugin zkExtensionPluginFpInstantiateMod = fpInstantiateMod(loadedModuleHandleLoadChecked$shell_runtime);
                    String id2 = extensionIdentityIdentify$shell_runtime.getId();
                    if (!Intrinsics.areEqual(zkExtensionPluginFpInstantiateMod.getMeta().getModuleId(), loadedModuleHandleLoadChecked$shell_runtime.getDescriptor().getId()) || !Intrinsics.areEqual(zkExtensionPluginFpInstantiateMod.getMeta().getExtensionId(), id2)) {
                        function0.invoke();
                        throw new IllegalArgumentException("extension-identity-mismatch(req=" + id2 + ",ext=" + zkExtensionPluginFpInstantiateMod.getMeta().getExtensionId() + ",mod=" + zkExtensionPluginFpInstantiateMod.getMeta().getModuleId() + ",pkg=" + loadedModuleHandleLoadChecked$shell_runtime.getDescriptor().getId() + ")");
                    }
                    Map<String, LoadedModuleHandle> map2 = activeExtensions;
                    LoadedModuleHandle loadedModuleHandle2 = map2.get(id2);
                    File fileVaultRootDir = EncryptedExtensionVault.INSTANCE.vaultRootDir(context);
                    File file3 = new File(fileVaultRootDir, ".pending");
                    if (sealToVault) {
                        z = false;
                        LoadedModuleHandle loadedModuleHandle3 = loadedModuleHandle2;
                        try {
                            EncryptedExtensionVault encryptedExtensionVault = EncryptedExtensionVault.INSTANCE;
                            String packageName = context.getPackageName();
                            LoadedModuleHandle loadedModuleHandle4 = loadedModuleHandle3;
                            try {
                                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                                file2 = fileVaultRootDir;
                                loadedModuleHandle3 = loadedModuleHandle4;
                                File fileSealToVault = encryptedExtensionVault.sealToVault(file3, packageName, id2, deviceFingerprint, rawZkModBytes, keyProvider);
                                file = file3;
                                loadedModuleHandle4 = loadedModuleHandle3;
                                try {
                                    Function6<? super Context, ? super String, ? super String, ? super File, ? super Boolean, ? super Boolean, Unit> function6 = stageV2;
                                    if (function6 != null) {
                                        loadedModuleHandle = loadedModuleHandle4;
                                        try {
                                            function6.invoke(context, id2, strSha256Hex, fileSealToVault, Boolean.valueOf(extensionIdentityIdentify$shell_runtime.getFree()), Boolean.valueOf(extensionIdentityIdentify$shell_runtime.getAcceptsOfflineUpdates()));
                                            context2 = context;
                                            str = id2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            str = id2;
                                            pluginRuntimeHost = host;
                                            str2 = str;
                                            th2 = th;
                                            if (sealToVault) {
                                                EncryptedExtensionVault.INSTANCE.removeVaultEntry(file, str2);
                                            }
                                            function0.invoke();
                                            if (z) {
                                                throw th2;
                                            }
                                            PluginRegistry.INSTANCE.unregisterPlugin(str2);
                                            map = activeExtensions;
                                            map.remove(str2);
                                            if (loadedModuleHandle != null) {
                                                try {
                                                    Result.Companion companion4 = Result.INSTANCE;
                                                    fpInstantiateAndEnrollMod(loadedModuleHandle, pluginRuntimeHost);
                                                    map.put(str2, loadedModuleHandle);
                                                    objM511constructorimpl3 = Result.m511constructorimpl(Unit.INSTANCE);
                                                } catch (Throwable th5) {
                                                    Result.Companion companion5 = Result.INSTANCE;
                                                    objM511constructorimpl3 = Result.m511constructorimpl(ResultKt.createFailure(th5));
                                                }
                                                thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl3);
                                                if (thM514exceptionOrNullimpl != null) {
                                                    PluginRegistry.INSTANCE.unregisterPlugin(str2);
                                                    ExceptionsKt.addSuppressed(th2, thM514exceptionOrNullimpl);
                                                    throw th2;
                                                }
                                                throw th2;
                                            }
                                            throw th2;
                                            return objM511constructorimpl;
                                        }
                                    } else {
                                        context2 = context;
                                        str = id2;
                                        loadedModuleHandle = loadedModuleHandle4;
                                        try {
                                            Function4<? super Context, ? super String, ? super String, ? super File, Unit> function4 = stageBinding;
                                            if (function4 == null) {
                                                throw new IllegalStateException("Required value was null.".toString());
                                            }
                                            function4.invoke(context2, str, strSha256Hex, fileSealToVault);
                                        } catch (Throwable th6) {
                                            th = th6;
                                            pluginRuntimeHost = host;
                                            str2 = str;
                                            th2 = th;
                                            if (sealToVault) {
                                                EncryptedExtensionVault.INSTANCE.removeVaultEntry(file, str2);
                                            }
                                            function0.invoke();
                                            if (z) {
                                                throw th2;
                                            }
                                            PluginRegistry.INSTANCE.unregisterPlugin(str2);
                                            map = activeExtensions;
                                            map.remove(str2);
                                            if (loadedModuleHandle != null) {
                                                Result.Companion companion6 = Result.INSTANCE;
                                                fpInstantiateAndEnrollMod(loadedModuleHandle, pluginRuntimeHost);
                                                map.put(str2, loadedModuleHandle);
                                                objM511constructorimpl3 = Result.m511constructorimpl(Unit.INSTANCE);
                                                thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl3);
                                                if (thM514exceptionOrNullimpl != null) {
                                                    PluginRegistry.INSTANCE.unregisterPlugin(str2);
                                                    ExceptionsKt.addSuppressed(th2, thM514exceptionOrNullimpl);
                                                    throw th2;
                                                }
                                                throw th2;
                                            }
                                            throw th2;
                                            return objM511constructorimpl;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    str = id2;
                                    loadedModuleHandle = loadedModuleHandle4;
                                    pluginRuntimeHost = host;
                                    str2 = str;
                                    th2 = th;
                                    if (sealToVault) {
                                        EncryptedExtensionVault.INSTANCE.removeVaultEntry(file, str2);
                                    }
                                    function0.invoke();
                                    if (z) {
                                        throw th2;
                                    }
                                    PluginRegistry.INSTANCE.unregisterPlugin(str2);
                                    map = activeExtensions;
                                    map.remove(str2);
                                    if (loadedModuleHandle != null) {
                                        Result.Companion companion7 = Result.INSTANCE;
                                        fpInstantiateAndEnrollMod(loadedModuleHandle, pluginRuntimeHost);
                                        map.put(str2, loadedModuleHandle);
                                        objM511constructorimpl3 = Result.m511constructorimpl(Unit.INSTANCE);
                                        thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl3);
                                        if (thM514exceptionOrNullimpl != null) {
                                            PluginRegistry.INSTANCE.unregisterPlugin(str2);
                                            ExceptionsKt.addSuppressed(th2, thM514exceptionOrNullimpl);
                                            throw th2;
                                        }
                                        throw th2;
                                    }
                                    throw th2;
                                    return objM511constructorimpl;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                file = file3;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            loadedModuleHandle = loadedModuleHandle3;
                            file = file3;
                            str = id2;
                        }
                        throw th;
                    }
                    context2 = context;
                    str = id2;
                    file = file3;
                    file2 = fileVaultRootDir;
                    loadedModuleHandle = loadedModuleHandle2;
                    z = true;
                    String str4 = str;
                    try {
                        try {
                            pluginRuntimeHost = host;
                            str2 = str4;
                            try {
                                PluginRegistry.INSTANCE.registerPlugin(zkExtensionPluginFpInstantiateMod, loadedModuleHandleLoadChecked$shell_runtime.getClassLoader(), pluginRuntimeHost, loadedModuleHandleLoadChecked$shell_runtime.getNativeLibDir(), loadedModuleHandleLoadChecked$shell_runtime.getAssetsDir());
                                if (sealToVault && !commitExtensionFile(EncryptedExtensionVault.INSTANCE.vaultFile(file, str2), EncryptedExtensionVault.INSTANCE.vaultFile(file2, str2))) {
                                    throw new IllegalStateException("extension-vault-switch-failed".toString());
                                }
                                trialHandles.remove(str2);
                                PluginRegistry.INSTANCE.clearTrialLimit(str2);
                                map2.put(str2, loadedModuleHandleLoadChecked$shell_runtime);
                                extensionNames.put(str2, TuplesKt.to(extensionIdentityIdentify$shell_runtime.getName(), extensionIdentityIdentify$shell_runtime.getNameEn()));
                                lastExtensionRestoreErrors.remove(str2);
                                if (str3 != null) {
                                    processLoadedExtDirs.add(str3);
                                }
                                pruneStaleExtensionCacheDirs$shell_runtime(context2, str2, loadedModuleHandleLoadChecked$shell_runtime.getModuleDir());
                                objM511constructorimpl = Result.m511constructorimpl(loadedModuleHandleLoadChecked$shell_runtime);
                            } catch (Throwable th10) {
                                th = th10;
                                th2 = th;
                                if (sealToVault) {
                                    EncryptedExtensionVault.INSTANCE.removeVaultEntry(file, str2);
                                }
                                function0.invoke();
                                if (z) {
                                    throw th2;
                                }
                                PluginRegistry.INSTANCE.unregisterPlugin(str2);
                                map = activeExtensions;
                                map.remove(str2);
                                if (loadedModuleHandle != null) {
                                    Result.Companion companion8 = Result.INSTANCE;
                                    fpInstantiateAndEnrollMod(loadedModuleHandle, pluginRuntimeHost);
                                    map.put(str2, loadedModuleHandle);
                                    objM511constructorimpl3 = Result.m511constructorimpl(Unit.INSTANCE);
                                    thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl3);
                                    if (thM514exceptionOrNullimpl != null) {
                                        PluginRegistry.INSTANCE.unregisterPlugin(str2);
                                        ExceptionsKt.addSuppressed(th2, thM514exceptionOrNullimpl);
                                        throw th2;
                                    }
                                    throw th2;
                                }
                                throw th2;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            pluginRuntimeHost = host;
                            str2 = str4;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        pluginRuntimeHost = host;
                        str2 = str4;
                    }
                } catch (Throwable th13) {
                    function0.invoke();
                    throw th13;
                }
            } catch (Throwable th14) {
                function0.invoke();
                throw th14;
            }
        } catch (Throwable th15) {
            Result.Companion companion9 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th15));
        }
        return objM511constructorimpl;
    }

    static final Unit installAndLoadExtensionBytes_bMdYcbs$lambda$63$lambda$59(String str, CoreBootLoader coreBootLoader, File file) {
        File[] fileArrListFiles;
        if (str != null && !processLoadedExtDirs.contains(str)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m511constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(file)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                File parentFile = file.getParentFile();
                if (parentFile != null && parentFile.isDirectory() && ((fileArrListFiles = parentFile.listFiles()) == null || fileArrListFiles.length == 0)) {
                    parentFile.delete();
                }
                Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List loadAllSealedExtensions$default(CoreBootLoader coreBootLoader, Context context, String str, PluginRuntimeHost pluginRuntimeHost, EncryptedExtensionVault.VaultKeyProvider vaultKeyProvider, Function2 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            pluginRuntimeHost = coreBootLoader.defaultPluginHost(context);
        }
        PluginRuntimeHost pluginRuntimeHost2 = pluginRuntimeHost;
        if ((i & 8) != 0) {
            vaultKeyProvider = EncryptedExtensionVault.AndroidKeyStoreVaultKeyProvider.INSTANCE;
        }
        EncryptedExtensionVault.VaultKeyProvider vaultKeyProvider2 = vaultKeyProvider;
        if ((i & 16) != 0) {
            function2 = new Function2() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Boolean.valueOf(CoreBootLoader.loadAllSealedExtensions$lambda$64((String) obj2, (File) obj3));
                }
            };
        }
        return coreBootLoader.loadAllSealedExtensions(context, str, pluginRuntimeHost2, vaultKeyProvider2, function2);
    }

    public final synchronized List<String> loadAllSealedExtensions(Context context, String deviceFingerprint, PluginRuntimeHost host, EncryptedExtensionVault.VaultKeyProvider keyProvider, Function2<? super String, ? super File, Boolean> canLoad) throws Throwable {
        try {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(deviceFingerprint, "deviceFingerprint");
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
                Intrinsics.checkNotNullParameter(canLoad, "canLoad");
                return fpRecoverSelected(context, deviceFingerprint, host, keyProvider, canLoad, new Function1() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CoreBootLoader.loadAllSealedExtensions$lambda$65((String) obj));
                    }
                }, true);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void awaitExtension(String id) {
        FutureTask<Unit> futureTask;
        Intrinsics.checkNotNullParameter(id, "id");
        if (PluginRegistry.INSTANCE.isExtensionLoaded(id) || (futureTask = deferredExtensions) == null) {
            return;
        }
        try {
            futureTask.get(2500L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            Log.w("ZCarPlayShell", "Deferred extension unavailable: " + id, e);
        }
    }

    public final synchronized void startLocalExtensions(final Context app, final String fingerprint, final Set<String> defer, final Function1<? super String, Boolean> permitted) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        Intrinsics.checkNotNullParameter(defer, "defer");
        Intrinsics.checkNotNullParameter(permitted, "permitted");
        final PluginRuntimeHost pluginRuntimeHostDefaultPluginHost = defaultPluginHost(app);
        startLocalExtensions$load(app, fingerprint, pluginRuntimeHostDefaultPluginHost, permitted, defer, false);
        FutureTask<Unit> futureTask = new FutureTask<>(new Callable() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return CoreBootLoader.startLocalExtensions$lambda$69(app, fingerprint, pluginRuntimeHostDefaultPluginHost, permitted, defer);
            }
        });
        deferredExtensions = futureTask;
        Thread thread = new Thread(futureTask, "ZCarPlay-extensions");
        thread.setDaemon(true);
        thread.start();
    }

    private static final void startLocalExtensions$load(Context context, String str, PluginRuntimeHost pluginRuntimeHost, final Function1<? super String, Boolean> function1, final Set<String> set, final boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Log.i("ZCarPlayShell", "Extension startup deferred=" + z + " local=" + INSTANCE.fpRecoverSelected(context, str, pluginRuntimeHost, EncryptedExtensionVault.AndroidKeyStoreVaultKeyProvider.INSTANCE, new Function2() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(CoreBootLoader.startLocalExtensions$load$lambda$66(function1, (String) obj, (File) obj2));
            }
        }, new Function1() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CoreBootLoader.startLocalExtensions$load$lambda$67(set, z, (String) obj));
            }
        }, z).size() + " ms=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    static final boolean startLocalExtensions$load$lambda$66(Function1 function1, String id, File file) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(file, "<unused var>");
        return ((Boolean) function1.invoke(id)).booleanValue();
    }

    static final boolean startLocalExtensions$load$lambda$67(Set set, boolean z, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return set.contains(it) == z;
    }

    static final Unit startLocalExtensions$lambda$69(Context context, String str, PluginRuntimeHost pluginRuntimeHost, Function1 function1, Set set) {
        synchronized (INSTANCE) {
            startLocalExtensions$load(context, str, pluginRuntimeHost, function1, set, true);
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final List<String> fpRecoverSelected(final Context context, final String str, final PluginRuntimeHost pluginRuntimeHost, final EncryptedExtensionVault.VaultKeyProvider vaultKeyProvider, Function2<? super String, ? super File, Boolean> function2, Function1<? super String, Boolean> function1, boolean z) throws IOException {
        final File fileVaultRootDir = EncryptedExtensionVault.INSTANCE.vaultRootDir(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        final ArrayList arrayList = new ArrayList();
        for (final String str2 : EncryptedExtensionVault.INSTANCE.listSealedExtensionIds(fileVaultRootDir)) {
            if (function1.invoke(str2).booleanValue() && function2.invoke(str2, EncryptedExtensionVault.INSTANCE.vaultFile(fileVaultRootDir, str2)).booleanValue()) {
                if (PluginRegistry.INSTANCE.isExtensionLoaded(str2)) {
                    arrayList.add(str2);
                } else {
                    linkedHashMap.put(str2, CollectionsKt.mutableListOf(new Function0() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CoreBootLoader.restoreSelected$lambda$72(fileVaultRootDir, context, str2, str, vaultKeyProvider, pluginRuntimeHost, arrayList);
                        }
                    }));
                }
            }
        }
        fpRecoverAvailableAddons(context, pluginRuntimeHost, linkedHashMap, function1);
        if (z) {
            fpPruneEveryStaleAddonMemoDirs(context);
        }
        return arrayList;
    }

    static final Unit restoreSelected$lambda$72(File file, Context context, String str, String str2, EncryptedExtensionVault.VaultKeyProvider vaultKeyProvider, PluginRuntimeHost pluginRuntimeHost, List list) throws Throwable {
        EncryptedExtensionVault encryptedExtensionVault = EncryptedExtensionVault.INSTANCE;
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        byte[] bArrOpenFromVault = encryptedExtensionVault.openFromVault(file, packageName, str, str2, vaultKeyProvider);
        if (bArrOpenFromVault == null) {
            throw new IllegalStateException("cannot-open-extension-vault".toString());
        }
        ResultKt.throwOnFailure(INSTANCE.m500installAndLoadExtensionBytesbMdYcbs(context, str, str2, bArrOpenFromVault, pluginRuntimeHost, vaultKeyProvider, false));
        list.add(str);
        return Unit.INSTANCE;
    }

    public final void pruneStaleExtensionCacheDirs$shell_runtime(Context context, String extensionId, File activeDir) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(activeDir, "activeDir");
        pruneStaleExtensionCacheDirsInRoot$shell_runtime(new File(context.getNoBackupFilesDir(), EXT_NATIVE_CACHE_DIR), extensionId, activeDir);
    }

    public final void pruneStaleExtensionCacheDirsInRoot$shell_runtime(File cacheRootDir, String extensionId, File activeDir) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(cacheRootDir, "cacheRootDir");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(activeDir, "activeDir");
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootLoader coreBootLoader = this;
            File canonicalFile = cacheRootDir.getCanonicalFile();
            String canonicalPath = activeDir.getCanonicalPath();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            File parentFile = activeDir.getParentFile();
            File canonicalFile2 = parentFile != null ? parentFile.getCanonicalFile() : null;
            if (canonicalFile2 != null && canonicalFile2.isDirectory() && Intrinsics.areEqual(canonicalFile2.getParentFile(), canonicalFile)) {
                linkedHashSet.add(canonicalFile2);
            }
            File canonicalFile3 = new File(canonicalFile, new Regex("[^a-zA-Z0-9._-]").replace(extensionId, "_")).getCanonicalFile();
            if (canonicalFile3.isDirectory() && Intrinsics.areEqual(canonicalFile3.getParentFile(), canonicalFile)) {
                linkedHashSet.add(canonicalFile3);
            }
            Iterator it = linkedHashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                File[] fileArrListFiles = ((File) next).listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (file.isDirectory()) {
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM511constructorimpl = Result.m511constructorimpl(file.getCanonicalPath());
                            } catch (Throwable th) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                            }
                            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                                objM511constructorimpl = null;
                            }
                            String str = (String) objM511constructorimpl;
                            if (str != null && !Intrinsics.areEqual(str, canonicalPath) && !processLoadedExtDirs.contains(str)) {
                                try {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    Intrinsics.checkNotNull(file);
                                    Result.m511constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(file)));
                                } catch (Throwable th2) {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    Result.m511constructorimpl(ResultKt.createFailure(th2));
                                }
                            }
                        }
                    }
                }
            }
            Result.m511constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th3));
        }
    }

    private final void fpPruneEveryStaleAddonMemoDirs(Context context) {
        for (Map.Entry<String, LoadedModuleHandle> entry : activeExtensions.entrySet()) {
            pruneStaleExtensionCacheDirs$shell_runtime(context, entry.getKey(), entry.getValue().getModuleDir());
        }
    }

    public static /* synthetic */ List bootstrapSelfBundledExtensions$default(CoreBootLoader coreBootLoader, Context context, PluginRuntimeHost pluginRuntimeHost, int i, Object obj) {
        if ((i & 2) != 0) {
            pluginRuntimeHost = coreBootLoader.defaultPluginHost(context);
        }
        return coreBootLoader.bootstrapSelfBundledExtensions(context, pluginRuntimeHost);
    }

    public final synchronized List<String> bootstrapSelfBundledExtensions(Context context, PluginRuntimeHost host) throws Throwable {
        ModuleDescriptor descriptor;
        try {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(host, "host");
                List listRestoreAvailableExtensions$default = restoreAvailableExtensions$default(this, context, host, new LinkedHashMap(), null, 8, null);
                ArrayList arrayList = new ArrayList();
                Iterator it = listRestoreAvailableExtensions$default.iterator();
                while (it.hasNext()) {
                    LoadedModuleHandle loadedModuleHandle = activeExtensions.get((String) it.next());
                    String id = (loadedModuleHandle == null || (descriptor = loadedModuleHandle.getDescriptor()) == null) ? null : descriptor.getId();
                    if (id != null) {
                        arrayList.add(id);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ List restoreAvailableExtensions$default(CoreBootLoader coreBootLoader, Context context, PluginRuntimeHost pluginRuntimeHost, Map map, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(CoreBootLoader.restoreAvailableExtensions$lambda$78((String) obj2));
                }
            };
        }
        return coreBootLoader.fpRecoverAvailableAddons(context, pluginRuntimeHost, map, function1);
    }

    private static final List<String> restoreAvailableExtensions$restore(Map<String, List<Function0<Unit>>> map) {
        return ExtensionRestoreKt.restoreExtensions(map, new Function1() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CoreBootLoader.restoreAvailableExtensions$restore$lambda$82((String) obj);
            }
        }, new Function2() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CoreBootLoader.restoreAvailableExtensions$restore$lambda$84((String) obj, (Throwable) obj2);
            }
        });
    }

    static final Integer restoreAvailableExtensions$restore$lambda$82(String id) {
        Object next;
        Object next2;
        ModuleDescriptor descriptor;
        ModuleDescriptor descriptor2;
        ModuleDescriptor descriptor3;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = activeExtensions.values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((LoadedModuleHandle) next).getDescriptor().getId(), id));
        LoadedModuleHandle loadedModuleHandle = (LoadedModuleHandle) next;
        if (loadedModuleHandle != null && (descriptor3 = loadedModuleHandle.getDescriptor()) != null) {
            return Integer.valueOf(descriptor3.getVersionCode());
        }
        Iterator<T> it2 = bootedFoundation.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.areEqual(((FoundationSlots.Slot) next2).getDescriptor().getId(), id));
        FoundationSlots.Slot slot = (FoundationSlots.Slot) next2;
        if (slot != null && (descriptor2 = slot.getDescriptor()) != null) {
            return Integer.valueOf(descriptor2.getVersionCode());
        }
        LoadedModuleHandle loadedModuleHandle2 = activeCoreHandle;
        if (loadedModuleHandle2 != null && (descriptor = loadedModuleHandle2.getDescriptor()) != null) {
            if (!Intrinsics.areEqual(descriptor.getId(), id)) {
                descriptor = null;
            }
            if (descriptor != null) {
                return Integer.valueOf(descriptor.getVersionCode());
            }
        }
        return null;
    }

    static final Unit restoreAvailableExtensions$restore$lambda$84(String id, Throwable cause) {
        Unit unit;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(cause, "cause");
        String str = cause.getClass().getSimpleName() + ": " + cause.getMessage();
        lastExtensionRestoreErrors.put(id, str);
        Log.w("ZCarPlayShell", "Extension restore failed: " + id, cause);
        try {
            Result.Companion companion = Result.INSTANCE;
            Function2<String, String, Unit> diagnosticLogSink = PluginRegistry.INSTANCE.getDiagnosticLogSink();
            if (diagnosticLogSink != null) {
                diagnosticLogSink.invoke("ZCarPlayShell", "Extension restore failed: " + id + " -> " + str);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [com.zcplay.plugin.sdk.PluginRegistry] */
    /* JADX WARN: Type inference failed for: r0v56, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v22, types: [com.zcplay.plugin.sdk.PluginRegistry] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.zcplay.shell.runtime.CoreBootLoader] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.util.Map, java.util.Map<java.lang.String, java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>>>] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v6 */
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
    private final List<String> fpRecoverAvailableAddons(final Context context, final PluginRuntimeHost pluginRuntimeHost, Map<String, List<Function0<Unit>>> map, Function1<? super String, Boolean> function1) throws IOException {
        String str;
        Throwable th;
        ?? next;
        final ?? r9;
        ?? r10;
        Object objM511constructorimpl;
        long jLongValue;
        Object objM511constructorimpl2;
        ?? r0;
        String str2;
        String str3;
        if (allowBundledExtensions) {
            Collection<String> collectionValues = builtInExtensionIds.values();
            PluginRegistry pluginRegistry = PluginRegistry.INSTANCE;
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (!pluginRegistry.isExtensionLoaded((String) it.next())) {
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        ?? r5 = 0;
                        if (applicationInfo == null || (str = applicationInfo.sourceDir) == null) {
                            str = lastSourceApkPath;
                            if (str == null) {
                                return restoreAvailableExtensions$restore(map);
                            }
                        } else {
                            if (StringsKt.isBlank(str) || !new File(str).isFile()) {
                                str = null;
                            }
                            if (str == null) {
                                str = lastSourceApkPath;
                                if (str == null) {
                                    return restoreAvailableExtensions$restore(map);
                                }
                            }
                        }
                        try {
                            this = new ZipFile(str);
                            try {
                                ZipFile zipFile = this;
                                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                                Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
                                Iterator it2 = CollectionsKt.iterator(enumerationEntries);
                                while (it2.hasNext()) {
                                    try {
                                        ZipEntry zipEntry = (ZipEntry) it2.next();
                                        String name = zipEntry.getName();
                                        if (!zipEntry.isDirectory()) {
                                            Intrinsics.checkNotNull(name);
                                            int size = 0;
                                            if (StringsKt.startsWith$default(name, ZCarPlayShellConfig.BUNDLED_EXTENSIONS_ASSET_PREFIX, false, 2, (Object) r5)) {
                                                if (StringsKt.endsWith$default(name, ".zkmod", false, 2, (Object) r5)) {
                                                    String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(name, '/', (String) r5, 2, (Object) r5);
                                                    Iterator it3 = builtInExtensionIds.entrySet().iterator();
                                                    do {
                                                        if (!it3.hasNext()) {
                                                            next = r5;
                                                            break;
                                                        }
                                                        next = it3.next();
                                                        str3 = (String) ((Map.Entry) next).getKey();
                                                        if (Intrinsics.areEqual(strSubstringAfterLast$default, str3 + ".zkmod")) {
                                                            break;
                                                        }
                                                    } while (!StringsKt.startsWith$default(strSubstringAfterLast$default, str3 + "-", false, 2, (Object) r5));
                                                    Map.Entry entry = (Map.Entry) next;
                                                    if (entry != null) {
                                                        str2 = (String) entry.getValue();
                                                    } else {
                                                        r9 = r5;
                                                    }
                                                    if (r9 == 0) {
                                                        r9 = str2;
                                                    } else if (function1.invoke(r9).booleanValue()) {
                                                        r9 = str2;
                                                        if (PluginRegistry.INSTANCE.isExtensionLoaded(r9)) {
                                                            continue;
                                                        }
                                                    } else {
                                                        r9 = str2;
                                                        continue;
                                                    }
                                                    InputStream inputStream = zipFile.getInputStream(zipEntry);
                                                    try {
                                                        InputStream inputStream2 = inputStream;
                                                        Intrinsics.checkNotNull(inputStream2);
                                                        final byte[] bytes = ByteStreamsKt.readBytes(inputStream2);
                                                        CloseableKt.closeFinally(inputStream, r5);
                                                        if (r9 == 0) {
                                                            String strFpLocateCanonicalAddonUidHint = INSTANCE.fpLocateCanonicalAddonUidHint(bytes);
                                                            if (StringsKt.isBlank(strFpLocateCanonicalAddonUidHint)) {
                                                                r0 = strFpLocateCanonicalAddonUidHint;
                                                                r0 = r5;
                                                            }
                                                            if (r0 != 0) {
                                                                r10 = r0;
                                                            }
                                                        } else {
                                                            r10 = r9;
                                                        }
                                                        if (function1.invoke(r10).booleanValue()) {
                                                            if (!PluginRegistry.INSTANCE.isExtensionLoaded(r10)) {
                                                                Object obj = map.get(r10);
                                                                if (obj == null) {
                                                                    obj = (List) new ArrayList();
                                                                    map.put(r10, obj);
                                                                }
                                                                List list = (List) obj;
                                                                long jLongValue2 = 0;
                                                                if (list.isEmpty()) {
                                                                    jLongValue = 0;
                                                                } else {
                                                                    CoreBootLoader coreBootLoader = INSTANCE;
                                                                    try {
                                                                        Result.Companion companion = Result.INSTANCE;
                                                                        objM511constructorimpl = Result.m511constructorimpl(Long.valueOf(coreBootLoader.fpOpManifestCode(bytes)));
                                                                    } catch (Throwable th2) {
                                                                        Result.Companion companion2 = Result.INSTANCE;
                                                                        objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th2));
                                                                    }
                                                                    if (Result.m517isFailureimpl(objM511constructorimpl)) {
                                                                        objM511constructorimpl = 0L;
                                                                    }
                                                                    jLongValue = ((Number) objM511constructorimpl).longValue();
                                                                }
                                                                try {
                                                                    if (!list.isEmpty()) {
                                                                        try {
                                                                            Result.Companion companion3 = Result.INSTANCE;
                                                                            objM511constructorimpl2 = Result.m511constructorimpl(Long.valueOf(context.getSharedPreferences("zcplay_self_updates", 0).getLong(r10, 0L)));
                                                                        } catch (Throwable th3) {
                                                                            Result.Companion companion4 = Result.INSTANCE;
                                                                            objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th3));
                                                                        }
                                                                        if (Result.m517isFailureimpl(objM511constructorimpl2)) {
                                                                            objM511constructorimpl2 = 0L;
                                                                        }
                                                                        jLongValue2 = ((Number) objM511constructorimpl2).longValue();
                                                                    }
                                                                    if (!ExtensionRestoreKt.preferBundledExtension(jLongValue, jLongValue2)) {
                                                                        size = list.size();
                                                                    }
                                                                    list.add(size, new Function0() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda3
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            return CoreBootLoader.restoreAvailableExtensions$lambda$93$lambda$92(context, r9, bytes, pluginRuntimeHost);
                                                                        }
                                                                    });
                                                                    r5 = 0;
                                                                    this = this;
                                                                    this = this;
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    this = this;
                                                                    th = th;
                                                                    try {
                                                                        throw th;
                                                                    } catch (Throwable th5) {
                                                                        CloseableKt.closeFinally(this, th);
                                                                        throw th5;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th6) {
                                                        this = this;
                                                        try {
                                                            throw th6;
                                                        } catch (Throwable th7) {
                                                            CloseableKt.closeFinally(inputStream, th6);
                                                            throw th7;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        this = this;
                                        r5 = r5;
                                        this = this;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        th = th;
                                        throw th;
                                    }
                                }
                                List<String> listRestoreAvailableExtensions$restore = restoreAvailableExtensions$restore(map);
                                CloseableKt.closeFinally(this, null);
                                return listRestoreAvailableExtensions$restore;
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        } catch (IOException e) {
                            Log.w("ZCarPlayShell", "Cannot open bundled extensions", e);
                            return restoreAvailableExtensions$restore(map);
                        }
                    }
                }
            }
        }
        return restoreAvailableExtensions$restore(map);
    }

    static final Unit restoreAvailableExtensions$lambda$93$lambda$92(Context context, String str, byte[] bArr, PluginRuntimeHost pluginRuntimeHost) throws Throwable {
        CoreBootLoader coreBootLoader = INSTANCE;
        if (str == null) {
            str = "";
        }
        ResultKt.throwOnFailure(m499installAndLoadExtensionBytesbMdYcbs$default(coreBootLoader, context, str, "self-bundled", bArr, pluginRuntimeHost, null, false, 32, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dc A[Catch: all -> 0x0147, TryCatch #2 {, blocks: (B:3:0x0001, B:8:0x004c, B:11:0x0054, B:13:0x005d, B:15:0x0076, B:17:0x007c, B:19:0x0082, B:24:0x008f, B:26:0x00a8, B:28:0x00ae, B:37:0x00d9, B:36:0x00cf, B:38:0x00dc, B:39:0x00e5, B:41:0x00eb, B:46:0x010f, B:49:0x0116, B:55:0x0135, B:53:0x012a, B:45:0x0105, B:7:0x0042, B:4:0x0028, B:42:0x00f6, B:50:0x0118, B:30:0x00b4, B:32:0x00c4, B:33:0x00c7), top: B:66:0x0001, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00eb A[Catch: all -> 0x0147, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:8:0x004c, B:11:0x0054, B:13:0x005d, B:15:0x0076, B:17:0x007c, B:19:0x0082, B:24:0x008f, B:26:0x00a8, B:28:0x00ae, B:37:0x00d9, B:36:0x00cf, B:38:0x00dc, B:39:0x00e5, B:41:0x00eb, B:46:0x010f, B:49:0x0116, B:55:0x0135, B:53:0x012a, B:45:0x0105, B:7:0x0042, B:4:0x0028, B:42:0x00f6, B:50:0x0118, B:30:0x00b4, B:32:0x00c4, B:33:0x00c7), top: B:66:0x0001, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:73:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5 A[SYNTHETIC] */
    public final synchronized void removeExtension(Context context, String extensionId) {
        Object objM511constructorimpl;
        Iterator it;
        Object objM511constructorimpl2;
        final String str;
        File moduleDir;
        File parentFile;
        Object objM511constructorimpl3;
        ModuleDescriptor descriptor;
        String id;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        extensionNames.remove(extensionId);
        PluginRegistry.INSTANCE.unregisterPlugin(extensionId);
        LoadedModuleHandle loadedModuleHandleRemove = activeExtensions.remove(extensionId);
        EncryptedExtensionVault.INSTANCE.removeVaultEntry(EncryptedExtensionVault.INSTANCE.vaultRootDir(context), extensionId);
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootLoader coreBootLoader = this;
            objM511constructorimpl = Result.m511constructorimpl(new File(context.getNoBackupFilesDir(), EXT_NATIVE_CACHE_DIR).getCanonicalFile());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = null;
        }
        File file = (File) objM511constructorimpl;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (file != null) {
            linkedHashSet.add(new File(file, new Regex("[^a-zA-Z0-9._-]").replace(extensionId, "_")));
            if (loadedModuleHandleRemove != null && (descriptor = loadedModuleHandleRemove.getDescriptor()) != null && (id = descriptor.getId()) != null) {
                if (StringsKt.isBlank(id)) {
                    id = null;
                }
                if (id != null) {
                    linkedHashSet.add(new File(file, new Regex("[^a-zA-Z0-9._-]").replace(id, "_")));
                }
            }
            if (loadedModuleHandleRemove != null && (moduleDir = loadedModuleHandleRemove.getModuleDir()) != null && (parentFile = moduleDir.getParentFile()) != null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    File canonicalFile = parentFile.getCanonicalFile();
                    if (Intrinsics.areEqual(canonicalFile.getParentFile(), file)) {
                        linkedHashSet.add(canonicalFile);
                    }
                    objM511constructorimpl3 = Result.m511constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM511constructorimpl3 = Result.m511constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m510boximpl(objM511constructorimpl3);
                it = linkedHashSet.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    File file2 = (File) next;
                    Result.Companion companion5 = Result.INSTANCE;
                    CoreBootLoader coreBootLoader2 = this;
                    objM511constructorimpl2 = Result.m511constructorimpl(file2.getCanonicalPath());
                    if (Result.m517isFailureimpl(objM511constructorimpl2)) {
                        objM511constructorimpl2 = null;
                    }
                    str = (String) objM511constructorimpl2;
                    Result.Companion companion6 = Result.INSTANCE;
                    CoreBootLoader coreBootLoader3 = this;
                    Result.m511constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(file2)));
                    if (str != null) {
                        ConcurrentHashMap.KeySetView<String, Boolean> keySetView = processLoadedExtDirs;
                        final Function1 function1 = new Function1() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(CoreBootLoader.removeExtension$lambda$101(str, (String) obj));
                            }
                        };
                        keySetView.removeIf(new Predicate() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda15
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return ((Boolean) function1.invoke(obj)).booleanValue();
                            }
                        });
                    }
                }
            } else {
                it = linkedHashSet.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next2 = it.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    File file3 = (File) next2;
                    try {
                        Result.Companion companion7 = Result.INSTANCE;
                        CoreBootLoader coreBootLoader4 = this;
                        objM511constructorimpl2 = Result.m511constructorimpl(file3.getCanonicalPath());
                    } catch (Throwable th3) {
                        Result.Companion companion8 = Result.INSTANCE;
                        objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th3));
                    }
                    if (Result.m517isFailureimpl(objM511constructorimpl2)) {
                        objM511constructorimpl2 = null;
                    }
                    str = (String) objM511constructorimpl2;
                    try {
                        Result.Companion companion9 = Result.INSTANCE;
                        CoreBootLoader coreBootLoader5 = this;
                        Result.m511constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(file3)));
                    } catch (Throwable th4) {
                        Result.Companion companion10 = Result.INSTANCE;
                        Result.m511constructorimpl(ResultKt.createFailure(th4));
                    }
                    if (str != null) {
                        ConcurrentHashMap.KeySetView<String, Boolean> keySetView2 = processLoadedExtDirs;
                        final Function1 function2 = new Function1() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(CoreBootLoader.removeExtension$lambda$101(str, (String) obj));
                            }
                        };
                        keySetView2.removeIf(new Predicate() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda15
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return ((Boolean) function2.invoke(obj)).booleanValue();
                            }
                        });
                    }
                }
            }
        } else {
            it = linkedHashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next3 = it.next();
                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                File file4 = (File) next3;
                Result.Companion companion11 = Result.INSTANCE;
                CoreBootLoader coreBootLoader6 = this;
                objM511constructorimpl2 = Result.m511constructorimpl(file4.getCanonicalPath());
                if (Result.m517isFailureimpl(objM511constructorimpl2)) {
                    objM511constructorimpl2 = null;
                }
                str = (String) objM511constructorimpl2;
                Result.Companion companion12 = Result.INSTANCE;
                CoreBootLoader coreBootLoader7 = this;
                Result.m511constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(file4)));
                if (str != null) {
                    ConcurrentHashMap.KeySetView<String, Boolean> keySetView3 = processLoadedExtDirs;
                    final Function1 function3 = new Function1() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(CoreBootLoader.removeExtension$lambda$101(str, (String) obj));
                        }
                    };
                    keySetView3.removeIf(new Predicate() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda15
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return ((Boolean) function3.invoke(obj)).booleanValue();
                        }
                    });
                }
            }
        }
        throw th;
    }

    static final boolean removeExtension$lambda$101(String str, String str2) {
        if (Intrinsics.areEqual(str2, str)) {
            return true;
        }
        Intrinsics.checkNotNull(str2);
        return StringsKt.startsWith$default(str2, new StringBuilder().append(str).append(File.separator).toString(), false, 2, (Object) null);
    }

    /* JADX INFO: compiled from: CoreBootLoader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/zcplay/shell/runtime/CoreBootLoader$TrialCandidate;", "", "handle", "Lcom/zcplay/shell/api/LoadedModuleHandle;", "plugin", "Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "<init>", "(Lcom/zcplay/shell/api/LoadedModuleHandle;Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;)V", "getHandle$shell_runtime", "()Lcom/zcplay/shell/api/LoadedModuleHandle;", "getPlugin$shell_runtime", "()Lcom/zcplay/plugin/sdk/ZkExtensionPlugin;", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TrialCandidate {
        private final LoadedModuleHandle handle;
        private final ZkExtensionPlugin plugin;

        public TrialCandidate(LoadedModuleHandle handle, ZkExtensionPlugin plugin) {
            Intrinsics.checkNotNullParameter(handle, "handle");
            Intrinsics.checkNotNullParameter(plugin, "plugin");
            this.handle = handle;
            this.plugin = plugin;
        }

        /* JADX INFO: renamed from: getHandle$shell_runtime, reason: from getter */
        public final LoadedModuleHandle getHandle() {
            return this.handle;
        }

        /* JADX INFO: renamed from: getPlugin$shell_runtime, reason: from getter */
        public final ZkExtensionPlugin getPlugin() {
            return this.plugin;
        }
    }

    public final synchronized TrialCandidate prepareTrial(final Context context, final String id, final byte[] raw, File dir) {
        LoadedModuleHandle loadedModuleHandleLoadChecked$shell_runtime;
        ZkExtensionPlugin zkExtensionPluginFpInstantiateMod;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (isBuiltIn(id)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        DualEngineClassLoader.CheckedArchive checkedArchiveVerifyArchive$shell_runtime = DualEngineClassLoader.INSTANCE.verifyArchive$shell_runtime(raw, verifier);
        ExtensionIdentity extensionIdentityIdentify$shell_runtime = identify$shell_runtime(checkedArchiveVerifyArchive$shell_runtime, id);
        if (!Intrinsics.areEqual(extensionIdentityIdentify$shell_runtime.getId(), id) || !extensionIdentityIdentify$shell_runtime.permits(false, true, new Function0() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CoreBootLoader.prepareTrial$lambda$103(context, id, raw));
            }
        }, new Function0() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CoreBootLoader.prepareTrial$lambda$104());
            }
        })) {
            throw new IllegalArgumentException("extension-trial-grant-required".toString());
        }
        fpAuditDependencies(checkedArchiveVerifyArchive$shell_runtime.getDescriptor());
        DualEngineClassLoader dualEngineClassLoader = DualEngineClassLoader.INSTANCE;
        ClassLoader classLoader = coreClassLoader;
        if (classLoader == null && (classLoader = shellClassLoader) == null) {
            classLoader = context.getClassLoader();
        }
        Intrinsics.checkNotNull(classLoader);
        loadedModuleHandleLoadChecked$shell_runtime = dualEngineClassLoader.loadChecked$shell_runtime(checkedArchiveVerifyArchive$shell_runtime, classLoader, dir);
        zkExtensionPluginFpInstantiateMod = fpInstantiateMod(loadedModuleHandleLoadChecked$shell_runtime);
        if (!Intrinsics.areEqual(zkExtensionPluginFpInstantiateMod.getMeta().getExtensionId(), id) || !Intrinsics.areEqual(zkExtensionPluginFpInstantiateMod.getMeta().getModuleId(), loadedModuleHandleLoadChecked$shell_runtime.getDescriptor().getId())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return new TrialCandidate(loadedModuleHandleLoadChecked$shell_runtime, zkExtensionPluginFpInstantiateMod);
    }

    static final boolean prepareTrial$lambda$103(Context context, String str, byte[] bArr) {
        Function4<? super Context, ? super String, ? super String, ? super Boolean, Boolean> function4 = accessCheck;
        return function4 != null && function4.invoke(context, str, ZkModSignatureVerifier.INSTANCE.sha256Hex(bArr), true).booleanValue();
    }

    public final synchronized void attachTrial(Context context, TrialCandidate candidate, long deadline) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        String extensionId = candidate.getPlugin().getMeta().getExtensionId();
        LoadedModuleHandle handle = candidate.getHandle();
        Map<String, LoadedModuleHandle> map = activeExtensions;
        LoadedModuleHandle loadedModuleHandle = map.get(extensionId);
        if (isBuiltIn(extensionId) || ((loadedModuleHandle != null && loadedModuleHandle != trialHandles.get(extensionId)) || deadline <= SystemClock.elapsedRealtime())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        PluginRuntimeHost pluginRuntimeHostDefaultPluginHost = defaultPluginHost(context);
        try {
            PluginRegistry.INSTANCE.limitTrial(extensionId, deadline);
            PluginRegistry.INSTANCE.registerPlugin(candidate.getPlugin(), handle.getClassLoader(), pluginRuntimeHostDefaultPluginHost, handle.getNativeLibDir(), handle.getAssetsDir());
            map.put(extensionId, handle);
            trialHandles.put(extensionId, handle);
        } catch (Exception e) {
            PluginRegistry.INSTANCE.unregisterPlugin(extensionId);
            if (loadedModuleHandle != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m511constructorimpl(fpInstantiateAndEnrollMod(loadedModuleHandle, pluginRuntimeHostDefaultPluginHost));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m511constructorimpl(ResultKt.createFailure(th));
                }
            }
            if (loadedModuleHandle == null) {
                PluginRegistry.INSTANCE.clearTrialLimit(extensionId);
                throw e;
            }
            throw e;
        }
    }

    public final synchronized Boolean cinemaPlaybackActive(String id) {
        ClassLoader classLoader;
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        LoadedModuleHandle loadedModuleHandle = trialHandles.get(id);
        boolean z = false;
        if (loadedModuleHandle == null || (classLoader = loadedModuleHandle.getClassLoader()) == null) {
            return false;
        }
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootLoader coreBootLoader = this;
            Class<?> clsLoadClass = classLoader.loadClass("com.zcplay.ext.cinema.CinemaSessionController");
            Object objInvoke = clsLoadClass.getMethod("getUiState", new Class[0]).invoke(clsLoadClass.getField("INSTANCE").get(null), new Object[0]);
            Object objInvoke2 = objInvoke.getClass().getMethod("getMode", new Class[0]).invoke(objInvoke, new Object[0]);
            Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.Enum<*>");
            Enum r6 = (Enum) objInvoke2;
            if (!Intrinsics.areEqual(r6.name(), "IDLE") && !Intrinsics.areEqual(r6.name(), "PHOTO")) {
                z = true;
            }
            objM511constructorimpl = Result.m511constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m517isFailureimpl(objM511constructorimpl)) {
            obj = objM511constructorimpl;
        }
        return (Boolean) obj;
    }

    public final synchronized void releaseTrial(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LoadedModuleHandle loadedModuleHandleRemove = trialHandles.remove(id);
        if (loadedModuleHandleRemove != null) {
            Map<String, LoadedModuleHandle> map = activeExtensions;
            if (map.get(id) == loadedModuleHandleRemove) {
                map.remove(id);
                PluginRegistry.INSTANCE.unregisterPlugin(id);
            }
        }
        PluginRegistry.INSTANCE.clearTrialLimit(id);
    }

    private final String fpInstantiateAndEnrollMod(LoadedModuleHandle loadedModuleHandle, PluginRuntimeHost pluginRuntimeHost) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        ZkExtensionPlugin zkExtensionPluginFpInstantiateMod = fpInstantiateMod(loadedModuleHandle);
        if (!Intrinsics.areEqual(zkExtensionPluginFpInstantiateMod.getMeta().getModuleId(), loadedModuleHandle.getDescriptor().getId())) {
            throw new IllegalArgumentException("extension-identity-mismatch".toString());
        }
        PluginRegistry.INSTANCE.registerPlugin(zkExtensionPluginFpInstantiateMod, loadedModuleHandle.getClassLoader(), pluginRuntimeHost, loadedModuleHandle.getNativeLibDir(), loadedModuleHandle.getAssetsDir());
        activeExtensions.put(zkExtensionPluginFpInstantiateMod.getMeta().getExtensionId(), loadedModuleHandle);
        return zkExtensionPluginFpInstantiateMod.getMeta().getExtensionId();
    }

    private final ZkExtensionPlugin fpInstantiateMod(LoadedModuleHandle loadedModuleHandle) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        String string = StringsKt.trim((CharSequence) loadedModuleHandle.getDescriptor().getEntryClass()).toString();
        if (StringsKt.isBlank(string)) {
            throw new IllegalArgumentException(("Extension " + loadedModuleHandle.getDescriptor().getId() + " missing entryClass").toString());
        }
        Object objNewInstance = loadedModuleHandle.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        if (!(objNewInstance instanceof ZkExtensionPlugin)) {
            throw new IllegalArgumentException(("Extension entry " + string + " must implement ZkExtensionPlugin").toString());
        }
        return (ZkExtensionPlugin) objNewInstance;
    }

    private final long fpOpManifestCode(byte[] bArr) throws IOException {
        ZipEntry nextEntry;
        ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
        try {
            ZipInputStream zipInputStream2 = zipInputStream;
            do {
                nextEntry = zipInputStream2.getNextEntry();
                if (nextEntry == null) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    return 0L;
                }
            } while (!Intrinsics.areEqual(nextEntry.getName(), ZkModPackageParser.MANIFEST_ENTRY));
            long j = new JSONObject(new String(ByteStreamsKt.readBytes(zipInputStream2), Charsets.UTF_8)).getLong("versionCode");
            CloseableKt.closeFinally(zipInputStream, null);
            return j;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipInputStream, th);
                throw th2;
            }
        }
    }

    private final String fpLocateCanonicalAddonUidHint(byte[] bArr) {
        Object objM511constructorimpl;
        Pair pair;
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootLoader coreBootLoader = this;
            ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
            try {
                ZipInputStream zipInputStream2 = zipInputStream;
                ZipEntry nextEntry = zipInputStream2.getNextEntry();
                while (true) {
                    if (nextEntry == null) {
                        pair = TuplesKt.to("", "");
                        CloseableKt.closeFinally(zipInputStream, null);
                        break;
                    }
                    if (!nextEntry.isDirectory() && Intrinsics.areEqual(nextEntry.getName(), ZkModPackageParser.MANIFEST_ENTRY)) {
                        JSONObject jSONObject = new JSONObject(new String(ByteStreamsKt.readBytes(zipInputStream2), Charsets.UTF_8));
                        String strOptString = jSONObject.optString(TtmlNode.ATTR_ID);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String string = StringsKt.trim((CharSequence) strOptString).toString();
                        String strOptString2 = jSONObject.optString("extensionId");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        pair = TuplesKt.to(string, StringsKt.trim((CharSequence) strOptString2).toString());
                        CloseableKt.closeFinally(zipInputStream, null);
                        break;
                    }
                    nextEntry = zipInputStream2.getNextEntry();
                }
                objM511constructorimpl = Result.m511constructorimpl(pair);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(zipInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th3));
        }
        Pair pair2 = TuplesKt.to("", "");
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = pair2;
        }
        Pair pair3 = (Pair) objM511constructorimpl;
        String str = (String) pair3.component1();
        String str2 = (String) pair3.component2();
        if (!StringsKt.isBlank(str2)) {
            return str2;
        }
        String str3 = builtInExtensionIds.get(str);
        if (str3 != null) {
            return str3;
        }
        if (StringsKt.startsWith$default(str, "ext-", false, 2, (Object) null) && str.length() > 4) {
            return StringsKt.replace$default(StringsKt.removePrefix(str, (CharSequence) "ext-"), '-', '_', false, 4, (Object) null);
        }
        String str4 = str;
        if (StringsKt.isBlank(str4)) {
            str4 = "ext_" + System.currentTimeMillis();
        }
        return str4;
    }

    public static /* synthetic */ String coreStringOverride$default(CoreBootLoader coreBootLoader, String str, Locale locale, int i, Object obj) {
        if ((i & 2) != 0) {
            locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        }
        return coreBootLoader.coreStringOverride(str, locale);
    }

    public final String coreStringOverride(String key, Locale locale) {
        File assetsDir;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(locale, "locale");
        LoadedModuleHandle loadedModuleHandle = activeCoreHandle;
        if (loadedModuleHandle != null && (assetsDir = loadedModuleHandle.getAssetsDir()) != null) {
            final File file = new File(assetsDir, "strings");
            if (!file.isDirectory()) {
                return null;
            }
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            String country = locale.getCountry();
            Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
            if (!StringsKt.isBlank(country)) {
                listCreateListBuilder.add(locale.getLanguage() + "-r" + locale.getCountry());
            }
            listCreateListBuilder.add(locale.getLanguage());
            listCreateListBuilder.add("en");
            for (String str : CollectionsKt.build(listCreateListBuilder)) {
                ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = coreStringsCache;
                final Function1 function1 = new Function1() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CoreBootLoader.coreStringOverride$lambda$117(file, (String) obj);
                    }
                };
                Map<String, String> mapComputeIfAbsent = concurrentHashMap.computeIfAbsent(str, new Function() { // from class: com.zcplay.shell.runtime.CoreBootLoader$$ExternalSyntheticLambda9
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return CoreBootLoader.coreStringOverride$lambda$118(function1, obj);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(mapComputeIfAbsent, "computeIfAbsent(...)");
                String str2 = mapComputeIfAbsent.get(key);
                if (str2 != null) {
                    return str2;
                }
            }
        }
        return null;
    }

    static final Map coreStringOverride$lambda$117(File file, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.fpPullStringJson(new File(file, it + ".json"));
    }

    static final Map coreStringOverride$lambda$118(Function1 function1, Object obj) {
        return (Map) function1.invoke(obj);
    }

    public final File coreAssetFile(String relativePath) throws IOException {
        File assetsDir;
        String strNormalizeEntryName$shell_runtime;
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        LoadedModuleHandle loadedModuleHandle = activeCoreHandle;
        if (loadedModuleHandle == null || (assetsDir = loadedModuleHandle.getAssetsDir()) == null || (strNormalizeEntryName$shell_runtime = ZkModPackageParser.INSTANCE.normalizeEntryName$shell_runtime(relativePath)) == null) {
            return null;
        }
        String canonicalPath = assetsDir.getCanonicalPath();
        File file = new File(assetsDir, strNormalizeEntryName$shell_runtime);
        if (file.isFile()) {
            String canonicalPath2 = file.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
            if (StringsKt.startsWith$default(canonicalPath2, canonicalPath + File.separator, false, 2, (Object) null)) {
                return file;
            }
        }
        return null;
    }

    public final String adbHelperClasspath(Context context) {
        Object objM511constructorimpl;
        Object obj;
        List<File> listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = context.getApplicationInfo().sourceDir;
        LoadedModuleHandle loadedModuleHandle = activeCoreHandle;
        File externalCacheDir = context.getExternalCacheDir();
        if (loadedModuleHandle == null || externalCacheDir == null) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootLoader coreBootLoader = this;
            File file = new File(externalCacheDir, "zcplay_adb_core_" + loadedModuleHandle.getSlotKey() + ".jar");
            if (!file.isFile() || file.length() < 128) {
                File[] fileArrListFiles = externalCacheDir.listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList = new ArrayList();
                    for (File file2 : fileArrListFiles) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt.startsWith$default(name, "zcplay_adb_core_", false, 2, (Object) null)) {
                            String name2 = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            if (StringsKt.endsWith$default(name2, ".jar", false, 2, (Object) null)) {
                                arrayList.add(file2);
                            }
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((File) it.next()).delete();
                    }
                }
                File[] fileArrListFiles2 = loadedModuleHandle.getModuleDir().listFiles();
                if (fileArrListFiles2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (File file3 : fileArrListFiles2) {
                        if (file3.isFile()) {
                            String name3 = file3.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            if (StringsKt.endsWith$default(name3, ".dex", false, 2, (Object) null)) {
                                arrayList2.add(file3);
                            }
                        }
                    }
                    listEmptyList = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.zcplay.shell.runtime.CoreBootLoader$adbHelperClasspath$lambda$129$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
                        }
                    });
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (listEmptyList.isEmpty()) {
                    Intrinsics.checkNotNull(str);
                    return str;
                }
                File file4 = new File(externalCacheDir, file.getName() + ".tmp." + System.nanoTime());
                OutputStream fileOutputStream = new FileOutputStream(file4);
                ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192));
                try {
                    ZipOutputStream zipOutputStream2 = zipOutputStream;
                    for (File file5 : listEmptyList) {
                        zipOutputStream2.putNextEntry(new ZipEntry(file5.getName()));
                        Intrinsics.checkNotNull(file5);
                        FileInputStream fileInputStream = new FileInputStream(file5);
                        try {
                            ByteStreamsKt.copyTo$default(fileInputStream, zipOutputStream2, 0, 2, null);
                            CloseableKt.closeFinally(fileInputStream, null);
                            zipOutputStream2.closeEntry();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileInputStream, th);
                                throw th2;
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipOutputStream, null);
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m511constructorimpl(Boolean.valueOf(file4.setReadable(true, false)));
                    } catch (Throwable th3) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m511constructorimpl(ResultKt.createFailure(th3));
                    }
                    if (file.exists()) {
                        file.delete();
                    }
                    if (!file4.renameTo(file)) {
                        throw new IllegalStateException("Failed to publish adb helper dex jar".toString());
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        CloseableKt.closeFinally(zipOutputStream, th4);
                        throw th5;
                    }
                }
            }
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m511constructorimpl(Boolean.valueOf(file.setReadable(true, false)));
            } catch (Throwable th6) {
                Result.Companion companion5 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th6));
            }
            objM511constructorimpl = Result.m511constructorimpl(file.getAbsolutePath() + File.pathSeparator + str);
        } catch (Throwable th7) {
            Result.Companion companion6 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th7));
        }
        if (Result.m514exceptionOrNullimpl(objM511constructorimpl) == null) {
            obj = objM511constructorimpl;
        } else {
            Intrinsics.checkNotNull(str);
            obj = str;
        }
        return (String) obj;
    }

    private final Map<String, String> fpPullStringJson(File file) {
        Object objM511constructorimpl;
        if (!file.isFile()) {
            return MapsKt.emptyMap();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootLoader coreBootLoader = this;
            JSONObject jSONObject = new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
            HashMap map = new HashMap(jSONObject.length());
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next, ""));
            }
            objM511constructorimpl = Result.m511constructorimpl(map);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        Map mapEmptyMap = MapsKt.emptyMap();
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = mapEmptyMap;
        }
        return (Map) objM511constructorimpl;
    }

    public final PluginRuntimeHost defaultPluginHost(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PluginRuntimeHost runtimeHost = PluginRegistry.INSTANCE.getRuntimeHost();
        if (runtimeHost != null) {
            return runtimeHost;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        DefaultShellPluginRuntimeHost defaultShellPluginRuntimeHost = new DefaultShellPluginRuntimeHost(context);
        PluginRegistry.INSTANCE.setRuntimeHost(defaultShellPluginRuntimeHost);
        return defaultShellPluginRuntimeHost;
    }

    public final void requestProcessRestart(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            Intent intentMakeRestartActivityTask = Intent.makeRestartActivityTask(launchIntentForPackage.getComponent());
            intentMakeRestartActivityTask.addFlags(268435456);
            context.startActivity(intentMakeRestartActivityTask);
        }
        Process.killProcess(Process.myPid());
    }

    public final synchronized void resetForTest() {
        accessCheck = null;
        stageBinding = null;
        bootstrapped = false;
        healthCheckScheduled = false;
        slotStore = null;
        foundationSlots = null;
        bootedFoundation = CollectionsKt.emptyList();
        bootedFoundationReleaseSha256 = "";
        runtimeRootDir = null;
        shellClassLoader = null;
        coreClassLoader = null;
        activeCoreHandle = null;
        isCoreReady = false;
        isInSafeMode = false;
        safeModeReason = "";
        bundledCoreVersionCode = 0;
        allowBundledExtensions = false;
        lastSourceApkPath = null;
        lastHostNativeLibDir = null;
        coreStringsCache.clear();
        activeExtensions.clear();
        extensionNames.clear();
        trialHandles.clear();
        processLoadedExtDirs.clear();
        PluginRegistry.INSTANCE.clearForTest();
    }
}
