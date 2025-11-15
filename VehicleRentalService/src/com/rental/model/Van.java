package com.rental.model;

public class Van implements Vehicle {
    private final String id;
    public Van(String id) { this.id = id; }
    public String getId() { return id; }
    public String getType() { return "Van"; }
    public double baseRate() { return 20.0; }
    public void drive() { System.out.println("Driving van " + id); }
}
