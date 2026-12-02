package ejs10javarep.Ej7;

import java.util.Scanner;

public class Ej7string {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] correos = new String[6];

        // Pedir los seis correos
        for (int i = 0; i < 6; i++) {
            System.out.print("Introduce el correo " + (i + 1) + ": ");
            correos[i] = sc.nextLine();
        }

        // Pedir el dominio
        System.out.print("Introduce el dominio (ejemplo: @centro.es): ");
        String dominio = sc.nextLine().toLowerCase();

        int contador = 0;

        System.out.println("\nCorreos que coinciden:");

        // Comprobar los correos
        for (int i = 0; i < 6; i++) {

            if (correos[i].toLowerCase().endsWith(dominio)) {
                System.out.println(correos[i]);
                contador++;
            }
        }

        // Mostrar el número de coincidencias
        System.out.println("\nTotal de coincidencias: " + contador);

        sc.close();
    }
}

