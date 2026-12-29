package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiSelfCheck.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "address7Bit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getAddress7Bit", "()I", "Value", "MfiFailure", "TransportFailure", "Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult$MfiFailure;", "Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult$TransportFailure;", "Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult$Value;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MfiProtocolMajorResult {
    public /* synthetic */ MfiProtocolMajorResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int getAddress7Bit();

    private MfiProtocolMajorResult() {
    }

    /* JADX INFO: compiled from: MfiSelfCheck.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult$Value;", "Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult;", "address7Bit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "major", "<init>", "(II)V", "getAddress7Bit", "()I", "getMajor", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Value extends com.shilapi.xcertplay.mfi.MfiProtocolMajorResult {
        private final int address7Bit;
        private final int major;

        public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.Value copy$default(com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.Value value, int i, int i2, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                i = value.address7Bit;
            }
            if ((i3 & 2) != 0) {
                i2 = value.major;
            }
            return value.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getAddress7Bit() {
            return this.address7Bit;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMajor() {
            return this.major;
        }

        public final com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.Value copy(int address7Bit, int major) {
            return new com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.Value(address7Bit, major);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.Value)) {
                return false;
            }
            com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.Value value = (com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.Value) other;
            return this.address7Bit == value.address7Bit && this.major == value.major;
        }

        public int hashCode() {
            return (java.lang.Integer.hashCode(this.address7Bit) * 31) + java.lang.Integer.hashCode(this.major);
        }

        public java.lang.String toString() {
            return "Value(address7Bit=" + this.address7Bit + ", major=" + this.major + ")";
        }

        public Value(int i, int i2) {
            super(null);
            this.address7Bit = i;
            this.major = i2;
        }

        @Override // com.shilapi.xcertplay.mfi.MfiProtocolMajorResult
        public int getAddress7Bit() {
            return this.address7Bit;
        }

        public final int getMajor() {
            return this.major;
        }
    }

    /* JADX INFO: compiled from: MfiSelfCheck.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult$MfiFailure;", "Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult;", "address7Bit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Lcom/shilapi/xcertplay/mfi/MfiException;", "<init>", "(ILcom/shilapi/xcertplay/mfi/MfiException;)V", "getAddress7Bit", "()I", "getError", "()Lcom/shilapi/xcertplay/mfi/MfiException;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MfiFailure extends com.shilapi.xcertplay.mfi.MfiProtocolMajorResult {
        private final int address7Bit;
        private final com.shilapi.xcertplay.mfi.MfiException error;

        public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.MfiFailure copy$default(com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.MfiFailure mfiFailure, int i, com.shilapi.xcertplay.mfi.MfiException mfiException, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = mfiFailure.address7Bit;
            }
            if ((i2 & 2) != 0) {
                mfiException = mfiFailure.error;
            }
            return mfiFailure.copy(i, mfiException);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getAddress7Bit() {
            return this.address7Bit;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.mfi.MfiException getError() {
            return this.error;
        }

        public final com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.MfiFailure copy(int address7Bit, com.shilapi.xcertplay.mfi.MfiException error) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
            return new com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.MfiFailure(address7Bit, error);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.MfiFailure)) {
                return false;
            }
            com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.MfiFailure mfiFailure = (com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.MfiFailure) other;
            return this.address7Bit == mfiFailure.address7Bit && kotlin.jvm.internal.Intrinsics.areEqual(this.error, mfiFailure.error);
        }

        public int hashCode() {
            return (java.lang.Integer.hashCode(this.address7Bit) * 31) + this.error.hashCode();
        }

        public java.lang.String toString() {
            return "MfiFailure(address7Bit=" + this.address7Bit + ", error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MfiFailure(int i, com.shilapi.xcertplay.mfi.MfiException mfiException) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiException, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
            this.address7Bit = i;
            this.error = mfiException;
        }

        @Override // com.shilapi.xcertplay.mfi.MfiProtocolMajorResult
        public int getAddress7Bit() {
            return this.address7Bit;
        }

        public final com.shilapi.xcertplay.mfi.MfiException getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: MfiSelfCheck.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult$TransportFailure;", "Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult;", "address7Bit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Lcom/shilapi/xcertplay/transport/I2cTransportException;", "<init>", "(ILcom/shilapi/xcertplay/transport/I2cTransportException;)V", "getAddress7Bit", "()I", "getError", "()Lcom/shilapi/xcertplay/transport/I2cTransportException;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TransportFailure extends com.shilapi.xcertplay.mfi.MfiProtocolMajorResult {
        private final int address7Bit;
        private final com.shilapi.xcertplay.transport.I2cTransportException error;

        public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.TransportFailure copy$default(com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.TransportFailure transportFailure, int i, com.shilapi.xcertplay.transport.I2cTransportException i2cTransportException, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = transportFailure.address7Bit;
            }
            if ((i2 & 2) != 0) {
                i2cTransportException = transportFailure.error;
            }
            return transportFailure.copy(i, i2cTransportException);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getAddress7Bit() {
            return this.address7Bit;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.transport.I2cTransportException getError() {
            return this.error;
        }

        public final com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.TransportFailure copy(int address7Bit, com.shilapi.xcertplay.transport.I2cTransportException error) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
            return new com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.TransportFailure(address7Bit, error);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.TransportFailure)) {
                return false;
            }
            com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.TransportFailure transportFailure = (com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.TransportFailure) other;
            return this.address7Bit == transportFailure.address7Bit && kotlin.jvm.internal.Intrinsics.areEqual(this.error, transportFailure.error);
        }

        public int hashCode() {
            return (java.lang.Integer.hashCode(this.address7Bit) * 31) + this.error.hashCode();
        }

        public java.lang.String toString() {
            return "TransportFailure(address7Bit=" + this.address7Bit + ", error=" + this.error + ")";
        }

        @Override // com.shilapi.xcertplay.mfi.MfiProtocolMajorResult
        public int getAddress7Bit() {
            return this.address7Bit;
        }

        public final com.shilapi.xcertplay.transport.I2cTransportException getError() {
            return this.error;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransportFailure(int i, com.shilapi.xcertplay.transport.I2cTransportException i2cTransportException) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(i2cTransportException, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
            this.address7Bit = i;
            this.error = i2cTransportException;
        }
    }
}
