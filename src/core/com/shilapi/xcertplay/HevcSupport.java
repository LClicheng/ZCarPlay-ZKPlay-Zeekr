package com.shilapi.xcertplay;

/* JADX INFO: compiled from: HevcSupport.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/HevcSupport;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "usable", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "requested", "softwareChosen", "decoders", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/HevcSupport$Decoder;", "Decoder", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HevcSupport {
    public static final com.shilapi.xcertplay.HevcSupport INSTANCE = new com.shilapi.xcertplay.HevcSupport();

    /* JADX INFO: compiled from: HevcSupport.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/HevcSupport$Decoder;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hardware", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getHardware", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Decoder {
        private final boolean hardware;
        private final java.lang.String name;

        public static /* synthetic */ com.shilapi.xcertplay.HevcSupport.Decoder copy$default(com.shilapi.xcertplay.HevcSupport.Decoder decoder, java.lang.String str, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = decoder.name;
            }
            if ((i & 2) != 0) {
                z = decoder.hardware;
            }
            return decoder.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHardware() {
            return this.hardware;
        }

        public final com.shilapi.xcertplay.HevcSupport.Decoder copy(java.lang.String name, boolean hardware) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            return new com.shilapi.xcertplay.HevcSupport.Decoder(name, hardware);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.HevcSupport.Decoder)) {
                return false;
            }
            com.shilapi.xcertplay.HevcSupport.Decoder decoder = (com.shilapi.xcertplay.HevcSupport.Decoder) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.name, decoder.name) && this.hardware == decoder.hardware;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + java.lang.Boolean.hashCode(this.hardware);
        }

        public java.lang.String toString() {
            return "Decoder(name=" + this.name + ", hardware=" + this.hardware + ")";
        }

        public Decoder(java.lang.String str, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
            this.name = str;
            this.hardware = z;
        }

        public final boolean getHardware() {
            return this.hardware;
        }

        public final java.lang.String getName() {
            return this.name;
        }
    }

    private HevcSupport() {
    }

    public final boolean usable(boolean requested, boolean softwareChosen, java.util.List<com.shilapi.xcertplay.HevcSupport.Decoder> decoders) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(decoders, "decoders");
        if (!requested) {
            return false;
        }
        java.util.List<com.shilapi.xcertplay.HevcSupport.Decoder> list = decoders;
        if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
            java.util.Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((com.shilapi.xcertplay.HevcSupport.Decoder) it.next()).getHardware()) {
                    return true;
                }
            }
        }
        return softwareChosen && !decoders.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    public final java.util.List<com.shilapi.xcertplay.HevcSupport.Decoder> decoders() {
        java.lang.Object obj;
        boolean zIsHardwareAccelerated;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.HevcSupport hevcSupport = this;
            android.media.MediaCodecInfo[] codecInfos = new android.media.MediaCodecList(0).getCodecInfos();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (android.media.MediaCodecInfo mediaCodecInfo : codecInfos) {
                android.media.MediaCodecInfo mediaCodecInfo2 = mediaCodecInfo;
                if (!mediaCodecInfo2.isEncoder()) {
                    java.lang.String[] supportedTypes = mediaCodecInfo2.getSupportedTypes();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                    for (java.lang.String str : supportedTypes) {
                        if (kotlin.text.StringsKt.equals(str, "video/hevc", true)) {
                            arrayList.add(mediaCodecInfo);
                            break;
                        }
                    }
                }
            }
            java.util.ArrayList<android.media.MediaCodecInfo> arrayList2 = arrayList;
            java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (android.media.MediaCodecInfo mediaCodecInfo3 : arrayList2) {
                java.lang.String name = mediaCodecInfo3.getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (android.os.Build.VERSION.SDK_INT >= 29) {
                    zIsHardwareAccelerated = mediaCodecInfo3.isHardwareAccelerated();
                } else {
                    java.lang.String name2 = mediaCodecInfo3.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (kotlin.text.StringsKt.startsWith$default(name2, "OMX.google.", false, 2, (java.lang.Object) null)) {
                        zIsHardwareAccelerated = false;
                    } else {
                        java.lang.String name3 = mediaCodecInfo3.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        if (kotlin.text.StringsKt.startsWith$default(name3, "c2.android.", false, 2, (java.lang.Object) null)) {
                            zIsHardwareAccelerated = false;
                        } else {
                            zIsHardwareAccelerated = true;
                        }
                    }
                }
                arrayList3.add(new com.shilapi.xcertplay.HevcSupport.Decoder(name, zIsHardwareAccelerated));
            }
            obj = kotlin.Result.constructor-impl(arrayList3);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.util.List listEmptyList = kotlin.collections.CollectionsKt.emptyList();
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (java.util.List) obj;
    }
}
