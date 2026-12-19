package builderPattern;

public class Main {

    public static void main(String[] args) {
        Employee employee = new Employee.Builder()
                .name("lux")
                .id(23)
                .department("aie")
                .email("lux@gmail.com")
                .salary(1000000)
                .employeeMaker();

        System.out.println(employee.getSalary());
    }
}
