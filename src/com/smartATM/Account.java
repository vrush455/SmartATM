package com.smartATM;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private String userId;
    private String pin;
    private String name;
    private double balance;
    private List<Transaction> transactions;

    public Account(String userId, String pin, String name, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.name = name;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public boolean validatePin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount, "Money deposited successfully"));
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount, "Money withdrawn successfully"));
            return true;
        }
        return false;
    }

    public boolean transfer(Account receiver, double amount) {
        if (amount <= balance) {
            balance -= amount;
            receiver.balance += amount;

            transactions.add(new Transaction(
                    "Transfer",
                    amount,
                    "Transferred to " + receiver.getName()
            ));

            receiver.transactions.add(new Transaction(
                    "Received",
                    amount,
                    "Received from " + this.name
            ));

            return true;
        }
        return false;
    }

    public void showTransactionHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        System.out.println("\nTransaction History:");
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }
}