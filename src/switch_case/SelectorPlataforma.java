package switch_case;

import java.util.Scanner;

public class SelectorPlataforma {
    public static void main(String[] args) {
           Scanner teclado = new Scanner(System.in);

        System.out.println("--- SELECCIONA TU PLATAFORMA ---");
        System.out.println("1. Netflix");
        System.out.println("2. HBO Max");
        System.out.println("3. Prime Video");
        System.out.println("Elige una opcion (1-3): ");
        int opcion = teclado.nextInt();

        switch (opcion){
            case 1:
                System.out.println("Has elegido Netflix. Abriendo catalogo de series originales.");
                break;

            case 2:
                System.out.println("Has elegido HBO Max. Conectando con el universo Warner y HBO.");
                break;

            case 3:
                System.out.println("Has elegido Prime Video. Mostrando beneficios de envios y peliculas.");
                break;

            default:
                System.out.println("Opcion no valida. Selecciona un numero entre 1 y 3");
                break;
        }
    }
}
