package com.zcplay.shell.runtime;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionRestore.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/zcplay/shell/runtime/MissingExtensionDependency;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", TtmlNode.ATTR_ID, "", "minimum", "", "<init>", "(Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getMinimum", "()I", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MissingExtensionDependency extends IllegalStateException {
    private final String id;
    private final int minimum;

    public final String getId() {
        return this.id;
    }

    public final int getMinimum() {
        return this.minimum;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissingExtensionDependency(String id, int i) {
        super((Intrinsics.areEqual(id, "ext-vehicle-telemetry") && i == 20000) ? "请先安装并启用「车况数据与车辆GPS/轮速」2.0.0 或更高版本 (vehicle wheel-speed plugin required)" : "extension-dependency:" + id + ":" + i);
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.minimum = i;
    }
}
