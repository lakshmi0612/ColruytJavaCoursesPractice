import java.util.Scanner;

public class Customer {
    private boolean initialized= false;
    private int pin;
    Scanner sc = new Scanner(System.in);

    public Customer(){
        System.out.println("Welcome to Java ATM!");
        if(!initialized){
            System.out.println("It looks like you haven't initialized your account yet. Please set a pin and deposit a total of ₹10,000 for starting your account !");
            setPinAndAddDeposit();
            initialized = true;
        }

    }
    private void setPinAndAddDeposit(){
        System.out.println("Enter a valid 4 digit pin <3");
        pin = sc.nextInt();
        boolean valid = validPin(pin);
        while(!valid){
            System.out.println("Please enter a 4-digit number!");
            pin = sc.nextInt();
            valid = validPin(pin);
        }
        System.out.println("You have succefully set your pin!!");
        System.out.println("Please add ₹10,000 for starting your account. If you don't want to credit the money now,please enter NO orelse please enter YES . Your account won't be iniialzed if you enter NO! Please choose : ");
        String choiceForDepositingMoney = sc.nextLine().toUpperCase();

        if(choiceForDepositingMoney == "NO"){
            pin = 0;
            initialized = false;
            System.out.println(" "); //continueeeeeeeeee hereeeeeeeeeeeeeeee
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
