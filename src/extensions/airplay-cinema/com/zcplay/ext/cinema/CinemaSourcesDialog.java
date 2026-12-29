package com.zcplay.ext.cinema;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaSourcesDialog.kt */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u0085\u00012\u00020\u0001:\n\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001e\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010M\u001a\u0002042\b\b\u0002\u0010N\u001a\u00020\bJ\b\u0010O\u001a\u000204H\u0002J\u0012\u0010P\u001a\u0002042\b\u0010Q\u001a\u0004\u0018\u00010RH\u0002J\b\u0010S\u001a\u000204H\u0002J\u0006\u0010T\u001a\u000204J\u000e\u0010U\u001a\u0002042\u0006\u0010V\u001a\u00020WJ\b\u0010X\u001a\u000204H\u0002J\b\u0010Y\u001a\u000204H\u0002J\u0010\u0010Z\u001a\u0002042\u0006\u0010[\u001a\u00020\bH\u0002J\b\u0010\\\u001a\u000204H\u0002J\b\u0010]\u001a\u000204H\u0002J\b\u0010^\u001a\u000204H\u0002J2\u0010_\u001a\u0002042\u0006\u0010`\u001a\u00020&2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020b0\u00072\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u0002040dH\u0002J\u0010\u0010e\u001a\u0002042\u0006\u0010Q\u001a\u00020RH\u0002JP\u0010f\u001a\u0002042\u0006\u0010`\u001a\u00020&2\u0006\u0010g\u001a\u00020&2\u0006\u0010h\u001a\u00020&2\u0006\u0010i\u001a\u00020&2\b\b\u0002\u0010j\u001a\u00020\b2\b\b\u0002\u0010k\u001a\u00020\b2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u0002040dH\u0002J\u0006\u0010m\u001a\u000204J\b\u0010n\u001a\u000204H\u0002J\u0016\u0010q\u001a\u0002042\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0002J\b\u0010s\u001a\u000204H\u0002J\u0010\u0010t\u001a\u00020\b2\u0006\u0010u\u001a\u00020\u0006H\u0002J\u0010\u0010v\u001a\u0002042\u0006\u0010u\u001a\u00020\u0006H\u0002J\u001e\u0010w\u001a\u0002042\u0006\u0010x\u001a\u00020&2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J\u000e\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0002J\b\u0010z\u001a\u000204H\u0002J\b\u0010{\u001a\u000204H\u0002J\u0010\u0010|\u001a\u00020&2\u0006\u0010}\u001a\u00020~H\u0002J\u0011\u0010\u007f\u001a\u0002042\u0007\u0010\u0080\u0001\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010.\u001a&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0/00\u0012\u0004\u0012\u00020&0/X\u0082\u000e¢\u0006\u0002\n\u0000R,\u00101\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0/0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00103\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R(\u00105\u001a\u001c\u0012\u0004\u0012\u00020&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0/\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010=\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010J\u001a\u00060KR\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020pX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0086\u0001"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSourcesDialog;", "", "activity", "Landroid/app/Activity;", "onPlay", "Lkotlin/Function2;", "Lcom/zcplay/ext/cinema/CinemaChannel;", "", "", "floating", "night", "Lkotlin/Function0;", "<init>", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;)V", "library", "Lcom/zcplay/ext/cinema/CinemaSourceLibrary;", "zh", "sourcePrefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "handler", "Landroid/os/Handler;", "worker", "Ljava/util/concurrent/ExecutorService;", "dialog", "Lcom/zcplay/ext/cinema/CinemaPanel;", "childDialog", "closed", "busy", "checkBatch", "", "checker", "checkedCount", "checkTotal", "skipUnavailable", "state", "Lcom/zcplay/ext/cinema/CinemaSourceSnapshot;", "sourceId", "", "group", "favoritesOnly", "availability", "Lcom/zcplay/ext/cinema/CinemaAvailability;", "query", "rows", "allChannels", "sourceNames", "", "Lkotlin/Pair;", "favorites", "", "detachState", "", "currentKey", "playing", "checkSuccess", "checkSummary", "compact", "pendingReload", "resetScroll", "refreshPending", "drafts", "", "status", "Landroid/widget/TextView;", "selectSource", "selectGroup", "favoriteFilter", "searchFilter", "checkButton", "availabilityButton", "skipButton", "list", "Landroid/widget/ListView;", "adapter", "Lcom/zcplay/ext/cinema/CinemaSourcesDialog$ChannelAdapter;", "empty", "show", "loadSnapshot", "clearFilters", "select", "source", "Lcom/zcplay/ext/cinema/CinemaSource;", "showAvailability", "close", "onDocument", "uri", "Landroid/net/Uri;", "showImportOptions", "openDocument", "showAddressInput", "import", "showSources", "showGroups", "showManage", "choose", "title", "options", "Lcom/zcplay/ext/cinema/CinemaPanelOption;", "onSelection", "Lkotlin/Function1;", "showSourceActions", "showInput", "hint", "initial", "action", "multiline", "allowEmpty", "submit", "reloadAfterHostResume", "updateActions", "refreshChecks", "Ljava/lang/Runnable;", "verifyChannels", "channels", "cancelChecks", "permitted", "channel", "play", "runWork", "busyText", "baseChannels", "updateStatus", "render", "importMessage", "result", "Lcom/zcplay/ext/cinema/CinemaPlaylist;", "toast", "message", "ImportResult", "Loaded", "ChannelRow", "ChannelAdapter", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaSourcesDialog {
    public static final String IMPORTED_DOCUMENT = "imported_document_id";
    public static final int OPEN_PLAYLIST_REQUEST = 22105;
    public static final String OPTIONS = "zk_airplay_channel_options";
    private static final String SKIP = "skip_unavailable_channel";
    private final Activity activity;
    private ChannelAdapter adapter;
    private List<CinemaChannel> allChannels;
    private CinemaAvailability availability;
    private TextView availabilityButton;
    private boolean busy;
    private int checkBatch;
    private TextView checkButton;
    private int checkSuccess;
    private String checkSummary;
    private int checkTotal;
    private int checkedCount;
    private ExecutorService checker;
    private CinemaPanel childDialog;
    private boolean closed;
    private boolean compact;
    private Pair<String, ? extends Map<String, String>> currentKey;
    private Function0<Unit> detachState;
    private CinemaPanel dialog;
    private final Map<String, String> drafts;
    private TextView empty;
    private TextView favoriteFilter;
    private Set<? extends Pair<String, ? extends Map<String, String>>> favorites;
    private boolean favoritesOnly;
    private final boolean floating;
    private String group;
    private final Handler handler;
    private final CinemaSourceLibrary library;
    private ListView list;
    private final Function0<Boolean> night;
    private final Function2<CinemaChannel, List<CinemaChannel>, Boolean> onPlay;
    private boolean pendingReload;
    private boolean playing;
    private String query;
    private final Runnable refreshChecks;
    private boolean refreshPending;
    private boolean resetScroll;
    private List<CinemaChannel> rows;
    private TextView searchFilter;
    private TextView selectGroup;
    private TextView selectSource;
    private TextView skipButton;
    private boolean skipUnavailable;
    private String sourceId;
    private Map<Pair<String, Map<String, String>>, String> sourceNames;
    private final SharedPreferences sourcePrefs;
    private CinemaSourceSnapshot state;
    private TextView status;
    private final ExecutorService worker;
    private final boolean zh;

    /* JADX WARN: Multi-variable type inference failed */
    public CinemaSourcesDialog(Activity activity, Function2<? super CinemaChannel, ? super List<CinemaChannel>, Boolean> function2, boolean z, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function2, "onPlay");
        Intrinsics.checkNotNullParameter(function0, "night");
        this.activity = activity;
        this.onPlay = function2;
        this.floating = z;
        this.night = function0;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.library = new CinemaSourceLibrary(applicationContext);
        this.zh = CinemaLanguageKt.fpTheaterChinese(activity);
        this.sourcePrefs = activity.getSharedPreferences(OPTIONS, 0);
        this.handler = new Handler(Looper.getMainLooper());
        this.worker = Executors.newSingleThreadExecutor();
        this.state = new CinemaSourceSnapshot(null, null, 3, null);
        this.availability = CinemaAvailability.ALL;
        this.query = "";
        this.rows = CollectionsKt.emptyList();
        this.allChannels = CollectionsKt.emptyList();
        this.sourceNames = MapsKt.emptyMap();
        this.favorites = SetsKt.emptySet();
        this.checkSummary = "";
        this.drafts = new LinkedHashMap();
        this.refreshChecks = new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                CinemaSourcesDialog.refreshChecks$lambda$76(this.f$0);
            }
        };
    }

    public /* synthetic */ CinemaSourcesDialog(final Activity activity, Function2 function2, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, function2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda28
            public final Object invoke() {
                return Boolean.valueOf(CinemaSourcesDialog._init_$lambda$0(activity));
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(Activity activity) {
        return CinemaTheme.INSTANCE.isNight(activity);
    }

    public static /* synthetic */ void show$default(CinemaSourcesDialog cinemaSourcesDialog, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        cinemaSourcesDialog.show(z);
    }

    public final void show(boolean loadSnapshot) {
        if (this.closed || this.activity.isFinishing() || this.activity.isDestroyed()) {
            return;
        }
        CinemaPanel cinemaPanel = this.dialog;
        if (cinemaPanel == null || !cinemaPanel.isShowing()) {
            final CinemaPanel cinemaPanel2 = new CinemaPanel(this.activity, this.zh ? "网络频道" : "Channels", ((Boolean) this.night.invoke()).booleanValue(), 810, 610);
            this.dialog = cinemaPanel2;
            this.skipUnavailable = this.sourcePrefs.getBoolean(SKIP, false);
            LinearLayout content = cinemaPanel2.getContent();
            final TextView textViewAction = cinemaPanel2.action(this.zh ? "导入源" : "Import", true, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda31
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$1(this.f$0);
                }
            });
            final TextView textViewAction$default = CinemaPanel.action$default(cinemaPanel2, this.zh ? "管理源" : "Manage", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda38
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$2(this.f$0);
                }
            }, 2, null);
            final TextView textViewAction$default2 = CinemaPanel.action$default(cinemaPanel2, this.zh ? "播放链接" : "Open URL", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda39
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$3(this.f$0);
                }
            }, 2, null);
            final TextView textViewAction$default3 = CinemaPanel.action$default(cinemaPanel2, this.zh ? "关闭" : "Close", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda40
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$4(cinemaPanel2);
                }
            }, 2, null);
            Iterator it = CollectionsKt.listOf(new TextView[]{textViewAction, textViewAction$default, textViewAction$default2, textViewAction$default3}).iterator();
            while (it.hasNext()) {
                cinemaPanel2.fpAppendHeadingOp((TextView) it.next());
            }
            this.selectSource = CinemaPanel.action$default(cinemaPanel2, this.zh ? "所有源" : "All sources", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda41
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$5(this.f$0);
                }
            }, 2, null);
            this.selectGroup = CinemaPanel.action$default(cinemaPanel2, this.zh ? "全部分组" : "All groups", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda42
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$6(this.f$0);
                }
            }, 2, null);
            this.favoriteFilter = CinemaPanel.action$default(cinemaPanel2, this.zh ? "收藏" : "Favorites", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda43
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$7(this.f$0);
                }
            }, 2, null);
            this.searchFilter = CinemaPanel.action$default(cinemaPanel2, this.zh ? "搜索" : "Search", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda44
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$9(this.f$0);
                }
            }, 2, null);
            View[] viewArr = new View[4];
            TextView textView = this.selectSource;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectSource");
                textView = null;
            }
            viewArr[0] = textView;
            TextView textView2 = this.selectGroup;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectGroup");
                textView2 = null;
            }
            viewArr[1] = textView2;
            TextView textView3 = this.favoriteFilter;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteFilter");
                textView3 = null;
            }
            viewArr[2] = textView3;
            TextView textView4 = this.searchFilter;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchFilter");
                textView4 = null;
            }
            viewArr[3] = textView4;
            cinemaPanel2.addActions(content, viewArr);
            TextView textViewLabel$default = CinemaPanel.label$default(cinemaPanel2, "", 12.0f, false, true, 4, null);
            textViewLabel$default.setPadding(0, cinemaPanel2.dp(6), 0, cinemaPanel2.dp(6));
            textViewLabel$default.setMaxLines(1);
            textViewLabel$default.setEllipsize(TextUtils.TruncateAt.END);
            this.status = textViewLabel$default;
            if (textViewLabel$default == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
                textViewLabel$default = null;
            }
            content.addView(textViewLabel$default);
            this.adapter = new ChannelAdapter(this, cinemaPanel2);
            ListView list = cinemaPanel2.list();
            ChannelAdapter channelAdapter = this.adapter;
            if (channelAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                channelAdapter = null;
            }
            list.setAdapter((ListAdapter) channelAdapter);
            list.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda45
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                    CinemaSourcesDialog.show$lambda$13$lambda$12(this.f$0, adapterView, view, i, j);
                }
            });
            this.list = list;
            TextView textViewLabel$default2 = CinemaPanel.label$default(cinemaPanel2, "", 15.0f, false, true, 4, null);
            textViewLabel$default2.setGravity(17);
            textViewLabel$default2.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda46
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CinemaSourcesDialog.show$lambda$15$lambda$14(this.f$0, view);
                }
            });
            this.empty = textViewLabel$default2;
            ListView listView = this.list;
            if (listView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("list");
                listView = null;
            }
            content.addView(listView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            TextView textView5 = this.empty;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("empty");
                textView5 = null;
            }
            content.addView(textView5, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            ListView listView2 = this.list;
            if (listView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("list");
                listView2 = null;
            }
            TextView textView6 = this.empty;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("empty");
                textView6 = null;
            }
            listView2.setEmptyView(textView6);
            TextView textView7 = this.selectSource;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectSource");
                textView7 = null;
            }
            TextView textView8 = this.selectGroup;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectGroup");
                textView8 = null;
            }
            TextView textView9 = this.favoriteFilter;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteFilter");
                textView9 = null;
            }
            TextView textView10 = this.searchFilter;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchFilter");
                textView10 = null;
            }
            Iterator it2 = CollectionsKt.listOf(new TextView[]{textView7, textView8, textView9, textView10}).iterator();
            while (it2.hasNext()) {
                ((TextView) it2.next()).setMaxLines(1);
            }
            this.checkButton = CinemaPanel.addFooter$default(cinemaPanel2, this.zh ? "检测列表" : "Test list", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda32
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$17(this.f$0);
                }
            }, 2, null);
            this.availabilityButton = CinemaPanel.addFooter$default(cinemaPanel2, this.zh ? "全部状态" : "All results", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda33
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$18(this.f$0);
                }
            }, 2, null);
            this.skipButton = CinemaPanel.addFooter$default(cinemaPanel2, "", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda34
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$21(this.f$0);
                }
            }, 2, null);
            cinemaPanel2.fpAdaptTop(new Function3() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda35
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CinemaSourcesDialog.show$lambda$22(this.f$0, cinemaPanel2, textViewAction$default2, textViewAction, textViewAction$default, textViewAction$default3, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (TextView) obj3);
                }
            });
            content.setFocusableInTouchMode(true);
            content.requestFocus();
            cinemaPanel2.show(new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda36
                public final Object invoke() {
                    return CinemaSourcesDialog.show$lambda$23(this.f$0, cinemaPanel2);
                }
            });
            this.currentKey = null;
            Function0<Unit> function0 = this.detachState;
            if (function0 != null) {
                function0.invoke();
            }
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = CinemaSessionController.INSTANCE.getUiState().fpFetchOriginRevision();
            this.detachState = CinemaSessionController.INSTANCE.addStateListener(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda37
                public final Object invoke(Object obj) {
                    return CinemaSourcesDialog.show$lambda$24(longRef, this, (CinemaUiState) obj);
                }
            });
            if (this.busy) {
                TextView textView11 = this.status;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status");
                    textView11 = null;
                }
                textView11.setText(this.zh ? "正在处理源列表…" : "Processing playlist…");
            }
            render();
            if (loadSnapshot) {
                fpReloadAfterPeerContinue();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$1(CinemaSourcesDialog cinemaSourcesDialog) {
        cinemaSourcesDialog.fpPresentIngestOptions();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$2(CinemaSourcesDialog cinemaSourcesDialog) {
        cinemaSourcesDialog.fpPresentManage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$3(CinemaSourcesDialog cinemaSourcesDialog) {
        cinemaSourcesDialog.fpPresentAddrIn(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$4(CinemaPanel cinemaPanel) {
        cinemaPanel.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$5(CinemaSourcesDialog cinemaSourcesDialog) {
        cinemaSourcesDialog.fpPresentSources();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$6(CinemaSourcesDialog cinemaSourcesDialog) {
        cinemaSourcesDialog.fpPresentGroups();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$7(CinemaSourcesDialog cinemaSourcesDialog) {
        cinemaSourcesDialog.favoritesOnly = !cinemaSourcesDialog.favoritesOnly;
        cinemaSourcesDialog.group = null;
        cinemaSourcesDialog.fpPurgeFilters();
        cinemaSourcesDialog.render();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$9(final CinemaSourcesDialog cinemaSourcesDialog) {
        boolean z = cinemaSourcesDialog.zh;
        showInput$default(cinemaSourcesDialog, z ? "搜索频道或分组" : "Search channels or groups", z ? "输入关键词" : "Enter a keyword", cinemaSourcesDialog.query, z ? "搜索" : "Search", false, true, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda26
            public final Object invoke(Object obj) {
                return CinemaSourcesDialog.show$lambda$9$lambda$8(this.f$0, (String) obj);
            }
        }, 16, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$9$lambda$8(CinemaSourcesDialog cinemaSourcesDialog, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        cinemaSourcesDialog.query = str;
        cinemaSourcesDialog.checkSummary = "";
        cinemaSourcesDialog.resetScroll = true;
        cinemaSourcesDialog.render();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$13$lambda$12(CinemaSourcesDialog cinemaSourcesDialog, AdapterView adapterView, View view, int i, long j) {
        CinemaChannel cinemaChannel;
        if (cinemaSourcesDialog.busy || (cinemaChannel = (CinemaChannel) CollectionsKt.getOrNull(cinemaSourcesDialog.rows, i)) == null) {
            return;
        }
        cinemaSourcesDialog.play(cinemaChannel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$15$lambda$14(CinemaSourcesDialog cinemaSourcesDialog, View view) {
        if (cinemaSourcesDialog.state.getSources().isEmpty() && !cinemaSourcesDialog.favoritesOnly) {
            cinemaSourcesDialog.fpPresentIngestOptions();
            return;
        }
        cinemaSourcesDialog.favoritesOnly = false;
        cinemaSourcesDialog.group = null;
        cinemaSourcesDialog.fpPurgeFilters();
        cinemaSourcesDialog.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$17(CinemaSourcesDialog cinemaSourcesDialog) {
        if (cinemaSourcesDialog.checker != null) {
            cinemaSourcesDialog.fpAbortChecks();
            String str = cinemaSourcesDialog.zh ? "已停止 · " : "Stopped · ";
            cinemaSourcesDialog.checkSummary = str + cinemaSourcesDialog.checkedCount + " / " + cinemaSourcesDialog.checkTotal;
            cinemaSourcesDialog.render();
        } else {
            cinemaSourcesDialog.fpConfirmChannels(cinemaSourcesDialog.rows);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$18(CinemaSourcesDialog cinemaSourcesDialog) {
        cinemaSourcesDialog.fpPresentAvailability();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$21(CinemaSourcesDialog cinemaSourcesDialog) {
        cinemaSourcesDialog.skipUnavailable = !cinemaSourcesDialog.skipUnavailable;
        CinemaChannel cinemaChannelFpLiveNetCh = CinemaSessionController.INSTANCE.fpLiveNetCh();
        if (cinemaChannelFpLiveNetCh != null) {
            List<CinemaChannel> listFpTheaterDegradeChannels = CinemaChannelHealthKt.fpTheaterDegradeChannels(cinemaChannelFpLiveNetCh, CollectionsKt.plus(cinemaSourcesDialog.allChannels, cinemaSourcesDialog.state.fpFetchFavorites()), cinemaSourcesDialog.rows, cinemaSourcesDialog.skipUnavailable);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFpTheaterDegradeChannels) {
                if (cinemaSourcesDialog.permitted((CinemaChannel) obj)) {
                    arrayList.add(obj);
                }
            }
            CinemaSessionController.INSTANCE.fpPatchNetAlternatives(cinemaChannelFpLiveNetCh, arrayList);
        }
        cinemaSourcesDialog.sourcePrefs.edit().putBoolean(SKIP, cinemaSourcesDialog.skipUnavailable).apply();
        cinemaSourcesDialog.fpPatchActions();
        cinemaSourcesDialog.toast(cinemaSourcesDialog.skipUnavailable ? cinemaSourcesDialog.zh ? "同台线路失败后自动换台" : "Skip to the next channel if all streams fail" : cinemaSourcesDialog.zh ? "仅尝试同台备用线路" : "Only try alternate streams for this channel");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x010d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0112  */
    /* JADX WARN: Code duplicated, block: B:76:0x011a  */
    public static final Unit show$lambda$22(CinemaSourcesDialog cinemaSourcesDialog, CinemaPanel cinemaPanel, TextView textView, TextView textView2, TextView textView3, TextView textView4, int i, int i2, TextView textView5) {
        CharSequence charSequence;
        String str;
        CharSequence charSequence2;
        String str2;
        CharSequence charSequence3;
        boolean z;
        TextView textView6;
        boolean z2;
        int i3;
        CharSequence charSequence4;
        Intrinsics.checkNotNullParameter(textView5, "heading");
        float fCoerceAtLeast = RangesKt.coerceAtLeast(cinemaSourcesDialog.activity.getResources().getConfiguration().fontScale, 1.0f);
        float f = i;
        int i4 = 0;
        boolean z3 = f < ((float) cinemaPanel.dp(cinemaSourcesDialog.zh ? 590 : 610)) * fCoerceAtLeast;
        cinemaSourcesDialog.compact = f < ((float) cinemaPanel.dp(cinemaSourcesDialog.zh ? 460 : 540)) * fCoerceAtLeast;
        textView.setVisibility(z3 ? 8 : 0);
        textView5.setTextSize(0, cinemaPanel.getUi().spPx(cinemaSourcesDialog.compact ? 16.0f : 21.0f));
        String str3 = "Channels";
        if (f >= cinemaPanel.dp(255) * fCoerceAtLeast) {
            if (cinemaSourcesDialog.zh) {
            }
            textView5.setText(charSequence);
            str = "Import";
            if (cinemaSourcesDialog.compact) {
                if (cinemaSourcesDialog.zh) {
                }
                textView2.setText(charSequence2);
                str2 = "Manage";
                if (cinemaSourcesDialog.compact) {
                    if (cinemaSourcesDialog.zh) {
                    }
                    textView3.setText(charSequence3);
                    if (!cinemaSourcesDialog.zh) {
                        if (f < cinemaPanel.dp(405) * fCoerceAtLeast) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (f < cinemaPanel.dp(260) * fCoerceAtLeast) {
                            i3 = 8;
                        } else {
                            i3 = 0;
                        }
                        textView5.setVisibility(i3);
                        textView4.setMinWidth(cinemaPanel.dp(48));
                        if (z2) {
                        }
                        textView4.setText(charSequence4);
                        textView4.setContentDescription("Close");
                    }
                    z = i2 < cinemaPanel.dp(300);
                    textView6 = cinemaSourcesDialog.status;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("status");
                        textView6 = null;
                    }
                    if (z && !cinemaSourcesDialog.busy && cinemaSourcesDialog.checker == null) {
                        i4 = 8;
                    }
                    textView6.setVisibility(i4);
                    cinemaSourcesDialog.fpPatchActions();
                    return Unit.INSTANCE;
                }
                if (cinemaSourcesDialog.zh) {
                    str2 = "管理";
                }
                charSequence3 = str2;
                textView3.setText(charSequence3);
                if (!cinemaSourcesDialog.zh) {
                    if (f < cinemaPanel.dp(405) * fCoerceAtLeast) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (f < cinemaPanel.dp(260) * fCoerceAtLeast) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    textView5.setVisibility(i3);
                    textView4.setMinWidth(cinemaPanel.dp(48));
                    if (z2) {
                    }
                    textView4.setText(charSequence4);
                    textView4.setContentDescription("Close");
                }
                if (i2 < cinemaPanel.dp(300)) {
                }
                textView6 = cinemaSourcesDialog.status;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status");
                    textView6 = null;
                }
                if (z) {
                    i4 = 8;
                }
                textView6.setVisibility(i4);
                cinemaSourcesDialog.fpPatchActions();
                return Unit.INSTANCE;
            }
            if (cinemaSourcesDialog.zh) {
                str = "导入";
            }
            charSequence2 = str;
            textView2.setText(charSequence2);
            str2 = "Manage";
            if (cinemaSourcesDialog.compact) {
                if (cinemaSourcesDialog.zh) {
                }
                textView3.setText(charSequence3);
                if (!cinemaSourcesDialog.zh) {
                    if (f < cinemaPanel.dp(405) * fCoerceAtLeast) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (f < cinemaPanel.dp(260) * fCoerceAtLeast) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    textView5.setVisibility(i3);
                    textView4.setMinWidth(cinemaPanel.dp(48));
                    if (z2) {
                    }
                    textView4.setText(charSequence4);
                    textView4.setContentDescription("Close");
                }
                if (i2 < cinemaPanel.dp(300)) {
                }
                textView6 = cinemaSourcesDialog.status;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status");
                    textView6 = null;
                }
                if (z) {
                    i4 = 8;
                }
                textView6.setVisibility(i4);
                cinemaSourcesDialog.fpPatchActions();
                return Unit.INSTANCE;
            }
            if (cinemaSourcesDialog.zh) {
                str2 = "管理";
            }
            charSequence3 = str2;
            textView3.setText(charSequence3);
            if (!cinemaSourcesDialog.zh) {
                if (f < cinemaPanel.dp(405) * fCoerceAtLeast) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (f < cinemaPanel.dp(260) * fCoerceAtLeast) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                textView5.setVisibility(i3);
                textView4.setMinWidth(cinemaPanel.dp(48));
                if (z2) {
                }
                textView4.setText(charSequence4);
                textView4.setContentDescription("Close");
            }
            if (i2 < cinemaPanel.dp(300)) {
            }
            textView6 = cinemaSourcesDialog.status;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
                textView6 = null;
            }
            if (z) {
                i4 = 8;
            }
            textView6.setVisibility(i4);
            cinemaSourcesDialog.fpPatchActions();
            return Unit.INSTANCE;
        }
        if (cinemaSourcesDialog.zh) {
            str3 = "频道";
        }
        charSequence = str3;
        textView5.setText(charSequence);
        str = "Import";
        if (cinemaSourcesDialog.compact) {
            if (cinemaSourcesDialog.zh) {
            }
            textView2.setText(charSequence2);
            str2 = "Manage";
            if (cinemaSourcesDialog.compact) {
                if (cinemaSourcesDialog.zh) {
                }
                textView3.setText(charSequence3);
                if (!cinemaSourcesDialog.zh) {
                    if (f < cinemaPanel.dp(405) * fCoerceAtLeast) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (f < cinemaPanel.dp(260) * fCoerceAtLeast) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    textView5.setVisibility(i3);
                    textView4.setMinWidth(cinemaPanel.dp(48));
                    if (z2) {
                    }
                    textView4.setText(charSequence4);
                    textView4.setContentDescription("Close");
                }
                if (i2 < cinemaPanel.dp(300)) {
                }
                textView6 = cinemaSourcesDialog.status;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status");
                    textView6 = null;
                }
                if (z) {
                    i4 = 8;
                }
                textView6.setVisibility(i4);
                cinemaSourcesDialog.fpPatchActions();
                return Unit.INSTANCE;
            }
            if (cinemaSourcesDialog.zh) {
                str2 = "管理";
            }
            charSequence3 = str2;
            textView3.setText(charSequence3);
            if (!cinemaSourcesDialog.zh) {
                if (f < cinemaPanel.dp(405) * fCoerceAtLeast) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (f < cinemaPanel.dp(260) * fCoerceAtLeast) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                textView5.setVisibility(i3);
                textView4.setMinWidth(cinemaPanel.dp(48));
                if (z2) {
                }
                textView4.setText(charSequence4);
                textView4.setContentDescription("Close");
            }
            if (i2 < cinemaPanel.dp(300)) {
            }
            textView6 = cinemaSourcesDialog.status;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
                textView6 = null;
            }
            if (z) {
                i4 = 8;
            }
            textView6.setVisibility(i4);
            cinemaSourcesDialog.fpPatchActions();
            return Unit.INSTANCE;
        }
        if (cinemaSourcesDialog.zh) {
            str = "导入";
        }
        charSequence2 = str;
        textView2.setText(charSequence2);
        str2 = "Manage";
        if (cinemaSourcesDialog.compact) {
            if (cinemaSourcesDialog.zh) {
            }
            textView3.setText(charSequence3);
            if (!cinemaSourcesDialog.zh) {
                if (f < cinemaPanel.dp(405) * fCoerceAtLeast) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (f < cinemaPanel.dp(260) * fCoerceAtLeast) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                textView5.setVisibility(i3);
                textView4.setMinWidth(cinemaPanel.dp(48));
                if (z2) {
                }
                textView4.setText(charSequence4);
                textView4.setContentDescription("Close");
            }
            if (i2 < cinemaPanel.dp(300)) {
            }
            textView6 = cinemaSourcesDialog.status;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
                textView6 = null;
            }
            if (z) {
                i4 = 8;
            }
            textView6.setVisibility(i4);
            cinemaSourcesDialog.fpPatchActions();
            return Unit.INSTANCE;
        }
        if (cinemaSourcesDialog.zh) {
            str2 = "管理";
        }
        charSequence3 = str2;
        textView3.setText(charSequence3);
        if (!cinemaSourcesDialog.zh) {
            if (f < cinemaPanel.dp(405) * fCoerceAtLeast) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (f < cinemaPanel.dp(260) * fCoerceAtLeast) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            textView5.setVisibility(i3);
            textView4.setMinWidth(cinemaPanel.dp(48));
            if (z2) {
            }
            textView4.setText(charSequence4);
            textView4.setContentDescription("Close");
        }
        if (i2 < cinemaPanel.dp(300)) {
        }
        textView6 = cinemaSourcesDialog.status;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView6 = null;
        }
        if (z) {
            i4 = 8;
        }
        textView6.setVisibility(i4);
        cinemaSourcesDialog.fpPatchActions();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$23(CinemaSourcesDialog cinemaSourcesDialog, CinemaPanel cinemaPanel) {
        if (cinemaSourcesDialog.dialog == cinemaPanel) {
            cinemaSourcesDialog.fpAbortChecks();
            Function0<Unit> function0 = cinemaSourcesDialog.detachState;
            if (function0 != null) {
                function0.invoke();
            }
            cinemaSourcesDialog.detachState = null;
            CinemaPanel cinemaPanel2 = cinemaSourcesDialog.childDialog;
            if (cinemaPanel2 != null) {
                cinemaPanel2.dismiss();
            }
            cinemaSourcesDialog.dialog = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$24(Ref.LongRef longRef, CinemaSourcesDialog cinemaSourcesDialog, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "info");
        if (cinemaUiState.fpFetchOriginRevision() > longRef.element) {
            longRef.element = cinemaUiState.fpFetchOriginRevision();
            cinemaSourcesDialog.fpReloadAfterPeerContinue();
        }
        CinemaChannel cinemaChannelFpLiveNetCh = CinemaSessionController.INSTANCE.fpLiveNetCh();
        ChannelAdapter channelAdapter = null;
        Pair<String, Map<String, String>> pairFpFetchBookmarkTok = cinemaChannelFpLiveNetCh != null ? cinemaChannelFpLiveNetCh.fpFetchBookmarkTok() : null;
        if (!Intrinsics.areEqual(cinemaSourcesDialog.currentKey, pairFpFetchBookmarkTok) || cinemaSourcesDialog.playing != cinemaUiState.isPlaying()) {
            cinemaSourcesDialog.currentKey = pairFpFetchBookmarkTok;
            cinemaSourcesDialog.playing = cinemaUiState.isPlaying();
            ChannelAdapter channelAdapter2 = cinemaSourcesDialog.adapter;
            if (channelAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                channelAdapter = channelAdapter2;
            }
            channelAdapter.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    private final void fpPurgeFilters() {
        this.query = "";
        this.availability = CinemaAvailability.ALL;
        this.checkSummary = "";
        this.resetScroll = true;
    }

    private final void select(CinemaSource source) {
        this.sourceId = source != null ? source.getId() : null;
        this.favoritesOnly = false;
        this.group = null;
        fpPurgeFilters();
        render();
    }

    private final void fpPresentAvailability() {
        int size;
        List<CinemaChannel> listFpOpMatchingChannels = CinemaChannelHealthKt.fpOpMatchingChannels(fpOpBaseChannels(), this.group, this.query, CinemaAvailability.ALL);
        Iterable<CinemaAvailability> entries = CinemaAvailability.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (CinemaAvailability cinemaAvailability : entries) {
            boolean z = false;
            if (cinemaAvailability == CinemaAvailability.ALL) {
                size = listFpOpMatchingChannels.size();
            } else {
                List<CinemaChannel> list = listFpOpMatchingChannels;
                if ((list instanceof Collection) && list.isEmpty()) {
                    size = 0;
                } else {
                    Iterator<T> it = list.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (cinemaAvailability.accepts(CinemaChannelHealth.INSTANCE.get((CinemaChannel) it.next())) && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    size = i;
                }
            }
            String strFpTheaterState = CinemaLanguageKt.fpTheaterState(cinemaAvailability.getLabel(), this.zh);
            String str = size + (this.zh ? " 个频道" : " channels");
            if (this.availability == cinemaAvailability) {
                z = true;
            }
            arrayList.add(new CinemaPanelOption(strFpTheaterState, str, z));
        }
        choose(this.zh ? "按检测结果筛选" : "Filter by test result", arrayList, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return CinemaSourcesDialog.showAvailability$lambda$27(this.f$0, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showAvailability$lambda$27(CinemaSourcesDialog cinemaSourcesDialog, int i) {
        cinemaSourcesDialog.availability = (CinemaAvailability) CinemaAvailability.getEntries().get(i);
        cinemaSourcesDialog.resetScroll = true;
        cinemaSourcesDialog.render();
        return Unit.INSTANCE;
    }

    public final void close() {
        this.closed = true;
        fpAbortChecks();
        Function0<Unit> function0 = this.detachState;
        if (function0 != null) {
            function0.invoke();
        }
        this.detachState = null;
        CinemaPanel cinemaPanel = this.childDialog;
        if (cinemaPanel != null) {
            cinemaPanel.dismiss();
        }
        CinemaPanel cinemaPanel2 = this.dialog;
        if (cinemaPanel2 != null) {
            cinemaPanel2.dismiss();
        }
        this.worker.shutdownNow();
        this.handler.removeCallbacksAndMessages(null);
    }

    public final void fpOpOnDocument(final Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.areEqual(uri.getScheme(), "content")) {
            CinemaPanel cinemaPanel = this.dialog;
            if (cinemaPanel == null || !cinemaPanel.isShowing()) {
                show(false);
            }
            fpOpRunWork(this.zh ? "正在读取文件…" : "Reading file…", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda4
                public final Object invoke() {
                    return CinemaSourcesDialog.onDocument$lambda$28(this.f$0, uri);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object onDocument$lambda$28(CinemaSourcesDialog cinemaSourcesDialog, Uri uri) throws FileNotFoundException {
        String str;
        CinemaDocumentImport cinemaDocumentImportFpIngestTheaterPlaylistDocument = CinemaPlaylistDocumentDelegateKt.fpIngestTheaterPlaylistDocument(cinemaSourcesDialog.activity, uri);
        String str2 = (cinemaSourcesDialog.zh ? "已载入 " : "Loaded ") + cinemaDocumentImportFpIngestTheaterPlaylistDocument.getSource().getChannels().size() + (cinemaSourcesDialog.zh ? " 个频道" : " channels");
        CinemaSource source = cinemaDocumentImportFpIngestTheaterPlaylistDocument.getSource();
        if (cinemaDocumentImportFpIngestTheaterPlaylistDocument.getSkipped() > 0) {
            str = (cinemaSourcesDialog.zh ? "，跳过 " : ", skipped ") + cinemaDocumentImportFpIngestTheaterPlaylistDocument.getSkipped() + (cinemaSourcesDialog.zh ? " 条" : " entries");
        } else {
            str = "";
        }
        return new ImportResult(source, str2 + str);
    }

    private final void fpPresentIngestOptions() {
        String str = this.zh ? "导入 M3U 源" : "Import M3U playlist";
        CinemaPanelOption[] cinemaPanelOptionArr = new CinemaPanelOption[4];
        cinemaPanelOptionArr[0] = new CinemaPanelOption(this.zh ? "粘贴订阅链接" : "Paste subscription URL", null, false, 6, null);
        cinemaPanelOptionArr[1] = new CinemaPanelOption(this.zh ? "选择本地文件" : "Choose a local file", null, false, 6, null);
        cinemaPanelOptionArr[2] = new CinemaPanelOption(this.zh ? "粘贴 M3U 内容" : "Paste M3U text", null, false, 6, null);
        cinemaPanelOptionArr[3] = new CinemaPanelOption(this.zh ? "播放单条链接" : "Play a single URL", null, false, 6, null);
        choose(str, CollectionsKt.listOf(cinemaPanelOptionArr), new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda24
            public final Object invoke(Object obj) {
                return CinemaSourcesDialog.showImportOptions$lambda$33(this.f$0, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showImportOptions$lambda$33(final CinemaSourcesDialog cinemaSourcesDialog, int i) {
        if (i == 0) {
            cinemaSourcesDialog.fpPresentAddrIn(true);
        } else if (i == 1) {
            cinemaSourcesDialog.openDocument();
        } else if (i == 2) {
            boolean z = cinemaSourcesDialog.zh;
            showInput$default(cinemaSourcesDialog, z ? "粘贴 M3U 内容" : "Paste M3U text", "#EXTM3U", "", z ? "导入" : "Import", true, false, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda20
                public final Object invoke(Object obj) {
                    return CinemaSourcesDialog.showImportOptions$lambda$33$lambda$32(this.f$0, (String) obj);
                }
            }, 32, null);
        } else if (i == 3) {
            cinemaSourcesDialog.fpPresentAddrIn(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showImportOptions$lambda$33$lambda$32(final CinemaSourcesDialog cinemaSourcesDialog, final String str) {
        Intrinsics.checkNotNullParameter(str, "raw");
        cinemaSourcesDialog.fpOpRunWork(cinemaSourcesDialog.zh ? "正在解析源列表…" : "Reading playlist…", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda6
            public final Object invoke() {
                return CinemaSourcesDialog.showImportOptions$lambda$33$lambda$32$lambda$31(str, cinemaSourcesDialog);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object showImportOptions$lambda$33$lambda$32$lambda$31(String str, CinemaSourcesDialog cinemaSourcesDialog) {
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > 2097152) {
            throw new IllegalArgumentException((cinemaSourcesDialog.zh ? "源列表最大支持 2 MB" : "Playlists must be 2 MB or smaller").toString());
        }
        CinemaPlaylist cinemaPlaylist = CinemaPlaylistReader.parse$default(CinemaPlaylistReader.INSTANCE, str, null, 2, null);
        if (cinemaPlaylist.fpVerifyHls() || cinemaPlaylist.getChannels().isEmpty()) {
            throw new IllegalArgumentException((cinemaSourcesDialog.zh ? "请输入包含频道的 M3U 列表" : "Enter an M3U playlist with channels").toString());
        }
        return new ImportResult(cinemaSourcesDialog.library.m102import(cinemaSourcesDialog.zh ? "粘贴的 M3U" : "Pasted M3U", null, cinemaPlaylist.getChannels()), cinemaSourcesDialog.fpIngestPacket(cinemaPlaylist));
    }

    private final void openDocument() {
        Object obj;
        boolean zFpEnterPlaylistDocumentPicker;
        if (this.floating) {
            zFpEnterPlaylistDocumentPicker = CinemaSessionController.INSTANCE.fpEnterPlaylistDocumentPicker();
        } else {
            try {
                Result.Companion companion = Result.Companion;
                CinemaSourcesDialog cinemaSourcesDialog = this;
                this.activity.startActivityForResult(CinemaPlaylistDocumentDelegateKt.fpTheaterPlaylistDocumentAct(), OPEN_PLAYLIST_REQUEST);
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            zFpEnterPlaylistDocumentPicker = Result.isSuccess-impl(obj);
        }
        if (zFpEnterPlaylistDocumentPicker) {
            return;
        }
        toast(this.zh ? "车机文件选择器不可用，可以粘贴 M3U 订阅链接" : "File picker unavailable. Paste an M3U URL instead.");
    }

    private final void fpPresentAddrIn(final boolean z) {
        String str;
        String str2;
        if (this.busy) {
            toast(this.zh ? "正在处理源列表，请稍候" : "Processing playlist. Please wait.");
            return;
        }
        boolean z2 = this.zh;
        if (z) {
            str = z2 ? "导入订阅链接" : "Import subscription URL";
        } else {
            str = z2 ? "播放视频链接" : "Play video URL";
        }
        String str3 = str;
        boolean z3 = this.zh;
        if (z) {
            str2 = z3 ? "导入" : "Import";
        } else {
            str2 = z3 ? "播放" : "Play";
        }
        showInput$default(this, str3, "https://…", "", str2, false, false, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda27
            public final Object invoke(Object obj) {
                return CinemaSourcesDialog.showAddressInput$lambda$40(this.f$0, z, (String) obj);
            }
        }, 48, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    /* JADX WARN: Code duplicated, block: B:20:0x0076  */
    public static final Unit showAddressInput$lambda$40(final CinemaSourcesDialog cinemaSourcesDialog, final boolean z, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "raw");
        final URL urlHttpUrl$default = CinemaPlaylistReader.httpUrl$default(CinemaPlaylistReader.INSTANCE, str, null, 2, null);
        if (urlHttpUrl$default == null) {
            cinemaSourcesDialog.toast(cinemaSourcesDialog.zh ? "请输入有效的 HTTP 或 HTTPS 链接" : "Enter a valid HTTP or HTTPS URL");
        } else if (!z) {
            String path = urlHttpUrl$default.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (StringsKt.endsWith(path, ".m3u", true)) {
                if (cinemaSourcesDialog.zh) {
                    str2 = "正在获取源列表…";
                } else {
                    str2 = "Fetching playlist…";
                }
                cinemaSourcesDialog.fpOpRunWork(str2, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda23
                    public final Object invoke() {
                        return CinemaSourcesDialog.showAddressInput$lambda$40$lambda$38(urlHttpUrl$default, z, cinemaSourcesDialog);
                    }
                });
            } else {
                String externalForm = urlHttpUrl$default.toExternalForm();
                Intrinsics.checkNotNullExpressionValue(externalForm, "toExternalForm(...)");
                String path2 = urlHttpUrl$default.getPath();
                Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                String strTake = StringsKt.take(StringsKt.substringAfterLast$default(path2, '/', (String) null, 2, (Object) null), 80);
                if (StringsKt.isBlank(strTake)) {
                    strTake = urlHttpUrl$default.getHost();
                }
                Intrinsics.checkNotNullExpressionValue(strTake, "ifBlank(...)");
                cinemaSourcesDialog.play(new CinemaChannel(externalForm, strTake, null, null, 12, null));
            }
        } else {
            if (cinemaSourcesDialog.zh) {
                str2 = "正在获取源列表…";
            } else {
                str2 = "Fetching playlist…";
            }
            cinemaSourcesDialog.fpOpRunWork(str2, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda23
                public final Object invoke() {
                    return CinemaSourcesDialog.showAddressInput$lambda$40$lambda$38(urlHttpUrl$default, z, cinemaSourcesDialog);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object showAddressInput$lambda$40$lambda$38(URL url, boolean z, CinemaSourcesDialog cinemaSourcesDialog) throws IOException {
        CinemaPlaylistReader cinemaPlaylistReader = CinemaPlaylistReader.INSTANCE;
        String externalForm = url.toExternalForm();
        Intrinsics.checkNotNullExpressionValue(externalForm, "toExternalForm(...)");
        Pair<URL, CinemaPlaylist> pairFpScanPeer = cinemaPlaylistReader.fpScanPeer(externalForm, CinemaSourcesDialog$showAddressInput$1$1$1.INSTANCE);
        URL url2 = (URL) pairFpScanPeer.component1();
        CinemaPlaylist cinemaPlaylist = (CinemaPlaylist) pairFpScanPeer.component2();
        String path = url2.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        String strTake = StringsKt.take(StringsKt.substringAfterLast$default(path, '/', (String) null, 2, (Object) null), 80);
        if (StringsKt.isBlank(strTake)) {
            strTake = url2.getHost();
        }
        String str = strTake;
        if (!cinemaPlaylist.fpVerifyHls()) {
            if (cinemaPlaylist.getChannels().isEmpty()) {
                throw new IllegalArgumentException((cinemaSourcesDialog.zh ? "此列表没有可导入的 HTTP / HTTPS 频道" : "No HTTP or HTTPS channels found").toString());
            }
            CinemaSourceLibrary cinemaSourceLibrary = cinemaSourcesDialog.library;
            Intrinsics.checkNotNull(str);
            return new ImportResult(cinemaSourceLibrary.m102import(str, url.toExternalForm(), cinemaPlaylist.getChannels()), cinemaSourcesDialog.fpIngestPacket(cinemaPlaylist));
        }
        if (z) {
            throw new IllegalArgumentException((cinemaSourcesDialog.zh ? "此地址是单条 HLS 播放流，请用「播放链接」打开" : "This is an HLS stream. Use Open URL to play it.").toString());
        }
        String externalForm2 = url2.toExternalForm();
        Intrinsics.checkNotNullExpressionValue(externalForm2, "toExternalForm(...)");
        Intrinsics.checkNotNull(str);
        return new CinemaChannel(externalForm2, str, null, null, 12, null);
    }

    private final void fpPresentSources() {
        final List<CinemaSource> sources = this.state.getSources();
        List listListOf = CollectionsKt.listOf(new CinemaPanelOption(this.zh ? "所有源" : "All sources", null, this.sourceId == null && !this.favoritesOnly, 2, null));
        List<CinemaSource> list = sources;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CinemaSource cinemaSource : list) {
            arrayList.add(new CinemaPanelOption(cinemaSource.getName(), cinemaSource.getChannels().size() + (this.zh ? " 个频道" : " channels"), Intrinsics.areEqual(cinemaSource.getId(), this.sourceId) && !this.favoritesOnly));
        }
        choose(this.zh ? "选择源" : "Select source", CollectionsKt.plus(listListOf, arrayList), new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda48
            public final Object invoke(Object obj) {
                return CinemaSourcesDialog.showSources$lambda$42(this.f$0, sources, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSources$lambda$42(CinemaSourcesDialog cinemaSourcesDialog, List list, int i) {
        cinemaSourcesDialog.select((CinemaSource) CollectionsKt.getOrNull(list, i - 1));
        return Unit.INSTANCE;
    }

    private final void fpPresentGroups() {
        List<CinemaChannel> listFpOpBaseChannels = fpOpBaseChannels();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFpOpBaseChannels, 10));
        Iterator<T> it = listFpOpBaseChannels.iterator();
        while (it.hasNext()) {
            arrayList.add(((CinemaChannel) it.next()).getGroup());
        }
        final List listSorted = CollectionsKt.sorted(CollectionsKt.distinct(arrayList));
        List listListOf = CollectionsKt.listOf(new CinemaPanelOption(this.zh ? "全部分组" : "All groups", null, this.group == null, 2, null));
        List<String> list = listSorted;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            String str2 = str;
            if (StringsKt.isBlank(str2)) {
                str2 = this.zh ? "未分组" : "Ungrouped";
            }
            arrayList2.add(new CinemaPanelOption(str2, null, Intrinsics.areEqual(str, this.group), 2, null));
        }
        choose(this.zh ? "选择分组" : "Select group", CollectionsKt.plus(listListOf, arrayList2), new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda22
            public final Object invoke(Object obj) {
                return CinemaSourcesDialog.showGroups$lambda$46(this.f$0, listSorted, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showGroups$lambda$46(CinemaSourcesDialog cinemaSourcesDialog, List list, int i) {
        cinemaSourcesDialog.group = (String) CollectionsKt.getOrNull(list, i - 1);
        cinemaSourcesDialog.fpPurgeFilters();
        cinemaSourcesDialog.render();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    private final void fpPresentManage() {
        String host;
        final List<CinemaSource> sources = this.state.getSources();
        if (sources.isEmpty()) {
            toast(this.zh ? "暂无已导入的源，请先点「导入」" : "No sources yet. Tap Import to add one.");
            return;
        }
        String str = this.zh ? "管理源列表" : "Manage sources";
        List<CinemaSource> list = sources;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CinemaSource cinemaSource : list) {
            String strFpFetchPeerUri = cinemaSource.fpFetchPeerUri();
            if (strFpFetchPeerUri != null) {
                URL urlHttpUrl$default = CinemaPlaylistReader.httpUrl$default(CinemaPlaylistReader.INSTANCE, strFpFetchPeerUri, null, 2, null);
                host = urlHttpUrl$default != null ? urlHttpUrl$default.getHost() : null;
                if (host == null) {
                    if (this.zh) {
                        host = "本地";
                    } else {
                        host = "Local";
                    }
                }
            } else if (this.zh) {
                host = "本地";
            } else {
                host = "Local";
            }
            arrayList.add(new CinemaPanelOption(cinemaSource.getName(), host + " · " + cinemaSource.getChannels().size() + (this.zh ? " 个频道" : " channels"), Intrinsics.areEqual(cinemaSource.getId(), this.sourceId)));
        }
        choose(str, arrayList, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return CinemaSourcesDialog.showManage$lambda$49(this.f$0, sources, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showManage$lambda$49(CinemaSourcesDialog cinemaSourcesDialog, List list, int i) {
        cinemaSourcesDialog.fpPresentOriginActions((CinemaSource) list.get(i));
        return Unit.INSTANCE;
    }

    private final void choose(String title, List<CinemaPanelOption> options, Function1<? super Integer, Unit> onSelection) {
        if (this.closed) {
            return;
        }
        if (this.busy) {
            toast(this.zh ? "正在处理源列表，请稍候" : "Processing playlist. Please wait.");
        } else {
            this.childDialog = CinemaPanel.Companion.choose$default(CinemaPanel.INSTANCE, this.activity, title, options, ((Boolean) this.night.invoke()).booleanValue(), null, onSelection, 16, null);
        }
    }

    private final void fpPresentOriginActions(final CinemaSource cinemaSource) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        linkedHashMap2.put(this.zh ? "查看频道" : "View channels", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda14
            public final Object invoke() {
                return CinemaSourcesDialog.showSourceActions$lambda$50(this.f$0, cinemaSource);
            }
        });
        final String strFpFetchPeerUri = cinemaSource.fpFetchPeerUri();
        if (strFpFetchPeerUri != null) {
            linkedHashMap2.put(this.zh ? "刷新订阅" : "Refresh subscription", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda15
                public final Object invoke() {
                    return CinemaSourcesDialog.showSourceActions$lambda$56$lambda$53(strFpFetchPeerUri, this, cinemaSource);
                }
            });
            linkedHashMap2.put(this.zh ? "编辑订阅地址" : "Edit subscription URL", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda16
                public final Object invoke() {
                    return CinemaSourcesDialog.showSourceActions$lambda$56$lambda$55(this.f$0, strFpFetchPeerUri, cinemaSource);
                }
            });
        }
        linkedHashMap2.put(this.zh ? "重命名" : "Rename", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda17
            public final Object invoke() {
                return CinemaSourcesDialog.showSourceActions$lambda$59(this.f$0, cinemaSource);
            }
        });
        linkedHashMap2.put(this.zh ? "移除这个源" : "Remove source", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda18
            public final Object invoke() {
                return CinemaSourcesDialog.showSourceActions$lambda$63(this.f$0, cinemaSource);
            }
        });
        String name = cinemaSource.getName();
        Set setKeySet = linkedHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Set<String> set = setKeySet;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (String str : set) {
            Intrinsics.checkNotNull(str);
            arrayList.add(new CinemaPanelOption(str, null, false, 6, null));
        }
        choose(name, arrayList, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda19
            public final Object invoke(Object obj) {
                return CinemaSourcesDialog.showSourceActions$lambda$65(linkedHashMap, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSourceActions$lambda$50(CinemaSourcesDialog cinemaSourcesDialog, CinemaSource cinemaSource) {
        cinemaSourcesDialog.select(cinemaSource);
        return Unit.INSTANCE;
    }

    private static final void showSourceActions$lambda$56$refresh(final CinemaSourcesDialog cinemaSourcesDialog, final CinemaSource cinemaSource, final String str) {
        cinemaSourcesDialog.fpOpRunWork(cinemaSourcesDialog.zh ? "正在刷新订阅…" : "Refreshing subscription…", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda30
            public final Object invoke() {
                return CinemaSourcesDialog.showSourceActions$lambda$56$refresh$lambda$52(str, cinemaSourcesDialog, cinemaSource);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object showSourceActions$lambda$56$refresh$lambda$52(String str, CinemaSourcesDialog cinemaSourcesDialog, CinemaSource cinemaSource) {
        CinemaPlaylist cinemaPlaylist = (CinemaPlaylist) CinemaPlaylistReader.INSTANCE.fpScanPeer(str, CinemaSourcesDialog$showSourceActions$2$refresh$1$parsed$1.INSTANCE).getSecond();
        if (cinemaPlaylist.fpVerifyHls() || cinemaPlaylist.getChannels().isEmpty()) {
            throw new IllegalArgumentException((cinemaSourcesDialog.zh ? "新列表没有可导入的频道，已保留上次列表" : "No usable channels found. Your previous playlist was kept.").toString());
        }
        return new ImportResult(cinemaSourcesDialog.library.refresh(cinemaSource.getId(), cinemaPlaylist.getChannels(), str), cinemaSourcesDialog.fpIngestPacket(cinemaPlaylist));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSourceActions$lambda$56$lambda$53(String str, CinemaSourcesDialog cinemaSourcesDialog, CinemaSource cinemaSource) {
        showSourceActions$lambda$56$refresh(cinemaSourcesDialog, cinemaSource, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSourceActions$lambda$56$lambda$55(final CinemaSourcesDialog cinemaSourcesDialog, String str, final CinemaSource cinemaSource) {
        boolean z = cinemaSourcesDialog.zh;
        showInput$default(cinemaSourcesDialog, z ? "编辑订阅地址" : "Edit subscription URL", "https://…", str, z ? "验证并保存" : "Verify & save", false, false, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda50
            public final Object invoke(Object obj) {
                return CinemaSourcesDialog.showSourceActions$lambda$56$lambda$55$lambda$54(this.f$0, cinemaSource, (String) obj);
            }
        }, 48, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSourceActions$lambda$56$lambda$55$lambda$54(CinemaSourcesDialog cinemaSourcesDialog, CinemaSource cinemaSource, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        showSourceActions$lambda$56$refresh(cinemaSourcesDialog, cinemaSource, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSourceActions$lambda$59(final CinemaSourcesDialog cinemaSourcesDialog, final CinemaSource cinemaSource) {
        boolean z = cinemaSourcesDialog.zh;
        showInput$default(cinemaSourcesDialog, z ? "重命名源" : "Rename source", z ? "源名称" : "Source name", cinemaSource.getName(), cinemaSourcesDialog.zh ? "保存" : "Save", false, false, new Function1() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return CinemaSourcesDialog.showSourceActions$lambda$59$lambda$58(this.f$0, cinemaSource, (String) obj);
            }
        }, 48, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSourceActions$lambda$59$lambda$58(final CinemaSourcesDialog cinemaSourcesDialog, final CinemaSource cinemaSource, final String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        cinemaSourcesDialog.fpOpRunWork(cinemaSourcesDialog.zh ? "正在保存…" : "Saving…", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda21
            public final Object invoke() {
                return CinemaSourcesDialog.showSourceActions$lambda$59$lambda$58$lambda$57(this.f$0, cinemaSource, str);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object showSourceActions$lambda$59$lambda$58$lambda$57(CinemaSourcesDialog cinemaSourcesDialog, CinemaSource cinemaSource, String str) {
        cinemaSourcesDialog.library.rename(cinemaSource.getId(), str);
        return cinemaSourcesDialog.zh ? "已保存" : "Saved";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSourceActions$lambda$63(final CinemaSourcesDialog cinemaSourcesDialog, final CinemaSource cinemaSource) {
        final CinemaPanel cinemaPanel = new CinemaPanel(cinemaSourcesDialog.activity, (cinemaSourcesDialog.zh ? "移除 " : "Remove ") + cinemaSource.getName() + (cinemaSourcesDialog.zh ? "？" : "?"), ((Boolean) cinemaSourcesDialog.night.invoke()).booleanValue(), 0, null, 24, null);
        cinemaPanel.getContent().addView(CinemaPanel.label$default(cinemaPanel, cinemaSourcesDialog.zh ? "已收藏的频道将保留。" : "Your favorite channels will be kept.", 15.0f, false, true, 4, null));
        CinemaPanel.addFooter$default(cinemaPanel, cinemaSourcesDialog.zh ? "取消" : "Cancel", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda2
            public final Object invoke() {
                return CinemaSourcesDialog.showSourceActions$lambda$63$lambda$60(cinemaPanel);
            }
        }, 2, null);
        cinemaPanel.fpAppendBottom(cinemaSourcesDialog.zh ? "移除" : "Remove", true, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda3
            public final Object invoke() {
                return CinemaSourcesDialog.showSourceActions$lambda$63$lambda$62(cinemaPanel, cinemaSourcesDialog, cinemaSource);
            }
        });
        cinemaSourcesDialog.childDialog = CinemaPanel.show$default(cinemaPanel, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSourceActions$lambda$63$lambda$60(CinemaPanel cinemaPanel) {
        cinemaPanel.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSourceActions$lambda$63$lambda$62(CinemaPanel cinemaPanel, final CinemaSourcesDialog cinemaSourcesDialog, final CinemaSource cinemaSource) {
        cinemaPanel.dismiss();
        cinemaSourcesDialog.fpAbortChecks();
        cinemaSourcesDialog.checkSummary = "";
        cinemaSourcesDialog.fpOpRunWork(cinemaSourcesDialog.zh ? "正在移除…" : "Removing…", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda0
            public final Object invoke() {
                return CinemaSourcesDialog.showSourceActions$lambda$63$lambda$62$lambda$61(this.f$0, cinemaSource);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object showSourceActions$lambda$63$lambda$62$lambda$61(CinemaSourcesDialog cinemaSourcesDialog, CinemaSource cinemaSource) {
        cinemaSourcesDialog.library.remove(cinemaSource.getId());
        return cinemaSourcesDialog.zh ? "已移除" : "Removed";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSourceActions$lambda$65(LinkedHashMap linkedHashMap, int i) {
        Collection collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ((Function0) CollectionsKt.elementAt(collectionValues, i)).invoke();
        return Unit.INSTANCE;
    }

    static /* synthetic */ void showInput$default(CinemaSourcesDialog cinemaSourcesDialog, String str, String str2, String str3, String str4, boolean z, boolean z2, Function1 function1, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        cinemaSourcesDialog.fpPresentIn(str, str2, str3, str4, z, z2, function1);
    }

    private final void fpPresentIn(final String str, final String str2, final String str3, String str4, boolean z, final boolean z2, Function1<? super String, Unit> function1) {
        int i;
        String str5;
        final Function1<? super String, Unit> function2;
        final CinemaPanel cinemaPanel = new CinemaPanel(this.activity, str, ((Boolean) this.night.invoke()).booleanValue(), 0, null, 24, null);
        final EditText editTextInput = cinemaPanel.input(str2);
        if (z) {
            i = 131072;
        } else {
            i = Intrinsics.areEqual(str2, "https://…") ? 16 : 0;
        }
        editTextInput.setInputType(i | 1);
        if (z) {
            editTextInput.setSingleLine(false);
            editTextInput.setMinLines(3);
            editTextInput.setMaxLines(6);
            editTextInput.setGravity(8388659);
            editTextInput.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(CinemaPlaylistReader.MAX_BYTES)});
        }
        if (Intrinsics.areEqual(str2, "https://…") && str3.length() == 0) {
            str5 = this.drafts.get(str);
            if (str5 == null) {
                str5 = "";
            }
        } else {
            str5 = str3;
        }
        editTextInput.setText(str5);
        editTextInput.setSelection(editTextInput.getText().length());
        cinemaPanel.getContent().addView(editTextInput, new LinearLayout.LayoutParams(-1, -2));
        CinemaPanel.addFooter$default(cinemaPanel, this.zh ? "取消" : "Cancel", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda9
            public final Object invoke() {
                return CinemaSourcesDialog.showInput$lambda$67(cinemaPanel);
            }
        }, 2, null);
        if (z2) {
            function2 = function1;
            CinemaPanel.addFooter$default(cinemaPanel, this.zh ? "清除" : "Clear", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda10
                public final Object invoke() {
                    return CinemaSourcesDialog.showInput$lambda$68(cinemaPanel, function2);
                }
            }, 2, null);
        } else {
            function2 = function1;
        }
        if (z || Intrinsics.areEqual(str2, "https://…")) {
            CinemaPanel.addFooter$default(cinemaPanel, this.zh ? "粘贴" : "Paste", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda11
                public final Object invoke() {
                    return CinemaSourcesDialog.showInput$lambda$70(this.f$0, editTextInput);
                }
            }, 2, null);
        }
        final Function1<? super String, Unit> function3 = function2;
        cinemaPanel.fpAppendBottom(str4, true, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda12
            public final Object invoke() {
                return CinemaSourcesDialog.showInput$lambda$71(editTextInput, z2, this, str2, str3, str, cinemaPanel, function3);
            }
        });
        this.childDialog = CinemaPanel.show$default(cinemaPanel, null, 1, null);
        editTextInput.requestFocus();
        editTextInput.post(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                CinemaSourcesDialog.showInput$lambda$72(cinemaPanel, this, editTextInput);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInput$lambda$67(CinemaPanel cinemaPanel) {
        cinemaPanel.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInput$lambda$68(CinemaPanel cinemaPanel, Function1 function1) {
        cinemaPanel.dismiss();
        function1.invoke("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInput$lambda$70(CinemaSourcesDialog cinemaSourcesDialog, EditText editText) {
        ClipData.Item itemAt;
        ClipboardManager clipboardManager = (ClipboardManager) cinemaSourcesDialog.activity.getSystemService(ClipboardManager.class);
        CharSequence text = null;
        ClipData primaryClip = clipboardManager != null ? clipboardManager.getPrimaryClip() : null;
        if (primaryClip != null) {
            if (primaryClip.getItemCount() <= 0) {
                primaryClip = null;
            }
            if (primaryClip != null && (itemAt = primaryClip.getItemAt(0)) != null) {
                text = itemAt.getText();
            }
        }
        if (text == null || StringsKt.isBlank(text)) {
            cinemaSourcesDialog.toast(cinemaSourcesDialog.zh ? "剪贴板没有文字" : "The clipboard has no text");
        } else {
            editText.setText(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInput$lambda$71(EditText editText, boolean z, CinemaSourcesDialog cinemaSourcesDialog, String str, String str2, String str3, CinemaPanel cinemaPanel, Function1 function1) {
        String string = StringsKt.trim(editText.getText().toString()).toString();
        if (StringsKt.isBlank(string) && !z) {
            editText.setError(cinemaSourcesDialog.zh ? "请输入内容" : "Enter some text");
        } else if (Intrinsics.areEqual(str, "https://…") && CinemaPlaylistReader.httpUrl$default(CinemaPlaylistReader.INSTANCE, string, null, 2, null) == null) {
            editText.setError(cinemaSourcesDialog.zh ? "请输入有效的 HTTP 或 HTTPS 地址" : "Enter a valid HTTP or HTTPS URL");
        } else {
            if (Intrinsics.areEqual(str, "https://…") && str2.length() == 0) {
                cinemaSourcesDialog.drafts.put(str3, string);
            }
            cinemaPanel.dismiss();
            function1.invoke(string);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInput$lambda$72(CinemaPanel cinemaPanel, CinemaSourcesDialog cinemaSourcesDialog, EditText editText) {
        InputMethodManager inputMethodManager;
        if (!cinemaPanel.isShowing() || (inputMethodManager = (InputMethodManager) cinemaSourcesDialog.activity.getSystemService(InputMethodManager.class)) == null) {
            return;
        }
        inputMethodManager.showSoftInput(editText, 1);
    }

    public final void fpReloadAfterPeerContinue() {
        CinemaPanel cinemaPanel = this.dialog;
        if (cinemaPanel == null || !cinemaPanel.isShowing() || this.closed) {
            return;
        }
        if (this.busy) {
            this.pendingReload = true;
        } else {
            fpOpRunWork(this.zh ? "正在读取源列表…" : "Loading playlist…", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda51
                public final Object invoke() {
                    return CinemaSourcesDialog.reloadAfterHostResume$lambda$73();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object reloadAfterHostResume$lambda$73() {
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    private final void fpPatchActions() {
        TextView textView;
        Object next;
        String name;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        CinemaPanel cinemaPanel = this.dialog;
        if (cinemaPanel == null) {
            return;
        }
        Iterator<T> it = this.state.getSources().iterator();
        do {
            textView = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CinemaSource) next).getId(), this.sourceId));
        CinemaSource cinemaSource = (CinemaSource) next;
        TextView textView2 = this.selectSource;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSource");
            textView2 = null;
        }
        String str8 = "所有源";
        if (this.favoritesOnly) {
            if (!this.zh) {
                str8 = "Sources";
            }
        } else if (cinemaSource != null && (name = cinemaSource.getName()) != null) {
            str8 = name;
        } else if (!this.zh) {
            if (this.compact) {
                str8 = "Sources";
            } else {
                str8 = "All sources";
            }
        }
        textView2.setText(str8);
        TextView textView3 = this.selectSource;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSource");
            textView3 = null;
        }
        String str9 = this.zh ? "选择源 · " : "Source · ";
        TextView textView4 = this.selectSource;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSource");
            textView4 = null;
        }
        textView3.setContentDescription(str9 + ((Object) textView4.getText()));
        TextView textView5 = this.selectGroup;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectGroup");
            textView5 = null;
        }
        String str10 = this.group;
        if (str10 != null) {
            String str11 = str10;
            if (StringsKt.isBlank(str11)) {
                str11 = this.zh ? "未分组" : "Ungrouped";
            }
            str = str11;
        } else if (this.compact) {
            str = this.zh ? "分组" : "Groups";
        } else {
            str = this.zh ? "全部分组" : "All groups";
        }
        textView5.setText(str);
        TextView textView6 = this.selectGroup;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectGroup");
            textView6 = null;
        }
        String str12 = this.zh ? "选择分组 · " : "Group · ";
        TextView textView7 = this.selectGroup;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectGroup");
            textView7 = null;
        }
        textView6.setContentDescription(str12 + ((Object) textView7.getText()));
        TextView textView8 = this.favoriteFilter;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("favoriteFilter");
            textView8 = null;
        }
        if (this.compact) {
            str2 = this.zh ? "收藏" : "Favs";
        } else {
            String str13 = this.zh ? "收藏 " : "Favorites ";
            str2 = str13 + this.favorites.size();
        }
        textView8.setText(str2);
        TextView textView9 = this.searchFilter;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchFilter");
            textView9 = null;
        }
        if (this.query.length() == 0) {
            str3 = this.zh ? "搜索" : "Search";
        } else {
            str3 = this.query;
        }
        textView9.setText(str3);
        TextView textView10 = this.searchFilter;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchFilter");
            textView10 = null;
        }
        String str14 = this.zh ? "搜索频道或分组 " : "Search channels or groups ";
        textView10.setContentDescription(str14 + this.query);
        TextView textView11 = this.checkButton;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkButton");
            textView11 = null;
        }
        if (this.checker != null) {
            str4 = this.zh ? "停止检测" : "Stop test";
        } else if (this.availability == CinemaAvailability.DOWN) {
            str4 = this.zh ? "重测异常" : "Retest";
        } else {
            str4 = this.zh ? "检测列表" : "Test list";
        }
        textView11.setText(str4);
        TextView textView12 = this.checkButton;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkButton");
            textView12 = null;
        }
        boolean z = false;
        textView12.setEnabled((this.checker == null && (this.rows.isEmpty() || this.busy)) ? false : true);
        TextView textView13 = this.checkButton;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkButton");
            textView13 = null;
        }
        TextView textView14 = this.checkButton;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkButton");
            textView14 = null;
        }
        textView13.setAlpha(textView14.isEnabled() ? 1.0f : 0.5f);
        TextView textView15 = this.availabilityButton;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availabilityButton");
            textView15 = null;
        }
        textView15.setText((!this.zh && this.compact && this.availability == CinemaAvailability.ALL) ? "All" : CinemaLanguageKt.fpTheaterState(this.availability.getLabel(), this.zh));
        TextView textView16 = this.skipButton;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skipButton");
            textView16 = null;
        }
        if (this.compact) {
            str5 = this.zh ? "跳台" : "Skip";
        } else {
            str5 = this.zh ? "失效跳台" : "Auto-skip";
        }
        if (this.skipUnavailable) {
            str6 = this.zh ? " · 开" : " · On";
        } else {
            str6 = this.zh ? " · 关" : " · Off";
        }
        textView16.setText(str5.concat(str6));
        TextView textView17 = this.skipButton;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skipButton");
            textView17 = null;
        }
        boolean z2 = this.zh;
        String str15 = z2 ? "同台备用线路失败后自动切换到下一频道，" : "Skip when all streams fail, ";
        if (this.skipUnavailable) {
            str7 = z2 ? "已开启" : "on";
        } else {
            str7 = z2 ? "已关闭" : "off";
        }
        textView17.setContentDescription(str15.concat(str7));
        TextView textView18 = this.skipButton;
        if (textView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skipButton");
            textView18 = null;
        }
        cinemaPanel.fpCommitOpLook(textView18, this.skipUnavailable);
        TextView textView19 = this.availabilityButton;
        if (textView19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("availabilityButton");
            textView19 = null;
        }
        cinemaPanel.fpCommitOpLook(textView19, this.availability != CinemaAvailability.ALL);
        TextView textView20 = this.favoriteFilter;
        if (textView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("favoriteFilter");
            textView20 = null;
        }
        cinemaPanel.fpCommitOpLook(textView20, this.favoritesOnly);
        TextView textView21 = this.searchFilter;
        if (textView21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchFilter");
            textView21 = null;
        }
        cinemaPanel.fpCommitOpLook(textView21, this.query.length() > 0);
        TextView textView22 = this.selectGroup;
        if (textView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectGroup");
            textView22 = null;
        }
        cinemaPanel.fpCommitOpLook(textView22, this.group != null);
        TextView textView23 = this.selectSource;
        if (textView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSource");
        } else {
            textView = textView23;
        }
        if (cinemaSource != null && !this.favoritesOnly) {
            z = true;
        }
        cinemaPanel.fpCommitOpLook(textView, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshChecks$lambda$76(CinemaSourcesDialog cinemaSourcesDialog) {
        CinemaPanel cinemaPanel;
        cinemaSourcesDialog.refreshPending = false;
        if (cinemaSourcesDialog.closed || (cinemaPanel = cinemaSourcesDialog.dialog) == null || !cinemaPanel.isShowing() || cinemaSourcesDialog.busy) {
            return;
        }
        if (cinemaSourcesDialog.availability != CinemaAvailability.ALL) {
            cinemaSourcesDialog.render();
            return;
        }
        cinemaSourcesDialog.fpPatchState();
        ChannelAdapter channelAdapter = cinemaSourcesDialog.adapter;
        if (channelAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            channelAdapter = null;
        }
        channelAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpConfirmChannels(List<CinemaChannel> list) {
        if (this.busy) {
            return;
        }
        if (this.checker != null) {
            toast(this.zh ? "请先停止当前检测" : "Stop the current test first");
            return;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((CinemaChannel) obj).fpFetchBookmarkTok())) {
                arrayList.add(obj);
            }
        }
        final ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return;
        }
        this.checkedCount = 0;
        this.checkSuccess = 0;
        this.checkSummary = "";
        this.checkTotal = arrayList2.size();
        final int i = this.checkBatch + 1;
        this.checkBatch = i;
        final AtomicInteger atomicInteger = new AtomicInteger();
        int iMin = Math.min(4, arrayList2.size());
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(iMin);
        this.checker = executorServiceNewFixedThreadPool;
        TextView textView = this.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setVisibility(0);
        render();
        for (int i2 = 0; i2 < iMin; i2++) {
            executorServiceNewFixedThreadPool.execute(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    CinemaSourcesDialog.verifyChannels$lambda$80$lambda$79(arrayList2, atomicInteger, this, i);
                }
            });
        }
        executorServiceNewFixedThreadPool.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verifyChannels$lambda$80$lambda$79(List list, AtomicInteger atomicInteger, final CinemaSourcesDialog cinemaSourcesDialog, final int i) {
        final CinemaChannel cinemaChannel;
        final CinemaChannelCheck cinemaChannelCheck;
        while (!Thread.currentThread().isInterrupted() && (cinemaChannel = (CinemaChannel) CollectionsKt.getOrNull(list, atomicInteger.getAndIncrement())) != null) {
            try {
                cinemaChannelCheck = CinemaChannelHealth.check$default(CinemaChannelHealth.INSTANCE, cinemaChannel, null, 2, null);
            } catch (Exception unused) {
                if (Thread.currentThread().isInterrupted()) {
                    return;
                } else {
                    cinemaChannelCheck = new CinemaChannelCheck(false, cinemaSourcesDialog.zh ? "检测未完成" : "Test incomplete", 0L, 4, null);
                }
            }
            if (Thread.currentThread().isInterrupted()) {
                return;
            } else {
                cinemaSourcesDialog.handler.post(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda49
                    @Override // java.lang.Runnable
                    public final void run() {
                        CinemaSourcesDialog.verifyChannels$lambda$80$lambda$79$lambda$78(this.f$0, i, cinemaChannel, cinemaChannelCheck);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verifyChannels$lambda$80$lambda$79$lambda$78(CinemaSourcesDialog cinemaSourcesDialog, int i, CinemaChannel cinemaChannel, CinemaChannelCheck cinemaChannelCheck) {
        String str;
        if (cinemaSourcesDialog.closed || i != cinemaSourcesDialog.checkBatch) {
            return;
        }
        CinemaChannelHealth.INSTANCE.put(cinemaChannel, cinemaChannelCheck);
        cinemaSourcesDialog.checkedCount++;
        if (cinemaChannelCheck.fpFetchReachable()) {
            cinemaSourcesDialog.checkSuccess++;
        }
        int i2 = cinemaSourcesDialog.checkedCount;
        int i3 = cinemaSourcesDialog.checkTotal;
        if (i2 == i3) {
            cinemaSourcesDialog.checker = null;
            if (i3 == 1) {
                str = cinemaChannel.getTitle() + " · " + CinemaLanguageKt.fpTheaterState(cinemaChannelCheck.getLabel(), cinemaSourcesDialog.zh);
            } else {
                boolean z = cinemaSourcesDialog.zh;
                String str2 = z ? "可连接 " : "Online ";
                int i4 = cinemaSourcesDialog.checkSuccess;
                str = str2 + i4 + (z ? " · 异常 " : " · Failed ") + (i3 - i4);
            }
            cinemaSourcesDialog.checkSummary = str;
            cinemaSourcesDialog.handler.removeCallbacks(cinemaSourcesDialog.refreshChecks);
            cinemaSourcesDialog.refreshPending = false;
            cinemaSourcesDialog.render();
            return;
        }
        if (cinemaSourcesDialog.refreshPending) {
            return;
        }
        cinemaSourcesDialog.refreshPending = true;
        cinemaSourcesDialog.handler.postDelayed(cinemaSourcesDialog.refreshChecks, 200L);
    }

    private final void fpAbortChecks() {
        this.checkBatch++;
        this.handler.removeCallbacks(this.refreshChecks);
        this.refreshPending = false;
        ExecutorService executorService = this.checker;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        this.checker = null;
    }

    private final boolean permitted(CinemaChannel channel) {
        URL urlHttpUrl$default = CinemaPlaylistReader.httpUrl$default(CinemaPlaylistReader.INSTANCE, channel.getUrl(), null, 2, null);
        if (urlHttpUrl$default == null) {
            return false;
        }
        try {
            CinemaSourcesDialogKt.verifyCinemaUrlNetwork(urlHttpUrl$default);
            return true;
        } catch (IllegalArgumentException unused) {
            CinemaChannelHealth.INSTANCE.put(channel, new CinemaChannelCheck(false, this.zh ? "网络策略限制" : "Blocked by network policy", 0L, 4, null));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void play(CinemaChannel channel) {
        List listPlus = CollectionsKt.plus(CollectionsKt.listOf(channel), CinemaChannelHealthKt.fpTheaterDegradeChannels(channel, CollectionsKt.plus(this.allChannels, this.state.fpFetchFavorites()), this.rows, this.skipUnavailable));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPlus) {
            if (permitted((CinemaChannel) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            toast(this.zh ? "链接无效或系统限制 HTTP，请选择 HTTPS 频道" : "Invalid URL or HTTP blocked. Choose an HTTPS channel.");
            render();
            return;
        }
        CinemaChannel cinemaChannel = (CinemaChannel) CollectionsKt.first(arrayList2);
        if (((Boolean) this.onPlay.invoke(cinemaChannel, CollectionsKt.drop(arrayList2, 1))).booleanValue()) {
            if (!Intrinsics.areEqual(cinemaChannel, channel)) {
                String str = this.zh ? "当前链接受限，已尝试 " : "Link blocked. Trying ";
                toast(str + cinemaChannel.getTitle());
            }
            CinemaPanel cinemaPanel = this.dialog;
            if (cinemaPanel != null) {
                cinemaPanel.dismiss();
                return;
            }
            return;
        }
        toast(this.zh ? "播放界面暂未就绪，请重试" : "Player not ready. Try again.");
    }

    /* JADX INFO: compiled from: CinemaSourcesDialog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSourcesDialog$ImportResult;", "", "source", "Lcom/zcplay/ext/cinema/CinemaSource;", "message", "", "<init>", "(Lcom/zcplay/ext/cinema/CinemaSource;Ljava/lang/String;)V", "getSource", "()Lcom/zcplay/ext/cinema/CinemaSource;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class ImportResult {
        private final String message;
        private final CinemaSource source;

        public static /* synthetic */ ImportResult copy$default(ImportResult importResult, CinemaSource cinemaSource, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                cinemaSource = importResult.source;
            }
            if ((i & 2) != 0) {
                str = importResult.message;
            }
            return importResult.copy(cinemaSource, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CinemaSource getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final ImportResult copy(CinemaSource source, String message) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ImportResult(source, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImportResult)) {
                return false;
            }
            ImportResult importResult = (ImportResult) other;
            return Intrinsics.areEqual(this.source, importResult.source) && Intrinsics.areEqual(this.message, importResult.message);
        }

        public int hashCode() {
            return (this.source.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "ImportResult(source=" + this.source + ", message=" + this.message + ")";
        }

        public ImportResult(CinemaSource cinemaSource, String str) {
            Intrinsics.checkNotNullParameter(cinemaSource, "source");
            Intrinsics.checkNotNullParameter(str, "message");
            this.source = cinemaSource;
            this.message = str;
        }

        public final String getMessage() {
            return this.message;
        }

        public final CinemaSource getSource() {
            return this.source;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpRunWork(String str, final Function0<? extends Object> function0) {
        if (this.closed) {
            return;
        }
        if (this.busy) {
            toast(this.zh ? "正在处理源列表，请稍候" : "Processing playlist. Please wait.");
            return;
        }
        this.busy = true;
        TextView textView = this.status;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView3 = this.status;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView2 = textView3;
        }
        textView2.setText(str);
        final CinemaPanel cinemaPanel = this.dialog;
        this.worker.execute(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                CinemaSourcesDialog.runWork$lambda$94(this.f$0, function0, cinemaPanel);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runWork$lambda$94(final CinemaSourcesDialog cinemaSourcesDialog, Function0 function0, final CinemaPanel cinemaPanel) {
        final Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Object objInvoke = function0.invoke();
            CinemaSourceSnapshot cinemaSourceSnapshotSnapshot = cinemaSourcesDialog.library.snapshot();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<CinemaSource> sources = cinemaSourceSnapshotSnapshot.getSources();
            ArrayList arrayList = new ArrayList();
            for (CinemaSource cinemaSource : sources) {
                List<CinemaChannel> channels = cinemaSource.getChannels();
                Iterator<T> it = channels.iterator();
                while (it.hasNext()) {
                    linkedHashMap.putIfAbsent(((CinemaChannel) it.next()).fpFetchBookmarkTok(), cinemaSource.getName());
                }
                CollectionsKt.addAll(arrayList, channels);
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (hashSet.add(((CinemaChannel) obj2).fpFetchBookmarkTok())) {
                    arrayList2.add(obj2);
                }
            }
            obj = Result.constructor-impl(new Loaded(cinemaSourceSnapshotSnapshot, objInvoke, arrayList2, linkedHashMap));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        cinemaSourcesDialog.handler.post(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$$ExternalSyntheticLambda47
            @Override // java.lang.Runnable
            public final void run() {
                CinemaSourcesDialog.runWork$lambda$94$lambda$93(this.f$0, obj, cinemaPanel);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runWork$lambda$94$lambda$93(CinemaSourcesDialog cinemaSourcesDialog, Object obj, CinemaPanel cinemaPanel) {
        String message;
        String strFpTheaterState;
        CinemaPanel cinemaPanel2;
        if (cinemaSourcesDialog.closed || cinemaSourcesDialog.activity.isDestroyed() || cinemaSourcesDialog.activity.isFinishing()) {
            return;
        }
        cinemaSourcesDialog.busy = false;
        if (Result.isSuccess-impl(obj)) {
            Loaded loaded = (Loaded) obj;
            cinemaSourcesDialog.state = loaded.getSnapshot();
            cinemaSourcesDialog.sourceNames = loaded.getNames();
            cinemaSourcesDialog.allChannels = loaded.getChannels();
            List<CinemaChannel> listFpFetchFavorites = cinemaSourcesDialog.state.fpFetchFavorites();
            HashSet hashSet = new HashSet();
            Iterator<T> it = listFpFetchFavorites.iterator();
            while (it.hasNext()) {
                hashSet.add(((CinemaChannel) it.next()).fpFetchBookmarkTok());
            }
            cinemaSourcesDialog.favorites = hashSet;
            Object obj2 = null;
            if (cinemaSourcesDialog.sourceId != null) {
                List<CinemaSource> sources = cinemaSourcesDialog.state.getSources();
                if ((sources instanceof Collection) && sources.isEmpty()) {
                    cinemaSourcesDialog.sourceId = null;
                    cinemaSourcesDialog.group = null;
                    break;
                }
                Iterator<T> it2 = sources.iterator();
                do {
                    if (!it2.hasNext()) {
                        cinemaSourcesDialog.sourceId = null;
                        cinemaSourcesDialog.group = null;
                        break;
                    }
                } while (!Intrinsics.areEqual(((CinemaSource) it2.next()).getId(), cinemaSourcesDialog.sourceId));
            }
            if (cinemaSourcesDialog.group != null) {
                List<CinemaChannel> listFpOpBaseChannels = cinemaSourcesDialog.fpOpBaseChannels();
                if (!(listFpOpBaseChannels instanceof Collection) || !listFpOpBaseChannels.isEmpty()) {
                    Iterator<T> it3 = listFpOpBaseChannels.iterator();
                    do {
                        if (!it3.hasNext()) {
                            cinemaSourcesDialog.group = null;
                            break;
                        }
                    } while (!Intrinsics.areEqual(((CinemaChannel) it3.next()).getGroup(), cinemaSourcesDialog.group));
                } else {
                    cinemaSourcesDialog.group = null;
                    break;
                }
            }
            String string = cinemaSourcesDialog.sourcePrefs.getString(IMPORTED_DOCUMENT, null);
            if (cinemaSourcesDialog.floating && string != null && (cinemaPanel2 = cinemaSourcesDialog.dialog) != null && cinemaPanel2.isShowing()) {
                cinemaSourcesDialog.sourcePrefs.edit().remove(IMPORTED_DOCUMENT).apply();
                for (Object obj3 : cinemaSourcesDialog.state.getSources()) {
                    if (Intrinsics.areEqual(((CinemaSource) obj3).getId(), string)) {
                        obj2 = obj3;
                        break;
                    }
                }
                CinemaSource cinemaSource = (CinemaSource) obj2;
                if (cinemaSource != null) {
                    cinemaSourcesDialog.select(cinemaSource);
                }
            }
            Object objFpFetchOutcome = loaded.fpFetchOutcome();
            if (objFpFetchOutcome instanceof ImportResult) {
                cinemaSourcesDialog.fpAbortChecks();
                ImportResult importResult = (ImportResult) objFpFetchOutcome;
                cinemaSourcesDialog.select(importResult.getSource());
                cinemaSourcesDialog.toast(importResult.getMessage());
            } else if (objFpFetchOutcome instanceof CinemaChannel) {
                if (cinemaPanel != null && cinemaPanel.isShowing() && cinemaSourcesDialog.dialog == cinemaPanel) {
                    cinemaSourcesDialog.play((CinemaChannel) objFpFetchOutcome);
                }
            } else if ((objFpFetchOutcome instanceof String) && ((CharSequence) objFpFetchOutcome).length() > 0) {
                cinemaSourcesDialog.toast((String) objFpFetchOutcome);
            }
        }
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            if ((th instanceof IllegalArgumentException) || (th instanceof IllegalStateException) || (th instanceof CinemaPlaylistReader.PlaylistHttpException)) {
                message = th.getMessage();
            } else if (th instanceof SocketTimeoutException) {
                message = cinemaSourcesDialog.zh ? "连接超时，请检查网络后重试" : "Connection timed out. Check your network and try again.";
            } else {
                message = cinemaSourcesDialog.zh ? "读取或保存源列表失败，请检查文件及网络" : "Could not read or save the playlist. Check the file and network.";
            }
            if (message == null || (strFpTheaterState = CinemaLanguageKt.fpTheaterState(message, cinemaSourcesDialog.zh)) == null) {
                strFpTheaterState = cinemaSourcesDialog.zh ? "源列表操作失败" : "Playlist operation failed";
            }
            cinemaSourcesDialog.toast(strFpTheaterState);
        }
        cinemaSourcesDialog.render();
        if (cinemaSourcesDialog.pendingReload) {
            cinemaSourcesDialog.pendingReload = false;
            cinemaSourcesDialog.fpReloadAfterPeerContinue();
        }
    }

    /* JADX INFO: compiled from: CinemaSourcesDialog.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012*\u0010\b\u001a&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\t0\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0001HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0019\u001a&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\t0\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003J[\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062,\b\u0002\u0010\b\u001a&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\t0\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R5\u0010\b\u001a&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\t0\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSourcesDialog$Loaded;", "", "snapshot", "Lcom/zcplay/ext/cinema/CinemaSourceSnapshot;", "outcome", "channels", "", "Lcom/zcplay/ext/cinema/CinemaChannel;", "names", "", "Lkotlin/Pair;", "", "<init>", "(Lcom/zcplay/ext/cinema/CinemaSourceSnapshot;Ljava/lang/Object;Ljava/util/List;Ljava/util/Map;)V", "getSnapshot", "()Lcom/zcplay/ext/cinema/CinemaSourceSnapshot;", "getOutcome", "()Ljava/lang/Object;", "getChannels", "()Ljava/util/List;", "getNames", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Loaded {
        private final List<CinemaChannel> channels;
        private final Map<Pair<String, Map<String, String>>, String> names;
        private final Object outcome;
        private final CinemaSourceSnapshot snapshot;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Loaded copy$default(Loaded loaded, CinemaSourceSnapshot cinemaSourceSnapshot, Object obj, List list, Map map, int i, Object obj2) {
            if ((i & 1) != 0) {
                cinemaSourceSnapshot = loaded.snapshot;
            }
            if ((i & 2) != 0) {
                obj = loaded.outcome;
            }
            if ((i & 4) != 0) {
                list = loaded.channels;
            }
            if ((i & 8) != 0) {
                map = loaded.names;
            }
            return loaded.copy(cinemaSourceSnapshot, obj, list, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CinemaSourceSnapshot getSnapshot() {
            return this.snapshot;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Object getOutcome() {
            return this.outcome;
        }

        public final List<CinemaChannel> component3() {
            return this.channels;
        }

        public final Map<Pair<String, Map<String, String>>, String> component4() {
            return this.names;
        }

        public final Loaded copy(CinemaSourceSnapshot snapshot, Object outcome, List<CinemaChannel> channels, Map<Pair<String, Map<String, String>>, String> names) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(channels, "channels");
            Intrinsics.checkNotNullParameter(names, "names");
            return new Loaded(snapshot, outcome, channels, names);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loaded)) {
                return false;
            }
            Loaded loaded = (Loaded) other;
            return Intrinsics.areEqual(this.snapshot, loaded.snapshot) && Intrinsics.areEqual(this.outcome, loaded.outcome) && Intrinsics.areEqual(this.channels, loaded.channels) && Intrinsics.areEqual(this.names, loaded.names);
        }

        public int hashCode() {
            return (((((this.snapshot.hashCode() * 31) + this.outcome.hashCode()) * 31) + this.channels.hashCode()) * 31) + this.names.hashCode();
        }

        public String toString() {
            return "Loaded(snapshot=" + this.snapshot + ", outcome=" + this.outcome + ", channels=" + this.channels + ", names=" + this.names + ")";
        }

        public Loaded(CinemaSourceSnapshot cinemaSourceSnapshot, Object obj, List<CinemaChannel> list, Map<Pair<String, Map<String, String>>, String> map) {
            Intrinsics.checkNotNullParameter(cinemaSourceSnapshot, "snapshot");
            Intrinsics.checkNotNullParameter(obj, "outcome");
            Intrinsics.checkNotNullParameter(list, "channels");
            Intrinsics.checkNotNullParameter(map, "names");
            this.snapshot = cinemaSourceSnapshot;
            this.outcome = obj;
            this.channels = list;
            this.names = map;
        }

        public final CinemaSourceSnapshot getSnapshot() {
            return this.snapshot;
        }

        public final Object fpFetchOutcome() {
            return this.outcome;
        }

        public final List<CinemaChannel> getChannels() {
            return this.channels;
        }

        public final Map<Pair<String, Map<String, String>>, String> getNames() {
            return this.names;
        }
    }

    private final List<CinemaChannel> fpOpBaseChannels() {
        Object next;
        if (this.favoritesOnly) {
            return this.state.fpFetchFavorites();
        }
        if (this.sourceId == null) {
            return this.allChannels;
        }
        Iterator<T> it = this.state.getSources().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CinemaSource) next).getId(), this.sourceId));
        CinemaSource cinemaSource = (CinemaSource) next;
        List<CinemaChannel> channels = cinemaSource != null ? cinemaSource.getChannels() : null;
        return channels == null ? CollectionsKt.emptyList() : channels;
    }

    private final void fpPatchState() {
        Object next;
        String name;
        String str;
        String strJoinToString$default;
        TextView textView = this.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        if (this.checker != null) {
            boolean z = this.zh;
            String str2 = z ? "检测 " : "Test ";
            int i = this.checkedCount;
            int i2 = this.checkTotal;
            String str3 = z ? " · 可连接 " : " · Online ";
            int i3 = this.checkSuccess;
            strJoinToString$default = str2 + i + " / " + i2 + str3 + i3 + (z ? " · 异常 " : " · Failed ") + (i - i3);
        } else if (this.checkSummary.length() > 0) {
            String str4 = this.checkSummary;
            String str5 = this.zh ? "  ·  列表 " : "  ·  Listed ";
            strJoinToString$default = str4 + str5 + this.rows.size();
        } else {
            if (this.favoritesOnly) {
                name = this.zh ? "我的收藏" : "My favorites";
            } else {
                Iterator<T> it = this.state.getSources().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((CinemaSource) next).getId(), this.sourceId));
                CinemaSource cinemaSource = (CinemaSource) next;
                name = cinemaSource != null ? cinemaSource.getName() : null;
            }
            String str6 = this.group;
            if (str6 != null) {
                String str7 = str6;
                if (str7.length() == 0) {
                    str7 = this.zh ? "未分组" : "Ungrouped";
                }
                str = str7;
            } else {
                str = null;
            }
            String str8 = this.query;
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{name, str, str8.length() > 0 ? str8 : null, this.rows.size() + (this.zh ? " 个频道" : " channels")}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        textView.setText(strJoinToString$default);
    }

    private final void render() {
        CinemaPanel cinemaPanel;
        String str;
        if (this.adapter == null || (cinemaPanel = this.dialog) == null || !cinemaPanel.isShowing() || this.busy) {
            return;
        }
        this.rows = CinemaChannelHealthKt.fpOpMatchingChannels(fpOpBaseChannels(), this.group, this.query, this.availability);
        fpPatchActions();
        fpPatchState();
        TextView textView = this.empty;
        ListView listView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("empty");
            textView = null;
        }
        if (this.state.getSources().isEmpty() && !this.favoritesOnly) {
            str = this.zh ? "暂无频道源\n点击导入订阅链接、本地文件或 M3U 内容" : "No channels yet\nImport a URL, local file or M3U text";
        } else if (this.favoritesOnly && this.favorites.isEmpty()) {
            str = this.zh ? "点频道右侧的星标即可收藏\n点击返回频道列表" : "Tap a star to save a channel\nTap here to return to the list";
        } else {
            str = this.zh ? "没有符合条件的频道\n点击清除筛选" : "No matching channels\nTap to clear filters";
        }
        textView.setText(str);
        ChannelAdapter channelAdapter = this.adapter;
        if (channelAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            channelAdapter = null;
        }
        channelAdapter.notifyDataSetChanged();
        if (this.resetScroll) {
            ListView listView2 = this.list;
            if (listView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("list");
            } else {
                listView = listView2;
            }
            listView.setSelection(0);
            this.resetScroll = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CinemaSourcesDialog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\tR\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSourcesDialog$ChannelRow;", "Landroid/widget/LinearLayout;", "panel", "Lcom/zcplay/ext/cinema/CinemaPanel;", "<init>", "(Lcom/zcplay/ext/cinema/CinemaSourcesDialog;Lcom/zcplay/ext/cinema/CinemaPanel;)V", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "detail", "getDetail", "tapArea", "getTapArea", "()Landroid/widget/LinearLayout;", "verify", "getVerify", "star", "getStar", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ChannelRow extends LinearLayout {
        private final TextView detail;
        private final TextView star;
        private final LinearLayout tapArea;
        final /* synthetic */ CinemaSourcesDialog this$0;
        private final TextView title;
        private final TextView verify;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelRow(CinemaSourcesDialog cinemaSourcesDialog, CinemaPanel cinemaPanel) {
            super(cinemaSourcesDialog.activity);
            Intrinsics.checkNotNullParameter(cinemaPanel, "panel");
            this.this$0 = cinemaSourcesDialog;
            TextView textViewLabel$default = CinemaPanel.label$default(cinemaPanel, "", 15.0f, true, false, 8, null);
            textViewLabel$default.setMaxLines(2);
            textViewLabel$default.setEllipsize(TextUtils.TruncateAt.END);
            this.title = textViewLabel$default;
            TextView textViewLabel$default2 = CinemaPanel.label$default(cinemaPanel, "", 12.0f, false, true, 4, null);
            textViewLabel$default2.setMaxLines(1);
            textViewLabel$default2.setEllipsize(TextUtils.TruncateAt.END);
            this.detail = textViewLabel$default2;
            LinearLayout linearLayout = new LinearLayout(cinemaSourcesDialog.activity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(16);
            linearLayout.setMinimumHeight(cinemaPanel.dp(56));
            linearLayout.setPadding(cinemaPanel.dp(8), cinemaPanel.dp(6), cinemaPanel.dp(8), cinemaPanel.dp(6));
            linearLayout.addView(textViewLabel$default);
            linearLayout.addView(textViewLabel$default2);
            this.tapArea = linearLayout;
            TextView textViewAction$default = CinemaPanel.action$default(cinemaPanel, cinemaSourcesDialog.zh ? "检测" : "Test", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$ChannelRow$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, 2, null);
            textViewAction$default.setPadding(0, 0, 0, 0);
            this.verify = textViewAction$default;
            TextView textViewAction$default2 = CinemaPanel.action$default(cinemaPanel, "☆", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$ChannelRow$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, 2, null);
            this.star = textViewAction$default2;
            setGravity(16);
            addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(cinemaPanel.dp(58), -2);
            layoutParams.setMarginEnd(cinemaPanel.dp(6));
            Unit unit = Unit.INSTANCE;
            addView(textViewAction$default, layoutParams);
            addView(textViewAction$default2, new LinearLayout.LayoutParams(cinemaPanel.dp(48), -2));
        }

        public final TextView getTitle() {
            return this.title;
        }

        public final TextView getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: fpFetchTapArea, reason: from getter */
        public final LinearLayout getTapArea() {
            return this.tapArea;
        }

        /* JADX INFO: renamed from: fpFetchConfirm, reason: from getter */
        public final TextView getVerify() {
            return this.verify;
        }

        /* JADX INFO: renamed from: fpFetchStar, reason: from getter */
        public final TextView getStar() {
            return this.star;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CinemaSourcesDialog.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0007H\u0016J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSourcesDialog$ChannelAdapter;", "Landroid/widget/BaseAdapter;", "panel", "Lcom/zcplay/ext/cinema/CinemaPanel;", "<init>", "(Lcom/zcplay/ext/cinema/CinemaSourcesDialog;Lcom/zcplay/ext/cinema/CinemaPanel;)V", "getCount", "", "getItem", "Lcom/zcplay/ext/cinema/CinemaChannel;", "position", "getItemId", "", "getView", "Landroid/view/View;", "convertView", "parent", "Landroid/view/ViewGroup;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ChannelAdapter extends BaseAdapter {
        private final CinemaPanel panel;
        final /* synthetic */ CinemaSourcesDialog this$0;

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public ChannelAdapter(CinemaSourcesDialog cinemaSourcesDialog, CinemaPanel cinemaPanel) {
            Intrinsics.checkNotNullParameter(cinemaPanel, "panel");
            this.this$0 = cinemaSourcesDialog;
            this.panel = cinemaPanel;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.this$0.rows.size();
        }

        @Override // android.widget.Adapter
        public CinemaChannel getItem(int position) {
            return (CinemaChannel) this.this$0.rows.get(position);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:42:0x0104  */
        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) throws NoWhenBranchMatchedException {
            String str;
            int text;
            String str2;
            String title;
            StringBuilder sb;
            String label;
            Intrinsics.checkNotNullParameter(parent, "parent");
            ChannelRow channelRow = convertView instanceof ChannelRow ? (ChannelRow) convertView : null;
            if (channelRow == null) {
                channelRow = new ChannelRow(this.this$0, this.panel);
            }
            final CinemaChannel item = getItem(position);
            boolean zContains = this.this$0.favorites.contains(item.fpFetchBookmarkTok());
            boolean zAreEqual = Intrinsics.areEqual(this.this$0.currentKey, item.fpFetchBookmarkTok());
            TextView title2 = channelRow.getTitle();
            if (zAreEqual && this.this$0.playing) {
                str = this.this$0.zh ? "播放中  " : "Playing  ·  ";
            } else {
                str = "▶  ";
            }
            title2.setText(str + item.getTitle());
            LinearLayout tapArea = channelRow.getTapArea();
            String str3 = this.this$0.zh ? "播放 " : "Play ";
            tapArea.setContentDescription(str3 + item.getTitle());
            channelRow.getTapArea().setBackground(zAreEqual ? CinemaTheme.recessedBar$default(CinemaTheme.INSTANCE, this.panel.getUi(), this.panel.getNight(), 0, 4, null) : null);
            CinemaChannelCheck cinemaChannelCheck = CinemaChannelHealth.INSTANCE.get(item);
            String strFpTheaterState = (cinemaChannelCheck == null || (label = cinemaChannelCheck.getLabel()) == null) ? null : CinemaLanguageKt.fpTheaterState(label, this.this$0.zh);
            String group = item.getGroup();
            if (StringsKt.isBlank(group)) {
                group = null;
            }
            String str4 = (String) this.this$0.sourceNames.get(item.fpFetchBookmarkTok());
            if (str4 != null) {
                CinemaSourcesDialog cinemaSourcesDialog = this.this$0;
                if (cinemaSourcesDialog.sourceId != null && !cinemaSourcesDialog.favoritesOnly) {
                    str4 = null;
                }
            } else {
                str4 = null;
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{strFpTheaterState, group, str4}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            TextView detail = channelRow.getDetail();
            Boolean boolValueOf = cinemaChannelCheck != null ? Boolean.valueOf(cinemaChannelCheck.fpFetchReachable()) : null;
            if (boolValueOf == null) {
                text = CinemaTheme.INSTANCE.secondaryText(this.panel.getNight());
            } else if (Intrinsics.areEqual(boolValueOf, true)) {
                text = CinemaTheme.INSTANCE.pillStyle(this.panel.getNight(), CinemaTheme.PillTone.GOOD).getText();
            } else {
                if (!Intrinsics.areEqual(boolValueOf, false)) {
                    throw new NoWhenBranchMatchedException();
                }
                text = CinemaTheme.INSTANCE.pillStyle(this.panel.getNight(), CinemaTheme.PillTone.WARNING).getText();
            }
            detail.setTextColor(text);
            String str5 = strJoinToString$default;
            channelRow.getDetail().setText(str5);
            channelRow.getDetail().setVisibility(StringsKt.isBlank(str5) ? 8 : 0);
            channelRow.getVerify().setEnabled(this.this$0.checker == null && !this.this$0.busy);
            channelRow.getVerify().setAlpha(channelRow.getVerify().isEnabled() ? 1.0f : 0.5f);
            TextView verify = channelRow.getVerify();
            String str6 = this.this$0.zh ? "检测 " : "Test ";
            verify.setContentDescription(str6 + item.getTitle());
            TextView verify2 = channelRow.getVerify();
            final CinemaSourcesDialog cinemaSourcesDialog2 = this.this$0;
            verify2.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$ChannelAdapter$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CinemaSourcesDialog.ChannelAdapter.getView$lambda$1(cinemaSourcesDialog2, item, view);
                }
            });
            LinearLayout tapArea2 = channelRow.getTapArea();
            final CinemaSourcesDialog cinemaSourcesDialog3 = this.this$0;
            tapArea2.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$ChannelAdapter$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CinemaSourcesDialog.ChannelAdapter.getView$lambda$2(cinemaSourcesDialog3, item, view);
                }
            });
            channelRow.getStar().setText(zContains ? "★" : "☆");
            TextView star = channelRow.getStar();
            boolean z = this.this$0.zh;
            if (zContains) {
                str2 = z ? "取消收藏 " : "Unfavorite ";
                title = item.getTitle();
                sb = new StringBuilder();
            } else {
                str2 = z ? "收藏 " : "Favorites ";
                title = item.getTitle();
                sb = new StringBuilder();
            }
            sb.append(str2);
            sb.append(title);
            star.setContentDescription(sb.toString());
            this.panel.fpCommitOpLook(channelRow.getStar(), zContains);
            TextView star2 = channelRow.getStar();
            final CinemaSourcesDialog cinemaSourcesDialog4 = this.this$0;
            star2.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$ChannelAdapter$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CinemaSourcesDialog.ChannelAdapter.getView$lambda$4(cinemaSourcesDialog4, item, view);
                }
            });
            return channelRow;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void getView$lambda$1(CinemaSourcesDialog cinemaSourcesDialog, CinemaChannel cinemaChannel, View view) {
            cinemaSourcesDialog.fpConfirmChannels(CollectionsKt.listOf(cinemaChannel));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void getView$lambda$2(CinemaSourcesDialog cinemaSourcesDialog, CinemaChannel cinemaChannel, View view) {
            if (!cinemaSourcesDialog.busy) {
                cinemaSourcesDialog.play(cinemaChannel);
            } else {
                cinemaSourcesDialog.toast(cinemaSourcesDialog.zh ? "正在处理源列表，请稍候" : "Processing playlist. Please wait.");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void getView$lambda$4(final CinemaSourcesDialog cinemaSourcesDialog, final CinemaChannel cinemaChannel, View view) {
            cinemaSourcesDialog.fpOpRunWork(cinemaSourcesDialog.zh ? "正在保存收藏…" : "Saving favorites…", new Function0() { // from class: com.zcplay.ext.cinema.CinemaSourcesDialog$ChannelAdapter$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return CinemaSourcesDialog.ChannelAdapter.getView$lambda$4$lambda$3(cinemaSourcesDialog, cinemaChannel);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object getView$lambda$4$lambda$3(CinemaSourcesDialog cinemaSourcesDialog, CinemaChannel cinemaChannel) {
            cinemaSourcesDialog.library.fpFlipFavorite(cinemaChannel);
            return "";
        }
    }

    private final String fpIngestPacket(CinemaPlaylist cinemaPlaylist) {
        String str;
        String str2 = this.zh ? "已载入 " : "Loaded ";
        int size = cinemaPlaylist.getChannels().size();
        String str3 = this.zh ? " 个频道" : " channels";
        if (cinemaPlaylist.getSkipped() > 0) {
            str = (this.zh ? "，跳过 " : ", skipped ") + cinemaPlaylist.getSkipped() + (this.zh ? " 条" : " entries");
        } else {
            str = "";
        }
        return str2 + size + str3 + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toast(String message) {
        Toast.makeText(this.activity, message, 0).show();
    }
}
