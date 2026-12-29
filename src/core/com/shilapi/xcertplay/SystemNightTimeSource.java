package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayNightMode.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/SystemNightTimeSource;", "Lcom/shilapi/xcertplay/NightTimeSource;", "<init>", "()V", "snapshot", "Lcom/shilapi/xcertplay/NightTimeSnapshot;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SystemNightTimeSource implements com.shilapi.xcertplay.NightTimeSource {
    public static final com.shilapi.xcertplay.SystemNightTimeSource INSTANCE = new com.shilapi.xcertplay.SystemNightTimeSource();

    private SystemNightTimeSource() {
    }

    @Override // com.shilapi.xcertplay.NightTimeSource
    public com.shilapi.xcertplay.NightTimeSnapshot snapshot() {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        return new com.shilapi.xcertplay.NightTimeSnapshot((calendar.get(11) * 60) + calendar.get(12), (60000 - (((long) calendar.get(13)) * 1000)) - ((long) calendar.get(14)));
    }
}
