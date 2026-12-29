package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlaySession.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J5\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0016¢\u0006\u0002\u0010\nJ>\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0016J6\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0016J6\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0016J>\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0016J \u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001e\u0010\u0015\u001a\u00020\u00132\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0017H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0019H\u0016¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onScreen", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "type", "stream", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Lcom/shilapi/xcertplay/airplay/AirPlaySession;ILjava/util/Map;)Ljava/lang/Integer;", "onAudio", "onDataStream", "onBufferedAudio", "onBufferedAudioControl", "method", "body", "onFeedback", "onTeardown", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onSessionClosed", "setIapTunnelHandler", "handler", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onSetupResponseSent", "onAudioDuck", "ducked", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AirPlayMediaHandler {
    default java.util.Map<java.lang.String, java.lang.Object> onAudio(com.shilapi.xcertplay.airplay.AirPlaySession session, int type, java.util.Map<java.lang.String, ? extends java.lang.Object> stream) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        return null;
    }

    default void onAudioDuck(com.shilapi.xcertplay.airplay.AirPlaySession session, boolean ducked) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
    }

    default java.util.Map<java.lang.String, java.lang.Object> onBufferedAudio(com.shilapi.xcertplay.airplay.AirPlaySession session, java.util.Map<java.lang.String, ? extends java.lang.Object> stream) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        return null;
    }

    default java.util.Map<java.lang.String, java.lang.Object> onBufferedAudioControl(com.shilapi.xcertplay.airplay.AirPlaySession session, java.lang.String method, java.util.Map<java.lang.String, ? extends java.lang.Object> body) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
        return null;
    }

    default java.util.Map<java.lang.String, java.lang.Object> onDataStream(com.shilapi.xcertplay.airplay.AirPlaySession session, java.util.Map<java.lang.String, ? extends java.lang.Object> stream) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        return null;
    }

    default java.util.Map<java.lang.String, java.lang.Object> onFeedback(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        return null;
    }

    default java.lang.Integer onScreen(com.shilapi.xcertplay.airplay.AirPlaySession session, int type, java.util.Map<java.lang.String, ? extends java.lang.Object> stream) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        return null;
    }

    default void onSessionClosed(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
    }

    default void onSetupResponseSent(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
    }

    default void onTeardown(com.shilapi.xcertplay.airplay.AirPlaySession session, int type) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
    }

    default void setIapTunnelHandler(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> handler) {
    }

    /* JADX INFO: compiled from: AirPlaySession.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static java.lang.Integer fpOnSurface(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "stream");
            return com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.onScreen(airPlaySession, i, map);
        }

        @java.lang.Deprecated
        public static java.util.Map<java.lang.String, java.lang.Object> fpOnSound(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "stream");
            return com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.onAudio(airPlaySession, i, map);
        }

        @java.lang.Deprecated
        public static java.util.Map<java.lang.String, java.lang.Object> fpOnPayloadStream(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "stream");
            return com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.onDataStream(airPlaySession, map);
        }

        @java.lang.Deprecated
        public static java.util.Map<java.lang.String, java.lang.Object> fpOnBufferedSound(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "stream");
            return com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.onBufferedAudio(airPlaySession, map);
        }

        @java.lang.Deprecated
        public static java.util.Map<java.lang.String, java.lang.Object> fpOnBufferedSoundControl(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.String str, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "method");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "body");
            return com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.onBufferedAudioControl(airPlaySession, str, map);
        }

        @java.lang.Deprecated
        public static java.util.Map<java.lang.String, java.lang.Object> fpOpOnFeedback(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            return com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.onFeedback(airPlaySession);
        }

        @java.lang.Deprecated
        public static void fpOpOnTeardown(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.onTeardown(airPlaySession, i);
        }

        @java.lang.Deprecated
        public static void fpOnSessClosed(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.onSessionClosed(airPlaySession);
        }

        @java.lang.Deprecated
        public static void fpAssignIapTunnelProc(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> function1) {
            com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.setIapTunnelHandler(function1);
        }

        @java.lang.Deprecated
        public static void fpOnSetupRespSent(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.onSetupResponseSent(airPlaySession);
        }

        @java.lang.Deprecated
        public static void fpOnSoundDuck(com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            com.shilapi.xcertplay.airplay.AirPlayMediaHandler.super.onAudioDuck(airPlaySession, z);
        }
    }
}
