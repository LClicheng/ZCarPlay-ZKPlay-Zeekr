package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AppLocale.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bJ\u0015\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001eJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010#\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0005J\u0012\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010!\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/shilapi/xcertplay/AppLocale;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "SYSTEM", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ENGLISH", "SIMPLIFIED_CHINESE", "TRADITIONAL_CHINESE", "ARABIC", "RUSSIAN", "SPANISH", "UKRAINIAN", "JAPANESE", "KOREAN", "ITALIAN", "TURKISH", "GERMAN", "ALL", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getALL", "()Ljava/util/List;", "PREFS", "KEY_LANGUAGE", "KEY_MIGRATED", "preference", "context", "Landroid/content/Context;", "usesGerman", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "usesGerman$common", "save", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "language", "wrap", "enforce", "showPicker", "activity", "Landroid/app/Activity;", "displayName", "locale", "Ljava/util/Locale;", "Api33LocaleManager", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AppLocale {
    private static final java.lang.String KEY_LANGUAGE = "app_language";
    private static final java.lang.String KEY_MIGRATED = "app_language_platform_migrated";
    private static final java.lang.String PREFS = "diplay";
    public static final com.shilapi.xcertplay.AppLocale INSTANCE = new com.shilapi.xcertplay.AppLocale();
    public static final java.lang.String SYSTEM = "system";
    public static final java.lang.String ENGLISH = "en";
    public static final java.lang.String SIMPLIFIED_CHINESE = "zh";
    public static final java.lang.String TRADITIONAL_CHINESE = "zh-TW";
    public static final java.lang.String ARABIC = "ar";
    public static final java.lang.String RUSSIAN = "ru";
    public static final java.lang.String SPANISH = "es";
    public static final java.lang.String UKRAINIAN = "uk";
    public static final java.lang.String JAPANESE = "ja";
    public static final java.lang.String KOREAN = "ko";
    public static final java.lang.String ITALIAN = "it";
    public static final java.lang.String TURKISH = "tr";
    public static final java.lang.String GERMAN = "de";
    private static final java.util.List<java.lang.String> ALL = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{SYSTEM, ENGLISH, SIMPLIFIED_CHINESE, TRADITIONAL_CHINESE, ARABIC, RUSSIAN, SPANISH, UKRAINIAN, JAPANESE, KOREAN, ITALIAN, TURKISH, GERMAN});

    private AppLocale() {
    }

    public final java.util.List<java.lang.String> fpFetchEvery() {
        return ALL;
    }

    /* JADX INFO: compiled from: AppLocale.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/AppLocale$Api33LocaleManager;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "getApplicationLocales", "Landroid/os/LocaleList;", "context", "Landroid/content/Context;", "setApplicationLocales", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "locales", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Api33LocaleManager {
        public static final com.shilapi.xcertplay.AppLocale.Api33LocaleManager INSTANCE = new com.shilapi.xcertplay.AppLocale.Api33LocaleManager();

        private Api33LocaleManager() {
        }

        public final android.os.LocaleList getApplicationLocales(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            android.os.LocaleList applicationLocales = ((android.app.LocaleManager) context.getSystemService(android.app.LocaleManager.class)).getApplicationLocales();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationLocales, "getApplicationLocales(...)");
            return applicationLocales;
        }

        public final void setApplicationLocales(android.content.Context context, android.os.LocaleList locales) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locales, "locales");
            ((android.app.LocaleManager) context.getSystemService(android.app.LocaleManager.class)).setApplicationLocales(locales);
        }
    }

    public final java.lang.String preference(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            android.os.LocaleList applicationLocales = com.shilapi.xcertplay.AppLocale.Api33LocaleManager.INSTANCE.getApplicationLocales(context);
            if (applicationLocales.isEmpty()) {
                return SYSTEM;
            }
            java.util.Locale locale = applicationLocales.get(0);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(locale.getLanguage(), SIMPLIFIED_CHINESE)) {
                java.lang.String language = locale.getLanguage();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
                return language;
            }
            java.lang.String script = locale.getScript();
            if (kotlin.jvm.internal.Intrinsics.areEqual(script, "Hant")) {
                return TRADITIONAL_CHINESE;
            }
            return (!kotlin.jvm.internal.Intrinsics.areEqual(script, "Hans") && kotlin.collections.SetsKt.setOf(new java.lang.String[]{"TW", "HK", "MO"}).contains(locale.getCountry())) ? TRADITIONAL_CHINESE : SIMPLIFIED_CHINESE;
        }
        java.lang.String string = context.getSharedPreferences(PREFS, 0).getString(KEY_LANGUAGE, SYSTEM);
        if (string != null) {
            if (!ALL.contains(string)) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return SYSTEM;
    }

    public final boolean usesGerman$common(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String strPreference = preference(context);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(strPreference, SYSTEM)) {
            return kotlin.jvm.internal.Intrinsics.areEqual(strPreference, GERMAN);
        }
        java.util.Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        return kotlin.jvm.internal.Intrinsics.areEqual(locale != null ? locale.getLanguage() : null, GERMAN);
    }

    public final void save(android.content.Context context, java.lang.String language) {
        android.os.LocaleList emptyLocaleList;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(language, "language");
        if (!ALL.contains(language)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            com.shilapi.xcertplay.AppLocale.Api33LocaleManager api33LocaleManager = com.shilapi.xcertplay.AppLocale.Api33LocaleManager.INSTANCE;
            java.util.Locale locale = locale(language);
            if (locale != null) {
                emptyLocaleList = new android.os.LocaleList(locale);
            } else {
                emptyLocaleList = android.os.LocaleList.getEmptyLocaleList();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(emptyLocaleList, "getEmptyLocaleList(...)");
            }
            api33LocaleManager.setApplicationLocales(context, emptyLocaleList);
            context.getSharedPreferences(PREFS, 0).edit().putBoolean(KEY_MIGRATED, true).remove(KEY_LANGUAGE).apply();
            return;
        }
        context.getSharedPreferences(PREFS, 0).edit().putString(KEY_LANGUAGE, language).apply();
    }

    public final android.content.Context wrap(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
            if (!sharedPreferences.getBoolean(KEY_MIGRATED, false)) {
                java.lang.String str = SYSTEM;
                java.lang.String string = sharedPreferences.getString(KEY_LANGUAGE, SYSTEM);
                if (string != null) {
                    str = string;
                }
                java.util.Locale locale = locale(str);
                if (com.shilapi.xcertplay.AppLocale.Api33LocaleManager.INSTANCE.getApplicationLocales(context).isEmpty() && locale != null) {
                    com.shilapi.xcertplay.AppLocale.Api33LocaleManager.INSTANCE.setApplicationLocales(context, new android.os.LocaleList(locale));
                }
                sharedPreferences.edit().putBoolean(KEY_MIGRATED, true).remove(KEY_LANGUAGE).apply();
                return context;
            }
        } else {
            java.util.Locale locale2 = locale(preference(context));
            if (locale2 != null) {
                android.content.res.Configuration configuration = new android.content.res.Configuration(context.getResources().getConfiguration());
                configuration.setLocale(locale2);
                configuration.setLayoutDirection(locale2);
                android.content.Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(contextCreateConfigurationContext, "createConfigurationContext(...)");
                return contextCreateConfigurationContext;
            }
        }
        return context;
    }

    public final boolean fpOpEnforce(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            return false;
        }
        java.util.Locale locale = locale(preference(context));
        if (locale == null) {
            locale = android.content.res.Resources.getSystem().getConfiguration().getLocales().get(0);
        }
        android.content.res.Resources resources = context.getResources();
        if (kotlin.jvm.internal.Intrinsics.areEqual(resources.getConfiguration().getLocales().get(0), locale)) {
            return false;
        }
        android.content.res.Configuration configuration = new android.content.res.Configuration(resources.getConfiguration());
        configuration.setLocale(locale);
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return true;
    }

    public final void fpPresentPicker(final android.app.Activity activity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        final kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
        java.util.List<java.lang.String> list = ALL;
        android.app.Activity activity2 = activity;
        intRef.element = kotlin.ranges.RangesKt.coerceAtLeast(list.indexOf(preference(activity2)), 0);
        android.app.AlertDialog.Builder title = com.shilapi.xcertplay.AppDialogsKt.appDialogBuilder(activity2).setTitle(com.shilapi.xcertplay.host.R.string.language_app_language);
        java.util.List<java.lang.String> list2 = list;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
        java.util.Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.displayName(activity2, (java.lang.String) it.next()));
        }
        title.setSingleChoiceItems((java.lang.CharSequence[]) arrayList.toArray(new java.lang.String[0]), intRef.element, new android.content.DialogInterface.OnClickListener() { // from class: com.shilapi.xcertplay.AppLocale$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                intRef.element = i;
            }
        }).setPositiveButton(com.shilapi.xcertplay.host.R.string.language_apply, new android.content.DialogInterface.OnClickListener() { // from class: com.shilapi.xcertplay.AppLocale$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.shilapi.xcertplay.AppLocale.showPicker$lambda$6(intRef, activity, dialogInterface, i);
            }
        }).setNegativeButton(com.shilapi.xcertplay.host.R.string.common_cancel, (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPicker$lambda$6(kotlin.jvm.internal.Ref.IntRef intRef, android.app.Activity activity, android.content.DialogInterface dialogInterface, int i) {
        com.shilapi.xcertplay.AppLocale appLocale = INSTANCE;
        java.lang.String str = ALL.get(intRef.element);
        android.app.Activity activity2 = activity;
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, appLocale.preference(activity2))) {
            return;
        }
        appLocale.save(activity2, str);
        if (android.os.Build.VERSION.SDK_INT < 33) {
            activity.recreate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd A[RETURN] */
    public final java.lang.String displayName(android.content.Context context, java.lang.String language) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(language, "language");
        switch (language) {
            case "system":
                java.lang.String string = context.getString(com.shilapi.xcertplay.host.R.string.language_system_default);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case "ar":
                return "العربية";
            case "de":
                return "Deutsch";
            case "en":
                return "English";
            case "es":
                return "Español";
            case "it":
                return "Italiano";
            case "ja":
                return "日本語";
            case "ko":
                return "한국어";
            case "ru":
                return "Русский";
            case "tr":
                return "Türkçe";
            case "uk":
                return "Українська";
            case "zh":
                return "简体中文";
            case "zh-TW":
                return "繁體中文";
            default:
                if (language.equals(SYSTEM)) {
                    java.lang.String string2 = context.getString(com.shilapi.xcertplay.host.R.string.language_system_default);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
                return language;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final java.util.Locale locale(java.lang.String language) {
        switch (language.hashCode()) {
            case 3121:
                if (language.equals(ARABIC)) {
                    return new java.util.Locale(ARABIC);
                }
                return null;
            case 3201:
                if (language.equals(GERMAN)) {
                    return java.util.Locale.GERMAN;
                }
                return null;
            case 3241:
                if (language.equals(ENGLISH)) {
                    return java.util.Locale.ENGLISH;
                }
                return null;
            case 3246:
                if (language.equals(SPANISH)) {
                    return new java.util.Locale(SPANISH);
                }
                return null;
            case 3371:
                if (language.equals(ITALIAN)) {
                    return java.util.Locale.ITALIAN;
                }
                return null;
            case 3383:
                if (language.equals(JAPANESE)) {
                    return java.util.Locale.JAPANESE;
                }
                return null;
            case 3428:
                if (language.equals(KOREAN)) {
                    return java.util.Locale.KOREAN;
                }
                return null;
            case 3651:
                if (language.equals(RUSSIAN)) {
                    return new java.util.Locale(RUSSIAN);
                }
                return null;
            case 3710:
                if (language.equals(TURKISH)) {
                    return new java.util.Locale(TURKISH);
                }
                return null;
            case 3734:
                if (language.equals(UKRAINIAN)) {
                    return new java.util.Locale(UKRAINIAN);
                }
                return null;
            case 3886:
                if (language.equals(SIMPLIFIED_CHINESE)) {
                    return java.util.Locale.SIMPLIFIED_CHINESE;
                }
                return null;
            case 115813762:
                if (language.equals(TRADITIONAL_CHINESE)) {
                    return java.util.Locale.TRADITIONAL_CHINESE;
                }
                return null;
            default:
                return null;
        }
    }
}
