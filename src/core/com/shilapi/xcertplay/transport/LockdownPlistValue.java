package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownPlistChannel.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPlistValue;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Dictionary", "Text", "Integer", "Boolean", "Data", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Boolean;", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Data;", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Dictionary;", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Integer;", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Text;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LockdownPlistValue {
    public /* synthetic */ LockdownPlistValue(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: LockdownPlistChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Dictionary;", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue;", "entries", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/util/Map;)V", "getEntries", "()Ljava/util/Map;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Dictionary extends com.shilapi.xcertplay.transport.LockdownPlistValue {
        private final java.util.Map<java.lang.String, com.shilapi.xcertplay.transport.LockdownPlistValue> entries;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary copy$default(com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionary, java.util.Map map, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                map = dictionary.entries;
            }
            return dictionary.copy(map);
        }

        public final java.util.Map<java.lang.String, com.shilapi.xcertplay.transport.LockdownPlistValue> component1() {
            return this.entries;
        }

        public final com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary copy(java.util.Map<java.lang.String, ? extends com.shilapi.xcertplay.transport.LockdownPlistValue> entries) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entries, "entries");
            return new com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary(entries);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary) && kotlin.jvm.internal.Intrinsics.areEqual(this.entries, ((com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary) other).entries);
        }

        public int hashCode() {
            return this.entries.hashCode();
        }

        public java.lang.String toString() {
            return "Dictionary(entries=" + this.entries + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Dictionary(java.util.Map<java.lang.String, ? extends com.shilapi.xcertplay.transport.LockdownPlistValue> map) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "entries");
            this.entries = map;
        }

        public final java.util.Map<java.lang.String, com.shilapi.xcertplay.transport.LockdownPlistValue> getEntries() {
            return this.entries;
        }
    }

    private LockdownPlistValue() {
    }

    /* JADX INFO: compiled from: LockdownPlistChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Text;", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue;", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Text extends com.shilapi.xcertplay.transport.LockdownPlistValue {
        private final java.lang.String value;

        public static /* synthetic */ com.shilapi.xcertplay.transport.LockdownPlistValue.Text copy$default(com.shilapi.xcertplay.transport.LockdownPlistValue.Text text, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = text.value;
            }
            return text.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getValue() {
            return this.value;
        }

        public final com.shilapi.xcertplay.transport.LockdownPlistValue.Text copy(java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            return new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(value);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Text) && kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.shilapi.xcertplay.transport.LockdownPlistValue.Text) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public java.lang.String toString() {
            return "Text(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(java.lang.String str) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "value");
            this.value = str;
        }

        public final java.lang.String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: LockdownPlistChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Integer;", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue;", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(J)V", "getValue", "()J", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Integer extends com.shilapi.xcertplay.transport.LockdownPlistValue {
        private final long value;

        public static /* synthetic */ com.shilapi.xcertplay.transport.LockdownPlistValue.Integer copy$default(com.shilapi.xcertplay.transport.LockdownPlistValue.Integer integer, long j, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                j = integer.value;
            }
            return integer.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getValue() {
            return this.value;
        }

        public final com.shilapi.xcertplay.transport.LockdownPlistValue.Integer copy(long value) {
            return new com.shilapi.xcertplay.transport.LockdownPlistValue.Integer(value);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Integer) && this.value == ((com.shilapi.xcertplay.transport.LockdownPlistValue.Integer) other).value;
        }

        public int hashCode() {
            return java.lang.Long.hashCode(this.value);
        }

        public java.lang.String toString() {
            return "Integer(value=" + this.value + ")";
        }

        public Integer(long j) {
            super(null);
            this.value = j;
        }

        public final long getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: LockdownPlistChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Boolean;", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue;", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", "equals", "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Boolean extends com.shilapi.xcertplay.transport.LockdownPlistValue {
        private final boolean value;

        public static /* synthetic */ com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean copy$default(com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean r0, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                z = r0.value;
            }
            return r0.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean copy(boolean value) {
            return new com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean(value);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean) && this.value == ((com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean) other).value;
        }

        public int hashCode() {
            return java.lang.Boolean.hashCode(this.value);
        }

        public java.lang.String toString() {
            return "Boolean(value=" + this.value + ")";
        }

        public Boolean(boolean z) {
            super(null);
            this.value = z;
        }

        public final boolean getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: LockdownPlistChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Data;", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue;", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "([B)V", "value", "getBytes", "()[B", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Data extends com.shilapi.xcertplay.transport.LockdownPlistValue {
        private final byte[] value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Data(byte[] bArr) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
            byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.value = bArrCopyOf;
        }

        public final byte[] getBytes() {
            byte[] bArr = this.value;
            byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return bArrCopyOf;
        }
    }
}
