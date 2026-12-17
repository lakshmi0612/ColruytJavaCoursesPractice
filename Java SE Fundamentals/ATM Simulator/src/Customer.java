
import java.util.HashMap;
import java.util.Scanner;

public class Customer {

    private static final HashMap<String, Customer> customers = new HashMap<>();

    private final String accountNumber;
    private final String name;
    private final String pin;
    private long balance;

    private Customer(String accountNumber, String name, String pin, long balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.pin = pin;
        this.balance = balance;
    }

    // Check whether an account already exists
    public static boolean customerExists(String accountNumber) {
        return customers.containsKey(accountNumber);
    }

    // Retrieve a customer using their account number
    public static Customer getCustomer(String accountNumber) {
        return customers.get(accountNumber);
    }

    // Register a new customer
    public static void createAccount(String accountNumber, Scanner sc) {

        System.out.println("\n--- Account Registration ---");

        System.out.print("Enter your name: ");
        String name = sc.nextLine().trim();

        while (name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter your name: ");
            name = sc.nextLine().trim();
        }

        System.out.print("Set a 4-digit PIN: ");
        String pin = sc.nextLine();

        while (!pin.matches("[0-9]{4}")) {
            System.out.print("Invalid PIN. Enter exactly 4 digits: ");
            pin = sc.nextLine();
        }

        System.out.println("\nTo activate your account, you must deposit ₹10,000.");

        String choice;

        while (true) {
            System.out.print("Would you like to deposit ₹10,000? (YES/NO): ");
            choice = sc.nextLine().trim();

            if (choice.equalsIgnoreCase("YES") ||
                    choice.equalsIgnoreCase("NO")) {
                break;
            }

            System.out.println("Please enter YES or NO.");
        }

        if (choice.equalsIgnoreCase("NO")) {
            System.out.println("Account registration cancelled.");
            return;
        }

        Customer customer = new Customer(accountNumber, name, pin, 10000);

        customers.put(accountNumber, customer);

        System.out.println("\nAccount successfully created!");
        System.out.println("Welcome, " + name + "!");
        System.out.println("Your initial balance is ₹10,000.");
    }

    // Verify the customer's PIN
    public boolean authenticate(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public String getName() {
        return name;
    }

    public long getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(long amount) {
        balance += amount;
        System.out.println("₹" + amount + " deposited successfully!");
    }

    // Withdraw money
    public boolean withdraw(long amount) {

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return false;
        }

        balance -= amount;
        System.out.println("₹" + amount + " withdrawn successfully!");
        return true;
    }
}
