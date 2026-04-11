package com.coffee;

import com.coffee.adapter.*;
import com.coffee.facade.CoffeeShopFacade;
import com.coffee.model.Coffee;
import com.coffee.factory.CoffeeFactory;
import com.coffee.observer.*;
import com.coffee.strategy.*;

public class Main {
    public static void main(String[] args) {
        OrderNotificationSystem notificationSystem = new OrderNotificationSystem();

        Customer customer1 = new Customer("Rehim");
        Customer customer2 = new Customer("Ali");
        notificationSystem.addObserver(customer1);
        notificationSystem.addObserver(customer2);

        PaymentProcessor paymentProcessor = new PaymentServiceAdapter(new ThirdPartyPaymentService());

        CoffeeShopFacade facade = new CoffeeShopFacade(new CoffeeFactory(), notificationSystem, paymentProcessor);

        System.out.println("=== Order 1: VIP Espresso with Milk ===");
        Coffee order1 = facade.placeOrder("espresso", true, false, false, new VIPPricing());

        System.out.println("\n=== Order 2: Regular Cappuccino with everything ===");
        Coffee order2 = facade.placeOrder("cappuccino", true, true, true, new RegularPricing());

        System.out.println("\n=== Order 3: Cloning Order 1 (Prototype) ===");
        Coffee clonedOrder = order1.cloneOrder();
        System.out.println("Original: " + order1.getDescription() + " | $" + order1.getCost());
        System.out.println("Cloned:   " + clonedOrder.getDescription() + " | $" + clonedOrder.getCost());

        System.out.println("\n=== Order 4: Member Latte with Sugar ===");
        facade.placeOrder("latte", false, true, false, new MemberPricing());
    }
}