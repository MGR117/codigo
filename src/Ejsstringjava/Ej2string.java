package Ejsstringjava;

import java.util.Scanner;

public class Ej2string {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce el nombre");
        String nome = teclado.nextLine();
        nome = nome.trim();
        String palabra1 = nome.toUpperCase();
        String palabra2 = nome.toLowerCase();
        System.out.println(palabra1);
        System.out.println(palabra2);

    }
}
