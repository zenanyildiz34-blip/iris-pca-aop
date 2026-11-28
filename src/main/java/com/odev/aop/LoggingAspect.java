package com.odev.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingAspect.class);

    @Around("within(com.odev.service..*)")
    public Object logMethods(ProceedingJoinPoint joinPoint) throws Throwable {

        String methodName = joinPoint.getSignature().toShortString();

        logger.info("Metot başladı: {}", methodName);

        try {

            Object result = joinPoint.proceed();

            logger.info("Metot başarıyla tamamlandı: {}", methodName);

            return result;

        } catch (Throwable error) {

            logger.error("Metotta hata oluştu: {}", methodName, error);

            throw error;
        }
    }
}