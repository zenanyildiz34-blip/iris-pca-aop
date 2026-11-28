package com.odev.model;

public record PcaResult(double[][] projected, double[] eigenvalues,
                        double[] explainedVariance, double[][] components) {}