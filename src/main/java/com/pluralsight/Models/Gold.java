package com.pluralsight.Models;

public class Gold extends FixedAsset{
    private final double ounces;

    public Gold(String name, double pricePerOunce, double ounces) {
        super(name, pricePerOunce);
        this.ounces = ounces;
    }

    public double getOunces() {
        return ounces;
    }

    @Override
    public double getValue() {
        return getMarketValue() * ounces;
    }
}
