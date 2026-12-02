package Bateriaejercicioswhileydo;

import java.util.Scanner;

public class Ej10bateria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numero;
        int contador = 0;

        do {
            System.out.print("Introduce un número: ");
            numero = teclado.nextInt();

            if (numero >= 0) {
                contador++;
            }

        } while (numero >= 0);

        System.out.println("Se han introducido " + contador + " números.");

        teclado.close();
    }
}

