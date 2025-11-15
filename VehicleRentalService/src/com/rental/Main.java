package com.rental;

import com.rental.builder.RentalOrder;
import com.rental.facade.RentalFacade;
import com.rental.observer.AvailabilityService;
import com.rental.observer.Customer;
import com.rental.payment.CashPayment;
import com.rental.payment.CreditCardPayment;
import com.rental.payment.PayPalPayment;
import com.rental.payment.PaymentMethod;
import com.rental.pricing.DailyPricing;
import com.rental.pricing.HourlyPricing;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Interactive Vehicle Rental Service ===");

        AvailabilityService availabilityService = new AvailabilityService();
        RentalFacade facade = new RentalFacade(availabilityService);

        System.out.print("Enter your name: ");
        Customer customer = new Customer(sc.nextLine());

        boolean continueRenting = true;

        while (continueRenting) {
            System.out.print("\nEnter vehicle type (Car / Van / Bike): ");
            String type = sc.nextLine();

            boolean vehicleAvailable = facade.isVehicleAvailable(type);

            if (!vehicleAvailable) {
                System.out.println(type + " is unavailable.");
                System.out.print("Do you want to be notified when it becomes available? (yes/no): ");
                if (sc.nextLine().trim().equalsIgnoreCase("yes")) {
                    availabilityService.addObserver(customer);

                    System.out.print("Do you want to wait for it now? (yes/no): ");
                    if (sc.nextLine().trim().equalsIgnoreCase("yes")) {
                        var returned = com.rental.model.VehicleFactory.create(type, type.toLowerCase() + "-returned");
                        availabilityService.vehicleReturned(returned);

                        System.out.print("The vehicle is now available! Wanna start renting again? (yes/no): ");
                        if (sc.nextLine().trim().equalsIgnoreCase("yes")) {
                            continue;
                        } else {
                            System.out.println("Okay! You can rent later.");
                            break;
                        }
                    }
                }
                break;
            }

            System.out.print("Enter duration (number): ");
            int duration = Integer.parseInt(sc.nextLine());

            System.out.print("Enter duration unit (hours/days): ");
            String durationUnit = sc.nextLine();

            System.out.print("Add GPS? (yes/no): ");
            boolean gps = sc.nextLine().trim().equalsIgnoreCase("yes");

            System.out.print("Add Insurance? (yes/no): ");
            boolean insurance = sc.nextLine().trim().equalsIgnoreCase("yes");

            System.out.print("Choose pricing strategy (hourly/daily): ");
            String pricingChoice = sc.nextLine().trim().toLowerCase();

            RentalOrder.Builder builder = new RentalOrder.Builder()
                    .vehicleType(type)
                    .duration(duration)
                    .durationUnit(durationUnit);

            if (gps) builder.withGPS();
            if (insurance) builder.withInsurance();

            if (pricingChoice.equals("hourly")) {
                builder.pricingStrategy(new HourlyPricing());
            } else {
                builder.pricingStrategy(new DailyPricing());
            }

            RentalOrder order = builder.build();

            System.out.print("Choose payment method (credit/paypal/cash): ");
            String paymentChoice = sc.nextLine().trim().toLowerCase();

            PaymentMethod paymentMethod;
            switch (paymentChoice) {
                case "paypal":
                    paymentMethod = new PayPalPayment();
                    break;
                case "cash":
                    paymentMethod = new CashPayment();
                    break;
                default:
                    paymentMethod = new CreditCardPayment();
            }

            System.out.println("\n--- Processing your order ---");
            boolean success = facade.rent(order, customer, paymentMethod);

            if (!success) {
                System.out.println(type + " is unavailable. You will be notified when it becomes available!");
            }

            System.out.print("\nDo you want to rent another vehicle? (yes/no): ");
            continueRenting = sc.nextLine().trim().equalsIgnoreCase("yes");
        }

        System.out.println("\n=== Thank you for using our Vehicle Rental Service! ===");
    }
}
