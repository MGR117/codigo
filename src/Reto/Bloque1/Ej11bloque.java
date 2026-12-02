package Reto.Bloque1;

import java.util.Scanner;

public class Ej11bloque {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("introduce el número");
        int n= teclado.nextInt();

        int paso=0;

         int i=0;
       while(n!=1) {
           paso=paso+1;
            if (n % 2 == 0) {
                n = n / 2;
                System.out.println("es par /2 da"+n);


            } else {
                n = n * 3;
                n  = n + 1;
                System.out.println("es impar *3+1 da"+n);

            }
        }

    }
}
