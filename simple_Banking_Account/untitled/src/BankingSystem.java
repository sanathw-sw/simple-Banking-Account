import java.util.Scanner;
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create account with username and password
        BankAccount account = new BankAccount("user1", "123");

        // Ask for login
        System.out.print("Enter username: ");
        String uName = sc.nextLine();

        System.out.print("Enter password: ");
        String uPass = sc.nextLine();

        if (account.login(uName, uPass)) {
            System.out.println("Login successful!");
            int choice;
            do {
                System.out.println("\n--- Banking Menu ---");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        double dep = sc.nextDouble();
                        account.deposit(dep);
                        break;
                    case 2:
                        System.out.print("Enter withdraw amount: ");
                        double wit = sc.nextDouble();
                        account.withdraw(wit);
                        break;
                    case 3:
                        System.out.println("Current Balance: " + account.getBalance());
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 4);
        } else {
            System.out.println("Login failed! Wrong username or password.");
        }

        sc.close();
    }
}