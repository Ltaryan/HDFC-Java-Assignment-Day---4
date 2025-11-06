package com.smartbank.models;

public class SavingsAccount extends Account {
    public SavingsAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return balance * (AccountType.SAVINGS.getInterestRate() / 100.0) / 12;
    }

    public void applyCashback(String type) {
        if ("online".equalsIgnoreCase(type)) {
            balance += 10;
        }
    }

    public void applyCashback(String type, double percent) {
        if ("online".equalsIgnoreCase(type)) {
            balance += balance * percent / 100;
        }
    }
}
