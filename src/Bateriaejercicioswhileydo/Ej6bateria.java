package Bateriaejercicioswhileydo;

import java.util.Random;
import java.util.Scanner;

public class Ej6bateria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Introduce el tamaño del array: ");
        int tamano = teclado.nextInt();

        int[] numeros = new int[tamano];

        // Rellenar el array con números aleatorios
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(31);
        }

        // Buscar el número mayor
        int mayor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        // Mostrar el array
        System.out.println("Números del array:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.println("\nEl número mayor es: " + mayor);

        teclado.close();
    }
}
