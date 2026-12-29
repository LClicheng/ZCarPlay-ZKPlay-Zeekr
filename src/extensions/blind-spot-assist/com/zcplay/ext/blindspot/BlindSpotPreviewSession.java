package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotCameraController.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotPreviewSession;", "", "generation", "", "cameraId", "", "input", "<init>", "(ILjava/lang/String;Ljava/lang/Object;)V", "getGeneration", "()I", "getCameraId", "()Ljava/lang/String;", "getInput", "()Ljava/lang/Object;", "firstFrameAtMs", "", "getFirstFrameAtMs", "()J", "setFirstFrameAtMs", "(J)V", "accepts", "", "currentGeneration", "currentId", "frameInput", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotPreviewSession {
    private final String cameraId;
    private volatile long firstFrameAtMs;
    private final int generation;
    private final Object input;

    public BlindSpotPreviewSession(int i, String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "cameraId");
        Intrinsics.checkNotNullParameter(obj, "input");
        this.generation = i;
        this.cameraId = str;
        this.input = obj;
    }

    public final int getGeneration() {
        return this.generation;
    }

    public final String getCameraId() {
        return this.cameraId;
    }

    public final Object getInput() {
        return this.input;
    }

    public final void fpAssignInitialSliceAtMs(long j) {
        this.firstFrameAtMs = j;
    }

    /* JADX INFO: renamed from: fpFetchInitialSliceAtMs, reason: from getter */
    public final long getFirstFrameAtMs() {
        return this.firstFrameAtMs;
    }

    public final boolean accepts(int currentGeneration, String currentId, Object frameInput) {
        Intrinsics.checkNotNullParameter(currentId, "currentId");
        Intrinsics.checkNotNullParameter(frameInput, "frameInput");
        return this.generation == currentGeneration && Intrinsics.areEqual(this.cameraId, currentId) && this.input == frameInput;
    }
}
