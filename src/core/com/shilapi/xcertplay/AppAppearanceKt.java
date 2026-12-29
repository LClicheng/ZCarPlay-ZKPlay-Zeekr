package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AppAppearance.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\f\u001a\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0000\u001a\u001d\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"resolveAppNight", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "appearance", "Lcom/shilapi/xcertplay/AppAppearance;", "carPlayMode", "Lcom/shilapi/xcertplay/CarPlayNightMode;", "schedule", "Lcom/shilapi/xcertplay/CarPlayNightSchedule;", "systemNight", "minuteOfDay", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hostNight", "(Lcom/shilapi/xcertplay/AppAppearance;Lcom/shilapi/xcertplay/CarPlayNightMode;Lcom/shilapi/xcertplay/CarPlayNightSchedule;ZILjava/lang/Boolean;)Z", "shouldDeferAppearanceRender", "windowKeyLearning", "serviceKeyLearning", "resolveAppNightNow", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/Boolean;)Z", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AppAppearanceKt {

    /* JADX INFO: compiled from: AppAppearance.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.CarPlayNightMode.values().length];
            try {
                iArr[com.shilapi.xcertplay.CarPlayNightMode.DAY.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.CarPlayNightMode.NIGHT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.CarPlayNightMode.SCHEDULE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.CarPlayNightMode.SYSTEM.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.shilapi.xcertplay.CarPlayNightMode.AMBIENT.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.shilapi.xcertplay.AppAppearance.values().length];
            try {
                iArr2[com.shilapi.xcertplay.AppAppearance.DARK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr2[com.shilapi.xcertplay.AppAppearance.LIGHT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr2[com.shilapi.xcertplay.AppAppearance.AUTO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final boolean fpShouldDeferLookPaint(boolean z, boolean z2) {
        return z || z2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean fpLocateClientDark(com.shilapi.xcertplay.AppAppearance appAppearance, com.shilapi.xcertplay.CarPlayNightMode carPlayNightMode, com.shilapi.xcertplay.CarPlayNightSchedule carPlayNightSchedule, boolean z, int i, java.lang.Boolean bool) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appAppearance, "appearance");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayNightMode, "carPlayMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayNightSchedule, "schedule");
        int i2 = com.shilapi.xcertplay.AppAppearanceKt.WhenMappings.$EnumSwitchMapping$1[appAppearance.ordinal()];
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        if (i2 != 3) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        int i3 = com.shilapi.xcertplay.AppAppearanceKt.WhenMappings.$EnumSwitchMapping$0[carPlayNightMode.ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 == 2) {
            return true;
        }
        if (i3 == 3) {
            return carPlayNightSchedule.isNight(i);
        }
        if (i3 == 4 || i3 == 5) {
            return z;
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    public static /* synthetic */ boolean resolveAppNightNow$default(android.content.Context context, java.lang.Boolean bool, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            bool = com.shilapi.xcertplay.AppAppearanceRuntime.INSTANCE.fpPeerDark();
        }
        return fpLocateClientDarkNow(context, bool);
    }

    public static final boolean fpLocateClientDarkNow(android.content.Context context, java.lang.Boolean bool) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "<this>");
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        return fpLocateClientDark(com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullClientLook(context), com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullAutoStreamDarkProfile(context), com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullAutoStreamDarkQueue(context), (context.getResources().getConfiguration().uiMode & 48) == 32, (calendar.get(11) * 60) + calendar.get(12), bool);
    }
}
