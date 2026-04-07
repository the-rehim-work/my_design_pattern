package com.coffee.template;

public class EspressoPreparation extends CoffeePreparation {
    @Override
    protected void brew() { System.out.println("Brewing espresso under high pressure..."); }

    @Override
    protected void addCondiments() { System.out.println("Adding a thin layer of crema..."); }
}