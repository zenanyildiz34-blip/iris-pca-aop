package com.odev.service;

import com.odev.model.IrisData;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import com.odev.aop.Timed;
import com.odev.aop.ValidateData;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class DataLoaderService {

    @Timed
    @ValidateData
    public IrisData load(String path) throws IOException {
        List<double[]> rows = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new ClassPathResource(path).getInputStream()))) {
            br.readLine(); // başlık satırını atla
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] p = line.split(",");
                rows.add(new double[]{
                        Double.parseDouble(p[0]), Double.parseDouble(p[1]),
                        Double.parseDouble(p[2]), Double.parseDouble(p[3])});
                labels.add(p[4].trim());
            }
        }
        return new IrisData(
                rows.toArray(new double[0][]),
                labels.toArray(new String[0]),
                new String[]{"sepal_length", "sepal_width", "petal_length", "petal_width"});
    }
}
