package com.coffee.adapter;

public class PaymentServiceAdapter implements PaymentProcessor {
    private ThirdPartyPaymentService paymentService;

    public PaymentServiceAdapter(ThirdPartyPaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Override
    public void processPayment(double amount) {
        paymentService.makeTransaction("Coffee Shop Payment", amount);
    }
}