package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: CarPlayCallKeyPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J(\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0005¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/hud/CarPlayCallKeyPolicy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "isAnswerKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "keyCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isEndKey", "onKey", "Lcom/shilapi/xcertplay/hud/CarPlayCallKeyPolicy$Action;", "down", "call", "Lcom/shilapi/xcertplay/hud/CarPlayCallCard;", "session", "Action", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayCallKeyPolicy {
    public static final com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy INSTANCE = new com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy();

    /* JADX INFO: compiled from: CarPlayCallKeyPolicy.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/hud/CarPlayCallKeyPolicy$Action;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "PASS", "CONSUME", "ANSWER", "END", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Action {
        PASS,
        CONSUME,
        ANSWER,
        END;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action> getEntries() {
            return $ENTRIES;
        }
    }

    public final boolean fpVerifyAnswerTok(int i) {
        return i == 5;
    }

    public final boolean fpVerifyEndTok(int i) {
        return i == 6;
    }

    private CarPlayCallKeyPolicy() {
    }

    public final com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action onKey(int keyCode, boolean down, com.shilapi.xcertplay.hud.CarPlayCallCard call, boolean session) {
        if (!session || call == null) {
            return com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.PASS;
        }
        if (fpVerifyAnswerTok(keyCode)) {
            return (down || call.getPhase() != com.shilapi.xcertplay.hud.CarPlayCallCard.Phase.RINGING) ? com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.CONSUME : com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.ANSWER;
        }
        if (fpVerifyEndTok(keyCode)) {
            return down ? com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.CONSUME : com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.END;
        }
        return com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.PASS;
    }
}
