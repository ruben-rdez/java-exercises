public class PetAbstract {

    public static final String DEFAULT_NAME = "PET";
    private static final int DEFAULT_AGE = 1;

    private String name;

    public PetAbstract(String name){
        this.name = name;
    }

    void Ladrar() {
        System.out.println("Woof! Woof!");
    }

    void Comer() {
        System.out.println("Eating...");
    }

}
