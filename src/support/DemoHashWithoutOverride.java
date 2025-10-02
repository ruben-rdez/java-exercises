package support;

import java.util.HashSet;
import java.util.Set;

public class DemoHashWithoutOverride {

    public static void main(String[] args) {
        Object obj1 = new Object();
        Object obj2 = new Object();

        // Print the hash codes of the two objects
        System.out.println("Hash code of obj1: " + obj1.hashCode());
        System.out.println("Hash code of obj2: " + obj2.hashCode());

        // Check if the hash codes are equal
        System.out.println("Are the hash codes equal? " + (obj1.hashCode() == obj2.hashCode()));

        Set<Alien> aliens = new HashSet<>();
        aliens.add(new Alien("Suki"));
        aliens.add(new Alien("Suki"));

        System.out.println("Number of unique aliens: " + aliens.size());
    }
}
