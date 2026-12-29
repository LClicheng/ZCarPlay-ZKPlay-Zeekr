package com.shilapi.xcertplay;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0001J \u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0005R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/WheelJoystick;", "", "<init>", "()V", "value", "", "on", "getOn", "()Z", "session", "updateSession", "onKey", "Lcom/shilapi/xcertplay/WheelJoystick$Action;", "role", "Lcom/shilapi/xcertplay/WheelZoomSettings$Role;", "inCall", "end", "Action", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WheelJoystick {
    private boolean on;
    private Object session;

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/WheelJoystick$Action;", "", "<init>", "(Ljava/lang/String;I)V", "PASS", "ON", "OFF", "PREVIOUS", "NEXT", "SELECT", "BACK", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Action {
        PASS,
        ON,
        OFF,
        PREVIOUS,
        NEXT,
        SELECT,
        BACK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WheelZoomSettings.Role.values().length];
            try {
                iArr[WheelZoomSettings.Role.PREVIOUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WheelZoomSettings.Role.ZOOM_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WheelZoomSettings.Role.NEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WheelZoomSettings.Role.ZOOM_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WheelZoomSettings.Role.SELECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WheelZoomSettings.Role.MODE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WheelZoomSettings.Role.JOYSTICK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[WheelZoomSettings.Role.SIRI.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[WheelZoomSettings.Role.MEDIA_PLAY_PAUSE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: fpFetchOn, reason: from getter */
    public final boolean getOn() {
        return this.on;
    }

    public final boolean fpPatchSess(Object obj) {
        if (this.session == obj) {
            return false;
        }
        this.session = obj;
        return end();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Action onKey(WheelZoomSettings.Role role, boolean session, boolean inCall) throws NoWhenBranchMatchedException {
        if (role == null || inCall) {
            return Action.PASS;
        }
        if (!session) {
            this.on = false;
            return Action.PASS;
        }
        if (role == WheelZoomSettings.Role.JOYSTICK) {
            boolean z = this.on;
            this.on = !z;
            return !z ? Action.ON : Action.OFF;
        }
        if (!this.on) {
            return Action.PASS;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[role.ordinal()]) {
            case 1:
            case 2:
                return Action.PREVIOUS;
            case 3:
            case 4:
                return Action.NEXT;
            case 5:
                return Action.SELECT;
            case 6:
                return Action.BACK;
            case 7:
            case 8:
            case 9:
                return Action.PASS;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean end() {
        if (!this.on) {
            return false;
        }
        this.on = false;
        return true;
    }
}
