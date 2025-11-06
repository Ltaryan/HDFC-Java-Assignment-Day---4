package com.smartbank;

import com.smartbank.models.*;
import com.smartbank.transactions.*;
import com.smartbank.util.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static final String BANK_NAME = "SmartBank";
    public static final String IFSC_CODE = "SMRT0001234";

    public static void main(String[] args) {
        // Varargs Logger
        Utils.printMessages("Welcome to SmartBank!", "Initializing core system...");

        // Account Types switch-case
        AccountType type = AccountType.SAVINGS;
        switch (type) {
            case SAVINGS:
                System.out.println("Savings Account: Higher interest, limited withdrawals");
                break;
            case CURRENT:
                System.out.println("Current Account: No interest, unlimited transactions");
                break;
            case LOAN:
                System.out.println("Loan Account: Monthly EMIs, high interest");
                break;
        }

        // Loop over Enum
        System.out.println("Available Account Types:");
        for (AccountType at : AccountType.values()) {
            System.out.println(at + " - Interest: " + at.getInterestRate() + "%");
        }

        // Functional Interface - Lambda
        InterestCalculator simpleInterest = (p, r, y) -> p * r * y / 100;
        InterestCalculator compoundInterest = (p, r, y) -> p * Math.pow(1 + r / 100, y) - p;

        System.out.println("Simple Interest: " + simpleInterest.calculate(10000, 5, 2));
        System.out.println("Compound Interest: " + compoundInterest.calculate(10000, 5, 2));

        // Account Upcasting & Downcasting
        Account acc = new SavingsAccount("123", "John Doe", 10000);
        acc.printAccountDetails();
        if (acc instanceof SavingsAccount) {
            ((SavingsAccount) acc).applyCashback("online", 5);
        }

        // Transaction System + Logging
        TransactionProcessor t1 = new UPITransaction();
        TransactionProcessor t2 = new CardTransaction();
        t1.process(500);
        t2.process(1500);

        t1.refund(200);
        t2.refund(1700);  // Should fail

        // Stream API
        List<TransactionProcessor> transactions = Arrays.asList(t1, t2, new UPITransaction(), new CardTransaction());

        System.out.println("\nSuccessful Refund Transactions:");
        transactions.stream()
                .filter(t -> t.refund(100))
                .map(t -> t.getClass().getSimpleName())
                .forEach(System.out::println);

        long upiCount = transactions.stream()
                .filter(t -> t instanceof UPITransaction)
                .count();
        System.out.println("Number of UPI Transactions: " + upiCount);

        System.out.println("Sorted Transaction Types:");
        transactions.stream()
                .map(t -> t.getClass().getSimpleName())
                .sorted()
                .distinct()
                .forEach(System.out::println);
    }
}
