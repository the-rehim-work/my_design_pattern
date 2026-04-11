package com.coffee;

import com.coffee.adapter.*;
import com.coffee.factory.CoffeeFactory;
import com.coffee.model.Order;
import com.coffee.observer.*;
import com.coffee.queue.OrderQueue;
import com.coffee.strategy.*;
import com.coffee.threading.*;

import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        OrderQueue orderQueue = new OrderQueue();
        CoffeeFactory coffeeFactory = new CoffeeFactory();
        OrderNotificationSystem notificationSystem = new OrderNotificationSystem();
        PaymentProcessor paymentProcessor = new PaymentServiceAdapter(new ThirdPartyPaymentService());

        Customer customer1Observer = new Customer("Rehim");
        Customer customer2Observer = new Customer("Ali");
        Customer customer3Observer = new Customer("Vusal");
        notificationSystem.addObserver(customer1Observer);
        notificationSystem.addObserver(customer2Observer);
        notificationSystem.addObserver(customer3Observer);

        List<Order> rehimOrders = List.of(
                new Order("Rehim", "espresso", true, false, false, new VIPPricing()),
                new Order("Rehim", "latte", false, true, false, new VIPPricing())
        );

        List<Order> aliOrders = List.of(
                new Order("Ali", "cappuccino", true, true, true, new RegularPricing()),
                new Order("Ali", "espresso", false, false, false, new MemberPricing())
        );

        List<Order> vusalOrders = List.of(
                new Order("Vusal", "latte", true, true, false, new MemberPricing())
        );

        Thread customerThread1 = new Thread(new CustomerThread("Rehim", rehimOrders, orderQueue), "Customer-Rehim");
        Thread customerThread2 = new Thread(new CustomerThread("Ali", aliOrders, orderQueue), "Customer-Ali");
        Thread customerThread3 = new Thread(new CustomerThread("Vusal", vusalOrders, orderQueue), "Customer-Vusal");

        Thread baristaThread1 = new Thread(new BaristaThread("Barista-1", orderQueue, coffeeFactory, notificationSystem, paymentProcessor), "Barista-1");
        Thread baristaThread2 = new Thread(new BaristaThread("Barista-2", orderQueue, coffeeFactory, notificationSystem, paymentProcessor), "Barista-2");

        baristaThread1.start();
        baristaThread2.start();

        customerThread1.start();
        customerThread2.start();
        customerThread3.start();

        customerThread1.join();
        customerThread2.join();
        customerThread3.join();

        Thread.sleep(2000);
        orderQueue.shutdown();

        baristaThread1.join();
        baristaThread2.join();

        System.out.println("\n=== All orders processed ===");
        System.out.println("Total orders: " + com.coffee.singleton.CoffeeShop.getInstance().getOrders().size());
    }
}