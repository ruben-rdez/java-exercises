package functional;

public class Person {

    String name;
    double age;

    public Person(){
    }

    public Person(String name, double age){
        this.name = name;
        this.age = age;
    }

    public void salutation() {
        System.out.println("Hello from Person " + name);
    }
}
