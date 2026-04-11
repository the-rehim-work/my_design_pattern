package com.coffee.factory;

import com.coffee.model.*;

public class CappuccinoCreator extends CoffeeCreator {
    @Override
    public Coffee createCoffee() { return new Cappuccino(); }
}