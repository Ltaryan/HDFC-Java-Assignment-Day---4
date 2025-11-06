package com.smartbank.util;

@FunctionalInterface
public interface InterestCalculator {
    double calculate(double principal, double rate, int years);
}
