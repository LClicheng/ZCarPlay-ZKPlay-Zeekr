package com.shilapi.xcertplay;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;

/**
 * 车载视频播放页安全收口辅助类：
 * 在 CarPlayVideo.detach() 断开会话时，确保主线程安全关闭残留的 CarPlayVideoActivity。
 */
public final class CarPlayVideoCloser {
    private CarPlayVideoCloser() {}

    public static void finishOnMain(Handler mainHandler, final Activity activity) {
        if (activity == null) {
            return;
        }
        Runnable finishTask = new Runnable() {
            @Override
            public void run() {
                try {
                    if (!activity.isFinishing() && !activity.isDestroyed()) {
                        activity.finish();
                    }
                } catch (Throwable ignored) {
                }
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper()) {
            finishTask.run();
        } else if (mainHandler != null) {
            mainHandler.post(finishTask);
        } else {
            new Handler(Looper.getMainLooper()).post(finishTask);
        }
    }
}
