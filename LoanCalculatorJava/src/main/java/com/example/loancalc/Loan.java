package com.example.loancalc;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Base class encapsulating common loan details and validation.
 * Subclasses provide payment and amortization logic.
 */
public abstract class Loan {

    protected final BigDecimal principal;          // > 0
    protected final BigDecimal annualInterestRate; // e.g. 0.10 for 10%, >= 0
    protected final int termYears;                 // > 0

    protected static final MathContext MC = new MathContext(34, RoundingMode.HALF_UP);

    public Loan(BigDecimal principal, BigDecimal annualInterestRate, int termYears) {
        this.principal = requirePositive("principal", principal);
        this.annualInterestRate = requireNonNegative("annualInterestRate", annualInterestRate);
        if (termYears <= 0) {
            throw new IllegalArgumentException("termYears must be > 0");
        }
        this.termYears = termYears;
    }

    // --- Validation helpers ---
    private static BigDecimal requirePositive(String name, BigDecimal v) {
        Objects.requireNonNull(v, name + " cannot be null");
        if (v.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(name + " must be > 0");
        }
        return v;
    }
    private static BigDecimal requireNonNegative(String name, BigDecimal v) {
        Objects.requireNonNull(v, name + " cannot be null");
        if (v.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(name + " must be >= 0");
        }
        return v;
    }

    // --- Getters ---
    public BigDecimal getPrincipal() { return principal; }
    public BigDecimal getAnnualInterestRate() { return annualInterestRate; }
    public int getTermYears() { return termYears; }

    // --- Convenience ---
    public int getNumberOfPayments() {
        return termYears * 12;
    }

    public BigDecimal getMonthlyRate() {
        return annualInterestRate.divide(new BigDecimal("12"), MC);
    }

    /** @return the monthly payment (rounded to 2 decimals for display) */
    public abstract BigDecimal monthlyPayment();

    /** @return total interest paid over the life of the loan (rounded to 2 decimals) */
    public abstract BigDecimal totalInterestPaid();

    /** Generate the full amortization schedule. Amounts are rounded to 2 decimals for each row. */
    public abstract java.util.List<AmortizationEntry> amortizationSchedule();

    // Round helper
    protected static BigDecimal money(BigDecimal v) {
        return v.setScale(2, RoundingMode.HALF_UP);
    }
}
