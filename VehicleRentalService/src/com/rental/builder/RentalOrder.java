package com.rental.builder;

import com.rental.pricing.PricingStrategy;

public class RentalOrder {

    public String vehicleType;
    public int duration;
    public String durationUnit;

    public boolean gps;
    public boolean insurance;

    public PricingStrategy pricingStrategy;

    private RentalOrder(Builder b) {
        this.vehicleType = b.vehicleType;
        this.duration = b.duration;
        this.durationUnit = b.durationUnit;
        this.gps = b.gps;
        this.insurance = b.insurance;
        this.pricingStrategy = b.pricingStrategy;
    }

    public static class Builder {

        private String vehicleType;
        private int duration;
        private String durationUnit;

        private boolean gps = false;
        private boolean insurance = false;

        private PricingStrategy pricingStrategy;

        public Builder vehicleType(String vehicleType) {
            this.vehicleType = vehicleType;
            return this;
        }

        public Builder duration(int duration) {
            this.duration = duration;
            return this;
        }

        public Builder durationUnit(String durationUnit) {
            this.durationUnit = durationUnit;
            return this;
        }

        public Builder withGPS() {
            this.gps = true;
            return this;
        }

        public Builder withInsurance() {
            this.insurance = true;
            return this;
        }

        public Builder pricingStrategy(PricingStrategy strategy) {
            this.pricingStrategy = strategy;
            return this;
        }

        public RentalOrder build() {
            return new RentalOrder(this);
        }
    }

    @Override
    public String toString() {
        return "RentalOrder{" +
                "vehicleType='" + vehicleType + '\'' +
                ", duration=" + duration +
                ", durationUnit='" + durationUnit + '\'' +
                ", gps=" + gps +
                ", insurance=" + insurance +
                ", pricingStrategy=" + pricingStrategy.getClass().getSimpleName() +
                '}';
    }
}
