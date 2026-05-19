package com.pluralsight.Models;

import com.pluralsight.interfaces.Valuable;

import java.util.List;

public class Portfolio {
    private final String portfolioName;
    private final String owner;
    private final List<Valuable> assets;

    public Portfolio(String portfolioName, String owner, List<Valuable> assets) {
        this.portfolioName = portfolioName;
        this.owner = owner;
        this.assets = assets;
    }

    public String getPortfolioName() {
        return portfolioName;
    }

    public String getOwner() {
        return owner;
    }

    public List<Valuable> getAssets() {
        return assets;
    }

    public double getNetWorth() {
        return assets.stream().mapToDouble(Valuable::getValue).sum();
    }

    @Override
    public String toString() {
        return String.format("""
                Portfolio name: %s
                Owner: %s
                Portfolio worth: $%.2f
                """, portfolioName, owner, getNetWorth());
    }
}

