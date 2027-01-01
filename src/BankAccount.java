// ABSTRACT CLASS + INTERFACE:
// BankAccount common account functionality provide karti hai
// aur Transaction interface ka contract implement karti hai.

public abstract class BankAccount implements Transaction {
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

    // ABSTRACT METHOD:
// Parent class withdrawal ka sirf rule define karti hai.
// Actual withdrawal implementation child classes provide karengi.
    public abstract void withdraw(double amount);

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