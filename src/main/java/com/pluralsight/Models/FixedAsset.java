package com.pluralsight.Models;

import com.pluralsight.interfaces.Valuable;

public abstract class FixedAsset implements Valuable {
    private final String name;
    private final double marketValue;

    public FixedAsset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

    public String getName() {
        return name;
    }

    public double getMarketValue() {
        return marketValue;
    }
}
