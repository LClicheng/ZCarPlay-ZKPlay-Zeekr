package com.zcplay.shell.runtime;

import android.os.Bundle;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellProxyComponents.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014¨\u0006\n"}, d2 = {"Lcom/zcplay/shell/runtime/PluginSecondaryDisplayActivity;", "Lcom/zcplay/shell/runtime/PluginHostActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PluginSecondaryDisplayActivity extends PluginHostActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<Class<? extends PluginSecondaryDisplayActivity>> activeSlotClasses = Collections.synchronizedSet(new LinkedHashSet());

    /* JADX INFO: compiled from: ShellProxyComponents.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0002\b\rJ\r\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010RR\u0010\u0004\u001aF\u0012\u001c\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020\u0007 \b*\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00060\u0006 \b*\"\u0012\u001c\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020\u0007 \b*\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00060\u0006\u0018\u00010\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zcplay/shell/runtime/PluginSecondaryDisplayActivity$Companion;", "", "<init>", "()V", "activeSlotClasses", "", "Ljava/lang/Class;", "Lcom/zcplay/shell/runtime/PluginSecondaryDisplayActivity;", "kotlin.jvm.PlatformType", "", "isSlotActive", "", "slotClass", "isSlotActive$shell_runtime", "clearActiveSlotsForTest", "", "clearActiveSlotsForTest$shell_runtime", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isSlotActive$shell_runtime(Class<? extends PluginSecondaryDisplayActivity> slotClass) {
            Intrinsics.checkNotNullParameter(slotClass, "slotClass");
            return PluginSecondaryDisplayActivity.activeSlotClasses.contains(slotClass);
        }

        public final void clearActiveSlotsForTest$shell_runtime() {
            PluginSecondaryDisplayActivity.activeSlotClasses.clear();
        }
    }

    @Override // com.zcplay.shell.runtime.PluginHostActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Set<Class<? extends PluginSecondaryDisplayActivity>> set = activeSlotClasses;
        set.add((Class<? extends PluginSecondaryDisplayActivity>) getClass());
        super.onCreate(savedInstanceState);
        if (isFinishing()) {
            set.remove(getClass());
        }
    }

    @Override // com.zcplay.shell.runtime.PluginHostActivity, android.app.Activity
    protected void onDestroy() {
        activeSlotClasses.remove(getClass());
        super.onDestroy();
    }
}
