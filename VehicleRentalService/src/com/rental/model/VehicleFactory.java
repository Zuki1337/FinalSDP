package com.rental.model;

public class VehicleFactory {
    public static Vehicle create(String type, String id) {
        switch (type.toLowerCase()) {
            case "car": return new Car(id);
            case "bike": return new Bike(id);
            case "van": return new Van(id);
            default: throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
    }
}
