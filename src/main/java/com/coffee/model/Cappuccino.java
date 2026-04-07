package com.coffee.model;

public class Cappuccino implements Coffee {
    private String description = "Cappuccino";
    private double cost = 4.00;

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