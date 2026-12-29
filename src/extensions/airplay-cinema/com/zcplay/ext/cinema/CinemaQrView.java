package com.zcplay.ext.cinema;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaUiViews.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaQrView;", "Landroid/widget/TextView;", "context", "Landroid/content/Context;", "zh", "", "<init>", "(Landroid/content/Context;Z)V", "qr", "Lcom/zcplay/ext/cinema/CinemaQrRenderer;", "ink", "Landroid/graphics/Paint;", "bind", "", "state", "Lcom/zcplay/ext/cinema/CinemaUiState;", "onDraw", "canvas", "Landroid/graphics/Canvas;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaQrView extends TextView {
    private final Paint ink;
    private final CinemaQrRenderer qr;
    private final boolean zh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaQrView(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.zh = z;
        this.qr = new CinemaQrRenderer(null, 1, null);
        Paint paint = new Paint();
        paint.setColor(CinemaFloatingButtonView.ON_TEXT_PRESSED);
        this.ink = paint;
        setGravity(17);
        setBackgroundColor(-1);
        setTextColor(-12303292);
        setTextSize(12.0f);
        if (Build.VERSION.SDK_INT >= 29) {
            setForceDarkAllowed(false);
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaQrView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CinemaQrView._init_$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(CinemaQrView cinemaQrView, View view) {
        if (cinemaQrView.qr.getModules() == null) {
            CinemaSessionController.INSTANCE.fpSyncNet();
        }
    }

    public final void bind(CinemaUiState state) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        boolean[][] modules = this.qr.getModules();
        try {
            Result.Companion companion = Result.Companion;
            CinemaQrView cinemaQrView = this;
            this.qr.update(state.fpFetchWebMirrorUri());
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            Log.w("ZCarPlay-AirPlayCinema", "QR render failed: " + th2.getClass().getSimpleName());
        }
        if (this.qr.getModules() != null) {
            str = "";
        } else if (!StringsKt.isBlank(state.fpFetchWebMirrorUri())) {
            str = this.zh ? "二维码生成失败\n点击重试" : "QR unavailable\nTap to retry";
        } else if (!state.fpFetchReceiverRunning()) {
            str = this.zh ? "等待投屏服务" : "Waiting for casting";
        } else if (StringsKt.isBlank(state.fpFetchLanIp())) {
            str = this.zh ? "等待 Wi-Fi 或热点\n点击刷新" : "Waiting for Wi-Fi\nTap to refresh";
        } else {
            str = this.zh ? "扫码服务未就绪\n点击重试" : "Casting unavailable\nTap to retry";
        }
        if (!Intrinsics.areEqual(getText().toString(), str)) {
            setText(str);
        }
        setClickable(this.qr.getModules() == null);
        if (modules != this.qr.getModules()) {
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int iMin;
        boolean[][] zArr;
        int length;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        if (this.qr.getModules() == null) {
            super.onDraw(canvas);
            return;
        }
        CinemaQrRenderer cinemaQrRenderer = this.qr;
        int width = getWidth();
        int height = getHeight();
        boolean[][] modules = cinemaQrRenderer.getModules();
        if (modules != null && (iMin = Math.min(width, height)) >= (length = (zArr = modules).length)) {
            int i = (width - iMin) / 2;
            int i2 = (height - iMin) / 2;
            int i3 = length / 2;
            int length2 = zArr.length;
            int i4 = 0;
            while (i4 < length2) {
                boolean[] zArr2 = modules[i4];
                int i5 = (((i4 * iMin) + i3) / length) + i2;
                int i6 = i4 + 1;
                int i7 = (((i6 * iMin) + i3) / length) + i2;
                int i8 = 0;
                while (i8 < zArr2.length) {
                    if (zArr2[i8]) {
                        int i9 = i8;
                        while (i9 < zArr2.length && zArr2[i9]) {
                            i9++;
                        }
                        int i10 = i5;
                        canvas2.drawRect((((i8 * iMin) + i3) / length) + i, i10, (((i9 * iMin) + i3) / length) + i, i7, this.ink);
                        canvas2 = canvas;
                        i5 = i10;
                        i8 = i9;
                        i7 = i7;
                    } else {
                        i8++;
                    }
                }
                canvas2 = canvas;
                i4 = i6;
            }
        }
    }
}
