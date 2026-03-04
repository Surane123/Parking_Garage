package com.parkinggarage;

import com.parkinggarage.model.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ParkingLot parkingLot = new ParkingLot(5, 5); // 5 car spots, 5 bike spots

        while (true) {
            System.out.println("\nParking Garage Management System");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. Display Occupancy");
            System.out.println("4. Exit System");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter vehicle number: ");
                    String vehicleNumber = scanner.nextLine();
                    System.out.print("Enter vehicle type (Car/Bike): ");
                    String vehicleType = scanner.nextLine();

                    Vehicle vehicle = new Vehicle(vehicleNumber, vehicleType);
                    Ticket ticket = parkingLot.parkVehicle(vehicle);

                    if (ticket != null) {
                        System.out.println("\nTicket issued:");
                        System.out.println("Ticket Number: " + ticket.getTicketNumber());
                        System.out.println("Entry Time: " + ticket.getEntryTime());
                        System.out.println("Spot Number: " + ticket.getSpot().getSpotNumber());
                    } else {
                        System.out.println("Sorry, no available spots for " + vehicleType);
                    }
                    break;

                case 2:
                    System.out.print("Enter ticket number: ");
                    int ticketNumber = scanner.nextInt();

                    Payment payment = parkingLot.processExit(ticketNumber);
                    if (payment != null) {
                        System.out.println("\nPayment amount: Rs. " + payment.getAmount());
                        System.out.print("Confirm payment (yes/no): ");
                        scanner.nextLine(); // Clear buffer
                        String confirm = scanner.nextLine();

                        if (confirm.equalsIgnoreCase("yes")) {
                            payment.processPayment();
                            if (parkingLot.completeExit(ticketNumber, payment)) {
                                System.out.println("Payment successful. Vehicle can exit.");
                            }
                        } else {
                            System.out.println("Payment cancelled. Vehicle cannot exit.");
                        }
                    } else {
                        System.out.println("Invalid ticket number.");
                    }
                    break;

                case 3:
                    parkingLot.displayOccupancy();
                    break;

                case 4:
                    System.out.println("Thank you for using Parking Garage Management System!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}