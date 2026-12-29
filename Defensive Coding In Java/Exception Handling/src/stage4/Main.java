package stage4;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


public class Main {

    public static void main(String[] args) {



        try {
            BufferedReader reader = new BufferedReader(new FileReader("data.txt"));
            System.out.println("File Opened");
            System.out.println(reader.readLine());

        }catch (IOException f){
            System.out.println(f);

        }


    }
}
