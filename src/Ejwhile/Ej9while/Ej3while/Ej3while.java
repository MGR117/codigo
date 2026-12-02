package Ejwhile.Ej9while.Ej3while;

import java.util.Scanner;

public class Ej3while {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int num = 1;
        int contador = 0;

        while (num<=50) {


            if (num%7==0){
                contador = contador +1;
            }
            num = num +1;

            }
        System.out.println("el número de múltiplos de 7 que hay es "+contador);
    }

}