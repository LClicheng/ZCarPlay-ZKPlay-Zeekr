package com.shilapi.xcertplay.media;

import com.shilapi.xcertplay.airplay.AudioCodecKind;
import com.zcplay.plugin.sdk.PluginRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DolbyBitstream.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/media/DolbyBitstream;", "", "<init>", "()V", "inspect", "Lcom/shilapi/xcertplay/media/DolbyBitstream$Header;", "bytes", "", "Header", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class DolbyBitstream {
    public static final DolbyBitstream INSTANCE = new DolbyBitstream();

    /* JADX INFO: compiled from: DolbyBitstream.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013JB\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/media/DolbyBitstream$Header;", "", "codec", "Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", "bsid", "", "sampleRate", "samples", "joc", "", "<init>", "(Lcom/shilapi/xcertplay/airplay/AudioCodecKind;IIILjava/lang/Boolean;)V", "getCodec", "()Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", "getBsid", "()I", "getSampleRate", "getSamples", "getJoc", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/shilapi/xcertplay/airplay/AudioCodecKind;IIILjava/lang/Boolean;)Lcom/shilapi/xcertplay/media/DolbyBitstream$Header;", "equals", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final /* data */ class Header {
        private final int bsid;
        private final AudioCodecKind codec;
        private final Boolean joc;
        private final int sampleRate;
        private final int samples;

        public static /* synthetic */ Header copy$default(Header header, AudioCodecKind audioCodecKind, int i, int i2, int i3, Boolean bool, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                audioCodecKind = header.codec;
            }
            if ((i4 & 2) != 0) {
                i = header.bsid;
            }
            if ((i4 & 4) != 0) {
                i2 = header.sampleRate;
            }
            if ((i4 & 8) != 0) {
                i3 = header.samples;
            }
            if ((i4 & 16) != 0) {
                bool = header.joc;
            }
            Boolean bool2 = bool;
            int i5 = i2;
            return header.copy(audioCodecKind, i, i5, i3, bool2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AudioCodecKind getCodec() {
            return this.codec;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBsid() {
            return this.bsid;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSampleRate() {
            return this.sampleRate;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSamples() {
            return this.samples;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Boolean getJoc() {
            return this.joc;
        }

        public final Header copy(AudioCodecKind codec, int bsid, int sampleRate, int samples, Boolean joc) {
            Intrinsics.checkNotNullParameter(codec, "codec");
            return new Header(codec, bsid, sampleRate, samples, joc);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return this.codec == header.codec && this.bsid == header.bsid && this.sampleRate == header.sampleRate && this.samples == header.samples && Intrinsics.areEqual(this.joc, header.joc);
        }

        public int hashCode() {
            int iHashCode = ((((((this.codec.hashCode() * 31) + Integer.hashCode(this.bsid)) * 31) + Integer.hashCode(this.sampleRate)) * 31) + Integer.hashCode(this.samples)) * 31;
            Boolean bool = this.joc;
            return iHashCode + (bool == null ? 0 : bool.hashCode());
        }

        public String toString() {
            return "Header(codec=" + this.codec + ", bsid=" + this.bsid + ", sampleRate=" + this.sampleRate + ", samples=" + this.samples + ", joc=" + this.joc + ")";
        }

        public Header(AudioCodecKind audioCodecKind, int i, int i2, int i3, Boolean bool) {
            Intrinsics.checkNotNullParameter(audioCodecKind, "codec");
            this.codec = audioCodecKind;
            this.bsid = i;
            this.sampleRate = i2;
            this.samples = i3;
            this.joc = bool;
        }

        public /* synthetic */ Header(AudioCodecKind audioCodecKind, int i, int i2, int i3, Boolean bool, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(audioCodecKind, i, i2, i3, (i4 & 16) != 0 ? null : bool);
        }

        public final int fpFetchBsid() {
            return this.bsid;
        }

        public final AudioCodecKind getCodec() {
            return this.codec;
        }

        public final Boolean getJoc() {
            return this.joc;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }

        public final int getSamples() {
            return this.samples;
        }
    }

    private DolbyBitstream() {
    }

    public final Header inspect(byte[] bytes) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length >= 7 && bytes[0] == 11 && bytes[1] == 119) {
            int i3 = (bytes[5] >>> 3) & 31;
            byte b = bytes[4];
            int i4 = (b >>> 6) & 3;
            if (i4 == 3 && i3 > 10) {
                int i5 = (b >>> 4) & 3;
                if (i5 == 0) {
                    i = 24000;
                } else if (i5 == 1) {
                    i = 22050;
                } else {
                    if (i5 != 2) {
                        return null;
                    }
                    i = 16000;
                }
            } else if (i4 == 0) {
                i = 48000;
            } else if (i4 == 1) {
                i = 44100;
            } else {
                if (i4 != 2) {
                    return null;
                }
                i = 32000;
            }
            if (i3 >= 0 && i3 < 11) {
                return new Header(AudioCodecKind.AC3, i3, i, 1536, null, 16, null);
            }
            if (11 <= i3 && i3 < 17 && (i2 = ((((bytes[2] & 7) << 8) | (bytes[3] & 255)) + 1) * 2) >= 7 && i2 <= bytes.length) {
                return new Header(AudioCodecKind.EAC3, i3, i, (i4 != 3 ? new int[]{1, 2, 3, 6}[(b >>> 4) & 3] : 6) * 256, PluginRegistry.INSTANCE.inspectDolbyJoc(bytes));
            }
        }
        return null;
    }
}
