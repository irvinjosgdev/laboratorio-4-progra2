import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Ejercicio 06: Division segura.
 * Objetivo: Solicitar dos numeros enteros y calcular su division,
 * validando que el divisor no sea cero y mostrando un mensaje de error
 * claro en caso contrario.
 */
public class DivisionSegura {

    public static double dividir(int dividendo, int divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("No se puede dividir entre cero.");
        }
        return (double) dividendo / divisor;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        try {
            System.out.print("Ingrese el dividendo: ");
            int dividendo = teclado.nextInt();

            System.out.print("Ingrese el divisor: ");
            int divisor = teclado.nextInt();

            double resultado = dividir(dividendo, divisor);
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: debe ingresar valores numericos.");
        }

        teclado.close();
    }
}
