package com.rental.pricing;

import com.rental.model.Vehicle;

public class HourlyPricing implements PricingStrategy {
    @Override
    public double calculatePrice(Vehicle v, double hours) {
        return v.baseRate() * hours;
    }
}
