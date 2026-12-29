package com.shilapi.xcertplay;

/* JADX INFO: compiled from: NavigationWidget.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/NavigationWidget;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "onUpdate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "manager", "Landroid/appwidget/AppWidgetManager;", "ids", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NavigationWidget extends android.appwidget.AppWidgetProvider {
    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(android.content.Context context, android.appwidget.AppWidgetManager manager, int[] ids) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manager, "manager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ids, "ids");
        com.shilapi.xcertplay.NavigationWidgetUpdater.INSTANCE.attach(context);
        manager.updateAppWidget(ids, com.shilapi.xcertplay.NavigationWidgetUpdater.INSTANCE.views(context, com.shilapi.xcertplay.glance.CarPlayGlance.INSTANCE.snapshot()));
    }
}
