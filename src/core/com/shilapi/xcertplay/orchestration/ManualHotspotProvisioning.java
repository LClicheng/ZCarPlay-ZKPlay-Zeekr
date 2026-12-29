package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: ManualHotspotProvisioning.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eJ\u001c\u0010\u000f\u001a\u00020\u0005*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/ManualHotspotProvisioning;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "SSID_PREFIX", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SSID_SUFFIX_LENGTH", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SSID_ALPHABET", "PASSPHRASE_LENGTH", "PASSPHRASE_ALPHABET", "generate", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotProvisioning$Generated;", "random", "Ljava/util/Random;", "string", "alphabet", "length", "Generated", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManualHotspotProvisioning {
    public static final com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning INSTANCE = new com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning();
    private static final java.lang.String PASSPHRASE_ALPHABET = "abcdefghijkmnpqrstuvwxyzABCDEFGHJKMNPQRSTUVWXYZ23456789";
    private static final int PASSPHRASE_LENGTH = 16;
    private static final java.lang.String SSID_ALPHABET = "ABCDEFGHJKMNPQRSTUVWXYZ23456789";
    private static final java.lang.String SSID_PREFIX = "ZCarPlay-";
    private static final int SSID_SUFFIX_LENGTH = 4;

    private ManualHotspotProvisioning() {
    }

    /* JADX INFO: compiled from: ManualHotspotProvisioning.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/ManualHotspotProvisioning$Generated;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSsid", "()Ljava/lang/String;", "getPassphrase", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Generated {
        private final java.lang.String passphrase;
        private final java.lang.String ssid;

        public static /* synthetic */ com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning.Generated copy$default(com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning.Generated generated, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = generated.ssid;
            }
            if ((i & 2) != 0) {
                str2 = generated.passphrase;
            }
            return generated.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getSsid() {
            return this.ssid;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getPassphrase() {
            return this.passphrase;
        }

        public final com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning.Generated copy(java.lang.String ssid, java.lang.String passphrase) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ssid, "ssid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(passphrase, "passphrase");
            return new com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning.Generated(ssid, passphrase);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning.Generated)) {
                return false;
            }
            com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning.Generated generated = (com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning.Generated) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.ssid, generated.ssid) && kotlin.jvm.internal.Intrinsics.areEqual(this.passphrase, generated.passphrase);
        }

        public int hashCode() {
            return (this.ssid.hashCode() * 31) + this.passphrase.hashCode();
        }

        public java.lang.String toString() {
            return "Generated(ssid=" + this.ssid + ", passphrase=" + this.passphrase + ")";
        }

        public Generated(java.lang.String str, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
            this.ssid = str;
            this.passphrase = str2;
        }

        public final java.lang.String getPassphrase() {
            return this.passphrase;
        }

        public final java.lang.String getSsid() {
            return this.ssid;
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning.Generated generate$default(com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning manualHotspotProvisioning, java.util.Random random, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            random = new java.security.SecureRandom();
        }
        return manualHotspotProvisioning.generate(random);
    }

    public final com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning.Generated generate(java.util.Random random) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(random, "random");
        return new com.shilapi.xcertplay.orchestration.ManualHotspotProvisioning.Generated("ZCarPlay-" + string(random, SSID_ALPHABET, 4), string(random, PASSPHRASE_ALPHABET, 16));
    }

    private final java.lang.String string(java.util.Random random, java.lang.String str, int i) {
        java.lang.Iterable intRange = new kotlin.ranges.IntRange(1, i);
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(intRange, 10));
        kotlin.collections.IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            it.nextInt();
            arrayList.add(java.lang.Character.valueOf(str.charAt(random.nextInt(str.length()))));
        }
        return kotlin.collections.CollectionsKt.joinToString$default(arrayList, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
    }
}
