package com.example.loancalc;

import java.math.BigDecimal;

/** Immutable row in the amortization schedule. */
public record AmortizationEntry(
        int paymentNumber,
        BigDecimal beginningBalance,
        BigDecimal paymentAmount,
        BigDecimal interestPaid,
        BigDecimal principalPaid,
        BigDecimal endingBalance
) {
    @Override
    public String toString() {
        return String.format("%4d | %10s | %10s | %10s | %10s | %10s",
                paymentNumber,
                beginningBalance.toPlainString(),
                paymentAmount.toPlainString(),
                interestPaid.toPlainString(),
                principalPaid.toPlainString(),
                endingBalance.toPlainString());
    }
}
