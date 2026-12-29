package com.zcplay.ext.performance;

import android.os.Handler;
import android.webkit.JavascriptInterface;
import com.zcplay.plugin.sdk.PluginRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: PerformancePlugin.kt */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"com/zcplay/ext/performance/Screen$web$1$2", "", "action", "", "input", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class Screen$web$1$2 {
    final /* synthetic */ Screen this$0;

    Screen$web$1$2(Screen screen) {
        this.this$0 = screen;
    }

    @JavascriptInterface
    public final void action(final String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.length() <= 180) {
            Handler handler = this.this$0.ui;
            final Screen screen = this.this$0;
            handler.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$web$1$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Screen$web$1$2.action$lambda$0(screen, input);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void action$lambda$0(Screen screen, String str) throws JSONException {
        if (screen.visible && !screen.closed && PluginRegistry.INSTANCE.isExtensionLoaded(SamplingKt.PERFORMANCE)) {
            screen.command(str);
        }
    }
}
