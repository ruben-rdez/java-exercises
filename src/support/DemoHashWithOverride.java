package support;

import java.util.HashSet;
import java.util.Set;

public class DemoHashWithOverride {

    public static void main(String[] args) {
        Set<Alien> aliens = new HashSet<>();
        aliens.add(new Alien("Suki"));
        aliens.add(new Alien("Suki"));

        Alien alien = new Alien("Tutsis");

        System.out.println("Number of unique aliens: " + aliens.size());
        System.out.println(alien.getName());
    }
}
