package com.example.loancalc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class LoanCalculatorCLI {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Loan Calculator ===");

        System.out.print("Enter loan type (fixed/simple): ");
        String type = sc.nextLine().trim().toLowerCase();

        System.out.print("Enter principal amount: ");
        BigDecimal principal = new BigDecimal(sc.nextLine());

        System.out.print("Enter annual interest rate (e.g. 0.05 for 5%): ");
        BigDecimal rate = new BigDecimal(sc.nextLine());

        System.out.print("Enter loan term in years: ");
        int years = Integer.parseInt(sc.nextLine());

        Loan loan;
        if (type.equals("fixed")) {
            loan = new FixedRateLoan(principal, rate, years);
        } else if (type.equals("simple")) {
            loan = new SimpleInterestLoan(principal, rate, years);
        } else {
            System.out.println("Invalid loan type.");
            return;
        }

        System.out.println("\n=== Loan Summary ===");
        System.out.println("Monthly Payment: " + loan.monthlyPayment());
        System.out.println("Total Interest: " + loan.totalInterestPaid());

        System.out.println("\n=== Amortization Schedule ===");
        List<AmortizationEntry> schedule = loan.amortizationSchedule();
        System.out.printf("%-8s %-12s %-12s %-12s %-12s %-12s%n",
                "Payment", "Beg Balance", "Payment Amt", "Interest", "Principal", "End Balance");
        for (AmortizationEntry row : schedule) {
            System.out.printf("%-8d %-12s %-12s %-12s %-12s %-12s%n",
                    row.paymentNumber(),
                    row.beginningBalance(),
                    row.paymentAmount(),
                    row.interestPaid(),
                    row.principalPaid(),
                    row.endingBalance());
        }
    }
}
