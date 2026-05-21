package com.example.it211_ss7_ls1;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* com.example.it211_ss7_ls1.TransactionService.*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();

        long executionTime = endTime - startTime;

        String methodName =
                joinPoint.getSignature().getName();

        System.out.println(
                "LOG: " + methodName
                        + " chạy trong "
                        + executionTime
                        + " ms");

        return result;
    }
}