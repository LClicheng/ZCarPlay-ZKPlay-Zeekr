package com.zcplay.ext.cinema;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.widget.Toast;
import com.zcplay.shell.api.ActivityDelegate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaPlaylistDocumentDelegate.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\"\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0002J\b\u0010\u0018\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaPlaylistDocumentDelegate;", "Lcom/zcplay/shell/api/ActivityDelegate;", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "handler", "Landroid/os/Handler;", "finished", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "finish", "onDestroy", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaPlaylistDocumentDelegate implements ActivityDelegate {
    public static final String ROUTE = "playlist-document";
    private final Activity activity;
    private final ExecutorService executor;
    private boolean finished;
    private final Handler handler;

    public CinemaPlaylistDocumentDelegate(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.executor = Executors.newSingleThreadExecutor();
        this.handler = new Handler(Looper.getMainLooper());
    }

    public boolean onBackPressed() {
        return super.onBackPressed();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        super.onMultiWindowModeChanged(z, configuration);
    }

    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    public void onPause() {
        super.onPause();
    }

    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        super.onPictureInPictureModeChanged(z, configuration);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public void onResume() {
        super.onResume();
    }

    public void onStart() {
        super.onStart();
    }

    public void onStop() {
        super.onStop();
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void onCreate(Bundle savedInstanceState) {
        Object obj;
        if (savedInstanceState != null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaPlaylistDocumentDelegate cinemaPlaylistDocumentDelegate = this;
            this.activity.startActivityForResult(CinemaPlaylistDocumentDelegateKt.fpTheaterPlaylistDocumentAct(), CinemaSourcesDialog.OPEN_PLAYLIST_REQUEST);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            Activity activity = this.activity;
            Toast.makeText(activity, CinemaLanguageKt.fpTheaterChinese(activity) ? "车机文件选择器不可用，可以粘贴订阅链接" : "File picker unavailable. Paste a subscription URL instead.", 1).show();
            finish();
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        if (requestCode != 22105) {
            return;
        }
        final Uri uri = null;
        if (data != null && (data2 = data.getData()) != null && resultCode == -1) {
            uri = data2;
        }
        if (uri == null) {
            finish();
        } else {
            this.executor.execute(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaPlaylistDocumentDelegate$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    CinemaPlaylistDocumentDelegate.onActivityResult$lambda$7(this.f$0, uri);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResult$lambda$7(final CinemaPlaylistDocumentDelegate cinemaPlaylistDocumentDelegate, Uri uri) {
        final Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(CinemaPlaylistDocumentDelegateKt.fpIngestTheaterPlaylistDocument(cinemaPlaylistDocumentDelegate.activity, uri));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        cinemaPlaylistDocumentDelegate.handler.post(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaPlaylistDocumentDelegate$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CinemaPlaylistDocumentDelegate.onActivityResult$lambda$7$lambda$6(this.f$0, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResult$lambda$7$lambda$6(CinemaPlaylistDocumentDelegate cinemaPlaylistDocumentDelegate, Object obj) {
        if (cinemaPlaylistDocumentDelegate.finished || cinemaPlaylistDocumentDelegate.activity.isDestroyed()) {
            return;
        }
        if (Result.isSuccess-impl(obj)) {
            CinemaDocumentImport cinemaDocumentImport = (CinemaDocumentImport) obj;
            cinemaPlaylistDocumentDelegate.activity.getSharedPreferences(CinemaSourcesDialog.OPTIONS, 0).edit().putString(CinemaSourcesDialog.IMPORTED_DOCUMENT, cinemaDocumentImport.getSource().getId()).apply();
            Activity activity = cinemaPlaylistDocumentDelegate.activity;
            Toast.makeText(activity, (CinemaLanguageKt.fpTheaterChinese(activity) ? "已导入 " : "Imported ") + cinemaDocumentImport.getSource().getChannels().size() + (CinemaLanguageKt.fpTheaterChinese(cinemaPlaylistDocumentDelegate.activity) ? " 个频道" : " channels"), 0).show();
        }
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            Activity activity2 = cinemaPlaylistDocumentDelegate.activity;
            Activity activity3 = activity2;
            String str = CinemaLanguageKt.fpTheaterChinese(activity2) ? "导入失败 · " : "Import failed · ";
            IllegalArgumentException illegalArgumentException = th instanceof IllegalArgumentException ? (IllegalArgumentException) th : null;
            String message = illegalArgumentException != null ? illegalArgumentException.getMessage() : null;
            if (message == null) {
                message = "";
            }
            String strFpTheaterState = CinemaLanguageKt.fpTheaterState(message, CinemaLanguageKt.fpTheaterChinese(cinemaPlaylistDocumentDelegate.activity));
            if (StringsKt.isBlank(strFpTheaterState)) {
                strFpTheaterState = CinemaLanguageKt.fpTheaterChinese(cinemaPlaylistDocumentDelegate.activity) ? "无法读取 M3U 文件" : "Cannot read M3U file";
            }
            Toast.makeText(activity3, str + ((Object) strFpTheaterState), 1).show();
        }
        cinemaPlaylistDocumentDelegate.finish();
    }

    private final void finish() {
        this.finished = true;
        this.activity.finish();
    }

    public void onDestroy() {
        this.finished = true;
        this.executor.shutdownNow();
        this.handler.removeCallbacksAndMessages(null);
    }
}
