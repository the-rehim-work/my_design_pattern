package com.coffee.factory;

import com.coffee.model.*;

public class CoffeeFactory {
    public Coffee createCoffee(String type) {
        return switch (type.toLowerCase()) {
            case "espresso" -> new Espresso();
            case "cappuccino" -> new Cappuccino();
            case "latte" -> new Latte();
            default -> throw new IllegalArgumentException("Unknown coffee type: " + type);
        };
    }
}