public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amt) {
        if (amt < 0) {
            System.out.println("Negative value is not allowed. Please enter positive value");
        } else {
            balance += amt;
        }
    }

    // Withdraw method
    public void withdraw(double amt) {
        if (amt < 0) {
            System.out.println("Negative value is not allowed. Please enter positive value");
        } else if (amt > balance) {
            System.out.println("You don't have sufficient balance");
        } else {
            balance -= amt;
        }
    }

    // Setter for account holder name
    public void setAccountHolderName(String name) {
        this.accountHolderName = name;
    }

    // Getter to display account info
    public String getAccountInfo() {
        return "Account Number: " + accountNumber + "\n" +
               "Account Holder: " + accountHolderName + "\n" +
               "Balance: $" + String.format("%.2f", balance);
    }
}
