import java.util.Scanner;

/*
 * Ejercicio 10: Estadisticas basicas.
 * Objetivo: Leer 5 numeros ingresados por el usuario y mostrar la suma,
 * el promedio, el mayor y el menor de ellos.
 */
public class EstadisticasBasicas {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        int suma = 0;
        int mayor = numeros[0];
        int menor = numeros[0];

        for (int numero : numeros) {
            suma += numero;
            if (numero > mayor) {
                mayor = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
        }

        double promedio = (double) suma / numeros.length;

        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);

        teclado.close();
    }
}
