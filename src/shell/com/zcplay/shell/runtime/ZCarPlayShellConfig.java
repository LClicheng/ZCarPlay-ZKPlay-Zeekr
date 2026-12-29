package com.zcplay.shell.runtime;

import android.content.pm.ApplicationInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: ZCarPlayShellConfig.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zcplay/shell/runtime/ZCarPlayShellConfig;", "", "<init>", "()V", "CORE_MODULE_ID", "", "BUNDLED_FOUNDATION_ASSET_PATH", "BUNDLED_CORE_ASSET_PATH", "BUNDLED_EXTENSIONS_ASSET_PREFIX", "META_ALLOW_BUNDLED_EXTENSIONS", "DEFAULT_HUB_BASE_URL", "DEFAULT_CHANNEL", "PRIMARY_ROOT_PUBLIC_KEY_SPKI_B64", "BACKUP_ROOT_PUBLIC_KEY_SPKI_B64", "createPinnedVerifier", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier;", "allowBundledExtensions", "", "aInfo", "Landroid/content/pm/ApplicationInfo;", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZCarPlayShellConfig {
    public static final String BACKUP_ROOT_PUBLIC_KEY_SPKI_B64 = "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAENHemSQSSICcRxYqbhXi6Sbb74O/vlmHuZcTubQ5LCu1nk3GekbNYEp99b5uzhJdiBzDrXf5go8X4cyJlhf6HKg==";
    public static final String BUNDLED_CORE_ASSET_PATH = "assets/bootstrap/zcplay-core.zkmod";
    public static final String BUNDLED_EXTENSIONS_ASSET_PREFIX = "assets/bootstrap/extensions/";
    public static final String BUNDLED_FOUNDATION_ASSET_PATH = "assets/bootstrap/zcplay-base.zkbundle";
    public static final String CORE_MODULE_ID = "zcplay-core";
    public static final String DEFAULT_CHANNEL = "stable";
    public static final String DEFAULT_HUB_BASE_URL = "https://offline.invalid";
    public static final ZCarPlayShellConfig INSTANCE = new ZCarPlayShellConfig();
    public static final String META_ALLOW_BUNDLED_EXTENSIONS = "zcplay.allow_bundled_extensions";
    public static final String PRIMARY_ROOT_PUBLIC_KEY_SPKI_B64 = "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAElHyfJKCznkN5XSusOJ2NEHfkrMqtGRdvFu+G4atLNZZFtPzzW24T7fEl6yUbaLKE+kvEhAJKFCXt4qpuwNDlkA==";

    public final boolean allowBundledExtensions(ApplicationInfo aInfo) {
        return true;
    }

    private ZCarPlayShellConfig() {
    }

    public final ZkModSignatureVerifier createPinnedVerifier() {
        return ZkModSignatureVerifier.Companion.fromBase64RootKeys$default(ZkModSignatureVerifier.INSTANCE, PRIMARY_ROOT_PUBLIC_KEY_SPKI_B64, BACKUP_ROOT_PUBLIC_KEY_SPKI_B64, null, 4, null);
    }
}
