package todocode;

public class MyClass {
    // Declare a static int variable
    public static int counter = 0;

    // Constructor of the class
    public MyClass() {
        // Increment the static counter every time a new object is created
        counter++;
        System.out.println("New object created. Counter: " + counter);
    }

    public static void main(String[] args) {
        MyClass obj1 = new MyClass();
        MyClass obj2 = new MyClass();
        MyClass obj3 = new MyClass();

        // Access the static variable directly using the class name
        System.out.println("Final counter value: " + MyClass.counter);
    }

}
