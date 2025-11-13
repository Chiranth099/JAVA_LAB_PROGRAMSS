import java.util.Scanner;

// Base class: Account
class Account {
    protected String customerName;
    protected String accountNumber;
    protected String accountType;
    protected double balance;

    // Constructor
    Account(String name, String accNo, String type, double bal) {
        this.customerName = name;
        this.accountNumber = accNo;
        this.accountType = type;
        this.balance = bal;
    }

    // Deposit money
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Display balance
    void displayBalance() {
        System.out.println("Account Holder: " + customerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Current Balance: ₹" + balance);
    }

    // Abstract operations to be overridden
    void withdraw(double amount) {}
    void computeInterest() {}
}

// Derived class: Savings Account
class SavAcct extends Account {
    private double interestRate = 5.0; // annual interest rate (in %)

    SavAcct(String name, String accNo, double bal) {
        super(name, accNo, "Savings", bal);
    }

    // Compute compound interest for 1 year
    void computeInterest() {
        double interest = balance * Math.pow((1 + interestRate / 100), 1) - balance;
        balance += interest;
        System.out.println("Interest of ₹" + String.format("%.2f", interest) + " added.");
    }

    // Withdraw money
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }
}

// Derived class: Current Account
class CurAcct extends Account {
    private double minBalance = 1000.0;
    private double serviceCharge = 50.0;

    CurAcct(String name, String accNo, double bal) {
        super(name, accNo, "Current", bal);
    }

    // No interest for current account
    void computeInterest() {
        System.out.println("No interest applicable for current account.");
    }

    // Withdraw money with minimum balance check
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds!");
            return;
        }

        balance -= amount;
        System.out.println("Withdrawal successful.");

        if (balance < minBalance) {
            balance -= serviceCharge;
            System.out.println("Balance fell below minimum. Service charge of ₹" + serviceCharge + " imposed.");
        }
    }
}

// Main class: Bank
public class bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account account = null;

        System.out.println("=== Welcome to the Bank System ===");
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter account type (savings/current): ");
        String type = sc.nextLine().toLowerCase();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        // Create account object based on type
        if (type.equals("savings")) {
            account = new SavAcct(name, accNo, balance);
        } else if (type.equals("current")) {
            account = new CurAcct(name, accNo, balance);
        } else {
            System.out.println("Invalid account type!");
            System.exit(0);
        }

        int choice;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
            System.out.println("4. Compute Interest");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wd = sc.nextDouble();
                    account.withdraw(wd);
                    break;
                case 3:
                    account.displayBalance();
                    break;
                case 4:
                    account.computeInterest();
                    break;
                case 5:
                    System.out.println("Thank you for banking with us!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}