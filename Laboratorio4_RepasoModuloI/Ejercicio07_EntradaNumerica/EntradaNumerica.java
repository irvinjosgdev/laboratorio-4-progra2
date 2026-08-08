import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Ejercicio 07: Entrada numerica.
 * Objetivo: Solicitar un numero al usuario y manejar el error si se
 * ingresa un valor que no puede interpretarse como numero.
 */
public class EntradaNumerica {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        try {
            System.out.print("Ingrese un numero: ");
            int numero = teclado.nextInt();
            System.out.println("Numero ingresado correctamente: " + numero);
        } catch (InputMismatchException e) {
            System.out.println("Error: el valor ingresado no es un numero valido.");
        }

        teclado.close();
    }
}
