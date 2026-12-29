package stage3;

public class Try {



        public static int calculate(int a, int b) {

            try {
                System.out.println(a/b);;
            }catch(Exception e){
                return 1;

            }finally{
                return 20;
            }
        }



    public static void main(String[] args) {
        int a=12;
        int b=0;
        try{


            try{
                System.out.println(a/b);
            }catch (Exception ex){
                System.out.println(ex);
            }
            System.out.println("Heyy");
            System.out.println(a/b);

        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
//            e.printStackTrace();
        }finally {
            System.out.println("Hii");
        }

        System.out.println(calculate(5,0));
    }
}
