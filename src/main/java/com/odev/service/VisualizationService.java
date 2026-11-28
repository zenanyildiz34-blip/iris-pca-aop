package com.odev.service;

import com.odev.model.PcaResult;
import org.knowm.xchart.*;
import org.knowm.xchart.style.markers.SeriesMarkers;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

@Service
public class VisualizationService {

    public void plotScatter(PcaResult r, String[] labels, String file) throws IOException {
        XYChart chart = new XYChartBuilder().width(800).height(600)
                .title("Iris PCA: PC1 - PC2")
                .xAxisTitle(String.format("PC1 (%%%.1f)", r.explainedVariance()[0] * 100))
                .yAxisTitle(String.format("PC2 (%%%.1f)", r.explainedVariance()[1] * 100))
                .build();
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Scatter);

        for (String sp : new LinkedHashSet<>(Arrays.asList(labels))) {
            List<Double> x = new ArrayList<>();
            List<Double> y = new ArrayList<>();
            for (int i = 0; i < labels.length; i++) {
                if (labels[i].equals(sp)) {
                    x.add(r.projected()[i][0]);
                    y.add(r.projected()[i][1]);
                }
            }
            XYSeries s = chart.addSeries(sp, x, y);
            s.setMarker(SeriesMarkers.CIRCLE);
        }
        BitmapEncoder.saveBitmap(chart, file, BitmapEncoder.BitmapFormat.PNG);
    }

    public void plotScree(PcaResult r, String file) throws IOException {
        CategoryChart chart = new CategoryChartBuilder().width(800).height(600)
                .title("Scree Plot: Açıklanan Varyans")
                .xAxisTitle("Temel Bileşen").yAxisTitle("Açıklanan Varyans (%)")
                .build();

        List<String> names = new ArrayList<>();
        List<Double> values = new ArrayList<>();
        for (int i = 0; i < r.explainedVariance().length; i++) {
            names.add("PC" + (i + 1));
            values.add(r.explainedVariance()[i] * 100);
        }
        chart.addSeries("Varyans", names, values);
        chart.getStyler().setLegendVisible(false);
        BitmapEncoder.saveBitmap(chart, file, BitmapEncoder.BitmapFormat.PNG);
    }
}