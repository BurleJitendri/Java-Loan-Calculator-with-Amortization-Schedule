package com.example.loancalc;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class SimpleInterestLoanTest {

    @Test
    void testMonthlyPaymentAndTotals() {
        SimpleInterestLoan loan = new SimpleInterestLoan(new BigDecimal("5000.00"), new BigDecimal("0.05"), 3);
        // Total interest = 5000 * 0.05 * 3 = 750.00; Monthly = 5750 / 36 = 159.72
        assertEquals(new BigDecimal("159.72"), loan.monthlyPayment());
        assertEquals(new BigDecimal("750.00"), loan.totalInterestPaid());
    }

    @Test
    void testScheduleSumsToPrincipal() {
        SimpleInterestLoan loan = new SimpleInterestLoan(new BigDecimal("5000.00"), new BigDecimal("0.05"), 3);
        var rows = loan.amortizationSchedule();
        BigDecimal principalSum = BigDecimal.ZERO;
        BigDecimal interestSum = BigDecimal.ZERO;
        for (var r : rows) {
            principalSum = principalSum.add(r.principalPaid());
            interestSum = interestSum.add(r.interestPaid());
        }
        assertEquals(loan.getPrincipal().setScale(2), principalSum);
        assertEquals(loan.totalInterestPaid(), interestSum.setScale(2));
        assertEquals(new BigDecimal("0.00"), rows.get(rows.size()-1).endingBalance());
    }
}
