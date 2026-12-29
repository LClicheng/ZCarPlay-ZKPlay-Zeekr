package com.zcplay.shell.api;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModuleModels.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JS\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/zcplay/shell/api/LoadedModuleHandle;", "", "descriptor", "Lcom/zcplay/shell/api/ModuleDescriptor;", "slotKey", "", "classLoader", "Ljava/lang/ClassLoader;", "moduleDir", "Ljava/io/File;", "assetsDir", "nativeLibDir", "loadedInMemory", "", "<init>", "(Lcom/zcplay/shell/api/ModuleDescriptor;Ljava/lang/String;Ljava/lang/ClassLoader;Ljava/io/File;Ljava/io/File;Ljava/io/File;Z)V", "getDescriptor", "()Lcom/zcplay/shell/api/ModuleDescriptor;", "getSlotKey", "()Ljava/lang/String;", "getClassLoader", "()Ljava/lang/ClassLoader;", "getModuleDir", "()Ljava/io/File;", "getAssetsDir", "getNativeLibDir", "getLoadedInMemory", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "shell-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LoadedModuleHandle {
    private final File assetsDir;
    private final ClassLoader classLoader;
    private final ModuleDescriptor descriptor;
    private final boolean loadedInMemory;
    private final File moduleDir;
    private final File nativeLibDir;
    private final String slotKey;

    public static /* synthetic */ LoadedModuleHandle copy$default(LoadedModuleHandle loadedModuleHandle, ModuleDescriptor moduleDescriptor, String str, ClassLoader classLoader, File file, File file2, File file3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            moduleDescriptor = loadedModuleHandle.descriptor;
        }
        if ((i & 2) != 0) {
            str = loadedModuleHandle.slotKey;
        }
        if ((i & 4) != 0) {
            classLoader = loadedModuleHandle.classLoader;
        }
        if ((i & 8) != 0) {
            file = loadedModuleHandle.moduleDir;
        }
        if ((i & 16) != 0) {
            file2 = loadedModuleHandle.assetsDir;
        }
        if ((i & 32) != 0) {
            file3 = loadedModuleHandle.nativeLibDir;
        }
        if ((i & 64) != 0) {
            z = loadedModuleHandle.loadedInMemory;
        }
        File file4 = file3;
        boolean z2 = z;
        File file5 = file2;
        ClassLoader classLoader2 = classLoader;
        return loadedModuleHandle.copy(moduleDescriptor, str, classLoader2, file, file5, file4, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModuleDescriptor getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSlotKey() {
        return this.slotKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ClassLoader getClassLoader() {
        return this.classLoader;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final File getModuleDir() {
        return this.moduleDir;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final File getAssetsDir() {
        return this.assetsDir;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final File getNativeLibDir() {
        return this.nativeLibDir;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getLoadedInMemory() {
        return this.loadedInMemory;
    }

    public final LoadedModuleHandle copy(ModuleDescriptor descriptor, String slotKey, ClassLoader classLoader, File moduleDir, File assetsDir, File nativeLibDir, boolean loadedInMemory) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(moduleDir, "moduleDir");
        return new LoadedModuleHandle(descriptor, slotKey, classLoader, moduleDir, assetsDir, nativeLibDir, loadedInMemory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadedModuleHandle)) {
            return false;
        }
        LoadedModuleHandle loadedModuleHandle = (LoadedModuleHandle) other;
        return Intrinsics.areEqual(this.descriptor, loadedModuleHandle.descriptor) && Intrinsics.areEqual(this.slotKey, loadedModuleHandle.slotKey) && Intrinsics.areEqual(this.classLoader, loadedModuleHandle.classLoader) && Intrinsics.areEqual(this.moduleDir, loadedModuleHandle.moduleDir) && Intrinsics.areEqual(this.assetsDir, loadedModuleHandle.assetsDir) && Intrinsics.areEqual(this.nativeLibDir, loadedModuleHandle.nativeLibDir) && this.loadedInMemory == loadedModuleHandle.loadedInMemory;
    }

    public int hashCode() {
        int iHashCode = ((((((this.descriptor.hashCode() * 31) + this.slotKey.hashCode()) * 31) + this.classLoader.hashCode()) * 31) + this.moduleDir.hashCode()) * 31;
        File file = this.assetsDir;
        int iHashCode2 = (iHashCode + (file == null ? 0 : file.hashCode())) * 31;
        File file2 = this.nativeLibDir;
        return ((iHashCode2 + (file2 != null ? file2.hashCode() : 0)) * 31) + Boolean.hashCode(this.loadedInMemory);
    }

    public String toString() {
        return "LoadedModuleHandle(descriptor=" + this.descriptor + ", slotKey=" + this.slotKey + ", classLoader=" + this.classLoader + ", moduleDir=" + this.moduleDir + ", assetsDir=" + this.assetsDir + ", nativeLibDir=" + this.nativeLibDir + ", loadedInMemory=" + this.loadedInMemory + ")";
    }

    public LoadedModuleHandle(ModuleDescriptor descriptor, String slotKey, ClassLoader classLoader, File moduleDir, File file, File file2, boolean z) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(moduleDir, "moduleDir");
        this.descriptor = descriptor;
        this.slotKey = slotKey;
        this.classLoader = classLoader;
        this.moduleDir = moduleDir;
        this.assetsDir = file;
        this.nativeLibDir = file2;
        this.loadedInMemory = z;
    }

    public final ModuleDescriptor getDescriptor() {
        return this.descriptor;
    }

    public final String getSlotKey() {
        return this.slotKey;
    }

    public final ClassLoader getClassLoader() {
        return this.classLoader;
    }

    public final File getModuleDir() {
        return this.moduleDir;
    }

    public final File getAssetsDir() {
        return this.assetsDir;
    }

    public final File getNativeLibDir() {
        return this.nativeLibDir;
    }

    public final boolean getLoadedInMemory() {
        return this.loadedInMemory;
    }
}
