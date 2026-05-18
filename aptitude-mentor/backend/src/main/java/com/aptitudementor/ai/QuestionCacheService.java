package com.aptitudementor.ai;
import lombok.RequiredArgsConstructor;import org.springframework.data.redis.core.StringRedisTemplate;import org.springframework.stereotype.Service;import java.time.Duration;
@Service @RequiredArgsConstructor public class QuestionCacheService { private final StringRedisTemplate redis;
 public String get(String k){ return redis.opsForValue().get(k);} public void put(String k,String v){ redis.opsForValue().set(k,v,Duration.ofHours(24)); }}