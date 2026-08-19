import java.io.*;
import java.util.*;

/*
    Login screen -> UserId, Pass
        if no account -> Register

    Register -> Application Form (Name, Father's Name, Mother's Name, Gender, Email, NID)
        check all fields filled -> if not, error pop up
        Next -> autogenerate userId, set password
        check password filled -> if not, error pop up
        Submit -> save all data to a text file -> success pop up -> back to Login

    Login -> check userId/pass filled -> if not, error
          -> check accounts file exists -> if not, error pop up
          -> check userId/pass match -> if not, error pop up
                                      -> if match, go to Main Menu

    Main Menu -> Balance, Deposit, Withdraw, Fund Transfer, Transaction History, Exit

    Balance -> show current balance, back
    Deposit -> Enter Amount -> if not filled, error pop up -> else update balance
    Withdraw -> Enter Amount -> if sufficient balance, remove from balance -> else error pop up
    Fund Transfer -> Receiver userId + Amount -> if sufficient balance, remove from balance -> else insufficient pop up
    Transaction History -> show history, back
*/

class Account {
    private String userId;
    private String password;
    private String name;
    private String fatherName;
    private String motherName;
    private String gender;
    private String email;
    private String nid;
    private double balance;
    private List<String> history;

    public Account(String userId, String password, String name, String fatherName,
                   String motherName, String gender, String email, String nid, double initialBalance) {
        this.userId = userId;
        this.password = password;
        this.name = name;
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.gender = gender;
        this.email = email;
        this.nid = nid;
        this.balance = initialBalance;
        this.history = new ArrayList<>();
    }

    public String getUserId() { return userId; }
    public String getPassword() { return password; }
    public double getBalance() { return balance; }
    public List<String> getHistory() { return history; }
    public void setHistory(List<String> history) { this.history = history; }

    // deposit() -> amount > 0 ? balance += amount, add to history, return true : return false
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add("Deposit: " + amount + " | Balance: " + balance);
            return true;
        }
        return false;
    }

    // withdraw() -> amount > 0 && amount <= balance ? balance -= amount, add to history, return true : return false
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            history.add("Withdraw: " + amount + " | Balance: " + balance);
            return true;
        }
        return false;
    }

    // transfer() -> balance >= amount ? balance -= amount, add to history, return true : return false
    public boolean transfer(String receiverId, double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            history.add("Transfer: " + amount + " to " + receiverId + " | Balance: " + balance);
            return true;
        }
        return false;
    }

    // one line record for accounts.txt
    public String toFileLine() {
        return userId + "|" + password + "|" + name + "|" + fatherName + "|" + motherName + "|"
                + gender + "|" + email + "|" + nid + "|" + balance;
    }

    public static Account fromFileLine(String line) {
        String[] p = line.split("\\|", -1);
        return new Account(p[0], p[1], p[2], p[3], p[4], p[5], p[6], p[7], Double.parseDouble(p[8]));
    }
}

public class ConsoleBankSystem {

    private static final String ACCOUNTS_FILE = "accounts.txt";
    private static Scanner sc = new Scanner(System.in);
    private static Account current;

    public static void main(String[] args) {
        boolean exitApp = false;
        while (!exitApp) {
            System.out.println("\n1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    if (login()) {
                        showMenu();
                    }
                    break;
                case "2":
                    register();
                    break;
                case "3":
                    exitApp = true;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        sc.close();
    }

    // ---------------- REGISTER ----------------

    private static void register() {
        System.out.println("\n--- Application Form ---");

        String name = askRequired("Name: ");
        String fatherName = askRequired("Father's Name: ");
        String motherName = askRequired("Mother's Name: ");
        String gender = askRequired("Gender: ");
        String email = askRequired("Email: ");
        String nid = askRequired("NID: ");

        String userId = autoGenerateUserId();
        String password = askRequired("Set Password: ");

        Account acc = new Account(userId, password, name, fatherName, motherName, gender, email, nid, 0.0);
        saveAccount(acc);

        System.out.println("\n[SUCCESS] Registration completed.");
        System.out.println("Your User ID is: " + userId);
        System.out.println("Please remember this ID to log in.");
    }

    private static String askRequired(String label) {
        String value;
        while (true) {
            System.out.print(label);
            value = sc.nextLine().trim();
            if (!value.isEmpty()) {
                break;
            }
            System.out.println("[ERROR] This field cannot be empty.");
        }
        return value;
    }

    private static String autoGenerateUserId() {
        return "USR" + (1000 + new Random().nextInt(9000));
    }

    private static void saveAccount(Account acc) {
        try (FileWriter fw = new FileWriter(ACCOUNTS_FILE, true)) {
            fw.write(acc.toFileLine() + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save account: " + e.getMessage());
        }
    }

    // ---------------- LOGIN ----------------

    private static boolean login() {
        System.out.print("User ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Password: ");
        String pass = sc.nextLine().trim();

        if (id.isEmpty() || pass.isEmpty()) {
            System.out.println("[ERROR] User ID and Password are required.");
            return false;
        }

        File file = new File(ACCOUNTS_FILE);
        if (!file.exists()) {
            System.out.println("[ERROR] No accounts found. Please register first.");
            return false;
        }

        Account found = findAccount(id, pass);
        if (found == null) {
            System.out.println("[ERROR] Invalid User ID or Password.");
            return false;
        }

        found.setHistory(loadHistory(id));
        current = found;
        System.out.println("\n[SUCCESS] Login successful. Welcome, " + current.getUserId());
        return true;
    }

    private static Account findAccount(String id, String pass) {
        List<Account> all = loadAllAccounts();
        for (Account a : all) {
            if (a.getUserId().equals(id) && a.getPassword().equals(pass)) {
                return a;
            }
        }
        return null;
    }

    private static List<Account> loadAllAccounts() {
        List<Account> list = new ArrayList<>();
        File file = new File(ACCOUNTS_FILE);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    list.add(Account.fromFileLine(line));
                }
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not read accounts: " + e.getMessage());
        }
        return list;
    }

