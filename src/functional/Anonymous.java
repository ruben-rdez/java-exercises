package functional;

public class Anonymous {
    public static void main(String[] args){
        // Anonymous class
        Animal a = new Animal() {
            @Override
            public void makeSound() {
                System.out.println("Bark");
            }
        };
        a.makeSound();

        new Vehicle() {
            private int passengers;
            public void drive() {
                System.out.println("Driving");
            }
        }.drive();
    }
}
