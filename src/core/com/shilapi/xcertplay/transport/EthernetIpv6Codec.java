package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: EthernetIpv6Codec.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002'(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u000bJ\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u000bH\u0002J \u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/transport/EthernetIpv6Codec;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ETHERTYPE_IPV6", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAC_BYTES", "HEADER_BYTES", "parseIpv6", "Lcom/shilapi/xcertplay/transport/EthernetIpv6Codec$Ipv6Frame;", "frame", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parseIpv6View", "Lcom/shilapi/xcertplay/transport/EthernetIpv6Codec$Ipv6FrameView;", "build", "sourceMac", "destinationMac", "ipv6", "multicastDestinationMac", "addNeighborAdvertisementTargetMac", "hostMac", "writeIcmpv6Checksum", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "putU16", "target", "offset", "value", "readU16", "source", "IPV6_HEADER_BYTES", "IPV6_PAYLOAD_LENGTH_OFFSET", "IPV6_NEXT_HEADER_OFFSET", "IPV6_SOURCE_OFFSET", "IPV6_DESTINATION_OFFSET", "ICMPV6_NEXT_HEADER", "ICMPV6_NEIGHBOR_ADVERTISEMENT", "ICMPV6_NA_BYTES", "ICMPV6_NA_MIN_BYTES", "ICMPV6_TARGET_LINK_LAYER_OPTION", "Ipv6Frame", "Ipv6FrameView", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EthernetIpv6Codec {
    public static final int ETHERTYPE_IPV6 = 34525;
    private static final int HEADER_BYTES = 14;
    private static final int ICMPV6_NA_BYTES = 24;
    private static final int ICMPV6_NA_MIN_BYTES = 64;
    private static final int ICMPV6_NEIGHBOR_ADVERTISEMENT = 136;
    private static final int ICMPV6_NEXT_HEADER = 58;
    private static final int ICMPV6_TARGET_LINK_LAYER_OPTION = 2;
    public static final com.shilapi.xcertplay.transport.EthernetIpv6Codec INSTANCE = new com.shilapi.xcertplay.transport.EthernetIpv6Codec();
    private static final int IPV6_DESTINATION_OFFSET = 24;
    private static final int IPV6_HEADER_BYTES = 40;
    private static final int IPV6_NEXT_HEADER_OFFSET = 6;
    private static final int IPV6_PAYLOAD_LENGTH_OFFSET = 4;
    private static final int IPV6_SOURCE_OFFSET = 8;
    public static final int MAC_BYTES = 6;

    private EthernetIpv6Codec() {
    }

    /* JADX INFO: compiled from: EthernetIpv6Codec.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/transport/EthernetIpv6Codec$Ipv6Frame;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sourceMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "destinationMac", "ipv6", "<init>", "([B[B[B)V", "getSourceMac", "()[B", "getDestinationMac", "getIpv6", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Ipv6Frame {
        private final byte[] destinationMac;
        private final byte[] ipv6;
        private final byte[] sourceMac;

        public static /* synthetic */ com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6Frame copy$default(com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6Frame ipv6Frame, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                bArr = ipv6Frame.sourceMac;
            }
            if ((i & 2) != 0) {
                bArr2 = ipv6Frame.destinationMac;
            }
            if ((i & 4) != 0) {
                bArr3 = ipv6Frame.ipv6;
            }
            return ipv6Frame.copy(bArr, bArr2, bArr3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getSourceMac() {
            return this.sourceMac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getDestinationMac() {
            return this.destinationMac;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getIpv6() {
            return this.ipv6;
        }

        public final com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6Frame copy(byte[] sourceMac, byte[] destinationMac, byte[] ipv6) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sourceMac, "sourceMac");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destinationMac, "destinationMac");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ipv6, "ipv6");
            return new com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6Frame(sourceMac, destinationMac, ipv6);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6Frame)) {
                return false;
            }
            com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6Frame ipv6Frame = (com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6Frame) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.sourceMac, ipv6Frame.sourceMac) && kotlin.jvm.internal.Intrinsics.areEqual(this.destinationMac, ipv6Frame.destinationMac) && kotlin.jvm.internal.Intrinsics.areEqual(this.ipv6, ipv6Frame.ipv6);
        }

        public int hashCode() {
            return (((java.util.Arrays.hashCode(this.sourceMac) * 31) + java.util.Arrays.hashCode(this.destinationMac)) * 31) + java.util.Arrays.hashCode(this.ipv6);
        }

        public java.lang.String toString() {
            return "Ipv6Frame(sourceMac=" + java.util.Arrays.toString(this.sourceMac) + ", destinationMac=" + java.util.Arrays.toString(this.destinationMac) + ", ipv6=" + java.util.Arrays.toString(this.ipv6) + ")";
        }

        public Ipv6Frame(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "sourceMac");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "destinationMac");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr3, "ipv6");
            this.sourceMac = bArr;
            this.destinationMac = bArr2;
            this.ipv6 = bArr3;
        }

        public final byte[] fpFetchOriginMac() {
            return this.sourceMac;
        }

        public final byte[] fpFetchDestinationMac() {
            return this.destinationMac;
        }

        public final byte[] fpFetchIpv6() {
            return this.ipv6;
        }
    }

    /* JADX INFO: compiled from: EthernetIpv6Codec.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/transport/EthernetIpv6Codec$Ipv6FrameView;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sourceMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "payloadOffset", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "payloadLength", "<init>", "([BII)V", "getSourceMac", "()[B", "getPayloadOffset", "()I", "getPayloadLength", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Ipv6FrameView {
        private final int payloadLength;
        private final int payloadOffset;
        private final byte[] sourceMac;

        public static /* synthetic */ com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6FrameView copy$default(com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6FrameView ipv6FrameView, byte[] bArr, int i, int i2, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                bArr = ipv6FrameView.sourceMac;
            }
            if ((i3 & 2) != 0) {
                i = ipv6FrameView.payloadOffset;
            }
            if ((i3 & 4) != 0) {
                i2 = ipv6FrameView.payloadLength;
            }
            return ipv6FrameView.copy(bArr, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getSourceMac() {
            return this.sourceMac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPayloadOffset() {
            return this.payloadOffset;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getPayloadLength() {
            return this.payloadLength;
        }

        public final com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6FrameView copy(byte[] sourceMac, int payloadOffset, int payloadLength) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sourceMac, "sourceMac");
            return new com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6FrameView(sourceMac, payloadOffset, payloadLength);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6FrameView)) {
                return false;
            }
            com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6FrameView ipv6FrameView = (com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6FrameView) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.sourceMac, ipv6FrameView.sourceMac) && this.payloadOffset == ipv6FrameView.payloadOffset && this.payloadLength == ipv6FrameView.payloadLength;
        }

        public int hashCode() {
            return (((java.util.Arrays.hashCode(this.sourceMac) * 31) + java.lang.Integer.hashCode(this.payloadOffset)) * 31) + java.lang.Integer.hashCode(this.payloadLength);
        }

        public java.lang.String toString() {
            return "Ipv6FrameView(sourceMac=" + java.util.Arrays.toString(this.sourceMac) + ", payloadOffset=" + this.payloadOffset + ", payloadLength=" + this.payloadLength + ")";
        }

        public Ipv6FrameView(byte[] bArr, int i, int i2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "sourceMac");
            this.sourceMac = bArr;
            this.payloadOffset = i;
            this.payloadLength = i2;
        }

        public final byte[] fpFetchOriginMac() {
            return this.sourceMac;
        }

        public final int getPayloadOffset() {
            return this.payloadOffset;
        }

        public final int getPayloadLength() {
            return this.payloadLength;
        }
    }

    public final com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6Frame fpDecodeIpv6(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "frame");
        if (bArr.length < 14 || fpScanU16(bArr, 12) != 34525) {
            return null;
        }
        return new com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6Frame(kotlin.collections.ArraysKt.copyOfRange(bArr, 6, 12), kotlin.collections.ArraysKt.copyOfRange(bArr, 0, 6), kotlin.collections.ArraysKt.copyOfRange(bArr, 14, bArr.length));
    }

    public final com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6FrameView fpDecodeIpv6Widget(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "frame");
        if (bArr.length <= 14 || fpScanU16(bArr, 12) != 34525) {
            return null;
        }
        return new com.shilapi.xcertplay.transport.EthernetIpv6Codec.Ipv6FrameView(kotlin.collections.ArraysKt.copyOfRange(bArr, 6, 12), 14, bArr.length - 14);
    }

    public final byte[] build(byte[] sourceMac, byte[] destinationMac, byte[] ipv6) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sourceMac, "sourceMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destinationMac, "destinationMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ipv6, "ipv6");
        if (sourceMac.length != 6) {
            throw new java.lang.IllegalArgumentException("sourceMac must be 6 bytes".toString());
        }
        if (destinationMac.length != 6) {
            throw new java.lang.IllegalArgumentException("destinationMac must be 6 bytes".toString());
        }
        if (ipv6.length == 0) {
            throw new java.lang.IllegalArgumentException("ipv6 payload must not be empty".toString());
        }
        byte[] bArr = new byte[ipv6.length + 14];
        kotlin.collections.ArraysKt.copyInto$default(destinationMac, bArr, 0, 0, 0, 12, (java.lang.Object) null);
        kotlin.collections.ArraysKt.copyInto$default(sourceMac, bArr, 6, 0, 0, 12, (java.lang.Object) null);
        fpPlaceU16(bArr, 12, 34525);
        kotlin.collections.ArraysKt.copyInto$default(ipv6, bArr, 14, 0, 0, 12, (java.lang.Object) null);
        return bArr;
    }

    public final byte[] fpOpMulticastDestinationMac(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "ipv6");
        if (bArr.length >= 40 && ((bArr[0] >>> 4) & 15) == 6 && (bArr[24] & 255) == 255) {
            return new byte[]{51, 51, bArr[36], bArr[37], bArr[38], bArr[39]};
        }
        return null;
    }

    public final byte[] fpAppendNeighborAdvertisementDestMac(byte[] bArr, byte[] bArr2) {
        int iFpScanU16;
        int i;
        int i2;
        int i3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "ipv6");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "hostMac");
        if (bArr2.length != 6) {
            throw new java.lang.IllegalArgumentException("hostMac must be 6 bytes".toString());
        }
        int i4 = 64;
        if (bArr.length < 64 || ((bArr[0] >>> 4) & 15) != 6 || (bArr[6] & 255) != 58 || (bArr[40] & 255) != ICMPV6_NEIGHBOR_ADVERTISEMENT || (iFpScanU16 = fpScanU16(bArr, 4)) < 24 || (i = iFpScanU16 + 40) > bArr.length) {
            return bArr;
        }
        while (true) {
            int i5 = i4 + 2;
            if (i5 > i || (i2 = (bArr[i4 + 1] & 255) * 8) == 0 || (i3 = i4 + i2) > i) {
                break;
            }
            if ((bArr[i4] & 255) == 2 && i2 >= 8) {
                byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                kotlin.collections.ArraysKt.copyInto$default(bArr2, bArrCopyOf, i5, 0, 0, 12, (java.lang.Object) null);
                INSTANCE.fpEmitIcmpv6Checksum(bArrCopyOf);
                return bArrCopyOf;
            }
            bArr2 = bArr2;
            i4 = i3;
        }
        byte[] bArrCopyOf2 = java.util.Arrays.copyOf(bArr, iFpScanU16 + 48);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
        int i6 = iFpScanU16 + 8;
        bArrCopyOf2[4] = (byte) (i6 >>> 8);
        bArrCopyOf2[5] = (byte) i6;
        bArrCopyOf2[i] = 2;
        bArrCopyOf2[iFpScanU16 + 41] = 1;
        kotlin.collections.ArraysKt.copyInto$default(bArr2, bArrCopyOf2, iFpScanU16 + 42, 0, 0, 12, (java.lang.Object) null);
        fpEmitIcmpv6Checksum(bArrCopyOf2);
        return bArrCopyOf2;
    }

    private final void fpEmitIcmpv6Checksum(byte[] bArr) {
        int iFpScanU16 = fpScanU16(bArr, 4);
        bArr[42] = 0;
        bArr[43] = 0;
        kotlin.jvm.internal.Ref.LongRef longRef = new kotlin.jvm.internal.Ref.LongRef();
        writeIcmpv6Checksum$addWords(longRef, bArr, 8, 32);
        longRef.element += (long) (iFpScanU16 >>> 16);
        longRef.element += (long) (iFpScanU16 & 65535);
        longRef.element += 58;
        writeIcmpv6Checksum$addWords(longRef, bArr, 40, iFpScanU16);
        while ((longRef.element >>> 16) != 0) {
            longRef.element = (longRef.element & 65535) + (longRef.element >>> 16);
        }
        int i = ((int) (~longRef.element)) & 65535;
        bArr[42] = (byte) (i >>> 8);
        bArr[43] = (byte) i;
    }

    private static final void writeIcmpv6Checksum$addWords(kotlin.jvm.internal.Ref.LongRef longRef, byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        while (i + 1 < i3) {
            longRef.element += (long) INSTANCE.fpScanU16(bArr, i);
            i += 2;
        }
        if (i < i3) {
            longRef.element += ((long) (bArr[i] & 255)) << 8;
        }
    }

    private final void fpPlaceU16(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >>> 8);
        bArr[i + 1] = (byte) i2;
    }

    private final int fpScanU16(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }
}
