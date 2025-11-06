package com.smartbank.transactions;

import com.smartbank.logging.Logger;

public class CardTransaction implements TransactionProcessor, Logger {
    private double chargedAmount;

    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            chargedAmount = amount;
            logInfo("Card Transaction processed: " + amount);
        }
    }

    @Override
    public boolean refund(double amount) {
        if (amount <= chargedAmount) {
            logInfo("Card Refund successful: " + amount);
            return true;
        }
        return false;
    }
}
