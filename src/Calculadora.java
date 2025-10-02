import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Calculadora {

    static int contadorGlobal = 0;

    int contadorInstancia = 0;

    public static int sumar(int a, int b) {
        contadorGlobal++;
        return a + b;
    }

    public int multiplicar(int a, int b) {
        contadorGlobal++;     // Podemos acceder a variables estáticas
        contadorInstancia++;  // Podemos acceder a variables de instancia
        this.contadorInstancia++;  // Podemos usar this
        return a * b;
    }
    public static void main(String[] args) {
        System.out.println("Suma: " + sumar(5, 3));
        Calculadora calc = new Calculadora();
        System.out.println("Multiplicación: " + calc.multiplicar(5, 3));
        System.out.println("Contador Global: " + contadorGlobal);
        System.out.println("Contador Instancia: " + calc.contadorInstancia);

        List<String> arrayList = new ArrayList<>();
        List<String> linkedList = new LinkedList<>();
    }
}
