package com.example.loancalc;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Standard amortizing (fixed-rate) loan using the PMT formula.
 */
public class FixedRateLoan extends Loan {

    public FixedRateLoan(BigDecimal principal, BigDecimal annualInterestRate, int termYears) {
        super(principal, annualInterestRate, termYears);
    }

    @Override
    public BigDecimal monthlyPayment() {
        int n = getNumberOfPayments();
        BigDecimal r = getMonthlyRate();
        if (r.compareTo(BigDecimal.ZERO) == 0) {
            return money(principal.divide(new BigDecimal(n), MC));
        }
        BigDecimal onePlusR = BigDecimal.ONE.add(r, MC);
        BigDecimal pow = onePlusR.pow(n, MC);
        BigDecimal numerator = principal.multiply(r, MC).multiply(pow, MC);
        BigDecimal denominator = pow.subtract(BigDecimal.ONE, MC);
        BigDecimal m = numerator.divide(denominator, MC);
        return money(m);
    }

    @Override
    public BigDecimal totalInterestPaid() {
        BigDecimal total = monthlyPayment().multiply(new BigDecimal(getNumberOfPayments()), MC);
        return money(total.subtract(principal, MC));
    }

    @Override
    public List<AmortizationEntry> amortizationSchedule() {
        List<AmortizationEntry> rows = new ArrayList<>();
        int n = getNumberOfPayments();
        BigDecimal r = getMonthlyRate();

        BigDecimal remaining = principal;
        BigDecimal monthly = monthlyPayment();

        for (int i = 1; i <= n; i++) {
            BigDecimal interest = money(remaining.multiply(r, MC));
            BigDecimal principalPaid = monthly.subtract(interest, MC);

            // Adjust the final payment to clear any rounding drift
            if (i == n) {
                principalPaid = money(remaining);
                monthly = money(interest.add(principalPaid, MC));
            }

            BigDecimal ending = money(remaining.subtract(principalPaid, MC));
            rows.add(new AmortizationEntry(i, money(remaining), monthly, interest, principalPaid, ending));
            remaining = ending;
        }
        return rows;
    }
}
