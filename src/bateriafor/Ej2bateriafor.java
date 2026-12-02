package bateriafor;

import java.util.Scanner;

public class Ej2bateriafor {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el número de filas: ");
        int filas = teclado.nextInt();

        System.out.print("Introduce el número de columnas: ");
        int columnas = teclado.nextInt();

        int[][] matriz = new int[filas][columnas];
        int numero = 2;

        // Rellenar la matriz con números pares ordenados
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = numero;
                numero += 2;
            }
        }

        // Mostrar la matriz
        System.out.println("Matriz de números pares:");

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        teclado.close();
    }
}
