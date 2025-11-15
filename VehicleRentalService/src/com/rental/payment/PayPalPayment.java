package com.rental.payment;

public class PayPalPayment implements PaymentMethod {
    @Override
    public boolean pay(double amount) {
        System.out.println("[Payment] Paid $" + amount + " via PayPal.");
        return true;
    }
}
