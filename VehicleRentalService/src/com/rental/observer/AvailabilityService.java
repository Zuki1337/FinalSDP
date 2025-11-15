package com.rental.observer;

import com.rental.model.Vehicle;
import java.util.ArrayList;
import java.util.List;

public class AvailabilityService implements Subject {
    private final List<Observer> observers = new ArrayList<>();

    @Override
    public synchronized void addObserver(Observer o) {
        if (!observers.contains(o)) observers.add(o);
    }

    @Override
    public synchronized void removeObserver(Observer o) { observers.remove(o); }

    @Override
    public synchronized void notifyObservers(String message) {
        for (Observer o : new ArrayList<>(observers)) {
            try { o.update(message); } catch (Exception ignored) {}
        }
    }

    public void vehicleReturned(Vehicle v) {
        notifyObservers("Vehicle returned and available: " + v.getType() + " " + v.getId());
    }
}
