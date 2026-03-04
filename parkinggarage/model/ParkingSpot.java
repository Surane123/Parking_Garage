package com.parkinggarage.model;

public class ParkingSpot {
    private int spotNumber;
    private String spotType;
    private boolean isOccupied;
    private Vehicle parkedVehicle;

    public ParkingSpot(int spotNumber, String spotType) {
        this.spotNumber = spotNumber;
        this.spotType = spotType;
        this.isOccupied = false;
    }

    public boolean isAvailable() { return !isOccupied; }

    public void parkVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }

    public void removeVehicle() {
        this.parkedVehicle = null;
        this.isOccupied = false;
    }

    public int getSpotNumber() { return spotNumber; }
    public String getSpotType() { return spotType; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }
}