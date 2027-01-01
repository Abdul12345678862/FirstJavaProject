
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Multiple accounts store karne ke liye ArrayList.
    // POLYMORPHISM:
    // BankAccount reference mein SavingsAccount
    // aur CurrentAccount dono objects store ho sakte hain.
    static ArrayList<BankAccount> accounts = new ArrayList<>();

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== BANKING APPLICATION =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Display All Accounts");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    createSavingsAccount();
                    break;

                case 2:
                    createCurrentAccount();
                    break;

                case 3:
                    depositMoney();
                    break;

                case 4:
                    withdrawMoney();
                    break;

                case 5:
                    checkBalance();
                    break;

                case 6:
                    displayAllAccounts();
                    break;

                case 0:
                    System.out.println("Thank you for using Banking Application!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }

    // CREATE SAVINGS ACCOUNT
    public static void createSavingsAccount() {

        System.out.print("Enter account holder name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter initial balance: ");
        double balance = readNonNegativeDouble();

        System.out.print("Enter interest rate (%): ");
        double interestRate = readNonNegativeDouble();

        // INHERITANCE:
        // SavingsAccount is a child class of BankAccount.
        BankAccount account =
                new SavingsAccount(name, balance, interestRate);

        // Multiple objects store kar rahe hain.
        accounts.add(account);

        System.out.println("Savings Account created successfully!");
        System.out.println("Account Number: " + accounts.size());
    }

    // CREATE CURRENT ACCOUNT
    public static void createCurrentAccount() {

        System.out.print("Enter account holder name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter initial balance: ");
        double balance = readNonNegativeDouble();

        System.out.print("Enter overdraft limit: ");
        double overdraftLimit = readNonNegativeDouble();

        // INHERITANCE:
        // CurrentAccount is a child class of BankAccount.
        BankAccount account =
                new CurrentAccount(name, balance, overdraftLimit);

        accounts.add(account);

        System.out.println("Current Account created successfully!");
        System.out.println("Account Number: " + accounts.size());
    }

    // DEPOSIT MONEY
    public static void depositMoney() {

        BankAccount account = selectAccount();

        if (account == null) {
            return;
        }

        System.out.print("Enter deposit amount: ");
        double amount = readDouble();

        // INTERFACE:
        // deposit() method Transaction interface mein declared hai.
        // BankAccount ne iski implementation provide ki hai.
        account.deposit(amount);
    }

    // WITHDRAW MONEY
    public static void withdrawMoney() {

        BankAccount account = selectAccount();

        if (account == null) {
            return;
        }

        System.out.print("Enter withdrawal amount: ");
        double amount = readDouble();

        // RUNTIME POLYMORPHISM:
        // Actual object ke according withdraw() execute hoga.
        // SavingsAccount ya CurrentAccount ka method.
        account.withdraw(amount);
    }

    // CHECK BALANCE
    public static void checkBalance() {

        BankAccount account = selectAccount();

        if (account == null) {
            return;
        }

        account.checkBalance();
    }

    // SELECT ACCOUNT
    public static BankAccount selectAccount() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available!");
            return null;
        }

        displayAllAccounts();

        System.out.print("Enter account number: ");
        int accountNumber = readInt();

        if (accountNumber < 1 || accountNumber > accounts.size()) {
            System.out.println("Invalid account number!");
            return null;
        }

        return accounts.get(accountNumber - 1);
    }

    // DISPLAY ALL ACCOUNTS
    public static void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available!");
            return;
        }

        System.out.println("\n===== ALL ACCOUNTS =====");

        for (int i = 0; i < accounts.size(); i++) {

            BankAccount account = accounts.get(i);

            System.out.println("\nAccount Number: " + (i + 1));
            System.out.println("Account Holder: "
                    + account.getAccountHolder());

            System.out.println("Balance: "
                    + account.getBalance());

            System.out.println("Account Type: "
                    + account.getClass().getSimpleName());
        }
    }

    // INTEGER INPUT VALIDATION
    public static int readInt() {

        while (true) {

            try {
                return Integer.parseInt(input.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    // DOUBLE INPUT VALIDATION
    public static double readDouble() {

        while (true) {

            try {
                return Double.parseDouble(input.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid amount: ");
            }
        }
    }

    // NON-NEGATIVE INPUT VALIDATION
    public static double readNonNegativeDouble() {

        while (true) {

            double amount = readDouble();

            if (Double.isFinite(amount) && amount >= 0) {
                return amount;
            }

            System.out.print("Enter a valid non-negative amount: ");
        }
    }
}
