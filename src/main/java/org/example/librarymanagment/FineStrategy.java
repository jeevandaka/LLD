package org.example.librarymanagment;

import org.example.librarymanagment.model.Receipt;

import java.time.LocalDateTime;
import java.util.Date;

public interface FineStrategy {
    public int calculateFine(Receipt receipt, LocalDateTime today);
}
