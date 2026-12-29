package com.shilapi.xcertplay;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0001J.\u0010\t\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eJ\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/WheelKeyPresses;", "", "<init>", "()V", "consumed", "", "", "hasConsumedPress", "key", "filter", "Lcom/shilapi/xcertplay/WheelZoomKeys$Action;", "down", "firstPress", "decide", "Lkotlin/Function0;", "disposition", "consume", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WheelKeyPresses {
    private final Map<Object, Boolean> consumed = new LinkedHashMap();

    public final boolean hasConsumedPress(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.areEqual(this.consumed.get(key), true);
    }

    public final WheelZoomKeys.Action filter(Object key, boolean down, boolean firstPress, Function0<? extends WheelZoomKeys.Action> decide) {
        Intrinsics.checkNotNullParameter(decide, "decide");
        if (key == null) {
            return WheelZoomKeys.Action.PASS;
        }
        if (!down) {
            Boolean boolRemove = this.consumed.remove(key);
            return fpOpDisposition(boolRemove != null ? boolRemove.booleanValue() : false);
        }
        Boolean bool = this.consumed.get(key);
        if (bool != null) {
            return fpOpDisposition(bool.booleanValue());
        }
        if (!firstPress) {
            return WheelZoomKeys.Action.PASS;
        }
        WheelZoomKeys.Action action = (WheelZoomKeys.Action) decide.invoke();
        this.consumed.put(key, Boolean.valueOf(action != WheelZoomKeys.Action.PASS));
        return action;
    }

    private final WheelZoomKeys.Action fpOpDisposition(boolean z) {
        return z ? WheelZoomKeys.Action.CONSUME : WheelZoomKeys.Action.PASS;
    }
}
