package com.zcplay.ext.blindspot;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotCameraController.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\fJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\fJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotDeviceScanner;", "", "<init>", "()V", "cachedCameras", "", "Lcom/zcplay/ext/blindspot/BlindSpotCameraOption;", "cachedDisplays", "Lcom/zcplay/ext/blindspot/BlindSpotDisplayOption;", "invalidateCache", "", "hasCameraPermission", "", "context", "Landroid/content/Context;", "listCameras", "forceRefresh", "listSecondaryDisplays", "displayById", "Landroid/view/Display;", "displayId", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotDeviceScanner {
    public static final BlindSpotDeviceScanner INSTANCE = new BlindSpotDeviceScanner();
    private static volatile List<BlindSpotCameraOption> cachedCameras;
    private static volatile List<BlindSpotDisplayOption> cachedDisplays;

    private BlindSpotDeviceScanner() {
    }

    public final void invalidateCache() {
        cachedCameras = null;
        cachedDisplays = null;
    }

    public final boolean hasCameraPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.checkSelfPermission("android.permission.CAMERA") == 0;
    }

    public static /* synthetic */ List listCameras$default(BlindSpotDeviceScanner blindSpotDeviceScanner, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return blindSpotDeviceScanner.listCameras(context, z);
    }

    public final List<BlindSpotCameraOption> listCameras(Context context, boolean forceRefresh) {
        Object obj;
        Object obj2;
        BlindSpotCameraFacing blindSpotCameraFacing;
        Object obj3;
        StreamConfigurationMap streamConfigurationMap;
        List<BlindSpotCameraOption> list;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!forceRefresh && (list = cachedCameras) != null) {
            return list;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotDeviceScanner blindSpotDeviceScanner = this;
            Object systemService = context.getApplicationContext().getSystemService("camera");
            CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
            if (cameraManager == null) {
                return CollectionsKt.emptyList();
            }
            String[] cameraIdList = cameraManager.getCameraIdList();
            Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
            ArrayList arrayList = new ArrayList();
            for (String str : cameraIdList) {
                String str2 = str;
                if (!Intrinsics.areEqual(str2, "0") && !Intrinsics.areEqual(str2, "1")) {
                    arrayList.add(str);
                }
            }
            ArrayList<String> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (String str3 : arrayList2) {
                try {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(cameraManager.getCameraCharacteristics(str3));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                CameraCharacteristics cameraCharacteristics = (CameraCharacteristics) obj2;
                Integer num = cameraCharacteristics != null ? (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING) : null;
                if (num != null && num.intValue() == 0) {
                    blindSpotCameraFacing = BlindSpotCameraFacing.BACK;
                } else if (num != null && num.intValue() == 1) {
                    blindSpotCameraFacing = BlindSpotCameraFacing.FRONT;
                } else {
                    blindSpotCameraFacing = (num != null && num.intValue() == 2) ? BlindSpotCameraFacing.EXTERNAL : BlindSpotCameraFacing.UNKNOWN;
                }
                try {
                    Result.Companion companion4 = Result.Companion;
                    Size[] outputSizes = (cameraCharacteristics == null || (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) == null) ? null : streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                    if (outputSizes == null) {
                        outputSizes = new Size[0];
                    }
                    ArrayList arrayList4 = new ArrayList(outputSizes.length);
                    for (Size size : outputSizes) {
                        arrayList4.add(TuplesKt.to(Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight())));
                    }
                    obj3 = Result.constructor-impl(arrayList4);
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                List listEmptyList = CollectionsKt.emptyList();
                if (Result.isFailure-impl(obj3)) {
                    obj3 = listEmptyList;
                }
                Pair<Boolean, BlindSpotCameraRole> pairFpClassifySideZoneLensRole = BlindSpotCameraControllerKt.fpClassifySideZoneLensRole(blindSpotCameraFacing, (List) obj3);
                boolean zBooleanValue = ((Boolean) pairFpClassifySideZoneLensRole.component1()).booleanValue();
                BlindSpotCameraRole blindSpotCameraRole = (BlindSpotCameraRole) pairFpClassifySideZoneLensRole.component2();
                Intrinsics.checkNotNull(str3);
                arrayList3.add(new BlindSpotCameraOption(str3, blindSpotCameraFacing, zBooleanValue, blindSpotCameraRole));
            }
            obj = Result.constructor-impl(arrayList3);
            List listEmptyList2 = CollectionsKt.emptyList();
            if (Result.isFailure-impl(obj)) {
                obj = listEmptyList2;
            }
            List<BlindSpotCameraOption> list2 = (List) obj;
            if (!list2.isEmpty()) {
                cachedCameras = list2;
            }
            return list2;
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
    }

    public static /* synthetic */ List listSecondaryDisplays$default(BlindSpotDeviceScanner blindSpotDeviceScanner, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return blindSpotDeviceScanner.listSecondaryDisplays(context, z);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b7 A[Catch: all -> 0x00ec, TryCatch #1 {all -> 0x00ec, blocks: (B:7:0x000c, B:9:0x0020, B:12:0x0026, B:14:0x002b, B:16:0x0042, B:18:0x004d, B:19:0x0050, B:20:0x0053, B:21:0x0075, B:23:0x007b, B:28:0x0097, B:31:0x009e, B:33:0x00aa, B:40:0x00ce, B:43:0x00d6, B:45:0x00dc, B:38:0x00b7, B:27:0x008d, B:46:0x00e5, B:24:0x0081), top: B:57:0x000c, inners: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00b7, please report this as an issue */
    public final List<BlindSpotDisplayOption> listSecondaryDisplays(Context context, boolean forceRefresh) {
        Object obj;
        Object obj2;
        List<BlindSpotDisplayOption> list;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!forceRefresh && (list = cachedDisplays) != null) {
            return list;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotDeviceScanner blindSpotDeviceScanner = this;
            Object systemService = context.getApplicationContext().getSystemService("display");
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager == null) {
                return CollectionsKt.emptyList();
            }
            Display[] displays = displayManager.getDisplays();
            Intrinsics.checkNotNullExpressionValue(displays, "getDisplays(...)");
            ArrayList arrayList = new ArrayList();
            for (Display display : displays) {
                if (display.getDisplayId() != 0) {
                    arrayList.add(display);
                }
            }
            List<Display> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.zcplay.ext.blindspot.BlindSpotDeviceScanner$listSecondaryDisplays$lambda$13$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((Display) t).getDisplayId()), Integer.valueOf(((Display) t2).getDisplayId()));
                }
            });
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            for (Display display2 : listSortedWith) {
                try {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(display2.getMode());
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                Display.Mode mode = (Display.Mode) obj2;
                int displayId = display2.getDisplayId();
                String name = display2.getName();
                if (name == null) {
                    name = "Display #" + display2.getDisplayId();
                } else {
                    if (StringsKt.isBlank(name)) {
                        name = null;
                    }
                    if (name == null) {
                        name = "Display #" + display2.getDisplayId();
                    }
                }
                arrayList2.add(new BlindSpotDisplayOption(displayId, name, mode != null ? mode.getPhysicalWidth() : 0, mode != null ? mode.getPhysicalHeight() : 0));
            }
            obj = Result.constructor-impl(arrayList2);
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.isFailure-impl(obj)) {
                obj = listEmptyList;
            }
            List<BlindSpotDisplayOption> list2 = (List) obj;
            cachedDisplays = list2;
            return list2;
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    public final Display displayById(Context context, int displayId) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotDeviceScanner blindSpotDeviceScanner = this;
            Object systemService = context.getApplicationContext().getSystemService("display");
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager == null) {
                return null;
            }
            obj = Result.constructor-impl(displayManager.getDisplay(displayId));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (Display) (Result.isFailure-impl(obj) ? null : obj);
    }
}
