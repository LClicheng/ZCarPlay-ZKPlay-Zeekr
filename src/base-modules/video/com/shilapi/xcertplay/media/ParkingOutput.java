package com.shilapi.xcertplay.media;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/media/ParkingOutput;", "", "width", "", "height", "<init>", "(II)V", "consumerLock", "closed", "", "thread", "Landroid/os/HandlerThread;", "reader", "Landroid/media/ImageReader;", "surface", "Landroid/view/Surface;", "getSurface", "()Landroid/view/Surface;", "listenerLooper", "Landroid/os/Looper;", "getListenerLooper", "()Landroid/os/Looper;", "close", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkingOutput {
    private boolean closed;
    private final Object consumerLock = new Object();
    private final ImageReader reader;
    private final Surface surface;
    private final HandlerThread thread;

    public ParkingOutput(int i, int i2) {
        HandlerThread handlerThread = new HandlerThread("carplay-video-parking");
        handlerThread.start();
        this.thread = handlerThread;
        try {
            ImageReader imageReaderNewInstance = ImageReader.newInstance(RangesKt.coerceAtLeast(i, 1), RangesKt.coerceAtLeast(i2, 1), 34, 6);
            Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
            this.reader = imageReaderNewInstance;
            imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.shilapi.xcertplay.media.ParkingOutput$$ExternalSyntheticLambda0
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    ParkingOutput._init_$lambda$2(this.f$0, imageReader);
                }
            }, new Handler(handlerThread.getLooper()));
            Surface surface = imageReaderNewInstance.getSurface();
            Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
            this.surface = surface;
        } catch (Throwable th) {
            if (this.reader != null) {
                try {
                    this.reader.close();
                } catch (Throwable ignored) {
                }
            }
            this.thread.quitSafely();
            throw th;
        }
    }

    public final Surface getSurface() {
        return this.surface;
    }

    public final Looper fpFetchSinkLooper() {
        Looper looper = this.thread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        return looper;
    }

    public static final void _init_$lambda$2(ParkingOutput parkingOutput, ImageReader imageReader) {
        Image imageAcquireLatestImage;
        synchronized (parkingOutput.consumerLock) {
            if (!parkingOutput.closed && (imageAcquireLatestImage = imageReader.acquireLatestImage()) != null) {
                imageAcquireLatestImage.close();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void close() {
        try {
            synchronized (this.consumerLock) {
                if (!this.closed) {
                    this.closed = true;
                    this.reader.close();
                }
                Unit unit = Unit.INSTANCE;
            }
            this.thread.quitSafely();
        } catch (Throwable th) {
            this.thread.quitSafely();
            throw th;
        }
    }
}
