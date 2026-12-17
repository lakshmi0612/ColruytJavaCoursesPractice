package SealedClassesPractice;

public sealed class Vehicle permits Car, Bike, Truck{

    public void start(){
        System.out.println("Vehicle started!!");
    }
}
