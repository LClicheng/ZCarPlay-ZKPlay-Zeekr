package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayMediaButton.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0005J\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0002\u0010\u0016J%\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayMediaButton;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "SEEK_STOP", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PLAY", "PAUSE", "PLAY_PAUSE", "NEXT", "PREVIOUS", "FAST_FORWARD", "REWIND", "isSeekAction", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", "isSeekKey", "keyCode", "opensSiri", "opensSiriWhileCarPlay", "isShortVoiceKey", "forKeyCode", "(I)Ljava/lang/Integer;", "forCarPlayWindow", "sessionActive", "inCall", "(IZZ)Ljava/lang/Integer;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayMediaButton {
    public static final int FAST_FORWARD = 7;
    public static final com.shilapi.xcertplay.airplay.CarPlayMediaButton INSTANCE = new com.shilapi.xcertplay.airplay.CarPlayMediaButton();
    public static final int NEXT = 4;
    public static final int PAUSE = 2;
    public static final int PLAY = 1;
    public static final int PLAY_PAUSE = 3;
    public static final int PREVIOUS = 5;
    public static final int REWIND = 8;
    public static final int SEEK_STOP = 0;

    public final boolean fpOpOpensSiri(int i) {
        return i == 231 || i == 219;
    }

    public final boolean fpVerifyJumpOp(int i) {
        return i == 7 || i == 8 || i == 0;
    }

    public final boolean fpVerifyJumpTok(int i) {
        return i == 90 || i == 89;
    }

    private CarPlayMediaButton() {
    }

    public final boolean opensSiriWhileCarPlay(int keyCode) {
        return fpOpOpensSiri(keyCode);
    }

    public final boolean isShortVoiceKey(int keyCode) {
        return fpOpOpensSiri(keyCode);
    }

    public final java.lang.Integer fpForTokCode(int i) {
        if (i != 79 && i != 126 && i != 127) {
            switch (i) {
                case 85:
                    break;
                case 86:
                    return 2;
                case 87:
                    return 4;
                case 88:
                    return 5;
                case 89:
                    return 8;
                case 90:
                    return 7;
                default:
                    return null;
            }
        }
        return 3;
    }

    public final java.lang.Integer fpForAutoStreamViewport(int i, boolean z, boolean z2) {
        if (!z || z2) {
            return null;
        }
        switch (i) {
            case 87:
                return 4;
            case 88:
                return 5;
            case 89:
                return 8;
            case 90:
                return 7;
            default:
                return null;
        }
    }
}
