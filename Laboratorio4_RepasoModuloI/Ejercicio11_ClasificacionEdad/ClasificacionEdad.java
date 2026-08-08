import java.util.Scanner;

/*
 * Ejercicio 11: Clasificacion de edad.
 * Objetivo: Leer la edad de una persona y clasificarla como nino,
 * adolescente o adulto segun el rango en que se encuentre.
 */
public class ClasificacionEdad {

    public static String clasificar(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        } else if (edad <= 12) {
            return "Nino";
        } else if (edad <= 17) {
            return "Adolescente";
        } else {
            return "Adulto";
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la edad: ");
        int edad = teclado.nextInt();

        try {
            String categoria = clasificar(edad);
            System.out.println("Categoria: " + categoria);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        teclado.close();
    }
}
