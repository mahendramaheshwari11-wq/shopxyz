package com.example.moviebooking.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@ConditionalOnBean(StringRedisTemplate.class)
public class SeatLockService {

    private final StringRedisTemplate redisTemplate;

    public SeatLockService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean lockShow(Long showId) {
        String key = "lock:show:" + showId;
        Boolean locked = redisTemplate
                .opsForValue()
                .setIfAbsent(key, "LOCKED", Duration.ofSeconds(10));
        return Boolean.TRUE.equals(locked);
    }

    public void unlockShow(Long showId) {
        redisTemplate.delete("lock:show:" + showId);
    }
}
