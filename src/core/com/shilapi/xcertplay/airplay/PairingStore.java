package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: PairingStore.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\u0006R\"\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\nj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/airplay/PairingStore;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onSave", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function2;)V", "entries", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "save", "identifier", "longTermPublicKey", "get", "clear", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PairingStore {
    private final java.util.HashMap<java.lang.String, byte[]> entries;
    private final kotlin.jvm.functions.Function2<java.lang.String, byte[], kotlin.Unit> onSave;

    /* JADX WARN: Illegal instructions before constructor call */
    public PairingStore() {
        kotlin.jvm.functions.Function2 function2 = null;
        this(function2, 1, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PairingStore(kotlin.jvm.functions.Function2<? super java.lang.String, ? super byte[], kotlin.Unit> function2) {
        this.onSave = function2;
        this.entries = new java.util.HashMap<>();
    }

    public /* synthetic */ PairingStore(kotlin.jvm.functions.Function2 function2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function2);
    }

    public final void save(java.lang.String identifier, byte[] longTermPublicKey) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identifier, "identifier");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(longTermPublicKey, "longTermPublicKey");
        byte[] bArrCopyOf = java.util.Arrays.copyOf(longTermPublicKey, longTermPublicKey.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        this.entries.put(identifier, bArrCopyOf);
        kotlin.jvm.functions.Function2<java.lang.String, byte[], kotlin.Unit> function2 = this.onSave;
        if (function2 != null) {
            function2.invoke(identifier, bArrCopyOf);
        }
    }

    public final byte[] get(java.lang.String identifier) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identifier, "identifier");
        byte[] bArr = this.entries.get(identifier);
        if (bArr == null) {
            return null;
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final void clear() {
        this.entries.clear();
    }
}
