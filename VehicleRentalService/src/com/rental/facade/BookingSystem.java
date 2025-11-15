package com.rental.facade;

import com.rental.model.Vehicle;

public class BookingSystem {
    public boolean book(Vehicle v) {
        System.out.println("BookingSystem: reserved " + v.getType() + " " + v.getId());
        return true;
    }
}
