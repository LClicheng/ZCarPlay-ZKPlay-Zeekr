package com.shilapi.xcertplay.network;

import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.WeakHashMap;

/**
 * 无线 AirPlay 传输守护辅助类：
 * 1. 隔离副地址监听（additionalServers）异常，避免 IPv6 等辅助监听波动误杀主监听与在线 CarPlay 会话。
 * 2. 追踪每个 CarPlayVpnService 关联的外部活跃会话，消除 P2P 断开时 onSessionEnded 与 Socket closed 重复竞态上报。
 */
public final class VpnTransportGuard {
    private static final Object LOCK = new Object();
    private static final WeakHashMap<Object, IdentityHashMap<Object, Boolean>> EXTERNAL_SESSIONS = new WeakHashMap<>();

    private VpnTransportGuard() {
    }

    public static boolean isSocketClosedMessage(String message) {
        if (message == null) {
            return false;
        }
        return "socket closed".equalsIgnoreCase(message.trim());
    }

    public static void onSessionAdded(Object service, Object session, boolean notifiesListener) {
        if (service == null || session == null || !notifiesListener) {
            return;
        }
        synchronized (LOCK) {
            IdentityHashMap<Object, Boolean> set = EXTERNAL_SESSIONS.get(service);
            if (set == null) {
                set = new IdentityHashMap<>();
                EXTERNAL_SESSIONS.put(service, set);
            }
            set.put(session, Boolean.TRUE);
        }
    }

    public static void onSessionRemoved(Object service, Object session) {
        if (service == null || session == null) {
            return;
        }
        synchronized (LOCK) {
            IdentityHashMap<Object, Boolean> set = EXTERNAL_SESSIONS.get(service);
            if (set != null) {
                set.remove(session);
                if (set.isEmpty()) {
                    EXTERNAL_SESSIONS.remove(service);
                }
            }
        }
    }

    public static boolean hasExternalSessions(Object service) {
        if (service == null) {
            return false;
        }
        synchronized (LOCK) {
            IdentityHashMap<Object, Boolean> set = EXTERNAL_SESSIONS.get(service);
            return set != null && !set.isEmpty();
        }
    }

    public static void clearSessions(Object service) {
        if (service == null) {
            return;
        }
        synchronized (LOCK) {
            EXTERNAL_SESSIONS.remove(service);
        }
    }

    /**
     * 当主监听发生 Socket closed（典型为 P2P 网卡下线内核销毁套接字）且本次释放已同步关闭活跃外部会话时，
     * 活跃会话自身的 onSessionEnded 已负责状态清理与自动重连，无需再并发抛出重复的 Socket closed 传输异常。
     */
    public static boolean shouldSuppressTransportErrorOnTeardown(String message, boolean hadExternalSessions) {
        return hadExternalSessions && isSocketClosedMessage(message);
    }

    /**
     * 主界面侧兜底去重：若会话已结束且已排程重连（或菜单打开时已标记待恢复），
     * 忽略紧随其后到达的尾随 Socket closed 异常，避免重复弹窗/误报与覆盖界面状态。
     */
    public static boolean shouldSuppressDuplicateHostError(
            String message,
            boolean hasActiveSession,
            boolean reconnectScheduled,
            boolean menuOpen,
            boolean recoveryPendingAfterMenu) {
        if (!isSocketClosedMessage(message) || hasActiveSession) {
            return false;
        }
        return reconnectScheduled || (menuOpen && recoveryPendingAfterMenu);
    }

    /**
     * 从 additionalServers 列表按引用移除已失效的副监听套接字并安全关闭。
     */
    public static List<ServerSocket> removeAndCloseSecondary(
            List<? extends ServerSocket> additionalServers,
            ServerSocket failed) {
        if (failed != null) {
            try {
                failed.close();
            } catch (Throwable ignored) {
            }
        }
        if (additionalServers == null || additionalServers.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<ServerSocket> kept = new ArrayList<>(additionalServers.size());
        for (ServerSocket s : additionalServers) {
            if (s != null && s != failed) {
                kept.add(s);
            }
        }
        return kept;
    }

    static void resetForTests() {
        synchronized (LOCK) {
            EXTERNAL_SESSIONS.clear();
        }
    }
}
