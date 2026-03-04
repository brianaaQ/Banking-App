package org.example.entities;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    public double balance;
    public List<Transaction> transactions;

    //constructor
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();

        if (initialBalance > 0) {
            transactions.add(new Transaction("DEPOSIT", initialBalance, "Initial deposit"));
        }
    }

    //getteri
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    //metoda pentru a adauga bani in cont
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive!");
            return false;
        }

        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, "Cash deposit"));
        System.out.printf("Successfully deposited $%.2f. New balance: $%.2f%n", amount, balance);
        return true;
    }

    //metoda pentru a scoate bani din cont
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient funds! Current balance: $" + String.format("%.2f", balance));
            return false;
        }

        balance -= amount;
        transactions.add(new Transaction("WITHDRAWAL", amount, "Cash withdrawal"));
        System.out.printf("Successfully withdrew $%.2f. New balance: $%.2f%n", amount, balance);
        return true;
    }

    //metoda pentru afisarea informatiilor despe un cont
    public void displayAccountInfo() {
        System.out.println("\n=== Account Information ===");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
    }

    //metoda pentru afisarea tuturor tranzactiilor de pe un cont ales
    public void displayTransactionHistory() {
        System.out.println("\n=== Transaction History ===");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
