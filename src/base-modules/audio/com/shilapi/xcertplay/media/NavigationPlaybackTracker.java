package com.shilapi.xcertplay.media;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NavigationPlayback.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\nJ/\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nJ\u0006\u0010\u0018\u001a\u00020\u0019R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker;", "", "nowMillis", "Lkotlin/Function0;", "", "quietTailMillis", "<init>", "(Lkotlin/jvm/functions/Function0;J)V", "entries", "Ljava/util/LinkedHashMap;", "Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker$Token;", "Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker$Entry;", "Lkotlin/collections/LinkedHashMap;", "open", "played", "", "token", "streamType", "", "bufferedMillis", "priorityVoice", "", "(Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker$Token;Ljava/lang/Integer;JZ)V", "close", "snapshot", "Lcom/shilapi/xcertplay/media/NavigationPlaybackSnapshot;", "Token", "Entry", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class NavigationPlaybackTracker {
    private final LinkedHashMap<Token, Entry> entries;
    private final Function0<Long> nowMillis;
    private final long quietTailMillis;

    public NavigationPlaybackTracker() {
        this(null, 0L, 3, null);
    }

    public NavigationPlaybackTracker(Function0<Long> function0, long j) {
        Intrinsics.checkNotNullParameter(function0, "nowMillis");
        this.nowMillis = function0;
        this.quietTailMillis = j;
        this.entries = new LinkedHashMap<>();
    }

    public /* synthetic */ NavigationPlaybackTracker(Function0 function0, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0() { // from class: com.shilapi.xcertplay.media.NavigationPlaybackTracker$$ExternalSyntheticLambda1
            public final Object invoke() {
                return Long.valueOf(NavigationPlaybackTracker._init_$lambda$0());
            }
        } : function0, (i & 2) != 0 ? 900L : j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$0() {
        return System.nanoTime() / 1000000;
    }

    /* JADX INFO: compiled from: NavigationPlayback.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker$Token;", "", "<init>", "()V", "closed", "", "getClosed$shared", "()Z", "setClosed$shared", "(Z)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final class Token {
        private boolean closed;

        /* JADX INFO: renamed from: getClosed$shared, reason: from getter */
        public final boolean getClosed() {
            return this.closed;
        }

        public final void setClosed$shared(boolean z) {
            this.closed = z;
        }
    }

    /* JADX INFO: compiled from: NavigationPlayback.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J.\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker$Entry;", "", "streamType", "", "untilMillis", "", "priorityVoice", "", "<init>", "(Ljava/lang/Integer;JZ)V", "getStreamType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUntilMillis", "()J", "getPriorityVoice", "()Z", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;JZ)Lcom/shilapi/xcertplay/media/NavigationPlaybackTracker$Entry;", "equals", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final /* data */ class Entry {
        private final boolean priorityVoice;
        private final Integer streamType;
        private final long untilMillis;

        public static /* synthetic */ Entry copy$default(Entry entry, Integer num, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                num = entry.streamType;
            }
            if ((i & 2) != 0) {
                j = entry.untilMillis;
            }
            if ((i & 4) != 0) {
                z = entry.priorityVoice;
            }
            return entry.copy(num, j, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getStreamType() {
            return this.streamType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getUntilMillis() {
            return this.untilMillis;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getPriorityVoice() {
            return this.priorityVoice;
        }

        public final Entry copy(Integer streamType, long untilMillis, boolean priorityVoice) {
            return new Entry(streamType, untilMillis, priorityVoice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.streamType, entry.streamType) && this.untilMillis == entry.untilMillis && this.priorityVoice == entry.priorityVoice;
        }

        public int hashCode() {
            Integer num = this.streamType;
            return ((((num == null ? 0 : num.hashCode()) * 31) + Long.hashCode(this.untilMillis)) * 31) + Boolean.hashCode(this.priorityVoice);
        }

        public String toString() {
            return "Entry(streamType=" + this.streamType + ", untilMillis=" + this.untilMillis + ", priorityVoice=" + this.priorityVoice + ")";
        }

        public Entry(Integer num, long j, boolean z) {
            this.streamType = num;
            this.untilMillis = j;
            this.priorityVoice = z;
        }

        public final boolean fpFetchPrioritySpeech() {
            return this.priorityVoice;
        }

        public final long fpFetchUntilMs() {
            return this.untilMillis;
        }

        public final Integer getStreamType() {
            return this.streamType;
        }
    }

    public final Token open() {
        return new Token();
    }

    public static /* synthetic */ void played$default(NavigationPlaybackTracker navigationPlaybackTracker, Token token, Integer num, long j, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        navigationPlaybackTracker.fpOpPlayed(token, num, j, z);
    }

    public final synchronized void fpOpPlayed(Token token, Integer num, long j, boolean z) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (token.getClosed()) {
            return;
        }
        this.entries.put(token, new Entry(num, ((Number) this.nowMillis.invoke()).longValue() + RangesKt.coerceAtLeast(j, 0L) + this.quietTailMillis, z));
    }

    public final synchronized void close(Token token) {
        Intrinsics.checkNotNullParameter(token, "token");
        token.setClosed$shared(true);
        this.entries.remove(token);
    }

    public final synchronized NavigationPlaybackSnapshot snapshot() {
        boolean z;
        boolean z2;
        Integer num;
        final long jLongValue = ((Number) this.nowMillis.invoke()).longValue();
        Set<Map.Entry<Token, Entry>> setEntrySet = this.entries.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        CollectionsKt.removeAll(setEntrySet, new Function1() { // from class: com.shilapi.xcertplay.media.NavigationPlaybackTracker$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(NavigationPlaybackTracker.snapshot$lambda$1(jLongValue, (Map.Entry) obj));
            }
        });
        Collection<Entry> collectionValues = this.entries.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((Entry) obj).fpFetchPrioritySpeech()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((Entry) it.next()).getStreamType());
        }
        List listDistinct = CollectionsKt.distinct(arrayList4);
        z = true;
        z2 = !arrayList2.isEmpty();
        num = (Integer) CollectionsKt.singleOrNull(listDistinct);
        Collection<Entry> collectionValues2 = this.entries.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        Collection<Entry> collection = collectionValues2;
        if (collection.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it2 = collection.iterator();
        do {
            if (!it2.hasNext()) {
                z = false;
                break;
            }
        } while (!((Entry) it2.next()).fpFetchPrioritySpeech());
        return new NavigationPlaybackSnapshot(z2, num, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean snapshot$lambda$1(long j, Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "it");
        return ((Entry) entry.getValue()).fpFetchUntilMs() <= j;
    }
}
