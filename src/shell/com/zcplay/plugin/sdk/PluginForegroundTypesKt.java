package com.zcplay.plugin.sdk;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PluginForegroundTypes.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0086\b¨\u0006\u0004"}, d2 = {"mergePluginForegroundTypes", "", "active", "requested", "plugin-sdk"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PluginForegroundTypesKt {
    public static final int mergePluginForegroundTypes(int i, int i2) {
        return (RangesKt.coerceAtLeast(i, 0) & 219) | i2;
    }
}
