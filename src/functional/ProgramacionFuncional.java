package functional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

public class ProgramacionFuncional {
    public static void main(String[] args) {

        List<Persona> personas = new ArrayList<>();
        personas.add(new Persona("Juan", 25));
        personas.add(new Persona("Ana", 30));
        personas.add(new Persona("Pedro", 20));
        personas.add(new Persona("Maria", 35));
        personas.add(new Persona("Luis", 28));

        //Función Pura
        Predicate<Persona> esMayorDeEdad = persona -> persona.getEdad() >= 18;

        //Función de orden superior
        List<Persona> mayoresDeEdad = filtrarPersonas(personas, esMayorDeEdad);
        mayoresDeEdad.forEach(System.out::println);
        mayoresDeEdad.forEach(persona -> System.out.println(persona.getNombre()));

        List<Persona> personasInmutables = Collections.unmodifiableList(personas);
        try{
            personasInmutables.add(new Persona("Carlos", 40));
        }catch(Exception e){
            System.out.println("No se puede modificar la lista inmutable");
        }
    }

    private static List<Persona> filtrarPersonas(List<Persona> personas,
                                                 Predicate<Persona> esMayorDeEdad) {
        return personas.stream().filter(esMayorDeEdad).toList();
    }
}
