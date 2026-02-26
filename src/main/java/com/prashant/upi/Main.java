package com.prashant.upi;

import java.util.Scanner;

import com.prashant.upi.exception.InsufficientBalanceException;
import com.prashant.upi.model.BankAccount;
import com.prashant.upi.model.User;
import com.prashant.upi.repository.TransactionRepository;
import com.prashant.upi.repository.UserRepository;
import com.prashant.upi.service.UpiService;

public class Main {

    public static void main(String[] args) {

        // 🔹 Step 1: Initialize repositories and service
        UserRepository userRepo = new UserRepository();
        TransactionRepository transactionRepo = new TransactionRepository();
        UpiService upiService = new UpiService(userRepo, transactionRepo);

        // 🔹 Step 2: Create default users
        User user1 = new User("Prashant", "prashant@upi", "1234",
                new BankAccount("ACC001", 10000));

        User user2 = new User("Rahul", "rahul@upi", "5678",
                new BankAccount("ACC002", 5000));

        userRepo.save(user1);
        userRepo.save(user2);

        // 🔹 Step 3: Start Scanner
        Scanner scanner = new Scanner(System.in);

        while (true) {


            System.out.println("1. Send Money");
            System.out.println("2. View Transactions");
            System.out.println("3. Check Balance");
            System.out.println("4. Create New User");
            System.out.println("5. View All Users");
            System.out.println("6. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();  // consume newline

            if (choice == 1) {

                try {
                    System.out.print("Enter Sender UPI: ");
                    String sender = scanner.nextLine();

                    System.out.print("Enter Receiver UPI: ");
                    String receiver = scanner.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter PIN: ");
                    String pin = scanner.nextLine();

                    upiService.sendMoney(sender, receiver, amount, pin);

                    System.out.println("Transfer Successful!");

                } catch (Exception | InsufficientBalanceException e) {
                    System.out.println("Transaction Failed: " + e.getMessage());
                }

            } else if (choice == 2) {

                transactionRepo.findAll().forEach(System.out::println);

            }
            else if (choice == 3) {

                try {
                    System.out.print("Enter UPI ID: ");
                    String upiId = scanner.nextLine();

                    System.out.print("Enter PIN: ");
                    String pin = scanner.nextLine();

                    double balance = upiService.checkBalance(upiId, pin);

                    System.out.println("Current Balance: ₹" + balance);

                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            else if (choice == 4) {

                try {
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter UPI ID: ");
                    String upiId = scanner.nextLine();

                    System.out.print("Set PIN: ");
                    String pin = scanner.nextLine();

                    System.out.print("Enter Account Number: ");
                    String accountNumber = scanner.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = scanner.nextDouble();
                    scanner.nextLine();

                    upiService.createUser(name, upiId, pin, accountNumber, balance);

                    System.out.println("User created successfully!");

                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            else if (choice == 5) {
                upiService.listAllUsers();
            }
            else if (choice == 6) {
                System.out.println("Exiting...");
                break;
            }
            else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}