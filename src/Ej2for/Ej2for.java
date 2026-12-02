package Ej2for;

import java.util.Scanner;

public class Ej2for {
    public static void main(String[] args) {


        Scanner teclado = new Scanner(System.in);
        int[] numeros = {1, 4, 7};
        int[] numeros2 = {2, 5, 8};
        int[] numeros3 = {3, 6, 9};
        int i = 0;
        for (i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i]);
        }
        System.out.println();
        for (i = 0; i < numeros2.length; i++) {

            System.out.print(numeros2[i]);
        }
        System.out.println();
        for (i = 0; i < numeros3.length; i++) {
            System.out.print(numeros3[i]);
        }
        System.out.println();
    }
}


