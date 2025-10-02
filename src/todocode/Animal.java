package todocode;

class Animal {
    String name = "Generic Animal";

    Animal() {
        speak(); // <-- Polimorfismo en el constructor
    }

    void speak() {
        System.out.println("Animal speaks");
    }
}

class Dog extends Animal {
    String name = "Dog";

    Dog() {
        super();
    }

    @Override
    void speak() {
        System.out.println("Dog says: Woof! Name is: " + name);
    }

    public static void main(String[] args) {
        Animal a = new Dog();
    }
}
