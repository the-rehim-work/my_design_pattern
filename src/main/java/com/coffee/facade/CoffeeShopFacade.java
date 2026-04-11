package com.coffee.facade;

import com.coffee.adapter.PaymentProcessor;
import com.coffee.command.ProcessOrderCommand;
import com.coffee.decorator.*;
import com.coffee.factory.CoffeeFactory;
import com.coffee.model.Coffee;
import com.coffee.observer.OrderNotificationSystem;
import com.coffee.strategy.PricingStrategy;
import com.coffee.template.*;

public class CoffeeShopFacade {
    private CoffeeFactory coffeeFactory;
    private OrderNotificationSystem notificationSystem;
    private PaymentProcessor paymentProcessor;

    public CoffeeShopFacade(CoffeeFactory coffeeFactory, OrderNotificationSystem notificationSystem, PaymentProcessor paymentProcessor) {
        this.coffeeFactory = coffeeFactory;
        this.notificationSystem = notificationSystem;
        this.paymentProcessor = paymentProcessor;
    }

    public Coffee placeOrder(String coffeeType, boolean milk, boolean sugar, boolean whipCream, PricingStrategy pricingStrategy) {
        Coffee coffee = coffeeFactory.createCoffee(coffeeType);

        if (milk) coffee = new MilkDecorator(coffee);
        if (sugar) coffee = new SugarDecorator(coffee);
        if (whipCream) coffee = new WhipCreamDecorator(coffee);

        double finalPrice = pricingStrategy.calculatePrice(coffee.getCost());

        CoffeePreparation preparation = switch (coffeeType.toLowerCase()) {
            case "espresso" -> new EspressoPreparation();
            case "cappuccino" -> new CappuccinoPreparation();
            case "latte" -> new LattePreparation();
            default -> throw new IllegalArgumentException("No preparation for: " + coffeeType);
        };

        ProcessOrderCommand command = new ProcessOrderCommand(coffee, notificationSystem);
        command.execute();

        paymentProcessor.processPayment(finalPrice);

        System.out.println("Order complete: " + coffee.getDescription() + " | Price: $" + String.format("%.2f", finalPrice));

        return coffee;
    }
}