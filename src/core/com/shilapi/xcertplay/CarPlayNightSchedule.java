package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayNightMode.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayNightSchedule;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "startMinute", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "endMinute", "<init>", "(II)V", "getStartMinute", "()I", "getEndMinute", "isNight", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "minuteOfDay", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarPlayNightSchedule {
    private final int endMinute;
    private final int startMinute;

    /* JADX WARN: Illegal instructions before constructor call */
    public CarPlayNightSchedule() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ com.shilapi.xcertplay.CarPlayNightSchedule copy$default(com.shilapi.xcertplay.CarPlayNightSchedule carPlayNightSchedule, int i, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            i = carPlayNightSchedule.startMinute;
        }
        if ((i3 & 2) != 0) {
            i2 = carPlayNightSchedule.endMinute;
        }
        return carPlayNightSchedule.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStartMinute() {
        return this.startMinute;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEndMinute() {
        return this.endMinute;
    }

    public final com.shilapi.xcertplay.CarPlayNightSchedule copy(int startMinute, int endMinute) {
        return new com.shilapi.xcertplay.CarPlayNightSchedule(startMinute, endMinute);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.CarPlayNightSchedule)) {
            return false;
        }
        com.shilapi.xcertplay.CarPlayNightSchedule carPlayNightSchedule = (com.shilapi.xcertplay.CarPlayNightSchedule) other;
        return this.startMinute == carPlayNightSchedule.startMinute && this.endMinute == carPlayNightSchedule.endMinute;
    }

    public int hashCode() {
        return (java.lang.Integer.hashCode(this.startMinute) * 31) + java.lang.Integer.hashCode(this.endMinute);
    }

    public java.lang.String toString() {
        return "CarPlayNightSchedule(startMinute=" + this.startMinute + ", endMinute=" + this.endMinute + ")";
    }

    public CarPlayNightSchedule(int i, int i2) {
        this.startMinute = i;
        this.endMinute = i2;
        if (i < 0 || i >= 1440 || i2 < 0 || i2 >= 1440) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ CarPlayNightSchedule(int i, int i2, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1080 : i, (i3 & 2) != 0 ? 360 : i2);
    }

    public final int fpFetchEndMinute() {
        return this.endMinute;
    }

    public final int fpFetchLaunchMinute() {
        return this.startMinute;
    }

    public final boolean isNight(int minuteOfDay) {
        int i = this.startMinute;
        int i2 = this.endMinute;
        if (i == i2) {
            return false;
        }
        if (i < i2) {
            return minuteOfDay < i2 && i <= minuteOfDay;
        }
        return minuteOfDay >= i || minuteOfDay < i2;
    }
}
