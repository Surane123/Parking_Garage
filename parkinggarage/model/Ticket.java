package com.parkinggarage.model;

import java.time.LocalDateTime;

public class Ticket {
    private static int ticketCounter = 1000;
    private int ticketNumber;
    private Vehicle vehicle;
    private ParkingSpot spot;
    private LocalDateTime entryTime;

    public Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.ticketNumber = ++ticketCounter;
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
    }

    public int getTicketNumber() { return ticketNumber; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getSpot() { return spot; }
}
