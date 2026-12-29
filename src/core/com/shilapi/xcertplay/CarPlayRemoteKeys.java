package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayRemoteKeys.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J/\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0013H\u0000¢\u0006\u0002\b\u0015J2\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J2\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayRemoteKeys;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "WHEEL_STEP", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "HELD_REPEAT_INTERVAL", "isProtectedNavigationKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "keyCode", "fromExternalController", "event", "Landroid/view/KeyEvent;", "enabled", "dispatch", "controller", "Lcom/shilapi/xcertplay/orchestration/CarPlayController;", "dispatchToKnob", "sendKnob", "Lkotlin/Function2;", "Lcom/shilapi/xcertplay/airplay/AirPlayKnobState;", "dispatchToKnob$common", "dispatchWheel", "delta", "dispatchButton", "button", "Lcom/shilapi/xcertplay/CarPlayRemoteKeys$Button;", "Button", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayRemoteKeys {
    private static final int HELD_REPEAT_INTERVAL = 3;
    public static final com.shilapi.xcertplay.CarPlayRemoteKeys INSTANCE = new com.shilapi.xcertplay.CarPlayRemoteKeys();
    private static final int WHEEL_STEP = 1;

    public final boolean isProtectedNavigationKey(int keyCode) {
        if (keyCode == 3 || keyCode == 4 || keyCode == 96 || keyCode == 97 || keyCode == 126 || keyCode == 127 || keyCode == 166 || keyCode == 167 || keyCode == 223 || keyCode == 224) {
            return true;
        }
        switch (keyCode) {
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                return true;
            default:
                switch (keyCode) {
                    case 66:
                    case 79:
                    case 82:
                    case 109:
                    case com.shilapi.xcertplay.airplay.CarPlayDisplayScale.MAX_PERCENT /* 160 */:
                    case 164:
                    case 170:
                    case 172:
                    case 176:
                    case 178:
                    case 187:
                    case 219:
                    case 231:
                        return true;
                    default:
                        switch (keyCode) {
                            case 84:
                            case 85:
                            case 86:
                            case 87:
                            case 88:
                            case 89:
                            case 90:
                            case 91:
                                return true;
                            default:
                                switch (keyCode) {
                                    case 280:
                                    case 281:
                                    case 282:
                                    case 283:
                                        return true;
                                    default:
                                        return false;
                                }
                        }
                }
        }
    }

    private CarPlayRemoteKeys() {
    }

    public final boolean fpFromOuterCtl(android.view.KeyEvent keyEvent, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (!z || keyEvent.getDeviceId() == -1) {
            return false;
        }
        android.view.InputDevice device = keyEvent.getDevice();
        return device == null || !device.isVirtual();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dispatch$lambda$0(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.airplay.AirPlayKnobState airPlayKnobState, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayKnobState, "state");
        return carPlayController != null && carPlayController.sendKnob(airPlayKnobState, z);
    }

    public final boolean dispatch(android.view.KeyEvent event, final com.shilapi.xcertplay.orchestration.CarPlayController controller) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        return dispatchToKnob$common(event, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.CarPlayRemoteKeys$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayRemoteKeys.dispatch$lambda$0(controller, (com.shilapi.xcertplay.airplay.AirPlayKnobState) obj, ((java.lang.Boolean) obj2).booleanValue()));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final boolean dispatchToKnob$common(android.view.KeyEvent event, kotlin.jvm.functions.Function2<? super com.shilapi.xcertplay.airplay.AirPlayKnobState, ? super java.lang.Boolean, java.lang.Boolean> sendKnob) {
        java.lang.Integer num;
        com.shilapi.xcertplay.CarPlayRemoteKeys.Button button;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sendKnob, "sendKnob");
        int keyCode = event.getKeyCode();
        switch (keyCode) {
            case 19:
            case 21:
                num = -1;
                break;
            case 20:
            case 22:
                num = 1;
                break;
            default:
                switch (keyCode) {
                    case 280:
                    case 282:
                        num = -1;
                        break;
                    case 281:
                    case 283:
                        num = 1;
                        break;
                    default:
                        num = null;
                        break;
                }
                break;
        }
        if (num != null) {
            return fpRouteAxle(event, sendKnob, num.intValue());
        }
        int keyCode2 = event.getKeyCode();
        if (keyCode2 == 4) {
            button = com.shilapi.xcertplay.CarPlayRemoteKeys.Button.BACK;
        } else if (keyCode2 == 23 || keyCode2 == 66 || keyCode2 == 109 || keyCode2 == 160 || keyCode2 == 96) {
            button = com.shilapi.xcertplay.CarPlayRemoteKeys.Button.SELECT;
        } else {
            if (keyCode2 != 97) {
                return false;
            }
            button = com.shilapi.xcertplay.CarPlayRemoteKeys.Button.BACK;
        }
        return fpRouteCtrl(event, sendKnob, button);
    }

    private final boolean fpRouteAxle(android.view.KeyEvent keyEvent, kotlin.jvm.functions.Function2<? super com.shilapi.xcertplay.airplay.AirPlayKnobState, ? super java.lang.Boolean, java.lang.Boolean> function2, int i) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action == 1;
        }
        if (keyEvent.getRepeatCount() == 0 || keyEvent.getRepeatCount() % 3 == 0) {
            return ((java.lang.Boolean) function2.invoke(new com.shilapi.xcertplay.airplay.AirPlayKnobState(false, false, false, 0, 0, i, 31, null), true)).booleanValue();
        }
        return true;
    }

    private final boolean fpRouteCtrl(android.view.KeyEvent keyEvent, kotlin.jvm.functions.Function2<? super com.shilapi.xcertplay.airplay.AirPlayKnobState, ? super java.lang.Boolean, java.lang.Boolean> function2, com.shilapi.xcertplay.CarPlayRemoteKeys.Button button) {
        int action = keyEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                return false;
            }
            return ((java.lang.Boolean) function2.invoke(new com.shilapi.xcertplay.airplay.AirPlayKnobState(false, false, false, 0, 0, 0, 63, null), false)).booleanValue();
        }
        if (keyEvent.getRepeatCount() == 0) {
            return ((java.lang.Boolean) function2.invoke(button.state(true), false)).booleanValue();
        }
        return true;
    }

    /* JADX INFO: compiled from: CarPlayRemoteKeys.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayRemoteKeys$Button;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "SELECT", "BACK", "state", "Lcom/shilapi/xcertplay/airplay/AirPlayKnobState;", "down", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum Button {
        SELECT,
        BACK;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        /* JADX INFO: compiled from: CarPlayRemoteKeys.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.shilapi.xcertplay.CarPlayRemoteKeys.Button.values().length];
                try {
                    iArr[com.shilapi.xcertplay.CarPlayRemoteKeys.Button.SELECT.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[com.shilapi.xcertplay.CarPlayRemoteKeys.Button.BACK.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.CarPlayRemoteKeys.Button> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final com.shilapi.xcertplay.airplay.AirPlayKnobState state(boolean down) throws kotlin.NoWhenBranchMatchedException {
            int i = com.shilapi.xcertplay.CarPlayRemoteKeys.Button.WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return new com.shilapi.xcertplay.airplay.AirPlayKnobState(down, false, false, 0, 0, 0, 62, null);
            }
            if (i != 2) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            return new com.shilapi.xcertplay.airplay.AirPlayKnobState(false, false, down, 0, 0, 0, 59, null);
        }
    }
}
