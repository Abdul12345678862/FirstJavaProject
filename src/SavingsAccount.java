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
}