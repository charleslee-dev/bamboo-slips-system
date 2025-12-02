package com.ruoyi.aspect;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.system.service.UserSearchRecordService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SearchRecordAspect {

    @Autowired
    private UserSearchRecordService userSearchRecordService;

    private String requestParams;
    private String methodName;

    @Before("execution(* com.ruoyi.web.controller.search.SearchListController.*Query (..))")
    public void doBefore(JoinPoint joinPoint) {
        this.methodName = joinPoint.getSignature().getName();
        this.requestParams = JSON.toJSONString(joinPoint.getArgs()[0]);
    }

    @AfterReturning(value = "execution(* com.ruoyi.web.controller.search.SearchListController.*Query(..))", returning = "returning")
    public void doReturn(Object returning) {
        try {
            int searchType = 1;
            if (this.methodName.contains("characterPattern")) {
                searchType = 2;
            } else if (this.methodName.contains("electronicRecordInfo")) {
                searchType = 3;
            } else if (this.methodName.contains("literatureResource")) {
                searchType = 4;
            } else if (this.methodName.contains("expertInfo")) {
                searchType = 5;
            }
            userSearchRecordService.insertSearchRecord(searchType, this.requestParams, JSON.toJSONString(returning));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
