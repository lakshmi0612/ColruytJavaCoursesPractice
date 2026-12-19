package builderPattern;

public class Employee {

    private int id;
    private String name;
    private String department;
    private double salary;
    private String email;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    private Employee(Builder builder){
        this.name = builder.name;
        this.id = builder.id;
        this.department = builder.department;
        this.salary = builder.salary;
        this.email = builder.email;

    }



    public static class Builder{
        private int id;
        private String name;
        private String department;
        private double salary;
        private String email;

        public Employee employeeMaker(){
            return new Employee(this);
        }

        public Builder id(int id){
            this.id = id;
            return this;
        }

        public Builder name(String name){
            this.name = name;
            return this;
        }

        public Builder department(String department){
            this.department=department;
            return this;
        }

        public Builder salary(double salary){
            this.salary = salary;
            return this;
        }

        public Builder email(String email){
            this.email = email;
            return this;
        }


    }
}
