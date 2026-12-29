package com.zcplay.shell.runtime;

import android.app.Application;
import android.content.Intent;
import android.os.Process;
import androidx.media3.common.MimeTypes;
import com.zcplay.shell.api.KernelEntry;
import com.zcplay.shell.api.LanTransferHandle;
import com.zcplay.shell.api.LanTransferSessionInfo;
import com.zcplay.shell.api.LoadedModuleHandle;
import com.zcplay.shell.api.ModuleDescriptor;
import com.zcplay.shell.api.ModuleInstallResult;
import com.zcplay.shell.api.ModuleReloadMode;
import com.zcplay.shell.api.ModuleSlotStatus;
import com.zcplay.shell.api.ShellEnvironment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModuleBootLoader.kt */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \\2\u00020\u0001:\u0001\\BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u00100\u001a\u0004\u0018\u00010\"J\u001c\u00101\u001a\u00020/2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-H\u0016J\u001c\u00103\u001a\u00020/2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-H\u0016JH\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00072\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\r\u0018\u00010-2 \u00109\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;\u0012\u0004\u0012\u00020/\u0018\u00010:H\u0016J\u001a\u0010=\u001a\u0004\u0018\u00010\"2\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010?J4\u0010@\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00052\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\r\u0018\u00010-H\u0016J.\u0010D\u001a\u00020<2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00052\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\r\u0018\u00010-H\u0016J4\u0010E\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00052\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\r\u0018\u00010-H\u0016J0\u0010F\u001a\u0004\u0018\u00010$2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020I2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\r\u0018\u00010-H\u0016J\u0010\u0010J\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u0005H\u0016J\u0010\u0010K\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u0005H\u0016J\u000e\u0010L\u001a\b\u0012\u0004\u0012\u00020M0;H\u0016J\u0012\u0010N\u001a\u0004\u0018\u0001082\u0006\u0010G\u001a\u00020\u0005H\u0016J\b\u0010O\u001a\u00020/H\u0016J\u0010\u0010P\u001a\u00020/2\u0006\u0010Q\u001a\u00020\u0005H\u0016J\b\u0010R\u001a\u00020/H\u0016J\n\u0010S\u001a\u0004\u0018\u00010\"H\u0002J.\u0010T\u001a\u00020<2\u0006\u0010U\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u00052\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\r\u0018\u00010-H\u0002J4\u0010V\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010U\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u00052\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\r\u0018\u00010-H\u0002J\b\u0010W\u001a\u00020/H\u0002J\b\u0010X\u001a\u00020/H\u0002J\b\u0010Y\u001a\u00020/H\u0002J\b\u0010Z\u001a\u00020/H\u0002J\u0012\u0010[\u001a\u0004\u0018\u00010\u000b2\u0006\u0010A\u001a\u00020BH\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\n (*\u0004\u0018\u00010'0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-0,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/zcplay/shell/runtime/ModuleBootLoader;", "Lcom/zcplay/shell/api/ShellEnvironment;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "shellVersionName", "", "shellVersionCode", "", "signatureVerifier", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier;", "runtimeRootDir", "Ljava/io/File;", "allowUnsignedForDev", "", "healthyConfirmDelayMs", "", "<init>", "(Landroid/app/Application;Ljava/lang/String;ILcom/zcplay/shell/runtime/ZkModSignatureVerifier;Ljava/io/File;ZJ)V", "getApplication", "()Landroid/app/Application;", "getShellVersionName", "()Ljava/lang/String;", "getShellVersionCode", "()I", "getRuntimeRootDir", "()Ljava/io/File;", "shellApiVersion", "getShellApiVersion", "slotStore", "Lcom/zcplay/shell/runtime/AtomicSlotStore;", "getSlotStore", "()Lcom/zcplay/shell/runtime/AtomicSlotStore;", "tempDir", "kernel", "Lcom/zcplay/shell/api/KernelEntry;", "kernelHandle", "Lcom/zcplay/shell/api/LoadedModuleHandle;", "healthyMarked", "watchdogExecutor", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "healthyFuture", "Ljava/util/concurrent/ScheduledFuture;", "installListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function1;", "Lcom/zcplay/shell/api/ModuleInstallResult$Installed;", "", "activeKernel", "addInstallListener", "listener", "removeInstallListener", "startLanTransferServer", "Lcom/zcplay/shell/api/LanTransferHandle;", "preferredPort", "licenseChecker", "Lcom/zcplay/shell/api/ModuleDescriptor;", "onTransferCompleted", "Lkotlin/Function2;", "", "Lcom/zcplay/shell/api/ModuleInstallResult;", "bootKernel", "fallbackBuiltInKernelFactory", "Lkotlin/Function0;", "installAnyPackage", "stream", "Ljava/io/InputStream;", "sourceLabel", "installPackage", "installBundle", "loadModule", "moduleId", "parentClassLoader", "Ljava/lang/ClassLoader;", "rollbackModule", "removeModule", "listModuleStatuses", "Lcom/zcplay/shell/api/ModuleSlotStatus;", "activeDescriptor", "markRuntimeHealthy", "openSafeMode", "reason", "requestProcessRestart", "tryBootDynamicKernel", "installModuleFile", "file", "installBundleFile", "seedBuiltInBaselineAssetsIfPresent", "installCrashWatchdog", "scheduleHealthyConfirmation", "ensureTempDir", "copyStreamToTempFile", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModuleBootLoader implements ShellEnvironment {
    public static final String BASELINE_ASSETS_DIR = "baseline";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String KERNEL_MODULE_ID = "zk-kernel";
    private static volatile ModuleBootLoader current;
    private final boolean allowUnsignedForDev;
    private final Application application;
    private final long healthyConfirmDelayMs;
    private ScheduledFuture<?> healthyFuture;
    private volatile boolean healthyMarked;
    private final CopyOnWriteArrayList<Function1<ModuleInstallResult.Installed, Unit>> installListeners;
    private volatile KernelEntry kernel;
    private volatile LoadedModuleHandle kernelHandle;
    private final File runtimeRootDir;
    private final int shellApiVersion;
    private final int shellVersionCode;
    private final String shellVersionName;
    private final ZkModSignatureVerifier signatureVerifier;
    private final AtomicSlotStore slotStore;
    private final File tempDir;
    private final ScheduledExecutorService watchdogExecutor;

    public ModuleBootLoader(Application application, String shellVersionName, int i, ZkModSignatureVerifier signatureVerifier, File runtimeRootDir, boolean z, long j) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(shellVersionName, "shellVersionName");
        Intrinsics.checkNotNullParameter(signatureVerifier, "signatureVerifier");
        Intrinsics.checkNotNullParameter(runtimeRootDir, "runtimeRootDir");
        this.application = application;
        this.shellVersionName = shellVersionName;
        this.shellVersionCode = i;
        this.signatureVerifier = signatureVerifier;
        this.runtimeRootDir = runtimeRootDir;
        this.allowUnsignedForDev = z;
        this.healthyConfirmDelayMs = j;
        this.shellApiVersion = 2;
        this.slotStore = new AtomicSlotStore(getRuntimeRootDir());
        this.tempDir = new File(getRuntimeRootDir(), "tmp");
        this.watchdogExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.zcplay.shell.runtime.ModuleBootLoader$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ModuleBootLoader.watchdogExecutor$lambda$1(runnable);
            }
        });
        this.installListeners = new CopyOnWriteArrayList<>();
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public Application getApplication() {
        return this.application;
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public String getShellVersionName() {
        return this.shellVersionName;
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public int getShellVersionCode() {
        return this.shellVersionCode;
    }

    public /* synthetic */ ModuleBootLoader(Application application, String str, int i, ZkModSignatureVerifier zkModSignatureVerifier, File file, boolean z, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, str, i, zkModSignatureVerifier, (i2 & 16) != 0 ? new File(application.getNoBackupFilesDir(), "zcplay_runtime") : file, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? 15000L : j);
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public File getRuntimeRootDir() {
        return this.runtimeRootDir;
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public int getShellApiVersion() {
        return this.shellApiVersion;
    }

    public final AtomicSlotStore getSlotStore() {
        return this.slotStore;
    }

    static final Thread watchdogExecutor$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "ZCarPlay-ShellWatchdog");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: activeKernel, reason: from getter */
    public final KernelEntry getKernel() {
        return this.kernel;
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public void addInstallListener(Function1<? super ModuleInstallResult.Installed, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.installListeners.add(listener);
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public void removeInstallListener(Function1<? super ModuleInstallResult.Installed, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.installListeners.remove(listener);
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public LanTransferHandle startLanTransferServer(int preferredPort, final Function1<? super ModuleDescriptor, Boolean> licenseChecker, final Function2<? super String, ? super List<? extends ModuleInstallResult>, Unit> onTransferCompleted) throws UnknownHostException {
        LanModuleTransferServer lanModuleTransferServer = new LanModuleTransferServer(new Function3() { // from class: com.zcplay.shell.runtime.ModuleBootLoader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ModuleBootLoader.startLanTransferServer$lambda$2(this.f$0, licenseChecker, onTransferCompleted, (InputStream) obj, (String) obj2, (String) obj3);
            }
        }, new Function0() { // from class: com.zcplay.shell.runtime.ModuleBootLoader$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.listModuleStatuses();
            }
        }, new Function1() { // from class: com.zcplay.shell.runtime.ModuleBootLoader$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ModuleBootLoader.startLanTransferServer$lambda$4(this.f$0, (String) obj));
            }
        }, null, preferredPort, 0L, 40, null);
        LanModuleTransferServer.SessionInfo sessionInfoStart = lanModuleTransferServer.start();
        return new LanTransferHandle(new LanTransferSessionInfo(sessionInfoStart.getPort(), sessionInfoStart.getPairingCode(), sessionInfoStart.getSessionToken(), sessionInfoStart.getBaseUrls(), sessionInfoStart.getQrDirectUrl(), sessionInfoStart.getExpiresAtMs()), lanModuleTransferServer) { // from class: com.zcplay.shell.runtime.ModuleBootLoader.startLanTransferServer.1
            final /* synthetic */ LanModuleTransferServer $server;
            private final LanTransferSessionInfo session;

            {
                this.$server = lanModuleTransferServer;
                this.session = lanTransferSessionInfo;
            }

            @Override // com.zcplay.shell.api.LanTransferHandle
            public LanTransferSessionInfo getSession() {
                return this.session;
            }

            @Override // com.zcplay.shell.api.LanTransferHandle
            public void stop() {
                this.$server.close();
            }
        };
    }

    static final List startLanTransferServer$lambda$2(ModuleBootLoader moduleBootLoader, Function1 function1, Function2 function2, InputStream stream, String fileName, String source) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(source, "source");
        List<ModuleInstallResult> listInstallAnyPackage = moduleBootLoader.installAnyPackage(stream, source, function1);
        if (function2 != null) {
            function2.invoke(fileName, listInstallAnyPackage);
        }
        return listInstallAnyPackage;
    }

    static final boolean startLanTransferServer$lambda$4(ModuleBootLoader moduleBootLoader, String modId) {
        Intrinsics.checkNotNullParameter(modId, "modId");
        return moduleBootLoader.rollbackModule(modId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KernelEntry bootKernel$default(ModuleBootLoader moduleBootLoader, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        return moduleBootLoader.bootKernel(function0);
    }

    public final KernelEntry bootKernel(Function0<? extends KernelEntry> fallbackBuiltInKernelFactory) throws Throwable {
        Object objM511constructorimpl;
        KernelEntry kernelEntryInvoke;
        current = this;
        fpGuardThermalFolder();
        fpDeployCrashWatchdog();
        fpOpSeedBuiltInBaselineAssetsIfPresent();
        KernelEntry kernelEntryFpAttemptBootDynamicKernel = fpAttemptBootDynamicKernel();
        if (kernelEntryFpAttemptBootDynamicKernel != null) {
            this.kernel = kernelEntryFpAttemptBootDynamicKernel;
            fpQueueHealthyConfirmation();
            return kernelEntryFpAttemptBootDynamicKernel;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ModuleBootLoader moduleBootLoader = this;
            if (fallbackBuiltInKernelFactory == null || (kernelEntryInvoke = fallbackBuiltInKernelFactory.invoke()) == null) {
                kernelEntryInvoke = null;
            } else {
                kernelEntryInvoke.onKernelInit(this);
            }
            objM511constructorimpl = Result.m511constructorimpl(kernelEntryInvoke);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl);
        if (thM514exceptionOrNullimpl != null) {
            openSafeMode("内置基线内核启动失败: " + thM514exceptionOrNullimpl.getClass().getSimpleName() + ": " + thM514exceptionOrNullimpl.getMessage());
            objM511constructorimpl = null;
        }
        KernelEntry kernelEntry = (KernelEntry) objM511constructorimpl;
        if (kernelEntry != null) {
            this.kernel = kernelEntry;
            fpQueueHealthyConfirmation();
            return kernelEntry;
        }
        openSafeMode("未找到可用内核模块，已进入安全恢复模式");
        return null;
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public List<ModuleInstallResult> installAnyPackage(InputStream stream, String sourceLabel, Function1<? super ModuleDescriptor, Boolean> licenseChecker) {
        List<ModuleInstallResult> listListOf;
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(sourceLabel, "sourceLabel");
        fpGuardThermalFolder();
        File fileFpDupStreamToThermalBlob = fpDupStreamToThermalBlob(stream);
        if (fileFpDupStreamToThermalBlob == null) {
            return CollectionsKt.listOf(new ModuleInstallResult.Failed("stream-copy-failed", null, null, 6, null));
        }
        try {
            if (ZkModPackageParser.INSTANCE.isBundleArchive(fileFpDupStreamToThermalBlob)) {
                listListOf = fpDeployBundleBlob(fileFpDupStreamToThermalBlob, sourceLabel, licenseChecker);
            } else {
                listListOf = CollectionsKt.listOf(fpDeployUnitBlob(fileFpDupStreamToThermalBlob, sourceLabel, licenseChecker));
            }
            return listListOf;
        } finally {
            fileFpDupStreamToThermalBlob.delete();
        }
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public ModuleInstallResult installPackage(InputStream stream, String sourceLabel, Function1<? super ModuleDescriptor, Boolean> licenseChecker) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(sourceLabel, "sourceLabel");
        fpGuardThermalFolder();
        File fileFpDupStreamToThermalBlob = fpDupStreamToThermalBlob(stream);
        if (fileFpDupStreamToThermalBlob == null) {
            return new ModuleInstallResult.Failed("stream-copy-failed", null, null, 6, null);
        }
        try {
            return fpDeployUnitBlob(fileFpDupStreamToThermalBlob, sourceLabel, licenseChecker);
        } finally {
            fileFpDupStreamToThermalBlob.delete();
        }
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public List<ModuleInstallResult> installBundle(InputStream stream, String sourceLabel, Function1<? super ModuleDescriptor, Boolean> licenseChecker) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(sourceLabel, "sourceLabel");
        fpGuardThermalFolder();
        File fileFpDupStreamToThermalBlob = fpDupStreamToThermalBlob(stream);
        if (fileFpDupStreamToThermalBlob == null) {
            return CollectionsKt.listOf(new ModuleInstallResult.Failed("stream-copy-failed", null, null, 6, null));
        }
        try {
            return fpDeployBundleBlob(fileFpDupStreamToThermalBlob, sourceLabel, licenseChecker);
        } finally {
            fileFpDupStreamToThermalBlob.delete();
        }
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public LoadedModuleHandle loadModule(String moduleId, ClassLoader parentClassLoader, Function1<? super ModuleDescriptor, Boolean> licenseChecker) {
        File activeSlotDir;
        ModuleDescriptor moduleDescriptorActiveDescriptor;
        ClassLoader classLoader;
        Object objM511constructorimpl;
        Pair<String, File> pairActiveSlotDir;
        ModuleDescriptor moduleDescriptorActiveDescriptor2;
        Object objM511constructorimpl2;
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(parentClassLoader, "parentClassLoader");
        AtomicSlotStore.BootDecision bootDecisionBeginBoot = this.slotStore.beginBoot(moduleId);
        String activeSlotKey = bootDecisionBeginBoot.getActiveSlotKey();
        if (activeSlotKey == null || (activeSlotDir = bootDecisionBeginBoot.getActiveSlotDir()) == null || (moduleDescriptorActiveDescriptor = this.slotStore.activeDescriptor(moduleId)) == null) {
            return null;
        }
        if (moduleDescriptorActiveDescriptor.getLicenseRequired() && licenseChecker != null && !licenseChecker.invoke(moduleDescriptorActiveDescriptor).booleanValue()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ModuleBootLoader moduleBootLoader = this;
            try {
                LoadedModuleHandle loadedModuleHandleLoad$default = DualEngineClassLoader.load$default(DualEngineClassLoader.INSTANCE, activeSlotKey, activeSlotDir, moduleDescriptorActiveDescriptor, parentClassLoader, null, null, 48, null);
                classLoader = parentClassLoader;
                try {
                    objM511constructorimpl = Result.m511constructorimpl(loadedModuleHandleLoad$default);
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                classLoader = parentClassLoader;
            }
        } catch (Throwable th3) {
            th = th3;
            classLoader = parentClassLoader;
        }
        if (Result.m514exceptionOrNullimpl(objM511constructorimpl) != null) {
            if (!this.slotStore.recordCrashAndMaybeRollback(moduleId) || (pairActiveSlotDir = this.slotStore.activeSlotDir(moduleId)) == null || (moduleDescriptorActiveDescriptor2 = this.slotStore.activeDescriptor(moduleId)) == null) {
                return null;
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ModuleBootLoader moduleBootLoader2 = this;
                objM511constructorimpl2 = Result.m511constructorimpl(DualEngineClassLoader.load$default(DualEngineClassLoader.INSTANCE, pairActiveSlotDir.getFirst(), pairActiveSlotDir.getSecond(), moduleDescriptorActiveDescriptor2, classLoader, null, null, 48, null));
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.INSTANCE;
                objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th4));
            }
            objM511constructorimpl = (LoadedModuleHandle) (Result.m517isFailureimpl(objM511constructorimpl2) ? null : objM511constructorimpl2);
        }
        return (LoadedModuleHandle) objM511constructorimpl;
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public boolean rollbackModule(String moduleId) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        return this.slotStore.rollback(moduleId);
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public boolean removeModule(String moduleId) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        return this.slotStore.remove(moduleId);
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public List<ModuleSlotStatus> listModuleStatuses() {
        return this.slotStore.listStatuses();
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public ModuleDescriptor activeDescriptor(String moduleId) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        return this.slotStore.activeDescriptor(moduleId);
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public void markRuntimeHealthy() {
        if (this.healthyMarked) {
            return;
        }
        this.healthyMarked = true;
        ScheduledFuture<?> scheduledFuture = this.healthyFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.slotStore.markAllActiveHealthy();
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public void openSafeMode(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        try {
            Result.Companion companion = Result.INSTANCE;
            ModuleBootLoader moduleBootLoader = this;
            Intent intent = new Intent(getApplication(), (Class<?>) SafeModeActivity.class);
            intent.addFlags(335544320);
            intent.putExtra(SafeModeActivity.EXTRA_REASON, reason);
            getApplication().startActivity(intent);
            Result.m511constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.zcplay.shell.api.ShellEnvironment
    public void requestProcessRestart() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            ModuleBootLoader moduleBootLoader = this;
            KernelEntry kernelEntry = this.kernel;
            if (kernelEntry != null) {
                kernelEntry.onKernelShutdown();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ModuleBootLoader moduleBootLoader2 = this;
            Intent launchIntentForPackage = getApplication().getPackageManager().getLaunchIntentForPackage(getApplication().getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268468224);
                getApplication().startActivity(launchIntentForPackage);
            }
            Result.m511constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th2));
        }
        Process.killProcess(Process.myPid());
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final KernelEntry fpAttemptBootDynamicKernel() throws Throwable {
        AtomicSlotStore.BootDecision bootDecisionBeginBoot;
        String activeSlotKey;
        File activeSlotDir;
        ModuleDescriptor moduleDescriptorActiveDescriptor;
        Object objM511constructorimpl;
        for (int i = 0; i < 2 && (activeSlotKey = (bootDecisionBeginBoot = this.slotStore.beginBoot(KERNEL_MODULE_ID)).getActiveSlotKey()) != null && (activeSlotDir = bootDecisionBeginBoot.getActiveSlotDir()) != null && (moduleDescriptorActiveDescriptor = this.slotStore.activeDescriptor(KERNEL_MODULE_ID)) != null; i++) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ModuleBootLoader moduleBootLoader = this;
                DualEngineClassLoader dualEngineClassLoader = DualEngineClassLoader.INSTANCE;
                ClassLoader classLoader = getClass().getClassLoader();
                Intrinsics.checkNotNull(classLoader);
                LoadedModuleHandle loadedModuleHandleLoad$default = DualEngineClassLoader.load$default(dualEngineClassLoader, activeSlotKey, activeSlotDir, moduleDescriptorActiveDescriptor, classLoader, null, null, 48, null);
                Object objNewInstance = loadedModuleHandleLoad$default.getClassLoader().loadClass(moduleDescriptorActiveDescriptor.getEntryClass()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.zcplay.shell.api.KernelEntry");
                KernelEntry kernelEntry = (KernelEntry) objNewInstance;
                kernelEntry.onKernelInit(this);
                this.kernelHandle = loadedModuleHandleLoad$default;
                objM511constructorimpl = Result.m511constructorimpl(kernelEntry);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m518isSuccessimpl(objM511constructorimpl)) {
                ResultKt.throwOnFailure(objM511constructorimpl);
                return (KernelEntry) objM511constructorimpl;
            }
            if (!this.slotStore.recordCrashAndMaybeRollback(KERNEL_MODULE_ID)) {
                return null;
            }
        }
        return null;
    }

    private final ModuleInstallResult fpDeployUnitBlob(File file, String str, Function1<? super ModuleDescriptor, Boolean> function1) {
        ModuleInstallResult.Failed failedM511constructorimpl;
        ModuleInstallResult.Installed rejected;
        ZkModPackageParser.ParseResult andVerifyModule = ZkModPackageParser.INSTANCE.parseAndVerifyModule(file, this.signatureVerifier, getShellApiVersion(), this.allowUnsignedForDev);
        if (andVerifyModule instanceof ZkModPackageParser.ParseResult.Err) {
            ZkModPackageParser.ParseResult.Err err = (ZkModPackageParser.ParseResult.Err) andVerifyModule;
            return new ModuleInstallResult.Rejected(err.getReason(), err.getModuleId());
        }
        Intrinsics.checkNotNull(andVerifyModule, "null cannot be cast to non-null type com.zcplay.shell.runtime.ZkModPackageParser.ParseResult.Ok");
        ZkModPackageParser.VerifiedPackage pkg = ((ZkModPackageParser.ParseResult.Ok) andVerifyModule).getPkg();
        ModuleDescriptor descriptor = pkg.getDescriptor();
        if (descriptor.getLicenseRequired() && function1 != null && !function1.invoke(descriptor).booleanValue()) {
            return new ModuleInstallResult.Rejected("license-required", descriptor.getId());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ModuleBootLoader moduleBootLoader = this;
            String strComponent1 = this.slotStore.stageVerifiedPackage(pkg).component1();
            if (!AtomicSlotStore.activateSlot$default(this.slotStore, pkg, strComponent1, str, false, 8, null)) {
                rejected = new ModuleInstallResult.Rejected("slot-blacklisted", descriptor.getId());
            } else {
                ModuleInstallResult.Installed installed = new ModuleInstallResult.Installed(descriptor, strComponent1, descriptor.getReloadMode(), descriptor.getReloadMode() == ModuleReloadMode.HOT_SWAP);
                Iterator<T> it = this.installListeners.iterator();
                while (it.hasNext()) {
                    Function1 function2 = (Function1) it.next();
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        function2.invoke(installed);
                        Result.m511constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m511constructorimpl(ResultKt.createFailure(th));
                    }
                }
                rejected = installed;
            }
            failedM511constructorimpl = Result.m511constructorimpl(rejected);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            failedM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(failedM511constructorimpl);
        if (thM514exceptionOrNullimpl != null) {
            failedM511constructorimpl = new ModuleInstallResult.Failed("install-io-error", thM514exceptionOrNullimpl.getMessage(), descriptor.getId());
        }
        return (ModuleInstallResult) failedM511constructorimpl;
    }

    private final List<ModuleInstallResult> fpDeployBundleBlob(File file, String str, Function1<? super ModuleDescriptor, Boolean> function1) throws IOException {
        Object objM511constructorimpl;
        ZkModPackageParser.BundleParseResult andVerifyBundle = ZkModPackageParser.INSTANCE.parseAndVerifyBundle(file, this.signatureVerifier, getShellApiVersion(), this.tempDir, this.allowUnsignedForDev);
        if (andVerifyBundle instanceof ZkModPackageParser.BundleParseResult.Err) {
            return CollectionsKt.listOf(new ModuleInstallResult.Rejected(((ZkModPackageParser.BundleParseResult.Err) andVerifyBundle).getReason(), null, 2, null));
        }
        Intrinsics.checkNotNull(andVerifyBundle, "null cannot be cast to non-null type com.zcplay.shell.runtime.ZkModPackageParser.BundleParseResult.Ok");
        ZkModPackageParser.BundleParseResult.Ok ok = (ZkModPackageParser.BundleParseResult.Ok) andVerifyBundle;
        List<ZkModPackageParser.VerifiedPackage> packages = ok.getPackages();
        for (ZkModPackageParser.VerifiedPackage verifiedPackage : packages) {
            if (verifiedPackage.getDescriptor().getLicenseRequired() && function1 != null && !function1.invoke(verifiedPackage.getDescriptor()).booleanValue()) {
                return CollectionsKt.listOf(new ModuleInstallResult.Rejected("license-required", verifiedPackage.getDescriptor().getId()));
            }
        }
        ArrayList arrayList = new ArrayList(packages.size());
        for (ZkModPackageParser.VerifiedPackage verifiedPackage2 : packages) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ModuleBootLoader moduleBootLoader = this;
                objM511constructorimpl = Result.m511constructorimpl(this.slotStore.stageVerifiedPackage(verifiedPackage2).getFirst());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl);
            if (thM514exceptionOrNullimpl != null) {
                return CollectionsKt.listOf(new ModuleInstallResult.Failed("bundle-stage-failed", thM514exceptionOrNullimpl.getMessage(), verifiedPackage2.getDescriptor().getId()));
            }
            arrayList.add(TuplesKt.to(verifiedPackage2, (String) objM511constructorimpl));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Pair pair = (Pair) next;
            ZkModPackageParser.VerifiedPackage verifiedPackage3 = (ZkModPackageParser.VerifiedPackage) pair.component1();
            String str2 = (String) pair.component2();
            ModuleDescriptor descriptor = verifiedPackage3.getDescriptor();
            if (AtomicSlotStore.activateSlot$default(this.slotStore, verifiedPackage3, str2, str + "#" + ok.getBundleId(), false, 8, null)) {
                ModuleInstallResult.Installed installed = new ModuleInstallResult.Installed(descriptor, str2, descriptor.getReloadMode(), descriptor.getReloadMode() == ModuleReloadMode.HOT_SWAP);
                arrayList2.add(installed);
                Iterator<T> it2 = this.installListeners.iterator();
                while (it2.hasNext()) {
                    Function1 function2 = (Function1) it2.next();
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        ModuleBootLoader moduleBootLoader2 = this;
                        function2.invoke(installed);
                        Result.m511constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m511constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            } else {
                arrayList2.add(new ModuleInstallResult.Rejected("slot-blacklisted", descriptor.getId()));
            }
        }
        return arrayList2;
    }

    private final void fpOpSeedBuiltInBaselineAssetsIfPresent() {
        try {
            Result.Companion companion = Result.INSTANCE;
            ModuleBootLoader moduleBootLoader = this;
            String[] list = getApplication().getAssets().list(BASELINE_ASSETS_DIR);
            if (list == null) {
                list = new String[0];
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                Intrinsics.checkNotNull(str);
                if (StringsKt.endsWith$default(str, ".zkmod", false, 2, (Object) null)) {
                    arrayList.add(str);
                }
            }
            for (String str2 : CollectionsKt.sorted(arrayList)) {
                File file = new File(this.tempDir, "baseline-" + str2);
                InputStream inputStreamOpen = getApplication().getAssets().open("baseline/" + str2);
                try {
                    InputStream inputStream = inputStreamOpen;
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        Intrinsics.checkNotNull(inputStream);
                        ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStreamOpen, null);
                        try {
                            ZkModPackageParser.ParseResult andVerifyModule = ZkModPackageParser.INSTANCE.parseAndVerifyModule(file, this.signatureVerifier, getShellApiVersion(), this.allowUnsignedForDev);
                            if (andVerifyModule instanceof ZkModPackageParser.ParseResult.Ok) {
                                ZkModPackageParser.VerifiedPackage pkg = ((ZkModPackageParser.ParseResult.Ok) andVerifyModule).getPkg();
                                ModuleDescriptor moduleDescriptorActiveDescriptor = this.slotStore.activeDescriptor(pkg.getDescriptor().getId());
                                if (moduleDescriptorActiveDescriptor == null || moduleDescriptorActiveDescriptor.getVersionCode() < pkg.getDescriptor().getVersionCode()) {
                                    this.slotStore.activateSlot(pkg, this.slotStore.stageVerifiedPackage(pkg).component1(), "apk-baseline", true);
                                }
                            }
                            file.delete();
                        } catch (Throwable th) {
                            file.delete();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        CloseableKt.closeFinally(inputStreamOpen, th4);
                        throw th5;
                    }
                }
            }
            Result.m511constructorimpl(Unit.INSTANCE);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th6));
        }
    }

    private final void fpDeployCrashWatchdog() {
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.zcplay.shell.runtime.ModuleBootLoader$$ExternalSyntheticLambda4
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                ModuleBootLoader.installCrashWatchdog$lambda$32(this.f$0, defaultUncaughtExceptionHandler, thread, th);
            }
        });
    }

    static final void installCrashWatchdog$lambda$32(ModuleBootLoader moduleBootLoader, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        if (!moduleBootLoader.healthyMarked) {
            try {
                Result.Companion companion = Result.INSTANCE;
                List<ModuleSlotStatus> listListStatuses = moduleBootLoader.slotStore.listStatuses();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listListStatuses) {
                    ModuleSlotStatus moduleSlotStatus = (ModuleSlotStatus) obj;
                    if (!moduleSlotStatus.getConfirmed() && moduleSlotStatus.getPendingSlotKey() != null) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    moduleBootLoader.slotStore.recordCrashAndMaybeRollback(((ModuleSlotStatus) it.next()).getModuleId());
                }
                Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th2));
            }
        }
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    private final void fpQueueHealthyConfirmation() {
        this.healthyMarked = false;
        ScheduledFuture<?> scheduledFuture = this.healthyFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.healthyFuture = this.watchdogExecutor.schedule(new Runnable() { // from class: com.zcplay.shell.runtime.ModuleBootLoader$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.markRuntimeHealthy();
            }
        }, this.healthyConfirmDelayMs, TimeUnit.MILLISECONDS);
    }

    private final void fpGuardThermalFolder() {
        if (this.tempDir.exists()) {
            return;
        }
        this.tempDir.mkdirs();
    }

    private final File fpDupStreamToThermalBlob(InputStream inputStream) {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ModuleBootLoader moduleBootLoader = this;
            File fileCreateTempFile = File.createTempFile("zkmod-in-", ".bin", this.tempDir);
            byte[] bArr = new byte[16384];
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                FileOutputStream fileOutputStream2 = fileOutputStream;
                long j = 0;
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        objM511constructorimpl = Result.m511constructorimpl(fileCreateTempFile);
                        break;
                    }
                    j += (long) i;
                    if (j > LanModuleTransferServer.MAX_UPLOAD_BYTES) {
                        fileCreateTempFile.delete();
                        CloseableKt.closeFinally(fileOutputStream, null);
                        return null;
                    }
                    fileOutputStream2.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th3));
        }
        return (File) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
    }

    /* JADX INFO: compiled from: ModuleBootLoader.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/zcplay/shell/runtime/ModuleBootLoader$Companion;", "", "<init>", "()V", "KERNEL_MODULE_ID", "", "BASELINE_ASSETS_DIR", "current", "Lcom/zcplay/shell/runtime/ModuleBootLoader;", "getCurrent", "()Lcom/zcplay/shell/runtime/ModuleBootLoader;", "setCurrent", "(Lcom/zcplay/shell/runtime/ModuleBootLoader;)V", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ModuleBootLoader getCurrent() {
            return ModuleBootLoader.current;
        }

        public final void setCurrent(ModuleBootLoader moduleBootLoader) {
            ModuleBootLoader.current = moduleBootLoader;
        }
    }
}
