package com.odev.service;

import com.odev.model.PcaResult;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.EigenDecomposition;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.stat.correlation.Covariance;
import org.springframework.stereotype.Service;
import com.odev.aop.Timed;
import com.odev.aop.ValidateData;

import java.util.Arrays;

@Service
public class PcaService {

    @Timed
    @ValidateData
    public PcaResult fit(double[][] Z, int k) {
        RealMatrix X = new Array2DRowRealMatrix(Z);

        // 1) Kovaryans matrisi (4x4)
        RealMatrix cov = new Covariance(X).getCovarianceMatrix();

        // 2) Özdeğer / özvektör ayrışımı
        EigenDecomposition eig = new EigenDecomposition(cov);

        int d = Z[0].length;
        Integer[] idx = new Integer[d];
        for (int i = 0; i < d; i++) idx[i] = i;
        // 3) Özdeğerleri büyükten küçüğe sırala
        Arrays.sort(idx, (a, b) -> Double.compare(
                eig.getRealEigenvalue(b), eig.getRealEigenvalue(a)));

        double total = 0;
        for (int i = 0; i < d; i++) total += eig.getRealEigenvalue(i);

        double[] vals = new double[d];
        double[] ratio = new double[d];
        double[][] W = new double[d][k];
        for (int r = 0; r < d; r++) {
            vals[r] = eig.getRealEigenvalue(idx[r]);
            ratio[r] = vals[r] / total;
            if (r < k) {
                double[] v = eig.getEigenvector(idx[r]).toArray();
                for (int i = 0; i < d; i++) W[i][r] = v[i];
            }
        }

        // 4) Projeksiyon: 150x4 çarpı 4xk = 150xk
        double[][] projected = X.multiply(new Array2DRowRealMatrix(W)).getData();
        return new PcaResult(projected, vals, ratio, W);
    }
}