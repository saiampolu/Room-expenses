package com.kafka.apigateway.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RedisService {

    private final StringRedisTemplate redisTemplate;

    private static final int RATE_LIMIT=100;
    private static final int WINDOW_SECONDS=60;
    public boolean incrementRequestCount(String ip){
        String key = "rate_limit:"+ip;
        long count = redisTemplate.opsForValue().increment(key);
        if(count == 1){
            redisTemplate.expire(key, WINDOW_SECONDS, TimeUnit.SECONDS);
        }
        return count <= RATE_LIMIT;
    }

}
