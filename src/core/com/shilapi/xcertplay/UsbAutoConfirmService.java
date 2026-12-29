package com.shilapi.xcertplay;

/* JADX INFO: compiled from: UsbAutoConfirmService.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J.\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00072\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00130\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\nj\b\u0012\u0004\u0012\u00020\u0007`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/UsbAutoConfirmService;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "lastClickTime", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastConfirmedWindowId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/lang/Integer;", "usbWindowIds", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "ignoredWindowId", "onAccessibilityEvent", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "event", "Landroid/view/accessibility/AccessibilityEvent;", "onInterrupt", "visit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "depth", "action", "Lkotlin/Function1;", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsbAutoConfirmService extends android.accessibilityservice.AccessibilityService {
    private static final java.lang.String ALERT_ACTIVITY_CLASS = "android.app.Dialog";
    private static final long DEBOUNCE_MILLIS = 800;
    private static final int MAX_TRACKED_USB_WINDOWS = 8;
    private static final java.lang.String TAG = "UsbAutoConfirm";
    private java.lang.Integer ignoredWindowId;
    private java.lang.Integer lastConfirmedWindowId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.UsbAutoConfirmService.Companion INSTANCE = new com.shilapi.xcertplay.UsbAutoConfirmService.Companion(null);
    private static final java.util.Set<java.lang.String> SYSTEM_PACKAGES = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"com.android.systemui", "android"});
    private static final java.util.Set<java.lang.String> USB_ACTIVITIES = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"com.android.systemui.usb.UsbPermissionActivity", "com.android.systemui.usb.UsbConfirmActivity", "com.android.systemui.usb.UsbDialogActivity"});
    private static final java.util.Set<java.lang.String> ALWAYS_USE_VIEW_IDS = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"android:id/alwaysUse", "com.android.systemui:id/always_use", "com.android.systemui:id/always_use_checkbox"});
    private static final java.util.Set<java.lang.String> CONFIRM_LABELS = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"确定", "允许", "OK", "Allow", "Confirm"});
    private static final kotlin.text.Regex USB_DEVICE_WORDS = new kotlin.text.Regex("USB|iPhone|iPad", kotlin.text.RegexOption.IGNORE_CASE);
    private static final java.util.List<android.content.ComponentName> ACCESSIBILITY_SCREENS = kotlin.collections.CollectionsKt.listOf(new android.content.ComponentName[]{new android.content.ComponentName("com.byd.systemsettings", "com.byd.systemsettings.accessibility.AccessibilityMainActivity"), new android.content.ComponentName("com.android.settings", "com.android.settings.Settings$AccessibilitySettingsActivity")});
    private long lastClickTime = -800;
    private final java.util.LinkedHashSet<java.lang.Integer> usbWindowIds = new java.util.LinkedHashSet<>();

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(android.view.accessibility.AccessibilityEvent event) throws java.lang.Throwable {
        java.lang.Object obj;
        if (event == null) {
            return;
        }
        if (event.getEventType() == 32) {
            java.lang.CharSequence className = event.getClassName();
            java.lang.String string = className != null ? className.toString() : null;
            com.shilapi.xcertplay.UsbAutoConfirmService.Companion companion = INSTANCE;
            java.lang.CharSequence packageName = event.getPackageName();
            if (companion.isSystemUsbWindow$common(packageName != null ? packageName.toString() : null, string) && this.usbWindowIds.add(java.lang.Integer.valueOf(event.getWindowId()))) {
                while (this.usbWindowIds.size() > 8) {
                    this.usbWindowIds.remove(java.lang.Integer.valueOf(this.usbWindowIds.iterator().next().intValue()));
                }
                com.shilapi.xcertplay.DiagnosticLog.i(TAG, "System dialog window class=" + string + "; checking its prompt");
            }
        }
        int windowId = event.getWindowId();
        if (!this.usbWindowIds.contains(java.lang.Integer.valueOf(windowId))) {
            return;
        }
        long jUptimeMillis = android.os.SystemClock.uptimeMillis();
        java.lang.Integer num = this.lastConfirmedWindowId;
        if (num != null && num.intValue() == windowId && jUptimeMillis - this.lastClickTime < 800) {
            return;
        }
        try {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            com.shilapi.xcertplay.UsbAutoConfirmService usbAutoConfirmService = this;
            obj = kotlin.Result.constructor-impl(getRootInActiveWindow());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo = (android.view.accessibility.AccessibilityNodeInfo) obj;
        if (accessibilityNodeInfo == null) {
            return;
        }
        try {
            if (accessibilityNodeInfo.getWindowId() == windowId) {
                java.util.Set<java.lang.String> set = SYSTEM_PACKAGES;
                java.lang.CharSequence packageName2 = accessibilityNodeInfo.getPackageName();
                if (kotlin.collections.CollectionsKt.contains(set, packageName2 != null ? packageName2.toString() : null)) {
                    final java.util.ArrayList arrayList = new java.util.ArrayList();
                    visit$default(this, accessibilityNodeInfo, 0, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.UsbAutoConfirmService$$ExternalSyntheticLambda0
                        public final java.lang.Object invoke(java.lang.Object obj2) {
                            return java.lang.Boolean.valueOf(com.shilapi.xcertplay.UsbAutoConfirmService.onAccessibilityEvent$lambda$2(arrayList, (android.view.accessibility.AccessibilityNodeInfo) obj2));
                        }
                    }, 2, null);
                    if (!INSTANCE.isTargetPrompt$common(kotlin.collections.CollectionsKt.joinToString$default(arrayList, " ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null), getApplicationInfo().loadLabel(getPackageManager()).toString())) {
                        java.lang.Integer num2 = this.ignoredWindowId;
                        if (num2 == null || num2.intValue() != windowId) {
                            this.ignoredWindowId = java.lang.Integer.valueOf(windowId);
                            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "System dialog does not ask for DiPlay USB access; left alone");
                        }
                        accessibilityNodeInfo.recycle();
                        return;
                    }
                    visit$default(this, accessibilityNodeInfo, 0, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.UsbAutoConfirmService$$ExternalSyntheticLambda1
                        public final java.lang.Object invoke(java.lang.Object obj2) {
                            return java.lang.Boolean.valueOf(com.shilapi.xcertplay.UsbAutoConfirmService.onAccessibilityEvent$lambda$3((android.view.accessibility.AccessibilityNodeInfo) obj2));
                        }
                    }, 2, null);
                    try {
                        if (visit$default(this, accessibilityNodeInfo, 0, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.UsbAutoConfirmService$$ExternalSyntheticLambda2
                            public final java.lang.Object invoke(java.lang.Object obj2) {
                                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.UsbAutoConfirmService.onAccessibilityEvent$lambda$4((android.view.accessibility.AccessibilityNodeInfo) obj2));
                            }
                        }, 2, null)) {
                            this.lastClickTime = jUptimeMillis;
                            this.lastConfirmedWindowId = java.lang.Integer.valueOf(windowId);
                            this.usbWindowIds.remove(java.lang.Integer.valueOf(windowId));
                            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "Successfully auto-confirmed DiPlay USB permission dialog");
                        }
                        accessibilityNodeInfo.recycle();
                        return;
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        accessibilityNodeInfo.recycle();
                        throw th;
                    }
                }
            }
            accessibilityNodeInfo.recycle();
        } catch (java.lang.Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onAccessibilityEvent$lambda$2(java.util.List list, android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        java.lang.String string;
        java.lang.String string2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "node");
        java.lang.CharSequence text = accessibilityNodeInfo.getText();
        if (text != null && (string2 = text.toString()) != null) {
            list.add(string2);
        }
        java.lang.CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null || (string = contentDescription.toString()) == null) {
            return false;
        }
        list.add(string);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onAccessibilityEvent$lambda$3(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "node");
        if (!accessibilityNodeInfo.isCheckable() || accessibilityNodeInfo.isChecked() || !accessibilityNodeInfo.isEnabled()) {
            return false;
        }
        com.shilapi.xcertplay.UsbAutoConfirmService.Companion companion = INSTANCE;
        java.lang.String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        java.lang.CharSequence className = accessibilityNodeInfo.getClassName();
        return companion.isAlwaysUseCheckbox$common(viewIdResourceName, className != null ? className.toString() : null) && accessibilityNodeInfo.performAction(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onAccessibilityEvent$lambda$4(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        java.lang.String string;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "node");
        java.lang.CharSequence text = accessibilityNodeInfo.getText();
        java.lang.String string2 = (text == null || (string = text.toString()) == null) ? null : kotlin.text.StringsKt.trim(string).toString();
        if (accessibilityNodeInfo.isEnabled() && accessibilityNodeInfo.isClickable()) {
            return (kotlin.jvm.internal.Intrinsics.areEqual(accessibilityNodeInfo.getViewIdResourceName(), "android:id/button1") || kotlin.collections.CollectionsKt.contains(CONFIRM_LABELS, string2)) && accessibilityNodeInfo.performAction(16);
        }
        return false;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        this.usbWindowIds.clear();
    }

    static /* synthetic */ boolean visit$default(com.shilapi.xcertplay.UsbAutoConfirmService usbAutoConfirmService, android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, int i, kotlin.jvm.functions.Function1 function1, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return usbAutoConfirmService.visit(accessibilityNodeInfo, i, function1);
    }

    private final boolean visit(android.view.accessibility.AccessibilityNodeInfo node, int depth, kotlin.jvm.functions.Function1<? super android.view.accessibility.AccessibilityNodeInfo, java.lang.Boolean> action) {
        java.lang.Object obj;
        if (depth > 32) {
            return false;
        }
        if (((java.lang.Boolean) action.invoke(node)).booleanValue()) {
            return true;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.UsbAutoConfirmService usbAutoConfirmService = this;
                obj = kotlin.Result.constructor-impl(node.getChild(i));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo = (android.view.accessibility.AccessibilityNodeInfo) obj;
            if (accessibilityNodeInfo != null) {
                try {
                    if (visit(accessibilityNodeInfo, depth + 1, action)) {
                        return true;
                    }
                    accessibilityNodeInfo.recycle();
                } finally {
                    accessibilityNodeInfo.recycle();
                }
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: UsbAutoConfirmService.kt */
    @kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u0016J!\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u0019J\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001dJ\u000e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010$\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/UsbAutoConfirmService$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEBOUNCE_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_TRACKED_USB_WINDOWS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SYSTEM_PACKAGES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "USB_ACTIVITIES", "ALWAYS_USE_VIEW_IDS", "ALERT_ACTIVITY_CLASS", "CONFIRM_LABELS", "USB_DEVICE_WORDS", "Lkotlin/text/Regex;", "isSystemUsbWindow", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pkg", "className", "isSystemUsbWindow$common", "isAlwaysUseCheckbox", "viewIdResourceName", "isAlwaysUseCheckbox$common", "isTargetPrompt", "text", "appLabel", "isTargetPrompt$common", "isEnabled", "context", "Landroid/content/Context;", "ACCESSIBILITY_SCREENS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/content/ComponentName;", "openSettings", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isSystemUsbWindow$common(java.lang.String pkg, java.lang.String className) {
            if (kotlin.collections.CollectionsKt.contains(com.shilapi.xcertplay.UsbAutoConfirmService.SYSTEM_PACKAGES, pkg)) {
                return kotlin.collections.CollectionsKt.contains(com.shilapi.xcertplay.UsbAutoConfirmService.USB_ACTIVITIES, className) || kotlin.jvm.internal.Intrinsics.areEqual(className, com.shilapi.xcertplay.UsbAutoConfirmService.ALERT_ACTIVITY_CLASS);
            }
            return false;
        }

        public final boolean isAlwaysUseCheckbox$common(java.lang.String viewIdResourceName, java.lang.String className) {
            return kotlin.collections.CollectionsKt.contains(com.shilapi.xcertplay.UsbAutoConfirmService.ALWAYS_USE_VIEW_IDS, viewIdResourceName) || kotlin.jvm.internal.Intrinsics.areEqual(className, "android.widget.CheckBox");
        }

        public final boolean isTargetPrompt$common(java.lang.String text, java.lang.String appLabel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appLabel, "appLabel");
            if (kotlin.text.StringsKt.isBlank(appLabel)) {
                return false;
            }
            java.lang.String strEscape = kotlin.text.Regex.Companion.escape(appLabel);
            java.lang.StringBuilder sb = new java.lang.StringBuilder("(?<![A-Za-z0-9_])");
            sb.append(strEscape);
            sb.append("(?![A-Za-z0-9_])");
            java.lang.String str = text;
            return new kotlin.text.Regex(sb.toString(), kotlin.text.RegexOption.IGNORE_CASE).containsMatchIn(str) && com.shilapi.xcertplay.UsbAutoConfirmService.USB_DEVICE_WORDS.containsMatchIn(str);
        }

        public final boolean isEnabled(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            java.lang.String string = android.provider.Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
            if (string == null) {
                return false;
            }
            android.text.TextUtils.SimpleStringSplitter simpleStringSplitter = new android.text.TextUtils.SimpleStringSplitter(':');
            simpleStringSplitter.setString(string);
            java.lang.String strFlattenToString = new android.content.ComponentName(context, (java.lang.Class<?>) com.shilapi.xcertplay.UsbAutoConfirmService.class).flattenToString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strFlattenToString, "flattenToString(...)");
            java.lang.String strFlattenToShortString = new android.content.ComponentName(context, (java.lang.Class<?>) com.shilapi.xcertplay.UsbAutoConfirmService.class).flattenToShortString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strFlattenToShortString, "flattenToShortString(...)");
            while (simpleStringSplitter.hasNext()) {
                java.lang.String next = simpleStringSplitter.next();
                if (kotlin.text.StringsKt.equals(next, strFlattenToString, true) || kotlin.text.StringsKt.equals(next, strFlattenToShortString, true)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean fpEnterPrefs(android.content.Context context) {
            java.lang.Object obj;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(new android.content.Intent("android.settings.ACCESSIBILITY_SETTINGS"));
            java.util.List list = com.shilapi.xcertplay.UsbAutoConfirmService.ACCESSIBILITY_SCREENS;
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list, 10));
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                android.content.Intent component = new android.content.Intent().setComponent((android.content.ComponentName) it.next());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(component, "setComponent(...)");
                arrayList.add(component);
            }
            java.util.List<android.content.Intent> listPlus = kotlin.collections.CollectionsKt.plus(listListOf, arrayList);
            if ((listPlus instanceof java.util.Collection) && listPlus.isEmpty()) {
                return false;
            }
            for (android.content.Intent intent : listPlus) {
                com.shilapi.xcertplay.UsbAutoConfirmService.Companion companion = com.shilapi.xcertplay.UsbAutoConfirmService.INSTANCE;
                try {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    context.startActivity(intent.addFlags(268435456));
                    obj = kotlin.Result.constructor-impl(true);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = false;
                }
                if (((java.lang.Boolean) obj).booleanValue()) {
                    return true;
                }
            }
            return false;
        }
    }
}
