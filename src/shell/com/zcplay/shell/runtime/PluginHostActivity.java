package com.zcplay.shell.runtime;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.shell.api.ActivityDelegate;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellProxyComponents.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0016\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\f\u001a\u00020\tH\u0014J\b\u0010\r\u001a\u00020\tH\u0014J\b\u0010\u000e\u001a\u00020\tH\u0014J\b\u0010\u000f\u001a\u00020\tH\u0014J\b\u0010\u0010\u001a\u00020\tH\u0014J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0019H\u0016J\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\"\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010\u0013H\u0015J-\u0010'\u001a\u00020\t2\u0006\u0010$\u001a\u00020 2\u000e\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050)2\u0006\u0010*\u001a\u00020+H\u0016¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020\tH\u0017R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/zcplay/shell/runtime/PluginHostActivity;", "Landroid/app/Activity;", "<init>", "()V", "held", "", "delegate", "Lcom/zcplay/shell/api/ActivityDelegate;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onNewIntent", AccessibilityNodeInfoCompat.MathInfoCompat.MATH_ATTRIBUTE_INTENT, "Landroid/content/Intent;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onMultiWindowModeChanged", "isInMultiWindowMode", "", "onPictureInPictureModeChanged", "isInPictureInPictureMode", "onWindowFocusChanged", "hasFocus", "onKeyDown", "keyCode", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "onActivityResult", "requestCode", "resultCode", "data", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onBackPressed", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PluginHostActivity extends Activity {
    public static final String EXTRA_EXTENSION_ID = "zcplay.plugin.extension_id";
    public static final String EXTRA_PAYLOAD = "zcplay.plugin.payload";
    public static final String EXTRA_ROUTE = "zcplay.plugin.route";
    private ActivityDelegate delegate;
    private String held;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, Integer> open = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: ShellProxyComponents.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zcplay/shell/runtime/PluginHostActivity$Companion;", "", "<init>", "()V", "EXTRA_EXTENSION_ID", "", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "Ljava/util/concurrent/ConcurrentHashMap;", "", "active", "", TtmlNode.ATTR_ID, "EXTRA_ROUTE", "EXTRA_PAYLOAD", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean active(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            Integer num = (Integer) PluginHostActivity.open.get(id);
            return (num != null ? num.intValue() : 0) > 0;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Object objM511constructorimpl;
        Unit unit;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("zcplay.plugin.extension_id") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra(EXTRA_ROUTE) : null;
        String str = stringExtra2 != null ? stringExtra2 : "";
        CoreBootLoader.INSTANCE.awaitExtension(stringExtra);
        ActivityDelegate activityDelegateCreatePluginActivityDelegate = PluginRegistry.INSTANCE.createPluginActivityDelegate(stringExtra, str, this);
        this.delegate = activityDelegateCreatePluginActivityDelegate;
        if (activityDelegateCreatePluginActivityDelegate == null) {
            Toast.makeText(this, "扩展插件尚未安装或未启用", 0).show();
            finish();
            return;
        }
        this.held = stringExtra;
        ConcurrentHashMap<String, Integer> concurrentHashMap = open;
        ConcurrentHashMap<String, Integer> concurrentHashMap2 = concurrentHashMap;
        Integer num = concurrentHashMap.get(stringExtra);
        concurrentHashMap2.put(stringExtra, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onCreate(savedInstanceState);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            objM511constructorimpl = Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl);
        if (thM514exceptionOrNullimpl != null) {
            Log.e("ZCarPlayShell", "PluginHostActivity onCreate failed ext=" + stringExtra + " route=" + str, thM514exceptionOrNullimpl);
            this.delegate = null;
            Toast.makeText(this, "扩展页面初始化失败", 0).show();
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        Unit unit;
        super.onStart();
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onStart();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        Unit unit;
        super.onResume();
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onResume();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onPause();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onStop() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onStop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onDestroy();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        this.delegate = null;
        String str = this.held;
        if (str != null) {
            ConcurrentHashMap<String, Integer> concurrentHashMap = open;
            ConcurrentHashMap<String, Integer> concurrentHashMap2 = concurrentHashMap;
            Integer num = concurrentHashMap.get(str);
            concurrentHashMap2.put(str, Integer.valueOf((num != null ? num.intValue() : 1) - 1));
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        Unit unit;
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        String str = this.held;
        if (str == null || !(!PluginRegistry.INSTANCE.allowed(str))) {
            setIntent(intent);
            try {
                Result.Companion companion = Result.INSTANCE;
                PluginHostActivity pluginHostActivity = this;
                ActivityDelegate activityDelegate = this.delegate;
                if (activityDelegate != null) {
                    activityDelegate.onNewIntent(intent);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m511constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Unit unit;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onConfigurationChanged(newConfig);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode, Configuration newConfig) {
        Unit unit;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onMultiWindowModeChanged(isInMultiWindowMode, newConfig);
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onMultiWindowModeChanged(isInMultiWindowMode, newConfig);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, Configuration newConfig) {
        Unit unit;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        Unit unit;
        super.onWindowFocusChanged(hasFocus);
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onWindowFocusChanged(hasFocus);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            objM511constructorimpl = Result.m511constructorimpl(activityDelegate != null ? Boolean.valueOf(activityDelegate.onKeyDown(keyCode, event)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = (Boolean) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
        return bool != null ? bool.booleanValue() : super.onKeyDown(keyCode, event);
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Unit unit;
        super.onActivityResult(requestCode, resultCode, data);
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onActivityResult(requestCode, resultCode, data);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Unit unit;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            if (activityDelegate != null) {
                activityDelegate.onRequestPermissionsResult(requestCode, permissions, grantResults);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginHostActivity pluginHostActivity = this;
            ActivityDelegate activityDelegate = this.delegate;
            objM511constructorimpl = Result.m511constructorimpl(activityDelegate != null ? Boolean.valueOf(activityDelegate.onBackPressed()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Intrinsics.areEqual(Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl, (Object) true)) {
            return;
        }
        super.onBackPressed();
    }
}
