package com.coffee.adapter;

public class ThirdPartyPaymentService {
    public void makeTransaction(String transactionDetails, double amount) {
        System.out.println("Processing payment of $" + amount + " | " + transactionDetails);
    }
}