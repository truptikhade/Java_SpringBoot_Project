package com.sso.appa.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

@Service
public class RedisSsoService {
    private final RedisTemplate<String, String> redis;

    public RedisSsoService(RedisTemplate<String, String> redis) {
        this.redis = redis;
    }

    public String issueToken(String username, Duration ttl) {
        String token = UUID.randomUUID().toString();
        redis.opsForValue().set("sso:token:" + token, username, ttl);
        return token;
    }

    public Optional<String> validate(String token) {
        String key = "sso:token:" + token;
        String val = redis.opsForValue().get(key);
        return Optional.ofNullable(val);
    }

    public void revoke(String token) {
        redis.delete("sso:token:" + token);
    }
}
