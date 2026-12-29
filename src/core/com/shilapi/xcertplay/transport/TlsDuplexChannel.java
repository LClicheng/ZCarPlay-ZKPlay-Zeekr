package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: TlsDuplexChannel.kt */
@kotlin.Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ;2\u00020\u0001:\u000489:;B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0015H\u0016J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020'H\u0002J\u0010\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u0017H\u0002J\b\u0010-\u001a\u00020\u0015H\u0002J\b\u0010.\u001a\u00020\u0015H\u0002J\u0018\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u00020'2\u0006\u00101\u001a\u00020\u001aH\u0002J\u0014\u00102\u001a\u00020\u00132\n\u00103\u001a\u000604j\u0002`5H\u0002J\u0010\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/shilapi/xcertplay/transport/TlsDuplexChannel;", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "underlying", "engine", "Ljavax/net/ssl/SSLEngine;", "<init>", "(Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;Ljavax/net/ssl/SSLEngine;)V", "stateLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "engineLock", "readLock", "writeLock", "encryptedInput", "Lcom/shilapi/xcertplay/transport/TlsDuplexChannel$ByteQueue;", "plaintextInput", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "inboundEnded", "failure", "Lcom/shilapi/xcertplay/transport/IphoneUsbException;", "send", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "data", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "recv", "maxBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "close", "performHandshake", "receiveLocked", "deadline", "Lcom/shilapi/xcertplay/transport/TlsDuplexChannel$Deadline;", "progressPostHandshake", "initialStatus", "Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;", "runDelegatedTasks", "wrap", "Lcom/shilapi/xcertplay/transport/TlsDuplexChannel$EngineOutcome;", "source", "Ljava/nio/ByteBuffer;", "unwrap", "sendEncrypted", "bytes", "finishInbound", "checkWritable", "checkProgress", "outcome", "previous", "fail", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "grow", "capacity", "EngineOutcome", "Deadline", "ByteQueue", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TlsDuplexChannel implements com.shilapi.xcertplay.transport.BlockingDuplexByteStream {
    private static final int MAXIMUM_CLOSE_WRAP_STEPS = 4;
    private static final int MAXIMUM_CONTROL_STEPS = 32;
    private static final int MAXIMUM_NO_PROGRESS_STEPS = 8;
    private static final int MAXIMUM_TLS_BUFFER_BYTES = 1048576;
    private static final long NANOS_PER_MILLISECOND = 1000000;
    private static final int RECEIVE_CHUNK_BYTES = 16384;
    private boolean closed;
    private final com.shilapi.xcertplay.transport.TlsDuplexChannel.ByteQueue encryptedInput;
    private final javax.net.ssl.SSLEngine engine;
    private final java.lang.Object engineLock;
    private com.shilapi.xcertplay.transport.IphoneUsbException failure;
    private boolean inboundEnded;
    private final com.shilapi.xcertplay.transport.TlsDuplexChannel.ByteQueue plaintextInput;
    private final java.lang.Object readLock;
    private final java.lang.Object stateLock;
    private final com.shilapi.xcertplay.transport.BlockingDuplexByteStream underlying;
    private final java.lang.Object writeLock;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.TlsDuplexChannel.Companion INSTANCE = new com.shilapi.xcertplay.transport.TlsDuplexChannel.Companion(null);
    private static final java.lang.String[] ALLOWED_PROTOCOLS = {"TLSv1.3", "TLSv1.2"};

    /* JADX INFO: compiled from: TlsDuplexChannel.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[javax.net.ssl.SSLEngineResult.Status.values().length];
            try {
                iArr[javax.net.ssl.SSLEngineResult.Status.OK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[javax.net.ssl.SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[javax.net.ssl.SSLEngineResult.Status.CLOSED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ TlsDuplexChannel(com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, javax.net.ssl.SSLEngine sSLEngine, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(blockingDuplexByteStream, sSLEngine);
    }

    @kotlin.jvm.JvmStatic
    public static final com.shilapi.xcertplay.transport.TlsDuplexChannel open(com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, com.shilapi.xcertplay.transport.LockdownPairRecord lockdownPairRecord, long j) throws java.security.GeneralSecurityException, com.shilapi.xcertplay.transport.IphoneUsbException {
        return INSTANCE.open(blockingDuplexByteStream, lockdownPairRecord, j);
    }

    private TlsDuplexChannel(com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, javax.net.ssl.SSLEngine sSLEngine) {
        this.underlying = blockingDuplexByteStream;
        this.engine = sSLEngine;
        this.stateLock = new java.lang.Object();
        this.engineLock = new java.lang.Object();
        this.readLock = new java.lang.Object();
        this.writeLock = new java.lang.Object();
        this.encryptedInput = new com.shilapi.xcertplay.transport.TlsDuplexChannel.ByteQueue();
        this.plaintextInput = new com.shilapi.xcertplay.transport.TlsDuplexChannel.ByteQueue();
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
    public void send(byte[] data) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        synchronized (this.writeLock) {
            fpAuditWritable();
            if (data.length != 0) {
                try {
                    java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(data);
                    while (byteBufferWrap.hasRemaining()) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(byteBufferWrap);
                        com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome engineOutcomeWrap = wrap(byteBufferWrap);
                        fpTransmitEncrypted(engineOutcomeWrap.getBytes());
                        if (engineOutcomeWrap.getResult().getStatus() == javax.net.ssl.SSLEngineResult.Status.CLOSED) {
                            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS outbound stream closed during send");
                        }
                        javax.net.ssl.SSLEngineResult.HandshakeStatus handshakeStatus = engineOutcomeWrap.getResult().getHandshakeStatus();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(handshakeStatus, "getHandshakeStatus(...)");
                        if (fpProgressEnqueueHandshake(handshakeStatus)) {
                            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS send requires inbound post-handshake processing");
                        }
                        if (engineOutcomeWrap.getResult().bytesConsumed() == 0 && engineOutcomeWrap.getBytes().length == 0) {
                            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS send made no progress");
                        }
                    }
                } catch (java.lang.Exception e) {
                    throw fail(e);
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
    public byte[] recv(int maxBytes, long timeoutMillis) {
        byte[] bArrFpOpReceiveLocked;
        synchronized (this.readLock) {
            if (maxBytes <= 0) {
                throw new java.lang.IllegalArgumentException("maxBytes must be positive".toString());
            }
            if (timeoutMillis <= 0) {
                throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
            }
            try {
                bArrFpOpReceiveLocked = fpOpReceiveLocked(maxBytes, new com.shilapi.xcertplay.transport.TlsDuplexChannel.Deadline(timeoutMillis));
            } catch (java.lang.Exception e) {
                throw fail(e);
            }
        }
        return bArrFpOpReceiveLocked;
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        boolean z;
        boolean zIsOutboundDone;
        synchronized (this.stateLock) {
            if (this.closed) {
                z = false;
            } else {
                z = true;
                this.closed = true;
            }
        }
        if (z) {
            try {
                synchronized (this.writeLock) {
                    synchronized (this.engineLock) {
                        if (!this.engine.isOutboundDone()) {
                            this.engine.closeOutbound();
                        }
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    }
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        if (i >= 4) {
                            break;
                        }
                        synchronized (this.engineLock) {
                            zIsOutboundDone = this.engine.isOutboundDone();
                        }
                        if (!zIsOutboundDone) {
                            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(0);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
                            com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome engineOutcomeWrap = wrap(byteBufferAllocate);
                            fpTransmitEncrypted(engineOutcomeWrap.getBytes());
                            javax.net.ssl.SSLEngineResult.HandshakeStatus handshakeStatus = engineOutcomeWrap.getResult().getHandshakeStatus();
                            if (handshakeStatus == javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_TASK) {
                                handshakeStatus = fpOpRunDelegatedTasks();
                            }
                            if (engineOutcomeWrap.getResult().getStatus() == javax.net.ssl.SSLEngineResult.Status.CLOSED || handshakeStatus != javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP) {
                                break;
                                break;
                            }
                            i = i2;
                        } else {
                            break;
                        }
                    }
                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                }
            } catch (java.lang.Exception unused) {
            } catch (java.lang.Throwable th) {
                try {
                    this.underlying.close();
                } catch (java.lang.Exception unused2) {
                }
                throw th;
            }
            try {
                this.underlying.close();
            } catch (java.lang.Exception unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fpRunHandshake(long j) throws kotlin.NoWhenBranchMatchedException, com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut, com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        javax.net.ssl.SSLEngineResult.HandshakeStatus handshakeStatus;
        com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome engineOutcomeWrap;
        com.shilapi.xcertplay.transport.TlsDuplexChannel.Deadline deadline = new com.shilapi.xcertplay.transport.TlsDuplexChannel.Deadline(j);
        synchronized (this.engineLock) {
            this.engine.beginHandshake();
            handshakeStatus = this.engine.getHandshakeStatus();
        }
        while (true) {
            int iFpAuditProgress = 0;
            while (true) {
                com.shilapi.xcertplay.transport.TlsDuplexChannel.Companion companion = INSTANCE;
                kotlin.jvm.internal.Intrinsics.checkNotNull(handshakeStatus);
                if (!companion.fpVerifyHandshakeComplete(handshakeStatus)) {
                    deadline.fpRequireRemainingMs();
                    if (handshakeStatus == javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_TASK) {
                        handshakeStatus = fpOpRunDelegatedTasks();
                        break;
                    }
                    if (handshakeStatus == javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP) {
                        synchronized (this.writeLock) {
                            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(0);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
                            engineOutcomeWrap = wrap(byteBufferAllocate);
                            fpTransmitEncrypted(engineOutcomeWrap.getBytes());
                        }
                        if (engineOutcomeWrap.getResult().getStatus() == javax.net.ssl.SSLEngineResult.Status.CLOSED) {
                            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS handshake closed while wrapping");
                        }
                        handshakeStatus = engineOutcomeWrap.getResult().getHandshakeStatus();
                        iFpAuditProgress = fpAuditProgress(engineOutcomeWrap, iFpAuditProgress);
                    } else {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(handshakeStatus);
                        if (companion.fpVerifyNeedUnwrap(handshakeStatus)) {
                            com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome engineOutcomeUnwrap = unwrap();
                            this.plaintextInput.append(engineOutcomeUnwrap.getBytes());
                            javax.net.ssl.SSLEngineResult.Status status = engineOutcomeUnwrap.getResult().getStatus();
                            int i = status == null ? -1 : com.shilapi.xcertplay.transport.TlsDuplexChannel.WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS peer closed during handshake");
                                    }
                                    if (i == 4) {
                                        throw new java.lang.IllegalStateException("unwrap handles overflow internally".toString());
                                    }
                                    throw new kotlin.NoWhenBranchMatchedException();
                                }
                                byte[] bArrRecv = this.underlying.recv(16384, deadline.fpRequireRemainingMs());
                                if (bArrRecv == null) {
                                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("TLS handshake timed out", null, 2, null);
                                }
                                if (bArrRecv.length == 0) {
                                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS transport ended during handshake");
                                }
                                this.encryptedInput.append(bArrRecv);
                                break;
                            }
                            handshakeStatus = engineOutcomeUnwrap.getResult().getHandshakeStatus();
                            iFpAuditProgress = fpAuditProgress(engineOutcomeUnwrap, iFpAuditProgress);
                        } else {
                            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Unsupported TLS handshake state " + handshakeStatus.name());
                        }
                    }
                } else {
                    deadline.fpRequireRemainingMs();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final byte[] fpOpReceiveLocked(int i, com.shilapi.xcertplay.transport.TlsDuplexChannel.Deadline deadline) throws kotlin.NoWhenBranchMatchedException, com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        byte[] bArrTake = this.plaintextInput.take(i);
        if (bArrTake != null) {
            return bArrTake;
        }
        synchronized (this.stateLock) {
            com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException = this.failure;
            if (iphoneUsbException != null) {
                throw iphoneUsbException;
            }
            if (this.inboundEnded) {
                return new byte[0];
            }
            if (this.closed) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("TLS channel is closed", null, 2, null);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            while (true) {
                int iFpAuditProgress = 0;
                while (deadline.fpRemainingMs() != null) {
                    com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome engineOutcomeUnwrap = unwrap();
                    this.plaintextInput.append(engineOutcomeUnwrap.getBytes());
                    javax.net.ssl.SSLEngineResult.Status status = engineOutcomeUnwrap.getResult().getStatus();
                    int i2 = status == null ? -1 : com.shilapi.xcertplay.transport.TlsDuplexChannel.WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
                    if (i2 == 1) {
                        iFpAuditProgress = fpAuditProgress(engineOutcomeUnwrap, iFpAuditProgress);
                        javax.net.ssl.SSLEngineResult.HandshakeStatus handshakeStatus = engineOutcomeUnwrap.getResult().getHandshakeStatus();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(handshakeStatus, "getHandshakeStatus(...)");
                        fpProgressEnqueueHandshake(handshakeStatus);
                        byte[] bArrTake2 = this.plaintextInput.take(i);
                        if (bArrTake2 != null) {
                            return bArrTake2;
                        }
                    } else {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    throw new kotlin.NoWhenBranchMatchedException();
                                }
                                throw new java.lang.IllegalStateException("unwrap handles overflow internally".toString());
                            }
                            byte[] bArrTake3 = this.plaintextInput.take(i);
                            if (bArrTake3 != null) {
                                fpOpFinishInbound();
                                return bArrTake3;
                            }
                            fpOpFinishInbound();
                            return new byte[0];
                        }
                        byte[] bArrTake4 = this.plaintextInput.take(i);
                        if (bArrTake4 != null) {
                            return bArrTake4;
                        }
                        java.lang.Long lFpRemainingMs = deadline.fpRemainingMs();
                        if (lFpRemainingMs == null) {
                            return null;
                        }
                        byte[] bArrRecv = this.underlying.recv(16384, lFpRemainingMs.longValue());
                        if (bArrRecv == null) {
                            return null;
                        }
                        if (bArrRecv.length == 0) {
                            if (this.encryptedInput.getSize() != 0) {
                                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS transport ended inside a record");
                            }
                            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS transport ended without close_notify");
                        }
                        this.encryptedInput.append(bArrRecv);
                    }
                }
                return null;
            }
        }
    }

    private final boolean fpProgressEnqueueHandshake(javax.net.ssl.SSLEngineResult.HandshakeStatus handshakeStatus) throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome engineOutcomeWrap;
        int i = 0;
        while (true) {
            i++;
            if (i > 32) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS post-handshake processing did not converge");
            }
            if (handshakeStatus == javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_TASK) {
                handshakeStatus = fpOpRunDelegatedTasks();
            } else if (handshakeStatus == javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP) {
                synchronized (this.writeLock) {
                    java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
                    engineOutcomeWrap = wrap(byteBufferAllocate);
                    fpTransmitEncrypted(engineOutcomeWrap.getBytes());
                }
                if (engineOutcomeWrap.getResult().getStatus() == javax.net.ssl.SSLEngineResult.Status.CLOSED) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS outbound stream closed during post-handshake processing");
                }
                if (engineOutcomeWrap.getResult().bytesConsumed() == 0 && engineOutcomeWrap.getBytes().length == 0 && engineOutcomeWrap.getResult().getHandshakeStatus() == javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS post-handshake wrap made no progress");
                }
                handshakeStatus = engineOutcomeWrap.getResult().getHandshakeStatus();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(handshakeStatus, "getHandshakeStatus(...)");
            } else {
                com.shilapi.xcertplay.transport.TlsDuplexChannel.Companion companion = INSTANCE;
                if (companion.fpVerifyNeedUnwrap(handshakeStatus)) {
                    return true;
                }
                if (companion.fpVerifyHandshakeComplete(handshakeStatus)) {
                    return false;
                }
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Unsupported TLS post-handshake state " + handshakeStatus.name());
            }
        }
    }

    private final javax.net.ssl.SSLEngineResult.HandshakeStatus fpOpRunDelegatedTasks() {
        javax.net.ssl.SSLEngineResult.HandshakeStatus handshakeStatus;
        synchronized (this.engineLock) {
            while (true) {
                java.lang.Runnable delegatedTask = this.engine.getDelegatedTask();
                if (delegatedTask != null) {
                    delegatedTask.run();
                } else {
                    handshakeStatus = this.engine.getHandshakeStatus();
                }
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(handshakeStatus, "synchronized(...)");
        return handshakeStatus;
    }

    private final com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome wrap(java.nio.ByteBuffer source) throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        int packetBufferSize;
        javax.net.ssl.SSLEngineResult sSLEngineResultWrap;
        synchronized (this.engineLock) {
            packetBufferSize = this.engine.getSession().getPacketBufferSize();
        }
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(packetBufferSize, 1);
        while (iCoerceAtLeast <= 1048576) {
            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(iCoerceAtLeast);
            synchronized (this.engineLock) {
                sSLEngineResultWrap = this.engine.wrap(source, byteBufferAllocate);
            }
            if (sSLEngineResultWrap.getStatus() == javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW) {
                if (sSLEngineResultWrap.bytesConsumed() != 0 || sSLEngineResultWrap.bytesProduced() != 0) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS wrap overflow consumed data");
                }
                iCoerceAtLeast = grow(iCoerceAtLeast);
            } else {
                if (sSLEngineResultWrap.getStatus() == javax.net.ssl.SSLEngineResult.Status.BUFFER_UNDERFLOW) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS wrap reported buffer underflow");
                }
                byteBufferAllocate.flip();
                kotlin.jvm.internal.Intrinsics.checkNotNull(sSLEngineResultWrap);
                byte[] bArr = new byte[byteBufferAllocate.remaining()];
                byteBufferAllocate.get(bArr);
                return new com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome(sSLEngineResultWrap, bArr);
            }
        }
        throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS packet buffer exceeds the defensive limit");
    }

    private final com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome unwrap() throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        int applicationBufferSize;
        javax.net.ssl.SSLEngineResult sSLEngineResultUnwrap;
        synchronized (this.engineLock) {
            applicationBufferSize = this.engine.getSession().getApplicationBufferSize();
        }
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(applicationBufferSize, 1);
        while (iCoerceAtLeast <= 1048576) {
            java.nio.ByteBuffer byteBufferFpAsByteRing = this.encryptedInput.fpAsByteRing();
            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(iCoerceAtLeast);
            synchronized (this.engineLock) {
                sSLEngineResultUnwrap = this.engine.unwrap(byteBufferFpAsByteRing, byteBufferAllocate);
            }
            if (sSLEngineResultUnwrap.getStatus() == javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW) {
                if (sSLEngineResultUnwrap.bytesConsumed() != 0 || sSLEngineResultUnwrap.bytesProduced() != 0) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS unwrap overflow consumed data");
                }
                iCoerceAtLeast = grow(iCoerceAtLeast);
            } else {
                this.encryptedInput.discard(sSLEngineResultUnwrap.bytesConsumed());
                byteBufferAllocate.flip();
                kotlin.jvm.internal.Intrinsics.checkNotNull(sSLEngineResultUnwrap);
                byte[] bArr = new byte[byteBufferAllocate.remaining()];
                byteBufferAllocate.get(bArr);
                return new com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome(sSLEngineResultUnwrap, bArr);
            }
        }
        throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS application buffer exceeds the defensive limit");
    }

    private final void fpTransmitEncrypted(byte[] bArr) {
        if (bArr.length == 0) {
            return;
        }
        this.underlying.send(bArr);
    }

    private final void fpOpFinishInbound() {
        synchronized (this.stateLock) {
            this.inboundEnded = true;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        close();
    }

    private final void fpAuditWritable() {
        synchronized (this.stateLock) {
            com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException = this.failure;
            if (iphoneUsbException != null) {
                throw iphoneUsbException;
            }
            if (this.closed) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("TLS channel is closed", null, 2, null);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final int fpAuditProgress(com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome engineOutcome, int i) throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        if (engineOutcome.getResult().bytesConsumed() == 0) {
            if (engineOutcome.getBytes().length == 0) {
                int i2 = i + 1;
                if (i2 < 8) {
                    return i2;
                }
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS engine made no progress");
            }
        }
        return 0;
    }

    private final com.shilapi.xcertplay.transport.IphoneUsbException fail(java.lang.Exception error) {
        com.shilapi.xcertplay.transport.IphoneUsbException.Protocol protocol;
        boolean z;
        if (error instanceof com.shilapi.xcertplay.transport.IphoneUsbException) {
            protocol = (com.shilapi.xcertplay.transport.IphoneUsbException) error;
        } else {
            protocol = new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS channel failed (" + error.getClass().getSimpleName() + ")");
        }
        synchronized (this.stateLock) {
            if (this.failure == null) {
                this.failure = protocol;
            }
            if (this.closed) {
                z = false;
            } else {
                z = true;
                this.closed = true;
            }
        }
        if (z) {
            try {
                this.underlying.close();
            } catch (java.lang.Exception unused) {
            }
        }
        synchronized (this.stateLock) {
            com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException = this.failure;
            if (iphoneUsbException != null) {
                protocol = iphoneUsbException;
            }
        }
        return protocol;
    }

    private final int grow(int capacity) {
        if (capacity >= 1048576) {
            return 1048577;
        }
        return java.lang.Math.min(1048576, capacity * 2);
    }

    /* JADX INFO: compiled from: TlsDuplexChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/TlsDuplexChannel$EngineOutcome;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "result", "Ljavax/net/ssl/SSLEngineResult;", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljavax/net/ssl/SSLEngineResult;[B)V", "getResult", "()Ljavax/net/ssl/SSLEngineResult;", "getBytes", "()[B", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class EngineOutcome {
        private final byte[] bytes;
        private final javax.net.ssl.SSLEngineResult result;

        public static /* synthetic */ com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome copy$default(com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome engineOutcome, javax.net.ssl.SSLEngineResult sSLEngineResult, byte[] bArr, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                sSLEngineResult = engineOutcome.result;
            }
            if ((i & 2) != 0) {
                bArr = engineOutcome.bytes;
            }
            return engineOutcome.copy(sSLEngineResult, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final javax.net.ssl.SSLEngineResult getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getBytes() {
            return this.bytes;
        }

        public final com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome copy(javax.net.ssl.SSLEngineResult result, byte[] bytes) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(result, "result");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
            return new com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome(result, bytes);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome)) {
                return false;
            }
            com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome engineOutcome = (com.shilapi.xcertplay.transport.TlsDuplexChannel.EngineOutcome) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.result, engineOutcome.result) && kotlin.jvm.internal.Intrinsics.areEqual(this.bytes, engineOutcome.bytes);
        }

        public int hashCode() {
            return (this.result.hashCode() * 31) + java.util.Arrays.hashCode(this.bytes);
        }

        public java.lang.String toString() {
            return "EngineOutcome(result=" + this.result + ", bytes=" + java.util.Arrays.toString(this.bytes) + ")";
        }

        public EngineOutcome(javax.net.ssl.SSLEngineResult sSLEngineResult, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sSLEngineResult, "result");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
            this.result = sSLEngineResult;
            this.bytes = bArr;
        }

        public final javax.net.ssl.SSLEngineResult getResult() {
            return this.result;
        }

        public final byte[] getBytes() {
            return this.bytes;
        }
    }

    /* JADX INFO: compiled from: TlsDuplexChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0006\u0010\n\u001a\u00020\u0003R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/transport/TlsDuplexChannel$Deadline;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(J)V", "startNanos", "timeoutNanos", "remainingMillis", "()Ljava/lang/Long;", "requireRemainingMillis", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Deadline {
        private final long startNanos = java.lang.System.nanoTime();
        private final long timeoutNanos;

        public Deadline(long j) {
            this.timeoutNanos = java.lang.Math.min(j, 9223372036854L) * 1000000;
        }

        public final java.lang.Long fpRemainingMs() {
            long jNanoTime = this.timeoutNanos - (java.lang.System.nanoTime() - this.startNanos);
            if (jNanoTime <= 0) {
                return null;
            }
            return java.lang.Long.valueOf(((jNanoTime - 1) / 1000000) + 1);
        }

        public final long fpRequireRemainingMs() throws com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut {
            java.lang.Long lFpRemainingMs = fpRemainingMs();
            if (lFpRemainingMs != null) {
                return lFpRemainingMs.longValue();
            }
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("TLS handshake timed out", null, 2, null);
        }
    }

    /* JADX INFO: compiled from: TlsDuplexChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0007J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/transport/TlsDuplexChannel$ByteQueue;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offset", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "size", "getSize", "()I", "append", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "asByteBuffer", "Ljava/nio/ByteBuffer;", "discard", "count", "take", "maxBytes", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ByteQueue {
        private byte[] bytes = new byte[0];
        private int offset;

        public final int getSize() {
            return this.bytes.length - this.offset;
        }

        public final void append(byte[] value) throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            if (value.length == 0) {
                return;
            }
            if (getSize() > 1048576 - value.length) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS buffered data exceeds the defensive limit");
            }
            byte[] bArr = new byte[getSize() + value.length];
            kotlin.collections.ArraysKt.copyInto$default(this.bytes, bArr, 0, this.offset, 0, 8, (java.lang.Object) null);
            kotlin.collections.ArraysKt.copyInto$default(value, bArr, getSize(), 0, 0, 12, (java.lang.Object) null);
            this.bytes = bArr;
            this.offset = 0;
        }

        public final java.nio.ByteBuffer fpAsByteRing() {
            java.nio.ByteBuffer byteBufferSlice = java.nio.ByteBuffer.wrap(this.bytes, this.offset, getSize()).slice();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteBufferSlice, "slice(...)");
            return byteBufferSlice;
        }

        public final void discard(int count) {
            if (count < 0 || count > getSize()) {
                throw new java.lang.IllegalArgumentException("Invalid TLS queue discard".toString());
            }
            int i = this.offset + count;
            this.offset = i;
            if (i == this.bytes.length) {
                this.bytes = new byte[0];
                this.offset = 0;
            }
        }

        public final byte[] take(int maxBytes) {
            if (getSize() == 0) {
                return null;
            }
            int iMin = java.lang.Math.min(maxBytes, getSize());
            byte[] bArr = this.bytes;
            int i = this.offset;
            byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArr, i, i + iMin);
            discard(iMin);
            return bArrCopyOfRange;
        }
    }

    /* JADX INFO: compiled from: TlsDuplexChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u000fH\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/transport/TlsDuplexChannel$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ALLOWED_PROTOCOLS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "[Ljava/lang/String;", "RECEIVE_CHUNK_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAXIMUM_TLS_BUFFER_BYTES", "MAXIMUM_CONTROL_STEPS", "MAXIMUM_NO_PROGRESS_STEPS", "MAXIMUM_CLOSE_WRAP_STEPS", "NANOS_PER_MILLISECOND", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "open", "Lcom/shilapi/xcertplay/transport/TlsDuplexChannel;", "underlying", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "pairRecord", "Lcom/shilapi/xcertplay/transport/LockdownPairRecord;", "handshakeTimeoutMillis", "isHandshakeComplete", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "status", "Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;", "isNeedUnwrap", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ com.shilapi.xcertplay.transport.TlsDuplexChannel open$default(com.shilapi.xcertplay.transport.TlsDuplexChannel.Companion companion, com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, com.shilapi.xcertplay.transport.LockdownPairRecord lockdownPairRecord, long j, int i, java.lang.Object obj) throws java.security.GeneralSecurityException, com.shilapi.xcertplay.transport.IphoneUsbException {
            if ((i & 4) != 0) {
                j = 5000;
            }
            return companion.open(blockingDuplexByteStream, lockdownPairRecord, j);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @kotlin.jvm.JvmStatic
        public final com.shilapi.xcertplay.transport.TlsDuplexChannel open(com.shilapi.xcertplay.transport.BlockingDuplexByteStream underlying, com.shilapi.xcertplay.transport.LockdownPairRecord pairRecord, long handshakeTimeoutMillis) throws java.lang.Exception {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(underlying, "underlying");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairRecord, "pairRecord");
            if (handshakeTimeoutMillis <= 0) {
                throw new java.lang.IllegalArgumentException("handshakeTimeoutMillis must be positive".toString());
            }
            try {
                javax.net.ssl.SSLEngine sSLEngineCreate = com.shilapi.xcertplay.transport.LockdownTlsEngineFactory.INSTANCE.create(pairRecord);
                java.lang.String[] supportedProtocols = sSLEngineCreate.getSupportedProtocols();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(supportedProtocols, "getSupportedProtocols(...)");
                java.util.Set set = kotlin.collections.ArraysKt.toSet(supportedProtocols);
                java.lang.String[] strArr = com.shilapi.xcertplay.transport.TlsDuplexChannel.ALLOWED_PROTOCOLS;
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (java.lang.String str : strArr) {
                    if (set.contains(str)) {
                        arrayList.add(str);
                    }
                }
                java.lang.String[] strArr2 = (java.lang.String[]) arrayList.toArray(new java.lang.String[0]);
                if (strArr2.length == 0) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("TLS engine supports neither TLSv1.2 nor TLSv1.3");
                }
                sSLEngineCreate.setEnabledProtocols(strArr2);
                com.shilapi.xcertplay.transport.TlsDuplexChannel tlsDuplexChannel = new com.shilapi.xcertplay.transport.TlsDuplexChannel(underlying, sSLEngineCreate, null);
                tlsDuplexChannel.fpRunHandshake(handshakeTimeoutMillis);
                return tlsDuplexChannel;
            } catch (java.lang.Exception e) {
                try {
                    underlying.close();
                } catch (java.lang.Exception unused) {
                }
                throw e;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean fpVerifyHandshakeComplete(javax.net.ssl.SSLEngineResult.HandshakeStatus handshakeStatus) {
            return handshakeStatus == javax.net.ssl.SSLEngineResult.HandshakeStatus.FINISHED || handshakeStatus == javax.net.ssl.SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean fpVerifyNeedUnwrap(javax.net.ssl.SSLEngineResult.HandshakeStatus handshakeStatus) {
            return handshakeStatus == javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_UNWRAP || kotlin.jvm.internal.Intrinsics.areEqual(handshakeStatus.name(), "NEED_UNWRAP_AGAIN");
        }
    }
}
