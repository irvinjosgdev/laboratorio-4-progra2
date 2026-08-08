import java.util.Scanner;

/*
 * Ejercicio 08: Promedio de notas.
 * Objetivo: Leer 5 notas ingresadas por el usuario, almacenarlas en un
 * arreglo y calcular el promedio.
 */
public class PromedioNotas {

    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double[] notas = new double[5];

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = teclado.nextDouble();
        }

        double promedio = calcularPromedio(notas);
        System.out.println("Promedio de las notas: " + promedio);

        teclado.close();
    }
}
