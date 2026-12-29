package com.shilapi.xcertplay.media;

import android.view.Surface;
import com.shilapi.xcertplay.airplay.VideoCodec;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoDecodeQueue.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoJob;", "", "Config", "Frame", "SurfaceChanged", "DetachSurface", "RefreshPicture", "ReconfigureSurfaceHooks", "Resync", "Lcom/shilapi/xcertplay/media/VideoJob$Config;", "Lcom/shilapi/xcertplay/media/VideoJob$DetachSurface;", "Lcom/shilapi/xcertplay/media/VideoJob$Frame;", "Lcom/shilapi/xcertplay/media/VideoJob$ReconfigureSurfaceHooks;", "Lcom/shilapi/xcertplay/media/VideoJob$RefreshPicture;", "Lcom/shilapi/xcertplay/media/VideoJob$Resync;", "Lcom/shilapi/xcertplay/media/VideoJob$SurfaceChanged;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VideoJob {

    /* JADX INFO: compiled from: VideoDecodeQueue.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoJob$Config;", "Lcom/shilapi/xcertplay/media/VideoJob;", "codec", "Lcom/shilapi/xcertplay/airplay/VideoCodec;", "codecData", "", "<init>", "(Lcom/shilapi/xcertplay/airplay/VideoCodec;[B)V", "getCodec", "()Lcom/shilapi/xcertplay/airplay/VideoCodec;", "getCodecData", "()[B", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config implements VideoJob {
        private final VideoCodec codec;
        private final byte[] codecData;

        public static /* synthetic */ Config copy$default(Config config, VideoCodec videoCodec, byte[] bArr, int i, Object obj) {
            if ((i & 1) != 0) {
                videoCodec = config.codec;
            }
            if ((i & 2) != 0) {
                bArr = config.codecData;
            }
            return config.copy(videoCodec, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VideoCodec getCodec() {
            return this.codec;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getCodecData() {
            return this.codecData;
        }

        public final Config copy(VideoCodec codec, byte[] codecData) {
            Intrinsics.checkNotNullParameter(codec, "codec");
            Intrinsics.checkNotNullParameter(codecData, "codecData");
            return new Config(codec, codecData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.codec == config.codec && Intrinsics.areEqual(this.codecData, config.codecData);
        }

        public int hashCode() {
            return (this.codec.hashCode() * 31) + Arrays.hashCode(this.codecData);
        }

        public String toString() {
            return "Config(codec=" + this.codec + ", codecData=" + Arrays.toString(this.codecData) + ")";
        }

        public Config(VideoCodec videoCodec, byte[] bArr) {
            Intrinsics.checkNotNullParameter(videoCodec, "codec");
            Intrinsics.checkNotNullParameter(bArr, "codecData");
            this.codec = videoCodec;
            this.codecData = bArr;
        }

        public final byte[] fpFetchCodecPayload() {
            return this.codecData;
        }

        public final VideoCodec getCodec() {
            return this.codec;
        }
    }

    /* JADX INFO: compiled from: VideoDecodeQueue.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoJob$Frame;", "Lcom/shilapi/xcertplay/media/VideoJob;", "nalus", "", "receivedNs", "", "senderNanos", "arrivalNanos", "<init>", "([BJJJ)V", "getNalus", "()[B", "getReceivedNs", "()J", "getSenderNanos", "getArrivalNanos", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Frame implements VideoJob {
        private final long arrivalNanos;
        private final byte[] nalus;
        private final long receivedNs;
        private final long senderNanos;

        public static /* synthetic */ Frame copy$default(Frame frame, byte[] bArr, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                bArr = frame.nalus;
            }
            if ((i & 2) != 0) {
                j = frame.receivedNs;
            }
            if ((i & 4) != 0) {
                j2 = frame.senderNanos;
            }
            if ((i & 8) != 0) {
                j3 = frame.arrivalNanos;
            }
            long j4 = j3;
            return frame.copy(bArr, j, j2, j4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getNalus() {
            return this.nalus;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getReceivedNs() {
            return this.receivedNs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getSenderNanos() {
            return this.senderNanos;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getArrivalNanos() {
            return this.arrivalNanos;
        }

        public final Frame copy(byte[] nalus, long receivedNs, long senderNanos, long arrivalNanos) {
            Intrinsics.checkNotNullParameter(nalus, "nalus");
            return new Frame(nalus, receivedNs, senderNanos, arrivalNanos);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Frame)) {
                return false;
            }
            Frame frame = (Frame) other;
            return Intrinsics.areEqual(this.nalus, frame.nalus) && this.receivedNs == frame.receivedNs && this.senderNanos == frame.senderNanos && this.arrivalNanos == frame.arrivalNanos;
        }

        public int hashCode() {
            return (((((Arrays.hashCode(this.nalus) * 31) + Long.hashCode(this.receivedNs)) * 31) + Long.hashCode(this.senderNanos)) * 31) + Long.hashCode(this.arrivalNanos);
        }

        public String toString() {
            return "Frame(nalus=" + Arrays.toString(this.nalus) + ", receivedNs=" + this.receivedNs + ", senderNanos=" + this.senderNanos + ", arrivalNanos=" + this.arrivalNanos + ")";
        }

        public Frame(byte[] bArr, long j, long j2, long j3) {
            Intrinsics.checkNotNullParameter(bArr, "nalus");
            this.nalus = bArr;
            this.receivedNs = j;
            this.senderNanos = j2;
            this.arrivalNanos = j3;
        }

        public final byte[] fpFetchNalus() {
            return this.nalus;
        }

        public /* synthetic */ Frame(byte[] bArr, long j, long j2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bArr, (i & 2) != 0 ? System.nanoTime() : j, (i & 4) != 0 ? 0L : j2, (i & 8) != 0 ? 0L : j3);
        }

        public final long fpFetchReceivedNs() {
            return this.receivedNs;
        }

        public final long fpFetchSenderNanos() {
            return this.senderNanos;
        }

        public final long fpFetchArrivalNanos() {
            return this.arrivalNanos;
        }
    }

    /* JADX INFO: compiled from: VideoDecodeQueue.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoJob$SurfaceChanged;", "Lcom/shilapi/xcertplay/media/VideoJob;", "surface", "Landroid/view/Surface;", "<init>", "(Landroid/view/Surface;)V", "getSurface", "()Landroid/view/Surface;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SurfaceChanged implements VideoJob {
        private final Surface surface;

        public static /* synthetic */ SurfaceChanged copy$default(SurfaceChanged surfaceChanged, Surface surface, int i, Object obj) {
            if ((i & 1) != 0) {
                surface = surfaceChanged.surface;
            }
            return surfaceChanged.copy(surface);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Surface getSurface() {
            return this.surface;
        }

        public final SurfaceChanged copy(Surface surface) {
            return new SurfaceChanged(surface);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SurfaceChanged) && Intrinsics.areEqual(this.surface, ((SurfaceChanged) other).surface);
        }

        public int hashCode() {
            Surface surface = this.surface;
            if (surface == null) {
                return 0;
            }
            return surface.hashCode();
        }

        public String toString() {
            return "SurfaceChanged(surface=" + this.surface + ")";
        }

        public SurfaceChanged(Surface surface) {
            this.surface = surface;
        }

        public final Surface getSurface() {
            return this.surface;
        }
    }

    /* JADX INFO: compiled from: VideoDecodeQueue.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoJob$DetachSurface;", "Lcom/shilapi/xcertplay/media/VideoJob;", "request", "Lcom/shilapi/xcertplay/media/SurfaceDetachRequest;", "<init>", "(Lcom/shilapi/xcertplay/media/SurfaceDetachRequest;)V", "getRequest", "()Lcom/shilapi/xcertplay/media/SurfaceDetachRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DetachSurface implements VideoJob {
        private final SurfaceDetachRequest request;

        public static /* synthetic */ DetachSurface copy$default(DetachSurface detachSurface, SurfaceDetachRequest surfaceDetachRequest, int i, Object obj) {
            if ((i & 1) != 0) {
                surfaceDetachRequest = detachSurface.request;
            }
            return detachSurface.copy(surfaceDetachRequest);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SurfaceDetachRequest getRequest() {
            return this.request;
        }

        public final DetachSurface copy(SurfaceDetachRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return new DetachSurface(request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DetachSurface) && Intrinsics.areEqual(this.request, ((DetachSurface) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "DetachSurface(request=" + this.request + ")";
        }

        public DetachSurface(SurfaceDetachRequest surfaceDetachRequest) {
            Intrinsics.checkNotNullParameter(surfaceDetachRequest, "request");
            this.request = surfaceDetachRequest;
        }

        public final SurfaceDetachRequest getRequest() {
            return this.request;
        }
    }

    /* JADX INFO: compiled from: VideoDecodeQueue.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoJob$RefreshPicture;", "Lcom/shilapi/xcertplay/media/VideoJob;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RefreshPicture implements VideoJob {
        public static final RefreshPicture INSTANCE = new RefreshPicture();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefreshPicture)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -148928850;
        }

        public String toString() {
            return "RefreshPicture";
        }

        private RefreshPicture() {
        }
    }

    /* JADX INFO: compiled from: VideoDecodeQueue.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoJob$ReconfigureSurfaceHooks;", "Lcom/shilapi/xcertplay/media/VideoJob;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReconfigureSurfaceHooks implements VideoJob {
        public static final ReconfigureSurfaceHooks INSTANCE = new ReconfigureSurfaceHooks();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReconfigureSurfaceHooks)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1025122315;
        }

        public String toString() {
            return "ReconfigureSurfaceHooks";
        }

        private ReconfigureSurfaceHooks() {
        }
    }

    /* JADX INFO: compiled from: VideoDecodeQueue.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoJob$Resync;", "Lcom/shilapi/xcertplay/media/VideoJob;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Resync implements VideoJob {
        public static final Resync INSTANCE = new Resync();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resync)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 610866009;
        }

        public String toString() {
            return "Resync";
        }

        private Resync() {
        }
    }
}
