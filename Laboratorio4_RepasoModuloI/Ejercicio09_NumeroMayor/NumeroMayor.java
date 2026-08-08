import java.util.Scanner;

/*
 * Ejercicio 09: Numero mayor.
 * Objetivo: Leer tres numeros ingresados por el usuario y mostrar cual
 * de ellos es el mayor.
 */
public class NumeroMayor {

    public static int obtenerMayor(int a, int b, int c) {
        int mayor = a;
        if (b > mayor) {
            mayor = b;
        }
        if (c > mayor) {
            mayor = c;
        }
        return mayor;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el primer numero: ");
        int primero = teclado.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        int segundo = teclado.nextInt();

        System.out.print("Ingrese el tercer numero: ");
        int tercero = teclado.nextInt();

        int mayor = obtenerMayor(primero, segundo, tercero);
        System.out.println("El numero mayor es: " + mayor);

        teclado.close();
    }
}
