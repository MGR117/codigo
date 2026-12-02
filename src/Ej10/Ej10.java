package Ej10;

import java.util.Scanner;

public class Ej10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] palabras = new String[6];

        // Introducir las 6 palabras
        for (int i = 0; i < 6; i++) {
            System.out.print("Introduce la palabra " + (i + 1) + ": ");
            palabras[i] = sc.nextLine();
        }

        int opcion;

        // Mostrar el menú hasta elegir salir
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Listar palabras y sus longitudes");
            System.out.println("2. Buscar un fragmento");
            System.out.println("3. Mostrar palabras según su longitud");
            System.out.println("4. Sustituir una palabra");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    // Listar palabras y longitudes
                    for (int i = 0; i < 6; i++) {
                        System.out.println(palabras[i] +
                                " - Longitud: " + palabras[i].length());
                    }
                    break;

                case 2:
                    // Buscar palabras que contengan un fragmento
                    System.out.print("Introduce el fragmento: ");
                    String fragmento = sc.nextLine().toLowerCase();

                    for (int i = 0; i < 6; i++) {
                        if (palabras[i].toLowerCase().contains(fragmento)) {
                            System.out.println(palabras[i]);
                        }
                    }
                    break;

                case 3:
                    // Mostrar palabras que superen una longitud
                    System.out.print("Introduce la longitud: ");
                    int longitud = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < 6; i++) {
                        if (palabras[i].length() > longitud) {
                            System.out.println(palabras[i]);
                        }
                    }
                    break;

                case 4:
                    // Sustituir una palabra por otra
                    System.out.print("Introduce la posicion (0-5): ");
                    int posicion = sc.nextInt();
                    sc.nextLine();

                    if (posicion >= 0 && posicion < 6) {
                        System.out.print("Introduce la nueva palabra: ");
                        palabras[posicion] = sc.nextLine();

                        System.out.println("Palabra sustituida correctamente.");
                    } else {
                        System.out.println("Posicion incorrecta.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
