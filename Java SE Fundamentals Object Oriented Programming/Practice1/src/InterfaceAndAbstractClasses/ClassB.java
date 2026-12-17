package InterfaceAndAbstractClasses;

public class ClassB implements ClassA,ClassD {

    @Override
    public void hii() {
        System.out.println("Hii");
    }

    @Override
    public void hello() {
        System.out.println("hello");
    }
}
