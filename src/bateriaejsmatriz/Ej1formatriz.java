package bateriaejsmatriz;

import java.util.Random;
import java.util.Scanner;

public class Ej1formatriz {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        Random random = new Random();

        boolean encontrado=false;

        System.out.println("introduce el número de filas");
        int x = teclado.nextInt();

        System.out.println("introduce el número de columnas");
        int y = teclado.nextInt();

        System.out.println("introduce un numero del 1-10");
        int num= teclado.nextInt();

        int[][] matriz = new int[x][y];

        //creamos la matriz
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
              /* matriz[i][j] = random.nextInt(10) + 1;*/
                matriz[i][j] = random.nextInt(0,11);
            }
        }
        //imprimimos la matriz
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
               /* matriz[i][j] = random.nextInt(10) + 1;*/
               /*matriz[i][j] = random.nextInt(0,11);*/
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }


        int contador = 0;

        // Buscar el número
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                if (matriz[i][j] == num) {
                    encontrado=true;
                    contador++;
                }
            }
        }
       System.out.println("El número aparece " + contador + " veces.");
    }
}








