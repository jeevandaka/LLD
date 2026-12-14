package org.example.parkinglot.model;

import java.time.LocalDateTime;

public class Ticket {
    private String id;
    private ParkingSpot spot;
    private LocalDateTime entryTime;
    private Vehicle vehicle;

    public Ticket(String id, ParkingSpot spot, LocalDateTime entryTime, Vehicle vehicle) {
        this.id = id;
        this.spot = spot;
        this.entryTime = entryTime;
        this.vehicle = vehicle;
    }

    public String getId() {
        return id;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}
