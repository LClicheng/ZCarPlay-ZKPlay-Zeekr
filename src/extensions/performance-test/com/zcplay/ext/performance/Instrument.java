package com.zcplay.ext.performance;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Presentation;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.StreamingMirrorController;
import com.zcplay.shell.api.ActivityDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Instrument.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\u001aH\u0002J\n\u00102\u001a\u0004\u0018\u000103H\u0002J\b\u00104\u001a\u00020\u000eH\u0002J\u0006\u00105\u001a\u00020\fJ\u000e\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0018J\u0006\u00107\u001a\u00020\fJ\u0006\u00108\u001a\u00020\fJ\u0006\u00109\u001a\u00020\fJ\u0010\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u001aH\u0002J\b\u0010<\u001a\u00020\fH\u0002J\b\u0010=\u001a\u00020\fH\u0002J\u0010\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u001aH\u0002J\b\u0010@\u001a\u00020\fH\u0002J\u0018\u0010A\u001a\u00020\f2\u0006\u0010B\u001a\u0002032\u0006\u0010C\u001a\u00020\u000eH\u0002J&\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020\u001a2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010H\u001a\u00020\fH\u0002J\u0016\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u001a2\u0006\u0010L\u001a\u00020\u0003J\u0010\u0010M\u001a\u00020\f2\u0006\u0010N\u001a\u00020OH\u0002J\b\u0010P\u001a\u00020\fH\u0002J\u0006\u0010Q\u001a\u00020\fJ\b\u0010R\u001a\u00020\fH\u0002J\u0010\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\u0018H\u0016J\u0010\u0010U\u001a\u00020\f2\u0006\u0010T\u001a\u00020\u0018H\u0016J\u0010\u0010V\u001a\u00020\f2\u0006\u0010T\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010+\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b/\u0010-¨\u0006W"}, d2 = {"Lcom/zcplay/ext/performance/Instrument;", "Landroid/hardware/display/DisplayManager$DisplayListener;", "owner", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "mount", "Lkotlin/Function1;", "Landroid/content/Context;", "Landroid/view/View;", "unmount", "Lkotlin/Function0;", "", "report", "", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "ui", "Landroid/os/Handler;", "manager", "Landroid/hardware/display/DisplayManager;", "kotlin.jvm.PlatformType", "visible", "target", "", "pending", "", "secondary", "panel", "Landroid/app/Presentation;", "mountedRoot", "chooser", "Landroid/app/AlertDialog;", "paused", "registered", "yieldedMirror", "pendingMirrorRestore", "Ljava/lang/Runnable;", "timeout", "frameCheck", "retry", "attempt", "confirmed", "ready", "getReady", "()Z", "active", "getActive", "message", "text", "selected", "Landroid/view/Display;", "usable", "start", "displayId", "stop", "refreshFitLayout", "toggle", "log", "event", "yieldStreamingMirrorIfNeeded", "scheduleMirrorRestoreIfNeeded", "failed", "reason", "project", "showPanel", "display", "overlay", "checkFrame", "view", "mode", "unavailable", "launchSecondary", "delegate", "Lcom/zcplay/shell/api/ActivityDelegate;", "route", "activity", "configure", "window", "Landroid/view/Window;", "disconnected", "closeOutput", "releaseWindow", "onDisplayRemoved", "id", "onDisplayAdded", "onDisplayChanged", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class Instrument implements DisplayManager.DisplayListener {
    private int attempt;
    private AlertDialog chooser;
    private boolean confirmed;
    private Runnable frameCheck;
    private final PluginRuntimeHost host;
    private final DisplayManager manager;
    private final Function1<Context, View> mount;
    private View mountedRoot;
    private final Activity owner;
    private Presentation panel;
    private boolean paused;
    private String pending;
    private Runnable pendingMirrorRestore;
    private boolean registered;
    private final Function1<Boolean, Unit> report;
    private Runnable retry;
    private Activity secondary;
    private int target;
    private final Runnable timeout;
    private final Handler ui;
    private final Function0<Unit> unmount;
    private boolean visible;
    private boolean yieldedMirror;

    /* JADX WARN: Multi-variable type inference failed */
    public Instrument(Activity activity, PluginRuntimeHost pluginRuntimeHost, Function1<? super Context, ? extends View> function1, Function0<Unit> function0, Function1<? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(activity, "owner");
        Intrinsics.checkNotNullParameter(function1, "mount");
        Intrinsics.checkNotNullParameter(function0, "unmount");
        Intrinsics.checkNotNullParameter(function2, "report");
        this.owner = activity;
        this.host = pluginRuntimeHost;
        this.mount = function1;
        this.unmount = function0;
        this.report = function2;
        this.ui = new Handler(Looper.getMainLooper());
        this.manager = (DisplayManager) activity.getSystemService(DisplayManager.class);
        this.timeout = new Runnable() { // from class: com.zcplay.ext.performance.Instrument$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Instrument.timeout$lambda$0(this.f$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void timeout$lambda$0(Instrument instrument) {
        if (instrument.pending != null) {
            instrument.failed("activity-timeout");
        }
    }

    public final boolean getReady() {
        return this.confirmed && getActive();
    }

    public final boolean getActive() {
        return (this.panel == null && this.secondary == null) ? false : true;
    }

    private final void message(String text) {
        Toast.makeText(this.owner, text, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Display selected() {
        Display display;
        int i = this.target;
        if (i <= 0 || i == InstrumentKt.fpSurfaceUid(this.owner) || (display = this.manager.getDisplay(this.target)) == null || !display.isValid()) {
            return null;
        }
        return display;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean usable() {
        return (!this.visible || this.paused || this.owner.isFinishing() || this.owner.isDestroyed()) ? false : true;
    }

    public final void start() {
        start(PerformancePrefs.INSTANCE.loadDisplayId(this.owner));
    }

    public final void start(int displayId) {
        Object obj;
        if (this.visible) {
            return;
        }
        this.visible = true;
        this.target = displayId;
        try {
            Result.Companion companion = Result.Companion;
            Instrument instrument = this;
            this.manager.registerDisplayListener(this, this.ui);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.registered = Result.isSuccess-impl(obj);
        if (this.target <= 0 || this.paused) {
            return;
        }
        if (selected() != null) {
            project();
            return;
        }
        message("所选仪表 #" + this.target + " 未连接，中控可继续使用");
    }

    public final void stop() {
        this.visible = false;
        if (this.registered) {
            try {
                Result.Companion companion = Result.Companion;
                Instrument instrument = this;
                this.manager.unregisterDisplayListener(this);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        this.registered = false;
        AlertDialog alertDialog = this.chooser;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.chooser = null;
        closeOutput();
        scheduleMirrorRestoreIfNeeded();
    }

    public final void fpSyncFitGrid() {
        View view = this.mountedRoot;
        if (view != null) {
            view.requestLayout();
        }
    }

    public final void toggle() {
        if (this.visible && this.chooser == null) {
            if (getActive() || this.pending != null) {
                this.paused = true;
                closeOutput();
                scheduleMirrorRestoreIfNeeded();
                return;
            }
            this.paused = false;
            if (selected() == null) {
                final List listDisplays = InstrumentKt.displays(this.owner);
                if (listDisplays.isEmpty()) {
                    message("未找到可用副屏，请检查仪表连接及系统权限");
                    return;
                }
                AlertDialog.Builder title = new AlertDialog.Builder(this.owner).setTitle("选择仪表屏幕 · 下次自动投屏");
                List list = listDisplays;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(InstrumentKt.label((Display) it.next()));
                }
                this.chooser = title.setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.zcplay.ext.performance.Instrument$$ExternalSyntheticLambda5
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        Instrument.toggle$lambda$5(this.f$0, listDisplays, dialogInterface, i);
                    }
                }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.zcplay.ext.performance.Instrument$$ExternalSyntheticLambda6
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f$0.chooser = null;
                    }
                }).show();
                return;
            }
            project();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggle$lambda$5(Instrument instrument, List list, DialogInterface dialogInterface, int i) {
        if (instrument.visible) {
            instrument.target = ((Display) list.get(i)).getDisplayId();
            PerformancePrefs.INSTANCE.saveDisplayId(instrument.owner, instrument.target);
            instrument.project();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String event) {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            Instrument instrument = this;
            PluginRuntimeHost pluginRuntimeHost = this.host;
            if (pluginRuntimeHost != null) {
                pluginRuntimeHost.log("ZCarPlay-Performance", "instrument #" + this.target + " " + event);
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

    private final void fpYieldStreamingFlipIfNeeded() {
        Object obj;
        Object obj2;
        Runnable runnable = this.pendingMirrorRestore;
        if (runnable != null) {
            this.ui.removeCallbacks(runnable);
        }
        this.pendingMirrorRestore = null;
        if (this.yieldedMirror) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            Instrument instrument = this;
            obj = Result.constructor-impl(PluginRegistry.INSTANCE.streamingMirror());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        StreamingMirrorController streamingMirrorController = (StreamingMirrorController) (Result.isFailure-impl(obj) ? null : obj);
        if (streamingMirrorController == null) {
            return;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            Instrument instrument2 = this;
            obj2 = Result.constructor-impl(Boolean.valueOf(streamingMirrorController.isRunning()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = false;
        }
        if (((Boolean) obj2).booleanValue()) {
            this.yieldedMirror = true;
            try {
                Result.Companion companion5 = Result.Companion;
                Instrument instrument3 = this;
                streamingMirrorController.stop(false);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
            log("yielded streaming mirror for cluster projection");
        }
    }

    private final void scheduleMirrorRestoreIfNeeded() {
        if (this.yieldedMirror) {
            this.yieldedMirror = false;
            Runnable runnable = this.pendingMirrorRestore;
            if (runnable != null) {
                this.ui.removeCallbacks(runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: com.zcplay.ext.performance.Instrument$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Instrument.scheduleMirrorRestoreIfNeeded$lambda$14(this.f$0);
                }
            };
            this.pendingMirrorRestore = runnable2;
            this.ui.postDelayed(runnable2, 60L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleMirrorRestoreIfNeeded$lambda$14(Instrument instrument) {
        Object obj;
        Activity applicationContext;
        instrument.pendingMirrorRestore = null;
        if (instrument.getActive() || instrument.pending != null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(PluginRegistry.INSTANCE.streamingMirror());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        StreamingMirrorController streamingMirrorController = (StreamingMirrorController) (Result.isFailure-impl(obj) ? null : obj);
        if (streamingMirrorController == null) {
            return;
        }
        if (instrument.owner.isFinishing() || instrument.owner.isDestroyed()) {
            applicationContext = instrument.owner.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        } else {
            applicationContext = instrument.owner;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            streamingMirrorController.ensureStartedIfEnabled(applicationContext, 0L);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        instrument.log("restored streaming mirror after cluster closed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failed(String reason) {
        log(reason);
        closeOutput();
        scheduleMirrorRestoreIfNeeded();
        this.paused = true;
        if (this.visible) {
            message("仪表 #" + this.target + " 未显示，请检查屏幕选择和悬浮窗权限，点击「投至仪表」重试");
        }
    }

    private final void project() {
        Display displaySelected;
        Object obj;
        if (usable() && !getActive() && this.pending == null && this.retry == null && (displaySelected = selected()) != null) {
            fpYieldStreamingFlipIfNeeded();
            boolean z = false;
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    Result.Companion companion = Result.Companion;
                    Instrument instrument = this;
                    obj = Result.constructor-impl(Boolean.valueOf(Settings.canDrawOverlays(this.owner.getApplicationContext())));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = false;
                }
                if (((Boolean) obj).booleanValue()) {
                    z = true;
                }
            }
            fpPresentPanel(displaySelected, z);
        }
    }

    private final void fpPresentPanel(Display display, boolean z) {
        final boolean z2;
        Throwable th;
        Object obj;
        Activity activityCreateDisplayContext;
        if (!usable() || getActive() || this.pending != null || selected() == null) {
            return;
        }
        final String str = z ? "overlay" : "presentation";
        final int i = this.attempt + 1;
        this.attempt = i;
        log("opening " + str + " state=" + display.getState());
        try {
            Result.Companion companion = Result.Companion;
            Instrument instrument = this;
            if (z) {
                try {
                    activityCreateDisplayContext = this.owner.getApplicationContext().createDisplayContext(display);
                } catch (Throwable th2) {
                    th = th2;
                    z2 = z;
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } else {
                activityCreateDisplayContext = this.owner;
            }
            z2 = z;
            try {
                final Instrument$showPanel$1$dialog$1 instrument$showPanel$1$dialog$1 = new Instrument$showPanel$1$dialog$1(activityCreateDisplayContext, display, this, z2, str, i, this);
                i = i;
                try {
                    this.panel = instrument$showPanel$1$dialog$1;
                    try {
                        DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: com.zcplay.ext.performance.Instrument$$ExternalSyntheticLambda3
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                Instrument.showPanel$lambda$17$lambda$16(this.f$0, instrument$showPanel$1$dialog$1, i, this, str, z2, dialogInterface);
                            }
                        };
                        z2 = z2;
                        instrument$showPanel$1$dialog$1.setOnDismissListener(onDismissListener);
                        instrument$showPanel$1$dialog$1.show();
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        th = th3;
                        z2 = z2;
                        th = th;
                        Result.Companion companion3 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                i = i;
            }
        } catch (Throwable th6) {
            th = th6;
            z2 = z;
        }
        Throwable th7 = Result.exceptionOrNull-impl(obj);
        if (th7 != null) {
            String simpleName = th7.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            showPanel$next(i, this, str, z2, simpleName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPanel$next(int i, Instrument instrument, String str, boolean z, String str2) {
        if (i == instrument.attempt && instrument.usable()) {
            instrument.log(str + " " + str2);
            instrument.fpDropViewport();
            Display displaySelected = instrument.selected();
            if (displaySelected == null) {
                return;
            }
            if (z) {
                instrument.fpPresentPanel(displaySelected, false);
            } else {
                instrument.fpLaunchSub();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPanel$lambda$17$lambda$16(Instrument instrument, Instrument$showPanel$1$dialog$1 instrument$showPanel$1$dialog$1, int i, Instrument instrument2, String str, boolean z, DialogInterface dialogInterface) {
        if (instrument.panel == instrument$showPanel$1$dialog$1 && i == instrument.attempt) {
            if (instrument.confirmed) {
                instrument.disconnected();
            } else {
                showPanel$next(i, instrument2, str, z, "dismissed before draw");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpAuditSlice(final View view, final String str, final Function0<Unit> function0) {
        final int i = this.attempt;
        final Runnable runnable = new Runnable() { // from class: com.zcplay.ext.performance.Instrument$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Instrument.checkFrame$lambda$19(i, this, function0);
            }
        };
        this.frameCheck = runnable;
        this.ui.postDelayed(runnable, 1800L);
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.zcplay.ext.performance.Instrument$checkFrame$1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (view.getWidth() > 0 && view.getHeight() > 0 && view.isShown()) {
                    view.getViewTreeObserver().removeOnPreDrawListener(this);
                    if (i == this.attempt && this.usable()) {
                        Display display = view.getDisplay();
                        Integer numValueOf = display != null ? Integer.valueOf(display.getDisplayId()) : null;
                        int i2 = this.target;
                        if (numValueOf != null && numValueOf.intValue() == i2) {
                            this.confirmed = true;
                            this.ui.removeCallbacks(runnable);
                            this.frameCheck = null;
                            this.log(str + " ready " + view.getWidth() + "x" + view.getHeight());
                            this.report.invoke(true);
                        } else {
                            this.log(str + " wrong display actual=" + numValueOf);
                            this.ui.removeCallbacks(runnable);
                            this.ui.post(runnable);
                            return false;
                        }
                    }
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkFrame$lambda$19(int i, Instrument instrument, Function0 function0) {
        if (i == instrument.attempt && instrument.usable() && !instrument.confirmed) {
            function0.invoke();
        }
    }

    private final void fpLaunchSub() {
        Object obj;
        if (!usable() || selected() == null || getActive() || this.pending != null) {
            return;
        }
        PluginRuntimeHost pluginRuntimeHost = this.host;
        if (Build.VERSION.SDK_INT >= 26 && pluginRuntimeHost != null) {
            String str = InstrumentKt.DASH_ROUTE + UUID.randomUUID();
            this.pending = str;
            try {
                Result.Companion companion = Result.Companion;
                Instrument instrument = this;
                obj = Result.constructor-impl(Boolean.valueOf(PluginRuntimeHost.launchSecondaryDisplayActivity$default(pluginRuntimeHost, SamplingKt.PERFORMANCE, str, this.target, (Bundle) null, 8, (Object) null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = false;
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!Intrinsics.areEqual(str, this.pending)) {
                return;
            }
            if (zBooleanValue) {
                this.ui.postDelayed(this.timeout, 1500L);
                return;
            }
        }
        failed("secondary activity unavailable");
    }

    /* JADX INFO: renamed from: com.zcplay.ext.performance.Instrument$delegate$1, reason: invalid class name */
    /* JADX INFO: compiled from: Instrument.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"com/zcplay/ext/performance/Instrument$delegate$1", "Lcom/zcplay/shell/api/ActivityDelegate;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "", "onDestroy", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    public static final class AnonymousClass1 implements ActivityDelegate {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $route;

        AnonymousClass1(String str, Activity activity) {
            this.$route = str;
            this.$activity = activity;
        }

        public void onActivityResult(int i, int i2, Intent intent) {
            super.onActivityResult(i, i2, intent);
        }

        public void onConfigurationChanged(Configuration configuration) {
            super.onConfigurationChanged(configuration);
        }

        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            return super.onKeyDown(i, keyEvent);
        }

        public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
            super.onMultiWindowModeChanged(z, configuration);
        }

        public void onNewIntent(Intent intent) {
            super.onNewIntent(intent);
        }

        public void onPause() {
            super.onPause();
        }

        public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
            super.onPictureInPictureModeChanged(z, configuration);
        }

        public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }

        public void onResume() {
            super.onResume();
        }

        public void onStart() {
            super.onStart();
        }

        public void onStop() {
            super.onStop();
        }

        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
        }

        public void onCreate(Bundle savedInstanceState) {
            Object obj;
            if (Intrinsics.areEqual(Instrument.this.pending, this.$route) && Instrument.this.usable() && !Instrument.this.getActive()) {
                if (InstrumentKt.fpSurfaceUid(this.$activity) == Instrument.this.target && Instrument.this.selected() != null) {
                    Instrument.this.ui.removeCallbacks(Instrument.this.timeout);
                    Instrument.this.pending = null;
                    Instrument.this.secondary = this.$activity;
                    final Instrument instrument = Instrument.this;
                    Activity activity = this.$activity;
                    try {
                        Result.Companion companion = Result.Companion;
                        AnonymousClass1 anonymousClass1 = this;
                        Window window = activity.getWindow();
                        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                        instrument.configure(window);
                        View view = (View) instrument.mount.invoke(activity);
                        instrument.mountedRoot = view;
                        activity.setContentView(view);
                        instrument.fpAuditSlice(view, "activity", new Function0() { // from class: com.zcplay.ext.performance.Instrument$delegate$1$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Instrument.AnonymousClass1.onCreate$lambda$1$lambda$0(instrument);
                            }
                        });
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Instrument instrument2 = Instrument.this;
                    Throwable th2 = Result.exceptionOrNull-impl(obj);
                    if (th2 != null) {
                        instrument2.failed("activity " + th2.getClass().getSimpleName());
                        return;
                    }
                    return;
                }
                this.$activity.finish();
                Instrument.this.failed("activity on wrong display");
                return;
            }
            this.$activity.finish();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onCreate$lambda$1$lambda$0(Instrument instrument) {
            instrument.failed("activity did not draw");
            return Unit.INSTANCE;
        }

        public boolean onBackPressed() {
            if (Instrument.this.secondary != this.$activity) {
                return true;
            }
            Instrument.this.toggle();
            return true;
        }

        public void onDestroy() {
            if (Instrument.this.secondary != this.$activity) {
                return;
            }
            Instrument.this.secondary = null;
            Instrument.this.disconnected();
        }
    }

    public final ActivityDelegate delegate(String route, Activity activity) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new AnonymousClass1(route, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configure(Window window) {
        window.setBackgroundDrawable(new ColorDrawable(-16777216));
        window.setLayout(-1, -1);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        window.clearFlags(2);
        window.addFlags(152);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disconnected() {
        closeOutput();
        if (!usable() || selected() == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.zcplay.ext.performance.Instrument$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Instrument.disconnected$lambda$21(this.f$0);
            }
        };
        this.retry = runnable;
        this.ui.postDelayed(runnable, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void disconnected$lambda$21(Instrument instrument) {
        instrument.retry = null;
        instrument.project();
    }

    public final void closeOutput() {
        Runnable runnable = this.retry;
        if (runnable != null) {
            this.ui.removeCallbacks(runnable);
        }
        this.retry = null;
        fpDropViewport();
    }

    private final void fpDropViewport() {
        this.attempt++;
        this.confirmed = false;
        Runnable runnable = this.frameCheck;
        if (runnable != null) {
            this.ui.removeCallbacks(runnable);
        }
        Unit unit = null;
        this.frameCheck = null;
        this.ui.removeCallbacks(this.timeout);
        this.pending = null;
        this.mountedRoot = null;
        Activity activity = this.secondary;
        Presentation presentation = this.panel;
        this.secondary = null;
        this.panel = null;
        try {
            Result.Companion companion = Result.Companion;
            Instrument instrument = this;
            if (presentation != null) {
                presentation.dismiss();
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (activity != null && !activity.isFinishing()) {
            activity.finish();
        }
        this.unmount.invoke();
        this.report.invoke(false);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int id) {
        if (this.visible && id == this.target) {
            closeOutput();
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int id) {
        if (id == this.target) {
            project();
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int id) {
        int i;
        if (this.visible && (i = this.target) > 0 && id == i) {
            if (selected() == null) {
                closeOutput();
            } else {
                project();
            }
        }
    }
}
