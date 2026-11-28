package com.odev.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger logger =
            LoggerFactory.getLogger(PerformanceAspect.class);

    private final MetricsRegistry metricsRegistry;

    public PerformanceAspect(MetricsRegistry metricsRegistry) {
        this.metricsRegistry = metricsRegistry;
    }

    @Around("@annotation(com.odev.aop.Timed)")
    public Object measureTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.nanoTime();

        try {

            return joinPoint.proceed();

        } finally {

            long duration = System.nanoTime() - start;

            String methodName = joinPoint.getSignature().toShortString();

            metricsRegistry.recordExecution(methodName, duration);

            logger.info(
                    "{} çalışma süresi: {} ms",
                    methodName,
                    duration / 1_000_000.0
            );
        }
    }
}