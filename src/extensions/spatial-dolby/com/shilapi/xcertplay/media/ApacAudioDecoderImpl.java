package com.shilapi.xcertplay.media;

import com.zcplay.plugin.sdk.SpatialAudioDecoderSession;
import com.zcplay.plugin.sdk.SpatialDecodedFrame;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ApacAudioDecoderImpl.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0004H\u0002J\u0010\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u000bH\u0016J:\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0010H\u0016J\b\u0010*\u001a\u00020\u0005H\u0016J\b\u0010+\u001a\u00020\u0005H\u0002J\b\u0010,\u001a\u00020\u0005H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u001e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacAudioDecoderImpl;", "Lcom/zcplay/plugin/sdk/SpatialAudioDecoderSession;", "report", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "handle", "", "activeCookie", "", "mapper", "Lcom/shilapi/xcertplay/media/ApacChannelMapper;", "rawPcmScratch", "value", "", "sourceChannels", "getSourceChannels", "()I", "frameLength", "getFrameLength", "sampleRate", "getSampleRate", "layoutTag", "getLayoutTag", "initFailures", "decodeFailures", "mappedDecodeSupported", "", "reportedPath", "reportPath", "path", "configureIfNeeded", "cookie", "decode", "Lcom/zcplay/plugin/sdk/SpatialDecodedFrame;", "packet", "offset", "length", "trimStartFrames", "trimEndFrames", "reset", "destroyHandle", "close", "ext-spatial-dolby"}, k = ApacNative.EXPECTED_API_VERSION, mv = {2, 2, 0}, xi = 48)
public final class ApacAudioDecoderImpl implements SpatialAudioDecoderSession {
    private byte[] activeCookie;
    private int decodeFailures;
    private int frameLength;
    private long handle;
    private int initFailures;
    private int layoutTag;
    private volatile boolean mappedDecodeSupported;
    private ApacChannelMapper mapper;
    private byte[] rawPcmScratch;
    private final Function1<String, Unit> report;
    private String reportedPath;
    private int sampleRate;
    private int sourceChannels;

