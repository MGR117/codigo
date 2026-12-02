package Ejwhile.Ej9while.Ej4while;

import java.util.Scanner;

public class Ej4while {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int clave = 1234;


        int contador = 0;
        int pin;
        do {
            System.out.println("introduce el pin para desbloquear la pantalla");
            pin = teclado.nextInt();
            contador = contador +1;
        }
        while (clave != pin);
               System.out.println("Acceso concedido en "+contador);

    }
}
