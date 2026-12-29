package com.shilapi.xcertplay;

/* JADX INFO: compiled from: GeelyClusterDisplay.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005J&\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tJ\u001e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tJ7\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/GeelyClusterDisplay;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEVICE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PRODUCT", "MODEL", "STREAM_WIDTH", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "STREAM_HEIGHT", "supported", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "device", "product", "model", "matches", com.shilapi.xcertplay.MapEmbedService.KEY_DISPLAY_ID, com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "flags", "display", "Landroid/view/Display;", "streamConfig", "Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", "content", "Lcom/shilapi/xcertplay/airplay/CarPlayClusterDisplay$Content;", "safeAreaRect", "Lcom/shilapi/xcertplay/airplay/SafeAreaRect;", "markerXPercent", "markerYPercent", "(Lcom/shilapi/xcertplay/airplay/CarPlayClusterDisplay$Content;Lcom/shilapi/xcertplay/airplay/SafeAreaRect;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeelyClusterDisplay {
    private static final java.lang.String DEVICE = "msmnile_gvmq";
    public static final com.shilapi.xcertplay.GeelyClusterDisplay INSTANCE = new com.shilapi.xcertplay.GeelyClusterDisplay();
    private static final java.lang.String MODEL = "CS11_A4";
    private static final java.lang.String PRODUCT = "geely_fx11";
    public static final int STREAM_HEIGHT = 720;
    public static final int STREAM_WIDTH = 1920;

    public final boolean matches(int displayId, int width, int height, int flags) {
        return displayId != 0 && (flags & 8) != 0 && width == 1920 && height == 720;
    }

    private GeelyClusterDisplay() {
    }

    public static /* synthetic */ boolean supported$default(com.shilapi.xcertplay.GeelyClusterDisplay geelyClusterDisplay, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = android.os.Build.DEVICE;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "DEVICE");
        }
        if ((i & 2) != 0) {
            str2 = android.os.Build.PRODUCT;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "PRODUCT");
        }
        if ((i & 4) != 0) {
            str3 = android.os.Build.MODEL;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str3, "MODEL");
        }
        return geelyClusterDisplay.supported(str, str2, str3);
    }

    public final boolean supported(java.lang.String device, java.lang.String product, java.lang.String model) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(product, "product");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(model, "model");
        return kotlin.text.StringsKt.equals(device, DEVICE, true) && kotlin.text.StringsKt.equals(product, PRODUCT, true) && kotlin.text.StringsKt.equals(model, MODEL, true);
    }

    public final boolean matches(android.view.Display display, int width, int height) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display, "display");
        return matches(display.getDisplayId(), width, height, display.getFlags());
    }

    public static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayDisplayConfig streamConfig$default(com.shilapi.xcertplay.GeelyClusterDisplay geelyClusterDisplay, com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content content, com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect, java.lang.Integer num, java.lang.Integer num2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            safeAreaRect = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        return geelyClusterDisplay.fpStreamSpec(content, safeAreaRect, num, num2);
    }

    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig fpStreamSpec(com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content content, com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect, java.lang.Integer num, java.lang.Integer num2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
        com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfigConfig$default = com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.config$default(com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.INSTANCE, STREAM_WIDTH, 720, 100, 0, 0, content, num, num2, null, com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK, null);
        return safeAreaRect == null ? airPlayDisplayConfigConfig$default : com.shilapi.xcertplay.airplay.AirPlayDisplayConfig.copy$default(airPlayDisplayConfigConfig$default, 0, 0, null, null, 0, 0, null, com.shilapi.xcertplay.airplay.AirPlaySafeArea.INSTANCE.fpOpToInsets(safeAreaRect, STREAM_WIDTH, 720, STREAM_WIDTH, 720), null, null, null, null, 0, null, false, false, 65407, null);
    }
}
