package com.shilapi.xcertplay;

import android.view.InputDevice;
import android.view.KeyEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u0006H\u0016J\u0006\u0010\u000f\u001a\u00020\u0006J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/WheelKey;", "", "code", "", "scan", "device", "", "<init>", "(IILjava/lang/String;)V", "getCode", "()I", "getScan", "getDevice", "()Ljava/lang/String;", "toString", "encode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WheelKey {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int code;
    private final String device;
    private final int scan;

    public static /* synthetic */ WheelKey copy$default(WheelKey wheelKey, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = wheelKey.code;
        }
        if ((i3 & 2) != 0) {
            i2 = wheelKey.scan;
        }
        if ((i3 & 4) != 0) {
            str = wheelKey.device;
        }
        return wheelKey.copy(i, i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getScan() {
        return this.scan;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDevice() {
        return this.device;
    }

    public final WheelKey copy(int code, int scan, String device) {
        Intrinsics.checkNotNullParameter(device, "device");
        return new WheelKey(code, scan, device);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WheelKey)) {
            return false;
        }
        WheelKey wheelKey = (WheelKey) other;
        return this.code == wheelKey.code && this.scan == wheelKey.scan && Intrinsics.areEqual(this.device, wheelKey.device);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.code) * 31) + Integer.hashCode(this.scan)) * 31) + this.device.hashCode();
    }

    public WheelKey(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "device");
        this.code = i;
        this.scan = i2;
        this.device = str;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getDevice() {
        return this.device;
    }

    public final int getScan() {
        return this.scan;
    }

    public String toString() {
        return this.code + "/" + this.scan;
    }

    public final String encode() {
        return this.code + "|" + this.scan + "|" + this.device;
    }

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/WheelKey$Companion;", "", "<init>", "()V", "of", "Lcom/shilapi/xcertplay/WheelKey;", "event", "Landroid/view/KeyEvent;", "decode", "text", "", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WheelKey of(KeyEvent event) {
            Object obj;
            Intrinsics.checkNotNullParameter(event, "event");
            int keyCode = event.getKeyCode();
            int scanCode = event.getScanCode();
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                InputDevice device = InputDevice.getDevice(event.getDeviceId());
                obj = Result.constructor-impl(device != null ? device.getName() : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            String str = (String) (Result.isFailure-impl(obj) ? null : obj);
            if (str == null) {
                str = "?";
            }
            return new WheelKey(keyCode, scanCode, str);
        }

        public final WheelKey decode(String text) {
            List listSplit$default;
            Integer intOrNull;
            if (text != null && (listSplit$default = StringsKt.split$default(text, new char[]{'|'}, false, 3, 2, (Object) null)) != null) {
                if (listSplit$default.size() != 3) {
                    listSplit$default = null;
                }
                if (listSplit$default != null && (intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(0))) != null) {
                    int iIntValue = intOrNull.intValue();
                    Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default.get(1));
                    if (intOrNull2 != null) {
                        return new WheelKey(iIntValue, intOrNull2.intValue(), (String) listSplit$default.get(2));
                    }
                }
            }
            return null;
        }
    }
}
