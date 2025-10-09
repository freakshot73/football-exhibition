package com.example.football_exhibition.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class AuditAspect {
    @Before("execution(* com.example.football_exhibition.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        log.debug("Entering service: {} - {}", joinPoint.getSignature().getDeclaringTypeName(), joinPoint.getSignature().getName());
    }

    @AfterReturning(pointcut = "execution(* com.example.football_exhibition.service.*.*(..))", returning = "result")
    public void logAfter(JoinPoint joinPoint, Object result) {
        log.debug("Exiting service: {} - {}; Returned: {}", joinPoint.getSignature().getDeclaringTypeName(), joinPoint.getSignature().getName(), result != null ? "success" : "null");
    }

    @AfterThrowing(pointcut = "execution(* com.example.football_exhibition.service.*.*(..))", throwing = "ex")
    public void logException(JoinPoint joinPoint, Exception ex) {
        log.error("Service exception in {} - {}: {}", joinPoint.getSignature().getDeclaringTypeName(), joinPoint.getSignature().getName(), ex.getMessage());
    }
}
