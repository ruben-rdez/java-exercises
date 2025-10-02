import java.io.FileReader;
import java.io.IOException;

public class ExceptionsTest {

    static class CustomException extends Exception {
        public CustomException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) throws IOException{
        try{
            int result = 10/20;
        } catch (ArithmeticException e){
            System.out.println("Cannot divide by zero: " + e.getMessage());
        }

        try {
            String str = "";
            System.out.println(str.length()); // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("NullPointerException occurred");
        } catch (Exception e) {
            System.out.println("General exception occurred");
        }

        try{
            int[] arr = {1,2,3};
            System.out.println(arr[5]);
        }catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index out of bounds");
        } finally {
            System.out.println("This will always execute");
        }

        checkAge(26);

        try {
            readFile();  // Caller must handle the exception
        } catch (IOException e) {
            System.out.println("File not found: " + e.getMessage());
        }

        try {
            throw new CustomException("This is a custom exception");
        } catch (CustomException e) {
            System.out.println(e.getMessage());
        }
    }

    static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above");
        }
        System.out.println("Valid age");
    }

    static void readFile() throws IOException {
        FileReader file = new FileReader("test.txt");
        file.read();
        file.close();
    }
}
