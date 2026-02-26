package com.prashant.upi.exception;

public class DailyLimitExceededException extends Exception {

    public DailyLimitExceededException(String message) {
        super(message);
    }
}