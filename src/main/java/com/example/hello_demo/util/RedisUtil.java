package com.example.hello_demo.util;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import java.util.concurrent.TimeUnit;

@Component
public class RedisUtil {
    private final StringRedisTemplate redisTemplate;

    public RedisUtil(StringRedisTemplate redisTemplate){
        this.redisTemplate = redisTemplate;
    }

    //把token加入黑名单，存活时间和token过期时间一致
    public void addToBlacklist(String token,long expireSeconds){
        redisTemplate.opsForValue().set("blacklist:"+token,"1",expireSeconds,TimeUnit.SECONDS);
    }

    //判断token是否在黑名单里面
    public boolean isBlacklisted(String token){
        return Boolean.TRUE.equals(redisTemplate.hasKey("blacklist:" + token));
    }
}
