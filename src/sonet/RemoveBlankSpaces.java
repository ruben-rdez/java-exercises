package sonet;

import java.util.Scanner;

public class RemoveBlankSpaces {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        scanner.close();

        String result = input.replaceAll("\\s+", "");
        System.out.println("String without blank spaces: " + result);

    }
}
