package com.coffee.singleton;

import com.coffee.model.Coffee;
import java.util.ArrayList;
import java.util.List;

public class CoffeeShop {
    private List<Coffee> orders;

    private static class Holder {
        private static final CoffeeShop INSTANCE = new CoffeeShop();
    }

    public static CoffeeShop getInstance() {
        return Holder.INSTANCE;
    }

    private CoffeeShop() {
        orders = new ArrayList<>();
    }

    public void addOrder(Coffee coffee) { orders.add(coffee); }

    public List<Coffee> getOrders() { return orders; }

    public void clearOrders() { orders.clear(); }
}