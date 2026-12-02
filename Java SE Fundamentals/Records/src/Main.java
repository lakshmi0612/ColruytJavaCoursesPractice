import java.util.ArrayList;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

        Student student1 = new Student(1,"Ram",10);
        Student student2 = new Student(2, "Sita", 10);

        System.out.println("Name of student with id "+student1.id()+" is "+student1.name()+". His cgpa is "+student1.cgpa());
        System.out.println("Name of student with id "+student2.id()+" is "+student2.name()+". Her cgpa is "+student2.cgpa());

        Student student3 = new Student(3,"Lakshman",10);
        Student student4 = new Student(3, "Lakshman", 10);

        System.out.println(student3==student4);
        System.out.println(student3.equals(student4));

        HashSet<Student> s = new HashSet<>();
        s.add(student3);
        s.add(student4);
        System.out.println(s.size());

        System.out.println("<----------EMPLOYEE PRACTICE---------->");
        Employee.Employeee employee1 = new Employee.Employeee(1,"Ram", "Java");
        Employee.Employeee employee2 = new Employee.Employeee(2,"Sita", "Java");
        Employee.Employeee employee3 = new Employee.Employeee(3,"Ravana", "Customer Support");

        System.out.println(employee1.id()+" " + employee1.name() + " "+employee1.department());
        System.out.println(employee1);
        System.out.println(employee1.hashCode());


        System.out.println("<----------PRODUCT PRACTICE---------->");

        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product(1, "Pencil", true));
        products.add(new Product(2, "Book", true));
        products.add(new Product(3, "Pen", true));

        for(Product p : products){
            System.out.println(p);
        }

    }
}