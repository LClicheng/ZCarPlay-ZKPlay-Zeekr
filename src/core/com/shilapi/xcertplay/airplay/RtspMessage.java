package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: RtspMessage.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u001c\u001d\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bJ\u0016\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J'\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0018J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/RtspMessage;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_HEADER_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_BODY_BYTES", "headerEnd", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "statusText", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parseMessages", "Lcom/shilapi/xcertplay/airplay/RtspMessage$Parsed;", "buffer", "buildResponse", "request", "Lcom/shilapi/xcertplay/airplay/RtspMessage$Request;", "response", "Lcom/shilapi/xcertplay/airplay/RtspMessage$Response;", "indexOf", "source", "target", "start", "([B[BI)Ljava/lang/Integer;", "matches", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offset", "Request", "Response", "Parsed", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RtspMessage {
    public static final com.shilapi.xcertplay.airplay.RtspMessage INSTANCE = new com.shilapi.xcertplay.airplay.RtspMessage();
    private static final int MAX_BODY_BYTES = 1048576;
    private static final int MAX_HEADER_BYTES = 16384;
    private static final byte[] headerEnd;
    private static final java.util.Map<java.lang.Integer, java.lang.String> statusText;

    /* JADX INFO: compiled from: RtspMessage.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/airplay/RtspMessage$Request;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "method", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "path", "protocol", "headers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "body", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[B)V", "getMethod", "()Ljava/lang/String;", "getPath", "getProtocol", "getHeaders", "()Ljava/util/Map;", "getBody", "()[B", "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Request {
        private final byte[] body;
        private final java.util.Map<java.lang.String, java.lang.String> headers;
        private final java.lang.String method;
        private final java.lang.String path;
        private final java.lang.String protocol;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.airplay.RtspMessage.Request copy$default(com.shilapi.xcertplay.airplay.RtspMessage.Request request, java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.Map map, byte[] bArr, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = request.method;
            }
            if ((i & 2) != 0) {
                str2 = request.path;
            }
            if ((i & 4) != 0) {
                str3 = request.protocol;
            }
            if ((i & 8) != 0) {
                map = request.headers;
            }
            if ((i & 16) != 0) {
                bArr = request.body;
            }
            byte[] bArr2 = bArr;
            java.lang.String str4 = str3;
            return request.copy(str, str2, str4, map, bArr2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getMethod() {
            return this.method;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getProtocol() {
            return this.protocol;
        }

        public final java.util.Map<java.lang.String, java.lang.String> component4() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final byte[] getBody() {
            return this.body;
        }

        public final com.shilapi.xcertplay.airplay.RtspMessage.Request copy(java.lang.String method, java.lang.String path, java.lang.String protocol, java.util.Map<java.lang.String, java.lang.String> headers, byte[] body) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "path");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocol, "protocol");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(headers, "headers");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
            return new com.shilapi.xcertplay.airplay.RtspMessage.Request(method, path, protocol, headers, body);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.RtspMessage.Request)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.RtspMessage.Request request = (com.shilapi.xcertplay.airplay.RtspMessage.Request) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.method, request.method) && kotlin.jvm.internal.Intrinsics.areEqual(this.path, request.path) && kotlin.jvm.internal.Intrinsics.areEqual(this.protocol, request.protocol) && kotlin.jvm.internal.Intrinsics.areEqual(this.headers, request.headers) && kotlin.jvm.internal.Intrinsics.areEqual(this.body, request.body);
        }

        public int hashCode() {
            return (((((((this.method.hashCode() * 31) + this.path.hashCode()) * 31) + this.protocol.hashCode()) * 31) + this.headers.hashCode()) * 31) + java.util.Arrays.hashCode(this.body);
        }

        public java.lang.String toString() {
            return "Request(method=" + this.method + ", path=" + this.path + ", protocol=" + this.protocol + ", headers=" + this.headers + ", body=" + java.util.Arrays.toString(this.body) + ")";
        }

        public Request(java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.Map<java.lang.String, java.lang.String> map, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "method");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "path");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "protocol");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "headers");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "body");
            this.method = str;
            this.path = str2;
            this.protocol = str3;
            this.headers = map;
            this.body = bArr;
        }

        public final java.lang.String getMethod() {
            return this.method;
        }

        public final java.lang.String getPath() {
            return this.path;
        }

        public final java.lang.String getProtocol() {
            return this.protocol;
        }

        public final java.util.Map<java.lang.String, java.lang.String> getHeaders() {
            return this.headers;
        }

        public final byte[] getBody() {
            return this.body;
        }
    }

    private RtspMessage() {
    }

    /* JADX INFO: compiled from: RtspMessage.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JR\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/shilapi/xcertplay/airplay/RtspMessage$Response;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "protocol", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "status", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "statusText", "headers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "body", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;[B)V", "getProtocol", "()Ljava/lang/String;", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatusText", "getHeaders", "()Ljava/util/Map;", "getBody", "()[B", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;[B)Lcom/shilapi/xcertplay/airplay/RtspMessage$Response;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Response {
        private final byte[] body;
        private final java.util.Map<java.lang.String, java.lang.String> headers;
        private final java.lang.String protocol;
        private final java.lang.Integer status;
        private final java.lang.String statusText;

        public Response() {
            this(null, null, null, null, null, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.airplay.RtspMessage.Response copy$default(com.shilapi.xcertplay.airplay.RtspMessage.Response response, java.lang.String str, java.lang.Integer num, java.lang.String str2, java.util.Map map, byte[] bArr, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = response.protocol;
            }
            if ((i & 2) != 0) {
                num = response.status;
            }
            if ((i & 4) != 0) {
                str2 = response.statusText;
            }
            if ((i & 8) != 0) {
                map = response.headers;
            }
            if ((i & 16) != 0) {
                bArr = response.body;
            }
            byte[] bArr2 = bArr;
            java.lang.String str3 = str2;
            return response.copy(str, num, str3, map, bArr2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getProtocol() {
            return this.protocol;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.Integer getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getStatusText() {
            return this.statusText;
        }

        public final java.util.Map<java.lang.String, java.lang.String> component4() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final byte[] getBody() {
            return this.body;
        }

        public final com.shilapi.xcertplay.airplay.RtspMessage.Response copy(java.lang.String protocol, java.lang.Integer status, java.lang.String statusText, java.util.Map<java.lang.String, java.lang.String> headers, byte[] body) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(headers, "headers");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
            return new com.shilapi.xcertplay.airplay.RtspMessage.Response(protocol, status, statusText, headers, body);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.RtspMessage.Response)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.RtspMessage.Response response = (com.shilapi.xcertplay.airplay.RtspMessage.Response) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.protocol, response.protocol) && kotlin.jvm.internal.Intrinsics.areEqual(this.status, response.status) && kotlin.jvm.internal.Intrinsics.areEqual(this.statusText, response.statusText) && kotlin.jvm.internal.Intrinsics.areEqual(this.headers, response.headers) && kotlin.jvm.internal.Intrinsics.areEqual(this.body, response.body);
        }

        public int hashCode() {
            java.lang.String str = this.protocol;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            java.lang.Integer num = this.status;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            java.lang.String str2 = this.statusText;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.headers.hashCode()) * 31) + java.util.Arrays.hashCode(this.body);
        }

        public java.lang.String toString() {
            return "Response(protocol=" + this.protocol + ", status=" + this.status + ", statusText=" + this.statusText + ", headers=" + this.headers + ", body=" + java.util.Arrays.toString(this.body) + ")";
        }

        public Response(java.lang.String str, java.lang.Integer num, java.lang.String str2, java.util.Map<java.lang.String, java.lang.String> map, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "headers");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "body");
            this.protocol = str;
            this.status = num;
            this.statusText = str2;
            this.headers = map;
            this.body = bArr;
        }

        public final java.lang.String getProtocol() {
            return this.protocol;
        }

        public final java.lang.Integer getStatus() {
            return this.status;
        }

        public final java.lang.String getStatusText() {
            return this.statusText;
        }

        public /* synthetic */ Response(java.lang.String str, java.lang.Integer num, java.lang.String str2, java.util.Map map, byte[] bArr, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? kotlin.collections.MapsKt.emptyMap() : map, (i & 16) != 0 ? new byte[0] : bArr);
        }

        public final java.util.Map<java.lang.String, java.lang.String> getHeaders() {
            return this.headers;
        }

        public final byte[] getBody() {
            return this.body;
        }
    }

    /* JADX INFO: compiled from: RtspMessage.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/airplay/RtspMessage$Parsed;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "messages", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/RtspMessage$Request;", "rest", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/util/List;[B)V", "getMessages", "()Ljava/util/List;", "getRest", "()[B", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Parsed {
        private final java.util.List<com.shilapi.xcertplay.airplay.RtspMessage.Request> messages;
        private final byte[] rest;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.airplay.RtspMessage.Parsed copy$default(com.shilapi.xcertplay.airplay.RtspMessage.Parsed parsed, java.util.List list, byte[] bArr, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                list = parsed.messages;
            }
            if ((i & 2) != 0) {
                bArr = parsed.rest;
            }
            return parsed.copy(list, bArr);
        }

        public final java.util.List<com.shilapi.xcertplay.airplay.RtspMessage.Request> component1() {
            return this.messages;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getRest() {
            return this.rest;
        }

        public final com.shilapi.xcertplay.airplay.RtspMessage.Parsed copy(java.util.List<com.shilapi.xcertplay.airplay.RtspMessage.Request> messages, byte[] rest) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(messages, "messages");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rest, "rest");
            return new com.shilapi.xcertplay.airplay.RtspMessage.Parsed(messages, rest);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.RtspMessage.Parsed)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.RtspMessage.Parsed parsed = (com.shilapi.xcertplay.airplay.RtspMessage.Parsed) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.messages, parsed.messages) && kotlin.jvm.internal.Intrinsics.areEqual(this.rest, parsed.rest);
        }

        public int hashCode() {
            return (this.messages.hashCode() * 31) + java.util.Arrays.hashCode(this.rest);
        }

        public java.lang.String toString() {
            return "Parsed(messages=" + this.messages + ", rest=" + java.util.Arrays.toString(this.rest) + ")";
        }

        public Parsed(java.util.List<com.shilapi.xcertplay.airplay.RtspMessage.Request> list, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "messages");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "rest");
            this.messages = list;
            this.rest = bArr;
        }

        public final byte[] fpFetchRest() {
            return this.rest;
        }

        public final java.util.List<com.shilapi.xcertplay.airplay.RtspMessage.Request> getMessages() {
            return this.messages;
        }
    }

    static {
        byte[] bytes = "\r\n\r\n".getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        headerEnd = bytes;
        statusText = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to(200, "OK"), kotlin.TuplesKt.to(400, "Bad Request"), kotlin.TuplesKt.to(404, "Not Found"), kotlin.TuplesKt.to(java.lang.Integer.valueOf(com.shilapi.xcertplay.settings.ZCarPlayDashboard.HERO_ART_MIN_WIDTH_DP), "Internal Server Error")});
    }

    public final com.shilapi.xcertplay.airplay.RtspMessage.Parsed fpDecodeMessages(byte[] bArr) throws java.net.ProtocolException {
        java.lang.Integer intOrNull;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "buffer");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int iIntValue = 0;
        while (iIntValue < bArr.length) {
            byte[] bArr2 = headerEnd;
            java.lang.Integer numIndexOf = indexOf(bArr, bArr2, iIntValue);
            if (numIndexOf == null || numIndexOf.intValue() - iIntValue > 16384) {
                if (bArr.length - iIntValue <= 16384) {
                    break;
                }
                throw new java.net.ProtocolException("RTSP header over 16384 bytes");
            }
            java.util.List listSplit$default = kotlin.text.StringsKt.split$default(new java.lang.String(bArr, iIntValue, numIndexOf.intValue() - iIntValue, kotlin.text.Charsets.US_ASCII), new java.lang.String[]{"\r\n"}, false, 0, 6, (java.lang.Object) null);
            if (listSplit$default.isEmpty()) {
                iIntValue = numIndexOf.intValue() + bArr2.length;
            } else {
                java.util.List listSplit$default2 = kotlin.text.StringsKt.split$default((java.lang.CharSequence) kotlin.collections.CollectionsKt.first(listSplit$default), new java.lang.String[]{" "}, false, 3, 2, (java.lang.Object) null);
                java.util.HashMap map = new java.util.HashMap();
                for (java.lang.String str : kotlin.collections.CollectionsKt.drop(listSplit$default, 1)) {
                    int iIndexOf$default = kotlin.text.StringsKt.indexOf$default(str, ':', 0, false, 6, (java.lang.Object) null);
                    if (iIndexOf$default != -1) {
                        java.lang.String strSubstring = str.substring(0, iIndexOf$default);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        java.lang.String lowerCase = kotlin.text.StringsKt.trim(strSubstring).toString().toLowerCase(java.util.Locale.ROOT);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        java.lang.String strSubstring2 = str.substring(iIndexOf$default + 1);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        map.put(lowerCase, kotlin.text.StringsKt.trim(strSubstring2).toString());
                    }
                }
                int iIntValue2 = numIndexOf.intValue() + headerEnd.length;
                java.lang.String str2 = (java.lang.String) map.get("content-length");
                int iCoerceAtLeast = (str2 == null || (intOrNull = kotlin.text.StringsKt.toIntOrNull(str2)) == null) ? 0 : kotlin.ranges.RangesKt.coerceAtLeast(intOrNull.intValue(), 0);
                if (iCoerceAtLeast > 1048576) {
                    throw new java.net.ProtocolException("RTSP body of " + iCoerceAtLeast + " bytes over 1048576");
                }
                int i = iCoerceAtLeast + iIntValue2;
                if (i > bArr.length) {
                    break;
                }
                arrayList.add(new com.shilapi.xcertplay.airplay.RtspMessage.Request((java.lang.String) listSplit$default2.get(0), (java.lang.String) (1 < listSplit$default2.size() ? listSplit$default2.get(1) : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO), (java.lang.String) (2 < listSplit$default2.size() ? listSplit$default2.get(2) : "RTSP/1.0"), map, kotlin.collections.ArraysKt.copyOfRange(bArr, iIntValue2, i)));
                iIntValue = i;
            }
        }
        return new com.shilapi.xcertplay.airplay.RtspMessage.Parsed(arrayList, kotlin.collections.ArraysKt.copyOfRange(bArr, iIntValue, bArr.length));
    }

    public final byte[] fpComposeResp(com.shilapi.xcertplay.airplay.RtspMessage.Request request, com.shilapi.xcertplay.airplay.RtspMessage.Response response) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
        java.lang.String protocol = response.getProtocol();
        if (protocol == null) {
            protocol = request.getProtocol();
        }
        java.lang.Integer status = response.getStatus();
        int iIntValue = status != null ? status.intValue() : 200;
        java.lang.String statusText2 = response.getStatusText();
        if (statusText2 == null && (statusText2 = statusText.get(java.lang.Integer.valueOf(iIntValue))) == null) {
            statusText2 = "OK";
        }
        byte[] body = response.getBody();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(response.getHeaders());
        java.lang.String str = request.getHeaders().get("cseq");
        if (str != null) {
            linkedHashMap.put("CSeq", str);
        }
        java.util.LinkedHashMap linkedHashMap2 = linkedHashMap;
        linkedHashMap2.put("Content-Length", java.lang.String.valueOf(body.length));
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(protocol);
        sb.append(' ');
        sb.append(iIntValue);
        sb.append(' ');
        sb.append(statusText2);
        sb.append("\r\n");
        for (java.util.Map.Entry entry : linkedHashMap2.entrySet()) {
            java.lang.String str2 = (java.lang.String) entry.getKey();
            java.lang.String str3 = (java.lang.String) entry.getValue();
            sb.append(str2);
            sb.append(": ");
            sb.append(str3);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        byte[] bytes = sb.toString().getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return kotlin.collections.ArraysKt.plus(bytes, body);
    }

    private final java.lang.Integer indexOf(byte[] source, byte[] target, int start) {
        if (target.length == 0) {
            return java.lang.Integer.valueOf(start);
        }
        byte b = target[0];
        int length = source.length - target.length;
        if (start > length) {
            return null;
        }
        while (true) {
            if (source[start] == b && matches(source, start, target)) {
                return java.lang.Integer.valueOf(start);
            }
            if (start == length) {
                return null;
            }
            start++;
        }
    }

    private final boolean matches(byte[] source, int offset, byte[] target) {
        int length = target.length;
        for (int i = 0; i < length; i++) {
            if (source[offset + i] != target[i]) {
                return false;
            }
        }
        return true;
    }
}
