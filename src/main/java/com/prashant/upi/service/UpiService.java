package com.prashant.upi.service;

import com.prashant.upi.exception.InsufficientBalanceException;
import com.prashant.upi.exception.InvalidPinException;
import com.prashant.upi.model.Transaction;
import com.prashant.upi.model.User;
import com.prashant.upi.model.BankAccount;
import com.prashant.upi.repository.TransactionRepository;
import com.prashant.upi.repository.UserRepository;

public class UpiService {

    private UserRepository userRepository;
    private TransactionRepository transactionRepository;

    public UpiService(UserRepository userRepository,
                      TransactionRepository transactionRepository) {
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
    }
    public void createUser(String name,
                           String upiId,
                           String pin,
                           String accountNumber,
                           double initialBalance) {

        if (userRepository.findByUpiId(upiId) != null) {
            throw new RuntimeException("UPI ID already exists!");
        }

        User newUser = new User(
                name,
                upiId,
                pin,
                new BankAccount(accountNumber, initialBalance)
        );

        userRepository.save(newUser);
    }
    public double checkBalance(String upiId, String pin)
            throws InvalidPinException {

        User user = userRepository.findByUpiId(upiId);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        if (!user.validatePin(pin)) {
            throw new InvalidPinException("Invalid PIN");
        }

        return user.getBankAccount().getBalance();
    }
    public void listAllUsers() {

        if (userRepository.getAllUsers().isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        userRepository.getAllUsers().forEach(user ->
                System.out.println("Name: " + user.getUpiId() +
                        " | Balance: ₹" +
                        user.getBankAccount().getBalance()));
    }

    public Transaction sendMoney(String senderUpi,
                                 String receiverUpi,
                                 double amount,
                                 String pin)
            throws InsufficientBalanceException,
            InvalidPinException {

        User sender = userRepository.findByUpiId(senderUpi);
        User receiver = userRepository.findByUpiId(receiverUpi);

        if (sender == null || receiver == null) {
            throw new RuntimeException("User not found");
        }

        if (!sender.validatePin(pin)) {
            throw new InvalidPinException("Invalid PIN");
        }

        // 🔒 Thread-safe block
        synchronized (sender) {

            if (sender.getBankAccount().getBalance() < amount) {
                throw new InsufficientBalanceException("Insufficient Balance");
            }

            sender.getBankAccount().withdraw(amount);
            receiver.getBankAccount().deposit(amount);
        }

        Transaction transaction =
                new Transaction(senderUpi, receiverUpi, amount);

        transactionRepository.save(transaction);

        return transaction;
    }
}