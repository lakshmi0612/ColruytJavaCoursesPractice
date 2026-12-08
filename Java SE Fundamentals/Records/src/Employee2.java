public record Employee2(int id, String name, double salary) {

    //Canonical salary
    public Employee2(int id, String name, double salary){
        this.id = id;
        this.name=name;
        this.salary = salary;

        name = name.trim();
    }
}
