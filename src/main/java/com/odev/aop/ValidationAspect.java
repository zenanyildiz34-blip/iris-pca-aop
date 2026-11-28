package com.odev.aop;

import com.odev.exception.DataValidationException;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.lang.reflect.Array;
import java.util.Collection;

@Aspect
@Component
public class ValidationAspect {

    @Around("@annotation(com.odev.aop.ValidateData)")
    public Object validateData(ProceedingJoinPoint joinPoint) throws Throwable {

        Object[] arguments = joinPoint.getArgs();

        for (Object argument : arguments) {

            if (argument == null) {
                throw new DataValidationException("Veri null olamaz!");
            }

            if (argument instanceof String text && text.isBlank()) {
                throw new DataValidationException("Boş metin gönderilemez!");
            }

            if (argument instanceof Number number
                    && !Double.isFinite(number.doubleValue())) {
                throw new DataValidationException("Geçersiz sayısal değer!");
            }

            if (argument instanceof Collection<?> collection) {

                if (collection.isEmpty()) {
                    throw new DataValidationException("Veri listesi boş olamaz!");
                }

                if (collection.contains(null)) {
                    throw new DataValidationException("Listede null veri bulunamaz!");
                }
            }

            if (argument.getClass().isArray()) {

                if (Array.getLength(argument) == 0) {
                    throw new DataValidationException("Dizi boş olamaz!");
                }
            }
        }

        System.out.println("[VALIDATION] Veri kontrolleri başarılı.");

        return joinPoint.proceed();
    }
}