// INHERITANCE:
// CurrentAccount BankAccount ki child class hai.
public class CurrentAccount extends BankAccount {

    // ENCAPSULATION:
    // Overdraft limit private rakhi gayi hai.
    private double overdraftLimit;

    public CurrentAccount(String accountHolder,
                          double balance,
                          double overdraftLimit) {

        // Parent constructor initialize karega accountHolder aur balance.
        super(accountHolder, balance);

        this.overdraftLimit = overdraftLimit;
    }

    public void showOverdraftLimit() {
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }

    // METHOD OVERRIDING:
    // Parent class ke withdraw() method ko apne rules
    // ke mutabiq dobara implement kar rahe hain.
    @Override
    public void withdraw(double amount) {

        if (amount > 0 &&
                amount <= getBalance() + overdraftLimit) {

            System.out.println("Current Account Withdrawal");

            // ENCAPSULATION:
            // Private balance ko directly access nahi kar rahe.
            // Parent ka protected updateBalance() method use kar rahe hain.
            updateBalance(-amount);

            System.out.println("Withdrawal successful: " + amount);

            if (getBalance() < 0) {

                System.out.println(
                        "Overdraft used: " + Math.abs(getBalance())
                );
            }

        } else {

            System.out.println("Overdraft limit exceeded!");
        }
    }
}