package org.example.Services;

import org.example.entities.Bank;
import org.example.entities.BankAccount;

import java.util.Scanner;

public class BankingApp {
    private Bank bank;
    private Scanner scanner;

    //constructor
    public BankingApp() {
        this.bank = new Bank();
        this.scanner = new Scanner(System.in);
    }

    //meniu afisare
    private void displayMenu() {
            System.out.println("\n=== Banking Menu ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Check Balance");
            System.out.println("6. View Transaction History");
            System.out.println("7. View All Accounts");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
    }

    //metoda pentru rularea aplicatiei
    public void start() {
        System.out.println("Welcome to Simple Banking System!");
        System.out.println("================================");
        //meniu principal
        while (true) {
            displayMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    transfer();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    viewTransactionHistory();
                    break;
                case 7:
                    viewAllAccounts();
                    break;
                case 8:
                    System.out.println("Thank you for using Simple Banking System!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    //metoda pentru alegerea optiunii in meniu
    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    //metoda creare cont
    private void createAccount() {
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();

        System.out.print("Enter initial deposit amount: $");

        try {
            double initialBalance = Double.parseDouble(scanner.nextLine());
            bank.createAccount(name, initialBalance);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount entered!");
        }
    }

    //metoda depunere bani in cont
    private void deposit() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        BankAccount account = bank.getAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter deposit amount: $");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            account.deposit(amount);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount entered!");
        }
    }

    //metoda pt scos bani din cont
    private void withdraw() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        BankAccount account = bank.getAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter withdrawal amount: $");
        //apelam functia din bankaccount "withdraw"
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            account.withdraw(amount);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount entered!");
        }
    }

    //metoda transfer
    private void transfer() {
        System.out.print("Enter sender account number: ");
        String fromAccount = scanner.nextLine();

        System.out.print("Enter receiver account number: ");
        String toAccount = scanner.nextLine();

        System.out.print("Enter transfer amount: $");
        //apelam functia din clasa bank
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            bank.transfer(fromAccount, toAccount, amount);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount entered!");
        }
    }

    //metoda pt vizualizarea banilor din cont
    private void checkBalance() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        BankAccount account = bank.getAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        //apelam functia din bankaccount
        account.displayAccountInfo();
    }

    //metoda pentru vizualizarea istoricului tranzactiilor
    private void viewTransactionHistory() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        BankAccount account = bank.getAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        account.displayTransactionHistory();
    }

    //metoda pentru vizualizarea tuturor conturilor din banca
    private void viewAllAccounts() {
        bank.displayAllAccounts();
    }
}
