package com.zcplay.shell.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionRestore.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a^\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00060\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0010H\u0000¨\u0006\u0012"}, d2 = {"preferBundledExtension", "", "bundled", "", "downloaded", "restoreExtensions", "", "", "sources", "", "Lkotlin/Function0;", "", "versionOf", "Lkotlin/Function1;", "", "reportFailure", "Lkotlin/Function2;", "", "shell-runtime"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ExtensionRestoreKt {
    public static final boolean preferBundledExtension(long j, long j2) {
        return j2 > 0 && j > j2;
    }

    public static final List<String> restoreExtensions(Map<String, ? extends List<? extends Function0<Unit>>> sources, Function1<? super String, Integer> versionOf, Function2<? super String, ? super Throwable, Unit> reportFailure) {
        Object next;
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(versionOf, "versionOf");
        Intrinsics.checkNotNullParameter(reportFailure, "reportFailure");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(sources.size()));
        Iterator<T> it = sources.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), CollectionsKt.toMutableList((Collection) entry.getValue()));
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        while (!mutableMap.isEmpty()) {
            Iterator it2 = mutableMap.entrySet().iterator();
            boolean z = false;
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                String str = (String) entry2.getKey();
                List list = (List) entry2.getValue();
                MissingExtensionDependency missingExtensionDependency = (MissingExtensionDependency) linkedHashMap2.get(str);
                if (missingExtensionDependency != null) {
                    Integer numInvoke = versionOf.invoke(missingExtensionDependency.getId());
                    if ((numInvoke != null ? numInvoke.intValue() : 0) < missingExtensionDependency.getMinimum()) {
                        continue;
                    }
                }
                linkedHashMap2.remove(str);
                while (!list.isEmpty()) {
                    try {
                        ((Function0) CollectionsKt.first(list)).invoke();
                        arrayList.add(str);
                        it2.remove();
                        z = true;
                        break;
                    } catch (MissingExtensionDependency e) {
                        linkedHashMap2.put(str, e);
                    } catch (Throwable th) {
                        if ((th instanceof VirtualMachineError) || (th instanceof ThreadDeath)) {
                            throw th;
                        }
                        reportFailure.invoke(str, th);
                    }
                }
                if (list.isEmpty()) {
                    it2.remove();
                }
            }
            if (!z && !mutableMap.isEmpty()) {
                Iterator it3 = mutableMap.entrySet().iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (((List) ((Map.Entry) next).getValue()).size() <= 1);
                Map.Entry entry3 = (Map.Entry) next;
                if (entry3 != null) {
                    ((List) entry3.getValue()).remove(0);
                    linkedHashMap2.remove(entry3.getKey());
                } else {
                    for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                        reportFailure.invoke((String) entry4.getKey(), (MissingExtensionDependency) entry4.getValue());
                    }
                    break;
                }
            }
        }
        return arrayList;
    }
}
