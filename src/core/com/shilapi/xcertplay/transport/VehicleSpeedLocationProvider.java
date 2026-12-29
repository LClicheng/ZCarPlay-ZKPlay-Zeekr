package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: VehicleSpeedNmea.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B=\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010 \u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\"H\u0016J\b\u0010$\u001a\u00020\u000fH\u0016J\b\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0007H\u0016J\b\u0010)\u001a\u00020\bH\u0016J\n\u0010*\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010+\u001a\u00020\u000fH\u0016J\b\u0010,\u001a\u00020\u000fH\u0002J\u001a\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u000103H\u0002R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001d\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00065"}, d2 = {"Lcom/shilapi/xcertplay/transport/VehicleSpeedLocationProvider;", "Lcom/shilapi/xcertplay/transport/Iap2LocationProvider;", "position", "speed", "Lcom/shilapi/xcertplay/transport/VehicleSpeedSource;", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nowMillis", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/Iap2LocationProvider;Lcom/shilapi/xcertplay/transport/VehicleSpeedSource;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "speedRequested", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wheelSpeedSentAtMillis", "Ljava/lang/Long;", "windowStart", "updates", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "withFix", "withSpeed", "speedSamples", "lastKmh", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/lang/Double;", "maxKmh", "sentSpeed", "positionSentOnce", "lastPositionSentAtMillis", "lastSpeedSentAtMillis", "onRequested", "components", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "speedStarted", "start", "reportingSnapshot", "Lcom/shilapi/xcertplay/transport/LocationReportingSnapshot;", "onReportSent", "sentence", "stop", "latestNmea", "hasNewFix", "speedReadyToFlush", "newFixPollMillis", "getNewFixPollMillis", "()Ljava/lang/Long;", "record", "hasFix", "reading", "Lcom/shilapi/xcertplay/transport/VehicleSpeedReading;", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VehicleSpeedLocationProvider implements com.shilapi.xcertplay.transport.Iap2LocationProvider {
    public static final long POSITION_HEARTBEAT_MILLIS = 1500;
    public static final int SPEED_FLUSH_MIN_SAMPLES = 2;
    public static final long SPEED_IDLE_FLUSH_MILLIS = 500;
    public static final double SPEED_MOVING_FLUSH_MPS = 0.2d;
    public static final double SPEED_STEP_METERS_PER_SECOND = 0.15d;
    public static final long SUMMARY_MILLIS = 60000;
    private java.lang.Double lastKmh;
    private long lastPositionSentAtMillis;
    private long lastSpeedSentAtMillis;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private double maxKmh;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nowMillis;
    private final com.shilapi.xcertplay.transport.Iap2LocationProvider position;
    private boolean positionSentOnce;
    private java.lang.Double sentSpeed;
    private final com.shilapi.xcertplay.transport.VehicleSpeedSource speed;
    private volatile boolean speedRequested;
    private int speedSamples;
    private boolean speedStarted;
    private int updates;
    private volatile java.lang.Long wheelSpeedSentAtMillis;
    private long windowStart;
    private int withFix;
    private int withSpeed;

    /* JADX WARN: Multi-variable type inference failed */
    public VehicleSpeedLocationProvider(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider, com.shilapi.xcertplay.transport.VehicleSpeedSource vehicleSpeedSource, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2LocationProvider, "position");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(vehicleSpeedSource, "speed");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "log");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "nowMillis");
        this.position = iap2LocationProvider;
        this.speed = vehicleSpeedSource;
        this.log = function1;
        this.nowMillis = function0;
        this.windowStart = -1L;
        this.lastPositionSentAtMillis = -4611686018427387904L;
        this.lastSpeedSentAtMillis = -4611686018427387904L;
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider, java.lang.AutoCloseable
    public void close() {
        super.close();
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider
    public java.lang.String diagnostics() {
        return super.diagnostics();
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider
    public void onVehicleSpeed(double d) {
        super.onVehicleSpeed(d);
    }

    public /* synthetic */ VehicleSpeedLocationProvider(com.shilapi.xcertplay.transport.Iap2LocationProvider iap2LocationProvider, com.shilapi.xcertplay.transport.VehicleSpeedSource vehicleSpeedSource, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function0 function0, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(iap2LocationProvider, vehicleSpeedSource, (i & 4) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.VehicleSpeedLocationProvider$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.VehicleSpeedLocationProvider._init_$lambda$0((java.lang.String) obj);
            }
        } : function1, (i & 8) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.VehicleSpeedLocationProvider$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return java.lang.Long.valueOf(com.shilapi.xcertplay.transport.VehicleSpeedLocationProvider._init_$lambda$1());
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$1() {
        return java.lang.System.nanoTime() / 1000000;
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider
    public void onRequested(java.util.Set<java.lang.Integer> components) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(components, "components");
        this.speedRequested = components.contains(4);
        this.position.onRequested(components);
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider
    public boolean start() {
        boolean zStart = this.position.start();
        synchronized (this) {
            if (this.speedRequested && !this.speedStarted) {
                this.speedStarted = true;
                this.speed.start();
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        return zStart || this.speedRequested;
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider
    public com.shilapi.xcertplay.transport.LocationReportingSnapshot reportingSnapshot() {
        return com.shilapi.xcertplay.transport.LocationReportingSnapshot.copy$default(this.position.reportingSnapshot(), false, null, null, this.speedRequested, this.wheelSpeedSentAtMillis, 7, null);
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider
    public void onReportSent(java.lang.String sentence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sentence, "sentence");
        this.position.onReportSent(sentence);
        if (this.speedRequested && kotlin.text.StringsKt.contains$default(sentence, "$PASCD,", false, 2, (java.lang.Object) null)) {
            this.wheelSpeedSentAtMillis = (java.lang.Long) this.nowMillis.invoke();
        }
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider
    public void stop() {
        this.speedRequested = false;
        this.wheelSpeedSentAtMillis = null;
        this.positionSentOnce = false;
        this.lastPositionSentAtMillis = -4611686018427387904L;
        this.lastSpeedSentAtMillis = -4611686018427387904L;
        synchronized (this) {
            if (this.speedStarted) {
                this.speedStarted = false;
                this.speed.stop();
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        this.position.stop();
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider
    public java.lang.String latestNmea() {
        java.lang.Double dLatest;
        java.lang.String strLatestNmea;
        java.util.List<com.shilapi.xcertplay.transport.VehicleSpeedSample> samples;
        com.shilapi.xcertplay.transport.VehicleSpeedSample vehicleSpeedSample;
        java.util.List<com.shilapi.xcertplay.transport.VehicleSpeedSample> samples2;
        com.shilapi.xcertplay.transport.VehicleSpeedSample vehicleSpeedSample2;
        long jLongValue = ((java.lang.Number) this.nowMillis.invoke()).longValue();
        java.lang.String str = null;
        com.shilapi.xcertplay.transport.VehicleSpeedReading vehicleSpeedReadingDrain = this.speedRequested ? this.speed.drain() : null;
        if (vehicleSpeedReadingDrain != null && (samples2 = vehicleSpeedReadingDrain.getSamples()) != null && (vehicleSpeedSample2 = (com.shilapi.xcertplay.transport.VehicleSpeedSample) kotlin.collections.CollectionsKt.lastOrNull(samples2)) != null) {
            this.position.onVehicleSpeed(vehicleSpeedSample2.fpFetchMetersPerSecond());
        }
        if (vehicleSpeedReadingDrain == null || (samples = vehicleSpeedReadingDrain.getSamples()) == null || (vehicleSpeedSample = (com.shilapi.xcertplay.transport.VehicleSpeedSample) kotlin.collections.CollectionsKt.lastOrNull(samples)) == null) {
            dLatest = this.speed.latest();
            if (dLatest == null) {
                dLatest = this.sentSpeed;
            }
        } else {
            dLatest = java.lang.Double.valueOf(vehicleSpeedSample.fpFetchMetersPerSecond());
        }
        this.sentSpeed = dLatest;
        if (vehicleSpeedReadingDrain != null && !vehicleSpeedReadingDrain.getSamples().isEmpty()) {
            this.lastSpeedSentAtMillis = jLongValue;
        }
        java.lang.String strEncode = vehicleSpeedReadingDrain != null ? com.shilapi.xcertplay.transport.PascdEncoder.INSTANCE.encode(vehicleSpeedReadingDrain) : null;
        if ((this.position.getNewFixPollMillis() == null || !this.positionSentOnce || this.position.hasNewFix() || strEncode == null || jLongValue - this.lastPositionSentAtMillis >= 1500) && (strLatestNmea = this.position.latestNmea()) != null) {
            this.positionSentOnce = true;
            this.lastPositionSentAtMillis = jLongValue;
            str = strLatestNmea;
        }
        record(str != null, vehicleSpeedReadingDrain);
        if (str == null) {
            return strEncode;
        }
        if (strEncode == null) {
            strEncode = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        return str + strEncode;
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider
    public boolean hasNewFix() {
        return this.position.hasNewFix() || fpVelPrimedToDrain();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (java.lang.Math.abs(r0.doubleValue() - r3.doubleValue()) >= 0.15d) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean fpVelPrimedToDrain() {
        /*
            r7 = this;
            boolean r0 = r7.speedRequested
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.shilapi.xcertplay.transport.VehicleSpeedSource r0 = r7.speed
            java.lang.Double r0 = r0.latest()
            r2 = 1
            if (r0 == 0) goto L2a
            java.lang.Double r3 = r7.sentSpeed
            if (r3 == 0) goto L29
            double r3 = r3.doubleValue()
            double r5 = r0.doubleValue()
            double r5 = r5 - r3
            double r3 = java.lang.Math.abs(r5)
            r5 = 4594572339843380019(0x3fc3333333333333, double:0.15)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L2a
        L29:
            return r2
        L2a:
            com.shilapi.xcertplay.transport.VehicleSpeedSource r3 = r7.speed
            int r3 = r3.pendingSampleCount()
            r4 = 2
            if (r3 < r4) goto L61
            if (r0 == 0) goto L3a
        L35:
            double r3 = r0.doubleValue()
            goto L41
        L3a:
            java.lang.Double r0 = r7.sentSpeed
            if (r0 == 0) goto L3f
            goto L35
        L3f:
            r3 = 0
        L41:
            r5 = 4596373779694328218(0x3fc999999999999a, double:0.2)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 < 0) goto L4b
            goto L60
        L4b:
            kotlin.jvm.functions.Function0<java.lang.Long> r0 = r7.nowMillis
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            long r5 = r7.lastSpeedSentAtMillis
            long r3 = r3 - r5
            r5 = 500(0x1f4, double:2.47E-321)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 < 0) goto L61
        L60:
            return r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.transport.VehicleSpeedLocationProvider.fpVelPrimedToDrain():boolean");
    }

    @Override // com.shilapi.xcertplay.transport.Iap2LocationProvider
    public java.lang.Long getNewFixPollMillis() {
        return this.position.getNewFixPollMillis();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x0157  */
    /* JADX WARN: Code duplicated, block: B:48:0x0169  */
    /* JADX WARN: Code duplicated, block: B:50:0x016c  */
    /* JADX WARN: Code duplicated, block: B:51:0x016f  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0157, please report this as an issue */
    private final void record(boolean hasFix, com.shilapi.xcertplay.transport.VehicleSpeedReading reading) {
        java.lang.String str;
        long j;
        java.lang.String str2;
        java.lang.String str3;
        java.lang.String strDiagnostics;
        java.lang.String str4;
        java.lang.String str5;
        long jLongValue = ((java.lang.Number) this.nowMillis.invoke()).longValue();
        if (this.windowStart < 0) {
            this.windowStart = jLongValue;
        }
        this.updates++;
        if (hasFix) {
            this.withFix++;
        }
        java.util.List<com.shilapi.xcertplay.transport.VehicleSpeedSample> samples = reading != null ? reading.getSamples() : null;
        if (samples != null && !samples.isEmpty()) {
            this.withSpeed++;
            int i = this.speedSamples;
            kotlin.jvm.internal.Intrinsics.checkNotNull(reading);
            this.speedSamples = i + reading.getSamples().size();
            this.lastKmh = java.lang.Double.valueOf(((com.shilapi.xcertplay.transport.VehicleSpeedSample) kotlin.collections.CollectionsKt.last(reading.getSamples())).fpFetchMetersPerSecond() * 3.6d);
            double d = this.maxKmh;
            java.util.Iterator<T> it = reading.getSamples().iterator();
            if (!it.hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            double dFpFetchMetersPerSecond = ((com.shilapi.xcertplay.transport.VehicleSpeedSample) it.next()).fpFetchMetersPerSecond();
            while (it.hasNext()) {
                dFpFetchMetersPerSecond = java.lang.Math.max(dFpFetchMetersPerSecond, ((com.shilapi.xcertplay.transport.VehicleSpeedSample) it.next()).fpFetchMetersPerSecond());
            }
            this.maxKmh = java.lang.Math.max(d, dFpFetchMetersPerSecond * 3.6d);
        }
        if (jLongValue - this.windowStart < 60000) {
            return;
        }
        if (this.speedRequested && this.withSpeed == 0) {
            java.lang.String strStatus = this.speed.status();
            if (strStatus != null) {
                str = " wheelSpeedReads=[" + strStatus + "]";
            } else {
                str = null;
            }
            if (str == null) {
                str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
        } else {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.log;
        long j2 = (jLongValue - this.windowStart) / ((long) 1000);
        int i2 = this.updates;
        int i3 = this.withFix;
        int i4 = this.withSpeed;
        int i5 = this.speedSamples;
        java.lang.Double d2 = this.lastKmh;
        if (d2 != null) {
            double dDoubleValue = d2.doubleValue();
            kotlin.jvm.internal.StringCompanionObject stringCompanionObject = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
            java.util.Locale locale = java.util.Locale.US;
            java.lang.Double dValueOf = java.lang.Double.valueOf(dDoubleValue);
            str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            java.lang.Object[] objArr = {dValueOf};
            j = jLongValue;
            java.lang.String str6 = java.lang.String.format(locale, "%.1f", java.util.Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            str3 = str6 + " km/h";
            if (str3 == null) {
            }
            kotlin.jvm.internal.StringCompanionObject stringCompanionObject2 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
            java.lang.String str7 = java.lang.String.format(java.util.Locale.US, "%.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Double.valueOf(this.maxKmh)}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            boolean z = this.speedRequested;
            strDiagnostics = this.position.diagnostics();
            if (strDiagnostics != null) {
                str4 = " position=[" + strDiagnostics + "]";
            } else {
                str4 = null;
            }
            if (str4 == null) {
                str5 = str2;
            } else {
                str5 = str4;
            }
            function1.invoke("Location: last " + j2 + " s updates=" + i2 + " withPosition=" + i3 + " withWheelSpeed=" + i4 + " wheelSpeedSamples=" + i5 + " lastWheelSpeed=" + str3 + " maxWheelSpeed=" + str7 + " km/h speedRequested=" + z + str + str5);
            this.windowStart = j;
            this.updates = 0;
            this.withFix = 0;
            this.withSpeed = 0;
            this.speedSamples = 0;
            this.maxKmh = 0.0d;
        }
        j = jLongValue;
        str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        str3 = "none";
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject3 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str8 = java.lang.String.format(java.util.Locale.US, "%.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Double.valueOf(this.maxKmh)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
        boolean z2 = this.speedRequested;
        strDiagnostics = this.position.diagnostics();
        if (strDiagnostics != null) {
            str4 = " position=[" + strDiagnostics + "]";
        } else {
            str4 = null;
        }
        if (str4 == null) {
            str5 = str2;
        } else {
            str5 = str4;
        }
        function1.invoke("Location: last " + j2 + " s updates=" + i2 + " withPosition=" + i3 + " withWheelSpeed=" + i4 + " wheelSpeedSamples=" + i5 + " lastWheelSpeed=" + str3 + " maxWheelSpeed=" + str8 + " km/h speedRequested=" + z2 + str + str5);
        this.windowStart = j;
        this.updates = 0;
        this.withFix = 0;
        this.withSpeed = 0;
        this.speedSamples = 0;
        this.maxKmh = 0.0d;
    }
}
