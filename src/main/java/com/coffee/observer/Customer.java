package com.coffee.observer;

public class Customer implements OrderObserver {
    private String name;

    public Customer(String name) { this.name = name; }

    public String getName() { return name; }

    @Override
    public void update(String message) {
        System.out.println(name + " received notification: " + message);
    }
}