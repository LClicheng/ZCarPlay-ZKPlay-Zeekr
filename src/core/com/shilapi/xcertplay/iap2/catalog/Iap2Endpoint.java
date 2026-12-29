package com.shilapi.xcertplay.iap2.catalog;

/* JADX INFO: compiled from: Iap2Endpoint.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/iap2/catalog/Iap2Endpoint;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "feature", "direction", "Lcom/shilapi/xcertplay/iap2/catalog/Iap2Direction;", "confidence", "Lcom/shilapi/xcertplay/iap2/catalog/Iap2Confidence;", "fields", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/iap2/catalog/Iap2FieldSpec;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/iap2/catalog/Iap2Direction;Lcom/shilapi/xcertplay/iap2/catalog/Iap2Confidence;Ljava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getFeature", "getDirection", "()Lcom/shilapi/xcertplay/iap2/catalog/Iap2Direction;", "getConfidence", "()Lcom/shilapi/xcertplay/iap2/catalog/Iap2Confidence;", "getFields", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Iap2Endpoint {
    private final com.shilapi.xcertplay.iap2.catalog.Iap2Confidence confidence;
    private final com.shilapi.xcertplay.iap2.catalog.Iap2Direction direction;
    private final java.lang.String feature;
    private final java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec> fields;
    private final int id;
    private final java.lang.String name;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint copy$default(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2Endpoint, int i, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.iap2.catalog.Iap2Direction iap2Direction, com.shilapi.xcertplay.iap2.catalog.Iap2Confidence iap2Confidence, java.util.List list, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = iap2Endpoint.id;
        }
        if ((i2 & 2) != 0) {
            str = iap2Endpoint.name;
        }
        if ((i2 & 4) != 0) {
            str2 = iap2Endpoint.feature;
        }
        if ((i2 & 8) != 0) {
            iap2Direction = iap2Endpoint.direction;
        }
        if ((i2 & 16) != 0) {
            iap2Confidence = iap2Endpoint.confidence;
        }
        if ((i2 & 32) != 0) {
            list = iap2Endpoint.fields;
        }
        com.shilapi.xcertplay.iap2.catalog.Iap2Confidence iap2Confidence2 = iap2Confidence;
        java.util.List list2 = list;
        return iap2Endpoint.copy(i, str, str2, iap2Direction, iap2Confidence2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getFeature() {
        return this.feature;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final com.shilapi.xcertplay.iap2.catalog.Iap2Direction getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final com.shilapi.xcertplay.iap2.catalog.Iap2Confidence getConfidence() {
        return this.confidence;
    }

    public final java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec> component6() {
        return this.fields;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint copy(int id, java.lang.String name, java.lang.String feature, com.shilapi.xcertplay.iap2.catalog.Iap2Direction direction, com.shilapi.xcertplay.iap2.catalog.Iap2Confidence confidence, java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec> fields) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(feature, "feature");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(direction, "direction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(confidence, "confidence");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fields, "fields");
        return new com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint(id, name, feature, direction, confidence, fields);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint)) {
            return false;
        }
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2Endpoint = (com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint) other;
        return this.id == iap2Endpoint.id && kotlin.jvm.internal.Intrinsics.areEqual(this.name, iap2Endpoint.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.feature, iap2Endpoint.feature) && this.direction == iap2Endpoint.direction && this.confidence == iap2Endpoint.confidence && kotlin.jvm.internal.Intrinsics.areEqual(this.fields, iap2Endpoint.fields);
    }

    public int hashCode() {
        return (((((((((java.lang.Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.feature.hashCode()) * 31) + this.direction.hashCode()) * 31) + this.confidence.hashCode()) * 31) + this.fields.hashCode();
    }

    public java.lang.String toString() {
        return "Iap2Endpoint(id=" + this.id + ", name=" + this.name + ", feature=" + this.feature + ", direction=" + this.direction + ", confidence=" + this.confidence + ", fields=" + this.fields + ")";
    }

    public Iap2Endpoint(int i, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.iap2.catalog.Iap2Direction iap2Direction, com.shilapi.xcertplay.iap2.catalog.Iap2Confidence iap2Confidence, java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "feature");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Direction, "direction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Confidence, "confidence");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "fields");
        this.id = i;
        this.name = str;
        this.feature = str2;
        this.direction = iap2Direction;
        this.confidence = iap2Confidence;
        this.fields = list;
    }

    public final int getId() {
        return this.id;
    }

    public final java.lang.String getName() {
        return this.name;
    }

    public final java.lang.String getFeature() {
        return this.feature;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Direction getDirection() {
        return this.direction;
    }

    public /* synthetic */ Iap2Endpoint(int i, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.iap2.catalog.Iap2Direction iap2Direction, com.shilapi.xcertplay.iap2.catalog.Iap2Confidence iap2Confidence, java.util.List list, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, iap2Direction, (i2 & 16) != 0 ? com.shilapi.xcertplay.iap2.catalog.Iap2Confidence.HIGH : iap2Confidence, (i2 & 32) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list);
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Confidence getConfidence() {
        return this.confidence;
    }

    public final java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec> getFields() {
        return this.fields;
    }
}
