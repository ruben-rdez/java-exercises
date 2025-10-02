public class User {
    String name;
    double salary;

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    User(String name, double salary){
        this.name = name;
        this.salary = salary;
    }
}
