package com.shilapi.xcertplay.media;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallSpeaker.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\u0004R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/media/CallSpeaker;", "", "undo", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "restore", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class CallSpeaker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function0<Unit> undo;

    public /* synthetic */ CallSpeaker(Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0);
    }

    private CallSpeaker(Function0<Unit> function0) {
        this.undo = function0;
    }

    public final void restore() {
        Function0<Unit> function0 = this.undo;
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: CallSpeaker.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/media/CallSpeaker$Companion;", "", "<init>", "()V", "on", "Lcom/shilapi/xcertplay/media/CallSpeaker;", "manager", "Landroid/media/AudioManager;", "sdk", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ CallSpeaker on$default(Companion companion, AudioManager audioManager, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = Build.VERSION.SDK_INT;
            }
            return companion.on(audioManager, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final CallSpeaker on(final AudioManager manager, int sdk) {
            Object obj;
            CallSpeaker callSpeaker;
            Object next;
            Intrinsics.checkNotNullParameter(manager, "manager");
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                if (sdk >= 31) {
                    List<AudioDeviceInfo> availableCommunicationDevices = manager.getAvailableCommunicationDevices();
                    Intrinsics.checkNotNullExpressionValue(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
                    Iterator<T> it = availableCommunicationDevices.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((AudioDeviceInfo) next).getType() != 2);
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
                    if (audioDeviceInfo == null || !manager.setCommunicationDevice(audioDeviceInfo)) {
                        return null;
                    }
                    callSpeaker = new CallSpeaker(new Function0() { // from class: com.shilapi.xcertplay.media.CallSpeaker$Companion$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return CallSpeaker.Companion.on$lambda$3$lambda$1(manager);
                        }
                    }, objArr2 == true ? 1 : 0);
                } else {
                    final boolean zIsSpeakerphoneOn = manager.isSpeakerphoneOn();
                    manager.setSpeakerphoneOn(true);
                    callSpeaker = new CallSpeaker(new Function0() { // from class: com.shilapi.xcertplay.media.CallSpeaker$Companion$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return CallSpeaker.Companion.on$lambda$3$lambda$2(manager, zIsSpeakerphoneOn);
                        }
                    }, objArr == true ? 1 : 0);
                }
                obj = Result.constructor-impl(callSpeaker);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            return (CallSpeaker) (Result.isFailure-impl(obj) ? null : obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit on$lambda$3$lambda$1(AudioManager audioManager) {
            audioManager.clearCommunicationDevice();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit on$lambda$3$lambda$2(AudioManager audioManager, boolean z) {
            audioManager.setSpeakerphoneOn(z);
            return Unit.INSTANCE;
        }
    }
}
