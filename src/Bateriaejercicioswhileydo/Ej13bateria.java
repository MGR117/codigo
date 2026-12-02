package Bateriaejercicioswhileydo;

import java.util.Scanner;

public class Ej13bateria {
    public static void main(String[] args) {


        Scanner teclado = new Scanner(System.in);

        int numero;
        int suma = 0;
        int contador = 0;
        double media;

        do {
            System.out.print("Introduce un número: ");
            numero = teclado.nextInt();

            if (numero != 0) {
                suma = suma + numero;
                contador++;
            }

        } while (numero != 0);

        System.out.println("La suma es: " + suma);

        if (contador > 0) {
            media = (double) suma / contador;
            System.out.println("La media es: " + media);
        } else {
            System.out.println("No se puede calcular la media porque no se han introducido números.");
        }

        teclado.close();
    }
}
