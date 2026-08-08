import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Ejercicio 12: Menu basico.
 * Objetivo: Mostrar un menu con las opciones sumar y restar, leer dos
 * numeros y ejecutar la operacion segun la opcion elegida por el
 * usuario.
 */
public class MenuBasico {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        try {
            System.out.println("=== Menu ===");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.print("Seleccione una opcion: ");
            int opcion = teclado.nextInt();

            System.out.print("Ingrese el primer numero: ");
            int primero = teclado.nextInt();

            System.out.print("Ingrese el segundo numero: ");
            int segundo = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Resultado: " + (primero + segundo));
                    break;
                case 2:
                    System.out.println("Resultado: " + (primero - segundo));
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: debe ingresar valores numericos.");
        }

        teclado.close();
    }
}
