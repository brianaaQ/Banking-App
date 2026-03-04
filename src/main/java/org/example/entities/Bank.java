package org.example.entities;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    public Map<String, BankAccount> accounts;
    private int nextAccountNumber;

    //constructor
    public Bank() {
        this.accounts = new HashMap<>();
        this.nextAccountNumber = 1001;
    }

    //metoda pentru crearea unui cont
    public String createAccount(String accountHolder, double initialBalance) {
        if (initialBalance < 0) {
            System.out.println("Initial balance cannot be negative!");
            return null;
        }

        String accountNumber = String.valueOf(nextAccountNumber++);
        BankAccount account = new BankAccount(accountNumber, accountHolder, initialBalance);
        accounts.put(accountNumber, account);

        System.out.printf("Account created successfully! Account Number: %s%n", accountNumber);
        return accountNumber;
    }

    //getteri
    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    //metoda pentru transfer bancar
    public boolean transfer(String fromAccount, String toAccount, double amount) {
        BankAccount sender = accounts.get(fromAccount);
        BankAccount receiver = accounts.get(toAccount);

        if (sender == null) {
            System.out.println("Sender account not found!");
            return false;
        }

        if (receiver == null) {
            System.out.println("Receiver account not found!");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Transfer amount must be positive!");
            return false;
        }

        if (sender.getBalance() < amount) {
            System.out.println("Insufficient funds in sender account!");
            return false;
        }

        //adaugarea/scaderea banilor dupa transfer
        sender.balance -= amount;
        receiver.balance += amount;

        //salvarea tranzactiei/confirmarea ca a mers
        sender.transactions.add(new Transaction("TRANSFER OUT", amount,
                "Transfer to account " + toAccount));
        receiver.transactions.add(new Transaction("TRANSFER IN", amount,
                "Transfer from account " + fromAccount));

        //spune suma si persoana care trimite/primeste
        System.out.printf("Successfully transferred $%.2f from %s to %s%n",
                amount, fromAccount, toAccount);
        return true;
    }

    //afisarea tuturor conturilor existente
    public void displayAllAccounts() {
        System.out.println("\n=== All Bank Accounts ===");
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        //ia din map de ce are nevoie
        for (BankAccount account : accounts.values()) {
            System.out.printf("Account: %s | Holder: %s | Balance: $%.2f%n",
                    account.getAccountNumber(), account.getAccountHolder(), account.getBalance());
        }
    }


}
