package Ej10while.Ej7while;

import java.util.Scanner;

public class Ej7while {
    public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
        double suma = 0.0;
        double media = 0.0;
        double calificacion = 0.0;
        int contador = 0;

        System.out.println("introduce la calificación");
        calificacion = teclado.nextDouble();

        while (calificacion !=-1) {

            contador = contador+1;
            suma= suma +calificacion;
            System.out.println("introduce la calificación");
            calificacion = teclado.nextDouble();

        }

        media = suma/contador;

        System.out.println("la media introducida es "+media);
}


    }

