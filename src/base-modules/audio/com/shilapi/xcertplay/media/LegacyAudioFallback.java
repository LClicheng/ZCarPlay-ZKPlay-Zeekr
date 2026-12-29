package com.shilapi.xcertplay.media;

import android.media.AudioAttributes;
import com.shilapi.xcertplay.DiagnosticLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyAudioFallback.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\f0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/media/LegacyAudioFallback;", "", "<init>", "()V", "build", "T", "createLegacy", "Lkotlin/Function0;", "isInitialized", "Lkotlin/Function1;", "", "release", "", "createFallback", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "attributes", "Landroid/media/AudioAttributes;", "streamType", "", "TAG", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class LegacyAudioFallback {
    public static final LegacyAudioFallback INSTANCE = new LegacyAudioFallback();
    private static final String TAG = "xcertplay-usb";

    private LegacyAudioFallback() {
    }

    public final <T> T build(Function0<? extends T> createLegacy, Function1<? super T, Boolean> isInitialized, Function1<? super T, Unit> release, Function0<? extends T> createFallback) {
        T t;
        Intrinsics.checkNotNullParameter(createLegacy, "createLegacy");
        Intrinsics.checkNotNullParameter(isInitialized, "isInitialized");
        Intrinsics.checkNotNullParameter(release, "release");
        Intrinsics.checkNotNullParameter(createFallback, "createFallback");
        try {
            t = (T) createLegacy.invoke();
        } catch (RuntimeException unused) {
            t = null;
        }
        if (t != null) {
            if (((Boolean) isInitialized.invoke(t)).booleanValue()) {
                return t;
            }
            release.invoke(t);
        }
        return (T) createFallback.invoke();
    }

    public final AudioAttributes attributes(int streamType) {
        if (1 <= streamType && streamType < 11) {
            try {
                return new AudioAttributes.Builder().setLegacyStreamType(streamType).build();
            } catch (Exception e) {
                DiagnosticLog.w("xcertplay-usb", "legacy audio stream " + streamType + " rejected; keeping usage routing", e);
            }
        }
        return null;
    }
}
