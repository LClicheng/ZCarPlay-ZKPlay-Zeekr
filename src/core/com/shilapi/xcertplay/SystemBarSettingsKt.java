package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SystemBarSettings.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0099\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00062W\u0010\b\u001aS\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\tH\u0000¨\u0006\u0010"}, d2 = {"addSystemBarControls", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hideTopBar", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hideBottomBar", "onHideTopBarChanged", "Lkotlin/Function1;", "onHideBottomBarChanged", "addSwitch", "Lkotlin/Function3;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/ParameterName;", "name", "label", "checked", "onChanged", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SystemBarSettingsKt {
    public static final void fpAppendSysStripControls(boolean z, boolean z2, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function2, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Boolean, ? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit> function3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onHideTopBarChanged");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onHideBottomBarChanged");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "addSwitch");
        function3.invoke(java.lang.Integer.valueOf(com.shilapi.xcertplay.host.R.string.hide_the_status_bar), java.lang.Boolean.valueOf(z), function1);
        function3.invoke(java.lang.Integer.valueOf(com.shilapi.xcertplay.host.R.string.hide_the_navigation_bar), java.lang.Boolean.valueOf(z2), function2);
    }
}
