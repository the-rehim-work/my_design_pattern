package com.coffee.decorator;

import com.coffee.model.Coffee;

public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) { super(coffee); }

    @Override
    public String getDescription() { return coffee.getDescription() + ", Milk"; }

    @Override
    public double getCost() { return coffee.getCost() + 0.50; }

    @Override
    public Coffee cloneOrder() { return new MilkDecorator(coffee.cloneOrder()); }
}