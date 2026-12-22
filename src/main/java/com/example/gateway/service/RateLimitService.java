package com.example.gateway.service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.time.Duration;
@Service
public class RateLimitService {
 private final StringRedisTemplate redis;
 @Value("${gateway.rate-limit:10}") private int limit;
 @Value("${gateway.rate-window-seconds:60}") private int seconds;
 public RateLimitService(StringRedisTemplate r){redis=r;}
 public boolean allow(Long clientId){
  String key="rate:"+clientId; Long count=redis.opsForValue().increment(key);
  if(count!=null&&count==1)redis.expire(key,Duration.ofSeconds(seconds));
  return count!=null&&count<=limit;
 }
 public int getLimit(){return limit;} public int getSeconds(){return seconds;}
}
