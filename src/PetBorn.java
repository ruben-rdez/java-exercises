public class PetBorn extends PetAbstract implements PetInterface {
    private String name;
    private int age;

    public PetBorn(String name, int age) {
        super(name);
        this.name = name;
        this.age = age;
    }

    @Override
    public void Ladrar() {
        System.out.println("Woof! Woof!");
    }

    @Override
    public void Comer() {
        System.out.println("Eating...");
    }

    @Override
    public void Sleep() {
        System.out.println("Sleeping...");
    }

    public static void main(String[] args) {
        PetBorn pet = new PetBorn("Buddy", 3);
        pet.Ladrar();
        pet.Comer();
        pet.Sleep();
        getConstants();
    }

    public static void getConstants(){
        System.out.println("Default Name: " + DEFAULT_NAME_I);
        System.out.println("Default Age: " + DEFAULT_AGE_I);
        System.out.println("Default Name: " + DEFAULT_NAME);
    }
}
