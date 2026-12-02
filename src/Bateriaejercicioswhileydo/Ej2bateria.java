package Bateriaejercicioswhileydo;

import java.util.Scanner;

public class Ej2bateria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int num = 0;


            System.out.println("introduce números por teclado");
            num = teclado.nextInt();

            while (num > 0) {
                System.out.println("introduce número por teclado");
                num = teclado.nextInt();
            }
        if(num==0){
            System.out.println("fin del programa" );
        }







    }
}