    // rewrites the whole accounts file after a balance change
    private static void updateAccount(Account acc) {
        List<Account> all = loadAllAccounts();
        try (FileWriter fw = new FileWriter(ACCOUNTS_FILE, false)) {
            for (Account a : all) {
                if (a.getUserId().equals(acc.getUserId())) {
                    fw.write(acc.toFileLine() + System.lineSeparator());
                } else {
                    fw.write(a.toFileLine() + System.lineSeparator());
                }
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not update account: " + e.getMessage());
        }
    }

    private static String historyFileName(String userId) {
        return "history_" + userId + ".txt";
    }

    private static List<String> loadHistory(String userId) {
        List<String> list = new ArrayList<>();
        File file = new File(historyFileName(userId));
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    list.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not read history: " + e.getMessage());
        }
        return list;
    }

    private static void appendHistory(String userId, String entry) {
        try (FileWriter fw = new FileWriter(historyFileName(userId), true)) {
            fw.write(entry + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save history: " + e.getMessage());
        }
    }

    // ---------------- MAIN MENU ----------------

    private static void showMenu() {
        boolean logout = false;

        while (!logout) {
            System.out.println("\n1. Balance\n2. Deposit\n3. Withdraw\n4. Fund Transfer\n5. Transaction History\n6. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("Balance: " + current.getBalance());
                    break;

                case "2":
                    System.out.print("Enter Amount: ");
                    String depInput = sc.nextLine().trim();
                    if (depInput.isEmpty()) {
                        System.out.println("[ERROR] Amount cannot be empty.");
                        break;
                    }
                    double depAmount = parseAmount(depInput);
                    if (current.deposit(depAmount)) {
                        updateAccount(current);
                        appendHistory(current.getUserId(), current.getHistory().get(current.getHistory().size() - 1));
                        System.out.println("[SUCCESS] Balance updated: " + current.getBalance());
                    } else {
                        System.out.println("[ERROR] Invalid amount.");
                    }
                    break;

                case "3":
                    System.out.print("Enter Amount: ");
                    double withAmount = parseAmount(sc.nextLine().trim());
                    if (current.withdraw(withAmount)) {
                        updateAccount(current);
                        appendHistory(current.getUserId(), current.getHistory().get(current.getHistory().size() - 1));
                        System.out.println("[SUCCESS] Balance updated: " + current.getBalance());
                    } else {
                        System.out.println("[ERROR] Insufficient balance or invalid amount.");
                    }
                    break;

                case "4":
                    System.out.print("Receiver User ID: ");
                    String receiverId = sc.nextLine().trim();
                    System.out.print("Enter Amount: ");
                    double transferAmount = parseAmount(sc.nextLine().trim());
                    if (current.transfer(receiverId, transferAmount)) {
                        updateAccount(current);
                        appendHistory(current.getUserId(), current.getHistory().get(current.getHistory().size() - 1));
                        System.out.println("[SUCCESS] Transferred to " + receiverId + ". Balance: " + current.getBalance());
                    } else {
                        System.out.println("[ERROR] Insufficient balance.");
                    }
                    break;

                case "5":
                    System.out.println("--- Transaction History ---");
                    if (current.getHistory().isEmpty()) {
                        System.out.println("No transactions yet.");
                    } else {
                        for (String h : current.getHistory()) {
                            System.out.println("- " + h);
                        }
                    }
                    break;

                case "6":
                    logout = true;
                    System.out.println("Logged out.");
                    break;

                default:
                    System.out.println("Invalid option. Choose between 1 and 6.");
            }
        }
    }

    private static double parseAmount(String input) {
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
