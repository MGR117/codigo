package Ej10while;

import java.util.Scanner;

public class Ej10whilecopia {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int acumulador = 0;
        int num = 0;
        boolean bandera = false;
        int contador = 0;

        while (num >= 0) {

            System.out.println("Introduce un número entero");
            num = teclado.nextInt();

            if (num >= 0) {
                contador = contador + 1;
                acumulador = acumulador + num;

                if (num % 2 == 0) {
                    bandera = true;
                }
            }
        }

        System.out.println("El acumulador es " + acumulador);
        System.out.println("Los números introducidos son " + contador);

        if (bandera == true) {
            System.out.println("Se ha introducido algún número par");
        } else {
            System.out.println("No se ha introducido ningún número par");
        }


    }
}
