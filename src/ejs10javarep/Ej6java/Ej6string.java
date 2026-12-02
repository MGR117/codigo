package ejs10javarep.Ej6java;

import java.util.Scanner;

public class Ej6string {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] palabras = new String[5];
        int totalGlobal = 0;
int vocalesPalarga=0;
        // 1. Leer las cinco palabras introducidas por el usuario
        System.out.println("Por favor, introduce 5 palabras:");
        for (int i = 0; i < palabras.length; i++) {
            System.out.print("Palabra " + (i + 1) + ": ");
            palabras[i] = scanner.next();
        }

        System.out.println("\n--- RESULTADOS ---");

        // 2. Primer bucle for: recorre cada palabra del array
        for (int i = 0; i < palabras.length; i++) {
            String palabra = palabras[i];
            int vocalesPalabra = 0;

            // 3. Segundo bucle for (anidado): recorre cada carácter de la palabra actual
            for (int j = 0; j < palabra.length(); j++) {
                // Obtenemos el carácter en la posición j y lo pasamos a minúsculas
                char c = Character.toLowerCase(palabra.charAt(j));

                // 4. Estructura if para comprobar si es vocal
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vocalesPalabra++;
                }
            }

            // Acumulamos al total global
            totalGlobal += vocalesPalarga = vocalesPalabra; // (o simplemente totalGlobal += vocalesPalabra)

            // Mostramos el resultado de la palabra actual
            System.out.println(palabra + " -> " + vocalesPalabra + " vocales");
        }

        // Mostramos el total global
        System.out.println("------------------");
        System.out.println("Total global de vocales: " + totalGlobal);

        scanner.close();
    }
}