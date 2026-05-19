package com.pluralsight.Models;

public class Jewelry extends FixedAsset {
    private final double karat;

    public Jewelry(String name, double marketValue, double karat) {
        super(name, marketValue);
        this.karat = karat;
    }

    public double getKarat() {
        return karat;
    }

    @Override
    public double getValue() {
        return getMarketValue() * (karat / 24.0);
    }
}
