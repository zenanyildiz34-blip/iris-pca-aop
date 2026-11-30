package com.odev.aop;

import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;
import java.util.Map;

@Component
public class MetricsRegistry {

    private final Map<String, Metric> metrics = new ConcurrentHashMap<>();

    public void recordExecution(String methodName, long duration) {

        Metric metric = metrics.computeIfAbsent(
                methodName,
                key -> new Metric()
        );

        metric.count.increment();
        metric.totalTime.add(duration);

        metric.maxTime.accumulateAndGet(
                duration,
                Math::max
        );
    }

    public void printMetrics() {

        System.out.println("\n===== PERFORMANS METRİKLERİ =====");

        metrics.forEach((method, metric) -> {

            long count = metric.count.sum();
            long total = metric.totalTime.sum();

            double average = count == 0 ? 0 : (double) total / count;

            System.out.println("Metot: " + method);
            System.out.println("Çağrılma sayısı: " + count);
            System.out.println("Toplam süre (ms): " + total / 1_000_000.0);
            System.out.println("Ortalama süre (ms): " + average / 1_000_000.0);
            System.out.println("Maksimum süre (ms): " + metric.maxTime.get() / 1_000_000.0);

        });
    }

    private static class Metric {

        private final LongAdder count = new LongAdder();
        private final LongAdder totalTime = new LongAdder();
        private final AtomicLong maxTime = new AtomicLong();

    }
}