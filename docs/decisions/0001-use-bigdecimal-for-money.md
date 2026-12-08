# 0001 — Use BigDecimal for money

Date: 2026-12-08

## Context
Prices and amounts were stored as `double`. Binary floating point cannot represent most decimal
values exactly (`0.1 + 0.2` gives `0.30000000000000004`), and these errors add up when summing
the lines of a sale.

## Decision
All monetary fields (`Motorcycle.price`, `Accessory.price`, `Sale.finalPrice`, `SaleLine.unitPrice`)
use `BigDecimal`, mapped to `numeric(10,2)` in the database: 10 digits in total, 2 of them decimals.

## Consequences
- Calculations with money are exact.
- Arithmetic is more verbose: `add()` and `multiply()` instead of `+` and `*`.
- `BigDecimal` is immutable: the result of `add()` must be assigned (`total = total.add(...)`),
  otherwise it is lost.
- Values must be compared with `compareTo()`, not `equals()`: `2.0` and `2.00` are not `equals`.