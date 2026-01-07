package app;

import java.util.HashMap;
import java.util.Map;

public class Bank {

    private Map<String, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();
    }

    public void addAccount(String accountNumber, String customerName, double balance) {
        if (accounts.containsKey(accountNumber)) {
            System.out.println("❌ Account already exists!");
            return;
        }
        if (balance < 0) {
            System.out.println("❌ Initial balance cannot be negative!");
            return;
        }
        accounts.put(accountNumber, new Account(accountNumber, customerName, balance));
        System.out.println("✅ Account created successfully!");
    }

    public void displayAccountInfo(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account != null) {
            System.out.println("\n--- Account Details ---");
            System.out.println("Account Number : " + account.getAccountNumber());
            System.out.println("Customer Name  : " + account.getCustomerName());
            System.out.println("Balance        : $" + account.getBalance());
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    public void deposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account != null) {
            if (amount <= 0) {
                System.out.println("❌ Invalid deposit amount!");
                return;
            }
            account.deposit(amount);
            System.out.println("✅ Deposit successful!");
            System.out.println("Updated Balance: $" + account.getBalance());
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    public void withdraw(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account != null) {
            if (amount <= 0) {
                System.out.println("❌ Invalid withdrawal amount!");
                return;
            }
            if (account.withdraw(amount)) {
                System.out.println("✅ Withdrawal successful!");
                System.out.println("Updated Balance: $" + account.getBalance());
            } else {
                System.out.println("❌ Insufficient balance!");
            }
        } else {
            System.out.println("❌ Account not found!");
        }
    }
}

