package com.zcplay.ext.cinema;

import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: CinemaAudioPipeline.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u0006\u0010 \u001a\u00020\u001cJ\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001cJ\u000e\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001cJ\b\u0010'\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0010\u0010\tR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0013\u0010\tR\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0016\u0010\tR\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0019\u0010\tR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zcplay/ext/cinema/CinemaCarPlayBridge;", "", "<init>", "()V", "BRIDGE_CLASS", "", "fMedia", "Ljava/lang/reflect/Field;", "getFMedia", "()Ljava/lang/reflect/Field;", "fMedia$delegate", "Lkotlin/Lazy;", "fNav", "getFNav", "fNav$delegate", "fVoice", "getFVoice", "fVoice$delegate", "fNavEnded", "getFNavEnded", "fNavEnded$delegate", "fMusicGranted", "getFMusicGranted", "fMusicGranted$delegate", "fExtMedia", "getFExtMedia", "fExtMedia$delegate", "mirrorActive", "", "exoActive", "resolveField", "name", "isAvailable", "readSnapshot", "Lcom/zcplay/ext/cinema/CarPlayAudioCoexistenceSnapshot;", "setMirrorAudioActive", "", "active", "setExoAudioActive", "publishExternalActive", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaCarPlayBridge {
    private static final String BRIDGE_CLASS = "com.shilapi.xcertplay.CarPlayAudioCoexistenceBridge";
    private static volatile boolean exoActive;
    private static volatile boolean mirrorActive;
    public static final CinemaCarPlayBridge INSTANCE = new CinemaCarPlayBridge();

    /* JADX INFO: renamed from: fMedia$delegate, reason: from kotlin metadata */
    private static final Lazy fMedia = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaCarPlayBridge$$ExternalSyntheticLambda0
        public final Object invoke() {
            return CinemaCarPlayBridge.fMedia_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: fNav$delegate, reason: from kotlin metadata */
    private static final Lazy fNav = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaCarPlayBridge$$ExternalSyntheticLambda1
        public final Object invoke() {
            return CinemaCarPlayBridge.fNav_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: fVoice$delegate, reason: from kotlin metadata */
    private static final Lazy fVoice = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaCarPlayBridge$$ExternalSyntheticLambda2
        public final Object invoke() {
            return CinemaCarPlayBridge.fVoice_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: fNavEnded$delegate, reason: from kotlin metadata */
    private static final Lazy fNavEnded = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaCarPlayBridge$$ExternalSyntheticLambda3
        public final Object invoke() {
            return CinemaCarPlayBridge.fNavEnded_delegate$lambda$3();
        }
    });

    /* JADX INFO: renamed from: fMusicGranted$delegate, reason: from kotlin metadata */
    private static final Lazy fMusicGranted = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaCarPlayBridge$$ExternalSyntheticLambda4
        public final Object invoke() {
            return CinemaCarPlayBridge.fMusicGranted_delegate$lambda$4();
        }
    });

    /* JADX INFO: renamed from: fExtMedia$delegate, reason: from kotlin metadata */
    private static final Lazy fExtMedia = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaCarPlayBridge$$ExternalSyntheticLambda5
        public final Object invoke() {
            return CinemaCarPlayBridge.fExtMedia_delegate$lambda$5();
        }
    });

    private CinemaCarPlayBridge() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field fMedia_delegate$lambda$0() {
        return INSTANCE.fpLocateField("carPlayMediaActive");
    }

    private final Field fpFetchFMedia() {
        return (Field) fMedia.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field fNav_delegate$lambda$1() {
        return INSTANCE.fpLocateField("carPlayNavigationActive");
    }

    private final Field fpFetchFNav() {
        return (Field) fNav.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field fVoice_delegate$lambda$2() {
        return INSTANCE.fpLocateField("carPlayPriorityVoiceActive");
    }

    private final Field fpFetchFSpeech() {
        return (Field) fVoice.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field fNavEnded_delegate$lambda$3() {
        return INSTANCE.fpLocateField("lastCarPlayNavEndedAtMs");
    }

    private final Field fpFetchFNavEnded() {
        return (Field) fNavEnded.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field fMusicGranted_delegate$lambda$4() {
        return INSTANCE.fpLocateField("lastCarPlayMusicGrantedAtMs");
    }

    private final Field fpFetchFTrackGranted() {
        return (Field) fMusicGranted.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field fExtMedia_delegate$lambda$5() {
        return INSTANCE.fpLocateField("externalPluginMediaActive");
    }

    private final Field fpFetchFExtMedia() {
        return (Field) fExtMedia.getValue();
    }

    private final Field fpLocateField(String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            CinemaCarPlayBridge cinemaCarPlayBridge = this;
            obj = Result.constructor-impl(Class.forName(BRIDGE_CLASS).getField(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Field) obj;
    }

    public final boolean isAvailable() {
        return (fpFetchFMedia() == null || fpFetchFNav() == null) ? false : true;
    }

    public final CarPlayAudioCoexistenceSnapshot fpScanSnapshot() {
        Object obj;
        Field fieldFpFetchFMedia = fpFetchFMedia();
        Field fieldFpFetchFNav = fpFetchFNav();
        if (fieldFpFetchFMedia == null || fieldFpFetchFNav == null) {
            return new CarPlayAudioCoexistenceSnapshot(false, false, false, false, 0L, 0L, 62, null);
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaCarPlayBridge cinemaCarPlayBridge = this;
            boolean z = fieldFpFetchFMedia.getBoolean(null);
            boolean z2 = fieldFpFetchFNav.getBoolean(null);
            Field fieldFpFetchFSpeech = fpFetchFSpeech();
            boolean z3 = fieldFpFetchFSpeech != null ? fieldFpFetchFSpeech.getBoolean(null) : false;
            Field fieldFpFetchFNavEnded = fpFetchFNavEnded();
            long j = fieldFpFetchFNavEnded != null ? fieldFpFetchFNavEnded.getLong(null) : 0L;
            Field fieldFpFetchFTrackGranted = fpFetchFTrackGranted();
            obj = Result.constructor-impl(new CarPlayAudioCoexistenceSnapshot(true, z, z2, z3, j, fieldFpFetchFTrackGranted != null ? fieldFpFetchFTrackGranted.getLong(null) : 0L));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        CarPlayAudioCoexistenceSnapshot carPlayAudioCoexistenceSnapshot = new CarPlayAudioCoexistenceSnapshot(false, false, false, false, 0L, 0L, 62, null);
        if (Result.isFailure-impl(obj)) {
            obj = carPlayAudioCoexistenceSnapshot;
        }
        return (CarPlayAudioCoexistenceSnapshot) obj;
    }

    public final void fpAssignFlipSoundLive(boolean z) {
        if (mirrorActive == z) {
            return;
        }
        mirrorActive = z;
        fpPublishOuterLive();
    }

    public final void fpAssignExoSoundLive(boolean z) {
        if (exoActive == z) {
            return;
        }
        exoActive = z;
        fpPublishOuterLive();
    }

    private final void fpPublishOuterLive() {
        Field fieldFpFetchFExtMedia = fpFetchFExtMedia();
        if (fieldFpFetchFExtMedia == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaCarPlayBridge cinemaCarPlayBridge = this;
            fieldFpFetchFExtMedia.setBoolean(null, mirrorActive || exoActive);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
