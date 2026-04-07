package com.coffee.decorator;

import com.coffee.model.Coffee;

public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) { super(coffee); }

    @Override
    public String getDescription() { return coffee.getDescription() + ", Sugar"; }

    @Override
    public double getCost() { return coffee.getCost() + 0.25; }

    @Override
    public Coffee cloneOrder() { return new SugarDecorator(coffee.cloneOrder()); }
}