package todocode;

class Person {
    static int personCount = 0;
    String name;

    Person(String name) {
        this.name = name;
        personCount++;
        System.out.println("Person constructor: " + name);
    }
}

class Employee extends Person {
    static int employeeCount = 0;

    Employee(String name) {
        super(name);
        employeeCount++;
        System.out.println("Employee constructor: " + name);
    }
}

class Manager extends Employee {
    static int managerCount = 0;

    Manager(String name) {
        super(name);
        managerCount++;
        System.out.println("Manager constructor: " + name);
    }
}

