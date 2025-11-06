package com.smartbank.models;

public enum AccountType {
    SAVINGS(4),
    CURRENT(3),
    LOAN(10);

    private final double interestRate;

    AccountType(double rate) {
        this.interestRate = rate;
    }

    public double getInterestRate() {
        return interestRate;
    }
}
