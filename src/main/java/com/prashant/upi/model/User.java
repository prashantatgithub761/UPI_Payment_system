package com.prashant.upi.model;

import java.util.Scanner;
import java.time.LocalDate;

public class User {


    private String name;
    private String upiId;
    private String pin;
    private BankAccount bankAccount;

    private double dailyTransferredAmount = 0;
    private LocalDate lastTransactionDate = LocalDate.now();

    public User(String name, String upiId, String pin, BankAccount bankAccount) {
        this.name = name;
        this.upiId = upiId;
        this.pin = pin;
        this.bankAccount = bankAccount;
    }

    public String getUpiId() {
        return upiId;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public boolean validatePin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    public void updateDailyTransfer(double amount) {
        LocalDate today = LocalDate.now();

        if (!today.equals(lastTransactionDate)) {
            dailyTransferredAmount = 0;
            lastTransactionDate = today;
        }

        dailyTransferredAmount += amount;
    }

    public double getDailyTransferredAmount() {
        return dailyTransferredAmount;
    }
}