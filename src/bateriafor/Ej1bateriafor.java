package bateriafor;

import java.util.Random;
import java.util.Scanner;

public class Ej1bateriafor {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random random = new Random();

        int[][] matriz = new int[4][4];
        int contador = 0;

        // Rellenar la matriz con números aleatorios del 1 al 10
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = random.nextInt(10) + 1;
            }
        }

        // Mostrar la matriz
        System.out.println("Matriz generada:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        // Pedir un número entre 1 y 10
        int numero;
        do {
            System.out.print("Introduce un número entre 1 y 10: ");
            numero = teclado.nextInt();
        } while (numero < 1 || numero > 10);

        // Contar cuántas veces aparece
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == numero) {
                    contador++;
                }
            }
        }

        System.out.println("El número " + numero + " aparece "
                + contador + " veces en la matriz.");

        teclado.close();
    }
}

