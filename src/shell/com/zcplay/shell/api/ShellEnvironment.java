package com.zcplay.shell.api;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ShellEnvironment.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J0\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000b2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aH&J6\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000b2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aH&J6\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000b2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aH&JN\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u00072\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001a2\"\b\u0002\u0010#\u001a\u001c\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001e\u0012\u0004\u0012\u00020%\u0018\u00010$H&J\u001c\u0010&\u001a\u00020%2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020%0\u001aH&J\u001c\u0010)\u001a\u00020%2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020%0\u001aH&J2\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020.2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aH&J\u0010\u0010/\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u000bH&J\u0010\u00100\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u000bH&J\u000e\u00101\u001a\b\u0012\u0004\u0012\u0002020\u001eH&J\u0012\u00103\u001a\u0004\u0018\u00010\u001b2\u0006\u0010,\u001a\u00020\u000bH&J\b\u00104\u001a\u00020%H&J\u0010\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020\u000bH&J\b\u00107\u001a\u00020%H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u00068À\u0006\u0003"}, d2 = {"Lcom/zcplay/shell/api/ShellEnvironment;", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "shellApiVersion", "", "getShellApiVersion", "()I", "shellVersionName", "", "getShellVersionName", "()Ljava/lang/String;", "shellVersionCode", "getShellVersionCode", "runtimeRootDir", "Ljava/io/File;", "getRuntimeRootDir", "()Ljava/io/File;", "installPackage", "Lcom/zcplay/shell/api/ModuleInstallResult;", "stream", "Ljava/io/InputStream;", "sourceLabel", "licenseChecker", "Lkotlin/Function1;", "Lcom/zcplay/shell/api/ModuleDescriptor;", "", "installBundle", "", "installAnyPackage", "startLanTransferServer", "Lcom/zcplay/shell/api/LanTransferHandle;", "preferredPort", "onTransferCompleted", "Lkotlin/Function2;", "", "addInstallListener", "listener", "Lcom/zcplay/shell/api/ModuleInstallResult$Installed;", "removeInstallListener", "loadModule", "Lcom/zcplay/shell/api/LoadedModuleHandle;", "moduleId", "parentClassLoader", "Ljava/lang/ClassLoader;", "rollbackModule", "removeModule", "listModuleStatuses", "Lcom/zcplay/shell/api/ModuleSlotStatus;", "activeDescriptor", "markRuntimeHealthy", "openSafeMode", "reason", "requestProcessRestart", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ShellEnvironment {
    ModuleDescriptor activeDescriptor(String moduleId);

    void addInstallListener(Function1<? super ModuleInstallResult.Installed, Unit> listener);

    Application getApplication();

    File getRuntimeRootDir();

    int getShellApiVersion();

    int getShellVersionCode();

    String getShellVersionName();

    List<ModuleInstallResult> installAnyPackage(InputStream stream, String sourceLabel, Function1<? super ModuleDescriptor, Boolean> licenseChecker);

    List<ModuleInstallResult> installBundle(InputStream stream, String sourceLabel, Function1<? super ModuleDescriptor, Boolean> licenseChecker);

    ModuleInstallResult installPackage(InputStream stream, String sourceLabel, Function1<? super ModuleDescriptor, Boolean> licenseChecker);

    List<ModuleSlotStatus> listModuleStatuses();

    LoadedModuleHandle loadModule(String moduleId, ClassLoader parentClassLoader, Function1<? super ModuleDescriptor, Boolean> licenseChecker);

    void markRuntimeHealthy();

    void openSafeMode(String reason);

    void removeInstallListener(Function1<? super ModuleInstallResult.Installed, Unit> listener);

    boolean removeModule(String moduleId);

    void requestProcessRestart();

    boolean rollbackModule(String moduleId);

    LanTransferHandle startLanTransferServer(int preferredPort, Function1<? super ModuleDescriptor, Boolean> licenseChecker, Function2<? super String, ? super List<? extends ModuleInstallResult>, Unit> onTransferCompleted);

    /* JADX INFO: compiled from: ShellEnvironment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ModuleInstallResult installPackage$default(ShellEnvironment shellEnvironment, InputStream inputStream, String str, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: installPackage");
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return shellEnvironment.installPackage(inputStream, str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ List installBundle$default(ShellEnvironment shellEnvironment, InputStream inputStream, String str, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: installBundle");
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return shellEnvironment.installBundle(inputStream, str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ List installAnyPackage$default(ShellEnvironment shellEnvironment, InputStream inputStream, String str, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: installAnyPackage");
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return shellEnvironment.installAnyPackage(inputStream, str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ LanTransferHandle startLanTransferServer$default(ShellEnvironment shellEnvironment, int i, Function1 function1, Function2 function2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLanTransferServer");
        }
        if ((i2 & 1) != 0) {
            i = 18765;
        }
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        if ((i2 & 4) != 0) {
            function2 = null;
        }
        return shellEnvironment.startLanTransferServer(i, function1, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ LoadedModuleHandle loadModule$default(ShellEnvironment shellEnvironment, String str, ClassLoader classLoader, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadModule");
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return shellEnvironment.loadModule(str, classLoader, function1);
    }
}
