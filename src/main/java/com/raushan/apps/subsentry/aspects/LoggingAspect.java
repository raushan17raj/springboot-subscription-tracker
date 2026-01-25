package com.raushan.apps.subsentry.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Around("execution(* com.raushan.apps.subsentry.services.*.*(..))")
    public Object logBeforeAndAfter(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        log.info("Process started for method: {}",proceedingJoinPoint.getSignature().getName());
        Long startTime = System.currentTimeMillis();
        Object result = proceedingJoinPoint.proceed();
        log.info("Process ended for method: {} | time taken: {} ms",
                proceedingJoinPoint.getSignature().getName(),
                System.currentTimeMillis() - startTime);

        return result;
    }
}