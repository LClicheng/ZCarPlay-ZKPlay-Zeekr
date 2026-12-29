package com.zcplay.ext.cinema;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AirPlayRtspServer.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0080\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001b\u001a\u00020\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J%\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003Ja\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0005HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R-\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/zcplay/ext/cinema/RtspHttpResponse;", "", "protocol", "", "statusCode", "", "statusText", "headers", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "body", "", "closeConnection", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/LinkedHashMap;[BZ)V", "getProtocol", "()Ljava/lang/String;", "getStatusCode", "()I", "getStatusText", "getHeaders", "()Ljava/util/LinkedHashMap;", "getBody", "()[B", "getCloseConnection", "()Z", "toWireBytes", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RtspHttpResponse {
    private final byte[] body;
    private final boolean closeConnection;
    private final LinkedHashMap<String, String> headers;
    private final String protocol;
    private final int statusCode;
    private final String statusText;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RtspHttpResponse copy$default(RtspHttpResponse rtspHttpResponse, String str, int i, String str2, LinkedHashMap linkedHashMap, byte[] bArr, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rtspHttpResponse.protocol;
        }
        if ((i2 & 2) != 0) {
            i = rtspHttpResponse.statusCode;
        }
        if ((i2 & 4) != 0) {
            str2 = rtspHttpResponse.statusText;
        }
        if ((i2 & 8) != 0) {
            linkedHashMap = rtspHttpResponse.headers;
        }
        if ((i2 & 16) != 0) {
            bArr = rtspHttpResponse.body;
        }
        if ((i2 & 32) != 0) {
            z = rtspHttpResponse.closeConnection;
        }
        byte[] bArr2 = bArr;
        boolean z2 = z;
        return rtspHttpResponse.copy(str, i, str2, linkedHashMap, bArr2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatusText() {
        return this.statusText;
    }

    public final LinkedHashMap<String, String> component4() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final byte[] getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getCloseConnection() {
        return this.closeConnection;
    }

    public final RtspHttpResponse copy(String protocol, int statusCode, String statusText, LinkedHashMap<String, String> headers, byte[] body, boolean closeConnection) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(statusText, "statusText");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(body, "body");
        return new RtspHttpResponse(protocol, statusCode, statusText, headers, body, closeConnection);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RtspHttpResponse)) {
            return false;
        }
        RtspHttpResponse rtspHttpResponse = (RtspHttpResponse) other;
        return Intrinsics.areEqual(this.protocol, rtspHttpResponse.protocol) && this.statusCode == rtspHttpResponse.statusCode && Intrinsics.areEqual(this.statusText, rtspHttpResponse.statusText) && Intrinsics.areEqual(this.headers, rtspHttpResponse.headers) && Intrinsics.areEqual(this.body, rtspHttpResponse.body) && this.closeConnection == rtspHttpResponse.closeConnection;
    }

    public int hashCode() {
        return (((((((((this.protocol.hashCode() * 31) + Integer.hashCode(this.statusCode)) * 31) + this.statusText.hashCode()) * 31) + this.headers.hashCode()) * 31) + Arrays.hashCode(this.body)) * 31) + Boolean.hashCode(this.closeConnection);
    }

    public String toString() {
        return "RtspHttpResponse(protocol=" + this.protocol + ", statusCode=" + this.statusCode + ", statusText=" + this.statusText + ", headers=" + this.headers + ", body=" + Arrays.toString(this.body) + ", closeConnection=" + this.closeConnection + ")";
    }

    public RtspHttpResponse(String str, int i, String str2, LinkedHashMap<String, String> linkedHashMap, byte[] bArr, boolean z) {
        Intrinsics.checkNotNullParameter(str, "protocol");
        Intrinsics.checkNotNullParameter(str2, "statusText");
        Intrinsics.checkNotNullParameter(linkedHashMap, "headers");
        Intrinsics.checkNotNullParameter(bArr, "body");
        this.protocol = str;
        this.statusCode = i;
        this.statusText = str2;
        this.headers = linkedHashMap;
        this.body = bArr;
        this.closeConnection = z;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusText() {
        return this.statusText;
    }

    public /* synthetic */ RtspHttpResponse(String str, int i, String str2, LinkedHashMap linkedHashMap, byte[] bArr, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, (i2 & 8) != 0 ? new LinkedHashMap() : linkedHashMap, (i2 & 16) != 0 ? new byte[0] : bArr, (i2 & 32) != 0 ? false : z);
    }

    public final LinkedHashMap<String, String> getHeaders() {
        return this.headers;
    }

    public final byte[] getBody() {
        return this.body;
    }

    public final boolean fpFetchShutConn() {
        return this.closeConnection;
    }

    public final byte[] fpOpToWireBytes() {
        boolean z;
        boolean z2;
        StringBuilder sb = new StringBuilder(256);
        sb.append(this.protocol);
        sb.append(' ');
        sb.append(this.statusCode);
        sb.append(' ');
        sb.append(this.statusText);
        sb.append("\r\n");
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb.append(key);
            sb.append(": ");
            sb.append(value);
            sb.append("\r\n");
        }
        Set<String> setKeySet = this.headers.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Set<String> set = setKeySet;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (StringsKt.equals((String) it.next(), "Content-Length", true)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        Set<String> setKeySet2 = this.headers.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        Set<String> set2 = setKeySet2;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator<T> it2 = set2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
                if (StringsKt.equals((String) it2.next(), "Content-Type", true)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        if (!z) {
            if (!(this.body.length == 0) || z2) {
                sb.append("Content-Length: ");
                sb.append(this.body.length);
                sb.append("\r\n");
            }
        }
        sb.append("\r\n");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Charset charset = StandardCharsets.US_ASCII;
        Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
        byte[] bytes = string.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArr = this.body;
        if (bArr.length == 0) {
            return bytes;
        }
        byte[] bArr2 = new byte[bytes.length + bArr.length];
        System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
        byte[] bArr3 = this.body;
        System.arraycopy(bArr3, 0, bArr2, bytes.length, bArr3.length);
        return bArr2;
    }
}
