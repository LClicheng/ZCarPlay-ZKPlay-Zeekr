package com.freeplay.telemetry;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Parcel;
import android.os.SystemClock;
import com.shilapi.xcertplay.transport.VehicleGear;

/**
 * 极氪 CarService Binder 直连后端（第一优先级）。
 * 绑定 com.zeekr.carservice / com.zeekr.sdk.service.ZeekrVehicleService，
 * 仅执行只读 getSensorLatestValue 与 getSensorEvent 调用。
 */
public final class BinderSignalChannel implements SignalChannel, ServiceConnection {
    public static final String PACKAGE_NAME = "com.zeekr.carservice";
    public static final String SERVICE_CLASS = "com.zeekr.sdk.service.ZeekrVehicleService";
    private static final String DESCRIPTOR = "com.zeekr.sdk.base.internal.IZeekrSupportService";
    private static final int TRANSACTION_CALL = 1;
    private static final int CODE_OK = 200;
    private static final long REBIND_COOLDOWN_MS = 2500L;

    private final Object lock = new Object();
    private Context appContext;
    private boolean started;
    private boolean bound;
    private volatile IBinder binder;
    private long nextRebindAtMs;
    private volatile String lastError;

    @Override
    public String name() {
        return "zeekr_binder";
    }

    @Override
    public boolean fpProbeAvailable(Context context) {
        if (context == null) {
            return false;
        }
        try {
            PackageManager pm = context.getPackageManager();
            if (pm == null) {
                return false;
            }
            Intent intent = fpBuildServiceIntent();
            if (pm.resolveService(intent, 0) != null) {
                return true;
            }
            return pm.getPackageInfo(PACKAGE_NAME, 0) != null;
        } catch (Throwable ignored) {
            return false;
        }
    }

    @Override
    public void start(Context context) {
        if (context == null) {
            return;
        }
        synchronized (lock) {
            appContext = context.getApplicationContext();
            if (appContext == null) {
                appContext = context;
            }
            started = true;
            if (binder == null && !bound) {
                fpAttachServiceLocked();
            }
        }
    }

    @Override
    public void stop() {
        synchronized (lock) {
            started = false;
            binder = null;
            nextRebindAtMs = 0L;
            lastError = null;
            fpDetachServiceLocked();
            appContext = null;
        }
    }

    @Override
    public boolean isReady() {
        IBinder current = binder;
        if (current != null && current.isBinderAlive()) {
            return true;
        }
        fpScheduleRebind();
        return false;
    }

    @Override
    public Float fpQueryFloat(int sensorId) {
        IBinder current = fpResolveBinder();
        if (current == null) {
            return null;
        }
        byte[] payload = fpTransactSensor(current, "getSensorLatestValue", sensorId);
        return WireFrameCodec.fpUnpackFloat32(payload);
    }

    @Override
    public VehicleGear fpQueryGear() {
        IBinder current = fpResolveBinder();
        if (current == null) {
            return null;
        }
        byte[] payload = fpTransactSensor(current, "getSensorEvent", SignalCatalog.SENSOR_GEAR);
        Integer eventCode = WireFrameCodec.fpUnpackVarint(payload);
        return SignalCatalog.fpParseNativeGear(eventCode);
    }

    @Override
    public String fpChannelState() {
        IBinder current = binder;
        if (current != null && current.isBinderAlive()) {
            return "已连接";
        }
        if (!started) {
            return "未启动";
        }
        return lastError != null ? "重连中(" + lastError + ")" : "连接中";
    }

    @Override
    public void onServiceConnected(ComponentName name, IBinder service) {
        synchronized (lock) {
            if (!started) {
                fpDetachServiceLocked();
                return;
            }
            binder = service;
            lastError = null;
        }
    }

    @Override
    public void onServiceDisconnected(ComponentName name) {
        synchronized (lock) {
            binder = null;
            lastError = "服务断开";
            nextRebindAtMs = 0L;
        }
    }

    @Override
    public void onBindingDied(ComponentName name) {
        synchronized (lock) {
            binder = null;
            lastError = "绑定失效";
            fpDetachServiceLocked();
            nextRebindAtMs = 0L;
        }
    }

    @Override
    public void onNullBinding(ComponentName name) {
        synchronized (lock) {
            binder = null;
            lastError = "空绑定";
            fpDetachServiceLocked();
            nextRebindAtMs = SystemClock.elapsedRealtime() + 30_000L;
        }
    }

    private IBinder fpResolveBinder() {
        IBinder current = binder;
        if (current != null && current.isBinderAlive()) {
            return current;
        }
        fpScheduleRebind();
        return binder;
    }

    private void fpScheduleRebind() {
        synchronized (lock) {
            if (!started || appContext == null) {
                return;
            }
            IBinder current = binder;
            if (current != null && current.isBinderAlive()) {
                return;
            }
            long now = SystemClock.elapsedRealtime();
            if (now < nextRebindAtMs) {
                return;
            }
            nextRebindAtMs = now + REBIND_COOLDOWN_MS;
            binder = null;
            fpDetachServiceLocked();
            fpAttachServiceLocked();
        }
    }

    private void fpAttachServiceLocked() {
        if (appContext == null) {
            return;
        }
        nextRebindAtMs = SystemClock.elapsedRealtime() + REBIND_COOLDOWN_MS;
        try {
            boolean ok = appContext.bindService(fpBuildServiceIntent(), this, Context.BIND_AUTO_CREATE);
            bound = ok;
            if (!ok) {
                lastError = "bindService返回false";
                // Android 规范：即使 bindService 返回 false 也应解绑，避免 ServiceConnection 泄露
                try {
                    appContext.unbindService(this);
                } catch (Throwable ignored) {
                }
            }
        } catch (Throwable t) {
            bound = false;
            lastError = t.getClass().getSimpleName();
        }
    }

    private void fpDetachServiceLocked() {
        if (!bound || appContext == null) {
            bound = false;
            return;
        }
        bound = false;
        try {
            appContext.unbindService(this);
        } catch (Throwable ignored) {
        }
    }

    private Intent fpBuildServiceIntent() {
        return new Intent().setComponent(new ComponentName(PACKAGE_NAME, SERVICE_CLASS));
    }

    private byte[] fpTransactSensor(IBinder target, String method, int sensorId) {
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        try {
            data.writeInterfaceToken(DESCRIPTOR);
            data.writeInt(1);
            data.writeString("vehicle");
            data.writeString("sensor");
            data.writeString(method);
            data.writeByteArray(WireFrameCodec.fpPackChannelId(sensorId));
            data.writeByteArray(null);
            if (!target.transact(TRANSACTION_CALL, data, reply, 0)) {
                return null;
            }
            reply.readException();
            if (reply.readInt() == 0) {
                return null;
            }
            int code = reply.readInt();
            reply.readString();
            reply.createByteArray();
            if (reply.readString() == null) {
                return null;
            }
            reply.readInt();
            reply.readString();
            byte[] payload = reply.createByteArray();
            return code == CODE_OK ? payload : null;
        } catch (DeadObjectException dead) {
            synchronized (lock) {
                if (binder == target) {
                    binder = null;
                    lastError = "DeadObject";
                    nextRebindAtMs = 0L;
                }
            }
            return null;
        } catch (Throwable ignored) {
            return null;
        } finally {
            reply.recycle();
            data.recycle();
        }
    }
}
