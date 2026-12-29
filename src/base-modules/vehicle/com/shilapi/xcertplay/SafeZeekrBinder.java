package com.shilapi.xcertplay;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZeekrMediaCenterProtocol.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u001e\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J*\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0007H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/SafeZeekrBinder;", "Landroid/os/Binder;", "Landroid/os/IInterface;", "name", "", "receive", "Lkotlin/Function3;", "", "Landroid/os/Parcel;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "asBinder", "Landroid/os/IBinder;", "onTransact", "code", "data", "reply", "flags", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SafeZeekrBinder extends Binder implements IInterface {
    private final String name;
    private final Function3<Integer, Parcel, Parcel, Boolean> receive;

    /* JADX WARN: Multi-variable type inference failed */
    public SafeZeekrBinder(String str, Function3<? super Integer, ? super Parcel, ? super Parcel, Boolean> function3) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(function3, "receive");
        this.name = str;
        this.receive = function3;
        attachInterface(this, str);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            if (code == 1598968902) {
                if (reply == null) {
                    return true;
                }
                reply.writeString(this.name);
                return true;
            }
            if (reply == null) {
                return false;
            }
            data.enforceInterface(this.name);
            return ((Boolean) this.receive.invoke(Integer.valueOf(code), data, reply)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }
}
