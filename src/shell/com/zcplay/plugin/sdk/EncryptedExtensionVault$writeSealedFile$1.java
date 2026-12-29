package com.zcplay.plugin.sdk;

import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EncryptedExtensionVault.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class EncryptedExtensionVault$writeSealedFile$1 extends FunctionReferenceImpl implements Function2<File, File, Unit> {
    EncryptedExtensionVault$writeSealedFile$1(Object obj) {
        super(2, obj, EncryptedExtensionVault.class, "replaceVaultFile", "replaceVaultFile(Ljava/io/File;Ljava/io/File;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(File file, File file2) throws IOException {
        invoke2(file, file2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(File p0, File p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((EncryptedExtensionVault) this.receiver).replaceVaultFile(p0, p1);
    }
}
