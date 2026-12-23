package io.github.ratnakumar16.expenses;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ExpenseTrackerServiceTest {
    @Test
    void tracksTotalsByCategoryAndPersistsCsv(@TempDir Path dir) throws Exception {
        ExpenseTrackerService service = new ExpenseTrackerService();
        service.add(new Expense("E1", LocalDate.of(2026, 12, 1), "Components", new BigDecimal("250.00"), "ESP32 board"));
        service.add(new Expense("E2", LocalDate.of(2026, 12, 2), "Books", new BigDecimal("500.00"), "Signals textbook"));
        service.add(new Expense("E3", LocalDate.of(2026, 12, 3), "Components", new BigDecimal("150.00"), "Sensors"));

        assertEquals(new BigDecimal("900.00"), service.totalSpent());
        assertEquals(new BigDecimal("400.00"), service.totalsByCategory().get("Components"));

        Path csv = dir.resolve("expenses.csv");
        service.exportCsv(csv);
        ExpenseTrackerService reloaded = new ExpenseTrackerService();
        reloaded.importCsv(csv);
        assertEquals(new BigDecimal("900.00"), reloaded.totalSpent());
    }
}
