# Loan Calculator (CLI, Java 17, Maven)

A small, object-oriented Java app that:
- calculates monthly payments and total interest for **Fixed-Rate** and **Simple-Interest** loans
- prints a detailed **amortization schedule**

This project implements everything requested in your assignment: core logic, amortization schedules, CLI, unit tests, and Javadoc comments.

---

## Quick Start

**Prereqs:** Java 17+ and Maven 3.9+ installed.

```bash
cd LoanCalculatorJava
mvn -q -DskipTests package
java -jar target/loan-calculator-1.0.0.jar
```

Then follow the prompts. To run with the **sample loans** immediately, choose the `demo` option from the menu.

Run tests:

```bash
mvn -q test
```

---

## Project Structure

```
LoanCalculatorJava/
  src/main/java/com/example/loancalc/
    Loan.java               (abstract base with validation and helpers)
    FixedRateLoan.java      (amortized loan: PMT formula)
    SimpleInterestLoan.java (simple interest distribution)
    AmortizationEntry.java  (one schedule row)
    Main.java               (CLI)
  src/test/java/com/example/loancalc/
    FixedRateLoanTest.java
    SimpleInterestLoanTest.java
  docs/
    Report.md               (brief report)
pom.xml
README.md
```

---

## How to Use (step by step)

1. **Choose a loan type**: `fixed` or `simple` (or select `demo` to load sample inputs).
2. **Enter Principal** (e.g. `10000.00`).
3. **Enter Annual Interest Rate** as a decimal (e.g. `0.10` for 10%).
4. **Enter Loan Term (years)** (e.g. `5`).
5. The app prints **monthly payment** and **total interest**, then the full **amortization table**.

All inputs are validated with friendly error messages.

---

## Notes

- All monetary calculations use `BigDecimal` with high precision and are rounded to **2 decimals** for display.
- If the interest rate is `0`, the formula gracefully falls back to equal principal payments.
- The final schedule row adjusts for any rounding pennies so the ending balance becomes `0.00`.
