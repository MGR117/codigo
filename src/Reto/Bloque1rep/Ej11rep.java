package Reto.Bloque1rep;

import java.util.Scanner;

public class Ej11rep {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("introduce el número");
        int n = teclado.nextInt();

        int i=0;
        int mult=1;
        while (n!=0){
            if(n%2==0){
                int div= n/2;
                i=n+1;
                System.out.println(n);
                }

            else{
                i=n+1;
                mult= n*3+1;
                System.out.println(n);
            }

                    }
        System.out.println("los números introducidos son "+n);
    }
}
