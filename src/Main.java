public class Main {

    public static void main(String[] args) {

        // RUNTIME POLYMORPHISM:
        // Reference type = BankAccount
        // Actual object = SavingsAccount
        //
        // Java runtime par actual object check karega.
        // Isliye SavingsAccount ka overridden withdraw()
        // method execute hoga.

        BankAccount account1 =
                new SavingsAccount("Haseeb", 5000, 5);


        // RUNTIME POLYMORPHISM:
        // Reference type = BankAccount
        // Actual object = CurrentAccount
        //
        // Java runtime par CurrentAccount identify karega.
        // Isliye CurrentAccount ka overridden withdraw()
        // method execute hoga.

        BankAccount account2 =
                new CurrentAccount("Ali", 10000, 2000);


        System.out.println("Savings Account:");

        account1.withdraw(2000);
        account1.checkBalance();


        System.out.println("\nCurrent Account:");

        account2.withdraw(11000);
        account2.checkBalance();
    }
}