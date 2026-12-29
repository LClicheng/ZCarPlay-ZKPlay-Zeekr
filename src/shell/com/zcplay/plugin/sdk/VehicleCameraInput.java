package com.zcplay.plugin.sdk;

import android.view.Surface;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J6\u0010\u0005\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\fH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/VehicleCameraInput;", "", "cameraIds", "", "", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "cameraId", "destination", "Landroid/view/Surface;", "onError", "Lkotlin/Function1;", "", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VehicleCameraInput {
    List<String> cameraIds();

    AutoCloseable open(String cameraId, Surface destination, Function1<? super String, Unit> onError);

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ AutoCloseable open$default(VehicleCameraInput vehicleCameraInput, String str, Surface surface, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: open");
        }
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.zcplay.plugin.sdk.VehicleCameraInput$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VehicleCameraInput.open$lambda$0((String) obj2);
                }
            };
        }
        return vehicleCameraInput.open(str, surface, function1);
    }

    static Unit open$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
