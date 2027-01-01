// INTERFACE:
// Transaction ek contract define karta hai.
// Jo class isay implement karegi usay ye methods provide karne honge.

public interface Transaction {

    // Deposit operation ka contract
    void deposit(double amount);

    // Withdrawal operation ka contract
    void withdraw(double amount);
}