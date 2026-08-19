package bank.management.system;

import java.util.*;

public class AccountCalculation {
    private String userId;
    private double balance;
    private List<String> history;

    // Constructor
    public AccountCalculation(String userId, double initialBalance) {
        this.userId = userId;
        this.balance = initialBalance;
        this.history = new ArrayList<>();
        this.history.add("Current balance: tk" + initialBalance);
    }

    // Getter methods
    public String getUserId() {
        return userId;
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getHistory() {
        return history;
    }

    // deposit
    public boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            history.add("Deposited: tk" + amount + " | Current Balance: " + balance+"tk");
            return true;
        }
        return false;
    }

    // withdraw
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            this.balance -= amount;
            history.add("Withdrawn: tk" + amount + " | Current Balance: tk" + balance);
            return true;
        }
        return false;
    }

    // fund Transfer
    public boolean transfer(String receiverId, double amount) {
        if (amount > 0 && amount <= balance) {
            this.balance -= amount;
            history.add("Transferred: tk" + amount + " to " + receiverId + " | Current Balance: tk" + balance);
            return true;
        }
        return false;
    }
}
