package org.example.parkinglot;

import org.example.parkinglot.model.Ticket;
import org.example.parkinglot.model.VehicleType;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

public class HourlyPricing implements PricingStrategy{
    private final Map<VehicleType, Double> ratePerHour = Map.of(
            VehicleType.BIKE, 10.0,
            VehicleType.CAR, 20.0,
            VehicleType.TRUCK, 50.0);

    @Override
    public double calculateFee(Ticket ticket, LocalDateTime exitTime) {

        long minutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
        long hours = Math.max(1, (minutes + 59)/60);
        double ratPerHour = ratePerHour.get(ticket.getSpot().getVehicleType()) * hours;

        if(exitTime.getDayOfWeek() == DayOfWeek.SATURDAY || exitTime.getDayOfWeek() == DayOfWeek.SUNDAY){
            return ratPerHour*2;
        }

        return ratPerHour;
    }
}
