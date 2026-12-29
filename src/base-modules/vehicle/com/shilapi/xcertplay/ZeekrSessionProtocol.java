package com.shilapi.xcertplay;

import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZeekrSessionProtocol.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\fJ*\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrSessionProtocol;", "", "<init>", "()V", "LAUNCH_ACTION", "", "REQUEST_STATUS", "SELECT_SOURCE", "status", "Landroid/os/Bundle;", "packageName", "icon", "", "playing", "", "connected", "sourceType", "metadata", "Landroid/support/v4/media/MediaMetadataCompat;", "base", "launchUri", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrSessionProtocol {
    public static final ZeekrSessionProtocol INSTANCE = new ZeekrSessionProtocol();
    public static final String LAUNCH_ACTION = "com.shilapi.xcertplay.CARPLAY_SOURCE";
    public static final String REQUEST_STATUS = "requestUpdateAppStatus";
    public static final String SELECT_SOURCE = "onSourceSelected";

    private ZeekrSessionProtocol() {
    }

    public static /* synthetic */ Bundle status$default(ZeekrSessionProtocol zeekrSessionProtocol, String str, int i, boolean z, boolean z2, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z2 = true;
        }
        boolean z3 = z2;
        if ((i3 & 16) != 0) {
            i2 = 38;
        }
        return zeekrSessionProtocol.status(str, i, z, z3, i2);
    }

    public final Bundle status(String packageName, int icon, boolean playing, boolean connected, int sourceType) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Bundle bundle = new Bundle();
        bundle.putString("packageName", packageName);
        bundle.putString("appName", "CarPlay");
        int i = 2;
        bundle.putInt("connectState", connected ? 1 : 2);
        if (!connected) {
            sourceType = -1;
        }
        bundle.putInt("sourceType", sourceType);
        bundle.putInt("iconResourceId", icon);
        bundle.putString("launchAction", LAUNCH_ACTION);
        if (connected && playing) {
            i = 3;
        }
        bundle.putInt("playState", i);
        return bundle;
    }

    public static /* synthetic */ MediaMetadataCompat metadata$default(ZeekrSessionProtocol zeekrSessionProtocol, MediaMetadataCompat mediaMetadataCompat, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 38;
        }
        return zeekrSessionProtocol.metadata(mediaMetadataCompat, str, str2, i);
    }

    public final MediaMetadataCompat metadata(MediaMetadataCompat base, String packageName, String launchUri, int sourceType) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(launchUri, "launchUri");
        MediaMetadataCompat mediaMetadataCompatBuild = (base != null ? new MediaMetadataCompat.Builder(base) : new MediaMetadataCompat.Builder()).putLong("android.media.metadata.SOURCE_TYPE", sourceType).putString("android.media.metadata.APP_PACKAGE", packageName).putString("android.media.metadata.APP_NAME", "CarPlay").putString("android.media.metadata.LAUNCH_INTENT", launchUri).putString("android.media.metadata.PLAYER_INTENT", launchUri).putLong("android.media.metadata.SUPPORT_FAVORITE", 0L).build();
        Intrinsics.checkNotNullExpressionValue(mediaMetadataCompatBuild, "build(...)");
        return mediaMetadataCompatBuild;
    }
}
