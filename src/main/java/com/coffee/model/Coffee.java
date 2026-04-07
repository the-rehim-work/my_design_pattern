package com.coffee.model;

public interface Coffee extends Cloneable {
    String getDescription();
    double getCost();
    Coffee cloneOrder();
}