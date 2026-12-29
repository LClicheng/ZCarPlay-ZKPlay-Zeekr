package com.zcplay.ext.performance;

import android.app.Presentation;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.Window;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Instrument.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014J\b\u0010\t\u001a\u00020\u0005H\u0014J\b\u0010\n\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"com/zcplay/ext/performance/Instrument$showPanel$1$dialog$1", "Landroid/app/Presentation;", "claimedDim", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onStop", "dismiss", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class Instrument$showPanel$1$dialog$1 extends Presentation {
    final /* synthetic */ int $generation;
    final /* synthetic */ String $mode;
    final /* synthetic */ boolean $overlay;
    final /* synthetic */ Instrument $this_runCatching;
    private boolean claimedDim;
    final /* synthetic */ Instrument this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Instrument$showPanel$1$dialog$1(Context context, Display display, Instrument instrument, boolean z, String str, int i, Instrument instrument2) {
        super(context, display);
        this.$this_runCatching = instrument;
        this.$overlay = z;
        this.$mode = str;
        this.$generation = i;
        this.this$0 = instrument2;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            this.$this_runCatching.configure(window);
            if (this.$overlay && Build.VERSION.SDK_INT >= 26) {
                window.setType(2038);
            }
            Function1 function1 = this.$this_runCatching.mount;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View view = (View) function1.invoke(context);
            this.$this_runCatching.mountedRoot = view;
            setContentView(view);
            Instrument instrument = this.$this_runCatching;
            final String str = this.$mode;
            final int i = this.$generation;
            final Instrument instrument2 = this.this$0;
            final boolean z = this.$overlay;
            instrument.fpAuditSlice(view, str, new Function0() { // from class: com.zcplay.ext.performance.Instrument$showPanel$1$dialog$1$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return Instrument$showPanel$1$dialog$1.onCreate$lambda$0(i, instrument2, str, z);
                }
            });
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(int i, Instrument instrument, String str, boolean z) {
        Instrument.showPanel$next(i, instrument, str, z, "no visible first frame");
        return Unit.INSTANCE;
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected void onStart() {
        super.onStart();
        Display display = getDisplay();
        if (display != null && PerformanceClusterDimHelper.INSTANCE.shouldToggleDimSwitch(display) && PerformanceClusterDimHelper.INSTANCE.setProjectScreenSwitch(true, new Instrument$showPanel$1$dialog$1$onStart$1(this.$this_runCatching))) {
            this.claimedDim = true;
        }
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected void onStop() {
        if (this.claimedDim) {
            this.claimedDim = false;
            PerformanceClusterDimHelper.INSTANCE.setProjectScreenSwitch(false, new Instrument$showPanel$1$dialog$1$onStop$1(this.$this_runCatching));
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.claimedDim) {
            this.claimedDim = false;
            PerformanceClusterDimHelper.INSTANCE.setProjectScreenSwitch(false, new Instrument$showPanel$1$dialog$1$dismiss$1(this.$this_runCatching));
        }
        super.dismiss();
    }
}
