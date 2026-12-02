package ejs10javarep.Ej3java;

import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         int contador = 0;

        System.out.println("Introduce 8 palabras");
        String palabra = sc.nextLine();
        String minuscula=palabra.toLowerCase();

        String[] palabras = minuscula.split(",");

        System.out.println("Introduce una letra");
        String letra = sc.nextLine();
         String minuscula2 = letra.toLowerCase();


        /*int longitud=palabra.length();

        String[] array = new String[8];


        for (int i=0;i<array.length;i++){
            array[i]=palabra;
            System.out.println("introduce palabra");
            palabra=sc.nextLine();
        }
        System.out.println(array[2]);*/

        for (int i=0;i<8;i++){
            if (palabras[i].startsWith(letra)){
                contador++;
                System.out.print(palabras[i] +",");
            }
        }

        System.out.print("; total "+contador);




    }
}
