package todocode;

import java.text.MessageFormat;

public class Interpolation {
    public static void main(String[] args){

        String nome = "Ruben";
        String saluto = "Ciao, " + nome + "!";
        System.out.println(saluto);  // Hola, Ruben!

        String nombre = "Ruben";
        String saludo = String.format("Hola, %s!", nombre);
        System.out.println(saludo);  // Hola, Ruben!

        String name = "Ruben";
        System.out.printf("Hola, %s!\n", name);  // Hola, Ruben!

        String plantilla = "Hola, {0}. Tienes {1} mensajes.";
        String resultado = MessageFormat.format(plantilla, "Suki", 4);
        System.out.println(resultado);

        String firstName = "Ruben";
        String greeting = String.format("""
            Hola, %s:
            Bienvenido al sistema.
            """, firstName);
        System.out.println(greeting);

    }
}
