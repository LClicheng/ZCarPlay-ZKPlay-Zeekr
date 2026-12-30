package com.zcplay.ext.cast;

import java.text.Collator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/zcplay/ext/cast/CastAppCatalog;", "", "<init>", "()V", "scan", "", "Lcom/zcplay/ext/cast/CastAppEntry;", "context", "Landroid/content/Context;", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastAppCatalog {
    public static final CastAppCatalog INSTANCE = new CastAppCatalog();

    private CastAppCatalog() {
    }

    public final java.util.List<com.zcplay.ext.cast.CastAppEntry> scan(android.content.Context r15) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zcplay.ext.cast.CastAppCatalog.scan(android.content.Context):java.util.List");
    }

    public static final int scan$lambda$6(Collator collator, CastAppEntry castAppEntry, CastAppEntry castAppEntry2) {
        return collator.compare(castAppEntry.getLabel(), castAppEntry2.getLabel());
    }

    public static final int scan$lambda$7(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }
}
