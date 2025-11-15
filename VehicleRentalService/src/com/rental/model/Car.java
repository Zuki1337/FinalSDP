package com.rental.model;

public class Car implements Vehicle {
    private final String id;
    public Car(String id) { this.id = id; }
    public String getId() { return id; }
    public String getType() { return "Car"; }
    public double baseRate() { return 10.0; }
    public void drive() { System.out.println("Driving car " + id); }
}
