package com.coffee.factory;

import com.coffee.model.*;

public class LatteCreator extends CoffeeCreator {
    @Override
    public Coffee createCoffee() { return new Latte(); }
}