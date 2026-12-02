package Bateriaejercicioswhileydo;

import java.util.Random;


public class Ej1bateria {
    public static void main(String[] args) {
        Random random = new Random();

        int numero = random.nextInt(101);

        System.out.println("Número generado: " + numero);

        boolean primo = true;

        if (numero < 2) {
            primo = false;
        } else {
            for (int i = 2; i < numero; i++) {
                if (numero % i == 0) {
                    primo = false;
                    break;
                }
            }
        }

        if (primo) {
            System.out.println("Es un número primo");
        } else {
            System.out.println("No es un número primo");
        }
    }
}








