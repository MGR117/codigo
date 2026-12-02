package bateriaejsrepefor;

import bateriaejsrepetido.random;

import java.util.Random;
import java.util.Scanner;

public class Ej1forrepe {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random random = new Random();
        int x;
        int y;
        int num;
        int vez=0;

        System.out.println("introduce el número de filas (x)");
         x= teclado.nextInt();

        System.out.println("introduce el número de  columnas(y)");
         y = teclado.nextInt();

        int[][] matriz = new int[x][y];
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                matriz[i][j] = random.nextInt(10) + 1;
            }
        }

        // Mostrar la matriz
        System.out.println("Matriz generada:");

        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();

        }
            System.out.println("introduce el número que deseas encontrar(1,10)");
            num = teclado.nextInt();
            for (int i = 0; i < x; i++) {
                for (int j = 0; j < y; j++) {
                if (matriz[i][j]==num) {
                     vez = vez+1;

                }
                }




        }       System.out.println("el número de veces que aparece el número es "+vez);

    }
}
