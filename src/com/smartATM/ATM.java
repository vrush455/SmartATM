package com.smartATM;

import java.util.Scanner;

public class ATM {
    private Bank bank;
    private Scanner scanner;
    private Account currentAccount;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=================================");
        System.out.println("      Welcome to Smart ATM       ");
        System.out.println("=================================");

        login();

        if (currentAccount != null) {
            showMenu();
        }
    }

    private void login() {
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("\nEnter User ID: ");
            String userId = scanner.nextLine();

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine();

            currentAccount = bank.authenticateUser(userId, pin);

            if (currentAccount != null) {
                System.out.println("\nLogin successful. Welcome, " + currentAccount.getName() + "!");
                return;
            }

            attempts--;
            System.out.println("Invalid User ID or PIN. Attempts left: " + attempts);
        }

        System.out.println("Too many failed attempts. Account access blocked.");
    }

    private void showMenu() {
        int choice;

        do {
            System.out.println("\n========== ATM Menu ==========");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");
            System.out.print("Choose an option: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    currentAccount.showTransactionHistory();
                    break;
                case 2:
                    withdrawMoney();
                    break;
                case 3:
                    depositMoney();
                    break;
                case 4:
                    transferMoney();
                    break;
                case 5:
                    System.out.println("Current Balance: Rs. " + currentAccount.getBalance());
                    break;
                case 6:
                    System.out.println("Thank you for using Smart ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }

        } while (choice != 6);
    }

    private void withdrawMoney() {
        System.out.print("Enter amount to withdraw: Rs. ");
        double amount = readDouble();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        if (currentAccount.withdraw(amount)) {
            System.out.println("Withdrawal successful.");
            System.out.println("Remaining Balance: Rs. " + currentAccount.getBalance());
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    private void depositMoney() {
        System.out.print("Enter amount to deposit: Rs. ");
        double amount = readDouble();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        currentAccount.deposit(amount);
        System.out.println("Deposit successful.");
        System.out.println("Current Balance: Rs. " + currentAccount.getBalance());
    }

    private void transferMoney() {
        System.out.print("Enter receiver User ID: ");
        String receiverId = scanner.nextLine();

        Account receiver = bank.getAccount(receiverId);

        if (receiver == null) {
            System.out.println("Receiver account not found.");
            return;
        }

        if (receiver == currentAccount) {
            System.out.println("You cannot transfer money to your own account.");
            return;
        }

        System.out.print("Enter amount to transfer: Rs. ");
        double amount = readDouble();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        if (currentAccount.transfer(receiver, amount)) {
            System.out.println("Transfer successful.");
            System.out.println("Current Balance: Rs. " + currentAccount.getBalance());
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }

        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid amount: ");
            scanner.next();
        }

        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}