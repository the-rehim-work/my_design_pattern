package com.coffee.model;

import com.coffee.strategy.PricingStrategy;

public class Order {
    private final String customerName;
    private final String coffeeType;
    private final boolean milk;
    private final boolean sugar;
    private final boolean whipCream;
    private final PricingStrategy pricingStrategy;
    private Coffee coffee;
    private OrderStatus status;

    public enum OrderStatus {
        PENDING, PREPARING, READY
    }

    public Order(String customerName, String coffeeType, boolean milk, boolean sugar, boolean whipCream, PricingStrategy pricingStrategy) {
        this.customerName = customerName;
        this.coffeeType = coffeeType;
        this.milk = milk;
        this.sugar = sugar;
        this.whipCream = whipCream;
        this.pricingStrategy = pricingStrategy;
        this.status = OrderStatus.PENDING;
    }

    public String getCustomerName() { return customerName; }
    public String getCoffeeType() { return coffeeType; }
    public boolean hasMilk() { return milk; }
    public boolean hasSugar() { return sugar; }
    public boolean hasWhipCream() { return whipCream; }
    public PricingStrategy getPricingStrategy() { return pricingStrategy; }
    public Coffee getCoffee() { return coffee; }
    public void setCoffee(Coffee coffee) { this.coffee = coffee; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}