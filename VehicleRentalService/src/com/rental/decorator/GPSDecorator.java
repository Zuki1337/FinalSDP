package com.rental.decorator;

public class GPSDecorator extends VehicleDecorator {
    public GPSDecorator(com.rental.model.Vehicle v) { super(v); }

    @Override
    public void drive() {
        System.out.println("GPS: navigation active for " + getType() + " " + getId());
        super.drive();
    }
}
