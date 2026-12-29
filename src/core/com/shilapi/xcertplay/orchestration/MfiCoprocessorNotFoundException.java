package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: MfiRuntime.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/MfiCoprocessorNotFoundException;", "Ljava/io/IOException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MfiCoprocessorNotFoundException extends java.io.IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public MfiCoprocessorNotFoundException() {
        java.lang.String str = null;
        this(str, 1, str);
    }

    public /* synthetic */ MfiCoprocessorNotFoundException(java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "No MFi authentication coprocessor responded to the device probe" : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfiCoprocessorNotFoundException(java.lang.String str) {
        super(str);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
    }
}
