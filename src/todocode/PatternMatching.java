package todocode;

public class PatternMatching {
    public static void main(String[] args) {
        Pet pet = new Pet();
        checkPet(pet);
    }

    public static void checkPet(Object object){
        if(object instanceof Pet pet){
            System.out.println("It's a Pet");
        }
    }
}
