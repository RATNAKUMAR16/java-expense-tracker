# Java Expense Tracker

A tested Java 21 personal expense tracker using `BigDecimal` currency handling, category grouping via Stream API, and CSV persistence.

## Features
- Add validated expenses (`id`, `date`, `category`, positive `BigDecimal` amount, `description`)
- Total spend & category breakdown
- CSV export & import

## Run Tests
```bash
mvn -B test
```
