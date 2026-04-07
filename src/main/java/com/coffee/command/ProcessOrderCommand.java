package com.coffee.command;

import com.coffee.model.Coffee;
import com.coffee.observer.OrderNotificationSystem;
import com.coffee.singleton.CoffeeShop;

public class ProcessOrderCommand implements OrderCommand {
    private Coffee coffee;
    private OrderNotificationSystem notificationSystem;

    public ProcessOrderCommand(Coffee coffee, OrderNotificationSystem notificationSystem) {
        this.coffee = coffee;
        this.notificationSystem = notificationSystem;
    }

    @Override
    public void execute() {
        CoffeeShop.getInstance().addOrder(coffee);
        notificationSystem.notifyObservers("Order processed: " + coffee.getDescription());
    }
}