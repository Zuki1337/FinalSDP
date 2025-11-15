package com.rental.decorator;

import com.rental.model.Vehicle;

public abstract class VehicleDecorator implements Vehicle {
    protected final Vehicle wrapped;

    public VehicleDecorator(Vehicle wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String getId() { return wrapped.getId(); }

    @Override
    public String getType() { return wrapped.getType(); }

    @Override
    public double baseRate() { return wrapped.baseRate(); }

    @Override
    public void drive() { wrapped.drive(); }
}
