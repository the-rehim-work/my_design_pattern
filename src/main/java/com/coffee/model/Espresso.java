package com.coffee.model;

public class Espresso implements Coffee {
    private final String description = "Espresso";
    private final double cost = 3.00;

    @Override
    public String getDescription() { return description; }

    @Override
    public double getCost() { return cost; }

    @Override
    public Coffee cloneOrder() {
        try { return (Coffee) super.clone(); }
        catch (CloneNotSupportedException e) { throw new RuntimeException(e); }
    }
}