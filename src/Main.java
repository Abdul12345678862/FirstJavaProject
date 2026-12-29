public class Main {

    public static void main(String[] args) {

        BankAccount account1 =
                new BankAccount("Haseeb", 5000);
        BankAccount account2 =
                new BankAccount("Ali", 6000);

        account1.deposit(2000);
        account1.checkBalance();

        account2.deposit(3000);
        account2.checkBalance();

    }
}