package com.feng.springCaseAnalysis.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/21 10:54
 * @注释
 */
@Aspect
@Component
public class MyAdvice {
    private static final String userExpression = "execution(* com.feng.springCaseAnalysis.service.UserService.*(..))";

    @Before(userExpression)
    public void beforeAdvice() {
        System.out.println("Before通知 -- UserService 之前");
    }

    @Around(userExpression)
    public Object aroundAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("环绕通知 -- UserService 之前");
        Object result = joinPoint.proceed();
        System.out.println("环绕通知 -- UserService 之后");
        return result;
    }
}
