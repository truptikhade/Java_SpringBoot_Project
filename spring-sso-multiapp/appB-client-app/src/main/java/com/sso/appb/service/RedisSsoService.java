package com.sso.appb.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RedisSsoService {
    private final RedisTemplate<String, String> redis;

    public RedisSsoService(RedisTemplate<String, String> redis) {
        this.redis = redis;
    }

    public Optional<String> validate(String token) {
        String key = "sso:token:" + token;
        String val = redis.opsForValue().get(key);
        return Optional.ofNullable(val);
    }
}
