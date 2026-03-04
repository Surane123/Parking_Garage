package com.parkinggarage.model;

import java.util.ArrayList;
import java.util.HashMap;

public class ParkingLot {
    private ArrayList<ParkingSpot> parkingSpots;
    private HashMap<Integer, Ticket> activeTickets;
    private ExitGate exitGate;
    public ParkingLot(int carSpots, int bikeSpots) {
        parkingSpots = new ArrayList<>();
        activeTickets = new HashMap<>();
        exitGate = new ExitGate();
        for (int i = 1; i <= carSpots; i++) {
            parkingSpots.add(new ParkingSpot(i, "Car"));
        }
        for (int i = carSpots + 1; i <= carSpots + bikeSpots; i++) {
            parkingSpots.add(new ParkingSpot(i, "Bike"));
        }
    }
    public Ticket parkVehicle(Vehicle vehicle) {
        for (ParkingSpot spot : parkingSpots) {
            if (spot.isAvailable() && spot.getSpotType().equalsIgnoreCase(vehicle.getVehicleType())) {
                spot.parkVehicle(vehicle);
                Ticket ticket = new Ticket(vehicle, spot);
                activeTickets.put(ticket.getTicketNumber(), ticket);
                return ticket;
            }
        }
        return null;
    }
    public Payment processExit(int ticketNumber) {
        Ticket ticket = activeTickets.get(ticketNumber);
        if (ticket != null) {
            return exitGate.calculatePayment(ticket);
        }
        return null;
    }
    public boolean completeExit(int ticketNumber, Payment payment) {
        Ticket ticket = activeTickets.get(ticketNumber);
        if (ticket != null && exitGate.processExit(ticket, payment)) {
            activeTickets.remove(ticketNumber);
            return true;
        }
        return false;
    }
    public void displayOccupancy() {
        System.out.println("\nParking Lot Occupancy:");
        System.out.println("----------------------");
        for (ParkingSpot spot : parkingSpots) {
            if (spot.isAvailable()) {
                System.out.printf("Spot %d (%s): Available%n",
                        spot.getSpotNumber(),
                        spot.getSpotType());
            } else {
                System.out.printf("Spot %d (%s): Occupied by %s%n",
                        spot.getSpotNumber(),
                        spot.getSpotType(),
                        spot.getParkedVehicle().getVehicleNumber());
            }
        }
    }
}