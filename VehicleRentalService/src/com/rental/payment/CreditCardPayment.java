package com.rental.payment;

public class CreditCardPayment implements PaymentMethod {
    @Override
    public boolean pay(double amount) {
        System.out.println("[Payment] Paid $" + amount + " with Credit Card.");
        return true;
    }
}
