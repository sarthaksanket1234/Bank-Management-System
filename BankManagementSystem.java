import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Account {
    private String accNumber;
    private String name;
    private double balance;

    public Account(String accNumber, String name, double balance) {
        this.accNumber = accNumber;
        this.name = name;
        this.balance = balance;
    }

    public String getAccNumber() {
        return accNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            System.out.printf("Deposited %.2f successfully.\n", amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public boolean withdraw(double amount) {
        if(amount <= 0) {
            System.out.println("Invalid withdraw amount.");
            return false;
        }
        if(amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }
        balance -= amount;
        System.out.printf("Withdrawn %.2f successfully.\n", amount);
        return true;
    }

    public void printDetails() {
        System.out.printf("Account Number: %s, Name: %s, Balance: %.2f\n", accNumber, name, balance);
    }
}

public class BankManagementSystem {
    private List<Account> accounts = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    private Account findAccount(String accNumber) {
        for(Account acc : accounts) {
            if(acc.getAccNumber().equals(accNumber))
                return acc;
        }
        return null;
    }

    public void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNumber = sc.nextLine().trim();
        if(findAccount(accNumber) != null) {
            System.out.println("Account already exists.");
            return;
        }
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter Initial Deposit: ");
        double balance = Double.parseDouble(sc.nextLine().trim());
        if(balance < 0) {
            System.out.println("Initial deposit cannot be negative.");
            return;
        }
        accounts.add(new Account(accNumber, name, balance));
        System.out.println("Account created successfully.");
    }

    public void deposit() {
        System.out.print("Enter Account Number: ");
        String accNumber = sc.nextLine().trim();
        Account acc = findAccount(accNumber);
        if(acc == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.print("Enter amount to deposit: ");
        double amount = Double.parseDouble(sc.nextLine().trim());
        acc.deposit(amount);
    }

    public void withdraw() {
        System.out.print("Enter Account Number: ");
        String accNumber = sc.nextLine().trim();
        Account acc = findAccount(accNumber);
        if(acc == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.print("Enter amount to withdraw: ");
        double amount = Double.parseDouble(sc.nextLine().trim());
        acc.withdraw(amount);
    }

    public void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNumber = sc.nextLine().trim();
        Account acc = findAccount(accNumber);
        if(acc == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.printf("Balance of Account %s: %.2f\n", accNumber, acc.getBalance());
    }

    public void listAccounts() {
        if(accounts.isEmpty()) {
            System.out.println("No accounts to display.");
            return;
        }
        System.out.println("List of Accounts:");
        for(Account acc : accounts) {
            acc.printDetails();
        }
    }

    public void menu() {
        while(true) {
            System.out.println("\n--- Bank Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. List all Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();
            switch(choice) {
                case "1": createAccount(); break;
                case "2": deposit(); break;
                case "3": withdraw(); break;
                case "4": checkBalance(); break;
                case "5": listAccounts(); break;
                case "6": System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice!"); break;
            }
        }
    }

    public static void main(String[] args) {
        BankManagementSystem bms = new BankManagementSystem();
        bms.menu();
    }
}
