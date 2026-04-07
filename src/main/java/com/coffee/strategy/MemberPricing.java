package com.coffee.strategy;

public class MemberPricing implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice) { return basePrice * 0.90; }
}