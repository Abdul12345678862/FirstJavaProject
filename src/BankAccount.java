// PARENT CLASS
public class BankAccount {

    // ENCAPSULATION:
    // Variables private hain, isliye doosri classes
    // inko directly access ya modify nahi kar sakti.
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {

        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Parent class ka withdrawal method
    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // ENCAPSULATION:
    // Getter provides controlled access to private balance.
    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    // ENCAPSULATION:
    // Child classes balance ko controlled way mein update kar sakti hain.
    protected void updateBalance(double amount) {
        balance += amount;
    }

    public void checkBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: " + balance);
    }
}