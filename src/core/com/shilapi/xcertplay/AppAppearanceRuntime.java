package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AppAppearance.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0001J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00142\u0014\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\f0\u000bJ\r\u0010\u0016\u001a\u00020\fH\u0000¢\u0006\u0002\b\u0017R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bRF\u0010\t\u001a:\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\f0\u000b0\nj\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\f0\u000b`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/AppAppearanceRuntime;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "lock", "hostOwner", "hostNight", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/lang/Boolean;", "observers", "Ljava/util/LinkedHashMap;", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/collections/LinkedHashMap;", "()Ljava/lang/Boolean;", "publishHost", "owner", "night", "clearHost", "observeHost", "Lkotlin/Function0;", "observer", "resetForTest", "resetForTest$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AppAppearanceRuntime {
    private static java.lang.Boolean hostNight;
    private static java.lang.Object hostOwner;
    public static final com.shilapi.xcertplay.AppAppearanceRuntime INSTANCE = new com.shilapi.xcertplay.AppAppearanceRuntime();
    private static final java.lang.Object lock = new java.lang.Object();
    private static final java.util.LinkedHashMap<java.lang.Object, kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit>> observers = new java.util.LinkedHashMap<>();

    private AppAppearanceRuntime() {
    }

    public final java.lang.Boolean fpPeerDark() {
        java.lang.Boolean bool;
        synchronized (lock) {
            bool = hostNight;
        }
        return bool;
    }

    /** 兼容反射查询接口（供 AirPlay 影院 / 车外喊话 / 流媒体后视镜与自制弹框同步应用内手动日夜模式）。 */
    public final java.lang.Boolean isNight() {
        return fpPeerDark();
    }

    public final void fpPublishPeer(java.lang.Object obj, boolean z) {
        java.util.List listEmptyList;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "owner");
        synchronized (lock) {
            boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(hostNight, java.lang.Boolean.valueOf(z));
            hostOwner = obj;
            hostNight = java.lang.Boolean.valueOf(z);
            if (zAreEqual) {
                listEmptyList = kotlin.collections.CollectionsKt.emptyList();
            } else {
                java.util.Collection<kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit>> collectionValues = observers.values();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                listEmptyList = kotlin.collections.CollectionsKt.toList(collectionValues);
            }
        }
        java.util.Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            ((kotlin.jvm.functions.Function1) it.next()).invoke(java.lang.Boolean.valueOf(z));
        }
    }

    public final void fpPurgePeer(java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "owner");
        synchronized (lock) {
            if (hostOwner != obj) {
                return;
            }
            hostOwner = null;
            if (hostNight == null) {
                return;
            }
            hostNight = null;
            java.util.Collection<kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit>> collectionValues = observers.values();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            java.util.Iterator it = kotlin.collections.CollectionsKt.toList(collectionValues).iterator();
            while (it.hasNext()) {
                ((kotlin.jvm.functions.Function1) it.next()).invoke((java.lang.Object) null);
            }
        }
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> fpTrackPeer(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        java.lang.Boolean bool;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "observer");
        final java.lang.Object obj = new java.lang.Object();
        synchronized (lock) {
            observers.put(obj, function1);
            bool = hostNight;
        }
        function1.invoke(bool);
        return new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.AppAppearanceRuntime$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.AppAppearanceRuntime.observeHost$lambda$7(obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit observeHost$lambda$7(java.lang.Object obj) {
        synchronized (lock) {
            observers.remove(obj);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void resetForTest$common() {
        synchronized (lock) {
            hostOwner = null;
            hostNight = null;
            observers.clear();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }
}
