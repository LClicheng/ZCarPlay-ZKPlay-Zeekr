package com.freeplay.shell;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.functions.Function1;

/**
 * 壳层内置扩展启用/禁用过滤器。
 * 与核心层 ExtensionSwitchController 共享同一份 SharedPreferences（fp_extension_toggles），
 * 在冷启动同步加载、后台延迟加载、Vault 恢复与自恢复全链路拦截已禁用扩展，避免解压 DEX/SO 或启动后台服务。
 */
public final class ExtensionToggleFilter implements Function1<Object, Object> {
    public static final String PREF_NAME = "fp_extension_toggles";
    public static final String KEY_PREFIX = "disabled_";

    private final Context appContext;
    private final Function1 delegate;

    private ExtensionToggleFilter(Context appContext, Function1 delegate) {
        this.appContext = appContext;
        this.delegate = delegate;
    }

    public static boolean isDisabled(Context context, String extId) {
        if (context == null || extId == null) {
            return false;
        }
        String trimmed = extId.trim();
        if (trimmed.isEmpty()) {
            return false;
        }
        try {
            Context app = context.getApplicationContext();
            Context target = app != null ? app : context;
            SharedPreferences sp = target.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            return sp != null && sp.getBoolean(KEY_PREFIX + trimmed, false);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static Function1 wrap(Context context, Function1 delegate) {
        if (context == null) {
            return delegate;
        }
        Context app = context.getApplicationContext();
        return new ExtensionToggleFilter(app != null ? app : context, delegate);
    }

    @Override
    public Object invoke(Object arg) {
        if (arg instanceof String && isDisabled(appContext, (String) arg)) {
            return Boolean.FALSE;
        }
        if (delegate != null) {
            return delegate.invoke(arg);
        }
        return Boolean.TRUE;
    }
}
