package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: FairPlayNative.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/zcplay/ext/cinema/MirrorLibraryState;", "", "message", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "WAITING", "READY", "MISSING", "IN_USE", "ABI", "API", "SYMBOL", "DENIED", "FAILED", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MirrorLibraryState {
    WAITING("正在初始化镜像引擎"),
    READY("镜像引擎就绪"),
    MISSING("未找到镜像库，请重新导入插件"),
    IN_USE("旧实例占用镜像库，请重启应用"),
    ABI("镜像库架构不兼容"),
    API("镜像库接口版本不匹配"),
    SYMBOL("镜像库接口或依赖缺失"),
    DENIED("系统拒绝加载镜像库"),
    FAILED("镜像库加载失败，点刷新广播重试");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String message;

    public static EnumEntries<MirrorLibraryState> getEntries() {
        return $ENTRIES;
    }

    MirrorLibraryState(String str) {
        this.message = str;
    }

    public final String getMessage() {
        return this.message;
    }
}
