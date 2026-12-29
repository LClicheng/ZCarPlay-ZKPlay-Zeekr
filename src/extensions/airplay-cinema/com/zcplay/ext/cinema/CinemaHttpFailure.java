package com.zcplay.ext.cinema;

import android.net.Uri;
import androidx.media3.datasource.HttpDataSource;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaNetworkError.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u0005J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaHttpFailure;", "", "code", "", "host", "", "stage", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getHost", "()Ljava/lang/String;", "getStage", "userMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CinemaHttpFailure {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int code;
    private final String host;
    private final String stage;

    public static /* synthetic */ CinemaHttpFailure copy$default(CinemaHttpFailure cinemaHttpFailure, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cinemaHttpFailure.code;
        }
        if ((i2 & 2) != 0) {
            str = cinemaHttpFailure.host;
        }
        if ((i2 & 4) != 0) {
            str2 = cinemaHttpFailure.stage;
        }
        return cinemaHttpFailure.copy(i, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStage() {
        return this.stage;
    }

    public final CinemaHttpFailure copy(int code, String host, String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        return new CinemaHttpFailure(code, host, stage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CinemaHttpFailure)) {
            return false;
        }
        CinemaHttpFailure cinemaHttpFailure = (CinemaHttpFailure) other;
        return this.code == cinemaHttpFailure.code && Intrinsics.areEqual(this.host, cinemaHttpFailure.host) && Intrinsics.areEqual(this.stage, cinemaHttpFailure.stage);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        String str = this.host;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.stage.hashCode();
    }

    public String toString() {
        return "CinemaHttpFailure(code=" + this.code + ", host=" + this.host + ", stage=" + this.stage + ")";
    }

    public CinemaHttpFailure(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "stage");
        this.code = i;
        this.host = str;
        this.stage = str2;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getStage() {
        return this.stage;
    }

    public final String userMessage() {
        String str;
        int i = this.code;
        if (i == 401) {
            str = "源站要求授权";
        } else if (i == 403) {
            str = "源站拒绝访问";
        } else if (i == 404 || i == 410) {
            str = "地址已失效或源站资源已移除";
        } else if (i == 416) {
            str = "源站不支持当前读取位置";
        } else if (i == 429) {
            str = "请求过于频繁，请稍后重试";
        } else if (500 <= i && i < 600) {
            str = "源站暂时不可用";
        } else {
            str = "源站未返回可播放内容";
        }
        String str2 = this.host;
        String str3 = null;
        if (str2 != null) {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                str3 = " · " + str2;
            }
        }
        if (str3 == null) {
            str3 = "";
        }
        return this.stage + "失败（HTTP " + this.code + "）" + str3 + "\n" + str;
    }

    /* JADX INFO: compiled from: CinemaNetworkError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\r"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaHttpFailure$Companion;", "", "<init>", "()V", "from", "Lcom/zcplay/ext/cinema/CinemaHttpFailure;", "error", "", "loadType", "", "(Ljava/lang/Throwable;Ljava/lang/Integer;)Lcom/zcplay/ext/cinema/CinemaHttpFailure;", "findResponse", "Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ CinemaHttpFailure from$default(Companion companion, Throwable th, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            return companion.from(th, num);
        }

        public final CinemaHttpFailure from(Throwable error, Integer loadType) {
            Intrinsics.checkNotNullParameter(error, "error");
            HttpDataSource.InvalidResponseCodeException invalidResponseCodeExceptionFpLookupResp = fpLookupResp(error);
            if (invalidResponseCodeExceptionFpLookupResp == null) {
                return null;
            }
            Uri uri = invalidResponseCodeExceptionFpLookupResp.dataSpec.uri;
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            return new CinemaHttpFailure(invalidResponseCodeExceptionFpLookupResp.responseCode, uri.getHost(), CinemaNetworkErrorKt.fpTheaterPullStage(loadType, uri.getPath()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Throwable findResponse$lambda$0(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "it");
            return th.getCause();
        }

        public final HttpDataSource.InvalidResponseCodeException fpLookupResp(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "error");
            Sequence sequenceFilter = SequencesKt.filter(SequencesKt.take(SequencesKt.generateSequence(th, new Function1() { // from class: com.zcplay.ext.cinema.CinemaHttpFailure$Companion$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return CinemaHttpFailure.Companion.findResponse$lambda$0((Throwable) obj);
                }
            }), 12), new Function1<Object, Boolean>() { // from class: com.zcplay.ext.cinema.CinemaHttpFailure$Companion$findResponse$$inlined$filterIsInstance$1
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m44invoke(Object obj) {
                    return Boolean.valueOf(obj instanceof HttpDataSource.InvalidResponseCodeException);
                }
            });
            Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            return (HttpDataSource.InvalidResponseCodeException) SequencesKt.firstOrNull(sequenceFilter);
        }
    }
}
