public class PetMain {
    public static void main(String[] args) {
        Pet pet1 = new Pet(1L, "Buddy", "Dog");
        Pet pet2 = new Pet(2L, "Mittens", "Cat");
        Pet pet3 = new Pet(1L, "Buddy", "Dog");

        boolean areEqual = pet1.equals(pet3);
        System.out.println("Are pets equal? " + areEqual);
    }
}
