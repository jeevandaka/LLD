package org.example.parkinglot;

import org.example.parkinglot.model.Ticket;

import java.time.LocalDateTime;

public interface PricingStrategy {
    public double calculateFee(Ticket ticket, LocalDateTime exitTime);
}
