package com.coffee.template;

public class CappuccinoPreparation extends CoffeePreparation {
    @Override
    protected void brew() { System.out.println("Brewing strong coffee base..."); }

    @Override
    protected void addCondiments() { System.out.println("Adding steamed milk foam..."); }
}