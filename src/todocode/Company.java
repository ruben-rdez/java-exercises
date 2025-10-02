package todocode;

public class Company {
    public static void main(String[] args) {
        Person p1 = new Person("Ana");
        Employee e1 = new Employee("Ben");
        Manager m1 = new Manager("Carla");
        Manager m2 = new Manager("David");

        System.out.println("Total Persons: " + Person.personCount);
        System.out.println("Total Employees: " + Employee.employeeCount);
        System.out.println("Total Managers: " + Manager.managerCount);
    }
}
