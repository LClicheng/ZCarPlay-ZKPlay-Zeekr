package com.zcplay.ext.cinema;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DlnaMediaRenderer.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u0017\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\bH&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0005H&J(\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\b\u0010!\u001a\u00020\u0003H&J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010#\u001a\u00020\u0003H&J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001fH\u0016J\b\u0010&\u001a\u00020\u0015H\u0016J\u0010\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0015H\u0016J\b\u0010)\u001a\u00020*H&¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/zcplay/ext/cinema/DlnaRendererListener;", "", "onDlnaSetUri", "", "uri", "", "title", "autoPlay", "", "onDlnaPlay", "onDlnaPlayWithSpeed", "speed", "", "(Ljava/lang/Float;)V", "onDlnaPause", "onDlnaStop", "onDlnaSeek", "positionMs", "", "onDlnaSetVolume", "percent", "", "onDlnaSetMute", "muted", "onWebCastImage", "imageBytes", "", "onWebImportSource", "name", "address", "channels", "", "Lcom/zcplay/ext/cinema/CinemaChannel;", "onWebToggleSurround", "onWebSetSpeed", "onWebSwitchDisplay", "queryWebDisplays", "Lcom/zcplay/ext/cinema/CinemaDisplayChoice;", "queryWebActiveDisplay", "onWebSelectDisplay", "displayId", "queryDlnaSnapshot", "Lcom/zcplay/ext/cinema/DlnaPlaybackSnapshot;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DlnaRendererListener {
    void onDlnaPause();

    void onDlnaPlay();

    void onDlnaSeek(long positionMs);

    void onDlnaSetMute(boolean muted);

    void onDlnaSetUri(String uri, String title, boolean autoPlay);

    void onDlnaSetVolume(int percent);

    void onDlnaStop();

    void onWebCastImage(byte[] imageBytes, String title);

    default boolean onWebSelectDisplay(int displayId) {
        return false;
    }

    default boolean onWebSetSpeed(float speed) {
        return false;
    }

    void onWebSwitchDisplay();

    void onWebToggleSurround();

    DlnaPlaybackSnapshot queryDlnaSnapshot();

    default int queryWebActiveDisplay() {
        return 0;
    }

    /* JADX INFO: compiled from: DlnaMediaRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void fpOnDlnaStreamWithVel(DlnaRendererListener dlnaRendererListener, Float f) {
            DlnaRendererListener.super.onDlnaPlayWithSpeed(f);
        }

        @Deprecated
        public static void fpOnWebIngestOrigin(DlnaRendererListener dlnaRendererListener, String str, String str2, List<CinemaChannel> list) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(list, "channels");
            DlnaRendererListener.super.onWebImportSource(str, str2, list);
        }

        @Deprecated
        public static boolean fpOnWebAssignVel(DlnaRendererListener dlnaRendererListener, float f) {
            return DlnaRendererListener.super.onWebSetSpeed(f);
        }

        @Deprecated
        public static List<CinemaDisplayChoice> fpProbeWebDisplays(DlnaRendererListener dlnaRendererListener) {
            return DlnaRendererListener.super.queryWebDisplays();
        }

        @Deprecated
        public static int fpProbeWebLivePanel(DlnaRendererListener dlnaRendererListener) {
            return DlnaRendererListener.super.queryWebActiveDisplay();
        }

        @Deprecated
        public static boolean fpOnWebSelectPanel(DlnaRendererListener dlnaRendererListener, int i) {
            return DlnaRendererListener.super.onWebSelectDisplay(i);
        }
    }

    default void onDlnaPlayWithSpeed(Float speed) {
        onDlnaPlay();
    }

    default void onWebImportSource(String name, String address, List<CinemaChannel> channels) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(channels, "channels");
        throw new IllegalStateException("Source storage unavailable".toString());
    }

    default List<CinemaDisplayChoice> queryWebDisplays() {
        return CollectionsKt.emptyList();
    }
}
