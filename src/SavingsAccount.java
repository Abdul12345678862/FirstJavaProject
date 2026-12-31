public class SavingsAccount extends BankAccount {

    private double interestRate;

    public SavingsAccount(String accountHolder,
                          double balance,
                          double interestRate) {

        super(accountHolder, balance);
        this.interestRate = interestRate;
    }

    public void calculateInterest() {

        double interest = getBalance() * interestRate / 100;

        System.out.println("Interest: " + interest);
    }

    // METHOD OVERRIDING:
    // Child class parent ke withdraw() method ko
    // apne withdrawal rules ke mutabiq implement kar rahi hai.

    @Override
    public void withdraw(double amount) {

        if (amount > 0 && amount <= getBalance()) {

            System.out.println("Savings Account Withdrawal");
    //Haseeb
            // Parent ke protected method se balance update.
            updateBalance(-amount);

            System.out.println("Withdrawal successful: " + amount);

        } else {
            System.out.println("Insufficient balance in Savings Account!");
        }
    }
}