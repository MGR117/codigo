package Ejwhile.Ej9while.Ej2while;

import java.util.Scanner;

public class Ej2while {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);



       char opcion =' ';

         do {
             System.out.println("introduce la opción del usuario");
             opcion=teclado.next().charAt(0);

         } while (opcion !='s' && opcion !='n' );

        System.out.println("opción válida "+opcion);
                }


    }




