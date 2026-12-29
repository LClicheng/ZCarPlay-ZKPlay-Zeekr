package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownPlistChannel.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 22\u00020\u0001:\u00012B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0007J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0017\u001a\u00020\u0003J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001cH\u0002J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0005H\u0002J\u0010\u0010&\u001a\u00020'2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J \u0010(\u001a\u00020\u0011*\u00060)j\u0002`*2\u0006\u0010+\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0005H\u0002J\u001c\u0010,\u001a\u00060)j\u0002`**\u00060)j\u0002`*2\u0006\u0010+\u001a\u00020'H\u0002J\u0018\u0010-\u001a\u00020'2\u0006\u0010#\u001a\u00020$2\u0006\u0010.\u001a\u00020'H\u0002J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$2\u0006\u0010.\u001a\u00020'H\u0002J\b\u00100\u001a\u00020\u0011H\u0002J\u0010\u00101\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPlistChannel;", "Ljava/io/Closeable;", "connection", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "maximumMessageBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "defaultTimeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;IJ)V", "stateLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ioLock", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "detached", "send", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "message", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Dictionary;", "receive", "timeoutMillis", "request", "detach", "close", "sendLocked", "receiveLocked", "readFully", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "byteCount", "deadlineNanos", "parse", "xml", "parseValue", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue;", "parser", "Lorg/xmlpull/v1/XmlPullParser;", "depth", "encode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "appendValue", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "value", "appendEscaped", "simpleText", "name", "requireEmpty", "checkOpen", "validateTimeout", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LockdownPlistChannel implements java.io.Closeable {

    @java.lang.Deprecated
    public static final int ABSOLUTE_MAXIMUM_MESSAGE_BYTES = 4194304;
    private static final com.shilapi.xcertplay.transport.LockdownPlistChannel.Companion Companion = new com.shilapi.xcertplay.transport.LockdownPlistChannel.Companion(null);

    @java.lang.Deprecated
    public static final int DEFAULT_MAXIMUM_MESSAGE_BYTES = 1048576;

    @java.lang.Deprecated
    public static final long DEFAULT_TIMEOUT_MILLIS = 5000;

    @java.lang.Deprecated
    public static final int LENGTH_BYTES = 4;

    @java.lang.Deprecated
    public static final int MAXIMUM_DICTIONARY_ENTRIES = 1024;

    @java.lang.Deprecated
    public static final int MAXIMUM_NESTING = 64;

    @java.lang.Deprecated
    public static final long MAXIMUM_TIMEOUT_MILLIS = 300000;

    @java.lang.Deprecated
    public static final long NANOS_PER_MILLISECOND = 1000000;
    private boolean closed;
    private final com.shilapi.xcertplay.transport.BlockingDuplexByteStream connection;
    private final long defaultTimeoutMillis;
    private boolean detached;
    private final java.lang.Object ioLock;
    private final int maximumMessageBytes;
    private final java.lang.Object stateLock;

    public LockdownPlistChannel(com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, int i, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(blockingDuplexByteStream, "connection");
        this.connection = blockingDuplexByteStream;
        this.maximumMessageBytes = i;
        this.defaultTimeoutMillis = j;
        this.stateLock = new java.lang.Object();
        this.ioLock = new java.lang.Object();
        if (1 > i || i >= 4194305) {
            throw new java.lang.IllegalArgumentException("maximumMessageBytes must be between 1 and 4194304".toString());
        }
        if (1 > j || j >= 300001) {
            throw new java.lang.IllegalArgumentException("defaultTimeoutMillis must be between 1 and 300000".toString());
        }
    }

    public /* synthetic */ LockdownPlistChannel(com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream, int i, long j, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(blockingDuplexByteStream, (i2 & 2) != 0 ? 1048576 : i, (i2 & 4) != 0 ? 5000L : j);
    }

    public final void send(com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        synchronized (this.ioLock) {
            checkOpen();
            fpTransmitLocked(message);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary receive$default(com.shilapi.xcertplay.transport.LockdownPlistChannel lockdownPlistChannel, long j, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            j = lockdownPlistChannel.defaultTimeoutMillis;
        }
        return lockdownPlistChannel.receive(j);
    }

    public final com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary receive(long timeoutMillis) {
        com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionaryFpOpReceiveLocked;
        synchronized (this.ioLock) {
            checkOpen();
            dictionaryFpOpReceiveLocked = fpOpReceiveLocked(timeoutMillis);
        }
        return dictionaryFpOpReceiveLocked;
    }

    public static /* synthetic */ com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary request$default(com.shilapi.xcertplay.transport.LockdownPlistChannel lockdownPlistChannel, com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionary, long j, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = lockdownPlistChannel.defaultTimeoutMillis;
        }
        return lockdownPlistChannel.request(dictionary, j);
    }

    public final com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary request(com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary message, long timeoutMillis) {
        com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionaryFpOpReceiveLocked;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        synchronized (this.ioLock) {
            fpInspectDeadline(timeoutMillis);
            checkOpen();
            fpTransmitLocked(message);
            dictionaryFpOpReceiveLocked = fpOpReceiveLocked(timeoutMillis);
        }
        return dictionaryFpOpReceiveLocked;
    }

    public final com.shilapi.xcertplay.transport.BlockingDuplexByteStream detach() {
        com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream;
        synchronized (this.ioLock) {
            synchronized (this.stateLock) {
                if (this.closed) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("Lockdown plist channel is ".concat(this.detached ? "already detached" : "closed"), null, 2, null);
                }
                this.detached = true;
                this.closed = true;
                blockingDuplexByteStream = this.connection;
            }
        }
        return blockingDuplexByteStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        boolean z;
        synchronized (this.stateLock) {
            if (this.closed) {
                z = false;
            } else {
                z = true;
                this.closed = true;
            }
        }
        if (!z || this.detached) {
            return;
        }
        this.connection.close();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpTransmitLocked(com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionary) throws kotlin.NoWhenBranchMatchedException, com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        java.lang.String strEncode = encode(dictionary);
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = strEncode.getBytes(charset);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length == 0 || bytes.length > this.maximumMessageBytes) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist message length " + bytes.length + " is outside 1.." + this.maximumMessageBytes);
        }
        byte[] bArr = new byte[bytes.length + 4];
        Companion.fpPlaceU32(bArr, 0, bytes.length);
        kotlin.collections.ArraysKt.copyInto$default(bytes, bArr, 4, 0, 0, 12, (java.lang.Object) null);
        this.connection.send(bArr);
    }

    private final com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary fpOpReceiveLocked(long j) throws com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut, com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        fpInspectDeadline(j);
        long jNanoTime = java.lang.System.nanoTime() + (j * 1000000);
        long u32 = Companion.readU32(readFully(4, jNanoTime), 0);
        if (1 > u32 || u32 > this.maximumMessageBytes) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Invalid Lockdown plist message length " + u32 + " (maximum " + this.maximumMessageBytes + ")");
        }
        return parse(readFully((int) u32, jNanoTime));
    }

    private final byte[] readFully(int byteCount, long deadlineNanos) throws com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut, com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        byte[] bArr = new byte[byteCount];
        int length = 0;
        while (length < byteCount) {
            long jNanoTime = deadlineNanos - java.lang.System.nanoTime();
            if (jNanoTime <= 0) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("Timed out while reading Lockdown plist frame", null, 2, null);
            }
            byte[] bArrRecv = this.connection.recv(byteCount - length, java.lang.Math.max(1L, (jNanoTime + 999999) / 1000000));
            if (bArrRecv == null) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("Timed out while reading Lockdown plist frame", null, 2, null);
            }
            if (bArrRecv.length == 0) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("USBMUX TCP stream ended inside a Lockdown plist frame");
            }
            kotlin.collections.ArraysKt.copyInto$default(bArrRecv, bArr, length, 0, 0, 12, (java.lang.Object) null);
            length += bArrRecv.length;
        }
        return bArr;
    }

    private final com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary parse(byte[] xml) throws com.shilapi.xcertplay.transport.IphoneUsbException {
        java.lang.String text;
        try {
            org.xmlpull.v1.XmlPullParser xmlPullParserNewPullParser = android.util.Xml.newPullParser();
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            xmlPullParserNewPullParser.setInput(new java.io.StringReader(new java.lang.String(xml, charset)));
            if (xmlPullParserNewPullParser.nextTag() != 2 || !kotlin.jvm.internal.Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), "plist")) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist root must be <plist>");
            }
            if (xmlPullParserNewPullParser.nextTag() != 2) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist must contain exactly one root value");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(xmlPullParserNewPullParser);
            com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValueFpDecodeVal = fpDecodeVal(xmlPullParserNewPullParser, 0);
            if (xmlPullParserNewPullParser.nextTag() != 3 || !kotlin.jvm.internal.Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), "plist")) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist must contain exactly one root value");
            }
            do {
                int iNextToken = xmlPullParserNewPullParser.nextToken();
                if (iNextToken == 1) {
                    com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionary = lockdownPlistValueFpDecodeVal instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary ? (com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary) lockdownPlistValueFpDecodeVal : null;
                    if (dictionary != null) {
                        return dictionary;
                    }
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist root value must be <dict>");
                }
                if (iNextToken == 4 || iNextToken == 7) {
                    text = xmlPullParserNewPullParser.getText();
                    if (text == null) {
                        text = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                    }
                } else {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Unexpected content after Lockdown plist");
                }
            } while (kotlin.text.StringsKt.isBlank(text));
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Unexpected content after Lockdown plist");
        } catch (com.shilapi.xcertplay.transport.IphoneUsbException e) {
            throw e;
        } catch (java.lang.Exception e2) {
            java.lang.String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Invalid Lockdown plist XML: " + message);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final com.shilapi.xcertplay.transport.LockdownPlistValue fpDecodeVal(org.xmlpull.v1.XmlPullParser xmlPullParser, int i) throws java.io.IOException {
        if (i > 64) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist nesting exceeds 64");
        }
        java.lang.String name = xmlPullParser.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -891985903:
                    if (name.equals("string")) {
                        return new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(fpSimpleCopy(xmlPullParser, "string"));
                    }
                    break;
                case 3076010:
                    if (name.equals("data")) {
                        java.lang.String strFpSimpleCopy = fpSimpleCopy(xmlPullParser, "data");
                        java.lang.StringBuilder sb = new java.lang.StringBuilder();
                        for (int i2 = 0; i2 < strFpSimpleCopy.length(); i2++) {
                            char cCharAt = strFpSimpleCopy.charAt(i2);
                            if (!kotlin.text.CharsKt.isWhitespace(cCharAt)) {
                                sb.append(cCharAt);
                            }
                        }
                        try {
                            return new com.shilapi.xcertplay.transport.LockdownPlistValue.Data(com.shilapi.xcertplay.compat.Base64Compat.INSTANCE.decode(sb.toString()));
                        } catch (java.lang.IllegalArgumentException unused) {
                            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Invalid base64 Lockdown plist data");
                        }
                    }
                    break;
                case 3083190:
                    if (name.equals("dict")) {
                        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                        while (xmlPullParser.nextTag() == 2) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(xmlPullParser.getName(), "key") || linkedHashMap.size() == 1024) {
                                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Invalid Lockdown plist dictionary");
                            }
                            java.lang.String strFpSimpleCopy2 = fpSimpleCopy(xmlPullParser, "key");
                            if (linkedHashMap.containsKey(strFpSimpleCopy2)) {
                                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Duplicate Lockdown plist key '" + strFpSimpleCopy2 + "'");
                            }
                            if (xmlPullParser.nextTag() != 2) {
                                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist dictionary value is missing");
                            }
                            linkedHashMap.put(strFpSimpleCopy2, fpDecodeVal(xmlPullParser, i + 1));
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(xmlPullParser.getName(), "dict")) {
                            return new com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary(linkedHashMap);
                        }
                        throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Invalid Lockdown plist dictionary");
                    }
                    break;
                case 3569038:
                    if (name.equals("true")) {
                        fpOpRequireEmpty(xmlPullParser, "true");
                        return new com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean(true);
                    }
                    break;
                case 97196323:
                    if (name.equals("false")) {
                        fpOpRequireEmpty(xmlPullParser, "false");
                        return new com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean(false);
                    }
                    break;
                case 1958052158:
                    if (name.equals("integer")) {
                        java.lang.Long longOrNull = kotlin.text.StringsKt.toLongOrNull(kotlin.text.StringsKt.trim(fpSimpleCopy(xmlPullParser, "integer")).toString());
                        if (longOrNull != null) {
                            return new com.shilapi.xcertplay.transport.LockdownPlistValue.Integer(longOrNull.longValue());
                        }
                        throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Invalid Lockdown plist integer");
                    }
                    break;
            }
        }
        throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Unsupported Lockdown plist value <" + xmlPullParser.getName() + ">");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final java.lang.String encode(com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary message) throws kotlin.NoWhenBranchMatchedException, com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?><!DOCTYPE plist PUBLIC \"-//Apple//DTD PLIST 1.0//EN\" \"http://www.apple.com/DTDs/PropertyList-1.0.dtd\"><plist version=\"1.0\">");
        appendValue(sb, message, 0);
        sb.append("</plist>");
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void appendValue(java.lang.StringBuilder sb, com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValue, int i) throws kotlin.NoWhenBranchMatchedException, com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        if (i > 64) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist nesting exceeds 64");
        }
        if (lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary) {
            com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionary = (com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary) lockdownPlistValue;
            if (dictionary.getEntries().size() > 1024) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist dictionary exceeds 1024 entries");
            }
            sb.append("<dict>");
            for (java.util.Map.Entry<java.lang.String, com.shilapi.xcertplay.transport.LockdownPlistValue> entry : dictionary.getEntries().entrySet()) {
                java.lang.String key = entry.getKey();
                com.shilapi.xcertplay.transport.LockdownPlistValue value = entry.getValue();
                sb.append("<key>");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                fpOpAppendEscaped(sb, key).append("</key>");
                appendValue(sb, value, i + 1);
            }
            sb.append("</dict>");
            return;
        }
        if (lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Text) {
            sb.append("<string>");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            fpOpAppendEscaped(sb, ((com.shilapi.xcertplay.transport.LockdownPlistValue.Text) lockdownPlistValue).getValue()).append("</string>");
        } else if (lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Integer) {
            sb.append("<integer>");
            sb.append(((com.shilapi.xcertplay.transport.LockdownPlistValue.Integer) lockdownPlistValue).getValue());
            sb.append("</integer>");
        } else if (lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean) {
            sb.append(((com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean) lockdownPlistValue).getValue() ? "<true/>" : "<false/>");
        } else {
            if (!(lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Data)) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            sb.append("<data>");
            sb.append(com.shilapi.xcertplay.compat.Base64Compat.INSTANCE.encode(((com.shilapi.xcertplay.transport.LockdownPlistValue.Data) lockdownPlistValue).getBytes()));
            sb.append("</data>");
        }
    }

    private final java.lang.StringBuilder fpOpAppendEscaped(java.lang.StringBuilder sb, java.lang.String str) {
        java.lang.String strValueOf;
        java.lang.String str2 = str;
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (cCharAt == '\"') {
                strValueOf = "&quot;";
            } else if (cCharAt == '<') {
                strValueOf = "&lt;";
            } else if (cCharAt == '>') {
                strValueOf = "&gt;";
            } else if (cCharAt == '&') {
                strValueOf = "&amp;";
            } else if (cCharAt == '\'') {
                strValueOf = "&apos;";
            } else {
                strValueOf = java.lang.String.valueOf(cCharAt);
            }
            sb.append(strValueOf);
        }
        return sb;
    }

    private final java.lang.String fpSimpleCopy(org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str) throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            switch (xmlPullParser.nextToken()) {
                case 1:
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist ended inside <" + str + ">");
                case 2:
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist <" + str + "> must not contain elements");
                case 3:
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(xmlPullParser.getName(), str)) {
                        throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Invalid Lockdown plist <" + str + ">");
                    }
                    java.lang.String string = sb.toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                case 4:
                case 5:
                    java.lang.String text = xmlPullParser.getText();
                    if (text == null) {
                        text = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                    }
                    sb.append(text);
                    break;
                case 6:
                    java.lang.String text2 = xmlPullParser.getText();
                    if (text2 != null) {
                        sb.append(text2);
                    } else {
                        throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Unknown entity in Lockdown plist <" + str + ">");
                    }
                    break;
            }
        }
    }

    private final void fpOpRequireEmpty(org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str) throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        if (xmlPullParser.nextTag() == 3 && kotlin.jvm.internal.Intrinsics.areEqual(xmlPullParser.getName(), str)) {
            return;
        }
        throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Lockdown plist <" + str + "> must be empty");
    }

    private final void checkOpen() {
        synchronized (this.stateLock) {
            if (this.closed) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("Lockdown plist channel is closed", null, 2, null);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpInspectDeadline(long j) {
        if (1 > j || j >= 300001) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be between 1 and 300000".toString());
        }
    }

    /* JADX INFO: compiled from: LockdownPlistChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\tJ\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPlistChannel$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LENGTH_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEFAULT_MAXIMUM_MESSAGE_BYTES", "ABSOLUTE_MAXIMUM_MESSAGE_BYTES", "DEFAULT_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAXIMUM_TIMEOUT_MILLIS", "MAXIMUM_NESTING", "MAXIMUM_DICTIONARY_ENTRIES", "NANOS_PER_MILLISECOND", "putU32", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offset", "value", "readU32", "source", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void fpPlaceU32(byte[] bArr, int i, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "target");
            bArr[i] = (byte) (j >>> 24);
            bArr[i + 1] = (byte) (j >>> 16);
            bArr[i + 2] = (byte) (j >>> 8);
            bArr[i + 3] = (byte) j;
        }

        public final long readU32(byte[] source, int offset) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return (((long) source[offset + 3]) & 255) | ((((long) source[offset]) & 255) << 24) | ((((long) source[offset + 1]) & 255) << 16) | ((((long) source[offset + 2]) & 255) << 8);
        }
    }
}
