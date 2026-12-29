package com.shilapi.xcertplay;

/* JADX INFO: compiled from: VehiclePanelData.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0001J\b\u0010\u0019\u001a\u00020\u000fH\u0002J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0006\u0010!\u001a\u00020\u0013J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/VehiclePanelRepository;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "source", "Lcom/shilapi/xcertplay/VehiclePanelSource;", "clock", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/VehiclePanelSource;Lkotlin/jvm/functions/Function0;)V", "owners", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "handle", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "leaveReading", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "leaveSpeed", "generation", "current", "Lcom/shilapi/xcertplay/VehicleSignalSnapshot;", "acquire", "context", "Landroid/content/Context;", "owner", "release", "closeSubscription", "acceptReading", "token", "reading", "Lcom/shilapi/xcertplay/ZeekrVehicleReading;", "acceptSpeed", "speed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "snapshot", "report", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VehiclePanelRepository {
    private final kotlin.jvm.functions.Function0<java.lang.Long> clock;
    private volatile com.shilapi.xcertplay.VehicleSignalSnapshot current;
    private long generation;
    private java.lang.AutoCloseable handle;
    private kotlin.jvm.functions.Function0<kotlin.Unit> leaveReading;
    private kotlin.jvm.functions.Function0<kotlin.Unit> leaveSpeed;
    private final java.util.Set<java.lang.Object> owners;
    private final com.shilapi.xcertplay.VehiclePanelSource source;

    public VehiclePanelRepository(com.shilapi.xcertplay.VehiclePanelSource vehiclePanelSource, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(vehiclePanelSource, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "clock");
        this.source = vehiclePanelSource;
        this.clock = function0;
        this.owners = new java.util.LinkedHashSet();
        this.current = new com.shilapi.xcertplay.VehicleSignalSnapshot(null, null, 3, null);
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.VehiclePanelRepository$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehiclePanelData.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.VehiclePanelRepository.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.VehiclePanelRepository.AnonymousClass1();

        AnonymousClass1() {
            super(0, android.os.SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m466invoke() {
            return java.lang.Long.valueOf(android.os.SystemClock.elapsedRealtime());
        }
    }

    public /* synthetic */ VehiclePanelRepository(com.shilapi.xcertplay.VehiclePanelSource vehiclePanelSource, com.shilapi.xcertplay.VehiclePanelRepository.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(vehiclePanelSource, (i & 2) != 0 ? com.shilapi.xcertplay.VehiclePanelRepository.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final synchronized void acquire(android.content.Context context, java.lang.Object owner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.owners.add(owner) && this.owners.size() == 1) {
            final long j = this.generation + 1;
            this.generation = j;
            this.current = new com.shilapi.xcertplay.VehicleSignalSnapshot(null, "connecting", 1, null);
            try {
                this.leaveReading = this.source.observe(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.VehiclePanelRepository$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.VehiclePanelRepository.acquire$lambda$0(this.f$0, j, (com.shilapi.xcertplay.ZeekrVehicleReading) obj);
                    }
                });
                this.leaveSpeed = this.source.observeSpeed(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.VehiclePanelRepository$$ExternalSyntheticLambda1
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.VehiclePanelRepository.acquire$lambda$1(this.f$0, j, ((java.lang.Float) obj).floatValue());
                    }
                });
                com.shilapi.xcertplay.VehiclePanelSource vehiclePanelSource = this.source;
                android.content.Context applicationContext = context.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                this.handle = vehiclePanelSource.acquire(applicationContext);
            } catch (java.lang.Throwable unused) {
                this.generation++;
                fpShutSubscription();
                this.owners.clear();
                this.current = com.shilapi.xcertplay.VehicleSignalSnapshot.copy$default(this.current, null, "unavailable", 1, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit acquire$lambda$0(com.shilapi.xcertplay.VehiclePanelRepository vehiclePanelRepository, long j, com.shilapi.xcertplay.ZeekrVehicleReading zeekrVehicleReading) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(zeekrVehicleReading, "reading");
        vehiclePanelRepository.fpOpAcceptReading(j, zeekrVehicleReading);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit acquire$lambda$1(com.shilapi.xcertplay.VehiclePanelRepository vehiclePanelRepository, long j, float f) {
        vehiclePanelRepository.fpAcceptVel(j, f);
        return kotlin.Unit.INSTANCE;
    }

    public final synchronized void release(java.lang.Object owner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.owners.remove(owner) && this.owners.isEmpty()) {
            this.generation++;
            fpShutSubscription();
            this.current = com.shilapi.xcertplay.VehicleSignalSnapshot.copy$default(this.current, null, "off", 1, null);
        }
    }

    private final void fpShutSubscription() {
        kotlin.Unit unit;
        kotlin.Unit unit2;
        kotlin.Unit unit3;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.VehiclePanelRepository vehiclePanelRepository = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.leaveReading;
            if (function0 != null) {
                function0.invoke();
                unit3 = kotlin.Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            kotlin.Result.constructor-impl(unit3);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        this.leaveReading = null;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.VehiclePanelRepository vehiclePanelRepository2 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> function1 = this.leaveSpeed;
            if (function1 != null) {
                function1.invoke();
                unit2 = kotlin.Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            kotlin.Result.constructor-impl(unit2);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        this.leaveSpeed = null;
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.VehiclePanelRepository vehiclePanelRepository3 = this;
            java.lang.AutoCloseable autoCloseable = this.handle;
            if (autoCloseable != null) {
                autoCloseable.close();
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        this.handle = null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ec  */
    private final synchronized void fpOpAcceptReading(long j, com.shilapi.xcertplay.ZeekrVehicleReading zeekrVehicleReading) {
        if (j == this.generation && !this.owners.isEmpty()) {
            java.util.Map mapMapOf = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to(com.shilapi.xcertplay.VehicleSignal.BATTERY, zeekrVehicleReading.getBatteryPercent()), kotlin.TuplesKt.to(com.shilapi.xcertplay.VehicleSignal.RANGE, zeekrVehicleReading.getRangeKm()), kotlin.TuplesKt.to(com.shilapi.xcertplay.VehicleSignal.ODOMETER, zeekrVehicleReading.getOdometerKm()), kotlin.TuplesKt.to(com.shilapi.xcertplay.VehicleSignal.OUTSIDE_TEMP, zeekrVehicleReading.getOutsideCelsius()), kotlin.TuplesKt.to(com.shilapi.xcertplay.VehicleSignal.INSIDE_TEMP, zeekrVehicleReading.getInsideCelsius()), kotlin.TuplesKt.to(com.shilapi.xcertplay.VehicleSignal.FRONT_LEFT, kotlin.collections.CollectionsKt.getOrNull(zeekrVehicleReading.getTirePressureKpa(), 0)), kotlin.TuplesKt.to(com.shilapi.xcertplay.VehicleSignal.FRONT_RIGHT, kotlin.collections.CollectionsKt.getOrNull(zeekrVehicleReading.getTirePressureKpa(), 1)), kotlin.TuplesKt.to(com.shilapi.xcertplay.VehicleSignal.REAR_LEFT, kotlin.collections.CollectionsKt.getOrNull(zeekrVehicleReading.getTirePressureKpa(), 2)), kotlin.TuplesKt.to(com.shilapi.xcertplay.VehicleSignal.REAR_RIGHT, kotlin.collections.CollectionsKt.getOrNull(zeekrVehicleReading.getTirePressureKpa(), 3))});
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.util.Map.Entry entry : mapMapOf.entrySet()) {
                com.shilapi.xcertplay.VehicleSignal vehicleSignal = (com.shilapi.xcertplay.VehicleSignal) entry.getKey();
                java.lang.Float f = (java.lang.Float) entry.getValue();
                kotlin.Pair pair = null;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    if (java.lang.Math.abs(fFloatValue) <= Float.MAX_VALUE) {
                        float minimum = vehicleSignal.getMinimum();
                        if (fFloatValue > vehicleSignal.getMaximum() || minimum > fFloatValue) {
                            f = null;
                        }
                    } else {
                        f = null;
                    }
                    if (f != null) {
                        pair = kotlin.TuplesKt.to(vehicleSignal, new com.shilapi.xcertplay.VehicleSignalReading(f.floatValue(), zeekrVehicleReading.getElapsedMillis()));
                    }
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            java.util.Map map = kotlin.collections.MapsKt.toMap(arrayList);
            com.shilapi.xcertplay.VehicleSignalSnapshot vehicleSignalSnapshot = this.current;
            java.util.Map<com.shilapi.xcertplay.VehicleSignal, com.shilapi.xcertplay.VehicleSignalReading> mapFpFetchReadings = this.current.fpFetchReadings();
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            for (java.util.Map.Entry<com.shilapi.xcertplay.VehicleSignal, com.shilapi.xcertplay.VehicleSignalReading> entry2 : mapFpFetchReadings.entrySet()) {
                if (entry2.getKey() == com.shilapi.xcertplay.VehicleSignal.SPEED) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            this.current = vehicleSignalSnapshot.copy(kotlin.collections.MapsKt.plus(linkedHashMap, map), map.isEmpty() ? "connecting" : "connected");
        }
    }

    private final synchronized void fpAcceptVel(long j, float f) {
        if (j != this.generation || this.owners.isEmpty() || java.lang.Math.abs(f) > Float.MAX_VALUE || 0.0f > f || f > 90.0f) {
            return;
        }
        this.current = this.current.copy(kotlin.collections.MapsKt.plus(this.current.fpFetchReadings(), kotlin.TuplesKt.to(com.shilapi.xcertplay.VehicleSignal.SPEED, new com.shilapi.xcertplay.VehicleSignalReading(f, ((java.lang.Number) this.clock.invoke()).longValue()))), "connected");
    }

    /* JADX INFO: renamed from: snapshot, reason: from getter */
    public final com.shilapi.xcertplay.VehicleSignalSnapshot getCurrent() {
        return this.current;
    }

    public final synchronized java.util.List<java.lang.String> report() {
        java.util.List listListOf;
        java.util.ArrayList arrayList;
        long jLongValue = ((java.lang.Number) this.clock.invoke()).longValue();
        listListOf = kotlin.collections.CollectionsKt.listOf("Vehicle panel: state=" + this.current.getStatus() + " owners=" + this.owners.size() + " shared=" + this.source.status());
        java.lang.Iterable<com.shilapi.xcertplay.VehicleSignal> entries = com.shilapi.xcertplay.VehicleSignal.getEntries();
        arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (com.shilapi.xcertplay.VehicleSignal vehicleSignal : entries) {
            com.shilapi.xcertplay.VehicleSignalReading vehicleSignalReading = this.current.fpFetchReadings().get(vehicleSignal);
            java.lang.String strName = vehicleSignal.name();
            java.lang.Object objValue = this.current.value(vehicleSignal, jLongValue);
            if (objValue == null) {
                objValue = "unavailable";
            }
            arrayList.add("Vehicle panel " + strName + ": value=" + objValue + " ageMs=" + (vehicleSignalReading != null ? jLongValue - vehicleSignalReading.getElapsedMillis() : -1L));
        }
        return kotlin.collections.CollectionsKt.plus(listListOf, arrayList);
    }
}
