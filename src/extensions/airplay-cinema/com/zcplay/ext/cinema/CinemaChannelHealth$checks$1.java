package com.zcplay.ext.cinema;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaChannelHealth.kt */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010'\n\u0000*\u0001\u0000\b\n\u0018\u00002N\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001j&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00040\u0002\u0012\u0004\u0012\u00020\u0005`\u0006J4\u0010\u0007\u001a\u00020\b2*\u0010\t\u001a&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00040\u0002\u0012\u0004\u0012\u00020\u00050\nH\u0014¨\u0006\u000b"}, d2 = {"com/zcplay/ext/cinema/CinemaChannelHealth$checks$1", "Ljava/util/LinkedHashMap;", "Lkotlin/Pair;", "", "", "Lcom/zcplay/ext/cinema/CinemaChannelCheck;", "Lkotlin/collections/LinkedHashMap;", "removeEldestEntry", "", "eldest", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaChannelHealth$checks$1 extends LinkedHashMap<Pair<? extends String, ? extends Map<String, ? extends String>>, CinemaChannelCheck> {
    CinemaChannelHealth$checks$1() {
        super(32, 0.75f, true);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof Pair) {
            return containsKey((Pair<String, ? extends Map<String, String>>) obj);
        }
        return false;
    }

    public /* bridge */ boolean containsKey(Pair<String, ? extends Map<String, String>> pair) {
        return super.containsKey((Object) pair);
    }

    public /* bridge */ boolean containsValue(CinemaChannelCheck cinemaChannelCheck) {
        return super.containsValue((Object) cinemaChannelCheck);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof CinemaChannelCheck) {
            return containsValue((CinemaChannelCheck) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<Pair<String, Map<String, String>>, CinemaChannelCheck>> entrySet() {
        return getEntries();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ CinemaChannelCheck get(Object obj) {
        if (obj instanceof Pair) {
            return get((Pair<String, ? extends Map<String, String>>) obj);
        }
        return null;
    }

    public /* bridge */ CinemaChannelCheck get(Pair<String, ? extends Map<String, String>> pair) {
        return (CinemaChannelCheck) super.get((Object) pair);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof Pair) {
            return get((Pair<String, ? extends Map<String, String>>) obj);
        }
        return null;
    }

    public /* bridge */ Set<Map.Entry<Pair<String, Map<String, String>>, CinemaChannelCheck>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Pair<String, Map<String, String>>> getKeys() {
        return super.keySet();
    }

    public final /* bridge */ CinemaChannelCheck getOrDefault(Object obj, CinemaChannelCheck cinemaChannelCheck) {
        return !(obj instanceof Pair) ? cinemaChannelCheck : getOrDefault((Pair<String, ? extends Map<String, String>>) obj, cinemaChannelCheck);
    }

    public /* bridge */ CinemaChannelCheck getOrDefault(Pair<String, ? extends Map<String, String>> pair, CinemaChannelCheck cinemaChannelCheck) {
        return (CinemaChannelCheck) super.getOrDefault((Object) pair, cinemaChannelCheck);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof Pair) ? obj2 : getOrDefault((Pair<String, ? extends Map<String, String>>) obj, (CinemaChannelCheck) obj2);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<CinemaChannelCheck> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Pair<String, Map<String, String>>> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ CinemaChannelCheck remove(Object obj) {
        if (obj instanceof Pair) {
            return remove((Pair<String, ? extends Map<String, String>>) obj);
        }
        return null;
    }

    public /* bridge */ CinemaChannelCheck remove(Pair<String, ? extends Map<String, String>> pair) {
        return (CinemaChannelCheck) super.remove((Object) pair);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (obj instanceof Pair) {
            return remove((Pair<String, ? extends Map<String, String>>) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof Pair) && (obj2 instanceof CinemaChannelCheck)) {
            return remove((Pair<String, ? extends Map<String, String>>) obj, (CinemaChannelCheck) obj2);
        }
        return false;
    }

    public /* bridge */ boolean remove(Pair<String, ? extends Map<String, String>> pair, CinemaChannelCheck cinemaChannelCheck) {
        return super.remove((Object) pair, (Object) cinemaChannelCheck);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<CinemaChannelCheck> values() {
        return getValues();
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<Pair<? extends String, ? extends Map<String, ? extends String>>, CinemaChannelCheck> eldest) {
        Intrinsics.checkNotNullParameter(eldest, "eldest");
        return size() > 10500;
    }
}
