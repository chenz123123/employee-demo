package com.demo.config;

import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 内存幂等 Token 管理器（仅用于演示，生产环境请使用 Redis）
 */
@Component
public class IdempotentTokenManager {

    // 存储 token -> 过期时间戳 (ms)
    private final Map<String, Long> tokenStore = new ConcurrentHashMap<>();
    private static final long EXPIRATION_MS = 30 * 60 * 1000; // 30分钟

    public String createToken() {
        String token = UUID.randomUUID().toString();
        tokenStore.put(token, System.currentTimeMillis() + EXPIRATION_MS);
        return token;
    }

    public boolean isValidAndRemove(String token) {
        if (token == null) {
            return false;
        }
        Long expireTime = tokenStore.remove(token);
        if (expireTime == null) return false;
        if (System.currentTimeMillis() > expireTime) return false;
        return true;
    }
}