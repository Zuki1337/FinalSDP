package com.rental.pricing;

import com.rental.model.Vehicle;

public class DailyPricing implements PricingStrategy {
    @Override
    public double calculatePrice(Vehicle v, double days) {
        double dailyBase = v.baseRate() * 24;
        return dailyBase * days * 0.9;
    }
}
