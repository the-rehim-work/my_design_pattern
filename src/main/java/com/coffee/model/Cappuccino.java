package com.coffee.model;

public class Cappuccino implements Coffee {
    private final String description = "Cappuccino";
    private final double cost = 4.00;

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