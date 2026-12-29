package com.shilapi.xcertplay;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J3\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0002\u0010\u0012R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/VoiceKeyPair;", "", "<init>", "()V", "carPlayKeyMillis", "", "Ljava/lang/Long;", "genericKeyMillis", "allowCarPlayKey", "", "nowMillis", "allowGenericKey", "take", "now", "other", "record", "Lkotlin/Function1;", "", "(JLjava/lang/Long;Lkotlin/jvm/functions/Function1;)Z", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VoiceKeyPair {
    public static final long WINDOW_MILLIS = 1500;
    private Long carPlayKeyMillis;
    private Long genericKeyMillis;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final VoiceKeyPair shared = new VoiceKeyPair();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit allowCarPlayKey$lambda$0(VoiceKeyPair voiceKeyPair, long j) {
        voiceKeyPair.carPlayKeyMillis = Long.valueOf(j);
        return Unit.INSTANCE;
    }

    public final boolean fpAllowAutoStreamTok(long j) {
        return take(j, this.genericKeyMillis, new Function1() { // from class: com.shilapi.xcertplay.VoiceKeyPair$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return VoiceKeyPair.allowCarPlayKey$lambda$0(this.f$0, ((Long) obj).longValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit allowGenericKey$lambda$1(VoiceKeyPair voiceKeyPair, long j) {
        voiceKeyPair.genericKeyMillis = Long.valueOf(j);
        return Unit.INSTANCE;
    }

    public final boolean allowGenericKey(long nowMillis) {
        return take(nowMillis, this.carPlayKeyMillis, new Function1() { // from class: com.shilapi.xcertplay.VoiceKeyPair$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return VoiceKeyPair.allowGenericKey$lambda$1(this.f$0, ((Long) obj).longValue());
            }
        });
    }

    private final boolean take(long now, Long other, Function1<? super Long, Unit> record) {
        if (other != null) {
            long jLongValue = now - other.longValue();
            if (0 <= jLongValue && jLongValue < 1500) {
                return false;
            }
        }
        record.invoke(Long.valueOf(now));
        return true;
    }

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/VoiceKeyPair$Companion;", "", "<init>", "()V", "WINDOW_MILLIS", "", "shared", "Lcom/shilapi/xcertplay/VoiceKeyPair;", "getShared", "()Lcom/shilapi/xcertplay/VoiceKeyPair;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VoiceKeyPair getShared() {
            return VoiceKeyPair.shared;
        }
    }
}
