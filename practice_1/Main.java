package practice_1;
class BankAccount {
    private String accountHolder;
    private int accountNumber;
    private double balance;

    // Parameterized constructor
    public BankAccount(String accountHolder, int accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }

        balance += amount;
        System.out.println("Depositing " + amount);
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient Balance");
            return;
        }

        balance -= amount;
        System.out.println("Withdrawal of " + amount);
    }

    // Getter methods
    public String getAccountHolder() {
        return accountHolder;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Display account details
    public void displayDetails() {
        System.out.println("\nAccount Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount("Karthik", 12345, 1200);

        b1.displayDetails();

        b1.deposit(1200);
        b1.withdraw(600);
        b1.withdraw(10000);

        // Testing invalid transactions
        b1.deposit(-500);
        b1.withdraw(-200);
        b1.deposit(0);

        b1.displayDetails();
    }
}
