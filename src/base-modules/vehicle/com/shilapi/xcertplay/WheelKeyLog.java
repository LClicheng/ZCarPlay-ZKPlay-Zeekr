package com.shilapi.xcertplay;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: WheelKeyLog.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\nJ\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0011\u001a\u00020\nJB\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u0011\u001a\u00020\nJ\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\u0006\u0010\u000f\u001a\u00020\u00192\b\b\u0002\u0010\u0011\u001a\u00020\nJ\u000e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0005J\r\u0010 \u001a\u00020\u0010H\u0000¢\u0006\u0002\b!J\u0006\u0010\"\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/WheelKeyLog;", "", "<init>", "()V", "ENTRIES", "", "entries", "Lkotlin/collections/ArrayDeque;", "Lcom/shilapi/xcertplay/WheelKeyLog$Entry;", "boundAtMillis", "", "Ljava/lang/Long;", "presses", "kept", "textKeys", "bound", "", "nowMillis", "note", "message", "", "press", "code", "scan", "device", "", "detail", "text", "add", "report", "", "writesText", "reset", "reset$common", "clear", "Entry", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WheelKeyLog {
    public static final int ENTRIES = 40;
    private static Long boundAtMillis;
    private static int kept;
    private static int presses;
    private static int textKeys;
    public static final WheelKeyLog INSTANCE = new WheelKeyLog();
    private static final ArrayDeque<Entry> entries = new ArrayDeque<>();

    public final boolean fpWritesCopy(int i) {
        if (7 <= i && i < 19) {
            return true;
        }
        if (29 <= i && i < 64) {
            return true;
        }
        if ((66 <= i && i < 79) || i == 81) {
            return true;
        }
        if (92 <= i && i < 96) {
            return true;
        }
        if (111 <= i && i < 125) {
            return true;
        }
        if (143 > i || i >= 164) {
            return 211 <= i && i < 219;
        }
        return true;
    }

    private WheelKeyLog() {
    }

    /* JADX INFO: compiled from: WheelKeyLog.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0016\u001a\u00020\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/WheelKeyLog$Entry;", "", "atMillis", "", "text", "", "times", "", "lastMillis", "<init>", "(JLjava/lang/String;IJ)V", "getAtMillis", "()J", "getText", "()Ljava/lang/String;", "getTimes", "()I", "setTimes", "(I)V", "getLastMillis", "setLastMillis", "(J)V", "copy", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Entry {
        private final long atMillis;
        private long lastMillis;
        private final String text;
        private int times;

        public Entry(long j, String str, int i, long j2) {
            Intrinsics.checkNotNullParameter(str, "text");
            this.atMillis = j;
            this.text = str;
            this.times = i;
            this.lastMillis = j2;
        }

        public /* synthetic */ Entry(long j, String str, int i, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, (i2 & 4) != 0 ? 1 : i, (i2 & 8) != 0 ? j : j2);
        }

        public final void fpAssignFinalMs(long j) {
            this.lastMillis = j;
        }

        /* JADX INFO: renamed from: fpFetchFinalMs, reason: from getter */
        public final long getLastMillis() {
            return this.lastMillis;
        }

        public final long getAtMillis() {
            return this.atMillis;
        }

        public final String getText() {
            return this.text;
        }

        public final int getTimes() {
            return this.times;
        }

        public final void setTimes(int i) {
            this.times = i;
        }

        public final Entry copy() {
            return new Entry(this.atMillis, this.text, this.times, this.lastMillis);
        }
    }

    public static /* synthetic */ void bound$default(WheelKeyLog wheelKeyLog, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        wheelKeyLog.bound(j);
    }

    public final synchronized void bound(long nowMillis) {
        boundAtMillis = Long.valueOf(nowMillis);
    }

    public static /* synthetic */ void note$default(WheelKeyLog wheelKeyLog, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        wheelKeyLog.note(str, j);
    }

    public final synchronized void note(String message, long nowMillis) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (DiagnosticReportingState.INSTANCE.isEnabled()) {
            add(message, nowMillis);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    public final synchronized void fpOpPress(int i, int i2, int i3, boolean z, String str, boolean z2, long j) {
        String str2;
        if (DiagnosticReportingState.INSTANCE.isEnabled()) {
            if (z2) {
                textKeys++;
                return;
            }
            presses++;
            if (z) {
                kept++;
            }
            String str3 = z ? "kept" : "left to the head unit";
            if (str != null) {
                str2 = ": " + str;
                if (str2 == null) {
                    str2 = "";
                }
            } else {
                str2 = "";
            }
            add("key " + i + "/" + i2 + " device " + i3 + " " + str3 + str2, j);
        }
    }

    private final void add(String text, long nowMillis) {
        ArrayDeque<Entry> arrayDeque = entries;
        Entry entry = (Entry) arrayDeque.lastOrNull();
        if (entry != null) {
            if (!Intrinsics.areEqual(entry.getText(), text)) {
                entry = null;
            }
            if (entry != null) {
                entry.setTimes(entry.getTimes() + 1);
                entry.fpAssignFinalMs(nowMillis);
                return;
            }
        }
        if (arrayDeque.size() == 40) {
            arrayDeque.removeFirst();
        }
        arrayDeque.addLast(new Entry(nowMillis, text, 0, 0L, 12, null));
    }

    public static /* synthetic */ List report$default(WheelKeyLog wheelKeyLog, boolean z, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return wheelKeyLog.report(z, j);
    }

    public final List<String> report(boolean bound, long nowMillis) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this) {
            Long l = boundAtMillis;
            if (l == null && entries.isEmpty()) {
                return CollectionsKt.listOf("Wheel keys: the service has not run since ZCarPlay started");
            }
            int i = presses;
            int i2 = kept;
            String str = "Wheel keys since ZCarPlay started: presses=" + i + " kept=" + i2 + " leftToHeadUnit=" + (i - i2) + " textKeysNotListed=" + textKeys + " " + ((!bound || l == null) ? "bound=false" : "boundForMs=" + (nowMillis - l.longValue())) + ((bound && presses + textKeys == 0) ? "; no key has reached the service" : "");
            Iterable iterable = entries;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((Entry) it.next()).copy());
            }
            objectRef.element = arrayList;
            Unit unit = Unit.INSTANCE;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss.SSS", Locale.US);
            List listListOf = CollectionsKt.listOf(str);
            Iterable<Entry> iterable2 = (Iterable) objectRef.element;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
            for (Entry entry : iterable2) {
                arrayList2.add("Wheel keys: " + simpleDateFormat.format(new Date(entry.getAtMillis())) + "  " + entry.getText() + (entry.getTimes() > 1 ? " x" + entry.getTimes() + ", last " + simpleDateFormat.format(new Date(entry.getLastMillis())) : ""));
            }
            List listPlus = CollectionsKt.plus(listListOf, arrayList2);
            DiagnosticRedactor diagnosticRedactor = DiagnosticRedactor.INSTANCE;
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = listPlus.iterator();
            while (it2.hasNext()) {
                String strRedact = diagnosticRedactor.redact((String) it2.next());
                if (strRedact != null) {
                    arrayList3.add(strRedact);
                }
            }
            return arrayList3;
        }
    }

    public final synchronized void reset$common() {
        entries.clear();
        boundAtMillis = null;
        presses = 0;
        kept = 0;
        textKeys = 0;
    }

    public final synchronized void clear() {
        boolean z = boundAtMillis != null;
        reset$common();
        if (z) {
            boundAtMillis = Long.valueOf(System.currentTimeMillis());
        }
    }
}
