package todocode;

import java.util.HashMap;
import java.util.Map;

public class PruebaHashMap {
    public static void main(String[] args) {
        Map<Integer, String> mapEmpleados = new HashMap<>();

        mapEmpleados.put(1, "Suki");
        mapEmpleados.put(2, "Tutsi");
        mapEmpleados.put(3, "Lokis");

        boolean narita = mapEmpleados.containsValue("Narita");
        if(narita){
            System.out.println("El valor Narita está en el mapa.");
        } else {
            System.out.println("El valor Narita no está en el mapa.");
        }

        boolean bKey = mapEmpleados.containsKey(3);
        if(bKey){
            System.out.println("La clave 3 está en el mapa.");
        } else {
            System.out.println("La clave 3 no está en el mapa.");
        }

        String checkValue = mapEmpleados.get(2);
        if(checkValue != null) {
            System.out.println("El valor asociado a la clave 2 es: " + checkValue);
        } else {
            System.out.println("No hay valor asociado a la clave 2.");
        }

        mapEmpleados.put(4, "Narita");
        mapEmpleados.put(5, "Suncho");

        mapEmpleados.remove(5);
        System.out.println("Valores en el mapa:" + mapEmpleados.values());

    }
}
