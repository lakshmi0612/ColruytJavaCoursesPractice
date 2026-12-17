
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       WELCOME TO JAVA ATM      ");
        System.out.println("================================");

        while (true) {

            System.out.print("\nEnter your 5-digit account number (or EXIT to quit): ");
            String accountNumber = sc.nextLine().trim();

            if (accountNumber.equalsIgnoreCase("EXIT")) {
                System.out.println("Thank you for using Java ATM. Goodbye!");
                break;
            }

            if (!accountNumber.matches("[0-9]{5}")) {
                System.out.println("Invalid account number. It must contain 5 digits.");
                continue;
            }

            // Check whether the account exists
            if (!Customer.customerExists(accountNumber)) {

                System.out.println("Account does not exist.");

                System.out.print("Would you like to create an account? (YES/NO): ");
                String choice = sc.nextLine().trim();

                if (choice.equalsIgnoreCase("YES")) {
                    Customer.createAccount(accountNumber, sc);
                } else {
                    System.out.println("Returning to the main screen...");
                }

                continue;
            }

            // Retrieve the existing customer
            Customer customer = Customer.getCustomer(accountNumber);

            // Authenticate customer
            if (!login(customer, sc)) {
                continue;
            }

            System.out.println("\nWelcome, " + customer.getName() + "!");

            // Display ATM menu
            while (true) {

                System.out.println("\n========== ATM MENU ==========");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Logout");
                System.out.println("==============================");

                System.out.print("Enter your choice: ");
                String choice = sc.nextLine().trim();

                switch (choice) {

                    case "1":
                        System.out.println("Available Balance: ₹" + customer.getBalance());
                        break;

                    case "2":
                        long depositAmount = readAmount(sc);

                        if (depositAmount > 0) {
                            customer.deposit(depositAmount);
                        } else {
                            System.out.println("Amount must be greater than zero.");
                        }
                        break;

                    case "3":
                        long withdrawAmount = readAmount(sc);

                        if (withdrawAmount > 0) {
                            customer.withdraw(withdrawAmount);
                        } else {
                            System.out.println("Amount must be greater than zero.");
                        }
                        break;

                    case "4":
                        System.out.println("Logged out successfully.");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

                if (choice.equals("4")) {
                    break;
                }
            }
        }

        sc.close();
    }

    // Login with a maximum of 3 attempts
    private static boolean login(Customer customer, Scanner sc) {

        int attempts = 0;

        while (attempts < 3) {

            System.out.print("Enter your 4-digit PIN: ");
            String enteredPin = sc.nextLine();

            if (customer.authenticate(enteredPin)) {
                return true;
            }

            attempts++;

            System.out.println("Incorrect PIN! Attempts remaining: " + (3 - attempts));
        }

        System.out.println("Maximum attempts exceeded. Returning to main screen.");
        return false;
    }

    // Read and validate a monetary amount
    private static long readAmount(Scanner sc) {

        System.out.print("Enter amount: ");
        String input = sc.nextLine().trim();

        try {
            return Long.parseLong(input);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid whole-number amount.");
            return 0;
        }
    }
}
