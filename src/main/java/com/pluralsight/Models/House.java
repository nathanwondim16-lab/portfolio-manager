package com.pluralsight.Models;

import java.time.LocalDate;

public class House extends FixedAsset {
    private final int yearBuilt;
    private final int squareFeet;
    private final int bedrooms;

    public House(String name, double marketValue, int yearBuilt, int squareFeet, int bedrooms) {
        super(name, marketValue);
        this.yearBuilt = yearBuilt;
        this.squareFeet = squareFeet;
        this.bedrooms = bedrooms;
    }

    public int getYearBuilt() {
        return yearBuilt;
    }

    public int getSquareFeet() {
        return squareFeet;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    @Override
    public double getValue() {
        return (squareFeet * 200) + (bedrooms * 5000) - ((LocalDate.now().getYear() - yearBuilt) * 500);
    }
}
