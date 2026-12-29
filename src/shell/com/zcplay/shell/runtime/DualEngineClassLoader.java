package com.zcplay.shell.runtime;

import android.os.Build;
import android.os.Process;
import com.zcplay.shell.api.LoadedModuleHandle;
import com.zcplay.shell.api.ModuleCategory;
import com.zcplay.shell.api.ModuleDescriptor;
import dalvik.system.DexClassLoader;
import dalvik.system.InMemoryDexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DualEngineClassLoader.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001HB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007J7\u0010\u0010\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\u0016J2\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0007J\u001d\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b JK\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020#0\"H\u0000¢\u0006\u0002\b$J%\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\tH\u0000¢\u0006\u0002\b'J#\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b)J\u001f\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b+J.\u0010,\u001a\u0004\u0018\u00010\t2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00190.2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\tH\u0002J.\u00100\u001a\u0004\u0018\u00010\t2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00190.2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\tH\u0002J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012H\u0002J+\u00102\u001a\u0004\u0018\u00010\u00072\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u0007042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012H\u0000¢\u0006\u0002\b6J(\u00107\u001a\u0004\u0018\u00010\u00072\b\u00108\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020:H\u0002J*\u0010>\u001a\u00020\r2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00190\u00122\u0006\u0010\u0014\u001a\u00020\r2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0007H\u0002J,\u0010A\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u00072\b\u0010@\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\r2\b\u0010C\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010D\u001a\u00020#2\u0006\u0010E\u001a\u00020\tH\u0002J\u0010\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020\u0007H\u0002¨\u0006I"}, d2 = {"Lcom/zcplay/shell/runtime/DualEngineClassLoader;", "", "<init>", "()V", "load", "Lcom/zcplay/shell/api/LoadedModuleHandle;", "slotKey", "", "slotDir", "Ljava/io/File;", "descriptor", "Lcom/zcplay/shell/api/ModuleDescriptor;", "parentClassLoader", "Ljava/lang/ClassLoader;", "extraNativeLibDir", "hostSourceApkPath", "loadFoundation", "slots", "", "Lcom/zcplay/shell/runtime/FoundationSlots$Slot;", "parent", "hostNativeLibDir", "loadFoundation$shell_runtime", "loadVerifiedInMemory", "rawZkModBytes", "", "verifier", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier;", "nativeRuntimeDir", "expectedModuleId", "verifyArchive", "Lcom/zcplay/shell/runtime/DualEngineClassLoader$CheckedArchive;", "verifyArchive$shell_runtime", "validateDependencies", "Lkotlin/Function1;", "", "loadVerifiedInMemory$shell_runtime", "loadChecked", "checked", "loadChecked$shell_runtime", "collectAndVerifyDexFiles", "collectAndVerifyDexFiles$shell_runtime", "resolveAndVerifyNativeLibDir", "resolveAndVerifyNativeLibDir$shell_runtime", "extractVerifiedAssets", "entries", "", "runtimeDir", "extractVerifiedNativeLibs", "processAbis", "moduleNativeAbi", "paths", "", "supported", "moduleNativeAbi$shell_runtime", "buildNativeLibrarySearchPath", "slotNativeLibDir", "canLoadInMemory", "", "dexCount", "", "requiresLibrarySearchPath", "loadInMemory", "dexPayloads", "librarySearchPath", "createStandardDiskClassLoader", "dexPath", "odexFallbackDir", "enforceReadOnly", "file", "dexOrder", "name", "CheckedArchive", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DualEngineClassLoader {
    public static final DualEngineClassLoader INSTANCE = new DualEngineClassLoader();

    private DualEngineClassLoader() {
    }

    public static /* synthetic */ LoadedModuleHandle load$default(DualEngineClassLoader dualEngineClassLoader, String str, File file, ModuleDescriptor moduleDescriptor, ClassLoader classLoader, String str2, String str3, int i, Object obj) {
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        return dualEngineClassLoader.load(str, file, moduleDescriptor, classLoader, str2, str3);
    }

    public final LoadedModuleHandle load(String slotKey, File slotDir, ModuleDescriptor descriptor, ClassLoader parentClassLoader, String extraNativeLibDir, String hostSourceApkPath) throws Throwable {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        Intrinsics.checkNotNullParameter(slotDir, "slotDir");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(parentClassLoader, "parentClassLoader");
        List<File> listCollectAndVerifyDexFiles$shell_runtime = collectAndVerifyDexFiles$shell_runtime(slotDir, descriptor);
        File fileResolveAndVerifyNativeLibDir$shell_runtime = resolveAndVerifyNativeLibDir$shell_runtime(slotDir, descriptor);
        File file = new File(slotDir, "assets");
        if (!file.isDirectory()) {
            file = null;
        }
        File file2 = file;
        if (listCollectAndVerifyDexFiles$shell_runtime.isEmpty()) {
            return new LoadedModuleHandle(descriptor, slotKey, parentClassLoader, slotDir, file2, fileResolveAndVerifyNativeLibDir$shell_runtime, false);
        }
        List<File> list = listCollectAndVerifyDexFiles$shell_runtime;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            INSTANCE.fpEnforceScanOnly((File) it.next());
        }
        String pathSeparator = File.pathSeparator;
        Intrinsics.checkNotNullExpressionValue(pathSeparator, "pathSeparator");
        String strJoinToString$default = CollectionsKt.joinToString$default(list, pathSeparator, null, null, 0, null, new Function1() { // from class: com.zcplay.shell.runtime.DualEngineClassLoader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DualEngineClassLoader.load$lambda$2((File) obj);
            }
        }, 30, null);
        String strFpComposeNativeLibrarySearchLoc = fpComposeNativeLibrarySearchLoc(fileResolveAndVerifyNativeLibDir$shell_runtime, extraNativeLibDir, hostSourceApkPath);
        try {
            Result.Companion companion = Result.INSTANCE;
            DualEngineClassLoader dualEngineClassLoader = this;
            ClassLoader classLoaderFpSpawnStandardDiskClassLoader = fpSpawnStandardDiskClassLoader(strJoinToString$default, strFpComposeNativeLibrarySearchLoc, parentClassLoader, new File(slotDir, "odex_compat"));
            if (!StringsKt.isBlank(descriptor.getEntryClass())) {
                classLoaderFpSpawnStandardDiskClassLoader.loadClass(descriptor.getEntryClass());
            }
            objM511constructorimpl = Result.m511constructorimpl(classLoaderFpSpawnStandardDiskClassLoader);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m518isSuccessimpl(objM511constructorimpl)) {
            Object obj = objM511constructorimpl;
            ResultKt.throwOnFailure(obj);
            return new LoadedModuleHandle(descriptor, slotKey, (ClassLoader) obj, slotDir, file2, fileResolveAndVerifyNativeLibDir$shell_runtime, false);
        }
        Object obj2 = objM511constructorimpl;
        String str = strFpComposeNativeLibrarySearchLoc;
        if (!fpCanPullInMemory(listCollectAndVerifyDexFiles$shell_runtime.size(), !(str == null || StringsKt.isBlank(str)))) {
            Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(obj2);
            if (thM514exceptionOrNullimpl == null) {
                throw new IllegalStateException("Failed to load module " + descriptor.getId());
            }
            throw thM514exceptionOrNullimpl;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(FilesKt.readBytes((File) it2.next()));
        }
        ClassLoader classLoaderFpPullInMemory = fpPullInMemory(arrayList, parentClassLoader, strFpComposeNativeLibrarySearchLoc);
        if (!StringsKt.isBlank(descriptor.getEntryClass())) {
            classLoaderFpPullInMemory.loadClass(descriptor.getEntryClass());
        }
        return new LoadedModuleHandle(descriptor, slotKey, classLoaderFpPullInMemory, slotDir, file2, fileResolveAndVerifyNativeLibDir$shell_runtime, true);
    }

    static final CharSequence load$lambda$2(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String absolutePath = it.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final LoadedModuleHandle loadFoundation$shell_runtime(List<FoundationSlots.Slot> slots, ClassLoader parent, String hostNativeLibDir, String hostSourceApkPath) throws Throwable {
        Object objM511constructorimpl;
        Object objLoadFoundation$verifyEntryPoints;
        Intrinsics.checkNotNullParameter(slots, "slots");
        Intrinsics.checkNotNullParameter(parent, "parent");
        List<FoundationSlots.Slot> list = slots;
        boolean z = false;
        Object obj = null;
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((FoundationSlots.Slot) obj2).getDescriptor().getId(), "zcplay-core")) {
                if (z) {
                    throw new IllegalArgumentException("Collection contains more than one matching element.");
                }
                obj = obj2;
                z = true;
            }
        }
        if (z) {
            FoundationSlots.Slot slot = (FoundationSlots.Slot) obj;
            ArrayList arrayList = new ArrayList();
            for (FoundationSlots.Slot slot2 : list) {
                CollectionsKt.addAll(arrayList, INSTANCE.collectAndVerifyDexFiles$shell_runtime(slot2.getDirectory(), slot2.getDescriptor()));
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = arrayList2;
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                fpEnforceScanOnly((File) it.next());
            }
            ArrayList arrayList4 = new ArrayList();
            for (FoundationSlots.Slot slot3 : list) {
                File fileResolveAndVerifyNativeLibDir$shell_runtime = INSTANCE.resolveAndVerifyNativeLibDir$shell_runtime(slot3.getDirectory(), slot3.getDescriptor());
                if (fileResolveAndVerifyNativeLibDir$shell_runtime != null) {
                    arrayList4.add(fileResolveAndVerifyNativeLibDir$shell_runtime);
                }
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it2 = arrayList6.iterator();
            while (it2.hasNext()) {
                arrayList7.add(((File) it2.next()).getAbsolutePath());
            }
            List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList7, (Iterable) CollectionsKt.listOfNotNull(fpComposeNativeLibrarySearchLoc(null, hostNativeLibDir, hostSourceApkPath))));
            String pathSeparator = File.pathSeparator;
            Intrinsics.checkNotNullExpressionValue(pathSeparator, "pathSeparator");
            String strJoinToString$default = CollectionsKt.joinToString$default(listDistinct, pathSeparator, null, null, 0, null, null, 62, null);
            try {
                Result.Companion companion = Result.INSTANCE;
                DualEngineClassLoader dualEngineClassLoader = this;
                String pathSeparator2 = File.pathSeparator;
                Intrinsics.checkNotNullExpressionValue(pathSeparator2, "pathSeparator");
                String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList2, pathSeparator2, null, null, 0, null, new Function1() { // from class: com.zcplay.shell.runtime.DualEngineClassLoader$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return DualEngineClassLoader.loadFoundation$lambda$12$lambda$10((File) obj3);
                    }
                }, 30, null);
                String str = strJoinToString$default;
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                objM511constructorimpl = Result.m511constructorimpl(loadFoundation$verifyEntryPoints(slots, fpSpawnStandardDiskClassLoader(strJoinToString$default2, str, parent, new File(slot.getDirectory(), "odex_compat"))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl);
            if (thM514exceptionOrNullimpl == null) {
                objLoadFoundation$verifyEntryPoints = objM511constructorimpl;
            } else {
                DualEngineClassLoader dualEngineClassLoader2 = INSTANCE;
                if (!dualEngineClassLoader2.fpCanPullInMemory(arrayList2.size(), true ^ StringsKt.isBlank(strJoinToString$default))) {
                    throw thM514exceptionOrNullimpl;
                }
                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    arrayList8.add(FilesKt.readBytes((File) it3.next()));
                }
                objLoadFoundation$verifyEntryPoints = loadFoundation$verifyEntryPoints(slots, dualEngineClassLoader2.fpPullInMemory(arrayList8, parent, strJoinToString$default));
            }
            ClassLoader classLoader = (ClassLoader) objLoadFoundation$verifyEntryPoints;
            ModuleDescriptor descriptor = slot.getDescriptor();
            String key = slot.getKey();
            File directory = slot.getDirectory();
            File file = new File(slot.getDirectory(), "assets");
            return new LoadedModuleHandle(descriptor, key, classLoader, directory, file.isDirectory() ? file : null, (File) CollectionsKt.firstOrNull((List) arrayList5), Result.m517isFailureimpl(objM511constructorimpl));
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private static final ClassLoader loadFoundation$verifyEntryPoints(List<FoundationSlots.Slot> list, ClassLoader classLoader) {
        Iterator<FoundationSlots.Slot> it = list.iterator();
        while (it.hasNext()) {
            if (classLoader.loadClass(it.next().getDescriptor().getEntryClass()).getClassLoader() != classLoader) {
                throw new IllegalArgumentException("Foundation entry resolved outside its loader".toString());
            }
        }
        return classLoader;
    }

    static final CharSequence loadFoundation$lambda$12$lambda$10(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String absolutePath = it.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static /* synthetic */ LoadedModuleHandle loadVerifiedInMemory$default(DualEngineClassLoader dualEngineClassLoader, byte[] bArr, ZkModSignatureVerifier zkModSignatureVerifier, ClassLoader classLoader, File file, String str, int i, Object obj) {
        if ((i & 16) != 0) {
            str = null;
        }
        return dualEngineClassLoader.loadVerifiedInMemory(bArr, zkModSignatureVerifier, classLoader, file, str);
    }

    public final LoadedModuleHandle loadVerifiedInMemory(byte[] rawZkModBytes, ZkModSignatureVerifier verifier, ClassLoader parentClassLoader, File nativeRuntimeDir, String expectedModuleId) {
        Intrinsics.checkNotNullParameter(rawZkModBytes, "rawZkModBytes");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Intrinsics.checkNotNullParameter(parentClassLoader, "parentClassLoader");
        Intrinsics.checkNotNullParameter(nativeRuntimeDir, "nativeRuntimeDir");
        return loadVerifiedInMemory$shell_runtime(rawZkModBytes, verifier, parentClassLoader, nativeRuntimeDir, expectedModuleId, new Function1() { // from class: com.zcplay.shell.runtime.DualEngineClassLoader$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DualEngineClassLoader.loadVerifiedInMemory$lambda$16((ModuleDescriptor) obj);
            }
        });
    }

    static final Unit loadVerifiedInMemory$lambda$16(ModuleDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: DualEngineClassLoader.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/zcplay/shell/runtime/DualEngineClassLoader$CheckedArchive;", "", "descriptor", "Lcom/zcplay/shell/api/ModuleDescriptor;", "manifestBytes", "", "entries", "", "", "<init>", "(Lcom/zcplay/shell/api/ModuleDescriptor;[BLjava/util/Map;)V", "getDescriptor", "()Lcom/zcplay/shell/api/ModuleDescriptor;", "getManifestBytes", "()[B", "getEntries", "()Ljava/util/Map;", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckedArchive {
        private final ModuleDescriptor descriptor;
        private final Map<String, byte[]> entries;
        private final byte[] manifestBytes;

        public CheckedArchive(ModuleDescriptor descriptor, byte[] manifestBytes, Map<String, byte[]> entries) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(manifestBytes, "manifestBytes");
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.descriptor = descriptor;
            this.manifestBytes = manifestBytes;
            this.entries = entries;
        }

        public final ModuleDescriptor getDescriptor() {
            return this.descriptor;
        }

        public final Map<String, byte[]> getEntries() {
            return this.entries;
        }

        public final byte[] getManifestBytes() {
            return this.manifestBytes;
        }
    }

    public final CheckedArchive verifyArchive$shell_runtime(byte[] rawZkModBytes, ZkModSignatureVerifier verifier) {
        String reason;
        Intrinsics.checkNotNullParameter(rawZkModBytes, "rawZkModBytes");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Map<String, byte[]> safeZipEntries$shell_runtime = ZkModPackageParser.INSTANCE.readSafeZipEntries$shell_runtime(new ByteArrayInputStream(rawZkModBytes));
        if (safeZipEntries$shell_runtime == null) {
            throw new SecurityException("Invalid in-memory zkmod archive or archive limit exceeded");
        }
        byte[] bArr = safeZipEntries$shell_runtime.get(ZkModPackageParser.MANIFEST_ENTRY);
        if (bArr == null) {
            throw new SecurityException("Missing manifest.json in memory zkmod");
        }
        byte[] bArr2 = safeZipEntries$shell_runtime.get(ZkModPackageParser.SIGNATURE_ENTRY);
        if (bArr2 == null) {
            throw new SecurityException("Missing SIGNATURE.sig in memory zkmod");
        }
        ZkModSignatureVerifier.VerifyResult verifyResultVerify = verifier.verify(bArr, bArr2, safeZipEntries$shell_runtime.get(ZkModPackageParser.DELEGATED_CERT_ENTRY));
        if (!(verifyResultVerify instanceof ZkModSignatureVerifier.VerifyResult.Valid)) {
            ZkModSignatureVerifier.VerifyResult.Invalid invalid = verifyResultVerify instanceof ZkModSignatureVerifier.VerifyResult.Invalid ? (ZkModSignatureVerifier.VerifyResult.Invalid) verifyResultVerify : null;
            if (invalid == null || (reason = invalid.getReason()) == null) {
                reason = "invalid";
            }
            throw new SecurityException("Signature verification failed: " + reason);
        }
        ModuleDescriptor manifest = ZkModPackageParser.INSTANCE.parseManifest(bArr);
        if (manifest == null) {
            throw new SecurityException("Malformed manifest.json in memory zkmod");
        }
        if (manifest.getCategory() != ModuleCategory.EXTENSION || 2 < manifest.getMinShellApi() || (manifest.getMaxShellApi() > 0 && 2 > manifest.getMaxShellApi())) {
            throw new IllegalArgumentException("Unsupported extension category or shell API".toString());
        }
        if (manifest.getFilesSha256().isEmpty()) {
            throw new IllegalArgumentException("manifest-files-empty".toString());
        }
        Set<String> setKeySet = safeZipEntries$shell_runtime.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            for (String str : setKeySet) {
                if (StringsKt.endsWith$default(str, ".dex", false, 2, (Object) null) || StringsKt.endsWith$default(str, ".so", false, 2, (Object) null)) {
                    if (!manifest.getFilesSha256().containsKey(str)) {
                        throw new IllegalArgumentException("undeclared-executable".toString());
                    }
                }
            }
        }
        for (Map.Entry<String, String> entry : manifest.getFilesSha256().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            byte[] bArr3 = safeZipEntries$shell_runtime.get(key);
            if (bArr3 == null) {
                throw new SecurityException("Missing declared file in memory zkmod: " + key);
            }
            if (!StringsKt.equals(StringsKt.trim((CharSequence) StringsKt.removePrefix(value, (CharSequence) "sha256:")).toString(), ZkModSignatureVerifier.INSTANCE.sha256Hex(bArr3), true)) {
                throw new SecurityException("SHA-256 mismatch for " + key);
            }
        }
        return new CheckedArchive(manifest, bArr, safeZipEntries$shell_runtime);
    }

    public final LoadedModuleHandle loadVerifiedInMemory$shell_runtime(byte[] rawZkModBytes, ZkModSignatureVerifier verifier, ClassLoader parentClassLoader, File nativeRuntimeDir, String expectedModuleId, Function1<? super ModuleDescriptor, Unit> validateDependencies) {
        Intrinsics.checkNotNullParameter(rawZkModBytes, "rawZkModBytes");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Intrinsics.checkNotNullParameter(parentClassLoader, "parentClassLoader");
        Intrinsics.checkNotNullParameter(nativeRuntimeDir, "nativeRuntimeDir");
        Intrinsics.checkNotNullParameter(validateDependencies, "validateDependencies");
        CheckedArchive checkedArchiveVerifyArchive$shell_runtime = verifyArchive$shell_runtime(rawZkModBytes, verifier);
        if (expectedModuleId != null && !Intrinsics.areEqual(checkedArchiveVerifyArchive$shell_runtime.getDescriptor().getId(), expectedModuleId)) {
            throw new SecurityException("Module id mismatch: expected=" + expectedModuleId + " actual=" + checkedArchiveVerifyArchive$shell_runtime.getDescriptor().getId());
        }
        validateDependencies.invoke(checkedArchiveVerifyArchive$shell_runtime.getDescriptor());
        return loadChecked$shell_runtime(checkedArchiveVerifyArchive$shell_runtime, parentClassLoader, nativeRuntimeDir);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01e4  */
    public final LoadedModuleHandle loadChecked$shell_runtime(CheckedArchive checked, ClassLoader parentClassLoader, File nativeRuntimeDir) throws IOException, ClassNotFoundException {
        ModuleDescriptor moduleDescriptor;
        File file;
        boolean z;
        ClassLoader classLoaderFpSpawnStandardDiskClassLoader;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(checked, "checked");
        Intrinsics.checkNotNullParameter(parentClassLoader, "parentClassLoader");
        Intrinsics.checkNotNullParameter(nativeRuntimeDir, "nativeRuntimeDir");
        ModuleDescriptor descriptor = checked.getDescriptor();
        Map<String, byte[]> entries = checked.getEntries();
        byte[] manifestBytes = checked.getManifestBytes();
        Set<String> setKeySet = descriptor.getFilesSha256().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (StringsKt.endsWith$default(str, ".dex", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str, '/', false, 2, (Object) null)) {
                arrayList.add(next);
            }
        }
        boolean z4 = true;
        List listSortedWith = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.zcplay.shell.runtime.DualEngineClassLoader$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DualEngineClassLoader.loadChecked$lambda$22((String) obj);
            }
        }, new Function1() { // from class: com.zcplay.shell.runtime.DualEngineClassLoader$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DualEngineClassLoader.loadChecked$lambda$23((String) obj);
            }
        }));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            arrayList2.add((byte[]) MapsKt.getValue(entries, (String) it2.next()));
        }
        ArrayList arrayList3 = arrayList2;
        File fileFpPeelVerifiedNativeLibs = fpPeelVerifiedNativeLibs(entries, descriptor, nativeRuntimeDir);
        File fileFpPeelVerifiedAssets = fpPeelVerifiedAssets(entries, descriptor, nativeRuntimeDir);
        boolean zFpCanPullInMemory = fpCanPullInMemory(arrayList3.size(), fileFpPeelVerifiedNativeLibs != null);
        if (!arrayList3.isEmpty()) {
            if (zFpCanPullInMemory) {
                classLoaderFpSpawnStandardDiskClassLoader = fpPullInMemory(arrayList3, parentClassLoader, fileFpPeelVerifiedNativeLibs != null ? fileFpPeelVerifiedNativeLibs.getAbsolutePath() : null);
                if (!StringsKt.isBlank(descriptor.getEntryClass())) {
                    classLoaderFpSpawnStandardDiskClassLoader.loadClass(descriptor.getEntryClass());
                }
            } else {
                File file2 = new File(nativeRuntimeDir, "dex_compat");
                file2.mkdirs();
                ArrayList arrayList4 = arrayList3;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                int i = 0;
                for (Object obj : arrayList4) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    byte[] bArr = (byte[]) obj;
                    ModuleDescriptor moduleDescriptor2 = descriptor;
                    File file3 = new File(file2, i == 0 ? "classes.dex" : "classes" + i2 + ".dex");
                    if (file3.exists()) {
                        z2 = true;
                        file3.setWritable(true, true);
                    } else {
                        z2 = true;
                    }
                    FilesKt.writeBytes(file3, bArr);
                    INSTANCE.fpEnforceScanOnly(file3);
                    arrayList5.add(file3);
                    z4 = z2;
                    i = i2;
                    descriptor = moduleDescriptor2;
                    fileFpPeelVerifiedAssets = fileFpPeelVerifiedAssets;
                }
                moduleDescriptor = descriptor;
                file = fileFpPeelVerifiedAssets;
                z = z4;
                String pathSeparator = File.pathSeparator;
                Intrinsics.checkNotNullExpressionValue(pathSeparator, "pathSeparator");
                classLoaderFpSpawnStandardDiskClassLoader = fpSpawnStandardDiskClassLoader(CollectionsKt.joinToString$default(arrayList5, pathSeparator, null, null, 0, null, new Function1() { // from class: com.zcplay.shell.runtime.DualEngineClassLoader$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DualEngineClassLoader.loadChecked$lambda$28((File) obj2);
                    }
                }, 30, null), fileFpPeelVerifiedNativeLibs != null ? fileFpPeelVerifiedNativeLibs.getAbsolutePath() : null, parentClassLoader, new File(nativeRuntimeDir, "odex_compat"));
                if (!StringsKt.isBlank(moduleDescriptor.getEntryClass())) {
                    classLoaderFpSpawnStandardDiskClassLoader.loadClass(moduleDescriptor.getEntryClass());
                }
            }
            String str2 = moduleDescriptor.getVersionCode() + "-" + StringsKt.take(ZkModSignatureVerifier.INSTANCE.sha256Hex(manifestBytes), 12);
            ClassLoader classLoader = classLoaderFpSpawnStandardDiskClassLoader;
            if (zFpCanPullInMemory || arrayList3.isEmpty()) {
                z3 = false;
            } else {
                z3 = z;
            }
            return new LoadedModuleHandle(moduleDescriptor, str2, classLoader, nativeRuntimeDir, file, fileFpPeelVerifiedNativeLibs, z3);
        }
        classLoaderFpSpawnStandardDiskClassLoader = parentClassLoader;
        moduleDescriptor = descriptor;
        file = fileFpPeelVerifiedAssets;
        z = true;
        String str3 = moduleDescriptor.getVersionCode() + "-" + StringsKt.take(ZkModSignatureVerifier.INSTANCE.sha256Hex(manifestBytes), 12);
        ClassLoader classLoader2 = classLoaderFpSpawnStandardDiskClassLoader;
        if (zFpCanPullInMemory) {
            z3 = false;
        } else {
            z3 = false;
        }
        return new LoadedModuleHandle(moduleDescriptor, str3, classLoader2, nativeRuntimeDir, file, fileFpPeelVerifiedNativeLibs, z3);
    }

    static final Comparable loadChecked$lambda$22(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(INSTANCE.fpOpDexOrder(it));
    }

    static final Comparable loadChecked$lambda$23(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    static final CharSequence loadChecked$lambda$28(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String absolutePath = it.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final List<File> collectAndVerifyDexFiles$shell_runtime(File slotDir, ModuleDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(slotDir, "slotDir");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Set<Map.Entry<String, String>> setEntrySet = descriptor.getFilesSha256().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            String str = (String) ((Map.Entry) obj).getKey();
            if (StringsKt.endsWith$default(str, ".dex", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str, '/', false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        List<Map.Entry> listSortedWith = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.zcplay.shell.runtime.DualEngineClassLoader$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DualEngineClassLoader.collectAndVerifyDexFiles$lambda$31((Map.Entry) obj2);
            }
        }, new Function1() { // from class: com.zcplay.shell.runtime.DualEngineClassLoader$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DualEngineClassLoader.collectAndVerifyDexFiles$lambda$32((Map.Entry) obj2);
            }
        }));
        ArrayList arrayList2 = new ArrayList(listSortedWith.size());
        for (Map.Entry entry : listSortedWith) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            File file = new File(slotDir, str2);
            if (!file.isFile()) {
                throw new IllegalArgumentException(("Missing dex file in slot: " + str2).toString());
            }
            if (!StringsKt.equals(StringsKt.trim((CharSequence) StringsKt.removePrefix(str3, (CharSequence) "sha256:")).toString(), ZkModSignatureVerifier.INSTANCE.sha256Hex(file), true)) {
                throw new IllegalArgumentException(("DEX integrity check failed for " + str2).toString());
            }
            arrayList2.add(file);
        }
        return arrayList2;
    }

    static final Comparable collectAndVerifyDexFiles$lambda$31(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(INSTANCE.fpOpDexOrder((String) it.getKey()));
    }

    static final Comparable collectAndVerifyDexFiles$lambda$32(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Comparable) it.getKey();
    }

    public final File resolveAndVerifyNativeLibDir$shell_runtime(File slotDir, ModuleDescriptor descriptor) throws IOException {
        Intrinsics.checkNotNullParameter(slotDir, "slotDir");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        File file = new File(slotDir, "lib");
        String strModuleNativeAbi$shell_runtime = moduleNativeAbi$shell_runtime(descriptor.getFilesSha256().keySet(), fpOpProcessAbis());
        if (strModuleNativeAbi$shell_runtime == null) {
            return null;
        }
        File file2 = new File(file, strModuleNativeAbi$shell_runtime);
        String str = "lib/" + strModuleNativeAbi$shell_runtime + "/";
        Set<Map.Entry<String, String>> setEntrySet = descriptor.getFilesSha256().entrySet();
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            String str2 = (String) ((Map.Entry) obj).getKey();
            if (StringsKt.startsWith$default(str2, str, false, 2, (Object) null) && StringsKt.endsWith$default(str2, ".so", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry entry : arrayList) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            File file3 = new File(slotDir, str3);
            if (!file3.isFile()) {
                throw new IllegalArgumentException(("Missing native lib in slot: " + str3).toString());
            }
            if (!StringsKt.equals(StringsKt.trim((CharSequence) StringsKt.removePrefix(str4, (CharSequence) "sha256:")).toString(), ZkModSignatureVerifier.INSTANCE.sha256Hex(file3), true)) {
                throw new IllegalArgumentException(("Native lib integrity check failed for " + str3).toString());
            }
            fpEnforceScanOnly(file3);
        }
        return file2;
    }

    private final File fpPeelVerifiedAssets(Map<String, byte[]> map, ModuleDescriptor moduleDescriptor, File file) throws IOException {
        Set<String> setKeySet = moduleDescriptor.getFilesSha256().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            if (StringsKt.startsWith$default(str, "assets/", false, 2, (Object) null) && str.length() > 7) {
                arrayList.add(obj);
            }
        }
        ArrayList<String> arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        File canonicalFile = new File(file, "assets").getCanonicalFile();
        for (String str2 : arrayList2) {
            File canonicalFile2 = new File(file, str2).getCanonicalFile();
            String path = canonicalFile2.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (!StringsKt.startsWith$default(path, canonicalFile.getPath() + File.separator, false, 2, (Object) null)) {
                throw new IllegalArgumentException("Unsafe extension asset path".toString());
            }
            byte[] bArr = (byte[]) MapsKt.getValue(map, str2);
            String string = StringsKt.trim((CharSequence) StringsKt.removePrefix((String) MapsKt.getValue(moduleDescriptor.getFilesSha256(), str2), (CharSequence) "sha256:")).toString();
            if (canonicalFile2.isFile()) {
                ZkModSignatureVerifier.Companion companion = ZkModSignatureVerifier.INSTANCE;
                Intrinsics.checkNotNull(canonicalFile2);
                if (StringsKt.equals(companion.sha256Hex(canonicalFile2), string, true)) {
                    continue;
                }
            }
            File parentFile = canonicalFile2.getParentFile();
            if (parentFile == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                throw new IllegalStateException("Cannot create extension asset directory".toString());
            }
            File fileCreateTempFile = File.createTempFile("asset-", ".tmp", parentFile);
            try {
                Intrinsics.checkNotNull(fileCreateTempFile);
                FilesKt.writeBytes(fileCreateTempFile, bArr);
                if (canonicalFile2.exists() && !canonicalFile2.delete()) {
                    throw new IllegalStateException("Cannot replace extension asset".toString());
                }
                if (!fileCreateTempFile.renameTo(canonicalFile2)) {
                    throw new IllegalStateException("Cannot activate extension asset".toString());
                }
                fileCreateTempFile.delete();
            } catch (Throwable th) {
                fileCreateTempFile.delete();
                throw th;
            }
        }
        return canonicalFile;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0100  */
    /* JADX WARN: Code duplicated, block: B:40:0x012c A[Catch: all -> 0x0167, TryCatch #0 {all -> 0x0167, blocks: (B:38:0x0120, B:40:0x012c, B:42:0x0132, B:43:0x0135, B:46:0x013f, B:47:0x015b), top: B:63:0x0120 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0132 A[Catch: all -> 0x0167, TryCatch #0 {all -> 0x0167, blocks: (B:38:0x0120, B:40:0x012c, B:42:0x0132, B:43:0x0135, B:46:0x013f, B:47:0x015b), top: B:63:0x0120 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x013e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0162  */
    /* JADX WARN: Code duplicated, block: B:57:0x0172  */
    /* JADX WARN: Code duplicated, block: B:75:0x013f A[SYNTHETIC] */
    private final File fpPeelVerifiedNativeLibs(Map<String, byte[]> map, ModuleDescriptor moduleDescriptor, File file) {
        int i;
        Object obj;
        File file2;
        Object objM511constructorimpl;
        Set<String> setKeySet = moduleDescriptor.getFilesSha256().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            i = 2;
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (StringsKt.startsWith$default(str, "lib/", false, 2, (Object) null) && StringsKt.endsWith$default(str, ".so", false, 2, (Object) null)) {
                arrayList.add(next);
            }
        }
        ArrayList<String> arrayList2 = arrayList;
        String strModuleNativeAbi$shell_runtime = moduleNativeAbi$shell_runtime(arrayList2, fpOpProcessAbis());
        if (strModuleNativeAbi$shell_runtime == null) {
            return null;
        }
        String str2 = "lib/" + strModuleNativeAbi$shell_runtime + "/";
        File file3 = new File(file, "lib/" + strModuleNativeAbi$shell_runtime);
        file3.mkdirs();
        boolean z = false;
        for (String str3 : arrayList2) {
            if (StringsKt.startsWith$default(str3, str2, false, i, obj)) {
                String strRemovePrefix = StringsKt.removePrefix(str3, (CharSequence) str2);
                if (!StringsKt.contains$default((CharSequence) strRemovePrefix, '/', false, i, obj)) {
                    byte[] bArr = map.get(str3);
                    if (bArr == null) {
                        continue;
                    } else {
                        File file4 = new File(file3, strRemovePrefix);
                        String strSha256Hex = ZkModSignatureVerifier.INSTANCE.sha256Hex(bArr);
                        if (file4.isFile() && file4.length() == bArr.length) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                DualEngineClassLoader dualEngineClassLoader = this;
                                objM511constructorimpl = Result.m511constructorimpl(Boolean.valueOf(StringsKt.equals(ZkModSignatureVerifier.INSTANCE.sha256Hex(file4), strSha256Hex, true)));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                            }
                            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                                objM511constructorimpl = false;
                            }
                            if (!((Boolean) objM511constructorimpl).booleanValue()) {
                                file2 = new File(file3, strRemovePrefix + ".tmp." + System.nanoTime());
                                FilesKt.writeBytes(file2, bArr);
                                fpEnforceScanOnly(file2);
                                if (!file2.renameTo(file4)) {
                                    if (file4.exists()) {
                                        file4.setWritable(true, true);
                                    }
                                    file4.delete();
                                    if (file2.renameTo(file4)) {
                                        throw new IllegalStateException(("Failed to publish native lib: " + strRemovePrefix).toString());
                                    }
                                }
                                if (file2.exists()) {
                                    file2.delete();
                                }
                            } else {
                                fpEnforceScanOnly(file4);
                            }
                        } else {
                            file2 = new File(file3, strRemovePrefix + ".tmp." + System.nanoTime());
                            try {
                                FilesKt.writeBytes(file2, bArr);
                                fpEnforceScanOnly(file2);
                                if (!file2.renameTo(file4)) {
                                    if (file4.exists()) {
                                        file4.setWritable(true, true);
                                    }
                                    file4.delete();
                                    if (file2.renameTo(file4)) {
                                        throw new IllegalStateException(("Failed to publish native lib: " + strRemovePrefix).toString());
                                    }
                                }
                                if (file2.exists()) {
                                    file2.delete();
                                }
                            } catch (Throwable th2) {
                                if (file2.exists()) {
                                    file2.delete();
                                }
                                throw th2;
                            }
                        }
                        z = true;
                    }
                }
            }
            i = 2;
            obj = null;
        }
        if (z) {
            return file3;
        }
        return null;
    }

    private final List<String> fpOpProcessAbis() {
        Object objM511constructorimpl;
        List list;
        try {
            Result.Companion companion = Result.INSTANCE;
            DualEngineClassLoader dualEngineClassLoader = this;
            if (Process.is64Bit()) {
                String[] SUPPORTED_64_BIT_ABIS = Build.SUPPORTED_64_BIT_ABIS;
                Intrinsics.checkNotNullExpressionValue(SUPPORTED_64_BIT_ABIS, "SUPPORTED_64_BIT_ABIS");
                list = ArraysKt.toList(SUPPORTED_64_BIT_ABIS);
            } else {
                String[] SUPPORTED_32_BIT_ABIS = Build.SUPPORTED_32_BIT_ABIS;
                Intrinsics.checkNotNullExpressionValue(SUPPORTED_32_BIT_ABIS, "SUPPORTED_32_BIT_ABIS");
                list = ArraysKt.toList(SUPPORTED_32_BIT_ABIS);
            }
            objM511constructorimpl = Result.m511constructorimpl(list);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = listEmptyList;
        }
        return (List) objM511constructorimpl;
    }

    public final String moduleNativeAbi$shell_runtime(Collection<String> paths, List<String> supported) {
        Object obj;
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(supported, "supported");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = paths.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (StringsKt.startsWith$default(str, "lib/", false, 2, (Object) null) && StringsKt.endsWith$default(str, ".so", false, 2, (Object) null)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(StringsKt.substringBefore$default(StringsKt.substringAfter$default((String) it2.next(), '/', (String) null, 2, (Object) null), '/', (String) null, 2, (Object) null));
        }
        Set set = CollectionsKt.toSet(arrayList3);
        if (set.isEmpty()) {
            return null;
        }
        for (Object obj2 : supported) {
            if (set.contains((String) obj2)) {
                obj = obj2;
                break;
            }
        }
        String str2 = (String) obj;
        if (str2 != null) {
            return str2;
        }
        throw new IllegalArgumentException("incompatible-native-abi: package=" + set + " process=" + supported);
    }

    private final String fpComposeNativeLibrarySearchLoc(File file, String str, String str2) {
        String absolutePath;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            if (StringsKt.isBlank(absolutePath)) {
                absolutePath = null;
            }
            if (absolutePath != null) {
                linkedHashSet.add(absolutePath);
            }
        }
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                linkedHashSet.add(str);
            }
        }
        if (str2 == null || StringsKt.isBlank(str2)) {
            str2 = null;
        }
        if (str2 != null) {
            for (String str3 : fpOpProcessAbis()) {
                if (!StringsKt.isBlank(str3)) {
                    linkedHashSet.add(str2 + "!/lib/" + str3);
                }
            }
        }
        String pathSeparator = File.pathSeparator;
        Intrinsics.checkNotNullExpressionValue(pathSeparator, "pathSeparator");
        String strJoinToString$default = CollectionsKt.joinToString$default(linkedHashSet, pathSeparator, null, null, 0, null, null, 62, null);
        return StringsKt.isBlank(strJoinToString$default) ? null : strJoinToString$default;
    }

    private final boolean fpCanPullInMemory(int i, boolean z) {
        if (i <= 0) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        if (z) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 27) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 26 && i == 1;
    }

    static /* synthetic */ ClassLoader loadInMemory$default(DualEngineClassLoader dualEngineClassLoader, List list, ClassLoader classLoader, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return dualEngineClassLoader.fpPullInMemory(list, classLoader, str);
    }

    private final ClassLoader fpPullInMemory(List<byte[]> list, ClassLoader classLoader, String str) {
        List<byte[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(ByteBuffer.wrap((byte[]) it.next()));
        }
        ByteBuffer[] byteBufferArr = (ByteBuffer[]) arrayList.toArray(new ByteBuffer[0]);
        if (Build.VERSION.SDK_INT >= 29) {
            return new InMemoryDexClassLoader(byteBufferArr, str, classLoader);
        }
        if (Build.VERSION.SDK_INT >= 27) {
            return new InMemoryDexClassLoader(byteBufferArr, classLoader);
        }
        if (byteBufferArr.length != 1) {
            throw new IllegalArgumentException("Multi-dex InMemoryDexClassLoader requires API 27+".toString());
        }
        return new InMemoryDexClassLoader(byteBufferArr[0], classLoader);
    }

    private final ClassLoader fpSpawnStandardDiskClassLoader(String str, String str2, ClassLoader classLoader, File file) {
        String absolutePath;
        if (Build.VERSION.SDK_INT >= 26) {
            return new PathClassLoader(str, str2, classLoader);
        }
        if (file != null) {
            file.mkdirs();
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = null;
        }
        return new DexClassLoader(str, absolutePath, str2, classLoader);
    }

    private final void fpEnforceScanOnly(File file) {
        try {
            Result.Companion companion = Result.INSTANCE;
            DualEngineClassLoader dualEngineClassLoader = this;
            file.setWritable(false, false);
            Result.m511constructorimpl(Boolean.valueOf(file.setReadable(true, true)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final int fpOpDexOrder(String str) {
        if (Intrinsics.areEqual(str, "classes.dex")) {
            return 1;
        }
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removeSuffix(StringsKt.removePrefix(str, (CharSequence) "classes"), (CharSequence) ".dex"));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return Integer.MAX_VALUE;
    }
}
