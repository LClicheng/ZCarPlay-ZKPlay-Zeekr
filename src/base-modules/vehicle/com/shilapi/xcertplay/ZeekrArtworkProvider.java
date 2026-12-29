package com.shilapi.xcertplay;

import android.net.Uri;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import androidx.core.content.FileProvider;
import com.shilapi.xcertplay.host.R;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZeekrMediaCenterAdapter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrArtworkProvider;", "Landroidx/core/content/FileProvider;", "<init>", "()V", "nextReadLog", "Ljava/util/concurrent/atomic/AtomicLong;", "openFile", "Landroid/os/ParcelFileDescriptor;", "uri", "Landroid/net/Uri;", "mode", "", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrArtworkProvider extends FileProvider {
    private final AtomicLong nextReadLog;

    public ZeekrArtworkProvider() {
        super(R.xml.zeekr_artwork_paths);
        this.nextReadLog = new AtomicLong();
    }

    public ParcelFileDescriptor openFile(Uri uri, String mode) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(mode, "mode");
        ParcelFileDescriptor parcelFileDescriptorOpenFile = super.openFile(uri, mode);
        if (parcelFileDescriptorOpenFile == null) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.nextReadLog.get();
        if (jElapsedRealtime >= j && this.nextReadLog.compareAndSet(j, jElapsedRealtime + 2000)) {
            try {
                Result.Companion companion = Result.Companion;
                ZeekrArtworkProvider zeekrArtworkProvider = this;
                MediaIntegrationDiagnostics.record$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-cover-read", "callerUid=" + Binder.getCallingUid() + " bytes=" + parcelFileDescriptorOpenFile.getStatSize(), (Throwable) null, 4, (Object) null);
                Result.constructor-impl(Unit.INSTANCE);
                return parcelFileDescriptorOpenFile;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        return parcelFileDescriptorOpenFile;
    }
}
