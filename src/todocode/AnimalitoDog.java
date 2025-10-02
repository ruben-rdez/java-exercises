package todocode;

class AnimalitoDog extends Animalito {
    AnimalitoDog() {
        this("Doggy");
        System.out.println("Dog default constructor");
    }

    AnimalitoDog(String name) {
        super(name);
        System.out.println("Dog created with name: " + name);
    }
}
