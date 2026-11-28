package com.odev.aop;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionAspect {

    @AfterThrowing(
            pointcut = "within(com.odev.service..*)",
            throwing = "error"
    )
    public void handleException(Throwable error) {

        System.err.println("[ERROR] Bir hata oluştu!");

        System.err.println("Hata türü: " + error.getClass().getSimpleName());

        System.err.println("Hata mesajı: " + error.getMessage());
    }
}