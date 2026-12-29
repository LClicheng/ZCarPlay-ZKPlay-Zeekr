package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterNavigation.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001/B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dJ\u001e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u0005J\u0016\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010 \u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010!\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\rJ\u000e\u0010#\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010%\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010&\u001a\u00020$J\u000e\u0010'\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000b2\u0006\u0010\u0013\u001a\u00020\u0014J \u0010*\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0013\u001a\u00020\u00142\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000bJ\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\rJ*\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u00060"}, d2 = {"Lcom/shilapi/xcertplay/ClusterNavigation;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ENABLED", "TARGET", "STREAM_WIDTH", "AUTO", "resolutions", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Pair;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getResolutions", "()Ljava/util/List;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", com.shilapi.xcertplay.ClusterNavigation.ENABLED, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.ClusterNavigation.TARGET, "note", "panel", "Lcom/shilapi/xcertplay/ClusterNavigation$Panel;", "saveNote", "select", "resolution", "setResolution", "index", "tuning", "Lcom/shilapi/xcertplay/MapTuning;", "saveTuning", "settings", "stream", "Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", "panels", "resolve", "viewport", "w", "h", "widthExpand", "Panel", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterNavigation {
    public static final java.lang.String AUTO = "auto";
    private static final java.lang.String ENABLED = "enabled";
    private static final java.lang.String PREFS = "zcplay_nav_display";
    private static final java.lang.String STREAM_WIDTH = "width";
    private static final java.lang.String TARGET = "target";
    public static final com.shilapi.xcertplay.ClusterNavigation INSTANCE = new com.shilapi.xcertplay.ClusterNavigation();
    private static final java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> resolutions = kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[]{kotlin.TuplesKt.to(1280, 720), kotlin.TuplesKt.to(1152, 648), kotlin.TuplesKt.to(1024, 576)});

    private ClusterNavigation() {
    }

    public final java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> getResolutions() {
        return resolutions;
    }

    private final android.content.SharedPreferences prefs(android.content.Context c) {
        return c.getSharedPreferences(PREFS, 0);
    }

    public final boolean enabled(android.content.Context c) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        return prefs(c).getBoolean(ENABLED, false);
    }

    public final void setEnabled(android.content.Context c, boolean value) {
        kotlin.jvm.functions.Function0<kotlin.Unit> function0FpFetchLayerPrefsSink;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        prefs(c).edit().putBoolean(ENABLED, value).apply();
        if (value || (function0FpFetchLayerPrefsSink = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpFetchLayerPrefsSink()) == null) {
            return;
        }
        function0FpFetchLayerPrefsSink.invoke();
    }

    public final java.lang.String target(android.content.Context c) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        java.lang.String string = prefs(c).getString(TARGET, AUTO);
        return string == null ? AUTO : string;
    }

    public final java.lang.String note(android.content.Context c, com.shilapi.xcertplay.ClusterNavigation.Panel panel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(panel, "panel");
        java.lang.String string = prefs(c).getString("note:" + panel.getKey(), com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
        return string == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : string;
    }

    public final void fpStoreNote(android.content.Context context, com.shilapi.xcertplay.ClusterNavigation.Panel panel, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(panel, "panel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "note");
        prefs(context).edit().putString("note:" + panel.getKey(), kotlin.text.StringsKt.trim(str).toString()).apply();
    }

    public final void select(android.content.Context c, java.lang.String target) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(target, TARGET);
        prefs(c).edit().putString(TARGET, target).apply();
        kotlin.jvm.functions.Function0<kotlin.Unit> function0FpFetchLayerPrefsSink = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpFetchLayerPrefsSink();
        if (function0FpFetchLayerPrefsSink != null) {
            function0FpFetchLayerPrefsSink.invoke();
        }
    }

    public final int resolution(android.content.Context c) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        android.content.SharedPreferences sharedPreferencesPrefs = prefs(c);
        int i = sharedPreferencesPrefs.getInt("width", 1280);
        if (i == 953) {
            i = 1024;
            sharedPreferencesPrefs.edit().putInt("width", 1024).apply();
        }
        java.util.Iterator<kotlin.Pair<java.lang.Integer, java.lang.Integer>> it = resolutions.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((java.lang.Number) it.next().getFirst()).intValue() == i) {
                return kotlin.ranges.RangesKt.coerceAtLeast(i2, 0);
            }
            i2++;
        }
        i2 = -1;
        return kotlin.ranges.RangesKt.coerceAtLeast(i2, 0);
    }

    public final void setResolution(android.content.Context c, int index) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        kotlin.Pair pair = (kotlin.Pair) kotlin.collections.CollectionsKt.getOrNull(resolutions, index);
        if (pair != null) {
            prefs(c).edit().putInt("width", ((java.lang.Number) pair.getFirst()).intValue()).apply();
        }
    }

    public final com.shilapi.xcertplay.MapTuning fpOpTuning(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "c");
        android.content.SharedPreferences sharedPreferencesPrefs = prefs(context);
        return new com.shilapi.xcertplay.MapTuning(sharedPreferencesPrefs.getInt("edge", 15), sharedPreferencesPrefs.getInt("zoom", com.shilapi.xcertplay.MapTuning.DEFAULT_ZOOM), sharedPreferencesPrefs.getInt("x", 0), sharedPreferencesPrefs.getInt("y", 0), sharedPreferencesPrefs.getInt("expand", 24)).fpOpBounded();
    }

    public final void fpStoreTuning(android.content.Context context, com.shilapi.xcertplay.MapTuning mapTuning) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapTuning, "settings");
        com.shilapi.xcertplay.MapTuning mapTuningFpOpBounded = mapTuning.fpOpBounded();
        prefs(context).edit().putInt("edge", mapTuningFpOpBounded.fpFetchFade()).putInt("zoom", mapTuningFpOpBounded.getZoom()).putInt("x", mapTuningFpOpBounded.getHorizontal()).putInt("y", mapTuningFpOpBounded.getVertical()).remove("style").remove("backdrop").putInt("expand", mapTuningFpOpBounded.fpFetchSpanExpand()).apply();
    }

    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig stream(android.content.Context c) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pair = resolutions.get(resolution(c));
        return com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.config$default(com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.INSTANCE, ((java.lang.Number) pair.component1()).intValue(), ((java.lang.Number) pair.component2()).intValue(), 100, 0, 0, com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content.MAP, null, null, com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.INSTANCE.fpFetchPercentCore(), 216, null);
    }

    /* JADX INFO: compiled from: ClusterNavigation.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J'\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/ClusterNavigation$Panel;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "display", "Landroid/view/Display;", "width", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "<init>", "(Landroid/view/Display;II)V", "getDisplay", "()Landroid/view/Display;", "getWidth", "()I", "getHeight", "id", "getId", "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getName", "()Ljava/lang/String;", "key", "getKey", "cluster", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getCluster", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Panel {
        private final android.view.Display display;
        private final int height;
        private final int id;
        private final java.lang.String key;
        private final java.lang.String name;
        private final int width;

        public static /* synthetic */ com.shilapi.xcertplay.ClusterNavigation.Panel copy$default(com.shilapi.xcertplay.ClusterNavigation.Panel panel, android.view.Display display, int i, int i2, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                display = panel.display;
            }
            if ((i3 & 2) != 0) {
                i = panel.width;
            }
            if ((i3 & 4) != 0) {
                i2 = panel.height;
            }
            return panel.copy(display, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final android.view.Display getDisplay() {
            return this.display;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final com.shilapi.xcertplay.ClusterNavigation.Panel copy(android.view.Display display, int width, int height) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display, "display");
            return new com.shilapi.xcertplay.ClusterNavigation.Panel(display, width, height);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.ClusterNavigation.Panel)) {
                return false;
            }
            com.shilapi.xcertplay.ClusterNavigation.Panel panel = (com.shilapi.xcertplay.ClusterNavigation.Panel) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.display, panel.display) && this.width == panel.width && this.height == panel.height;
        }

        public int hashCode() {
            return (((this.display.hashCode() * 31) + java.lang.Integer.hashCode(this.width)) * 31) + java.lang.Integer.hashCode(this.height);
        }

        public java.lang.String toString() {
            return "Panel(display=" + this.display + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public Panel(android.view.Display display, int i, int i2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display, "display");
            this.display = display;
            this.width = i;
            this.height = i2;
            int displayId = display.getDisplayId();
            this.id = displayId;
            java.lang.String name = display.getName();
            name = name == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : name;
            this.name = name;
            this.key = displayId + ":" + i + ":" + i2 + ":" + name;
        }

        public final android.view.Display getDisplay() {
            return this.display;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getId() {
            return this.id;
        }

        public final java.lang.String getName() {
            return this.name;
        }

        public final java.lang.String getKey() {
            return this.key;
        }

        public final boolean fpFetchDash() {
            return this.width == 2560 && this.height == 536;
        }
    }

    public final java.util.List<com.shilapi.xcertplay.ClusterNavigation.Panel> panels(android.content.Context c) {
        java.lang.Object obj;
        java.lang.Object obj2;
        com.shilapi.xcertplay.ClusterNavigation.Panel panel;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        android.hardware.display.DisplayManager displayManager = (android.hardware.display.DisplayManager) c.getSystemService(android.hardware.display.DisplayManager.class);
        if (displayManager == null) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        android.view.Display[] displays = displayManager.getDisplays();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(displays, "getDisplays(...)");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (android.view.Display display : displays) {
            java.lang.Object obj3 = null;
            if (display.isValid() && display.getDisplayId() != 0) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    try {
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        obj2 = kotlin.Result.constructor-impl(display.getMode());
                    } catch (java.lang.Throwable th) {
                        kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                        obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    }
                    if (kotlin.Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    android.view.Display.Mode mode = (android.view.Display.Mode) obj2;
                    if (mode != null && mode.getPhysicalWidth() > 0 && mode.getPhysicalHeight() > 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(display);
                        panel = new com.shilapi.xcertplay.ClusterNavigation.Panel(display, mode.getPhysicalWidth(), mode.getPhysicalHeight());
                    } else {
                        com.shilapi.xcertplay.ClusterMapPresentation.Companion companion4 = com.shilapi.xcertplay.ClusterMapPresentation.Companion;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(display);
                        android.graphics.Point pointSizeOf = companion4.sizeOf(display);
                        panel = (pointSizeOf.x <= 0 || pointSizeOf.y <= 0) ? null : new com.shilapi.xcertplay.ClusterNavigation.Panel(display, pointSizeOf.x, pointSizeOf.y);
                    }
                    obj = kotlin.Result.constructor-impl(panel);
                } catch (java.lang.Throwable th2) {
                    kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                }
                obj3 = (com.shilapi.xcertplay.ClusterNavigation.Panel) (kotlin.Result.isFailure-impl(obj) ? null : obj);
            }
            if (obj3 != null) {
                arrayList.add(obj3);
            }
        }
        return kotlin.collections.CollectionsKt.sortedWith(arrayList, new java.util.Comparator() { // from class: com.shilapi.xcertplay.ClusterNavigation$panels$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(((com.shilapi.xcertplay.ClusterNavigation.Panel) t).getId()), java.lang.Integer.valueOf(((com.shilapi.xcertplay.ClusterNavigation.Panel) t2).getId()));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.ClusterNavigation.Panel resolve$default(com.shilapi.xcertplay.ClusterNavigation clusterNavigation, android.content.Context context, java.util.List list, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            list = clusterNavigation.panels(context);
        }
        return clusterNavigation.resolve(context, list);
    }

    public final com.shilapi.xcertplay.ClusterNavigation.Panel resolve(android.content.Context c, java.util.List<com.shilapi.xcertplay.ClusterNavigation.Panel> panels) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(panels, "panels");
        java.lang.String strTarget = target(c);
        boolean z = false;
        java.lang.Object obj = null;
        if (kotlin.jvm.internal.Intrinsics.areEqual(strTarget, AUTO)) {
            java.lang.Object obj2 = null;
            for (java.lang.Object obj3 : panels) {
                if (((com.shilapi.xcertplay.ClusterNavigation.Panel) obj3).fpFetchDash()) {
                    if (z) {
                        return (com.shilapi.xcertplay.ClusterNavigation.Panel) obj;
                    }
                    obj2 = obj3;
                    z = true;
                }
            }
            if (z) {
                obj = obj2;
            }
            return (com.shilapi.xcertplay.ClusterNavigation.Panel) obj;
        }
        java.lang.Object obj4 = null;
        for (java.lang.Object obj5 : panels) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.ClusterNavigation.Panel) obj5).getKey(), strTarget)) {
                if (z) {
                    return (com.shilapi.xcertplay.ClusterNavigation.Panel) obj;
                }
                z = true;
                obj4 = obj5;
            }
        }
        if (z) {
            obj = obj4;
        }
        return (com.shilapi.xcertplay.ClusterNavigation.Panel) obj;
    }

    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> viewport(int w, int h) {
        return viewport(w, h, 0);
    }

    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> viewport(int w, int h, int widthExpand) {
        int iMin = java.lang.Math.min(w, kotlin.math.MathKt.roundToInt((((double) h) * 16.0d) / ((double) 9)));
        if (widthExpand > 0 && iMin < w) {
            iMin = java.lang.Math.min(w, iMin + kotlin.ranges.RangesKt.coerceIn(widthExpand, com.shilapi.xcertplay.MapTuning.INSTANCE.fpFetchEnduranceCore()));
        }
        return kotlin.TuplesKt.to(java.lang.Integer.valueOf(iMin), java.lang.Integer.valueOf(java.lang.Math.min(h, kotlin.math.MathKt.roundToInt((((double) w) * 9.0d) / ((double) 16)))));
    }
}
