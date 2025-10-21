import java.io.*;
import java.util.*;

public class Bank {
    private List<Account> accounts;
    private final String FILE_NAME = "accounts.txt";

    public Bank() {
        accounts = new ArrayList<>();
        loadAccounts();
    }

    public void createAccount(String accountNumber, String holderName, double initialBalance) {
        Account acc = new Account(accountNumber, holderName, initialBalance);
        accounts.add(acc);
        saveAccounts();
        System.out.println("✅ Account created successfully!");
    }

    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    public void deposit(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
            saveAccounts();
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    public void withdraw(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.withdraw(amount);
            saveAccounts();
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    public void checkBalance(String accountNumber) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            System.out.println("💰 Account Balance: ₹" + acc.getBalance());
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    public void saveAccounts() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Account acc : accounts) {
                writer.write(acc.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving accounts!");
        }
    }

    public void loadAccounts() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    Account acc = new Account(data[0], data[1], Double.parseDouble(data[2]));
                    accounts.add(acc);
                }
            }
        } catch (IOException e) {
            System.out.println("No previous account data found. Starting fresh!");
        }
    }
}
