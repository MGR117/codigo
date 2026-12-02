package bucles;

import java.util.Scanner;

public class Menu {
    //Haz un menú que tenga 3 opciones
    //opción 1(pulsando un 1) solicitar datos del usuario: nombre, edad, correo
    //opción 2(pulsando un 2) lanzar un saludo al usuario por consola
    //opción 3(pulsando un 3) salir del programa. Antes de salir del programa
    //se nos preguntará si estamos seguros de querer salir (si/no) si escribimos "si"
    //el programa se cierra, en caso de escribir no, tiene que volver al menú principal

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nombre = "";
        String correo = "";
        int edad = 0;
        int opcion;
        String confirmar;

        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Introducir datos del usuario");
            System.out.println("2. Saludar al usuario");
            System.out.println("3. Salir del programa");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el salto de línea

            switch (opcion) {

                case 1:
                    System.out.print("Introduce tu nombre: ");
                    nombre = sc.nextLine();

                    System.out.print("Introduce tu edad: ");
                    edad = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Introduce tu correo electrónico: ");
                    correo = sc.nextLine();

                    System.out.println("Datos guardados correctamente.");
                    break;

                case 2:
                    if (!nombre.isEmpty()) {
                        System.out.println("¡Hola, " + nombre + "! Bienvenido/a.");
                    } else {
                        System.out.println("Primero debes introducir tus datos (opción 1).");
                    }
                    break;

                case 3:
                    System.out.print("¿Estás seguro de que quieres salir? (si/no): ");
                    confirmar = sc.nextLine();

                    if (confirmar.equalsIgnoreCase("si")) {
                        System.out.println("Saliendo del programa...");
                    } else if (confirmar.equalsIgnoreCase("no")) {
                        System.out.println("Volviendo al menú principal...");
                    } else {
                        System.out.println("Respuesta no válida. Volviendo al menú.");
                    }
                    break;

                default:
                    System.out.println("Opción no válida. Elige 1, 2 o 3.");
            }

        } while (opcion != 3 || !confirmarSalida());

        sc.close();
    }

    public static boolean confirmarSalida() {
        return false;
    }
}