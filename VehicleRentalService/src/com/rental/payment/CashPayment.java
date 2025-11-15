package com.rental.payment;

public class CashPayment implements PaymentMethod {
    @Override
    public boolean pay(double amount) {
        System.out.println("[Payment] Paid $" + amount + " in Cash.");
        return true;
    }
}
