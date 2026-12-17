package SealedClassesPractice;

public non-sealed class Car extends Vehicle{

    @Override
    public void start() {
        System.out.println("Car Started!!");
    }

    public void hii(){
        System.out.println("Hii");
    }
}
