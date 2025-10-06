package com.example.loancalc;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class FixedRateLoanTest {

    @Test
    void testMonthlyPaymentAndTotals() {
        FixedRateLoan loan = new FixedRateLoan(new BigDecimal("10000.00"), new BigDecimal("0.10"), 5);
        assertEquals(new BigDecimal("212.47"), loan.monthlyPayment());
        // Allow small tolerance in interest due to rounding
        BigDecimal expected = new BigDecimal("2748.23");
        BigDecimal actual = loan.totalInterestPaid();
        assertTrue(expected.subtract(actual).abs().doubleValue() <= 0.05,
                "Expected approx " + expected + " but got " + actual);
    }

    @Test
    void testScheduleSumsToPrincipal() {
        FixedRateLoan loan = new FixedRateLoan(new BigDecimal("10000.00"), new BigDecimal("0.10"), 5);
        var rows = loan.amortizationSchedule();
        BigDecimal principalSum = BigDecimal.ZERO;
        for (var r : rows) {
            principalSum = principalSum.add(r.principalPaid());
        }
        assertEquals(loan.getPrincipal().setScale(2), principalSum);
        assertEquals(new BigDecimal("0.00"), rows.get(rows.size() - 1).endingBalance());
    }

    @Test
    void testZeroRate() {
        FixedRateLoan loan = new FixedRateLoan(new BigDecimal("1200.00"), BigDecimal.ZERO, 1);
        assertEquals(new BigDecimal("100.00"), loan.monthlyPayment());
        var rows = loan.amortizationSchedule();
        assertEquals(new BigDecimal("0.00"), rows.get(rows.size()-1).endingBalance());
    }
}
