package Bateriaejercicioswhileydo;

import java.util.Scanner;

public class Ej7bateria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numero;

        do {
            System.out.print("Introduce un número: ");
            numero = teclado.nextInt();
        } while (numero > 100);

        System.out.println("Has introducido un número menor o igual que 100. Fin del programa.");

        teclado.close();
    }
}
