package com.shilapi.xcertplay;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ZeekrMediaCenterProtocol.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\\B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0002\u0010\u0017JS\u0010\u0018\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00052\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002H\u00190\u001f¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001bJ\u0016\u0010'\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001bJ\u0016\u0010(\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001bJ \u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u001b2\b\u0010+\u001a\u0004\u0018\u00010\u001b2\u0006\u0010,\u001a\u00020\u0007J\u001e\u0010-\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u001bJ\u001e\u0010.\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u001bJ\u0016\u0010/\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u00072\u0006\u00100\u001a\u000201J\u0010\u00102\u001a\u0002032\u0006\u0010,\u001a\u00020\u0007H\u0002J(\u00104\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u0002032\u0006\u0010&\u001a\u00020\u001bH\u0002J/\u00107\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u0002032\u0006\u0010&\u001a\u00020\u001bH\u0002¢\u0006\u0002\u00108J\u001e\u00109\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020<J&\u0010=\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u00072\u0006\u0010;\u001a\u00020<J\u0015\u0010?\u001a\u0002032\u0006\u0010@\u001a\u00020\u0007H\u0000¢\u0006\u0002\bAJ\u0015\u0010B\u001a\u0002032\u0006\u0010;\u001a\u00020<H\u0000¢\u0006\u0002\bCJ(\u0010D\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u0002032\u0006\u0010&\u001a\u00020\u001bH\u0002J\u001e\u0010E\u001a\u00020!2\u0006\u0010F\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020HJ\u0016\u0010I\u001a\u00020!2\u0006\u0010F\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001bJ\u001e\u0010J\u001a\u00020\u001b2\u0006\u0010K\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001bJ\u001e\u0010M\u001a\u00020!2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020PJ\u0018\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010K\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001bJ\u008a\u0001\u0010R\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020T2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010G\u001a\u00020H2\b\b\u0002\u0010U\u001a\u00020\u00052\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010W\u001a\b\u0012\u0004\u0012\u00020<0X2\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u00020<0X2\b\b\u0002\u0010>\u001a\u00020\u00072\u001a\b\u0002\u0010Y\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0Z2\u000e\b\u0002\u0010[\u001a\b\u0012\u0004\u0012\u00020T0XR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrMediaCenterProtocol;", "", "<init>", "()V", "SOURCE_CARPLAY", "", "SERVICE", "", "SUPPORT", "CLIENT", "INFO", "API_CALLBACK", "PART_CALLBACK", "PART_INFO_CALLBACK", "PART", "WIDGET", "WIDGET_CALLBACK", "REGISTER_CALLBACK", "TOKEN_CALLBACK", "DIM_CONTROL_ACTION", "DIM_CONTROL_TYPE", "wheelCommand", ZeekrMediaCenterProtocol.DIM_CONTROL_TYPE, "(I)Ljava/lang/Integer;", "call", "T", "binder", "Landroid/os/IBinder;", "descriptor", "code", "write", "Lkotlin/Function1;", "Landroid/os/Parcel;", "", "read", "(Landroid/os/IBinder;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "acquireApi", "support", "callback", "acquireMediaPart", "acquireWidget", "publication", "widget", "expected", "packageName", "registerMusic", "registerMediaPartClient", "mediaPartClient", "executor", "Ljava/util/concurrent/Executor;", "packageBytes", "", "requestSupport", "method", "bytes", "supportStatus", "(Landroid/os/IBinder;Ljava/lang/String;[BLandroid/os/IBinder;)Ljava/lang/Integer;", "updateProgress", "token", "positionMillis", "", "updateProgressWithUuid", "uuid", "stringBytes", "text", "stringBytes$common", "progressBytes", "progressBytes$common", "notifySupport", "updateStartup", "part", "launch", "Landroid/app/PendingIntent;", "deleteStartup", "registerClient", "api", "client", "completeControl", "transaction", "accepted", "", "currentFocusClient", "playbackInfo", "track", "Lcom/shilapi/xcertplay/ZeekrMediaCenterProtocol$Track;", "appIconRes", "appIcon", "durationMillis", "Lkotlin/Function0;", "onIconRead", "Lkotlin/Function2;", "currentTrack", "Track", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrMediaCenterProtocol {
    public static final String API_CALLBACK = "com.zeekr.sdk.mediacenter.IMediaCenterSvcCallBack";
    public static final String CLIENT = "com.zeekr.sdk.mediacenter.IZeekrMusicClient";
    public static final String DIM_CONTROL_ACTION = "com.zeekr.mediacenter.INTENT.ACTION_UPDATE_MEDIA_STATUS_REQUEST";
    public static final String DIM_CONTROL_TYPE = "dataType";
    public static final String INFO = "com.zeekr.sdk.mediacenter.IMusicPlaybackInfo";
    public static final ZeekrMediaCenterProtocol INSTANCE = new ZeekrMediaCenterProtocol();
    public static final String PART = "com.zeekr.sdk.mediacenter.mediapart.IMediaPartClientApiSvc";
    public static final String PART_CALLBACK = "com.zeekr.sdk.mediacenter.IMediaPartClientSvcCallBack";
    public static final String PART_INFO_CALLBACK = "com.zeekr.sdk.mediacenter.IMediaPartInfoCallBack";
    public static final String REGISTER_CALLBACK = "com.zeekr.sdk.mediacenter.IRegisterCallBack";
    public static final String SERVICE = "com.zeekr.sdk.mediacenter.IMediaCenterSvc";
    public static final int SOURCE_CARPLAY = 38;
    public static final String SUPPORT = "com.zeekr.sdk.base.internal.IZeekrSupportService";
    public static final String TOKEN_CALLBACK = "com.zeekr.mediacenter.ITokenCallBack";
    public static final String WIDGET = "com.zeekr.sdk.mediacenter.IMediaCenterWidgetApiSvc";
    public static final String WIDGET_CALLBACK = "com.zeekr.sdk.mediacenter.IWidgetSvcCallBack";

    /* JADX INFO: Access modifiers changed from: private */
    public static final long playbackInfo$lambda$24() {
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Track playbackInfo$lambda$26(Track track) {
        return track;
    }

    private ZeekrMediaCenterProtocol() {
    }

    public final Integer fpAxleCommand(int i) {
        switch (i) {
            case 5:
            case 12:
                return 4;
            case 6:
            case 13:
                return 5;
            case 7:
                return 1;
            case 8:
                return 2;
            case 9:
                return 7;
            case 10:
                return 8;
            case 11:
            default:
                return null;
            case 14:
                return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object call$default(ZeekrMediaCenterProtocol zeekrMediaCenterProtocol, IBinder iBinder, String str, int i, Function1 function1, Function1 function2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            function1 = new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda4
                public final Object invoke(Object obj2) {
                    return ZeekrMediaCenterProtocol.call$lambda$0((Parcel) obj2);
                }
            };
        }
        return zeekrMediaCenterProtocol.call(iBinder, str, i, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$0(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        return Unit.INSTANCE;
    }

    public final <T> T call(IBinder binder, String descriptor, int code, Function1<? super Parcel, Unit> write, Function1<? super Parcel, ? extends T> read) {
        Intrinsics.checkNotNullParameter(binder, "binder");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(write, "write");
        Intrinsics.checkNotNullParameter(read, "read");
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        Parcel parcelObtain2 = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain2, "obtain(...)");
        try {
            parcelObtain.writeInterfaceToken(descriptor);
            write.invoke(parcelObtain);
            if (!binder.transact(code, parcelObtain, parcelObtain2, 0)) {
                throw new IllegalStateException("Check failed.");
            }
            parcelObtain2.readException();
            T t = (T) read.invoke(parcelObtain2);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return t;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }

    public final void fpOpAcquireApi(IBinder iBinder, IBinder iBinder2) throws ZeekrServiceRejected {
        Intrinsics.checkNotNullParameter(iBinder, "support");
        Intrinsics.checkNotNullParameter(iBinder2, "callback");
        if (!Intrinsics.areEqual(iBinder.getInterfaceDescriptor(), SUPPORT)) {
            throw new IllegalStateException("Check failed.");
        }
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        try {
            parcelObtain.writeParcelable(null, 0);
            parcelObtain.writeList(CollectionsKt.emptyList());
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            Intrinsics.checkNotNull(bArrMarshall);
            fpReqSupport(iBinder, "mediaCenterUpdateMediaContentNew", bArrMarshall, iBinder2);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    public final void fpOpAcquireMediaPart(IBinder iBinder, IBinder iBinder2) throws ZeekrServiceRejected {
        Intrinsics.checkNotNullParameter(iBinder, "support");
        Intrinsics.checkNotNullParameter(iBinder2, "callback");
        fpReqSupport(iBinder, "mediaCenterUpdateMediaPart", new byte[]{10, 0}, iBinder2);
    }

    public final void fpOpAcquireWidget(IBinder iBinder, IBinder iBinder2) throws ZeekrServiceRejected {
        Intrinsics.checkNotNullParameter(iBinder, "support");
        Intrinsics.checkNotNullParameter(iBinder2, "callback");
        fpReqSupport(iBinder, "mediaCenterGetWidgetApi", new byte[]{10, 0}, iBinder2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IBinder publication$lambda$1(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        return parcel.readStrongBinder();
    }

    public final String fpOpPublication(IBinder iBinder, IBinder iBinder2, String str) {
        Intrinsics.checkNotNullParameter(iBinder, "widget");
        Intrinsics.checkNotNullParameter(str, "packageName");
        IBinder iBinder3 = (IBinder) call$default(this, iBinder, WIDGET, 3, null, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda18
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.publication$lambda$1((Parcel) obj);
            }
        }, 8, null);
        if (iBinder3 == null) {
            return "info=none";
        }
        int iIntValue = ((Number) call$default(this, iBinder3, INFO, 9, null, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda19
            public final Object invoke(Object obj) {
                return Integer.valueOf(ZeekrMediaCenterProtocol.publication$lambda$2((Parcel) obj));
            }
        }, 8, null)).intValue();
        int iIntValue2 = ((Number) call$default(this, iBinder3, INFO, 11, null, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda20
            public final Object invoke(Object obj) {
                return Integer.valueOf(ZeekrMediaCenterProtocol.publication$lambda$3((Parcel) obj));
            }
        }, 8, null)).intValue();
        String str2 = (String) call$default(this, iBinder3, INFO, 27, null, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda21
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.publication$lambda$4((Parcel) obj);
            }
        }, 8, null);
        return "info=" + (Intrinsics.areEqual(iBinder3, iBinder2) ? "same" : "other") + " source=" + iIntValue + " state=" + iIntValue2 + " owner=" + (Intrinsics.areEqual(str2, str) ? "self" : "other");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int publication$lambda$2(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        return parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int publication$lambda$3(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        return parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String publication$lambda$4(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        return parcel.readString();
    }

    public final void fpEnrollTrack(IBinder iBinder, String str, IBinder iBinder2) throws ZeekrServiceRejected {
        Intrinsics.checkNotNullParameter(iBinder, "support");
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(iBinder2, "callback");
        fpReqSupport(iBinder, "mediaCenterRegisterMusicNew", fpOpPackageBytes(str), iBinder2);
    }

    public final int fpEnrollMediaPartPeer(IBinder iBinder, String str, IBinder iBinder2) throws ZeekrServiceRejected {
        Intrinsics.checkNotNullParameter(iBinder, "support");
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(iBinder2, "callback");
        Integer numFpSupportState = fpSupportState(iBinder, "mediaCenterMediaPartRegClient", fpOpPackageBytes(str), iBinder2);
        if ((numFpSupportState != null && numFpSupportState.intValue() == 200) || (numFpSupportState != null && numFpSupportState.intValue() == 402)) {
            return numFpSupportState.intValue();
        }
        throw new ZeekrServiceRejected(numFpSupportState != null ? numFpSupportState.intValue() : -1);
    }

    public final IBinder fpMediaPartPeer(final String str, final Executor executor) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(executor, "executor");
        return new SafeZeekrBinder(SUPPORT, new Function3() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda16
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(ZeekrMediaCenterProtocol.mediaPartClient$lambda$12(executor, str, ((Integer) obj).intValue(), (Parcel) obj2, (Parcel) obj3));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean mediaPartClient$lambda$12(Executor executor, final String str, int i, Parcel parcel, Parcel parcel2) {
        Object obj;
        Intrinsics.checkNotNullParameter(parcel, "data");
        Intrinsics.checkNotNullParameter(parcel2, "reply");
        if (i != 3 || parcel.readInt() == 0) {
            return false;
        }
        parcel.readString();
        parcel.readString();
        String string = parcel.readString();
        parcel.createByteArray();
        parcel.createByteArray();
        final IBinder strongBinder = parcel.readStrongBinder();
        parcel2.writeNoException();
        parcel2.writeInt(0);
        if (!Intrinsics.areEqual(string, "mediaCenterMediaPartGetTabInfoAsync") || strongBinder == null) {
            return true;
        }
        final ZeekrMediaCenterProtocol zeekrMediaCenterProtocol = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            executor.execute(new Runnable() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    ZeekrMediaCenterProtocol.mediaPartClient$lambda$12$lambda$10$lambda$9(this.f$0, strongBinder, str);
                }
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null) {
            return true;
        }
        MediaIntegrationDiagnostics.INSTANCE.record("zeekr-part", "tab-reply-queue-failed", th2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mediaPartClient$lambda$12$lambda$10$lambda$9(ZeekrMediaCenterProtocol zeekrMediaCenterProtocol, IBinder iBinder, final String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            zeekrMediaCenterProtocol.call(iBinder, PART_INFO_CALLBACK, 1, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda8
                public final Object invoke(Object obj2) {
                    return ZeekrMediaCenterProtocol.mediaPartClient$lambda$12$lambda$10$lambda$9$lambda$7$lambda$5(str, (Parcel) obj2);
                }
            }, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda9
                public final Object invoke(Object obj2) {
                    return ZeekrMediaCenterProtocol.mediaPartClient$lambda$12$lambda$10$lambda$9$lambda$7$lambda$6((Parcel) obj2);
                }
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            MediaIntegrationDiagnostics.INSTANCE.record("zeekr-part", "tab-reply-failed", th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mediaPartClient$lambda$12$lambda$10$lambda$9$lambda$7$lambda$5(String str, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeInt(0);
        parcel.writeInt(1);
        parcel.writeInt(0);
        parcel.writeString(str);
        parcel.writeInt(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mediaPartClient$lambda$12$lambda$10$lambda$9$lambda$7$lambda$6(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        return Unit.INSTANCE;
    }

    private final byte[] fpOpPackageBytes(String str) {
        if (!StringsKt.isBlank(str)) {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length <= 1024) {
                return stringBytes$common(str);
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final void fpReqSupport(IBinder iBinder, String str, byte[] bArr, IBinder iBinder2) throws ZeekrServiceRejected {
        Integer numFpSupportState = fpSupportState(iBinder, str, bArr, iBinder2);
        if (numFpSupportState != null && numFpSupportState.intValue() == 200) {
        } else {
            throw new ZeekrServiceRejected(numFpSupportState != null ? numFpSupportState.intValue() : -1);
        }
    }

    private final Integer fpSupportState(IBinder iBinder, final String str, final byte[] bArr, final IBinder iBinder2) {
        return (Integer) call(iBinder, SUPPORT, 3, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda10
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.supportStatus$lambda$13(str, bArr, iBinder2, (Parcel) obj);
            }
        }, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.supportStatus$lambda$14((Parcel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit supportStatus$lambda$13(String str, byte[] bArr, IBinder iBinder, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "p");
        parcel.writeInt(1);
        parcel.writeString("mediacenter");
        parcel.writeString("ZeekrMediaCenterAPI");
        parcel.writeString(str);
        parcel.writeByteArray(bArr);
        parcel.writeByteArray(null);
        parcel.writeStrongBinder(iBinder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer supportStatus$lambda$14(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "p");
        if (parcel.dataAvail() < 4 || parcel.readInt() == 0) {
            return null;
        }
        return Integer.valueOf(parcel.readInt());
    }

    public final void updateProgress(IBinder support, IBinder token, long positionMillis) throws ZeekrServiceRejected {
        Intrinsics.checkNotNullParameter(support, "support");
        Intrinsics.checkNotNullParameter(token, "token");
        fpSignalSupport(support, "mediaCenterUpdateCurrentProgress", progressBytes$common(positionMillis), token);
    }

    public final void fpPatchProgressWithUuid(IBinder iBinder, IBinder iBinder2, String str, long j) throws ZeekrServiceRejected {
        Intrinsics.checkNotNullParameter(iBinder, "support");
        Intrinsics.checkNotNullParameter(iBinder2, "token");
        Intrinsics.checkNotNullParameter(str, "uuid");
        String string = new JSONObject().put("uuid", str).put("progress", RangesKt.coerceAtLeast(j, 0L)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        fpSignalSupport(iBinder, "mediaCenterUpdateCurrentProgressWithUuid", stringBytes$common(string), iBinder2);
    }

    public final byte[] stringBytes$common(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length >= 16384) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return ArraysKt.plus(bytes.length < 128 ? new byte[]{10, (byte) bytes.length} : new byte[]{10, (byte) ((bytes.length & 127) | 128), (byte) (bytes.length >>> 7)}, bytes);
    }

    public final byte[] progressBytes$common(long positionMillis) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(6);
        byteArrayOutputStream.write(8);
        long jCoerceAtLeast = RangesKt.coerceAtLeast(positionMillis, 0L);
        while (jCoerceAtLeast > 127) {
            byteArrayOutputStream.write((int) ((127 & jCoerceAtLeast) | 128));
            jCoerceAtLeast >>>= 7;
        }
        byteArrayOutputStream.write((int) jCoerceAtLeast);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private final void fpSignalSupport(IBinder iBinder, String str, byte[] bArr, IBinder iBinder2) throws ZeekrServiceRejected {
        Integer numFpSupportState = fpSupportState(iBinder, str, bArr, iBinder2);
        if (numFpSupportState != null && numFpSupportState.intValue() != 0 && numFpSupportState.intValue() != 200) {
            throw new ZeekrServiceRejected(numFpSupportState.intValue());
        }
    }

    public final void fpPatchStartup(IBinder iBinder, final IBinder iBinder2, final PendingIntent pendingIntent) {
        Intrinsics.checkNotNullParameter(iBinder, "part");
        Intrinsics.checkNotNullParameter(iBinder2, "token");
        Intrinsics.checkNotNullParameter(pendingIntent, "launch");
        if (!Intrinsics.areEqual(iBinder.getInterfaceDescriptor(), PART)) {
            throw new IllegalStateException("Check failed.");
        }
        call(iBinder, PART, 3, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.updateStartup$lambda$15(iBinder2, pendingIntent, (Parcel) obj);
            }
        }, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda13
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.updateStartup$lambda$16((Parcel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateStartup$lambda$15(IBinder iBinder, PendingIntent pendingIntent, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeStrongBinder(iBinder);
        parcel.writeInt(1);
        pendingIntent.writeToParcel(parcel, 0);
        parcel.writeInt(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateStartup$lambda$16(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        if (parcel.readInt() != 0) {
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final void fpEraseStartup(IBinder iBinder, final IBinder iBinder2) {
        Intrinsics.checkNotNullParameter(iBinder, "part");
        Intrinsics.checkNotNullParameter(iBinder2, "token");
        call(iBinder, PART, 5, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda22
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.deleteStartup$lambda$17(iBinder2, (Parcel) obj);
            }
        }, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda23
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.deleteStartup$lambda$18((Parcel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteStartup$lambda$17(IBinder iBinder, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeStrongBinder(iBinder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteStartup$lambda$18(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        if (parcel.readInt() != 0) {
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final IBinder fpEnrollPeer(IBinder iBinder, final String str, final IBinder iBinder2) {
        Intrinsics.checkNotNullParameter(iBinder, "api");
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(iBinder2, "client");
        if (!Intrinsics.areEqual(iBinder.getInterfaceDescriptor(), SERVICE)) {
            throw new IllegalStateException("Check failed.");
        }
        return (IBinder) call(iBinder, SERVICE, 20, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.registerClient$lambda$19(str, iBinder2, (Parcel) obj);
            }
        }, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.registerClient$lambda$20((Parcel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerClient$lambda$19(String str, IBinder iBinder, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "p");
        parcel.writeString(str);
        parcel.writeStrongBinder(iBinder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IBinder registerClient$lambda$20(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder != null) {
            return strongBinder;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final void fpOpCompleteControl(IBinder iBinder, int i, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(iBinder, "callback");
        switch (i) {
            case 41:
                str = "playCtrlPlayV2";
                break;
            case 42:
                str = "playCtrlPauseV2";
                break;
            case 43:
                str = "playCtrlNextV2";
                break;
            case 44:
                str = "playCtrlPreviousV2";
                break;
            default:
                return;
        }
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        try {
            parcelObtain.writeInterfaceToken("com.zeekr.sdk.base.internal.IZeekrPlatformCallback");
            parcelObtain.writeInt(1);
            parcelObtain.writeString(str);
            parcelObtain.writeByteArray(z ? new byte[]{8, -56, 1} : new byte[]{8, -12, 3});
            parcelObtain.writeByteArray(null);
            if (!iBinder.transact(1, parcelObtain, null, 1)) {
                throw new IllegalStateException("Check failed.");
            }
            parcelObtain.recycle();
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit currentFocusClient$lambda$21(IBinder iBinder, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeStrongBinder(iBinder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String currentFocusClient$lambda$22(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        return parcel.readString();
    }

    public final String fpActiveSelPeer(IBinder iBinder, final IBinder iBinder2) {
        Intrinsics.checkNotNullParameter(iBinder, "api");
        Intrinsics.checkNotNullParameter(iBinder2, "token");
        return (String) call(iBinder, SERVICE, 44, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda14
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.currentFocusClient$lambda$21(iBinder2, (Parcel) obj);
            }
        }, new Function1() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda15
            public final Object invoke(Object obj) {
                return ZeekrMediaCenterProtocol.currentFocusClient$lambda$22((Parcel) obj);
            }
        });
    }

    /* JADX INFO: compiled from: ZeekrMediaCenterProtocol.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003J[\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrMediaCenterProtocol$Track;", "", "title", "", "artist", "album", "artwork", "Landroid/net/Uri;", "playing", "", "sourceType", "", "lyrics", "durationMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;J)V", "getTitle", "()Ljava/lang/String;", "getArtist", "getAlbum", "getArtwork", "()Landroid/net/Uri;", "getPlaying", "()Z", "getSourceType", "()I", "getLyrics", "getDurationMillis", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Track {
        private final String album;
        private final String artist;
        private final Uri artwork;
        private final long durationMillis;
        private final String lyrics;
        private final boolean playing;
        private final int sourceType;
        private final String title;

        public Track() {
            this(null, null, null, null, false, 0, null, 0L, 255, null);
        }

        public static /* synthetic */ Track copy$default(Track track, String str, String str2, String str3, Uri uri, boolean z, int i, String str4, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = track.title;
            }
            if ((i2 & 2) != 0) {
                str2 = track.artist;
            }
            if ((i2 & 4) != 0) {
                str3 = track.album;
            }
            if ((i2 & 8) != 0) {
                uri = track.artwork;
            }
            if ((i2 & 16) != 0) {
                z = track.playing;
            }
            if ((i2 & 32) != 0) {
                i = track.sourceType;
            }
            if ((i2 & 64) != 0) {
                str4 = track.lyrics;
            }
            if ((i2 & 128) != 0) {
                j = track.durationMillis;
            }
            long j2 = j;
            int i3 = i;
            String str5 = str4;
            boolean z2 = z;
            String str6 = str3;
            return track.copy(str, str2, str6, uri, z2, i3, str5, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getArtist() {
            return this.artist;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAlbum() {
            return this.album;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Uri getArtwork() {
            return this.artwork;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getPlaying() {
            return this.playing;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getSourceType() {
            return this.sourceType;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getLyrics() {
            return this.lyrics;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final long getDurationMillis() {
            return this.durationMillis;
        }

        public final Track copy(String title, String artist, String album, Uri artwork, boolean playing, int sourceType, String lyrics, long durationMillis) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(artist, "artist");
            Intrinsics.checkNotNullParameter(album, "album");
            Intrinsics.checkNotNullParameter(lyrics, "lyrics");
            return new Track(title, artist, album, artwork, playing, sourceType, lyrics, durationMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Track)) {
                return false;
            }
            Track track = (Track) other;
            return Intrinsics.areEqual(this.title, track.title) && Intrinsics.areEqual(this.artist, track.artist) && Intrinsics.areEqual(this.album, track.album) && Intrinsics.areEqual(this.artwork, track.artwork) && this.playing == track.playing && this.sourceType == track.sourceType && Intrinsics.areEqual(this.lyrics, track.lyrics) && this.durationMillis == track.durationMillis;
        }

        public int hashCode() {
            int iHashCode = ((((this.title.hashCode() * 31) + this.artist.hashCode()) * 31) + this.album.hashCode()) * 31;
            Uri uri = this.artwork;
            return ((((((((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31) + Boolean.hashCode(this.playing)) * 31) + Integer.hashCode(this.sourceType)) * 31) + this.lyrics.hashCode()) * 31) + Long.hashCode(this.durationMillis);
        }

        public String toString() {
            return "Track(title=" + this.title + ", artist=" + this.artist + ", album=" + this.album + ", artwork=" + this.artwork + ", playing=" + this.playing + ", sourceType=" + this.sourceType + ", lyrics=" + this.lyrics + ", durationMillis=" + this.durationMillis + ")";
        }

        public Track(String str, String str2, String str3, Uri uri, boolean z, int i, String str4, long j) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "artist");
            Intrinsics.checkNotNullParameter(str3, "album");
            Intrinsics.checkNotNullParameter(str4, "lyrics");
            this.title = str;
            this.artist = str2;
            this.album = str3;
            this.artwork = uri;
            this.playing = z;
            this.sourceType = i;
            this.lyrics = str4;
            this.durationMillis = j;
        }

        public /* synthetic */ Track(String str, String str2, String str3, Uri uri, boolean z, int i, String str4, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : uri, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 38 : i, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? 0L : j);
        }

        public final String getAlbum() {
            return this.album;
        }

        public final String getArtist() {
            return this.artist;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int fpFetchOriginKind() {
            return this.sourceType;
        }

        public final Uri getArtwork() {
            return this.artwork;
        }

        public final boolean getPlaying() {
            return this.playing;
        }

        public final String fpFetchLyrics() {
            return this.lyrics;
        }

        public final long getDurationMillis() {
            return this.durationMillis;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IBinder playbackInfo$default(ZeekrMediaCenterProtocol zeekrMediaCenterProtocol, final Track track, String str, PendingIntent pendingIntent, int i, String str2, Function0 function0, Function0 function1, String str3, Function2 function2, Function0 function3, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return zeekrMediaCenterProtocol.playbackInfo(track, str, pendingIntent, i, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Long.valueOf(track.getDurationMillis());
            }
        } : function0, (i2 & 64) != 0 ? new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda1
            public final Object invoke() {
                return Long.valueOf(ZeekrMediaCenterProtocol.playbackInfo$lambda$24());
            }
        } : function1, (i2 & 128) != 0 ? "" : str3, (i2 & 256) != 0 ? new Function2() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda2
            public final Object invoke(Object obj2, Object obj3) {
                return ZeekrMediaCenterProtocol.playbackInfo$lambda$25(((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        } : function2, (i2 & 512) != 0 ? new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda3
            public final Object invoke() {
                return ZeekrMediaCenterProtocol.playbackInfo$lambda$26(track);
            }
        } : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit playbackInfo$lambda$25(int i, int i2) {
        return Unit.INSTANCE;
    }

    public final IBinder playbackInfo(Track track, final String packageName, final PendingIntent launch, final int appIconRes, final String appIcon, final Function0<Long> durationMillis, final Function0<Long> positionMillis, final String uuid, final Function2<? super Integer, ? super Integer, Unit> onIconRead, final Function0<Track> currentTrack) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(launch, "launch");
        Intrinsics.checkNotNullParameter(durationMillis, "durationMillis");
        Intrinsics.checkNotNullParameter(positionMillis, "positionMillis");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(onIconRead, "onIconRead");
        Intrinsics.checkNotNullParameter(currentTrack, "currentTrack");
        return new SafeZeekrBinder(INFO, new Function3() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterProtocol$$ExternalSyntheticLambda7
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(ZeekrMediaCenterProtocol.playbackInfo$lambda$29(currentTrack, launch, uuid, appIcon, appIconRes, packageName, durationMillis, positionMillis, onIconRead, ((Integer) obj).intValue(), (Parcel) obj2, (Parcel) obj3));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playbackInfo$lambda$29(Function0 function0, PendingIntent pendingIntent, String str, String str2, int i, String str3, Function0 function1, Function0 function2, Function2 function3, int i2, Parcel parcel, Parcel parcel2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter(parcel, "<unused var>");
        Intrinsics.checkNotNullParameter(parcel2, "reply");
        if (1 > i2 || i2 >= 55) {
            return false;
        }
        Track track = (Track) function0.invoke();
        parcel2.writeNoException();
        switch (i2) {
            case 1:
            case 33:
            case 39:
            case WheelKeyLog.ENTRIES /* 40 */:
                parcel2.writeInt(1);
                pendingIntent.writeToParcel(parcel2, 0);
                return true;
            case 2:
                parcel2.writeString(track.getTitle());
                return true;
            case 3:
                parcel2.writeString(track.getArtist());
                return true;
            case 4:
                parcel2.writeString(track.getAlbum());
                return true;
            case 5:
            case 6:
            case 30:
            case 35:
            case 37:
            case SOURCE_CARPLAY /* 38 */:
            case 45:
            case 46:
            case 52:
            case 54:
                parcel2.writeString("");
                return true;
            case 7:
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(function1.invoke());
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = 0L;
                }
                parcel2.writeLong(RangesKt.coerceAtLeast(((Number) obj).longValue(), 0L));
                return true;
            case 8:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 28:
            case 31:
            case 34:
            case 36:
            case 41:
            case 48:
            case 49:
            case 51:
            case 53:
            default:
                parcel2.writeInt(0);
                return true;
            case 9:
                parcel2.writeInt(track.fpFetchOriginKind());
                return true;
            case 10:
            case 13:
            case 15:
            case 17:
                parcel2.writeInt(0);
                return true;
            case 11:
                parcel2.writeInt(track.getPlaying() ? 1 : 0);
                return true;
            case 12:
                parcel2.writeString(track.fpFetchLyrics());
                return true;
            case 14:
                parcel2.writeString(null);
                return true;
            case 16:
                Uri artwork = track.getArtwork();
                parcel2.writeInt(artwork == null ? 0 : 1);
                if (artwork != null) {
                    artwork.writeToParcel(parcel2, 0);
                }
                return true;
            case 24:
                parcel2.writeString(str);
                return true;
            case 25:
                parcel2.writeString("CarPlay");
                return true;
            case 26:
                if (str2 == null) {
                    str2 = "";
                }
                parcel2.writeString(str2);
                try {
                    Result.Companion companion3 = Result.Companion;
                    function3.invoke(Integer.valueOf(i2), Integer.valueOf(Binder.getCallingUid()));
                    obj3 = Result.constructor-impl(Unit.INSTANCE);
                    break;
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                Result.box-impl(obj3);
                return true;
            case 27:
                parcel2.writeString(str3);
                return true;
            case 29:
                parcel2.writeInt(1);
                return true;
            case 32:
                parcel2.writeInt(-1);
                return true;
            case 42:
                try {
                    Result.Companion companion5 = Result.Companion;
                    obj2 = Result.constructor-impl(function2.invoke());
                    break;
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = 0L;
                }
                parcel2.writeLong(RangesKt.coerceAtLeast(((Number) obj2).longValue(), 0L));
                return true;
            case 43:
                parcel2.writeInt(1);
                return true;
            case 44:
                parcel2.writeInt(i);
                try {
                    Result.Companion companion7 = Result.Companion;
                    function3.invoke(Integer.valueOf(i2), Integer.valueOf(Binder.getCallingUid()));
                    obj4 = Result.constructor-impl(Unit.INSTANCE);
                    break;
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.Companion;
                    obj4 = Result.constructor-impl(ResultKt.createFailure(th4));
                }
                Result.box-impl(obj4);
                return true;
            case 47:
                parcel2.writeInt(7);
                return true;
            case 50:
                parcel2.writeInt(7);
                return true;
        }
    }
}
