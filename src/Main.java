public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("12345", "Alice", 1000.0);

        account.deposit(500.0);
        account.withdraw(200.0);
        account.setAccountHolderName("Alice Johnson");

        System.out.println(account.getAccountInfo());
    }
}