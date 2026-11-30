package com.odev.service;

import org.springframework.stereotype.Service;
import com.odev.aop.Timed;
import com.odev.aop.ValidateData;

@Service
public class PreprocessingService {

    @Timed
    @ValidateData
    public double[][] standardize(double[][] X) {
        int n = X.length, d = X[0].length;
        double[][] Z = new double[n][d];
        for (int j = 0; j < d; j++) {
            double mean = 0, var = 0;
            for (double[] r : X) mean += r[j];
            mean /= n;
            for (double[] r : X) var += Math.pow(r[j] - mean, 2);
            double std = Math.sqrt(var / (n - 1));
            for (int i = 0; i < n; i++) Z[i][j] = (X[i][j] - mean) / std;
        }
        return Z;
    }
}