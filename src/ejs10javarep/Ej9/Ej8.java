package ejs10javarep.Ej9;

import java.util.Scanner;

public class Ej8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] palabras = new String[8];

        // Pedir las 8 palabras
        for (int i = 0; i < 8; i++) {
            System.out.print("Introduce una palabra: ");
            palabras[i] = sc.nextLine();
        }

        // Buscar las palabras repetidas
        for (int i = 0; i < 8; i++) {

            boolean encontrada = false;

            // Comprobar si ya apareció antes
            for (int j = 0; j < i; j++) {
                if (palabras[i].equalsIgnoreCase(palabras[j])) {
                    encontrada = true;
                }
            }

            // Si no apareció antes, contamos sus apariciones
            if (encontrada == false) {

                int contador = 0;

                for (int j = 0; j < 8; j++) {
                    if (palabras[i].equalsIgnoreCase(palabras[j])) {
                        contador++;
                    }
                }

                // Mostrar solo las palabras repetidas
                if (contador > 1) {
                    System.out.println(palabras[i] + ": " + contador);
                }
            }
        }

        sc.close();
    }
}