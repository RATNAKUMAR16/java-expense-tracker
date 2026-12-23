package io.github.ratnakumar16.expenses;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Expense(String id, LocalDate date, String category, BigDecimal amount, String description) {
    public Expense {
        if (id == null || id.isBlank() || category == null || category.isBlank()) throw new IllegalArgumentException("ID and category required");
        if (date == null) throw new IllegalArgumentException("Date required");
        if (amount == null || amount.signum() <= 0) throw new IllegalArgumentException("Amount must be positive");
    }
}
