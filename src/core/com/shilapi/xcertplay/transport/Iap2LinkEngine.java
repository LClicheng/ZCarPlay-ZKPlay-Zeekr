package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2LinkEngine.kt */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 b2\u00020\u0001:\b[\\]^_`abB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u000bJ\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u0004\u0018\u00010\u001cJ\r\u0010,\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010-J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020$J\u0016\u00102\u001a\u00020/2\u0006\u00103\u001a\u00020*2\u0006\u00101\u001a\u00020$J\u0006\u00104\u001a\u00020/J\u000e\u00105\u001a\u00020/2\u0006\u00101\u001a\u00020$J\u0016\u00106\u001a\u00020/2\u0006\u00103\u001a\u00020*2\u0006\u00101\u001a\u00020$J\u001e\u00107\u001a\u00020/2\u0006\u00108\u001a\u00020\r2\u0006\u00103\u001a\u00020*2\u0006\u00101\u001a\u00020$J\u0010\u00109\u001a\u00020\u000b2\u0006\u00101\u001a\u00020$H\u0002J\u0010\u0010:\u001a\u00020/2\u0006\u00101\u001a\u00020$H\u0002J\"\u0010;\u001a\u00020/2\u0006\u0010<\u001a\u00020\"2\b\u0010=\u001a\u0004\u0018\u00010*2\u0006\u00101\u001a\u00020$H\u0002J\u0018\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020\t2\u0006\u0010@\u001a\u00020\rH\u0002J\u0018\u0010A\u001a\u00020/2\u0006\u0010B\u001a\u00020\r2\u0006\u00101\u001a\u00020$H\u0002J\u0010\u0010C\u001a\u00020/2\u0006\u0010D\u001a\u00020*H\u0002J\u0018\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u00020\u00162\u0006\u00101\u001a\u00020$H\u0002J\u0018\u0010G\u001a\u00020/2\u0006\u0010F\u001a\u00020\u00162\u0006\u00101\u001a\u00020$H\u0002J\u0010\u0010H\u001a\u00020/2\u0006\u00101\u001a\u00020$H\u0002J\b\u0010I\u001a\u00020/H\u0002J\b\u0010J\u001a\u00020/H\u0002J\u0016\u0010K\u001a\u00020/2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\r0LH\u0002J \u0010M\u001a\u00020/2\u0006\u0010@\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u0010=\u001a\u00020*H\u0002J*\u0010N\u001a\u00020/2\b\u0010=\u001a\u0004\u0018\u00010*2\u0006\u0010@\u001a\u00020\r2\u0006\u0010O\u001a\u00020\r2\u0006\u00108\u001a\u00020\rH\u0002J\u0010\u0010P\u001a\u00020/2\u0006\u0010Q\u001a\u00020\u000bH\u0002J\u0012\u0010R\u001a\u00020/2\b\u0010S\u001a\u0004\u0018\u00010TH\u0002J\u0010\u0010U\u001a\u00020\u000b2\u0006\u00103\u001a\u00020*H\u0002J\u0010\u0010V\u001a\u00020/2\u0006\u0010W\u001a\u00020\u001cH\u0002J\b\u0010X\u001a\u00020\u000bH\u0002J\u0010\u0010Y\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020*H\u0002J\b\u0010Z\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0004\n\u0002\u0010%R\u0012\u0010&\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0004\n\u0002\u0010%R\u0012\u0010'\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0004\n\u0002\u0010%R\u0012\u0010(\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0004\n\u0002\u0010%¨\u0006c"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "config", "Lcom/shilapi/xcertplay/transport/Iap2LinkConfig;", "<init>", "(Lcom/shilapi/xcertplay/transport/Iap2LinkConfig;)V", "state", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$State;", "peerSynchronization", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$SynchronizationPayload;", "peerSynchronizationReceived", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sentSequence", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastSentAcknowledged", "Ljava/lang/Integer;", "lastReceivedInOrder", "lastAcknowledgedReceived", "accumulatedAcknowledgements", "writable", "unacknowledged", "Ljava/util/ArrayList;", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Packet;", "Lkotlin/collections/ArrayList;", "queued", "Ljava/util/ArrayDeque;", "outOfOrder", "events", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event;", "output", "Ljava/io/ByteArrayOutputStream;", "receive", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$ReceiveBuffer;", "awaitingPayload", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Header;", "markerDeadlineMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/lang/Long;", "synchronizationDeadlineMillis", "sendAcknowledgementDeadlineMillis", "receiveAcknowledgementDeadlineMillis", "takeOutput", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pollEvent", "nextDeadlineMillis", "()Ljava/lang/Long;", "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wiredInitiator", "nowMillis", "feed", "bytes", "feedEof", "advanceTime", "sendControl", "sendSession", "sessionId", "parseAvailable", "enterNegotiating", "processFrame", "header", "payload", "handleSynchronization", "sync", "sequence", "handleAcknowledgement", "acknowledgement", "handleExtendedAcknowledgement", "missing", "handleData", "packet", "sendPacket", "retransmitDuePacket", "sendSynchronization", "sendAcknowledgement", "sendExtendedAcknowledgement", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sendData", "writePacket", "control", "setWritable", "value", "die", "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "appendOutput", "enqueueEvent", "event", "peerLimitsAreUsable", "peerPayloadIsAcceptable", "localSynchronization", "State", "Event", "SessionDescriptor", "SynchronizationPayload", "Header", "Packet", "ReceiveBuffer", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2LinkEngine {
    private static final int ACK_SLACK = 10;
    private static final int CHECKSUM_BYTES = 1;
    private static final int CONTROL_ACKNOWLEDGEMENT = 64;
    private static final int CONTROL_EXTENDED_ACKNOWLEDGEMENT = 32;
    private static final int CONTROL_RESET = 16;
    public static final int CONTROL_SESSION_ID = 10;
    private static final int CONTROL_SYNCHRONIZE = 128;
    private static final int DEFAULT_MAX_ACKNOWLEDGEMENTS = 3;
    private static final int DEFAULT_MAX_RETRANSMISSIONS = 4;
    private static final int DEFAULT_RETRANSMISSION_TIMEOUT_MILLIS = 4000;
    public static final int EA_SESSION_ID = 11;
    public static final int FILE_TRANSFER_SESSION_ID = 12;
    private static final int HEADER_BYTES = 9;
    private static final int INITIAL_SEQUENCE = 99;
    private static final byte LINK_START_LOW = 90;
    private static final long MARKER_RESEND_MILLIS = 1000;
    public static final int MAX_PAYLOAD_BYTES = 65525;
    public static final int MAX_WIRE_FRAME_BYTES = 65535;
    private static final int SESSION_DESCRIPTOR_BYTES = 3;
    private static final int SYNCHRONIZATION_FIXED_BYTES = 10;
    private static final long SYNCHRONIZATION_RESEND_MILLIS = 500;
    private static final int SYNCHRONIZATION_VERSION = 1;
    private int accumulatedAcknowledgements;
    private com.shilapi.xcertplay.transport.Iap2LinkEngine.Header awaitingPayload;
    private final com.shilapi.xcertplay.transport.Iap2LinkConfig config;
    private final java.util.ArrayDeque<com.shilapi.xcertplay.transport.Iap2LinkEngine.Event> events;
    private java.lang.Integer lastAcknowledgedReceived;
    private int lastReceivedInOrder;
    private java.lang.Integer lastSentAcknowledged;
    private java.lang.Long markerDeadlineMillis;
    private final java.util.ArrayList<com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet> outOfOrder;
    private final java.io.ByteArrayOutputStream output;
    private com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload peerSynchronization;
    private boolean peerSynchronizationReceived;
    private final java.util.ArrayDeque<com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet> queued;
    private final com.shilapi.xcertplay.transport.Iap2LinkEngine.ReceiveBuffer receive;
    private java.lang.Long receiveAcknowledgementDeadlineMillis;
    private java.lang.Long sendAcknowledgementDeadlineMillis;
    private int sentSequence;
    private com.shilapi.xcertplay.transport.Iap2LinkEngine.State state;
    private java.lang.Long synchronizationDeadlineMillis;
    private final java.util.ArrayList<com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet> unacknowledged;
    private boolean writable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.Iap2LinkEngine.Companion INSTANCE = new com.shilapi.xcertplay.transport.Iap2LinkEngine.Companion(null);
    private static final byte LINK_START_HIGH = -1;
    private static final byte[] IAP2_MARKER = {LINK_START_HIGH, 85, 2, 0, -18, 16};

    /* JADX INFO: compiled from: Iap2LinkEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$State;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "IDLE", "DETECTING", "NEGOTIATING", "NORMAL", "DEAD", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum State {
        IDLE,
        DETECTING,
        NEGOTIATING,
        NORMAL,
        DEAD;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.transport.Iap2LinkEngine.State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Iap2LinkEngine() {
        com.shilapi.xcertplay.transport.Iap2LinkConfig iap2LinkConfig = null;
        this(iap2LinkConfig, 1, iap2LinkConfig);
    }

    public Iap2LinkEngine(com.shilapi.xcertplay.transport.Iap2LinkConfig iap2LinkConfig) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2LinkConfig, "config");
        this.config = iap2LinkConfig;
        this.state = com.shilapi.xcertplay.transport.Iap2LinkEngine.State.IDLE;
        this.peerSynchronization = fpNativeSynchronization();
        this.sentSequence = 99;
        this.unacknowledged = new java.util.ArrayList<>();
        this.queued = new java.util.ArrayDeque<>();
        this.outOfOrder = new java.util.ArrayList<>();
        this.events = new java.util.ArrayDeque<>();
        this.output = new java.io.ByteArrayOutputStream();
        this.receive = new com.shilapi.xcertplay.transport.Iap2LinkEngine.ReceiveBuffer();
    }

    public /* synthetic */ Iap2LinkEngine(com.shilapi.xcertplay.transport.Iap2LinkConfig iap2LinkConfig, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new com.shilapi.xcertplay.transport.Iap2LinkConfig(0, 0, 0, false, 0, 0, 0, 0, 0, 511, null) : iap2LinkConfig);
    }

    /* JADX INFO: compiled from: Iap2LinkEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Control", "Session", "Writable", "Dead", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event$Control;", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event$Dead;", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event$Session;", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event$Writable;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Event {
        public /* synthetic */ Event(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: Iap2LinkEngine.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event$Control;", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event;", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "([B)V", "getBytes", "()[B", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Control extends com.shilapi.xcertplay.transport.Iap2LinkEngine.Event {
            private final byte[] bytes;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Control copy$default(com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Control control, byte[] bArr, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    bArr = control.bytes;
                }
                return control.copy(bArr);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final byte[] getBytes() {
                return this.bytes;
            }

            public final com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Control copy(byte[] bytes) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
                return new com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Control(bytes);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Control) && kotlin.jvm.internal.Intrinsics.areEqual(this.bytes, ((com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Control) other).bytes);
            }

            public int hashCode() {
                return java.util.Arrays.hashCode(this.bytes);
            }

            public java.lang.String toString() {
                return "Control(bytes=" + java.util.Arrays.toString(this.bytes) + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Control(byte[] bArr) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
                this.bytes = bArr;
            }

            public final byte[] getBytes() {
                return this.bytes;
            }
        }

        private Event() {
        }

        /* JADX INFO: compiled from: Iap2LinkEngine.kt */
        @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event$Session;", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event;", "sessionId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I[B)V", "getSessionId", "()I", "getBytes", "()[B", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Session extends com.shilapi.xcertplay.transport.Iap2LinkEngine.Event {
            private final byte[] bytes;
            private final int sessionId;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Session copy$default(com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Session session, int i, byte[] bArr, int i2, java.lang.Object obj) {
                if ((i2 & 1) != 0) {
                    i = session.sessionId;
                }
                if ((i2 & 2) != 0) {
                    bArr = session.bytes;
                }
                return session.copy(i, bArr);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final byte[] getBytes() {
                return this.bytes;
            }

            public final com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Session copy(int sessionId, byte[] bytes) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
                return new com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Session(sessionId, bytes);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Session)) {
                    return false;
                }
                com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Session session = (com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Session) other;
                return this.sessionId == session.sessionId && kotlin.jvm.internal.Intrinsics.areEqual(this.bytes, session.bytes);
            }

            public int hashCode() {
                return (java.lang.Integer.hashCode(this.sessionId) * 31) + java.util.Arrays.hashCode(this.bytes);
            }

            public java.lang.String toString() {
                return "Session(sessionId=" + this.sessionId + ", bytes=" + java.util.Arrays.toString(this.bytes) + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Session(int i, byte[] bArr) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
                this.sessionId = i;
                this.bytes = bArr;
            }

            public final byte[] getBytes() {
                return this.bytes;
            }

            public final int getSessionId() {
                return this.sessionId;
            }
        }

        /* JADX INFO: compiled from: Iap2LinkEngine.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event$Writable;", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event;", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", "equals", "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Writable extends com.shilapi.xcertplay.transport.Iap2LinkEngine.Event {
            private final boolean value;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Writable copy$default(com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Writable writable, boolean z, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    z = writable.value;
                }
                return writable.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getValue() {
                return this.value;
            }

            public final com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Writable copy(boolean value) {
                return new com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Writable(value);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Writable) && this.value == ((com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Writable) other).value;
            }

            public int hashCode() {
                return java.lang.Boolean.hashCode(this.value);
            }

            public java.lang.String toString() {
                return "Writable(value=" + this.value + ")";
            }

            public Writable(boolean z) {
                super(null);
                this.value = z;
            }

            public final boolean getValue() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: Iap2LinkEngine.kt */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event$Dead;", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Event;", "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Dead extends com.shilapi.xcertplay.transport.Iap2LinkEngine.Event {
            private final java.lang.String reason;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Dead copy$default(com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Dead dead, java.lang.String str, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = dead.reason;
                }
                return dead.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getReason() {
                return this.reason;
            }

            public final com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Dead copy(java.lang.String reason) {
                return new com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Dead(reason);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Dead) && kotlin.jvm.internal.Intrinsics.areEqual(this.reason, ((com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Dead) other).reason);
            }

            public int hashCode() {
                java.lang.String str = this.reason;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public java.lang.String toString() {
                return "Dead(reason=" + this.reason + ")";
            }

            public Dead(java.lang.String str) {
                super(null);
                this.reason = str;
            }

            public final java.lang.String getReason() {
                return this.reason;
            }
        }
    }

    /* JADX INFO: compiled from: Iap2LinkEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$SessionDescriptor;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "kind", "version", "<init>", "(III)V", "getId", "()I", "getKind", "getVersion", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionDescriptor {
        private final int id;
        private final int kind;
        private final int version;

        public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor copy$default(com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor sessionDescriptor, int i, int i2, int i3, int i4, java.lang.Object obj) {
            if ((i4 & 1) != 0) {
                i = sessionDescriptor.id;
            }
            if ((i4 & 2) != 0) {
                i2 = sessionDescriptor.kind;
            }
            if ((i4 & 4) != 0) {
                i3 = sessionDescriptor.version;
            }
            return sessionDescriptor.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getVersion() {
            return this.version;
        }

        public final com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor copy(int id, int kind, int version) {
            return new com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor(id, kind, version);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor)) {
                return false;
            }
            com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor sessionDescriptor = (com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor) other;
            return this.id == sessionDescriptor.id && this.kind == sessionDescriptor.kind && this.version == sessionDescriptor.version;
        }

        public int hashCode() {
            return (((java.lang.Integer.hashCode(this.id) * 31) + java.lang.Integer.hashCode(this.kind)) * 31) + java.lang.Integer.hashCode(this.version);
        }

        public java.lang.String toString() {
            return "SessionDescriptor(id=" + this.id + ", kind=" + this.kind + ", version=" + this.version + ")";
        }

        public SessionDescriptor(int i, int i2, int i3) {
            this.id = i;
            this.kind = i2;
            this.version = i3;
            if (i < 0 || i >= 256) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (i2 < 0 || i2 >= 256) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (i3 < 0 || i3 >= 256) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
        }

        public final int getId() {
            return this.id;
        }

        public final int getKind() {
            return this.kind;
        }

        public final int getVersion() {
            return this.version;
        }
    }

    /* JADX INFO: compiled from: Iap2LinkEngine.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JU\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006("}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$SynchronizationPayload;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maxOutgoing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maxLength", "retransmissionTimeoutMillis", "acknowledgementTimeoutMillis", "maxRetransmissions", "maxAcknowledgements", "sessions", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$SessionDescriptor;", "<init>", "(IIIIIILjava/util/List;)V", "getMaxOutgoing", "()I", "getMaxLength", "getRetransmissionTimeoutMillis", "getAcknowledgementTimeoutMillis", "getMaxRetransmissions", "getMaxAcknowledgements", "getSessions", "()Ljava/util/List;", "encode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SynchronizationPayload {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload.Companion INSTANCE = new com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload.Companion(null);
        private final int acknowledgementTimeoutMillis;
        private final int maxAcknowledgements;
        private final int maxLength;
        private final int maxOutgoing;
        private final int maxRetransmissions;
        private final int retransmissionTimeoutMillis;
        private final java.util.List<com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor> sessions;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload copy$default(com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload synchronizationPayload, int i, int i2, int i3, int i4, int i5, int i6, java.util.List list, int i7, java.lang.Object obj) {
            if ((i7 & 1) != 0) {
                i = synchronizationPayload.maxOutgoing;
            }
            if ((i7 & 2) != 0) {
                i2 = synchronizationPayload.maxLength;
            }
            if ((i7 & 4) != 0) {
                i3 = synchronizationPayload.retransmissionTimeoutMillis;
            }
            if ((i7 & 8) != 0) {
                i4 = synchronizationPayload.acknowledgementTimeoutMillis;
            }
            if ((i7 & 16) != 0) {
                i5 = synchronizationPayload.maxRetransmissions;
            }
            if ((i7 & 32) != 0) {
                i6 = synchronizationPayload.maxAcknowledgements;
            }
            if ((i7 & 64) != 0) {
                list = synchronizationPayload.sessions;
            }
            int i8 = i6;
            java.util.List list2 = list;
            int i9 = i5;
            int i10 = i3;
            return synchronizationPayload.copy(i, i2, i10, i4, i9, i8, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMaxOutgoing() {
            return this.maxOutgoing;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMaxLength() {
            return this.maxLength;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRetransmissionTimeoutMillis() {
            return this.retransmissionTimeoutMillis;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getAcknowledgementTimeoutMillis() {
            return this.acknowledgementTimeoutMillis;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getMaxRetransmissions() {
            return this.maxRetransmissions;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getMaxAcknowledgements() {
            return this.maxAcknowledgements;
        }

        public final java.util.List<com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor> component7() {
            return this.sessions;
        }

        public final com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload copy(int maxOutgoing, int maxLength, int retransmissionTimeoutMillis, int acknowledgementTimeoutMillis, int maxRetransmissions, int maxAcknowledgements, java.util.List<com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor> sessions) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessions, "sessions");
            return new com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload(maxOutgoing, maxLength, retransmissionTimeoutMillis, acknowledgementTimeoutMillis, maxRetransmissions, maxAcknowledgements, sessions);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload)) {
                return false;
            }
            com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload synchronizationPayload = (com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload) other;
            return this.maxOutgoing == synchronizationPayload.maxOutgoing && this.maxLength == synchronizationPayload.maxLength && this.retransmissionTimeoutMillis == synchronizationPayload.retransmissionTimeoutMillis && this.acknowledgementTimeoutMillis == synchronizationPayload.acknowledgementTimeoutMillis && this.maxRetransmissions == synchronizationPayload.maxRetransmissions && this.maxAcknowledgements == synchronizationPayload.maxAcknowledgements && kotlin.jvm.internal.Intrinsics.areEqual(this.sessions, synchronizationPayload.sessions);
        }

        public int hashCode() {
            return (((((((((((java.lang.Integer.hashCode(this.maxOutgoing) * 31) + java.lang.Integer.hashCode(this.maxLength)) * 31) + java.lang.Integer.hashCode(this.retransmissionTimeoutMillis)) * 31) + java.lang.Integer.hashCode(this.acknowledgementTimeoutMillis)) * 31) + java.lang.Integer.hashCode(this.maxRetransmissions)) * 31) + java.lang.Integer.hashCode(this.maxAcknowledgements)) * 31) + this.sessions.hashCode();
        }

        public java.lang.String toString() {
            return "SynchronizationPayload(maxOutgoing=" + this.maxOutgoing + ", maxLength=" + this.maxLength + ", retransmissionTimeoutMillis=" + this.retransmissionTimeoutMillis + ", acknowledgementTimeoutMillis=" + this.acknowledgementTimeoutMillis + ", maxRetransmissions=" + this.maxRetransmissions + ", maxAcknowledgements=" + this.maxAcknowledgements + ", sessions=" + this.sessions + ")";
        }

        public SynchronizationPayload(int i, int i2, int i3, int i4, int i5, int i6, java.util.List<com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor> list) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "sessions");
            this.maxOutgoing = i;
            this.maxLength = i2;
            this.retransmissionTimeoutMillis = i3;
            this.acknowledgementTimeoutMillis = i4;
            this.maxRetransmissions = i5;
            this.maxAcknowledgements = i6;
            this.sessions = list;
            if (i < 0 || i >= 256) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (i2 < 0 || i2 >= 65536) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (i3 < 0 || i3 >= 65536) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (i4 < 0 || i4 >= 65536) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (i5 < 0 || i5 >= 256) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            if (i6 < 0 || i6 >= 256) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
        }

        public final int fpFetchMaxOutgoing() {
            return this.maxOutgoing;
        }

        public final int fpFetchMaxLength() {
            return this.maxLength;
        }

        public final int fpFetchRetransmissionDeadlineMs() {
            return this.retransmissionTimeoutMillis;
        }

        public final int fpFetchAcknowledgementDeadlineMs() {
            return this.acknowledgementTimeoutMillis;
        }

        public final int fpFetchMaxRetransmissions() {
            return this.maxRetransmissions;
        }

        public final int fpFetchMaxAcknowledgements() {
            return this.maxAcknowledgements;
        }

        public final java.util.List<com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor> getSessions() {
            return this.sessions;
        }

        public final byte[] encode() {
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream((this.sessions.size() * 3) + 10);
            byteArrayOutputStream.write(1);
            byteArrayOutputStream.write(this.maxOutgoing);
            com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.writeU16(byteArrayOutputStream, this.maxLength);
            com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.writeU16(byteArrayOutputStream, this.retransmissionTimeoutMillis);
            com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.writeU16(byteArrayOutputStream, this.acknowledgementTimeoutMillis);
            byteArrayOutputStream.write(this.maxRetransmissions);
            byteArrayOutputStream.write(this.maxAcknowledgements);
            for (com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor sessionDescriptor : this.sessions) {
                byteArrayOutputStream.write(sessionDescriptor.getId());
                byteArrayOutputStream.write(sessionDescriptor.getKind());
                byteArrayOutputStream.write(sessionDescriptor.getVersion());
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        }

        /* JADX INFO: compiled from: Iap2LinkEngine.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$SynchronizationPayload$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "decode", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$SynchronizationPayload;", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload decode(byte[] bytes) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
                int i = 10;
                if (bytes.length < 10 || com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.u8(bytes[0]) != 1) {
                    return null;
                }
                java.util.ArrayList arrayList = new java.util.ArrayList();
                while (true) {
                    int i2 = i + 3;
                    if (i2 > bytes.length) {
                        return new com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload(com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.u8(bytes[1]), com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.fpScanU16(bytes, 2), com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.fpScanU16(bytes, 4), com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.fpScanU16(bytes, 6), com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.u8(bytes[8]), com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.u8(bytes[9]), arrayList);
                    }
                    arrayList.add(new com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor(com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.u8(bytes[i]), com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.u8(bytes[i + 1]), com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.u8(bytes[i + 2])));
                    i = i2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Iap2LinkEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Header;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "length", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "control", "sequence", "acknowledgement", "sessionId", "<init>", "(IIIII)V", "getLength", "()I", "getControl", "getSequence", "getAcknowledgement", "getSessionId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Header {
        private final int acknowledgement;
        private final int control;
        private final int length;
        private final int sequence;
        private final int sessionId;

        public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2LinkEngine.Header copy$default(com.shilapi.xcertplay.transport.Iap2LinkEngine.Header header, int i, int i2, int i3, int i4, int i5, int i6, java.lang.Object obj) {
            if ((i6 & 1) != 0) {
                i = header.length;
            }
            if ((i6 & 2) != 0) {
                i2 = header.control;
            }
            if ((i6 & 4) != 0) {
                i3 = header.sequence;
            }
            if ((i6 & 8) != 0) {
                i4 = header.acknowledgement;
            }
            if ((i6 & 16) != 0) {
                i5 = header.sessionId;
            }
            int i7 = i5;
            int i8 = i3;
            return header.copy(i, i2, i8, i4, i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLength() {
            return this.length;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getControl() {
            return this.control;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSequence() {
            return this.sequence;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getAcknowledgement() {
            return this.acknowledgement;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getSessionId() {
            return this.sessionId;
        }

        public final com.shilapi.xcertplay.transport.Iap2LinkEngine.Header copy(int length, int control, int sequence, int acknowledgement, int sessionId) {
            return new com.shilapi.xcertplay.transport.Iap2LinkEngine.Header(length, control, sequence, acknowledgement, sessionId);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.Iap2LinkEngine.Header)) {
                return false;
            }
            com.shilapi.xcertplay.transport.Iap2LinkEngine.Header header = (com.shilapi.xcertplay.transport.Iap2LinkEngine.Header) other;
            return this.length == header.length && this.control == header.control && this.sequence == header.sequence && this.acknowledgement == header.acknowledgement && this.sessionId == header.sessionId;
        }

        public int hashCode() {
            return (((((((java.lang.Integer.hashCode(this.length) * 31) + java.lang.Integer.hashCode(this.control)) * 31) + java.lang.Integer.hashCode(this.sequence)) * 31) + java.lang.Integer.hashCode(this.acknowledgement)) * 31) + java.lang.Integer.hashCode(this.sessionId);
        }

        public java.lang.String toString() {
            return "Header(length=" + this.length + ", control=" + this.control + ", sequence=" + this.sequence + ", acknowledgement=" + this.acknowledgement + ", sessionId=" + this.sessionId + ")";
        }

        public Header(int i, int i2, int i3, int i4, int i5) {
            this.length = i;
            this.control = i2;
            this.sequence = i3;
            this.acknowledgement = i4;
            this.sessionId = i5;
        }

        public final int getLength() {
            return this.length;
        }

        public final int getControl() {
            return this.control;
        }

        public final int getSequence() {
            return this.sequence;
        }

        public final int fpFetchAcknowledgement() {
            return this.acknowledgement;
        }

        public final int getSessionId() {
            return this.sessionId;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Iap2LinkEngine.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Packet;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sequence", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sessionId", "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "retransmissions", "deadlineMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(II[BIJ)V", "getSequence", "()I", "setSequence", "(I)V", "getSessionId", "getPayload", "()[B", "getRetransmissions", "setRetransmissions", "getDeadlineMillis", "()J", "setDeadlineMillis", "(J)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class Packet {
        private long deadlineMillis;
        private final byte[] payload;
        private int retransmissions;
        private int sequence;
        private final int sessionId;

        public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet copy$default(com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet packet, int i, int i2, byte[] bArr, int i3, long j, int i4, java.lang.Object obj) {
            if ((i4 & 1) != 0) {
                i = packet.sequence;
            }
            if ((i4 & 2) != 0) {
                i2 = packet.sessionId;
            }
            if ((i4 & 4) != 0) {
                bArr = packet.payload;
            }
            if ((i4 & 8) != 0) {
                i3 = packet.retransmissions;
            }
            if ((i4 & 16) != 0) {
                j = packet.deadlineMillis;
            }
            long j2 = j;
            return packet.copy(i, i2, bArr, i3, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSequence() {
            return this.sequence;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getPayload() {
            return this.payload;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getRetransmissions() {
            return this.retransmissions;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getDeadlineMillis() {
            return this.deadlineMillis;
        }

        public final com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet copy(int sequence, int sessionId, byte[] payload, int retransmissions, long deadlineMillis) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
            return new com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet(sequence, sessionId, payload, retransmissions, deadlineMillis);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet)) {
                return false;
            }
            com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet packet = (com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) other;
            return this.sequence == packet.sequence && this.sessionId == packet.sessionId && kotlin.jvm.internal.Intrinsics.areEqual(this.payload, packet.payload) && this.retransmissions == packet.retransmissions && this.deadlineMillis == packet.deadlineMillis;
        }

        public int hashCode() {
            return (((((((java.lang.Integer.hashCode(this.sequence) * 31) + java.lang.Integer.hashCode(this.sessionId)) * 31) + java.util.Arrays.hashCode(this.payload)) * 31) + java.lang.Integer.hashCode(this.retransmissions)) * 31) + java.lang.Long.hashCode(this.deadlineMillis);
        }

        public java.lang.String toString() {
            return "Packet(sequence=" + this.sequence + ", sessionId=" + this.sessionId + ", payload=" + java.util.Arrays.toString(this.payload) + ", retransmissions=" + this.retransmissions + ", deadlineMillis=" + this.deadlineMillis + ")";
        }

        public Packet(int i, int i2, byte[] bArr, int i3, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "payload");
            this.sequence = i;
            this.sessionId = i2;
            this.payload = bArr;
            this.retransmissions = i3;
            this.deadlineMillis = j;
        }

        public /* synthetic */ Packet(int i, int i2, byte[] bArr, int i3, long j, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, bArr, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? 0L : j);
        }

        public final void fpAssignSequence(int i) {
            this.sequence = i;
        }

        public final int getSequence() {
            return this.sequence;
        }

        public final int getSessionId() {
            return this.sessionId;
        }

        public final byte[] getPayload() {
            return this.payload;
        }

        public final void fpAssignRetransmissions(int i) {
            this.retransmissions = i;
        }

        public final int fpFetchRetransmissions() {
            return this.retransmissions;
        }

        public final void fpAssignDeadlineMs(long j) {
            this.deadlineMillis = j;
        }

        public final long fpFetchDeadlineMs() {
            return this.deadlineMillis;
        }
    }

    /* JADX INFO: renamed from: state, reason: from getter */
    public final com.shilapi.xcertplay.transport.Iap2LinkEngine.State getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: writable, reason: from getter */
    public final boolean getWritable() {
        return this.writable;
    }

    /* JADX INFO: renamed from: fpOpPeerSynchronization, reason: from getter */
    public final com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload getPeerSynchronization() {
        return this.peerSynchronization;
    }

    public final byte[] fpTakeOut() {
        byte[] byteArray = this.output.toByteArray();
        this.output.reset();
        kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
        return byteArray;
    }

    public final com.shilapi.xcertplay.transport.Iap2LinkEngine.Event fpSampleEvt() {
        if (this.events.isEmpty()) {
            return null;
        }
        return this.events.removeFirst();
    }

    public final java.lang.Long fpUpcomingDeadlineMs() {
        return (java.lang.Long) kotlin.collections.CollectionsKt.minOrNull(kotlin.collections.CollectionsKt.listOfNotNull(new java.lang.Long[]{this.markerDeadlineMillis, this.synchronizationDeadlineMillis, this.sendAcknowledgementDeadlineMillis, this.receiveAcknowledgementDeadlineMillis}));
    }

    public final void start(boolean wiredInitiator, long nowMillis) {
        if (this.state != com.shilapi.xcertplay.transport.Iap2LinkEngine.State.IDLE) {
            return;
        }
        this.state = com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DETECTING;
        if (fpAppendOut(IAP2_MARKER)) {
            this.markerDeadlineMillis = java.lang.Long.valueOf(1000 + nowMillis);
            if (!wiredInitiator || this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD) {
                return;
            }
            fpOpEnterNegotiating(nowMillis);
        }
    }

    public final void feed(byte[] bytes, long nowMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD || bytes.length == 0) {
            return;
        }
        int i = 0;
        while (i < bytes.length && this.state != com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD) {
            int iRemainingCapacity = this.receive.remainingCapacity();
            if (iRemainingCapacity == 0) {
                if (!fpDecodeAvailable(nowMillis)) {
                    fpOpDie("iAP2 inbound frame exceeds 65535 bytes");
                    return;
                }
            } else {
                int iMin = java.lang.Math.min(iRemainingCapacity, bytes.length - i);
                this.receive.append(bytes, i, iMin);
                i += iMin;
                while (fpDecodeAvailable(nowMillis) && this.state != com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD) {
                }
            }
        }
    }

    public final void fpOpFeedEof() {
        fpOpDie(null);
    }

    public final void fpAdvanceClk(long j) {
        java.lang.Long lFpUpcomingDeadlineMs;
        while (this.state != com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD && (lFpUpcomingDeadlineMs = fpUpcomingDeadlineMs()) != null && lFpUpcomingDeadlineMs.longValue() <= j) {
            java.lang.Long l = this.markerDeadlineMillis;
            if (l != null && l.longValue() <= j) {
                this.markerDeadlineMillis = null;
                if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DETECTING && fpAppendOut(IAP2_MARKER)) {
                    this.markerDeadlineMillis = java.lang.Long.valueOf(1000 + j);
                }
            } else {
                java.lang.Long l2 = this.synchronizationDeadlineMillis;
                if (l2 != null && l2.longValue() <= j) {
                    this.synchronizationDeadlineMillis = null;
                    if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.NEGOTIATING) {
                        fpTransmitSynchronization();
                        if (this.state != com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD) {
                            this.synchronizationDeadlineMillis = java.lang.Long.valueOf(500 + j);
                        }
                    }
                } else {
                    java.lang.Long l3 = this.sendAcknowledgementDeadlineMillis;
                    if (l3 != null && l3.longValue() <= j) {
                        this.sendAcknowledgementDeadlineMillis = null;
                        if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.NORMAL) {
                            this.lastAcknowledgedReceived = java.lang.Integer.valueOf(this.lastReceivedInOrder);
                            fpTransmitAcknowledgement();
                        }
                    } else {
                        java.lang.Long l4 = this.receiveAcknowledgementDeadlineMillis;
                        if (l4 != null && l4.longValue() <= j) {
                            this.receiveAcknowledgementDeadlineMillis = null;
                            fpOpRetransmitDuePacket(j);
                        }
                    }
                }
            }
        }
    }

    public final void sendControl(byte[] bytes, long nowMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        fpTransmitSess(10, bytes, nowMillis);
    }

    public final void fpTransmitSess(int i, byte[] bArr, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        if (i < 0 || i >= 256) {
            throw new java.lang.IllegalArgumentException("iAP2 session id must fit in one byte".toString());
        }
        if (bArr.length > 65525) {
            throw new java.lang.IllegalArgumentException("iAP2 session payload exceeds 65525 bytes".toString());
        }
        if ((this.peerSynchronizationReceived || this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.NORMAL) && !fpPeerPayloadVerifyAcceptable(bArr)) {
            throw new java.lang.IllegalArgumentException(("iAP2 session payload exceeds peer maxLength " + this.peerSynchronization.fpFetchMaxLength()).toString());
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        sendPacket(new com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet(0, i, bArrCopyOf, 0, 0L, 24, null), j);
    }

    private final boolean fpDecodeAvailable(long j) {
        if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD) {
            return false;
        }
        if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DETECTING) {
            int size = this.receive.getSize();
            byte[] bArr = IAP2_MARKER;
            if (size < bArr.length) {
                return false;
            }
            if (!this.receive.matches(bArr)) {
                fpOpDie("iAP2 marker was not received");
                return false;
            }
            this.receive.discard(bArr.length);
            fpOpEnterNegotiating(j);
            return true;
        }
        com.shilapi.xcertplay.transport.Iap2LinkEngine.Header header = this.awaitingPayload;
        if (header != null) {
            int length = header.getLength() - 9;
            if (this.receive.getSize() < length) {
                return false;
            }
            byte[] bArrTake = this.receive.take(length);
            this.awaitingPayload = null;
            if (INSTANCE.fpChecksumOk(bArrTake)) {
                byte[] bArrCopyOf = java.util.Arrays.copyOf(bArrTake, bArrTake.length - 1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                fpProcessSlice(header, bArrCopyOf, j);
            }
            return true;
        }
        boolean z = false;
        while (this.receive.getSize() >= 2 && (this.receive.get(0) != -1 || this.receive.get(1) != 90)) {
            this.receive.discard(1);
            z = true;
        }
        if (this.receive.getSize() < 9) {
            return z;
        }
        com.shilapi.xcertplay.transport.Iap2LinkEngine.Header header2 = INSTANCE.parseHeader(this.receive.take(9));
        if (header2 != null && header2.getLength() >= 9) {
            if (header2.getLength() > 65535) {
                fpOpDie("iAP2 frame length " + header2.getLength() + " exceeds 65535");
                return false;
            }
            if (header2.getLength() == 9) {
                fpProcessSlice(header2, null, j);
            } else {
                this.awaitingPayload = header2;
            }
        }
        return true;
    }

    private final void fpOpEnterNegotiating(long j) {
        this.state = com.shilapi.xcertplay.transport.Iap2LinkEngine.State.NEGOTIATING;
        this.markerDeadlineMillis = null;
        fpTransmitSynchronization();
        if (this.state != com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD) {
            this.synchronizationDeadlineMillis = java.lang.Long.valueOf(j + 500);
        }
    }

    private final void fpProcessSlice(com.shilapi.xcertplay.transport.Iap2LinkEngine.Header header, byte[] bArr, long j) {
        if ((header.getControl() & 16) != 0) {
            fpOpDie("peer sent iAP2 reset");
            return;
        }
        if ((header.getControl() & 128) != 0) {
            com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload synchronizationPayloadDecode = com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload.INSTANCE.decode(bArr == null ? new byte[0] : bArr);
            if (synchronizationPayloadDecode != null) {
                fpProcessSynchronization(synchronizationPayloadDecode, header.getSequence());
            }
        }
        if ((header.getControl() & 64) != 0) {
            this.accumulatedAcknowledgements++;
            fpProcessAcknowledgement(header.fpFetchAcknowledgement(), j);
        }
        if ((header.getControl() & 32) != 0 && bArr != null) {
            fpProcessExtendedAcknowledgement(bArr);
        }
        if ((header.getControl() & (-65)) == 0 && bArr != null) {
            fpProcessPayload(new com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet(header.getSequence(), header.getSessionId(), bArr, 0, 0L, 24, null), j);
        }
        if (this.peerSynchronization.fpFetchMaxAcknowledgements() <= 0 || this.accumulatedAcknowledgements < this.peerSynchronization.fpFetchMaxAcknowledgements()) {
            return;
        }
        this.accumulatedAcknowledgements = 0;
        this.lastAcknowledgedReceived = java.lang.Integer.valueOf(this.lastReceivedInOrder);
        fpTransmitAcknowledgement();
    }

    private final void fpProcessSynchronization(com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload synchronizationPayload, int i) {
        if (this.state != com.shilapi.xcertplay.transport.Iap2LinkEngine.State.NEGOTIATING) {
            return;
        }
        this.peerSynchronization = synchronizationPayload;
        this.peerSynchronizationReceived = true;
        this.lastReceivedInOrder = i;
        this.lastAcknowledgedReceived = java.lang.Integer.valueOf(i);
        fpTransmitAcknowledgement();
    }

    private final void fpProcessAcknowledgement(int i, long j) {
        com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet packetPollFirst;
        if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.NEGOTIATING) {
            if (this.peerSynchronizationReceived && fpOpPeerLimitsAreUsable()) {
                java.util.ArrayDeque<com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet> arrayDeque = this.queued;
                if (!(arrayDeque instanceof java.util.Collection) || !arrayDeque.isEmpty()) {
                    java.util.Iterator<T> it = arrayDeque.iterator();
                    while (it.hasNext()) {
                        if (!fpPeerPayloadVerifyAcceptable(((com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) it.next()).getPayload())) {
                        }
                    }
                }
                this.state = com.shilapi.xcertplay.transport.Iap2LinkEngine.State.NORMAL;
                this.synchronizationDeadlineMillis = null;
                setWritable(true);
            }
            fpOpDie("peer iAP2 maxLength cannot carry pending control packets");
            return;
        }
        this.lastSentAcknowledged = java.lang.Integer.valueOf(i);
        while (true) {
            if (!this.unacknowledged.isEmpty()) {
                com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet packet = (com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) kotlin.collections.CollectionsKt.first(this.unacknowledged);
                int iFpOpSequenceDistance = INSTANCE.fpOpSequenceDistance(packet.getSequence(), this.lastSentAcknowledged);
                if (iFpOpSequenceDistance > 0 && iFpOpSequenceDistance <= this.peerSynchronization.fpFetchMaxAcknowledgements() + 10) {
                    this.receiveAcknowledgementDeadlineMillis = java.lang.Long.valueOf(packet.fpFetchDeadlineMs());
                    break;
                }
                this.unacknowledged.remove(0);
            } else {
                this.receiveAcknowledgementDeadlineMillis = null;
                break;
            }
        }
        while (INSTANCE.fpOpSequenceDistance(this.sentSequence, this.lastSentAcknowledged) < this.peerSynchronization.fpFetchMaxOutgoing() && (packetPollFirst = this.queued.pollFirst()) != null) {
            sendPacket(packetPollFirst, j);
            setWritable(true);
        }
    }

    private final void fpProcessExtendedAcknowledgement(byte[] bArr) {
        if (this.state != com.shilapi.xcertplay.transport.Iap2LinkEngine.State.NORMAL) {
            return;
        }
        java.util.Iterator<com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet> it = this.unacknowledged.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet next = it.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet packet = next;
            for (byte b : bArr) {
                if (INSTANCE.u8(b) == packet.getSequence()) {
                    packet.fpAssignRetransmissions(packet.fpFetchRetransmissions() + 1);
                    if (packet.fpFetchRetransmissions() == this.peerSynchronization.fpFetchMaxRetransmissions()) {
                        fpOpDie("iAP2 packet " + packet.getSequence() + " was not acknowledged");
                        return;
                    }
                    fpTransmitPayload(packet.getSequence(), packet.getSessionId(), packet.getPayload());
                    this.sendAcknowledgementDeadlineMillis = null;
                    this.receiveAcknowledgementDeadlineMillis = java.lang.Long.valueOf(packet.fpFetchDeadlineMs());
                    break;
                }
            }
        }
    }

    private final void fpProcessPayload(com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet packet, long j) {
        int iFpOpSequenceDistance = INSTANCE.fpOpSequenceDistance(packet.getSequence(), java.lang.Integer.valueOf(this.lastReceivedInOrder));
        if (iFpOpSequenceDistance == 0 || iFpOpSequenceDistance > this.peerSynchronization.fpFetchMaxOutgoing() + 10) {
            fpTransmitAcknowledgement();
            return;
        }
        java.util.ArrayList<com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet> arrayList = this.outOfOrder;
        if (!(arrayList instanceof java.util.Collection) || !arrayList.isEmpty()) {
            java.util.Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                if (((com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) it.next()).getSequence() == packet.getSequence()) {
                    return;
                }
            }
        }
        if (this.outOfOrder.size() >= this.config.fpFetchMaximumOutOfOrderPackets()) {
            fpOpDie("iAP2 out-of-order packet limit exceeded");
            return;
        }
        this.outOfOrder.add(packet);
        if (iFpOpSequenceDistance > 1) {
            if (iFpOpSequenceDistance < this.peerSynchronization.fpFetchMaxOutgoing()) {
                return;
            }
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            int iFpUpcomingSequence = this.lastReceivedInOrder;
            while (true) {
                com.shilapi.xcertplay.transport.Iap2LinkEngine.Companion companion = INSTANCE;
                if (companion.fpOpSequenceDistance(packet.getSequence(), java.lang.Integer.valueOf(iFpUpcomingSequence)) <= 1) {
                    this.sendAcknowledgementDeadlineMillis = null;
                    fpTransmitExtendedAcknowledgement(arrayList2);
                    return;
                } else {
                    iFpUpcomingSequence = companion.fpUpcomingSequence(iFpUpcomingSequence);
                    arrayList2.add(java.lang.Integer.valueOf(iFpUpcomingSequence));
                }
            }
        } else {
            java.util.ArrayList<com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet> arrayList3 = this.outOfOrder;
            if (arrayList3.size() > 1) {
                kotlin.collections.CollectionsKt.sortWith(arrayList3, new java.util.Comparator() { // from class: com.shilapi.xcertplay.transport.Iap2LinkEngine$handleData$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.fpOpSequenceDistance(((com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) t).getSequence(), java.lang.Integer.valueOf(this.this$0.lastReceivedInOrder))), java.lang.Integer.valueOf(com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.fpOpSequenceDistance(((com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) t2).getSequence(), java.lang.Integer.valueOf(this.this$0.lastReceivedInOrder))));
                    }
                });
            }
            while (!this.outOfOrder.isEmpty() && INSTANCE.fpOpSequenceDistance(((com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) kotlin.collections.CollectionsKt.first(this.outOfOrder)).getSequence(), java.lang.Integer.valueOf(this.lastReceivedInOrder)) == 1) {
                com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet packetRemove = this.outOfOrder.remove(0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packetRemove, "removeAt(...)");
                com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet packet2 = packetRemove;
                this.lastReceivedInOrder = packet2.getSequence();
                if (packet2.getSessionId() == 10) {
                    fpEnqueueEvt(new com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Control(packet2.getPayload()));
                } else {
                    fpEnqueueEvt(new com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Session(packet2.getSessionId(), packet2.getPayload()));
                }
            }
            if (this.peerSynchronization.fpFetchMaxAcknowledgements() == 0) {
                return;
            }
            if (INSTANCE.fpOpSequenceDistance(this.lastReceivedInOrder, this.lastAcknowledgedReceived) >= kotlin.ranges.RangesKt.coerceAtLeast(this.peerSynchronization.fpFetchMaxOutgoing() - this.config.fpFetchMaxOutgoingDelta(), 1)) {
                this.sendAcknowledgementDeadlineMillis = null;
                this.lastAcknowledgedReceived = java.lang.Integer.valueOf(this.lastReceivedInOrder);
                fpTransmitAcknowledgement();
                return;
            }
            this.sendAcknowledgementDeadlineMillis = java.lang.Long.valueOf(j + ((long) this.peerSynchronization.fpFetchAcknowledgementDeadlineMs()));
        }
    }

    private final void sendPacket(com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet packet, long nowMillis) {
        if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.NORMAL) {
            com.shilapi.xcertplay.transport.Iap2LinkEngine.Companion companion = INSTANCE;
            if (companion.fpOpSequenceDistance(this.sentSequence, this.lastSentAcknowledged) <= this.peerSynchronization.fpFetchMaxOutgoing()) {
                int iFpUpcomingSequence = companion.fpUpcomingSequence(this.sentSequence);
                this.sentSequence = iFpUpcomingSequence;
                packet.fpAssignSequence(iFpUpcomingSequence);
                packet.fpAssignRetransmissions(0);
                packet.fpAssignDeadlineMs(nowMillis + ((long) this.peerSynchronization.fpFetchRetransmissionDeadlineMs()));
                this.sendAcknowledgementDeadlineMillis = null;
                fpTransmitPayload(packet.getSequence(), packet.getSessionId(), packet.getPayload());
                this.lastAcknowledgedReceived = java.lang.Integer.valueOf(this.lastReceivedInOrder);
                if (this.peerSynchronization.fpFetchMaxRetransmissions() > 0) {
                    this.unacknowledged.add(packet);
                    this.receiveAcknowledgementDeadlineMillis = java.lang.Long.valueOf(packet.fpFetchDeadlineMs());
                    return;
                } else {
                    this.lastSentAcknowledged = java.lang.Integer.valueOf(this.sentSequence);
                    return;
                }
            }
        }
        if (this.queued.size() >= this.config.fpFetchMaximumQueuedPackets()) {
            fpOpDie("iAP2 outbound queue limit exceeded");
        } else {
            this.queued.add(packet);
            setWritable(false);
        }
    }

    private final void fpOpRetransmitDuePacket(long j) {
        java.lang.Object next;
        if (this.state != com.shilapi.xcertplay.transport.Iap2LinkEngine.State.NORMAL || this.unacknowledged.isEmpty()) {
            return;
        }
        java.util.Iterator<T> it = this.unacknowledged.iterator();
        java.lang.Long lValueOf = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long jFpFetchDeadlineMs = ((com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) next).fpFetchDeadlineMs();
                do {
                    java.lang.Object next2 = it.next();
                    long jFpFetchDeadlineMs2 = ((com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) next2).fpFetchDeadlineMs();
                    if (jFpFetchDeadlineMs > jFpFetchDeadlineMs2) {
                        next = next2;
                        jFpFetchDeadlineMs = jFpFetchDeadlineMs2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet packet = (com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) next;
        if (packet == null) {
            return;
        }
        java.util.ArrayList<com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet> arrayList = this.unacknowledged;
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.lang.Object obj : arrayList) {
            if (((com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) obj) != packet) {
                arrayList2.add(obj);
            }
        }
        java.util.Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            lValueOf = java.lang.Long.valueOf(((com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) it2.next()).fpFetchDeadlineMs());
            while (it2.hasNext()) {
                java.lang.Long lValueOf2 = java.lang.Long.valueOf(((com.shilapi.xcertplay.transport.Iap2LinkEngine.Packet) it2.next()).fpFetchDeadlineMs());
                if (lValueOf.compareTo(lValueOf2) > 0) {
                    lValueOf = lValueOf2;
                }
            }
        }
        java.lang.Long lValueOf3 = lValueOf;
        packet.fpAssignDeadlineMs(j + ((long) this.peerSynchronization.fpFetchRetransmissionDeadlineMs()));
        packet.fpAssignRetransmissions(packet.fpFetchRetransmissions() + 1);
        if (packet.fpFetchRetransmissions() != this.peerSynchronization.fpFetchMaxRetransmissions()) {
            fpTransmitPayload(packet.getSequence(), packet.getSessionId(), packet.getPayload());
            if (lValueOf3 == null) {
                lValueOf3 = java.lang.Long.valueOf(packet.fpFetchDeadlineMs());
            }
            this.receiveAcknowledgementDeadlineMillis = lValueOf3;
            return;
        }
        fpOpDie("iAP2 packet " + packet.getSequence() + " was not acknowledged");
    }

    private final void fpTransmitSynchronization() {
        fpEmitPacket(fpNativeSynchronization().encode(), this.sentSequence, 128, 0);
    }

    private final void fpTransmitAcknowledgement() {
        fpEmitPacket(null, this.sentSequence, 64, 0);
    }

    private final void fpTransmitExtendedAcknowledgement(java.util.List<java.lang.Integer> list) {
        java.util.List<java.lang.Integer> list2 = list;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
        java.util.Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(java.lang.Byte.valueOf((byte) ((java.lang.Number) it.next()).intValue()));
        }
        fpEmitPacket(kotlin.collections.CollectionsKt.toByteArray(arrayList), this.sentSequence, 32, 0);
    }

    private final void fpTransmitPayload(int i, int i2, byte[] bArr) {
        fpEmitPacket(bArr, i, 64, i2);
    }

    private final void fpEmitPacket(byte[] bArr, int i, int i2, int i3) {
        if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD) {
            return;
        }
        this.accumulatedAcknowledgements = 0;
        int length = bArr != null ? bArr.length + 10 : 9;
        byte[] bArr2 = new byte[9];
        bArr2[0] = LINK_START_HIGH;
        bArr2[1] = LINK_START_LOW;
        bArr2[2] = (byte) (length >>> 8);
        bArr2[3] = (byte) length;
        bArr2[4] = (byte) i2;
        bArr2[5] = (byte) i;
        bArr2[6] = (byte) this.lastReceivedInOrder;
        bArr2[7] = (byte) i3;
        com.shilapi.xcertplay.transport.Iap2LinkEngine.Companion companion = INSTANCE;
        bArr2[8] = (byte) companion.checksum(bArr2, 8);
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(length);
        byteArrayOutputStream.write(bArr2);
        if (bArr != null) {
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(companion.checksum(bArr, bArr.length));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        fpAppendOut(byteArray);
    }

    private final void setWritable(boolean value) {
        if (this.writable == value) {
            return;
        }
        this.writable = value;
        fpEnqueueEvt(new com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Writable(value));
    }

    private final void fpOpDie(java.lang.String str) {
        if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD) {
            return;
        }
        this.markerDeadlineMillis = null;
        this.synchronizationDeadlineMillis = null;
        this.sendAcknowledgementDeadlineMillis = null;
        this.receiveAcknowledgementDeadlineMillis = null;
        this.state = com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD;
        this.writable = false;
        this.output.reset();
        this.events.clear();
        this.events.add(new com.shilapi.xcertplay.transport.Iap2LinkEngine.Event.Dead(str));
    }

    private final boolean fpAppendOut(byte[] bArr) {
        if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD) {
            return false;
        }
        if (bArr.length > this.config.fpFetchMaximumQueuedOutBytes() - this.output.size()) {
            fpOpDie("iAP2 pending output limit exceeded");
            return false;
        }
        this.output.write(bArr);
        return true;
    }

    private final void fpEnqueueEvt(com.shilapi.xcertplay.transport.Iap2LinkEngine.Event event) {
        if (this.state == com.shilapi.xcertplay.transport.Iap2LinkEngine.State.DEAD) {
            return;
        }
        if (this.events.size() >= this.config.fpFetchMaximumQueuedEvents()) {
            fpOpDie("iAP2 pending event limit exceeded");
        } else {
            this.events.add(event);
        }
    }

    private final boolean fpOpPeerLimitsAreUsable() {
        return this.peerSynchronization.fpFetchMaxLength() > 10;
    }

    private final boolean fpPeerPayloadVerifyAcceptable(byte[] bArr) {
        return fpOpPeerLimitsAreUsable() && bArr.length <= this.peerSynchronization.fpFetchMaxLength() + (-10);
    }

    private final com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload fpNativeSynchronization() {
        return new com.shilapi.xcertplay.transport.Iap2LinkEngine.SynchronizationPayload(this.config.fpFetchMaxOutgoing(), 65535, this.config.fpFetchZeroAcknowledgements() ? 0 : DEFAULT_RETRANSMISSION_TIMEOUT_MILLIS, this.config.fpFetchZeroAcknowledgements() ? 0 : this.config.fpFetchAcknowledgementDeadlineMs(), this.config.fpFetchZeroAcknowledgements() ? 0 : 4, this.config.fpFetchZeroAcknowledgements() ? 0 : 3, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor[]{new com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor(10, 0, this.config.fpFetchControlSessRev()), new com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor(11, 2, 1), new com.shilapi.xcertplay.transport.Iap2LinkEngine.SessionDescriptor(12, 1, 2)}));
    }

    /* JADX INFO: compiled from: Iap2LinkEngine.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\u0007J\u0011\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0086\u0002J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005J\b\u0010\u001a\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$ReceiveBuffer;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "head", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "tail", "size", "getSize", "()I", "remainingCapacity", "get", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", "append", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "source", "offset", "count", "discard", "take", "matches", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expected", "compact", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ReceiveBuffer {
        private final byte[] bytes = new byte[65535];
        private int head;
        private int tail;

        public final int getSize() {
            return this.tail - this.head;
        }

        public final int remainingCapacity() {
            compact();
            return this.bytes.length - this.tail;
        }

        public final byte get(int index) {
            return this.bytes[this.head + index];
        }

        public final void append(byte[] source, int offset, int count) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            if (count > remainingCapacity()) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            kotlin.collections.ArraysKt.copyInto(source, this.bytes, this.tail, offset, offset + count);
            this.tail += count;
        }

        public final void discard(int count) {
            if (count < 0 || count > getSize()) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            int i = this.head + count;
            this.head = i;
            if (i == this.tail) {
                this.head = 0;
                this.tail = 0;
            }
        }

        public final byte[] take(int count) {
            if (count < 0 || count > getSize()) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            byte[] bArr = this.bytes;
            int i = this.head;
            byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArr, i, i + count);
            discard(count);
            return bArrCopyOfRange;
        }

        public final boolean matches(byte[] expected) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(expected, "expected");
            java.lang.Iterable indices = kotlin.collections.ArraysKt.getIndices(expected);
            if ((indices instanceof java.util.Collection) && ((java.util.Collection) indices).isEmpty()) {
                return true;
            }
            kotlin.collections.IntIterator it = indices.iterator();
            while (it.hasNext()) {
                int iNextInt = it.nextInt();
                if (this.bytes[this.head + iNextInt] != expected[iNextInt]) {
                    return false;
                }
            }
            return true;
        }

        private final void compact() {
            int i = this.head;
            if (i == 0) {
                return;
            }
            int i2 = this.tail;
            if (i < i2) {
                byte[] bArr = this.bytes;
                kotlin.collections.ArraysKt.copyInto(bArr, bArr, 0, i, i2);
            }
            this.tail -= this.head;
            this.head = 0;
        }
    }

    /* JADX INFO: compiled from: Iap2LinkEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\tH\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010$\u001a\u00020\tH\u0002J\u0018\u0010'\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u001f\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0002J\u0018\u0010.\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u0005H\u0002J\u0010\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0014H\u0002J\u0018\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "CONTROL_SESSION_ID", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "EA_SESSION_ID", "FILE_TRANSFER_SESSION_ID", "IAP2_MARKER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getIAP2_MARKER", "()[B", "HEADER_BYTES", "CHECKSUM_BYTES", "MAX_WIRE_FRAME_BYTES", "MAX_PAYLOAD_BYTES", "SESSION_DESCRIPTOR_BYTES", "SYNCHRONIZATION_FIXED_BYTES", "SYNCHRONIZATION_VERSION", "LINK_START_HIGH", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "LINK_START_LOW", "CONTROL_SYNCHRONIZE", "CONTROL_ACKNOWLEDGEMENT", "CONTROL_EXTENDED_ACKNOWLEDGEMENT", "CONTROL_RESET", "INITIAL_SEQUENCE", "MARKER_RESEND_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SYNCHRONIZATION_RESEND_MILLIS", "DEFAULT_RETRANSMISSION_TIMEOUT_MILLIS", "DEFAULT_MAX_RETRANSMISSIONS", "DEFAULT_MAX_ACKNOWLEDGEMENTS", "ACK_SLACK", "parseHeader", "Lcom/shilapi/xcertplay/transport/Iap2LinkEngine$Header;", "bytes", "checksumValid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "checksum", "count", "sequenceDistance", "sequence", "previous", "(ILjava/lang/Integer;)I", "nextSequence", "readU16", "offset", "u8", "byte", "writeU16", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "out", "Ljava/io/ByteArrayOutputStream;", "value", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int fpUpcomingSequence(int i) {
            return (i + 1) & 255;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int u8(byte b) {
            return b & com.shilapi.xcertplay.transport.Iap2LinkEngine.LINK_START_HIGH;
        }

        private Companion() {
        }

        public final byte[] fpFetchIap2Marker() {
            return com.shilapi.xcertplay.transport.Iap2LinkEngine.IAP2_MARKER;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final com.shilapi.xcertplay.transport.Iap2LinkEngine.Header parseHeader(byte[] bytes) {
            if (bytes.length == 9 && fpChecksumOk(bytes) && bytes[0] == -1 && bytes[1] == 90) {
                return new com.shilapi.xcertplay.transport.Iap2LinkEngine.Header(fpScanU16(bytes, 2), u8(bytes[4]), u8(bytes[5]), u8(bytes[6]), u8(bytes[7]));
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int checksum(byte[] bytes, int count) {
            java.util.Iterator it = kotlin.collections.ArraysKt.take(bytes, count).iterator();
            int iU8 = 0;
            while (it.hasNext()) {
                iU8 += com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.u8(((java.lang.Number) it.next()).byteValue());
            }
            return (-iU8) & 255;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int fpOpSequenceDistance(int i, java.lang.Integer num) {
            if (num == null) {
                return 0;
            }
            return (i - num.intValue()) & 255;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int fpScanU16(byte[] bArr, int i) {
            return u8(bArr[i + 1]) | (u8(bArr[i]) << 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void writeU16(java.io.ByteArrayOutputStream out, int value) {
            out.write(value >>> 8);
            out.write(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean fpChecksumOk(byte[] bArr) {
            int iU8 = 0;
            for (byte b : bArr) {
                iU8 = (iU8 + com.shilapi.xcertplay.transport.Iap2LinkEngine.INSTANCE.u8(b)) & 255;
            }
            return iU8 == 0;
        }
    }
}
