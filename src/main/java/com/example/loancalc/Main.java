package com.example.loancalc;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static final String SEP = "--------------------------------------------------------------------------------";

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        System.out.println("Loan Calculator (Fixed-Rate & Simple-Interest)");
        System.out.println("Type 'demo' to run the sample loans.");
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.print("\nChoose loan type [fixed/simple/demo/quit]: ");
                String type = sc.next().trim().toLowerCase(Locale.ROOT);
                if (type.equals("quit") || type.equals("q")) {
                    System.out.println("Goodbye!");
                    return;
                }
                if (type.equals("demo")) {
                    runDemo();
                    continue;
                }
                if (!type.equals("fixed") && !type.equals("simple")) {
                    System.out.println("Invalid choice. Please enter 'fixed', 'simple', 'demo', or 'quit'.");
                    continue;
                }

                BigDecimal principal = readMoney(sc, "Enter principal (e.g., 10000.00): ");
                BigDecimal rate = readRate(sc, "Enter annual interest rate as decimal (e.g., 0.10 for 10%): ");
                int years = readYears(sc, "Enter loan term in years (e.g., 5): ");

                Loan loan = type.equals("fixed")
                        ? new FixedRateLoan(principal, rate, years)
                        : new SimpleInterestLoan(principal, rate, years);

                printLoanSummary(loan);
                printSchedule(loan.amortizationSchedule());
            }
        }
    }

    private static BigDecimal readMoney(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = sc.next();
                BigDecimal v = new BigDecimal(s);
                if (v.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException();
                return v;
            } catch (Exception e) {
                System.out.println("  Invalid amount. Please enter a number greater than 0. Example: 10000.00");
                sc.nextLine();
            }
        }
    }

    private static BigDecimal readRate(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = sc.next();
                BigDecimal v = new BigDecimal(s);
                if (v.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException();
                return v;
            } catch (Exception e) {
                System.out.println("  Invalid rate. Please enter a decimal >= 0. Example: 0.10 means 10%");
                sc.nextLine();
            }
        }
    }

    private static int readYears(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int y = sc.nextInt();
                if (y <= 0) throw new IllegalArgumentException();
                return y;
            } catch (Exception e) {
                System.out.println("  Invalid years. Please enter an integer > 0. Example: 5");
                sc.nextLine();
            }
        }
    }

    private static void printLoanSummary(Loan loan) {
        System.out.println("\n" + SEP);
        System.out.println("Loan Summary");
        System.out.println(SEP);
        System.out.printf("Type: %s%n", loan.getClass().getSimpleName());
        System.out.printf("Principal: %,.2f%n", loan.getPrincipal());
        System.out.printf("Annual Interest Rate: %s%n", loan.getAnnualInterestRate());
        System.out.printf("Term (years): %d%n", loan.getTermYears());
        System.out.printf("Monthly Payment: %s%n", loan.monthlyPayment());
        System.out.printf("Total Interest Paid: %s%n", loan.totalInterestPaid());
        System.out.println(SEP);
    }

    private static void printSchedule(List<AmortizationEntry> rows) {
        System.out.println("Amortization Schedule");
        System.out.println(" Pmt | Begin Bal  |   Payment  |  Interest  |  Principal |  End Bal ");
        System.out.println("-----+------------+------------+------------+------------+-----------");
        for (AmortizationEntry r : rows) {
            System.out.println(String.format("%4d | %10s | %10s | %10s | %10s | %10s",
                    r.paymentNumber(),
                    r.beginningBalance().toPlainString(),
                    r.paymentAmount().toPlainString(),
                    r.interestPaid().toPlainString(),
                    r.principalPaid().toPlainString(),
                    r.endingBalance().toPlainString()));
        }
        System.out.println(SEP + "\n");
    }

    private static void runDemo() {
        System.out.println("\nRunning built-in demo with sample data...");
        Loan fixed = new FixedRateLoan(new BigDecimal("10000.00"), new BigDecimal("0.10"), 5);
        printLoanSummary(fixed);
        printSchedule(fixed.amortizationSchedule());

        Loan simple = new SimpleInterestLoan(new BigDecimal("5000.00"), new BigDecimal("0.05"), 3);
        printLoanSummary(simple);
        printSchedule(simple.amortizationSchedule());
    }
}
