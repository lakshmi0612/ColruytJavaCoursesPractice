package stage5;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Throww {

    public static void readFile() throws FileNotFoundException {

        FileReader reader = new FileReader("daata.txt");

        System.out.println("File opened");
    }


    public static void main(String[] args) throws FileNotFoundException {
        int age = 19;

        if (age < 18) {

            throw new ArithmeticException("Not eligible to vote");

        }

        System.out.println("Eligible to vote");
        readFile();
    }

}
