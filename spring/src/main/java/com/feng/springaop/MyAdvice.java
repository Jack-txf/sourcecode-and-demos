package com.feng.springaop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/16
 */
@Component
@Aspect
public class MyAdvice {
    private static final String dogExpression = "execution(* com.feng.springaop.*.wangwang*(..))";

    // @Pointcut(dogExpression)
    // public void pointCut() {}

    @Around(dogExpression)
    public Object aroundAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("##########【DOG-环绕通知中的前置通知】##########");
        Object returnVale = joinPoint.proceed();
        System.out.println("##########【DOG-环绕通知中的后置通知】##########");
        return returnVale;
    }
}
