package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiScanPause.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000bH&J,\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000bH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiScanPauseControl;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "acquire", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "app", "Landroid/content/Context;", "owner", "current", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "release", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WifiScanPauseControl {
    void acquire(android.content.Context app, java.lang.Object owner, kotlin.jvm.functions.Function0<java.lang.Boolean> current, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log);

    void release(android.content.Context app, java.lang.Object owner, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log);
}
