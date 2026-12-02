package ejs10javarep.Ej8;

import java.util.Scanner;

public class Ej8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] palabras = new String[8];

        // Pedir las ocho palabras
        for (int i = 0; i < 8; i++) {
            System.out.print("Introduce la palabra " + (i + 1) + ": ");
            palabras[i] = sc.nextLine();
        }

        // Buscar palabras repetidas
        for (int i = 0; i < 8; i++) {

            boolean repetidaAntes = false;

            // Comprobar si la palabra ya apareció anteriormente
            for (int j = 0; j < i; j++) {
                if (palabras[i].equalsIgnoreCase(palabras[j])) {
                    repetidaAntes = true;
                    break;
                }
            }

            // Si ya apareció antes, no volver a mostrarla
            if (!repetidaAntes) {

                int contador = 0;

                // Contar cuántas veces aparece la palabra
                for (int j = 0; j < 8; j++) {
                    if (palabras[i].equalsIgnoreCase(palabras[j])) {
                        contador++;
                    }
                }

                // Mostrar solamente las palabras repetidas
                if (contador > 1) {
                    System.out.println(palabras[i] + ": " + contador);
                }
            }
        }

        sc.close();
    }
}
