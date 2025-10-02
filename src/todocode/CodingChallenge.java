package todocode;

public class CodingChallenge {

    public static int counter = 0;

    public CodingChallenge() {
        counter++;
        System.out.println("New object created. Counter: " + counter);
    }

    public static void main(String[] args) {
        CodingChallenge obj1 = new CodingChallenge();
        CodingChallenge obj2 = new CodingChallenge();
        CodingChallenge obj3 = new CodingChallenge();

        System.out.println("Final counter value: " + CodingChallenge.counter);

    }
}
