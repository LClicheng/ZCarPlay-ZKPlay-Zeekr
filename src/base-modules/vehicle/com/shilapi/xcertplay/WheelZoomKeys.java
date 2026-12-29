package com.shilapi.xcertplay;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0002\b\u000eJ\u0010\u0010\u000f\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0001JP\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0012\b\u0002\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u001aJ\"\u0010\u001b\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0006\u0010\u001c\u001a\u00020\u0005R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/WheelZoomKeys;", "", "<init>", "()V", "value", "", "zoomMode", "getZoomMode", "()Z", "route", "presses", "Lcom/shilapi/xcertplay/WheelKeyPresses;", "hasConsumedPress", "key", "hasConsumedPress$common", "updateEligibility", "onKey", "Lcom/shilapi/xcertplay/WheelZoomKeys$Action;", "role", "Lcom/shilapi/xcertplay/WheelZoomSettings$Role;", "down", "firstPress", "mapShown", "inCall", "physicalKey", "onFirstPress", "Lkotlin/Function0;", "decide", "timeOut", "Action", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WheelZoomKeys {
    private final WheelKeyPresses presses = new WheelKeyPresses();
    private Object route;
    private boolean zoomMode;

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/WheelZoomKeys$Action;", "", "<init>", "(Ljava/lang/String;I)V", "PASS", "CONSUME", "MODE_ON", "MODE_OFF", "ZOOM_IN", "ZOOM_OUT", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Action {
        PASS,
        CONSUME,
        MODE_ON,
        MODE_OFF,
        ZOOM_IN,
        ZOOM_OUT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: fpFetchZoomProfile, reason: from getter */
    public final boolean getZoomMode() {
        return this.zoomMode;
    }

    public final boolean hasConsumedPress$common(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.presses.hasConsumedPress(key);
    }

    public final boolean fpPatchEligibility(Object obj) {
        if (Intrinsics.areEqual(this.route, obj)) {
            return false;
        }
        this.route = obj;
        return timeOut();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Action onKey$default(WheelZoomKeys wheelZoomKeys, WheelZoomSettings.Role role, boolean z, boolean z2, boolean z3, boolean z4, Object obj, Function0 function0, int i, Object obj2) {
        if ((i & 32) != 0) {
            obj = role;
        }
        if ((i & 64) != 0) {
            function0 = null;
        }
        return wheelZoomKeys.onKey(role, z, z2, z3, z4, obj, function0);
    }

    public final Action onKey(final WheelZoomSettings.Role role, boolean down, boolean firstPress, final boolean mapShown, final boolean inCall, Object physicalKey, final Function0<? extends Action> onFirstPress) {
        if (!mapShown) {
            timeOut();
        }
        return this.presses.filter(physicalKey, down, firstPress, new Function0() { // from class: com.shilapi.xcertplay.WheelZoomKeys$$ExternalSyntheticLambda0
            public final Object invoke() {
                return WheelZoomKeys.onKey$lambda$0(onFirstPress, this, role, mapShown, inCall);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Action onKey$lambda$0(Function0 function0, WheelZoomKeys wheelZoomKeys, WheelZoomSettings.Role role, boolean z, boolean z2) {
        Action action;
        return (function0 == null || (action = (Action) function0.invoke()) == null) ? wheelZoomKeys.decide(role, z, z2) : action;
    }

    private final Action decide(WheelZoomSettings.Role role, boolean mapShown, boolean inCall) {
        if (role == null || !mapShown || inCall) {
            return Action.PASS;
        }
        if (role == WheelZoomSettings.Role.MODE) {
            boolean z = this.zoomMode;
            this.zoomMode = !z;
            return !z ? Action.MODE_ON : Action.MODE_OFF;
        }
        if (this.zoomMode && (role == WheelZoomSettings.Role.ZOOM_IN || role == WheelZoomSettings.Role.ZOOM_OUT)) {
            return role == WheelZoomSettings.Role.ZOOM_IN ? Action.ZOOM_IN : Action.ZOOM_OUT;
        }
        return Action.PASS;
    }

    public final boolean timeOut() {
        if (!this.zoomMode) {
            return false;
        }
        this.zoomMode = false;
        return true;
    }
}
