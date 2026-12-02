package Ej1for;

import java.util.Scanner;

public class Ej1for {
    public static void main(String[] args) {


        Scanner teclado = new Scanner(System.in);
        int[] numeros = {1, 2, 3};
        int[] numeros2 = {4, 5, 6};
        int[] numeros3 = {7, 8, 9};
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



