package com.zcplay.shell.runtime;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 局域网模块传输配对码防爆破与常量时间比对辅助类。
 * 连续错误达到 5 次后返回 true，由调用方立即关闭本次传输会话。
 */
public final class LanTransferGuard {
    public static final int MAX_WRONG_CODES = 5;
    private static final ConcurrentHashMap<String, AtomicInteger> WRONG_COUNTS = new ConcurrentHashMap<>();

    private LanTransferGuard() {}

    public static boolean constantTimeEquals(String provided, String expected) {
        if (provided == null || expected == null || expected.isEmpty()) {
            return false;
        }
        byte[] a = provided.getBytes(StandardCharsets.UTF_8);
        byte[] b = expected.getBytes(StandardCharsets.UTF_8);
        return MessageDigest.isEqual(a, b);
    }

    /**
     * 记录一次错误配对码尝试。返回 true 表示已达到错误上限，应立即关闭会话。
     */
    public static boolean recordFailureAndShouldLock(String token) {
        if (token == null || token.isEmpty()) {
            return true;
        }
        AtomicInteger counter = WRONG_COUNTS.computeIfAbsent(token, k -> new AtomicInteger(0));
        int count = counter.incrementAndGet();
        if (count >= MAX_WRONG_CODES) {
            WRONG_COUNTS.remove(token);
            return true;
        }
        return false;
    }

    public static void reset(String token) {
        if (token != null && !token.isEmpty()) {
            WRONG_COUNTS.remove(token);
        }
    }
}
