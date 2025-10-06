# Brief Report

## Goal
Create a clean, extensible Java application that calculates monthly payments and prints a full amortization schedule for at least two loan types: **Fixed-Rate** and **Simple-Interest**.

## Design
- **OOP**: An abstract `Loan` holds common state (principal, annual rate, term) and validation. Concrete subclasses implement specific formulas and schedule logic.
- **Precision**: All math uses `BigDecimal` with a high-precision `MathContext`; amounts shown to users are rounded to 2 decimals.
- **Schedules**: A tiny data class `AmortizationEntry` represents a schedule row; generation methods return a list that the CLI prints in a neat table.
- **CLI**: Simple menu-driven app using `Scanner`, with robust input parsing and retry loops.
- **Tests**: JUnit 5 tests cover monthly payment, total interest, and schedule sum checks for both loan types.

## Key Formulas
**Fixed-Rate (amortized)**

Let `P` = principal, `r` = monthly rate (`annualRate / 12`), `n` = number of payments (`years * 12`).

If `r > 0`:

```
M = P * r * (1 + r)^n / ((1 + r)^n - 1)
```

If `r = 0`:

```
M = P / n
```

**Simple Interest**

```
TotalInterest = P * AnnualRate * Years
MonthlyPayment = (P + TotalInterest) / (Years * 12)
```

Interest is distributed evenly across months; principal is the remainder of the monthly payment.

## Challenges & Resolutions
- **Rounding drift** across many periods: corrected by adjusting the final payment to zero out the balance.
- **Zero-rate edge case**: added a dedicated branch in the fixed-rate formula.
- **Validation & UX**: implemented clear error messages and retry loops.

## Extensibility
New loan types can subclass `Loan` and override `monthlyPayment`, `totalInterestPaid`, and `amortizationSchedule`. The CLI menu can be extended with new options without touching the existing types.
