package com.odev;

import com.odev.model.IrisData;
import com.odev.model.PcaResult;
import com.odev.service.DataLoaderService;
import com.odev.service.PcaService;
import com.odev.service.PreprocessingService;
import com.odev.service.VisualizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.odev.aop.MetricsRegistry;

@SpringBootApplication
public class Application implements CommandLineRunner {

    @Autowired DataLoaderService loader;
    @Autowired PreprocessingService prep;
    @Autowired PcaService pca;
    @Autowired VisualizationService viz;
    @Autowired MetricsRegistry metricsRegistry;

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        IrisData data = loader.load("iris.csv");
        System.out.println("Okunan satır sayısı: " + data.features().length);

        double[][] Z = prep.standardize(data.features());
        PcaResult r = pca.fit(Z, 2);

        double toplam = 0;
        for (int i = 0; i < r.eigenvalues().length; i++) {
            System.out.printf("PC%d: özdeğer=%.4f  açıklanan varyans=%%%.2f%n",
                    i + 1, r.eigenvalues()[i], r.explainedVariance()[i] * 100);
            toplam += r.eigenvalues()[i];
        }
        System.out.println("Özdeğerler toplamı (4 olmalı): " + toplam);

        viz.plotScatter(r, data.labels(), "pca_scatter.png");
        viz.plotScree(r, "pca_scree.png");
        System.out.println("Grafikler olusturuldu: pca_scatter.png, pca_scree.png");
        metricsRegistry.printMetrics();
    }
}