package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayVideoListener.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&J&\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH&J\b\u0010\u000e\u001a\u00020\u0006H&J\b\u0010\u000f\u001a\u00020\u0006H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayVideoListener;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readParked", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "()Ljava/lang/Boolean;", "onVideoAllowedChanged", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "allowed", "onVideoMessage", "streamId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onVideoUiRequested", "onVideoSessionEnded", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CarPlayVideoListener {
    void onVideoAllowedChanged(boolean allowed);

    void onVideoMessage(long streamId, java.util.Map<java.lang.String, ? extends java.lang.Object> message);

    void onVideoSessionEnded();

    void onVideoUiRequested();

    java.lang.Boolean readParked();
}
