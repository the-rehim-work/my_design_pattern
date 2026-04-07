package com.coffee.decorator;

import com.coffee.model.Coffee;

public class WhipCreamDecorator extends CoffeeDecorator {
    public WhipCreamDecorator(Coffee coffee) { super(coffee); }

    @Override
    public String getDescription() { return coffee.getDescription() + ", Whip Cream"; }

    @Override
    public double getCost() { return coffee.getCost() + 0.75; }

    @Override
    public Coffee cloneOrder() { return new WhipCreamDecorator(coffee.cloneOrder()); }
}