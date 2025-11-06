package com.smartbank.models;

public abstract class Account {
    protected String accountNumber;
    protected String customerName;
    protected double balance;

    public Account(String accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }

    public abstract double calculateMonthlyInterest();

    public void printAccountDetails() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Account[" + accountNumber + ", " + customerName + ", Balance: " + balance + "]";
    }
}
