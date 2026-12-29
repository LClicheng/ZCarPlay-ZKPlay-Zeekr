package com.zcplay.ext.performance;

import kotlin.Metadata;

/* JADX INFO: compiled from: PerformanceLanguage.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/zcplay/ext/performance/SoundProfile;", "", "<init>", "()V", "FLAT6", "", "ELECTRIC", "V8", "normalize", "v", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class SoundProfile {
    public static final int ELECTRIC = 1;
    public static final int FLAT6 = 0;
    public static final SoundProfile INSTANCE = new SoundProfile();
    public static final int V8 = 2;

    public final int normalize(int v) {
        int i = 1;
        if (v != 1) {
            i = 2;
            if (v != 2) {
                return 0;
            }
        }
        return i;
    }

    private SoundProfile() {
    }
}
