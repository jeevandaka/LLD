package org.example.librarymanagment;
import org.example.librarymanagment.model.Receipt;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class FinePerDay implements FineStrategy {
    private final int rate = 20;
    @Override
    public int calculateFine(Receipt receipt, LocalDateTime today) {
        if(receipt.getDueDate().isAfter(today)) return 0;

        long calendarDays = ChronoUnit.DAYS.between(receipt.getDueDate().toLocalDate(), today.toLocalDate());

        return (int)calendarDays*rate;
    }
}
