package Bateriaejercicioswhileydo;

import java.util.Scanner;

public class Ej11bateria {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numero;
        int anterior = 0;
        int ultimo = 0;

        do {
            System.out.print("Introduce un número: ");
            numero = teclado.nextInt();

            anterior = ultimo;
            ultimo = numero;

        } while (numero != 0);

        System.out.println("La suma de los dos últimos números es: "
                + (anterior + ultimo));

        teclado.close();
    }

}
