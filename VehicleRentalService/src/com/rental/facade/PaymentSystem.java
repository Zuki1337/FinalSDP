package com.rental.facade;

public class PaymentSystem {
    public boolean pay(double amount) {
        System.out.printf("PaymentSystem: processed payment of $%.2f%n", amount);
        return true;
    }
}
