package com.coffee.strategy;

public class VIPPricing implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice) { return basePrice * 0.80; }
}