package com.coffee.factory;

import com.coffee.model.*;

public class EspressoCreator extends CoffeeCreator {
    @Override
    public Coffee createCoffee() { return new Espresso(); }
}