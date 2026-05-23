
class BankAccount {
    private String userName;
    private String password;
    private double balance;


    public BankAccount(String userName, String password) {
        this.userName = userName;
        this.password = password;
        this.balance = 0.0; // initial balance = 0
    }

    // Login check
    public boolean login(String enteredName, String enteredPassword) {
        return this.userName.equals(enteredName) && this.password.equals(enteredPassword);
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful! New balance: " + balance);
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdraw successful! New balance: " + balance);
        } else {
            System.out.println("Insufficient funds!");
        }
    }

    // Balance
    public double getBalance() {
        return balance;
    }
}