// Question 4: Write a Java programming to create a banking system with three classes - Bank,
// Account, SavingsAccount, and CurrentAccount. The bank should have a list of accounts and
// methods for adding them. Accounts should be an interface with methods to deposit, withdraw,
// calculate interest, and view balances. SavingsAccount and CurrentAccount should implement the
// Account interface and have their own unique methods.

import java.util.ArrayList;
import java.util.Locale;

public class Question4BankAccounts {
    interface Account {
        void deposit(double amount);
        void withdraw(double amount);
        double calculateInterest();
        void viewBalance();
    }

    static class Bank {
        private final ArrayList<Account> accounts = new ArrayList<>();

        void addAccount(Account account) {
            accounts.add(account); // The same list can hold either type of account.
        }

        void showBalances() {
            for (Account account : accounts) {
                account.viewBalance();
            }
        }
    }

    static class SavingsAccount implements Account {
        private double balance;

        @Override
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        @Override
        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
            } else {
                System.out.println("Savings withdrawal declined.");
            }
        }

        @Override
        public double calculateInterest() {
            return balance * 0.05; // This practice account earns 5% per year.
        }

        void creditInterest() {
            balance += calculateInterest(); // Only savings accounts have this method.
        }

        @Override
        public void viewBalance() {
            System.out.printf(Locale.ROOT, "Savings balance = $%.2f%n", balance);
        }
    }

    static class CurrentAccount implements Account {
        private double balance;
        private final double overdraftLimit = 50.00;

        double getOverdraftLimit() {
            return overdraftLimit;
        }

        @Override
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        @Override
        public void withdraw(double amount) {
            // This account can go below zero, down to its overdraft limit.
            if (amount > 0 && amount <= balance + overdraftLimit) {
                balance -= amount;
            } else {
                System.out.println("Current withdrawal declined.");
            }
        }

        @Override
        public double calculateInterest() {
            return 0.0; // The example current account earns no interest.
        }

        @Override
        public void viewBalance() {
            System.out.printf(Locale.ROOT, "Current balance = $%.2f%n", balance);
        }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        SavingsAccount savings = new SavingsAccount();
        CurrentAccount current = new CurrentAccount();
        bank.addAccount(savings);
        bank.addAccount(current);

        savings.deposit(200);
        savings.withdraw(50);
        System.out.printf(Locale.ROOT, "Savings interest = $%.2f%n", savings.calculateInterest());
        savings.creditInterest();

        current.deposit(100);
        current.withdraw(125);
        System.out.printf(Locale.ROOT, "Overdraft limit = $%.2f%n", current.getOverdraftLimit());
        bank.showBalances();
    }
}
