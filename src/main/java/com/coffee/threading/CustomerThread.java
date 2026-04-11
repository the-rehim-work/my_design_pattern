package com.coffee.threading;

import com.coffee.model.Order;
import com.coffee.queue.OrderQueue;

import java.util.List;

public class CustomerThread implements Runnable {
    private final String name;
    private final List<Order> orders;
    private final OrderQueue orderQueue;

    public CustomerThread(String name, List<Order> orders, OrderQueue orderQueue) {
        this.name = name;
        this.orders = orders;
        this.orderQueue = orderQueue;
    }

    @Override
    public void run() {
        for (Order order : orders) {
            System.out.println("[" + Thread.currentThread().getName() + "] " + name + " placing order: " + order.getCoffeeType());
            orderQueue.addOrder(order);
            try {
                Thread.sleep((long) (Math.random() * 1000 + 500));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public String getCustomerName() { return name; }
}