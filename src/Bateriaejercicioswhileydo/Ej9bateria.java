package Bateriaejercicioswhileydo;

import java.util.Scanner;

public class Ej9bateria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int num1, num2;

        do {
            System.out.print("Introduce el primer número: ");
            num1 = teclado.nextInt();

            System.out.print("Introduce el segundo número: ");
            num2 = teclado.nextInt();

        } while (num1 != num2 && num1 != 0 && num2 != 0);

        System.out.println("Fin del programa.");

        teclado.close();
    }
}

