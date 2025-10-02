package todocode;

public class Parent {
    int x = 10;

    Parent() {
        System.out.println("Parent Constructor: x = " + x);
        display();
    }

    void display() {
        System.out.println("Parent display: x = " + x);
    }
}

class Child extends Parent {
    int x = 20;

    Child() {
        System.out.println("Child constructor: x = " + x);
    }

    @Override
    void display() {
        System.out.println("Child display: x = " + x);
    }

    public static void main(String[] args) {
        Child c = new Child();
    }
}