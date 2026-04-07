package com.coffee.singleton;

import com.coffee.model.Coffee;
import java.util.ArrayList;
import java.util.List;

public class CoffeeShop {
    private static CoffeeShop instance;
    private List<Coffee> orders;

    private CoffeeShop() {
        orders = new ArrayList<>();
    }

    public static CoffeeShop getInstance() {
        if (instance == null) {
            instance = new CoffeeShop();
        }
        return instance;
    }

    public void addOrder(Coffee coffee) { orders.add(coffee); }

    public List<Coffee> getOrders() { return orders; }

    public void clearOrders() { orders.clear(); }
}