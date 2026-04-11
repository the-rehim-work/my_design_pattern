package com.coffee.template;

public class LattePreparation extends CoffeePreparation {
    @Override
    protected void brew() { System.out.println("Brewing smooth latte base..."); }

    @Override
    protected void addCondiments() { System.out.println("Adding steamed milk and light foam..."); }
}