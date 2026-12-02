import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Customer {
    private boolean initialized= false;
    private int pin;
    private long accountnumber;
    String name;

    private static HashMap<Long, String> customers = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    public static boolean customerExistsOrNot(Long accountnumber){
        return customers.containsKey(accountnumber);
    }

    public static String getNameWithAccount(Long accountnumber){
        return customers.get(accountnumber);
    }


    public Customer(){
        System.out.println("Welcome to Java ATM!");
        if(!initialized){
            System.out.println("It looks like you haven't initialized your account yet. Please create a account number, enter your name and set a pin and deposit a total of ₹10,000 for starting your account !");
            System.out.println("Please enter a 5 digit account number for creating your account");
            accountnumber = sc.nextLong();
            sc.nextLine();
            name = sc.nextLine();
            customers.put(accountnumber,name);
            setPinAndAddDeposit();

        }

    }
    private void setPinAndAddDeposit() {
        System.out.println("Enter a valid 4 digit pin <3");
        pin = sc.nextInt();
        sc.nextLine();
        boolean valid = validPin(pin);
        while (!valid) {
            System.out.println("Please enter a 4-digit number!");
            pin = sc.nextInt();
            sc.nextLine();
            valid = validPin(pin);
        }
        System.out.println("You have succefully set your pin!!");
        System.out.println("Please add ₹10,000 for starting your account. If you don't want to credit the money now,please enter NO orelse please enter YES . Your account won't be iniialzed if you enter NO! Please choose : ");
        String choiceForDepositingMoney = sc.nextLine().toUpperCase();

        while (!choiceForDepositingMoney.equals("YES") && !choiceForDepositingMoney.equals("NO")) {
            System.out.println("Please Enter YES or NO please;");
            choiceForDepositingMoney = sc.nextLine().toUpperCase();
        }
        if (choiceForDepositingMoney.equals("NO")) {
            pin = 0;
            initialized = false;
            customers.remove(accountnumber);
            System.out.println("See you soon!! Byee!!");
        } else {
            System.out.println("Successfully added ₹10,000!! Your account is activated");
            initialized = true;

        }
    }

    private boolean validPin(int pin){
        int length = 0;
        while(pin>0){
            pin /=10;
            length++;
        }

        return length == 4;
    }
}
