package bateriaejsmatriz;

import java.util.Scanner;

public class Ej2formatriz {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("introduce el número de filas");
        int x = teclado.nextInt();

        System.out.println("introduce el número de columnas");
        int y = teclado.nextInt();

        int [][]matriz = new int[x][y];

        int numero =2;
        for (int i=0; i< matriz.length;i++){
        for (int j=0; j< matriz.length;j++) {
            matriz[i][j] = numero;
            numero = +2;
        }

            for ( i = 0; i < x; i++) {
                for (int j = 0; j < y; j++) {
                    System.out.print(matriz[i][j] + "\t");
                }
                System.out.println();
            }

        }


    }
}
