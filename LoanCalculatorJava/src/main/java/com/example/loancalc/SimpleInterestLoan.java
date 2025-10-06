package com.example.loancalc;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Simple-interest loan: interest accrues on the original principal.
 * We distribute total interest evenly across months, adjusting the final row to fix rounding drift.
 */
public class SimpleInterestLoan extends Loan {

    public SimpleInterestLoan(BigDecimal principal, BigDecimal annualInterestRate, int termYears) {
        super(principal, annualInterestRate, termYears);
    }

    public BigDecimal totalInterest() {
        return principal.multiply(annualInterestRate, MC).multiply(new BigDecimal(termYears), MC);
    }

    @Override
    public BigDecimal monthlyPayment() {
        int n = getNumberOfPayments();
        BigDecimal total = principal.add(totalInterest(), MC);
        return money(total.divide(new BigDecimal(n), MC));
    }

    @Override
    public BigDecimal totalInterestPaid() {
        return money(totalInterest());
    }

    @Override
    public List<AmortizationEntry> amortizationSchedule() {
        List<AmortizationEntry> rows = new ArrayList<>();
        int n = getNumberOfPayments();
        BigDecimal monthly = monthlyPayment();
        BigDecimal interestPerMonth = money(totalInterest().divide(new BigDecimal(n), MC));
        BigDecimal remaining = principal;

        for (int i = 1; i <= n; i++) {
            BigDecimal interest = interestPerMonth;
            BigDecimal principalPaid = monthly.subtract(interest, MC);

            if (i == n) {
                // Adjust last row to clear rounding differences
                BigDecimal remainingPrincipal = money(remaining);
                BigDecimal interestSoFar = interestPerMonth.multiply(new BigDecimal(n - 1), MC);
                BigDecimal adjustedInterest = money(totalInterest().subtract(interestSoFar, MC));
                interest = adjustedInterest;
                principalPaid = remainingPrincipal;
                monthly = money(principalPaid.add(interest, MC));
            }

            BigDecimal ending = money(remaining.subtract(principalPaid, MC));
            rows.add(new AmortizationEntry(i, money(remaining), monthly, interest, principalPaid, ending));
            remaining = ending;
        }
        return rows;
    }
}
