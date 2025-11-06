package com.smartbank.transactions;

import com.smartbank.logging.Logger;

public class UPITransaction implements TransactionProcessor, Logger {
    private double transactionAmount;

    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            transactionAmount = amount;
            logInfo("UPI Transaction processed: " + amount);
        }
    }

    @Override
    public boolean refund(double amount) {
        if (amount <= transactionAmount) {
            logInfo("UPI Refund successful: " + amount);
            return true;
        }
        return false;
    }
}
