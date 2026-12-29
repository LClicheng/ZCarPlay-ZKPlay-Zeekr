package com.shilapi.xcertplay;

import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapMirrors.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010$\u001a\u00020\u001aJ\u0018\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010\u0015J\u000e\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u001dJ\u0014\u00106\u001a\u00020\u001a2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\u0014\u00108\u001a\u00020\u001a2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\u001a\u00109\u001a\u00020\u001a2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0\u001cJ\u001a\u0010:\u001a\u00020\u001a2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u0014j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0\u001c0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u001e\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u001d@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u00100\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b1\u0010,R\u0011\u00102\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b3\u0010,¨\u0006;"}, d2 = {"Lcom/shilapi/xcertplay/MapMirrors;", "", "<init>", "()V", "CARD", "", "PHYSICAL_STREAM_ASPECT", "", "VIRTUAL_STREAM_ASPECT", "value", "streamAspect", "getStreamAspect", "()D", "setStreamAspect", "(D)V", "STREAM_ASPECT", "getSTREAM_ASPECT", "main", "Landroid/os/Handler;", "surfaces", "Ljava/util/LinkedHashMap;", "Landroid/view/Surface;", "Lkotlin/collections/LinkedHashMap;", "aspectListeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Function0;", "", "streamListeners", "Lkotlin/Function1;", "", "sink", "Lkotlin/Function2;", "getSink", "()Lkotlin/jvm/functions/Function2;", "setSink", "(Lkotlin/jvm/functions/Function2;)V", "reapply", "onChanged", "getOnChanged", "()Lkotlin/jvm/functions/Function0;", "setOnChanged", "(Lkotlin/jvm/functions/Function0;)V", "streamActive", "getStreamActive", "()Z", "set", "key", "surface", "any", "getAny", "launcherShowsMap", "getLauncherShowsMap", "setStreamActive", "active", "addAspectListener", "listener", "removeAspectListener", "addStreamListener", "removeStreamListener", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MapMirrors {
    public static final String CARD = "card";
    public static final double PHYSICAL_STREAM_ASPECT = 2.6666666666666665d;
    public static final double VIRTUAL_STREAM_ASPECT = 1.7777777777777777d;
    private static Function0<Unit> onChanged;
    private static Function2<? super String, ? super Surface, Unit> sink;
    private static boolean streamActive;
    public static final MapMirrors INSTANCE = new MapMirrors();
    private static double streamAspect = 2.6666666666666665d;
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final LinkedHashMap<String, Surface> surfaces = new LinkedHashMap<>();
    private static final CopyOnWriteArraySet<Function0<Unit>> aspectListeners = new CopyOnWriteArraySet<>();
    private static final CopyOnWriteArraySet<Function1<Boolean, Unit>> streamListeners = new CopyOnWriteArraySet<>();

    private MapMirrors() {
    }

    public final double getStreamAspect() {
        return streamAspect;
    }

    public final void setStreamAspect(double d) {
        if (Math.abs(d) > Double.MAX_VALUE || d <= 0.0d) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (streamAspect == d) {
            return;
        }
        streamAspect = d;
        main.post(new Runnable() { // from class: com.shilapi.xcertplay.MapMirrors$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MapMirrors._set_streamAspect_$lambda$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_streamAspect_$lambda$1() {
        Iterator<T> it = aspectListeners.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }

    public final double fpFetchAspect() {
        return streamAspect;
    }

    public final Function2<String, Surface, Unit> getSink() {
        return sink;
    }

    public final void setSink(Function2<? super String, ? super Surface, Unit> function2) {
        sink = function2;
    }

    public final void reapply() {
        Function2<? super String, ? super Surface, Unit> function2 = sink;
        if (function2 == null) {
            return;
        }
        for (Map.Entry<String, Surface> entry : surfaces.entrySet()) {
            function2.invoke(entry.getKey(), entry.getValue());
        }
    }

    public final Function0<Unit> getOnChanged() {
        return onChanged;
    }

    public final void setOnChanged(Function0<Unit> function0) {
        onChanged = function0;
    }

    public final boolean getStreamActive() {
        return streamActive;
    }

    public final void set(String key, Surface surface) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (surface == null) {
            if (surfaces.remove(key) == null) {
                return;
            }
        } else {
            surfaces.put(key, surface);
        }
        Function2<? super String, ? super Surface, Unit> function2 = sink;
        if (function2 != null) {
            function2.invoke(key, surface);
        }
        Function0<Unit> function0 = onChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean getAny() {
        return !surfaces.isEmpty();
    }

    public final boolean getLauncherShowsMap() {
        Set<String> setKeySet = surfaces.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Set<String> set = setKeySet;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (!Intrinsics.areEqual((String) it.next(), CARD)) {
                return true;
            }
        }
        return false;
    }

    public final void setStreamActive(final boolean active) {
        main.post(new Runnable() { // from class: com.shilapi.xcertplay.MapMirrors$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MapMirrors.setStreamActive$lambda$5(active);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStreamActive$lambda$5(boolean z) {
        if (streamActive == z) {
            return;
        }
        streamActive = z;
        Iterator<T> it = streamListeners.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Boolean.valueOf(z));
        }
    }

    public final void addAspectListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aspectListeners.add(listener);
    }

    public final void removeAspectListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aspectListeners.remove(listener);
    }

    public final void addStreamListener(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        streamListeners.add(listener);
    }

    public final void removeStreamListener(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        streamListeners.remove(listener);
    }
}
