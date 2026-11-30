package com.odev.aop;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionAspect {

    private static final Logger logger =
            LoggerFactory.getLogger(ExceptionAspect.class);

    @AfterThrowing(
            pointcut = "within(com.odev.service..*)",
            throwing = "error"
    )
    public void handleException(Throwable error) {

        logger.error("[ERROR] Bir hata oluştu!");
        logger.error("Hata türü: {}", error.getClass().getSimpleName());
        logger.error("Hata mesajı: {}", error.getMessage(), error);
    }
}