package com.rental.decorator;

public class InsuranceDecorator extends VehicleDecorator {
    public InsuranceDecorator(com.rental.model.Vehicle v) { super(v); }

    @Override
    public void drive() {
        System.out.println("Insurance: coverage active for " + getType() + " " + getId());
        super.drive();
    }
}
