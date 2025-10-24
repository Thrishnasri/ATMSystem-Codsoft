import java.io.*;
import java.util.Scanner;


public class ATMSystem {
    // BankAccount class to manage user's account
    static class BankAccount {
        private double balance;

        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        public double getBalance() {
            return balance;
        }

        public boolean withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                return true;
            }
            return false;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }
    }

    // ATM class to handle user interactions
    static class ATM {
        private BankAccount account;
        private Scanner scanner;

        public ATM(BankAccount account) {
            this.account = account;
            this.scanner = new Scanner(System.in);
        }

        public void start() {
            while (true) {
                displayMenu();
                int choice = getUserChoice();
                
                if (choice == 4) {
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                }
                
                processChoice(choice);
            }
        }

        private void displayMenu() {
            System.out.println("\n=== ATM Menu ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Exit");
            System.out.print("Please select an option (1-4): ");
        }

        private int getUserChoice() {
            try {
                int choice = scanner.nextInt();
                if (choice < 1 || choice > 4) {
                    System.out.println("Invalid option. Please choose between 1 and 4.");
                    return 0;
                }
                return choice;
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear invalid input
                return 0;
            }
        }

        private void processChoice(int choice) {
            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    deposit();
                    break;
                case 0:
                    // Invalid choice, do nothing
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }

        private void checkBalance() {
            System.out.printf("Current balance: $%.2f%n", account.getBalance());
        }

        private void withdraw() {
            System.out.print("Enter amount to withdraw: $");
            try {
                double amount = scanner.nextDouble();
                if (amount <= 0) {
                    System.out.println("Error: Amount must be positive.");
                    return;
                }
                if (account.withdraw(amount)) {
                    System.out.printf("Successfully withdrew $%.2f%n", amount);
                    System.out.printf("New balance: $%.2f%n", account.getBalance());
                } else {
                    System.out.println("Error: Insufficient funds or invalid amount.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid amount.");
                scanner.nextLine(); // Clear invalid input
            }
        }

        private void deposit() {
            System.out.print("Enter amount to deposit: $");
            try {
                double amount = scanner.nextDouble();
                if (amount <= 0) {
                    System.out.println("Error: Amount must be positive.");
                    return;
                }
                account.deposit(amount);
                System.out.printf("Successfully deposited $%.2f%n", amount);
                System.out.printf("New balance: $%.2f%n", account.getBalance());
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid amount.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    // Main method to run the ATM system
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.00); // Initial balance of $1000
        ATM atm = new ATM(account);
        System.out.println("Welcome to the ATM System");
        atm.start();
    }
}