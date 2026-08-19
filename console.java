import java.util.*;

// Ekta financial activity
class Transaction {
    String type;
    double amount;
    double balanceAfter;

    Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    void show() {
        System.out.println(type + " -> Amount: " + amount + ", Balance After: " + balanceAfter);
    }
}

// Ekjon customer
class Customer {
    String id;
    String name;
    String password;
    double balance;
    ArrayList<Transaction> history;

    Customer(String id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.balance = 0;
        this.history = new ArrayList<Transaction>();
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        balance = balance + amount;
        Transaction t = new Transaction("DEPOSIT", amount, balance);
        history.add(t);
        System.out.println("Deposit successful!");
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        if (amount > balance) {
            System.out.println("Not enough balance!");
            return;
        }
        balance = balance - amount;
        Transaction t = new Transaction("WITHDRAW", amount, balance);
        history.add(t);
        System.out.println("Withdraw successful!");
    }

    void showHistory() {
        if (history.size() == 0) {
            System.out.println("No transactions yet.");
            return;
        }
        for (int i = 0; i < history.size(); i++) {
            history.get(i).show();
        }
    }
}

// Sob customer manage kore
class Bank {
    ArrayList<Customer> customers;
    int nextId;

    Bank() {
        customers = new ArrayList<Customer>();
        nextId = 1;
    }

    void register(String name, String password) {
        String id = "C" + nextId;
        nextId = nextId + 1;
        Customer c = new Customer(id, name, password);
        customers.add(c);
        System.out.println("Registered! Your ID is: " + id);
    }

    // Shudhu ID diye khoja (login chara)
    Customer find(String id) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).id.equals(id)) {
                return customers.get(i);
            }
        }
        System.out.println("Customer not found!");
        return null;
    }

    // Login: ID + password verify kore
    Customer login(String id, String password) {
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            if (c.id.equals(id)) {
                if (c.password.equals(password)) {
                    System.out.println("Login successful! Welcome, " + c.name);
                    return c;
                } else {
                    System.out.println("Wrong password!");
                    return null;
                }
            }
        }
        System.out.println("Customer not found!");
        return null;
    }

    void showAll() {
        if (customers.size() == 0) {
            System.out.println("No customers yet.");
            return;
        }
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            System.out.println(c.id + " - " + c.name + " - Balance: " + c.balance);
        }
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Admin - View All Customers");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Set a password: ");
                String password = sc.nextLine();
                bank.register(name, password);
            }
            else if (choice == 2) {
                System.out.print("Enter Customer ID: ");
                String id = sc.nextLine();
                System.out.print("Enter password: ");
                String password = sc.nextLine();
                Customer c = bank.login(id, password);

                // Login successful hole customer-er own menu
                if (c != null) {
                    int innerChoice = -1;
                    while (innerChoice != 0) {
                        System.out.println("");
                        System.out.println("--- " + c.name + "'s Menu ---");
                        System.out.println("1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Check Balance");
                        System.out.println("4. View History");
                        System.out.println("0. Logout");
                        System.out.print("Enter choice: ");
                        innerChoice = sc.nextInt();
                        sc.nextLine();

                        if (innerChoice == 1) {
                            System.out.print("Enter amount: ");
                            double amt = sc.nextDouble();
                            c.deposit(amt);
                        }
                        else if (innerChoice == 2) {
                            System.out.print("Enter amount: ");
                            double amt = sc.nextDouble();
                            c.withdraw(amt);
                        }
                        else if (innerChoice == 3) {
                            System.out.println("Balance: " + c.balance);
                        }
                        else if (innerChoice == 4) {
                            c.showHistory();
                        }
                        else if (innerChoice == 0) {
                            System.out.println("Logged out.");
                        }
                        else {
                            System.out.println("Invalid choice!");
                        }
                    }
                }
            }
            else if (choice == 3) {
                bank.showAll();
            }
            else if (choice == 0) {
                System.out.println("Goodbye!");
            }
            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}