// INHERITANCE:
// SavingsAccount parent BankAccount ki properties
// aur accessible methods inherit kar raha hai.
public class SavingsAccount extends BankAccount {

    private double interestRate;

    public SavingsAccount(String accountHolder,
                          double balance,
                          double interestRate) {

        // Parent constructor call
        super(accountHolder, balance);

        this.interestRate = interestRate;
    }

    public void calculateInterest() {

        double interest = getBalance() * interestRate / 100;

        System.out.println("Interest: " + interest);
    }

    // METHOD OVERRIDING:
    // Parent ke withdraw() method ko override kar rahe hain.
    // Savings Account mein overdraft allowed nahi hai.
    @Override
    public void withdraw(double amount) {

        if (amount > 0 && amount <= getBalance()) {

            System.out.println("Savings Account Withdrawal");

            super.withdraw(amount);

        } else {

            System.out.println("Insufficient balance in Savings Account!");
        }
    }
}