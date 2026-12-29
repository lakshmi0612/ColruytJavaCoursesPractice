package Stage1;

import java.util.Scanner;

public class DivisonCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        sc.nextLine();
        int b = sc.nextInt();

        try {
            System.out.println(a/b);
        }catch(ArithmeticException e){

            System.out.println(e);
            System.out.println("Division by 0!!");
        }

        System.out.println("complted");

        int[] arr = {1,2,3,4,5};
        try{
        System.out.println(arr[4]);
        System.out.println(arr[10]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e);
            System.out.println("Illegal!!");
        }

        System.out.println();

        String s = null;

        try{
            s.length();
        } catch (Exception e) {

            System.out.println(e);

            System.out.println("NullPointerException!!");
        }

        System.out.println();

        String l = "ab";
        try{
            int t = Integer.parseInt(l);
        }catch (Exception e){
            System.out.println(e.getClass().getSimpleName());

        }
    }
}
