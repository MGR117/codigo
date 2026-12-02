package Bateriaejercicioswhileydo;

import java.util.Scanner;

public class Ej8bateria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el número a: ");
        int a = teclado.nextInt();

        System.out.print("Introduce el número b: ");
        int b = teclado.nextInt();

        for (int i = a; i <= b; i++) {
            System.out.println(i);
        }

        teclado.close();
    }
}

