package com.rental.model;

public class Bike implements Vehicle {
    private final String id;
    public Bike(String id) { this.id = id; }
    public String getId() { return id; }
    public String getType() { return "Bike"; }
    public double baseRate() { return 5.0; }
    public void drive() { System.out.println("Riding bike " + id); }
}
