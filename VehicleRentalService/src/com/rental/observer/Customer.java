package com.rental.observer;

public class Customer implements Observer {
    private final String name;
    public Customer(String name) { this.name = name; }
    @Override
    public void update(String message) {
        System.out.println("[Notification -> " + name + "]: " + message);
    }
    public String getName() { return name; }
}
