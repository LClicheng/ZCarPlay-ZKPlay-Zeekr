package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayTcpAccepted.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "generation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "getGeneration", "()I", "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getId", "()J", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayListenerIdentity {
    private static final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity.Companion Companion = new com.shilapi.xcertplay.airplay.AirPlayListenerIdentity.Companion(null);
    private static final java.util.concurrent.atomic.AtomicLong nextId = new java.util.concurrent.atomic.AtomicLong();
    private final int generation;
    private final long id = nextId.incrementAndGet();

    public AirPlayListenerIdentity(int i) {
        this.generation = i;
    }

    public final int getGeneration() {
        return this.generation;
    }

    /* JADX INFO: compiled from: AirPlayTcpAccepted.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "nextId", "Ljava/util/concurrent/atomic/AtomicLong;", "getNextId", "()Ljava/util/concurrent/atomic/AtomicLong;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.util.concurrent.atomic.AtomicLong fpFetchUpcomingUid() {
            return com.shilapi.xcertplay.airplay.AirPlayListenerIdentity.nextId;
        }
    }

    public final long getId() {
        return this.id;
    }
}
