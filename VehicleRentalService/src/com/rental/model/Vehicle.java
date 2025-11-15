package com.rental.model;

public interface Vehicle {
    String getId();
    String getType();
    double baseRate();
    void drive();
}
