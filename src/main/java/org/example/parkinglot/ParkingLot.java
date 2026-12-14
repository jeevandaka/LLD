package org.example.parkinglot;

import org.example.parkinglot.model.Floor;
import org.example.parkinglot.model.ParkingSpot;
import org.example.parkinglot.model.Ticket;
import org.example.parkinglot.model.Vehicle;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private List<Floor> floorList;
    private PricingStrategy pricingStrategy;
    private final Map<String, Ticket> activeTickets = new HashMap<>();
    private int nextTicketNumber = 1;

    public ParkingLot(List<Floor> floorList, PricingStrategy strategy) {
        this.floorList = floorList;
        this.pricingStrategy = strategy;
    }

    public Ticket park(Vehicle v){
        for(Floor floor : floorList){
            ParkingSpot spot = floor.getSpot(v);
            if(spot != null){
                spot.park(v);
                Ticket t = new Ticket("T" + nextTicketNumber, spot, LocalDateTime.now(), v);
                activeTickets.put("T" + nextTicketNumber , t);
                return t;
            }
        }
        throw new IllegalStateException("No free spot for : " + v.getVehicleType());
    }

    public double exit(String ticketId){
        Ticket ticket = activeTickets.get(ticketId);

        if(ticket == null){
            throw new IllegalArgumentException("Invalid ticket: " + ticketId);
        }
        ticket.getSpot().free();
        return pricingStrategy.calculateFee(ticket, LocalDateTime.now());
    }
}
