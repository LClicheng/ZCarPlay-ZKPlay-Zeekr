package com.zcplay.ext.cinema;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FairPlayNative.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB=\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaMirrorLinker;", "", "loadPath", "Lkotlin/Function1;", "", "", "loadName", "apiVersion", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "value", "Lcom/zcplay/ext/cinema/MirrorLibraryState;", "state", "getState", "()Lcom/zcplay/ext/cinema/MirrorLibraryState;", "detail", "getDetail", "()Ljava/lang/String;", "ensureLoaded", "", "dir", "Ljava/io/File;", "log", "loadPrivateInstance", "source", "classify", "error", "", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaMirrorLinker {
    public static final String LIB_FILE = "libzcplay_airplay_fp.so";
    private static final String LIB_NAME = "zcplay_airplay_fp";
    private final Function0<Integer> apiVersion;
    private volatile String detail;
    private final Function1<String, Unit> loadName;
    private final Function1<String, Unit> loadPath;
    private volatile MirrorLibraryState state;

    /* JADX WARN: Multi-variable type inference failed */
    public CinemaMirrorLinker(Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function0<Integer> function0) {
        Intrinsics.checkNotNullParameter(function1, "loadPath");
        Intrinsics.checkNotNullParameter(function2, "loadName");
        Intrinsics.checkNotNullParameter(function0, "apiVersion");
        this.loadPath = function1;
        this.loadName = function2;
        this.apiVersion = function0;
        this.state = MirrorLibraryState.WAITING;
        this.detail = "";
    }

    public final MirrorLibraryState getState() {
        return this.state;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final synchronized boolean ensureLoaded(File dir, Function1<? super String, Unit> log) {
        Object objClassify;
        Intrinsics.checkNotNullParameter(log, "log");
        if (this.state == MirrorLibraryState.READY) {
            return true;
        }
        File file = dir != null ? new File(dir, LIB_FILE) : null;
        String str = "plugin";
        try {
            Result.Companion companion = Result.Companion;
            CinemaMirrorLinker cinemaMirrorLinker = this;
            if (file == null || !file.isFile()) {
                str = "classloader";
                this.loadName.invoke(LIB_NAME);
            } else {
                try {
                    Function1<String, Unit> function1 = this.loadPath;
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    function1.invoke(absolutePath);
                } catch (UnsatisfiedLinkError e) {
                    if (classify(e) != MirrorLibraryState.IN_USE) {
                        throw e;
                    }
                    str = "isolated";
                    fpPullPrivateInstance(file);
                }
            }
            int iIntValue = ((Number) this.apiVersion.invoke()).intValue();
            this.detail = "api=" + iIntValue;
            objClassify = Result.constructor-impl(iIntValue == 1 ? MirrorLibraryState.READY : MirrorLibraryState.API);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objClassify = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(objClassify);
        if (th2 != null) {
            String simpleName = th2.getClass().getSimpleName();
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            this.detail = simpleName + ": " + StringsKt.take(message, 400);
            objClassify = classify(th2);
        }
        MirrorLibraryState mirrorLibraryState = (MirrorLibraryState) objClassify;
        this.state = mirrorLibraryState;
        try {
            Result.Companion companion3 = Result.Companion;
            CinemaMirrorLinker cinemaMirrorLinker2 = this;
            String name = dir != null ? dir.getName() : null;
            log.invoke("Mirror library " + mirrorLibraryState + " via=" + ((Object) str) + " abi=" + name + " " + this.detail);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        return mirrorLibraryState == MirrorLibraryState.READY;
    }

    private final void fpPullPrivateInstance(File file) throws IOException {
        long length = file.length();
        if (1 > length || length >= 4194305) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] bytes = FilesKt.readBytes(file);
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        File fileCreateTempFile = File.createTempFile("zk-airplay-", ".so", parentFile);
        try {
            Intrinsics.checkNotNull(fileCreateTempFile);
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                FileOutputStream fileOutputStream2 = fileOutputStream;
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IllegalStateException("Cannot protect native instance".toString());
                }
                fileOutputStream2.write(bytes);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                if (!Arrays.equals(FilesKt.readBytes(fileCreateTempFile), bytes)) {
                    throw new IllegalStateException("Native instance differs from verified library".toString());
                }
                Function1<String, Unit> function1 = this.loadPath;
                String absolutePath = fileCreateTempFile.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                function1.invoke(absolutePath);
                try {
                    Result.Companion companion = Result.Companion;
                    CinemaMirrorLinker cinemaMirrorLinker = this;
                    if (!fileCreateTempFile.delete() && File.separatorChar == '\\') {
                        fileCreateTempFile.setWritable(true, true);
                        fileCreateTempFile.delete();
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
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
                Result.Companion companion3 = Result.Companion;
                if (!fileCreateTempFile.delete() && File.separatorChar == '\\') {
                    fileCreateTempFile.setWritable(true, true);
                    fileCreateTempFile.delete();
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th5));
            }
            throw th4;
        }
    }

    private final MirrorLibraryState classify(Throwable error) {
        String message = error.getMessage();
        if (message == null) {
            message = "";
        }
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = message.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        if (StringsKt.contains$default(str, "already loaded", false, 2, (Object) null) || StringsKt.contains$default(str, "already opened", false, 2, (Object) null) || StringsKt.contains$default(str, "another classloader", false, 2, (Object) null) || StringsKt.contains$default(str, "another class loader", false, 2, (Object) null) || StringsKt.contains$default(str, "can't open in classloader", false, 2, (Object) null)) {
            return MirrorLibraryState.IN_USE;
        }
        if (StringsKt.contains$default(str, "wrong elf", false, 2, (Object) null) || StringsKt.contains$default(str, "elfclass", false, 2, (Object) null) || StringsKt.contains$default(str, "is 32-bit", false, 2, (Object) null) || StringsKt.contains$default(str, "is 64-bit", false, 2, (Object) null) || StringsKt.contains$default(str, "unexpected e_machine", false, 2, (Object) null)) {
            return MirrorLibraryState.ABI;
        }
        if ((error instanceof SecurityException) || StringsKt.contains$default(str, "permission denied", false, 2, (Object) null) || StringsKt.contains$default(str, "not accessible for the namespace", false, 2, (Object) null)) {
            return MirrorLibraryState.DENIED;
        }
        if (StringsKt.contains$default(str, "cannot locate symbol", false, 2, (Object) null) || StringsKt.contains$default(str, "no implementation found", false, 2, (Object) null) || StringsKt.contains$default(str, "undefined symbol", false, 2, (Object) null) || StringsKt.contains$default(str, "needed by", false, 2, (Object) null)) {
            return MirrorLibraryState.SYMBOL;
        }
        if ((error instanceof FileNotFoundException) || StringsKt.contains$default(str, "not found", false, 2, (Object) null) || StringsKt.contains$default(str, "no zcplay_airplay_fp in", false, 2, (Object) null) || StringsKt.contains$default(str, "couldn't find", false, 2, (Object) null) || StringsKt.contains$default(str, "no such file", false, 2, (Object) null)) {
            return MirrorLibraryState.MISSING;
        }
        return MirrorLibraryState.FAILED;
    }
}