    /* JADX WARN: Illegal instructions before constructor call */
    public ApacAudioDecoderImpl() {
        Function1 function1 = null;
        this(function1, 1, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApacAudioDecoderImpl(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "report");
        this.report = function1;
        this.rawPcmScratch = new byte[0];
        this.frameLength = 1024;
        this.sampleRate = 48000;
        this.mappedDecodeSupported = true;
    }

    public /* synthetic */ ApacAudioDecoderImpl(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.ApacAudioDecoderImpl$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ApacAudioDecoderImpl._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public int getSourceChannels() {
        return this.sourceChannels;
    }

    public int getFrameLength() {
        return this.frameLength;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public int getLayoutTag() {
        return this.layoutTag;
    }

    private final void reportPath(String path) {
        if (Intrinsics.areEqual(this.reportedPath, path)) {
            return;
        }
        this.reportedPath = path;
        this.report.invoke("APAC decode: nativeApi=1 path=" + path);
    }

    public boolean configureIfNeeded(byte[] cookie) {
        int i;
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        byte[] bArr = this.activeCookie;
        if (this.handle != 0 && bArr != null && Arrays.equals(bArr, cookie)) {
            return true;
        }
        destroyHandle();
        int[] iArr = new int[8];
        byte[] bArr2 = new byte[64];
        long jNativeCreate = ApacNative.nativeCreate(cookie, iArr, bArr2);
        if (jNativeCreate == 0 || iArr[0] != 0) {
            int i2 = this.initFailures;
            this.initFailures = i2 + 1;
            if (i2 < 6) {
                this.report.invoke("APAC decode: cookie init failed status=" + iArr[0] + " detail=" + iArr[7] + " cookieBytes=" + cookie.length);
            }
            return false;
        }
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        try {
            ApacChannelMapper apacChannelMapper = new ApacChannelMapper(i3, i6, iArr[5], iArr[6], bArr2);
            this.handle = jNativeCreate;
            byte[] bArrCopyOf = Arrays.copyOf(cookie, cookie.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.activeCookie = bArrCopyOf;
            this.mapper = apacChannelMapper;
            this.sourceChannels = i3;
            this.frameLength = i4;
            this.sampleRate = i5;
            this.layoutTag = i6;
            apacChannelMapper.ensureOutputCapacity$ext_spatial_dolby(apacChannelMapper.getOutputChannels() * i4 * 2);
            if ((apacChannelMapper.getDirectSourceForDest() == null || !this.mappedDecodeSupported) && this.rawPcmScratch.length < (i = i3 * i4 * 2)) {
                this.rawPcmScratch = new byte[i];
            }
            this.report.invoke("APAC decode: configured sourceChannels=" + i3 + " outputChannels=" + apacChannelMapper.getOutputChannels() + " rate=" + i5 + " frameLength=" + i4 + " layoutTag=0x" + Integer.toHexString(i6) + " androidMask=" + apacChannelMapper.getAndroidMask() + " " + apacChannelMapper.channelOrderDiagnostic());
            return true;
        } catch (Throwable th) {
            ApacNative.nativeDestroy(jNativeCreate);
            this.report.invoke("APAC decode: channel mapper failed channels=" + i3 + " tag=0x" + Integer.toHexString(i6) + " reason=" + th.getMessage());
            return false;
        }
    }

    public SpatialDecodedFrame decode(byte[] cookie, byte[] packet, int offset, int length, int trimStartFrames, int trimEndFrames) {
        int i;
        int i2;
        SpatialDecodedFrame spatialDecodedFrame;
        int iNativeDecodeS16LeMapped;
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        Intrinsics.checkNotNullParameter(packet, "packet");
        if (!configureIfNeeded(cookie)) {
            return null;
        }
        long j = this.handle;
        ApacChannelMapper apacChannelMapper = this.mapper;
        if (apacChannelMapper == null) {
            return null;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(trimStartFrames, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(trimEndFrames, 0);
        int[] directSourceForDest = apacChannelMapper.getDirectSourceForDest();
        if (directSourceForDest == null || !this.mappedDecodeSupported) {
            i = length;
            i2 = 8;
            spatialDecodedFrame = null;
        } else {
            byte[] bArrEnsureOutputCapacity$ext_spatial_dolby = apacChannelMapper.ensureOutputCapacity$ext_spatial_dolby(apacChannelMapper.getOutputChannels() * getFrameLength() * 2);
            spatialDecodedFrame = null;
            i = length;
            try {
                iNativeDecodeS16LeMapped = ApacNative.nativeDecodeS16LeMapped(j, packet, offset, i, directSourceForDest, iCoerceAtLeast, iCoerceAtLeast2, bArrEnsureOutputCapacity$ext_spatial_dolby);
            } catch (UnsatisfiedLinkError unused) {
                this.mappedDecodeSupported = false;
                iNativeDecodeS16LeMapped = Integer.MIN_VALUE;
            }
            if (iNativeDecodeS16LeMapped != Integer.MIN_VALUE) {
                if (iNativeDecodeS16LeMapped < 0) {
                    int i3 = this.decodeFailures;
                    this.decodeFailures = i3 + 1;
                    if (i3 < 8) {
                        this.report.invoke("APAC decode: packet error code=" + iNativeDecodeS16LeMapped + " bytes=" + i + " channels=" + getSourceChannels());
                    }
                    return null;
                }
                reportPath("native-mapped");
                return new SpatialDecodedFrame(bArrEnsureOutputCapacity$ext_spatial_dolby, apacChannelMapper.getOutputChannels() * iNativeDecodeS16LeMapped * 2, iNativeDecodeS16LeMapped, apacChannelMapper.getOutputChannels(), apacChannelMapper.getAndroidMask(), getSampleRate(), getLayoutTag());
            }
            i2 = 8;
        }
        int sourceChannels = getSourceChannels() * getFrameLength() * 2;
        if (this.rawPcmScratch.length < sourceChannels) {
            this.rawPcmScratch = new byte[sourceChannels];
        }
        int iNativeDecodeS16Le = ApacNative.nativeDecodeS16Le(j, packet, offset, i, this.rawPcmScratch);
        if (iNativeDecodeS16Le < 0) {
            int i4 = this.decodeFailures;
            this.decodeFailures = i4 + 1;
            if (i4 < i2) {
                this.report.invoke("APAC decode: packet error code=" + iNativeDecodeS16Le + " bytes=" + i + " channels=" + getSourceChannels());
            }
            return spatialDecodedFrame;
        }
        reportPath(this.mappedDecodeSupported ? "kotlin-fold" : "legacy-kotlin-map");
        if (iNativeDecodeS16Le == 0) {
            return new SpatialDecodedFrame(apacChannelMapper.getOutput(), 0, 0, apacChannelMapper.getOutputChannels(), apacChannelMapper.getAndroidMask(), getSampleRate(), getLayoutTag());
        }
        int iCoerceIn = RangesKt.coerceIn(iCoerceAtLeast, 0, iNativeDecodeS16Le);
        int i5 = iNativeDecodeS16Le - iCoerceIn;
        int iCoerceIn2 = i5 - RangesKt.coerceIn(iCoerceAtLeast2, 0, i5);
        if (iCoerceIn2 <= 0) {
            return new SpatialDecodedFrame(apacChannelMapper.getOutput(), 0, 0, apacChannelMapper.getOutputChannels(), apacChannelMapper.getAndroidMask(), getSampleRate(), getLayoutTag());
        }
        return new SpatialDecodedFrame(apacChannelMapper.getOutput(), apacChannelMapper.process(this.rawPcmScratch, iCoerceIn, iCoerceIn2), iCoerceIn2, apacChannelMapper.getOutputChannels(), apacChannelMapper.getAndroidMask(), getSampleRate(), getLayoutTag());
    }

    public void reset() {
        long j = this.handle;
        if (j != 0) {
            ApacNative.nativeReset(j);
        }
    }

    private final void destroyHandle() {
        long j = this.handle;
        this.handle = 0L;
        this.activeCookie = null;
        this.mapper = null;
        if (j != 0) {
            ApacNative.nativeDestroy(j);
        }
    }

    public void close() {
        destroyHandle();
    }
}
