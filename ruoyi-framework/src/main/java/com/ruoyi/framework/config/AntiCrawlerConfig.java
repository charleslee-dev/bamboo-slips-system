package com.ruoyi.framework.config;

import com.ruoyi.framework.interceptor.AntiCrawlerInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 防爬虫拦截器配置
 */
@Configuration
public class AntiCrawlerConfig implements WebMvcConfigurer {

    @Autowired
    private AntiCrawlerInterceptor antiCrawlerInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(antiCrawlerInterceptor);
    }
}