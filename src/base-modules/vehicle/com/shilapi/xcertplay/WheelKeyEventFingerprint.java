package com.shilapi.xcertplay;

import android.view.KeyEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\b\u0018\u0000 $2\u00020\u0001:\u0001$B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/WheelKeyEventFingerprint;", "", "device", "", "code", "scan", "action", "repeat", "downTime", "", "eventTime", "<init>", "(IIIIIJJ)V", "getDevice", "()I", "getCode", "getScan", "getAction", "getRepeat", "getDownTime", "()J", "getEventTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
final /* data */ class WheelKeyEventFingerprint {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int action;
    private final int code;
    private final int device;
    private final long downTime;
    private final long eventTime;
    private final int repeat;
    private final int scan;

    public static /* synthetic */ WheelKeyEventFingerprint copy$default(WheelKeyEventFingerprint wheelKeyEventFingerprint, int i, int i2, int i3, int i4, int i5, long j, long j2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = wheelKeyEventFingerprint.device;
        }
        if ((i6 & 2) != 0) {
            i2 = wheelKeyEventFingerprint.code;
        }
        if ((i6 & 4) != 0) {
            i3 = wheelKeyEventFingerprint.scan;
        }
        if ((i6 & 8) != 0) {
            i4 = wheelKeyEventFingerprint.action;
        }
        if ((i6 & 16) != 0) {
            i5 = wheelKeyEventFingerprint.repeat;
        }
        if ((i6 & 32) != 0) {
            j = wheelKeyEventFingerprint.downTime;
        }
        if ((i6 & 64) != 0) {
            j2 = wheelKeyEventFingerprint.eventTime;
        }
        long j3 = j2;
        long j4 = j;
        int i7 = i5;
        int i8 = i3;
        return wheelKeyEventFingerprint.copy(i, i2, i8, i4, i7, j4, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getScan() {
        return this.scan;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRepeat() {
        return this.repeat;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getDownTime() {
        return this.downTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getEventTime() {
        return this.eventTime;
    }

    public final WheelKeyEventFingerprint copy(int device, int code, int scan, int action, int repeat, long downTime, long eventTime) {
        return new WheelKeyEventFingerprint(device, code, scan, action, repeat, downTime, eventTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WheelKeyEventFingerprint)) {
            return false;
        }
        WheelKeyEventFingerprint wheelKeyEventFingerprint = (WheelKeyEventFingerprint) other;
        return this.device == wheelKeyEventFingerprint.device && this.code == wheelKeyEventFingerprint.code && this.scan == wheelKeyEventFingerprint.scan && this.action == wheelKeyEventFingerprint.action && this.repeat == wheelKeyEventFingerprint.repeat && this.downTime == wheelKeyEventFingerprint.downTime && this.eventTime == wheelKeyEventFingerprint.eventTime;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.device) * 31) + Integer.hashCode(this.code)) * 31) + Integer.hashCode(this.scan)) * 31) + Integer.hashCode(this.action)) * 31) + Integer.hashCode(this.repeat)) * 31) + Long.hashCode(this.downTime)) * 31) + Long.hashCode(this.eventTime);
    }

    public String toString() {
        return "WheelKeyEventFingerprint(device=" + this.device + ", code=" + this.code + ", scan=" + this.scan + ", action=" + this.action + ", repeat=" + this.repeat + ", downTime=" + this.downTime + ", eventTime=" + this.eventTime + ")";
    }

    public WheelKeyEventFingerprint(int i, int i2, int i3, int i4, int i5, long j, long j2) {
        this.device = i;
        this.code = i2;
        this.scan = i3;
        this.action = i4;
        this.repeat = i5;
        this.downTime = j;
        this.eventTime = j2;
    }

    public final int getDevice() {
        return this.device;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getScan() {
        return this.scan;
    }

    public final int getAction() {
        return this.action;
    }

    public final int fpFetchRepeat() {
        return this.repeat;
    }

    public final long getDownTime() {
        return this.downTime;
    }

    public final long getEventTime() {
        return this.eventTime;
    }

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/WheelKeyEventFingerprint$Companion;", "", "<init>", "()V", "of", "Lcom/shilapi/xcertplay/WheelKeyEventFingerprint;", "event", "Landroid/view/KeyEvent;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WheelKeyEventFingerprint of(KeyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return new WheelKeyEventFingerprint(event.getDeviceId(), event.getKeyCode(), event.getScanCode(), event.getAction(), event.getRepeatCount(), event.getDownTime(), event.getEventTime());
        }
    }
}
