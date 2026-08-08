import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Ejercicio 05: Validacion de edad.
 * Objetivo: Solicitar la edad al usuario, validar que sea un valor
 * positivo y manejar los errores de entrada con try-catch.
 */
public class ValidacionEdad {

    public static void validarEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        try {
            System.out.print("Ingrese su edad: ");
            int edad = teclado.nextInt();

            validarEdad(edad);
            System.out.println("Edad valida: " + edad + " anios.");
        } catch (InputMismatchException e) {
            System.out.println("Error: debe ingresar un numero entero.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        teclado.close();
    }
}
