package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: MediaFormatProbe.kt */
@kotlin.Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010#\u001a\u00020$2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010&J\u0018\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010\u0001JG\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010\u001a2\b\u00103\u001a\u0004\u0018\u00010.H\u0000¢\u0006\u0004\b4\u00105J\u000e\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u0006J\u0019\u00108\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010;R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n0\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0019j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u001ej\b\u0012\u0004\u0012\u00020\u0006`\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/shilapi/xcertplay/airplay/MediaFormatProbeReport;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "probe", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbe;", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "now", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/MediaFormatProbe;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getProbe", "()Lcom/shilapi/xcertplay/airplay/MediaFormatProbe;", "setups", "authenticated", "recognized", "unknown", "rejected", "fallbacks", "nativePackets", "pcmPackets", "pcmSetups", "setupChoices", "Ljava/util/LinkedHashMap;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/collections/LinkedHashMap;", "setupRefusals", "nativeFormats", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "lastLog", "finished", "Ljava/util/concurrent/atomic/AtomicBoolean;", "setup", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream;", "stream", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fallback", "type", "audioType", "observe", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream$Decoded;", "index", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "known", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "transport", "declaredSamples", "cookie", "observe$shared", "(I[BLcom/shilapi/xcertplay/airplay/AudioFormat;Ljava/lang/String;Ljava/lang/Integer;[B)Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream$Decoded;", "finish", "reason", "integerBoolean", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaFormatProbeReport {
    private long authenticated;
    private long fallbacks;
    private final java.util.concurrent.atomic.AtomicBoolean finished;
    private long lastLog;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private final java.util.LinkedHashSet<java.lang.String> nativeFormats;
    private long nativePackets;
    private final kotlin.jvm.functions.Function0<java.lang.Long> now;
    private long pcmPackets;
    private long pcmSetups;
    private final com.shilapi.xcertplay.airplay.MediaFormatProbe probe;
    private long recognized;
    private long rejected;
    private final java.util.LinkedHashMap<java.lang.Integer, java.lang.Long> setupChoices;
    private final java.util.LinkedHashMap<java.lang.String, java.lang.Long> setupRefusals;
    private long setups;
    private long unknown;

    /* JADX WARN: Multi-variable type inference failed */
    public MediaFormatProbeReport(com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function0<java.lang.Long> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediaFormatProbe, "probe");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "log");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "now");
        this.probe = mediaFormatProbe;
        this.log = function1;
        this.now = function0;
        this.setupChoices = new java.util.LinkedHashMap<>();
        this.setupRefusals = new java.util.LinkedHashMap<>();
        this.nativeFormats = new java.util.LinkedHashSet<>();
        this.lastLog = Long.MIN_VALUE;
        this.finished = new java.util.concurrent.atomic.AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: fpFetchProbe, reason: from getter */
    public final com.shilapi.xcertplay.airplay.MediaFormatProbe getProbe() {
        return this.probe;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.airplay.MediaFormatProbeReport$1, reason: invalid class name */
    /* JADX INFO: compiled from: MediaFormatProbe.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.airplay.MediaFormatProbeReport.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.airplay.MediaFormatProbeReport.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m489invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public /* synthetic */ MediaFormatProbeReport(com.shilapi.xcertplay.airplay.MediaFormatProbe mediaFormatProbe, kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.airplay.MediaFormatProbeReport.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(mediaFormatProbe, function1, (i & 4) != 0 ? com.shilapi.xcertplay.airplay.MediaFormatProbeReport.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:156:0x0312 A[Catch: all -> 0x0482, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0317 A[Catch: all -> 0x0482, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0366 A[Catch: all -> 0x0482, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0369 A[Catch: all -> 0x0482, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0373 A[Catch: all -> 0x0482, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0376 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x0378 A[Catch: all -> 0x0482, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0384  */
    /* JADX WARN: Code duplicated, block: B:178:0x0388 A[Catch: all -> 0x0482, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0391  */
    /* JADX WARN: Code duplicated, block: B:182:0x039b A[Catch: all -> 0x0482, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x03da A[Catch: all -> 0x0482, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x042f A[Catch: all -> 0x0482, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0439 A[Catch: all -> 0x0482, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x043f  */
    /* JADX WARN: Code duplicated, block: B:195:0x044c A[Catch: all -> 0x0482, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0040, B:9:0x004f, B:10:0x0059, B:11:0x005a, B:13:0x006b, B:15:0x007f, B:17:0x0087, B:20:0x0099, B:21:0x00a3, B:22:0x00a4, B:24:0x00b4, B:28:0x00bd, B:32:0x00cc, B:33:0x00d3, B:35:0x00db, B:37:0x00e5, B:39:0x00ef, B:40:0x00fb, B:44:0x010a, B:46:0x0112, B:49:0x011c, B:51:0x012d, B:53:0x0140, B:55:0x014a, B:57:0x0165, B:59:0x016b, B:61:0x0175, B:62:0x018e, B:64:0x0194, B:65:0x01a7, B:67:0x01af, B:71:0x01bc, B:74:0x01c3, B:75:0x01cd, B:76:0x01ce, B:78:0x01d7, B:81:0x01eb, B:82:0x01f5, B:83:0x01f6, B:92:0x0210, B:94:0x0218, B:97:0x0223, B:98:0x022d, B:99:0x022e, B:102:0x023a, B:104:0x0248, B:107:0x0254, B:109:0x025e, B:111:0x0266, B:114:0x0271, B:115:0x027b, B:116:0x027c, B:117:0x0286, B:118:0x0287, B:119:0x0291, B:120:0x0292, B:121:0x029c, B:122:0x029d, B:124:0x02a5, B:129:0x02b1, B:131:0x02b9, B:134:0x02c1, B:145:0x02e6, B:148:0x02f2, B:150:0x02fa, B:153:0x0305, B:154:0x030f, B:156:0x0312, B:164:0x035c, B:166:0x0366, B:172:0x037a, B:174:0x037e, B:178:0x0388, B:180:0x0393, B:182:0x039b, B:183:0x039f, B:185:0x03da, B:187:0x042f, B:188:0x0434, B:190:0x0439, B:192:0x0441, B:167:0x0369, B:169:0x0373, B:171:0x0378, B:195:0x044c, B:196:0x0451, B:157:0x0317, B:159:0x033d, B:162:0x034f, B:163:0x035b, B:137:0x02c9, B:140:0x02d1, B:141:0x02d9, B:142:0x02da, B:143:0x02e4, B:86:0x0200, B:88:0x0204, B:89:0x0207, B:91:0x020d, B:197:0x0452, B:198:0x045c, B:199:0x045d, B:200:0x0476, B:201:0x0477, B:202:0x0481), top: B:206:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x033d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:185:0x03da, please report this as an issue */
    public final synchronized com.shilapi.xcertplay.airplay.MediaFormatProbeStream setup(java.util.Map<java.lang.String, ? extends java.lang.Object> stream) {
        com.shilapi.xcertplay.airplay.AudioFormat format;
        int iLongValue;
        java.lang.Boolean boolFpOpIntegerBoolean;
        com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layoutFpDecodeSetup;
        com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport;
        java.lang.Object codec;
        java.lang.Object objValueOf;
        com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport2;
        int iLongValue2;
        java.lang.Long l;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        this.setups++;
        this.log.invoke("Media probe SETUP: candidate=" + this.probe.getIndex() + " " + com.shilapi.xcertplay.airplay.BufferedAudioSetup.INSTANCE.diagnostic(stream));
        if (stream.get("audioType") != null && !kotlin.jvm.internal.Intrinsics.areEqual(stream.get("audioType"), "media")) {
            setup$reject(this, "non-media");
            throw new kotlin.KotlinNothingValueException();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(stream.get("isMedia"), false) || kotlin.jvm.internal.Intrinsics.areEqual(fpOpIntegerBoolean(stream.get("isMedia")), false)) {
            setup$reject(this, "non-media");
            throw new kotlin.KotlinNothingValueException();
        }
        java.lang.Long l2 = setup$integer(stream, "type");
        if (l2 != null && l2.longValue() != this.probe.getStreamType()) {
            setup$reject(this, "different-stream-type");
            throw new kotlin.KotlinNothingValueException();
        }
        java.lang.Long lValueOf = setup$integer(stream, "audioFormatIndex");
        java.lang.Long l3 = setup$integer(stream, "audioFormat");
        long jLongValue = l3 != null ? l3.longValue() : 0L;
        format = null;
        if (lValueOf == null) {
            if (this.probe.getRealtime$shared() && jLongValue == com.shilapi.xcertplay.airplay.BufferedPcmFormats.BITS) {
                lValueOf = 15L;
            } else if (this.probe.getCompatibleProfile$shared() || this.probe.getMask$shared() == 0 || jLongValue != this.probe.getMask$shared()) {
                lValueOf = (this.probe.getCompatibleProfile$shared() && jLongValue == 8388608) ? 23L : null;
            } else {
                lValueOf = java.lang.Long.valueOf(this.probe.getIndex());
            }
        }
        if (this.probe.getPcmProfile$shared() && lValueOf != null && new kotlin.ranges.LongRange(0L, 127L).contains(lValueOf.longValue()) && (this.setupChoices.containsKey(java.lang.Integer.valueOf((int) lValueOf.longValue())) || this.setupChoices.size() < 8)) {
            int iLongValue3 = (int) lValueOf.longValue();
            java.util.LinkedHashMap<java.lang.Integer, java.lang.Long> linkedHashMap = this.setupChoices;
            java.lang.Integer numValueOf = java.lang.Integer.valueOf(iLongValue3);
            java.lang.Long l4 = this.setupChoices.get(java.lang.Integer.valueOf(iLongValue3));
            linkedHashMap.put(numValueOf, java.lang.Long.valueOf((l4 != null ? l4.longValue() : 0L) + 1));
        }
        if (lValueOf != null) {
            java.util.List<java.lang.Integer> offeredIndices$shared = this.probe.getOfferedIndices$shared();
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(offeredIndices$shared, 10));
            java.util.Iterator<T> it = offeredIndices$shared.iterator();
            while (it.hasNext()) {
                arrayList.add(java.lang.Long.valueOf(((java.lang.Number) it.next()).intValue()));
            }
            if (arrayList.contains(lValueOf)) {
                iLongValue = (int) lValueOf.longValue();
                if (jLongValue != 0 && (iLongValue >= 63 || jLongValue != (1 << iLongValue))) {
                    setup$reject(this, "index-mask-mismatch");
                    throw new kotlin.KotlinNothingValueException();
                }
                java.lang.Long l5 = setup$integer(stream, "spf");
                if (l5 != null) {
                    if (!kotlin.ranges.RangesKt.intRangeContains(new kotlin.ranges.IntRange(1, com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES), l5.longValue())) {
                        setup$reject(this, "invalid-spf");
                        throw new kotlin.KotlinNothingValueException();
                    }
                }
                java.lang.Object obj = stream.get("packetFormatAPAP");
                if (obj == null) {
                    boolFpOpIntegerBoolean = null;
                } else if (obj instanceof java.lang.Boolean) {
                    boolFpOpIntegerBoolean = (java.lang.Boolean) obj;
                } else {
                    boolFpOpIntegerBoolean = fpOpIntegerBoolean(obj);
                    if (boolFpOpIntegerBoolean == null) {
                        setup$reject(this, "invalid-framing-flag");
                        throw new kotlin.KotlinNothingValueException();
                    }
                    boolFpOpIntegerBoolean.booleanValue();
                }
                if (this.probe.getRealtime$shared() && kotlin.jvm.internal.Intrinsics.areEqual(boolFpOpIntegerBoolean, true)) {
                    setup$reject(this, "APAP-not-supported-on-UDP");
                    throw new kotlin.KotlinNothingValueException();
                }
                if (this.probe.getNativeProfile$shared() && iLongValue != 23) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(stream.get("audioType"), "media")) {
                        setup$reject(this, "native-missing-media-type");
                        throw new kotlin.KotlinNothingValueException();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(boolFpOpIntegerBoolean, true)) {
                        setup$reject(this, "native-requires-APAP");
                        throw new kotlin.KotlinNothingValueException();
                    }
                    if (l5 == null || l5.longValue() != 1024) {
                        setup$reject(this, "native-spf-mismatch");
                        throw new kotlin.KotlinNothingValueException();
                    }
                    java.lang.Long l6 = setup$integer(stream, "ct");
                    if (l6 != null && l6.longValue() != 0) {
                        setup$reject(this, "native-ct-mismatch");
                        throw new kotlin.KotlinNothingValueException();
                    }
                }
                com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layoutFromIndex = com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.INSTANCE.fromIndex(iLongValue);
                if (layoutFromIndex == null) {
                    layoutFpDecodeSetup = null;
                    if (this.probe.getRealtime$shared() && iLongValue == 15 && (l = setup$integer(stream, "ct")) != null && l.longValue() != 1) {
                        setup$reject(this, "PCM-ct-mismatch");
                        throw new kotlin.KotlinNothingValueException();
                    }
                    if (layoutFpDecodeSetup != null) {
                        format = layoutFpDecodeSetup.format();
                    } else if (kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{15, 23, 39, 40}).contains(java.lang.Integer.valueOf(iLongValue))) {
                        try {
                            format = com.shilapi.xcertplay.airplay.BufferedAudioSetup.INSTANCE.parse(stream, this.probe.getOfferedIndices$shared()).getFormat();
                        } catch (com.shilapi.xcertplay.airplay.BufferedAudioSetup.Rejected e) {
                            setup$reject(this, e.getReason());
                            throw new kotlin.KotlinNothingValueException();
                        }
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(boolFpOpIntegerBoolean, true)) {
                        transport = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.ENHANCED_APAP;
                    } else if (kotlin.jvm.internal.Intrinsics.areEqual(boolFpOpIntegerBoolean, false)) {
                        transport = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.LEGACY_RTP;
                    } else {
                        if (boolFpOpIntegerBoolean == null) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        }
                        transport = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.DETECT;
                    }
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.log;
                    if (format != null || (codec = format.getCodec()) == null) {
                        codec = "UNVERIFIED";
                    }
                    if (format != null) {
                        objValueOf = java.lang.Integer.valueOf(format.getChannels());
                    } else {
                        objValueOf = "unknown";
                    }
                    java.lang.Integer numChannels = com.shilapi.xcertplay.airplay.CarPlayNativeProfile.INSTANCE.channels(iLongValue);
                    function1.invoke("Media probe selection: accepted index=" + iLongValue + " transport=" + transport + " codec=" + codec + " channels=" + objValueOf + " expectedNativeChannels=" + (numChannels != null ? numChannels.intValue() : 0) + "; payload authentication required");
                    if (layoutFpDecodeSetup != null) {
                        this.log.invoke("LPCM probe SETUP: index=" + iLongValue + " layout=" + layoutFpDecodeSetup.getLabel() + " rate=48000 channels=" + layoutFpDecodeSetup.getChannels() + " ct=1 wire=S16BE appleLayoutTag=" + layoutFpDecodeSetup.fpFetchAppleTag() + " androidMask=" + layoutFpDecodeSetup.getMask() + " transport=" + transport + "; awaiting-authenticated-PCM");
                    }
                    if (layoutFpDecodeSetup != null) {
                        this.pcmSetups++;
                    }
                    transport2 = transport;
                    if (l5 != null) {
                        iLongValue2 = (int) l5.longValue();
                    } else {
                        iLongValue2 = 1024;
                    }
                } else {
                    if (!this.probe.getPcmProfile$shared()) {
                        layoutFromIndex = null;
                    }
                    if (layoutFromIndex != null) {
                        java.lang.Long l7 = setup$integer(stream, "ct");
                        if (l7 == null || l7.longValue() != 1) {
                            setup$reject(this, "PCM-ct-mismatch");
                            throw new kotlin.KotlinNothingValueException();
                        }
                        try {
                            layoutFpDecodeSetup = com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.INSTANCE.fpDecodeSetup(stream, iLongValue);
                        } catch (java.io.IOException e2) {
                            java.lang.String message = e2.getMessage();
                            if (message == null) {
                                message = "invalid-LPCM-setup";
                            }
                            setup$reject(this, message);
                            throw new kotlin.KotlinNothingValueException();
                        }
                    } else {
                        layoutFpDecodeSetup = null;
                    }
                    if (this.probe.getRealtime$shared()) {
                        setup$reject(this, "PCM-ct-mismatch");
                        throw new kotlin.KotlinNothingValueException();
                    }
                    if (layoutFpDecodeSetup != null) {
                        format = layoutFpDecodeSetup.format();
                    } else if (kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{15, 23, 39, 40}).contains(java.lang.Integer.valueOf(iLongValue))) {
                        format = com.shilapi.xcertplay.airplay.BufferedAudioSetup.INSTANCE.parse(stream, this.probe.getOfferedIndices$shared()).getFormat();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(boolFpOpIntegerBoolean, true)) {
                        transport = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.ENHANCED_APAP;
                    } else if (kotlin.jvm.internal.Intrinsics.areEqual(boolFpOpIntegerBoolean, false)) {
                        transport = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.LEGACY_RTP;
                    } else {
                        if (boolFpOpIntegerBoolean == null) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        }
                        transport = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.DETECT;
                    }
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function2 = this.log;
                    if (format != null) {
                        codec = "UNVERIFIED";
                    } else {
                        codec = "UNVERIFIED";
                    }
                    if (format != null) {
                        objValueOf = java.lang.Integer.valueOf(format.getChannels());
                    } else {
                        objValueOf = "unknown";
                    }
                    java.lang.Integer numChannels2 = com.shilapi.xcertplay.airplay.CarPlayNativeProfile.INSTANCE.channels(iLongValue);
                    if (numChannels2 != null) {
                    }
                    function2.invoke("Media probe selection: accepted index=" + iLongValue + " transport=" + transport + " codec=" + codec + " channels=" + objValueOf + " expectedNativeChannels=" + (numChannels2 != null ? numChannels2.intValue() : 0) + "; payload authentication required");
                    if (layoutFpDecodeSetup != null) {
                        this.log.invoke("LPCM probe SETUP: index=" + iLongValue + " layout=" + layoutFpDecodeSetup.getLabel() + " rate=48000 channels=" + layoutFpDecodeSetup.getChannels() + " ct=1 wire=S16BE appleLayoutTag=" + layoutFpDecodeSetup.fpFetchAppleTag() + " androidMask=" + layoutFpDecodeSetup.getMask() + " transport=" + transport + "; awaiting-authenticated-PCM");
                    }
                    if (layoutFpDecodeSetup != null) {
                        this.pcmSetups++;
                    }
                    transport2 = transport;
                    if (l5 != null) {
                        iLongValue2 = (int) l5.longValue();
                    } else {
                        iLongValue2 = 1024;
                    }
                }
                throw th;
            }
        }
        setup$reject(this, "different-or-missing-index:" + lValueOf);
        throw new kotlin.KotlinNothingValueException();
        return new com.shilapi.xcertplay.airplay.MediaFormatProbeStream(this, format, transport2, iLongValue2, iLongValue);
    }

    private static final java.lang.Long setup$integer(java.util.Map<java.lang.String, ? extends java.lang.Object> map, java.lang.String str) throws java.io.IOException {
        java.lang.Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        if ((obj instanceof java.lang.Byte) || (obj instanceof java.lang.Short) || (obj instanceof java.lang.Integer) || (obj instanceof java.lang.Long)) {
            return java.lang.Long.valueOf(((java.lang.Number) obj).longValue());
        }
        throw new java.io.IOException("Invalid probe " + str);
    }

    private static final java.lang.Void setup$reject(com.shilapi.xcertplay.airplay.MediaFormatProbeReport mediaFormatProbeReport, java.lang.String str) throws java.io.IOException {
        mediaFormatProbeReport.rejected++;
        if (mediaFormatProbeReport.probe.getPcmProfile$shared() && (mediaFormatProbeReport.setupRefusals.containsKey(str) || mediaFormatProbeReport.setupRefusals.size() < 8)) {
            java.util.LinkedHashMap<java.lang.String, java.lang.Long> linkedHashMap = mediaFormatProbeReport.setupRefusals;
            java.util.LinkedHashMap<java.lang.String, java.lang.Long> linkedHashMap2 = linkedHashMap;
            java.lang.Long l = linkedHashMap.get(str);
            linkedHashMap2.put(str, java.lang.Long.valueOf((l != null ? l.longValue() : 0L) + 1));
        }
        mediaFormatProbeReport.log.invoke("Media probe selection: rejected=" + str + " candidate=" + mediaFormatProbeReport.probe.getIndex() + "; not codec evidence");
        throw new java.io.IOException(str);
    }

    public final synchronized void fallback(int type, java.lang.Object audioType) {
        if (this.probe.getRealtime$shared() && type == this.probe.getStreamType() && kotlin.jvm.internal.Intrinsics.areEqual(audioType, "media")) {
            return;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(audioType, "media")) {
            long j = this.fallbacks + 1;
            this.fallbacks = j;
            if (j <= 4) {
                this.log.invoke("Media probe fallback: streamType=" + type + " candidate=" + this.probe.getIndex() + "; candidate-not-selected-on-this-stream");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x022c A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0234 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0236 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x023b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0285 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0288 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02b6 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02bd A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x02e1 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02eb A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:141:0x030b A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0317  */
    /* JADX WARN: Code duplicated, block: B:148:0x031f A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x032e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0336 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x033f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0347  */
    /* JADX WARN: Code duplicated, block: B:159:0x034a  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b6 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x03c2 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x03ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x03d0 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:173:0x03da A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x03e7 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ef A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:183:0x03f7 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:186:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:187:0x0401  */
    /* JADX WARN: Code duplicated, block: B:189:0x0405  */
    /* JADX WARN: Code duplicated, block: B:36:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x013c A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0141  */
    /* JADX WARN: Code duplicated, block: B:45:0x0157  */
    /* JADX WARN: Code duplicated, block: B:47:0x015a A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x015f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0168  */
    /* JADX WARN: Code duplicated, block: B:52:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x016e A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0175 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x018e A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0196 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x019e A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x01a9 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01d6 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01dc A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01e4 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:98:0x0220 A[Catch: all -> 0x0462, TryCatch #0 {, blocks: (B:4:0x0017, B:9:0x002c, B:11:0x0043, B:13:0x004e, B:14:0x007c, B:15:0x008d, B:17:0x0090, B:20:0x009a, B:22:0x00a0, B:24:0x00ab, B:26:0x00db, B:27:0x00e1, B:29:0x00e9, B:31:0x00f1, B:34:0x0132, B:37:0x013c, B:39:0x0142, B:41:0x0146, B:44:0x0150, B:47:0x015a, B:49:0x0160, B:84:0x01d6, B:96:0x0200, B:98:0x0220, B:100:0x0226, B:125:0x02b6, B:129:0x02c7, B:130:0x02cd, B:132:0x02e1, B:134:0x02eb, B:139:0x02fd, B:141:0x030b, B:143:0x0311, B:148:0x031f, B:150:0x0325, B:154:0x0336, B:160:0x034c, B:162:0x03b6, B:164:0x03c2, B:166:0x03c8, B:173:0x03da, B:175:0x03e0, B:180:0x03ef, B:183:0x03f7, B:190:0x0406, B:177:0x03e7, B:169:0x03d0, B:191:0x045c, B:126:0x02bd, B:85:0x01dc, B:87:0x01e4, B:90:0x01f0, B:93:0x01f7, B:94:0x01fe, B:102:0x022c, B:105:0x0236, B:107:0x023c, B:110:0x0245, B:112:0x024d, B:114:0x0255, B:116:0x025e, B:118:0x0266, B:120:0x0285, B:122:0x028a, B:121:0x0288, B:53:0x016e, B:55:0x0175, B:60:0x0183, B:62:0x0189, B:65:0x018e, B:67:0x0196, B:69:0x019e, B:73:0x01a9, B:75:0x01af, B:79:0x01bd), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0225  */
    public final synchronized com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded observe$shared(int index, byte[] bytes, com.shilapi.xcertplay.airplay.AudioFormat known, java.lang.String transport, java.lang.Integer declaredSamples, byte[] cookie) {
        long j;
        com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layoutFromIndex;
        java.lang.String codec;
        java.lang.String codec2;
        com.shilapi.xcertplay.airplay.AudioFormat audioFormat;
        com.shilapi.xcertplay.airplay.AudioFormat audioFormat2;
        com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded decoded;
        java.lang.String codec3;
        com.shilapi.xcertplay.media.DolbyBitstream.Header headerInspect;
        com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKind;
        com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded decoded2;
        long j2;
        com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layout;
        com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format format;
        com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded decoded3;
        com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layout2;
        java.lang.Object codec4;
        com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format format2;
        java.lang.Object objValueOf;
        java.lang.Object objValueOf2;
        java.lang.String str;
        java.lang.Object codec5;
        int channels;
        int samples;
        int length;
        java.lang.String str2;
        com.shilapi.xcertplay.airplay.AudioFormat format3;
        com.shilapi.xcertplay.airplay.AudioFormat format4;
        com.shilapi.xcertplay.airplay.AudioFormat format5;
        com.shilapi.xcertplay.airplay.AudioFormat format6;
        long j3;
        int iSamples;
        byte[] bArrFpReorderNet;
        com.shilapi.xcertplay.airplay.AudioCodecKind codec6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transport, "transport");
        if (this.finished.get()) {
            return null;
        }
        this.authenticated++;
        if (!this.probe.getOfferedIndices$shared().contains(java.lang.Integer.valueOf(index))) {
            long j4 = this.rejected + 1;
            this.rejected = j4;
            if (j4 <= 4) {
                this.log.invoke("Media probe payload: authenticated=" + this.authenticated + " unadvertisedIndex=" + index + " candidate=" + this.probe.getIndex() + "; dropped");
            }
            throw new java.io.IOException("Probe received unadvertised index " + index);
        }
        com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format format7 = cookie != null ? com.shilapi.xcertplay.airplay.BufferedCookieMetadata.INSTANCE.parse(cookie) : null;
        if (kotlin.jvm.internal.Intrinsics.areEqual(format7 != null ? format7.getCodec() : null, "APAC")) {
            j = 1;
            java.lang.String str3 = format7.getCodec() + "/" + format7.getSampleRate() + "/" + format7.getChannels();
            if (format7.getChannels() > 2) {
                this.nativePackets++;
            }
            if (this.nativeFormats.size() < 8 && this.nativeFormats.add(str3)) {
                this.log.invoke("Media probe native-input: codec=" + format7.getCodec() + " inputChannels=" + format7.getChannels() + " rate=" + format7.getSampleRate() + " source=authenticated-cookie indexHint=" + index + "; received-native-format-not-decoded-output");
            }
            if (this.probe.getPcmProfile$shared()) {
                if (known != null) {
                    codec6 = known.getCodec();
                } else {
                    codec6 = null;
                }
                if (codec6 != com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM && index == this.probe.getIndex() && cookie == null) {
                    layoutFromIndex = com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.INSTANCE.fromIndex(index);
                } else {
                    layoutFromIndex = null;
                }
            } else {
                layoutFromIndex = null;
            }
            if (format7 != null) {
                codec = format7.getCodec();
            } else {
                codec = null;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(codec, "APAC")) {
                audioFormat2 = null;
            } else {
                if (layoutFromIndex != null) {
                    audioFormat = layoutFromIndex.format();
                } else if (!this.probe.getRealtime$shared() && index == 15) {
                    if ((known != null ? known.getCodec() : null) != com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM) {
                        if (this.probe.getCompatibleProfile$shared()) {
                            if (this.probe.getPcmProfile$shared()) {
                                if (format7 != null) {
                                    codec2 = format7.getCodec();
                                } else {
                                    codec2 = null;
                                }
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(codec2, "AAC-LC")) {
                                }
                                com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromIndex = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromIndex(23);
                                kotlin.jvm.internal.Intrinsics.checkNotNull(entryFromIndex);
                                audioFormat = entryFromIndex.format();
                            } else {
                                if (format7 != null) {
                                    codec2 = format7.getCodec();
                                } else {
                                    codec2 = null;
                                }
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(codec2, "AAC-LC")) {
                                }
                                com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromIndex2 = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromIndex(23);
                                kotlin.jvm.internal.Intrinsics.checkNotNull(entryFromIndex2);
                                audioFormat = entryFromIndex2.format();
                            }
                            audioFormat2 = null;
                        }
                    }
                    audioFormat2 = known;
                } else if (this.probe.getCompatibleProfile$shared()) {
                    if (this.probe.getPcmProfile$shared() || this.probe.getIncludeLegacyBit()) {
                        if (format7 != null) {
                            codec2 = format7.getCodec();
                        } else {
                            codec2 = null;
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(codec2, "AAC-LC") || (cookie == null && index == 23)) {
                            com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromIndex3 = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromIndex(23);
                            kotlin.jvm.internal.Intrinsics.checkNotNull(entryFromIndex3);
                            audioFormat = entryFromIndex3.format();
                        }
                    }
                    audioFormat2 = null;
                } else {
                    audioFormat2 = known;
                }
                audioFormat2 = audioFormat;
            }
            if (audioFormat2 != null) {
                if (layoutFromIndex != null) {
                    iSamples = layoutFromIndex.samples(bytes.length, declaredSamples);
                } else if (audioFormat2.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM) {
                    iSamples = com.shilapi.xcertplay.airplay.BufferedPcmFormats.INSTANCE.samples(bytes.length, declaredSamples);
                } else {
                    if (declaredSamples != null && declaredSamples.intValue() != 1024) {
                        throw new java.io.IOException("Probe AAC frame duration mismatch");
                    }
                    iSamples = 1024;
                }
                com.shilapi.xcertplay.airplay.AudioFormat audioFormatCopy$default = com.shilapi.xcertplay.airplay.AudioFormat.copy$default(audioFormat2, null, 0, 0, this.probe.getStreamType(), null, 0, 0, false, 247, null);
                if (layoutFromIndex != null) {
                    bArrFpReorderNet = layoutFromIndex.fpReorderNet(bytes);
                } else {
                    bArrFpReorderNet = null;
                }
                decoded2 = new com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded(audioFormatCopy$default, iSamples, bArrFpReorderNet);
            } else {
                if (!this.probe.getCompatibleProfile$shared()) {
                    if (format7 != null) {
                        codec3 = format7.getCodec();
                    } else {
                        codec3 = null;
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(codec3, "APAC") && (headerInspect = com.shilapi.xcertplay.media.DolbyBitstream.INSTANCE.inspect(bytes)) != null && headerInspect.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.EAC3 && headerInspect.getSampleRate() == 48000 && ((bytes[2] >>> 6) & 3) == 0) {
                        byte b = bytes[4];
                        int i = new int[]{2, 1, 2, 3, 3, 4, 4, 5}[(b >>> 1) & 7] + (b & 1);
                        if (kotlin.jvm.internal.Intrinsics.areEqual(headerInspect.getJoc(), true)) {
                            audioCodecKind = com.shilapi.xcertplay.airplay.AudioCodecKind.EAC3_JOC;
                        } else {
                            audioCodecKind = com.shilapi.xcertplay.airplay.AudioCodecKind.EAC3;
                        }
                        decoded2 = new com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded(new com.shilapi.xcertplay.airplay.AudioFormat(audioCodecKind, 48000, i, 103, "media", 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null), headerInspect.getSamples(), null, 4, null);
                    }
                    if (decoded == null) {
                        this.unknown += j;
                    } else {
                        this.recognized += j;
                    }
                    if (layoutFromIndex != null && decoded != null) {
                        this.pcmPackets += j;
                    }
                    long jLongValue = ((java.lang.Number) this.now.invoke()).longValue();
                    j2 = this.authenticated;
                    if (j2 > 2) {
                        layout = layoutFromIndex;
                        format = format7;
                        j3 = this.lastLog;
                        if (j3 == Long.MIN_VALUE && jLongValue - j3 < com.shilapi.xcertplay.airplay.CarPlaySpeechState.SIRI_REQUEST_NANOS) {
                            decoded3 = decoded;
                        }
                        return decoded3;
                    }
                    layout = layoutFromIndex;
                    format = format7;
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.log;
                    decoded3 = decoded;
                    long j5 = this.recognized;
                    layout2 = layout;
                    long j6 = this.unknown;
                    int length2 = bytes.length;
                    if (decoded3 != null || (format6 = decoded3.getFormat()) == null || (codec4 = format6.getCodec()) == null) {
                        codec4 = "UNVERIFIED";
                    }
                    format2 = format;
                    java.lang.Object obj = codec4;
                    if (decoded3 != null || (format5 = decoded3.getFormat()) == null) {
                        objValueOf = "unknown";
                    } else {
                        objValueOf = java.lang.Integer.valueOf(format5.getChannels());
                    }
                    java.lang.Object obj2 = objValueOf;
                    if (decoded3 != null) {
                        objValueOf2 = java.lang.Integer.valueOf(decoded3.getSamples());
                    } else {
                        objValueOf2 = "unknown";
                    }
                    java.lang.Object obj3 = objValueOf2;
                    if (decoded3 == null) {
                        str = "observe-only-no-decoder-or-speaker";
                    } else {
                        str = "existing-media-decoder";
                    }
                    function1.invoke("Media probe payload: candidate=" + index + " transport=" + transport + " authenticated=" + j2 + " recognized=" + j5 + " unknown=" + j6 + " bytes=" + length2 + " codec=" + obj + " inputChannels=" + obj2 + " samples=" + obj3 + " action=" + str + "; decoder-output-is-authoritative");
                    if (this.probe.getPcmProfile$shared()) {
                        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function2 = this.log;
                        int index2 = this.probe.getIndex();
                        long j7 = this.authenticated;
                        if (decoded3 != null || (format4 = decoded3.getFormat()) == null || (codec5 = format4.getCodec()) == null) {
                            if (format2 != null) {
                                codec5 = format2.getCodec();
                            } else {
                                codec5 = "UNVERIFIED";
                            }
                        }
                        if (decoded3 == null && (format3 = decoded3.getFormat()) != null) {
                            channels = format3.getChannels();
                        } else if (format2 != null) {
                            channels = format2.getChannels();
                        } else {
                            channels = 0;
                        }
                        if (decoded3 != null) {
                            samples = decoded3.getSamples();
                        } else {
                            samples = 0;
                        }
                        if (cookie != null) {
                            length = cookie.length;
                        } else {
                            length = 0;
                        }
                        if (layout2 != null) {
                            str2 = "S16BE";
                        } else {
                            str2 = "not-PCM-confirmed";
                        }
                        function2.invoke("LPCM probe input: requestedIndex=" + index2 + " selectedIndex=" + index + " authenticated=" + j7 + " codec=" + codec5 + " channels=" + channels + " frames=" + samples + " cookieBytes=" + length + " wire=" + str2 + " reordered=" + (layout2 != null) + "; payload-size-alone-is-not-codec-proof");
                    }
                    this.lastLog = jLongValue;
                    return decoded3;
                }
                decoded = null;
                if (decoded == null) {
                    this.unknown += j;
                } else {
                    this.recognized += j;
                }
                if (layoutFromIndex != null) {
                    this.pcmPackets += j;
                }
                long jLongValue2 = ((java.lang.Number) this.now.invoke()).longValue();
                j2 = this.authenticated;
                if (j2 > 2) {
                    layout = layoutFromIndex;
                    format = format7;
                    j3 = this.lastLog;
                    if (j3 == Long.MIN_VALUE) {
                    }
                    return decoded3;
                }
                layout = layoutFromIndex;
                format = format7;
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function3 = this.log;
                decoded3 = decoded;
                long j8 = this.recognized;
                layout2 = layout;
                long j9 = this.unknown;
                int length3 = bytes.length;
                if (decoded3 != null) {
                    codec4 = "UNVERIFIED";
                } else {
                    codec4 = "UNVERIFIED";
                }
                format2 = format;
                java.lang.Object obj4 = codec4;
                if (decoded3 != null) {
                    objValueOf = "unknown";
                } else {
                    objValueOf = "unknown";
                }
                java.lang.Object obj5 = objValueOf;
                if (decoded3 != null) {
                    objValueOf2 = java.lang.Integer.valueOf(decoded3.getSamples());
                } else {
                    objValueOf2 = "unknown";
                }
                java.lang.Object obj6 = objValueOf2;
                if (decoded3 == null) {
                    str = "observe-only-no-decoder-or-speaker";
                } else {
                    str = "existing-media-decoder";
                }
                function3.invoke("Media probe payload: candidate=" + index + " transport=" + transport + " authenticated=" + j2 + " recognized=" + j8 + " unknown=" + j9 + " bytes=" + length3 + " codec=" + obj4 + " inputChannels=" + obj5 + " samples=" + obj6 + " action=" + str + "; decoder-output-is-authoritative");
                if (this.probe.getPcmProfile$shared()) {
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function4 = this.log;
                    int index3 = this.probe.getIndex();
                    long j10 = this.authenticated;
                    if (decoded3 != null) {
                        if (format2 != null) {
                            codec5 = format2.getCodec();
                        } else {
                            codec5 = "UNVERIFIED";
                        }
                    } else if (format2 != null) {
                        codec5 = format2.getCodec();
                    } else {
                        codec5 = "UNVERIFIED";
                    }
                    if (decoded3 == null) {
                        if (format2 != null) {
                            channels = format2.getChannels();
                        } else {
                            channels = 0;
                        }
                    } else if (format2 != null) {
                        channels = format2.getChannels();
                    } else {
                        channels = 0;
                    }
                    if (decoded3 != null) {
                        samples = decoded3.getSamples();
                    } else {
                        samples = 0;
                    }
                    if (cookie != null) {
                        length = cookie.length;
                    } else {
                        length = 0;
                    }
                    if (layout2 != null) {
                        str2 = "S16BE";
                    } else {
                        str2 = "not-PCM-confirmed";
                    }
                    if (layout2 != null) {
                    }
                    function4.invoke("LPCM probe input: requestedIndex=" + index3 + " selectedIndex=" + index + " authenticated=" + j10 + " codec=" + codec5 + " channels=" + channels + " frames=" + samples + " cookieBytes=" + length + " wire=" + str2 + " reordered=" + (layout2 != null) + "; payload-size-alone-is-not-codec-proof");
                }
                this.lastLog = jLongValue2;
                return decoded3;
            }
            decoded = decoded2;
            if (decoded == null) {
                this.unknown += j;
            } else {
                this.recognized += j;
            }
            if (layoutFromIndex != null) {
                this.pcmPackets += j;
            }
            long jLongValue3 = ((java.lang.Number) this.now.invoke()).longValue();
            j2 = this.authenticated;
            if (j2 > 2) {
                layout = layoutFromIndex;
                format = format7;
                j3 = this.lastLog;
                if (j3 == Long.MIN_VALUE) {
                }
                return decoded3;
            }
            layout = layoutFromIndex;
            format = format7;
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function5 = this.log;
            decoded3 = decoded;
            long j11 = this.recognized;
            layout2 = layout;
            long j12 = this.unknown;
            int length4 = bytes.length;
            if (decoded3 != null) {
                codec4 = "UNVERIFIED";
            } else {
                codec4 = "UNVERIFIED";
            }
            format2 = format;
            java.lang.Object obj7 = codec4;
            if (decoded3 != null) {
                objValueOf = "unknown";
            } else {
                objValueOf = "unknown";
            }
            java.lang.Object obj8 = objValueOf;
            if (decoded3 != null) {
                objValueOf2 = java.lang.Integer.valueOf(decoded3.getSamples());
            } else {
                objValueOf2 = "unknown";
            }
            java.lang.Object obj9 = objValueOf2;
            if (decoded3 == null) {
                str = "observe-only-no-decoder-or-speaker";
            } else {
                str = "existing-media-decoder";
            }
            function5.invoke("Media probe payload: candidate=" + index + " transport=" + transport + " authenticated=" + j2 + " recognized=" + j11 + " unknown=" + j12 + " bytes=" + length4 + " codec=" + obj7 + " inputChannels=" + obj8 + " samples=" + obj9 + " action=" + str + "; decoder-output-is-authoritative");
            if (this.probe.getPcmProfile$shared()) {
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function6 = this.log;
                int index4 = this.probe.getIndex();
                long j13 = this.authenticated;
                if (decoded3 != null) {
                    if (format2 != null) {
                        codec5 = format2.getCodec();
                    } else {
                        codec5 = "UNVERIFIED";
                    }
                } else if (format2 != null) {
                    codec5 = format2.getCodec();
                } else {
                    codec5 = "UNVERIFIED";
                }
                if (decoded3 == null) {
                    if (format2 != null) {
                        channels = format2.getChannels();
                    } else {
                        channels = 0;
                    }
                } else if (format2 != null) {
                    channels = format2.getChannels();
                } else {
                    channels = 0;
                }
                if (decoded3 != null) {
                    samples = decoded3.getSamples();
                } else {
                    samples = 0;
                }
                if (cookie != null) {
                    length = cookie.length;
                } else {
                    length = 0;
                }
                if (layout2 != null) {
                    str2 = "S16BE";
                } else {
                    str2 = "not-PCM-confirmed";
                }
                if (layout2 != null) {
                }
                function6.invoke("LPCM probe input: requestedIndex=" + index4 + " selectedIndex=" + index + " authenticated=" + j13 + " codec=" + codec5 + " channels=" + channels + " frames=" + samples + " cookieBytes=" + length + " wire=" + str2 + " reordered=" + (layout2 != null) + "; payload-size-alone-is-not-codec-proof");
            }
            this.lastLog = jLongValue3;
            return decoded3;
        }
        j = 1;
        if (this.probe.getPcmProfile$shared()) {
            layoutFromIndex = null;
        } else {
            if (known != null) {
                codec6 = known.getCodec();
            } else {
                codec6 = null;
            }
            if (codec6 != com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM) {
                layoutFromIndex = null;
            } else {
                layoutFromIndex = null;
            }
        }
        if (format7 != null) {
            codec = format7.getCodec();
        } else {
            codec = null;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(codec, "APAC")) {
            if (layoutFromIndex != null) {
                audioFormat = layoutFromIndex.format();
            } else if (!this.probe.getRealtime$shared()) {
                if (this.probe.getCompatibleProfile$shared()) {
                    if (this.probe.getPcmProfile$shared()) {
                        if (format7 != null) {
                            codec2 = format7.getCodec();
                        } else {
                            codec2 = null;
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(codec2, "AAC-LC")) {
                        }
                        com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromIndex4 = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromIndex(23);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(entryFromIndex4);
                        audioFormat = entryFromIndex4.format();
                    } else {
                        if (format7 != null) {
                            codec2 = format7.getCodec();
                        } else {
                            codec2 = null;
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(codec2, "AAC-LC")) {
                        }
                        com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromIndex5 = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromIndex(23);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(entryFromIndex5);
                        audioFormat = entryFromIndex5.format();
                    }
                    audioFormat2 = null;
                } else {
                    audioFormat2 = known;
                }
            } else if (this.probe.getCompatibleProfile$shared()) {
                if (this.probe.getPcmProfile$shared()) {
                    if (format7 != null) {
                        codec2 = format7.getCodec();
                    } else {
                        codec2 = null;
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(codec2, "AAC-LC")) {
                    }
                    com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromIndex6 = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromIndex(23);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(entryFromIndex6);
                    audioFormat = entryFromIndex6.format();
                } else {
                    if (format7 != null) {
                        codec2 = format7.getCodec();
                    } else {
                        codec2 = null;
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(codec2, "AAC-LC")) {
                    }
                    com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromIndex7 = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromIndex(23);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(entryFromIndex7);
                    audioFormat = entryFromIndex7.format();
                }
                audioFormat2 = null;
            } else {
                audioFormat2 = known;
            }
            audioFormat2 = audioFormat;
        } else {
            audioFormat2 = null;
        }
        if (audioFormat2 != null) {
            if (layoutFromIndex != null) {
                iSamples = layoutFromIndex.samples(bytes.length, declaredSamples);
            } else if (audioFormat2.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM) {
                iSamples = com.shilapi.xcertplay.airplay.BufferedPcmFormats.INSTANCE.samples(bytes.length, declaredSamples);
            } else {
                if (declaredSamples != null) {
                    throw new java.io.IOException("Probe AAC frame duration mismatch");
                }
                iSamples = 1024;
            }
            com.shilapi.xcertplay.airplay.AudioFormat audioFormatCopy$default2 = com.shilapi.xcertplay.airplay.AudioFormat.copy$default(audioFormat2, null, 0, 0, this.probe.getStreamType(), null, 0, 0, false, 247, null);
            if (layoutFromIndex != null) {
                bArrFpReorderNet = layoutFromIndex.fpReorderNet(bytes);
            } else {
                bArrFpReorderNet = null;
            }
            decoded2 = new com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded(audioFormatCopy$default2, iSamples, bArrFpReorderNet);
        } else {
            if (!this.probe.getCompatibleProfile$shared()) {
                if (format7 != null) {
                    codec3 = format7.getCodec();
                } else {
                    codec3 = null;
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(codec3, "APAC")) {
                    byte b2 = bytes[4];
                    int i2 = new int[]{2, 1, 2, 3, 3, 4, 4, 5}[(b2 >>> 1) & 7] + (b2 & 1);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(headerInspect.getJoc(), true)) {
                        audioCodecKind = com.shilapi.xcertplay.airplay.AudioCodecKind.EAC3_JOC;
                    } else {
                        audioCodecKind = com.shilapi.xcertplay.airplay.AudioCodecKind.EAC3;
                    }
                    decoded2 = new com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded(new com.shilapi.xcertplay.airplay.AudioFormat(audioCodecKind, 48000, i2, 103, "media", 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null), headerInspect.getSamples(), null, 4, null);
                }
            }
            decoded = null;
            if (decoded == null) {
                this.unknown += j;
            } else {
                this.recognized += j;
            }
            if (layoutFromIndex != null) {
                this.pcmPackets += j;
            }
            long jLongValue4 = ((java.lang.Number) this.now.invoke()).longValue();
            j2 = this.authenticated;
            if (j2 > 2) {
                layout = layoutFromIndex;
                format = format7;
                j3 = this.lastLog;
                if (j3 == Long.MIN_VALUE) {
                }
                return decoded3;
            }
            layout = layoutFromIndex;
            format = format7;
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function7 = this.log;
            decoded3 = decoded;
            long j14 = this.recognized;
            layout2 = layout;
            long j15 = this.unknown;
            int length5 = bytes.length;
            if (decoded3 != null) {
                codec4 = "UNVERIFIED";
            } else {
                codec4 = "UNVERIFIED";
            }
            format2 = format;
            java.lang.Object obj10 = codec4;
            if (decoded3 != null) {
                objValueOf = "unknown";
            } else {
                objValueOf = "unknown";
            }
            java.lang.Object obj11 = objValueOf;
            if (decoded3 != null) {
                objValueOf2 = java.lang.Integer.valueOf(decoded3.getSamples());
            } else {
                objValueOf2 = "unknown";
            }
            java.lang.Object obj12 = objValueOf2;
            if (decoded3 == null) {
                str = "observe-only-no-decoder-or-speaker";
            } else {
                str = "existing-media-decoder";
            }
            function7.invoke("Media probe payload: candidate=" + index + " transport=" + transport + " authenticated=" + j2 + " recognized=" + j14 + " unknown=" + j15 + " bytes=" + length5 + " codec=" + obj10 + " inputChannels=" + obj11 + " samples=" + obj12 + " action=" + str + "; decoder-output-is-authoritative");
            if (this.probe.getPcmProfile$shared()) {
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function8 = this.log;
                int index5 = this.probe.getIndex();
                long j16 = this.authenticated;
                if (decoded3 != null) {
                    if (format2 != null) {
                        codec5 = format2.getCodec();
                    } else {
                        codec5 = "UNVERIFIED";
                    }
                } else if (format2 != null) {
                    codec5 = format2.getCodec();
                } else {
                    codec5 = "UNVERIFIED";
                }
                if (decoded3 == null) {
                    if (format2 != null) {
                        channels = format2.getChannels();
                    } else {
                        channels = 0;
                    }
                } else if (format2 != null) {
                    channels = format2.getChannels();
                } else {
                    channels = 0;
                }
                if (decoded3 != null) {
                    samples = decoded3.getSamples();
                } else {
                    samples = 0;
                }
                if (cookie != null) {
                    length = cookie.length;
                } else {
                    length = 0;
                }
                if (layout2 != null) {
                    str2 = "S16BE";
                } else {
                    str2 = "not-PCM-confirmed";
                }
                if (layout2 != null) {
                }
                function8.invoke("LPCM probe input: requestedIndex=" + index5 + " selectedIndex=" + index + " authenticated=" + j16 + " codec=" + codec5 + " channels=" + channels + " frames=" + samples + " cookieBytes=" + length + " wire=" + str2 + " reordered=" + (layout2 != null) + "; payload-size-alone-is-not-codec-proof");
            }
            this.lastLog = jLongValue4;
            return decoded3;
        }
        decoded = decoded2;
        if (decoded == null) {
            this.unknown += j;
        } else {
            this.recognized += j;
        }
        if (layoutFromIndex != null) {
            this.pcmPackets += j;
        }
        long jLongValue5 = ((java.lang.Number) this.now.invoke()).longValue();
        j2 = this.authenticated;
        if (j2 > 2) {
            layout = layoutFromIndex;
            format = format7;
            j3 = this.lastLog;
            if (j3 == Long.MIN_VALUE) {
            }
            return decoded3;
        }
        layout = layoutFromIndex;
        format = format7;
        kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function9 = this.log;
        decoded3 = decoded;
        long j17 = this.recognized;
        layout2 = layout;
        long j18 = this.unknown;
        int length6 = bytes.length;
        if (decoded3 != null) {
            codec4 = "UNVERIFIED";
        } else {
            codec4 = "UNVERIFIED";
        }
        format2 = format;
        java.lang.Object obj13 = codec4;
        if (decoded3 != null) {
            objValueOf = "unknown";
        } else {
            objValueOf = "unknown";
        }
        java.lang.Object obj14 = objValueOf;
        if (decoded3 != null) {
            objValueOf2 = java.lang.Integer.valueOf(decoded3.getSamples());
        } else {
            objValueOf2 = "unknown";
        }
        java.lang.Object obj15 = objValueOf2;
        if (decoded3 == null) {
            str = "observe-only-no-decoder-or-speaker";
        } else {
            str = "existing-media-decoder";
        }
        function9.invoke("Media probe payload: candidate=" + index + " transport=" + transport + " authenticated=" + j2 + " recognized=" + j17 + " unknown=" + j18 + " bytes=" + length6 + " codec=" + obj13 + " inputChannels=" + obj14 + " samples=" + obj15 + " action=" + str + "; decoder-output-is-authoritative");
        if (this.probe.getPcmProfile$shared()) {
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function10 = this.log;
            int index6 = this.probe.getIndex();
            long j19 = this.authenticated;
            if (decoded3 != null) {
                if (format2 != null) {
                    codec5 = format2.getCodec();
                } else {
                    codec5 = "UNVERIFIED";
                }
            } else if (format2 != null) {
                codec5 = format2.getCodec();
            } else {
                codec5 = "UNVERIFIED";
            }
            if (decoded3 == null) {
                if (format2 != null) {
                    channels = format2.getChannels();
                } else {
                    channels = 0;
                }
            } else if (format2 != null) {
                channels = format2.getChannels();
            } else {
                channels = 0;
            }
            if (decoded3 != null) {
                samples = decoded3.getSamples();
            } else {
                samples = 0;
            }
            if (cookie != null) {
                length = cookie.length;
            } else {
                length = 0;
            }
            if (layout2 != null) {
                str2 = "S16BE";
            } else {
                str2 = "not-PCM-confirmed";
            }
            if (layout2 != null) {
            }
            function10.invoke("LPCM probe input: requestedIndex=" + index6 + " selectedIndex=" + index + " authenticated=" + j19 + " codec=" + codec5 + " channels=" + channels + " frames=" + samples + " cookieBytes=" + length + " wire=" + str2 + " reordered=" + (layout2 != null) + "; payload-size-alone-is-not-codec-proof");
        }
        this.lastLog = jLongValue5;
        return decoded3;
    }

    public final synchronized void finish(java.lang.String reason) {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.finished.compareAndSet(false, true)) {
            if (this.pcmPackets > 0) {
                str = "lpcm-received";
            } else {
                long j = this.pcmSetups;
                if (j > 0 && this.unknown > 0) {
                    str = "lpcm-selected-payload-unplayable";
                } else if (j > 0 && this.recognized > 0) {
                    str = "lpcm-selected-then-non-pcm-audio";
                } else if (j > 0 && this.authenticated > 0) {
                    str = "lpcm-selected-payload-unplayable";
                } else if (j > 0) {
                    str = "lpcm-selected-no-authenticated-audio";
                } else if (this.setupChoices.containsKey(java.lang.Integer.valueOf(this.probe.getStereoIndex$shared()))) {
                    str = this.probe.getIncludeLegacyBit() ? "compatible-stereo-selected" : "stereo-requested-outside-offer";
                } else if (this.fallbacks > 0) {
                    str = "realtime-fallback-without-lpcm";
                } else if (this.rejected > 0) {
                    str = "setup-rejected";
                } else {
                    str = this.probe.getRealtime$shared() ? "no-realtime-selection" : "no-buffered-selection";
                }
            }
            if (this.probe.getPcmProfile$shared()) {
                this.log.invoke("LPCM probe result: candidate=" + this.probe.getIndex() + " stream=" + this.probe.getStreamType() + " extended=" + this.probe.getOfferedIndices$shared() + " pcmSetups=" + this.pcmSetups + " pcmPackets=" + this.pcmPackets + " choices=" + this.setupChoices + " refusals=" + this.setupRefusals + " decision=" + str + " senderFilterReason=not-reported-by-iPhone");
            }
            if (this.pcmPackets > r7) {
                str2 = "LPCM-selected-and-authenticated-check-physical-output";
            } else if (this.nativePackets > r7) {
                str2 = "native-cookie-and-payload-authenticated-not-decoded-output";
            } else if (this.recognized > r7) {
                str2 = "recognized-input-check-decoder-output";
            } else if (this.unknown > r7) {
                str2 = "authenticated-unidentified-codec";
            } else if (this.rejected > r7) {
                str2 = "candidate-not-selected-or-invalid-setup";
            } else {
                str2 = this.fallbacks > 0 ? "realtime-fallback-observed" : "no-authenticated-candidate-observed";
            }
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.log;
            int index = this.probe.getIndex();
            java.lang.String declaration$shared = this.probe.getDeclaration$shared();
            long j2 = this.setups;
            long j3 = this.authenticated;
            long j4 = this.recognized;
            long j5 = this.unknown;
            long j6 = this.rejected;
            long j7 = this.fallbacks;
            if (this.probe.getPcmProfile$shared()) {
                str3 = "pcmDecision=" + str + " setupChoices=" + this.setupChoices + " ";
            } else {
                str3 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            function1.invoke("Media probe summary: candidate=" + index + " declaration=" + declaration$shared + " reason=" + reason + " setups=" + j2 + " authenticated=" + j3 + " recognized=" + j4 + " unknown=" + j5 + " rejected=" + j6 + " fallbacks=" + j7 + " " + str3 + "nativePackets=" + this.nativePackets + " nativeFormats=" + this.nativeFormats + " pcmPackets=" + this.pcmPackets + " result=" + str2 + "; normal-offer-restored-for-next-connection; selection-is-not-Dolby-proof");
        }
    }

    private final java.lang.Boolean fpOpIntegerBoolean(java.lang.Object obj) {
        boolean z;
        if (!(obj instanceof java.lang.Byte) && !(obj instanceof java.lang.Short) && !(obj instanceof java.lang.Integer) && !(obj instanceof java.lang.Long)) {
            return null;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((java.lang.Number) obj).longValue();
        if (jLongValue == 0) {
            z = false;
        } else {
            if (jLongValue != 1) {
                return null;
            }
            z = true;
        }
        return java.lang.Boolean.valueOf(z);
    }
}
