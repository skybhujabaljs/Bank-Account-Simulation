import java.util.ArrayList;

class Account {
    private final String accountHolder;
    private double balance;
    private ArrayList<String> history;

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.history = new ArrayList<>();
        history.add("Account created with balance: ₹" + initialBalance);
    }

    public Account(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add("Deposited: ₹" + amount);
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            history.add("Withdrew: ₹" + amount);
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Withdrawal amount must be positive!");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void showHistory() {
        System.out.println("\nTransaction History for " + accountHolder + ":");
        for (String record : history) {
            System.out.println(record);
        }
    }
}

public class BankAccountSimulation {
    public static void main(String[] args) {
        Account acc = new Account("Akash", 5000);

        acc.deposit(2000);
        acc.withdraw(1500);
        acc.withdraw(7000);
        acc.deposit(-100);

        System.out.println("\nCurrent Balance: ₹" + acc.getBalance());
        acc.showHistory();
    }
}
