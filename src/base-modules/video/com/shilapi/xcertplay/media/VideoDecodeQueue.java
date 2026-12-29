package com.shilapi.xcertplay.media;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoDecodeQueue.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001$B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eJ\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u0011J\u0010\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001fJ\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoDecodeQueue;", "", "maxFrames", "", "maxBytes", "<init>", "(II)V", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "notEmpty", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "jobs", "Ljava/util/ArrayDeque;", "Lcom/shilapi/xcertplay/media/VideoJob;", "queuedFrames", "queuedBytes", "", "backlogAfterCurrent", "Lcom/shilapi/xcertplay/media/VideoDecodeQueue$Backlog;", "offer", "", "job", "discardCurrentChain", "discardFrames", "discardFramesLocked", "poll", "timeoutMillis", "hasPendingDetachFor", "", "surface", "Landroid/view/Surface;", "hasPendingVisibleSurfaceChange", "currentSurface", "drain", "", "Backlog", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoDecodeQueue {
    private final ArrayDeque<VideoJob> jobs;
    private final ReentrantLock lock;
    private final int maxBytes;
    private final int maxFrames;
    private final Condition notEmpty;
    private long queuedBytes;
    private int queuedFrames;

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoDecodeQueue() {
        int i = 0;
        this(i, i, 3, null);
    }

    public VideoDecodeQueue(int i, int i2) {
        this.maxFrames = i;
        this.maxBytes = i2;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.notEmpty = reentrantLock.newCondition();
        this.jobs = new ArrayDeque<>();
    }

    public /* synthetic */ VideoDecodeQueue(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 60 : i, (i3 & 2) != 0 ? VideoDecoder.MAX_INPUT_SIZE : i2);
    }

    /* JADX INFO: compiled from: VideoDecodeQueue.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoDecodeQueue$Backlog;", "", "pendingFrames", "", "newestPendingReceivedNs", "", "<init>", "(ILjava/lang/Long;)V", "getPendingFrames", "()I", "getNewestPendingReceivedNs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(ILjava/lang/Long;)Lcom/shilapi/xcertplay/media/VideoDecodeQueue$Backlog;", "equals", "", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Backlog {
        private final Long newestPendingReceivedNs;
        private final int pendingFrames;

        public static /* synthetic */ Backlog copy$default(Backlog backlog, int i, Long l, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = backlog.pendingFrames;
            }
            if ((i2 & 2) != 0) {
                l = backlog.newestPendingReceivedNs;
            }
            return backlog.copy(i, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPendingFrames() {
            return this.pendingFrames;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getNewestPendingReceivedNs() {
            return this.newestPendingReceivedNs;
        }

        public final Backlog copy(int pendingFrames, Long newestPendingReceivedNs) {
            return new Backlog(pendingFrames, newestPendingReceivedNs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Backlog)) {
                return false;
            }
            Backlog backlog = (Backlog) other;
            return this.pendingFrames == backlog.pendingFrames && Intrinsics.areEqual(this.newestPendingReceivedNs, backlog.newestPendingReceivedNs);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.pendingFrames) * 31;
            Long l = this.newestPendingReceivedNs;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        public String toString() {
            return "Backlog(pendingFrames=" + this.pendingFrames + ", newestPendingReceivedNs=" + this.newestPendingReceivedNs + ")";
        }

        public Backlog(int i, Long l) {
            this.pendingFrames = i;
            this.newestPendingReceivedNs = l;
        }

        public final Long fpFetchNewestQueuedReceivedNs() {
            return this.newestPendingReceivedNs;
        }

        public final int fpFetchQueuedFrames() {
            return this.pendingFrames;
        }
    }

    public final Backlog fpBacklogAfterActive() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Iterator<VideoJob> it = this.jobs.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            int i = 0;
            Long lValueOf = null;
            while (it.hasNext()) {
                VideoJob next = it.next();
                if (!(next instanceof VideoJob.Frame)) {
                    break;
                }
                i++;
                lValueOf = Long.valueOf(lValueOf != null ? Math.max(lValueOf.longValue(), ((VideoJob.Frame) next).fpFetchReceivedNs()) : ((VideoJob.Frame) next).fpFetchReceivedNs());
            }
            return new Backlog(i, lValueOf);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void offer(VideoJob job) {
        Intrinsics.checkNotNullParameter(job, "job");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (job instanceof VideoJob.Frame) {
                if (this.queuedFrames >= this.maxFrames || this.queuedBytes + ((long) ((VideoJob.Frame) job).fpFetchNalus().length) > this.maxBytes) {
                    fpOpDiscardFramesLocked();
                    this.jobs.addLast(VideoJob.Resync.INSTANCE);
                }
                if (((VideoJob.Frame) job).fpFetchNalus().length > this.maxBytes) {
                    this.notEmpty.signal();
                    return;
                } else {
                    this.queuedFrames++;
                    this.queuedBytes += (long) ((VideoJob.Frame) job).fpFetchNalus().length;
                }
            }
            this.jobs.addLast(job);
            this.notEmpty.signal();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void fpDiscardActiveChain() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Iterator<VideoJob> it = this.jobs.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                VideoJob next = it.next();
                if (next instanceof VideoJob.Frame) {
                    it.remove();
                    this.queuedFrames--;
                    this.queuedBytes -= (long) ((VideoJob.Frame) next).fpFetchNalus().length;
                } else if (!Intrinsics.areEqual(next, VideoJob.Resync.INSTANCE)) {
                    return;
                } else {
                    it.remove();
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void fpOpDiscardFrames() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            fpOpDiscardFramesLocked();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    private final void fpOpDiscardFramesLocked() {
        Iterator<VideoJob> it = this.jobs.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            VideoJob next = it.next();
            if ((next instanceof VideoJob.Frame) || Intrinsics.areEqual(next, VideoJob.Resync.INSTANCE)) {
                it.remove();
            }
        }
        this.queuedFrames = 0;
        this.queuedBytes = 0L;
    }

    public final VideoJob poll(long timeoutMillis) throws InterruptedException {
        long nanos = TimeUnit.MILLISECONDS.toNanos(timeoutMillis);
        this.lock.lockInterruptibly();
        while (this.jobs.isEmpty()) {
            try {
                if (nanos > 0) {
                    nanos = this.notEmpty.awaitNanos(nanos);
                } else {
                    this.lock.unlock();
                    return null;
                }
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        VideoJob videoJobRemoveFirst = this.jobs.removeFirst();
        if (videoJobRemoveFirst instanceof VideoJob.Frame) {
            this.queuedFrames--;
            this.queuedBytes -= (long) ((VideoJob.Frame) videoJobRemoveFirst).fpFetchNalus().length;
        }
        this.lock.unlock();
        return videoJobRemoveFirst;
    }

    public final boolean fpHoldsQueuedUnmountFor(Surface surface) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        if (surface == null) {
            reentrantLock.unlock();
            return false;
        }
        try {
            Iterator<VideoJob> it = this.jobs.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                VideoJob next = it.next();
                if ((next instanceof VideoJob.DetachSurface) && ((VideoJob.DetachSurface) next).getRequest().getSurface() == surface) {
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean fpHoldsQueuedVisibleSurfaceChange(Surface surface) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Iterator<VideoJob> it = this.jobs.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                VideoJob next = it.next();
                if ((next instanceof VideoJob.SurfaceChanged) && ((VideoJob.SurfaceChanged) next).getSurface() != null && ((VideoJob.SurfaceChanged) next).getSurface() != surface) {
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final List<VideoJob> drain() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            ArrayList arrayList = new ArrayList(this.jobs.size());
            while (!this.jobs.isEmpty()) {
                arrayList.add(this.jobs.removeFirst());
            }
            this.queuedFrames = 0;
            this.queuedBytes = 0L;
            return arrayList;
        } finally {
            reentrantLock.unlock();
        }
    }
}
