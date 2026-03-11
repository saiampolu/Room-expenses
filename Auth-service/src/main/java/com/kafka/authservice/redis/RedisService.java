package com.kafka.authservice.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;

@Configuration
@RequiredArgsConstructor
public class RedisService {

    private StringRedisTemplate redisTemplate;

    public void blacklistToken(String token){
        redisTemplate.opsForValue().set(token,"revoked");
    }

    public boolean isBlacklisted(String token){
        return redisTemplate.hasKey(token);
    }
}
