package Bateriaejercicioswhileydo;

import java.util.Scanner;

public class Ej12bateria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numero;
        int contador5a10 = 0;
        int contador11a15 = 0;
        int contadorFuera = 0;

        do {
            System.out.print("Introduce un número: ");
            numero = teclado.nextInt();

            if (numero >= 0) {
                if (numero >= 5 && numero <= 10) {
                    contador5a10++;
                } else if (numero >= 11 && numero <= 15) {
                    contador11a15++;
                } else {
                    contadorFuera++;
                }
            }

        } while (numero >= 0);

        System.out.println("Números entre 5 y 10: " + contador5a10);
        System.out.println("Números entre 11 y 15: " + contador11a15);
        System.out.println("Números fuera de los intervalos: " + contadorFuera);

        teclado.close();
    }
}
