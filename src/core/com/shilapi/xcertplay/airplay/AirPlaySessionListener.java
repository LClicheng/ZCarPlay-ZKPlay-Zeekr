package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlaySession.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J.\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00122\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aH\u0016J.\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onTcpAccepted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "event", "Lcom/shilapi/xcertplay/airplay/AirPlayTcpAccepted;", "onSessionActive", "session", "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "onSessionEnded", "onVideoFrameRendered", "onCornerMask", "png", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "displayWidth", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onTransportError", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onDeviceInfo", "info", "Lcom/shilapi/xcertplay/airplay/AirPlayDeviceInfo;", "onHostUiRequested", "onCommand", "type", "params", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onRemoteControlMessage", "streamId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onVideoPlaybackUiRequested", "wantsTrace", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getWantsTrace", "()Z", "onDebugLog", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AirPlaySessionListener {
    default boolean getWantsTrace() {
        return true;
    }

    default void onCommand(com.shilapi.xcertplay.airplay.AirPlaySession session, java.lang.String type, java.util.Map<java.lang.String, ? extends java.lang.Object> params) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(type, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
    }

    default void onCornerMask(com.shilapi.xcertplay.airplay.AirPlaySession session, byte[] png, int displayWidth) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(png, "png");
    }

    default void onDebugLog(java.lang.String message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
    }

    default void onDeviceInfo(com.shilapi.xcertplay.airplay.AirPlaySession session, com.shilapi.xcertplay.airplay.AirPlayDeviceInfo info) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
    }

    default void onHostUiRequested(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
    }

    default void onRemoteControlMessage(com.shilapi.xcertplay.airplay.AirPlaySession session, long streamId, java.util.Map<java.lang.String, ? extends java.lang.Object> message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
    }

    default void onSessionActive(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
    }

    default void onSessionEnded(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
    }

    default void onTcpAccepted(com.shilapi.xcertplay.airplay.AirPlayTcpAccepted event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
    }

    default void onTransportError(java.lang.String message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
    }

    default void onVideoFrameRendered(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
    }

    default void onVideoPlaybackUiRequested(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
    }

    /* JADX INFO: compiled from: AirPlaySession.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static void fpOpOnTcpAccepted(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayTcpAccepted airPlayTcpAccepted) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayTcpAccepted, "event");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onTcpAccepted(airPlayTcpAccepted);
        }

        @java.lang.Deprecated
        public static void onSessionActive(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onSessionActive(airPlaySession);
        }

        @java.lang.Deprecated
        public static void fpOnSessEnded(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onSessionEnded(airPlaySession);
        }

        @java.lang.Deprecated
        public static void fpOnVisualSliceRendered(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onVideoFrameRendered(airPlaySession);
        }

        @java.lang.Deprecated
        public static void fpOpOnCornerMask(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, byte[] bArr, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "png");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onCornerMask(airPlaySession, bArr, i);
        }

        @java.lang.Deprecated
        public static void fpOnLinkFault(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onTransportError(str);
        }

        @java.lang.Deprecated
        public static void fpOnNodeMeta(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, com.shilapi.xcertplay.airplay.AirPlayDeviceInfo airPlayDeviceInfo) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayDeviceInfo, "info");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onDeviceInfo(airPlaySession, airPlayDeviceInfo);
        }

        @java.lang.Deprecated
        public static void fpOnPeerUiRequested(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onHostUiRequested(airPlaySession);
        }

        @java.lang.Deprecated
        public static void onCommand(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.String str, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "type");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "params");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onCommand(airPlaySession, str, map);
        }

        @java.lang.Deprecated
        public static void fpOnPeerControlPacket(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, long j, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "message");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onRemoteControlMessage(airPlaySession, j, map);
        }

        @java.lang.Deprecated
        public static void fpOnVisualPlaybackUiRequested(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onVideoPlaybackUiRequested(airPlaySession);
        }

        @java.lang.Deprecated
        public static boolean fpFetchWantsTrace(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener) {
            return com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.getWantsTrace();
        }

        @java.lang.Deprecated
        public static void fpOnDebugTrace(com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
            com.shilapi.xcertplay.airplay.AirPlaySessionListener.super.onDebugLog(str);
        }
    }
}
