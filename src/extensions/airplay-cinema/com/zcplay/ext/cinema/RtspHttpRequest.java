package com.zcplay.ext.cinema;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AirPlayRtspServer.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/zcplay/ext/cinema/RtspHttpRequest;", "", "method", "", "path", "protocol", "headers", "", "body", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[B)V", "getMethod", "()Ljava/lang/String;", "getPath", "getProtocol", "getHeaders", "()Ljava/util/Map;", "getBody", "()[B", "header", "name", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RtspHttpRequest {
    private final byte[] body;
    private final Map<String, String> headers;
    private final String method;
    private final String path;
    private final String protocol;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RtspHttpRequest copy$default(RtspHttpRequest rtspHttpRequest, String str, String str2, String str3, Map map, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rtspHttpRequest.method;
        }
        if ((i & 2) != 0) {
            str2 = rtspHttpRequest.path;
        }
        if ((i & 4) != 0) {
            str3 = rtspHttpRequest.protocol;
        }
        if ((i & 8) != 0) {
            map = rtspHttpRequest.headers;
        }
        if ((i & 16) != 0) {
            bArr = rtspHttpRequest.body;
        }
        byte[] bArr2 = bArr;
        String str4 = str3;
        return rtspHttpRequest.copy(str, str2, str4, map, bArr2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProtocol() {
        return this.protocol;
    }

    public final Map<String, String> component4() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final byte[] getBody() {
        return this.body;
    }

    public final RtspHttpRequest copy(String method, String path, String protocol, Map<String, String> headers, byte[] body) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(body, "body");
        return new RtspHttpRequest(method, path, protocol, headers, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RtspHttpRequest)) {
            return false;
        }
        RtspHttpRequest rtspHttpRequest = (RtspHttpRequest) other;
        return Intrinsics.areEqual(this.method, rtspHttpRequest.method) && Intrinsics.areEqual(this.path, rtspHttpRequest.path) && Intrinsics.areEqual(this.protocol, rtspHttpRequest.protocol) && Intrinsics.areEqual(this.headers, rtspHttpRequest.headers) && Intrinsics.areEqual(this.body, rtspHttpRequest.body);
    }

    public int hashCode() {
        return (((((((this.method.hashCode() * 31) + this.path.hashCode()) * 31) + this.protocol.hashCode()) * 31) + this.headers.hashCode()) * 31) + Arrays.hashCode(this.body);
    }

    public String toString() {
        return "RtspHttpRequest(method=" + this.method + ", path=" + this.path + ", protocol=" + this.protocol + ", headers=" + this.headers + ", body=" + Arrays.toString(this.body) + ")";
    }

    public RtspHttpRequest(String str, String str2, String str3, Map<String, String> map, byte[] bArr) {
        Intrinsics.checkNotNullParameter(str, "method");
        Intrinsics.checkNotNullParameter(str2, "path");
        Intrinsics.checkNotNullParameter(str3, "protocol");
        Intrinsics.checkNotNullParameter(map, "headers");
        Intrinsics.checkNotNullParameter(bArr, "body");
        this.method = str;
        this.path = str2;
        this.protocol = str3;
        this.headers = map;
        this.body = bArr;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final byte[] getBody() {
        return this.body;
    }

    public final String header(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Map<String, String> map = this.headers;
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String lowerCase = name.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return map.get(lowerCase);
    }
}
