package com.prashant.upi.model;

import java.time.LocalDateTime;

public class Transaction {

    private String senderUpi;
    private String receiverUpi;
    private double amount;
    private LocalDateTime timestamp;

    public Transaction(String senderUpi, String receiverUpi, double amount) {
        this.senderUpi = senderUpi;
        this.receiverUpi = receiverUpi;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "from='" + senderUpi + '\'' +
                ", to='" + receiverUpi + '\'' +
                ", amount=" + amount +
                ", time=" + timestamp +
                '}';
    }
}