package Ejwhile.Ej9while.Ej6while;

import java.util.Scanner;
public class Ej6while {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int suma = 0;
        int num = 0;

 do {

     System.out.println("introduce números enteros por teclado");
     num = teclado.nextInt();
    suma = suma+num;
 }
 while (num !=0);

        System.out.println("la suma introducida es "+suma);

    }
}



