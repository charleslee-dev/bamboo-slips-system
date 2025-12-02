package com.ruoyi.framework.interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
/**
 * 防爬虫拦截器
 */
@SuppressWarnings(value = { "unchecked", "rawtypes" })
@Component
public class AntiCrawlerInterceptor implements HandlerInterceptor {

    @Autowired
    public RedisTemplate redisTemplate;

    private static final String REQUEST_COUNT_KEY_PREFIX = "request_count_";
    private static final long REQUEST_INTERVAL = 60000; // 1 分钟（以毫秒为单位）
    private static final int MAX_REQUEST_COUNT = 15;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestPath = request.getRequestURI();
        // 初始化AntPathMatcher
        AntPathMatcher matcher = new AntPathMatcher();
        // 黑名单模式数组
        List<String> listPatterns = Arrays.asList(
                "/search/list/bambooSlips",
                "/search/info/bambooSlips/**",
                "/search/list/characterPattern",
                "/search/info/characterPattern/**",
                "/search/list/literatureResource",
                "/search/info/literatureResource/**"
        );
        boolean isAllowed = listPatterns.stream()
                .anyMatch(pattern -> matcher.match(pattern, requestPath));
        if(isAllowed) {
            String ipAddress = request.getRemoteAddr();
            String key = REQUEST_COUNT_KEY_PREFIX + ipAddress;

            // 获取当前访问次数
            Integer count = (Integer) redisTemplate.opsForValue().get(key);
            if (count == null) {
                count = 1;
                redisTemplate.opsForValue().set(key, count, REQUEST_INTERVAL, TimeUnit.MILLISECONDS);
            } else {
                if (count >= MAX_REQUEST_COUNT) {
                    redisTemplate.expire(key,24, TimeUnit.HOURS);
                    response.sendError(HttpServletResponse.SC_LENGTH_REQUIRED, "访问过于频繁，请稍后再试!");
                    return false;
                }
                count++;
                redisTemplate.opsForValue().increment(key);
            }
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {

    }
}
