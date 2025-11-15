package com.rental.facade;

import com.rental.builder.RentalOrder;
import com.rental.decorator.GPSDecorator;
import com.rental.decorator.InsuranceDecorator;
import com.rental.model.Vehicle;
import com.rental.model.VehicleFactory;
import com.rental.observer.AvailabilityService;
import com.rental.observer.Customer;
import com.rental.payment.PaymentMethod;
import java.util.Random;
import java.util.HashMap;
import java.util.Map;

public class RentalFacade {

    private final BookingSystem booking = new BookingSystem();
    private final NotificationSystem notify = new NotificationSystem();
    private final AvailabilityService availabilityService;
    private final Map<String, Vehicle> fleet = new HashMap<>();

    public RentalFacade(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
        fleet.put("car-1", VehicleFactory.create("car", "car-1"));
        fleet.put("bike-1", VehicleFactory.create("bike", "bike-1"));
        fleet.put("van-1", VehicleFactory.create("van", "van-1"));
    }

    private Vehicle pickVehicle(String type) {
        for (Map.Entry<String, Vehicle> e : new HashMap<>(fleet).entrySet()) {
            if (e.getValue().getType().equalsIgnoreCase(type)) {
                fleet.remove(e.getKey());
                return e.getValue();
            }
        }
        return null;
    }

    public boolean rent(RentalOrder order, Customer customer, PaymentMethod paymentMethod) {
        System.out.println("\nReceived order: " + order);
        Vehicle v = pickVehicle(order.vehicleType);
        if (v == null) {
            System.out.println("No available " + order.vehicleType + ". Subscribing customer to availability notifications.");
            availabilityService.addObserver(customer);
            return false;
        }

        if (order.gps) v = new GPSDecorator(v);
        if (order.insurance) v = new InsuranceDecorator(v);

        double timeValue = order.duration;
        double base = order.pricingStrategy.calculatePrice(v, timeValue);

        double addons = 0;
        if (order.gps) addons += 2.0 * timeValue;
        if (order.insurance) addons += 5.0 * timeValue;
        double total = base + addons;

        if (!booking.book(v)) return false;
        if (!paymentMethod.pay(total)) return false;

        notify.send("Hi " + customer.getName() + ", your " + v.getType() + " is ready. Total: $" + String.format("%.2f", total));

        System.out.println("Customer " + customer.getName() + " now using " + v.getType() + " " + v.getId());
        v.drive();

        simulateReturnAfterUse(v);
        return true;
    }

    private void simulateReturnAfterUse(Vehicle v) {
        System.out.println(" --- Processing return of " + v.getType() + " " + v.getId() + " ---");
        fleet.put(v.getId(), v);
        availabilityService.vehicleReturned(v);
    }


    public boolean isVehicleAvailable(String type) {
        Random rand = new Random();
        boolean available = rand.nextBoolean();
        System.out.println(" Checking availability of " + type + ": " + (available ? "Available" : "Unavailable"));
        return available;
    }

}
