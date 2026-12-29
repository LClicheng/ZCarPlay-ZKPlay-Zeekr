package com.shilapi.xcertplay.iap2.session;

/* JADX INFO: compiled from: Iap2Session.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00060\u0001j\u0002`\u0002:\u0001&B-\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u0011J1\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\u0019J1\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\u0019J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010 \u001a\u00020\tH\u0016J\u0018\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/iap2/session/Iap2Session;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "channel", "Lcom/shilapi/xcertplay/transport/Iap2CsmChannel;", "traceContext", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onTrace", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/Iap2CsmChannel;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "isClosed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "()Z", "awaitReady", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "send", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "endpoint", "Lcom/shilapi/xcertplay/iap2/catalog/Iap2Endpoint;", "block", "Lcom/shilapi/xcertplay/iap2/body/Iap2BodyBuilder;", "Lkotlin/ExtensionFunctionType;", "sendRaw", "messageId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "recv", "reader", "Lcom/shilapi/xcertplay/iap2/body/Iap2BodyReader;", "close", "emitFrameTrace", "direction", "Lcom/shilapi/xcertplay/iap2/trace/Iap2TraceDirection;", "emitTrace", "message", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2Session implements java.lang.AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.iap2.session.Iap2Session.Companion INSTANCE = new com.shilapi.xcertplay.iap2.session.Iap2Session.Companion(null);
    private static final long DEFAULT_SEND_TIMEOUT_MILLIS = 5000;
    private final com.shilapi.xcertplay.transport.Iap2CsmChannel channel;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onTrace;
    private final java.lang.String traceContext;

    public /* synthetic */ Iap2Session(com.shilapi.xcertplay.transport.Iap2CsmChannel iap2CsmChannel, java.lang.String str, kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(iap2CsmChannel, str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Iap2Session(com.shilapi.xcertplay.transport.Iap2CsmChannel iap2CsmChannel, java.lang.String str, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        this.channel = iap2CsmChannel;
        this.traceContext = str;
        this.onTrace = function1;
    }

    public final boolean isClosed() {
        return this.channel.isClosed();
    }

    public final boolean awaitReady(long timeoutMillis) throws java.lang.Throwable {
        boolean zAwaitReady = this.channel.awaitReady(timeoutMillis);
        fpOpEmitTrace("IAP2 READY [" + this.traceContext + "] ready=" + zAwaitReady);
        return zAwaitReady;
    }

    public static /* synthetic */ void send$default(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame, long j, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = 5000;
        }
        iap2Session.send(iap2Frame, j);
    }

    public final void send(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame, long timeoutMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        try {
            this.channel.send(frame, timeoutMillis);
            fpEmitSliceTrace(com.shilapi.xcertplay.iap2.trace.Iap2TraceDirection.TX, frame);
        } catch (java.lang.Throwable th) {
            fpOpEmitTrace(com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter.INSTANCE.fpShapeFailure(com.shilapi.xcertplay.iap2.trace.Iap2TraceDirection.TX, this.traceContext, java.lang.Integer.valueOf(frame.getMessageId()), th));
            throw th;
        }
    }

    public static /* synthetic */ void send$default(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session, com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2Endpoint, long j, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = 5000;
        }
        iap2Session.send(iap2Endpoint, j, function1);
    }

    public final void send(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint endpoint, long timeoutMillis, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder, kotlin.Unit> block) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOf = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.of(endpoint);
        block.invoke(iap2BodyBuilderOf);
        send(iap2BodyBuilderOf.build(), timeoutMillis);
    }

    public static /* synthetic */ void sendRaw$default(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session, int i, long j, kotlin.jvm.functions.Function1 function1, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            j = 5000;
        }
        iap2Session.fpTransmitPlain(i, j, function1);
    }

    public final void fpTransmitPlain(int i, long j, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "block");
        com.shilapi.xcertplay.iap2.message.Iap2Messages iap2Messages = com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE;
        com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder iap2BodyBuilderOpaque = com.shilapi.xcertplay.iap2.body.Iap2BodyBuilder.INSTANCE.opaque(i);
        function1.invoke(iap2BodyBuilderOpaque);
        send(iap2BodyBuilderOpaque.build(), j);
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame recv(long timeoutMillis) {
        try {
            com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2FrameRecv = this.channel.recv(timeoutMillis);
            if (iap2FrameRecv == null) {
                return null;
            }
            fpEmitSliceTrace(com.shilapi.xcertplay.iap2.trace.Iap2TraceDirection.RX, iap2FrameRecv);
            return iap2FrameRecv;
        } catch (java.lang.Throwable th) {
            fpOpEmitTrace(com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter.INSTANCE.fpShapeFailure(com.shilapi.xcertplay.iap2.trace.Iap2TraceDirection.RX, this.traceContext, null, th));
            throw th;
        }
    }

    public final com.shilapi.xcertplay.iap2.body.Iap2BodyReader reader(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        return com.shilapi.xcertplay.iap2.message.Iap2Messages.INSTANCE.reader(frame);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        try {
            this.channel.close();
        } finally {
            fpOpEmitTrace("IAP2 CLOSE [" + this.traceContext + "]");
        }
    }

    private final void fpEmitSliceTrace(com.shilapi.xcertplay.iap2.trace.Iap2TraceDirection iap2TraceDirection, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        try {
            fpOpEmitTrace(com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter.INSTANCE.format(iap2TraceDirection, this.traceContext, iap2Frame));
        } catch (java.lang.Exception e) {
            fpOpEmitTrace(com.shilapi.xcertplay.iap2.trace.Iap2FrameFormatter.INSTANCE.fpShapeFailure(iap2TraceDirection, this.traceContext, java.lang.Integer.valueOf(iap2Frame.getMessageId()), e));
        }
    }

    private final void fpOpEmitTrace(java.lang.String str) {
        try {
            this.onTrace.invoke(str);
        } catch (java.lang.Exception unused) {
        }
    }

    /* JADX INFO: compiled from: Iap2Session.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\rJD\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\rJD\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\rJ.\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/iap2/session/Iap2Session$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEFAULT_SEND_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "open", "Lcom/shilapi/xcertplay/iap2/session/Iap2Session;", "underlying", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "traceContext", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onTrace", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onArtwork", "Lcom/shilapi/xcertplay/transport/Iap2ArtworkTransfer;", "openWireless", "openTunnel", "wrap", "channel", "Lcom/shilapi/xcertplay/transport/Iap2CsmChannel;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.iap2.session.Iap2Session open$default(com.shilapi.xcertplay.iap2.session.Iap2Session.Companion companion, com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, java.lang.String str, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, int i, java.lang.Object obj) {
            if ((i & 2) != 0) {
                str = "wired";
            }
            if ((i & 4) != 0) {
                function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.session.Iap2Session$Companion$$ExternalSyntheticLambda2
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.iap2.session.Iap2Session.Companion.open$lambda$0((java.lang.String) obj2);
                    }
                };
            }
            if ((i & 8) != 0) {
                function2 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.session.Iap2Session$Companion$$ExternalSyntheticLambda3
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.iap2.session.Iap2Session.Companion.open$lambda$1((com.shilapi.xcertplay.transport.Iap2ArtworkTransfer) obj2);
                    }
                };
            }
            return companion.open(blockingDuplexByteStream, str, function1, function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit open$lambda$0(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit open$lambda$1(com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransfer) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2ArtworkTransfer, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.Unit.INSTANCE;
        }

        public final com.shilapi.xcertplay.iap2.session.Iap2Session open(com.shilapi.xcertplay.transport.BlockingDuplexByteStream underlying, java.lang.String traceContext, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onTrace, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.Iap2ArtworkTransfer, kotlin.Unit> onArtwork) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(underlying, "underlying");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(traceContext, "traceContext");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onTrace, "onTrace");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onArtwork, "onArtwork");
            return new com.shilapi.xcertplay.iap2.session.Iap2Session(com.shilapi.xcertplay.transport.Iap2CsmChannel.INSTANCE.open(underlying, onArtwork), traceContext, onTrace, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.iap2.session.Iap2Session openWireless$default(com.shilapi.xcertplay.iap2.session.Iap2Session.Companion companion, com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, java.lang.String str, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, int i, java.lang.Object obj) {
            if ((i & 2) != 0) {
                str = "wireless";
            }
            if ((i & 4) != 0) {
                function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.session.Iap2Session$Companion$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.iap2.session.Iap2Session.Companion.openWireless$lambda$2((java.lang.String) obj2);
                    }
                };
            }
            if ((i & 8) != 0) {
                function2 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.session.Iap2Session$Companion$$ExternalSyntheticLambda1
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.iap2.session.Iap2Session.Companion.openWireless$lambda$3((com.shilapi.xcertplay.transport.Iap2ArtworkTransfer) obj2);
                    }
                };
            }
            return companion.fpEnterRadio(blockingDuplexByteStream, str, function1, function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit openWireless$lambda$2(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit openWireless$lambda$3(com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransfer) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2ArtworkTransfer, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.Unit.INSTANCE;
        }

        public final com.shilapi.xcertplay.iap2.session.Iap2Session fpEnterRadio(com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, java.lang.String str, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.Iap2ArtworkTransfer, kotlin.Unit> function2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(blockingDuplexByteStream, "underlying");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "traceContext");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onTrace");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onArtwork");
            return new com.shilapi.xcertplay.iap2.session.Iap2Session(com.shilapi.xcertplay.transport.Iap2CsmChannel.INSTANCE.fpEnterRadio(blockingDuplexByteStream, function2), str, function1, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.iap2.session.Iap2Session openTunnel$default(com.shilapi.xcertplay.iap2.session.Iap2Session.Companion companion, com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, java.lang.String str, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, int i, java.lang.Object obj) {
            if ((i & 2) != 0) {
                str = "wireless-tunnel";
            }
            if ((i & 4) != 0) {
                function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.session.Iap2Session$Companion$$ExternalSyntheticLambda4
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.iap2.session.Iap2Session.Companion.openTunnel$lambda$4((java.lang.String) obj2);
                    }
                };
            }
            if ((i & 8) != 0) {
                function2 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.session.Iap2Session$Companion$$ExternalSyntheticLambda5
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.iap2.session.Iap2Session.Companion.openTunnel$lambda$5((com.shilapi.xcertplay.transport.Iap2ArtworkTransfer) obj2);
                    }
                };
            }
            return companion.fpEnterTunnel(blockingDuplexByteStream, str, function1, function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit openTunnel$lambda$4(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit openTunnel$lambda$5(com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransfer) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2ArtworkTransfer, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.Unit.INSTANCE;
        }

        public final com.shilapi.xcertplay.iap2.session.Iap2Session fpEnterTunnel(com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, java.lang.String str, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.Iap2ArtworkTransfer, kotlin.Unit> function2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(blockingDuplexByteStream, "underlying");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "traceContext");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onTrace");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onArtwork");
            return new com.shilapi.xcertplay.iap2.session.Iap2Session(com.shilapi.xcertplay.transport.Iap2CsmChannel.INSTANCE.fpEnterTunnel(blockingDuplexByteStream, function2), str, function1, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.iap2.session.Iap2Session wrap$default(com.shilapi.xcertplay.iap2.session.Iap2Session.Companion companion, com.shilapi.xcertplay.transport.Iap2CsmChannel iap2CsmChannel, java.lang.String str, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
            if ((i & 2) != 0) {
                str = "iap2";
            }
            if ((i & 4) != 0) {
                function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.iap2.session.Iap2Session$Companion$$ExternalSyntheticLambda6
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.iap2.session.Iap2Session.Companion.wrap$lambda$6((java.lang.String) obj2);
                    }
                };
            }
            return companion.wrap(iap2CsmChannel, str, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit wrap$lambda$6(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.Unit.INSTANCE;
        }

        public final com.shilapi.xcertplay.iap2.session.Iap2Session wrap(com.shilapi.xcertplay.transport.Iap2CsmChannel channel, java.lang.String traceContext, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onTrace) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channel, "channel");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(traceContext, "traceContext");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onTrace, "onTrace");
            return new com.shilapi.xcertplay.iap2.session.Iap2Session(channel, traceContext, onTrace, null);
        }
    }
}
