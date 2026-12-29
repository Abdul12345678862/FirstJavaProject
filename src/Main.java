public class Main {

    public static void main(String[] args) {

        SavingsAccount savings =
                new SavingsAccount("Haseeb", 5000, 5);

        CurrentAccount current =
                new CurrentAccount("Ali", 10000, 2000);

        System.out.println("Savings Account:");

        savings.checkBalance();
        savings.calculateInterest();

        System.out.println("\nCurrent Account:");

        current.checkBalance();
        current.showOverdraftLimit();
    }
}