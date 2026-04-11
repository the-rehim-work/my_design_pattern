package com.coffee.threading;

import com.coffee.adapter.PaymentProcessor;
import com.coffee.decorator.*;
import com.coffee.factory.CoffeeFactory;
import com.coffee.model.Coffee;
import com.coffee.model.Order;
import com.coffee.observer.OrderNotificationSystem;
import com.coffee.queue.OrderQueue;
import com.coffee.singleton.CoffeeShop;
import com.coffee.template.*;

public class BaristaThread implements Runnable {
    private final String name;
    private final OrderQueue orderQueue;
    private final CoffeeFactory coffeeFactory;
    private final OrderNotificationSystem notificationSystem;
    private final PaymentProcessor paymentProcessor;

    public BaristaThread(String name, OrderQueue orderQueue, CoffeeFactory coffeeFactory, OrderNotificationSystem notificationSystem, PaymentProcessor paymentProcessor) {
        this.name = name;
        this.orderQueue = orderQueue;
        this.coffeeFactory = coffeeFactory;
        this.notificationSystem = notificationSystem;
        this.paymentProcessor = paymentProcessor;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Order order = orderQueue.takeOrder();
                if (order == null) break;

                System.out.println("[" + Thread.currentThread().getName() + "] " + name + " preparing: " + order.getCoffeeType() + " for " + order.getCustomerName());

                order.setStatus(Order.OrderStatus.PREPARING);

                Coffee coffee = coffeeFactory.createCoffee(order.getCoffeeType());
                if (order.hasMilk()) coffee = new MilkDecorator(coffee);
                if (order.hasSugar()) coffee = new SugarDecorator(coffee);
                if (order.hasWhipCream()) coffee = new WhipCreamDecorator(coffee);

                CoffeePreparation preparation = switch (order.getCoffeeType().toLowerCase()) {
                    case "espresso" -> new EspressoPreparation();
                    case "cappuccino" -> new CappuccinoPreparation();
                    case "latte" -> new LattePreparation();
                    default -> throw new IllegalArgumentException("No preparation for: " + order.getCoffeeType());
                };
                preparation.prepare();

                Thread.sleep((long) (Math.random() * 2000 + 1000));

                order.setCoffee(coffee);
                order.setStatus(Order.OrderStatus.READY);

                synchronized (CoffeeShop.getInstance()) {
                    CoffeeShop.getInstance().addOrder(coffee);
                }

                double finalPrice = order.getPricingStrategy().calculatePrice(coffee.getCost());
                paymentProcessor.processPayment(finalPrice);

                notificationSystem.notifyObservers(order.getCustomerName() + "'s order ready: " + coffee.getDescription() + " | $" + String.format("%.2f", finalPrice));

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("[" + Thread.currentThread().getName() + "] " + name + " clocking out.");
    }
}