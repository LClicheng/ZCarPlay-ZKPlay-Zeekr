package com.zcplay.ext.cast;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.InputDevice;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastDisplayInfo.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u001c\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000f\u001a\u00020\fJ\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\nH\u0002J8\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¨\u0006\u0019"}, d2 = {"Lcom/zcplay/ext/cast/CastDisplayScanner;", "", "<init>", "()V", "scan", "", "Lcom/zcplay/ext/cast/CastDisplayInfo;", "context", "Landroid/content/Context;", "displayById", "Landroid/view/Display;", "displayId", "", "resolveSelectedDisplayId", "displays", "savedId", "densityOf", "display", "readTouchDevices", "", "assigned", "", "", "", "unassigned", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastDisplayScanner {
    public static final CastDisplayScanner INSTANCE = new CastDisplayScanner();

    private CastDisplayScanner() {
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0153  */
    /* JADX WARN: Code duplicated, block: B:83:0x0155 A[SYNTHETIC] */
    public final List<CastDisplayInfo> scan(Context context) {
        Object obj;
        Object obj2;
        List listEmptyList;
        boolean z;
        boolean z2;
        List list;
        String name;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("display");
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        if (displayManager == null) {
            return CollectionsKt.emptyList();
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        fpScanTapDevices(context, map, arrayList);
        try {
            Result.Companion companion = Result.Companion;
            CastDisplayScanner castDisplayScanner = this;
            obj = Result.constructor-impl(displayManager.getDisplays());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Display[] displayArr = new Display[0];
        if (Result.isFailure-impl(obj)) {
            obj = displayArr;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrDefault(...)");
        List listFilterNotNull = ArraysKt.filterNotNull((Object[]) obj);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : listFilterNotNull) {
            if (((Display) obj3).getDisplayId() != 0) {
                arrayList2.add(obj3);
            }
        }
        ArrayList<Display> arrayList3 = arrayList2;
        boolean z3 = arrayList3.size() == 1 && !arrayList.isEmpty();
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        for (Display display : arrayList3) {
            try {
                Result.Companion companion3 = Result.Companion;
                CastDisplayScanner castDisplayScanner2 = this;
                obj2 = Result.constructor-impl(display.getMode());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            Display.Mode mode = (Display.Mode) obj2;
            int physicalWidth = mode != null ? mode.getPhysicalWidth() : 0;
            int physicalHeight = mode != null ? mode.getPhysicalHeight() : 0;
            float refreshRate = mode != null ? mode.getRefreshRate() : 0.0f;
            int iFpOpDensityOf = fpOpDensityOf(display);
            List list2 = (List) map.get(Integer.valueOf(display.getDisplayId()));
            List list3 = list2;
            if (list3 != null && !list3.isEmpty()) {
                list = CollectionsKt.toList(list2);
            } else {
                if (z3) {
                    list = CollectionsKt.toList(arrayList);
                } else if (!arrayList.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                    z = false;
                    z2 = z;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    z = false;
                    z2 = true;
                }
                ArrayList arrayList5 = arrayList4;
                int displayId = display.getDisplayId();
                name = display.getName();
                if (name == null) {
                    name = "";
                }
                arrayList5.add(new CastDisplayInfo(displayId, name, physicalWidth, physicalHeight, iFpOpDensityOf, refreshRate, display.getFlags(), z, z2, listEmptyList));
            }
            listEmptyList = list;
            z = true;
            z2 = z;
            ArrayList arrayList6 = arrayList4;
            int displayId2 = display.getDisplayId();
            name = display.getName();
            if (name == null) {
                name = "";
            }
            arrayList6.add(new CastDisplayInfo(displayId2, name, physicalWidth, physicalHeight, iFpOpDensityOf, refreshRate, display.getFlags(), z, z2, listEmptyList));
        }
        ArrayList arrayList7 = arrayList4;
        if (arrayList7.size() > 1) {
            CollectionsKt.sortWith(arrayList7, new Comparator() { // from class: com.zcplay.ext.cast.CastDisplayScanner$scan$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((CastDisplayInfo) t).getId()), Integer.valueOf(((CastDisplayInfo) t2).getId()));
                }
            });
        }
        return arrayList7;
    }

    public final Display displayById(Context context, int displayId) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj2 = null;
        if (displayId <= 0) {
            return null;
        }
        Object systemService = context.getSystemService("display");
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        if (displayManager == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            CastDisplayScanner castDisplayScanner = this;
            obj = Result.constructor-impl(displayManager.getDisplays());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Display[] displayArr = new Display[0];
        if (Result.isFailure-impl(obj)) {
            obj = displayArr;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrDefault(...)");
        for (Object obj3 : (Object[]) obj) {
            Display display = (Display) obj3;
            if (display != null && display.getDisplayId() == displayId) {
                obj2 = obj3;
                break;
            }
        }
        return (Display) obj2;
    }

    public final int fpLocateSelectedPanelUid(List<CastDisplayInfo> list, int i) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "displays");
        if (list.isEmpty()) {
            return -1;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((CastDisplayInfo) next).getId() != i);
        CastDisplayInfo castDisplayInfo = (CastDisplayInfo) next;
        return castDisplayInfo != null ? castDisplayInfo.getId() : ((CastDisplayInfo) CollectionsKt.first(list)).getId();
    }

    private final int fpOpDensityOf(Display display) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            CastDisplayScanner castDisplayScanner = this;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);
            obj = Result.constructor-impl(Integer.valueOf(displayMetrics.densityDpi));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = 0;
        }
        return ((Number) obj).intValue();
    }

    private final void fpScanTapDevices(Context context, Map<Integer, List<String>> map, List<String> list) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object systemService = context.getSystemService("input");
        InputManager inputManager = systemService instanceof InputManager ? (InputManager) systemService : null;
        if (inputManager == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            CastDisplayScanner castDisplayScanner = this;
            Method method = InputDevice.class.getMethod("getAssociatedDisplayId", null);
            method.setAccessible(true);
            obj = Result.constructor-impl(method);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Method method2 = (Method) obj;
        try {
            Result.Companion companion3 = Result.Companion;
            CastDisplayScanner castDisplayScanner2 = this;
            obj2 = Result.constructor-impl(inputManager.getInputDeviceIds());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        int[] iArr = new int[0];
        if (Result.isFailure-impl(obj2)) {
            obj2 = iArr;
        }
        for (int i : (int[]) obj2) {
            try {
                Result.Companion companion5 = Result.Companion;
                CastDisplayScanner castDisplayScanner3 = this;
                obj3 = Result.constructor-impl(inputManager.getInputDevice(i));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            if (Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            InputDevice inputDevice = (InputDevice) obj3;
            if (inputDevice != null && (inputDevice.getSources() & 4098) != 0) {
                int iIntValue = -1;
                if (method2 != null) {
                    try {
                        Result.Companion companion7 = Result.Companion;
                        CastDisplayScanner castDisplayScanner4 = this;
                        Object objInvoke = method2.invoke(inputDevice, null);
                        obj4 = Result.constructor-impl(objInvoke instanceof Integer ? (Integer) objInvoke : null);
                    } catch (Throwable th4) {
                        Result.Companion companion8 = Result.Companion;
                        obj4 = Result.constructor-impl(ResultKt.createFailure(th4));
                    }
                    if (Result.isFailure-impl(obj4)) {
                        obj4 = null;
                    }
                    Integer num = (Integer) obj4;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                }
                String name = inputDevice.getName();
                if (name == null) {
                    name = "";
                }
                if (iIntValue < 0) {
                    list.add(name);
                } else {
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    ArrayList arrayList = map.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(numValueOf, arrayList);
                    }
                    arrayList.add(name);
                }
            }
        }
    }
}
