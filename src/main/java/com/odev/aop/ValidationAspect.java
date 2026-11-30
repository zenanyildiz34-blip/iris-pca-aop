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

            // Null kontrolü
            if (argument == null) {
                throw new DataValidationException("Veri null olamaz!");
            }

            // Boş metin kontrolü
            if (argument instanceof String text && text.isBlank()) {
                throw new DataValidationException("Boş metin gönderilemez!");
            }

            // Sayısal değer kontrolü
            if (argument instanceof Number number
                    && !Double.isFinite(number.doubleValue())) {
                throw new DataValidationException("Geçersiz sayısal değer!");
            }

            // Liste kontrolü
            if (argument instanceof Collection<?> collection) {

                if (collection.isEmpty()) {
                    throw new DataValidationException("Veri listesi boş olamaz!");
                }

                if (collection.contains(null)) {
                    throw new DataValidationException("Listede null veri bulunamaz!");
                }
            }

            // İki boyutlu matris kontrolü
            if (argument instanceof double[][] matrix) {

                if (matrix.length == 0) {
                    throw new DataValidationException("Matris boş olamaz!");
                }

                int columnCount = -1;

                for (double[] row : matrix) {

                    if (row == null) {
                        throw new DataValidationException("Matriste null satır bulunamaz!");
                    }

                    if (row.length == 0) {
                        throw new DataValidationException("Matris satırı boş olamaz!");
                    }

                    if (columnCount == -1) {
                        columnCount = row.length;
                    }

                    if (row.length != columnCount) {
                        throw new DataValidationException(
                                "Matris satırlarının sütun sayıları eşit olmalıdır!"
                        );
                    }

                    for (double value : row) {
                        if (!Double.isFinite(value)) {
                            throw new DataValidationException(
                                    "Matriste geçersiz sayısal değer bulunamaz!"
                            );
                        }
                    }
                }
            }

            // Diğer dizi kontrolleri
            else if (argument.getClass().isArray()) {

                if (Array.getLength(argument) == 0) {
                    throw new DataValidationException("Dizi boş olamaz!");
                }
            }
        }

        System.out.println("[VALIDATION] Veri kontrolleri başarılı.");

        return joinPoint.proceed();
    }
}