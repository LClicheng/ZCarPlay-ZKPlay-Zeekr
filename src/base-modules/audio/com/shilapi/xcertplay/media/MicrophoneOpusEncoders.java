package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MicrophoneOpusEncoder.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ<\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/media/MicrophoneOpusEncoders;", "", "<init>", "()V", "createVerified", "Lcom/shilapi/xcertplay/media/MicrophoneOpusEncoder;", "bitrate", "", "report", "Lkotlin/Function1;", "", "", "platform", "software", "preferSoftware", "", "create", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MicrophoneOpusEncoders {
    public static final MicrophoneOpusEncoders INSTANCE = new MicrophoneOpusEncoders();

    private MicrophoneOpusEncoders() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MicrophoneOpusEncoder createVerified$default(MicrophoneOpusEncoders microphoneOpusEncoders, int i, Function1 function1, Function1 function2, Function1 function3, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = new Function1() { // from class: com.shilapi.xcertplay.media.MicrophoneOpusEncoders$$ExternalSyntheticLambda0
                public final Object invoke(Object obj2) {
                    return MicrophoneOpusEncoders.createVerified$lambda$0((String) obj2);
                }
            };
        }
        Function1 function4 = function1;
        if ((i2 & 4) != 0) {
            function2 = new Function1() { // from class: com.shilapi.xcertplay.media.MicrophoneOpusEncoders$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2) {
                    return MicrophoneOpusEncoders.createVerified$lambda$1(((Integer) obj2).intValue());
                }
            };
        }
        Function1 function5 = function2;
        if ((i2 & 8) != 0) {
            function3 = new Function1() { // from class: com.shilapi.xcertplay.media.MicrophoneOpusEncoders$$ExternalSyntheticLambda2
                public final Object invoke(Object obj2) {
                    return MicrophoneOpusEncoders.createVerified$lambda$2(((Integer) obj2).intValue());
                }
            };
        }
        Function1 function6 = function3;
        if ((i2 & 16) != 0) {
            z = false;
        }
        return microphoneOpusEncoders.fpSpawnVerified(i, function4, function5, function6, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createVerified$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpusEncoder createVerified$lambda$1(int i) {
        return new OpusEncoder(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SoftwareOpusEncoder createVerified$lambda$2(int i) {
        return new SoftwareOpusEncoder(i, 0, null, null, 14, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    public final MicrophoneOpusEncoder fpSpawnVerified(final int i, Function1<? super String, Unit> function1, final Function1<? super Integer, ? extends MicrophoneOpusEncoder> function2, final Function1<? super Integer, ? extends MicrophoneOpusEncoder> function3, boolean z) {
        Object obj;
        MicrophoneOpusEncoder microphoneOpusEncoder;
        MicrophoneOpusEncoder microphoneOpusEncoderCreate;
        MicrophoneOpusEncoders$createVerified$alternate$2 microphoneOpusEncoders$createVerified$alternate$2;
        Intrinsics.checkNotNullParameter(function1, "report");
        Intrinsics.checkNotNullParameter(function2, "platform");
        Intrinsics.checkNotNullParameter(function3, "software");
        if (z) {
            try {
                Result.Companion companion = Result.Companion;
                MicrophoneOpusEncoders microphoneOpusEncoders = this;
                obj = Result.constructor-impl((MicrophoneOpusEncoder) function3.invoke(Integer.valueOf(i)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            microphoneOpusEncoder = (MicrophoneOpusEncoder) obj;
            if (microphoneOpusEncoder == null) {
                microphoneOpusEncoder = null;
            } else if (!microphoneOpusEncoder.getAvailable()) {
                microphoneOpusEncoder.close();
                microphoneOpusEncoder = null;
            }
        } else {
            microphoneOpusEncoder = null;
        }
        if (microphoneOpusEncoder == null) {
            microphoneOpusEncoderCreate = create(i, function2, function3);
            if (microphoneOpusEncoderCreate == null) {
                return null;
            }
        } else {
            microphoneOpusEncoderCreate = microphoneOpusEncoder;
        }
        if (microphoneOpusEncoder != null) {
            microphoneOpusEncoders$createVerified$alternate$2 = new Function0() { // from class: com.shilapi.xcertplay.media.MicrophoneOpusEncoders$$ExternalSyntheticLambda3
                public final Object invoke() {
                    return MicrophoneOpusEncoders.createVerified$lambda$6(function2, i);
                }
            };
        } else {
            microphoneOpusEncoders$createVerified$alternate$2 = Intrinsics.areEqual(microphoneOpusEncoderCreate.getImplementation(), "software") ? new Function0() { // from class: com.shilapi.xcertplay.media.MicrophoneOpusEncoders$createVerified$alternate$2
                public final Void invoke() {
                    return null;
                }
            } : new Function0() { // from class: com.shilapi.xcertplay.media.MicrophoneOpusEncoders$$ExternalSyntheticLambda4
                public final Object invoke() {
                    return MicrophoneOpusEncoders.createVerified$lambda$7(function3, i);
                }
            };
        }
        return new VerifiedMicrophoneOpusEncoder(microphoneOpusEncoderCreate, microphoneOpusEncoders$createVerified$alternate$2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MicrophoneOpusEncoder createVerified$lambda$6(Function1 function1, int i) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl((MicrophoneOpusEncoder) function1.invoke(Integer.valueOf(i)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (MicrophoneOpusEncoder) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MicrophoneOpusEncoder createVerified$lambda$7(Function1 function1, int i) {
        return (MicrophoneOpusEncoder) function1.invoke(Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MicrophoneOpusEncoder create$default(MicrophoneOpusEncoders microphoneOpusEncoders, int i, Function1 function1, Function1 function2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = new Function1() { // from class: com.shilapi.xcertplay.media.MicrophoneOpusEncoders$$ExternalSyntheticLambda5
                public final Object invoke(Object obj2) {
                    return MicrophoneOpusEncoders.create$lambda$8(((Integer) obj2).intValue());
                }
            };
        }
        if ((i2 & 4) != 0) {
            function2 = new Function1() { // from class: com.shilapi.xcertplay.media.MicrophoneOpusEncoders$$ExternalSyntheticLambda6
                public final Object invoke(Object obj2) {
                    return MicrophoneOpusEncoders.create$lambda$9(((Integer) obj2).intValue());
                }
            };
        }
        return microphoneOpusEncoders.create(i, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpusEncoder create$lambda$8(int i) {
        return new OpusEncoder(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SoftwareOpusEncoder create$lambda$9(int i) {
        return new SoftwareOpusEncoder(i, 0, null, null, 14, null);
    }

    public final MicrophoneOpusEncoder create(int bitrate, Function1<? super Integer, ? extends MicrophoneOpusEncoder> platform, Function1<? super Integer, ? extends MicrophoneOpusEncoder> software) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(software, "software");
        MicrophoneOpusEncoder microphoneOpusEncoder = (MicrophoneOpusEncoder) platform.invoke(Integer.valueOf(bitrate));
        if (microphoneOpusEncoder.getAvailable()) {
            return microphoneOpusEncoder;
        }
        microphoneOpusEncoder.close();
        MicrophoneOpusEncoder microphoneOpusEncoder2 = (MicrophoneOpusEncoder) software.invoke(Integer.valueOf(bitrate));
        if (microphoneOpusEncoder2.getAvailable()) {
            return microphoneOpusEncoder2;
        }
        microphoneOpusEncoder2.close();
        return null;
    }
}
