package com.coffee.factory;

import com.coffee.model.Coffee;
import java.util.Map;

public class CoffeeFactory {
    private final Map<String, CoffeeCreator> creators = Map.of(
        "espresso", new EspressoCreator(),
        "cappuccino", new CappuccinoCreator(),
        "latte", new LatteCreator()
    );

    public Coffee createCoffee(String type) {
        if (type == null) throw new IllegalArgumentException("Coffee type cannot be null");
        CoffeeCreator creator = creators.get(type.toLowerCase());
        if (creator == null) throw new IllegalArgumentException("Unknown coffee type: " + type);
        return creator.createCoffee();
    }
}