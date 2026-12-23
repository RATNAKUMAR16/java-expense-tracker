package io.github.ratnakumar16.expenses;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public final class ExpenseTrackerService {
    private final List<Expense> expenses = new ArrayList<>();

    public void add(Expense expense) {
        Objects.requireNonNull(expense);
        expenses.add(expense);
    }

    public BigDecimal totalSpent() {
        return expenses.stream().map(Expense::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<String, BigDecimal> totalsByCategory() {
        return expenses.stream().collect(Collectors.groupingBy(
                Expense::category,
                TreeMap::new,
                Collectors.reducing(BigDecimal.ZERO, Expense::amount, BigDecimal::add)
        ));
    }

    public void exportCsv(Path path) throws IOException {
        if (path.getParent() != null) Files.createDirectories(path.getParent());
        List<String> lines = new ArrayList<>();
        lines.add("id,date,category,amount,description");
        for (Expense e : expenses) {
            lines.add(String.join(",", e.id(), e.date().toString(), e.category(), e.amount().toPlainString(), e.description()));
        }
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public void importCsv(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        expenses.clear();
        for (int i = 1; i < lines.size(); i++) {
            String[] p = lines.get(i).split(",", -1);
            if (p.length == 5) add(new Expense(p[0], LocalDate.parse(p[1]), p[2], new BigDecimal(p[3]), p[4]));
        }
    }
}
