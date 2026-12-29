package com.zcplay.ext.cast;

import android.app.Activity;
import android.app.Presentation;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: SecondaryBoardManager.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001HB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001eJ\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0015J\u0014\u0010$\u001a\u00020\u001c2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bJ\u0014\u0010&\u001a\u00020\u001c2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bJ\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0011J\u0006\u0010*\u001a\u00020(J&\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0005J\u001d\u0010.\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0005H\u0000¢\u0006\u0002\b/J%\u00100\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0015H\u0000¢\u0006\u0002\b2J\u001d\u00103\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u0014H\u0000¢\u0006\u0002\b4J\u0015\u00105\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u0011H\u0000¢\u0006\u0002\b6J\u000e\u00107\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0011J\u0006\u00108\u001a\u00020\u001cJ%\u00109\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u0010)\u001a\u00020\u0011H\u0000¢\u0006\u0002\b<J\r\u0010=\u001a\u00020\u001cH\u0000¢\u0006\u0002\b>J:\u0010?\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u00152\u0006\u0010@\u001a\u00020A2\u0006\u0010)\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00052\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0CJ \u0010D\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0005H\u0002J\b\u0010E\u001a\u00020\u001cH\u0002J\b\u0010F\u001a\u00020\u001cH\u0002J\b\u0010G\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fRZ\u0010\u000f\u001aN\u0012\u0004\u0012\u00020\u0011\u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00130\u00120\u0010j&\u0012\u0004\u0012\u00020\u0011\u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00130\u0012`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00180\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0018`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/zcplay/ext/cast/SecondaryBoardManager;", "", "<init>", "()V", "ROUTE_BOARD", "", "ACTION_KEEP_ALIVE", "EXTRA_DISPLAY_ID", "EXTRA_SCREEN_NAME", "uiHandler", "Landroid/os/Handler;", "getUiHandler", "()Landroid/os/Handler;", "uiHandler$delegate", "Lkotlin/Lazy;", "activityBoards", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Pair;", "Ljava/lang/ref/WeakReference;", "Lcom/zcplay/ext/cast/SecondaryBoardActivityDelegate;", "Landroid/app/Activity;", "Lkotlin/collections/LinkedHashMap;", "presentationBoards", "Lcom/zcplay/ext/cast/SecondaryBoardManager$PresentationBoardEntry;", "stateListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function0;", "", "hostRef", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "lastHostActivityRef", "attachHost", "host", "updateHostActivity", "activity", "addStateListener", "listener", "removeStateListener", "isActiveOn", "", "displayId", "hasAnyActive", "launchBoard", "callerActivity", "screenName", "fallbackToPresentation", "fallbackToPresentation$ext_secondary_cast", "registerActivityBoard", "delegate", "registerActivityBoard$ext_secondary_cast", "unregisterActivityBoard", "unregisterActivityBoard$ext_secondary_cast", "bringActivityToFront", "bringActivityToFront$ext_secondary_cast", "dismissOn", "dismissAll", "recordAppCast", "entry", "Lcom/zcplay/ext/cast/CastAppEntry;", "recordAppCast$ext_secondary_cast", "notifyStateExternally", "notifyStateExternally$ext_secondary_cast", "recallOnDisplay", "prefs", "Lcom/zcplay/ext/cast/CastPrefs;", "onComplete", "Lkotlin/Function1;", "openPresentationBoard", "stopKeepAlive", "pruneDeadBoardsLocked", "notifyStateChanged", "PresentationBoardEntry", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SecondaryBoardManager {
    public static final String ACTION_KEEP_ALIVE = "com.zcplay.ext.cast.KEEP_ALIVE";
    public static final String EXTRA_DISPLAY_ID = "display_id";
    public static final String EXTRA_SCREEN_NAME = "screen_name";
    public static final String ROUTE_BOARD = "secondary_board";
    private static volatile PluginRuntimeHost hostRef;
    private static volatile WeakReference<Activity> lastHostActivityRef;
    public static final SecondaryBoardManager INSTANCE = new SecondaryBoardManager();

    /* JADX INFO: renamed from: uiHandler$delegate, reason: from kotlin metadata */
    private static final Lazy uiHandler = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cast.SecondaryBoardManager$$ExternalSyntheticLambda3
        public final Object invoke() {
            return SecondaryBoardManager.uiHandler_delegate$lambda$0();
        }
    });
    private static final LinkedHashMap<Integer, Pair<WeakReference<SecondaryBoardActivityDelegate>, WeakReference<Activity>>> activityBoards = new LinkedHashMap<>();
    private static final LinkedHashMap<Integer, PresentationBoardEntry> presentationBoards = new LinkedHashMap<>();
    private static final CopyOnWriteArrayList<Function0<Unit>> stateListeners = new CopyOnWriteArrayList<>();

    private SecondaryBoardManager() {
    }

    private final Handler getUiHandler() {
        return (Handler) uiHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler uiHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SecondaryBoardManager.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J9\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006%"}, d2 = {"Lcom/zcplay/ext/cast/SecondaryBoardManager$PresentationBoardEntry;", "", "displayId", "", "screenName", "", "hostActivity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "presentation", "Landroid/app/Presentation;", "<init>", "(ILjava/lang/String;Ljava/lang/ref/WeakReference;Landroid/app/Presentation;)V", "getDisplayId", "()I", "getScreenName", "()Ljava/lang/String;", "setScreenName", "(Ljava/lang/String;)V", "getHostActivity", "()Ljava/lang/ref/WeakReference;", "setHostActivity", "(Ljava/lang/ref/WeakReference;)V", "getPresentation", "()Landroid/app/Presentation;", "setPresentation", "(Landroid/app/Presentation;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class PresentationBoardEntry {
        private final int displayId;
        private WeakReference<Activity> hostActivity;
        private Presentation presentation;
        private String screenName;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PresentationBoardEntry copy$default(PresentationBoardEntry presentationBoardEntry, int i, String str, WeakReference weakReference, Presentation presentation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = presentationBoardEntry.displayId;
            }
            if ((i2 & 2) != 0) {
                str = presentationBoardEntry.screenName;
            }
            if ((i2 & 4) != 0) {
                weakReference = presentationBoardEntry.hostActivity;
            }
            if ((i2 & 8) != 0) {
                presentation = presentationBoardEntry.presentation;
            }
            return presentationBoardEntry.copy(i, str, weakReference, presentation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDisplayId() {
            return this.displayId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScreenName() {
            return this.screenName;
        }

        public final WeakReference<Activity> component3() {
            return this.hostActivity;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Presentation getPresentation() {
            return this.presentation;
        }

        public final PresentationBoardEntry copy(int displayId, String screenName, WeakReference<Activity> hostActivity, Presentation presentation) {
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
            return new PresentationBoardEntry(displayId, screenName, hostActivity, presentation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PresentationBoardEntry)) {
                return false;
            }
            PresentationBoardEntry presentationBoardEntry = (PresentationBoardEntry) other;
            return this.displayId == presentationBoardEntry.displayId && Intrinsics.areEqual(this.screenName, presentationBoardEntry.screenName) && Intrinsics.areEqual(this.hostActivity, presentationBoardEntry.hostActivity) && Intrinsics.areEqual(this.presentation, presentationBoardEntry.presentation);
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.displayId) * 31) + this.screenName.hashCode()) * 31) + this.hostActivity.hashCode()) * 31;
            Presentation presentation = this.presentation;
            return iHashCode + (presentation == null ? 0 : presentation.hashCode());
        }

        public String toString() {
            return "PresentationBoardEntry(displayId=" + this.displayId + ", screenName=" + this.screenName + ", hostActivity=" + this.hostActivity + ", presentation=" + this.presentation + ")";
        }

        public PresentationBoardEntry(int i, String str, WeakReference<Activity> weakReference, Presentation presentation) {
            Intrinsics.checkNotNullParameter(str, "screenName");
            Intrinsics.checkNotNullParameter(weakReference, "hostActivity");
            this.displayId = i;
            this.screenName = str;
            this.hostActivity = weakReference;
            this.presentation = presentation;
        }

        public /* synthetic */ PresentationBoardEntry(int i, String str, WeakReference weakReference, Presentation presentation, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, weakReference, (i2 & 8) != 0 ? null : presentation);
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final void fpAssignSurfaceTag(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.screenName = str;
        }

        public final String fpFetchSurfaceTag() {
            return this.screenName;
        }

        public final void fpAssignPeerActivity(WeakReference<Activity> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            this.hostActivity = weakReference;
        }

        public final WeakReference<Activity> fpFetchPeerActivity() {
            return this.hostActivity;
        }

        public final Presentation fpFetchPresentation() {
            return this.presentation;
        }

        public final void setPresentation(Presentation presentation) {
            this.presentation = presentation;
        }
    }

    public final void attachHost(PluginRuntimeHost host) {
        Intrinsics.checkNotNullParameter(host, "host");
        hostRef = host;
    }

    public final void fpPatchPeerActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        lastHostActivityRef = new WeakReference<>(activity);
    }

    public final void addStateListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        stateListeners.addIfAbsent(listener);
    }

    public final void removeStateListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        stateListeners.remove(listener);
    }

    public final synchronized boolean fpVerifyLiveOn(int i) {
        boolean z;
        WeakReference weakReference;
        Activity activity;
        Pair<WeakReference<SecondaryBoardActivityDelegate>, WeakReference<Activity>> pair = activityBoards.get(Integer.valueOf(i));
        z = true;
        boolean z2 = (pair == null || (weakReference = (WeakReference) pair.getSecond()) == null || (activity = (Activity) weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
        boolean zContainsKey = presentationBoards.containsKey(Integer.valueOf(i));
        if (!z2 && !zContainsKey) {
            z = false;
        }
        return z;
    }

    public final synchronized boolean fpHoldsAnyLive() {
        fpOpPruneDeadBoardsLocked();
        return (activityBoards.isEmpty() && presentationBoards.isEmpty()) ? false : true;
    }

    public final boolean fpOpLaunchBoard(Activity activity, PluginRuntimeHost pluginRuntimeHost, int i, String str) {
        Intrinsics.checkNotNullParameter(activity, "callerActivity");
        Intrinsics.checkNotNullParameter(pluginRuntimeHost, "host");
        Intrinsics.checkNotNullParameter(str, "screenName");
        if (i <= 0) {
            return false;
        }
        hostRef = pluginRuntimeHost;
        lastHostActivityRef = new WeakReference<>(activity);
        CastCoverPresenter.INSTANCE.fpOpDismissOn(i);
        PluginRuntimeHost.startPluginForegroundService$default(pluginRuntimeHost, SecondaryCastExtensionPlugin.EXTENSION_ID, ACTION_KEEP_ALIVE, (Bundle) null, 4, (Object) null);
        Bundle bundle = new Bundle();
        bundle.putInt(EXTRA_DISPLAY_ID, i);
        bundle.putString(EXTRA_SCREEN_NAME, str);
        if (pluginRuntimeHost.launchSecondaryDisplayActivity(SecondaryCastExtensionPlugin.EXTENSION_ID, ROUTE_BOARD, i, bundle)) {
            return true;
        }
        return fpEnterPresentationBoard(activity, i, str);
    }

    public final void fallbackToPresentation$ext_secondary_cast(final int displayId, final String screenName) {
        final Activity activity;
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        WeakReference<Activity> weakReference = lastHostActivityRef;
        if (weakReference == null || (activity = weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        getUiHandler().post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryBoardManager$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                SecondaryBoardManager.fallbackToPresentation$lambda$3(activity, displayId, screenName);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fallbackToPresentation$lambda$3(Activity activity, int i, String str) {
        INSTANCE.fpEnterPresentationBoard(activity, i, str);
    }

    public final void registerActivityBoard$ext_secondary_cast(int displayId, SecondaryBoardActivityDelegate delegate, Activity activity) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(activity, "activity");
        synchronized (this) {
            PresentationBoardEntry presentationBoardEntryRemove = presentationBoards.remove(Integer.valueOf(displayId));
            if (presentationBoardEntryRemove != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    Presentation presentationFpFetchPresentation = presentationBoardEntryRemove.fpFetchPresentation();
                    if (presentationFpFetchPresentation != null) {
                        presentationFpFetchPresentation.dismiss();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    obj = Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Result.box-impl(obj);
            }
            activityBoards.put(Integer.valueOf(displayId), TuplesKt.to(new WeakReference(delegate), new WeakReference(activity)));
            Unit unit2 = Unit.INSTANCE;
        }
        notifyStateChanged();
    }

    public final void unregisterActivityBoard$ext_secondary_cast(int displayId, SecondaryBoardActivityDelegate delegate) {
        boolean z;
        WeakReference weakReference;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        synchronized (this) {
            LinkedHashMap<Integer, Pair<WeakReference<SecondaryBoardActivityDelegate>, WeakReference<Activity>>> linkedHashMap = activityBoards;
            Pair<WeakReference<SecondaryBoardActivityDelegate>, WeakReference<Activity>> pair = linkedHashMap.get(Integer.valueOf(displayId));
            SecondaryBoardActivityDelegate secondaryBoardActivityDelegate = (pair == null || (weakReference = (WeakReference) pair.getFirst()) == null) ? null : (SecondaryBoardActivityDelegate) weakReference.get();
            if (secondaryBoardActivityDelegate == null || secondaryBoardActivityDelegate == delegate) {
                linkedHashMap.remove(Integer.valueOf(displayId));
            }
            INSTANCE.fpOpPruneDeadBoardsLocked();
            z = linkedHashMap.isEmpty() && presentationBoards.isEmpty();
            Unit unit = Unit.INSTANCE;
        }
        if (z) {
            fpHaltKeepAlive();
        }
        notifyStateChanged();
    }

    public final void bringActivityToFront$ext_secondary_cast(final int displayId) {
        final Activity activity;
        SecondaryBoardActivityDelegate secondaryBoardActivityDelegate;
        final PresentationBoardEntry presentationBoardEntry;
        WeakReference<Activity> weakReferenceFpFetchPeerActivity;
        Activity activity2;
        WeakReference weakReference;
        synchronized (this) {
            Pair<WeakReference<SecondaryBoardActivityDelegate>, WeakReference<Activity>> pair = activityBoards.get(Integer.valueOf(displayId));
            activity = null;
            secondaryBoardActivityDelegate = (pair == null || (weakReference = (WeakReference) pair.getFirst()) == null) ? null : (SecondaryBoardActivityDelegate) weakReference.get();
        }
        if (secondaryBoardActivityDelegate != null) {
            secondaryBoardActivityDelegate.bringToFront$ext_secondary_cast();
            return;
        }
        synchronized (this) {
            presentationBoardEntry = presentationBoards.get(Integer.valueOf(displayId));
        }
        if (presentationBoardEntry == null || (weakReferenceFpFetchPeerActivity = presentationBoardEntry.fpFetchPeerActivity()) == null || (activity2 = weakReferenceFpFetchPeerActivity.get()) == null) {
            WeakReference<Activity> weakReference2 = lastHostActivityRef;
            if (weakReference2 != null) {
                activity = weakReference2.get();
            }
        } else {
            activity = activity2;
        }
        if (presentationBoardEntry == null || activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        getUiHandler().post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryBoardManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SecondaryBoardManager.bringActivityToFront$lambda$10(activity, displayId, presentationBoardEntry);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bringActivityToFront$lambda$10(Activity activity, int i, PresentationBoardEntry presentationBoardEntry) {
        INSTANCE.fpEnterPresentationBoard(activity, i, presentationBoardEntry.fpFetchSurfaceTag());
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    public final boolean fpOpDismissOn(int i) {
        boolean z;
        boolean z2;
        Unit unit;
        WeakReference weakReference;
        SecondaryBoardActivityDelegate secondaryBoardActivityDelegate;
        SecondaryDotPresenter.INSTANCE.hide(i);
        synchronized (this) {
            Pair<WeakReference<SecondaryBoardActivityDelegate>, WeakReference<Activity>> pairRemove = activityBoards.remove(Integer.valueOf(i));
            z = true;
            if (pairRemove == null || (weakReference = (WeakReference) pairRemove.getFirst()) == null || (secondaryBoardActivityDelegate = (SecondaryBoardActivityDelegate) weakReference.get()) == null) {
                z2 = false;
            } else {
                secondaryBoardActivityDelegate.finishQuietly$ext_secondary_cast();
                z2 = true;
            }
            PresentationBoardEntry presentationBoardEntryRemove = presentationBoards.remove(Integer.valueOf(i));
            if (presentationBoardEntryRemove != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    Presentation presentationFpFetchPresentation = presentationBoardEntryRemove.fpFetchPresentation();
                    if (presentationFpFetchPresentation != null) {
                        presentationFpFetchPresentation.dismiss();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                z2 = true;
                INSTANCE.fpOpPruneDeadBoardsLocked();
                if (activityBoards.isEmpty() || !presentationBoards.isEmpty()) {
                    z = false;
                }
                Unit unit2 = Unit.INSTANCE;
            } else {
                INSTANCE.fpOpPruneDeadBoardsLocked();
                if (activityBoards.isEmpty()) {
                    z = false;
                } else {
                    z = false;
                }
                Unit unit3 = Unit.INSTANCE;
            }
            throw th;
        }
        if (z) {
            fpHaltKeepAlive();
        }
        notifyStateChanged();
        return z2;
    }

    public final void fpDismissEvery() {
        Set set;
        synchronized (this) {
            Set<Integer> setKeySet = activityBoards.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Set<Integer> setKeySet2 = presentationBoards.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            set = CollectionsKt.toSet(SetsKt.plus(setKeySet, setKeySet2));
        }
        SecondaryDotPresenter.INSTANCE.fpConcealEvery();
        CastCoverPresenter.INSTANCE.fpDismissEvery();
        for (Object obj : set) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            fpOpDismissOn(((Number) obj).intValue());
        }
        fpHaltKeepAlive();
        notifyStateChanged();
    }

    public final void recordAppCast$ext_secondary_cast(PluginRuntimeHost host, CastAppEntry entry, int displayId) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (displayId <= 0) {
            return;
        }
        new CastPrefs(host.pluginPreferences(SecondaryCastExtensionPlugin.EXTENSION_ID)).fpCaptureMirror(new CastRecord(entry.getPackageName(), entry.getLabel(), displayId, System.currentTimeMillis()));
        notifyStateChanged();
    }

    public final void notifyStateExternally$ext_secondary_cast() {
        notifyStateChanged();
    }

    public final void fpRecallOnPanel(final Activity activity, final CastPrefs castPrefs, final int i, final String str, final Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "callerActivity");
        Intrinsics.checkNotNullParameter(castPrefs, "prefs");
        Intrinsics.checkNotNullParameter(str, "screenName");
        Intrinsics.checkNotNullParameter(function1, "onComplete");
        if (i <= 0) {
            function1.invoke("请先选择目标副屏");
            return;
        }
        final List<CastRecord> listFpMirrorRecordsFor = castPrefs.fpMirrorRecordsFor(i);
        boolean zFpVerifyLiveOn = fpVerifyLiveOn(i);
        boolean zFpVerifyCovering = CastCoverPresenter.INSTANCE.fpVerifyCovering(i);
        if (listFpMirrorRecordsFor.isEmpty() && !zFpVerifyLiveOn) {
            if (zFpVerifyCovering) {
                CastCoverPresenter.INSTANCE.fpOpDismissOn(i);
                notifyStateChanged();
                function1.invoke("已解除 " + str + " 画面遮挡");
                return;
            }
            function1.invoke(str + " 当前暂无正在投放的应用");
            return;
        }
        if (zFpVerifyLiveOn) {
            fpOpDismissOn(i);
        } else {
            SecondaryDotPresenter.INSTANCE.hide(i);
        }
        if (listFpMirrorRecordsFor.isEmpty()) {
            CastCoverPresenter.INSTANCE.fpOpDismissOn(i);
            notifyStateChanged();
            function1.invoke("已撤回 " + str + " 副屏桌面");
            return;
        }
        Activity applicationContext = activity.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = activity;
        }
        final Context context = applicationContext;
        new Thread(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryBoardManager$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                SecondaryBoardManager.recallOnDisplay$lambda$17(listFpMirrorRecordsFor, context, castPrefs, i, activity, str, function1);
            }
        }, "zcarplay-cast-recall").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recallOnDisplay$lambda$17(final List list, Context context, CastPrefs castPrefs, final int i, final Activity activity, final String str, final Function1 function1) {
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CastRecord castRecord = (CastRecord) it.next();
            if (CastCloser.INSTANCE.fpForceHalt(castRecord.getPackageName())) {
                intRef.element++;
            } else {
                CastCloser.INSTANCE.fpKillBg(context, castRecord.getPackageName());
                intRef2.element++;
            }
        }
        castPrefs.fpPurgeCastsFor(i);
        final String label = ((CastRecord) CollectionsKt.first(list)).getLabel();
        INSTANCE.getUiHandler().post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryBoardManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SecondaryBoardManager.recallOnDisplay$lambda$17$lambda$16(intRef2, activity, i, label, str, list, intRef, function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recallOnDisplay$lambda$17$lambda$16(Ref.IntRef intRef, Activity activity, int i, String str, String str2, List list, Ref.IntRef intRef2, Function1 function1) {
        boolean zShow;
        String str3;
        if (intRef.element > 0 && !activity.isFinishing() && !activity.isDestroyed()) {
            zShow = CastCoverPresenter.INSTANCE.show(activity, i, str);
        } else {
            CastCoverPresenter.INSTANCE.fpOpDismissOn(i);
            zShow = false;
        }
        INSTANCE.notifyStateChanged();
        if (intRef.element == 0) {
            str3 = "已撤回 " + str2 + " 投屏（已关闭 " + list.size() + " 个应用）";
        } else if (zShow) {
            str3 = "已撤回 " + str2 + " 投屏（已清理后台并遮挡原画面，再点撤回可解除）";
        } else if (intRef2.element > 0) {
            str3 = "已关闭 " + intRef2.element + " 个应用，其余 " + intRef.element + " 个已清理后台";
        } else {
            str3 = "已清理 " + str2 + " 投放后台并移除记录";
        }
        function1.invoke(str3);
    }

    private final boolean fpEnterPresentationBoard(final Activity activity, final int i, String str) {
        Object obj;
        Unit unit;
        final PresentationBoardEntry presentationBoardEntry;
        Object obj2;
        int i2;
        Display displayDisplayById = CastDisplayScanner.INSTANCE.displayById(activity, i);
        if (displayDisplayById == null) {
            return false;
        }
        SecondaryDotPresenter.INSTANCE.hide(i);
        synchronized (this) {
            PresentationBoardEntry presentationBoardEntryRemove = presentationBoards.remove(Integer.valueOf(i));
            if (presentationBoardEntryRemove != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    Presentation presentationFpFetchPresentation = presentationBoardEntryRemove.fpFetchPresentation();
                    if (presentationFpFetchPresentation != null) {
                        presentationFpFetchPresentation.dismiss();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    obj = Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Result.box-impl(obj);
            }
            presentationBoardEntry = new PresentationBoardEntry(i, str, new WeakReference(activity), null, 8, null);
            presentationBoards.put(Integer.valueOf(i), presentationBoardEntry);
        }
        try {
            Result.Companion companion3 = Result.Companion;
            SecondaryBoardManager secondaryBoardManager = this;
            final Presentation presentation = new Presentation(activity, displayDisplayById);
            final Context context = presentation.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            Float fValueOf = Float.valueOf(displayMetrics.density);
            if (fValueOf.floatValue() <= 0.0f) {
                fValueOf = null;
            }
            float fFloatValue = fValueOf != null ? fValueOf.floatValue() : activity.getResources().getDisplayMetrics().density;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setBackgroundColor(Color.parseColor("#0D0E11"));
            linearLayout.setPadding(openPresentationBoard$lambda$37$dp(fFloatValue, 24), openPresentationBoard$lambda$37$dp(fFloatValue, 18), openPresentationBoard$lambda$37$dp(fFloatValue, 24), openPresentationBoard$lambda$37$dp(fFloatValue, 16));
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setPadding(0, 0, 0, openPresentationBoard$lambda$37$dp(fFloatValue, 12));
            TextView textView = new TextView(context);
            textView.setText("在「" + str + "」上选择应用");
            textView.setTextColor(Color.parseColor("#F2F3F5"));
            textView.setTextSize(2, 20.0f);
            textView.setTypeface(Typeface.create("sans-serif-medium", 1));
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout2.addView(SecondaryBoardManagerKt.buildBoardPillButton$default(context, "关闭桌面", false, false, new Function0() { // from class: com.zcplay.ext.cast.SecondaryBoardManager$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return SecondaryBoardManager.openPresentationBoard$lambda$37$lambda$26(this.f$0, i);
                }
            }, 8, null), new LinearLayout.LayoutParams(-2, openPresentationBoard$lambda$37$dp(fFloatValue, 40)));
            linearLayout.addView(linearLayout2);
            ScrollView scrollView = new ScrollView(context);
            scrollView.setVerticalScrollBarEnabled(false);
            float f = fFloatValue;
            final LinearLayout linearLayout3 = new LinearLayout(context);
            linearLayout3.setOrientation(1);
            scrollView.addView(linearLayout3, new ViewGroup.LayoutParams(-1, -2));
            linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            presentation.setContentView(linearLayout);
            Window window = presentation.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = -1;
                attributes.gravity = 8388659;
                window.setAttributes(attributes);
                window.addFlags(CastDisplayInfo.FLAG_TRUSTED);
            }
            presentation.show();
            presentationBoardEntry.setPresentation(presentation);
            notifyStateChanged();
            Integer numValueOf = Integer.valueOf(MathKt.roundToInt(displayMetrics.widthPixels / f));
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            int iIntValue = num != null ? num.intValue() : 960;
            if (iIntValue >= 1200) {
                i2 = 5;
            } else {
                i2 = iIntValue >= 820 ? 4 : 3;
            }
            final int i3 = i2;
            new Thread(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryBoardManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    SecondaryBoardManager.openPresentationBoard$lambda$37$lambda$36(activity, this, presentationBoardEntry, presentation, context, linearLayout3, i3, i);
                }
            }, "zcarplay-pres-board-scan").start();
            obj2 = Result.constructor-impl(true);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.exceptionOrNull-impl(obj2) != null) {
            SecondaryBoardManager secondaryBoardManager2 = INSTANCE;
            synchronized (secondaryBoardManager2) {
                presentationBoards.remove(Integer.valueOf(i));
            }
            secondaryBoardManager2.notifyStateChanged();
            obj2 = false;
        }
        return ((Boolean) obj2).booleanValue();
    }

    private static final int openPresentationBoard$lambda$37$dp(float f, int i) {
        return MathKt.roundToInt(i * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openPresentationBoard$lambda$37$lambda$26(SecondaryBoardManager secondaryBoardManager, int i) {
        secondaryBoardManager.fpOpDismissOn(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openPresentationBoard$lambda$37$lambda$36(final Activity activity, final SecondaryBoardManager secondaryBoardManager, final PresentationBoardEntry presentationBoardEntry, final Presentation presentation, final Context context, final LinearLayout linearLayout, final int i, final int i2) {
        final List<CastAppEntry> listScan = CastAppCatalog.INSTANCE.scan(activity);
        secondaryBoardManager.getUiHandler().post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryBoardManager$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                SecondaryBoardManager.openPresentationBoard$lambda$37$lambda$36$lambda$35(presentationBoardEntry, presentation, context, linearLayout, listScan, i, secondaryBoardManager, i2, activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openPresentationBoard$lambda$37$lambda$36$lambda$35(final PresentationBoardEntry presentationBoardEntry, final Presentation presentation, Context context, LinearLayout linearLayout, List list, int i, final SecondaryBoardManager secondaryBoardManager, final int i2, final Activity activity) {
        if (presentationBoardEntry.fpFetchPresentation() != presentation) {
            return;
        }
        SecondaryBoardManagerKt.fpPopulateClientGrid(context, linearLayout, list, i, 76, Color.parseColor("#F2F3F5"), 14.5f, new Function1() { // from class: com.zcplay.ext.cast.SecondaryBoardManager$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return SecondaryBoardManager.openPresentationBoard$lambda$37$lambda$36$lambda$35$lambda$34(this.f$0, presentationBoardEntry, i2, activity, presentation, (CastAppEntry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openPresentationBoard$lambda$37$lambda$36$lambda$35$lambda$34(final SecondaryBoardManager secondaryBoardManager, PresentationBoardEntry presentationBoardEntry, int i, Activity activity, Presentation presentation, CastAppEntry castAppEntry) {
        Intrinsics.checkNotNullParameter(castAppEntry, "picked");
        try {
            Result.Companion companion = Result.Companion;
            presentation.dismiss();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        presentationBoardEntry.setPresentation(null);
        CastCoverPresenter.INSTANCE.fpOpDismissOn(i);
        Activity activity2 = activity;
        CastLaunchResult castLaunchResultFpLaunchClient = CastLauncher.INSTANCE.fpLaunchClient(activity2, castAppEntry.getPackageName(), i);
        if (castLaunchResultFpLaunchClient.getSuccess()) {
            PluginRuntimeHost pluginRuntimeHost = hostRef;
            if (pluginRuntimeHost != null) {
                secondaryBoardManager.recordAppCast$ext_secondary_cast(pluginRuntimeHost, castAppEntry, i);
            }
        } else {
            String errorMessage = castLaunchResultFpLaunchClient.getErrorMessage();
            if (errorMessage == null) {
                errorMessage = "投放失败";
            }
            Toast.makeText(activity2, errorMessage, 0).show();
        }
        SecondaryDotPresenter.INSTANCE.show(activity, i, new Function1() { // from class: com.zcplay.ext.cast.SecondaryBoardManager$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return SecondaryBoardManager.openPresentationBoard$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33(this.f$0, ((Integer) obj).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openPresentationBoard$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33(SecondaryBoardManager secondaryBoardManager, int i) {
        secondaryBoardManager.bringActivityToFront$ext_secondary_cast(i);
        return Unit.INSTANCE;
    }

    private final void fpHaltKeepAlive() {
        try {
            Result.Companion companion = Result.Companion;
            SecondaryBoardManager secondaryBoardManager = this;
            PluginRuntimeHost pluginRuntimeHost = hostRef;
            Result.constructor-impl(pluginRuntimeHost != null ? Boolean.valueOf(pluginRuntimeHost.stopPluginService(SecondaryCastExtensionPlugin.EXTENSION_ID)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void fpOpPruneDeadBoardsLocked() {
        Set<Map.Entry<Integer, Pair<WeakReference<SecondaryBoardActivityDelegate>, WeakReference<Activity>>>> setEntrySet = activityBoards.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            Map.Entry entry = (Map.Entry) obj;
            Intrinsics.checkNotNull(entry);
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            Activity activity = (Activity) ((WeakReference) ((Pair) value).getSecond()).get();
            boolean z = false;
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                z = true;
            }
            if (!z) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((Integer) ((Map.Entry) it.next()).getKey());
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            activityBoards.remove((Integer) it2.next());
        }
    }

    private final void notifyStateChanged() {
        Iterator<Function0<Unit>> it = stateListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Function0<Unit> next = it.next();
            try {
                Result.Companion companion = Result.Companion;
                SecondaryBoardManager secondaryBoardManager = this;
                next.invoke();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }
}
