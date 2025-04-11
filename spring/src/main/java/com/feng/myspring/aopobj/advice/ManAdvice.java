package com.feng.myspring.aopobj.advice;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/11 11:11
 * @注释
 */
@Component
@Aspect
public class ManAdvice {
    private static final String manExpression = "execution(* com.feng.myspring.aopobj.*.aopManSay*(..))";
    //前置通知
    //@Before(manExpression)
    //public void beforeAdvice(JoinPoint joinPoint){
    //    System.out.println("========== 【man前置通知】 ==========");
    //}
    //
    ////后置通知：方法正常执行后，有返回值，执行该后置通知：如果该方法执行出现异常，则不执行该后置通知
    //@AfterReturning(value = manExpression,returning = "returnVal")
    //public void afterReturningAdvice(JoinPoint joinPoint,Object returnVal){
    //    System.out.println("========== 【man后置通知】 ==========");
    //}
    //
    ////后置通知
    //@After(manExpression)
    //public void afterAdvice(JoinPoint joinPoint){
    //    System.out.println("========== 【man后置通知】 ==========");
    //}

    //环绕通知
    @Around(manExpression)
    public Object aroundAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("##########【环绕通知中的前置通知】##########");
        Object returnVale = joinPoint.proceed();
        System.out.println("##########【环绕通知中的后置通知】##########");
        return returnVale;
    }

    // 异常通知：方法出现异常时，执行该通知
    //@AfterThrowing(value = manExpression,throwing = "ex")
    //public void throwAdvice(JoinPoint joinPoint, Exception ex){
    //    System.out.println("********** 【man异常通知】执行开始 **********");
    //    System.out.println("出现异常：" + ex.getMessage());
    //    System.out.println("********** 【man异常通知】执行结束 **********");
    //}
}
