package bateriaejsrepetido;

import java.util.Scanner;

public class Ej52bateria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] array =  {11,9,7,5,3,1};
        int[] array2 = new int[6];

        for (int i = 0; i< array.length; i++){
            array2 [i]= array[array.length-1-i];
        }

        for (int i = 0; i< array.length; i++)
            System.out.println("el array invertido es "+array2 [i]);
    }
}