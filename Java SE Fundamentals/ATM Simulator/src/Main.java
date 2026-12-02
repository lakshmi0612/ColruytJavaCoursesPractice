import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        while (true) { //continueeeeeeeeee hereeeeeeeeeeeeeeee

            System.out.println("Enter your account number : ");
            long accountnumber = sc.nextLong();

            if (accountnumber == 0) {
                System.out.println("Thank you for using Java ATM. Goodbye!");
                break;
            }


            if (Customer.customerExistsOrNot(accountnumber)) {
                System.out.println("Welcome " + Customer.getNameWithAccount(accountnumber));
            } else {
                Customer customer = new Customer();
            }
        }
    }
}